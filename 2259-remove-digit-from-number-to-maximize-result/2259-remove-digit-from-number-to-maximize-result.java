class Solution {
    public String removeDigit(String s, char digit) {
        int n = s.length();
        int last = -1;
        for(int i=0;i<n; i++){
            if(s.charAt(i) == digit){
                last = i;
                if(i == s.length() - 1 || s.charAt(i+1) > digit){
                    return s.substring(0, i) + s.substring(i+1);
                }
            }
        }
        return s.substring(0, last) + s.substring(last + 1);
    }
}