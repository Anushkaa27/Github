class Solution {

    public static int Value (char roman){
        switch(roman){
            case 'I' : return 1;
            case 'V' : return 5; 
            case 'X' : return 10; 
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
            case 'M' : return 1000;
            default : return 0;
        }
    }

    public int RomanToInt(String s) {
        int total = 0; 
        int right = 0;
        for(int i = s.Length-1; i>=0; i--){
            int current = Value(s[i]);
            if(current<right){
                total-=current;
            }else{
                total+= current;
            }
            right = current;//yeh bhot imp step hai 
        }
        return total;
    }
}