class LRUCache {
    private class Node
    {
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key,int value)
        {
            this.key = key;
            this.value = value;
        }
    }
    
    private final int cap;
    private final HashMap<Integer,Node> cache;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.cap = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);

        head.next = tail;
        tail.prev = head;
    }
    
    private void remove(Node node)
    {
        Node prevNode = node.prev;
        Node nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    private void insert(Node node)
    {
        Node firstNode = head.next;
        node.prev = head;
        node.next = firstNode;
        head.next = node;
        firstNode.prev = node;
    }

    public int get(int key) {
        if(!cache.containsKey(key))
        {
            return -1;
        }
        Node node = cache.get(key);
        remove(node);
        insert(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key))
        {
            Node existing = cache.get(key);
            existing.value = value;
            remove(existing);
            insert(existing);
            return;
        }

        Node newNode = new Node(key,value);
        cache.put(key,newNode);
        insert(newNode);

        if(cache.size() > cap)
        {
            Node lru = tail.prev;
            remove(lru);
            cache.remove(lru.key);
        }
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */