public class Hospital {
    public static final int MAX_PATIENTS = 20;
    public static Patient[] patients = new Patient[MAX_PATIENTS];

    public static Patient[] filterByAge(Patient[] patients, int minAge, int maxAge){
        int count = 0;
        for (Patient patient : patients){
            if (patient != null &&patient.getAge() >= minAge && patient.getAge() <= maxAge){
                count++;
            }
        }
        Patient[] countPatients = new Patient[count];
        int counter = 0;
        for (int i = 0; i < patients.length; i++){
            if (patients[i] != null && patients[i].getAge() >= minAge && patients[i].getAge() <= maxAge){
                countPatients[counter++] = patients[i];
            }
        }
        return countPatients;
    }
}
