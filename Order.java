
public class Order {

    int orderNumber;
    String drinkName;
    String size;
    String milk;
    double total;
    String status;

    public Order(int orderNumber, String drinkName,
                 String size, String milk, double total) {

        this.orderNumber = orderNumber;
        this.drinkName = drinkName;
        this.size = size;
        this.milk = milk;
        this.total = total;
        this.status = "Pending";
    }

    public void updateStatus(String newStatus) {
        status = newStatus;
    }
}

