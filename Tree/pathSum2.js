import { TreeNode } from "./TreeNode.js";

var pathSum = function(root, targetSum){
    const result = [];

    function dfs(root, targetSum, currentPath){
        if(!root) return [];

        currentPath.push(root.val);
        targetSum -= root.val;

        if(!root.left && !root.right && targetSum === 0){
            result.push([...currentPath]);
        }


        dfs(root.left, targetSum, currentPath);
        dfs(root.right, targetSum, currentPath);

        currentPath.pop();
    }

    dfs(root, targetSum, []);
    return result;
}