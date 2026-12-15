package model;

public class Size {

    private String name;
    private int ounces;

    public Size(String name, int ounces, String imageName) {
        this.name = name;
        this.ounces = ounces;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getOunces() { return ounces; }
    public void setOunces(int ounces) { this.ounces = ounces; }

    @Override
    public String toString() {
        return name + " " + ounces + " oz";
    }
}
