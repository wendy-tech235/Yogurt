package model;
public class Flavor {

    private String name;
    private double pricePerOz;
    private boolean fruit;

    public Flavor(String name, double pricePerOz, boolean fruit) {
        this.name = name;
        this.pricePerOz = pricePerOz;
        this.fruit = fruit;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPricePerOz() { return pricePerOz; }
    public void setPricePerOz(double pricePerOz) { this.pricePerOz = pricePerOz; }

    public boolean isFruit() { return fruit; }
    public void setFruit(boolean fruit) { this.fruit = fruit; }

    public double priceFor(int ounces) {
        return pricePerOz * ounces;
    }

    @Override
    public String toString() {
        return name + " $" + String.format("%.2f", pricePerOz) + "/oz"
                + (fruit ? " (fruit flavor)" : "");
    }
}
