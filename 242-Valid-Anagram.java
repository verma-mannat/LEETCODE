class Solution {
    public boolean isAnagram(String s, String t) {
        //string sort how? array hota h Arrays.sort se wait
        char[] c = s.toCharArray();
        char[] d = t.toCharArray();

        Arrays.sort(c);
        Arrays.sort(d);
        
        
        return Arrays.equals(c,d);
    }
}