import java.util.*;
import javax.swing.tree.TreeNode;

public class ZigZag{

       class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode (int val){
            this.val=val;
        }
    }



    class pair {
    TreeNode node;
    int level;

    pair(TreeNode node, int level) {
        this.node = node;
        this.level = level;
    }
}
    public static void main(String[] args) {



    }




        public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            List<List<Integer>> list=new ArrayList<>();
            Queue<pair> q=new LinkedList<>();
            q.add(new pair(root,0));
            int currlevel=0;
            int alternate=-1;
            List<Integer> nums=new ArrayList<>();
            while(q.size()>0){
                pair front=q.remove();
                TreeNode node=front.node;
                int level=front.level;
                if(currlevel!=level){
                    currlevel=level;
                    nums=new ArrayList<>();
                }
                nums.add(node.val);
                if(alternate==1){
                    if(node.left!=null) q.add(new pair(node.left,level+1));
                    if(node.right!=null) q.add(new pair(node.right,level+1));
                    alternate=-1;
                }
                else{
                    if(node.right!=null) q.add(new pair(node.right,level+1));
                      if(node.left!=null) q.add(new pair(node.left,level+1));
                      alternate=1;
                }
            }
            return list;


    }
}