// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.ChannelFlow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProducerScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BU\u0012-\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R:\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tX\u0082\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CallbackFlowBuilder;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/ChannelFlowBuilder;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;", "collectTo", "scope", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class CallbackFlowBuilder<T> extends ChannelFlowBuilder<T>
{
    private final Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> block;
    
    @Nullable
    @Override
    protected Object collectTo(@NotNull ProducerScope<? super T> scope, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1) {
                final CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$completion;
                if ((callbackFlowBuilder$collectTo$1.label & Integer.MIN_VALUE) != 0x0) {
                    final CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$2 = callbackFlowBuilder$collectTo$1;
                    callbackFlowBuilder$collectTo$2.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1(this, (Continuation)$completion);
        }
        final Object $result = ((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final CallbackFlowBuilder callbackFlowBuilder = this;
                final ProducerScope producerScope = scope;
                final Continuation $completion2 = $continuation;
                ((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).L$0 = this;
                ((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).L$1 = scope;
                ((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).label = 1;
                if (callbackFlowBuilder.collectTo(producerScope, $completion2) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                scope = (ProducerScope)((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).L$1;
                this = (CallbackFlowBuilder)((CallbackFlowBuilder$collectTo.CallbackFlowBuilder$collectTo$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        if (!scope.isClosedForSend()) {
            throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        }
        return Unit.INSTANCE;
    }
    
    @NotNull
    @Override
    protected ChannelFlow<T> create(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return new CallbackFlowBuilder(this.block, context, capacity, onBufferOverflow);
    }
    
    public CallbackFlowBuilder(@NotNull final Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?> block, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        super(block, context, capacity, onBufferOverflow);
        this.block = (Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>)block;
    }
}
