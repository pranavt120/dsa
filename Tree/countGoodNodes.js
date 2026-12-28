import { TreeNode } from "./TreeNode.js";


var goodNodes = function(root) {
    
    function dfs(node, maxSoFar){
        if(!node) return 0;

        let count = node.val >= maxSoFar ? 1 : 0;

        newMax = Math.max(node.val, maxSoFar);

        count += dfs(node.left, newMax);
        count += dfs(node.right, newMax);

        return count;
    }

    dfs(root, root.val);
};

const tree = new TreeNode(3, new TreeNode(1, new TreeNode(3)), new TreeNode(4, new TreeNode(1), new TreeNode(5)));

console.log(goodNodes(tree));