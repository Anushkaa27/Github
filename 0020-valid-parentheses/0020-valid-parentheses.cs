public class Solution {
    public bool IsValid(string s ){
        if(
            // string.IsNullOrEmpty(s) || 
            s.Length %2 != 0
        )
        return false; 

        Stack<char> brackets = new ();
        foreach(char ch in s){
            if(ch=='(') brackets.Push(')');
            else if(ch=='{') brackets.Push('}');
            else if(ch == '[') brackets.Push(']');
            else if(brackets.Count == 0 || brackets.Pop() != ch) return false;
        }
        return brackets.Count == 0;
    }
}