import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner input = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.print("Enter task name: ");
            String name = input.nextLine();
        }


        manager.addTask(new Task("Сделать ДЗ", "по Java"));
        manager.addTask(new Task("Посмотреть аниме", "Toradora"));

        manager.showAllTasks();

        manager.removeTask("Посмотреть аниме");

        System.out.println("\nПосле удаления:");
        manager.showAllTasks();
    }
}
