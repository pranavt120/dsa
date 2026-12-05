var getOrder = function(tasks) {
    const n = tasks.length;
    // Attach original index BEFORE sorting, since sort destroys position info
    const indexedTasks = tasks.map((t, i) => [t[0], t[1], i]);  // [enqueueTime, processingTime, originalIndex]
    indexedTasks.sort((a, b) => a[0] - b[0]);

    const heap = [];  // each node: [processingTime, originalIndex]
    const result = [];
    let time = 0;
    let ptr = 0;

    function isSmaller(a, b) {
        if (a[0] !== b[0]) return a[0] < b[0];
        return a[1] < b[1];  // tie-break by original index
    }

    function siftUp(index) {
        if (index === 0) return;
        const parentIdx = Math.floor((index - 1) / 2);
        if (isSmaller(heap[index], heap[parentIdx])) {
            [heap[parentIdx], heap[index]] = [heap[index], heap[parentIdx]];
            siftUp(parentIdx);
        }
    }

    function siftDown(idx) {
        const leftIdx = 2 * idx + 1;
        const rightIdx = 2 * idx + 2;
        if (leftIdx >= heap.length) return;

        let smallerIdx = leftIdx;
        if (rightIdx < heap.length && isSmaller(heap[rightIdx], heap[leftIdx])) {
            smallerIdx = rightIdx;
        }
        if (isSmaller(heap[smallerIdx], heap[idx])) {
            [heap[idx], heap[smallerIdx]] = [heap[smallerIdx], heap[idx]];
            siftDown(smallerIdx);
        }
    }

    function insert(node) {
        heap.push(node);
        siftUp(heap.length - 1);
    }

    function extractMin() {
        [heap[0], heap[heap.length - 1]] = [heap[heap.length - 1], heap[0]];
        const min = heap.pop();
        siftDown(0);
        return min;
    }

    while (ptr < n || heap.length > 0) {
        if (heap.length === 0) {
            time = Math.max(time, indexedTasks[ptr][0]);
        }

        while (ptr < n && indexedTasks[ptr][0] <= time) {
            insert([indexedTasks[ptr][1], indexedTasks[ptr][2]]);
            ptr++;
        }

        const [processingTime, originalIndex] = extractMin();
        time += processingTime;
        result.push(originalIndex);
    }

    return result;
};