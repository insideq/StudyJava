public class Library {
    static Book[] catalog = new Book[100];

    static boolean addBook(Book book) {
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
            if(books[i].getAuthor().equals(author)){
                count++;
            }
        }
        Book[] bookWithAuthor = new Book[count];
        int index = 0;
        for (int i = 0; i < books.length; i++) {
            if(books[i].getAuthor().equals(author)){
                bookWithAuthor[index] = books[i];
                index++;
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
        int index = 0;
        for (int i = 0; i < books.length; i++) {
            if(books[i].getYear() >= year){
                bookWithYear[index] = books[i];
                index++;
            }
        }
        return bookWithYear;
    }
}
