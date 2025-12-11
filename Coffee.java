/**
 * Generic coffee product with pricing and packaging characteristics.
 *
 * @param <S> physical state type
 */
public abstract class Coffee<S extends Enum<S>> {
    private final String name;
    private final CoffeeQuality quality;
    private final double weightKg;
    private final double price;
    private final Packaging packaging;
    private final S state;

    /**
     * Creates a coffee item.
     *
     * @param name      product name
     * @param quality   quality grade
     * @param weightKg  weight including packaging, in kilograms
     * @param price     price in currency units
     * @param packaging packaging type
     * @param state     physical state
     */
    protected Coffee(String name, CoffeeQuality quality, double weightKg, double price,
                     Packaging packaging, S state) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (quality == null) {
            throw new IllegalArgumentException("quality must not be null");
        }
        if (packaging == null) {
            throw new IllegalArgumentException("packaging must not be null");
        }
        if (state == null) {
            throw new IllegalArgumentException("state must not be null");
        }
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weight must be positive");
        }
        if (price < 0) {
            throw new IllegalArgumentException("price must be non-negative");
        }
        this.name = name.trim();
        this.quality = quality;
        this.weightKg = weightKg;
        this.price = price;
        this.packaging = packaging;
        this.state = state;
    }

    public String getName() {
        return name;
    }

    public CoffeeQuality getQuality() {
        return quality;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getPrice() {
        return price;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public S getState() {
        return state;
    }

    /**
     * Price per kilogram (including packaging weight).
     *
     * @return price divided by weight
     */
    public double getPricePerKg() {
        return price / weightKg;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{"
                + "name='" + name + '\''
                + ", quality=" + quality
                + ", weightKg=" + weightKg
                + ", price=" + price
                + ", packaging=" + packaging
                + ", state=" + state
                + ", pricePerKg=" + String.format("%.2f", getPricePerKg())
                + '}';
    }
}
