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
        return help(inorder,postorder,0,n-1);
    }
    public TreeNode help(int[] inorder, int[] postorder,int s, int e){
        if(s>e) return null;

        TreeNode root= new TreeNode(postorder[postidx--]);
        int idx = findInxIn(inorder,root.val);

        root.right=help(inorder,postorder,idx+1,e);
        root.left=help(inorder,postorder,s,idx-1);
        return root;
    }
    public int findInxIn(int[] inorder, int key){
        for(int i=0;i<inorder.length;i++){
            if(inorder[i]==key){
                return i;
            }
        }
        return 0;
    }
}