package model;

public class Size {

    private String name;
    private int ounces;
    private int maxToppings;

    public Size(String name, int ounces, int maxToppings) {
        this.name = name;
        this.ounces = ounces;
        this.maxToppings = maxToppings;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getOunces() { return ounces; }
    public void setOunces(int ounces) { this.ounces = ounces; }

    public int getMaxToppings() { return maxToppings; }
    public void setMaxToppings(int maxToppings) { this.maxToppings = maxToppings; }

    @Override
    public String toString() {
        return name + " " + ounces + " oz (up to " + maxToppings + " toppings)";
    }
}
