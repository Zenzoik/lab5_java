import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Represents a truck load filled with coffee items respecting capacity and budget constraints.
 */
public final class TruckLoad<T extends Coffee<?>> {
    private final double capacityKg;
    private final double budget;
    private final List<T> items = new ArrayList<>();

    /**
     * Creates a truck load with specified capacity and budget.
     *
     * @param capacityKg maximum allowed weight (including packaging)
     * @param budget     maximum allowed total price
     */
    public TruckLoad(double capacityKg, double budget) {
        if (capacityKg <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        if (budget < 0) {
            throw new IllegalArgumentException("budget must be non-negative");
        }
        this.capacityKg = capacityKg;
        this.budget = budget;
    }

    /**
     * Attempts to add an item, enforcing capacity and budget constraints.
     *
     * @param item coffee item to add
     * @throws IllegalArgumentException if the item is null or constraints would be violated
     */
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        double newWeight = getTotalWeight() + item.getWeightKg();
        double newCost = getTotalPrice() + item.getPrice();
        if (newWeight > capacityKg) {
            throw new IllegalArgumentException(
                    "capacity exceeded: " + newWeight + "kg > " + capacityKg + "kg");
        }
        if (newCost > budget) {
            throw new IllegalArgumentException(
                    "budget exceeded: " + newCost + " > " + budget);
        }
        items.add(item);
    }

    /**
     * Sorts items by price-to-weight ratio ascending.
     */
    public void sortByPriceToWeight() {
        items.sort(Comparator.comparingDouble(Coffee::getPricePerKg));
    }

    /**
     * Finds all items whose quality lies within the provided inclusive range.
     *
     * @param min minimum quality (inclusive)
     * @param max maximum quality (inclusive)
     * @return matching items list
     */
    public List<T> findByQualityRange(CoffeeQuality min, CoffeeQuality max) {
        if (min == null || max == null) {
            throw new IllegalArgumentException("quality bounds must not be null");
        }
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (item.getQuality().ordinal() >= min.ordinal()
                    && item.getQuality().ordinal() <= max.ordinal()) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Returns the current total weight.
     *
     * @return accumulated weight
     */
    public double getTotalWeight() {
        double total = 0;
        for (T item : items) {
            total += item.getWeightKg();
        }
        return total;
    }

    /**
     * Returns the current total price.
     *
     * @return accumulated price
     */
    public double getTotalPrice() {
        double total = 0;
        for (T item : items) {
            total += item.getPrice();
        }
        return total;
    }

    /**
     * Returns a snapshot of items in insertion order.
     *
     * @return list of items
     */
    public List<T> getItems() {
        return new ArrayList<>(items);
    }
}
