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

function hasCycle(head){
    let fast = head;
    let slow = head;

    while(fast !== null && fast.next !== null){
        fast = fast.next.next;
        slow = slow.next;

        if(fast === slow){
            return true;
        }
    }

    return false;
}