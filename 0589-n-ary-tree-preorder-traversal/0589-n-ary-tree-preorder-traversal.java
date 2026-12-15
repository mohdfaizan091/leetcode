/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<Integer> preorder(Node root) {
        Stack<Node> st = new Stack<>();
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        st.add(root);
        while(!st.isEmpty()) {
            Node curr = st.pop();
            ans.add(curr.val);
            List<Node> child = new ArrayList<>(curr.children);
            for(int i=child.size()-1 ; i>=0 ; i--) {
                if(child.get(i) != null) {
                    st.add(child.get(i));
                }
            }
        }

        return ans;
    }
}