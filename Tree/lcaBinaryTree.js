import { TreeNode } from "./TreeNode.js";

var lowestCommonAncestor = function(root, p, q) {
  let lca = 0;

  function dfs(node){
    if(!node) return undefined;

        if(node === p || node === q) return node;


    let left = dfs(node.left);
    let right = dfs(node.right);


    if(left && right) return node;

    return left ? left : right;
  }  
  dfs(root);
  return lca;
};


const tree = new TreeNode(3, new TreeNode(5, new TreeNode(6), new TreeNode(2, new TreeNode(7), new TreeNode(4))), new TreeNode(1, new TreeNode(0), new TreeNode(8)));

console.log(lowestCommonAncestor(tree, 5, 1))