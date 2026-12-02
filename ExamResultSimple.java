import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks; 
    Result resultStatus;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        
        this.marks = marks; 
        
        if (this.marks == -1) {
            this.resultStatus = Result.ABSENT;
        } else if (this.marks >= 40) {
            this.resultStatus = Result.PASS;
        } else {
            this.resultStatus = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n--- Student Result ---");
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        
        System.out.println("Marks  : " + (marks == -1 ? "Absent" : marks));
        System.out.println("Status : " + resultStatus);
    }
}

public class ExamResultSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int inputMarks = sc.nextInt();

        Student s = new Student(usn, name, inputMarks);
        s.display();

        sc.close();
    }
}

    