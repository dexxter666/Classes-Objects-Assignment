public class PlanItem {
    private String title;
    private int estimatedHours;
    private int dayUntilDue;
    private boolean completed;
    public PlanItem(String title, int estimatedHours, int dayUntilDue){
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.dayUntilDue = dayUntilDue;
        this.completed = false;
    }
    public String getTitle(){
        return title;
    }
    public int getEstimatedHours(){
        return estimatedHours;
    }
    public int getDaysUntilDue(){
        return dayUntilDue;
    }
    public boolean isCompleted(){
        return completed;
    }
    public void markCompleted(){
        completed = true;
    }
    public boolean isUrgent(){
        return dayUntilDue <= 2 && !completed;
    }
    @Override
    public String toString(){
        return "PlanItem { title = " + title + ", estHours = " + estimatedHours +
        ", dueIn = " + dayUntilDue + ", completed = " + completed + " }";
    }
}
