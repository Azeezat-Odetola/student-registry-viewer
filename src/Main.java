import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n Welcome to Ultimate Dev.Azeezat Student Registry view..");

        Map<String,String> map = new HashMap<>();
        map.put("20210294001", "Sharon");
        map.put("20210294002", "Bridget");
        map.put("20210294003", "Testimony");
        map.put("20210294004", "Rejoice");
        map.put("20210294005", "Victor");
        map.put("20210294006", "Treasure");
        map.put("20210294007", "Trisha");
        map.put("20210294008", "Goodness");
        map.put("20210294009", "Mercy");
        map.put("20210294010", "Azeezat");

        while (true) {
        System.out.println("""
                
                 ====Main menu====\
                
                 1. Add a new student.\
                
                 2. Remove a student using ID
                 3. Search student by ID:
                 4. View the current registered student.\
              
                 5. Exit\
                """);

        System.out.print("\n What would you like to do?: ");
       int input = scanner.nextInt();
        scanner.nextLine();


    switch (input) {
        case 1:
            System.out.print("Enter the student ID: ");
            String id = scanner.nextLine().trim();
            if (map.containsKey(id)) {
                System.out.println("That ID already exists!");
            } else {
                System.out.print("Enter the student's name: ");
                String name = scanner.nextLine().trim();
                map.put(id, name);
                System.out.println("New student added successfully.\n");
            }
            break;


        case 2:
            System.out.print("Enter the ID of student to remove: ");
            String idToRemove = scanner.nextLine().trim();
            map.remove(idToRemove);
            System.out.println("Student removed successfully.");
            break;

        case 3:
            System.out.print("Enter Student ID to search: ");
            String idToSearch = scanner.nextLine().trim();

            if(map.containsKey(idToSearch)){
                System.out.println("Student Found: " + map.get(idToSearch));
            }else{
                System.out.println("Student not found!");
            }
            break;

        case 4:
            System.out.println("\nViewing Using KeySet: ");
            Set<String> keys = map.keySet();
            for (String key: keys){
                System.out.println("ID: " + key + " NAME: " + map.get(key));
            }
            System.out.println("\nViewing Using EntrySet");
            Set<Map.Entry<String, String>> entries = map.entrySet();
            for (Map.Entry<String, String> entry : entries) {
                System.out.println("ID: " + entry.getKey() + " NAME: " + entry.getValue());
            }
            break;


        case 5:
            System.out.println("Exiting program...Have a nice day!");
            return;

        default:
            System.out.println("Invalid Input.");
          }

        }

    }



}
