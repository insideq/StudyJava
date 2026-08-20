import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[5];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите '1' для создания собаки и '2' для создания волка");
        for (int i = 0; i < animals.length; i++) {
            byte type = scanner.nextByte();
            scanner.nextLine();
            switch (type){
                case 1:
                    animals[i] = new Dog("Пёс домашний", "Владян");
                    break;
                case 2:
                    animals[i] = new Wolf("Волк страшный", 52);
                    break;
            }
        }
        Zoo.feedAll(animals);
    }
}