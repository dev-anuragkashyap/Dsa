public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int target = 5;
        int start = 2;
        int end = 6;
        int ans = search(arr, target, start, end);
        System.out.println(ans);
    }

    static int search(int[] arr, int target, int start, int end) {
        if (start < 0 || end >= arr.length || start > end) {
            return -1;
        }
        for (int i = start; i <= end; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
