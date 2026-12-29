package banksampah.model;

/**
 * Registered member of the waste bank.
 *
 * Connections:
 * - Creates and owns one SavingsAccount.
 * - Stored in WasteBank's residents list and weighingQueue.
 * - Referenced by each Deposit made by this resident.
 */
public class Resident {

    private final String id;
    private String name;
    private String address;
    private final SavingsAccount account;

    public Resident(String id, String name) {
        this(id, name, "");
    }

    /**
     * TODO 1: Validate inputs before storing.
     * - Throw IllegalArgumentException if id or name is null or blank.
     * - If address == null, store "" instead of null.
     */
    public Resident(String id, String name, String address) {
        // TODO validate id, name, and null-safe address
        this.id = id;
        this.name = name;
        this.address = address;
        this.account = new SavingsAccount();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public SavingsAccount getAccount() {
        return account;
    }
}
