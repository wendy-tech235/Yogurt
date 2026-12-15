package model;

public class Drizzle extends Topping {

    private int lines;

    public Drizzle(int id, String name, double price, int lines) {
        super(id, name, price);
        this.lines = lines;
    }

    public int getLines() { return lines; }
    public void setLines(int lines) { this.lines = lines; }

    @Override
    public String getUnit() { return "lines"; }

    @Override
    public int getAmount() { return lines; }
}
