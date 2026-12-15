package model;
public class Topping {

    private String name;
    private double price;
    private int id;

    public Topping(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    //overrided classes
    public String getUnit() { return "units"; }

    public int getAmount() { return 1; }

    //returns the price of this topping and unit price times amount as default
    public double totalPrice() {
        return price * getAmount();
    }
    
    public String describe() {
        return getAmount() + " " + getUnit() + " of " + name;
    }

    @Override
    public String toString() {
        return name + " $" + String.format("%.2f", price) + "/" + getUnit();
    }
}
