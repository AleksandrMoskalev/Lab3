package pr3;

public class RepairStorage {
    private final RepairOrder[] orders = new RepairOrder[100];
    private int count = 0;

    public void add(RepairOrder order) {
        if (count < orders.length) {
            orders[count] = order;
            count++;
        }
    }

    public void printAll() {
        for (int i = 0; i < count; i++) {
            System.out.println(orders[i]);
        }
    }

    public void findUndone() {
        for (int i = 0; i < count; i++) {
            if (!orders[i].isDone()) {
                System.out.println(orders[i]);
            }
        }
    }

    public void remove(RepairOrder order) {
        for (int i = 0; i < count; i++) {
            if (orders[i].equals(order)) {
                for (int j = i; j < count - 1; j++) {
                    orders[j] = orders[j + 1];
                }
                count--;
                orders[count] = null;
                return;
            }
        }
    }
}