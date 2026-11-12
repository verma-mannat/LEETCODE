class Solution {

    int maxdec(int[] nums) {
        int count = 1;
        int c1 = 1;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i + 1] > nums[i]) {
                c1 = 1;
            }
            else if (nums[i + 1] < nums[i]) {
                c1++;
                count = Math.max(c1, count);
            }
            else {
                c1 = 1;
            }
        }

        return count;
    }

    int maxinc(int[] nums) {
        int count = 1;
        int c1 = 1;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i + 1] < nums[i]) {
                c1 = 1;
            }
            else if (nums[i + 1] > nums[i]) {
                c1++;
                count = Math.max(c1, count);
            }
            else {
                c1 = 1;
            }
        }

        return count;
    }

    public int longestMonotonicSubarray(int[] nums) {
        return Math.max(maxinc(nums), maxdec(nums));
    }
}