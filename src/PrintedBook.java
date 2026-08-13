public class PrintedBook extends Book implements Loanable {
    int pageCount;

    public PrintedBook(String isbn, String name, String author, int year, int pageCount) {
        super(isbn, name, author, year);
        this.pageCount = pageCount;
    }

    double getPageCount() {
        return pageCount;
    }

    @Override
    public void borrow() {
        System.out.printf("Книга \"%s\" выдана читателю\n", getName());
    }

    @Override
    public void returnBook() {
        System.out.printf("Книга \"%s\" возвращена в библиотеку", getName());
    }
}
