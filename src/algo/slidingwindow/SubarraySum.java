package algo.slidingwindow;

import java.util.HashSet;

public class SubarraySum {
    
    public long maximumSubarraySum(int[] nums, int k) {
        if (nums.length < k) {
            return 0;
        }
        long response = 0;
        long currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
        }
        response = currentSum;
        for (int i = 1, j = k; j < nums.length; i++, j++) {
            currentSum -= nums[i - 1];
            currentSum += nums[j];
            if (currentSum > response) {
                response = currentSum;
            }
        }
        return response;
    }

}
