
var lowestCommonAncestor = function(root, p, q) {
    if(!root) return null;

    while(root){
        if(p < root.val && q < root.val){
            root = root.left
        }else if(p > root.val && q > root.val){
            root = root.right
        }else{
            return root;
        }
    }

};