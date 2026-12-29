package banksampah.model;

/**
 * Cleanliness condition of a weighed waste item and its price multiplier.
 *
 * Used by WasteItem: WasteItem.getValue() calls condition.applyTo(rawPrice)
 * so the multiplier and rounding rule stay in one place.
 */
public enum WasteCondition {
    CLEAN(1.0),
    MIXED(0.7),
    CONTAMINATED(0.3);

    private final double multiplier;

    WasteCondition(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }

    /**
     * TODO 1: Multiply baseValue by multiplier and round to the nearest Rupiah.
     * - Throw IllegalArgumentException if baseValue < 0.
     * - Return Math.round(baseValue * multiplier).
     */
    public long applyTo(long baseValue) {
        return 0L; // TODO replace
    }
}
