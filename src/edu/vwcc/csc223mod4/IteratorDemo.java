package edu.vwcc.csc223mod4;

import java.util.Collection;
import java.util.Iterator;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 18.1 (Code Listing 18-2).
 */
public class IteratorDemo {

    /**
     * Adds up the lengths of all the names in a collection. For Gaddis's
     * list Anna, Bob, Carlos, Debby the answer is 4 + 3 + 6 + 5 = 18.
     *
     * @param nameList the collection of names
     * @return the total number of characters in all the names
     */
    public static int totalLength(Collection<String> nameList) {
        int total = 0;

        // Get the iterator to the collection.
        Iterator<String> iter = nameList.iterator();

        // hasNext asks whether an element is left. next returns it and
        // moves past it. Call next once for each pass of the loop.
        while (iter.hasNext()) {
            String name = iter.next();
            total += name.length();
        }

        return total;
    }

    /**
     * Removes the first name that equals a value.
     *
     * @param nameList the collection of names
     * @param value the name to remove
     * @return true if a name was removed, false if the value was not found
     */
    public static boolean removeName(Collection<String> nameList, String value) {
        Iterator<String> iter = nameList.iterator();

        while (iter.hasNext()) {
            String name = iter.next();
            if (name.equals(value)) {
                // The iterator's remove deletes the element that next
                // just returned. Calling nameList.remove here instead
                // would break the iterator.
                iter.remove();
                return true;
            }
        }

        return false;
    }
}
