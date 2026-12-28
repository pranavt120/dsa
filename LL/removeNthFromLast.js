function ListNode(val, next) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
}


const printLL = (head) => {
    let curr = head;
    while(curr !== null){
        console.log(curr.val + "->");
        curr = curr.next;
    }
}

var removeNthFromEnd = function(head, n) {
    let dummy = new ListNode(0);
    dummy.next = head;
    let slow = dummy, fast = dummy;

    for(let i=0; i < n+1; i++){
        fast = fast.next;
    }

    while(fast !== null){
        slow = slow.next;
        fast = fast.next;
    }

    slow.next = slow.next.next;

    return dummy.next;
};


const l1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
printLL(removeNthFromEnd(l1, 2));
