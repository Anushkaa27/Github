public class Solution {
    public string LongestCommonPrefix( string[] strs ){
        // if(strs == null || strs.Length == 0) 
        //     return "";

        string first = strs[0];
        if(strs.Length == 1) return first;

        for(int j = 0; j<first.Length; j++){
            char expected = first[j];
            for(int i = 1; i<strs.Length; i++){
                string word = strs[i];
                if( word==null || j>=word.Length || word[j] != expected){
                    return first.Substring(0, j);
                }
            }
        }
        return first;
    }
}