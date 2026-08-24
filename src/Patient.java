public abstract class Patient implements Diagnosable{
    private final int id;
    private String name;
    private int age;
    private String diagnosis;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Patient(int id, String name, int age, String diagnosis) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        if (age > 0 && age < 150){
            this.age = age;
        } else {
            System.out.println("Некорректный возраст");
        }
    }

    @Override
    public String getDiagnosis() {
        if (diagnosis == null)
            return Diagnosable.super.getDiagnosis();
        return diagnosis;
    }
}
