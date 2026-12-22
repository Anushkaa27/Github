class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];
        for (char ch : s.toCharArray()){
            frequency[ch-'a']++;
        }
        Arrays.sort(frequency);
        int deletions = 0;
        for( int i = 0 ; i<(frequency.length - k); i++ ){
            // if(frequency[i]==0) break;
            deletions += frequency[i];
        }
        return deletions; 
    }
}