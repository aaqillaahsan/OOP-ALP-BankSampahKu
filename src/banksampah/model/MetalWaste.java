package banksampah.model;

/**
 * Metal cans or scrap waste item (aluminum vs iron/steel).
 * Extends WasteItem and implements Recyclable.
 */
public class MetalWaste extends WasteItem implements Recyclable {

    private final boolean aluminum;

    public MetalWaste(double weightKg, WasteCategory category,
            WasteCondition condition, boolean aluminum) {
        super(weightKg, category, condition);
        this.aluminum = aluminum;
    }

    public boolean isAluminum() {
        return aluminum;
    }

    /**
     * TODO 1: Return Rupiah rate per kg.
     * Suggested default in README.md: 12_000L if aluminum, otherwise 4_500L.
     */
    @Override
    public long pricePerKg() {
        return 0L; // TODO replace
    }

    /**
     * TODO 2: Return short metal sorting/melting instructions.
     */
    @Override
    public String recyclingMethod() {
        return ""; // TODO replace
    }
}
