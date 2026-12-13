class Solution {
    public int pivotIndex(int[] nums) {
        int tsum = 0;
        int sum2 = 0;
        for(int i = 0; i<nums.length; i++){
            tsum += nums[i];
        }
        for(int i = 0; i<nums.length; i++){
            int sum1 = tsum - sum2 - nums[i];
            if(sum1 == sum2){
                return i;
            }
            sum2 += nums[i];
        }
        return -1;
    }
}