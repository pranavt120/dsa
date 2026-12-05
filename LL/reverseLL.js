function ListNode(val, next) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next)
}

var reverseList = function(head) {
    if(!head) return null;
    let prev = null, curr = head, next = head.next;

    while(next !== null){
        curr.next = prev;

        prev = curr;
        curr = next;
        next = next.next;
    }

    curr.next = prev;
    head = curr
    return head;
};

const printLL = (head) => {
    let curr = head;
    while(curr !== null){
        console.log(curr.val + "->");
        curr = curr.next;
    }
}

const ll = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5, null)))));
printLL(reverseList(ll));