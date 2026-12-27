class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int max = 0;
        for(int right=0;right<s.length();right++){
            char chr = s.charAt(right);
            while(set.contains(chr)){
                char chl = s.charAt(left);
                set.remove(chl);
                left++;
            }
            set.add(chr);
            max = Math.max(right-left+1,max);
        }
        return max;
    }
}