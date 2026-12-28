function ListNode(val, next, random) {
      this.val = (val===undefined ? 0 : val)
      this.next = (next===undefined ? null : next);
      this.random = (random === undefined ? null: random);
}


const printLL = (head) => {
    let curr = head;
    while(curr !== null){
        console.log(curr.val + "->");
        curr = curr.next;
    }
}

function copyRandomList(head){
    if(!head) return null;

    let map = new Map();
    let curr = head;
    
    while(curr){
        let node = new ListNode(orig.val);
        map.set(curr, node);
        curr = curr.next;
    }

    curr = head;
    while(curr){
        const copy = map.get(curr);
        copy.next = map.get(curr.next) ?? null;
        copy.random = map.get(curr.random) ?? null;
        curr = curr.next;
    }

    return map.get(head);
}


const ll = new ListNode(7, new ListNode(13, new ListNode(11, new ListNode(10, new ListNode(1, null, 0), 2), 4), 0), null);
copyRandomList(ll);