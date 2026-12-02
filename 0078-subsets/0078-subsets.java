class Solution {

    List<Integer> ans=new ArrayList<Integer>();
    List<List<Integer>>subsets=new ArrayList<>();
    public List<List<Integer>> helper(int[] nums,int i){
            if(i==nums.length){
                subsets.add(new ArrayList <>(ans));
                return subsets;
            }

            ans.add(nums[i]);
            helper(nums,i+1);

            ans.remove(ans.size()-1);
            helper(nums,i+1);

            return subsets;
    }

    public List<List<Integer>> subsets(int[] nums) {
            return helper(nums,0);
    }
}