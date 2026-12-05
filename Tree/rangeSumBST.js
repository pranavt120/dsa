import {TreeNode} from './TreeNode.js';

var rangeSumBST = function(root, low, high) {
    if(!root) return 0;
    let sum = 0;
    
    function dfs(node){
        if(!node) return 0;

        if(node.val <= high && node.val >= low) sum += node.val;

        dfs(node.left);
        dfs(node.right);
    }

    dfs(root);
    return sum;
};

const tree = new TreeNode(10, new TreeNode(5, new TreeNode(3), new TreeNode(7)), new TreeNode(15, null, new TreeNode(18)));

console.log(rangeSumBST(tree, 7, 15));