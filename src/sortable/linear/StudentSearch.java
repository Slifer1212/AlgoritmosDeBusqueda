package sortable.linear;


public class StudentSearch implements LinearSearch {

    /**
     * Performs a linear search to find the first occurrence of a target string in the given array.
     * This method iterates through the array sequentially from the beginning until it finds
     * a matching element or reaches the end of the array.
     *
     * @param array the array of strings to search through
     * @param target the string value to search for in the array
     * @return the index of the first occurrence of the target string if found, or -1 if the target is not present in the array
     */
    @Override
    public int search(String[] array, String target) {

        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(target)) {
                return i;
            }
        }

        return -1;
    }

}
