class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        int c = 0;
        for(int i=0;i<arr.length;i++){
            String s = arr[i];
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                c++;
            }
            if(c==k){
                return entry.getKey();
            }
        }
        return "";
    }
}