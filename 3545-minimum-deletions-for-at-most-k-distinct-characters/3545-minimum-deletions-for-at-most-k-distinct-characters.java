class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        int c =0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                c++;
            }
        }
        int delete =0;
        int index=-1;
        while(c>k){
            int min = Integer.MAX_VALUE;
            for(int i=0;i<26;i++){
                if(freq[i]>0 && freq[i] < min){
                    min = freq[i];
                    index = i;
                }
            }
            delete +=freq[index];
            freq[index] = 0;
            c--;
        }
        return delete;
    }
}