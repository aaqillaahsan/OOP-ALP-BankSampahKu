package banksampah.model;

/**
 * Implemented by waste types that can be recycled into raw material
 * (PlasticWaste, PaperWaste, MetalWaste). OrganicWaste is left out on purpose
 * because it is composted instead.
 *
 * Collected through Deposit.getRecyclableItems().
 */
public interface Recyclable {

    /**
     * Returns short instructions on how this waste type is recycled.
     */
    String recyclingMethod();
}
