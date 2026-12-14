import javax.swing.tree.TreeNode;

public class Diameter{
    class node{
        int val;
        node left;
        node right;
        node (int val){
            this.val=val;
        }
    }
    public static void main(String[] args) {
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

        
    }

     public int helper(TreeNode root){
        if(root==null) return -1;
        return 1+Math.max(helper(root.left),helper(root.right));
    }

     public int diameterOfBinaryTree(TreeNode root){
        if(root==null) return 0;
        int diameter=0;









     }
}
// class Solution {
//     int diameter;
//     public int helper(TreeNode root){
//         if(root==null) return -1;
//         return 1+Math.max(helper(root.left),helper(root.right));
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         if(root==null)return 0;
//        int left=0,right=0;
//        if(root.left!=null){
//         left=helper(root.left);
//         left=left+1;
//        }
//        else left=0;
//          if(root.right!=null){
//         right=helper(root.right);
//         right=right+1;
//        }
//        else right=0;
//        return left+right;
//     }
// }



// class Solution {
//     int Maximum=0;
//     public int helper(TreeNode root){
//         if(root==null) return 0;
//         int left=helper(root.left);
//         int right=helper(root.right);
//         int diameter=left+right;
//          Maximum =Math.max(Maximum,diameter);
//         return 1+Math.max(left,right);
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         helper(root);
//         return Maximum;
//     }
// }