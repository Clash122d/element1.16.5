// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

class NextProcessor<O> extends MonoProcessor<O> implements CoreSubscriber<O>, Disposable, Scannable
{
    final boolean isRefCounted;
    volatile NextInner<O>[] subscribers;
    static final AtomicReferenceFieldUpdater<NextProcessor, NextInner[]> SUBSCRIBERS;
    static final NextInner[] EMPTY;
    static final NextInner[] TERMINATED;
    static final NextInner[] EMPTY_WITH_SOURCE;
    volatile Subscription subscription;
    static final AtomicReferenceFieldUpdater<NextProcessor, Subscription> UPSTREAM;
    @Nullable
    CorePublisher<? extends O> source;
    @Nullable
    Throwable error;
    @Nullable
    O value;
    
    @Nullable
    @Override
    public O block() {
        return this.block(null);
    }
    
    @Override
    public boolean isDisposed() {
        return this.isTerminated();
    }
    
    NextProcessor(@Nullable final CorePublisher<? extends O> source) {
        this(source, false);
    }
    
    NextProcessor(@Nullable final CorePublisher<? extends O> source, final boolean isRefCounted) {
        this.source = source;
        this.isRefCounted = isRefCounted;
        NextProcessor.SUBSCRIBERS.lazySet(this, (source != null) ? NextProcessor.EMPTY_WITH_SOURCE : NextProcessor.EMPTY);
    }
    
    @Nullable
    @Override
    public O peek() {
        if (!this.isTerminated()) {
            return null;
        }
        if (this.value != null) {
            return this.value;
        }
        if (this.error != null) {
            RuntimeException re = Exceptions.propagate(this.error);
            re = Exceptions.addSuppressed(re, new Exception("Mono#peek terminated with an error"));
            throw re;
        }
        return null;
    }
    
    @Nullable
    @Override
    public O block(@Nullable final Duration timeout) {
        try {
            if (this.isTerminated()) {
                return this.peek();
            }
            this.connect();
            long delay;
            if (null == timeout) {
                delay = 0L;
            }
            else {
                delay = System.nanoTime() + timeout.toNanos();
            }
            while (!this.isTerminated()) {
                if (timeout != null && delay < System.nanoTime()) {
                    this.doCancel();
                    throw new IllegalStateException("Timeout on Mono blocking read");
                }
                Thread.sleep(1L);
            }
            if (this.error != null) {
                RuntimeException re = Exceptions.propagate(this.error);
                re = Exceptions.addSuppressed(re, new Exception("Mono#block terminated with an error"));
                throw re;
            }
            return this.value;
        }
        catch (final InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread Interruption on Mono blocking read");
        }
    }
    
    @Override
    public final void onComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitValue(null);
    }
    
    void emitEmpty(final Sinks.EmitFailureHandler failureHandler) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitValue(null);
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = failureHandler.onEmitFailure(SignalType.ON_COMPLETE, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER:
                case FAIL_OVERFLOW:
                case FAIL_CANCELLED:
                case FAIL_TERMINATED: {
                    return;
                }
                case FAIL_NON_SERIALIZED: {
                    throw new Sinks.EmissionException(emitResult, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                default: {
                    throw new Sinks.EmissionException(emitResult, "Unknown emitResult value");
                }
            }
        }
    }
    
    @Override
    public final void onError(final Throwable cause) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitError(cause);
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = Sinks.EmitFailureHandler.FAIL_FAST.onEmitFailure(SignalType.ON_ERROR, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER:
                case FAIL_OVERFLOW:
                case FAIL_CANCELLED: {
                    return;
                }
                case FAIL_TERMINATED: {
                    Operators.onErrorDropped(cause, this.currentContext());
                    return;
                }
                case FAIL_NON_SERIALIZED: {
                    throw new Sinks.EmissionException(emitResult, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                default: {
                    throw new Sinks.EmissionException(emitResult, "Unknown emitResult value");
                }
            }
        }
    }
    
    Sinks.EmitResult tryEmitError(final Throwable cause) {
        Objects.requireNonNull(cause, "onError cannot be null");
        if (NextProcessor.UPSTREAM.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.error = cause;
        this.value = null;
        this.source = null;
        for (final NextInner<O> as : NextProcessor.SUBSCRIBERS.getAndSet(this, NextProcessor.TERMINATED)) {
            as.onError(cause);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public final void onNext(@Nullable final O value) {
        if (value == null) {
            this.emitEmpty(Sinks.EmitFailureHandler.FAIL_FAST);
            return;
        }
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitValue(value);
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = Sinks.EmitFailureHandler.FAIL_FAST.onEmitFailure(SignalType.ON_NEXT, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER: {
                    return;
                }
                case FAIL_OVERFLOW: {
                    Operators.onDiscard(value, this.currentContext());
                    this.onError(Exceptions.failWithOverflow("Backpressure overflow during Sinks.Many#emitNext"));
                    return;
                }
                case FAIL_CANCELLED: {
                    Operators.onDiscard(value, this.currentContext());
                    return;
                }
                case FAIL_TERMINATED: {
                    Operators.onNextDropped(value, this.currentContext());
                    return;
                }
                case FAIL_NON_SERIALIZED: {
                    throw new Sinks.EmissionException(emitResult, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                default: {
                    throw new Sinks.EmissionException(emitResult, "Unknown emitResult value");
                }
            }
        }
    }
    
    Sinks.EmitResult tryEmitValue(@Nullable final O value) {
        final Subscription s;
        if ((s = NextProcessor.UPSTREAM.getAndSet(this, Operators.cancelledSubscription())) == Operators.cancelledSubscription()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.value = value;
        final Publisher<? extends O> parent = this.source;
        this.source = null;
        final NextInner<O>[] array = NextProcessor.SUBSCRIBERS.getAndSet(this, NextProcessor.TERMINATED);
        if (value == null) {
            for (final NextInner<O> as : array) {
                as.onComplete();
            }
        }
        else {
            if (s != null && !(parent instanceof Mono)) {
                s.cancel();
            }
            for (final NextInner<O> as : array) {
                as.complete((T)value);
            }
        }
        return Sinks.EmitResult.OK;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.subscription;
        }
        final boolean t = this.isTerminated();
        if (key == Attr.TERMINATED) {
            return t;
        }
        if (key == Attr.CANCELLED) {
            return !t && this.subscription == Operators.cancelledSubscription();
        }
        if (key == Attr.ERROR) {
            return this.getError();
        }
        if (key == Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        return null;
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    @Override
    public long downstreamCount() {
        return this.subscribers.length;
    }
    
    @Override
    public void dispose() {
        final Subscription s = NextProcessor.UPSTREAM.getAndSet(this, Operators.cancelledSubscription());
        if (s == Operators.cancelledSubscription()) {
            return;
        }
        this.source = null;
        if (s != null) {
            s.cancel();
        }
        final NextInner<O>[] a;
        if ((a = NextProcessor.SUBSCRIBERS.getAndSet(this, NextProcessor.TERMINATED)) != NextProcessor.TERMINATED) {
            final Exception e = new CancellationException("Disposed");
            this.error = e;
            this.value = null;
            for (final NextInner<O> as : a) {
                as.onError(e);
            }
        }
    }
    
    @Override
    public void cancel() {
        this.doCancel();
    }
    
    void doCancel() {
        if (this.isTerminated()) {
            return;
        }
        final Subscription s = NextProcessor.UPSTREAM.getAndSet(this, Operators.cancelledSubscription());
        if (s == Operators.cancelledSubscription()) {
            return;
        }
        this.source = null;
        if (s != null) {
            s.cancel();
        }
    }
    
    @Override
    public final void onSubscribe(final Subscription subscription) {
        if (Operators.setOnce(NextProcessor.UPSTREAM, this, subscription)) {
            subscription.request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public boolean isCancelled() {
        return this.subscription == Operators.cancelledSubscription() && !this.isTerminated();
    }
    
    @Override
    public boolean isTerminated() {
        return this.subscribers == NextProcessor.TERMINATED;
    }
    
    @Nullable
    @Override
    public Throwable getError() {
        return this.error;
    }
    
    boolean add(final NextInner<O> ps) {
        while (true) {
            final NextInner<O>[] a = this.subscribers;
            if (a == NextProcessor.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final NextInner<O>[] b = new NextInner[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (NextProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                final Publisher<? extends O> parent = this.source;
                if (parent != null && a == NextProcessor.EMPTY_WITH_SOURCE) {
                    parent.subscribe(this);
                }
                return true;
            }
        }
    }
    
    void remove(final NextInner<O> ps) {
        while (true) {
            final NextInner<O>[] a = this.subscribers;
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == ps) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            boolean disconnect = false;
            NextInner<O>[] b;
            if (n == 1) {
                if (this.isRefCounted && this.source != null) {
                    b = NextProcessor.EMPTY_WITH_SOURCE;
                    disconnect = true;
                }
                else {
                    b = NextProcessor.EMPTY;
                }
            }
            else {
                b = new NextInner[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (NextProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                if (disconnect) {
                    final Subscription oldSubscription = NextProcessor.UPSTREAM.getAndSet(this, null);
                    if (oldSubscription != null) {
                        oldSubscription.cancel();
                    }
                }
            }
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super O> actual) {
        final NextInner<O> as = new NextInner<O>(actual, this);
        actual.onSubscribe(as);
        if (this.add(as)) {
            if (as.isCancelled()) {
                this.remove(as);
            }
        }
        else {
            final Throwable ex = this.error;
            if (ex != null) {
                actual.onError(ex);
            }
            else {
                final O v = this.value;
                if (v != null) {
                    as.complete((T)v);
                }
                else {
                    as.onComplete();
                }
            }
        }
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    void connect() {
        final Publisher<? extends O> parent = this.source;
        if (parent != null && NextProcessor.SUBSCRIBERS.compareAndSet(this, NextProcessor.EMPTY_WITH_SOURCE, NextProcessor.EMPTY)) {
            parent.subscribe(this);
        }
    }
    
    static {
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(NextProcessor.class, (Class<NextInner[]>)NextInner[].class, "subscribers");
        EMPTY = new NextInner[0];
        TERMINATED = new NextInner[0];
        EMPTY_WITH_SOURCE = new NextInner[0];
        UPSTREAM = AtomicReferenceFieldUpdater.newUpdater(NextProcessor.class, Subscription.class, "subscription");
    }
    
    static final class NextInner<T> extends Operators.MonoSubscriber<T, T>
    {
        final NextProcessor<T> parent;
        
        NextInner(final CoreSubscriber<? super T> actual, final NextProcessor<T> parent) {
            super(actual);
            this.parent = parent;
        }
        
        @Override
        public void cancel() {
            if (NextInner.STATE.getAndSet(this, 4) != 4) {
                this.parent.remove(this);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.isCancelled()) {
                this.actual.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.isCancelled()) {
                this.actual.onError(t);
            }
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.parent;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
