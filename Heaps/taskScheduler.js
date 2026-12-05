var leastInterval = function(tasks, n) {
    const heap = [];

    function insert(item) {
        heap.push(item);
        siftUp(heap.length - 1);
    }

    function siftUp(idx) {
        if (idx === 0) return;
        const parentIdx = Math.floor((idx - 1) / 2);
        if (heap[parentIdx][1] < heap[idx][1]) {
            [heap[parentIdx], heap[idx]] = [heap[idx], heap[parentIdx]];
            siftUp(parentIdx);
        }
    }

    function siftDown(idx) {
        const leftIdx = 2 * idx + 1;
        const rightIdx = 2 * idx + 2;
        if (leftIdx >= heap.length) return;

        let biggerIdx = leftIdx;
        if (rightIdx < heap.length && heap[rightIdx][1] > heap[leftIdx][1]) {
            biggerIdx = rightIdx;
        }

        if (heap[idx][1] < heap[biggerIdx][1]) {
            [heap[idx], heap[biggerIdx]] = [heap[biggerIdx], heap[idx]];
            siftDown(biggerIdx);
        }
    }

    function extractMax() {
        [heap[0], heap[heap.length - 1]] = [heap[heap.length - 1], heap[0]];
        const max = heap.pop();
        siftDown(0);
        return max;
    }

    const freq = {};
    for (const task of tasks) {
        freq[task] = (freq[task] || 0) + 1;
    }
    for (const task in freq) {
        insert([task, freq[task]]);
    }

    let time = 0;
    const coolDownQueue = [];

    while (heap.length > 0 || coolDownQueue.length > 0) {
        if (coolDownQueue.length > 0 && coolDownQueue[0][2] <= time) {
            insert(coolDownQueue.shift());
        }

        if (heap.length > 0) {
            const max = extractMax();
            max[1] -= 1;
            if (max[1] > 0) {
                coolDownQueue.push([max[0], max[1], time + n + 1]);
            }
        }
        time++;
    }

    return time;
};

const tasks = ["A", "A","A", "B", "B", "B"];
console.log(leastInterval(tasks, 2));

