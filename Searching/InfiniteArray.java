public class InfiniteArray {
    /*
     * Find position of an element in a sorted array of infinite numbers
     * Last Updated :
     * 28 Aug, 2025
     * Given a sorted array arr[] of infinite numbers. The task is to search for an
     * element k in the array.
     * 
     * Examples:
     * 
     * Input: arr[] = [3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170], k = 10
     * Output: 4
     * Explanation: 10 is at index 4 in array.
     */
    public static void main(String[] args) {
        int arr[] = { 3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170 };
        int target = 10;
        System.err.println(ans(arr, target));

    }

    static int ans(int[] arr, int target) {
        int start = 0;
        int end = 1;
        while (target > arr[end]) {
            int temp = end + 1;
            end = end + (end - start + 1) * 2;
            start = temp;
        }
        return binarysearch(arr, target, start, end);
    }
    static int binarysearch(int arr[], int target, int start, int end) {
        while (start <= end) {
            // stansdard way to find mid(for large numbers)
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                // return index if target is found
                return mid;
            }
        }
        return -1;
    }
}
