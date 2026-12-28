import {TreeNode} from '../Tree/TreeNode.js';


var buildHeap = function(array){
    let tree = null;

    function insertMin(val){
        array.push(val);

        function recurInsrt(currIdx){
            if(currIdx === 0) return;

            let parentIdx = Math.floor((currIdx - 1) / 2);
            if(array[parentIdx] > array[currIdx]){
                let temp = array[parentIdx];
                array[parentIdx] = array[currIdx];
                array[currIdx] = temp;

                recurInsrt(parentIdx);
            }

            return;
        }
        recurInsrt(array.length - 1);

        return array;
    }

    function maxHeapify(){
        let leafStartIndex = Math.floor(array.length / 2);
        let internalNodesLastIndex = leafStartIndex - 1;

        function recurMaxify(index){
            let leftIdx = 2*index + 1;
            let rightIdx = 2* index + 2;

            if(leftIdx >= array.length) return;

            // Find the bigger child (right may not exist)
            let biggerIdx = leftIdx;
            if (rightIdx < array.length && array[rightIdx] > array[leftIdx]) {
                biggerIdx = rightIdx;
            }

            if(array[index] < array[biggerIdx]){
                let temp = array[index];
                array[index] = array[biggerIdx];
                array[biggerIdx] = temp;
                recurMaxify(biggerIdx);
            }
            return;
        }

        while(internalNodesLastIndex >= 0){
            recurMaxify(internalNodesLastIndex);
            internalNodesLastIndex--;
        }

        return array;
    }

    function minHeapify(){
        let leafStartIndex = Math.floor(array.length / 2);
        let internalNodesLastIndex = leafStartIndex - 1;

        function recurMinify(index){
            let leftIdx = 2*index + 1;
            let rightIdx = 2* index + 2;

            if(leftIdx >= array.length) return;

            // Find the smaller child (right may not exist)
            let smallerIdx = leftIdx;
            if (rightIdx < array.length && array[rightIdx] < array[leftIdx]) {
                smallerIdx = rightIdx;
            }

            if(array[index] > array[smallerIdx]){
                let temp = array[index];
                array[index] = array[smallerIdx];
                array[smallerIdx] = temp;
                recurMinify(smallerIdx);
            }
            return;
        }

        while(internalNodesLastIndex >= 0){
            recurMinify(internalNodesLastIndex);
            internalNodesLastIndex--;
        }

        return array;
    }

    function buildRecur(rootIndex){
        if(rootIndex > array.length - 1) return null;

        let node = new TreeNode(array[rootIndex]);
        node.left = buildRecur(2*rootIndex + 1);
        node.right = buildRecur(2*rootIndex + 2);

        return node;
    }

    function buildTree(){
        tree = buildRecur(0);
        return tree;
    }


    function extractMin(){
        // extract root, swap last element with first , pop last , sift down 
        let min = array[0];
        let temp = array[array.length - 1];
        array[array.length - 1] = array[0];
        array[0] = temp;
        array.pop();

        function siftDown(index){
            let leftIdx = 2*index + 1;
            let rightIdx = 2*index + 2;


            if(leftIdx > array.length) return;

            let smallerIdx = leftIdx;

            if (rightIdx < array.length && array[rightIdx] < array[leftIdx]) {
                smallerIdx = rightIdx;
            }

            let smallerIdx = leftIdx;

            if(array[index] > array[smallerIdx]){
                let t = array[smallerIdx];
                array[smallerIdx] = array[index];
                array[index] = t;
                siftDown(smallerIdx);
            }
            return;
        }
        siftDown(0);
        return min;
    }

    return {
        buildTree, minHeapify, maxHeapify, insertMin, extractMin
    }

};

const arr = [9,4,7,1,6,3,2];
const heapBuilder = buildHeap(arr);

console.log(heapBuilder.minHeapify());
//console.log(heapBuilder.maxHeapify());

//console.log(heapBuilder.buildTree());
//console.log(heapBuilder.insertMin(0));
console.log(heapBuilder.extractMin());


export default buildHeap;