var calcDistanceFromOrigin = function(point) {
    return point[0] ** 2 + point[1] ** 2;
};

var kClosest = function(points, k) {
    const heap = [];

    function siftUp(index) {
        if (index === 0) return;
        let parent = Math.floor((index - 1) / 2);
        if (heap[parent][0] < heap[index][0]) {
            [heap[parent], heap[index]] = [heap[index], heap[parent]];
            siftUp(parent);
        }
    }

    function siftDown(index) {
        let leftIdx = 2 * index + 1;
        let rightIdx = 2 * index + 2;

        if (leftIdx >= heap.length) return;

        let biggerIdx = leftIdx;
        if (rightIdx < heap.length && heap[rightIdx][0] > heap[leftIdx][0]) {
            biggerIdx = rightIdx;
        }

        if (heap[index][0] < heap[biggerIdx][0]) {
            [heap[index], heap[biggerIdx]] = [heap[biggerIdx], heap[index]];
            siftDown(biggerIdx);
        }
    }

    function extractMax() {
        [heap[0], heap[heap.length - 1]] = [heap[heap.length - 1], heap[0]];
        heap.pop();
        siftDown(0);
    }

    function insert(point) {
        heap.push([calcDistanceFromOrigin(point), ...point]);
        siftUp(heap.length - 1);

        if (heap.length > k) {
            extractMax();
        }
    }

    for (const point of points) {
        insert(point);
    }

    return heap.map(([dist, x, y]) => [x, y]);
};


const points = [[3,3],[5,-1],[-2,4]], k = 2;
console.log(kClosest(points, k));