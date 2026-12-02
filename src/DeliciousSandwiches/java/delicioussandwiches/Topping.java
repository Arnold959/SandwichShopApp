package delicioussandwiches;

public abstract class Topping{
    private String name;
    private boolean extra;
    public Topping(String name, boolean extra){
        this.name = name;
        this.extra = extra;
    }
    public String getName() {
        return name;
    }
    public boolean isExtra() {
        return extra;
    }
    public String getDescription(){
        if(extra){
            return "Extra " + name;
        }
        return name;
    }
    //Each child class calculates its own price
    public abstract double getPrice(int size);
}