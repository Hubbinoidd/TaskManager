import java.time.LocalDate;

public class Main {

    public static void main(String[] args){
        Task task1 = new Task("Study Java", "Review OOP Concepts",
                LocalDate.of(2026, 11, 15), 3);

        Task task2 = new Task("Shower", "Clean myself",
                LocalDate.of(2026, 2, 14), 2);

        Task task3 = new Task("Buy Groceries", "Buy milk and eggs"
        , LocalDate.of(2026, 11, 20), 1);

        TaskManager manager = new TaskManager();

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        for(Task task : manager.getAllTasks()){
            System.out.println(task.getTaskTitle());
        }

        Task result1 = manager.findTask("Study Java");
        if (result1 == null){
            System.out.println("Task not found!");
        }
        else{
            System.out.println(result1.getTaskTitle() + " " + result1.getPriorityLevel());
        }

        Task result2 = manager.findTask("Homework");
        if (result2 == null){
            System.out.println("Task not found!");
        }
        else{
            System.out.println(result2.getTaskTitle() + " " + result2.getPriorityLevel());
        }

        for(Task task : manager.getTasksSortedByPriority()){
            System.out.println(task.getTaskTitle() + " " + task.getPriorityLevel());
        }

        for(Task task : manager.getTasksSortedByDueDate()){
            System.out.println(task.getTaskTitle() + " " + task.getPriorityLevel());
        }

        manager.completeTask("Study Java");
        System.out.println(task1.isCompleted());
        System.out.println(task2.isCompleted());

        for(Task task : manager.getCompletedTasks()){
            System.out.println(task.getTaskTitle());
        }

        for(Task task : manager.getIncompleteTasks()){
            System.out.println(task.getTaskTitle());
        }

        manager.updateTaskPriority("Study Java", 1);
        System.out.println(task1.getPriorityLevel());

        //manager.updateTaskPriority("Study Java", 5);
        //System.out.println(task1.getPriorityLevel());

        manager.updateTaskDueDate("Study Java", LocalDate.of(2026, 12, 1));
        System.out.println(task1.getDueDate());

        manager.updateTaskTitle("Study Java", "Study Data Structures");
        System.out.println(task1.getTaskTitle());

        manager.updateTaskDescription("Study Data Structures", "Practice Java Collections");
        System.out.println(task1.getTaskDescription());

    }
}
