import { TreeNode } from "./TreeNode.js";

export function bfs(root){
    if(!root) return;
    let arr = [];
    arr.push(root);
    while(arr.length > 0){
        let out = arr.shift();
        console.log(out.val);
        if(out.left){
            arr.push(out.left);
        }
        if(out.right){
            arr.push(out.right);
        }
    }
}

export function bfsLevelInArray(root){
    if(!root) return;
    let queue = [];
    queue.push(root);
    let result = [];
    while(queue.length > 0){
        const levelSize = queue.length;
        const level = [];

       for(let i = 0; i < levelSize; i++){
        let out = queue.shift();
        level.push(out.val);

        if(out.left){
            queue.push(out.left);
        }

        if(out.right){
            queue.push(out.right);
        }
       }
       result.push(level);
    }
    return result;
}

const tree = new TreeNode(1, new TreeNode(2, new TreeNode(3), new TreeNode(4)),  new TreeNode(5));

console.log(bfsLevelInArray(tree));