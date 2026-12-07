class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> num=new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(num.contains(nums[i])){
                return true;
            }
            num.add(nums[i]);
        }
        return false;
    }
}