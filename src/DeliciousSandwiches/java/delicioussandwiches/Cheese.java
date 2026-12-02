package delicioussandwiches;

public class Cheese extends Topping {
    //Inherit the properties from Topping.
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }
    @Override
    public double getPrice(int size){
        //Calculate the cheese price based on size
        double price =(size/4)*0.75;
        //Add extra cheese charge
        if(isExtra()){
            price += (size/4)*0.30;
        }
        return price;
    }
}
