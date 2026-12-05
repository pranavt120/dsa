function findDuplicate(nums){

    for(const num of nums){
        let idx = Math.abs(num) - 1;

        if(nums[idx] < 0){
            return Math.abs(num);
        }else{
            nums[idx] *= -1;
        }
    }
}

console.log(findDuplicate([1,2,3,2,2]));