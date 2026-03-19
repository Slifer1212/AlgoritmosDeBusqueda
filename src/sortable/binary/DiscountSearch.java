package sortable.binary;

public class DiscountSearch implements BinarySearch<Integer> {

    /**
     * Performs a binary search to find the target discount code in a sorted array of integers.
     * The array must be sorted in ascending order for the search to work correctly.
     * This implementation uses an iterative approach with two pointers to narrow down
     * the search space by half in each iteration.
     *
     * @param array the sorted array of Integer objects containing discount codes to search through
     * @param target the integer value representing the discount code to search for in the array
     * @return the index position of the target discount code if found, or -1 if the target is not present in the array
     */
    @Override
    public int search(Integer[] array, int target) {

        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int middle = (left + right) / 2;

            if (array[middle] == target) {
                return middle;
            } else if (array[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

}
