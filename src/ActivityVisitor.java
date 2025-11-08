public interface ActivityVisitor {
    void visit(RunningSession running);
    void visit(CyclingSession cycling);
}
