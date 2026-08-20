public class TaskManager {
    private static final int MAX_TASKS = 10;
    private static Task[] tasks = new Task[MAX_TASKS];

    public static boolean addTask(String description){
        if (description == null || description.isBlank()) {
            System.out.println("Описание не может быть пустым");
            return false;
        }

        for (int i = 0; i < tasks.length; i++){
            if (tasks[i] == null){
                tasks[i] = new Task(description);
                return true;
            }
        }
        System.out.println("Словарь переполнен");
        return false;
    }

    public static boolean completeTask(int id){
        for (int i = 0; i < tasks.length; i++){
            if(tasks[i] != null && id == tasks[i].getId()){
                tasks[i].setDone(true);
                return true;
            }
        }
        System.out.println("Задача с id " + id + " не найдена");
        return false;
    }

    public static void printAllTasks(){
        for (Task task : tasks){
            String s;
            if (task != null){
                if (task.isDone())
                    s = String.format("|Задача №%d| |Описание: %s| |Выполнена: [X]|", task.getId(), task.getDescription());
                else
                    s = String.format("|Задача №%d| |Описание: %s| |Выполнена: [ ]|", task.getId(), task.getDescription());
                System.out.println(s);
            }
        }
    }
}
