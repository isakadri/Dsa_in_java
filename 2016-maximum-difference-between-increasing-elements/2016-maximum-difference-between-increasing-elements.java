class Solution {
    public int maximumDifference(int[] nums) {
        int max_diff=-1;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                int curr_diffrence=nums[j]-nums[i];
                if(curr_diffrence > max_diff){
                    max_diff=curr_diffrence;
                }
            }
        }
        if(max_diff==0){
            return -1;
        }else{
        return max_diff;}
    }
}