import { TreeNode } from "./TreeNode.js";

var insertIntoBST = function(root, val){
        if(!root) return new TreeNode(val);

    let node = root;
    let connector = null;

    while(node){
        connector =  node;
        if(val < node.val) node = node.left;
        else node = node.right

    }

    if(val > connector.val) connector.right = new TreeNode(val);
    else connector.left = new TreeNode(val);

    return root;
}