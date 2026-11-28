class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] frequency = new int[128];
        int max = 0;
        int left = 0;
        Arrays.fill(frequency, -1);//-1 means the character has never occured
        for(int right=0; right<s.length(); right++){
            char currentChar = s.charAt(right);
            int previousIndex = frequency[currentChar];
            left = Math.max(left, previousIndex+1);
            frequency[currentChar] = right;
            int windowLength = right-left+1;
            max = Math.max(windowLength, max);
        }

        // a-> 97 ->1, a ek baar aagya 
        return max;

    }
}