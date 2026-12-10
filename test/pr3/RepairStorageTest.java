package pr3;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class RepairStorageTest {

    @Test
    void testAdd() {
        RepairStorage storage = new RepairStorage();
        storage.add(new RepairOrder(1, "BMW X5", 5000, false));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            storage.printAll();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("BMW X5"));
    }

    @Test
    void testFindUndone() {
        RepairStorage storage = new RepairStorage();
        storage.add(new RepairOrder(1, "BMW X5", 5000, false));
        storage.add(new RepairOrder(2, "Kia Rio", 8000, true));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            storage.findUndone();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("BMW X5"));
        assertFalse(output.toString().contains("Kia Rio"));
    }

    @Test
    void testRemove() {
        RepairStorage storage = new RepairStorage();

        RepairOrder order = new RepairOrder(1, "BMW X5", 5000, false);
        storage.add(order);
        storage.remove(order);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            storage.printAll();
        } finally {
            System.setOut(original);
        }

        assertEquals("", output.toString());
    }
}