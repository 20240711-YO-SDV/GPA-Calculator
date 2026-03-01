import java.util.ArrayList;
import java.util.Scanner;

class Course {

    String courseName;
    int hours;
    int grade;

    public Course(String courseName, int hours, int grade) {
        this.courseName = courseName;
        this.hours = hours;
        this.grade = grade;
    }

    public double getGradePoint() {
        if (grade >= 90) return 4.0;
        else if (grade >= 80) return 3.0;
        else if (grade >= 70) return 2.0;
        else if (grade >= 60) return 1.0;
        else return 0.0;
    }
}

public class GPAcalc {

    public static void slowPrint(String text, int delay) {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<>();

        slowPrint("------------------------------", 30);
        slowPrint("Welcome to FCAI GPA Calculator!", 50);
        slowPrint("------------------------------\n", 30);

        System.out.println("1) Add Courses & Calculate GPA");
        System.out.println("2) Exit");

        int choice = input.nextInt();

        if (choice == 1) {

            String again;

            do {
                input.nextLine();

                System.out.print("Enter course name: ");
                String name = input.nextLine();

                System.out.print("Enter credit hours: ");
                int hours = input.nextInt();

                System.out.print("Enter course grade (from 0 to 100): ");
                int grade = input.nextInt();

                courses.add(new Course(name, hours, grade));

                System.out.print("Add another course? (yes/no): ");
                again = input.next();

            } while (again.equalsIgnoreCase("yes"));

            
            double totalQualityPoints = 0;
            int totalHours = 0;

            int A = 0, B = 0, C = 0, D = 0, F = 0;

            for (Course c : courses) {

                totalQualityPoints += c.getGradePoint() * c.hours;
                totalHours += c.hours;

                if (c.grade >= 90) A++;
                else if (c.grade >= 80) B++;
                else if (c.grade >= 70) C++;
                else if (c.grade >= 60) D++;
                else F++;
            }

            double gpa = totalQualityPoints / totalHours;
            double percentage = (gpa / 4.0) * 100;

            slowPrint("\n----------- GPA Report -----------", 30);
            System.out.println("Total Credit Hours: " + totalHours);
            System.out.printf("GPA: %.2f\n", gpa);
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("A: " + A);
            System.out.println("B: " + B);
            System.out.println("C: " + C);
            System.out.println("D: " + D);
            System.out.println("F: " + F);

        } else {
            System.out.println("Goodbye!");
        }

        input.close();
    }
}