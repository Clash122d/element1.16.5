// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import java.util.concurrent.Callable;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Queue;

public interface Fuseable
{
    public static final int NONE = 0;
    public static final int SYNC = 1;
    public static final int ASYNC = 2;
    public static final int ANY = 3;
    public static final int THREAD_BARRIER = 4;
    
    default String fusionModeName(final int mode) {
        return fusionModeName(mode, false);
    }
    
    default String fusionModeName(final int mode, final boolean ignoreThreadBarrier) {
        int evaluated = mode;
        String threadBarrierSuffix = "";
        if (mode >= 0) {
            evaluated = (mode & 0xFFFFFFFB);
            if (!ignoreThreadBarrier && (mode & 0x4) == 0x4) {
                threadBarrierSuffix = "+THREAD_BARRIER";
            }
        }
        switch (evaluated) {
            case -1: {
                return "Disabled";
            }
            case 0: {
                return "NONE" + threadBarrierSuffix;
            }
            case 1: {
                return "SYNC" + threadBarrierSuffix;
            }
            case 2: {
                return "ASYNC" + threadBarrierSuffix;
            }
            default: {
                return "Unknown(" + evaluated + ")" + threadBarrierSuffix;
            }
        }
    }
    
    public interface QueueSubscription<T> extends Queue<T>, Subscription
    {
        public static final String NOT_SUPPORTED_MESSAGE = "Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.";
        
        int requestFusion(final int p0);
        
        @Nullable
        default T peek() {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean add(@Nullable final T t) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean offer(@Nullable final T t) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default T remove() {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default T element() {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean contains(@Nullable final Object o) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default Iterator<T> iterator() {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default Object[] toArray() {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default <T1> T1[] toArray(final T1[] a) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean remove(@Nullable final Object o) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean containsAll(final Collection<?> c) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean addAll(final Collection<? extends T> c) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean removeAll(final Collection<?> c) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
        
        default boolean retainAll(final Collection<?> c) {
            throw new UnsupportedOperationException("Although QueueSubscription extends Queue it is purely internal and only guarantees support for poll/clear/size/isEmpty. Instances shouldn't be used/exposed as Queue outside of Reactor operators.");
        }
    }
    
    public interface SynchronousSubscription<T> extends QueueSubscription<T>
    {
        default int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x1) != 0x0) {
                return 1;
            }
            return 0;
        }
    }
    
    public interface ScalarCallable<T> extends Callable<T>
    {
    }
    
    public interface ConditionalSubscriber<T> extends CoreSubscriber<T>
    {
        boolean tryOnNext(final T p0);
    }
}
