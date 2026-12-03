package delicioussandwiches;

import java.util.ArrayList;
import java.util.Locale;

public class Order {
    //Store sandwiches, drinks and chips in one list
    private ArrayList<OrderItem> items = new ArrayList<>();

    //Add an Item to the order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    //Check whether the order is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    //Calculate the total cost of the order
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    //Generate the complete order summary
    public String getOrderDetails() {
        String details = "====DELI SANDWICHES===\n";
        if (isEmpty()) {
            details += "No Items!\n";
        }

    //Display each item and its price
    for(
    OrderItem item :items)

    {
        details += item.getDescription() + "\n";
        details += String.format(
                Locale.US, " Price:$%.2f%n",
                item.getPrice());
    }

    details +=String.format(Locale.US,"Total: $%.2f%n",

    getTotal());
    return details;

    }
}
