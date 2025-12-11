/**
 * Coffee sold as whole beans.
 */
public final class BeansCoffee extends Coffee<CoffeeState> {
    /**
     * Constructs a beans coffee item.
     *
     * @param name      product name
     * @param quality   quality grade
     * @param weightKg  weight including packaging, in kilograms
     * @param price     price in currency units
     * @param packaging packaging type
     */
    public BeansCoffee(String name, CoffeeQuality quality, double weightKg, double price,
                       Packaging packaging) {
        super(name, quality, weightKg, price, packaging, CoffeeState.BEANS);
    }
}
