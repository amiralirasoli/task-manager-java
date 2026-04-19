
package taskmanager;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        while(true){
            System.out.println("\n====Task Manager ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");
            System.out.println("choose an option: ");
            int choice = scanner.nextInt();
            scanner .nextLine();
            switch (choice){
                case 1: System.out.println("Enter a new task: ");
                String task = scanner.nextLine();
                tasks.add(task);
                System.out.println("Task added successfully!");
                break;
                case 2:if (tasks.isEmpty()){
                    System.out.println("No tasks available.");
                    
                }else{
                    System.out.println("\nYOur Tasks:");
                    for (int i=0; i < tasks.size(); i++){
                        System.out.println((i + 1) + "." + tasks.get(i));
                        
                    }
                
            }
                break;
                case 3:
                    System.out.print("Enter task number to delete: ");
                    int index = scanner.nextInt();
                    if (index > 0 && index <= tasks.size()){
                    tasks.remove(index - 1);
                    System.out.println("Task deleted.");
        }else{
                System.out.println("Invalid task number.");
                }
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    
}
        
