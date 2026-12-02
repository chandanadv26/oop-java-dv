


import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result Status;

    Student(String usn, String name, int marks) {
        USN = usn;
        Name = name;

        Marks = marks;

        if (Marks == -1) {
            Status = Result.ABSENT;
        } else if (Marks >= 40) {
            Status = Result.PASS;
        } else {
            Status = Result.FAIL;
        }
    }

    void display() {
   
        int m = Marks;

        System.out.println("\nStudent Details");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + Status);
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        Student s = new Student(usn, name, marks);
        s.display();

        sc.close();
    }
}

