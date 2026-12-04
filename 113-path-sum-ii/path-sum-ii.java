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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>>empty=new ArrayList<>() ;
        ArrayList<Integer>path=new ArrayList<>() ;
        solve(root,targetSum,path,empty) ;
        return empty ;
    }
    private void solve(TreeNode root,int targetSum,ArrayList<Integer>path,List<List<Integer>>empty){
        if(root==null){
            return;
        }
        path.add(root.val) ;
        if(root.left==null && root.right==null){
            if(targetSum==root.val){
                empty.add(new ArrayList<>(path)) ;
            }
        }
        solve(root.left,targetSum-root.val,path,empty) ;
        solve(root.right,targetSum-root.val,path,empty);
        path.remove(path.size()-1) ;
    }
}