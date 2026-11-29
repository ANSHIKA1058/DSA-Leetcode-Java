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
    public int rangeSumBST(TreeNode root, int low, int high) {
        List<Integer> list = new ArrayList<>();
        int sum=0;
        inorder(list,root);

        for(int i=0;i<list.size();i++){
            if(list.get(i)>=low && list.get(i)<=high){
                sum+=list.get(i);
            }
        }
        return sum;
    }

    public void inorder(List<Integer> list,TreeNode root){
        if(root==null){
            return;
        }

        inorder(list,root.left);
        list.add(root.val);
        inorder(list,root.right);
    }
}