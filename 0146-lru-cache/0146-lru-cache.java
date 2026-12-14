class LRUCache {
    static class Node{
        int key;
        int val;
        Node prev, next;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    Node head;
    Node tail;
    int capacity;
    Map<Integer, Node> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(-1,-1);
        tail = new Node(-1,-1);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        // if it contains i need to remove it from it's pos and place it in front
        Node node = map.get(key);
        remove(node);
        replaceFront(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node currentNode = map.get(key);
            currentNode.val = value;
            remove(currentNode);
            replaceFront(currentNode);
        }
        else{
            if(capacity <=0){
                removeLast();
                capacity++;
            }

            Node newNode = new Node(key, value);
            replaceFront(newNode);
            map.put(key, newNode);
            capacity--;
        }
    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void replaceFront(Node node){
        Node nextNode = head.next;
        head.next = node;
        node.prev = head;
        node.next = nextNode;
        nextNode.prev = node;
    }

    private void removeLast(){
        Node prevNode = tail.prev;
        prevNode.prev.next = tail;
        tail.prev = prevNode.prev;
        map.remove(prevNode.key);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */