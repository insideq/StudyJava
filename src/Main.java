import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        while (running){
            System.out.println("""
                    Выберите пункт:\s
                    Пункт 1 — добавить заметку.
                    Пункт 2 — поиск заметок по ключевому слову.
                    Пункт 3 — удалить заметку по id.
                    Пункт 4 — вывести все заметки.""");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Введите название заметки:");
                    String title = scanner.nextLine();
                    System.out.println("Введите содержание:");
                    String content = scanner.nextLine();
                    if (NoteManager.addNote(title, content))
                        System.out.println("Заметка создана");
                    break;
                case 2:
                    System.out.println("Введите слово для поиска:");
                    String keyword = scanner.nextLine();
                    Note[] searchByKeyword = NoteManager.searchByKeyword(NoteManager.notes, keyword);
                    for (Note note : searchByKeyword){
                        if (note != null)
                            System.out.println(note.getId() + " " + note.getTitle() + " " + note.getContent());
                    }
                    break;
                case 3:
                    System.out.println("Введите id заметки для удаления");
                    long id = scanner.nextLong();
                    if (NoteManager.deleteNote(id))
                        System.out.println("Заметка удалена");
                    break;
                case 4:
                    for (Note note : NoteManager.notes){
                        if (note != null)
                            System.out.println(note.getId() + " " + note.getTitle() + " " + note.getContent());
                    }
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }
}