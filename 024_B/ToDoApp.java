import java.util.ArrayList;
import java.util.Scanner;

class Task {
    int id;
    String description;

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public String toString() {
        return id + ". " + description;
    }
}

public class ToDoApp {
    static ArrayList<Task> tasks = new ArrayList<>();
    static int taskId = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- To-Do List Menu ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addTask(sc);
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask(sc);
                    break;
                case 4:
                    deleteTask(sc);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }

    static void addTask(Scanner sc) {
        System.out.print("Enter task description: ");
        String desc = sc.nextLine();
        tasks.add(new Task(taskId++, desc));
        System.out.println("Task added successfully!");
    }

    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nYour Tasks:");
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    static void updateTask(Scanner sc) {
        viewTasks();
        System.out.print("Enter task ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Task t : tasks) {
            if (t.id == id) {
                System.out.print("Enter new description: ");
                t.description = sc.nextLine();
                System.out.println("Task updated!");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    static void deleteTask(Scanner sc) {
        viewTasks();
        System.out.print("Enter task ID to delete: ");
        int id = sc.nextInt();

        for (Task t : tasks) {
            if (t.id == id) {
                tasks.remove(t);
                System.out.println("Task deleted!");
                return;
            }
        }
        System.out.println("Task not found.");
    }
}
