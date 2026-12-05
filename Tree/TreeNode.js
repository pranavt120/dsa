

export class TreeNode{
    constructor(val = 0, left = null, right = null){
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

export function postOrder(root){
        if(!root){
            return;
        }

        postOrder(root.left);
        postOrder(root.right);

        console.log(root.val);
    }

export function inOrder(root){
    if(!root){
        return;
    }

    inOrder(root.left);
    console.log(root.val);
    inOrder(root.right);
}

export function preOrder(root){
    if(!root) return;

    console.log(root.val);
    preOrder(root.left);
    preOrder(root.right);
}