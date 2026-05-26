import java.util.ArrayList;
import java.util.List;

class Order {
    private String orderNumber;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();

    public Order(String orderNumber, String customerName) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
    }

    public String getOrderNumber() { return orderNumber; }
    public String getCustomerName() { return customerName; }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double total() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.total();
        }
        return sum;
    }

    public static class OrderItem {
        private String productName;
        private double unitPrice;
        private int quantity;

        public OrderItem(String productName, double unitPrice, int quantity) {
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public double total() {
            return unitPrice * quantity;
        }
    }
}

record OrderSummary(String orderNumber, String customerName, double totalAmount) {}

public class Zamówieniewsklepie {
    public static void main(String[] args) {
        Order order = new Order("ORD-100", "Anna Kowalska");

        order.addItem(new Order.OrderItem("Klawiatura", 249.99, 1));
        order.addItem(new Order.OrderItem("Mysz", 99.99, 2));

        OrderSummary summary = new OrderSummary(
                order.getOrderNumber(),
                order.getCustomerName(),
                order.total()
        );

        System.out.println(summary);
    }
}