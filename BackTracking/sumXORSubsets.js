var subsetXORSum = function(nums) {
    let total = 0;

    function backTrack(i, cumulativeXor){
        if(i === nums.length){
            total += cumulativeXor;
            return ;
        }

        backTrack(i+1, cumulativeXor^nums[i]);
        backTrack(i+1, cumulativeXor);
    }
    backTrack(0,0);
    return total;
};