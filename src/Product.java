public class Product {
    private int id;
    private String name;
    private double price;
    private double discount;

    public Product(int id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public double priceAfterDiscount() {
        return price * (1 - discount / 100.0);
    }

    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        double vat = 5.0 / 100.0;
        return afterDiscount * (1.0 + vat);
    }
}
