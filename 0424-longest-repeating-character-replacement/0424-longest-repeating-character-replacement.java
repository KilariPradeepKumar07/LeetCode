class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int i=0;
        int max = 0;
        int freqmax =0;
        for(int j=0;j<s.length();j++){
            char chr = s.charAt(j);
            map.put(chr,map.getOrDefault(chr,0)+1);
            int val = map.get(chr);
            if(val>freqmax){
                freqmax = val;
            }
            if((j-i+1)-freqmax>k){
                char chl = s.charAt(i);
                map.put(chl,map.get(chl)-1);
                i++;
            }
            max = Math.max(j-i+1,max);
        }
        return max;
    }
}