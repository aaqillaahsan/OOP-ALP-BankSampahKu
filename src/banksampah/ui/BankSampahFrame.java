package banksampah.ui;

import banksampah.model.WasteBank;
import javax.swing.JFrame;

/**
 * Barebone main window placeholder until we discuss UI layout together.
 *
 * UI components should call methods on wasteBank (and getters on model objects)
 * rather than doing balance or pricing calculations directly in the UI.
 */
public class BankSampahFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private final WasteBank wasteBank;

    public BankSampahFrame(WasteBank wasteBank) {
        super(wasteBank.getName());
        this.wasteBank = wasteBank;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // TODO: add UI panels and listeners once agreed with UI teammate
    }

    public WasteBank getWasteBank() {
        return wasteBank;
    }
}
