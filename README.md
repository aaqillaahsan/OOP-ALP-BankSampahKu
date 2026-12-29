# BankSampahKu (Topic 2: Digital Waste Bank)

All skeleton files in `src/banksampah/` already compile with placeholder return values (`0`, `null`, `""`, `false`), so we can work on different classes at the same time without breaking each other's build.

Check the rules and examples below before coding your part so our classes fit together cleanly when we merge.

---

## Project Structure

```
OOP ALP/
├── src/banksampah/
│   ├── model/                      <- domain classes (no Swing/UI imports here)
│   │   ├── WasteCondition.java        enum for waste condition & price multiplier
│   │   ├── Recyclable.java            interface for recyclable waste types
│   │   ├── WasteCategory.java         recursive category tree (Plastic > PET > Bottles)
│   │   ├── WasteItem.java             abstract base class for weighed items
│   │   ├── OrganicWaste.java          subclass (composted, does not implement Recyclable)
│   │   ├── PlasticWaste.java          subclass (implements Recyclable)
│   │   ├── PaperWaste.java            subclass (implements Recyclable)
│   │   ├── MetalWaste.java            subclass (implements Recyclable)
│   │   ├── Withdrawal.java            cash withdrawal record
│   │   ├── SavingsAccount.java        resident balance & withdrawal list
│   │   ├── Resident.java              registered waste bank member
│   │   ├── Deposit.java               one weighing transaction containing WasteItems
│   │   ├── MonthlyReport.java         monthly summary + anonymous Comparator<Resident>
│   │   └── WasteBank.java             main controller (queue, undo stack, deposits)
│   ├── ui/
│   │   └── BankSampahFrame.java    <- barebone JFrame (to be discussed with UI person)
│   └── Main.java                   <- app entry point
└── README.md
```

### IntelliJ Setup

1. **File -> Open** -> pick the `OOP ALP` folder.
2. Make sure `src` is marked as **Sources Root** (right-click `src` -> **Mark Directory as -> Sources Root**).
3. Use **JDK 17** or newer in Project Structure.

---

## How the Classes Connect

`BankSampahFrame` (UI) only talks to `WasteBank` and reads values through getters. All calculations, balance updates, queue handling, and undo logic happen inside `banksampah.model`.

```
                         +-------------------+
                         |  BankSampahFrame  | (UI calls WasteBank methods)
                         +---------+---------+
                                   |
                                   v
+---------------+  uses  +-------------------+  aggregates (0..*)  +--------------+
| MonthlyReport |<-------|     WasteBank     |o------------------->|   Resident   |
+-------+-------+        |  (queue & stack)  |                     +------+-------+
        | uses           +--+-------------+--+                            | composes (1)
        v                   |             |                               v
+----------------------+    |             | composes (0..*)       +----------------+
|   MonthlyReport$1    |    |             +----------+            | SavingsAccount |
|  (anonymous class)   |    | composes (1)           |            +-------+--------+
| Comparator<Resident> |    | (categoryRoot)         v                    | composes (0..*)
+----------------------+    |                  +-----------+              v
                            |                  |  Deposit  |----->+--------------+
                            |                  +-----+-----+ (1)  |  Withdrawal  |
                            |                        | resident   +--------------+
                            |                        | (points to Resident)
                            |                        |
                            |                        | aggregates (1..*)
                            v                        v
                   +-----------------+        +-------------+  associates (1)  +----------------+
            +-----*|  WasteCategory  |<-------|  WasteItem  |----------------->| WasteCondition |
   composes |      |   (recursive)   |  (1)   | (abstract)  |                  |     (enum)     |
  (0..* sub)+----->+-----------------+        +------^------+                  +----------------+
                                                     | extends
                       +-------------------+---------+---------+-------------------+
                       |                   |                   |                   |
               +-------+------+    +-------+------+    +-------+------+    +-------+------+
               | OrganicWaste |    | PlasticWaste |    |  PaperWaste  |    |  MetalWaste  |
               +--------------+    +-------+------+    +-------+------+    +-------+------+
               (not Recyclable)            |                   |                   |
                                           +-------------------+-------------------+
                                                               | implements
                                                               v
                                                        +--------------+
                                                        |  Recyclable  |
                                                        | (interface)  |
                                                        +--------------+
```

### Relationship Summary

| Class | Relationship | Target | How it works in code |
|---|---|---|---|
| `Resident` | Composition (`1` to `1`) | `SavingsAccount` | `Resident` creates `new SavingsAccount()` inside its constructor. |
| `SavingsAccount` | Composition (`1` to `0..*`) | `Withdrawal` | `withdraw(...)` creates `new Withdrawal(...)` inside `SavingsAccount` and stores it. |
| `WasteCategory` | Self-Composition (`0..1` to `0..*`) | `WasteCategory` | Each category holds `List<WasteCategory> subcategories` and sums weights recursively. |
| `WasteItem` | Association (`0..*` to `1`) | `WasteCategory`, `WasteCondition` | Each item points to its category node and its cleanliness condition. |
| `OrganicWaste`, `PlasticWaste`, `PaperWaste`, `MetalWaste` | Inheritance (`extends`) | `WasteItem` | All 4 call `super(weightKg, category, condition)` and override `pricePerKg()`. |
| `PlasticWaste`, `PaperWaste`, `MetalWaste` | Realization (`implements`) | `Recyclable` | Implement `recyclingMethod()`. `OrganicWaste` does not implement it because organic waste is composted. |
| `Deposit` | Association (`0..*` to `1`) | `Resident` | Tracks which resident owns this deposit so `WasteBank` knows whose account to credit or reverse. |
| `Deposit` | Aggregation (`1` to `1..*`) | `WasteItem` | Items are created outside and added with `addItem(item)`. |
| `WasteBank` | Aggregation (`1` to `0..*`) | `Resident` | Stores registered residents (`List<Resident>`) and the waiting line (`Queue<Resident>`). |
| `WasteBank` | Composition (`1` to `1` / `0..*`) | `WasteCategory`, `Deposit` | Owns `categoryRoot`, full deposit list `deposits`, and undo stack `history` (`Deque<Deposit>`). |
| `WasteBank` | Dependency (`uses`) | `MonthlyReport` | `generateMonthlyReport(month)` creates a `MonthlyReport` and passes `deposits`, `categoryRoot`, and `residents`. |
| `MonthlyReport` | Anonymous Class | `Comparator<Resident>` | `generate(...)` uses `new Comparator<Resident>() { ... }` to sort residents by balance descending. |

### Suggested Task Split

1. **Part 1 (Accounts & Residents):** `Withdrawal`, `SavingsAccount`, `Resident`
2. **Part 2 (Waste Types & Pricing):** `WasteCondition`, `Recyclable`, `WasteItem`, `OrganicWaste`, `PlasticWaste`, `PaperWaste`, `MetalWaste`
3. **Part 3 (Category Tree, Deposits & Report):** `WasteCategory`, `Deposit`, `MonthlyReport`
4. **Part 4 (Main Controller & UI):** `WasteBank`, `BankSampahFrame`, `Main`

---

## Part 1: `Withdrawal`, `SavingsAccount`, `Resident`

### `Withdrawal`

| Method | Returns | Rule |
|---|---|---|
| `Withdrawal(long amount, LocalDate date)` | - | Throw `IllegalArgumentException` if `amount <= 0` or `date == null`. Store both. |
| `getAmount()` | `long` | Amount withdrawn in Rupiah. |
| `getDate()` | `LocalDate` | Date of withdrawal. |

### `SavingsAccount`

Do not add `setBalance()`. Every change to `balance` goes through `deposit`, `withdraw`, or `reverse`.

| Method | Returns | Rule |
|---|---|---|
| `SavingsAccount()` | - | `balance` starts at `0L`, `withdrawals` starts empty. |
| `deposit(long amount)` | `void` | Throw `IllegalArgumentException` if `amount <= 0`. Add `amount` to `balance`. |
| `withdraw(long amount)` | `Withdrawal` | Calls `withdraw(amount, LocalDate.now())`. |
| `withdraw(long amount, LocalDate date)` | `Withdrawal` | Throw `IllegalArgumentException` if `amount <= 0`, `date == null`, or `amount > balance`. Withdrawing the full balance (`amount == balance`, leaving `0`) is allowed. Subtract `amount`, create `new Withdrawal(amount, date)`, add to `withdrawals`, and return it. |
| `canReverse(long amount)` | `boolean` | Return `amount > 0 && balance >= amount`. Checked by `WasteBank.undoLastDeposit()` before popping the undo stack. |
| `reverse(long amount)` | `void` | If `!canReverse(amount)`, throw `IllegalStateException` (for example, the resident already withdrew that money). Otherwise subtract `amount` from `balance`. |
| `getBalance()` | `long` | Current balance. |
| `getWithdrawals()` | `List<Withdrawal>` | Return a copy (`new ArrayList<>(withdrawals)`), not the internal list. |

### `Resident`

| Method | Returns | Rule |
|---|---|---|
| `Resident(String id, String name)` | - | Calls `this(id, name, "")`. |
| `Resident(String id, String name, String address)` | - | Throw `IllegalArgumentException` if `id` or `name` is `null` or blank. If `address == null`, store `""`. Create `this.account = new SavingsAccount()`. |
| `getId()` / `getName()` / `getAddress()` | `String` | Return the matching field. |
| `getAccount()` | `SavingsAccount` | Return this resident's `SavingsAccount`. |

---

## Part 2: `WasteCondition`, `Recyclable`, `WasteItem`, and Subclasses

### `WasteCondition`

Constants: `CLEAN(1.0)`, `MIXED(0.7)`, `CONTAMINATED(0.3)`.

| Method | Returns | Rule |
|---|---|---|
| `getMultiplier()` | `double` | Returns `1.0`, `0.7`, or `0.3`. |
| `applyTo(long baseValue)` | `long` | Throw `IllegalArgumentException` if `baseValue < 0`. Return `Math.round(baseValue * multiplier)`. |

### `WasteItem`

| Method | Returns | Rule |
|---|---|---|
| `protected WasteItem(double weightKg, WasteCategory category, WasteCondition condition)` | - | Throw `IllegalArgumentException` if `weightKg <= 0`, `category == null`, or `condition == null`. Store all three. |
| `getWeightKg()` / `getCategory()` / `getCondition()` | - | Return the matching field. |
| `pricePerKg()` | `long` | `abstract` - implemented by each subclass. |
| `getValue()` | `long` | `long raw = Math.round(weightKg * pricePerKg());` then `return condition.applyTo(raw);`. |
| `describe()` | `String` | Short summary line showing category name, weight, condition, `pricePerKg()`, and `getValue()`. |

### Waste Subclasses

All 4 subclasses call `super(weightKg, category, condition)` first in their constructor and override `pricePerKg()`. Suggested default rates (we can adjust numbers together if needed, just keep them consistent):

| Subclass | `Recyclable`? | Extra Field | Suggested `pricePerKg()` | `recyclingMethod()` |
|---|---|---|---|---|
| `OrganicWaste` | No | `boolean compostReady` | `compostReady ? 1_500L : 800L` | *(not applicable)* |
| `PlasticWaste` | Yes | `String resinCode` | `"PET"` -> `5_000L`, `"HDPE"` -> `3_500L`, other -> `2_000L` (reject null/blank `resinCode`) | Short text on washing, sorting by resin, shredding |
| `PaperWaste` | Yes | `boolean cardboard` | `cardboard ? 3_000L : 2_000L` | Short text on keeping dry, flattening, repulping |
| `MetalWaste` | Yes | `boolean aluminum` | `aluminum ? 12_000L : 4_500L` | Short text on crushing, separating, melting |

---

## Part 3: `WasteCategory`, `Deposit`, `MonthlyReport`

### `WasteCategory`

Represents a category tree like `All Waste` -> `Plastic` -> `PET` -> `Bottles`.

| Method | Returns | Rule |
|---|---|---|
| `WasteCategory(String name)` | - | Throw `IllegalArgumentException` if `name` is `null` or blank. `collectedKg` starts at `0.0`. |
| `addSubcategory(WasteCategory c)` | `void` | Throw `IllegalArgumentException` if `c == null`, `c == this`, `c.containsCategory(this)` (cycle), or a direct child already has the same name (case-insensitive). Add `c` to `subcategories`. |
| `addWeight(double kg)` | `void` | Throw `IllegalArgumentException` if `kg <= 0`. Add `kg` to `this.collectedKg` only (do **not** manually add to parent categories, since `totalWeight()` adds children up automatically). |
| `removeWeight(double kg)` | `void` | Throw `IllegalArgumentException` if `kg <= 0` or `kg > collectedKg + 1e-9`. Subtract `kg`; if `< 1e-9`, set to `0.0` to avoid `-0.00` float drift. |
| `totalWeight()` | `double` | **Recursive:** `this.collectedKg` + sum of `child.totalWeight()` for every child in `subcategories`. |
| `findCategory(String targetName)` | `WasteCategory` | **Recursive:** return `null` if `targetName == null`; return `this` if `name.equalsIgnoreCase(targetName)`; otherwise search children recursively and return the first non-null match. |
| `containsCategory(WasteCategory target)` | `boolean` | **Recursive:** return `true` if `this == target` or any child's `containsCategory(target)` is `true`. |

### `Deposit`

| Method | Returns | Rule |
|---|---|---|
| `Deposit(Resident resident, LocalDate date)` | - | Throw `IllegalArgumentException` if `resident == null` or `date == null`. |
| `addItem(WasteItem item)` | `void` | Throw `IllegalArgumentException` if `item == null`. Add to `items`. |
| `getRecyclableItems()` | `List<Recyclable>` | Loop over `items`; if `item instanceof Recyclable r`, add `r` to the returned list. |
| `getTotalWeight()` | `double` | Sum `item.getWeightKg()` across `items`. |
| `getTotalValue()` | `long` | Sum `item.getValue()` across `items` polymorphically (no `instanceof` checks on waste types). |

### `MonthlyReport`

| Method | Returns | Rule |
|---|---|---|
| `MonthlyReport(YearMonth month)` | - | Throw `IllegalArgumentException` if `month == null`. |
| `generate(List<Deposit> deposits, WasteCategory categoryRoot, List<Resident> residents)` | `String` | 1. Filter `deposits` where `YearMonth.from(d.getDate()).equals(month)`.<br>2. Walk `categoryRoot` recursively with indentation to print how many kg were collected in each category/subcategory during that month (use `node.containsCategory(item.getCategory())`).<br>3. Sort `rankedResidents` using the `new Comparator<Resident>() { ... }` anonymous class already in the file (**do not convert this to a lambda**, we need an anonymous class for the project requirements).<br>4. Return the formatted report string. |

---

## Part 4: `WasteBank`

Holds the weighing line (`Queue<Resident> weighingQueue`) and the undo stack (`Deque<Deposit> history`), both backed by `ArrayDeque`.

| Method | Queue/Stack Op | Rule |
|---|---|---|
| `registerResident(Resident r)` | `List.add` | Throw `IllegalArgumentException` if `r == null` or `findResidentById(r.getId()) != null`. Add to `residents`. |
| `findResidentById(String id)` | search | Return matching `Resident` (using `.equals`), or `null` if not found. |
| `joinQueue(Resident r)` | `offer` | Reject `r == null` or unregistered resident (`IllegalArgumentException`), and reject if already in `weighingQueue` (`IllegalStateException`). Call `weighingQueue.offer(r)`. |
| `nextInQueue()` | `peek` | Return `weighingQueue.peek()` (`null` if empty). |
| `serveNext()` | `poll` | Return `weighingQueue.poll()` (`null` if empty). |
| `waitingCount()` | `size` | Return `weighingQueue.size()`. |
| `recordDeposit(Deposit d)` | `push` | Reject `d == null`, unregistered resident, or empty `d.getItems()`. Add each item's weight to its `WasteCategory`, credit `d.getResident().getAccount().deposit(d.getTotalValue())`, add `d` to `deposits`, and `history.push(d)`. |
| `peekLastDeposit()` | `peek` | Return `history.peek()` (`null` if empty). |
| `undoLastDeposit()` | `peek` -> `pop` | 1. `Deposit last = history.peek();` -> if `null`, return `null`.<br>2. Check `last.getResident().getAccount().canReverse(last.getTotalValue())` **before** popping. If `false`, throw `IllegalStateException` and change nothing.<br>3. Pop `history.pop()`, call `account.reverse(...)`, call `removeWeight(...)` on each item's category, remove `last` from the end of `deposits`, and return `last`. |
| `generateMonthlyReport(YearMonth month)` | `MonthlyReport` | Create `new MonthlyReport(month)` and call `generate(deposits, categoryRoot, residents)`. |

---

## Quick Examples to Check Your Logic

### 1. Pricing & Category Rollup

Tree: `All Waste` -> `Plastic` -> `PET` -> `Bottles`.

Siti (`R01`, balance `Rp 0`) deposits:
- `PlasticWaste`: `2.5 kg`, category `Bottles`, `CLEAN (1.0)`, `"PET"` (`5,000/kg`) -> `2.5 * 5000 = 12,500` -> **`Rp 12,500`**
- `PaperWaste`: `3.0 kg`, category `Paper`, `MIXED (0.7)`, `cardboard = true` (`3,000/kg`) -> `3.0 * 3000 = 9,000` -> `Math.round(9000 * 0.7)` = **`Rp 6,300`**

After `recordDeposit(deposit)`:
- Siti's balance = **`Rp 18,800`**
- `Bottles.getCollectedKg()` = `2.5`, `PET.getCollectedKg()` = `0.0`, `Plastic.getCollectedKg()` = `0.0`
- `Plastic.totalWeight()` = **`2.5 kg`** (summed recursively from `Bottles`)
- `All Waste.totalWeight()` = **`5.5 kg`**

### 2. Undo After Withdrawal

If Siti withdraws `Rp 15,000` right after depositing (leaving `Rp 3,800`), and someone clicks Undo:
- `undoLastDeposit()` peeks at Siti's `Rp 18,800` deposit, sees `canReverse(18_800)` is `false` (balance is only `3,800`), and throws `IllegalStateException`.
- Siti's balance stays `Rp 3,800`, `All Waste.totalWeight()` stays `5.5 kg`, and the deposit stays on `history`.

If Siti had **not** withdrawn anything (balance still `Rp 18,800`), `undoLastDeposit()` pops the deposit, brings her balance back to `Rp 0`, and brings `All Waste.totalWeight()` back to `0.0 kg`.

---

## Things to Watch Out For

- **Don't replace the anonymous `Comparator` in `MonthlyReport` with a lambda.** IntelliJ might suggest turning `new Comparator<Resident>() { ... }` into `(a, b) -> ...`, ignore that warning because an anonymous class is one of the required project features.
- **Check `canReverse()` with `history.peek()` before calling `history.pop()`.** If you pop first and `reverse()` fails, the deposit is lost from the stack.
- **Only call `addWeight()` on the item's own category node.** Don't also add weight to its parent categories, or `totalWeight()` will count the same item multiple times.
- **Keep fields `private` and return list copies (`new ArrayList<>(...)`).** Don't expose `weighingQueue`, `history`, or raw internal lists.
- **Don't rename classes, packages, constructors, or public methods** without checking in our group chat first so everyone's code keeps compiling.
