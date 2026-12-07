class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0,zeroes = 0;
        int max = Integer.MIN_VALUE;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeroes++;
            }
            while(zeroes>1){
                if(nums[left]==0){
                    zeroes--;
                }
                left++;
            }
        max = Math.max(max,right-left);
        }
        return max;
    }
}