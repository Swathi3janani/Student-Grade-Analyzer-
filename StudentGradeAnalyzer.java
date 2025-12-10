import java.util.Scanner;

public class StudentGradeAnalyzer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: number of subjects
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int total = 0;

        // Input marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        // Calculate average
        double average = (double) total / n;

        // Determine grade
        char grade;

        if (average >= 90) grade = 'A';
        else if (average >= 80) grade = 'B';
        else if (average >= 70) grade = 'C';
        else if (average >= 60) grade = 'D';
        else grade = 'F';

        // Output
        System.out.println("\n---- Student Grade Report ----");
        System.out.println("Total Marks     : " + total);
        System.out.println("Average Marks   : " + average);
        System.out.println("Grade           : " + grade);
    }
}
