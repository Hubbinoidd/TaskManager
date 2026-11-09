import java.time.LocalDate;

public class Task {
    private String taskTitle;
    private String taskDescription;
    private LocalDate dueDate;
    private int priorityLevel;
    private boolean completionStatus;

    public Task(String taskTitle, String taskDescription
            , LocalDate dueDate, int priorityLevel) {

        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.dueDate = dueDate;
        setPriorityLevel(priorityLevel);
        this.completionStatus = false;
    }

    public String getTaskTitle() {
        return this.taskTitle;
    }

    public String getTaskDescription() {
        return this.taskDescription;
    }

    public LocalDate getDueDate() {
        return this.dueDate;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public boolean isCompleted() {
        return this.completionStatus;
    }

    public void setTaskTitle(String taskTitle){
        this.taskTitle = taskTitle;
    }

    public void setTaskDescription(String taskDescription){
        this.taskDescription = taskDescription;
    }

    public void setDueDate(LocalDate dueDate){
        this.dueDate = dueDate;
    }

    public void setPriorityLevel(int priorityLevel){
        if(priorityLevel < 1 || priorityLevel > 3){
            throw new IllegalArgumentException("The chosen priority must be between 1 and 3");
        }
        this.priorityLevel = priorityLevel;
    }

    public void markCompleted(){
        this.completionStatus = true;
    }

}
