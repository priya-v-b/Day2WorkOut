
class Personn {
    private int age;
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }

    // Getter
    public int getAge() {
        return age;
    }
}
public class Person {
    public static void main(String[] args) {
        Personn p = new Personn();
        
        p.setAge(25);
        System.out.println("Age: " + p.getAge());

        p.setAge(-5);   
    }
}