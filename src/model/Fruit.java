package model;

public class Fruit extends Topping {

    public static final double DRIED_FEE = 0.25;

    private int cups;
    private boolean isDry;

    public Fruit(int id, String name, double price, int cups, boolean isDry) {
        super(id, name, price);
        this.cups = cups;
        this.isDry = isDry;
    }

    public int getCups() { return cups; }
    public void setCups(int cups) { this.cups = cups; }

    public boolean isDry() { return isDry; }
    public void setDry(boolean isDry) { this.isDry = isDry; }

    @Override
    public String getUnit() { return "cups"; }

    @Override
    public int getAmount() { return cups; }

    @Override
    public double totalPrice() {
        double base = super.totalPrice();
        if (isDry) {
            return base + DRIED_FEE;
        }
        return base;
    }

    @Override
    public String describe() {
        return cups + " cups of " + (isDry ? "dried " : "fresh ") + getName();
    }
}
