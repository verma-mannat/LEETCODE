class Solution {
    public int[] runningSum(int[] nums) {
        int[] arr=new int[nums.length];
        int sum=0;
        int p=0;
        for(int num:nums){
            sum=sum+num;
            arr[p++]=sum;
        }
        return arr;
    }
}