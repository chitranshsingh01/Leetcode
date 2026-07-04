import java.util.*;
public class validparanthesis {
    public static void main(String[] args) {
        String s="(({{[[]]}}))";
        System.out.println(validparanthesis(s));

    }
    public static boolean validparanthesis(String s){
        int i;
        Stack<Character> st=new Stack<>();
        int n=s.length();
        if(n%2!=0) return false;
        // String opening
        for (i = 0; i <n/2; i++) {
            char ch=s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }
        }
        while(st.size()>0){
            char top=st.pop();
            char ch=s.charAt(i++);
             if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
        }
        return st.isEmpty();

    }
    
}
