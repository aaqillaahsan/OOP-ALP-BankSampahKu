package banksampah.model;

import java.time.YearMonth;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * Main controller for BankSampahKu.
 *
 * Connections:
 * - Called by BankSampahFrame (UI) for all operations.
 * - Manages registered residents (List) and the weighing line (Queue).
 * - Manages deposits (List), the undo stack (Deque), and categoryRoot (WasteCategory).
 * - Uses MonthlyReport inside generateMonthlyReport().
 */
public class WasteBank {

    private final String name;
    private final List<Resident> residents;
    private final Queue<Resident> weighingQueue;
    private final Deque<Deposit> history;
    private final List<Deposit> deposits;
    private final WasteCategory categoryRoot;

    public WasteBank(String name) {
        this(name, new WasteCategory("All Waste"));
    }

    /**
     * TODO 1: Throw IllegalArgumentException if name is null/blank or categoryRoot == null.
     */
    public WasteBank(String name, WasteCategory categoryRoot) {
        // TODO validate name and categoryRoot
        this.name = name;
        this.residents = new ArrayList<>();
        this.weighingQueue = new ArrayDeque<>();
        this.history = new ArrayDeque<>();
        this.deposits = new ArrayList<>();
        this.categoryRoot = categoryRoot;
    }

    public String getName() {
        return name;
    }

    /**
     * TODO 2a: Register resident r.
     * - Throw IllegalArgumentException if r == null or findResidentById(r.getId()) != null.
     * - Add r to residents.
     */
    public void registerResident(Resident r) {
        // TODO
    }

    /**
     * TODO 2b: Return the Resident whose ID equals id, or null if not found.
     */
    public Resident findResidentById(String id) {
        return null; // TODO replace
    }

    public List<Resident> getResidents() {
        return new ArrayList<>(residents);
    }

    /**
     * TODO 3: Add resident r to the back of weighingQueue (offer).
     * - Throw IllegalArgumentException if r == null or r is not registered.
     * - Throw IllegalStateException if weighingQueue.contains(r) (already in line).
     * - Call weighingQueue.offer(r).
     */
    public void joinQueue(Resident r) {
        // TODO
    }

    public Resident nextInQueue() {
        return weighingQueue.peek();
    }

    public Resident serveNext() {
        return weighingQueue.poll();
    }

    public int waitingCount() {
        return weighingQueue.size();
    }

    /**
     * TODO 4: Record deposit d and push it onto history.
     * - Throw IllegalArgumentException if d == null, d.getItems().isEmpty(),
     *   or d.getResident() is not registered.
     * - For each item in d.getItems(), call item.getCategory().addWeight(item.getWeightKg()).
     * - Credit d.getResident().getAccount().deposit(d.getTotalValue()).
     * - Add d to deposits and push onto history (history.push(d)).
     */
    public void recordDeposit(Deposit d) {
        // TODO
    }

    public Deposit peekLastDeposit() {
        return history.peek();
    }

    /**
     * TODO 5: Undo the most recent deposit safely.
     * 1. Check `Deposit last = history.peek();` -> return null if empty.
     * 2. Check `last.getResident().getAccount().canReverse(last.getTotalValue())` BEFORE popping.
     *    If false, throw IllegalStateException and leave everything unchanged.
     * 3. Pop with `history.pop()`, call `account.reverse(...)`, call `removeWeight(...)` on each
     *    item's category, remove `last` from the end of `deposits`, and return `last`.
     */
    public Deposit undoLastDeposit() {
        return null; // TODO replace
    }

    public List<Deposit> getDeposits() {
        return new ArrayList<>(deposits);
    }

    public WasteCategory getCategoryRoot() {
        return categoryRoot;
    }

    public String generateMonthlyReport(YearMonth month) {
        MonthlyReport report = new MonthlyReport(month);
        return report.generate(deposits, categoryRoot, residents);
    }
}
