package pr3;

public class Main {
    public static void main(String[] args) {
        RepairStorage storage = new RepairStorage();

        RepairOrder order1 = new RepairOrder(1, "Toyota Camry", 15000, true);
        RepairOrder order2 = new RepairOrder(2, "BMW X5", 30000, false);
        RepairOrder order3 = new RepairOrder(3, "Kia Rio", 8000, true);
        RepairOrder order4 = new RepairOrder(4, "Lada Vesta", 5000, false);

        storage.add(order1);
        storage.add(order2);
        storage.add(order3);
        storage.add(order4);

        System.out.println("Все заказы:");
        storage.printAll();

        System.out.println("\nНевыполненные заказы:");
        storage.findUndone();

        storage.remove(order2);

        System.out.println("\nЗаказы после удаления:");
        storage.printAll();
    }
}