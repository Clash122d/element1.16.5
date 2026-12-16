// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.queue;

import java.util.Collection;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.collection.AbstractCollectionDecorator;

public abstract class AbstractQueueDecorator<E> extends AbstractCollectionDecorator<E> implements Queue<E>
{
    private static final long serialVersionUID = -2629815475789577029L;
    
    protected AbstractQueueDecorator() {
    }
    
    protected AbstractQueueDecorator(final Queue<E> queue) {
        super(queue);
    }
    
    @Override
    protected Queue<E> decorated() {
        return (Queue)super.decorated();
    }
    
    @Override
    public boolean offer(final E obj) {
        return this.decorated().offer(obj);
    }
    
    @Override
    public E poll() {
        return this.decorated().poll();
    }
    
    @Override
    public E peek() {
        return this.decorated().peek();
    }
    
    @Override
    public E element() {
        return this.decorated().element();
    }
    
    @Override
    public E remove() {
        return this.decorated().remove();
    }
}
