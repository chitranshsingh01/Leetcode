import java.util.*;
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val = val;
    }
}
class Pair{
    TreeNode node;
    int dist;
    Pair(TreeNode node, int dist){
        this.node = node;
        this.dist = dist;
    }
}
public class Binarytreetopview{
    public static void main(String[] args){
       
    }

    public List<Integer> topView(TreeNode root){
        if(root == null) return new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>(); // horizontal distance, node value
        Queue<Pair> queue = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        queue.add(new Pair(root, 0));
        int mindist=Integer.MAX_VALUE, maxdist=Integer.MIN_VALUE;
        while(queue.size()>0){
            Pair front=queue.remove();
            TreeNode node=front.node;
            int dist=front.dist;
            mindist=Math.min(mindist, dist);
            maxdist=Math.max(maxdist, dist);
            if(!map.containsKey(dist)){
                map.put(dist, node.val);
            }
            if(node.left!=null){
                queue.add(new Pair(node.left, dist-1));
            }
            if(node.right!=null){
                queue.add(new Pair(node.right, dist+1));
            }
        }
        for(int i=mindist; i<=maxdist; i++){
            ans.add(map.get(i));
        }
return ans;
    }
}