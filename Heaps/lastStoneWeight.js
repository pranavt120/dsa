

/**
 * @param {number[]} stones
 * @return {number}
 */
var lastStoneWeight = function(stones) {
    var heapify = function(arr){
        let internalNodesIdx = Math.floor(arr.length / 2);

        while(internalNodesIdx >= 0){
            siftDown(internalNodesIdx);
            internalNodesIdx--;
        }
    }
    var siftDown = function(index){
        let leftIdx = 2*index + 1;
        let rightIdx = 2*index + 2;

        if(leftIdx >= stones.length) return;
        let biggerIdx = leftIdx;
        if(rightIdx < stones.length && stones[rightIdx] > stones[biggerIdx]) biggerIdx = rightIdx;

        if(stones[index] < stones[biggerIdx]){
            let temp = stones[biggerIdx];
            stones[biggerIdx] = stones[index];
            stones[index] = temp;
            siftDown(biggerIdx);
        }
    }

    var extractMax = function(){
        let max = stones[0];
        let temp = stones[stones.length - 1];
        stones[stones.length - 1] = stones[0];
        stones[0] = temp;
        stones.pop();
        siftDown(0);
        return max;
    }   

    var insert = function(val){
        stones.push(val);
        siftUp(stones.length - 1);

    }

    var siftUp = function(index){
        if(index === 0) return;

        let parentIdx = Math.floor((index - 1) / 2);
        if(stones[parentIdx] < stones[index]){
            let temp = stones[parentIdx];
            stones[parentIdx] = stones[index];
            stones[index] = temp;
            siftUp(parentIdx);
        }
    }

    heapify(stones);
    while(stones.length > 1){
        let x = extractMax(stones);
        let y = extractMax(stones);
        let diff = Math.abs(x - y);
        if(diff > 0){
            insert(diff)
        }
    }

    return stones[0] ? stones[0] : 0;
};

// const array = [2,7,4,1,8,1];
const array = [2,2];
console.log(lastStoneWeight(array));