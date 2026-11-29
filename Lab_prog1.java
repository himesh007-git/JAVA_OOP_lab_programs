import java.util.Scanner;

class Student {
    String usn;
    String name;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.next();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter details for Student 1:");
        s1.acceptDetails(sc);

        System.out.println("\nEnter details for Student 2:");
        s2.acceptDetails(sc);

        System.out.println("\n--- Student Information ---");
        s1.displayDetails();
        s2.displayDetails();
        
        sc.close();
    }
}
