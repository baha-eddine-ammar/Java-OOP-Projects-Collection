public abstract class Vehicle {
    protected String id;
    protected String model;

    public Vehicle(String id, String model) {
        this.id = id; this.model = model;
    }

    public abstract double calculateRent(int days);

    @Override
    public String toString() {
        return model + " [" + id + "]";
    }
}
