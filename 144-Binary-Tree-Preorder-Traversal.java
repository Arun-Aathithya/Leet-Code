class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> order = new ArrayList<>();
        dfs(root, order);
        return order;
    }
    private void dfs(TreeNode node, List<Integer> order){
        if(node==null) return;
        order.add(node.val);
        dfs(node.left, order);
        dfs(node.right, order);
    }
}