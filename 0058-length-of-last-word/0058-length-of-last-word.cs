public class Solution {
    public int LengthOfLastWord(string s){
        if(string.IsNullOrEmpty(s)) return 0;

        int i = s.Length-1;
        int length = 0;

        while(i>=0 && s[i] ==' '){
            i--;
        }
        while(i>=0 && s[i]!= ' '){
            length++;
            i--;
        }
        return length;
    }
}