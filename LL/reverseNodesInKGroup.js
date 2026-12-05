function ListNode(val, next) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
}

function reverseList(head){
    let prev = null;
    while(head){
        let next = head.next;
        head.next = prev;
        prev = head;
        head = next;
    }
}


function reverseKGroup(head, k) {
    // Step 1: check k nodes exist
    let check = head;
    for (let i = 0; i < k; i++) {
        if (check === null) return head;
        check = check.next;
    }
    // check is now afterSegment

    // Step 2: reverse k nodes
    let prev = null, curr = head;
    for (let i = 0; i < k; i++) {
        let next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    // prev = new head of reversed segment
    // head = tail of reversed segment
    // curr = afterSegment

    // Step 3: reconnect tail to recursive result
    head.next = reverseKGroup(curr, k);

    return prev;
}

const list = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6))))));
const head = reverseKGroup(list, 3);
console.log(head);