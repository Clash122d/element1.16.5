// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\t\u0012\u0004\u0012\u00028\u00000\u008a\u00012\t\u0012\u0004\u0012\u00028\u00000\u008b\u00012\u00060rj\u0002`sB\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0012\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0018J\u001e\u0010\u001b\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u001e\u001a\u00020\u00112!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u00142\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0018J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010.\u001a\u00020\u0011H\u0000¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u001b\u0010:\u001a\u0004\u0018\u00010\u000f2\b\u00107\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b8\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\n\u0018\u00010=j\u0004\u0018\u0001`>H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u00107\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020\u0011H\u0016¢\u0006\u0004\bD\u0010-J8\u0010E\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u0017H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u001fH\u0002¢\u0006\u0004\bG\u0010(J8\u0010H\u001a\u00020\r2'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u0017H\u0002¢\u0006\u0004\bH\u0010IJB\u0010J\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u00172\b\u00107\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0014¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020\u001fH\u0001¢\u0006\u0004\bR\u0010(J<\u0010T\u001a\u00020\u00112\u0006\u0010S\u001a\u00028\u00002#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0016¢\u0006\u0004\bT\u0010UJH\u0010V\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042%\b\u0002\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0002¢\u0006\u0004\bV\u0010WJ \u0010Z\u001a\u00020\u00112\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000XH\u0016\u00f8\u0001\u0000¢\u0006\u0004\bZ\u0010+JZ\u0010]\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020[2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0011H\u0002¢\u0006\u0004\b_\u0010-J\u0011\u0010a\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b`\u0010<J\u000f\u0010b\u001a\u00020LH\u0016¢\u0006\u0004\bb\u0010NJ\u000f\u0010c\u001a\u00020\u001fH\u0002¢\u0006\u0004\bc\u0010(J#\u0010c\u001a\u0004\u0018\u00010\b2\u0006\u0010S\u001a\u00028\u00002\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bc\u0010dJH\u0010c\u001a\u0004\u0018\u00010\b2\u0006\u0010S\u001a\u00028\u00002\b\u0010\\\u001a\u0004\u0018\u00010\b2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0016¢\u0006\u0004\bc\u0010eJJ\u0010g\u001a\u0004\u0018\u00010f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\\\u001a\u0004\u0018\u00010\b2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0002¢\u0006\u0004\bg\u0010hJ\u0019\u0010j\u001a\u0004\u0018\u00010\b2\u0006\u0010i\u001a\u00020\u000fH\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u001fH\u0002¢\u0006\u0004\bl\u0010(J\u001b\u0010n\u001a\u00020\u0011*\u00020m2\u0006\u0010S\u001a\u00028\u0000H\u0016¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u00020\u0011*\u00020m2\u0006\u0010i\u001a\u00020\u000fH\u0016¢\u0006\u0004\bp\u0010qR\u001e\u0010v\u001a\n\u0018\u00010rj\u0004\u0018\u0001`s8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u001c\u0010x\u001a\u00020w8\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000@\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010|\u001a\u0004\b}\u0010~R\u0016\u0010\u007f\u001a\u00020\u001f8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010(R\u0018\u0010\u0080\u0001\u001a\u00020\u001f8V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010(R\u0018\u0010\u0081\u0001\u001a\u00020\u001f8V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010(R/\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010S\u001a\u0005\u0018\u00010\u0082\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u00107\u001a\u0004\u0018\u00010\b8@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0089\u0001" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "proposedUpdate", "", "alreadyResumedError", "(Ljava/lang/Object;)Ljava/lang/Void;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandler;", "handler", "", "cause", "", "callCancelHandler", "(Lkotlinx/coroutines/CancelHandler;Ljava/lang/Throwable;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "block", "callCancelHandlerSafely", "(Lkotlin/jvm/functions/Function0;)V", "onCancellation", "callOnCancellation", "", "cancel", "(Ljava/lang/Throwable;)Z", "takenState", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "cancelLater", "checkCompleted", "()Z", "token", "completeResume", "(Ljava/lang/Object;)V", "detachChild$kotlinx_coroutines_core", "()V", "detachChild", "detachChildIfNonResuable", "mode", "dispatchResume", "(I)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "parent", "getContinuationCancellationCause", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "state", "getExceptionalResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "getExceptionalResult", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "initCancellability", "invokeOnCancellation", "(Lkotlin/jvm/functions/Function1;)V", "isReusable", "makeCancelHandler", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;", "multipleHandlersError", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "", "nameString", "()Ljava/lang/String;", "parentCancelled$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "parentCancelled", "resetStateReusable", "value", "resume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "resumeImpl", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "result", "resumeWith", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NotCompleted;", "idempotent", "resumedState", "(Lkotlinx/coroutines/NotCompleted;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;", "setupCancellation", "takeState$kotlinx_coroutines_core", "takeState", "toString", "tryResume", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "tryResumeImpl", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/Symbol;", "exception", "tryResumeWithException", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "trySuspend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "isCancelled", "isCompleted", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setParentHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;" })
@PublishedApi
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame
{
    @NotNull
    private final CoroutineContext context;
    private volatile int _decision;
    private static final AtomicIntegerFieldUpdater _decision$FU;
    private volatile Object _state;
    private static final AtomicReferenceFieldUpdater _state$FU;
    private volatile Object _parentHandle;
    @NotNull
    private final Continuation<T> delegate;
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.context;
    }
    
    private final DisposableHandle getParentHandle() {
        return (DisposableHandle)this._parentHandle;
    }
    
    private final void setParentHandle(final DisposableHandle value) {
        this._parentHandle = value;
    }
    
    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return this._state;
    }
    
    @Override
    public boolean isActive() {
        return this.getState$kotlinx_coroutines_core() instanceof NotCompleted;
    }
    
    @Override
    public boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof NotCompleted);
    }
    
    @Override
    public boolean isCancelled() {
        return this.getState$kotlinx_coroutines_core() instanceof CancelledContinuation;
    }
    
    @Override
    public void initCancellability() {
        this.setupCancellation();
    }
    
    private final boolean isReusable() {
        return this.delegate instanceof DispatchedContinuation && ((DispatchedContinuation)this.delegate).isReusable(this);
    }
    
    @JvmName(name = "resetStateReusable")
    public final boolean resetStateReusable() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.resumeMode != 2) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (this.getParentHandle() == NonDisposableHandle.INSTANCE) {
                throw new AssertionError();
            }
        }
        final Object state = this._state;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n3 = 0;
            if (state instanceof NotCompleted) {
                throw new AssertionError();
            }
        }
        if (state instanceof CompletedContinuation && ((CompletedContinuation)state).idempotentResume != null) {
            this.detachChild$kotlinx_coroutines_core();
            return false;
        }
        this._decision = 0;
        this._state = Active.INSTANCE;
        return true;
    }
    
    private final void setupCancellation() {
        if (this.checkCompleted()) {
            return;
        }
        if (this.getParentHandle() != null) {
            return;
        }
        final Job job = this.delegate.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null) {
            final Job job2;
            final Job parent = job2 = job;
            final boolean b = true;
            final boolean b2 = false;
            final CompletionHandlerBase $this$asHandler$iv = new ChildContinuation(parent, this);
            final int $i$f$getAsHandler = 0;
            final DisposableHandle handle = Job.DefaultImpls.invokeOnCompletion$default(job2, b, b2, $this$asHandler$iv, 2, null);
            this.setParentHandle(handle);
            if (this.isCompleted() && !this.isReusable()) {
                handle.dispose();
                this.setParentHandle(NonDisposableHandle.INSTANCE);
            }
        }
    }
    
    private final boolean checkCompleted() {
        final boolean completed = this.isCompleted();
        if (!DispatchedTaskKt.isReusableMode(this.resumeMode)) {
            return completed;
        }
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dispatchedContinuation = (DispatchedContinuation)delegate;
        if (dispatchedContinuation == null) {
            return completed;
        }
        final DispatchedContinuation dispatched = dispatchedContinuation;
        final Throwable checkPostponedCancellation = dispatched.checkPostponedCancellation(this);
        if (checkPostponedCancellation != null) {
            final Throwable cause = checkPostponedCancellation;
            if (!completed) {
                this.cancel(cause);
            }
            return true;
        }
        return completed;
    }
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof CoroutineStackFrame)) {
            delegate = null;
        }
        return (CoroutineStackFrame)delegate;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @Nullable
    @Override
    public Object takeState$kotlinx_coroutines_core() {
        return this.getState$kotlinx_coroutines_core();
    }
    
    @Override
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable final Object takenState, @NotNull final Throwable cause) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof NotCompleted) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (o instanceof CompletedExceptionally) {
                return;
            }
            if (o instanceof CompletedContinuation) {
                if (((CompletedContinuation)state).getCancelled()) {
                    final int n2 = 0;
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                final CompletedContinuation update = CompletedContinuation.copy$default((CompletedContinuation)state, null, null, null, null, cause, 15, null);
                if (CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                    ((CompletedContinuation)state).invokeHandlers(this, cause);
                    return;
                }
                continue;
            }
            else {
                if (CancellableContinuationImpl._state$FU.compareAndSet(this, state, new CompletedContinuation(state, null, null, null, cause, 14, null))) {
                    return;
                }
                continue;
            }
        }
    }
    
    private final boolean cancelLater(final Throwable cause) {
        if (!DispatchedTaskKt.isReusableMode(this.resumeMode)) {
            return false;
        }
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dispatchedContinuation = (DispatchedContinuation)delegate;
        if (dispatchedContinuation != null) {
            final DispatchedContinuation dispatched = dispatchedContinuation;
            return dispatched.postponeCancellation(cause);
        }
        return false;
    }
    
    @Override
    public boolean cancel(@Nullable final Throwable cause) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof NotCompleted)) {
                return false;
            }
            final CancelledContinuation update = new CancelledContinuation(this, cause, state instanceof CancelHandler);
            if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                continue;
            }
            Object o;
            if (!((o = state) instanceof CancelHandler)) {
                o = null;
            }
            final CancelHandler cancelHandler = (CancelHandler)o;
            if (cancelHandler != null) {
                final CancelHandler it = cancelHandler;
                final int n2 = 0;
                this.callCancelHandler(it, cause);
            }
            this.detachChildIfNonResuable();
            this.dispatchResume(this.resumeMode);
            return true;
        }
    }
    
    public final void parentCancelled$kotlinx_coroutines_core(@NotNull final Throwable cause) {
        if (this.cancelLater(cause)) {
            return;
        }
        this.cancel(cause);
        this.detachChildIfNonResuable();
    }
    
    private final void callCancelHandlerSafely(final Function0<Unit> block) {
        final int $i$f$callCancelHandlerSafely = 0;
        try {
            block.invoke();
        }
        catch (final Throwable ex) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, ex));
        }
    }
    
    private final void callCancelHandler(final Function1<? super Throwable, Unit> handler, final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* this_$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$callCancelHandlerSafely
        //     5: nop            
        //     6: iconst_0       
        //     7: istore          $i$a$-callCancelHandlerSafely-CancellableContinuationImpl$callCancelHandler$1
        //     9: aload_1         /* handler */
        //    10: astore          6
        //    12: aload_2         /* cause */
        //    13: astore          cause$iv
        //    15: iconst_0       
        //    16: istore          $i$f$invokeIt
        //    18: aload           $this$invokeIt$iv
        //    20: aload           cause$iv
        //    22: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    27: pop            
        //    28: nop            
        //    29: goto            73
        //    32: astore          ex$iv
        //    34: aload_3         /* this_$iv */
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    38: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException;
        //    41: dup            
        //    42: new             Ljava/lang/StringBuilder;
        //    45: dup            
        //    46: invokespecial   java/lang/StringBuilder.<init>:()V
        //    49: ldc_w           "Exception in invokeOnCancellation handler for "
        //    52: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    55: aload_3         /* this_$iv */
        //    56: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    59: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    62: aload           ex$iv
        //    64: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    67: checkcast       Ljava/lang/Throwable;
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineExceptionHandlerKt.handleCoroutineException:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V
        //    73: nop            
        //    74: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;Ljava/lang/Throwable;)V
        //    StackMapTable: 00 02 FF 00 20 00 05 07 00 02 07 01 07 07 00 CF 07 00 02 01 00 01 07 00 CF 28
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  5      29     32     73     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void callCancelHandler(@NotNull final CancelHandler handler, @Nullable final Throwable cause) {
        final CancellableContinuationImpl this_$iv = this;
        final int $i$f$callCancelHandlerSafely = 0;
        try {
            final int n = 0;
            handler.invoke(cause);
        }
        catch (final Throwable ex$iv) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this_$iv, ex$iv));
        }
    }
    
    public final void callOnCancellation(@NotNull final Function1<? super Throwable, Unit> onCancellation, @NotNull final Throwable cause) {
        try {
            onCancellation.invoke(cause);
        }
        catch (final Throwable ex) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, ex));
        }
    }
    
    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull final Job parent) {
        return parent.getCancellationException();
    }
    
    private final boolean trySuspend() {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (CancellableContinuationImpl._decision$FU.compareAndSet(this, 0, 1)) {
                        return true;
                    }
                    continue;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
        }
    }
    
    private final boolean tryResume() {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (CancellableContinuationImpl._decision$FU.compareAndSet(this, 0, 2)) {
                        return true;
                    }
                    continue;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
        }
    }
    
    @PublishedApi
    @Nullable
    public final Object getResult() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.setupCancellation:()V
        //     4: aload_0         /* this */
        //     5: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.trySuspend:()Z
        //     8: ifeq            15
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    14: areturn        
        //    15: aload_0         /* this */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    19: astore_1        /* state */
        //    20: aload_1         /* state */
        //    21: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    24: ifeq            69
        //    27: aload_1         /* state */
        //    28: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //    34: astore_2       
        //    35: aload_0         /* this */
        //    36: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    39: astore_3        /* continuation$iv */
        //    40: iconst_0       
        //    41: istore          $i$f$recoverStackTrace
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //    46: ifeq            56
        //    49: aload_3         /* continuation$iv */
        //    50: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //    53: ifne            60
        //    56: aload_2         /* exception$iv */
        //    57: goto            68
        //    60: aload_2         /* exception$iv */
        //    61: aload_3         /* continuation$iv */
        //    62: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //    65: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //    68: athrow         
        //    69: aload_0         /* this */
        //    70: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.resumeMode:I
        //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTaskKt.isCancellableMode:(I)Z
        //    76: ifeq            170
        //    79: aload_0         /* this */
        //    80: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    83: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.Key:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job$Key;
        //    86: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;
        //    89: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;
        //    94: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //    97: astore_2        /* job */
        //    98: aload_2         /* job */
        //    99: ifnull          170
        //   102: aload_2         /* job */
        //   103: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.isActive:()Z
        //   108: ifne            170
        //   111: aload_2         /* job */
        //   112: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   117: astore_3        /* cause */
        //   118: aload_0         /* this */
        //   119: aload_1         /* state */
        //   120: aload_3         /* cause */
        //   121: checkcast       Ljava/lang/Throwable;
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.cancelCompletedResult$kotlinx_coroutines_core:(Ljava/lang/Object;Ljava/lang/Throwable;)V
        //   127: aload_0         /* this */
        //   128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   131: astore          continuation$iv
        //   133: iconst_0       
        //   134: istore          $i$f$recoverStackTrace
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   139: ifeq            150
        //   142: aload           continuation$iv
        //   144: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   147: ifne            157
        //   150: aload_3         /* cause */
        //   151: checkcast       Ljava/lang/Throwable;
        //   154: goto            169
        //   157: aload_3         /* cause */
        //   158: checkcast       Ljava/lang/Throwable;
        //   161: aload           continuation$iv
        //   163: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   166: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   169: athrow         
        //   170: aload_0         /* this */
        //   171: aload_1         /* state */
        //   172: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getSuccessfulResult$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Object;
        //   175: areturn        
        //    StackMapTable: 00 09 0F FF 00 28 00 05 07 00 02 07 00 D9 07 00 CF 07 00 EE 01 00 00 03 47 07 00 CF F8 00 00 FF 00 50 00 06 07 00 02 07 00 D9 07 00 F2 07 01 CB 07 00 EE 01 00 00 06 4B 07 00 CF FF 00 00 00 02 07 00 02 07 00 D9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        resumeImpl$default(this, CompletionStateKt.toState(result, this), this.resumeMode, null, 4, null);
    }
    
    @Override
    public void resume(final T value, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        this.resumeImpl(value, this.resumeMode, onCancellation);
    }
    
    @Override
    public void invokeOnCancellation(@NotNull final Function1<? super Throwable, Unit> handler) {
        final CancelHandler cancelHandler = this.makeCancelHandler(handler);
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Active) {
                if (CancellableContinuationImpl._state$FU.compareAndSet(this, state, cancelHandler)) {
                    return;
                }
                continue;
            }
            else if (o instanceof CancelHandler) {
                this.multipleHandlersError(handler, state);
            }
            else {
                if (o instanceof CompletedExceptionally) {
                    if (!((CompletedExceptionally)state).makeHandled()) {
                        this.multipleHandlersError(handler, state);
                    }
                    if (state instanceof CancelledContinuation) {
                        Object o2;
                        if (!((o2 = state) instanceof CompletedExceptionally)) {
                            o2 = null;
                        }
                        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o2;
                        this.callCancelHandler(handler, (completedExceptionally != null) ? completedExceptionally.cause : null);
                    }
                    return;
                }
                if (o instanceof CompletedContinuation) {
                    if (((CompletedContinuation)state).cancelHandler != null) {
                        this.multipleHandlersError(handler, state);
                    }
                    if (cancelHandler instanceof BeforeResumeCancelHandler) {
                        return;
                    }
                    if (((CompletedContinuation)state).getCancelled()) {
                        this.callCancelHandler(handler, ((CompletedContinuation)state).cancelCause);
                        return;
                    }
                    final CompletedContinuation update = CompletedContinuation.copy$default((CompletedContinuation)state, null, cancelHandler, null, null, null, 29, null);
                    if (CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                        return;
                    }
                    continue;
                }
                else {
                    if (cancelHandler instanceof BeforeResumeCancelHandler) {
                        return;
                    }
                    final CompletedContinuation update = new CompletedContinuation(state, cancelHandler, null, null, null, 28, null);
                    if (CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private final void multipleHandlersError(final Function1<? super Throwable, Unit> handler, final Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }
    
    private final CancelHandler makeCancelHandler(final Function1<? super Throwable, Unit> handler) {
        return (CancelHandler)((handler instanceof CancelHandler) ? handler : ((CancelHandler)new InvokeOnCancel(handler)));
    }
    
    private final void dispatchResume(final int mode) {
        if (this.tryResume()) {
            return;
        }
        DispatchedTaskKt.dispatch((DispatchedTask<? super Object>)this, mode);
    }
    
    private final Object resumedState(final NotCompleted state, final Object proposedUpdate, final int resumeMode, final Function1<? super Throwable, Unit> onCancellation, final Object idempotent) {
        Object o;
        if (proposedUpdate instanceof CompletedExceptionally) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (idempotent != null) {
                    throw new AssertionError();
                }
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (onCancellation != null) {
                    throw new AssertionError();
                }
            }
            o = proposedUpdate;
        }
        else if (!DispatchedTaskKt.isCancellableMode(resumeMode) && idempotent == null) {
            o = proposedUpdate;
        }
        else if (onCancellation != null || (state instanceof CancelHandler && !(state instanceof BeforeResumeCancelHandler)) || idempotent != null) {
            final CompletedContinuation completedContinuation;
            o = completedContinuation;
            NotCompleted notCompleted = state;
            if (!(state instanceof CancelHandler)) {
                notCompleted = null;
            }
            completedContinuation = new CompletedContinuation(proposedUpdate, (CancelHandler)notCompleted, onCancellation, idempotent, null, 16, null);
        }
        else {
            o = proposedUpdate;
        }
        return o;
    }
    
    private final void resumeImpl(final Object proposedUpdate, final int resumeMode, final Function1<? super Throwable, Unit> onCancellation) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof NotCompleted) {
                final Object update = this.resumedState((NotCompleted)state, proposedUpdate, resumeMode, onCancellation, null);
                if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                    continue;
                }
                this.detachChildIfNonResuable();
                this.dispatchResume(resumeMode);
            }
            else {
                if (o instanceof CancelledContinuation && ((CancelledContinuation)state).makeResumed()) {
                    if (onCancellation != null) {
                        final Function1 it = onCancellation;
                        final int n2 = 0;
                        this.callOnCancellation(it, ((CancelledContinuation)state).cause);
                    }
                    return;
                }
                this.alreadyResumedError(proposedUpdate);
                throw new KotlinNothingValueException();
            }
        }
    }
    
    static /* synthetic */ void resumeImpl$default(final CancellableContinuationImpl cancellableContinuationImpl, final Object proposedUpdate, final int resumeMode, Function1 onCancellation, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((n & 0x4) != 0x0) {
            onCancellation = null;
        }
        cancellableContinuationImpl.resumeImpl(proposedUpdate, resumeMode, onCancellation);
    }
    
    private final Symbol tryResumeImpl(final Object proposedUpdate, final Object idempotent, final Function1<? super Throwable, Unit> onCancellation) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof NotCompleted) {
                final Object update = this.resumedState((NotCompleted)state, proposedUpdate, this.resumeMode, onCancellation, idempotent);
                if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                    continue;
                }
                this.detachChildIfNonResuable();
                return CancellableContinuationImplKt.RESUME_TOKEN;
            }
            else {
                if (o instanceof CompletedContinuation) {
                    Symbol resume_TOKEN;
                    if (idempotent != null && ((CompletedContinuation)state).idempotentResume == idempotent) {
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            final int n2 = 0;
                            if (!Intrinsics.areEqual(((CompletedContinuation)state).result, proposedUpdate)) {
                                throw new AssertionError();
                            }
                        }
                        resume_TOKEN = CancellableContinuationImplKt.RESUME_TOKEN;
                    }
                    else {
                        resume_TOKEN = null;
                    }
                    return resume_TOKEN;
                }
                return null;
            }
        }
    }
    
    private final Void alreadyResumedError(final Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }
    
    private final void detachChildIfNonResuable() {
        if (!this.isReusable()) {
            this.detachChild$kotlinx_coroutines_core();
        }
    }
    
    public final void detachChild$kotlinx_coroutines_core() {
        final DisposableHandle parentHandle;
        final DisposableHandle handle = parentHandle = this.getParentHandle();
        if (parentHandle != null) {
            parentHandle.dispose();
        }
        this.setParentHandle(NonDisposableHandle.INSTANCE);
    }
    
    @Nullable
    @Override
    public Object tryResume(final T value, @Nullable final Object idempotent) {
        return this.tryResumeImpl(value, idempotent, null);
    }
    
    @Nullable
    @Override
    public Object tryResume(final T value, @Nullable final Object idempotent, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        return this.tryResumeImpl(value, idempotent, onCancellation);
    }
    
    @Nullable
    @Override
    public Object tryResumeWithException(@NotNull final Throwable exception) {
        return this.tryResumeImpl(new CompletedExceptionally(exception, false, 2, null), null, null);
    }
    
    @Override
    public void completeResume(@NotNull final Object token) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                throw new AssertionError();
            }
        }
        this.dispatchResume(this.resumeMode);
    }
    
    @Override
    public void resumeUndispatched(@NotNull final CoroutineDispatcher $this$resumeUndispatched, final T value) {
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dispatchedContinuation;
        final DispatchedContinuation dc = dispatchedContinuation = (DispatchedContinuation)delegate;
        resumeImpl$default(this, value, (((dispatchedContinuation != null) ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatched) ? 4 : this.resumeMode, null, 4, null);
    }
    
    @Override
    public void resumeUndispatchedWithException(@NotNull final CoroutineDispatcher $this$resumeUndispatchedWithException, @NotNull final Throwable exception) {
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dc = (DispatchedContinuation)delegate;
        final CompletedExceptionally completedExceptionally = new CompletedExceptionally(exception, false, 2, null);
        final DispatchedContinuation dispatchedContinuation = dc;
        resumeImpl$default(this, completedExceptionally, (((dispatchedContinuation != null) ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatchedWithException) ? 4 : this.resumeMode, null, 4, null);
    }
    
    @Override
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable final Object state) {
        return (T)((state instanceof CompletedContinuation) ? ((CompletedContinuation)state).result : state);
    }
    
    @Nullable
    @Override
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable final Object state) {
        final Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(state);
        Throwable t;
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            final Throwable it = exceptionalResult$kotlinx_coroutines_core;
            final int n = 0;
            final Continuation continuation$iv = this.delegate;
            final int $i$f$recoverStackTrace = 0;
            t = ((!DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv instanceof CoroutineStackFrame)) ? it : StackTraceRecoveryKt.access$recoverFromStackFrame(it, (CoroutineStackFrame)continuation$iv));
        }
        else {
            t = null;
        }
        return t;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.nameString() + '(' + DebugStringsKt.toDebugString(this.delegate) + "){" + this.getState$kotlinx_coroutines_core() + "}@" + DebugStringsKt.getHexAddress(this);
    }
    
    @NotNull
    protected String nameString() {
        return "CancellableContinuation";
    }
    
    @NotNull
    @Override
    public final Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this.delegate;
    }
    
    public CancellableContinuationImpl(@NotNull final Continuation<? super T> delegate, final int resumeMode) {
        super(resumeMode);
        this.delegate = (Continuation<T>)delegate;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (resumeMode == -1) {
                throw new AssertionError();
            }
        }
        this.context = this.delegate.getContext();
        this._decision = 0;
        this._state = Active.INSTANCE;
        this._parentHandle = null;
    }
    
    static {
        _decision$FU = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decision");
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state");
    }
}
