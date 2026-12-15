package model;
public class Flavor {

    private String name;
    private double pricePerOz;

    public Flavor(String name, double pricePerOz) {
        this.name = name;
        this.pricePerOz = pricePerOz;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPricePerOz() { return pricePerOz; }
    public void setPricePerOz(double pricePerOz) { this.pricePerOz = pricePerOz; }

    public double priceFor(int ounces) {
        return pricePerOz * ounces;
    }

    @Override
    public String toString() {
        return name + " $" + String.format("%.2f", pricePerOz) + "/oz";
    }
}
