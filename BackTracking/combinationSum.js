var combinationSum = function(candidates, target) {
    const res = [];
    const path = [];

    function backTrack(target, start){
        if(target === 0) res.push([...path]);
        if(target < 0) return;

        for(let i = start; i< candidates.length; i++){
            target -= candidates[i];
            path.push(candidates[i]);
            backTrack(target, i);
            let out = path.pop();
            target += out;
        }
    }

    backTrack(target, 0);
    return res;
};

const candidates = [2,3,6,7];
const target = 7;

console.log(combinationSum(candidates, target));