// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.queue;

import java.util.Collection;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.collection.SynchronizedCollection;

public class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E>
{
    private static final long serialVersionUID = 1L;
    
    public static <E> SynchronizedQueue<E> synchronizedQueue(final Queue<E> queue) {
        return new SynchronizedQueue<E>(queue);
    }
    
    protected SynchronizedQueue(final Queue<E> queue) {
        super(queue);
    }
    
    protected SynchronizedQueue(final Queue<E> queue, final Object lock) {
        super(queue, lock);
    }
    
    @Override
    protected Queue<E> decorated() {
        return (Queue)super.decorated();
    }
    
    @Override
    public E element() {
        synchronized (this.lock) {
            return this.decorated().element();
        }
    }
    
    @Override
    public boolean equals(final Object object) {
        if (object == this) {
            return true;
        }
        synchronized (this.lock) {
            return this.decorated().equals(object);
        }
    }
    
    @Override
    public int hashCode() {
        synchronized (this.lock) {
            return this.decorated().hashCode();
        }
    }
    
    @Override
    public boolean offer(final E e) {
        synchronized (this.lock) {
            return this.decorated().offer(e);
        }
    }
    
    @Override
    public E peek() {
        synchronized (this.lock) {
            return this.decorated().peek();
        }
    }
    
    @Override
    public E poll() {
        synchronized (this.lock) {
            return this.decorated().poll();
        }
    }
    
    @Override
    public E remove() {
        synchronized (this.lock) {
            return this.decorated().remove();
        }
    }
}
