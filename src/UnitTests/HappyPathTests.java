package UnitTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import OrderSystem.*;
import StorageUnits.*;
import Users.*;

public class HappyPathTests {

    private Database db;
    private Inventory inv;

    @BeforeEach
    void setup() {
        db = new Database();
        db.getAllOrders().clear();
        inv = new Inventory(db.getCatalog());
    }

    private FoodItem findItem(String name) {
        for (FoodItem f : db.getCatalog()) {
            if (f.getName().equalsIgnoreCase(name)) {
                return f;
            }
        }
        return null;
    }

    @Test
    void testAddCustomerAndLookup() throws Exception {
        db.clearCustomer();
        Customer c = new Customer("Alice", "111-222-3333");
        db.addCustomer(c);
        Customer got = db.getCustByPhone("111-222-3333");
        assertNotNull(got);
        assertEquals("Alice", got.getUserName());
        assertTrue(Database.findCustPrevOrdersByPhone("111-222-3333") >= 0);
    }

    @Test
    void testUpdateItemPrice_Valid() throws Exception {
        FoodItem pizza = findItem("Pepperoni Pizza");
        assertNotNull(pizza, "Pepperoni Pizza should exist in catalog");
        double newPrice = pizza.getPrice() + 1.00;
        db.updateItemPrice(pizza.getName(), newPrice);
        FoodItem again = findItem("Pepperoni Pizza");
        assertEquals(newPrice, again.getPrice(), 0.0001);
    }

    @Test
    void testOrderCheckout_CreateAndPersistOrder() throws Exception {
        Customer c = new Customer("Bob", "222-333-4444");
        db.addCustomer(c);
        OrderCheckout oc = new OrderCheckout();
        FoodItem pizza = findItem("Pepperoni Pizza");
        assertNotNull(pizza);
        oc.getOrderItems().put(pizza, 2);
        Order order = oc.createOrder(c);
        db.addOrder(order);
        assertNotNull(db.getMostRecentOrder());
        assertEquals(c.getUserName(), db.getMostRecentOrder().getCustomer().getUserName());
        assertTrue(db.getAllOrders().size() >= 1);
    }

    @Test
    void testInventoryIncreaseDecreaseStock() {
        FoodItem salad = findItem("House Salad with Mandarins");
        assertNotNull(salad);
        int before = inv.getStock(salad.getName());
        inv.increaseStock(salad.getName(), 5);
        assertEquals(before + 5, inv.getStock(salad.getName()));
        inv.decreaseStock(salad.getName(), 3);
        assertEquals(before + 2, inv.getStock(salad.getName()));
    }

    @Test
    void testVerifyManagerCredentials() {
        Manager m = db.getManagerByUsername("johnd");
        assertNotNull(m);
        assertTrue(db.verifyManagerCredentials("johnd", 12345));
        assertEquals("Welcome Manager johnd!", m.welcomeMessage());
    }
}
