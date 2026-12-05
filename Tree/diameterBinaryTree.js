var diameterOfBinaryTree = function(root) {
    let diam = 0;

    function dfs(root){
        if(!root) return 0;

        let left = dfs(root.left);
        let right = dfs(root.right);
        diam = Math.max(diam, left + right);

        return 1+ Math.max(left, right);
    }
    dfs(root);
    return diam;
};