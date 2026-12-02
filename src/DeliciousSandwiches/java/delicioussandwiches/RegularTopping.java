package delicioussandwiches;

public class RegularTopping extends Topping {
    private String category;
    //Constructor
    public RegularTopping(String category, String name,boolean extra) {
        super(name, extra);
        this.category = category;
    }
    @Override
    public double getPrice(int size){
        //Regular Toppings are free
        return 0.0;
    }
    @Override
    public String getDescription() {
        return category +": "+super.getDescription();
    }
}
//Add included toppings sauces and sides