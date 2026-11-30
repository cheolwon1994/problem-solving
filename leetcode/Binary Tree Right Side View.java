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
    List<Integer> li;
    public void dfs(TreeNode node, int depth) {
        if(li.size()<depth) {
            li.add(node.val);
        }
        //go right
        if(node.right!=null) {
            dfs(node.right, depth+1);
        }
        if(node.left!=null) {
            dfs(node.left, depth+1);
        }
        return;
    }

    public List<Integer> rightSideView(TreeNode root) {
        li = new ArrayList<>();
        if(root == null) return li;

        dfs(root, 1);
        return li;
    }
}