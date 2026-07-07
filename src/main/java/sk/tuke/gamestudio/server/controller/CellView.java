package sk.tuke.gamestudio.server.controller;

/**
 * How a single board cell should be rendered: which SVG counter image to
 * show, its CSS classes (e.g. the drop animation for the newest counter),
 * and the column it belongs to for the move link.
 */
public class CellView {

    private final String image;
    private final String cssClass;
    private final int column;

    public CellView(String image, String cssClass, int column) {
        this.image = image;
        this.cssClass = cssClass;
        this.column = column;
    }

    public String getImage() {
        return image;
    }

    public String getCssClass() {
        return cssClass;
    }

    public int getColumn() {
        return column;
    }
}
