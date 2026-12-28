var combine = function(n, k) {
    const path = [];
    const res = [];

    function backTrack(start){
        if(path.length === k){
            res.push([...path]);
            return;
        } 
        for(let i = start; i<= n; i++){
             path.push(i);
            let curr = i + 1;
            backTrack(curr);
             path.pop();

        }
        return;
    }

    backTrack(1);
    return res;
};

console.log(combine(4,2));