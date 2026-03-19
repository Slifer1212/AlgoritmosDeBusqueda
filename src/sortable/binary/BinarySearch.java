package sortable.binary;

public interface BinarySearch <T>{

    /**
     * Performs a binary search to find the target value in a sorted array.
     * The array must be sorted in ascending order for the search to work correctly.
     * This method uses a binary search algorithm which has a time complexity of O(log n).
     *
     * @param array the sorted array of type T objects to search through
     * @param target the value to search for in the array
     * @return the index position of the target value if found, or -1 if the target is not present in the array
     */
    int search(T[] array, int target);

}
