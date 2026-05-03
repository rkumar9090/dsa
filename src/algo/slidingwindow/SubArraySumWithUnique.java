package algo.slidingwindow;

import java.util.HashSet;

public class SubArraySumWithUnique {

    // TODO
    // Not completed yet
    public long maximumSubarraySumWithUnique(int[] nums, int k) {
        if (nums.length < k) {
            return 0;
        }
        long response = 0;
        long currentSum = 0;
        int right = 0;
        int left = 0;
        HashSet<Integer> hashSet = new HashSet<>();
        while (right < nums.length) {
            while (hashSet.contains(nums[right])) {
                hashSet.remove(nums[left]);
                currentSum -= nums[left];
                left++;
            }
            if ((right - left + 1) == k) {
                response = Math.max(currentSum, response);
            }
            hashSet.add(nums[right]);
            currentSum += nums[right];
            right++;
        }
        return response;
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 4, 2, 9, 9, 9};
        SubArraySumWithUnique subarraySum = new SubArraySumWithUnique();
        long res = subarraySum.maximumSubarraySumWithUnique(arr, 3);
        System.out.println(res);

    }


}
