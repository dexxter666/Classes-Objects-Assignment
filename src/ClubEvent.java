class ClubEvent extends PlanItem {

    public ClubEvent(String title, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
    }
    @Override
    public boolean isUrgent() {
        return getDaysUntilDue() == 0 && !isCompleted();
    }

    @Override
    public String toString() {
        return "ClubEvent {title='" + getTitle() +
                "', hours=" + getEstimatedHours() +
                ", happensIn=" + getDaysUntilDue() +
                ", completed=" + isCompleted() +
                " }";
    }
}
