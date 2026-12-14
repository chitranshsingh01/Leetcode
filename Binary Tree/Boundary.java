import java.util.*;
public class Boundary{
    public static void main(String[] args) {


    }













    static ArrayList<Integer> ans=new ArrayList<>();
    
    
    public static void leafnodes(Node root){
        if(root==null) return;
        if(root.left==null && root.right==null) ans.add(root.data);
        leafnodes(root.left);
        leafnodes(root.right);
        
    }
    
    public static void leftboundary(Node root){
        if(root==null) return;
        if(root.left==null && root.right==null) return;
        ans.add(root.data);
        if(root.left!=null)leftboundary(root.left);
        else leftboundary(root.right);
    }
    
     public static void rightnodes(Node root, ArrayList<Integer> right){
        if(root==null) return;
        if(root.left==null && root.right==null) return;
        right.add(root.data);
        if(root.right!=null) rightnodes(root.right,right);
        else rightnodes(root.left,right);
    }
    
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ans.clear();
        if(root==null) return ans;
        if(root.left==null && root.right==null){
            ArrayList<Integer> base= new ArrayList<>();
            base.add(root.data);
            return base;
        }
        ans.add(root.data);
        leftboundary(root.left);
        leafnodes(root);
        ArrayList<Integer> right=new ArrayList<>();
        rightnodes(root.right,right);
        Collections.reverse(right);
        while(right.size()>0){
            ans.add(right.remove(0));
        }
        return ans;
    }
}
