// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.Unit;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00013B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010!\u001a\u00020\"J\r\u0010#\u001a\u00020\u000eH\u0000¢\u0006\u0002\b$J8\u0010%\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u000e2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0*H\u0086\b\u00f8\u0001\u0000J\u0006\u0010+\u001a\u00020,J.\u0010-\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020'0*H\u0086\b\u00f8\u0001\u0000J\u0018\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020'J%\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u00100\u001a\u00020\u000eH\u0000¢\u0006\u0002\b1J\u0006\u0010\u001c\u001a\u00020\"J\b\u00102\u001a\u00020\u0005H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;", "", "taskRunner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;", "name", "", "(Lokhttp3/internal/concurrent/TaskRunner;Ljava/lang/String;)V", "activeTask", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;", "getActiveTask$okhttp", "()Lokhttp3/internal/concurrent/Task;", "setActiveTask$okhttp", "(Lokhttp3/internal/concurrent/Task;)V", "cancelActiveTask", "", "getCancelActiveTask$okhttp", "()Z", "setCancelActiveTask$okhttp", "(Z)V", "futureTasks", "", "getFutureTasks$okhttp", "()Ljava/util/List;", "getName$okhttp", "()Ljava/lang/String;", "scheduledTasks", "", "getScheduledTasks", "shutdown", "getShutdown$okhttp", "setShutdown$okhttp", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "cancelAll", "", "cancelAllAndDecide", "cancelAllAndDecide$okhttp", "execute", "delayNanos", "", "cancelable", "block", "Lkotlin/Function0;", "idleLatch", "Ljava/util/concurrent/CountDownLatch;", "schedule", "task", "scheduleAndDecide", "recurrence", "scheduleAndDecide$okhttp", "toString", "AwaitIdleTask", "okhttp" })
@SourceDebugExtension({ "SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TaskLogger.kt\nokhttp3/internal/concurrent/TaskLoggerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n1#2:219\n25#3,4:220\n25#3,4:224\n25#3,4:228\n25#3,4:232\n25#3,4:251\n350#4,7:236\n615#5,4:243\n615#5,4:247\n*S KotlinDebug\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n*L\n65#1:220,4\n68#1:224,4\n153#1:228,4\n159#1:232,4\n208#1:251,4\n165#1:236,7\n179#1:243,4\n189#1:247,4\n*E\n" })
public final class TaskQueue
{
    @NotNull
    private final TaskRunner taskRunner;
    @NotNull
    private final String name;
    private boolean shutdown;
    @Nullable
    private Task activeTask;
    @NotNull
    private final List<Task> futureTasks;
    private boolean cancelActiveTask;
    
    public TaskQueue(@NotNull final TaskRunner taskRunner, @NotNull final String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.taskRunner = taskRunner;
        this.name = name;
        this.futureTasks = new ArrayList<Task>();
    }
    
    @NotNull
    public final TaskRunner getTaskRunner$okhttp() {
        return this.taskRunner;
    }
    
    @NotNull
    public final String getName$okhttp() {
        return this.name;
    }
    
    public final boolean getShutdown$okhttp() {
        return this.shutdown;
    }
    
    public final void setShutdown$okhttp(final boolean <set-?>) {
        this.shutdown = <set-?>;
    }
    
    @Nullable
    public final Task getActiveTask$okhttp() {
        return this.activeTask;
    }
    
    public final void setActiveTask$okhttp(@Nullable final Task <set-?>) {
        this.activeTask = <set-?>;
    }
    
    @NotNull
    public final List<Task> getFutureTasks$okhttp() {
        return this.futureTasks;
    }
    
    public final boolean getCancelActiveTask$okhttp() {
        return this.cancelActiveTask;
    }
    
    public final void setCancelActiveTask$okhttp(final boolean <set-?>) {
        this.cancelActiveTask = <set-?>;
    }
    
    @NotNull
    public final List<Task> getScheduledTasks() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.taskRunner:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //     4: astore_1       
        //     5: aload_1        
        //     6: monitorenter   
        //     7: nop            
        //     8: iconst_0       
        //     9: istore_2       
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.futureTasks:Ljava/util/List;
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    20: astore_2       
        //    21: aload_1        
        //    22: monitorexit    
        //    23: aload_2        
        //    24: goto            32
        //    27: astore_2       
        //    28: aload_1        
        //    29: monitorexit    
        //    30: aload_2        
        //    31: athrow         
        //    32: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;>;
        //    StackMapTable: 00 02 FF 00 1B 00 02 07 00 02 07 00 4C 00 01 07 00 81 FF 00 04 00 03 07 00 02 07 00 4C 07 00 69 00 01 07 00 69
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  7      21     27     32     Any
        //  27     28     27     32     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void schedule(@NotNull final Task task, final long delayNanos) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.taskRunner) {
            final int n = 0;
            if (this.shutdown) {
                if (task.getCancelable()) {
                    final int $i$f$taskLog = 0;
                    if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                        final int n2 = 0;
                        TaskLoggerKt.access$log(task, this, "schedule canceled (queue is shutdown)");
                    }
                    return;
                }
                final int $i$f$taskLog = 0;
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    final int n3 = 0;
                    TaskLoggerKt.access$log(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
            else {
                if (this.scheduleAndDecide$okhttp(task, delayNanos, false)) {
                    this.taskRunner.kickCoordinator$okhttp(this);
                }
                final Unit instance = Unit.INSTANCE;
            }
        }
    }
    
    public final void schedule(@NotNull final String name, final long delayNanos, @NotNull final Function0<Long> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$schedule = 0;
        this.schedule((Task)new TaskQueue$schedule.TaskQueue$schedule$2(name, (Function0)block), delayNanos);
    }
    
    public final void execute(@NotNull final String name, final long delayNanos, final boolean cancelable, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$execute = 0;
        this.schedule((Task)new TaskQueue$execute.TaskQueue$execute$1(name, cancelable, (Function0)block), delayNanos);
    }
    
    @NotNull
    public final CountDownLatch idleLatch() {
        synchronized (this.taskRunner) {
            final int n = 0;
            if (this.activeTask == null && this.futureTasks.isEmpty()) {
                return new CountDownLatch(0);
            }
            final Task existingTask = this.activeTask;
            if (existingTask instanceof AwaitIdleTask) {
                return ((AwaitIdleTask)existingTask).getLatch();
            }
            for (final Task futureTask : this.futureTasks) {
                if (futureTask instanceof AwaitIdleTask) {
                    return ((AwaitIdleTask)futureTask).getLatch();
                }
            }
            final AwaitIdleTask newTask = new AwaitIdleTask();
            if (this.scheduleAndDecide$okhttp(newTask, 0L, false)) {
                this.taskRunner.kickCoordinator$okhttp(this);
            }
            return newTask.getLatch();
        }
    }
    
    public final boolean scheduleAndDecide$okhttp(@NotNull final Task task, final long delayNanos, final boolean recurrence) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.initQueue$okhttp(this);
        final long now = this.taskRunner.getBackend().nanoTime();
        final long executeNanoTime = now + delayNanos;
        final int existingIndex = this.futureTasks.indexOf(task);
        if (existingIndex != -1) {
            if (task.getNextExecuteNanoTime$okhttp() <= executeNanoTime) {
                final int $i$f$taskLog = 0;
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    final int n = 0;
                    TaskLoggerKt.access$log(task, this, "already scheduled");
                }
                return false;
            }
            this.futureTasks.remove(existingIndex);
        }
        task.setNextExecuteNanoTime$okhttp(executeNanoTime);
        final int $i$f$taskLog = 0;
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            final int n2 = 0;
            TaskLoggerKt.access$log(task, this, recurrence ? ("run again after " + TaskLoggerKt.formatDuration(executeNanoTime - now)) : ("scheduled after " + TaskLoggerKt.formatDuration(executeNanoTime - now)));
        }
        final List $this$indexOfFirst$iv = this.futureTasks;
        final int $i$f$indexOfFirst = 0;
        int index$iv = 0;
        while (true) {
            for (final Object item$iv : $this$indexOfFirst$iv) {
                final Task it = (Task)item$iv;
                final int n3 = 0;
                if (it.getNextExecuteNanoTime$okhttp() - now > delayNanos) {
                    final int n4 = index$iv;
                    int insertAt = n4;
                    if (insertAt == -1) {
                        insertAt = this.futureTasks.size();
                    }
                    this.futureTasks.add(insertAt, task);
                    return insertAt == 0;
                }
                ++index$iv;
            }
            final int n4 = -1;
            continue;
        }
    }
    
    public final void cancelAll() {
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        synchronized (this.taskRunner) {
            final int n = 0;
            if (this.cancelAllAndDecide$okhttp()) {
                this.taskRunner.kickCoordinator$okhttp(this);
            }
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void shutdown() {
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        synchronized (this.taskRunner) {
            final int n = 0;
            this.shutdown = true;
            if (this.cancelAllAndDecide$okhttp()) {
                this.taskRunner.kickCoordinator$okhttp(this);
            }
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final boolean cancelAllAndDecide$okhttp() {
        if (this.activeTask != null) {
            final Task activeTask = this.activeTask;
            Intrinsics.checkNotNull(activeTask);
            if (activeTask.getCancelable()) {
                this.cancelActiveTask = true;
            }
        }
        boolean tasksCanceled = false;
        for (int i = this.futureTasks.size() - 1; -1 < i; --i) {
            if (this.futureTasks.get(i).getCancelable()) {
                final Task task$iv = this.futureTasks.get(i);
                final int $i$f$taskLog = 0;
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    final Task task = task$iv;
                    final int n = 0;
                    TaskLoggerKt.access$log(task, this, "canceled");
                }
                tasksCanceled = true;
                this.futureTasks.remove(i);
            }
        }
        return tasksCanceled;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.name;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue$AwaitIdleTask;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;", "()V", "latch", "Ljava/util/concurrent/CountDownLatch;", "getLatch", "()Ljava/util/concurrent/CountDownLatch;", "runOnce", "", "okhttp" })
    private static final class AwaitIdleTask extends Task
    {
        @NotNull
        private final CountDownLatch latch;
        
        public AwaitIdleTask() {
            super(Util.okHttpName + " awaitIdle", false);
            this.latch = new CountDownLatch(1);
        }
        
        @NotNull
        public final CountDownLatch getLatch() {
            return this.latch;
        }
        
        @Override
        public long runOnce() {
            this.latch.countDown();
            return -1L;
        }
    }
}
