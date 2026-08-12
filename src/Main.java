import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book[] library = new Book[5];

        library[0] = new PrintedBook("2323af2", "Война и мир", "Лев Толстой", 1632, 3.45f);
        library[1] = new EBook("221111", "Say Hello", "Me", 2025, 1);
        library[2] = new EBook("A24FF", "No", "Yes", 2026, 123);
        library[3] = new PrintedBook("223SFGG", "Princess", "Linkoln", 1652, 323.4f);
        library[4] = new EBook("GG44112", "Name", "Author", 1536, 423);

        for (int i = 0; i < library.length; i++) {
            System.out.printf("Книга: %s, Автор: %s, Год: %d\n", library[i].getName(), library[i].getAuthor(), library[i].getYear());
        }

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        switch (choice){
            case 1:
                System.out.println("Введите имя автора:");
                String author = scanner.nextLine();
                Library.findByAuthor(library, "Author");
                break;
            case 2:
                System.out.println("");
        }
    }
}