// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;

public final class MpscLinkedQueue<T> implements SimplePlainQueue<T>
{
    private final AtomicReference<LinkedQueueNode<T>> producerNode;
    private final AtomicReference<LinkedQueueNode<T>> consumerNode;
    
    public MpscLinkedQueue() {
        this.producerNode = new AtomicReference<LinkedQueueNode<T>>();
        this.consumerNode = new AtomicReference<LinkedQueueNode<T>>();
        final LinkedQueueNode<T> node = new LinkedQueueNode<T>();
        this.spConsumerNode(node);
        this.xchgProducerNode(node);
    }
    
    @Override
    public boolean offer(final T e) {
        if (null == e) {
            throw new NullPointerException("Null is not a valid element");
        }
        final LinkedQueueNode<T> nextNode = new LinkedQueueNode<T>(e);
        final LinkedQueueNode<T> prevProducerNode = this.xchgProducerNode(nextNode);
        prevProducerNode.soNext(nextNode);
        return true;
    }
    
    @Nullable
    @Override
    public T poll() {
        final LinkedQueueNode<T> currConsumerNode = this.lpConsumerNode();
        LinkedQueueNode<T> nextNode = currConsumerNode.lvNext();
        if (nextNode != null) {
            final T nextValue = nextNode.getAndNullValue();
            this.spConsumerNode(nextNode);
            return nextValue;
        }
        if (currConsumerNode != this.lvProducerNode()) {
            while ((nextNode = currConsumerNode.lvNext()) == null) {}
            final T nextValue = nextNode.getAndNullValue();
            this.spConsumerNode(nextNode);
            return nextValue;
        }
        return null;
    }
    
    @Override
    public boolean offer(final T v1, final T v2) {
        this.offer(v1);
        this.offer(v2);
        return true;
    }
    
    @Override
    public void clear() {
        while (this.poll() != null && !this.isEmpty()) {}
    }
    
    LinkedQueueNode<T> lvProducerNode() {
        return this.producerNode.get();
    }
    
    LinkedQueueNode<T> xchgProducerNode(final LinkedQueueNode<T> node) {
        return this.producerNode.getAndSet(node);
    }
    
    LinkedQueueNode<T> lvConsumerNode() {
        return this.consumerNode.get();
    }
    
    LinkedQueueNode<T> lpConsumerNode() {
        return this.consumerNode.get();
    }
    
    void spConsumerNode(final LinkedQueueNode<T> node) {
        this.consumerNode.lazySet(node);
    }
    
    @Override
    public boolean isEmpty() {
        return this.lvConsumerNode() == this.lvProducerNode();
    }
    
    static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>>
    {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;
        
        LinkedQueueNode() {
        }
        
        LinkedQueueNode(final E val) {
            this.spValue(val);
        }
        
        public E getAndNullValue() {
            final E temp = this.lpValue();
            this.spValue(null);
            return temp;
        }
        
        public E lpValue() {
            return this.value;
        }
        
        public void spValue(final E newValue) {
            this.value = newValue;
        }
        
        public void soNext(final LinkedQueueNode<E> n) {
            this.lazySet(n);
        }
        
        public LinkedQueueNode<E> lvNext() {
            return this.get();
        }
    }
}
