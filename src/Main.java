import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book[] library = new Book[5];

        library[0] = new PrintedBook("2323af2", "Война и мир", "Лев Толстой", 1632, 234);
        library[1] = new EBook("221111", "Say Hello", "Me", 2025, 3.45f);
        library[2] = new EBook("A24FF", "No", "Yes", 2026, 12.32f);
        library[3] = new PrintedBook("223SFGG", "Princess", "Linkoln", 1652, 312);
        library[4] = new EBook("GG44112", "Name", "Author", 1536, 323.4f);

        for(Book books : library){
            Library.addBook(books);
        }

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        scanner.nextLine(); // для очищения буфера от /n

        switch (choice){
            case 1:
                System.out.println("Введите имя автора:");
                String author = scanner.nextLine();
                Book[] result = Library.findByAuthor(library, author);

                for (int i = 0; i < result.length; i++) {
                    System.out.println((i + 1) + ". " + "Название: " + result[i].getName() + ", Автор: " + result[i].getAuthor());
                }

                break;
            case 2:
                System.out.println("Введите год издания книги:");
                int year = scanner.nextInt();
                Book[] resultYear = Library.findByYear(library, year);

                for (int i = 0; i < resultYear.length; i++) {
                    System.out.println((i + 1) + "." + "Название: " + resultYear[i].getName() + ", Год: " + resultYear[i].getYear());
                }

                break;
            case 3:
                System.out.println("Введите код ISBN:");
                String code = scanner.nextLine();
                Book[] resultISBN = Library.catalog;

                for (int i = 0; i < resultISBN.length; i++) {
                    if (code.equals(resultISBN[i].getIsbn())) {
                        System.out.println(resultISBN[i].getIsbn() + " " + resultISBN[i].getName());
                        ((Loanable)resultISBN[i]).borrow();
                        return;
                    }
                }
                break;
        }
    }
}