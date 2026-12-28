class Solution {
    public int[] searchRange(int[] nums, int target) {
        boolean targetcontains = false;
        int left = 0;
        int right = nums.length-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                targetcontains = true;
                break;
            }
            else if(nums[mid]>target){
                right = mid -1;
            }
            else{
                left = mid+1;
            }

        }
        if(!targetcontains){
            return new int[]{-1,-1};
        }
        int left1 = 0;
        int right1 = nums.length-1;
        while(left1<=right1){
            int mid1 = left1+(right1-left1)/2;
            if(nums[mid1]>=target){
                right1 = mid1-1;
            }
            else{
                left1 = mid1+1;
            }
        }
        int left2 = 0;
        int right2 = nums.length-1;
        while(left2<=right2){
            int mid2 = left2+(right2-left2)/2;
            if(nums[mid2]>target){
                right2 = mid2-1;
            }
            else{
                left2 = mid2+1;
            }
        }
        return new int[]{left1,left2-1};
    }
}