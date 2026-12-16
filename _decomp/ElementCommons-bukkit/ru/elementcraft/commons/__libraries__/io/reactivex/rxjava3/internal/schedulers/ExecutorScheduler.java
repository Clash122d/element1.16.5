// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class ExecutorScheduler extends Scheduler
{
    final boolean interruptibleWorker;
    final boolean fair;
    @NonNull
    final Executor executor;
    
    public ExecutorScheduler(@NonNull final Executor executor, final boolean interruptibleWorker, final boolean fair) {
        this.executor = executor;
        this.interruptibleWorker = interruptibleWorker;
        this.fair = fair;
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new ExecutorWorker(this.executor, this.interruptibleWorker, this.fair);
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run) {
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        try {
            if (this.executor instanceof ExecutorService) {
                final ScheduledDirectTask task = new ScheduledDirectTask(decoratedRun, this.interruptibleWorker);
                final Future<?> f = ((ExecutorService)this.executor).submit((Callable<?>)task);
                task.setFuture(f);
                return task;
            }
            if (this.interruptibleWorker) {
                final ExecutorWorker.InterruptibleRunnable interruptibleTask = new ExecutorWorker.InterruptibleRunnable(decoratedRun, null);
                this.executor.execute(interruptibleTask);
                return interruptibleTask;
            }
            final ExecutorWorker.BooleanRunnable br = new ExecutorWorker.BooleanRunnable(decoratedRun);
            this.executor.execute(br);
            return br;
        }
        catch (final RejectedExecutionException ex) {
            RxJavaPlugins.onError(ex);
            return EmptyDisposable.INSTANCE;
        }
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, final TimeUnit unit) {
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        if (this.executor instanceof ScheduledExecutorService) {
            try {
                final ScheduledDirectTask task = new ScheduledDirectTask(decoratedRun, this.interruptibleWorker);
                final Future<?> f = ((ScheduledExecutorService)this.executor).schedule((Callable<Object>)task, delay, unit);
                task.setFuture(f);
                return task;
            }
            catch (final RejectedExecutionException ex) {
                RxJavaPlugins.onError(ex);
                return EmptyDisposable.INSTANCE;
            }
        }
        final DelayedRunnable dr = new DelayedRunnable(decoratedRun);
        final Disposable delayed = SingleHolder.HELPER.scheduleDirect(new DelayedDispose(dr), delay, unit);
        dr.timed.replace(delayed);
        return dr;
    }
    
    @NonNull
    @Override
    public Disposable schedulePeriodicallyDirect(@NonNull final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
        if (this.executor instanceof ScheduledExecutorService) {
            final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
            try {
                final ScheduledDirectPeriodicTask task = new ScheduledDirectPeriodicTask(decoratedRun, this.interruptibleWorker);
                final Future<?> f = ((ScheduledExecutorService)this.executor).scheduleAtFixedRate(task, initialDelay, period, unit);
                task.setFuture(f);
                return task;
            }
            catch (final RejectedExecutionException ex) {
                RxJavaPlugins.onError(ex);
                return EmptyDisposable.INSTANCE;
            }
        }
        return super.schedulePeriodicallyDirect(run, initialDelay, period, unit);
    }
    
    static final class SingleHolder
    {
        static final Scheduler HELPER;
        
        static {
            HELPER = Schedulers.single();
        }
    }
    
    public static final class ExecutorWorker extends Worker implements Runnable
    {
        final boolean interruptibleWorker;
        final boolean fair;
        final Executor executor;
        final MpscLinkedQueue<Runnable> queue;
        volatile boolean disposed;
        final AtomicInteger wip;
        final CompositeDisposable tasks;
        
        public ExecutorWorker(final Executor executor, final boolean interruptibleWorker, final boolean fair) {
            this.wip = new AtomicInteger();
            this.tasks = new CompositeDisposable();
            this.executor = executor;
            this.queue = new MpscLinkedQueue<Runnable>();
            this.interruptibleWorker = interruptibleWorker;
            this.fair = fair;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable run) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
            Runnable task;
            Disposable disposable;
            if (this.interruptibleWorker) {
                final InterruptibleRunnable interruptibleTask = new InterruptibleRunnable(decoratedRun, this.tasks);
                this.tasks.add(interruptibleTask);
                task = interruptibleTask;
                disposable = interruptibleTask;
            }
            else {
                task = (Runnable)(disposable = new BooleanRunnable(decoratedRun));
            }
            this.queue.offer(task);
            if (this.wip.getAndIncrement() == 0) {
                try {
                    this.executor.execute(this);
                }
                catch (final RejectedExecutionException ex) {
                    this.disposed = true;
                    this.queue.clear();
                    RxJavaPlugins.onError(ex);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return disposable;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable run, final long delay, @NonNull final TimeUnit unit) {
            if (delay <= 0L) {
                return this.schedule(run);
            }
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            final SequentialDisposable first = new SequentialDisposable();
            final SequentialDisposable mar = new SequentialDisposable(first);
            final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
            final ScheduledRunnable sr = new ScheduledRunnable(new SequentialDispose(mar, decoratedRun), this.tasks);
            this.tasks.add(sr);
            Label_0166: {
                if (this.executor instanceof ScheduledExecutorService) {
                    try {
                        final Future<?> f = ((ScheduledExecutorService)this.executor).schedule((Callable<Object>)sr, delay, unit);
                        sr.setFuture(f);
                        break Label_0166;
                    }
                    catch (final RejectedExecutionException ex) {
                        this.disposed = true;
                        RxJavaPlugins.onError(ex);
                        return EmptyDisposable.INSTANCE;
                    }
                }
                final Disposable d = SingleHolder.HELPER.scheduleDirect(sr, delay, unit);
                sr.setFuture(new DisposeOnCancel(d));
            }
            first.replace(sr);
            return mar;
        }
        
        @Override
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.tasks.dispose();
                if (this.wip.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public void run() {
            if (this.fair) {
                this.runFair();
            }
            else {
                this.runEager();
            }
        }
        
        void runFair() {
            final MpscLinkedQueue<Runnable> q = this.queue;
            if (this.disposed) {
                q.clear();
                return;
            }
            final Runnable run = q.poll();
            run.run();
            if (this.disposed) {
                q.clear();
                return;
            }
            if (this.wip.decrementAndGet() != 0) {
                this.executor.execute(this);
            }
        }
        
        void runEager() {
            int missed = 1;
            final MpscLinkedQueue<Runnable> q = this.queue;
            while (!this.disposed) {
                while (true) {
                    final Runnable run = q.poll();
                    if (run == null) {
                        if (this.disposed) {
                            q.clear();
                            return;
                        }
                        missed = this.wip.addAndGet(-missed);
                        if (missed == 0) {
                            return;
                        }
                        break;
                    }
                    else {
                        run.run();
                        if (this.disposed) {
                            q.clear();
                            return;
                        }
                        continue;
                    }
                }
            }
            q.clear();
        }
        
        static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable
        {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;
            
            BooleanRunnable(final Runnable actual) {
                this.actual = actual;
            }
            
            @Override
            public void run() {
                if (this.get()) {
                    return;
                }
                try {
                    this.actual.run();
                }
                catch (final Throwable ex) {
                    RxJavaPlugins.onError(ex);
                    throw ex;
                }
                finally {
                    this.lazySet(true);
                }
            }
            
            @Override
            public void dispose() {
                this.lazySet(true);
            }
            
            @Override
            public boolean isDisposed() {
                return this.get();
            }
        }
        
        final class SequentialDispose implements Runnable
        {
            private final SequentialDisposable mar;
            private final Runnable decoratedRun;
            
            SequentialDispose(final SequentialDisposable mar, final Runnable decoratedRun) {
                this.mar = mar;
                this.decoratedRun = decoratedRun;
            }
            
            @Override
            public void run() {
                this.mar.replace(ExecutorWorker.this.schedule(this.decoratedRun));
            }
        }
        
        static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable
        {
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final DisposableContainer tasks;
            volatile Thread thread;
            static final int READY = 0;
            static final int RUNNING = 1;
            static final int FINISHED = 2;
            static final int INTERRUPTING = 3;
            static final int INTERRUPTED = 4;
            
            InterruptibleRunnable(final Runnable run, final DisposableContainer tasks) {
                this.run = run;
                this.tasks = tasks;
            }
            
            @Override
            public void run() {
                if (this.get() == 0) {
                    this.thread = Thread.currentThread();
                    if (this.compareAndSet(0, 1)) {
                        try {
                            this.run.run();
                        }
                        catch (final Throwable ex) {
                            RxJavaPlugins.onError(ex);
                            throw ex;
                        }
                        finally {
                            this.thread = null;
                            if (this.compareAndSet(1, 2)) {
                                this.cleanup();
                            }
                            else {
                                while (this.get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                        }
                    }
                    else {
                        this.thread = null;
                    }
                }
            }
            
            @Override
            public void dispose() {
                while (true) {
                    final int state = this.get();
                    if (state >= 2) {
                        break;
                    }
                    if (state == 0) {
                        if (this.compareAndSet(0, 4)) {
                            this.cleanup();
                            break;
                        }
                        continue;
                    }
                    else {
                        if (this.compareAndSet(1, 3)) {
                            final Thread t = this.thread;
                            if (t != null) {
                                t.interrupt();
                                this.thread = null;
                            }
                            this.set(4);
                            this.cleanup();
                            break;
                        }
                        continue;
                    }
                }
            }
            
            void cleanup() {
                if (this.tasks != null) {
                    this.tasks.delete(this);
                }
            }
            
            @Override
            public boolean isDisposed() {
                return this.get() >= 2;
            }
        }
    }
    
    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable, SchedulerRunnableIntrospection
    {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable timed;
        final SequentialDisposable direct;
        
        DelayedRunnable(final Runnable run) {
            super(run);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }
        
        @Override
        public void run() {
            final Runnable r = this.get();
            if (r != null) {
                try {
                    try {
                        r.run();
                        this.lazySet(null);
                        ((AtomicReference<DisposableHelper>)this.timed).lazySet(DisposableHelper.DISPOSED);
                        ((AtomicReference<DisposableHelper>)this.direct).lazySet(DisposableHelper.DISPOSED);
                    }
                    finally {
                        this.lazySet(null);
                        ((AtomicReference<DisposableHelper>)this.timed).lazySet(DisposableHelper.DISPOSED);
                        ((AtomicReference<DisposableHelper>)this.direct).lazySet(DisposableHelper.DISPOSED);
                    }
                }
                catch (final Throwable ex) {
                    RxJavaPlugins.onError(ex);
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == null;
        }
        
        @Override
        public void dispose() {
            if (this.getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }
        
        @Override
        public Runnable getWrappedRunnable() {
            final Runnable r = this.get();
            return (r != null) ? r : Functions.EMPTY_RUNNABLE;
        }
    }
    
    final class DelayedDispose implements Runnable
    {
        private final DelayedRunnable dr;
        
        DelayedDispose(final DelayedRunnable dr) {
            this.dr = dr;
        }
        
        @Override
        public void run() {
            this.dr.direct.replace(ExecutorScheduler.this.scheduleDirect(this.dr));
        }
    }
}
