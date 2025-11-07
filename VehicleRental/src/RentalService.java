import java.util.*;

public class RentalService {
    private Map<String, Vehicle> inventory = new HashMap<>();

    public void addVehicle(Vehicle v) { inventory.put(v.toString(), v); }

    public void printPrices(int days) {
        for (Vehicle v : inventory.values()) {
            System.out.println(v + " -> " + v.calculateRent(days));
        }
    }
}
