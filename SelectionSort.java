// SelectionSort.java
// Provides a single GENERIC selection sort method that works for any
// List<T> and any Comparator<T>. No methods from the Java Collections
// library are used to perform the sort itself.
//
// IMPROVED VERSION (Module 7 rewrite):
//   The Module 6 version had two near-identical methods:
//       sortByName(ArrayList<Student>)
//       sortByRollno(ArrayList<Student>)
//   Both contained the same selection sort logic with only the Comparator
//   differing. They have been collapsed into ONE generic method:
//       sort(List<T>, Comparator<? super T>)
//   This eliminates ~25 lines of duplicated code. The inner steps
//   (finding the minimum index and swapping two elements) have also been
//   extracted into private helper methods to improve readability.

import java.util.Comparator;
import java.util.List;

public class SelectionSort {

    /**
     * In-place selection sort. Works on any List of any type T, using the
     * supplied Comparator to decide ordering.
     *
     * @param list the list to sort (modified in place)
     * @param comp the comparator that defines the desired ordering
     * @param <T>  the element type
     */
    public static <T> void sort(List<T> list, Comparator<? super T> comp) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = findMinIndex(list, i, comp);
            if (minIndex != i) {
                swap(list, i, minIndex);
            }
        }
    }

    // Returns the index of the smallest element in list[from..end] per comp.
    private static <T> int findMinIndex(List<T> list, int from, Comparator<? super T> comp) {
        int minIndex = from;
        for (int j = from + 1; j < list.size(); j++) {
            if (comp.compare(list.get(j), list.get(minIndex)) < 0) {
                minIndex = j;
            }
        }
        return minIndex;
    }

    // Swaps the elements at indices i and j in the given list.
    private static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
