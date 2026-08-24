public interface Diagnosable {
    default String getDiagnosis(){
      return "Диагноз не установлен";
    }
}
