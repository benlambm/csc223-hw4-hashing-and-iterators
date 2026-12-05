package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for your SimpleHashSet class. They fail until you write add and
 * contains.
 *
 * A test that runs longer than 2 seconds is stopped and fails. That almost
 * always means a loop that never ends.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class SimpleHashSetTest {

    @Test
    void aNewSetIsEmpty() {
        SimpleHashSet<Car> carSet = new SimpleHashSet<>();
        assertEquals(0, carSet.size());
        assertEquals(16, carSet.bucketCount());
        for (int index = 0; index < 16; index++) {
            assertEquals(0, carSet.bucketSize(index));
        }
        assertFalse(carSet.contains(new Car("448A69", "1965 Mustang")));
    }

    @Test
    void addsOneElementAndFindsIt() {
        SimpleHashSet<Car> carSet = new SimpleHashSet<>();
        assertTrue(carSet.add(new Car("448A69", "1965 Mustang")));
        assertEquals(1, carSet.size());
        assertTrue(carSet.contains(new Car("448A69", "1965 Mustang")));
    }

    @Test
    void storesTheFourGaddisCars() {
        SimpleHashSet<Car> carSet = new SimpleHashSet<>();
        assertTrue(carSet.add(new Car("227H54", "1997 Volkswagen")));
        assertTrue(carSet.add(new Car("448A69", "1965 Mustang")));
        assertTrue(carSet.add(new Car("453B55", "2007 Porsche")));
        assertTrue(carSet.add(new Car("177R60", "1980 BMW")));
        assertEquals(4, carSet.size());
    }

    @Test
    void findsAnEqualCarThatIsADifferentObject() {
        SimpleHashSet<Car> carSet = gaddisCars(16);

        // This Car holds the same VIN as one in the set, but it is a
        // different object. equals says the two are equal. The == operator
        // says they are not.
        Car mustang = new Car("448A69", "1965 Mustang");
        assertTrue(carSet.contains(mustang));
    }

    @Test
    void doesNotFindACarThatWasNeverAdded() {
        SimpleHashSet<Car> carSet = gaddisCars(16);
        Car plymouth = new Car("911C87", "2000 Plymouth");
        assertFalse(carSet.contains(plymouth));
    }

    @Test
    void refusesADuplicate() {
        SimpleHashSet<Car> carSet = gaddisCars(16);
        assertFalse(carSet.add(new Car("448A69", "1965 Mustang")));
        assertEquals(4, carSet.size());

        // The fruit from Gaddis's HashSetDemo1 program.
        SimpleHashSet<String> fruitSet = new SimpleHashSet<>();
        fruitSet.add("Apple");
        fruitSet.add("Banana");
        fruitSet.add("Pear");
        fruitSet.add("Strawberry");
        assertFalse(fruitSet.add(new String("Banana")));
        assertEquals(4, fruitSet.size());
    }

    @Test
    void putsEachElementInTheBucketForItsHashCode() {
        // An Integer's hash code is its own value. With 16 buckets, 3 goes
        // in bucket 3. The numbers 5, 21, and 37 all leave a remainder of 5
        // when divided by 16, so all three go in bucket 5.
        SimpleHashSet<Integer> numberSet = new SimpleHashSet<>();
        numberSet.add(3);
        numberSet.add(5);
        numberSet.add(21);
        numberSet.add(37);

        for (int index = 0; index < 16; index++) {
            if (index == 3) {
                assertEquals(1, numberSet.bucketSize(index));
            } else if (index == 5) {
                assertEquals(3, numberSet.bucketSize(index));
            } else {
                assertEquals(0, numberSet.bucketSize(index));
            }
        }
    }

    @Test
    void findsBothCarsThatShareABucket() {
        SimpleHashSet<Car> carSet = gaddisCars(16);

        // The Volkswagen and the Porsche have different hash codes, but
        // both hash codes lead to bucket 0.
        assertEquals(2, carSet.bucketSize(0));
        assertEquals(1, carSet.bucketSize(12));     // the Mustang
        assertEquals(1, carSet.bucketSize(11));     // the BMW
        assertEquals(0, carSet.bucketSize(9));      // where a Plymouth would go

        // The first car in bucket 0, then the last car in bucket 0.
        assertTrue(carSet.contains(new Car("227H54", "1997 Volkswagen")));
        assertTrue(carSet.contains(new Car("453B55", "2007 Porsche")));
    }

    @Test
    void keepsTwoDifferentStringsThatHaveTheSameHashCode() {
        // A collision: "Aa" and "BB" both have the hash code 2112, and
        // they are not equal. The set must keep both.
        SimpleHashSet<String> stringSet = new SimpleHashSet<>();
        assertTrue(stringSet.add("Aa"));
        assertTrue(stringSet.add("BB"));
        assertEquals(2, stringSet.size());
        assertTrue(stringSet.contains(new String("Aa")));
        assertTrue(stringSet.contains(new String("BB")));
        assertEquals(2, stringSet.bucketSize(stringSet.bucketIndex("Aa")));
    }

    @Test
    void stillWorksWhenEveryElementSharesOneBucket() {
        // A set with 1 bucket: every element collides with every other.
        SimpleHashSet<Car> carSet = gaddisCars(1);
        assertEquals(4, carSet.bucketSize(0));

        assertTrue(carSet.contains(new Car("227H54", "1997 Volkswagen")));  // added first
        assertTrue(carSet.contains(new Car("177R60", "1980 BMW")));         // added last
        assertTrue(carSet.contains(new Car("448A69", "1965 Mustang")));
        assertFalse(carSet.contains(new Car("911C87", "2000 Plymouth")));

        assertFalse(carSet.add(new Car("448A69", "1965 Mustang")));
        assertEquals(4, carSet.size());
    }

    @Test
    void doesNotFindAnObjectOfAnotherType() {
        // The String "448A69" has the same hash code as the Mustang, so it
        // leads to the Mustang's bucket. It is still not a Car.
        SimpleHashSet<Car> carSet = gaddisCars(16);
        assertFalse(carSet.contains("448A69"));
    }

    @Test
    void holdsOneHundredIntegersIncludingNegativeOnes() {
        // A negative Integer has a negative hash code.
        SimpleHashSet<Integer> numberSet = new SimpleHashSet<>();
        for (int number = -20; number <= 79; number++) {
            assertTrue(numberSet.add(number));
        }
        assertEquals(100, numberSet.size());

        for (int number = -20; number <= 79; number++) {
            assertTrue(numberSet.contains(number));
        }
        for (int number = -20; number <= 79; number++) {
            assertFalse(numberSet.add(number));
        }
        for (int number = 80; number <= 89; number++) {
            assertFalse(numberSet.contains(number));
        }
        assertEquals(100, numberSet.size());
    }

    // Builds a set of the four cars from Gaddis's CarHashSet program, in
    // the order he adds them.
    private static SimpleHashSet<Car> gaddisCars(int bucketCount) {
        SimpleHashSet<Car> carSet = new SimpleHashSet<>(bucketCount);
        carSet.add(new Car("227H54", "1997 Volkswagen"));
        carSet.add(new Car("448A69", "1965 Mustang"));
        carSet.add(new Car("453B55", "2007 Porsche"));
        carSet.add(new Car("177R60", "1980 BMW"));
        return carSet;
    }
}
