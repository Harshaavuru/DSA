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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false ;
        } 
        Queue<TreeNode>queue=new LinkedList<>() ;
        Queue<Integer>sum=new LinkedList<>() ;
        queue.add(root) ;
        sum.add(root.val) ;
        while(!queue.isEmpty()){
            TreeNode curr=queue.poll() ;
            int currsum=sum.poll() ;
            if(curr.left==null && curr.right==null){
                if(currsum==targetSum){
                    return true ;
                }
            }
            if(curr.left!=null){
                queue.add(curr.left);
                sum.add(currsum+curr.left.val) ;
            }
            if(curr.right!=null){
                queue.add(curr.right) ;
                sum.add(currsum+curr.right.val) ;
            }
        }
        return false ;
    }
}