public class CalorieCalculatorVisitor implements ActivityVisitor {
    @Override
    public void visit(RunningSession running) {
        double calories = running.getDistance() * 60; // sample formula
        System.out.println("Running: " + calories + " kcal burned");
    }

    @Override
    public void visit(CyclingSession cycling) {
        double calories = cycling.getDistance() * 40; // sample formula
        System.out.println("Cycling: " + calories + " kcal burned");
    }
}
