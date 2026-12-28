var searchBST = function(root, val) {
    if(!root) return null;
    let node = root;

    while(node){
        if(node.val === val){
            return node;
        }

        if(node.val > val) node = node.left;
        else node = node.right;
    }
    return null;
};