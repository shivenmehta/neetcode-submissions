class LRUCache {

    private static class Node {
        private int key;
        private int value;
        private Node next;
        private Node prev;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }

    private void removeNode(Node node) {

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
    }

    private void addToHead(Node node) {

        node.prev = null;
        node.next = head;

        if (head != null) {
            head.prev = node;
        }

        head = node;

        if (tail == null) {
            tail = node;
        }
    }

    private Map<Integer, Node> nodeMap;
    private int capacity;
    private Node head;
    private Node tail;


    public LRUCache(int capacity) {
        this.nodeMap = new HashMap<>();
        this.capacity = capacity;
        this.head = null;
        this.tail = null;
        
    }
    
    public int get(int key) {
        
        if (!nodeMap.containsKey(key)) {
            return -1;
        }

        Node currentNode = nodeMap.get(key);
        removeNode(currentNode);
        addToHead(currentNode);

        return currentNode.value;
    }
    
    public void put(int key, int value) {
        if (nodeMap.containsKey(key)) {

            Node currentNode = nodeMap.get(key);
            currentNode.value = value;
            removeNode(currentNode);
            addToHead(currentNode);
            
        } else if (nodeMap.size() == this.capacity) {

            int tailKey = tail.key;
            nodeMap.remove(tailKey);
            removeNode(tail);

            Node newNode = new Node(key, value);
            addToHead(newNode);
            nodeMap.put(key, newNode);

        } else {

            Node newNode = new Node(key, value);
            addToHead(newNode);
            nodeMap.put(key, newNode);
        }
    }
}
