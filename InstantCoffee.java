/**
 * Instant coffee (soluble), often sold in cans or packets.
 */
public final class InstantCoffee extends Coffee<CoffeeState> {
    /**
     * Constructs an instant coffee item.
     *
     * @param name      product name
     * @param quality   quality grade
     * @param weightKg  weight including packaging, in kilograms
     * @param price     price in currency units
     * @param packaging packaging type
     */
    public InstantCoffee(String name, CoffeeQuality quality, double weightKg, double price,
                         Packaging packaging) {
        super(name, quality, weightKg, price, packaging, CoffeeState.INSTANT);
    }
}
