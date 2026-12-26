class Solution {
    public int searchInsert(int[] nums, int target) {
        int N = nums.length-1;
        int low = 0;
        int high = N;

        while(low<=high){
            int mid = low +(high-low)/2;
            if(target==nums[mid]){
                return mid;
            }
            else if(target>nums[mid]){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return low;
    }
}