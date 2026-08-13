import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book[] library = new Book[5];

        library[0] = new PrintedBook("1522FA", "Война и мир", "Лев Толстой", 1869, 1225);
        library[1] = new EBook("LLK222", "Мастер и Маргарита", "Михаил Булгаков", 1966, 2.5);
        library[2] = new EBook("MMM555", "Преступление и наказание", "Федор Достоевский", 1866, 1.8);
        library[3] = new PrintedBook("MAMA77", "Анна Каренина", "Лев Толстой", 1877, 864);
        library[4] = new EBook("POTOP2", "1984", "Джордж Оруэлл", 1949, 3.2);

        for(Book books : library){
            Library.addBook(books);
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running){
            System.out.println("\n1. Поиск по автору");
            System.out.println("2. Поиск по году");
            System.out.println("3. Выдача книги");
            System.out.println("4. Выход");
            int choice = scanner.nextInt();
            scanner.nextLine(); // для очищения буфера от /n
            switch (choice){
                case 1:
                    System.out.println("Введите имя автора:");
                    String author = scanner.nextLine();
                    Book[] result = Library.findByAuthor(library, author);
                    if (result.length == 0) {
                        System.out.println("Книги автора " + author + " не найдены");
                        return;
                    }

                    for (int i = 0; i < result.length; i++) {
                        System.out.println((i + 1) + ") " + "Название: " + result[i].getName() + ", Автор: " + result[i].getAuthor());
                    }

                    break;
                case 2:
                    System.out.println("Введите год издания книги:");
                    int year = scanner.nextInt();
                    Book[] resultYear = Library.findByYear(library, year);

                    if (resultYear.length == 0) {
                        System.out.println("Книги позднее года " + year + " не найдены");
                        return;
                    }

                    for (int i = 0; i < resultYear.length; i++) {
                        System.out.println((i + 1) + ") " + "Название: " + resultYear[i].getName() + ", Год: " + resultYear[i].getYear());
                    }

                    break;
                case 3:
                    System.out.println("Введите код ISBN:");
                    String code = scanner.nextLine();
                    Book[] resultISBN = Library.catalog;

                    if (resultISBN.length == 0) {
                        System.out.println("Книги с кодом " + code + " не найдены");
                        return;
                    }

                    for (Book book : resultISBN) {
                        if (book != null && code.equals(book.getIsbn())) {
                            System.out.println(book.getIsbn() + " " + book.getName());
                            ((Loanable) book).borrow();
                        }
                    }
                    break;
                case 4:
                    System.out.println("Выход");
                    running = false;
                    break;
                default:
                    System.out.println("Неверное значение");
            }
        }
    }
}