/**
 * Coffee sold in ground form.
 */
public final class GroundCoffee extends Coffee<CoffeeState> {
    /**
     * Constructs a ground coffee item.
     *
     * @param name      product name
     * @param quality   quality grade
     * @param weightKg  weight including packaging, in kilograms
     * @param price     price in currency units
     * @param packaging packaging type
     */
    public GroundCoffee(String name, CoffeeQuality quality, double weightKg, double price,
                        Packaging packaging) {
        super(name, quality, weightKg, price, packaging, CoffeeState.GROUND);
    }
}
