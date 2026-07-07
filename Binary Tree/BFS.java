import java.util.*;
public class BFS {
   static class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
   }
   public static List<Integer> levelOrder( node root){
    ArrayList<Integer> list=new ArrayList<>();
    Queue<node> q=new LinkedList<>();
    q.add(root);
    while(q.size()>0){
        node front=q.remove();
        list.add(front.val);
        if(front.left!=null) q.add(front.left);
        if(front.right!=null) q.add(front.right);
    }
    return list;
   }
   public static void main(String[] args){
        node a=new node(1);
        node b=new node(2);
        node c=new node(3);
        node d=new node(4);
        node e=new node(5);
        node f=new node(6);
        node g=new node(7);
        a.left=b; a.right=c;
        b.left=d; b.right=e;
        c.left=f; c.right=g;
        List<Integer> ans=levelOrder(a);
        for (int i : ans) {
            System.out.print(i+" ");
        }  
    }
}

