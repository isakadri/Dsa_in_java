
import java.util.HashMap;

class Solution {
    public long maximumSubarraySum(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long max = 0;

        int left = 0;

        for (int right = 0; right < arr.length; right++) {

            // Add incoming element
            sum += arr[right];

            map.put(arr[right],
                map.getOrDefault(arr[right], 0) + 1);

            // Maintain window size k
            if (right - left + 1 > k) {

                int outgoing = arr[left];

                sum -= outgoing;

                map.put(outgoing, map.get(outgoing) - 1);

                if (map.get(outgoing) == 0) {
                    map.remove(outgoing);
                }

                left++;
            }

            // Check distinct elements
            if (right - left + 1 == k && map.size() == k) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}
