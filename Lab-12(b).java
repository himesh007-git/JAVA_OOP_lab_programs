import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println();
    }
}

public class Placement {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();

        Scanner sc = new Scanner(System.in);

        // Register students
        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter USN:");
            String usn = sc.next();

            System.out.println("Enter Name:");
            String name = sc.next();

            System.out.println("Enter Branch:");
            String branch = sc.next();

            System.out.println("Enter CGPA:");
            double cgpa = sc.nextDouble();

            Student s = new Student(usn, name, branch, cgpa);

            list.add(s);
            map.put(usn, s);

            System.out.println("Student registered successfully");
        }

        // Search student by USN
        System.out.println("\nEnter USN to search:");
        String search = sc.next();

        if (map.containsKey(search)) {
            System.out.println("Student Found:");
            map.get(search).display();
        } else {
            System.out.println("Student not found");
        }

        // Remove student
        System.out.println("Enter USN to remove:");
        String remove = sc.next();

        if (map.containsKey(remove)) {
            Student s = map.remove(remove);
            list.remove(s);
            System.out.println("Student removed successfully");
        } else {
            System.out.println("Student not found");
        }

        // Display all students using Iterator
        System.out.println("\nAll Registered Students:");

        Iterator<Student> it = list.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            s.display();
        }

        sc.close();
    }
}
