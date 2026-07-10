// Task-2 Calculator
import java.util.Scanner;
public class Task_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        int subjects = sc.nextInt();
        int totalMarks = 0;
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks for Subject " + i + " : ");
            int marks = sc.nextInt();

            totalMarks = totalMarks + marks;
        }

        double average = (double) totalMarks / subjects;

        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else if (average >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);
        sc.close();
    }
}