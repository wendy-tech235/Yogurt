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


    public String getUnit() {
        return "units";
    }

    public int getAmount() {
        return 1;
    }

    /* Returns the price of this topping: unit price times amount. */
    public double totalPrice() {
        return price * getAmount();
    }

    @Override
    public String toString() {
        // always show the plural unit word, e.g. "cups"
        return name + " $" + String.format("%.2f", price) + "/" + getUnit();
    }
}
