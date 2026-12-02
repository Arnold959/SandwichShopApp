package delicioussandwiches;


public class Chips implements OrderItem {
    private String type;
    //Constructor
    public Chips(String type){
        this.type = type;
    }
    @Override
    public double getPrice() {
        return 1.50;
    }
    @Override
    public String getDescription() {
        return type + " chips";
    }
}