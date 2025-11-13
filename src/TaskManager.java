import java.util.ArrayList;

public class TaskManager implements TaskAction {
    private ArrayList<Task> tasks = new ArrayList<>();

    @Override
    public void addTask(Task task) {
        tasks.add(task);
    }

    @Override
    public void removeTask(String name) {
        tasks.removeIf(t -> t.getName().equalsIgnoreCase(name));
    }

    @Override
    public void showAllTasks() {
        if (tasks.isEmpty())
            System.out.println("There are no tasks");
        else
            tasks.forEach(System.out::println);
    }

    public void showCompleted() {
        tasks.stream()
                .filter(Task::isCompleted)
                .forEach(System.out::println);
    }
}
