class Solution {
    static List<Integer> ans;
    static List<List<Integer>> subsets;

    public List<List<Integer>> helper(int []nums,int i){
            if(i==nums.length){
                subsets.add(new ArrayList<>(ans));
                return subsets;
            }

            ans.add(nums[i]);
            helper(nums,i+1);
            while(i+1<nums.length && nums[i]==nums[i+1]){
                i++;
            }

            ans.remove(ans.size()-1);
            helper(nums,i+1);

            return subsets;


    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ans=new ArrayList<>();
        subsets=new ArrayList<>();
        Arrays.sort(nums);
        return helper(nums,0);
    }
}