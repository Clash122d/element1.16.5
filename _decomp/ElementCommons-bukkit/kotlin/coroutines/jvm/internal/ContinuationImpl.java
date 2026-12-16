// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.ContinuationInterceptor;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", "", "_context", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "(Lkotlin/coroutines/Continuation;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", "", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
@SourceDebugExtension({ "SMAP\nContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContinuationImpl.kt\nkotlin/coroutines/jvm/internal/ContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n" })
public abstract class ContinuationImpl extends BaseContinuationImpl
{
    @Nullable
    private final CoroutineContext _context;
    @Nullable
    private transient Continuation<Object> intercepted;
    
    public ContinuationImpl(@Nullable final Continuation<Object> completion, @Nullable final CoroutineContext _context) {
        super(completion);
        this._context = _context;
    }
    
    public ContinuationImpl(@Nullable final Continuation<Object> completion) {
        this(completion, (completion != null) ? completion.getContext() : null);
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        final CoroutineContext context = this._context;
        Intrinsics.checkNotNull(context);
        return context;
    }
    
    @NotNull
    public final Continuation<Object> intercepted() {
        Continuation<Object> intercepted;
        if ((intercepted = this.intercepted) == null) {
            final ContinuationInterceptor continuationInterceptor = this.getContext().get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key);
            Continuation<Object> interceptContinuation;
            if (continuationInterceptor == null || (interceptContinuation = continuationInterceptor.interceptContinuation(this)) == null) {
                interceptContinuation = this;
            }
            final Continuation it;
            final Continuation continuation = it = interceptContinuation;
            final int n = 0;
            this.intercepted = it;
            intercepted = continuation;
        }
        return intercepted;
    }
    
    @Override
    protected void releaseIntercepted() {
        final Continuation intercepted = this.intercepted;
        if (intercepted != null && intercepted != this) {
            final CoroutineContext.Element value = this.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)ContinuationInterceptor.Key);
            Intrinsics.checkNotNull(value);
            ((ContinuationInterceptor)value).releaseInterceptedContinuation(intercepted);
        }
        this.intercepted = CompletedContinuation.INSTANCE;
    }
}
