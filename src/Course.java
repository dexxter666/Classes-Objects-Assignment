class Course {
    String courseName;
    String instructorName;
    int credits;

    public Course(String courseName, String instructorName, int credits) {
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.credits = credits;
    }
    public String getName(){
        return courseName;
    }
    public String getInstructor(){
        return instructorName;
    }
    public int getCredits(){
        return credits;
    }
    @Override public String toString(){
        return "Course {name = " + courseName + ", instructor's name = " +
                instructorName + ", credits = " + credits + "}";
    }
}
