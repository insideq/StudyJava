import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hospital.patients[0] = new Inpatient(1, "Sarah", 18, "Ангина", 10);
        Hospital.patients[1] = new Inpatient(2, "Andrew", 21, "Отравление", 12);
        Hospital.patients[2] = new Outpatient(3, "Anton", 17, "13.07.2026");
        Hospital.patients[3] = new Inpatient(4, "Mary", 19, 14);
        Hospital.patients[4] = new Outpatient(5, "Rico", 58, "Грипп", "17.08.2026");
        Hospital.patients[5] = new Outpatient(6, "Lambert", 25, "ОРВИ", "02.07.2026");
        Hospital.patients[6] = new Inpatient(7, "Siri", 63, "Пневмония", 5);
        Hospital.patients[7] = new Inpatient(8, "Alice", 12, 1);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running){
            System.out.println("""
                    Выберите пункт:
                    Пункт 1 — фильтрация по возрасту
                    Пункт 2 — фильтрация по типу пациента
                    0 - выход""");
            byte choise = scanner.nextByte();
            scanner.nextLine();
            switch (choise){
                case 1:
                    System.out.println("Введите первую границу возраста:");
                    byte age1 = scanner.nextByte();
                    scanner.nextLine();
                    System.out.println("Введите вторую границу возраста:");
                    byte age2 = scanner.nextByte();
                    scanner.nextLine();
                    Patient[] filter = Hospital.filterByAge(Hospital.patients, age1, age2);
                    for (Patient patients : filter){
                        System.out.printf("Имя: %s, Возраст: %d, Диагноз: %s, Тип: %s\n", patients.getName(), patients.getAge(), patients.getDiagnosis(), patients.getClass().getSimpleName());
                    }
                    break;
                case 2:
                    System.out.println("Введите тип пациента (in/out):");
                    String type = scanner.nextLine();
                    switch (type){
                        case "in":
                            for (Patient patient : Hospital.patients){
                                if (patient != null && patient.getClass().getSimpleName().equals("Inpatient")){
                                    System.out.printf("Имя: %s, Возраст: %d, Диагноз: %s, Койка: %d Тип: %s\n", patient.getName(), patient.getAge(), patient.getDiagnosis(), ((Inpatient) patient).getBedNumber(), patient.getClass().getSimpleName());
                                }
                            }
                            break;
                        case "out":
                            for (Patient patient : Hospital.patients){
                                if (patient != null && patient.getClass().getSimpleName().equals("Outpatient")){
                                    System.out.printf("Имя: %s, Возраст: %d, Диагноз: %s, Дата приема: %s, Тип: %s\n", patient.getName(), patient.getAge(), patient.getDiagnosis(), ((Outpatient) patient).getVisitDate(), patient.getClass().getSimpleName());
                                }
                            }
                            break;
                    }
                case 0:
                    running = false;
                    break;
            }
        }
    }
}