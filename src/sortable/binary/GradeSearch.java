package sortable.binary;

public class GradeSearch implements BinarySearch <Integer>{

    /**
     * Performs a binary search to find the target value in a sorted array of integers.
     * The array must be sorted in ascending order for the search to work correctly.
     * This implementation uses an iterative approach with two pointers to narrow down
     * the search space by half in each iteration.
     *
     * @param array the sorted array of Integer objects to search through
     * @param target the integer value to search for in the array
     * @return the index position of the target value if found, or -1 if the target is not present in the array
     */
    @Override
    public int search(Integer[] array, int target) {
        int low = 0;
        int high = array.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(array[mid] == target){
                return mid;
            }

            if(array[mid] < target){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return -1;
    }

}
