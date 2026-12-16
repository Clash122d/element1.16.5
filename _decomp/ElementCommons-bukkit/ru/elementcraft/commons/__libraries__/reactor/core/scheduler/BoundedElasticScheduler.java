// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.time.Instant;
import java.util.Deque;
import java.util.concurrent.ScheduledExecutorService;
import java.time.ZoneId;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.ThreadFactory;
import java.time.Clock;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class BoundedElasticScheduler implements Scheduler, SchedulerState.DisposeAwaiter<BoundedServices>, Scannable
{
    static final Logger LOGGER;
    static final int DEFAULT_TTL_SECONDS = 60;
    static final AtomicLong COUNTER;
    final int maxThreads;
    final int maxTaskQueuedPerThread;
    final Clock clock;
    final ThreadFactory factory;
    final long ttlMillis;
    volatile SchedulerState<BoundedServices> state;
    static final AtomicReferenceFieldUpdater<BoundedElasticScheduler, SchedulerState> STATE;
    private static final SchedulerState<BoundedServices> INIT;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    BoundedElasticScheduler(final int maxThreads, final int maxTaskQueuedPerThread, final ThreadFactory threadFactory, final long ttlMillis, final Clock clock) {
        if (ttlMillis <= 0L) {
            throw new IllegalArgumentException("TTL must be strictly positive, was " + ttlMillis + "ms");
        }
        if (maxThreads <= 0) {
            throw new IllegalArgumentException("maxThreads must be strictly positive, was " + maxThreads);
        }
        if (maxTaskQueuedPerThread <= 0) {
            throw new IllegalArgumentException("maxTaskQueuedPerThread must be strictly positive, was " + maxTaskQueuedPerThread);
        }
        this.maxThreads = maxThreads;
        this.maxTaskQueuedPerThread = maxTaskQueuedPerThread;
        this.factory = threadFactory;
        this.clock = Objects.requireNonNull(clock, "A Clock must be provided");
        this.ttlMillis = ttlMillis;
        BoundedElasticScheduler.STATE.lazySet(this, BoundedElasticScheduler.INIT);
    }
    
    BoundedElasticScheduler(final int maxThreads, final int maxTaskQueuedPerThread, final ThreadFactory factory, final int ttlSeconds) {
        this(maxThreads, maxTaskQueuedPerThread, factory, ttlSeconds * 1000L, Clock.tickSeconds(BoundedServices.ZONE_UTC));
    }
    
    BoundedScheduledExecutorService createBoundedExecutorService() {
        return new BoundedScheduledExecutorService(this.maxTaskQueuedPerThread, this.factory);
    }
    
    @Override
    public boolean isDisposed() {
        final SchedulerState<BoundedServices> current = this.state;
        return current != BoundedElasticScheduler.INIT && current.currentResource == BoundedServices.SHUTDOWN;
    }
    
    @Override
    public void init() {
        final SchedulerState<BoundedServices> a = this.state;
        if (a != BoundedElasticScheduler.INIT) {
            if (a.currentResource == BoundedServices.SHUTDOWN) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
        }
        else {
            final SchedulerState<BoundedServices> b = SchedulerState.init(new BoundedServices(this));
            if (BoundedElasticScheduler.STATE.compareAndSet(this, BoundedElasticScheduler.INIT, b)) {
                try {
                    b.currentResource.evictor.scheduleAtFixedRate((BoundedServices)b.currentResource::eviction, this.ttlMillis, this.ttlMillis, TimeUnit.MILLISECONDS);
                    return;
                }
                catch (final RejectedExecutionException ree) {
                    throw new IllegalStateException("Scheduler disposed during initialization");
                }
            }
            b.currentResource.evictor.shutdownNow();
            if (this.isDisposed()) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
        }
    }
    
    @Override
    public void start() {
        final SchedulerState<BoundedServices> a = this.state;
        if (a.currentResource != BoundedServices.SHUTDOWN) {
            return;
        }
        final SchedulerState<BoundedServices> b = SchedulerState.init(new BoundedServices(this));
        if (BoundedElasticScheduler.STATE.compareAndSet(this, a, b)) {
            try {
                b.currentResource.evictor.scheduleAtFixedRate((BoundedServices)b.currentResource::eviction, this.ttlMillis, this.ttlMillis, TimeUnit.MILLISECONDS);
                return;
            }
            catch (final RejectedExecutionException ex) {}
        }
        b.currentResource.evictor.shutdownNow();
    }
    
    @Override
    public boolean await(final BoundedServices boundedServices, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        if (!boundedServices.evictor.awaitTermination(timeout, timeUnit)) {
            return false;
        }
        for (final BoundedState bs : boundedServices.busyStates.array) {
            if (!bs.executor.awaitTermination(timeout, timeUnit)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void dispose() {
        final SchedulerState<BoundedServices> previous = this.state;
        if (previous.currentResource == BoundedServices.SHUTDOWN) {
            if (previous.initialResource != null) {
                previous.initialResource.evictor.shutdownNow();
                for (final BoundedState bs : previous.initialResource.busyStates.array) {
                    bs.shutdown(true);
                }
            }
            return;
        }
        final BoundedState[] toAwait = previous.currentResource.dispose();
        final SchedulerState<BoundedServices> shutDown = SchedulerState.transition(previous.currentResource, BoundedServices.SHUTDOWN, this);
        BoundedElasticScheduler.STATE.compareAndSet(this, previous, shutDown);
        assert shutDown.initialResource != null;
        shutDown.initialResource.evictor.shutdownNow();
        for (final BoundedState bs2 : toAwait) {
            bs2.shutdown(true);
        }
    }
    
    @Override
    public Mono<Void> disposeGracefully() {
        return Mono.defer(() -> {
            final SchedulerState<BoundedServices> previous = this.state;
            if (previous.currentResource == BoundedServices.SHUTDOWN) {
                return previous.onDispose;
            }
            else {
                final BoundedState[] toAwait = previous.currentResource.dispose();
                final SchedulerState<BoundedServices> shutDown = SchedulerState.transition(previous.currentResource, BoundedServices.SHUTDOWN, this);
                BoundedElasticScheduler.STATE.compareAndSet(this, previous, shutDown);
                if (!BoundedElasticScheduler.$assertionsDisabled && shutDown.initialResource == null) {
                    throw new AssertionError();
                }
                else {
                    shutDown.initialResource.evictor.shutdown();
                    final BoundedState[] array;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final BoundedState bs = array[i];
                        bs.shutdown(false);
                    }
                    return shutDown.onDispose;
                }
            }
        });
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        final BoundedState picked = this.state.currentResource.pick();
        try {
            return Schedulers.directSchedule(picked.executor, task, picked, 0L, TimeUnit.MILLISECONDS);
        }
        catch (final RejectedExecutionException ex) {
            picked.dispose();
            throw ex;
        }
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        final BoundedState picked = this.state.currentResource.pick();
        try {
            return Schedulers.directSchedule(picked.executor, task, picked, delay, unit);
        }
        catch (final RejectedExecutionException ex) {
            picked.dispose();
            throw ex;
        }
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        final BoundedState picked = this.state.currentResource.pick();
        try {
            final Disposable scheduledTask = Schedulers.directSchedulePeriodically(picked.executor, task, initialDelay, period, unit);
            return Disposables.composite(scheduledTask, picked);
        }
        catch (final RejectedExecutionException ex) {
            picked.dispose();
            throw ex;
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder ts = new StringBuilder("boundedElastic").append('(');
        if (this.factory instanceof ReactorThreadFactory) {
            ts.append('\"').append(((ReactorThreadFactory)this.factory).get()).append("\",");
        }
        ts.append("maxThreads=").append(this.maxThreads).append(",maxTaskQueuedPerThread=").append((this.maxTaskQueuedPerThread == Integer.MAX_VALUE) ? "unbounded" : Integer.valueOf(this.maxTaskQueuedPerThread)).append(",ttl=");
        if (this.ttlMillis < 1000L) {
            ts.append(this.ttlMillis).append("ms)");
        }
        else {
            ts.append(this.ttlMillis / 1000L).append("s)");
        }
        return ts.toString();
    }
    
    int estimateSize() {
        return this.state.currentResource.get();
    }
    
    int estimateBusy() {
        return this.state.currentResource.busyStates.array.length;
    }
    
    int estimateIdle() {
        return this.state.currentResource.idleQueue.size();
    }
    
    int estimateRemainingTaskCapacity() {
        final BoundedState[] busyArray = this.state.currentResource.busyStates.array;
        int totalTaskCapacity = this.maxTaskQueuedPerThread * this.maxThreads;
        for (final BoundedState state : busyArray) {
            final int stateQueueSize = state.estimateQueueSize();
            if (stateQueueSize < 0) {
                return -1;
            }
            totalTaskCapacity -= stateQueueSize;
        }
        return totalTaskCapacity;
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.BUFFERED) {
            return this.estimateSize();
        }
        if (key == Attr.CAPACITY) {
            return this.maxThreads;
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        return null;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        final BoundedServices services = this.state.currentResource;
        return (Stream<? extends Scannable>)Stream.concat((Stream<?>)Stream.of((T[])services.busyStates.array), services.idleQueue.stream()).filter(obj -> obj != null && obj != BoundedServices.CREATING);
    }
    
    @Override
    public Worker createWorker() {
        final BoundedState picked = this.state.currentResource.pick();
        final ExecutorServiceWorker worker = new ExecutorServiceWorker(picked.executor);
        worker.disposables.add(picked);
        return worker;
    }
    
    static {
        LOGGER = Loggers.getLogger(BoundedElasticScheduler.class);
        COUNTER = new AtomicLong();
        STATE = AtomicReferenceFieldUpdater.newUpdater(BoundedElasticScheduler.class, SchedulerState.class, "state");
        INIT = SchedulerState.init(BoundedServices.SHUTDOWN);
    }
    
    static final class BoundedServices extends AtomicInteger
    {
        static final ZoneId ZONE_UTC;
        static final BusyStates ALL_IDLE;
        static final BusyStates ALL_SHUTDOWN;
        static final ScheduledExecutorService EVICTOR_SHUTDOWN;
        static final BoundedServices SHUTDOWN;
        static final BoundedServices SHUTTING_DOWN;
        static final BoundedState CREATING;
        static final AtomicLong EVICTOR_COUNTER;
        static final ThreadFactory EVICTOR_FACTORY;
        final BoundedElasticScheduler parent;
        final Clock clock;
        final ScheduledExecutorService evictor;
        final Deque<BoundedState> idleQueue;
        volatile BusyStates busyStates;
        static final AtomicReferenceFieldUpdater<BoundedServices, BusyStates> BUSY_STATES;
        
        private BoundedServices() {
            this.parent = null;
            this.clock = Clock.fixed(Instant.EPOCH, BoundedServices.ZONE_UTC);
            this.idleQueue = new ConcurrentLinkedDeque<BoundedState>();
            this.busyStates = BoundedServices.ALL_SHUTDOWN;
            this.evictor = BoundedServices.EVICTOR_SHUTDOWN;
        }
        
        BoundedServices(final BoundedElasticScheduler parent) {
            this.parent = parent;
            this.clock = parent.clock;
            this.idleQueue = new ConcurrentLinkedDeque<BoundedState>();
            this.busyStates = BoundedServices.ALL_IDLE;
            this.evictor = Executors.newSingleThreadScheduledExecutor(BoundedServices.EVICTOR_FACTORY);
        }
        
        void eviction() {
            final long evictionTimestamp = this.parent.clock.millis();
            final List<BoundedState> idleCandidates = new ArrayList<BoundedState>(this.idleQueue);
            for (final BoundedState candidate : idleCandidates) {
                if (candidate.tryEvict(evictionTimestamp, this.parent.ttlMillis)) {
                    this.idleQueue.remove(candidate);
                    this.decrementAndGet();
                }
            }
        }
        
        boolean setBusy(final BoundedState bs) {
            while (true) {
                final BusyStates previous = this.busyStates;
                if (previous.shutdown) {
                    return false;
                }
                final int len = previous.array.length;
                final BoundedState[] replacement = new BoundedState[len + 1];
                System.arraycopy(previous.array, 0, replacement, 0, len);
                replacement[len] = bs;
                if (BoundedServices.BUSY_STATES.compareAndSet(this, previous, new BusyStates(replacement, false))) {
                    return true;
                }
            }
        }
        
        void setIdle(BoundedState boundedState) {
            while (true) {
                final BusyStates current = this.busyStates;
                final BoundedState[] arr = this.busyStates.array;
                final int len = arr.length;
                if (len == 0 || current.shutdown) {
                    return;
                }
                BusyStates replacement = null;
                if (len == 1) {
                    if (arr[0] == boundedState) {
                        replacement = BoundedServices.ALL_IDLE;
                    }
                }
                else {
                    for (int i = 0; i < len; ++i) {
                        final BoundedState state = arr[i];
                        if (state == boundedState) {
                            replacement = new BusyStates(new BoundedState[len - 1], false);
                            System.arraycopy(arr, 0, replacement.array, 0, i);
                            System.arraycopy(arr, i + 1, replacement.array, i, len - i - 1);
                            break;
                        }
                    }
                }
                if (replacement == null) {
                    return;
                }
                if (BoundedServices.BUSY_STATES.compareAndSet(this, current, replacement)) {
                    this.idleQueue.add(boundedState);
                    if (this.busyStates.shutdown) {
                        boundedState.shutdown(true);
                        while ((boundedState = this.idleQueue.pollLast()) != null) {
                            boundedState.shutdown(true);
                        }
                    }
                }
            }
        }
        
        BoundedState pick() {
            while (this.busyStates != BoundedServices.ALL_SHUTDOWN) {
                final int a = this.get();
                if (!this.idleQueue.isEmpty()) {
                    final BoundedState bs = this.idleQueue.pollLast();
                    if (bs == null || !bs.markPicked()) {
                        continue;
                    }
                    final boolean accepted = this.setBusy(bs);
                    if (!accepted) {
                        bs.shutdown(true);
                        return BoundedServices.CREATING;
                    }
                    return bs;
                }
                else if (a < this.parent.maxThreads) {
                    if (!this.compareAndSet(a, a + 1)) {
                        continue;
                    }
                    final ScheduledExecutorService s = Schedulers.decorateExecutorService(this.parent, this.parent.createBoundedExecutorService());
                    final BoundedState newState = new BoundedState(this, s);
                    if (!newState.markPicked()) {
                        continue;
                    }
                    final boolean accepted2 = this.setBusy(newState);
                    if (!accepted2) {
                        newState.shutdown(true);
                        return BoundedServices.CREATING;
                    }
                    return newState;
                }
                else {
                    final BoundedState s2 = this.choseOneBusy();
                    if (s2 != null && s2.markPicked()) {
                        return s2;
                    }
                    continue;
                }
            }
            return BoundedServices.CREATING;
        }
        
        @Nullable
        private BoundedState choseOneBusy() {
            final BoundedState[] arr = this.busyStates.array;
            final int len = arr.length;
            if (len == 0) {
                return null;
            }
            if (len == 1) {
                return arr[0];
            }
            BoundedState choice = arr[0];
            int leastBusy = Integer.MAX_VALUE;
            for (int i = 0; i < arr.length; ++i) {
                final BoundedState state = arr[i];
                final int busy = state.markCount;
                if (busy < leastBusy) {
                    leastBusy = busy;
                    choice = state;
                }
            }
            return choice;
        }
        
        public BoundedState[] dispose() {
            BusyStates current;
            do {
                current = this.busyStates;
                if (current.shutdown) {
                    return current.array;
                }
            } while (!BoundedServices.BUSY_STATES.compareAndSet(this, current, new BusyStates(current.array, true)));
            final BoundedState[] arr = current.array;
            final ArrayList<BoundedState> toAwait = new ArrayList<BoundedState>(this.idleQueue.size() + arr.length);
            BoundedState bs;
            while ((bs = this.idleQueue.pollLast()) != null) {
                toAwait.add(bs);
            }
            Collections.addAll(toAwait, arr);
            return toAwait.toArray(new BoundedState[0]);
        }
        
        static {
            ZONE_UTC = ZoneId.of("UTC");
            ALL_IDLE = new BusyStates(new BoundedState[0], false);
            ALL_SHUTDOWN = new BusyStates(new BoundedState[0], true);
            (EVICTOR_SHUTDOWN = Executors.newSingleThreadScheduledExecutor()).shutdownNow();
            SHUTDOWN = new BoundedServices();
            SHUTTING_DOWN = new BoundedServices();
            BoundedServices.SHUTDOWN.dispose();
            BoundedServices.SHUTTING_DOWN.dispose();
            final ScheduledExecutorService s = Executors.newSingleThreadScheduledExecutor();
            s.shutdownNow();
            CREATING = new BoundedState(BoundedServices.SHUTDOWN, s) {
                @Override
                public String toString() {
                    return "CREATING BoundedState";
                }
            };
            BoundedServices.CREATING.markCount = -1;
            BoundedServices.CREATING.idleSinceTimestamp = -1L;
            EVICTOR_COUNTER = new AtomicLong();
            EVICTOR_FACTORY = (r -> {
                new Thread(r, "boundedElastic-evictor-" + BoundedServices.EVICTOR_COUNTER.incrementAndGet());
                final Thread thread;
                final Thread t = thread;
                t.setDaemon(true);
                return t;
            });
            BUSY_STATES = AtomicReferenceFieldUpdater.newUpdater(BoundedServices.class, BusyStates.class, "busyStates");
        }
        
        static final class BusyStates
        {
            final BoundedState[] array;
            final boolean shutdown;
            
            public BusyStates(final BoundedState[] array, final boolean shutdown) {
                this.array = array;
                this.shutdown = shutdown;
            }
        }
    }
    
    static class BoundedState implements Disposable, Scannable
    {
        static final int EVICTED = -1;
        final BoundedServices parent;
        final ScheduledExecutorService executor;
        long idleSinceTimestamp;
        volatile int markCount;
        static final AtomicIntegerFieldUpdater<BoundedState> MARK_COUNT;
        
        BoundedState(final BoundedServices parent, final ScheduledExecutorService executor) {
            this.idleSinceTimestamp = -1L;
            this.parent = parent;
            this.executor = executor;
        }
        
        int estimateQueueSize() {
            if (this.executor instanceof ScheduledThreadPoolExecutor) {
                return ((ScheduledThreadPoolExecutor)this.executor).getQueue().size();
            }
            return -1;
        }
        
        boolean markPicked() {
            while (true) {
                final int i = BoundedState.MARK_COUNT.get(this);
                if (i == -1) {
                    return false;
                }
                if (BoundedState.MARK_COUNT.compareAndSet(this, i, i + 1)) {
                    return true;
                }
            }
        }
        
        boolean tryEvict(final long evictionTimestamp, final long ttlMillis) {
            final long idleSince = this.idleSinceTimestamp;
            if (idleSince < 0L) {
                return false;
            }
            final long elapsed = evictionTimestamp - idleSince;
            if (elapsed >= ttlMillis && BoundedState.MARK_COUNT.compareAndSet(this, 0, -1)) {
                this.executor.shutdownNow();
                return true;
            }
            return false;
        }
        
        void release() {
            final int picked = BoundedState.MARK_COUNT.decrementAndGet(this);
            if (picked < 0) {
                return;
            }
            if (picked == 0) {
                this.idleSinceTimestamp = this.parent.clock.millis();
                this.parent.setIdle(this);
            }
            else {
                this.idleSinceTimestamp = -1L;
            }
        }
        
        void shutdown(final boolean now) {
            this.idleSinceTimestamp = -1L;
            BoundedState.MARK_COUNT.set(this, -1);
            if (now) {
                this.executor.shutdownNow();
            }
            else {
                this.executor.shutdown();
            }
        }
        
        @Override
        public void dispose() {
            this.release();
        }
        
        @Override
        public boolean isDisposed() {
            return BoundedState.MARK_COUNT.get(this) <= 0;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            return Schedulers.scanExecutor(this.executor, key);
        }
        
        @Override
        public String toString() {
            return "BoundedState@" + System.identityHashCode(this) + "{ backing=" + BoundedState.MARK_COUNT.get(this) + ", idleSince=" + this.idleSinceTimestamp + ", executor=" + this.executor + '}';
        }
        
        static {
            MARK_COUNT = AtomicIntegerFieldUpdater.newUpdater(BoundedState.class, "markCount");
        }
    }
    
    static final class BoundedScheduledExecutorService extends ScheduledThreadPoolExecutor implements Scannable
    {
        final int queueCapacity;
        
        BoundedScheduledExecutorService(final int queueCapacity, final ThreadFactory factory) {
            super(1, factory);
            this.setMaximumPoolSize(1);
            this.setRemoveOnCancelPolicy(true);
            if (queueCapacity < 1) {
                throw new IllegalArgumentException("was expecting a non-zero positive queue capacity");
            }
            this.queueCapacity = queueCapacity;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (Attr.TERMINATED == key) {
                return this.isTerminated();
            }
            if (Attr.BUFFERED == key) {
                return this.getQueue().size();
            }
            if (Attr.CAPACITY == key) {
                return this.queueCapacity;
            }
            return null;
        }
        
        @Override
        public String toString() {
            final int queued = this.getQueue().size();
            final long completed = this.getCompletedTaskCount();
            final String state = (this.getActiveCount() > 0) ? "ACTIVE" : "IDLE";
            if (this.queueCapacity == Integer.MAX_VALUE) {
                return "BoundedScheduledExecutorService{" + state + ", queued=" + queued + "/unbounded, completed=" + completed + '}';
            }
            return "BoundedScheduledExecutorService{" + state + ", queued=" + queued + "/" + this.queueCapacity + ", completed=" + completed + '}';
        }
        
        void ensureQueueCapacity(final int taskCount) {
            if (this.queueCapacity == Integer.MAX_VALUE) {
                return;
            }
            final int queueSize = super.getQueue().size();
            if (queueSize + taskCount > this.queueCapacity) {
                throw Exceptions.failWithRejected("Task capacity of bounded elastic scheduler reached while scheduling " + taskCount + " tasks (" + (queueSize + taskCount) + "/" + this.queueCapacity + ")");
            }
        }
        
        @Override
        public synchronized ScheduledFuture<?> schedule(final Runnable command, final long delay, final TimeUnit unit) {
            this.ensureQueueCapacity(1);
            return super.schedule(command, delay, unit);
        }
        
        @Override
        public synchronized <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long delay, final TimeUnit unit) {
            this.ensureQueueCapacity(1);
            return super.schedule(callable, delay, unit);
        }
        
        @Override
        public synchronized ScheduledFuture<?> scheduleAtFixedRate(final Runnable command, final long initialDelay, final long period, final TimeUnit unit) {
            this.ensureQueueCapacity(1);
            return super.scheduleAtFixedRate(command, initialDelay, period, unit);
        }
        
        @Override
        public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable command, final long initialDelay, final long delay, final TimeUnit unit) {
            this.ensureQueueCapacity(1);
            return super.scheduleWithFixedDelay(command, initialDelay, delay, unit);
        }
        
        @Override
        public void shutdown() {
            super.shutdown();
        }
        
        @Override
        public List<Runnable> shutdownNow() {
            return super.shutdownNow();
        }
        
        @Override
        public boolean isShutdown() {
            return super.isShutdown();
        }
        
        @Override
        public boolean isTerminated() {
            return super.isTerminated();
        }
        
        @Override
        public boolean awaitTermination(final long timeout, final TimeUnit unit) throws InterruptedException {
            return super.awaitTermination(timeout, unit);
        }
        
        @Override
        public synchronized <T> Future<T> submit(final Callable<T> task) {
            this.ensureQueueCapacity(1);
            return super.submit(task);
        }
        
        @Override
        public synchronized <T> Future<T> submit(final Runnable task, final T result) {
            this.ensureQueueCapacity(1);
            return super.submit(task, result);
        }
        
        @Override
        public synchronized Future<?> submit(final Runnable task) {
            this.ensureQueueCapacity(1);
            return super.submit(task);
        }
        
        @Override
        public synchronized <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks) throws InterruptedException {
            this.ensureQueueCapacity(tasks.size());
            return super.invokeAll(tasks);
        }
        
        @Override
        public synchronized <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException {
            this.ensureQueueCapacity(tasks.size());
            return super.invokeAll(tasks, timeout, unit);
        }
        
        @Override
        public synchronized <T> T invokeAny(final Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
            this.ensureQueueCapacity(tasks.size());
            return super.invokeAny(tasks);
        }
        
        @Override
        public synchronized <T> T invokeAny(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
            this.ensureQueueCapacity(tasks.size());
            return super.invokeAny(tasks, timeout, unit);
        }
        
        @Override
        public synchronized void execute(final Runnable command) {
            this.ensureQueueCapacity(1);
            super.submit(command);
        }
    }
}
