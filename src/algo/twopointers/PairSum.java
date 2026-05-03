package algo.twopointers;

import java.util.HashSet;

public class PairSum {

    public static boolean pairSum(int[] arr, int k) {
        if (arr.length < 2) {
            return false;
        }
        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(arr[0]);
        for (int i = 1; i < arr.length; i++) {
            int val = k - arr[i];
            if (hashSet.contains(val)) {
                return true;
            }
            hashSet.add(arr[i]);
        }

        return false;
    }

    public static void main(String[] args) {

    }
}
