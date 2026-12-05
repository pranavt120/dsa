
const map = new Map();
const mostRecentPrev = new ListNode();
const LeastRecentAfter = new ListNode();

function ListNode(key, val, next, prev) {
      this.key = (key === undefined ? null: key);
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
      this.prev = (prev ===  undefined ? null : prev)
}

/**
 * @param {number} capacity
 */
var LRUCache = function(capacity) {
    this.max = capacity;
    this.size = 0;
};

/** 
 * @param {number} key
 * @return {number}
 */
LRUCache.prototype.get = function(key) {
    if(size === 0) return -1;
    if(!map.get(key)) return -1;

    let node = map.get(key);
    this.remove(node);
    this.insertAfterhead(node);

    return node.val;
};

/** 
 * @param {number} key 
 * @param {number} value
 * @return {void}
 */
LRUCache.prototype.put = function(key, value) {
    if(map.get(key)){
        let n = map.get(key);
        n.value = value;
        this.remove(n);
        this.insertAfterhead(n);
    }

    if(size === max){
        const node = LeastRecentAfter.prev;
        this.remove(node);
        map.delete(node);
    }

    let newNode = new ListNode(key, value);
    this.insertAfterhead(newNode);
    map.set(key, newNode);
};

LRUCache.prototype.remove = function(node){
    node.prev.next = node.next;
    node.next.prev = node.prev;

}

LRUCache.prototype.insertAfterhead = function(node){
        node.prev = mostRecentPrev;
        node.next = mostRecentPrev.next;

        mostRecentPrev.next.prev = node;
        mostRecentPrev.next = node;
}

/** 
 * Your LRUCache object will be instantiated and called as such:
 * var obj = new LRUCache(capacity)
 * var param_1 = obj.get(key)
 * obj.put(key,value)
 */