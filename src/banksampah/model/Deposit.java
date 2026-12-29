package banksampah.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * One weighing transaction for a Resident, holding one or more WasteItems.
 *
 * Connections:
 * - Points to the Resident who brought the waste.
 * - Holds a list of WasteItem objects added via addItem().
 * - Recorded and undone by WasteBank; summarized by MonthlyReport.
 */
public class Deposit {

    private final Resident resident;
    private final LocalDate date;
    private final List<WasteItem> items;

    /**
     * TODO 1: Throw IllegalArgumentException if resident == null or date == null.
     */
    public Deposit(Resident resident, LocalDate date) {
        // TODO validate resident and date
        this.resident = resident;
        this.date = date;
        this.items = new ArrayList<>();
    }

    /**
     * TODO 2: Throw IllegalArgumentException if item == null; otherwise add to items.
     */
    public void addItem(WasteItem item) {
        // TODO
    }

    public Resident getResident() {
        return resident;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<WasteItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * TODO 3: Collect and return all items in this deposit that implement Recyclable
     * (check `if (item instanceof Recyclable r)` and add `r` to recyclables).
     */
    public List<Recyclable> getRecyclableItems() {
        List<Recyclable> recyclables = new ArrayList<>();
        // TODO
        return recyclables;
    }

    /**
     * TODO 4: Return sum of item.getWeightKg() across items (0.0 if empty).
     */
    public double getTotalWeight() {
        return 0.0; // TODO replace
    }

    /**
     * TODO 5: Return sum of item.getValue() across items (0L if empty).
     * Call item.getValue() directly; do not use instanceof on concrete waste subclasses.
     */
    public long getTotalValue() {
        return 0L; // TODO replace
    }
}
