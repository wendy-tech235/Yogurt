package model;

import java.util.ArrayList;

//super class containing the elements of a Yogurt
public class Yogurt {

    private Size size;
    private Flavor flavor;
    private ArrayList<Topping> toppings;

    public Yogurt(Size size, Flavor flavor) {
        this.size = size;
        this.flavor = flavor;
        this.toppings = new ArrayList<Topping>();
    }

    //default getter and setter size 
    public Size getSize() { return size; }
    public void setSize(Size size) { this.size = size; }

    //getters and setters for yogurt elements
    public Flavor getFlavor() { return flavor; }
    public void setFlavor(Flavor flavor) { this.flavor = flavor; }

    //gets how many topping types ar ein the yogurt
    public int getToppingCount() { return toppings.size(); }

    public Topping getTopping(int index) { return toppings.get(index);  }

    public boolean canAddTopping() {
        return toppings.size() < size.getMaxToppings();
    }

    //adds and removes toppings based on if its full, or if there is nothing to remove
    public boolean addTopping(Topping topping) {
        if (topping == null || !canAddTopping()) {
            return false;
        }
        toppings.add(topping);
        return true;
    }

    public Topping removeTopping(int index) {
        if (index < 0 || index >= toppings.size()) {
            return null;
        }
        return toppings.remove(index);
    }

    //cost of the yogurt without the extra things
    public double basePrice() {
        return flavor.priceFor(size.getOunces());
    }

    //costs of topping: by itself or all of it
    public double toppingsPrice() {
        return sumToppings(0);
    }

    private double sumToppings(int index) {
        if (index >= toppings.size()) {
            return 0.0;
        }
        return toppings.get(index).totalPrice() + sumToppings(index + 1);
    }

    //gets the full yogurt price
    public double totalPrice() {
        return basePrice() + toppingsPrice();
    }

    @Override
    public String toString() {
        int count = toppings.size();
        return size.getName() + " " + flavor.getName() + " with " + count
                + (count == 1 ? " topping" : " toppings")
                + " - $" + String.format("%.2f", totalPrice());
    }
}
