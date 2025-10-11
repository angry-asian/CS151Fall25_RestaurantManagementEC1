package UnitTests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;

import Exceptions.*;
import OrderSystem.*;
import StorageUnits.*;
import Users.*;

public class UnitTest {
    
    @Test
    void exampleTest() {
        assertEquals(2, 1 + 1);
    }
    
    @Test
    void testCustomer()
    {
        Customer cust = new Customer("Jake","909-909-9090");
        assertEquals("Jake", cust.getUserName());
        assertEquals("909-909-9090",cust.getPhoneNumber());
        assertEquals(0, cust.getOrderCount());
    }

    @Test
    void testOrderIncrement()
    {
        Customer custom = new Customer("Jake", "999-999-9999");
        custom.incrementOrder();
        assertEquals(1, custom.getOrderCount());
    }

    @Test
    void testPhoneNumberUpdate()
    {
        Customer custom = new Customer("Jerry", "999-999-9999");
        custom.updatePhoneNumber("909-909-9090");
        assertEquals("909-909-9090", custom.getPhoneNumber());
    }

    @Test
    void testPriceUpdate()
    {
        FoodItem itemVal = new FoodItem("Pizza", "With Pepperoni toppings", 12.0);
        itemVal.updatePrice(18.0);
        assertEquals(18.0,itemVal.getPrice());
    }

    


}
