import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int numberOfSubjects;
        int totalMarks = 0;
        double averagePercentage;
        char grade;

        System.out.println("   STUDENT GRADE CALCULATOR");
        // Ask user for number of subjects
        System.out.print("Enter number of subjects: ");
        numberOfSubjects = input.nextInt();
        // Arrays for subject names and marks
        String[] subjectNames = new String[numberOfSubjects];
        int[] marks = new int[numberOfSubjects];
        // Input subject names and marks
        for (int i = 0; i < numberOfSubjects; i++) {
            input.nextLine();
            // Subject name
            System.out.print("\nEnter name of Subject " + (i + 1) + ": ");
            subjectNames[i] = input.nextLine();
            // Subject marks
            System.out.print("Enter marks for " + subjectNames[i] + ": ");
            marks[i] = input.nextInt();
            // Validate marks
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid input! Marks must be between 0 and 100.");
                System.out.print("Re-enter marks for " + subjectNames[i] + ": ");
                marks[i] = input.nextInt();
            }
            totalMarks += marks[i];
        }
        // Calculate average
        averagePercentage = (double) totalMarks / numberOfSubjects;
        // Determine grade
        if (averagePercentage >= 90) {
            grade = 'A';
        }
        else if (averagePercentage >= 80) {
            grade = 'B';
        }
        else if (averagePercentage >= 70) {
            grade = 'C';
        }
        else if (averagePercentage >= 60) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }
        // Display results
        System.out.println("\nRESULTS");
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.println(subjectNames[i] + ": " + marks[i]);
        }
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Percentage: " + averagePercentage + "%");
        System.out.println("Grade: " + grade);
        // Pass or fail
        if (grade == 'F') {
            System.out.println("Status: FAIL");
        }
        else {
            System.out.println("Status: PASS");
        }
     input.close();
    }
}