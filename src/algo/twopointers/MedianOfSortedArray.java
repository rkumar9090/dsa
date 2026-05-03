package algo.twopointers;

public class MedianOfSortedArray {

    public static double medianOfTwoSortedArray(int[] first, int[] second) {
        int n = first.length;
        int m = second.length;
        int total = n + m;
        int targetIndex = total / 2;

        int left = 0, right = 0;
        int current = 0, prev = 0;

        // We must loop until we reach the target index in the COMBINED sequence
        for (int i = 0; i <= targetIndex; i++) {
            prev = current; // Keep track of previous for even-length cases
            if (left < n && (right >= m || first[left] <= second[right])) {
                current = first[left];
                left++;
            } else {
                current = second[right]; // Corrected to use 'second'
                right++;
            }
        }

        // Handle Even vs Odd total length
        if (total % 2 == 0) {
            return (prev + current) / 2.0;
        }
        return (double) current;
    }
    public static void main(String[] args) {
        int[] first = {1, 5, 6};
        int[] second = {2, 7};
        double middle = medianOfTwoSortedArray(first, second);
        System.out.println(middle);

    }
}
