public class Motorbike extends Vehicle {
    private double perDay;

    public Motorbike(String id, String model, double perDay) {
        super(id, model);
        this.perDay = perDay;
    }

    @Override
    public double calculateRent(int days) {
        double discount = days > 7 ? 0.9 : 1.0;
        return perDay * days * discount;
    }
}
