package JavaAssignemt;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Students[] students = new Students[3];    // array that store the student
           for (int i=0; i < 3; i++) {           // for loop to get from user the data of 3 students
               System.out.print("Enter name of student " + (i+1) + ": ");
               String name = scanner.next();
               System.out.print("Enter ID: ");
               int id = scanner.nextInt();
               System.out.print("Enter grade for subject 1: ");
               float grade1 = scanner.nextFloat();
               System.out.print("Enter grade for subject 2: ");
               float grade2 = scanner.nextFloat();
               System.out.print("Enter grade for subject 3: ");
               float grade3 = scanner.nextFloat();

               Students student = new Students(grade1,grade2, grade3);  // use defult constractor to get grades
               student.setName(name);                                  // use setter to get name and id
               student.setId(id);

               students[i] = student;
               students[i].displayInfo();

           }
            scanner.close();
    }

}
