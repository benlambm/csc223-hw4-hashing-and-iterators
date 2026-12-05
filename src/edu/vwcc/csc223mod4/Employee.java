package edu.vwcc.csc223mod4;

/**
 * YOUR TASK. Finish the Employee class by writing hashCode and equals.
 *
 * An Employee has a name and an ID number. Two Employee objects are equal
 * when they have the same ID number. The name does not count, in the same
 * way that a Car's description does not count.
 */
public class Employee {

    private String name;   // The employee's name
    private int idNumber;  // The employee's ID number

    /**
     * Creates an employee.
     *
     * @param n the employee's name
     * @param id the employee's ID number
     */
    public Employee(String n, int id) {
        name = n;
        idNumber = id;
    }

    /**
     * Gets the name.
     *
     * @return the employee's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the ID number.
     *
     * @return the employee's ID number
     */
    public int getIdNumber() {
        return idNumber;
    }

    /**
     * Describes the employee in one line.
     *
     * @return a string containing the ID number and name
     */
    @Override
    public String toString() {
        return "ID: " + idNumber + "\tName: " + name;
    }

    /**
     * Gets a hash code for this employee.
     *
     * Build it from the ID number and nothing else, because the ID number
     * is what equals compares. An int can serve as its own hash code:
     * Gaddis notes that the Integer class does exactly that.
     *
     * @return a hash code for this employee
     */
    @Override
    public int hashCode() {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("hashCode is not written yet");
    }

    /**
     * Tests whether another object is an employee with the same ID number.
     *
     * Follow the equals method in Car.java: reject null and any object
     * that is not an Employee, then cast and compare. idNumber is an int,
     * so compare the two ID numbers with ==.
     *
     * @param obj another object to compare this employee to
     * @return true if obj is an Employee with the same ID number, false
     *         otherwise
     */
    @Override
    public boolean equals(Object obj) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("equals is not written yet");
    }
}
