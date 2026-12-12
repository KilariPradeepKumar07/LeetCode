class Solution {
    public boolean isPalindrome(String s) {
        String S = s.replaceAll("[^a-zA-Z0-9]","");
        int N = S.length();
        for(int i=0;i<N/2;i++){
            char chf = Character.toLowerCase(S.charAt(i));
            char che = Character.toLowerCase(S.charAt(N-1-i));
            if(chf!=che){
                return false;     
           }
       }
       return true;
    }
}