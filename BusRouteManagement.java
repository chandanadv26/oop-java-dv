

import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add bus stop at the beginning");
            System.out.println("2. Add bus stop at the end");
            System.out.println("3. Add bus stop at a specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete bus route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Bus stop added at the beginning.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Bus stop added at the end.");
                    break;

                case 3:
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 0 && pos <= route.size()) {
                        System.out.print("Enter bus stop name: ");
                        route.add(pos, sc.nextLine());
                        System.out.println("Bus stop added at position " + pos + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String stopName = sc.nextLine();
                    if (route.remove(stopName)) {
                        System.out.println("Bus stop '" + stopName + "' removed successfully.");
                    } else {
                        System.out.println("Bus stop '" + stopName + "' not found in the route.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int remPos = sc.nextInt();
                    if (remPos >= 0 && remPos < route.size()) {
                        String removed = route.remove(remPos);
                        System.out.println("Removed bus stop: " + removed);
                    } else {
                        System.out.println("Bus stop at position " + remPos + " not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + searchStop + "' found at stop index: " + index);
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The bus route is currently empty.");
                    } else {
                        System.out.println("Bus Route Order: " + String.join(" -> ", route));
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}

