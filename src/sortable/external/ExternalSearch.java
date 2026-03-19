package sortable.external;

public interface ExternalSearch {

    /**
     * Searches for a target value in the given array of long values.
     * Performs a sequential search through the array to find the target element.
     *
     * @param array the array of long values to search through
     * @param target the long value to search for in the array
     * @return the index of the first occurrence of the target value if found, or -1 if the target is not present in the array
     */
    int search(long[] array, long target);

}