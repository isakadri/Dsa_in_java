import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int target=0;
        int prefixsum=0;
        int count=0;
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            prefixsum+=nums[i];
            target=prefixsum-k;

            if(map.containsKey(target)){
                    count+=map.get(target);
            }
                map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);
            

        }
        return count;
    }
}
