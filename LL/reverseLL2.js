function ListNode(val, next) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
}

function reverse(head){
    let prev = null;
    while(head){
        let next = head.next;
        head.next = prev;
        prev = curr;
        head = next;
    }
}


function reverLL2(head, left, right){
    let dummy = new ListNode();
    dummy.next = head;
    let curr = dummy;

    let prevLeft = null, afterRight = null, leftNode = null, rightNode = null;

    // find previousLeft
    for(let i = 1; i < left; i++){
        prevLeft = curr.next;
    }

    leftNode = prevLeft.next;
    rightNode = prevLeft.next;

    // find right Node
    for(let i = left; i< right; i++){
        rightNode = rightNode.next;
    }

    afterRight = rightNode.next;

    // isolate the list
    prevLeft.next = null;
    rightNode.next = null;

    reverse(leftNode);

    // join the remaining links

    prevLeft.next = rightNode;
    leftNode.next = afterRight;

    return dummy.next;
}