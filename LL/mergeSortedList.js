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

var mergeTwoLists = function(l1, l2) {
    let dummy = new ListNode(0);
    let cur = dummy;

    while(l1 && l2){
        if(l1.val > l2.val){
            cur.next = l2;
            l2 = l2.next;
        }else{
            cur.next = l1;
            l1 = l1.next
        }

        cur = cur.next;
    }

    cur.next = l1 || l2;

    return dummy.next;

};


const l1 = new ListNode(5)
const l2 =  new ListNode(1, new ListNode(2, new ListNode(4)));

printLL(mergeTwoLists(l1, l2));