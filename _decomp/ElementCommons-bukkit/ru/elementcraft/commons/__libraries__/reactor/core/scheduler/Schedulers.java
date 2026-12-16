// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.Optional;
import java.util.concurrent.ThreadPoolExecutor;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import java.util.Iterator;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiConsumer;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.BiFunction;
import java.util.Map;
import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicReference;

public abstract class Schedulers
{
    public static final int DEFAULT_POOL_SIZE;
    public static final int DEFAULT_BOUNDED_ELASTIC_SIZE;
    public static final int DEFAULT_BOUNDED_ELASTIC_QUEUESIZE;
    public static final boolean DEFAULT_BOUNDED_ELASTIC_ON_VIRTUAL_THREADS;
    static final String BOUNDED_ELASTIC = "boundedElastic";
    static final String LOOM_BOUNDED_ELASTIC = "loomBoundedElastic";
    static final String PARALLEL = "parallel";
    static final String SINGLE = "single";
    static final String IMMEDIATE = "immediate";
    static final String FROM_EXECUTOR = "fromExecutor";
    static final String FROM_EXECUTOR_SERVICE = "fromExecutorService";
    static AtomicReference<CachedScheduler> CACHED_BOUNDED_ELASTIC;
    static AtomicReference<CachedScheduler> CACHED_PARALLEL;
    static AtomicReference<CachedScheduler> CACHED_SINGLE;
    static final Supplier<Scheduler> BOUNDED_ELASTIC_SUPPLIER;
    static final Supplier<Scheduler> PARALLEL_SUPPLIER;
    static final Supplier<Scheduler> SINGLE_SUPPLIER;
    static final Factory DEFAULT;
    static final Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> DECORATORS;
    static volatile Factory factory;
    private static final LinkedHashMap<String, BiConsumer<Thread, Throwable>> onHandleErrorHooks;
    @Nullable
    static BiConsumer<Thread, ? super Throwable> onHandleErrorHook;
    private static final LinkedHashMap<String, Function<Runnable, Runnable>> onScheduleHooks;
    @Nullable
    private static Function<Runnable, Runnable> onScheduleHook;
    static final Logger LOGGER;
    
    public static Scheduler fromExecutor(final Executor executor) {
        return fromExecutor(executor, false);
    }
    
    public static Scheduler fromExecutor(final Executor executor, final boolean trampoline) {
        if (!trampoline && executor instanceof ExecutorService) {
            return fromExecutorService((ExecutorService)executor);
        }
        final ExecutorScheduler scheduler = new ExecutorScheduler(executor, trampoline);
        scheduler.init();
        return scheduler;
    }
    
    public static Scheduler fromExecutorService(final ExecutorService executorService) {
        final String executorServiceHashcode = Integer.toHexString(System.identityHashCode(executorService));
        return fromExecutorService(executorService, "anonymousExecutor@" + executorServiceHashcode);
    }
    
    public static Scheduler fromExecutorService(final ExecutorService executorService, final String executorName) {
        final DelegateServiceScheduler scheduler = new DelegateServiceScheduler(executorName, executorService);
        scheduler.init();
        return scheduler;
    }
    
    public static Scheduler boundedElastic() {
        return cache(Schedulers.CACHED_BOUNDED_ELASTIC, "boundedElastic", Schedulers.BOUNDED_ELASTIC_SUPPLIER);
    }
    
    public static Scheduler parallel() {
        return cache(Schedulers.CACHED_PARALLEL, "parallel", Schedulers.PARALLEL_SUPPLIER);
    }
    
    public static Scheduler immediate() {
        return ImmediateScheduler.instance();
    }
    
    public static Scheduler newBoundedElastic(final int threadCap, final int queuedTaskCap, final String name) {
        return newBoundedElastic(threadCap, queuedTaskCap, name, 60, false);
    }
    
    public static Scheduler newBoundedElastic(final int threadCap, final int queuedTaskCap, final String name, final int ttlSeconds) {
        return newBoundedElastic(threadCap, queuedTaskCap, name, ttlSeconds, false);
    }
    
    public static Scheduler newBoundedElastic(final int threadCap, final int queuedTaskCap, final String name, final int ttlSeconds, final boolean daemon) {
        return newBoundedElastic(threadCap, queuedTaskCap, new ReactorThreadFactory(name, BoundedElasticScheduler.COUNTER, daemon, false, Schedulers::defaultUncaughtException), ttlSeconds);
    }
    
    public static Scheduler newBoundedElastic(final int threadCap, final int queuedTaskCap, final ThreadFactory threadFactory, final int ttlSeconds) {
        final Scheduler fromFactory = Schedulers.factory.newBoundedElastic(threadCap, queuedTaskCap, threadFactory, ttlSeconds);
        fromFactory.init();
        return fromFactory;
    }
    
    public static Scheduler newParallel(final String name) {
        return newParallel(name, Schedulers.DEFAULT_POOL_SIZE);
    }
    
    public static Scheduler newParallel(final String name, final int parallelism) {
        return newParallel(name, parallelism, false);
    }
    
    public static Scheduler newParallel(final String name, final int parallelism, final boolean daemon) {
        return newParallel(parallelism, new ReactorThreadFactory(name, ParallelScheduler.COUNTER, daemon, true, Schedulers::defaultUncaughtException));
    }
    
    public static Scheduler newParallel(final int parallelism, final ThreadFactory threadFactory) {
        final Scheduler fromFactory = Schedulers.factory.newParallel(parallelism, threadFactory);
        fromFactory.init();
        return fromFactory;
    }
    
    public static Scheduler newSingle(final String name) {
        return newSingle(name, false);
    }
    
    public static Scheduler newSingle(final String name, final boolean daemon) {
        return newSingle(new ReactorThreadFactory(name, SingleScheduler.COUNTER, daemon, true, Schedulers::defaultUncaughtException));
    }
    
    public static Scheduler newSingle(final ThreadFactory threadFactory) {
        final Scheduler fromFactory = Schedulers.factory.newSingle(threadFactory);
        fromFactory.init();
        return fromFactory;
    }
    
    public static void onHandleError(final BiConsumer<Thread, ? super Throwable> subHook) {
        Objects.requireNonNull(subHook, "onHandleError");
        if (Schedulers.LOGGER.isDebugEnabled()) {
            Schedulers.LOGGER.debug("Hooking onHandleError anonymous part");
        }
        synchronized (Schedulers.LOGGER) {
            Schedulers.onHandleErrorHooks.put(Schedulers.class.getName() + ".ON_HANDLE_ERROR_ANONYMOUS_PART", (BiConsumer<Thread, Throwable>)subHook);
            Schedulers.onHandleErrorHook = createOrAppendHandleError(Schedulers.onHandleErrorHooks.values());
        }
    }
    
    public static void onHandleError(final String key, final BiConsumer<Thread, ? super Throwable> subHook) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(subHook, "onHandleError");
        if (Schedulers.LOGGER.isDebugEnabled()) {
            Schedulers.LOGGER.debug("Hooking onHandleError part with key {}", key);
        }
        synchronized (Schedulers.LOGGER) {
            Schedulers.onHandleErrorHooks.put(key, (BiConsumer<Thread, Throwable>)subHook);
            Schedulers.onHandleErrorHook = createOrAppendHandleError(Schedulers.onHandleErrorHooks.values());
        }
    }
    
    @Nullable
    private static BiConsumer<Thread, ? super Throwable> createOrAppendHandleError(final Collection<BiConsumer<Thread, Throwable>> subHooks) {
        BiConsumer<Thread, Throwable> composite = null;
        for (final BiConsumer<Thread, Throwable> value : subHooks) {
            if (composite != null) {
                composite = composite.andThen(value);
            }
            else {
                composite = value;
            }
        }
        return composite;
    }
    
    public static boolean isInNonBlockingThread() {
        return Thread.currentThread() instanceof NonBlocking;
    }
    
    public static boolean isNonBlockingThread(final Thread t) {
        return t instanceof NonBlocking;
    }
    
    @Deprecated
    public static void enableMetrics() {
        if (Metrics.isInstrumentationAvailable()) {
            addExecutorServiceDecorator("ru.elementcraft.commons.__libraries__.reactor.metrics.decorator", new SchedulerMetricDecorator());
        }
    }
    
    @Deprecated
    public static void disableMetrics() {
        removeExecutorServiceDecorator("ru.elementcraft.commons.__libraries__.reactor.metrics.decorator");
    }
    
    public static void resetFactory() {
        setFactory(Schedulers.DEFAULT);
    }
    
    public static Snapshot setFactoryWithSnapshot(final Factory newFactory) {
        final Snapshot snapshot = new Snapshot((CachedScheduler)Schedulers.CACHED_BOUNDED_ELASTIC.getAndSet(null), (CachedScheduler)Schedulers.CACHED_PARALLEL.getAndSet(null), (CachedScheduler)Schedulers.CACHED_SINGLE.getAndSet(null), Schedulers.factory);
        setFactory(newFactory);
        return snapshot;
    }
    
    public static void resetFrom(@Nullable final Snapshot snapshot) {
        if (snapshot == null) {
            resetFactory();
            return;
        }
        final CachedScheduler oldBoundedElastic = Schedulers.CACHED_BOUNDED_ELASTIC.getAndSet(snapshot.oldBoundedElasticScheduler);
        final CachedScheduler oldParallel = Schedulers.CACHED_PARALLEL.getAndSet(snapshot.oldParallelScheduler);
        final CachedScheduler oldSingle = Schedulers.CACHED_SINGLE.getAndSet(snapshot.oldSingleScheduler);
        Schedulers.factory = snapshot.oldFactory;
        if (oldBoundedElastic != null) {
            oldBoundedElastic._dispose();
        }
        if (oldParallel != null) {
            oldParallel._dispose();
        }
        if (oldSingle != null) {
            oldSingle._dispose();
        }
    }
    
    public static void resetOnHandleError() {
        if (Schedulers.LOGGER.isDebugEnabled()) {
            Schedulers.LOGGER.debug("Reset to factory defaults: onHandleError");
        }
        synchronized (Schedulers.LOGGER) {
            Schedulers.onHandleErrorHooks.clear();
            Schedulers.onHandleErrorHook = null;
        }
    }
    
    public static void resetOnHandleError(final String key) {
        if (Schedulers.LOGGER.isDebugEnabled()) {
            Schedulers.LOGGER.debug("Remove onHandleError sub-hook {}", key);
        }
        synchronized (Schedulers.LOGGER) {
            if (Schedulers.onHandleErrorHooks.remove(key) != null) {
                Schedulers.onHandleErrorHook = createOrAppendHandleError(Schedulers.onHandleErrorHooks.values());
            }
        }
    }
    
    public static void setFactory(final Factory factoryInstance) {
        Objects.requireNonNull(factoryInstance, "factoryInstance");
        shutdownNow();
        Schedulers.factory = factoryInstance;
    }
    
    public static boolean addExecutorServiceDecorator(final String key, final BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> decorator) {
        synchronized (Schedulers.DECORATORS) {
            return Schedulers.DECORATORS.putIfAbsent(key, decorator) == null;
        }
    }
    
    public static void setExecutorServiceDecorator(final String key, final BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> decorator) {
        synchronized (Schedulers.DECORATORS) {
            Schedulers.DECORATORS.put(key, decorator);
        }
    }
    
    public static BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> removeExecutorServiceDecorator(final String key) {
        final BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> removed;
        synchronized (Schedulers.DECORATORS) {
            removed = Schedulers.DECORATORS.remove(key);
        }
        if (removed instanceof Disposable) {
            ((Disposable)removed).dispose();
        }
        return removed;
    }
    
    public static ScheduledExecutorService decorateExecutorService(final Scheduler owner, ScheduledExecutorService original) {
        synchronized (Schedulers.DECORATORS) {
            for (final BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> decorator : Schedulers.DECORATORS.values()) {
                original = decorator.apply(owner, original);
            }
        }
        return original;
    }
    
    public static void onScheduleHook(final String key, final Function<Runnable, Runnable> decorator) {
        synchronized (Schedulers.onScheduleHooks) {
            Schedulers.onScheduleHooks.put(key, decorator);
            Function<Runnable, Runnable> newHook = null;
            for (final Function<Runnable, Runnable> function : Schedulers.onScheduleHooks.values()) {
                if (newHook == null) {
                    newHook = function;
                }
                else {
                    newHook = newHook.andThen((Function<? super Runnable, ? extends Runnable>)function);
                }
            }
            Schedulers.onScheduleHook = newHook;
        }
    }
    
    public static void resetOnScheduleHook(final String key) {
        synchronized (Schedulers.onScheduleHooks) {
            Schedulers.onScheduleHooks.remove(key);
            if (Schedulers.onScheduleHooks.isEmpty()) {
                Schedulers.onScheduleHook = Function.identity();
            }
            else {
                Function<Runnable, Runnable> newHook = null;
                for (final Function<Runnable, Runnable> function : Schedulers.onScheduleHooks.values()) {
                    if (newHook == null) {
                        newHook = function;
                    }
                    else {
                        newHook = newHook.andThen((Function<? super Runnable, ? extends Runnable>)function);
                    }
                }
                Schedulers.onScheduleHook = newHook;
            }
        }
    }
    
    public static void resetOnScheduleHooks() {
        synchronized (Schedulers.onScheduleHooks) {
            Schedulers.onScheduleHooks.clear();
            Schedulers.onScheduleHook = null;
        }
    }
    
    public static Runnable onSchedule(final Runnable runnable) {
        final Function<Runnable, Runnable> hook = Schedulers.onScheduleHook;
        if (hook != null) {
            return hook.apply(runnable);
        }
        return runnable;
    }
    
    public static void shutdownNow() {
        final CachedScheduler oldBoundedElastic = Schedulers.CACHED_BOUNDED_ELASTIC.getAndSet(null);
        final CachedScheduler oldParallel = Schedulers.CACHED_PARALLEL.getAndSet(null);
        final CachedScheduler oldSingle = Schedulers.CACHED_SINGLE.getAndSet(null);
        if (oldBoundedElastic != null) {
            oldBoundedElastic._dispose();
        }
        if (oldParallel != null) {
            oldParallel._dispose();
        }
        if (oldSingle != null) {
            oldSingle._dispose();
        }
    }
    
    public static Scheduler single() {
        return cache(Schedulers.CACHED_SINGLE, "single", Schedulers.SINGLE_SUPPLIER);
    }
    
    public static Scheduler single(final Scheduler original) {
        return new SingleWorkerScheduler(original);
    }
    
    static CachedScheduler cache(final AtomicReference<CachedScheduler> reference, final String key, final Supplier<Scheduler> supplier) {
        CachedScheduler s = reference.get();
        if (s != null) {
            return s;
        }
        s = new CachedScheduler(key, supplier.get());
        if (reference.compareAndSet(null, s)) {
            return s;
        }
        s._dispose();
        return reference.get();
    }
    
    static final void defaultUncaughtException(final Thread t, final Throwable e) {
        Schedulers.LOGGER.error("Scheduler worker in group " + t.getThreadGroup().getName() + " failed with an uncaught exception", e);
    }
    
    static void handleError(final Throwable ex) {
        final Thread thread = Thread.currentThread();
        final Throwable t = Exceptions.unwrap(ex);
        final Thread.UncaughtExceptionHandler x = thread.getUncaughtExceptionHandler();
        if (x != null) {
            x.uncaughtException(thread, t);
        }
        else {
            Schedulers.LOGGER.error("Scheduler worker failed with an uncaught exception", t);
        }
        final BiConsumer<Thread, ? super Throwable> hook = Schedulers.onHandleErrorHook;
        if (hook != null) {
            hook.accept(thread, t);
        }
    }
    
    static Disposable directSchedule(final ScheduledExecutorService exec, Runnable task, @Nullable final Disposable parent, final long delay, final TimeUnit unit) {
        task = onSchedule(task);
        final SchedulerTask sr = new SchedulerTask(task, parent);
        Future<?> f;
        if (delay <= 0L) {
            f = exec.submit((Callable<?>)sr);
        }
        else {
            f = exec.schedule((Callable<Object>)sr, delay, unit);
        }
        sr.setFuture(f);
        return sr;
    }
    
    static Disposable directSchedulePeriodically(final ScheduledExecutorService exec, Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        task = onSchedule(task);
        if (period <= 0L) {
            final InstantPeriodicWorkerTask isr = new InstantPeriodicWorkerTask(task, exec);
            Future<?> f;
            if (initialDelay <= 0L) {
                f = exec.submit((Callable<?>)isr);
            }
            else {
                f = exec.schedule((Callable<Object>)isr, initialDelay, unit);
            }
            isr.setFirst(f);
            return isr;
        }
        final PeriodicSchedulerTask sr = new PeriodicSchedulerTask(task);
        Future<?> f = exec.scheduleAtFixedRate(sr, initialDelay, period, unit);
        sr.setFuture(f);
        return sr;
    }
    
    static Disposable workerSchedule(final ScheduledExecutorService exec, final Disposable.Composite tasks, Runnable task, final long delay, final TimeUnit unit) {
        task = onSchedule(task);
        final WorkerTask sr = new WorkerTask(task, tasks);
        if (!tasks.add(sr)) {
            throw Exceptions.failWithRejected();
        }
        try {
            Future<?> f;
            if (delay <= 0L) {
                f = exec.submit((Callable<?>)sr);
            }
            else {
                f = exec.schedule((Callable<Object>)sr, delay, unit);
            }
            sr.setFuture(f);
        }
        catch (final RejectedExecutionException ex) {
            sr.dispose();
            throw ex;
        }
        return sr;
    }
    
    static Disposable workerSchedulePeriodically(final ScheduledExecutorService exec, final Disposable.Composite tasks, Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        task = onSchedule(task);
        if (period <= 0L) {
            final InstantPeriodicWorkerTask isr = new InstantPeriodicWorkerTask(task, exec, tasks);
            if (!tasks.add(isr)) {
                throw Exceptions.failWithRejected();
            }
            try {
                Future<?> f;
                if (initialDelay <= 0L) {
                    f = exec.submit((Callable<?>)isr);
                }
                else {
                    f = exec.schedule((Callable<Object>)isr, initialDelay, unit);
                }
                isr.setFirst(f);
            }
            catch (final RejectedExecutionException ex) {
                isr.dispose();
                throw ex;
            }
            catch (final IllegalArgumentException | NullPointerException ex2) {
                isr.dispose();
                throw new RejectedExecutionException(ex2);
            }
            return isr;
        }
        else {
            final PeriodicWorkerTask sr = new PeriodicWorkerTask(task, tasks);
            if (!tasks.add(sr)) {
                throw Exceptions.failWithRejected();
            }
            try {
                final Future<?> f = exec.scheduleAtFixedRate(sr, initialDelay, period, unit);
                sr.setFuture(f);
            }
            catch (final RejectedExecutionException ex) {
                sr.dispose();
                throw ex;
            }
            catch (final IllegalArgumentException | NullPointerException ex2) {
                sr.dispose();
                throw new RejectedExecutionException(ex2);
            }
            return sr;
        }
    }
    
    @Nullable
    static final Object scanExecutor(Executor executor, final Scannable.Attr key) {
        if (executor instanceof DelegateServiceScheduler.UnsupportedScheduledExecutorService) {
            executor = ((DelegateServiceScheduler.UnsupportedScheduledExecutorService)executor).get();
        }
        if (executor instanceof Scannable) {
            return ((Scannable)executor).scanUnsafe(key);
        }
        if (executor instanceof ExecutorService) {
            final ExecutorService service = (ExecutorService)executor;
            if (key == Scannable.Attr.TERMINATED) {
                return service.isTerminated();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return service.isShutdown();
            }
        }
        if (executor instanceof ThreadPoolExecutor) {
            final ThreadPoolExecutor poolExecutor = (ThreadPoolExecutor)executor;
            if (key == Scannable.Attr.CAPACITY) {
                return poolExecutor.getMaximumPoolSize();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (poolExecutor.getTaskCount() - poolExecutor.getCompletedTaskCount()).intValue();
            }
            if (key == Scannable.Attr.LARGE_BUFFERED) {
                return poolExecutor.getTaskCount() - poolExecutor.getCompletedTaskCount();
            }
        }
        return null;
    }
    
    static {
        DEFAULT_POOL_SIZE = Optional.ofNullable(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.schedulers.defaultPoolSize")).map((Function<? super String, ? extends Integer>)Integer::parseInt).orElseGet(() -> Runtime.getRuntime().availableProcessors());
        DEFAULT_BOUNDED_ELASTIC_SIZE = Optional.ofNullable(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.schedulers.defaultBoundedElasticSize")).map((Function<? super String, ? extends Integer>)Integer::parseInt).orElseGet(() -> 10 * Runtime.getRuntime().availableProcessors());
        DEFAULT_BOUNDED_ELASTIC_QUEUESIZE = Optional.ofNullable(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.schedulers.defaultBoundedElasticQueueSize")).map((Function<? super String, ? extends Integer>)Integer::parseInt).orElse(100000);
        DEFAULT_BOUNDED_ELASTIC_ON_VIRTUAL_THREADS = Optional.ofNullable(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.schedulers.defaultBoundedElasticOnVirtualThreads")).map((Function<? super String, ? extends Boolean>)Boolean::parseBoolean).orElse(false);
        Schedulers.CACHED_BOUNDED_ELASTIC = new AtomicReference<CachedScheduler>();
        Schedulers.CACHED_PARALLEL = new AtomicReference<CachedScheduler>();
        Schedulers.CACHED_SINGLE = new AtomicReference<CachedScheduler>();
        BOUNDED_ELASTIC_SUPPLIER = new BoundedElasticSchedulerSupplier();
        PARALLEL_SUPPLIER = (() -> newParallel("parallel", Schedulers.DEFAULT_POOL_SIZE, true));
        SINGLE_SUPPLIER = (() -> newSingle("single", true));
        DEFAULT = new Factory() {};
        DECORATORS = new LinkedHashMap<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>>();
        Schedulers.factory = Schedulers.DEFAULT;
        onHandleErrorHooks = new LinkedHashMap<String, BiConsumer<Thread, Throwable>>(1);
        onScheduleHooks = new LinkedHashMap<String, Function<Runnable, Runnable>>(1);
        LOGGER = Loggers.getLogger(Schedulers.class);
    }
    
    public interface Factory
    {
        default Scheduler newBoundedElastic(final int threadCap, final int queuedTaskCap, final ThreadFactory threadFactory, final int ttlSeconds) {
            return new BoundedElasticScheduler(threadCap, queuedTaskCap, threadFactory, ttlSeconds);
        }
        
        default Scheduler newThreadPerTaskBoundedElastic(final int threadCap, final int queuedTaskCap, final ThreadFactory threadFactory) {
            return new BoundedElasticThreadPerTaskScheduler(threadCap, queuedTaskCap, threadFactory);
        }
        
        default Scheduler newParallel(final int parallelism, final ThreadFactory threadFactory) {
            return new ParallelScheduler(parallelism, threadFactory);
        }
        
        default Scheduler newSingle(final ThreadFactory threadFactory) {
            return new SingleScheduler(threadFactory);
        }
    }
    
    public static final class Snapshot implements Disposable
    {
        @Nullable
        final CachedScheduler oldBoundedElasticScheduler;
        @Nullable
        final CachedScheduler oldParallelScheduler;
        @Nullable
        final CachedScheduler oldSingleScheduler;
        final Factory oldFactory;
        
        private Snapshot(@Nullable final CachedScheduler oldBoundedElasticScheduler, @Nullable final CachedScheduler oldParallelScheduler, @Nullable final CachedScheduler oldSingleScheduler, final Factory factory) {
            this.oldBoundedElasticScheduler = oldBoundedElasticScheduler;
            this.oldParallelScheduler = oldParallelScheduler;
            this.oldSingleScheduler = oldSingleScheduler;
            this.oldFactory = factory;
        }
        
        @Override
        public boolean isDisposed() {
            return (this.oldBoundedElasticScheduler == null || this.oldBoundedElasticScheduler.isDisposed()) && (this.oldParallelScheduler == null || this.oldParallelScheduler.isDisposed()) && (this.oldSingleScheduler == null || this.oldSingleScheduler.isDisposed());
        }
        
        @Override
        public void dispose() {
            if (this.oldBoundedElasticScheduler != null) {
                this.oldBoundedElasticScheduler._dispose();
            }
            if (this.oldParallelScheduler != null) {
                this.oldParallelScheduler._dispose();
            }
            if (this.oldSingleScheduler != null) {
                this.oldSingleScheduler._dispose();
            }
        }
    }
    
    static class CachedScheduler implements Scheduler, Supplier<Scheduler>, Scannable
    {
        final Scheduler cached;
        final String stringRepresentation;
        
        CachedScheduler(final String key, final Scheduler cached) {
            this.cached = cached;
            this.stringRepresentation = "Schedulers." + key + "()";
        }
        
        @Override
        public Disposable schedule(final Runnable task) {
            return this.cached.schedule(task);
        }
        
        @Override
        public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
            return this.cached.schedule(task, delay, unit);
        }
        
        @Override
        public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
            return this.cached.schedulePeriodically(task, initialDelay, period, unit);
        }
        
        @Override
        public Worker createWorker() {
            return this.cached.createWorker();
        }
        
        @Override
        public long now(final TimeUnit unit) {
            return this.cached.now(unit);
        }
        
        @Override
        public void start() {
            this.cached.start();
        }
        
        @Override
        public void init() {
            this.cached.init();
        }
        
        @Override
        public void dispose() {
        }
        
        @Override
        public boolean isDisposed() {
            return this.cached.isDisposed();
        }
        
        @Override
        public String toString() {
            return this.stringRepresentation;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (Attr.NAME == key) {
                return this.stringRepresentation;
            }
            return Scannable.from(this.cached).scanUnsafe(key);
        }
        
        @Override
        public Scheduler get() {
            return this.cached;
        }
        
        void _dispose() {
            this.cached.dispose();
        }
    }
}
