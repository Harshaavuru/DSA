/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution { 
    class Pair{
        TreeNode node;
        int row ;
        int col ; 
        Pair(TreeNode node,int row,int col){
            this.node=node;
            this.row=row ;
            this.col=col ;
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) { 
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>>map=new TreeMap<>() ;
        Queue<Pair>queue=new LinkedList<>();
        queue.add(new Pair(root,0,0)) ;
        while(!queue.isEmpty()){
            Pair curr=queue.poll();
            TreeNode node=curr.node;
            int row=curr.row;
            int col=curr.col;

            map.putIfAbsent(col,new TreeMap<>());
            map.get(col).putIfAbsent(row,new PriorityQueue<>());
            map.get(col).get(row).add(node.val) ;
            
            if(node.left!=null){
                queue.add(new Pair(node.left,row+1,col-1)) ;
            } 
            if(node.right!=null){
                queue.add(new Pair(node.right,row+1,col+1)) ;
            }
        }
        List<List<Integer>>result=new ArrayList<>() ;
        for(int col:map.keySet()){
            List<Integer>columns=new ArrayList<>() ;
            for(int row:map.get(col).keySet()){
                PriorityQueue<Integer>pq=map.get(col).get(row) ;
                while(!pq.isEmpty()){
                    columns.add(pq.poll()) ;
                }
            }
            result.add(columns) ;
        }
        return result ;
    }
}