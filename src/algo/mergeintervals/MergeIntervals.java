package algo.mergeintervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MergeIntervals {


    public static void mergeIntervals(int[][] arr) {
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        ArrayList<int[]> res = new ArrayList<>();
        res.add(new int[]{arr[0][0], arr[0][1]});
        for (int i = 1; i < arr.length; i++) {
            int[] curr = arr[i];
            int[] last = res.getLast();
            if (curr[0] <= last[1]) {
                last[1] = Math.max(last[1], curr[1]);
            } else {
                res.add(new int[]{curr[0], curr[1]});
            }
        }

    }

    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {2, 4}, {6, 8}, {9, 10}};
        mergeIntervals(arr);
    }
}
