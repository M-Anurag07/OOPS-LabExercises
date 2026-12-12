import java.util.LinkedList;
import java.util.Scanner;
public class BusRouteManagementLinkedList12a {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
LinkedList<String> stops = new LinkedList<>();
int choice, position;1
System.out.println("4. Remove stop by name");
System.out.println("5. Remove stop by position");
System.out.println("6. Search for a stop");
System.out.println("7. Display all stops");
System.out.println("8. Exit");
System.out.print("Enter your choice: ");
choice = sc.nextInt();
sc.nextLine();
switch (choice) {
 case 1:
System.out.print("Enter stop name: ");
stop = sc.nextLine();
stops.addFirst(stop);
System.out.println("Stop added at beginning.");
 break;
case 2:
System.out.print("Enter stop name: ");
stop = sc.nextLine();
stops.addLast(stop);
System.out.println("Stop added at end.");
break;

case 3:
System.out.print("Enter stop name: ");
stop = sc.nextLine();
System.out.print("Enter position (1 to "+ (stops.size() + 1) + "): ");
position = sc.nextInt();
sc.nextLine();
if (position >= 1 && position <= stops.size() + 1) {
stops.add(position - 1, stop);
System.out.println("Stop added successfully.");
} else {
System.out.println("Invalid position.");
}
                    break;
case 4:System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if (stops.remove(stop)) {
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    position = sc.nextInt();
                    sc.nextLine();

                    if (position >= 1 && position <= stops.size()) {
                        stop = stops.remove(position - 1);
                        System.out.println("Removed stop: " + stop);
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    stop = sc.nextLine();

                    position = stops.indexOf(stop);

                    if (position != -1) {
                        System.out.println("Stop found at position "
                            + (position + 1) + ".");
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;
                    case 7:
                    if (stops.isEmpty()) {
                        System.out.println("No bus stops available.");
                    } else {
System.out.println("Bus Route: " + stops);
}
 break;
case 8:
System.out.println("Exiting Bus Route Management.");
break;
default:
System.out.println("Invalid choice.");
}
} while (choice != 8);
 System.out.println("M Anurag , 1WN25CS125");
sc.close();
        }}