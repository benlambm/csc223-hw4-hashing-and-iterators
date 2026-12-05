package edu.vwcc.csc223mod4;

import java.util.ArrayList;

/**
 * YOUR TASK. Finish SimpleHashSet, a small version of Java's HashSet.
 *
 * A SimpleHashSet keeps its elements in buckets. An element's hash code
 * decides which bucket it belongs in, so add and contains look in one
 * bucket and never search the others. This is the procedure Gaddis gives
 * in pseudocode in section 18.3.
 *
 * Two things are left out to keep the class small. A real HashSet adds
 * buckets as it fills up, and this one keeps the number it starts with.
 * This one also does not accept null.
 *
 * @param <E> the type of the elements
 */
public class SimpleHashSet<E> {

    // buckets.get(0) is bucket 0, buckets.get(1) is bucket 1, and so on.
    // Each bucket is a list of the elements that belong in it.
    private ArrayList<ArrayList<E>> buckets;

    /**
     * Creates an empty set with 16 buckets, the number a new HashSet has.
     */
    public SimpleHashSet() {
        this(16);
    }

    /**
     * Creates an empty set with a chosen number of buckets.
     *
     * @param initialCapacity the number of buckets, at least 1
     */
    public SimpleHashSet(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("A set needs at least 1 bucket");
        }
        buckets = new ArrayList<>();
        for (int count = 0; count < initialCapacity; count++) {
            buckets.add(new ArrayList<>());
        }
    }

    /**
     * Finds the number of the bucket where an object belongs. This method
     * is complete. Call it from add and from contains.
     *
     * It calls the object's hashCode method, then turns the hash code into
     * a bucket number from 0 to bucketCount() - 1. Equal objects return
     * equal hash codes, so equal objects always get the same bucket.
     *
     * @param o the object
     * @return the number of the bucket for that object
     */
    public int bucketIndex(Object o) {
        // floorMod is a remainder that is never negative, even when the
        // hash code is negative.
        return Math.floorMod(o.hashCode(), buckets.size());
    }

    /**
     * Adds an element, unless an equal element is already in the set.
     *
     * Follow Gaddis's procedure: find the bucket for e, call equals to
     * compare e with each element in that bucket, and store e in that
     * bucket only if none of them equals it.
     *
     * @param e the element to add
     * @return true if e was added, false if the set already held an equal
     *         element
     */
    public boolean add(E e) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("add is not written yet");
    }

    /**
     * Tests whether the set holds an element equal to an object.
     *
     * Find the bucket for o, then call equals on each element in that
     * bucket. Do not search any other bucket.
     *
     * @param o the object to search for
     * @return true if an equal element is in the set, false otherwise
     */
    public boolean contains(Object o) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("contains is not written yet");
    }

    /**
     * Gets the number of elements. This method is complete.
     *
     * @return the number of elements in the set
     */
    public int size() {
        int total = 0;
        for (ArrayList<E> bucket : buckets) {
            total += bucket.size();
        }
        return total;
    }

    /**
     * Gets the number of buckets. This method is complete.
     *
     * @return the number of buckets
     */
    public int bucketCount() {
        return buckets.size();
    }

    /**
     * Gets the number of elements in one bucket. This method is complete.
     *
     * @param index the number of the bucket, from 0 to bucketCount() - 1
     * @return the number of elements in that bucket
     */
    public int bucketSize(int index) {
        return buckets.get(index).size();
    }
}
