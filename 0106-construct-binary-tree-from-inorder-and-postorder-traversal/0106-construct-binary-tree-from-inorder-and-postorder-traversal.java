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
    int postidx;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n =inorder.length;
        postidx=n-1;
        return helper(inorder,postorder,0,n-1);
    }
    public TreeNode helper(int[] inorder, int[] postorder, int inst,int inend){
        if(inst>inend) return null;

        TreeNode root=new TreeNode(postorder[postidx--]);
        int idx= findidx(inorder,root.val);
        root.right=helper(inorder,postorder,idx+1,inend);
        root.left=helper(inorder,postorder,inst,idx-1);
        return root;
    }
    public int findidx(int[] inorder, int k){
        for(int i=0;i<inorder.length;i++){
            if(inorder[i]==k){
                return i;
            }
        }
        return 0;
    }

}
