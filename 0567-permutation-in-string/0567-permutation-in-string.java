class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s1.length();i++){
            char ch = s1.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int i=0;
        for(int j=0;j<s2.length();j++){
            char ch = s2.charAt(j);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
            }
            if(j-i+1>s1.length()){
                char left = s2.charAt(i);
                i++;
                if(map.containsKey(left)){
                    map.put(left,map.get(left)+1);
                }
            }
            if(j-i+1==s1.length()){
                boolean yes = true;
                for(int val:map.values()){
                    if(val!=0){
                        yes = false;
                        break;
                    }
                }
                if(yes){
                    return true;
                }
            }
        }
        return false;
    }
}