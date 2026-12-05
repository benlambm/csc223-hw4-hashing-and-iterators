package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for the worked example IteratorDemo. They pass on a fresh copy.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class IteratorDemoTest {

    @Test
    void totalLengthAddsUpTheGaddisNames() {
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos", "Debby");
        assertEquals(18, IteratorDemo.totalLength(nameList));
    }

    @Test
    void totalLengthOfAnEmptyListIsZero() {
        ArrayList<String> nameList = new ArrayList<>();
        assertEquals(0, IteratorDemo.totalLength(nameList));
    }

    @Test
    void totalLengthWorksOnAHashSetToo() {
        // The names from Gaddis's HashSet example. A set has an iterator
        // too, so the same loop works on it.
        HashSet<String> nameSet =
                new HashSet<>(List.of("Chris", "David", "Katherine", "Kenny"));
        assertEquals(24, IteratorDemo.totalLength(nameSet));
    }

    @Test
    void removeNameRemovesBobFromTheGaddisNames() {
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos", "Debby");
        assertTrue(IteratorDemo.removeName(nameList, "Bob"));
        assertEquals(List.of("Anna", "Carlos", "Debby"), nameList);
    }

    @Test
    void removeNameReturnsFalseAndChangesNothingWhenTheNameIsMissing() {
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos", "Debby");
        assertFalse(IteratorDemo.removeName(nameList, "Ephraim"));
        assertEquals(List.of("Anna", "Bob", "Carlos", "Debby"), nameList);
    }

    @Test
    void removeNameRemovesOnlyTheFirstMatch() {
        ArrayList<String> nameList = listOf("Bob", "Anna", "Bob");
        assertTrue(IteratorDemo.removeName(nameList, "Bob"));
        assertEquals(List.of("Anna", "Bob"), nameList);
    }

    // Builds a list that holds the names given, the way Gaddis's programs
    // do it. Unlike List.of, this list can be changed.
    private static ArrayList<String> listOf(String... names) {
        ArrayList<String> nameList = new ArrayList<>();
        for (String name : names) {
            nameList.add(name);
        }
        return nameList;
    }
}
