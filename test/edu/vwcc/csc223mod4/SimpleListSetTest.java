package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for the worked example SimpleListSet. They pass on a fresh copy.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class SimpleListSetTest {

    @Test
    void aNewSetIsEmpty() {
        SimpleListSet<Car> carSet = new SimpleListSet<>();
        assertEquals(0, carSet.size());
        assertFalse(carSet.contains(new Car("448A69", "1965 Mustang")));
    }

    @Test
    void storesTheFourGaddisCars() {
        SimpleListSet<Car> carSet = new SimpleListSet<>();
        assertTrue(carSet.add(new Car("227H54", "1997 Volkswagen")));
        assertTrue(carSet.add(new Car("448A69", "1965 Mustang")));
        assertTrue(carSet.add(new Car("453B55", "2007 Porsche")));
        assertTrue(carSet.add(new Car("177R60", "1980 BMW")));
        assertEquals(4, carSet.size());
    }

    @Test
    void findsAnEqualCarThatIsADifferentObject() {
        SimpleListSet<Car> carSet = gaddisCars();
        Car mustang = new Car("448A69", "1965 Mustang");
        assertTrue(carSet.contains(mustang));
    }

    @Test
    void doesNotFindACarThatWasNeverAdded() {
        SimpleListSet<Car> carSet = gaddisCars();
        Car plymouth = new Car("911C87", "2000 Plymouth");
        assertFalse(carSet.contains(plymouth));
    }

    @Test
    void refusesASecondCarWithTheSameVin() {
        SimpleListSet<Car> carSet = gaddisCars();
        assertFalse(carSet.add(new Car("448A69", "1965 Mustang")));
        assertEquals(4, carSet.size());
    }

    @Test
    void refusesToAddBananaAgain() {
        // The fruit from Gaddis's HashSetDemo1 program.
        SimpleListSet<String> fruitSet = new SimpleListSet<>();
        fruitSet.add("Apple");
        fruitSet.add("Banana");
        fruitSet.add("Pear");
        fruitSet.add("Strawberry");

        // The same letters in a different String object.
        assertFalse(fruitSet.add(new String("Banana")));
        assertEquals(4, fruitSet.size());
    }

    // Builds a set of the four cars from Gaddis's CarHashSet program.
    private static SimpleListSet<Car> gaddisCars() {
        SimpleListSet<Car> carSet = new SimpleListSet<>();
        carSet.add(new Car("227H54", "1997 Volkswagen"));
        carSet.add(new Car("448A69", "1965 Mustang"));
        carSet.add(new Car("453B55", "2007 Porsche"));
        carSet.add(new Car("177R60", "1980 BMW"));
        return carSet;
    }
}
