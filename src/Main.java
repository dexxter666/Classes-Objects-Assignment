import java.util.ArrayList;
public class Main{
    public static void main(String [] args){
        Course c = new Course("Proggramming language", "Ms Azhar", 6);
        System.out.println(c);
        PlanItem a = new Assignment("Campus life planer", c, 6,2);
        System.out.println(a);
        PlanItem e = new ExamPreparation("Calculus", 8,14);
        PlanItem club = new ClubEvent("Chess", 6,0);
        ArrayList<PlanItem> planner = new ArrayList<>();
        planner.add(a);
        planner.add(e);
        planner.add(club);
        for(PlanItem item : planner){
            System.out.println(item);
            System.out.println("Is urgent? " + item.isUrgent());
        }
        int totalHours = 0;
        for(PlanItem item : planner){
            if(!item.isCompleted()){
                totalHours += item.getEstimatedHours();
            }
        }
        System.out.println("Total remaining hours: " + totalHours);
        PlanItem mostUrgent = null;
        for(PlanItem item:planner){
            if(!item.isCompleted()) {
                if (mostUrgent == null || item.getDaysUntilDue() < mostUrgent.getDaysUntilDue()) {
                    mostUrgent = item;
                }
            }
        }
        System.out.println("Most urgent item: " + mostUrgent);

        a.markCompleted();
        System.out.println("After completing: ");
        System.out.println(a);
        System.out.println("Is urgent? " + a.isUrgent());
    }
}