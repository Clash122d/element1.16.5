// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class FastRemovalQueue<E> implements Iterable<E>
{
    private final Map<E, Node<E>> index;
    private final DoublyLinkedList<E> list;
    
    public FastRemovalQueue() {
        this.index = new ConcurrentHashMap<E, Node<E>>();
        this.list = new DoublyLinkedList<E>();
    }
    
    public void add(final E element) {
        final Node<E> newNode = new Node<E>(element);
        if (this.index.putIfAbsent(element, newNode) == null) {
            this.list.add(newNode);
        }
    }
    
    public boolean moveToTail(final E element) {
        final Node<E> node = this.index.get(element);
        if (node != null) {
            this.list.moveToTail(node);
            return true;
        }
        return false;
    }
    
    public boolean remove(final E element) {
        final Node<E> node = this.index.remove(element);
        return node != null && this.list.remove(node);
    }
    
    public boolean isEmpty() {
        return this.index.isEmpty();
    }
    
    public int size() {
        return this.index.size();
    }
    
    public E poll() {
        final Node<E> node = this.list.removeFirst();
        if (node != null) {
            this.index.remove(((Node<Object>)node).value);
            return (E)((Node<Object>)node).value;
        }
        return null;
    }
    
    public void clear() {
        this.index.clear();
        this.list.clear();
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.list.iterator();
    }
    
    static class Node<E>
    {
        private final E value;
        private Node<E> prev;
        private volatile Node<E> next;
        private volatile boolean deleted;
        
        Node(final E value) {
            this.value = value;
        }
        
        public void setDeleted() {
            this.deleted = true;
        }
        
        public boolean isDeleted() {
            return this.deleted;
        }
        
        public E getValue() {
            return this.value;
        }
    }
    
    static class DoublyLinkedList<E> implements Iterable<E>
    {
        private final WrappedLock lock;
        private Node<E> head;
        private Node<E> tail;
        
        DoublyLinkedList() {
            this.lock = new WrappedLock();
        }
        
        public void clear() {
            this.lock.execute(() -> {
                this.head = null;
                this.tail = null;
            });
        }
        
        public void add(final Node<E> newNode) {
            this.lock.execute(() -> this.addNode(newNode));
        }
        
        private void addNode(final Node<E> newNode) {
            final Node<E> currentTail = this.tail;
            this.tail = newNode;
            if (currentTail == null) {
                this.head = newNode;
            }
            else {
                ((Node<Object>)newNode).prev = (Node<Object>)currentTail;
                ((Node<Object>)currentTail).next = (Node<Object>)newNode;
            }
        }
        
        public boolean remove(final Node<E> node) {
            final Boolean r = this.lock.execute(() -> {
                if (node.isDeleted()) {
                    return false;
                }
                else {
                    this.removeNode(node);
                    node.setDeleted();
                    return true;
                }
            });
            return Boolean.TRUE.equals(r);
        }
        
        private void removeNode(final Node<E> node) {
            final Node<E> prevNode = (Node<E>)((Node<Object>)node).prev;
            final Node<E> nextNode = (Node<E>)((Node<Object>)node).next;
            if (prevNode != null) {
                ((Node<Object>)prevNode).next = (Node<Object>)nextNode;
            }
            else {
                this.head = nextNode;
            }
            if (nextNode != null) {
                ((Node<Object>)nextNode).prev = (Node<Object>)prevNode;
            }
            else {
                this.tail = prevNode;
            }
        }
        
        public void moveToTail(final Node<E> node) {
            this.lock.execute(() -> {
                if (!node.isDeleted()) {
                    this.removeNode(node);
                    node.prev = null;
                    node.next = null;
                    this.addNode(node);
                }
            });
        }
        
        public Node<E> removeFirst() {
            return this.lock.execute(() -> {
                final Node<E> currentHead = this.head;
                if (this.head == this.tail) {
                    this.head = null;
                    this.tail = null;
                }
                else {
                    ((Node<Object>)(this.head = (Node<E>)((Node<Object>)this.head).next)).prev = null;
                }
                if (currentHead != null) {
                    currentHead.setDeleted();
                }
                return currentHead;
            });
        }
        
        @Override
        public Iterator<E> iterator() {
            return new Iterator<E>() {
                private Node<E> current = DoublyLinkedList.this.head;
                
                @Override
                public boolean hasNext() {
                    while (this.current != null && this.current.isDeleted()) {
                        this.current = (Node<E>)((Node<Object>)this.current).next;
                    }
                    return this.current != null;
                }
                
                @Override
                public E next() {
                    if (this.current == null) {
                        throw new NoSuchElementException();
                    }
                    final E value = this.current.getValue();
                    this.current = (Node<E>)((Node<Object>)this.current).next;
                    return value;
                }
            };
        }
    }
}
