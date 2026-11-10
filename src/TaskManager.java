import java.util.ArrayList;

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
        if(index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
    }

    public Task findTask(String title){
        for(Task task : tasks){
            if (task.getTaskTitle().equalsIgnoreCase(title)){
                return task;
            }
        }
        return null;
    }

}
