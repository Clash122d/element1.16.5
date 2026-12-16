// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromIterable<T> extends Flowable<T>
{
    final Iterable<? extends T> source;
    
    public FlowableFromIterable(final Iterable<? extends T> source) {
        this.source = source;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        Iterator<? extends T> it;
        try {
            it = this.source.iterator();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        subscribe((Subscriber<? super Object>)s, (Iterator<?>)it);
    }
    
    public static <T> void subscribe(final Subscriber<? super T> s, final Iterator<? extends T> it) {
        boolean hasNext;
        try {
            hasNext = it.hasNext();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        if (!hasNext) {
            EmptySubscription.complete(s);
            return;
        }
        if (s instanceof ConditionalSubscriber) {
            s.onSubscribe(new IteratorConditionalSubscription<Object>((ConditionalSubscriber)s, it));
        }
        else {
            s.onSubscribe(new IteratorSubscription<Object>(s, it));
        }
    }
    
    abstract static class BaseRangeSubscription<T> extends BasicQueueSubscription<T>
    {
        private static final long serialVersionUID = -2252972430506210021L;
        Iterator<? extends T> iterator;
        volatile boolean cancelled;
        boolean once;
        
        BaseRangeSubscription(final Iterator<? extends T> it) {
            this.iterator = it;
        }
        
        @Override
        public final int requestFusion(final int mode) {
            return mode & 0x1;
        }
        
        @Nullable
        @Override
        public final T poll() {
            if (this.iterator == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            }
            else if (!this.iterator.hasNext()) {
                return null;
            }
            return Objects.requireNonNull((T)this.iterator.next(), "Iterator.next() returned a null value");
        }
        
        @Override
        public final boolean isEmpty() {
            final Iterator<? extends T> it = this.iterator;
            if (it != null) {
                if (!this.once || it.hasNext()) {
                    return false;
                }
                this.clear();
            }
            return true;
        }
        
        @Override
        public final void clear() {
            this.iterator = null;
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n) && BackpressureHelper.add(this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        @Override
        public final void cancel() {
            this.cancelled = true;
        }
        
        abstract void fastPath();
        
        abstract void slowPath(final long r);
    }
    
    static final class IteratorSubscription<T> extends BaseRangeSubscription<T>
    {
        private static final long serialVersionUID = -6022804456014692607L;
        final Subscriber<? super T> downstream;
        
        IteratorSubscription(final Subscriber<? super T> actual, final Iterator<? extends T> it) {
            super(it);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final Iterator<? extends T> it = this.iterator;
            final Subscriber<? super T> a = this.downstream;
            while (!this.cancelled) {
                T t;
                try {
                    t = (T)it.next();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    a.onError(ex);
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                if (t == null) {
                    a.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                a.onNext(t);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = it.hasNext();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    a.onError(ex2);
                    return;
                }
                if (!b) {
                    if (!this.cancelled) {
                        a.onComplete();
                    }
                }
            }
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final Iterator<? extends T> it = this.iterator;
            final Subscriber<? super T> a = this.downstream;
            while (true) {
                if (e != r) {
                    if (this.cancelled) {
                        return;
                    }
                    T t;
                    try {
                        t = (T)it.next();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        a.onError(ex);
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (t == null) {
                        a.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    a.onNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    boolean b;
                    try {
                        b = it.hasNext();
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        a.onError(ex2);
                        return;
                    }
                    if (!b) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    ++e;
                }
                else {
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
    
    static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T>
    {
        private static final long serialVersionUID = -6022804456014692607L;
        final ConditionalSubscriber<? super T> downstream;
        
        IteratorConditionalSubscription(final ConditionalSubscriber<? super T> actual, final Iterator<? extends T> it) {
            super(it);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final Iterator<? extends T> it = this.iterator;
            final ConditionalSubscriber<? super T> a = this.downstream;
            while (!this.cancelled) {
                T t;
                try {
                    t = (T)it.next();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    a.onError(ex);
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                if (t == null) {
                    a.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                a.tryOnNext(t);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = it.hasNext();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    a.onError(ex2);
                    return;
                }
                if (!b) {
                    if (!this.cancelled) {
                        a.onComplete();
                    }
                }
            }
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final Iterator<? extends T> it = this.iterator;
            final ConditionalSubscriber<? super T> a = this.downstream;
            while (true) {
                if (e != r) {
                    if (this.cancelled) {
                        return;
                    }
                    T t;
                    try {
                        t = (T)it.next();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        a.onError(ex);
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (t == null) {
                        a.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    final boolean b = a.tryOnNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    boolean hasNext;
                    try {
                        hasNext = it.hasNext();
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        a.onError(ex2);
                        return;
                    }
                    if (!hasNext) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    if (!b) {
                        continue;
                    }
                    ++e;
                }
                else {
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
}
