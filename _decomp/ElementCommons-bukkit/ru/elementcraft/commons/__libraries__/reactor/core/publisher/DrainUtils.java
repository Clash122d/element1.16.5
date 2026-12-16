// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.function.BooleanSupplier;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

abstract class DrainUtils
{
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;
    
    static <T, F> boolean postCompleteRequest(final long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled) {
        long r;
        long u;
        do {
            r = field.get(instance);
            final long r2 = r & Long.MAX_VALUE;
            u = ((r & Long.MIN_VALUE) | Operators.addCap(r2, n));
        } while (!field.compareAndSet(instance, r, u));
        if (r == Long.MIN_VALUE) {
            postCompleteDrain(n | Long.MIN_VALUE, (Subscriber<? super Object>)actual, (Queue<Object>)queue, (AtomicLongFieldUpdater<Object>)field, instance, isCancelled);
            return true;
        }
        return false;
    }
    
    static <T, F> boolean postCompleteDrain(long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled) {
        long e = n & Long.MIN_VALUE;
        while (true) {
            if (e != n) {
                if (isCancelled.getAsBoolean()) {
                    return true;
                }
                final T t = queue.poll();
                if (t == null) {
                    actual.onComplete();
                    return true;
                }
                actual.onNext(t);
                ++e;
            }
            else {
                if (isCancelled.getAsBoolean()) {
                    return true;
                }
                if (queue.isEmpty()) {
                    actual.onComplete();
                    return true;
                }
                n = field.get(instance);
                if (n != e) {
                    continue;
                }
                n = field.addAndGet(instance, -(e & Long.MAX_VALUE));
                if ((n & Long.MAX_VALUE) == 0x0L) {
                    return false;
                }
                e = (n & Long.MIN_VALUE);
            }
        }
    }
    
    public static <T, F> void postComplete(final CoreSubscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled) {
        if (queue.isEmpty()) {
            actual.onComplete();
            return;
        }
        if (postCompleteDrain(field.get(instance), actual, queue, field, instance, isCancelled)) {
            return;
        }
        while (true) {
            final long r = field.get(instance);
            if ((r & Long.MIN_VALUE) != 0x0L) {
                return;
            }
            final long u = r | Long.MIN_VALUE;
            if (field.compareAndSet(instance, r, u)) {
                if (r != 0L) {
                    postCompleteDrain(u, actual, queue, field, instance, isCancelled);
                }
            }
        }
    }
    
    public static <T, F> boolean postCompleteRequestDelayError(final long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled, final Throwable error) {
        long r;
        long u;
        do {
            r = field.get(instance);
            final long r2 = r & Long.MAX_VALUE;
            u = ((r & Long.MIN_VALUE) | Operators.addCap(r2, n));
        } while (!field.compareAndSet(instance, r, u));
        if (r == Long.MIN_VALUE) {
            postCompleteDrainDelayError(n | Long.MIN_VALUE, (Subscriber<? super Object>)actual, (Queue<Object>)queue, (AtomicLongFieldUpdater<Object>)field, instance, isCancelled, error);
            return true;
        }
        return false;
    }
    
    static <T, F> boolean postCompleteDrainDelayError(long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled, @Nullable final Throwable error) {
        long e = n & Long.MIN_VALUE;
        while (true) {
            if (e != n) {
                if (isCancelled.getAsBoolean()) {
                    return true;
                }
                final T t = queue.poll();
                if (t == null) {
                    if (error == null) {
                        actual.onComplete();
                    }
                    else {
                        actual.onError(error);
                    }
                    return true;
                }
                actual.onNext(t);
                ++e;
            }
            else {
                if (isCancelled.getAsBoolean()) {
                    return true;
                }
                if (queue.isEmpty()) {
                    if (error == null) {
                        actual.onComplete();
                    }
                    else {
                        actual.onError(error);
                    }
                    return true;
                }
                n = field.get(instance);
                if (n != e) {
                    continue;
                }
                n = field.addAndGet(instance, -(e & Long.MAX_VALUE));
                if ((n & Long.MAX_VALUE) == 0x0L) {
                    return false;
                }
                e = (n & Long.MIN_VALUE);
            }
        }
    }
    
    public static <T, F> void postCompleteDelayError(final CoreSubscriber<? super T> actual, final Queue<T> queue, final AtomicLongFieldUpdater<F> field, final F instance, final BooleanSupplier isCancelled, @Nullable final Throwable error) {
        if (queue.isEmpty()) {
            if (error == null) {
                actual.onComplete();
            }
            else {
                actual.onError(error);
            }
            return;
        }
        if (postCompleteDrainDelayError(field.get(instance), actual, queue, field, instance, isCancelled, error)) {
            return;
        }
        while (true) {
            final long r = field.get(instance);
            if ((r & Long.MIN_VALUE) != 0x0L) {
                return;
            }
            final long u = r | Long.MIN_VALUE;
            if (field.compareAndSet(instance, r, u)) {
                if (r != 0L) {
                    postCompleteDrainDelayError(u, actual, queue, field, instance, isCancelled, error);
                }
            }
        }
    }
}
