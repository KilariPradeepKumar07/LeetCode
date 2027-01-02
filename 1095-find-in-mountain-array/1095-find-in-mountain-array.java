/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n  = mountainArr.length();
        int low = 0;
        int high = n-1;
        while(low<high){
            int mid = low+(high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1)){
                low = mid+1;
            }
            else{
                high = mid;
            }
        }
        int peak = low;

        int low1 = 0;
        int high1 = peak;
        while(low1<=high1){
            int mid1 = low1+(high1-low1)/2;
            int value = mountainArr.get(mid1);
            if(value==target){
                return mid1;
            }
            else if(target>value){
                low1=mid1+1;
            }
            else{
                high1 = mid1-1;
            }
        }
        int low2 = peak+1;
        int high2 = n-1;
        while(low2<=high2){
            int mid2 = low2+(high2-low2)/2;
            int value = mountainArr.get(mid2);
            if(value==target){
                return mid2;
            }
            else if(value<target){
                high2 = mid2-1;
            }
            else{
                low2 = mid2 +1;
            }
        }
        return -1;   
    }
}