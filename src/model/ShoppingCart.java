package model;

import java.util.ArrayList;

//TODO: add comments to every function
//allows several yogurts to be added
public class ShoppingCart {

    public static final double TAX_RATE = 0.06;
    public static final String COUPON_CODE = "YOUARECHEAP";

    private static long nextOrderNumber = 1L;

    private final long orderNumber;
    private ArrayList<Yogurt> yogurts;
    private boolean couponApplied;

    public ShoppingCart() {
        orderNumber = nextOrderNumber;
        nextOrderNumber++;
        yogurts = new ArrayList<Yogurt>();
        couponApplied = false;
    }

    public long getOrderNumber() { return orderNumber; }

    //adds and removes a cetian yogurt from the list of You 
    public void addYogurt(Yogurt yogurt) {
        if (yogurt != null) {
            yogurts.add(yogurt);
        }
    }

    public Yogurt removeYogurt(int index) {
        if (index < 0 || index >= yogurts.size()) {
            return null;
        }
        return yogurts.remove(index);
    }

    public Yogurt getYogurt(int index) {
        return yogurts.get(index);
    }

    public int getItemCount() { return yogurts.size(); }

    public boolean isEmpty() { return yogurts.isEmpty(); }

    public boolean applyCoupon(String code) {
        if (code != null && code.trim().equalsIgnoreCase(COUPON_CODE)) {
            couponApplied = true;
            return true;
        }
        return false;
    }

    public boolean hasCoupon() { return couponApplied; }

    public double subtotal() {
        return sumFrom(0);
    }

    //recusion to add all the prices of the yogurts
    private double sumFrom(int index) {
        if (index >= yogurts.size()) {
            return 0.0;
        }
        return yogurts.get(index).totalPrice() + sumFrom(index + 1);
    }

    public int totalToppings() {
        int count = 0;
        for (Yogurt yogurt : yogurts) {
            count += yogurt.getToppingCount();
        }
        return count;
    }

    public int countBySize(String sizeName) {
        int count = 0;
        for (Yogurt yogurt : yogurts) {
            if (yogurt.getSize().getName().equals(sizeName)) {
                count++;
            }
        }
        return count;
    }

    public double discountRate() {
        if (yogurts.isEmpty()) {
            return 0.0;
        }
        boolean bigOrder = yogurts.size() >= 3;
        boolean toppingLover = countBySize("Large") >= 2 && totalToppings() >= 5;

        if (couponApplied && bigOrder) {
            return 0.15;
        } else if (couponApplied) {
            return 0.10;
        } else if (bigOrder || toppingLover) {
            return 0.05;
        }
        return 0.0;
    }

    public double discountAmount() {
        return subtotal() * discountRate();
    }

    public double tax() {
        return (subtotal() - discountAmount()) * TAX_RATE;
    }

    public double total() {
        return subtotal() - discountAmount() + tax();
    }

    public void sortByPriceDescending() {
        for (int i = 0; i < yogurts.size() - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < yogurts.size(); j++) {
                if (yogurts.get(j).totalPrice() > yogurts.get(maxIndex).totalPrice()) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                Yogurt temp = yogurts.get(i);
                yogurts.set(i, yogurts.get(maxIndex));
                yogurts.set(maxIndex, temp);
            }
        }
    }

    public String receipt() {
        String text = "===================================\n";
        for (int i = 0; i < yogurts.size(); i++) {
            Yogurt yogurt = yogurts.get(i);
            text += (i + 1) + ". " + yogurt.getSize().getName() + " " + yogurt.getFlavor().getName()
                    + " (" + yogurt.getSize().getOunces() + " oz)  $" + money(yogurt.basePrice()) + "\n";
            for (int j = 0; j < yogurt.getToppingCount(); j++) {
                Topping topping = yogurt.getTopping(j);
                text += "     + " + topping.describe() + "  $" + money(topping.totalPrice()) + "\n";
            }
            text += "     Item total: $" + money(yogurt.totalPrice()) + "\n";
        }
        text += "------------------------------------\n";
        text += "Subtotal: $" + money(subtotal()) + "\n";
        double rate = discountRate();
        if (rate > 0) {
            text += "Discount - $" + money(discountAmount()) + "\n";
        }
        text += "Tax:      $" + money(tax()) + "\n";
        text += "Total:    $" + money(total()) + "\n";
        return text;
    }

    private static String money(double amount) {
        //.2f means how many decimal places there will show for a float
        return String.format("%.2f", amount);
    }
}
