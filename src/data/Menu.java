package data;

import model.Candy;
import model.Drizzle;
import model.Flavor;
import model.Fruit;
import model.Size;

public class Menu {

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
    public static final Size[] SIZES = {
        new Size("Small", 10, "cup"),
        new Size("Medium", 20, "cup"),
        new Size("Large", 30, "cup"),
    };

    public static final Flavor[] FLAVORS = buildFlavors();

    private static Flavor[] buildFlavors() {
        int count = 0;
        for (String[] row : MENU_TABLE) {
            if (row[0].equals("FLAVOR")) {
                count++;
            }
        }
        Flavor[] flavors = new Flavor[count];
        int i = 0;
        for (String[] row : MENU_TABLE) {
            String category = row[0];
            if (category.equals("FLAVOR")) {
                String name = row[1];
                double pricePerOz = Double.parseDouble(row[2]);
                boolean fruit = category.equals("FRUIT_FLAVOR");
                flavors[i] = new Flavor(name, pricePerOz, fruit);
                i++;
            }
        }
        return flavors;
    }

    public static final Fruit[] FRUITS = buildFruits();
    public static final Candy[] CANDIES = buildCandies();
    public static final Drizzle[] DRIZZLES = buildDrizzles();

    private static Fruit[] buildFruits() {
        Fruit[] fruits = new Fruit[3];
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
        Candy[] candies = new Candy[3];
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
        Drizzle[] drizzles = new Drizzle[4];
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

}
