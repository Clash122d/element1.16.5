// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.com.google.j2objc.annotations.RetainedWith;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.Deque;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.Executor;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class SequentialExecutor implements Executor
{
    private static final Logger log;
    private final Executor executor;
    @GuardedBy("queue")
    private final Deque<Runnable> queue;
    @GuardedBy("queue")
    private WorkerRunningState workerRunningState;
    @GuardedBy("queue")
    private long workerRunCount;
    @RetainedWith
    private final QueueWorker worker;
    
    SequentialExecutor(final Executor executor) {
        this.queue = new ArrayDeque<Runnable>();
        this.workerRunningState = WorkerRunningState.IDLE;
        this.workerRunCount = 0L;
        this.worker = new QueueWorker();
        this.executor = Preconditions.checkNotNull(executor);
    }
    
    @Override
    public void execute(final Runnable task) {
        Preconditions.checkNotNull(task);
        final long oldRunCount;
        final Runnable submittedTask;
        synchronized (this.queue) {
            if (this.workerRunningState == WorkerRunningState.RUNNING || this.workerRunningState == WorkerRunningState.QUEUED) {
                this.queue.add(task);
                return;
            }
            oldRunCount = this.workerRunCount;
            submittedTask = new Runnable(this) {
                @Override
                public void run() {
                    task.run();
                }
                
                @Override
                public String toString() {
                    return task.toString();
                }
            };
            this.queue.add(submittedTask);
            this.workerRunningState = WorkerRunningState.QUEUING;
        }
        try {
            this.executor.execute(this.worker);
        }
        catch (final RuntimeException | Error t) {
            synchronized (this.queue) {
                final boolean removed = (this.workerRunningState == WorkerRunningState.IDLE || this.workerRunningState == WorkerRunningState.QUEUING) && this.queue.removeLastOccurrence(submittedTask);
                if (!(t instanceof RejectedExecutionException) || removed) {
                    throw t;
                }
            }
            return;
        }
        final boolean alreadyMarkedQueued = this.workerRunningState != WorkerRunningState.QUEUING;
        if (alreadyMarkedQueued) {
            return;
        }
        synchronized (this.queue) {
            if (this.workerRunCount == oldRunCount && this.workerRunningState == WorkerRunningState.QUEUING) {
                this.workerRunningState = WorkerRunningState.QUEUED;
            }
        }
    }
    
    @Override
    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.executor + "}";
    }
    
    static {
        log = Logger.getLogger(SequentialExecutor.class.getName());
    }
    
    enum WorkerRunningState
    {
        IDLE, 
        QUEUING, 
        QUEUED, 
        RUNNING;
    }
    
    private final class QueueWorker implements Runnable
    {
        @CheckForNull
        Runnable task;
        
        @Override
        public void run() {
            try {
                this.workOnQueue();
            }
            catch (final Error e) {
                synchronized (SequentialExecutor.this.queue) {
                    SequentialExecutor.this.workerRunningState = WorkerRunningState.IDLE;
                }
                throw e;
            }
        }
        
        private void workOnQueue() {
            boolean interruptedDuringTask = false;
            boolean hasSetRunning = false;
            try {
                while (true) {
                    synchronized (SequentialExecutor.this.queue) {
                        if (!hasSetRunning) {
                            if (SequentialExecutor.this.workerRunningState == WorkerRunningState.RUNNING) {
                                return;
                            }
                            SequentialExecutor.this.workerRunCount++;
                            SequentialExecutor.this.workerRunningState = WorkerRunningState.RUNNING;
                            hasSetRunning = true;
                        }
                        this.task = SequentialExecutor.this.queue.poll();
                        if (this.task == null) {
                            SequentialExecutor.this.workerRunningState = WorkerRunningState.IDLE;
                            return;
                        }
                    }
                    interruptedDuringTask |= Thread.interrupted();
                    try {
                        this.task.run();
                    }
                    catch (final RuntimeException e) {
                        SequentialExecutor.log.log(Level.SEVERE, "Exception while executing runnable " + this.task, e);
                    }
                    finally {
                        this.task = null;
                    }
                }
            }
            finally {
                if (interruptedDuringTask) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        @Override
        public String toString() {
            final Runnable currentlyRunning = this.task;
            if (currentlyRunning != null) {
                return "SequentialExecutorWorker{running=" + currentlyRunning + "}";
            }
            return "SequentialExecutorWorker{state=" + SequentialExecutor.this.workerRunningState + "}";
        }
    }
}
