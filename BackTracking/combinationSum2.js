var combinationSum2 = function(candidates, target) {
    const res = [];
    const path = [];
    const map = new Map();

    function backTrack(start, target){
        if(target === 0) {
            map.set(start, true);
            res.push([...path]);
        }
        if(target < 0) return;

        for(let i = start; i < candidates.length; i++){
            if(!map.has(i)){
                target -= candidates[i];
                path.push(candidates[i]);
                backTrack(i+1, target);
                let out = path.pop();
                target += out;
            }
        }

        return;
    }

    backTrack(0, target);
    return res;
};

const candidates = [10,1,2,7,6,1,5];
console.log(combinationSum2(candidates,8));