package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for the worked example Car. They pass on a fresh copy.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class CarTest {

    @Test
    void twoCarsWithTheSameVinAreEqual() {
        // Two separate objects that hold the same data.
        Car first = new Car("448A69", "1965 Mustang");
        Car second = new Car("448A69", "1965 Mustang");
        assertTrue(first.equals(second));
    }

    @Test
    void theDescriptionDoesNotCount() {
        Car first = new Car("448A69", "1965 Mustang");
        Car second = new Car("448A69", "a red convertible");
        assertTrue(first.equals(second));
    }

    @Test
    void equalsReturnsFalseForADifferentVinForNullAndForAString() {
        Car mustang = new Car("448A69", "1965 Mustang");
        Car porsche = new Car("453B55", "2007 Porsche");
        assertFalse(mustang.equals(porsche));

        Object nothing = null;
        assertFalse(mustang.equals(nothing));

        // A String is not a Car, even when it holds the car's VIN.
        Object notACar = "448A69";
        assertFalse(mustang.equals(notACar));
    }

    @Test
    void equalCarsReturnEqualHashCodes() {
        Car first = new Car("448A69", "1965 Mustang");
        Car second = new Car("448A69", "a red convertible");
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void aHashSetFindsACarByItsVin() {
        HashSet<Car> carSet = gaddisCars();

        // This one is in the set.
        Car mustang = new Car("448A69", "1965 Mustang");
        assertTrue(carSet.contains(mustang));

        // This one is not in the set.
        Car plymouth = new Car("911C87", "2000 Plymouth");
        assertFalse(carSet.contains(plymouth));
    }

    @Test
    void aHashSetRefusesASecondCarWithTheSameVin() {
        HashSet<Car> carSet = gaddisCars();
        assertFalse(carSet.add(new Car("448A69", "1965 Mustang")));
        assertEquals(4, carSet.size());
    }

    // Builds the set of four cars from Gaddis's CarHashSet program.
    private static HashSet<Car> gaddisCars() {
        HashSet<Car> carSet = new HashSet<>();
        carSet.add(new Car("227H54", "1997 Volkswagen"));
        carSet.add(new Car("448A69", "1965 Mustang"));
        carSet.add(new Car("453B55", "2007 Porsche"));
        carSet.add(new Car("177R60", "1980 BMW"));
        return carSet;
    }
}
