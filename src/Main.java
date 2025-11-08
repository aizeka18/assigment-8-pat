import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<FitnessActivity> activities = List.of(
                new RunningSession(5.0, 30),
                new CyclingSession(10.0, 45)
        );

        ActivityVisitor calorieVisitor = new CalorieCalculatorVisitor();
        ActivityVisitor reportVisitor = new ReportVisitor();

        for (FitnessActivity activity : activities) {
            activity.accept(calorieVisitor);
            activity.accept(reportVisitor);
        }
    }
}
