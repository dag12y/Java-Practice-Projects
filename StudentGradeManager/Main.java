package StudentGradeManager;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Dagm", new int[] { 90, 30, 90, 70 }));
        students.add(new Student("Abel", new int[] { 80, 75, 85, 90 }));
        students.add(new Student("Marta", new int[] { 60, 55, 50, 65 }));

        float totalAvg = 0;

        System.out.println("===== CLASS REPORT =====\n");

        for (Student s : students) {

            float avg = s.calculateAverage();

            System.out.println("Name: " + s.getName());
            System.out.println("Scores: " + Arrays.toString(s.getScores()));
            System.out.println("Average: " + avg);
            System.out.println("Grade: " + s.calculateGrade());
            System.out.println("---------------------------");

            totalAvg += avg;
        }

        float classAverage = totalAvg / students.size();

        System.out.println("\nClass Average: " + classAverage);
    }
}
