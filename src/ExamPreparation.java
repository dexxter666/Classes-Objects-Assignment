class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
    }

    // Different urgency rule (example): urgent if exam is within 5 days
    @Override
    public boolean isUrgent() {
        return getDaysUntilDue() <= 5 && !isCompleted();
    }

    @Override
    public String toString() {
        return "ExamPreparation {title='" + getTitle() +
                "', estHours=" + getEstimatedHours() +
                ", examIn=" + getDaysUntilDue() +
                ", completed=" + isCompleted() +
                " }";
    }
}
