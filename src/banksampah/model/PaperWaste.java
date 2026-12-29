package banksampah.model;

/**
 * Paper or cardboard waste item.
 * Extends WasteItem and implements Recyclable.
 */
public class PaperWaste extends WasteItem implements Recyclable {

    private final boolean cardboard;

    public PaperWaste(double weightKg, WasteCategory category,
                      WasteCondition condition, boolean cardboard) {
        super(weightKg, category, condition);
        this.cardboard = cardboard;
    }

    public boolean isCardboard() {
        return cardboard;
    }

    /**
     * TODO 1: Return Rupiah rate per kg.
     * Suggested default in README.md: 3_000L if cardboard, otherwise 2_000L.
     */
    @Override
    public long pricePerKg() {
        return 0L; // TODO replace
    }

    /**
     * TODO 2: Return short paper/cardboard recycling instructions.
     */
    @Override
    public String recyclingMethod() {
        return ""; // TODO replace
    }
}
