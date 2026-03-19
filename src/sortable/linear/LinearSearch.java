package sortable.linear;

public interface LinearSearch{

    /**
     * Searches for the target string within the provided array.
     * Implementations of this method should traverse the array to locate the first occurrence
     * of the specified target value.
     *
     * @param array the array of strings to be searched
     * @param target the string value to search for
     * @return the index of the first occurrence of the target string if found, or -1 if not found
     */
    int search(String[] array, String target);

}

