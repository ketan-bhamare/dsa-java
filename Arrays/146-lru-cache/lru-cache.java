import java.util.*;

class Node {
    int key, val;
    Node prev, next;

    Node(int k, int v) {
        key = k;
        val = v;
    }
}

class LRUCache {
    HashMap<Integer, Node> hm = new HashMap<>();
    Node H = new Node(0,0);
    Node T = new Node(0,0);
    int cap;

    LRUCache(int capacity) {
        cap = capacity;
        H.next = T;
        T.prev = H;
    }

    void delete(Node n) {
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    void add(Node n) {
        n.prev = T.prev;
        n.next = T;
        T.prev.next = n;
        T.prev = n;
    }

    public int get(int key) {
        if(!hm.containsKey(key))
            return -1;

        Node n = hm.get(key);
        delete(n);
        add(n);
        return n.val;
    }

    public void put(int key, int value) {
        if(hm.containsKey(key)) {
            Node n = hm.get(key);
            delete(n);
            n.val = value;
            add(n);
        }
        else {
            if(hm.size() == cap) {
                hm.remove(H.next.key);
                delete(H.next);
            }

            Node n = new Node(key,value);
            hm.put(key,n);
            add(n);
        }
    }
}