package delicioussandwiches;

public class Meat extends Topping{
    public Meat(String name, boolean extra){
        super(name, extra);
    }
    @Override
    public double getPrice(int size){
        //Multipliers are 1,2, and 3.
        double price = (size/4)*1.00;
        if(isExtra()){
            price += (size/4)*0.50;
        }
        return price;
    }
}