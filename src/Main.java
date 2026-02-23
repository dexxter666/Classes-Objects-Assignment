public class Main{
    public static void main(String [] args){
        Course c = new Course("Proggramming language", "Ms Azhar", 6);
        System.out.println(c);
        AssignmentTask a = new AssignmentTask("Campus life planer", c, 6,2);
        System.out.println(a);
        System.out.println("Is urgent? " + a.isUrgent());
        a.markCompleted();
        System.out.println("After completing: ");
        System.out.println(a);
        System.out.println("Is urgent? " + a.isUrgent());
    }
}