public class ReportVisitor implements ActivityVisitor {
    @Override
    public void visit(RunningSession running) {
        System.out.println("Running: " + running.getDistance() + " km in " + running.getDuration() + " min");
    }

    @Override
    public void visit(CyclingSession cycling) {
        System.out.println("Cycling: " + cycling.getDistance() + " km in " + cycling.getDuration() + " min");
    }
}
