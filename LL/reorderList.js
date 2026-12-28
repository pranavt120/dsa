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

function reorderList(head){
    // find mid point
    let slow = head;
    let fast = head;

    while(fast!== null && fast.next!== null){
        fast = fast.next.next;
        slow = slow.next;
    }

    // now fast is at the end and slow is at the middle

    // rever the second half of the list using 3 pointer approach
    let prev = null, curr = slow.next;
    while(curr !==  null){
        let nxt = curr.next;
        curr.next = prev;

        prev = curr;
        curr = nxt;
    }

    // now second half if reversed
    // now merge both lists

    let a = head, b = slow.next;

    while(b !== null){
        let c = a.next;
        let d = b.next;

        a.next = b;
        b.next = c;
        a = c;
        b = d;
    }
}