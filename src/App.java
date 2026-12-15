import java.util.Scanner;

import data.Menu;
import model.Candy;
import model.Drizzle;
import model.Flavor;
import model.Fruit;
import model.Size;
import model.Topping;

public class App {
    private Scanner input = new Scanner(System.in);

    public void welcome(){
        System.out.println("Welcome to Frozen Yogurt Cafe");
        System.out.println();
    }

    public Size showSize(){
        System.out.println("Please choose a cup size:");
        for (int i = 0; i < Menu.SIZES.length; i++) {
            System.out.println("  " + (i + 1) + ". " + Menu.SIZES[i]);
        }

        while (true) {
            System.out.print("Enter 1-" + Menu.SIZES.length + ": ");
            String line = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= Menu.SIZES.length) {
                    Size picked = Menu.SIZES[choice - 1];
                    System.out.println("You picked " + picked.getName() + " ("
                            + picked.getOunces() + " oz of flavor max).\n");
                    return picked;
                }
            } catch (NumberFormatException e) {
                 System.out.println("How is that even possible??");
            }
            System.out.println("Sorry, that is not a valid choice. Learn to read. Please try again.");
        }
    }

    public Flavor chooseFlavor(Size size){
        System.out.println("Please choose a flavor (priced per oz):");
        for (int i = 0; i < Menu.FLAVORS.length; i++) {
            Flavor f = Menu.FLAVORS[i];
            System.out.println("  " + (i + 1) + ". " + f
                    + "  -> full " + size.getName() + " cup: $"
                    + String.format("%.2f", f.priceFor(size.getOunces())));
        }

        while (true) {
            System.out.print("Enter 1-" + Menu.FLAVORS.length + ": ");
            String line = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= Menu.FLAVORS.length) {
                    Flavor picked = Menu.FLAVORS[choice - 1];
                    System.out.println("You picked " + picked.getName() + " at $"
                            + String.format("%.2f", picked.getPricePerOz()) + " per oz.\n");
                    return picked;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
            System.out.println("Sorry, that is not a valid choice. Please try again.");
        }
    }

    private int readNumber(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + "): ");
            String line = input.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
            System.out.println("Sorry, that is not a valid choice. Please try again.");
        }
    }

    private int pickTopping(String kind, Topping[] toppings) {
        System.out.println("Please choose a " + kind + " topping:");
        System.out.println("  0. No " + kind + ", thanks");
        for (int i = 0; i < toppings.length; i++) {
            System.out.println("  " + (i + 1) + ". " + toppings[i]);
        }
        int choice = readNumber("Enter a number", 0, toppings.length);
        return choice - 1;
    }

    public Fruit chooseFruit() {
        int index = pickTopping("fruit", Menu.FRUITS);
        if (index < 0) {
            System.out.println("No fruit topping.\n");
            return null;
        }
        Fruit item = Menu.FRUITS[index];
        int cups = readNumber("How many cups of " + item.getName() + "?", 1, 3);
        System.out.print("Would you like it dried? (y/n): ");
        boolean dry = input.nextLine().trim().toLowerCase().startsWith("y");

        Fruit picked = new Fruit(item.getId(), item.getName(), item.getPrice(), cups, dry);
        System.out.println("You picked " + cups + " cups of " + (dry ? "dried " : "fresh ")
                + picked.getName() + " for $" + String.format("%.2f", picked.totalPrice()) + ".\n");
        return picked;
    }

    public Candy chooseCandy() {
        int index = pickTopping("candy", Menu.CANDIES);
        if (index < 0) {
            System.out.println("No candy topping.\n");
            return null;
        }
        Candy item = Menu.CANDIES[index];
        int pieces = readNumber("How many pieces of " + item.getName() + "?", 1, 50);

        Candy picked = new Candy(item.getId(), item.getName(), item.getPrice(), pieces);
        System.out.println("You picked " + pieces + " pieces of " + picked.getName()
                + " for $" + String.format("%.2f", picked.totalPrice()) + ".\n");
        return picked;
    }

    public Drizzle chooseDrizzle() {
        int index = pickTopping("drizzle", Menu.DRIZZLES);
        if (index < 0) {
            System.out.println("No drizzle topping.\n");
            return null;
        }
        Drizzle item = Menu.DRIZZLES[index];
        int lines = readNumber("How many lines of " + item.getName() + "?", 1, 10);

        Drizzle picked = new Drizzle(item.getId(), item.getName(), item.getPrice(), lines);
        System.out.println("You picked " + lines + " lines of " + picked.getName()
                + " for $" + String.format("%.2f", picked.totalPrice()) + ".\n");
        return picked;
    }
    private static final double TAX_RATE = 0.06;

    public double calculateTotal(Size size, Flavor flavor, Fruit fruit, Candy candy, Drizzle drizzle) {
        double subtotal = flavor.priceFor(size.getOunces());
        if (fruit != null) {
            subtotal += fruit.totalPrice();
        }
        if (candy != null) {
            subtotal += candy.totalPrice();
        }
        if (drizzle != null) {
            subtotal += drizzle.totalPrice();
        }

        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Tax: $" + String.format("%.2f", tax));
        System.out.println("Total:    $" + String.format("%.2f", total));
        return total;
    }

    public static void main(String[] args) {
        App app = new App();
        app.welcome();
        Size size = app.showSize();
        Flavor flavor = app.chooseFlavor(size);
        Fruit fruit = app.chooseFruit();
        Candy candy = app.chooseCandy();
        Drizzle drizzle = app.chooseDrizzle();
        app.calculateTotal(size, flavor, fruit, candy, drizzle);
    }
}
