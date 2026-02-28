class Assignment extends PlanItem{
    private Course course;
    Assignment(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours,daysUntilDue);
        this.course = course;
    }
        @Override
        public String toString() {
            return "Assignment { title = " + getTitle() + ", course = " + course.getName()
                    + ", estimated hours = " + getEstimatedHours() + ", days until due = " +
                    getDaysUntilDue() + "}";

        }

        public Course getCourse(){
        return course;
        }

    }

