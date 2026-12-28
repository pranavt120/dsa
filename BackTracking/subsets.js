var subsets = function(nums) {
    const res = [];
    const path = [];

    function backtrack(start){
        res.push([...path]);

        for(let i = start; i < nums.length; i++){
            path.push(nums[i]);
            backtrack(i + 1);
            path.pop();
        }
    }
    
    backtrack(0);
    return res;
};

const set = [1,2,3];
console.log(subsets(set));