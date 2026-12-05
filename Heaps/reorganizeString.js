var reorganizeString = function(s) {
    const heap = [];
    let prev = null;
    let reOrganized = "";

    function siftDown(idx) {
        const leftIdx = 2 * idx + 1;
        const rightIdx = 2 * idx + 2;
        if (leftIdx >= heap.length) return;

        let biggerIdx = leftIdx;
        if (rightIdx < heap.length && heap[rightIdx][1] > heap[leftIdx][1]) {
            biggerIdx = rightIdx;
        }
        if (heap[biggerIdx][1] > heap[idx][1]) {
            [heap[idx], heap[biggerIdx]] = [heap[biggerIdx], heap[idx]];
            siftDown(biggerIdx);
        }
    }

    function siftUp(index) {
        if (index === 0) return;
        const parentIdx = Math.floor((index - 1) / 2);
        if (heap[parentIdx][1] < heap[index][1]) {
            [heap[parentIdx], heap[index]] = [heap[index], heap[parentIdx]];
            siftUp(parentIdx);
        }
    }

    function insert(node) {
        heap.push(node);
        siftUp(heap.length - 1);
    }

    function extractMax() {
        [heap[0], heap[heap.length - 1]] = [heap[heap.length - 1], heap[0]];
        const max = heal.pop();
        siftDown(0);
        return max;
    }

    function heapify() {
        for (let i = Math.floor(heap.length / 2) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    // Build frequency map, push into heap, heapify once
    const freq = {};
    for (const ch of s) freq[ch] = (freq[ch] || 0) + 1;
    for (const ch in freq) heap.push([ch, freq[ch]]);
    heapify();

    while (heap.length > 0 || prev) {
        if (heap.length === 0) return "";  // prev exists but nothing to interleave → impossible

        const [ch, count] = extractMax();
        reOrganized += ch;

        if (prev) {
            insert(prev);   // safe: re-inserted AFTER extracting current character
            prev = null;
        }

        if (count - 1 > 0) prev = [ch, count - 1];
    }

    return reOrganized;
};