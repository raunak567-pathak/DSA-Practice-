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
    public String tree2str(TreeNode root) {
        
        if(root == null){
            return "" ;
        }

        String curr = Integer.toString(root.val) ;
        String left = tree2str(root.left) ;
        String right = tree2str(root.right) ;

        if(!left.isEmpty() && !right.isEmpty()){

            return curr + "(" + left + ")" + "(" + right + ")";
        }
        if(!right.isEmpty()){

            return curr + "()" + "(" + right + ")";
        }
        if(!left.isEmpty()){

            return curr + "(" + left + ")";
            
        }
        return curr ;
    }
}