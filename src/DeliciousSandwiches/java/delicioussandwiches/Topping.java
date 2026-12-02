package delicioussandwiches;
//Parent class for all the toppings
public abstract class Topping{
    private String name;
    private boolean extra;
    //Constructor
    public Topping(String name, boolean extra){
        this.name = name;
        this.extra = extra;
    }
    //Getters
    public String getName() {
        return name;
    }
    public boolean isExtra() {
        return extra;
    }
    //Returning the topping description
    public String getDescription(){
        if(extra){
            return "Extra " + name;
        }
        return name;
    }
    //Each child class calculates its own price
    public abstract double getPrice(int size);
}