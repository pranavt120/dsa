
var kthSmallest = function(root, k) {
    let count = 0;
    let result = null;

    function dfs(node, k){
        if(!node || result) return;

        dfs(node.left);
        count++;
        if(count === k) result = node.val;
        dfs(node.right);
    }

    return result;
    
};