package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for your Employee class. They fail until you write hashCode and
 * equals.
 *
 * The employees are the ones Gaddis uses with his Employee class: Susan
 * Meyers 47899, Mark Jones 39119, and Joy Rogers 81774.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class EmployeeTest {

    @Test
    void twoEmployeesWithTheSameIdNumberAreEqual() {
        // Two separate objects that hold the same data.
        Employee first = new Employee("Susan Meyers", 47899);
        Employee second = new Employee("Susan Meyers", 47899);
        assertTrue(first.equals(second));
    }

    @Test
    void theNameDoesNotCount() {
        Employee first = new Employee("Susan Meyers", 47899);
        Employee second = new Employee("S. Meyers", 47899);
        assertTrue(first.equals(second));
    }

    @Test
    void differentIdNumbersAreNotEqualEvenWithTheSameName() {
        Employee first = new Employee("Susan Meyers", 47899);
        Employee second = new Employee("Susan Meyers", 47900);
        assertFalse(first.equals(second));
    }

    @Test
    void twoDifferentEmployeesAreNotEqualAskedEitherWay() {
        Employee susan = new Employee("Susan Meyers", 47899);
        Employee mark = new Employee("Mark Jones", 39119);
        assertFalse(susan.equals(mark));
        assertFalse(mark.equals(susan));
    }

    @Test
    void anEmployeeEqualsItself() {
        Employee susan = new Employee("Susan Meyers", 47899);
        Employee sameObject = susan;
        assertTrue(susan.equals(sameObject));
    }

    @Test
    void equalsReturnsFalseForNull() {
        Employee susan = new Employee("Susan Meyers", 47899);
        Object nothing = null;
        assertFalse(susan.equals(nothing));
    }

    @Test
    void equalsReturnsFalseForAnObjectOfAnotherClass() {
        Employee susan = new Employee("Susan Meyers", 47899);

        // None of these is an Employee, even though each one holds 47899.
        Object aString = "47899";
        Object anInteger = Integer.valueOf(47899);
        Object aCar = new Car("47899", "1965 Mustang");

        assertFalse(susan.equals(aString));
        assertFalse(susan.equals(anInteger));
        assertFalse(susan.equals(aCar));
    }

    @Test
    void equalEmployeesReturnTheSameHashCode() {
        Employee first = new Employee("Susan Meyers", 47899);
        Employee second = new Employee("S. Meyers", 47899);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void hashCodeReturnsTheSameValueEveryTime() {
        Employee susan = new Employee("Susan Meyers", 47899);
        int firstCall = susan.hashCode();
        int secondCall = susan.hashCode();
        assertEquals(firstCall, secondCall);
    }

    @Test
    void differentIdNumbersGiveDifferentHashCodes() {
        int susan = new Employee("Susan Meyers", 47899).hashCode();
        int mark = new Employee("Mark Jones", 39119).hashCode();
        int joy = new Employee("Joy Rogers", 81774).hashCode();
        assertNotEquals(susan, mark);
        assertNotEquals(susan, joy);
        assertNotEquals(mark, joy);
    }

    @Test
    void aHashSetFindsAnEmployeeByIdNumber() {
        HashSet<Employee> employeeSet = gaddisEmployees();

        // This one is in the set.
        assertTrue(employeeSet.contains(new Employee("Mark Jones", 39119)));

        // This one is not: the name matches, but the ID number does not.
        assertFalse(employeeSet.contains(new Employee("Mark Jones", 12345)));
    }

    @Test
    void aHashSetRefusesASecondEmployeeWithTheSameIdNumber() {
        HashSet<Employee> employeeSet = gaddisEmployees();
        assertFalse(employeeSet.add(new Employee("Joy Rogers", 81774)));
        assertEquals(3, employeeSet.size());
    }

    // Builds a HashSet that holds Gaddis's three employees.
    private static HashSet<Employee> gaddisEmployees() {
        HashSet<Employee> employeeSet = new HashSet<>();
        employeeSet.add(new Employee("Susan Meyers", 47899));
        employeeSet.add(new Employee("Mark Jones", 39119));
        employeeSet.add(new Employee("Joy Rogers", 81774));
        return employeeSet;
    }
}
