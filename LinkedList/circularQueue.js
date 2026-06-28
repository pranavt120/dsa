function ListNode(val, next) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
}

/**
 * @param {number} k
 */
var MyCircularQueue = function(k) {
    let maxSize = k, size = 0;
    let rear, front;
   
};

/** 
 * @param {number} value
 * @return {boolean}
 */
MyCircularQueue.prototype.enQueue = function(value) {
    if(size === maxSize) return false;
    let newNode = new ListNode(value);
    if( this.isEmpty()) this.front = this.rear = newNode;
    else{
        front.next = newNode;
        front = front.next;
    }
    size++;
    return true;
};

/**
 * @return {boolean}
 */
MyCircularQueue.prototype.deQueue = function() {
    if(size === 0) return false;
    let temp = rear;
    rear = rear.next;
    temp.next = null;
    size--;
    return true;
};

/**
 * @return {number}
 */
MyCircularQueue.prototype.Front = function() {
    if(size === 0) return -1;
    return front.val;
};

/**
 * @return {number}
 */
MyCircularQueue.prototype.Rear = function() {
    if(size === 0) return -1;
    return rear.val;
};

/**
 * @return {boolean}
 */
MyCircularQueue.prototype.isEmpty = function() {
    if(size === 0){
        return true;
    }

    return false;
};

/**
 * @return {boolean}
 */
MyCircularQueue.prototype.isFull = function() {
    return size === maxSize;
};

/** 
 * Your MyCircularQueue object will be instantiated and called as such:
 * var obj = new MyCircularQueue(k)
 * var param_1 = obj.enQueue(value)
 * var param_2 = obj.deQueue()
 * var param_3 = obj.Front()
 * var param_4 = obj.Rear()
 * var param_5 = obj.isEmpty()
 * var param_6 = obj.isFull()
 */