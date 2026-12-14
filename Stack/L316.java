import java.util.*;
public class L316 {
    public static void main(String[] args) {


    }

    public static boolean exists(char a,Stack<Character> st){
        boolean flag=false;
      for (char ch : st) {
          if (ch == a)
        return true;
}
        return flag;
    }

    public static boolean infuture(char a, String s,int i){
        int j =i+1;
        for( ;j<s.length();j++){
            if(s.charAt(j)==a){
                return true;
            }
        }
        return false;
    }
     public String removeDuplicateLetters(String s) {
        Stack<Character> st=new Stack<>();
        st.push(s.charAt(0));
        int top=(int)st.peek();
        for(int i=1;i<s.length();i++){
            char a=s.charAt(i);
            int f=(int)a;
            if(f<top){
                if(!exists(a,st)){
                    while (st.size()>0 && f< (int)(st.peek()) && infuture(a,s,i)) {
                        st.pop();
                        
                    }

                }
            }
            else if(!exists(a,st)){
                st.push(a);
            }
        }
        String ans="";
        while(st.size()>0){
            ans+=st.pop();
        }
        return ans;
    }
    
}
