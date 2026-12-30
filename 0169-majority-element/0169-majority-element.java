class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int N = nums.length;
        for(int i=0;i<N;i++){
            int k = nums[i];
            map.put(k,map.getOrDefault(k,0)+1);
            if(map.get(k)>N/2){
                return k;
            }
        }
        return -1;     
    }
}