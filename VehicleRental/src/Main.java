public class Main {
    public static void main(String[] args) {
        RentalService rs = new RentalService();
        rs.addVehicle(new Car("C100", "Toyota Corolla", 40));
        rs.addVehicle(new Motorbike("M200", "Yamaha MT-07", 20));

        System.out.println("Prices for 5 days:");
        rs.printPrices(5);

        System.out.println("Prices for 10 days:");
        rs.printPrices(10);
    }
}
