package pr3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RepairOrderTest {

    @Test
    void testCreateOrder() {
        RepairOrder order = new RepairOrder(1, "BMW X5", 5000, false);

        assertEquals(1, order.getId());
        assertEquals("BMW X5", order.getCarModel());
        assertEquals(5000, order.getCost());
        assertFalse(order.isDone());
    }

    @Test
    void testInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new RepairOrder(0, "BMW X5", 5000, false));
    }

    @Test
    void testEmptyModel() {
        assertThrows(IllegalArgumentException.class,
                () -> new RepairOrder(1, "", 5000, false));
    }

    @Test
    void testNegativeCost() {
        assertThrows(IllegalArgumentException.class,
                () -> new RepairOrder(1, "BMW X5", -5000, false));
    }

    @Test
    void testEqualsAndHashCode() {
        RepairOrder first = new RepairOrder(1, "BMW X5", 5000, false);
        RepairOrder second = new RepairOrder(1, "BMW X5", 5000, false);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}