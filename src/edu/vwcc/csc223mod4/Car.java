package edu.vwcc.csc223mod4;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 18.3 (Code Listing 18-8).
 *
 * The Car class stores a VIN (Vehicle Identification Number) and a
 * description for a car. Two Car objects are equal when they have the
 * same VIN. The description does not count.
 */
public class Car {

    private String vin;          // Vehicle Identification Number
    private String description;  // Car description

    /**
     * Creates a car.
     *
     * @param v the VIN for the car
     * @param desc the description of the car
     */
    public Car(String v, String desc) {
        vin = v;
        description = desc;
    }

    /**
     * Gets the VIN.
     *
     * @return the car's VIN
     */
    public String getVin() {
        return vin;
    }

    /**
     * Gets the description.
     *
     * @return the car's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Describes the car in one line.
     *
     * @return a string containing the VIN and description
     */
    @Override
    public String toString() {
        return "VIN: " + vin + "\tDescription: " + description;
    }

    /**
     * Gets a hash code for this car. The VIN decides whether two cars are
     * equal, so the VIN also makes the hash code. The String class already
     * knows how to turn its characters into a hash code.
     *
     * @return a hash code for this car
     */
    @Override
    public int hashCode() {
        return vin.hashCode();
    }

    /**
     * Tests whether another object is a car with the same VIN.
     *
     * The parameter type must be Object, not Car. A HashSet calls
     * equals(Object), and the @Override line makes the compiler check that
     * this header matches.
     *
     * @param obj another object to compare this car to
     * @return true if obj is a Car with the same VIN, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        // Make sure the other object is a Car.
        if (obj == null || !(obj instanceof Car)) {
            return false;
        } else {
            // Both are cars: get a reference to the other object as a
            // Car and check whether the VINs are the same.
            Car tempCar = (Car) obj;
            return vin.equals(tempCar.vin);
        }
    }
}
