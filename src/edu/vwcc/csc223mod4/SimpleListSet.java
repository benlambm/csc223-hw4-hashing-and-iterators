package edu.vwcc.csc223mod4;

import java.util.ArrayList;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * A set that keeps all of its elements in one list. To find an element it
 * searches the list from the beginning, calling equals on each element.
 * That is the sequential search Gaddis describes at the start of section
 * 18.3. It is correct, but it gets slower as the set grows, because every
 * element may have to be checked.
 *
 * @param <E> the type of the elements
 */
public class SimpleListSet<E> {

    private ArrayList<E> list;  // every element in the set

    /**
     * Creates an empty set.
     */
    public SimpleListSet() {
        list = new ArrayList<>();
    }

    /**
     * Adds an element, unless an equal element is already in the set.
     *
     * @param e the element to add
     * @return true if e was added, false if the set already held an equal
     *         element
     */
    public boolean add(E e) {
        // A set does not allow duplicates, so search before storing.
        for (E element : list) {
            if (element.equals(e)) {
                return false;   // already here: do not store it
            }
        }
        list.add(e);
        return true;
    }

    /**
     * Tests whether the set holds an element equal to an object.
     *
     * @param o the object to search for
     * @return true if an equal element is in the set, false otherwise
     */
    public boolean contains(Object o) {
        for (E element : list) {
            if (element.equals(o)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the number of elements.
     *
     * @return the number of elements in the set
     */
    public int size() {
        return list.size();
    }
}
