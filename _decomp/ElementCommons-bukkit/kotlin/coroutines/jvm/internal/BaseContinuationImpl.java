// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.coroutines.jvm.internal;

import kotlin.Unit;
import kotlin.ResultKt;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.SinceKotlin;
import kotlin.Metadata;
import java.io.Serializable;
import kotlin.coroutines.Continuation;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\rH$¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000bH\u0014J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b" }, d2 = { "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Ljava/io/Serializable;", "completion", "<init>", "(Lkotlin/coroutines/Continuation;)V", "getCompletion", "()Lkotlin/coroutines/Continuation;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "create", "value", "toString", "", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public abstract class BaseContinuationImpl implements Continuation<Object>, CoroutineStackFrame, Serializable
{
    @Nullable
    private final Continuation<Object> completion;
    
    public BaseContinuationImpl(@Nullable final Continuation<Object> completion) {
        this.completion = completion;
    }
    
    @Nullable
    public final Continuation<Object> getCompletion() {
        return this.completion;
    }
    
    @Override
    public final void resumeWith(@NotNull final Object result) {
        Object current = null;
        current = this;
        Object param = null;
        param = result;
        Continuation completion;
        Object outcome2;
        while (true) {
            DebugProbesKt.probeCoroutineResumed((Continuation<?>)current);
            final BaseContinuationImpl $this$resumeWith_u24lambda_u240 = (BaseContinuationImpl)current;
            final int n = 0;
            final Continuation<Object> completion2 = $this$resumeWith_u24lambda_u240.completion;
            Intrinsics.checkNotNull(completion2);
            completion = completion2;
            Object o;
            try {
                final Object outcome = $this$resumeWith_u24lambda_u240.invokeSuspend(param);
                if (outcome == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                final Result.Companion companion = Result.Companion;
                o = Result.constructor-impl(outcome);
            }
            catch (final Throwable exception) {
                final Result.Companion companion2 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception));
            }
            outcome2 = o;
            $this$resumeWith_u24lambda_u240.releaseIntercepted();
            if (!(completion instanceof BaseContinuationImpl)) {
                break;
            }
            current = completion;
            param = outcome2;
        }
        completion.resumeWith(outcome2);
    }
    
    @Nullable
    protected abstract Object invokeSuspend(@NotNull final Object p0);
    
    protected void releaseIntercepted() {
    }
    
    @NotNull
    public Continuation<Unit> create(@NotNull final Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }
    
    @NotNull
    public Continuation<Unit> create(@Nullable final Object value, @NotNull final Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder().append("Continuation at ");
        final StackTraceElement stackTraceElement = this.getStackTraceElement();
        return append.append((stackTraceElement != null) ? stackTraceElement : ((Serializable)this.getClass().getName())).toString();
    }
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        final Continuation<Object> completion = this.completion;
        return (completion instanceof CoroutineStackFrame) ? completion : null;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return DebugMetadataKt.getStackTraceElement(this);
    }
}
