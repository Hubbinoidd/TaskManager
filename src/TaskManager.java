import java.util.ArrayList;
import java.time.LocalDate;

public class TaskManager {
    private ArrayList<Task> tasks;

    public TaskManager(){
        tasks = new ArrayList<>();
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    public ArrayList<Task> getAllTasks(){
        return tasks;
    }

    public int getTaskCount(){
        return tasks.size();
    }

    public void removeTask(int index){
        if(index < 0 || index >= tasks.size()) {
            throw new IndexOutOfBoundsException("Invalid task index");
        }
        tasks.remove(index);
    }

    public Task findTask(String title){
        for(Task task : tasks){
            if (task.getTaskTitle().equalsIgnoreCase(title)){
                return task;
            }
        }
        return null;
    }

    public ArrayList<Task> getTasksSortedByPriority(){
        ArrayList<Task> sortedTasks = new ArrayList<>(tasks);

        sortedTasks.sort((task1, task2) -> {
            return Integer.compare(task2.getPriorityLevel(), task1.getPriorityLevel());
        });

        return sortedTasks;
    }

    public ArrayList<Task> getTasksSortedByDueDate(){
        ArrayList<Task> sortedTasks = new ArrayList<>(tasks);
        sortedTasks.sort((task1, task2) -> {
            return task1.getDueDate().compareTo(task2.getDueDate());
        });
        return sortedTasks;
    }

    public void completeTask(String title){
        Task taskToComplete = findTask(title);
        if(taskToComplete == null){
            throw new IllegalArgumentException("Task not found: " + title);
        }
        taskToComplete.markCompleted();
    }

    public ArrayList<Task> getCompletedTasks(){
        ArrayList<Task> completedTasks = new ArrayList<>();
        for(Task task : tasks){
            if(task.isCompleted()){
                completedTasks.add(task);
            }
        }
        return completedTasks;
    }

    public ArrayList<Task> getIncompleteTasks(){
        ArrayList<Task> incompletedTasks = new ArrayList<>();
        for(Task task : tasks){
            if(!task.isCompleted()){
                incompletedTasks.add(task);
            }
        }
        return incompletedTasks;
    }

    public ArrayList<Task> getOverdueTasks(){
        ArrayList<Task> overdueTasks = new ArrayList<>();
        for(Task task : tasks){
            if(task.getDueDate().isBefore(LocalDate.now()) && !task.isCompleted()){
                overdueTasks.add(task);
            }
        }
        return overdueTasks;
    }

    public void updateTaskPriority(String title, int newPriority){
        Task taskToUpdate = findTask(title);
        if(taskToUpdate == null) {
            throw new IllegalArgumentException("Task not found: " + title);
        }
        taskToUpdate.setPriorityLevel(newPriority);
    }

    public void updateTaskDueDate(String title, LocalDate newDate){
        Task taskToUpdate = findTask(title);
        if(taskToUpdate == null){
            throw new IllegalArgumentException("Task not found: " + title);
        }
        taskToUpdate.setDueDate(newDate);
    }

    public void updateTaskTitle(String title, String newTitle){
        Task taskToUpdate = findTask(title);
        if(taskToUpdate == null){
            throw new IllegalArgumentException("Task not found: " + title);
        }
        taskToUpdate.setTaskTitle(newTitle);
    }

    public void updateTaskDescription(String title, String newDescription){
        Task taskToUpdate = findTask(title);
        if(taskToUpdate == null){
            throw new IllegalArgumentException("Task not found: " + title);
        }
        taskToUpdate.setTaskDescription(newDescription);
    }

}
