
class Laptop {
    String brand;
    int ram;      
    double price;

    Laptop(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + "GB");
        System.out.println("Price: $" + price);
    }
}
public class lapi {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("Dell", 16, 850.00);
        laptop1.displayDetails();
    }
}