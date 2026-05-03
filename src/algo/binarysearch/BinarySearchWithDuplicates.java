package algo.binarysearch;

public class BinarySearchWithDuplicates {

    public int searchWithDuplicates(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (arr[middle] == k) {
                right = middle - 1;
            } else if (arr[middle] < k) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;
    }
}
