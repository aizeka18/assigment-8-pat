public class CyclingSession implements FitnessActivity {
    private double distance;
    private int duration;

    public CyclingSession(double distance, int duration) {
        this.distance = distance;
        this.duration = duration;
    }

    public double getDistance() { return distance; }
    public int getDuration() { return duration; }

    @Override
    public void accept(ActivityVisitor visitor) {
        visitor.visit(this);
    }
}
