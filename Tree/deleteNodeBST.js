
function getMin(root){
    while(root.left){
        root = root.left;
    }
    return root;
}

var deleteNode = function(root, key){
    if(!root) return null;


    if(key < root.val){
       root.left =  deleteNode(root.left, key);
    }else if(key > root.val){
        root.right = deleteNode(root.right, key);
    } else{
        // if node.val is equal to the key
    if(!root.left) return root.right;

    if(!root.right) return root.left;


    // case where both children are present
    let successor = getMin(root);
    root.val = successor.val;
    root.right = deleteNode(root.right, successor.val);

    }

    return root;
}