
import { TreeNode } from "./TreeNode.js";


var isBalanced = function(root) {
    var isBalanced = function(root) {
  if (!root) return true;

  function calcHeight(node) {
    if (!node) return 0;
    return 1 + Math.max(calcHeight(node.left), calcHeight(node.right));
  }

  const leftHeight  = calcHeight(root.left);
  const rightHeight = calcHeight(root.right);

  if (Math.abs(leftHeight - rightHeight) > 1) return false;

  return isBalanced(root.left) && isBalanced(root.right);
};
};


var optimalSolution = (root) => {
    function checkHeight(node){
        if(!node) return 0;

        let left = checkHeight(node.left);
        let right = checkHeight(node.right);

        if(left === -1 || right === -1) return -1;

        if(Math.abs(left - right) > 1) return -1;

        return 1 + Math.max(left, right);
    }

    return checkHeight(root) !== -1;
}