import java.sql.SQLOutput;
import java.util.Scanner;

public class StudentInformation {
    public static void main(String[] args) {

                Scanner input = new
                        Scanner(System.in);
                System.out.print("Enter Full Name: ");
                String fullname =
                        input.nextLine();
                System.out.print("Enter Index Number: ");
                String indexNumber =
                        input.nextLine();
                System.out.print("Enter Age");
                int age = input.nextInt();
                input.nextLine();
                System.out.print("Enter Gender (M)/(F): ");
                char gender =
                        input.nextLine().charAt(0);
                 System.out.println("Enter Department");
                 String department = input.nextLine();
                System.out.print("Enter Level: ");
                int level =  input.nextInt();
                System.out.print("Enter GPA: ");
                double gpa =
                        input.nextDouble();
                String adultStatus;
                if (age >= 18) {
                    adultStatus = "YES";
                } else {
                    adultStatus = "NO";
                }
                String academicClass;
                if (gpa >= 3.5 && gpa >= 4.0) {
                    academicClass = "First Class";
                } else if (gpa >= 2.5) {
                    academicClass = "Second Class Lower";
                } else {
                    academicClass = "Pass";
                }
                System.out.println("=====STUDENT PROFILE====");
                System.out.println("Name: " + fullname);
                System.out.println("Index: " + indexNumber);
                System.out.println("Gender: " + gender);
                System.out.println("Department: " + department);
                System.out.println("Level: " + level);
                System.out.println("GPA: " + gpa);
                System.out.println("AdultStatus: " + adultStatus);
                System.out.println("AcademicClass: " + academicClass);
                System.out.println("===========================");

                input.close();




    }
}
