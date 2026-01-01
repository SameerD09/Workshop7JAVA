package TASK1;

public class GradeCalculator {

    public double calculateAverage(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.length;
    }
}