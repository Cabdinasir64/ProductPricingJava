public class Main {
    public static void main(String[] args) {

        Product p1 = new Product(1, "Laptop", 1000, 12.5);
        Product p2 = new Product(2, "Smartphone", 500, 30);

        printProductInfo(p1);
        printProductInfo(p2);
    }

    private static void printProductInfo(Product p) {
        System.out.println("Product: " + p.getName());
        System.out.println("Original price: $" + p.getPrice());
        double afterDiscount = p.priceAfterDiscount();
        System.out.println("Price after discount: $" + afterDiscount);
        double finalPrice = p.finalPrice();
        System.out.println("Final price with VAT: $" + finalPrice);
        System.out.println("------------------------------");
    }
}
