import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManagerTest {

    @Test
    void testAddTask(){
        TaskManager testManager1 = new TaskManager();
        Task testTask1 = new Task("Study Java",
                "Review OOP Concepts",
                LocalDate.of(2026, 11, 20),
                3);
        testManager1.addTask(testTask1);
        assertEquals(1, testManager1.getTaskCount());
    }

    @Test
    void testRemoveTask(){
        TaskManager testManager1 = new TaskManager();
        Task testTask1 = new Task("Study Java",
                "Review OOP Concepts",
                LocalDate.of(2026, 11, 20),
                3);
        Task testTask2 = new Task("Complete Math Test",
                "Review Lecture 5",
                LocalDate.of(2026, 12, 3),
                3);
        testManager1.addTask(testTask1);
        testManager1.addTask(testTask2);
        testManager1.removeTask(0);
        assertEquals(1, testManager1.getTaskCount());
        assertEquals("Complete Math Test",
                testManager1.getAllTasks().get(0).getTaskTitle());
    }

    @Test
    void testRemoveTaskInvalidIndex(){
        TaskManager testManager1 = new TaskManager();

        assertThrows(IndexOutOfBoundsException.class,
                () -> testManager1.removeTask(-1));

        assertThrows(IndexOutOfBoundsException.class,
                () -> testManager1.removeTask(0));

        assertThrows(IndexOutOfBoundsException.class,
                () -> testManager1.removeTask(100));
    }

    @Test
    void testInvalidTaskTitle(){
        Task testTask1 = new Task("Title", "Description",
                LocalDate.now().plusDays(7), 3);

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskTitle(""));

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskTitle("     "));

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskTitle(null));

        assertEquals("Title", testTask1.getTaskTitle());
    }

    @Test
    void testInvalidTaskPriority(){
        Task testTask1 = new Task("Title", "Description",
                LocalDate.now().plusDays(7), 2);

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setPriorityLevel(0));

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setPriorityLevel(4));

        assertEquals(2, testTask1.getPriorityLevel());

        assertDoesNotThrow(() -> testTask1.setPriorityLevel(3));

        assertEquals(3, testTask1.getPriorityLevel());
    }

    @Test
    void testInvalidTaskDescription(){
        Task testTask1 = new Task("Title", "Description",
                LocalDate.now().plusDays(7), 3);

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskDescription(""));

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskDescription("     "));

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setTaskDescription(null));

        assertEquals("Description", testTask1.getTaskDescription());
    }

    @Test
    void testInvalidTaskDueDate(){
        Task testTask1 = new Task("Title", "Description",
                LocalDate.now().plusDays(7), 3);

        assertThrows(IllegalArgumentException.class,
                () -> testTask1.setDueDate(null));

        assertEquals(LocalDate.now().plusDays(7), testTask1.getDueDate());

        assertDoesNotThrow(() -> testTask1.setDueDate(LocalDate.now().plusDays(1)));
        assertEquals(LocalDate.now().plusDays(1), testTask1.getDueDate());
    }

    @Test
    void testFindTask(){
        TaskManager testManager1 = new TaskManager();

        Task testTask1 = new Task("Study Java", "Description",
                LocalDate.now().plusDays(7), 3);

        Task testTask2 = new Task("Buy Groceries", "Description",
                LocalDate.now().plusDays(7), 3);

        testManager1.addTask(testTask1);
        testManager1.addTask(testTask2);

        Task foundTask = testManager1.findTask("Study Java");
        assertEquals("Study Java", foundTask.getTaskTitle());

        foundTask = testManager1.findTask("study java");
        assertEquals("Study Java", foundTask.getTaskTitle());

        foundTask = testManager1.findTask("Nonexistant Task");
        assertNull(foundTask);

        assertSame(testTask1, testManager1.findTask("Study Java"));
    }

    @Test
    void testCompleteTask(){
        TaskManager testTaskManager1 = new TaskManager();
        Task testTask1 = new Task("Study Java", "Review OOP Concepts",
                LocalDate.now().plusDays(7), 3);

        testTaskManager1.addTask(testTask1);

        assertFalse(testTask1.isCompleted());

        testTaskManager1.completeTask("Study Java");

        assertTrue(testTask1.isCompleted());

        assertThrows(IllegalArgumentException.class,
                () -> testTaskManager1.completeTask("Nonexistent Task"));
    }

    @Test
    void testSortByPriority(){
        TaskManager testTaskManager1 = new TaskManager();
        Task testTask1 = new Task("Task 1", "Default",
                LocalDate.now().plusDays(7), 1);
        Task testTask2 = new Task("Task 2", "Default",
                LocalDate.now().plusDays(7), 3);
        Task testTask3 = new Task("Task 3", "Default",
                LocalDate.now().plusDays(7), 2);

        testTaskManager1.addTask(testTask1);
        testTaskManager1.addTask(testTask2);
        testTaskManager1.addTask(testTask3);

        ArrayList<Task> sortedTasks = testTaskManager1.getTasksSortedByPriority();

        assertEquals(3, sortedTasks.get(0).getPriorityLevel());
        assertEquals(2, sortedTasks.get(1).getPriorityLevel());
        assertEquals(1, sortedTasks.get(2).getPriorityLevel());

        // test if sorted returns sorted copy without modifying the original list
        assertEquals(1, testTaskManager1.getAllTasks().get(0).getPriorityLevel());
        assertEquals(3, testTaskManager1.getAllTasks().get(1).getPriorityLevel());
        assertEquals(2, testTaskManager1.getAllTasks().get(2).getPriorityLevel());

    }


    @Test
    void testGetCompletedTasks() {
        TaskManager manager = new TaskManager();

        Task task1 = new Task("Study Java", "Review OOP",
                LocalDate.now().plusDays(7), 3);
        Task task2 = new Task("Buy Groceries", "Buy food",
                LocalDate.now().plusDays(3), 1);
        Task task3 = new Task("Study Math", "Review calculus",
                LocalDate.now().plusDays(5), 2);

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        manager.completeTask("Study Java");
        manager.completeTask("Study Math");

        ArrayList<Task> completed = manager.getCompletedTasks();

        assertEquals(2, completed.size());
        assertTrue(completed.contains(task1));
        assertTrue(completed.contains(task3));
        assertFalse(completed.contains(task2));
    }

    @Test
    void testGetIncompleteTasks() {
        TaskManager manager = new TaskManager();

        Task task1 = new Task("Study Java", "Review OOP",
                LocalDate.now().plusDays(7), 3);
        Task task2 = new Task("Buy Groceries", "Buy food",
                LocalDate.now().plusDays(3), 1);
        Task task3 = new Task("Study Math", "Review calculus",
                LocalDate.now().plusDays(5), 2);

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        manager.completeTask("Study Java");

        ArrayList<Task> incomplete = manager.getIncompleteTasks();

        assertEquals(2, incomplete.size());
        assertTrue(incomplete.contains(task2));
        assertTrue(incomplete.contains(task3));
        assertFalse(incomplete.contains(task1));
    }

    @Test
    void testSortByDueDate() {
        TaskManager manager = new TaskManager();

        LocalDate today = LocalDate.now();

        Task task1 = new Task("Task 1", "Description",
                today.plusDays(10), 2);
        Task task2 = new Task("Task 2", "Description",
                today.plusDays(2), 3);
        Task task3 = new Task("Task 3", "Description",
                today.plusDays(5), 1);

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        ArrayList<Task> sorted = manager.getTasksSortedByDueDate();

        // Earliest due date first
        assertSame(task2, sorted.get(0));
        assertSame(task3, sorted.get(1));
        assertSame(task1, sorted.get(2));

        // Original list remains unchanged
        assertSame(task1, manager.getAllTasks().get(0));
        assertSame(task2, manager.getAllTasks().get(1));
        assertSame(task3, manager.getAllTasks().get(2));
    }

    @Test
    void testGetOverdueTasks() {
        TaskManager manager = new TaskManager();

        LocalDate today = LocalDate.now();

        Task overdue = new Task("Overdue Task", "Description",
                today.minusDays(3), 3);
        Task upcoming = new Task("Upcoming Task", "Description",
                today.plusDays(5), 2);
        Task completedOverdue = new Task("Completed Task", "Description",
                today.minusDays(7), 1);
        Task dueToday = new Task("Due Today", "Description",
                today, 2);

        manager.addTask(overdue);
        manager.addTask(upcoming);
        manager.addTask(completedOverdue);
        manager.addTask(dueToday);

        manager.completeTask("Completed Task");

        ArrayList<Task> overdueTasks = manager.getOverdueTasks();

        assertEquals(1, overdueTasks.size());
        assertSame(overdue, overdueTasks.get(0));
        assertFalse(overdueTasks.contains(upcoming));
        assertFalse(overdueTasks.contains(completedOverdue));
        assertFalse(overdueTasks.contains(dueToday));
    }

    @Test
    void testUpdateTask() {
        TaskManager manager = new TaskManager();

        Task task = new Task("Study Java", "Review OOP",
                LocalDate.now().plusDays(7), 2);

        manager.addTask(task);

        // Update priority
        manager.updateTaskPriority("Study Java", 3);
        assertEquals(3, task.getPriorityLevel());

        // Update due date
        LocalDate newDate = LocalDate.now().plusDays(14);
        manager.updateTaskDueDate("Study Java", newDate);
        assertEquals(newDate, task.getDueDate());

        // Update description
        manager.updateTaskDescription("Study Java", "Review inheritance");
        assertEquals("Review inheritance", task.getTaskDescription());

        // Update title
        manager.updateTaskTitle("Study Java", "Study Advanced Java");
        assertEquals("Study Advanced Java", task.getTaskTitle());

        // Verify task is searchable using its new title
        assertSame(task, manager.findTask("Study Advanced Java"));
        assertNull(manager.findTask("Study Java"));

        // Invalid priority should be rejected
        assertThrows(IllegalArgumentException.class,
                () -> manager.updateTaskPriority("Study Advanced Java", 5));

        assertEquals(3, task.getPriorityLevel());

        // Updating a nonexistent task should fail
        assertThrows(IllegalArgumentException.class,
                () -> manager.updateTaskTitle("Nonexistent Task", "New Title"));
    }


}
