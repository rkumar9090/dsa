package algo.sort;

public class MergeSort {

    public int[] sort(int[] arr, int l, int r) {

        if (l == r) {
            int[] res = new int[1];
            res[0] = arr[l];
            return res;
        }

        int middle = l + (r - 1) / 2;
        int[] firstPart = sort(arr, l, middle);
        int[] secondPart = sort(arr, middle + 1, r);
        return merge(firstPart, secondPart);


    }

    public int[] merge(int[] A, int[] B) {
        int n = A.length;
        int m = B.length;
        int[] result = new int[n + m];

        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (A[i] < B[j]) {
                result[k] = A[i];
                i++;
            } else {
                result[k] = B[j];
                j++;
            }
            k++;
        }
        while (i < n) {
            result[k] = A[i];
            i++;
            k++;
        }
        while (j < m) {
            result[k] = B[j];
            j++;
            k++;
        }
        return result;

    }


    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        MergeSort mergeSort = new MergeSort();
        mergeSort.sort(arr, 0, arr.length - 1);

    }

}
