import { inOrder, TreeNode } from "./TreeNode.js";

var buildTree = function(inorder, postorder) {
    const map = new Map();
    for(let i = 0; i< inorder.length; i++){
        map.set(inorder[i], i);
    }

    function dfs(left, right){
        if(left > right ) return null;

        let root = postorder.pop();
        let rootNode = new TreeNode(root);

         let mid = map.get(root);

        rootNode.right = dfs(mid+1, right);
        rootNode.left = dfs(left, mid-1);

        return rootNode;
    }
    return dfs(0, inOrder.length -1);
};

const  inorder = [9,3,15,20,7];
const postorder = [9,15,7,20,3];

buildTree(inorder, postorder);