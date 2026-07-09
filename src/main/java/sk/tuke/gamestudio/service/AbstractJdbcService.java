package sk.tuke.gamestudio.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Base class for the plain-JDBC service implementations, holding the shared
 * connection handling and one-time schema initialization.
 *
 * <p>Connection settings are resolved from the system properties
 * {@code gamestudio.jdbc.url}, {@code gamestudio.jdbc.user} and
 * {@code gamestudio.jdbc.password}, falling back to the environment variables
 * {@code DB_URL}, {@code DB_USERNAME} and {@code DB_PASSWORD}, and finally to
 * a local PostgreSQL instance.</p>
 */
abstract class AbstractJdbcService {

    private static final String URL =
            setting("gamestudio.jdbc.url", "DB_URL", "jdbc:postgresql://localhost:5432/gamestudio");
    private static final String USER =
            setting("gamestudio.jdbc.user", "DB_USERNAME", "postgres");
    private static final String PASSWORD =
            setting("gamestudio.jdbc.password", "DB_PASSWORD", "");

    private volatile boolean schemaReady;

    /** DDL statement creating this service's table if it does not exist yet. */
    protected abstract String createTableStatement();

    /**
     * Opens a connection to the configured database, creating this service's
     * table on first use so the implementation also works against an empty
     * database (e.g. the in-memory one used by tests).
     */
    protected final Connection openConnection() throws SQLException {
        if (!schemaReady) {
            initializeSchema();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private synchronized void initializeSchema() throws SQLException {
        if (schemaReady) {
            return;
        }
        try (var connection = DriverManager.getConnection(URL, USER, PASSWORD);
             var statement = connection.createStatement()) {
            statement.executeUpdate(createTableStatement());
        }
        schemaReady = true;
    }

    private static String setting(String systemProperty, String environmentVariable, String defaultValue) {
        String value = System.getProperty(systemProperty);
        if (value == null) {
            value = System.getenv(environmentVariable);
        }
        return value != null ? value : defaultValue;
    }
}
