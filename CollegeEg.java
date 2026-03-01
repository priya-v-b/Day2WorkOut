    
class College {
    private String collegeName;
    private int totalStudents;

    College(String collegeName, int totalStudents) {
        this.collegeName = collegeName;
        this.totalStudents = totalStudents;
    }
    public String getCollegeName() {
        return collegeName;
    }

    public int getTotalStudents() {
        return totalStudents;
    }
}
public class CollegeEg {
    public static void main(String[] args) {
        College college = new College("Tontadarya College", 1200);

        System.out.println("College Name: " + college.getCollegeName());
        System.out.println("Total Students: " + college.getTotalStudents());
    }
}
