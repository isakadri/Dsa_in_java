import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case for subarrays starting at index 0
        
        int currSum = 0;
        int count = 0;
        
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            
            // Check if (currSum - k) has been seen before
            if (map.containsKey(currSum - k)) {
                count += map.get(currSum - k);
            }
            
            // Always record/increment the current prefix sum frequency
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        
        return count;
    }
}
