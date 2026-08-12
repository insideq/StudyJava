public class EBook extends Book {
    int pageCount;

    public EBook(String isbn, String name, String author, int year, int pageCount) {
        super(isbn, name, author, year);
        this.pageCount= pageCount;
    }

    int getPageCount() {
        return pageCount;
    }
}
