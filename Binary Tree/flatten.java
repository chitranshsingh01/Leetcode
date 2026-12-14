import java.util.LinkedList;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class flatten{
    
    public static void main(String[] args) {
        
    }
    Queue<TreeNode> q=new LinkedList<>();
    public void helper(TreeNode root){
        if(root==null) return;
        q.add(root);
        helper(root.left);
        helper(root.right);
    }
     public void flatten(TreeNode root) {
        if(root==null) return;
        helper(root);
        TreeNode temp=q.remove();
        while(q.size()>0){
            temp.right=q.remove();
            temp.left=null;
            temp=temp.right;
        }
        return ; 
    }
}