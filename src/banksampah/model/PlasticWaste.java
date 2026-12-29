package banksampah.model;

/**
 * Plastic waste item grouped by resin code (such as "PET", "HDPE", "PP").
 * Extends WasteItem and implements Recyclable.
 */
public class PlasticWaste extends WasteItem implements Recyclable {

    private final String resinCode;

    /**
     * TODO 1: Reject null or blank resinCode with IllegalArgumentException,
     * then store it (for example trimmed and uppercased).
     */
    public PlasticWaste(double weightKg, WasteCategory category,
                        WasteCondition condition, String resinCode) {
        super(weightKg, category, condition);
        // TODO validate resinCode
        this.resinCode = resinCode;
    }

    public String getResinCode() {
        return resinCode;
    }

    /**
     * TODO 2: Return Rupiah rate per kg based on resinCode.
     * Suggested defaults in README.md: "PET" -> 5_000L, "HDPE" -> 3_500L, other -> 2_000L.
     */
    @Override
    public long pricePerKg() {
        return 0L; // TODO replace
    }

    /**
     * TODO 3: Return short recycling steps for this plastic type.
     */
    @Override
    public String recyclingMethod() {
        return ""; // TODO replace
    }
}
