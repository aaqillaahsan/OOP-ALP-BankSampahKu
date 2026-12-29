package banksampah;

import banksampah.model.WasteBank;
import banksampah.ui.BankSampahFrame;
import javax.swing.SwingUtilities;

/**
 * App entry point. Kept minimal until initial category setup and UI are finalized.
 */
public class Main {

    public static void main(String[] args) {
        // TODO: set up default WasteCategory tree before launching window
        WasteBank wasteBank = new WasteBank("BankSampahKu");

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                BankSampahFrame frame = new BankSampahFrame(wasteBank);
                frame.setVisible(true);
            }
        });
    }
}
