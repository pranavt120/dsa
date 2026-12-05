
export class TreeNode{
    constructor(val = 0, left = null, right = null, next = null){
        this.val = val;
        this.left = left;
        this.right = right;
        this.next = this.next;
    }
}


var connect = function(root){
    if(!root) return null;
    let queue = [root, null];

    while(queue.length > 0){
        let level = [];
        let levelSize = queue.length;

        for(let i = 0; i< levelSize; i++){
            let out = queue.shift();
            let nextEL = queue.shift();
            out.next = nextEl ;

            if(out.left) queue.push(out.left);
            if(out.right) queue.push(out.right);
            
        }
    }
    
}

const tree = new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5)), new TreeNode(3, new TreeNode(6), new TreeNode(7)));

connect(tree);