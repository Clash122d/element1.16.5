// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxPublishOn<T> extends InternalFluxOperator<T, T> implements Fuseable
{
    final Scheduler scheduler;
    final boolean delayError;
    final Supplier<? extends Queue<T>> queueSupplier;
    final int prefetch;
    final int lowTide;
    
    FluxPublishOn(final Flux<? extends T> source, final Scheduler scheduler, final boolean delayError, final int prefetch, final int lowTide, final Supplier<? extends Queue<T>> queueSupplier) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
        this.delayError = delayError;
        this.prefetch = prefetch;
        this.lowTide = lowTide;
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Scheduler.Worker worker = Objects.requireNonNull(this.scheduler.createWorker(), "The scheduler returned a null worker");
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super T> cs = (ConditionalSubscriber)actual;
            this.source.subscribe(new PublishOnConditionalSubscriber<Object>((ConditionalSubscriber<? super I>)cs, this.scheduler, worker, this.delayError, this.prefetch, this.lowTide, (Supplier<? extends Queue<? super I>>)this.queueSupplier));
            return null;
        }
        return new PublishOnSubscriber<Object>(actual, this.scheduler, worker, this.delayError, this.prefetch, this.lowTide, this.queueSupplier);
    }
    
    static final class PublishOnSubscriber<T> implements QueueSubscription<T>, Runnable, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Scheduler scheduler;
        final Scheduler.Worker worker;
        final boolean delayError;
        final int prefetch;
        final int limit;
        final Supplier<? extends Queue<T>> queueSupplier;
        Subscription s;
        Queue<T> queue;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<PublishOnSubscriber> WIP;
        volatile int discardGuard;
        static final AtomicIntegerFieldUpdater<PublishOnSubscriber> DISCARD_GUARD;
        volatile long requested;
        static final AtomicLongFieldUpdater<PublishOnSubscriber> REQUESTED;
        int sourceMode;
        long produced;
        boolean outputFused;
        
        PublishOnSubscriber(final CoreSubscriber<? super T> actual, final Scheduler scheduler, final Scheduler.Worker worker, final boolean delayError, final int prefetch, final int lowTide, final Supplier<? extends Queue<T>> queueSupplier) {
            this.actual = actual;
            this.worker = worker;
            this.scheduler = scheduler;
            this.delayError = delayError;
            this.prefetch = prefetch;
            this.queueSupplier = queueSupplier;
            this.limit = Operators.unboundedOrLimit(prefetch, lowTide);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                        this.actual.onSubscribe(this);
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = (Queue)this.queueSupplier.get();
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.trySchedule(this, null, null);
                return;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.cancelled) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (!this.queue.offer(t)) {
                Operators.onDiscard(t, this.actual.currentContext());
                this.error = Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.actual.currentContext());
                this.done = true;
            }
            this.trySchedule(this, null, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.error = t;
            this.done = true;
            this.trySchedule(null, t, null);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.trySchedule(null, null, null);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(PublishOnSubscriber.REQUESTED, this, n);
                this.trySchedule(this, null, null);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
            this.worker.dispose();
            if (PublishOnSubscriber.WIP.getAndIncrement(this) == 0) {
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else if (!this.outputFused) {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
            }
        }
        
        void trySchedule(@Nullable final Subscription subscription, @Nullable final Throwable suppressed, @Nullable final Object dataSignal) {
            if (PublishOnSubscriber.WIP.getAndIncrement(this) != 0) {
                if (this.cancelled) {
                    if (this.sourceMode == 2) {
                        this.queue.clear();
                    }
                    else {
                        Operators.onDiscard(dataSignal, this.actual.currentContext());
                    }
                }
                return;
            }
            try {
                this.worker.schedule(this);
            }
            catch (final RejectedExecutionException ree) {
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else if (this.outputFused) {
                    this.clear();
                }
                else {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
                if (this.cancelled) {
                    Operators.onErrorDropped(ree, this.actual.currentContext());
                    return;
                }
                this.actual.onError(Operators.onRejectedExecution(ree, subscription, suppressed, dataSignal, this.actual.currentContext()));
            }
        }
        
        void runSync() {
            int missed = 1;
            final Subscriber<? super T> a = this.actual;
            final Queue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                for (long r = this.requested; e != r; ++e) {
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        this.doError(a, Operators.onOperatorError(this.s, ex, this.actual.currentContext()));
                        return;
                    }
                    if (this.cancelled) {
                        Operators.onDiscard(v, this.actual.currentContext());
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        return;
                    }
                    if (v == null) {
                        this.doComplete(a);
                        return;
                    }
                    a.onNext(v);
                }
                if (this.cancelled) {
                    Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                    return;
                }
                if (q.isEmpty()) {
                    this.doComplete(a);
                    return;
                }
                final int w = this.wip;
                if (missed == w) {
                    this.produced = e;
                    missed = PublishOnSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        void runAsync() {
            int missed = 1;
            final Subscriber<? super T> a = this.actual;
            final Queue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                long r = this.requested;
                while (e != r) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.s.cancel();
                        if (this.sourceMode == 2) {
                            this.queue.clear();
                        }
                        else {
                            Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                        }
                        this.doError(a, Operators.onOperatorError(ex, this.actual.currentContext()));
                        return;
                    }
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a, v)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                    ++e;
                    if (e != this.limit) {
                        continue;
                    }
                    if (r != Long.MAX_VALUE) {
                        r = PublishOnSubscriber.REQUESTED.addAndGet(this, -e);
                    }
                    this.s.request(e);
                    e = 0L;
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, null)) {
                    return;
                }
                final int w = this.wip;
                if (missed == w) {
                    this.produced = e;
                    missed = PublishOnSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        void runBackfused() {
            int missed = 1;
            while (!this.cancelled) {
                final boolean d = this.done;
                this.actual.onNext(null);
                if (d) {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.doError(this.actual, e);
                    }
                    else {
                        this.doComplete(this.actual);
                    }
                    return;
                }
                missed = PublishOnSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            this.clear();
        }
        
        void doComplete(final Subscriber<?> a) {
            a.onComplete();
            this.worker.dispose();
        }
        
        void doError(final Subscriber<?> a, final Throwable e) {
            try {
                a.onError(e);
            }
            finally {
                this.worker.dispose();
            }
        }
        
        @Override
        public void run() {
            if (this.outputFused) {
                this.runBackfused();
            }
            else if (this.sourceMode == 1) {
                this.runSync();
            }
            else {
                this.runAsync();
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, @Nullable final T v) {
            if (this.cancelled) {
                Operators.onDiscard(v, this.actual.currentContext());
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
                return true;
            }
            if (d) {
                if (this.delayError) {
                    if (empty) {
                        final Throwable e = this.error;
                        if (e != null) {
                            this.doError(a, e);
                        }
                        else {
                            this.doComplete(a);
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        Operators.onDiscard(v, this.actual.currentContext());
                        if (this.sourceMode == 2) {
                            this.queue.clear();
                        }
                        else {
                            Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                        }
                        this.doError(a, e);
                        return true;
                    }
                    if (empty) {
                        this.doComplete(a);
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.worker;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void clear() {
            if (PublishOnSubscriber.DISCARD_GUARD.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                final int dg = this.discardGuard;
                if (missed == dg) {
                    missed = PublishOnSubscriber.DISCARD_GUARD.addAndGet(this, -missed);
                    if (missed == 0) {
                        break;
                    }
                    continue;
                }
                else {
                    missed = dg;
                }
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.queue.poll();
            if (v != null && this.sourceMode != 1) {
                final long p = this.produced + 1L;
                if (p == this.limit) {
                    this.produced = 0L;
                    this.s.request(p);
                }
                else {
                    this.produced = p;
                }
            }
            return v;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(PublishOnSubscriber.class, "wip");
            DISCARD_GUARD = AtomicIntegerFieldUpdater.newUpdater(PublishOnSubscriber.class, "discardGuard");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(PublishOnSubscriber.class, "requested");
        }
    }
    
    static final class PublishOnConditionalSubscriber<T> implements QueueSubscription<T>, Runnable, InnerOperator<T, T>
    {
        final ConditionalSubscriber<? super T> actual;
        final Scheduler.Worker worker;
        final Scheduler scheduler;
        final boolean delayError;
        final int prefetch;
        final int limit;
        final Supplier<? extends Queue<T>> queueSupplier;
        Subscription s;
        Queue<T> queue;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<PublishOnConditionalSubscriber> WIP;
        volatile int discardGuard;
        static final AtomicIntegerFieldUpdater<PublishOnConditionalSubscriber> DISCARD_GUARD;
        volatile long requested;
        static final AtomicLongFieldUpdater<PublishOnConditionalSubscriber> REQUESTED;
        int sourceMode;
        long produced;
        long consumed;
        boolean outputFused;
        
        PublishOnConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Scheduler scheduler, final Scheduler.Worker worker, final boolean delayError, final int prefetch, final int lowTide, final Supplier<? extends Queue<T>> queueSupplier) {
            this.actual = actual;
            this.worker = worker;
            this.scheduler = scheduler;
            this.delayError = delayError;
            this.prefetch = prefetch;
            this.queueSupplier = queueSupplier;
            this.limit = Operators.unboundedOrLimit(prefetch, lowTide);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                        this.actual.onSubscribe(this);
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = (Queue)this.queueSupplier.get();
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.trySchedule(this, null, null);
                return;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.cancelled) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (!this.queue.offer(t)) {
                Operators.onDiscard(t, this.actual.currentContext());
                this.error = Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.actual.currentContext());
                this.done = true;
            }
            this.trySchedule(this, null, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.error = t;
            this.done = true;
            this.trySchedule(null, t, null);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.trySchedule(null, null, null);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(PublishOnConditionalSubscriber.REQUESTED, this, n);
                this.trySchedule(this, null, null);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
            this.worker.dispose();
            if (PublishOnConditionalSubscriber.WIP.getAndIncrement(this) == 0) {
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else if (!this.outputFused) {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
            }
        }
        
        void trySchedule(@Nullable final Subscription subscription, @Nullable final Throwable suppressed, @Nullable final Object dataSignal) {
            if (PublishOnConditionalSubscriber.WIP.getAndIncrement(this) != 0) {
                if (this.cancelled) {
                    if (this.sourceMode == 2) {
                        this.queue.clear();
                    }
                    else {
                        Operators.onDiscard(dataSignal, this.actual.currentContext());
                    }
                }
                return;
            }
            try {
                this.worker.schedule(this);
            }
            catch (final RejectedExecutionException ree) {
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else if (this.outputFused) {
                    this.clear();
                }
                else {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
                if (this.cancelled) {
                    Operators.onErrorDropped(ree, this.actual.currentContext());
                    return;
                }
                this.actual.onError(Operators.onRejectedExecution(ree, subscription, suppressed, dataSignal, this.actual.currentContext()));
            }
        }
        
        void runSync() {
            int missed = 1;
            final ConditionalSubscriber<? super T> a = this.actual;
            final Queue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                final long r = this.requested;
                while (e != r) {
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        this.doError(a, Operators.onOperatorError(this.s, ex, this.actual.currentContext()));
                        return;
                    }
                    if (this.cancelled) {
                        Operators.onDiscard(v, this.actual.currentContext());
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        return;
                    }
                    if (v == null) {
                        this.doComplete(a);
                        return;
                    }
                    if (!a.tryOnNext(v)) {
                        continue;
                    }
                    ++e;
                }
                if (this.cancelled) {
                    Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                    return;
                }
                if (q.isEmpty()) {
                    this.doComplete(a);
                    return;
                }
                final int w = this.wip;
                if (missed == w) {
                    this.produced = e;
                    missed = PublishOnConditionalSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        void runAsync() {
            int missed = 1;
            final ConditionalSubscriber<? super T> a = this.actual;
            final Queue<T> q = this.queue;
            long emitted = this.produced;
            long polled = this.consumed;
            while (true) {
                final long r = this.requested;
                while (emitted != r) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.s.cancel();
                        q.clear();
                        this.doError(a, Operators.onOperatorError(ex, this.actual.currentContext()));
                        return;
                    }
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a, v)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    if (a.tryOnNext(v)) {
                        ++emitted;
                    }
                    ++polled;
                    if (polled != this.limit) {
                        continue;
                    }
                    this.s.request(polled);
                    polled = 0L;
                }
                if (emitted == r && this.checkTerminated(this.done, q.isEmpty(), a, null)) {
                    return;
                }
                final int w = this.wip;
                if (missed == w) {
                    this.produced = emitted;
                    this.consumed = polled;
                    missed = PublishOnConditionalSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        void runBackfused() {
            int missed = 1;
            while (!this.cancelled) {
                final boolean d = this.done;
                this.actual.onNext(null);
                if (d) {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.doError(this.actual, e);
                    }
                    else {
                        this.doComplete(this.actual);
                    }
                    return;
                }
                missed = PublishOnConditionalSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            this.clear();
        }
        
        @Override
        public void run() {
            if (this.outputFused) {
                this.runBackfused();
            }
            else if (this.sourceMode == 1) {
                this.runSync();
            }
            else {
                this.runAsync();
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.worker;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        void doComplete(final Subscriber<?> a) {
            a.onComplete();
            this.worker.dispose();
        }
        
        void doError(final Subscriber<?> a, final Throwable e) {
            try {
                a.onError(e);
            }
            finally {
                this.worker.dispose();
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, @Nullable final T v) {
            if (this.cancelled) {
                Operators.onDiscard(v, this.actual.currentContext());
                if (this.sourceMode == 2) {
                    this.queue.clear();
                }
                else {
                    Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                }
                return true;
            }
            if (d) {
                if (this.delayError) {
                    if (empty) {
                        final Throwable e = this.error;
                        if (e != null) {
                            this.doError(a, e);
                        }
                        else {
                            this.doComplete(a);
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        Operators.onDiscard(v, this.actual.currentContext());
                        if (this.sourceMode == 2) {
                            this.queue.clear();
                        }
                        else {
                            Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                        }
                        this.doError(a, e);
                        return true;
                    }
                    if (empty) {
                        this.doComplete(a);
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public void clear() {
            if (PublishOnConditionalSubscriber.DISCARD_GUARD.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                final int dg = this.discardGuard;
                if (missed == dg) {
                    missed = PublishOnConditionalSubscriber.DISCARD_GUARD.addAndGet(this, -missed);
                    if (missed == 0) {
                        break;
                    }
                    continue;
                }
                else {
                    missed = dg;
                }
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.queue.poll();
            if (v != null && this.sourceMode != 1) {
                final long p = this.consumed + 1L;
                if (p == this.limit) {
                    this.consumed = 0L;
                    this.s.request(p);
                }
                else {
                    this.consumed = p;
                }
            }
            return v;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "wip");
            DISCARD_GUARD = AtomicIntegerFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "discardGuard");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "requested");
        }
    }
}
