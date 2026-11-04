package bookreview;

public class Comic extends PrintedBook {
    private boolean colour;

    public Comic(String title, String author, int year, int pages, boolean colour) {
        super(title, author, "Comic",year, pages);
        this.colour = colour;
    }

    public boolean isColor() {
        return colour;
    }

    @Override
    public String sizeInfo() {
        return super.sizeInfo() + ", " + (colour ? "colour" : "black and white");
    }

    @Override
    public String format() {
        return "comic";
    }
}
