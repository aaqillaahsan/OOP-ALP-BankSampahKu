package banksampah.model;

/**
 * Biodegradable food or yard waste.
 * Extends WasteItem, but does not implement Recyclable since it goes to composting.
 */
public class OrganicWaste extends WasteItem {

    private final boolean compostReady;

    public OrganicWaste(double weightKg, WasteCategory category,
                        WasteCondition condition, boolean compostReady) {
        super(weightKg, category, condition);
        this.compostReady = compostReady;
    }

    public boolean isCompostReady() {
        return compostReady;
    }

    /**
     * TODO 1: Return Rupiah rate per kg.
     * Suggested default in README.md: 1_500L if compostReady, otherwise 800L.
     */
    @Override
    public long pricePerKg() {
        return 0L; // TODO replace
    }
}
