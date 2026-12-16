// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineContextKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineStart;
import xyz.jpenilla.announcerplus.lib.kotlin.BuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ExperimentalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0087@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u009e\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2-\b\u0002\u0010\u0010\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011j\u0004\u0018\u0001`\u00162/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017¢\u0006\u0002\b\u001aH\u0007\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a¨\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2-\b\u0002\u0010\u0010\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011j\u0004\u0018\u0001`\u00162/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017¢\u0006\u0002\b\u001aH\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001e\u001ae\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017¢\u0006\u0002\b\u001aH\u0007\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 " }, d2 = { "awaitClose", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produce", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "start", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;", "onCompletion", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ProduceKt
{
    @ExperimentalCoroutinesApi
    @Nullable
    public static final Object awaitClose(@NotNull ProducerScope<?> $this$awaitClose, @NotNull Function0<Unit> block, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof ProduceKt$awaitClose.ProduceKt$awaitClose$1) {
                final ProduceKt$awaitClose.ProduceKt$awaitClose$1 produceKt$awaitClose$1 = (ProduceKt$awaitClose.ProduceKt$awaitClose$1)$completion;
                if ((produceKt$awaitClose$1.label & Integer.MIN_VALUE) != 0x0) {
                    final ProduceKt$awaitClose.ProduceKt$awaitClose$1 produceKt$awaitClose$2 = produceKt$awaitClose$1;
                    produceKt$awaitClose$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new ProduceKt$awaitClose.ProduceKt$awaitClose$1((Continuation)$completion);
        }
        final Object $result = ((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Label_0157: {
            switch (((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    if ((Job)$continuation.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)Job.Key) != $this$awaitClose) {
                        final int n = 0;
                        throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                    }
                    break Label_0157;
                }
                case 1: {
                    Label_0267: {
                        break Label_0267;
                        try {
                            final int $i$f$suspendCancellableCoroutine = 0;
                            ((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).L$0 = $this$awaitClose;
                            ((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).L$1 = block;
                            ((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).label = 1;
                            final Continuation uCont$iv = $continuation;
                            final int n2 = 0;
                            final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
                            cancellable$iv.initCancellability();
                            final CancellableContinuation cont = cancellable$iv;
                            final int n3 = 0;
                            $this$awaitClose.invokeOnClose(new Function1<Throwable, Unit>(cont) {
                                public final void invoke(@Nullable final Throwable it) {
                                    final Continuation continuation = this.$cont;
                                    final Unit instance = Unit.INSTANCE;
                                    final Continuation continuation2 = continuation;
                                    final Result.Companion companion = Result.Companion;
                                    continuation2.resumeWith(Result.constructor-impl(instance));
                                }
                            });
                            final Object result = cancellable$iv.getResult();
                            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                DebugProbesKt.probeCoroutineSuspended($continuation);
                            }
                            if (result == coroutine_SUSPENDED) {
                                return coroutine_SUSPENDED;
                            }
                            return Unit.INSTANCE;
                            block = (Function0)((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).L$1;
                            $this$awaitClose = (ProducerScope)((ProduceKt$awaitClose.ProduceKt$awaitClose$1)$continuation).L$0;
                            ResultKt.throwOnFailure($result);
                            return Unit.INSTANCE;
                        }
                        finally {
                            block.invoke();
                        }
                    }
                    return Unit.INSTANCE;
                }
                default: {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <E> ReceiveChannel<E> produce(@NotNull final CoroutineScope $this$produce, @NotNull final CoroutineContext context, final int capacity, @BuilderInference @NotNull final Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ?> block) {
        return produce($this$produce, context, capacity, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, (Function1<? super Throwable, Unit>)null, block);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final <E> ReceiveChannel<E> produce(@NotNull final CoroutineScope $this$produce, @NotNull final CoroutineContext context, final int capacity, @NotNull final CoroutineStart start, @Nullable final Function1<? super Throwable, Unit> onCompletion, @BuilderInference @NotNull final Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ?> block) {
        return produce($this$produce, context, capacity, BufferOverflow.SUSPEND, start, onCompletion, block);
    }
    
    @NotNull
    public static final <E> ReceiveChannel<E> produce(@NotNull final CoroutineScope $this$produce, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow, @NotNull final CoroutineStart start, @Nullable final Function1<? super Throwable, Unit> onCompletion, @BuilderInference @NotNull final Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ?> block) {
        final Channel channel = ChannelKt.Channel$default(capacity, onBufferOverflow, null, 4, null);
        final CoroutineContext newContext = CoroutineContextKt.newCoroutineContext($this$produce, context);
        final ProducerCoroutine coroutine = new ProducerCoroutine(newContext, channel);
        if (onCompletion != null) {
            coroutine.invokeOnCompletion(onCompletion);
        }
        coroutine.start(start, coroutine, block);
        return coroutine;
    }
}
