public class Library {
    Book[] catalog = new Book[100];

    public boolean addBook(Book book) {
        for (int i = 0; i < catalog.length; i++) {
            if(catalog[i] == null){
                catalog[i] = book;
                return true;
            }
        }
        return false;
    }

    static Book[] findByAuthor(Book[] books, String author) {
        int count = 0;
        for (int i = 0; i < books.length; i++) {
            if(books[i].getAuthor() == author){
                count++;
            }
        }
        Book[] bookWithAuthor = new Book[count];
        for (int i = 0; i < books.length; i++) {
            if(books[i].getAuthor() == author){
                bookWithAuthor[i] = books[i];
            }
        }
        return bookWithAuthor;
    }

    static Book[] findByYear(Book[] books, int year) {
        int count = 0;
        for (int i = 0; i < books.length; i++) {
            if(books[i].getYear() >= year){
                count++;
            }
        }
        Book[] bookWithYear = new Book[count];
        for (int i = 0; i < books.length; i++) {
            if(books[i].getYear() >= year){
                bookWithYear[i] = books[i];
            }
        }
        return bookWithYear;
    }
}
