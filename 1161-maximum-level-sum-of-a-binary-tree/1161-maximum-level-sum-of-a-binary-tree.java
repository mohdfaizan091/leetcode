class Solution {
    class Node {
        TreeNode treeNode;
        int lvl;
        
        Node(TreeNode treeNode, int lvl) {
            this.treeNode = treeNode;
            this.lvl = lvl;
        }
    }

    public int maxLevelSum(TreeNode root) {
        if (root == null) return 0;

        Queue<Node> qu = new LinkedList<>();
        qu.add(new Node(root, 1));

        int maxLevel = 1;
        int maxSum = Integer.MIN_VALUE;
        int currLevel = 1;
        int currSum = 0;

        while (!qu.isEmpty()) {
            Node curr = qu.remove();
            TreeNode node = curr.treeNode;
            int lvl = curr.lvl;

            if (node.left != null) {
                qu.add(new Node(node.left, lvl + 1));
            }
            if (node.right != null) {
                qu.add(new Node(node.right, lvl + 1));
            }

            if (currLevel == lvl) {
                currSum += node.val;
            } else {
                if (currSum > maxSum) {
                    maxSum = currSum;
                    maxLevel = currLevel;
                }
                currSum = node.val;
                currLevel = lvl;
            }
        }

        if (currSum > maxSum) {
            maxLevel = currLevel;
        }

        return maxLevel;
    }
}
