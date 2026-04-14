package CPSC233W26Project.interfaces;

/**
 * Represents an object that can be exported to a structured format.
 * <p>
 * This interface is useful for CSV export functionality.
 * <p>
 * As of current, this interface is a bit redundant as the exportFields functionality of all the Vehicles
 * are essentially equivalent.
 * However, for new classes outside the Vehicle family (eg. Drives, Records), this interface can be used
 * if we want that class' fields to be exported into a CSV.
 */
public interface Exportable {
    /**
     * Returns the object's data as an array of Strings in export order.
     *
     * @return array of field values for CSV or tabular export
     */
    String[] exportFields();
}
