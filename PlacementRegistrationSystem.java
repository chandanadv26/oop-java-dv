

import java.util.ArrayList;
import java.util.HashMap;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();

     
        Student s1 = new Student("1RV23CS001", "Aarav", "CSE", 9.1);
        studentList.add(s1);
        studentMap.put(s1.usn, s1);

        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}

