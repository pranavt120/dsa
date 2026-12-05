import { TreeNode } from "./TreeNode";

var maxPathSum = function(root) {

    let max = -Infinity;
  
    function dfs(node){
        if (!node) return 0;

        let left = node.val + dfs(node.left).val;
        let right = node.val + dfs(node.right).val;

        max = Math.max(node.val + left +right, max);

        return node.val +  Math.max(left, right);
    }

    dfs(root);
    return max;
};