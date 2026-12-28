
var findKthLargest = function(points, k) {
    const heap = [];

    function siftUp(index) {
        if (index === 0) return;
        let parent = Math.floor((index - 1) / 2);
        if (heap[parent] > heap[index]) {
            [heap[parent], heap[index]] = [heap[index], heap[parent]];
            siftUp(parent);
        }
    }

    function siftDown(index) {
        let leftIdx = 2 * index + 1;
        let rightIdx = 2 * index + 2;

        if (leftIdx >= heap.length) return;

        let smallerIdx = leftIdx;
        if (rightIdx < heap.length && heap[rightIdx] < heap[leftIdx]) {
            smallerIdx = rightIdx;
        }

        if (heap[index] > heap[smallerIdx]) {
            [heap[index], heap[smallerIdx]] = [heap[smallerIdx], heap[index]];
            siftDown(smallerIdx);
        }
    }

    function extractMin() {
        [heap[0], heap[heap.length - 1]] = [heap[heap.length - 1], heap[0]];
        heap.pop();
        siftDown(0);
    }

    function insert(point) {
        heap.push(point);
        siftUp(heap.length - 1);

        if (heap.length > k) {
            extractMin();
        }
    }

    for (const point of points) {
        insert(point);
    }

    return heap[0];
};

// const nums = [3,2,1,5,6,4], k = 2;
const nums = [3,2,3,1,2,4,5,5,6], k = 4;
console.log(findKthLargest(nums, k));