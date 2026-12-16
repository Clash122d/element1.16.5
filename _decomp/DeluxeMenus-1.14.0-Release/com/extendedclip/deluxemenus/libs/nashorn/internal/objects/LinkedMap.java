// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import java.util.HashMap;
import java.util.Map;

public class LinkedMap
{
    private final Map<Object, Node> data;
    private final Node head;
    
    public LinkedMap() {
        this.data = new HashMap<Object, Node>();
        this.head = new Node();
    }
    
    public void set(final Object key, final Object value) {
        Node node = this.data.get(key);
        if (node != null) {
            node.setValue(value);
        }
        else {
            node = new Node(key, value);
            this.data.put(key, node);
            this.link(node);
        }
    }
    
    public Object get(final Object key) {
        final Node node = this.data.get(key);
        return (node == null) ? Undefined.getUndefined() : node.getValue();
    }
    
    public boolean has(final Object key) {
        return this.data.containsKey(key);
    }
    
    public boolean delete(final Object key) {
        final Node node = this.data.remove(key);
        if (node != null) {
            this.unlink(node);
            return true;
        }
        return false;
    }
    
    public void clear() {
        this.data.clear();
        for (Node node = this.head.next; node != this.head; node = node.next) {
            node.alive = false;
        }
        this.head.next = this.head;
        this.head.prev = this.head;
    }
    
    public int size() {
        return this.data.size();
    }
    
    public LinkedMapIterator getIterator() {
        return new LinkedMapIterator();
    }
    
    private void link(final Node newNode) {
        newNode.next = this.head;
        newNode.prev = this.head.prev;
        newNode.prev.next = newNode;
        this.head.prev = newNode;
    }
    
    private void unlink(final Node oldNode) {
        oldNode.prev.next = oldNode.next;
        oldNode.next.prev = oldNode.prev;
        oldNode.alive = false;
    }
    
    static class Node
    {
        private final Object key;
        private volatile Object value;
        private volatile boolean alive;
        private volatile Node prev;
        private volatile Node next;
        
        private Node() {
            this(null, null);
            this.next = this;
            this.prev = this;
        }
        
        private Node(final Object key, final Object value) {
            this.alive = true;
            this.key = key;
            this.value = value;
        }
        
        public Object getKey() {
            return this.key;
        }
        
        public Object getValue() {
            return this.value;
        }
        
        void setValue(final Object value) {
            this.value = value;
        }
    }
    
    class LinkedMapIterator
    {
        private Node cursor;
        
        private LinkedMapIterator() {
            this.cursor = LinkedMap.this.head;
        }
        
        public Node next() {
            if (this.cursor != null) {
                while (!this.cursor.alive) {
                    assert this.cursor != LinkedMap.this.head;
                    this.cursor = this.cursor.prev;
                }
                this.cursor = this.cursor.next;
                if (this.cursor == LinkedMap.this.head) {
                    this.cursor = null;
                }
            }
            return this.cursor;
        }
    }
}
