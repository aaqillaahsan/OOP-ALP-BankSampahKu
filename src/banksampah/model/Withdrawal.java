package banksampah.model;

import java.time.LocalDate;

/**
 * Record of a single cash withdrawal from a SavingsAccount.
 * Created inside SavingsAccount.withdraw(...) and read through getWithdrawals().
 */
public class Withdrawal {

    private final long amount;
    private final LocalDate date;

    /**
     * TODO 1: Throw IllegalArgumentException if amount <= 0 or date == null,
     * then store both fields.
     */
    public Withdrawal(long amount, LocalDate date) {
        // TODO validate amount and date
        this.amount = amount;
        this.date = date;
    }

    public long getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
