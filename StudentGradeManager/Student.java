package StudentGradeManager;

public class Student {
    private String name;
    private int[] scores;

    public Student(String name, int[] scores) {
        this.name = name;
        this.scores = scores;
    }

    public String getName() {
        return name;
    }

    public int[] getScores() {
        return scores;
    }

    public float calculateAverage() {
        int sum = 0;
        for (int s : scores)
            sum += s;

        return (float) sum / scores.length;
    }

    public String calculateGrade() {
        float avg = calculateAverage();

        if (avg >= 90)
            return "A";
        else if (avg >= 80)
            return "B";
        else if (avg >= 70)
            return "C";
        else if (avg >= 60)
            return "D";
        else
            return "F";
    }
}
