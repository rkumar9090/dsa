package algo.slidingwindow;

import java.util.HashSet;

public class LongestSubstring {

    public static String longestSubStringUnique(String str) {
        String response = "";
        if (str == null || str.isEmpty()) {
            return response;
        }
        char[] arr = str.toCharArray();
        int left = 0;
        int right = 0;
        int max = 0;
        int startIndex=0;
        HashSet<Character> hashSet = new HashSet<>();
        while (right < arr.length) {
            while (hashSet.contains(arr[right])) {
                hashSet.remove(arr[left]);
                left++;
            }
            hashSet.add(arr[right]);
            if ((right - left) > max) {
                max = right - left;
                startIndex = left;
            }
            right++;
        }
        response = str.substring(startIndex, startIndex+max);
        return response;
    }
}
