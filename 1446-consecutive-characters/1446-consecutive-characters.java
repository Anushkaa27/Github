class Solution {
    public int maxPower(String s) {
        int left = 0;
        int maxLength = 0;
        for(int right =0; right<s.length(); right++){
            if(right>0 && s.charAt(right) != s.charAt(right-1)){
                left = right;
            }
            int windowLength = right - left +1;
            maxLength = Math.max(maxLength, windowLength);
        }
        return maxLength;
    }
}