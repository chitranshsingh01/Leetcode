import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class revkelem {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();

        q.add(10);         q.add(20);         q.add(30);         q.add(40); q.add(50);
        reverse(q, 3);
        System.out.println(q);
    }
    
    public static void reverse(Queue<Integer> q,int k){
        Stack<Integer> st=new Stack<>();
        int n=q.size();
        for (int i = 1; i <=k; i++) {
            st.push(q.remove());
        }
          while (st.size()>0) {
            q.add(st.pop());
        }
        for (int i = 1; i <=n-k; i++) {
            q.add(q.remove());
        }
      
        }
}
