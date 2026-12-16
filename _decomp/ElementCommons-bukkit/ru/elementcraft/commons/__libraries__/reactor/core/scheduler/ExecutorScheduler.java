// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ExecutorService;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ExecutorScheduler implements Scheduler, Scannable
{
    final Executor executor;
    final boolean trampoline;
    volatile boolean terminated;
    
    ExecutorScheduler(final Executor executor, final boolean trampoline) {
        this.executor = executor;
        this.trampoline = trampoline;
    }
    
    @Override
    public Disposable schedule(Runnable task) {
        if (this.terminated) {
            throw Exceptions.failWithRejected();
        }
        Objects.requireNonNull(task, "task");
        task = Schedulers.onSchedule(task);
        final ExecutorPlainRunnable r = new ExecutorPlainRunnable(task);
        try {
            this.executor.execute(r);
        }
        catch (final Throwable ex) {
            if (this.executor instanceof ExecutorService && ((ExecutorService)this.executor).isShutdown()) {
                this.terminated = true;
            }
            Schedulers.handleError(ex);
            throw Exceptions.failWithRejected(ex);
        }
        return r;
    }
    
    @Override
    public void dispose() {
        this.terminated = true;
    }
    
    @Override
    public boolean isDisposed() {
        return this.terminated;
    }
    
    @Override
    public Worker createWorker() {
        return this.trampoline ? new ExecutorSchedulerTrampolineWorker(this.executor) : new ExecutorSchedulerWorker(this.executor);
    }
    
    @Override
    public String toString() {
        final StringBuilder ts = new StringBuilder("fromExecutor").append('(').append(this.executor);
        if (this.trampoline) {
            ts.append(",trampolining");
        }
        ts.append(')');
        return ts.toString();
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        return null;
    }
    
    static final class ExecutorPlainRunnable extends AtomicBoolean implements Runnable, Disposable
    {
        private static final long serialVersionUID = 5116223460201378097L;
        final Runnable task;
        
        ExecutorPlainRunnable(final Runnable task) {
            this.task = task;
        }
        
        @Override
        public void run() {
            if (!this.get()) {
                try {
                    this.task.run();
                }
                catch (final Throwable ex) {
                    Schedulers.handleError(ex);
                }
                finally {
                    this.lazySet(true);
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
        
        @Override
        public void dispose() {
            this.set(true);
        }
    }
    
    static final class ExecutorTrackedRunnable extends AtomicBoolean implements Runnable, Disposable
    {
        private static final long serialVersionUID = 3503344795919906192L;
        final Runnable task;
        final WorkerDelete parent;
        final boolean callRemoveOnFinish;
        
        ExecutorTrackedRunnable(final Runnable task, final WorkerDelete parent, final boolean callRemoveOnFinish) {
            this.task = task;
            this.parent = parent;
            this.callRemoveOnFinish = callRemoveOnFinish;
        }
        
        @Override
        public void run() {
            if (!this.get()) {
                try {
                    this.task.run();
                }
                catch (final Throwable ex) {
                    Schedulers.handleError(ex);
                }
                finally {
                    if (this.callRemoveOnFinish) {
                        this.dispose();
                    }
                    else {
                        this.lazySet(true);
                    }
                }
            }
        }
        
        @Override
        public void dispose() {
            if (this.compareAndSet(false, true)) {
                this.parent.delete(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
    }
    
    static final class ExecutorSchedulerWorker implements Worker, WorkerDelete, Scannable
    {
        private final boolean wrapSchedule;
        final Executor executor;
        final Disposable.Composite tasks;
        
        ExecutorSchedulerWorker(final Executor executor) {
            this.executor = executor;
            this.wrapSchedule = !(executor instanceof Scheduler);
            this.tasks = Disposables.composite();
        }
        
        @Override
        public Disposable schedule(Runnable task) {
            Objects.requireNonNull(task, "task");
            if (this.wrapSchedule) {
                task = Schedulers.onSchedule(task);
            }
            final ExecutorTrackedRunnable r = new ExecutorTrackedRunnable(task, this, true);
            if (!this.tasks.add(r)) {
                throw Exceptions.failWithRejected();
            }
            try {
                this.executor.execute(r);
            }
            catch (final Throwable ex) {
                this.tasks.remove(r);
                Schedulers.handleError(ex);
                throw Exceptions.failWithRejected(ex);
            }
            return r;
        }
        
        @Override
        public void dispose() {
            this.tasks.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.tasks.isDisposed();
        }
        
        @Override
        public void delete(final ExecutorTrackedRunnable r) {
            this.tasks.remove(r);
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Attr.BUFFERED) {
                return this.tasks.size();
            }
            if (key == Attr.PARENT) {
                return (this.executor instanceof Scannable) ? this.executor : null;
            }
            if (key != Attr.NAME) {
                return Schedulers.scanExecutor(this.executor, key);
            }
            if (this.executor instanceof SingleWorkerScheduler) {
                return this.executor + ".worker";
            }
            return "fromExecutor(" + this.executor + ").worker";
        }
    }
    
    static final class ExecutorSchedulerTrampolineWorker implements Worker, WorkerDelete, Runnable, Scannable
    {
        private final boolean wrapSchedule;
        final Executor executor;
        final Queue<ExecutorTrackedRunnable> queue;
        volatile boolean terminated;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ExecutorSchedulerTrampolineWorker> WIP;
        
        ExecutorSchedulerTrampolineWorker(final Executor executor) {
            this.executor = executor;
            this.wrapSchedule = !(executor instanceof Scheduler);
            this.queue = new ConcurrentLinkedQueue<ExecutorTrackedRunnable>();
        }
        
        @Override
        public Disposable schedule(Runnable task) {
            Objects.requireNonNull(task, "task");
            if (this.terminated) {
                throw Exceptions.failWithRejected();
            }
            if (this.wrapSchedule) {
                task = Schedulers.onSchedule(task);
            }
            final ExecutorTrackedRunnable r = new ExecutorTrackedRunnable(task, this, false);
            synchronized (this) {
                if (this.terminated) {
                    throw Exceptions.failWithRejected();
                }
                this.queue.offer(r);
            }
            if (ExecutorSchedulerTrampolineWorker.WIP.getAndIncrement(this) == 0) {
                try {
                    this.executor.execute(this);
                }
                catch (final Throwable ex) {
                    r.dispose();
                    Schedulers.handleError(ex);
                    throw Exceptions.failWithRejected(ex);
                }
            }
            return r;
        }
        
        @Override
        public void dispose() {
            if (this.terminated) {
                return;
            }
            this.terminated = true;
            final Queue<ExecutorTrackedRunnable> q = this.queue;
            ExecutorTrackedRunnable r;
            while ((r = q.poll()) != null && !q.isEmpty()) {
                r.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.terminated;
        }
        
        @Override
        public void delete(final ExecutorTrackedRunnable r) {
            synchronized (this) {
                if (!this.terminated) {
                    this.queue.remove(r);
                }
            }
        }
        
        @Override
        public void run() {
            final Queue<ExecutorTrackedRunnable> q = this.queue;
            while (true) {
                int e;
                int r;
                for (e = 0, r = this.wip; e != r; ++e) {
                    if (this.terminated) {
                        return;
                    }
                    final ExecutorTrackedRunnable task = q.poll();
                    if (task == null) {
                        break;
                    }
                    task.run();
                }
                if (e == r && this.terminated) {
                    return;
                }
                if (ExecutorSchedulerTrampolineWorker.WIP.addAndGet(this, -e) == 0) {
                    return;
                }
            }
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Attr.PARENT) {
                return (this.executor instanceof Scannable) ? this.executor : null;
            }
            if (key == Attr.NAME) {
                return "fromExecutor(" + this.executor + ",trampolining).worker";
            }
            if (key == Attr.BUFFERED || key == Attr.LARGE_BUFFERED) {
                return this.queue.size();
            }
            return Schedulers.scanExecutor(this.executor, key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ExecutorSchedulerTrampolineWorker.class, "wip");
        }
    }
    
    interface WorkerDelete
    {
        void delete(final ExecutorTrackedRunnable p0);
    }
}
