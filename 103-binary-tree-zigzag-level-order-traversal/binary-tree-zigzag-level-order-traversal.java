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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null) return result;

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);
        boolean flag=true;

        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            Stack<Integer> s = new Stack<>();

            for(int i=0; i<size; i++){
                TreeNode node = q.poll();
                if(!flag){
                    s.add(node.val);
                } else {
                    level.add(node.val);
                }

                if(node.left != null) q.add(node.left);
                if(node.right !=null) q.add(node.right);
            }
            flag = !flag;
            while(!s.isEmpty()){
                level.add(s.pop());
            }

            result.add(level);
        }
        return result;
    }
}