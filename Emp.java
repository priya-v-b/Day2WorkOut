class Employee{
    private int salary;
    public int getSalary(){
        System.out.println(salary);
    return salary;
    }
    public void setSalary(int salary){
    this.salary=salary;
    }
}

public class Emp {
    public static void main(String[] args) {
Employee e1=new Employee();
e1.setSalary(100000);
e1.getSalary();
        
    }
}
