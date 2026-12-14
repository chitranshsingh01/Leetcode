import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class largestvalue {
    public static void main(String[] args) {

        
    }
class Solution {
        public List<Integer> largestValues(TreeNode root) {
        ArrayList<Integer> ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);

        while(q.size()>0){
            int size=q.size();
            int max=Integer.MIN_VALUE;
            for(int i=0;i<size;i++){
                  TreeNode front =q.remove();
                   int val =front.val;
                   if(val>max){
                    max=val;
                   }
                   if(front.left!=null) q.add(front.left);
                   if(front.right!=null) q.add(front.right);
            }
            ans.add(max);
        }
         return ans;
        }
}

        


        
    }
    
}
