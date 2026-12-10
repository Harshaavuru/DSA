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
    List<TreeNode>inorder=new ArrayList<>() ;
    public void recoverTree(TreeNode root) {
        dfs(root) ;
        TreeNode first=null,second=null;
        for(int i=0;i<inorder.size()-1;i++){
            if(inorder.get(i).val>inorder.get(i+1).val){
                if(first==null){
                    first=inorder.get(i);
                }
                second=inorder.get(i+1) ;
            }
        }
        int temp=first.val ;
        first.val=second.val ;
        second.val=temp ;
    }
    private void dfs(TreeNode root){
        if(root==null){
            return ;
        }
        dfs(root.left) ;
        inorder.add(root) ;
        dfs(root.right) ;
    }
}