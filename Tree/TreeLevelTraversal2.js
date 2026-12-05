import {TreeNode} from './TreeNode.js';


var levelOrderBottom = function(root) {
  if(!root) return [];
  let queue = [root];
  let result = [];
  while(queue.length > 0){
    let level = [];
    let levelSize = queue.length;
    for(let i = 0; i< levelSize; i++){
        let out = queue.shift();
        level. push(out.val);
        if(out.left) queue.push(out.left);
        if(out.right) queue.push(out.right);
    }

    result.unshift(level);

  }

  return result;
};

const tree = new TreeNode(2, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
console.log(levelOrderBottom(tree));