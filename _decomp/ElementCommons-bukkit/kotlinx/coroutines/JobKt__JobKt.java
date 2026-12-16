/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CompletionHandlerBase;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.DisposeOnCompletion;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000D\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u001a\u0019\u0010\b\u001a\u00020\t2\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0087\b\u001a\u0012\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u001a\u0019\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0002\b\r\u001a\f\u0010\u0011\u001a\u00020\f*\u00020\u0002H\u0007\u001a\u0018\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007\u001a\u001c\u0010\u0011\u001a\u00020\f*\u00020\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u001a\u001e\u0010\u0011\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u001a\u0015\u0010\u0018\u001a\u00020\f*\u00020\u0005H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\u0002H\u0007\u001a\u0018\u0010\u001a\u001a\u00020\f*\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007\u001a\u001c\u0010\u001a\u001a\u00020\f*\u00020\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\u0005H\u0007\u001a\u0018\u0010\u001a\u001a\u00020\f*\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007\u001a\u001c\u0010\u001a\u001a\u00020\f*\u00020\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u001a\u0014\u0010\u001b\u001a\u00020\t*\u00020\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0000\u001a\n\u0010\u001d\u001a\u00020\f*\u00020\u0002\u001a\n\u0010\u001d\u001a\u00020\f*\u00020\u0005\u001a\u001b\u0010\u001e\u001a\u00020\u0013*\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\b\u001f\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006 "}, d2={"isActive", "", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)Z", "job", "Lkotlinx/coroutines/Job;", "getJob", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Job;", "DisposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "block", "Lkotlin/Function0;", "", "Job", "Lkotlinx/coroutines/CompletableJob;", "parent", "Job0", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "message", "", "cancelAndJoin", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelChildren", "disposeOnCompletion", "handle", "ensureActive", "orCancellation", "orCancellation$JobKt__JobKt", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/JobKt")
final class JobKt__JobKt {
    @NotNull
    public static final CompletableJob Job(@Nullable Job parent) {
        return new JobImpl(parent);
    }

    public static /* synthetic */ CompletableJob Job$default(Job job, int n, Object object) {
        if ((n & 1) != 0) {
            job = null;
        }
        return JobKt.Job(job);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    @JvmName(name="Job")
    @NotNull
    public static final /* synthetic */ Job Job(@Nullable Job parent) {
        return JobKt.Job(parent);
    }

    public static /* synthetic */ Job Job$default(Job job, int n, Object object) {
        if ((n & 1) != 0) {
            job = null;
        }
        return JobKt.Job(job);
    }

    @InternalCoroutinesApi
    @NotNull
    public static final DisposableHandle DisposableHandle(@NotNull Function0<Unit> block) {
        int $i$f$DisposableHandle = 0;
        return new DisposableHandle(block){
            final /* synthetic */ Function0 $block;

            public void dispose() {
                this.$block.invoke();
            }
            {
                this.$block = $captured_local_variable$0;
            }
        };
    }

    @NotNull
    public static final DisposableHandle disposeOnCompletion(@NotNull Job $this$disposeOnCompletion, @NotNull DisposableHandle handle) {
        CompletionHandlerBase $this$asHandler$iv = new DisposeOnCompletion($this$disposeOnCompletion, handle);
        boolean $i$f$getAsHandler = false;
        return $this$disposeOnCompletion.invokeOnCompletion($this$asHandler$iv);
    }

    @Nullable
    public static final Object cancelAndJoin(@NotNull Job $this$cancelAndJoin, @NotNull Continuation<? super Unit> $completion) {
        Job.DefaultImpls.cancel$default($this$cancelAndJoin, null, 1, null);
        Object object = $this$cancelAndJoin.join($completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final void cancelChildren(@NotNull Job $this$cancelChildren, @Nullable CancellationException cause) {
        Sequence<Job> $this$forEach$iv = $this$cancelChildren.getChildren();
        boolean $i$f$forEach = false;
        Iterator<Job> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            Job element$iv;
            Job it = element$iv = iterator2.next();
            boolean bl = false;
            it.cancel(cause);
        }
    }

    public static /* synthetic */ void cancelChildren$default(Job job, CancellationException cancellationException, int n, Object object) {
        if ((n & 1) != 0) {
            cancellationException = null;
        }
        JobKt.cancelChildren(job, cancellationException);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(@NotNull Job $this$cancelChildren) {
        JobKt.cancelChildren($this$cancelChildren, null);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(@NotNull Job $this$cancelChildren, @Nullable Throwable cause) {
        Sequence<Job> $this$forEach$iv = $this$cancelChildren.getChildren();
        boolean $i$f$forEach = false;
        Iterator<Job> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            Job element$iv;
            Job it = element$iv = iterator2.next();
            boolean bl = false;
            Job job = it;
            if (!(job instanceof JobSupport)) {
                job = null;
            }
            JobSupport jobSupport = (JobSupport)job;
            if (jobSupport == null) continue;
            jobSupport.cancelInternal(JobKt__JobKt.orCancellation$JobKt__JobKt(cause, $this$cancelChildren));
        }
    }

    public static /* synthetic */ void cancelChildren$default(Job job, Throwable throwable, int n, Object object) {
        if ((n & 1) != 0) {
            throwable = null;
        }
        JobKt.cancelChildren(job, throwable);
    }

    public static final boolean isActive(@NotNull CoroutineContext $this$isActive) {
        Job job = (Job)$this$isActive.get(Job.Key);
        return job != null && job.isActive();
    }

    public static final void cancel(@NotNull CoroutineContext $this$cancel, @Nullable CancellationException cause) {
        block0: {
            Job job = (Job)$this$cancel.get(Job.Key);
            if (job == null) break block0;
            job.cancel(cause);
        }
    }

    public static /* synthetic */ void cancel$default(CoroutineContext coroutineContext, CancellationException cancellationException, int n, Object object) {
        if ((n & 1) != 0) {
            cancellationException = null;
        }
        JobKt.cancel(coroutineContext, cancellationException);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancel(@NotNull CoroutineContext $this$cancel) {
        JobKt.cancel($this$cancel, null);
    }

    public static final void ensureActive(@NotNull Job $this$ensureActive) {
        if (!$this$ensureActive.isActive()) {
            throw (Throwable)$this$ensureActive.getCancellationException();
        }
    }

    public static final void ensureActive(@NotNull CoroutineContext $this$ensureActive) {
        block0: {
            Job job = (Job)$this$ensureActive.get(Job.Key);
            if (job == null) break block0;
            JobKt.ensureActive(job);
        }
    }

    public static final void cancel(@NotNull Job $this$cancel, @NotNull String message, @Nullable Throwable cause) {
        $this$cancel.cancel(ExceptionsKt.CancellationException(message, cause));
    }

    public static /* synthetic */ void cancel$default(Job job, String string, Throwable throwable, int n, Object object) {
        if ((n & 2) != 0) {
            throwable = null;
        }
        JobKt.cancel(job, string, throwable);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ boolean cancel(@NotNull CoroutineContext $this$cancel, @Nullable Throwable cause) {
        Object e = $this$cancel.get(Job.Key);
        if (!(e instanceof JobSupport)) {
            e = null;
        }
        JobSupport jobSupport = (JobSupport)e;
        if (jobSupport == null) {
            return false;
        }
        JobSupport job = jobSupport;
        job.cancelInternal(JobKt__JobKt.orCancellation$JobKt__JobKt(cause, job));
        return true;
    }

    public static /* synthetic */ boolean cancel$default(CoroutineContext coroutineContext, Throwable throwable, int n, Object object) {
        if ((n & 1) != 0) {
            throwable = null;
        }
        return JobKt.cancel(coroutineContext, throwable);
    }

    public static final void cancelChildren(@NotNull CoroutineContext $this$cancelChildren, @Nullable CancellationException cause) {
        Object object = (Job)$this$cancelChildren.get(Job.Key);
        if (object != null && (object = object.getChildren()) != null) {
            Object $this$forEach$iv = object;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv.iterator();
            while (iterator2.hasNext()) {
                Object element$iv = iterator2.next();
                Job it = (Job)element$iv;
                boolean bl = false;
                it.cancel(cause);
            }
        }
    }

    public static /* synthetic */ void cancelChildren$default(CoroutineContext coroutineContext, CancellationException cancellationException, int n, Object object) {
        if ((n & 1) != 0) {
            cancellationException = null;
        }
        JobKt.cancelChildren(coroutineContext, cancellationException);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(@NotNull CoroutineContext $this$cancelChildren) {
        JobKt.cancelChildren($this$cancelChildren, null);
    }

    @NotNull
    public static final Job getJob(@NotNull CoroutineContext $this$job) {
        Job job = (Job)$this$job.get(Job.Key);
        if (job == null) {
            String string = "Current context doesn't contain Job in it: " + $this$job;
            boolean bl = false;
            throw (Throwable)new IllegalStateException(string.toString());
        }
        return job;
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(@NotNull CoroutineContext $this$cancelChildren, @Nullable Throwable cause) {
        Job job = (Job)$this$cancelChildren.get(Job.Key);
        if (job == null) {
            return;
        }
        Job job2 = job;
        Sequence<Job> $this$forEach$iv = job2.getChildren();
        boolean $i$f$forEach = false;
        Iterator<Job> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            Job element$iv;
            Job it = element$iv = iterator2.next();
            boolean bl = false;
            Job job3 = it;
            if (!(job3 instanceof JobSupport)) {
                job3 = null;
            }
            JobSupport jobSupport = (JobSupport)job3;
            if (jobSupport == null) continue;
            jobSupport.cancelInternal(JobKt__JobKt.orCancellation$JobKt__JobKt(cause, job2));
        }
    }

    public static /* synthetic */ void cancelChildren$default(CoroutineContext coroutineContext, Throwable throwable, int n, Object object) {
        if ((n & 1) != 0) {
            throwable = null;
        }
        JobKt.cancelChildren(coroutineContext, throwable);
    }

    private static final Throwable orCancellation$JobKt__JobKt(Throwable $this$orCancellation, Job job) {
        Throwable throwable = $this$orCancellation;
        if (throwable == null) {
            throwable = new JobCancellationException("Job was cancelled", null, job);
        }
        return throwable;
    }
}

