import java.time.LocalDate;

public class Task {
    private String taskTitle;
    private String taskDescription;
    private LocalDate dueDate;
    private int priorityLevel;
    private boolean completionStatus;

    public Task(String taskTitle, String taskDescription
            , LocalDate dueDate, int priorityLevel) {

        setTaskTitle(taskTitle);
        setTaskDescription(taskDescription);
        setDueDate(dueDate);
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
        if(taskTitle == null || taskTitle.isBlank()){
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        this.taskTitle = taskTitle;
    }

    public void setTaskDescription(String taskDescription){
        if(taskDescription == null || taskDescription.isBlank()){
            throw new IllegalArgumentException("Task description cannot be empty");
        }

        this.taskDescription = taskDescription;
    }

    public void setDueDate(LocalDate dueDate){
        if(dueDate == null){
            throw new IllegalArgumentException("Due date cannot be null");
        }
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
