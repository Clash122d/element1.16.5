// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.ContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\u001c\b\u0004\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0083\b¢\u0006\u0002\b\b\u001a'\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0002¢\u0006\u0002\b\n\u001aA\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007¢\u0006\u0002\u0010\f\u001aZ\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0003*#\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u0002H\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007\u001a>\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0003*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\b¢\u0006\u0002\u0010\u0014\u001aW\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0003*#\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u0002H\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\b¢\u0006\u0002\u0010\u0015\u001ak\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0016\"\u0004\b\u0002\u0010\u0003*)\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0017¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u0002H\r2\u0006\u0010\u0018\u001a\u0002H\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0081\b¢\u0006\u0002\u0010\u0019\u001a=\u0010\u001a\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0003*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001aV\u0010\u001a\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0003*#\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u0002H\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0001¢\u0006\u0002\u0010\u0015\u001aj\u0010\u001a\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0016\"\u0004\b\u0002\u0010\u0003*)\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0017¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u0002H\r2\u0006\u0010\u0018\u001a\u0002H\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0001¢\u0006\u0002\u0010\u0019¨\u0006\u001b" }, d2 = { "createCoroutineFromSuspendFunction", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "T", "completion", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt", "createSimpleCoroutineForSuspendFunction", "createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt", "createCoroutineUnintercepted", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "intercepted", "startCoroutineUninterceptedOrReturn", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "param", "(Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wrapWithContinuationImpl", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt")
@SourceDebugExtension({ "SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n204#1,4:270\n225#1:274\n204#1,4:275\n225#1:279\n*S KotlinDebug\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n130#1:270,4\n130#1:274\n165#1:275,4\n165#1:279\n*E\n" })
class IntrinsicsKt__IntrinsicsJvmKt
{
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <T> Object startCoroutineUninterceptedOrReturn(final Function1<? super Continuation<? super T>, ?> $this$startCoroutineUninterceptedOrReturn, final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$startCoroutineUninterceptedOrReturn, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return ($this$startCoroutineUninterceptedOrReturn instanceof BaseContinuationImpl) ? ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUninterceptedOrReturn, 1)).invoke(completion) : wrapWithContinuationImpl((Function1<? super Continuation<? super Object>, ?>)$this$startCoroutineUninterceptedOrReturn, (Continuation<? super Object>)completion);
    }
    
    @PublishedApi
    @Nullable
    public static final <T> Object wrapWithContinuationImpl(@NotNull final Function1<? super Continuation<? super T>, ?> $this$wrapWithContinuationImpl, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$wrapWithContinuationImpl, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        final Continuation newCompletion = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion));
        return ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$wrapWithContinuationImpl, 1)).invoke(newCompletion);
    }
    
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <R, T> Object startCoroutineUninterceptedOrReturn(final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineUninterceptedOrReturn, final R receiver, final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$startCoroutineUninterceptedOrReturn, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return ($this$startCoroutineUninterceptedOrReturn instanceof BaseContinuationImpl) ? ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUninterceptedOrReturn, 2)).invoke(receiver, completion) : wrapWithContinuationImpl((Function2<? super Object, ? super Continuation<? super Object>, ?>)$this$startCoroutineUninterceptedOrReturn, (Object)receiver, (Continuation<? super Object>)completion);
    }
    
    @PublishedApi
    @Nullable
    public static final <R, T> Object wrapWithContinuationImpl(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$wrapWithContinuationImpl, final R receiver, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$wrapWithContinuationImpl, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        final Continuation newCompletion = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion));
        return ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$wrapWithContinuationImpl, 2)).invoke(receiver, newCompletion);
    }
    
    @InlineOnly
    private static final <R, P, T> Object startCoroutineUninterceptedOrReturn(final Function3<? super R, ? super P, ? super Continuation<? super T>, ?> $this$startCoroutineUninterceptedOrReturn, final R receiver, final P param, final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$startCoroutineUninterceptedOrReturn, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return ($this$startCoroutineUninterceptedOrReturn instanceof BaseContinuationImpl) ? ((Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUninterceptedOrReturn, 3)).invoke(receiver, param, completion) : wrapWithContinuationImpl((Function3<? super Object, ? super Object, ? super Continuation<? super Object>, ?>)$this$startCoroutineUninterceptedOrReturn, (Object)receiver, (Object)param, (Continuation<? super Object>)completion);
    }
    
    @PublishedApi
    @Nullable
    public static final <R, P, T> Object wrapWithContinuationImpl(@NotNull final Function3<? super R, ? super P, ? super Continuation<? super T>, ?> $this$wrapWithContinuationImpl, final R receiver, final P param, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$wrapWithContinuationImpl, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        final Continuation newCompletion = createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion));
        return ((Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$wrapWithContinuationImpl, 3)).invoke(receiver, param, newCompletion);
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final <T> Continuation<Unit> createCoroutineUnintercepted(@NotNull final Function1<? super Continuation<? super T>, ?> $this$createCoroutineUnintercepted, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$createCoroutineUnintercepted, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        final Continuation probeCompletion = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Continuation<Unit> create;
        if ($this$createCoroutineUnintercepted instanceof BaseContinuationImpl) {
            create = ((BaseContinuationImpl)$this$createCoroutineUnintercepted).create(probeCompletion);
        }
        else {
            final int $i$f$createCoroutineFromSuspendFunction = 0;
            final CoroutineContext context$iv = probeCompletion.getContext();
            create = (Continuation<Unit>)((context$iv == EmptyCoroutineContext.INSTANCE) ? new RestrictedContinuationImpl(probeCompletion, $this$createCoroutineUnintercepted) {
                private int label;
                
                @Override
                protected Object invokeSuspend(final Object result) {
                    return switch (this.label) {
                        case 0 -> {
                            this.label = 1;
                            ResultKt.throwOnFailure(result);
                            final Continuation it = this;
                            final int n = 0;
                            Intrinsics.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                            yield ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(it);
                        }
                        case 1 -> {
                            this.label = 2;
                            ResultKt.throwOnFailure(result);
                            yield result;
                        }
                        default -> throw new IllegalStateException("This coroutine had already completed".toString());
                    };
                }
            } : ((Continuation<Unit>)new ContinuationImpl(probeCompletion, context$iv, $this$createCoroutineUnintercepted) {
                private int label;
                
                @Override
                protected Object invokeSuspend(final Object result) {
                    return switch (this.label) {
                        case 0 -> {
                            this.label = 1;
                            ResultKt.throwOnFailure(result);
                            final Continuation it = this;
                            final int n = 0;
                            Intrinsics.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                            yield ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(it);
                        }
                        case 1 -> {
                            this.label = 2;
                            ResultKt.throwOnFailure(result);
                            yield result;
                        }
                        default -> throw new IllegalStateException("This coroutine had already completed".toString());
                    };
                }
            }));
        }
        return create;
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final <R, T> Continuation<Unit> createCoroutineUnintercepted(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$createCoroutineUnintercepted, final R receiver, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkNotNullParameter($this$createCoroutineUnintercepted, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        final Continuation probeCompletion = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Continuation<Unit> create;
        if ($this$createCoroutineUnintercepted instanceof BaseContinuationImpl) {
            create = ((BaseContinuationImpl)$this$createCoroutineUnintercepted).create(receiver, probeCompletion);
        }
        else {
            final int $i$f$createCoroutineFromSuspendFunction = 0;
            final CoroutineContext context$iv = probeCompletion.getContext();
            create = (Continuation<Unit>)((context$iv == EmptyCoroutineContext.INSTANCE) ? new RestrictedContinuationImpl(probeCompletion, $this$createCoroutineUnintercepted, receiver) {
                private int label;
                
                @Override
                protected Object invokeSuspend(final Object result) {
                    return switch (this.label) {
                        case 0 -> {
                            this.label = 1;
                            ResultKt.throwOnFailure(result);
                            final Continuation it = this;
                            final int n = 0;
                            Intrinsics.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                            yield ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, it);
                        }
                        case 1 -> {
                            this.label = 2;
                            ResultKt.throwOnFailure(result);
                            yield result;
                        }
                        default -> throw new IllegalStateException("This coroutine had already completed".toString());
                    };
                }
            } : ((Continuation<Unit>)new ContinuationImpl(probeCompletion, context$iv, $this$createCoroutineUnintercepted, receiver) {
                private int label;
                
                @Override
                protected Object invokeSuspend(final Object result) {
                    return switch (this.label) {
                        case 0 -> {
                            this.label = 1;
                            ResultKt.throwOnFailure(result);
                            final Continuation it = this;
                            final int n = 0;
                            Intrinsics.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                            yield ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, it);
                        }
                        case 1 -> {
                            this.label = 2;
                            ResultKt.throwOnFailure(result);
                            yield result;
                        }
                        default -> throw new IllegalStateException("This coroutine had already completed".toString());
                    };
                }
            }));
        }
        return create;
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final <T> Continuation<T> intercepted(@NotNull final Continuation<? super T> $this$intercepted) {
        Intrinsics.checkNotNullParameter($this$intercepted, "<this>");
        final ContinuationImpl continuationImpl = ($this$intercepted instanceof ContinuationImpl) ? ((ContinuationImpl)$this$intercepted) : null;
        Continuation<Object> intercepted;
        if (continuationImpl == null || (intercepted = continuationImpl.intercepted()) == null) {
            intercepted = (Continuation<Object>)$this$intercepted;
        }
        return (Continuation<T>)intercepted;
    }
    
    @SinceKotlin(version = "1.3")
    private static final <T> Continuation<Unit> createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(final Continuation<? super T> completion, final Function1<? super Continuation<? super T>, ?> block) {
        final int $i$f$createCoroutineFromSuspendFunction = 0;
        final CoroutineContext context = completion.getContext();
        return (Continuation<Unit>)((context == EmptyCoroutineContext.INSTANCE) ? new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1((Continuation)completion, (Function1)block) : ((Continuation)new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2((Continuation)completion, context, (Function1)block)));
    }
    
    private static final <T> Continuation<T> createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(final Continuation<? super T> completion) {
        final CoroutineContext context = completion.getContext();
        return (Continuation<T>)((context == EmptyCoroutineContext.INSTANCE) ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1((Continuation)completion) : ((Continuation)new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2((Continuation)completion, context)));
    }
    
    public IntrinsicsKt__IntrinsicsJvmKt() {
    }
}
