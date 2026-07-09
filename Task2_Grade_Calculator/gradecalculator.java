import java.util.Scanner;
 
/**
 * Student Grade Calculator
 * -------------------------
 * - Takes marks (out of 100) for each subject.
 * - Calculates total marks and average percentage.
 * - Assigns a grade based on the average.
 * - Displays total marks, average percentage, and grade.
 */
public class GradeCalculator {
 
    private static final Scanner scanner = new Scanner(System.in);
 
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("        STUDENT GRADE CALCULATOR");
        System.out.println("========================================");
 
        int numSubjects = getIntInput("Enter number of subjects: ", 1, Integer.MAX_VALUE);
 
        double[] marks = new double[numSubjects];
        double totalMarks = 0;
 
        for (int i = 0; i < numSubjects; i++) {
            double m = getDoubleInput("Enter marks obtained in subject " + (i + 1) + " (out of 100): ", 0, 100);
            marks[i] = m;
            totalMarks += m;
        }
 
        double average = totalMarks / numSubjects;
        String grade = calculateGrade(average);
 
        System.out.println("\n========================================");
        System.out.println("                RESULTS");
        System.out.println("========================================");
        System.out.printf("Total Marks       : %.2f / %d%n", totalMarks, numSubjects * 100);
        System.out.printf("Average Percentage: %.2f%%%n", average);
        System.out.println("Grade             : " + grade);
    }
 
    /** Assigns a letter grade based on average percentage. */
    private static String calculateGrade(double average) {
        if (average >= 90) {
            return "A+ (Outstanding)";
        } else if (average >= 80) {
            return "A (Excellent)";
        } else if (average >= 70) {
            return "B (Very Good)";
        } else if (average >= 60) {
            return "C (Good)";
        } else if (average >= 50) {
            return "D (Pass)";
        } else if (average >= 40) {
            return "E (Marginal Pass)";
        } else {
            return "F (Fail)";
        }
    }
 
    /** Keeps asking until the user types a valid integer within [min, max]. */
    private static int getIntInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < min || value > max) {
                    System.out.println("Please enter a value between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
 
    /** Keeps asking until the user types a valid decimal number within [min, max]. */
    private static double getDoubleInput(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(raw);
                if (value < min || value > max) {
                    System.out.println("Please enter a value between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}