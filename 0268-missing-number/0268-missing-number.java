class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int Tsum = (n* (n+1))/2;
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return Tsum - actualSum;
    }
}