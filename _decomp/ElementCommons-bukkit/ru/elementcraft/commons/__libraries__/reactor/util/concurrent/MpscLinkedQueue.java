// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiPredicate;
import java.util.AbstractQueue;

final class MpscLinkedQueue<E> extends AbstractQueue<E> implements BiPredicate<E, E>
{
    private volatile LinkedQueueNode<E> producerNode;
    private static final AtomicReferenceFieldUpdater<MpscLinkedQueue, LinkedQueueNode> PRODUCER_NODE_UPDATER;
    private volatile LinkedQueueNode<E> consumerNode;
    private static final AtomicReferenceFieldUpdater<MpscLinkedQueue, LinkedQueueNode> CONSUMER_NODE_UPDATER;
    
    public MpscLinkedQueue() {
        final LinkedQueueNode<E> node = new LinkedQueueNode<E>();
        MpscLinkedQueue.CONSUMER_NODE_UPDATER.lazySet(this, node);
        MpscLinkedQueue.PRODUCER_NODE_UPDATER.getAndSet(this, node);
    }
    
    @Override
    public final boolean offer(final E e) {
        Objects.requireNonNull(e, "The offered value 'e' must be non-null");
        final LinkedQueueNode<E> nextNode = new LinkedQueueNode<E>(e);
        final LinkedQueueNode<E> prevProducerNode = MpscLinkedQueue.PRODUCER_NODE_UPDATER.getAndSet(this, nextNode);
        prevProducerNode.soNext(nextNode);
        return true;
    }
    
    @Override
    public boolean test(final E e1, final E e2) {
        Objects.requireNonNull(e1, "The offered value 'e1' must be non-null");
        Objects.requireNonNull(e2, "The offered value 'e2' must be non-null");
        final LinkedQueueNode<E> nextNode = new LinkedQueueNode<E>(e1);
        final LinkedQueueNode<E> nextNextNode = new LinkedQueueNode<E>(e2);
        final LinkedQueueNode<E> prevProducerNode = MpscLinkedQueue.PRODUCER_NODE_UPDATER.getAndSet(this, nextNextNode);
        nextNode.soNext(nextNextNode);
        prevProducerNode.soNext(nextNode);
        return true;
    }
    
    @Nullable
    @Override
    public E poll() {
        final LinkedQueueNode<E> currConsumerNode = this.consumerNode;
        LinkedQueueNode<E> nextNode = currConsumerNode.lvNext();
        if (nextNode != null) {
            final E nextValue = nextNode.getAndNullValue();
            currConsumerNode.soNext(currConsumerNode);
            MpscLinkedQueue.CONSUMER_NODE_UPDATER.lazySet(this, nextNode);
            return nextValue;
        }
        if (currConsumerNode != this.producerNode) {
            while ((nextNode = currConsumerNode.lvNext()) == null) {}
            final E nextValue = nextNode.getAndNullValue();
            currConsumerNode.soNext(currConsumerNode);
            MpscLinkedQueue.CONSUMER_NODE_UPDATER.lazySet(this, nextNode);
            return nextValue;
        }
        return null;
    }
    
    @Nullable
    @Override
    public E peek() {
        final LinkedQueueNode<E> currConsumerNode = this.consumerNode;
        LinkedQueueNode<E> nextNode = currConsumerNode.lvNext();
        if (nextNode != null) {
            return nextNode.lpValue();
        }
        if (currConsumerNode != this.producerNode) {
            while ((nextNode = currConsumerNode.lvNext()) == null) {}
            return nextNode.lpValue();
        }
        return null;
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        while (this.poll() != null && !this.isEmpty()) {}
    }
    
    @Override
    public int size() {
        LinkedQueueNode<E> chaserNode;
        LinkedQueueNode<E> producerNode;
        int size;
        LinkedQueueNode<E> next;
        for (chaserNode = this.consumerNode, producerNode = this.producerNode, size = 0; chaserNode != producerNode && chaserNode != null && size < Integer.MAX_VALUE; chaserNode = next, ++size) {
            next = chaserNode.lvNext();
            if (next == chaserNode) {
                return size;
            }
        }
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.consumerNode == this.producerNode;
    }
    
    @Override
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }
    
    static {
        PRODUCER_NODE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(MpscLinkedQueue.class, LinkedQueueNode.class, "producerNode");
        CONSUMER_NODE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(MpscLinkedQueue.class, LinkedQueueNode.class, "consumerNode");
    }
    
    static final class LinkedQueueNode<E>
    {
        private volatile LinkedQueueNode<E> next;
        private static final AtomicReferenceFieldUpdater<LinkedQueueNode, LinkedQueueNode> NEXT_UPDATER;
        private E value;
        
        LinkedQueueNode() {
            this(null);
        }
        
        LinkedQueueNode(@Nullable final E val) {
            this.spValue(val);
        }
        
        @Nullable
        public E getAndNullValue() {
            final E temp = this.lpValue();
            this.spValue(null);
            return temp;
        }
        
        @Nullable
        public E lpValue() {
            return this.value;
        }
        
        public void spValue(@Nullable final E newValue) {
            this.value = newValue;
        }
        
        public void soNext(@Nullable final LinkedQueueNode<E> n) {
            LinkedQueueNode.NEXT_UPDATER.lazySet(this, n);
        }
        
        @Nullable
        public LinkedQueueNode<E> lvNext() {
            return this.next;
        }
        
        static {
            NEXT_UPDATER = AtomicReferenceFieldUpdater.newUpdater(LinkedQueueNode.class, LinkedQueueNode.class, "next");
        }
    }
}
