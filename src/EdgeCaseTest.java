import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import data.Menu;
import model.Candy;
import model.ShoppingCart;
import model.Yogurt;

//javac -d out -cp "lib/*" src/EdgeCaseTest.java src/data/*.java src/model/*.java
//java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp "out;lib/mockito-core-5.25.0.jar;lib/byte-buddy-1.18.17.jar;lib/byte-buddy-agent-1.18.17.jar" --select-class EdgeCaseTest
class EdgeCaseTest {

    //1. empty ArrayList: an empty cart totals to $0 and does not crash
    @Test
    void testEmptyCartTotals() {
        ShoppingCart cart = new ShoppingCart();
        assertTrue(cart.isEmpty());
        assertEquals(0.0, cart.subtotal(), 0.001);
        assertEquals(0.0, cart.discountRate(), 0.001);
        assertEquals(0.0, cart.total(), 0.001);
    }

    //2. null value: adding a null yogurt or null topping is ignored
    @Test
    void testNullYogurtAndTopping() {
        ShoppingCart cart = new ShoppingCart();
        cart.addYogurt(null);
        assertEquals(0, cart.getItemCount());

        Yogurt yogurt = new Yogurt(Menu.SIZES[0], Menu.FLAVORS[0]);
        assertFalse(yogurt.addTopping(null));
        assertEquals(0, yogurt.getToppingCount());
    }

    //3. first and last index: removing index 0 and the last index works, one past the end returns null
    @Test
    void testRemoveFirstAndLastIndex() {
        ShoppingCart cart = new ShoppingCart();
        Yogurt a = new Yogurt(Menu.SIZES[0], Menu.FLAVORS[0]);
        Yogurt b = new Yogurt(Menu.SIZES[1], Menu.FLAVORS[1]);
        Yogurt c = new Yogurt(Menu.SIZES[2], Menu.FLAVORS[2]);
        cart.addYogurt(a);
        cart.addYogurt(b);
        cart.addYogurt(c);

        assertNull(cart.removeYogurt(3));   // one past the end
        assertNull(cart.removeYogurt(-1));  // before the start
        assertSame(a, cart.removeYogurt(0));
        assertSame(c, cart.removeYogurt(cart.getItemCount() - 1));
        assertEquals(1, cart.getItemCount());
    }

    //4. wrong key: a wrong coupon code is rejected, the right one works in any case
    @Test
    void testCouponCodes() {
        ShoppingCart cart = new ShoppingCart();
        assertFalse(cart.applyCoupon("FREEYOGURT"));
        assertFalse(cart.applyCoupon(null));
        assertFalse(cart.hasCoupon());
        assertTrue(cart.applyCoupon("  youarecheap "));
        assertTrue(cart.hasCoupon());
    }

    //5. missing item: a flavor that is not on the menu is not found; first and last flavors are found
    @Test
    void testFindFlavor() {
        assertNull(Menu.findFlavor("Mint"));
        assertNull(Menu.findFlavor(""));
        assertNull(Menu.findFlavor(null));
        assertEquals("Banana", Menu.findFlavor("banana").getName());   // first after sorting
        assertEquals("Vanilla", Menu.findFlavor("VANILLA").getName()); // last after sorting
    }

    //6. normal use: a full Small cup refuses a 3rd topping
    @Test
    void testToppingLimit() {
        Yogurt small = new Yogurt(Menu.SIZES[0], Menu.FLAVORS[0]); // Small holds 2
        assertTrue(small.addTopping(new Candy(9, "Gummy", 0.15, 2)));
        assertTrue(small.addTopping(new Candy(10, "Sprinkles", 0.01, 5)));
        assertFalse(small.canAddTopping());
        assertFalse(small.addTopping(new Candy(11, "Chocolate chips", 0.05, 1)));
        assertEquals(2, small.getToppingCount());
    }
}
