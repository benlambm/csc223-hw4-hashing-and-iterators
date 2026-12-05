package edu.vwcc.csc223mod4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for your removeShortNames method. They fail until you write it.
 *
 * A test that runs longer than 2 seconds is stopped and fails. That almost
 * always means a loop that never ends. A loop that calls hasNext must also
 * call next.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class NameFilterTest {

    @Test
    void removesAnnaAndBobFromTheGaddisNames() {
        // The same result as Gaddis's FilterDemo program.
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos", "Debby");
        assertEquals(2, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby"), nameList);
    }

    @Test
    void returnsZeroForAnEmptyList() {
        ArrayList<String> nameList = new ArrayList<>();
        assertEquals(0, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of(), nameList);
    }

    @Test
    void removesTheOnlyNameWhenItIsShort() {
        ArrayList<String> nameList = listOf("Bob");
        assertEquals(1, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of(), nameList);
    }

    @Test
    void keepsTheOnlyNameWhenItIsLong() {
        ArrayList<String> nameList = listOf("Carlos");
        assertEquals(0, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos"), nameList);
    }

    @Test
    void removesAShortNameAtTheFront() {
        ArrayList<String> nameList = listOf("Bob", "Carlos", "Debby");
        assertEquals(1, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby"), nameList);
    }

    @Test
    void removesAShortNameAtTheEnd() {
        ArrayList<String> nameList = listOf("Carlos", "Debby", "Bob");
        assertEquals(1, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby"), nameList);
    }

    @Test
    void removesNothingWhenNoNameIsShort() {
        ArrayList<String> nameList = listOf("Carlos", "Debby", "Ephraim");
        assertEquals(0, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby", "Ephraim"), nameList);
    }

    @Test
    void removesEveryNameWhenAllAreShort() {
        ArrayList<String> nameList = listOf("Anna", "Bob");
        assertEquals(2, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of(), nameList);
    }

    @Test
    void removesShortNamesThatAreSideBySide() {
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos");
        assertEquals(2, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos"), nameList);

        // The same short name three times, two of them side by side.
        ArrayList<String> repeats = listOf("Bob", "Bob", "Carlos", "Bob");
        assertEquals(3, NameFilter.removeShortNames(repeats, 4));
        assertEquals(List.of("Carlos"), repeats);
    }

    @Test
    void removesANameThatIsExactlyMaxLengthLong() {
        // "At most 3" removes Bob and keeps Anna, which has 4 letters.
        ArrayList<String> nameList = listOf("Anna", "Bob", "Carlos", "Debby");
        assertEquals(1, NameFilter.removeShortNames(nameList, 3));
        assertEquals(List.of("Anna", "Carlos", "Debby"), nameList);

        // "At most 5" removes Debby too, which has exactly 5 letters.
        ArrayList<String> again = listOf("Anna", "Bob", "Carlos", "Debby");
        assertEquals(3, NameFilter.removeShortNames(again, 5));
        assertEquals(List.of("Carlos"), again);
    }

    @Test
    void worksOnALinkedListAndOnAHashSet() {
        // Every collection has an iterator, so one method handles them all.
        LinkedList<String> nameList =
                new LinkedList<>(List.of("Anna", "Bob", "Carlos", "Debby", "Ephraim"));
        assertEquals(2, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby", "Ephraim"), nameList);

        // The names from Gaddis's HashSet example.
        HashSet<String> nameSet =
                new HashSet<>(List.of("Chris", "David", "Katherine", "Kenny"));
        assertEquals(3, NameFilter.removeShortNames(nameSet, 5));
        assertEquals(Set.of("Katherine"), nameSet);
    }

    @Test
    void removesWithTheIteratorAndNotWithTheCollection() {
        // This list refuses to remove anything itself. Only its iterator's
        // remove method works.
        IteratorOnlyList nameList = new IteratorOnlyList();
        nameList.add("Anna");
        nameList.add("Bob");
        nameList.add("Carlos");
        nameList.add("Debby");

        assertEquals(2, NameFilter.removeShortNames(nameList, 4));
        assertEquals(List.of("Carlos", "Debby"), nameList);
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

    /**
     * An ArrayList whose own removing methods are switched off. The remove
     * method of its iterator still works.
     */
    private static class IteratorOnlyList extends ArrayList<String> {

        private static final long serialVersionUID = 1L;

        private static final String MESSAGE = "Use the iterator's remove method";

        @Override
        public boolean remove(Object o) {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        public boolean removeIf(Predicate<? super String> filter) {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        public boolean removeAll(Collection<?> c) {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        public boolean retainAll(Collection<?> c) {
            throw new UnsupportedOperationException(MESSAGE);
        }
    }
}
