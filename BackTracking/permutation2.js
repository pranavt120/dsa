
var permuteUnique = function(nums) {
    const path = [];
    const res = [];
    const used = [];
    nums.sort((a, b) => a - b > 0);

    function backTrack(){
        if(path.length === nums.length){
            res.push([...path]);
            return;
        }

        for(let i = 0; i< nums.length; i++){
            if(used[i]) continue;
            if(i > 0 && nums[i] === nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.push(nums[i]);
            backTrack();
            path.pop();
            used[i] = false;
        }
    }

    backTrack();
    return res;
    
};

const nums = [1,1,2];
console.log(permuteUnique(nums));