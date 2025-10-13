package UnitTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import Exceptions.*;
import OrderSystem.*;
import StorageUnits.*;
import Users.*;

public class ErrorPathTests {

    private Database db;

    @BeforeEach
    void setup() {
        db = new Database();
        db.getAllOrders().clear();
    }

    private FoodItem anyItem() {
        return db.getCatalog().first();
    }

    @Test
    void testUpdateItemPrice_EmptyName_throwsInvalidValueException() {
        InvalidValueException ex = assertThrows(InvalidValueException.class, () -> db.updateItemPrice("   ", 10.0));
        assertTrue(ex.getMessage().toLowerCase().contains("item name"));
    }

    @Test
    void testUpdateItemPrice_NegativePrice_throwsInvalidValueException() {
        InvalidValueException ex = assertThrows(InvalidValueException.class, () -> db.updateItemPrice("Pepperoni Pizza", -5.0));
        assertTrue(ex.getMessage().toLowerCase().contains("price"));
    }

    @Test
    void testRemoveCustomerByPhone_missing_throwsMissingUserException() {
        MissingUserException ex = assertThrows(MissingUserException.class, () -> db.removeCustomerByPhone("000-000-0000"));
        assertTrue(ex.getMessage().contains("No customer"));
    }

    @Test
    void testRemoveManagerByUsername_missing_throwsMissingUserException() {
        MissingUserException ex = assertThrows(MissingUserException.class, () -> db.removeManagerByUsername("nobody"));
        assertTrue(ex.getMessage().contains("No manager"));
    }

    @Test
    void testAddOrder_ExceededCapacity_throwsExceededCapacityException() throws Exception {
        Customer c = new Customer("Temp", "555-555-5555");
        FoodItem f = anyItem();
        for (int i = 0; i <= Storage.MAXIMUM_CAPACITY; i++) {
            Order o = new Order(1.0, c, new java.util.HashMap<>() {
                {
                    put(f, 1);
                }
            });
            db.addOrder(o);
        }
        Order extra = new Order(1.0, c, new java.util.HashMap<>() {
            {
                put(f, 1);
            }
        });
        assertThrows(ExceededCapacityException.class, () -> db.addOrder(extra));
    }
}
