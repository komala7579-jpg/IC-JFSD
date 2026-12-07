class Product {
    int productId;
    String name;
    double price;
    int quantity;

    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotal() {
        return price * quantity;
    }

    double calculateDiscount() {
        double total = calculateTotal();

        if (quantity >= 10)
            return total * 0.20;

        if (quantity >= 5)
            return total * 0.10;

        return 0;
    }

    double calculateFinalAmount() {
        return calculateTotal() - calculateDiscount();
    }

    void displayBill() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + calculateTotal());
        System.out.println("Discount: " + calculateDiscount());
        System.out.println("Final Amount: " + calculateFinalAmount());
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000, 2);
        Product p2 = new Product(102, "Mouse", 500, 6);
        Product p3 = new Product(103, "Keyboard", 1000, 12);

        p1.displayBill();
        p2.displayBill();
        p3.displayBill();
    }
}