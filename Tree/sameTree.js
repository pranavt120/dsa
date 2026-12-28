import {TreeNode} from './TreeNode.js';


var isSame = function(p, q) {
 if(!p && !q) return true;
    if(!p || !q) return false

    const leftQ = [p];
    const rightQ = [q];

    while(leftQ.length > 0 && rightQ.length > 0){
        let left = leftQ.shift();
        let right = rightQ.shift();

        if(!left && !right) continue;
        if( !left || !right) return false;
        if(left.val !== right.val) return false;
        
        leftQ.push(left.left);
        leftQ.push(left.right);
        rightQ.push(right.left);
        rightQ.push(right.right);
    }
    return true;
};