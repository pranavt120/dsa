import {TreeNode} from './TreeNode.js';


var isSymmetric = function(root) {
    if(!root) return true;

    const leftQ = [root];
    const rightQ = [root];

    while(leftQ.length > 0 && rightQ.length > 0){
        let left = leftQ.shift();
        let right = rightQ.shift();

        if(!left && !right) continue;
        if( !left || !right) return false;
        if(left.val !== right.val) return false;4
        
        leftQ.push(left.left);
        leftQ.push(left.rigth);
        rightQ.push(right.right);
        rightQ.push(right.left)
    }
    return true;
};