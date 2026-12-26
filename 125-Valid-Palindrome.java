class Solution {
    public boolean isPalindrome(String s) {
      //kaise hoga?? non alhanumeric charcter kaise remove honge?isletterordigit
        int n=s.length()-1;//code mei kaise hoga kr
        String s1="";
        s=s.toLowerCase();
        for(int i=0;i<=n;i++){
            char c=s.charAt(i);
            if(Character.isLetterOrDigit(c)){//blank space bhi remove hoga na?? ye kr dega?hmm
                s1=s1+c;//sab h//kya glt h?
            }  //ai ai//kk
        }
        int l=s1.length();
        for(int i=0;i<l/2;i++){
            if(s1.charAt(i)!=s1.charAt(l-i-1)){
                return false;
            }
        }
        return true;
    }
}