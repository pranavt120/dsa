var permute = function(nums){
    const path = [];
    const res = [];
    const used = [];

    function backTrack(){
        if(path.length === nums.length){
            res.push([...path]);
            return;
        }

        for(let i=0; i<nums.length; i++){
            if(used[i]) continue;
            used[i] = true;
            path.push(nums[i]);
            backTrack();
            path.pop();
            used[i] = false;
        }
    }

    backTrack();
    return res;
}

const set = [1,2,3];
console.log(permute(set));