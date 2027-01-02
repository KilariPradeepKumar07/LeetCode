class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int N = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int n = nums[i];
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>N/3){
                list.add(entry.getKey());
            }
        }
        return list;
    }
}