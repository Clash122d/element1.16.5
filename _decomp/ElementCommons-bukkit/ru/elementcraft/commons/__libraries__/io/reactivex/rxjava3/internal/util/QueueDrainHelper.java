// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;

public final class QueueDrainHelper
{
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;
    
    private QueueDrainHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T, U> void drainMaxLoop(final SimplePlainQueue<T> q, final Subscriber<? super U> a, final boolean delayError, final Disposable dispose, final QueueDrain<T, U> qd) {
        int missed = 1;
        while (true) {
            final boolean d = qd.done();
            final T v = q.poll();
            final boolean empty = v == null;
            if (checkTerminated(d, empty, a, delayError, q, qd)) {
                if (dispose != null) {
                    dispose.dispose();
                }
                return;
            }
            if (empty) {
                missed = qd.leave(-missed);
                if (missed == 0) {
                    return;
                }
                continue;
            }
            else {
                final long r = qd.requested();
                if (r == 0L) {
                    q.clear();
                    if (dispose != null) {
                        dispose.dispose();
                    }
                    a.onError(MissingBackpressureException.createDefault());
                    return;
                }
                if (!qd.accept(a, v) || r == Long.MAX_VALUE) {
                    continue;
                }
                qd.produced(1L);
            }
        }
    }
    
    public static <T, U> boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> s, final boolean delayError, final SimpleQueue<?> q, final QueueDrain<T, U> qd) {
        if (qd.cancelled()) {
            q.clear();
            return true;
        }
        if (d) {
            if (delayError) {
                if (empty) {
                    final Throwable err = qd.error();
                    if (err != null) {
                        s.onError(err);
                    }
                    else {
                        s.onComplete();
                    }
                    return true;
                }
            }
            else {
                final Throwable err = qd.error();
                if (err != null) {
                    q.clear();
                    s.onError(err);
                    return true;
                }
                if (empty) {
                    s.onComplete();
                    return true;
                }
            }
        }
        return false;
    }
    
    public static <T, U> void drainLoop(final SimplePlainQueue<T> q, final Observer<? super U> a, final boolean delayError, final Disposable dispose, final ObservableQueueDrain<T, U> qd) {
        int missed = 1;
        while (!checkTerminated(qd.done(), q.isEmpty(), a, delayError, q, dispose, qd)) {
            while (true) {
                final boolean d = qd.done();
                final T v = q.poll();
                final boolean empty = v == null;
                if (checkTerminated(d, empty, a, delayError, q, dispose, qd)) {
                    return;
                }
                if (empty) {
                    missed = qd.leave(-missed);
                    if (missed == 0) {
                        return;
                    }
                    break;
                }
                else {
                    qd.accept(a, v);
                }
            }
        }
    }
    
    public static <T, U> boolean checkTerminated(final boolean d, final boolean empty, final Observer<?> observer, final boolean delayError, final SimpleQueue<?> q, final Disposable disposable, final ObservableQueueDrain<T, U> qd) {
        if (qd.cancelled()) {
            q.clear();
            disposable.dispose();
            return true;
        }
        if (d) {
            if (delayError) {
                if (empty) {
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    final Throwable err = qd.error();
                    if (err != null) {
                        observer.onError(err);
                    }
                    else {
                        observer.onComplete();
                    }
                    return true;
                }
            }
            else {
                final Throwable err = qd.error();
                if (err != null) {
                    q.clear();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    observer.onError(err);
                    return true;
                }
                if (empty) {
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    observer.onComplete();
                    return true;
                }
            }
        }
        return false;
    }
    
    public static <T> SimpleQueue<T> createQueue(final int capacityHint) {
        if (capacityHint < 0) {
            return new SpscLinkedArrayQueue<T>(-capacityHint);
        }
        return new SpscArrayQueue<T>(capacityHint);
    }
    
    public static void request(final Subscription s, final int prefetch) {
        s.request((prefetch < 0) ? Long.MAX_VALUE : ((long)prefetch));
    }
    
    public static <T> boolean postCompleteRequest(final long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLong state, final BooleanSupplier isCancelled) {
        long r;
        long u;
        do {
            r = state.get();
            final long r2 = r & Long.MAX_VALUE;
            u = ((r & Long.MIN_VALUE) | BackpressureHelper.addCap(r2, n));
        } while (!state.compareAndSet(r, u));
        if (r == Long.MIN_VALUE) {
            postCompleteDrain(n | Long.MIN_VALUE, (Subscriber<? super Object>)actual, (Queue<Object>)queue, state, isCancelled);
            return true;
        }
        return false;
    }
    
    static boolean isCancelled(final BooleanSupplier cancelled) {
        try {
            return cancelled.getAsBoolean();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            return true;
        }
    }
    
    static <T> boolean postCompleteDrain(long n, final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLong state, final BooleanSupplier isCancelled) {
        long e = n & Long.MIN_VALUE;
        while (true) {
            if (e != n) {
                if (isCancelled(isCancelled)) {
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
                if (isCancelled(isCancelled)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    actual.onComplete();
                    return true;
                }
                n = state.get();
                if (n != e) {
                    continue;
                }
                n = state.addAndGet(-(e & Long.MAX_VALUE));
                if ((n & Long.MAX_VALUE) == 0x0L) {
                    return false;
                }
                e = (n & Long.MIN_VALUE);
            }
        }
    }
    
    public static <T> void postComplete(final Subscriber<? super T> actual, final Queue<T> queue, final AtomicLong state, final BooleanSupplier isCancelled) {
        if (queue.isEmpty()) {
            actual.onComplete();
            return;
        }
        if (postCompleteDrain(state.get(), actual, queue, state, isCancelled)) {
            return;
        }
        while (true) {
            final long r = state.get();
            if ((r & Long.MIN_VALUE) != 0x0L) {
                return;
            }
            final long u = r | Long.MIN_VALUE;
            if (state.compareAndSet(r, u)) {
                if (r != 0L) {
                    postCompleteDrain(u, actual, queue, state, isCancelled);
                }
            }
        }
    }
}
