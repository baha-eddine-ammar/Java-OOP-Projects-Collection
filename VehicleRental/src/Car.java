public class Car extends Vehicle {
    private double dailyRate;

    public Car(String id, String model, double dailyRate) {
        super(id, model);
        this.dailyRate = dailyRate;
    }

    @Override
    public double calculateRent(int days) {
        return dailyRate * days;
    }
}
