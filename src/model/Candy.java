package model;

public class Candy extends Topping {

    private int pieces;

    public Candy(int id, String name, double price, int pieces) {
        super(id, name, price);
        this.pieces = pieces;
    }

    public int getPieces() { return pieces; }
    public void setPieces(int pieces) { this.pieces = pieces; }

    @Override
    public String getUnit() { return "pieces"; }

    @Override
    public int getAmount() { return pieces; }
}
