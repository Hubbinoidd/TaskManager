import java.time.LocalDate;

public class Main {

    public static void main(String[] args){
        Task task1 = new Task("Study Java", "Review OOP Concepts",
                LocalDate.of(2026, 11, 15), 3);

        Task task2 = new Task("Shower", "Clean myself",
                LocalDate.of(2026, 2, 14), 2);

        TaskManager manager = new TaskManager();

        manager.addTask(task1);
        manager.addTask(task2);

        for(Task task : manager.getAllTasks()){
            System.out.println(task.getTaskTitle());
        }
    }

}
