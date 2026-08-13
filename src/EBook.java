public class EBook extends Book implements Loanable {
    double fileSizeMb;

    public EBook(String isbn, String name, String author, int year, double fileSizeMb) {
        super(isbn, name, author, year);
        this.fileSizeMb= fileSizeMb;
    }

    double getfileSizeMb() {
        return fileSizeMb;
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
