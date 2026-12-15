package data;

import model.Candy;
import model.Drizzle;
import model.Flavor;
import model.Fruit;
import model.Size;

public class Menu {
    //FLAVOR, FRUIT, CANDY, and DRIZZLE are categories
    //EX: FLAVOR has 5 
    private static final String[][] MENU_TABLE = {
        {"FLAVOR",       "Vanilla",             "0.75", "oz",     "vanilla"},
        {"FLAVOR",       "Chocolate",           "1.00", "oz",     "chocolate"},
        {"FLAVOR",       "Strawberry",          "0.50", "oz",     "strawberry"},
        {"FLAVOR",       "Caramel",             "0.90", "oz",     "caramel"},
        {"FLAVOR",       "Banana",              "0.25", "oz",     "banana"},
        {"FRUIT",        "Mango",               "0.05", "cups",   "mango"},
        {"FRUIT",        "Pineapple",           "0.10", "cups",   "pineapple"},
        {"FRUIT",        "Kiwi",                "0.03", "cups",   "kiwi"},
        {"CANDY",        "Gummy",               "0.15", "pieces", "gummy"},
        {"CANDY",        "Sprinkles",           "0.01", "pieces", "sprinkles"},
        {"CANDY",        "Chocolate chips",     "0.05", "pieces", "chocolate_chips"},
        {"DRIZZLE",      "Marshmallow",         "0.02", "lines",  "marshmallow"},
        {"DRIZZLE",      "Chocolate sauce",     "0.01", "lines",  "chocolate_sauce"},
        {"DRIZZLE",      "Caramel sauce",       "0.03", "lines",  "caramel_sauce"},
        {"DRIZZLE",      "Fruit punch drizzle", "0.05", "lines",  "fruit_punch"},
    };

    //Last num is max toppings
    public static final Size[] SIZES = {
        new Size("Small", 10, 2),
        new Size("Medium", 20, 3),
        new Size("Large", 30, 5),
    };

    public static final Flavor[] FLAVORS = buildFlavors();
    public static final Fruit[] FRUITS = buildFruits();
    public static final Candy[] CANDIES = buildCandies();
    public static final Drizzle[] DRIZZLES = buildDrizzles();

    private static int countCategory(String category) {
        int count = 0;
        for (String[] row : MENU_TABLE) {
            if (row[0].equals(category)) {
                count++;
            }
        }
        return count; 
    }

    private static Flavor[] buildFlavors() {
        Flavor[] flavors = new Flavor[countCategory("FLAVOR")];
        int i = 0;
        for (String[] row : MENU_TABLE) {
            if (row[0].equals("FLAVOR")) {
                String name = row[1];
                double pricePerOz = Double.parseDouble(row[2]);
                flavors[i] = new Flavor(name, pricePerOz);
                i++;
            }
        }
        sortByName(flavors);
        return flavors;
    }

    //insertion sort
    private static void sortByName(Flavor[] flavors) {
        for (int i = 1; i < flavors.length; i++) {
            Flavor current = flavors[i];
            int j = i - 1;
            while (j >= 0 && flavors[j].getName().compareToIgnoreCase(current.getName()) > 0) {
                flavors[j + 1] = flavors[j];
                j--;
            }
            flavors[j + 1] = current;
        }
    }

    // binary search
    public static Flavor findFlavor(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        return binarySearch(name.trim(), 0, FLAVORS.length - 1);
    }

    private static Flavor binarySearch(String name, int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = (low + high) / 2;
        int result = name.compareToIgnoreCase(FLAVORS[mid].getName());
        if (result == 0) {
            return FLAVORS[mid];
        } else if (result < 0) {
            return binarySearch(name, low, mid - 1);
        } else {
            return binarySearch(name, mid + 1, high);
        }
    }

    private static Fruit[] buildFruits() {
        Fruit[] fruits = new Fruit[countCategory("FRUIT")];
        int i = 0;
        for (int r = 0; r < MENU_TABLE.length; r++) {
            String[] row = MENU_TABLE[r];
            if (row[0].equals("FRUIT")) {
                fruits[i] = new Fruit(r + 1, row[1], Double.parseDouble(row[2]), 1, false);
                i++;
            }
        }
        return fruits;
    }

    private static Candy[] buildCandies() {
        Candy[] candies = new Candy[countCategory("CANDY")];
        int i = 0;
        for (int r = 0; r < MENU_TABLE.length; r++) {
            String[] row = MENU_TABLE[r];
            if (row[0].equals("CANDY")) {
                candies[i] = new Candy(r + 1, row[1], Double.parseDouble(row[2]), 1);
                i++;
            }
        }
        return candies;
    }

    private static Drizzle[] buildDrizzles() {
        Drizzle[] drizzles = new Drizzle[countCategory("DRIZZLE")];
        int i = 0;
        for (int r = 0; r < MENU_TABLE.length; r++) {
            String[] row = MENU_TABLE[r];
            if (row[0].equals("DRIZZLE")) {
                drizzles[i] = new Drizzle(r + 1, row[1], Double.parseDouble(row[2]), 1);
                i++;
            }
        }
        return drizzles;
    }

    public static void printFullMenu() {
        String[] headers = {"Category", "Item", "Price", "Per"};
        for (int c = 0; c < headers.length; c++) {
            System.out.print(String.format("%-22s", headers[c]));
        }
        System.out.println();
        for (int r = 0; r < MENU_TABLE.length; r++) {
            for (int c = 0; c < headers.length; c++) {
                String cell = MENU_TABLE[r][c];
                if (c == 2) {
                    cell = "$" + cell;
                }
                // - means align to the left, the total length is 22 spaces 
                System.out.print(String.format("%-22s", cell));
            }
            System.out.println();
        }
        System.out.println();
    }
}
