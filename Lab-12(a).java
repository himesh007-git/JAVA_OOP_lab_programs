import java.util.LinkedList;
import java.util.Scanner;

class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Specified Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search for a Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    String firstStop = sc.nextLine();
                    route.addFirst(firstStop);
                    System.out.println("'" + firstStop + "' added at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    String lastStop = sc.nextLine();
                    route.addLast(lastStop);
                    System.out.println("'" + lastStop + "' added at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 0 && pos <= route.size()) {
                        System.out.print("Enter bus stop name: ");
                        String midStop = sc.nextLine();
                        route.add(pos, midStop);
                        System.out.println("'" + midStop + "' added at position " + pos + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String remName = sc.nextLine();
                    if (route.remove(remName)) {
                        System.out.println("'" + remName + "' removed successfully.");
                    } else {
                        System.out.println("Bus stop '" + remName + "' not found in the route.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int remPos = sc.nextInt();
                    if (remPos >= 0 && remPos < route.size()) {
                        String removed = route.remove(remPos);
                        System.out.println("'" + removed + "' at position " + remPos + " removed successfully.");
                    } else {
                        System.out.println("Invalid position! Bus stop not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + searchStop + "' found at position " + index + ".");
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The bus route is currently empty.");
                    } else {
                        System.out.println("Bus Route Sequence: " + String.join(" -> ", route));
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
        }
        
    }
}
