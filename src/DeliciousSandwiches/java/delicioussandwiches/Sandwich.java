package delicioussandwiches;

import java.util.ArrayList;

public class Sandwich implements OrderItem {
    private String bread;
    private int size;
    private boolean toasted;
    //Store all toppings for this sandwich
    private ArrayList<Topping> toppings=new ArrayList<>();
    //Constructor
    public Sandwich(String bread, int size) {
        this.bread = bread;
        this.size = size;
    }
    //Set whether the sandwich is toasted
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }
    // Add a topping to the sandwich.
    public void addTopping(Topping topping) {toppings.add(topping);}
    //Calculate the base sandwich price
    private double getBasePrice() {
        if(size==4){
            return 5.50;
        }else if(size==8){
            return 7.00;
        }else {
            return 8.50;
        }
    }
    //Calculate the sandwich price including toppings
    @Override
    public double getPrice() {
        double total = getBasePrice();
        //Each topping calculates its own price
        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }
    //Display the sandwich details.
    @Override
    public String getDescription() {
        String description = size + "\"sandwich on " + bread;
        if (toasted){
            description += " (toasted)";
        } else {
            description += " (not toasted)";
        }
        //Add all selected toppings to the description
        for (Topping topping : toppings) {
            description += "\n - " + topping.getDescription();
        }
        return description;
    }
}
