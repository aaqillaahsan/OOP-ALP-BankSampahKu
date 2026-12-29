package banksampah.model;

/**
 * Abstract base class for a single weighed waste entry inside a Deposit.
 *
 * Connections:
 * - Subclassed by OrganicWaste, PlasticWaste, PaperWaste, and MetalWaste.
 * - Links to one WasteCategory and one WasteCondition.
 * - Stored in Deposit, which calls getValue() polymorphically across items.
 */
public abstract class WasteItem {

    private final double weightKg;
    private final WasteCategory category;
    private final WasteCondition condition;

    /**
     * TODO 1: Validate inputs before storing.
     * - Throw IllegalArgumentException if weightKg <= 0, category == null, or condition == null.
     */
    protected WasteItem(double weightKg, WasteCategory category, WasteCondition condition) {
        // TODO validate weightKg, category, condition
        this.weightKg = weightKg;
        this.category = category;
        this.condition = condition;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public WasteCategory getCategory() {
        return category;
    }

    public WasteCondition getCondition() {
        return condition;
    }

    /**
     * Base Rupiah price per kg, defined by each concrete waste subclass.
     */
    public abstract long pricePerKg();

    /**
     * TODO 2: Calculate final Rupiah value of this item.
     * 1. Compute raw price: long raw = Math.round(weightKg * pricePerKg());
     * 2. Return condition.applyTo(raw);
     */
    public long getValue() {
        return 0L; // TODO replace
    }

    /**
     * TODO 3: Return a one-line text summary (category name, weight, condition,
     * pricePerKg(), and getValue()) for receipts or UI display.
     */
    public String describe() {
        return ""; // TODO replace
    }
}
