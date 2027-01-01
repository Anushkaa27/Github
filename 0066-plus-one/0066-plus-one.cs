public class Solution {
    public int[] PlusOne(int[] digits) {
        for (int i = digits.Length-1; i>=0; i--){
            if(digits[i]<9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.Length+1];//kyuki isme sab 0 hai peeche 
        result[0] = 1;
        return result;
    }
}