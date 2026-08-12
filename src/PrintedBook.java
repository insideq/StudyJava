public class PrintedBook extends Book implements Loanable {
    double fileSizeMb;

    public PrintedBook(String isbn, String name, String author, int year, double fileSizeMb) {
        super(isbn, name, author, year);
        this.fileSizeMb = fileSizeMb;
    }

    double getFileSizeMb() {
        return fileSizeMb;
    }

    @Override
    public void borrow() {
        System.out.printf("Книга %s выдана читателю", getName());
    }

    @Override
    public void returnBook() {
        System.out.printf("Книга %s возвращена в библиотеку", getName());
    }
}
