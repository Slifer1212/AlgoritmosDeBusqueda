package sortable.external;

public class ClientSearch implements ExternalSearch {

    /**
     * Performs a linear search to find the first occurrence of a target long value in the given array.
     * This method iterates through the array sequentially from the beginning until it finds
     * a matching element or reaches the end of the array.
     *
     * @param array the array of long values to search through
     * @param target the long value to search for in the array
     * @return the index of the first occurrence of the target value if found, or -1 if the target is not present in the array
     */
    @Override
    public int search(long[] array, long target) {

        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }

}