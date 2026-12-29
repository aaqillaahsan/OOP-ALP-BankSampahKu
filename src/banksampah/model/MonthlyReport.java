package banksampah.model;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Generates a text summary for a specific YearMonth across the category tree and resident list.
 *
 * Connections:
 * - Created and called by WasteBank.generateMonthlyReport(YearMonth).
 * - Filters Deposit entries for the chosen month, rolls up weights recursively using
 *   categoryRoot (WasteCategory), and sorts top savers using an anonymous Comparator.
 *
 * Important: Keep `new Comparator<Resident>() { ... }` as an anonymous class
 * (do not convert it into a lambda expression).
 */
public class MonthlyReport {

    private final YearMonth month;

    /**
     * TODO 1: Throw IllegalArgumentException if month == null.
     */
    public MonthlyReport(YearMonth month) {
        // TODO validate month
        this.month = month;
    }

    public YearMonth getMonth() {
        return month;
    }

    /**
     * TODO 2: Build and return the formatted monthly report string.
     * 1. Keep only deposits where YearMonth.from(d.getDate()).equals(month).
     * 2. Traverse categoryRoot recursively with indentation to display each category's
     *    weight for that month (sum item.getWeightKg() where node.containsCategory(item.getCategory())).
     * 3. Use rankedResidents (already sorted below with the anonymous Comparator) to show top savers.
     * 4. Include overall monthly deposit count, total kg, and total Rupiah credited.
     */
    public String generate(List<Deposit> deposits, WasteCategory categoryRoot, List<Resident> residents) {
        List<Resident> rankedResidents = new ArrayList<>(residents);
        Comparator<Resident> byBalanceDesc = new Comparator<Resident>() {
            @Override
            public int compare(Resident a, Resident b) {
                return Long.compare(b.getAccount().getBalance(), a.getAccount().getBalance());
            }
        };
        rankedResidents.sort(byBalanceDesc);

        // TODO build and return report text
        return ""; // TODO replace
    }
}
