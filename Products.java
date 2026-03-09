public class Products {
    private String name;
    private String Description;
    private Float price;
    private int quantity;
    private float discount;
    private String color;
    // constructor:with no arg:

    public Products() {
        this.name = "hat";
        this.Description = "no description";
        this.price = 0.0f;
        this.quantity = 0;
        this.discount = 0;
    }

    // constructor:with arg (parmetirse):
    public Products(String n, String m, float a, int b, float c) {
        this.name = n;
        this.Description = m;
        this.price = a;
        this.quantity = b;
        this.discount = c;
    }

    /// constructor:with arg (parmetirse):
    public Products(String n, String m, String color) {
        this.name = n;
        this.Description = m;
        this.color = color;
    }

    public void display() {
        System.out.println("name:" + name);
        System.out.println("description:" + Description);
        System.out.println("price :" + price);
        System.out.println("quantity:" + quantity);
        System.out.println("discount :" + discount);
    }
}
/*
 * public class Main {
 * public static void main(String[] args) {
 * Products P1 = new Products();
 * P1.display();
 * Products P2 = new Products("T-shirt", "awsome product ", 12, 13, 16);
 * P2.display();
 * Products P3 = new Products("T-shirtNike", "good product ", "red");
 * P3.display();
 * }
 * }
 */