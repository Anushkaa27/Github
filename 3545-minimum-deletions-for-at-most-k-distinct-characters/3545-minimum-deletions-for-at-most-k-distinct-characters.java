class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];
        for (int i =0; i<s.length(); i++){
            frequency[s.charAt(i)-'a']++;
        }
        Arrays.sort(frequency);
        int deletions = 0;
        for( int i = (frequency.length - k - 1) ; i>=0; i-- ){//peeche ki trf jaa rhe h 
            if(frequency[i] == 0) break;
            deletions += frequency[i];
        }
        return deletions; 
    }
}