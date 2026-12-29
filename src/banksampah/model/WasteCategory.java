package banksampah.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Node in the waste category tree (for example: All Waste -> Plastic -> PET -> Bottles).
 *
 * Connections:
 * - WasteBank holds the root category (categoryRoot).
 * - Each WasteItem points to one WasteCategory node.
 * - WasteBank updates collectedKg through addWeight() and removeWeight().
 * - MonthlyReport uses containsCategory() and getSubcategories() to print
 *   monthly totals per category tree.
 *
 * Note: collectedKg only stores weight added directly to THIS node. Do not add
 * the same weight to parent nodes, because totalWeight() sums children recursively.
 */
public class WasteCategory {

    private final String name;
    private double collectedKg;
    private final List<WasteCategory> subcategories;

    /**
     * TODO 1: Validate that name is not null or blank (throw IllegalArgumentException
     * if invalid), then store name.
     */
    public WasteCategory(String name) {
        // TODO validate name
        this.name = name;
        this.collectedKg = 0.0;
        this.subcategories = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getCollectedKg() {
        return collectedKg;
    }

    public List<WasteCategory> getSubcategories() {
        return new ArrayList<>(subcategories);
    }

    /**
     * TODO 2: Add child category c under this category.
     * - Reject c == null, c == this, or c.containsCategory(this) (prevents infinite recursion).
     * - Reject if a direct child already has the same name (equalsIgnoreCase).
     * - Throw IllegalArgumentException on any invalid case; otherwise add to subcategories.
     */
    public void addSubcategory(WasteCategory c) {
        // TODO
    }

    /**
     * TODO 3a: Add kg to collectedKg.
     * - Throw IllegalArgumentException if kg <= 0.
     */
    public void addWeight(double kg) {
        // TODO
    }

    /**
     * TODO 3b: Subtract kg from collectedKg (used when undoing a deposit).
     * - Throw IllegalArgumentException if kg <= 0 or kg > collectedKg + 1e-9.
     * - If collectedKg ends up < 1e-9 after subtraction, set it to 0.0.
     */
    public void removeWeight(double kg) {
        // TODO
    }

    /**
     * TODO 4 (Recursive): Return collectedKg of this node plus totalWeight()
     * of every child in subcategories.
     */
    public double totalWeight() {
        return 0.0; // TODO replace
    }

    /**
     * TODO 5 (Recursive): Search this node and its subcategories for targetName
     * (case-insensitive). Return the matching WasteCategory, or null if not found.
     */
    public WasteCategory findCategory(String targetName) {
        return null; // TODO replace
    }

    /**
     * TODO 6 (Recursive): Return true if target is this node or inside any
     * descendant subcategory; false otherwise.
     */
    public boolean containsCategory(WasteCategory target) {
        return false; // TODO replace
    }
}
