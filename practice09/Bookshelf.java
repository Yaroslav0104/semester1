package semester1.practice09;

public class Bookshelf {
    private final String genre;
    private final BookItem[] books;
    private int bookCount;

    public Bookshelf(String genre, int capacity) {
        this.genre = genre;
        this.books = new BookItem[capacity];
        this.bookCount = 0;
    }

    public boolean putBook(BookItem book) {
        if (book != null && bookCount < books.length) {
            books[bookCount++] = book;
            return true;
        }
        return false;
    }

    public BookItem findLongestBook() {
        if (bookCount == 0) return null;
        BookItem longest = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].getPages() > longest.getPages()) longest = books[i];
        }
        return longest;
    }

    public int getTotalPagesOnShelf() {
        int sum = 0;
        for (int i = 0; i < bookCount; i++) sum += books[i].getPages();
        return sum;
    }

    @Override
    public String toString() {
        return "Bookshelf['" + genre + "', книг=" + bookCount + ", всього сторінок=" + getTotalPagesOnShelf() + "]";
    }
}
