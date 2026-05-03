package algo.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindow {

    public int minWindow(String source, String target) {
        int response = 0;
        if (target.length() > source.length()) {
            return response;
        }
        Map<Character, Integer> targetCount = new HashMap<>();
        Map<Character, Integer> windowCount = new HashMap<>();
        for (int i = 0; i < target.length(); i++) {
            int count = targetCount.getOrDefault(target.charAt(i), 0) + 1;
            targetCount.put(target.charAt(i), count);
        }
        int right = 0;
        int left = 0;
        int need = targetCount.size();
        int have = 0;
        while (right < source.length()) {
            Character currentCharacter = source.charAt(right);
            windowCount.put(currentCharacter, windowCount.getOrDefault(currentCharacter, 0) + 1);
            if (targetCount.containsKey(currentCharacter) && windowCount.get(currentCharacter).equals(targetCount.get(currentCharacter))) {
                have++;
            }
            while (have == need) {
                response = Math.min(response, (right - left));
                Character leftCharacter = source.charAt(left);
                windowCount.put(leftCharacter, windowCount.getOrDefault(leftCharacter, 0) - 1);
                if (targetCount.containsKey(leftCharacter) && windowCount.get(leftCharacter) < (targetCount.get(leftCharacter))) {
                    have--;
                }
                left++;
            }
            right++;
        }
        return response;
    }
}
