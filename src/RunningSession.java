public class RunningSession implements FitnessActivity {
    private double distance; // in km
    private int duration;    // in minutes

    public RunningSession(double distance, int duration) {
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
