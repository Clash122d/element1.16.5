// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.ContinuationImpl;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u00032\u00020\u0004B\u001b\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001bJ%\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001cH\u0002J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\"\u0010$\u001a\u0004\u0018\u00010\u001c2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0&H\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0010H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/ContinuationImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "collector", "collectContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "collectContextSize", "", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "lastEmissionContext", "checkContext", "currentContext", "previousContext", "value", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "uCont", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)Ljava/lang/Object;", "exceptionTransparencyViolated", "exception", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/DownstreamExceptionElement;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "invokeSuspend", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SafeCollector<T> extends ContinuationImpl implements FlowCollector<T>, CoroutineStackFrame
{
    @JvmField
    public final int collectContextSize;
    private CoroutineContext lastEmissionContext;
    private Continuation<? super Unit> completion;
    @JvmField
    @NotNull
    public final FlowCollector<T> collector;
    @JvmField
    @NotNull
    public final CoroutineContext collectContext;
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        Continuation<? super Unit> completion;
        if (!((completion = this.completion) instanceof CoroutineStackFrame)) {
            completion = null;
        }
        return (CoroutineStackFrame)completion;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        final Continuation<? super Unit> completion = this.completion;
        CoroutineContext context;
        if (completion == null || (context = completion.getContext()) == null) {
            context = EmptyCoroutineContext.INSTANCE;
        }
        return context;
    }
    
    @Nullable
    public Object invokeSuspend(@NotNull final Object result) {
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl(result);
        if (exceptionOrNull-impl != null) {
            final Throwable it = exceptionOrNull-impl;
            final int n = 0;
            this.lastEmissionContext = new DownstreamExceptionElement(it);
        }
        final Continuation<? super Unit> completion = this.completion;
        if (completion != null) {
            completion.resumeWith(result);
        }
        return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }
    
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
    
    @Nullable
    @Override
    public Object emit(final T value, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        Object emit;
        try {
            emit = this.emit(uCont, value);
        }
        catch (final Throwable e) {
            this.lastEmissionContext = new DownstreamExceptionElement(e);
            throw e;
        }
        final Object o = emit;
        if (o == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (o == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return o;
        }
        return Unit.INSTANCE;
    }
    
    private final Object emit(final Continuation<? super Unit> uCont, final T value) {
        final CoroutineContext currentContext = uCont.getContext();
        JobKt.ensureActive(currentContext);
        final CoroutineContext previousContext = this.lastEmissionContext;
        if (previousContext != currentContext) {
            this.checkContext(currentContext, previousContext, value);
        }
        this.completion = uCont;
        final Function3 access$getEmitFun$p = SafeCollectorKt.access$getEmitFun$p();
        final FlowCollector<T> collector = this.collector;
        if (collector == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        }
        if (this == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        }
        return access$getEmitFun$p.invoke(collector, value, this);
    }
    
    private final void checkContext(final CoroutineContext currentContext, final CoroutineContext previousContext, final T value) {
        if (previousContext instanceof DownstreamExceptionElement) {
            this.exceptionTransparencyViolated((DownstreamExceptionElement)previousContext, value);
        }
        SafeCollector_commonKt.checkContext(this, currentContext);
        this.lastEmissionContext = currentContext;
    }
    
    private final void exceptionTransparencyViolated(final DownstreamExceptionElement exception, final Object value) {
        throw new IllegalStateException(StringsKt__IndentKt.trimIndent("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }
    
    public SafeCollector(@NotNull final FlowCollector<? super T> collector, @NotNull final CoroutineContext collectContext) {
        super(NoOpContinuation.INSTANCE, EmptyCoroutineContext.INSTANCE);
        this.collector = (FlowCollector<T>)collector;
        this.collectContext = collectContext;
        this.collectContextSize = this.collectContext.fold(0, (Function2<? super Integer, ? super CoroutineContext.Element, ? extends Integer>)SafeCollector$collectContextSize.SafeCollector$collectContextSize$1.INSTANCE).intValue();
    }
}
