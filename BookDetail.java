class Book {
    String title;
    String author;
    double price;
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : $" + price);
        System.out.println("----------------------");
    }
}
public class BookDetail {
    public static void main(String[] args) {
        
        Book book1 = new Book("The Alchemist", "Paulo Coelho", 15.99);
        Book book2 = new Book("Clean Code", "Robert C. Martin", 40.50);

    
        book1.displayDetails();
        book2.displayDetails();
    }
}
