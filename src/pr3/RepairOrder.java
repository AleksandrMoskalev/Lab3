package pr3;

import java.util.Objects;

public class RepairOrder {
    private final int id;
    private final String carModel;
    private final double cost;
    private final boolean done;

    public RepairOrder(int id, String carModel, double cost, boolean done) {
        if (id <= 0) {
            throw new IllegalArgumentException("Некорректный номер заказа");
        }

        if (carModel == null || carModel.isBlank()) {
            throw new IllegalArgumentException("Не указана модель автомобиля");
        }

        if (cost < 0) {
            throw new IllegalArgumentException("Некорректная стоимость");
        }

        this.id = id;
        this.carModel = carModel;
        this.cost = cost;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public String getCarModel() {
        return carModel;
    }

    public double getCost() {
        return cost;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        return "Заказ №" + id + ", автомобиль: " + carModel
                + ", стоимость: " + cost
                + ", выполнен: " + (done ? "Да" : "Нет");
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof RepairOrder)) {
            return false;
        }

        RepairOrder other = (RepairOrder) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}