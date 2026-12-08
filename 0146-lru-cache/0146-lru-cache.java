class LRUCache {

    class Node{
        int key;
        int val;

        Node next;
        Node prev;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    HashMap<Integer, Node>  map = new HashMap<>();
    int cap;
    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    public LRUCache(int capacity) {
        cap = capacity;

        head.next = tail;
        tail.prev = head;
    }

    public void addNode(Node newNode){
        Node temp = head.next;

        newNode.next = temp;
        temp.prev = newNode;

        newNode.prev = head;
        head.next = newNode;
    }

    public void delNode(Node delNode){
        Node prevNode = delNode.prev;
        Node nextNode = delNode.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
        
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node res = map.get(key);

            int value = res.val;

            delNode(res);
            addNode(res);
            return value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node exist = map.get(key);

            delNode(exist);

            map.remove(key);
        }

        if(map.size() == cap){
            Node lru = tail.prev;

            delNode(lru);
            map.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, newNode);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */