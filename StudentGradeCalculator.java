import java.util.Scanner;

public class StudentGradeCalculator {

    public static double calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public static String getGrade(double average) {
        if (average >= 90) return "O  (Outstanding)";
        else if (average >= 75) return "A+ (Excellent)";
        else if (average >= 60) return "A  (Good)";
        else if (average >= 50) return "B  (Average)";
        else if (average >= 35) return "C  (Pass)";
        else return "F  (Fail)";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine();

        System.out.println("\n--- Student Grade Report ---\n");

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();

            int[] marks = new int[subjects];
            for (int j = 0; j < subjects; j++) {
                System.out.print("  Enter marks for Subject " + (j + 1) + ": ");
                marks[j] = sc.nextInt();
            }
            sc.nextLine();

            double average = calculateAverage(marks);
            String grade = getGrade(average);

            System.out.println("\nStudent : " + name);
            System.out.printf("Average : %.2f%n", average);
            System.out.println("Grade   : " + grade);
            System.out.println("----------------------------");
        }

        sc.close();
    }
}
