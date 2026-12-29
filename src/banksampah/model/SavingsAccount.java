package banksampah.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages a Resident's Rupiah balance and withdrawal history.
 *
 * Connections:
 * - Owned by Resident (created inside Resident's constructor).
 * - Creates and stores Withdrawal records whenever withdraw(...) succeeds.
 * - Credited by WasteBank.recordDeposit() and rolled back by WasteBank.undoLastDeposit().
 *
 * Do not add setBalance(long); all balance changes must go through deposit, withdraw, or reverse.
 */
public class SavingsAccount {

    private long balance;
    private final List<Withdrawal> withdrawals;

    public SavingsAccount() {
        this.balance = 0L;
        this.withdrawals = new ArrayList<>();
    }

    /**
     * TODO 1: Add amount to balance.
     * - Throw IllegalArgumentException if amount <= 0.
     */
    public void deposit(long amount) {
        // TODO
    }

    public Withdrawal withdraw(long amount) {
        return withdraw(amount, LocalDate.now());
    }

    /**
     * TODO 2: Deduct amount from balance and record a new Withdrawal.
     * - Throw IllegalArgumentException if amount <= 0, date == null, or amount > balance.
     *   (Note: amount == balance is valid and leaves balance at 0.)
     * - Subtract amount, create new Withdrawal(amount, date), add to withdrawals, and return it.
     */
    public Withdrawal withdraw(long amount, LocalDate date) {
        return null; // TODO replace
    }

    /**
     * TODO 3a: Return true if amount > 0 and balance >= amount.
     * Checked by WasteBank.undoLastDeposit() before popping the undo stack.
     */
    public boolean canReverse(long amount) {
        return false; // TODO replace
    }

    /**
     * TODO 3b: Subtract amount from balance when undoing a deposit.
     * - If !canReverse(amount), throw IllegalStateException (resident already withdrew part of it).
     * - Subtract amount without adding a Withdrawal entry.
     */
    public void reverse(long amount) {
        // TODO
    }

    public long getBalance() {
        return balance;
    }

    public List<Withdrawal> getWithdrawals() {
        return new ArrayList<>(withdrawals);
    }
}
