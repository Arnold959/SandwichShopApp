package delicioussandwiches;

public class Drink implements OrderItem {
    private String size;
    private String flavor;
    //Constructor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }
    //Calculate the price based on the drink size
    @Override
    public double getPrice() {
        if(size.equalsIgnoreCase("Small")){
            return 2.00;
        }else if (size.equalsIgnoreCase("Medium")){
            return 2.50;
        }else{
            return 3.00;
        }
    }
    //Return drink details
    @Override
    public String getDescription() {
        return size +" "+flavor+" drink";
    }
}
//Add drink sizes and pricing