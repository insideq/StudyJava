public class Student {
    private final int id;
    private String name;
    private int[] grades;

    private static int countIds = 0;

    public Student(String name, int[] grades) {
        this.id = countIds++;
        this.name = name;
        setGrades(grades);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return grades.clone();
    }

    public void setGrades(int[] grades) {
        for (int grade : grades){
            if (grade < 1 || grade > 5){
                System.out.println("Оценки должны быть в диапазоне от 1 до 5 включительно");
                return;
            }
        }
        this.grades = grades.clone();
    }
}
