class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int num : set){
            int count =1;
            if(!set.contains(num-1)){
                //int count =1;
                while(set.contains(num+1)){
                    count++;
                    num++;
                }
                max = Math.max(max,count);
            }
        }
        return max;
    }
}