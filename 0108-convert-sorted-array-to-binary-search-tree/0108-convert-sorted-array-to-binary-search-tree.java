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
    public TreeNode sortedArrayToBST(int[] nums) {
        int n =nums.length;
        return help(nums,0,n-1);
        
    }
    public TreeNode help(int[] nums, int s, int e){
        if(s>e){
            return null;
        }

        int mid = s+(e-s)/2;
        TreeNode root= new TreeNode(nums[mid]);
        root.left=help(nums,s,mid-1);
        root.right=help(nums,mid+1,e);

        return root;
    }
}