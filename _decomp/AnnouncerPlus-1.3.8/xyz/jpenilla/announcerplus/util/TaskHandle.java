// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import org.bukkit.scheduler.BukkitTask;
import java.util.concurrent.ScheduledFuture;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0019B#\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0004\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00028\u0000H\u00c6\u0003¢\u0006\u0002\u0010\nJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J4\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/util/TaskHandle;", "T", "", "task", "cancel", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "getTask", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCancel", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/util/TaskHandle;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AnnouncerPlus" })
public final class TaskHandle<T>
{
    @NotNull
    public static final Companion Companion;
    private final T task;
    @NotNull
    private final Function1<T, Unit> cancel;
    
    public TaskHandle(final T task, @NotNull final Function1<? super T, Unit> cancel) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        this.task = task;
        this.cancel = (Function1<T, Unit>)cancel;
    }
    
    public final T getTask() {
        return this.task;
    }
    
    @NotNull
    public final Function1<T, Unit> getCancel() {
        return this.cancel;
    }
    
    public final void cancel() {
        this.cancel.invoke(this.task);
    }
    
    public final T component1() {
        return this.task;
    }
    
    @NotNull
    public final Function1<T, Unit> component2() {
        return this.cancel;
    }
    
    @NotNull
    public final TaskHandle<T> copy(final T task, @NotNull final Function1<? super T, Unit> cancel) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        return new TaskHandle<T>(task, cancel);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TaskHandle(task=" + this.task + ", cancel=" + this.cancel + ')';
    }
    
    @Override
    public int hashCode() {
        int result = (this.task == null) ? 0 : this.task.hashCode();
        result = result * 31 + this.cancel.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskHandle)) {
            return false;
        }
        final TaskHandle taskHandle = (TaskHandle)other;
        return Intrinsics.areEqual(this.task, taskHandle.task) && Intrinsics.areEqual(this.cancel, taskHandle.cancel);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u001c\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00052\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\tJ\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0007\u001a\u00020\r¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/util/TaskHandle$Companion;", "", "<init>", "()V", "folia", "Lxyz/jpenilla/announcerplus/util/TaskHandle;", "Lio/papermc/paper/threadedregions/scheduler/ScheduledTask;", "task", "java", "Ljava/util/concurrent/ScheduledFuture;", "singleShot", "", "bukkit", "Lorg/bukkit/scheduler/BukkitTask;", "AnnouncerPlus" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final TaskHandle<ScheduledTask> folia(@NotNull final ScheduledTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new TaskHandle<ScheduledTask>(task, Companion::folia$lambda$0);
        }
        
        @NotNull
        public final TaskHandle<ScheduledFuture<?>> java(@NotNull final ScheduledFuture<?> task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new TaskHandle<ScheduledFuture<?>>(task, Companion::java$lambda$1);
        }
        
        @NotNull
        public final TaskHandle singleShot() {
            return new TaskHandle(null, (Function1<? super T, Unit>)TaskHandle$Companion$singleShot.TaskHandle$Companion$singleShot$1.INSTANCE);
        }
        
        @NotNull
        public final TaskHandle<BukkitTask> bukkit(@NotNull final BukkitTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new TaskHandle<BukkitTask>(task, Companion::bukkit$lambda$2);
        }
        
        private static final Unit folia$lambda$0(final ScheduledTask it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.cancel();
            return Unit.INSTANCE;
        }
        
        private static final Unit java$lambda$1(final ScheduledFuture it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.cancel(false);
            return Unit.INSTANCE;
        }
        
        private static final Unit bukkit$lambda$2(final BukkitTask it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.cancel();
            return Unit.INSTANCE;
        }
    }
}
