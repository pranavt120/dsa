import { TreeNode } from "./TreeNode.js";


var flatten = function(root) {
    if(!root) return null;

    let dummy = new TreeNode();

    function dfs(node, root){
        if(!root) return null;

        node.right = new TreeNode(root.val);
        node = node.right;
        dfs(node,root.left);
        // dfs(node, root.right);

        return node;
    }

    const ll = dfs(dummy, root);

    return ll;
};

const tree = new TreeNode(1, new TreeNode(2, new TreeNode(3), new TreeNode(4)), new TreeNode(5, null, new TreeNode(6)));

console.log(flatten(tree));