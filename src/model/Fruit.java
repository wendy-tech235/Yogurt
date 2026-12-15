package model;

public class Fruit extends Topping {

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
}
