class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //vhi wala sol kre? ya kuch or try?mrzi
        int l=0;
        int r=numbers.length-1;
        int[] result=new int[2];//2 size//sorry
        while(l<r){
            int sum=numbers[l]+numbers[r];
            if(sum==target){
                result[0]=l+1;
                result[1]=r+1;
                break;
            }
            else if(sum<target){
                //???
                l++;
            }
            else{
                r--;
            }
            
        }
        return result;
    }
}