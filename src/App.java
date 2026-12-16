import java.util.Scanner;

import data.Menu;
import model.Candy;
import model.Drizzle;
import model.Flavor;
import model.Fruit;
import model.ShoppingCart;
import model.Size;
import model.Topping;
import model.Yogurt;

public class App {
    private Scanner scanner = new Scanner(System.in);
    private ShoppingCart cart = new ShoppingCart();

    //starting prompt 
    public void welcome() {
        System.out.println("Welcome to Frozen Yogurt Cafe");
        System.out.println();
    }

    public String getInput(){
        return scanner.nextLine().trim();
    }

    //lets the user choose an option from the main menu
    public void run() {
        welcome();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readNumber("Choose an option", 0, 6);
            System.out.println();
            if (choice == 1) {
                addYogurt();
            } else if (choice == 2) {
                removeYogurt();
            } else if (choice == 3) {
                viewCart();
            } else if (choice == 4) {
                Menu.printFullMenu();
            } else if (choice == 5) {
                enterCoupon();
            } else if (choice == 6) {
                running = !checkout();
            } else if (cart.isEmpty()) {
                System.out.println("Good bye!");
                running = false;
            }
        }
    }

    //prints main menu options
    private void printMainMenu() {
        System.out.println("===== Main Menu (" + cart.getItemCount() + " in cart) =====");
        System.out.println("  1. Add a yogurt");
        System.out.println("  2. Remove a yogurt");
        System.out.println("  3. View cart");
        System.out.println("  4. View full menu");
        System.out.println("  5. Enter a coupon code");
        System.out.println("  6. Checkout");
        System.out.println("  0. Quit");
    }

    //function that checks if the user is able to enter a number, by check if its between min and max
    //reprompts it if its not a valid number, or if its even a number at all
    private int readNumber(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + "): ");
            String line = getInput();
            try {
                int number = Integer.parseInt(line); 
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Please learn to read.");
            }
            System.out.println("That is not valid!");
        }
    }

    //function that allows user to type yes or no (y/n), and for yes returns true and no returns false
    //repromts if its not y or n
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String line = getInput();
            if (line.length() > 0) {
                char answer = Character.toLowerCase(line.charAt(0));
                if (answer == 'y') {
                    return true;
                } else if (answer == 'n') {
                    return false;
                }
            }
            System.out.println("Please type y or n.");
        }
    }

    //lets the user choose a size between 1-3, small, meduim, and large and prints what the user choose with returning the picked size
    public Size chooseSize() {
        System.out.println("Choose a cup size:");
        for (int i = 0; i < Menu.SIZES.length; i++) {
            System.out.println("  " + (i + 1) + ". " + Menu.SIZES[i]);
        }
        Size picked = Menu.SIZES[readNumber("Enter a size", 1, Menu.SIZES.length) - 1];
        System.out.println("You picked " + picked.getName() + " (" + picked.getOunces() + " oz).\n");
        return picked;
    }

    //lets the user choose a flavor between 1-5, corresponding to a flavor prints what the user choose with returning the picked flavor
    //Inputs size to calculate price and how much the cup can hold
    public Flavor chooseFlavor(Size size) {
        System.out.println("Choose a flavor (priced per oz):");
        for (int i = 0; i < Menu.FLAVORS.length; i++) {
            Flavor f = Menu.FLAVORS[i];
            System.out.println("  " + (i + 1) + ". " + f
                    + "  -> " + size.getName() + " cup: $"
                    + String.format("%.2f", f.priceFor(size.getOunces())));
        }

        while (true) {
            System.out.print("Enter 1-" + Menu.FLAVORS.length + " or type a flavor name: ");
            String line = getInput();
            Flavor picked = null;
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= Menu.FLAVORS.length) {
                    picked = Menu.FLAVORS[choice - 1];
                }
            } catch (NumberFormatException e) {
                picked = Menu.findFlavor(line);
            }
            if (picked != null) {
                System.out.println("You picked " + picked.getName() + " at $"
                        + String.format("%.2f", picked.getPricePerOz()) + " per oz.\n");
                return picked;
            }
            System.out.println("We don't have a secret menu, please try again");
        }
    }

    //lets user pick a topping from number corresponding to the topping
    //has a limit which is the amount of toppings types the menu has
    private int pickTopping(String kind, Topping[] toppings) {
        System.out.println("Please choose a " + kind + " topping:");
        System.out.println("  0. Go back");
        for (int i = 0; i < toppings.length; i++) {
            System.out.println("  " + (i + 1) + ". " + toppings[i]);
        }
        int choice = readNumber("Enter a number", 0, toppings.length);
        return choice - 1;
    }

    //lets user pick a fruit and how much they want in cups and returns the Fruit object
    //asks user if they want dried fruit and adds a small fee
    public Fruit chooseFruit() {
        int index = pickTopping("fruit", Menu.FRUITS);
        if (index < 0) {
            return null;
        }
        Fruit item = Menu.FRUITS[index];
        int cups = readNumber("How many cups of " + item.getName() + "?", 1, 3);
        boolean dry = readYesNo("Would you like it dried for $"
                + String.format("%.2f", Fruit.DRIED_FEE) + " extra?");
        return new Fruit(item.getId(), item.getName(), item.getPrice(), cups, dry);
    }

    //lets user pick a candy and how much they want in pieces and returns the Candy object
    public Candy chooseCandy() {
        int index = pickTopping("candy", Menu.CANDIES);
        if (index < 0) {
            return null;
        }
        Candy item = Menu.CANDIES[index];
        int pieces = readNumber("How many pieces of " + item.getName() + "?", 1, 50);
        return new Candy(item.getId(), item.getName(), item.getPrice(), pieces);
    }

    //lets user pick a drizzle and how much they want in lines of drizzle and returns the Drizzle object
    public Drizzle chooseDrizzle() {
        int index = pickTopping("drizzle", Menu.DRIZZLES);
        if (index < 0) {
            return null;
        }
        Drizzle item = Menu.DRIZZLES[index];
        int lines = readNumber("How many lines of " + item.getName() + "?", 1, 10);
        return new Drizzle(item.getId(), item.getName(), item.getPrice(), lines);
    }

    //list the toppings to choose from
    private void listToppings(Yogurt yogurt) {
        for (int i = 0; i < yogurt.getToppingCount(); i++) {
            Topping t = yogurt.getTopping(i);
            System.out.println("  " + (i + 1) + ". " + t.describe()
                    + " ($" + String.format("%.2f", t.totalPrice()) + ")");
        }
    }

    //lets user choose toppings, remove it, or exits once they are done
    //once a number is choosen it calls the function that add it into the Yogurt object
    private void chooseToppings(Yogurt yogurt) {
        boolean done = false;
        while (!done) {
            System.out.println("Toppings on this yogurt: " + yogurt.getToppingCount()
                    + " of " + yogurt.getSize().getMaxToppings());
            listToppings(yogurt);
            System.out.println("  1. Add fruit");
            System.out.println("  2. Add candy");
            System.out.println("  3. Add drizzle");
            System.out.println("  4. Remove a topping");
            System.out.println("  0. Done with toppings");
            int choice = readNumber("Choose an option", 0, 4);
            System.out.println();

            if (choice == 0) {
                done = true;
            } else if (choice == 4) {
                removeTopping(yogurt);
            } else if (!yogurt.canAddTopping()) {
                System.out.println("A " + yogurt.getSize().getName() + " cup can only hold "
                        + yogurt.getSize().getMaxToppings() + " toppings. Remove one first.\n");
            } else {
                Topping topping;
                if (choice == 1) {
                    topping = chooseFruit();
                } else if (choice == 2) {
                    topping = chooseCandy();
                } else {
                    topping = chooseDrizzle();
                }
                if (topping != null && yogurt.addTopping(topping)) {
                    System.out.println("Added " + topping.describe() + " for $"
                            + String.format("%.2f", topping.totalPrice()) + ".\n");
                } else {
                    System.out.println();
                }
            }
        }
    }

    //lets the user remove the topping they don't want, and removes it from the objects
    //checks if there is any topping to remove in the first place
    private void removeTopping(Yogurt yogurt) {
        if (yogurt.getToppingCount() == 0) {
            System.out.println("There are no toppings to remove.\n");
            return;
        }
        System.out.println("Which topping should be removed? (0 to cancel)");
        listToppings(yogurt);
        int choice = readNumber("Enter a number", 0, yogurt.getToppingCount());
        if (choice > 0) {
            Topping removed = yogurt.removeTopping(choice - 1);
            System.out.println("Removed " + removed.describe() + ".");
        }
        System.out.println();
    }

    //lets user add a yogurt, and makes a new Yogurt object
    public void addYogurt() {
        Size size = chooseSize();
        Flavor flavor = chooseFlavor(size);
        Yogurt yogurt = new Yogurt(size, flavor);
        chooseToppings(yogurt);
        cart.addYogurt(yogurt);
        System.out.println("Added to cart: " + yogurt + "\n");
    }

    //lets the user remove the yogurt they don't want, and removes it from the cart object
    //checks if there is any yogurt to remove in the first place
    public void removeYogurt() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.\n");
            return;
        }
        System.out.println("Which yogurt should be removed? (0 to cancel)");
        for (int i = 0; i < cart.getItemCount(); i++) {
            System.out.println("  " + (i + 1) + ". " + cart.getYogurt(i));
        }
        int choice = readNumber("Enter a number", 0, cart.getItemCount());
        if (choice > 0 && readYesNo("Remove " + cart.getYogurt(choice - 1).getFlavor().getName() + "?")) {
            Yogurt removed = cart.removeYogurt(choice - 1);
            System.out.println("Removed " + removed + ".");
        }
        System.out.println();
    }

    //prints the cart with the yogurts
    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.\n");
        } else {
            System.out.println(cart.receipt());
        }
    }

    //lets user enter the secret cupon code and checks if the copun is correct
    public void enterCoupon() {
        if (cart.hasCoupon()) {
            System.out.println("You already used a coupon on this order.\n");
            return;
        }
        System.out.print("Enter coupon code: ");
        String code = getInput();
        if (cart.applyCoupon(code)) {
            System.out.println("Coupon applied!\n");
        } else {
            System.out.println("That coupon code is not valid.\n");
        }
    }

    //asks the user is they want to checkout and once they do, finishes the program
    public boolean checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Add a yogurt first.\n");
            return false;
        }
        cart.sortByPriceDescending();
        System.out.println(cart.receipt());
        if (readYesNo("Place this order?")) {
            System.out.println("Thank you! Enjoy!");
            return true;
        }
        System.out.println();
        return false;
    }

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }
}
