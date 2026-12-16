// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.LongConsumer;
import java.util.stream.Stream;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;

final class FluxCreate<T> extends Flux<T> implements SourceProducer<T>
{
    final Consumer<? super FluxSink<T>> source;
    final FluxSink.OverflowStrategy backpressure;
    final CreateMode createMode;
    
    FluxCreate(final Consumer<? super FluxSink<T>> source, final FluxSink.OverflowStrategy backpressure, final CreateMode createMode) {
        this.source = Objects.requireNonNull(source, "source");
        this.backpressure = Objects.requireNonNull(backpressure, "backpressure");
        this.createMode = createMode;
    }
    
    static <T> BaseSink<T> createSink(final CoreSubscriber<? super T> t, final FluxSink.OverflowStrategy backpressure) {
        switch (backpressure) {
            case IGNORE: {
                return new IgnoreSink<T>(t);
            }
            case ERROR: {
                return new ErrorAsyncSink<T>(t);
            }
            case DROP: {
                return new DropAsyncSink<T>(t);
            }
            case LATEST: {
                return new LatestAsyncSink<T>(t);
            }
            default: {
                return new BufferAsyncSink<T>(t, Queues.SMALL_BUFFER_SIZE);
            }
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final BaseSink<T> sink = createSink(wrapped, this.backpressure);
        wrapped.onSubscribe(sink);
        try {
            this.source.accept((FluxSink<T>)((this.createMode == CreateMode.PUSH_PULL) ? new SerializedFluxSink<Object>(sink) : sink));
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            sink.error(Operators.onOperatorError(ex, wrapped.currentContext()));
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    enum CreateMode
    {
        PUSH_ONLY, 
        PUSH_PULL;
    }
    
    static final class SerializedFluxSink<T> implements FluxSink<T>, Scannable
    {
        final BaseSink<T> sink;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<SerializedFluxSink, Throwable> ERROR;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<SerializedFluxSink> WIP;
        final Queue<T> mpscQueue;
        volatile boolean done;
        
        SerializedFluxSink(final BaseSink<T> sink) {
            this.sink = sink;
            this.mpscQueue = (Queue)Queues.unboundedMultiproducer().get();
        }
        
        @Deprecated
        @Override
        public Context currentContext() {
            return this.sink.currentContext();
        }
        
        @Override
        public ContextView contextView() {
            return this.sink.contextView();
        }
        
        @Override
        public FluxSink<T> next(final T t) {
            Objects.requireNonNull(t, "t is null in sink.next(t)");
            if (this.sink.isTerminated() || this.done) {
                Operators.onNextDropped(t, this.sink.currentContext());
                return this;
            }
            if (SerializedFluxSink.WIP.get(this) == 0 && SerializedFluxSink.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.sink.next(t);
                }
                catch (final Throwable ex) {
                    Operators.onOperatorError(this.sink, ex, t, this.sink.currentContext());
                }
                if (SerializedFluxSink.WIP.decrementAndGet(this) == 0) {
                    return this;
                }
            }
            else {
                this.mpscQueue.offer(t);
                if (SerializedFluxSink.WIP.getAndIncrement(this) != 0) {
                    return this;
                }
            }
            this.drainLoop();
            return this;
        }
        
        @Override
        public void error(final Throwable t) {
            Objects.requireNonNull(t, "t is null in sink.error(t)");
            if (this.sink.isTerminated() || this.done) {
                Operators.onOperatorError(t, this.sink.currentContext());
                return;
            }
            if (Exceptions.addThrowable(SerializedFluxSink.ERROR, this, t)) {
                this.done = true;
                this.drain();
            }
            else {
                final Context ctx = this.sink.currentContext();
                Operators.onDiscardQueueWithClear(this.mpscQueue, ctx, null);
                Operators.onOperatorError(t, ctx);
            }
        }
        
        @Override
        public void complete() {
            if (this.sink.isTerminated() || this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (SerializedFluxSink.WIP.getAndIncrement(this) == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final Context ctx = this.sink.currentContext();
            final BaseSink<T> e = this.sink;
            final Queue<T> q = this.mpscQueue;
            while (true) {
                if (e.isCancelled()) {
                    Operators.onDiscardQueueWithClear(q, ctx, null);
                    if (SerializedFluxSink.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    if (SerializedFluxSink.ERROR.get(this) != null) {
                        Operators.onDiscardQueueWithClear(q, ctx, null);
                        e.error(Exceptions.terminate(SerializedFluxSink.ERROR, this));
                        return;
                    }
                    final boolean d = this.done;
                    final T v = q.poll();
                    final boolean empty = v == null;
                    if (d && empty) {
                        e.complete();
                        return;
                    }
                    if (empty) {
                        if (SerializedFluxSink.WIP.decrementAndGet(this) == 0) {
                            return;
                        }
                        continue;
                    }
                    else {
                        try {
                            e.next(v);
                        }
                        catch (final Throwable ex) {
                            Operators.onOperatorError(this.sink, ex, v, this.sink.currentContext());
                        }
                    }
                }
            }
        }
        
        @Override
        public FluxSink<T> onRequest(final LongConsumer consumer) {
            this.sink.onPushPullRequest(consumer);
            return this;
        }
        
        @Override
        public FluxSink<T> onCancel(final Disposable d) {
            this.sink.onCancel(d);
            return this;
        }
        
        @Override
        public FluxSink<T> onDispose(final Disposable d) {
            this.sink.onDispose(d);
            return this;
        }
        
        @Override
        public long requestedFromDownstream() {
            return this.sink.requestedFromDownstream();
        }
        
        @Override
        public boolean isCancelled() {
            return this.sink.isCancelled();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.BUFFERED) {
                return this.mpscQueue.size();
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            return this.sink.scanUnsafe(key);
        }
        
        @Override
        public String toString() {
            return this.sink.toString();
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(SerializedFluxSink.class, Throwable.class, "error");
            WIP = AtomicIntegerFieldUpdater.newUpdater(SerializedFluxSink.class, "wip");
        }
    }
    
    static class SerializeOnRequestSink<T> implements FluxSink<T>, Scannable
    {
        final BaseSink<T> baseSink;
        SerializedFluxSink<T> serializedSink;
        FluxSink<T> sink;
        
        SerializeOnRequestSink(final BaseSink<T> sink) {
            this.baseSink = sink;
            this.sink = sink;
        }
        
        @Deprecated
        @Override
        public Context currentContext() {
            return this.sink.currentContext();
        }
        
        @Override
        public ContextView contextView() {
            return this.sink.contextView();
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            return (this.serializedSink != null) ? this.serializedSink.scanUnsafe(key) : this.baseSink.scanUnsafe(key);
        }
        
        @Override
        public void complete() {
            this.sink.complete();
        }
        
        @Override
        public void error(final Throwable e) {
            this.sink.error(e);
        }
        
        @Override
        public FluxSink<T> next(final T t) {
            this.sink.next(t);
            return (FluxSink<T>)((this.serializedSink == null) ? this : this.serializedSink);
        }
        
        @Override
        public long requestedFromDownstream() {
            return this.sink.requestedFromDownstream();
        }
        
        @Override
        public boolean isCancelled() {
            return this.sink.isCancelled();
        }
        
        @Override
        public FluxSink<T> onRequest(final LongConsumer consumer) {
            if (this.serializedSink == null) {
                this.serializedSink = new SerializedFluxSink<T>(this.baseSink);
                this.sink = this.serializedSink;
            }
            return this.sink.onRequest(consumer);
        }
        
        @Override
        public FluxSink<T> onCancel(final Disposable d) {
            this.sink.onCancel(d);
            return this.sink;
        }
        
        @Override
        public FluxSink<T> onDispose(final Disposable d) {
            this.sink.onDispose(d);
            return this;
        }
        
        @Override
        public String toString() {
            return this.baseSink.toString();
        }
    }
    
    abstract static class BaseSink<T> extends AtomicBoolean implements FluxSink<T>, InnerProducer<T>
    {
        static final Disposable TERMINATED;
        static final Disposable CANCELLED;
        static final LongConsumer NOOP_CONSUMER;
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        volatile Disposable disposable;
        static final AtomicReferenceFieldUpdater<BaseSink, Disposable> DISPOSABLE;
        volatile long requested;
        static final AtomicLongFieldUpdater<BaseSink> REQUESTED;
        volatile LongConsumer requestConsumer;
        static final AtomicReferenceFieldUpdater<BaseSink, LongConsumer> REQUEST_CONSUMER;
        
        BaseSink(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            BaseSink.REQUESTED.lazySet(this, Long.MIN_VALUE);
        }
        
        @Deprecated
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public ContextView contextView() {
            return this.actual.currentContext();
        }
        
        @Override
        public void complete() {
            if (this.isTerminated()) {
                return;
            }
            try {
                this.actual.onComplete();
            }
            finally {
                this.disposeResource(false);
            }
        }
        
        @Override
        public void error(final Throwable e) {
            if (this.isTerminated()) {
                Operators.onOperatorError(e, this.ctx);
                return;
            }
            try {
                this.actual.onError(e);
            }
            finally {
                this.disposeResource(false);
            }
        }
        
        @Override
        public final void cancel() {
            this.disposeResource(true);
            this.onCancel();
        }
        
        void disposeResource(final boolean isCancel) {
            final Disposable disposed = isCancel ? BaseSink.CANCELLED : BaseSink.TERMINATED;
            Disposable d = this.disposable;
            if (d != BaseSink.TERMINATED && d != BaseSink.CANCELLED) {
                d = BaseSink.DISPOSABLE.getAndSet(this, disposed);
                if (d != null && d != BaseSink.TERMINATED && d != BaseSink.CANCELLED) {
                    if (isCancel && d instanceof SinkDisposable) {
                        ((SinkDisposable)d).cancel();
                    }
                    d.dispose();
                }
            }
        }
        
        @Override
        public long requestedFromDownstream() {
            return this.requested & Long.MAX_VALUE;
        }
        
        void onCancel() {
        }
        
        @Override
        public final boolean isCancelled() {
            return this.disposable == BaseSink.CANCELLED;
        }
        
        final boolean isTerminated() {
            return this.disposable == BaseSink.TERMINATED;
        }
        
        @Override
        public final void request(final long n) {
            if (Operators.validate(n)) {
                final long s = addCap((BaseSink<Object>)this, n);
                if (hasRequestConsumer(s)) {
                    final LongConsumer consumer = this.requestConsumer;
                    if (!this.isCancelled()) {
                        consumer.accept(n);
                    }
                }
                this.onRequestedFromDownstream();
            }
        }
        
        void onRequestedFromDownstream() {
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public FluxSink<T> onRequest(final LongConsumer consumer) {
            Objects.requireNonNull(consumer, "onRequest");
            this.onPushRequest(consumer);
            return this;
        }
        
        protected void onPushRequest(final LongConsumer initialRequestConsumer) {
            if (!BaseSink.REQUEST_CONSUMER.compareAndSet(this, null, BaseSink.NOOP_CONSUMER)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            initialRequestConsumer.accept(Long.MAX_VALUE);
        }
        
        protected void onPushPullRequest(final LongConsumer requestConsumer) {
            if (!BaseSink.REQUEST_CONSUMER.compareAndSet(this, null, requestConsumer)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            final long initialRequest = markRequestConsumerSet((BaseSink<Object>)this);
            if (initialRequest > 0L) {
                requestConsumer.accept(initialRequest);
            }
        }
        
        @Override
        public final FluxSink<T> onCancel(final Disposable d) {
            Objects.requireNonNull(d, "onCancel");
            final SinkDisposable sd = new SinkDisposable(null, d);
            if (!BaseSink.DISPOSABLE.compareAndSet(this, null, sd)) {
                final Disposable c = this.disposable;
                if (c == BaseSink.CANCELLED) {
                    d.dispose();
                }
                else if (c instanceof SinkDisposable) {
                    final SinkDisposable current = (SinkDisposable)c;
                    if (current.onCancel == null) {
                        current.onCancel = d;
                    }
                    else {
                        d.dispose();
                    }
                }
            }
            return this;
        }
        
        @Override
        public final FluxSink<T> onDispose(final Disposable d) {
            Objects.requireNonNull(d, "onDispose");
            final SinkDisposable sd = new SinkDisposable(d, null);
            if (!BaseSink.DISPOSABLE.compareAndSet(this, null, sd)) {
                final Disposable c = this.disposable;
                if (c == BaseSink.TERMINATED || c == BaseSink.CANCELLED) {
                    d.dispose();
                }
                else if (c instanceof SinkDisposable) {
                    final SinkDisposable current = (SinkDisposable)c;
                    if (current.disposable == null) {
                        current.disposable = d;
                    }
                    else {
                        d.dispose();
                    }
                }
            }
            return this;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.disposable == BaseSink.TERMINATED;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.disposable == BaseSink.CANCELLED;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requestedFromDownstream();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public String toString() {
            return "FluxSink";
        }
        
        static <T> void produced(final BaseSink<T> instance, final long toSub) {
            long s;
            long u;
            do {
                s = instance.requested;
                final long r = s & Long.MAX_VALUE;
                if (r == 0L || r == Long.MAX_VALUE) {
                    return;
                }
                u = Operators.subOrZero(r, toSub);
            } while (!BaseSink.REQUESTED.compareAndSet(instance, s, u | (s & Long.MIN_VALUE)));
        }
        
        static <T> long addCap(final BaseSink<T> instance, final long toAdd) {
            long s;
            long u;
            do {
                s = instance.requested;
                final long r = s & Long.MAX_VALUE;
                if (r == Long.MAX_VALUE) {
                    return s;
                }
                u = Operators.addCap(r, toAdd);
            } while (!BaseSink.REQUESTED.compareAndSet(instance, s, u | (s & Long.MIN_VALUE)));
            return s;
        }
        
        static <T> long markRequestConsumerSet(final BaseSink<T> instance) {
            long s;
            long u;
            do {
                s = instance.requested;
                if (hasRequestConsumer(s)) {
                    return s;
                }
                u = (s & Long.MAX_VALUE);
            } while (!BaseSink.REQUESTED.compareAndSet(instance, s, u));
            return u;
        }
        
        static boolean hasRequestConsumer(final long requestedState) {
            return (requestedState & Long.MIN_VALUE) == 0x0L;
        }
        
        static {
            TERMINATED = OperatorDisposables.DISPOSED;
            CANCELLED = Disposables.disposed();
            NOOP_CONSUMER = (n -> {});
            DISPOSABLE = AtomicReferenceFieldUpdater.newUpdater(BaseSink.class, Disposable.class, "disposable");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BaseSink.class, "requested");
            REQUEST_CONSUMER = AtomicReferenceFieldUpdater.newUpdater(BaseSink.class, LongConsumer.class, "requestConsumer");
        }
    }
    
    static final class IgnoreSink<T> extends BaseSink<T>
    {
        IgnoreSink(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        public FluxSink<T> next(final T t) {
            if (this.isTerminated()) {
                Operators.onNextDropped(t, this.ctx);
                return this;
            }
            if (this.isCancelled()) {
                Operators.onDiscard(t, this.ctx);
                return this;
            }
            this.actual.onNext(t);
            long s;
            long r;
            do {
                s = this.requested;
                r = (s & Long.MAX_VALUE);
            } while (r != 0L && !IgnoreSink.REQUESTED.compareAndSet(this, s, r - 1L | (s & Long.MIN_VALUE)));
            return this;
        }
        
        @Override
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.IGNORE + ")";
        }
    }
    
    abstract static class NoOverflowBaseAsyncSink<T> extends BaseSink<T>
    {
        NoOverflowBaseAsyncSink(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        public final FluxSink<T> next(final T t) {
            if (this.isTerminated()) {
                Operators.onNextDropped(t, this.ctx);
                return this;
            }
            if (this.requestedFromDownstream() != 0L) {
                this.actual.onNext(t);
                BaseSink.produced((BaseSink<Object>)this, 1L);
            }
            else {
                this.onOverflow();
                Operators.onDiscard(t, this.ctx);
            }
            return this;
        }
        
        abstract void onOverflow();
    }
    
    static final class DropAsyncSink<T> extends NoOverflowBaseAsyncSink<T>
    {
        DropAsyncSink(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        void onOverflow() {
        }
        
        @Override
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.DROP + ")";
        }
    }
    
    static final class ErrorAsyncSink<T> extends NoOverflowBaseAsyncSink<T>
    {
        ErrorAsyncSink(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        void onOverflow() {
            this.error(Exceptions.failWithOverflow());
        }
        
        @Override
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.ERROR + ")";
        }
    }
    
    static final class BufferAsyncSink<T> extends BaseSink<T>
    {
        final Queue<T> queue;
        Throwable error;
        volatile boolean done;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<BufferAsyncSink> WIP;
        
        BufferAsyncSink(final CoreSubscriber<? super T> actual, final int capacityHint) {
            super(actual);
            this.queue = (Queue)Queues.unbounded(capacityHint).get();
        }
        
        @Override
        public FluxSink<T> next(final T t) {
            this.queue.offer(t);
            this.drain();
            return this;
        }
        
        @Override
        public void error(final Throwable e) {
            this.error = e;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void complete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        void onRequestedFromDownstream() {
            this.drain();
        }
        
        @Override
        void onCancel() {
            this.drain();
        }
        
        void drain() {
            if (BufferAsyncSink.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super T> a = this.actual;
            final Queue<T> q = this.queue;
            while (true) {
                final long r = this.requestedFromDownstream();
                long e = 0L;
                while (e != r) {
                    if (this.isCancelled()) {
                        Operators.onDiscardQueueWithClear(q, this.ctx, null);
                        if (BufferAsyncSink.WIP.decrementAndGet(this) != 0) {
                            continue;
                        }
                        return;
                    }
                    else {
                        final boolean d = this.done;
                        final T o = q.poll();
                        final boolean empty = o == null;
                        if (d && empty) {
                            final Throwable ex = this.error;
                            if (ex != null) {
                                super.error(ex);
                            }
                            else {
                                super.complete();
                            }
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(o);
                        ++e;
                    }
                }
                if (e == r) {
                    if (this.isCancelled()) {
                        Operators.onDiscardQueueWithClear(q, this.ctx, null);
                        if (BufferAsyncSink.WIP.decrementAndGet(this) != 0) {
                            continue;
                        }
                        return;
                    }
                    else {
                        final boolean d = this.done;
                        final boolean empty2 = q.isEmpty();
                        if (d && empty2) {
                            final Throwable ex2 = this.error;
                            if (ex2 != null) {
                                super.error(ex2);
                            }
                            else {
                                super.complete();
                            }
                            return;
                        }
                    }
                }
                if (e != 0L) {
                    BaseSink.produced((BaseSink<Object>)this, e);
                }
                if (BufferAsyncSink.WIP.decrementAndGet(this) == 0) {
                    return;
                }
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.BUFFER + ")";
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(BufferAsyncSink.class, "wip");
        }
    }
    
    static final class LatestAsyncSink<T> extends BaseSink<T>
    {
        final AtomicReference<T> queue;
        Throwable error;
        volatile boolean done;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<LatestAsyncSink> WIP;
        
        LatestAsyncSink(final CoreSubscriber<? super T> actual) {
            super(actual);
            this.queue = new AtomicReference<T>();
        }
        
        @Override
        public FluxSink<T> next(final T t) {
            final T old = this.queue.getAndSet(t);
            Operators.onDiscard(old, this.ctx);
            this.drain();
            return this;
        }
        
        @Override
        public void error(final Throwable e) {
            this.error = e;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void complete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        void onRequestedFromDownstream() {
            this.drain();
        }
        
        @Override
        void onCancel() {
            this.drain();
        }
        
        void drain() {
            if (LatestAsyncSink.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super T> a = this.actual;
            final AtomicReference<T> q = this.queue;
            while (true) {
                final long r = this.requestedFromDownstream();
                long e = 0L;
                while (e != r) {
                    if (this.isCancelled()) {
                        final T old = q.getAndSet(null);
                        Operators.onDiscard(old, this.ctx);
                        if (LatestAsyncSink.WIP.decrementAndGet(this) != 0) {
                            continue;
                        }
                        return;
                    }
                    else {
                        final boolean d = this.done;
                        final T o = q.getAndSet(null);
                        final boolean empty = o == null;
                        if (d && empty) {
                            final Throwable ex = this.error;
                            if (ex != null) {
                                super.error(ex);
                            }
                            else {
                                super.complete();
                            }
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(o);
                        ++e;
                    }
                }
                if (e == r) {
                    if (this.isCancelled()) {
                        final T old = q.getAndSet(null);
                        Operators.onDiscard(old, this.ctx);
                        if (LatestAsyncSink.WIP.decrementAndGet(this) != 0) {
                            continue;
                        }
                        return;
                    }
                    else {
                        final boolean d = this.done;
                        final boolean empty2 = q.get() == null;
                        if (d && empty2) {
                            final Throwable ex2 = this.error;
                            if (ex2 != null) {
                                super.error(ex2);
                            }
                            else {
                                super.complete();
                            }
                            return;
                        }
                    }
                }
                if (e != 0L) {
                    BaseSink.produced((BaseSink<Object>)this, e);
                }
                if (LatestAsyncSink.WIP.decrementAndGet(this) == 0) {
                    return;
                }
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue.get() != null) ? 1 : 0;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.LATEST + ")";
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(LatestAsyncSink.class, "wip");
        }
    }
    
    static final class SinkDisposable implements Disposable
    {
        Disposable onCancel;
        Disposable disposable;
        
        SinkDisposable(@Nullable final Disposable disposable, @Nullable final Disposable onCancel) {
            this.disposable = disposable;
            this.onCancel = onCancel;
        }
        
        @Override
        public void dispose() {
            if (this.disposable != null) {
                this.disposable.dispose();
            }
        }
        
        public void cancel() {
            if (this.onCancel != null) {
                this.onCancel.dispose();
            }
        }
    }
}
