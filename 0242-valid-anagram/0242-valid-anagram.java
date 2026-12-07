class Solution {
    public boolean isAnagram(String s, String t) {
        int sl = s.length();
        int tl = t.length();
        int[] count = new int[26];
        if(sl != tl) return false;

        for(int i=0;i<sl;i++){
            char sc = s.charAt(i);
            char tc = t.charAt(i);
            count[sc-'a']++;
            count[tc-'a']--;
        }
        for(int num : count){
            if(num != 0){
            return false;
            }
        }
        return true;
    }
}