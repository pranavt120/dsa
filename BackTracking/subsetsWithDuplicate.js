var subsetsWithDup = function(nums) {
  const path = [];
  const res = [];
  
  function backTrack(start){
    res.push([...path]);
    for(let i = start; i < nums.length; i++){
        if(i > start && nums[i] === nums[i - 1]) continue;
        path.push(nums[i]);
        backTrack(i + 1);
        path.pop();
    }
  }

  backTrack(0);
  return res;
};

const nums = [1,2,2];
console.log(subsetsWithDup(nums))