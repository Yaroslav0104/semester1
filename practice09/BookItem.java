package semester1.practice09;

public class BookItem {
    private final String title;
    private final String author;
    private final int pages;

    public BookItem(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public int getPages() { return pages; }

    @Override
    public String toString() {
        return "'" + title + "' (" + author + ", " + pages + " стор.)";
    }
}
