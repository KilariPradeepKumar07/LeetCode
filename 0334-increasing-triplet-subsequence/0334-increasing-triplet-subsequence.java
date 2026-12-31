class Solution {
    public boolean increasingTriplet(int[] nums) {
        int a = Integer.MAX_VALUE;
        int b = Integer.MAX_VALUE;
        int c = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<a){
                a = nums[i];
            }
            else if(a<nums[i] && nums[i]<b){
                b = nums[i];
            }
            else if(b<nums[i]){
                c = nums[i];
            }
        }
        if(a<b && b<c){
            return true;
        }
        return false; 
    }
}