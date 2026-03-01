
class Student{
    String name;
    int rollNo;
    double marks;
    void details(String name,int rollNo,double marks){
     System.out.println("Name is: " +name+" & roll No is: "+rollNo+" & Marks is: "+marks);
    }
}

public class Stdnt {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.details("Priya",024,81.0);
    }
}
