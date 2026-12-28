import { TreeNode } from "./TreeNode.js";


var isValidBST = function(root){
    let min = -Infinity;
    let max = Infinity;

    function valid(node, minimum, maximum){
        if(!node) return true;

        if(!(node.val > minimum && node.val < maximum)) return false;

        return valid(node.left, minimum, node.val) && valid(node.right, node.val, maximum);
    }

    return valid(root, min, max);
}