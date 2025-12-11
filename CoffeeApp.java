import java.util.List;

/**
 * Demonstrates loading a truck with various coffee products, sorting them,
 * and searching by quality range.
 */
public final class CoffeeApp {

    private CoffeeApp() {
    }

    /**
     * Entry point that builds a truck load, applies sorting, and filters by quality range.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        try {
            TruckLoad<Coffee<?>> truck = new TruckLoad<>(20.0, 500.0);

            truck.add(new BeansCoffee("Kenya AA", CoffeeQuality.PREMIUM, 5.0, 150.0, Packaging.BAG));
            truck.add(new GroundCoffee("Colombia Supremo", CoffeeQuality.HIGH, 2.0, 60.0, Packaging.CAN));
            truck.add(new InstantCoffee("Classic Instant", CoffeeQuality.MEDIUM, 1.0, 25.0, Packaging.PACKET));
            truck.add(new BeansCoffee("Budget Beans", CoffeeQuality.LOW, 3.0, 20.0, Packaging.BAG));
            truck.add(new GroundCoffee("Espresso Blend", CoffeeQuality.PREMIUM, 1.5, 55.0, Packaging.CAN));
            truck.add(new InstantCoffee("Gold Freeze-Dried", CoffeeQuality.HIGH, 0.5, 18.0, Packaging.PACKET));

            System.out.println("Loaded items:");
            print(truck.getItems());
            System.out.printf("Total weight: %.2f kg, total price: %.2f%n",
                    truck.getTotalWeight(), truck.getTotalPrice());

            truck.sortByPriceToWeight();
            System.out.println("\nAfter sorting by price/weight:");
            print(truck.getItems());

            CoffeeQuality minQuality = CoffeeQuality.HIGH;
            CoffeeQuality maxQuality = CoffeeQuality.PREMIUM;
            List<Coffee<?>> matches = truck.findByQualityRange(minQuality, maxQuality);
            System.out.println("\nItems in quality range " + minQuality + ".." + maxQuality + ":");
            print(matches);
        } catch (IllegalArgumentException e) {
            System.err.println("Validation error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void print(List<Coffee<?>> items) {
        for (Coffee<?> item : items) {
            System.out.println(item);
        }
    }
}
