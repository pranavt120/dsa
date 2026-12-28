import {TreeNode} from './TreeNode.js';

var rightSideView = function(root){
   if(!root) return [];
    const queue = [root];
    const result = [];

    while(queue.length > 0){
        let level = queue.length;
        result.push(queue[queue.length - 1 ].val);
        for(let i=0; i< level; i++){
           let out =  queue.shift();
           if(out.left) queue.push(out.left);
           if(out.right) queue.push(out.right);
        }
    }

    return result;
};

const tree = new TreeNode(1, new TreeNode(2, null , new TreeNode(5)), new TreeNode(3, null, new TreeNode(4)));
console.log(rightSideView(tree));