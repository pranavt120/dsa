import { TreeNode } from "./TreeNode.js";


function maxDepth(root){
    if(!root){
        return 0;
    }

    return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
}