class Solution {
    public int maxProduct(int[] nums) {
        int maxproduct = Integer.MIN_VALUE;
        int maxcur = 1;
        int mincur = 1;
        for(int num:nums){

            int tempmax = maxcur*num;
            int tempmin = mincur*num;

            maxcur = Math.max(num,Math.max(tempmax,tempmin));
            mincur = Math.min(num,Math.min(tempmax,tempmin));   

            maxproduct = Math.max(maxproduct,maxcur);        
        }
        return maxproduct;
    }
}