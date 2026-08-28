public class Course {
    private String title;
    private Student[] students;

    public Course(String title, Student[] students){
        this.title = title;
        this.students = students;
    }

    public String getTitle() {
        return title;
    }

    public Student[] getStudents() {
        return students.clone();
    }

    static void calculateAverage(Student[] students){
        for (Student student : students){
            if (student != null){
                int[] grades = student.getGrades();
                int sum = 0;
                for (int grade : grades){
                    sum += grade;
                }
                double average = (double) sum / grades.length;
                System.out.printf("%s: средний балл %.2f%n", student.getName(), average);
            }
        }
    }
}
