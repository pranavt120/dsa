import { TreeNode } from "./TreeNode";

function pathSum(root, targetSum){
    if(!root) return false;

    targetSum -= root.val;

    if (!root.left && !root.right) return targetSum === 0;

    return pathSum(root.left, targetSum) || pathSum(root.right, targetSum);
}