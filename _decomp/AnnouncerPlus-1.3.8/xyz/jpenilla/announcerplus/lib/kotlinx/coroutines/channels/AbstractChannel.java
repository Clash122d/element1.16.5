// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OnUndeliveredElementKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.Boxing;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.BeforeResumeCancelHandler;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListHead;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedList_commonKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancelHandlerBase;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0007PQRSTUVB'\u0012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J\u0016\u0010\u001b\u001a\u00020\u00062\u000e\u0010\u001c\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fJ\u0017\u0010 \u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0004J\u0016\u0010$\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0002J\u0016\u0010'\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0014JR\u0010(\u001a\u00020\n\"\u0004\b\u0001\u0010)2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H)0+2$\u0010,\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\n\u0012\b\u0012\u0004\u0012\u0002H)0/\u0012\u0006\u0012\u0004\u0018\u00010.0-2\u0006\u00100\u001a\u000201H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u00102J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0086\u0002J\u0010\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\nH\u0014J\b\u00107\u001a\u00020\u0006H\u0014J\b\u00108\u001a\u00020\u0006H\u0014J\r\u00109\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010:J\n\u0010;\u001a\u0004\u0018\u00010.H\u0014J\u0016\u0010<\u001a\u0004\u0018\u00010.2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030+H\u0014J\u0011\u0010%\u001a\u00028\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010=J\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\u0004\b?\u0010=J\u0013\u0010@\u001a\u0004\u0018\u00018\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010=J\u0019\u0010A\u001a\u0004\u0018\u00018\u00002\b\u0010B\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0002\u0010CJ\u001f\u0010D\u001a\u0002H)\"\u0004\b\u0001\u0010)2\u0006\u00100\u001a\u000201H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010EJR\u0010F\u001a\u00020\u0006\"\u0004\b\u0001\u0010)2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H)0+2\u0006\u00100\u001a\u0002012$\u0010,\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\n\u0012\b\u0012\u0004\u0012\u0002H)0/\u0012\u0006\u0012\u0004\u0018\u00010.0-H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010GJ \u0010H\u001a\u00020\u00062\n\u0010I\u001a\u0006\u0012\u0002\b\u00030J2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\u0010\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010LH\u0014JX\u0010M\u001a\u00020\u0006\"\u0004\b\u0001\u0010)* \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\n\u0012\b\u0012\u0004\u0012\u0002H)0/\u0012\u0006\u0012\u0004\u0018\u00010.0-2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H)0+2\u0006\u00100\u001a\u0002012\b\u0010N\u001a\u0004\u0018\u00010.H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010OR\u0014\u0010\t\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0012\u0010\u000e\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00138F\u00f8\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00138F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006W" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;", "onUndeliveredElement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlin/jvm/functions/Function1;)V", "hasReceiveOrClosed", "", "getHasReceiveOrClosed", "()Z", "isBufferAlwaysEmpty", "isBufferEmpty", "isClosedForReceive", "isEmpty", "isEmptyImpl", "onReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "cancelInternal", "cancelInternal$kotlinx_coroutines_core", "describeTryPoll", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "enqueueReceive", "receive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "enqueueReceiveInternal", "enqueueReceiveSelect", "R", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z", "iterator", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelIterator;", "onCancelIdempotent", "wasClosed", "onReceiveDequeued", "onReceiveEnqueued", "poll", "()Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrClosed-ZYPwvRU", "receiveOrNull", "receiveOrNullResult", "result", "(Ljava/lang/Object;)Ljava/lang/Object;", "receiveSuspend", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSelectReceiveMode", "(Lkotlinx/coroutines/selects/SelectInstance;ILkotlin/jvm/functions/Function2;)V", "removeReceiveOnCancel", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "takeFirstReceiveOrPeekClosed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;", "tryStartBlockUnintercepted", "value", "(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/selects/SelectInstance;ILjava/lang/Object;)V", "Itr", "ReceiveElement", "ReceiveElementWithUndeliveredHandler", "ReceiveHasNext", "ReceiveSelect", "RemoveReceiveOnCancel", "TryPollDesc", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class AbstractChannel<E> extends AbstractSendChannel<E> implements Channel<E>
{
    protected abstract boolean isBufferAlwaysEmpty();
    
    protected abstract boolean isBufferEmpty();
    
    @Nullable
    protected Object pollInternal() {
        while (true) {
            final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
            if (takeFirstSendOrPeekClosed == null) {
                return AbstractChannelKt.POLL_FAILED;
            }
            final Send send = takeFirstSendOrPeekClosed;
            final Symbol token = send.tryResumeSend(null);
            if (token != null) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                        throw new AssertionError();
                    }
                }
                send.completeResumeSend();
                return send.getPollResult();
            }
            send.undeliveredElement();
        }
    }
    
    @Nullable
    protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
        final TryPollDesc pollOp = this.describeTryPoll();
        final Object failure = select.performAtomicTrySelect(pollOp);
        if (failure != null) {
            return failure;
        }
        final Send send = (Send)((LockFreeLinkedListNode.RemoveFirstDesc)pollOp).getResult();
        send.completeResumeSend();
        return ((Send)((LockFreeLinkedListNode.RemoveFirstDesc)pollOp).getResult()).getPollResult();
    }
    
    protected final boolean getHasReceiveOrClosed() {
        return this.getQueue().getNextNode() instanceof ReceiveOrClosed;
    }
    
    @Override
    public boolean isClosedForReceive() {
        return this.getClosedForReceive() != null && this.isBufferEmpty();
    }
    
    @Override
    public boolean isEmpty() {
        return this.isEmptyImpl();
    }
    
    protected final boolean isEmptyImpl() {
        return !(this.getQueue().getNextNode() instanceof Send) && this.isBufferEmpty();
    }
    
    @Nullable
    @Override
    public final Object receive(@NotNull final Continuation<? super E> $completion) {
        final Object result = this.pollInternal();
        if (result != AbstractChannelKt.POLL_FAILED && !(result instanceof Closed)) {
            return result;
        }
        return this.receiveSuspend(0, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    final /* synthetic */  <R> Object receiveSuspend(final int receiveMode, @NotNull final Continuation<? super R> $completion) {
        final int $i$f$suspendCancellableCoroutineReusable = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont$iv));
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        ReceiveElement receiveElement;
        if (this.onUndeliveredElement == null) {
            final ReceiveElement receiveElement2;
            receiveElement = receiveElement2;
            final CancellableContinuation cont2 = cont;
            if (cont2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Any?>");
            }
            receiveElement2 = new ReceiveElement(cont2, receiveMode);
        }
        else {
            final CancellableContinuation cont3 = cont;
            if (cont3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Any?>");
            }
            receiveElement = (ReceiveElement)new ReceiveElementWithUndeliveredHandler(cont3, receiveMode, (Function1<? super Object, Unit>)this.onUndeliveredElement);
        }
        final ReceiveElement receive = receiveElement;
        while (true) {
            while (!this.enqueueReceive(receive)) {
                final Object result = this.pollInternal();
                if (result instanceof Closed) {
                    receive.resumeReceiveClosed((Closed)result);
                }
                else {
                    if (result == AbstractChannelKt.POLL_FAILED) {
                        continue;
                    }
                    cont.resume(receive.resumeValue(result), receive.resumeOnCancellationFun(result));
                }
                final Object result2 = cancellable$iv.getResult();
                if (result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended($completion);
                }
                return result2;
            }
            this.removeReceiveOnCancel(cont, receive);
            continue;
        }
    }
    
    protected boolean enqueueReceiveInternal(@NotNull final Receive<? super E> receive) {
        boolean b = false;
        Label_0187: {
            if (this.isBufferAlwaysEmpty()) {
                final LockFreeLinkedListNode this_$iv = this.getQueue();
                final int $i$f$addLastIfPrev = 0;
                while (true) {
                    final LockFreeLinkedListNode it;
                    final LockFreeLinkedListNode prev$iv = it = this_$iv.getPrevNode();
                    final int n = 0;
                    if (it instanceof Send) {
                        b = false;
                        break;
                    }
                    if (prev$iv.addNext(receive, this_$iv)) {
                        b = true;
                        break;
                    }
                }
            }
            else {
                final LockFreeLinkedListNode this_$iv = this.getQueue();
                final int $i$f$addLastIfPrevAndIf = 0;
                final LockFreeLinkedListNode this_$iv$iv = this_$iv;
                final int $i$f$makeCondAddOp = 0;
                final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(receive, receive, this) {
                    @Nullable
                    @Override
                    public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                        final int n = 0;
                        return this.this$0.isBufferEmpty() ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                    }
                };
                while (true) {
                    final LockFreeLinkedListNode it2;
                    final LockFreeLinkedListNode prev$iv = it2 = this_$iv.getPrevNode();
                    final int n2 = 0;
                    if (it2 instanceof Send) {
                        b = false;
                        break;
                    }
                    switch (prev$iv.tryCondAddNext(receive, this_$iv, condAdd$iv)) {
                        case 1: {
                            b = true;
                            break Label_0187;
                        }
                        case 2: {
                            b = false;
                            break Label_0187;
                        }
                        default: {
                            continue;
                        }
                    }
                }
            }
        }
        return b;
    }
    
    private final boolean enqueueReceive(final Receive<? super E> receive) {
        final boolean result = this.enqueueReceiveInternal(receive);
        final int n = 0;
        if (result) {
            this.onReceiveEnqueued();
        }
        return result;
    }
    
    @Nullable
    @Override
    public final Object receiveOrNull(@NotNull final Continuation<? super E> $completion) {
        final Object result = this.pollInternal();
        if (result != AbstractChannelKt.POLL_FAILED && !(result instanceof Closed)) {
            return result;
        }
        return this.receiveSuspend(1, (Continuation<? super Object>)$completion);
    }
    
    private final E receiveOrNullResult(final Object result) {
        if (!(result instanceof Closed)) {
            return (E)result;
        }
        if (((Closed)result).closeCause != null) {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).closeCause);
        }
        return null;
    }
    
    @Nullable
    @Override
    public final Object receiveOrClosed-ZYPwvRU(@NotNull final Continuation<? super ValueOrClosed<? extends E>> $completion) {
        final Continuation $continuation;
        Label_0052: {
            if ($completion instanceof AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1) {
                final AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1 abstractChannel$receiveOrClosed$1 = (AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$completion;
                if ((abstractChannel$receiveOrClosed$1.label & Integer.MIN_VALUE) != 0x0) {
                    final AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1 abstractChannel$receiveOrClosed$2 = abstractChannel$receiveOrClosed$1;
                    abstractChannel$receiveOrClosed$2.label -= Integer.MIN_VALUE;
                    break Label_0052;
                }
            }
            $continuation = (Continuation)new AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1(this, (Continuation)$completion);
        }
        final Object $result = ((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object receiveSuspend = null;
        switch (((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final Object result = this.pollInternal();
                if (result != AbstractChannelKt.POLL_FAILED) {
                    final Object $this$toResult$iv = result;
                    final int $i$f$toResult = 0;
                    Object o;
                    if ($this$toResult$iv instanceof Closed) {
                        final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
                        final Throwable cause$iv$iv = ((Closed)$this$toResult$iv).closeCause;
                        final int n = 0;
                        o = ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv$iv));
                    }
                    else {
                        final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
                        final Object value$iv$iv = $this$toResult$iv;
                        final int n2 = 0;
                        o = ValueOrClosed.constructor-impl(value$iv$iv);
                    }
                    return o;
                }
                final AbstractChannel abstractChannel = this;
                final int receiveMode = 2;
                final Continuation $completion2 = $continuation;
                ((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).L$0 = this;
                ((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).L$1 = result;
                ((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).label = 1;
                if ((receiveSuspend = abstractChannel.receiveSuspend(receiveMode, $completion2)) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                final Object result = ((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).L$1;
                this = (AbstractChannel)((AbstractChannel$receiveOrClosed.AbstractChannel$receiveOrClosed$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                receiveSuspend = $result;
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        return ((ValueOrClosed)receiveSuspend).unbox-impl();
    }
    
    @Nullable
    @Override
    public final E poll() {
        final Object result = this.pollInternal();
        return (result == AbstractChannelKt.POLL_FAILED) ? null : this.receiveOrNullResult(result);
    }
    
    @Override
    public final void cancel(@Nullable final CancellationException cause) {
        if (this.isClosedForReceive()) {
            return;
        }
        CancellationException ex;
        if ((ex = cause) == null) {
            ex = new CancellationException(DebugStringsKt.getClassSimpleName(this) + " was cancelled");
        }
        this.cancelInternal$kotlinx_coroutines_core(ex);
    }
    
    public final boolean cancelInternal$kotlinx_coroutines_core(@Nullable final Throwable cause) {
        final boolean it = this.close(cause);
        final int n = 0;
        this.onCancelIdempotent(it);
        return it;
    }
    
    protected void onCancelIdempotent(final boolean wasClosed) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.getClosedForSend:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
        //     4: dup            
        //     5: ifnull          11
        //     8: goto            34
        //    11: pop            
        //    12: ldc_w           "Cannot happen"
        //    15: astore_3       
        //    16: iconst_0       
        //    17: istore          4
        //    19: new             Ljava/lang/IllegalStateException;
        //    22: dup            
        //    23: aload_3        
        //    24: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    27: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    30: checkcast       Ljava/lang/Throwable;
        //    33: athrow         
        //    34: astore_2        /* closed */
        //    35: aconst_null    
        //    36: iconst_1       
        //    37: aconst_null    
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/InlineList.constructor-impl$default:(Ljava/lang/Object;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)Ljava/lang/Object;
        //    41: astore_3        /* list */
        //    42: nop            
        //    43: aload_2         /* closed */
        //    44: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed.getPrevNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    47: astore          previous
        //    49: aload           previous
        //    51: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;
        //    54: ifeq            60
        //    57: goto            135
        //    60: iconst_0       
        //    61: istore          5
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    66: ifeq            91
        //    69: iconst_0       
        //    70: istore          $i$a$-assert-AbstractChannel$onCancelIdempotent$1
        //    72: aload           previous
        //    74: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;
        //    77: ifne            91
        //    80: new             Ljava/lang/AssertionError;
        //    83: dup            
        //    84: invokespecial   java/lang/AssertionError.<init>:()V
        //    87: checkcast       Ljava/lang/Throwable;
        //    90: athrow         
        //    91: aload           previous
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.remove:()Z
        //    96: ifne            107
        //    99: aload           previous
        //   101: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.helpRemove:()V
        //   104: goto            42
        //   107: aload_3         /* list */
        //   108: aload           previous
        //   110: dup            
        //   111: ifnonnull       125
        //   114: new             Ljava/lang/NullPointerException;
        //   117: dup            
        //   118: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.channels.Send"
        //   121: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   124: athrow         
        //   125: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/InlineList.plus-UZ7vuAc:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   131: astore_3        /* list */
        //   132: goto            42
        //   135: aload_3         /* list */
        //   136: astore          $this$iv
        //   138: iconst_0       
        //   139: istore          $i$f$forEachReversed
        //   141: aload           $this$iv
        //   143: astore          6
        //   145: aload           6
        //   147: ifnonnull       153
        //   150: goto            247
        //   153: aload           6
        //   155: instanceof      Ljava/util/ArrayList;
        //   158: ifne            180
        //   161: aload           $this$iv
        //   163: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;
        //   166: astore          it
        //   168: iconst_0       
        //   169: istore          $i$a$-forEachReversed-AbstractChannel$onCancelIdempotent$2
        //   171: aload           it
        //   173: aload_2         /* closed */
        //   174: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send.resumeSendClosed:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;)V
        //   177: goto            246
        //   180: aload           $this$iv
        //   182: dup            
        //   183: ifnonnull       197
        //   186: new             Ljava/lang/NullPointerException;
        //   189: dup            
        //   190: ldc_w           "null cannot be cast to non-null type kotlin.collections.ArrayList<E> /* = java.util.ArrayList<E> */"
        //   193: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   196: athrow         
        //   197: checkcast       Ljava/util/ArrayList;
        //   200: astore          list$iv
        //   202: aload           list$iv
        //   204: invokevirtual   java/util/ArrayList.size:()I
        //   207: iconst_1       
        //   208: isub           
        //   209: istore          8
        //   211: iconst_0       
        //   212: istore          9
        //   214: iload           8
        //   216: iflt            246
        //   219: aload           list$iv
        //   221: iload           i$iv
        //   223: invokevirtual   java/util/ArrayList.get:(I)Ljava/lang/Object;
        //   226: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;
        //   229: astore          it
        //   231: iconst_0       
        //   232: istore          $i$a$-forEachReversed-AbstractChannel$onCancelIdempotent$2
        //   234: aload           it
        //   236: aload_2         /* closed */
        //   237: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send.resumeSendClosed:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;)V
        //   240: iinc            i$iv, -1
        //   243: goto            214
        //   246: nop            
        //   247: return         
        //    StackMapTable: 00 0E 4B 07 00 E1 56 07 00 E1 FD 00 07 07 00 E1 07 00 C1 FC 00 11 07 01 38 FC 00 1E 01 0F FF 00 11 00 06 07 00 02 01 07 00 E1 07 00 C1 07 01 38 01 00 02 07 00 C1 07 01 38 FA 00 09 FF 00 11 00 07 07 00 02 01 07 00 E1 07 00 C1 07 00 C1 01 07 00 C1 00 00 1A 50 07 00 C1 FE 00 10 07 01 E4 01 01 FF 00 1F 00 09 07 00 02 01 07 00 E1 07 00 C1 07 00 C1 01 07 00 C1 07 00 C1 01 00 00 F9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public final ChannelIterator<E> iterator() {
        return new Itr<E>(this);
    }
    
    @NotNull
    protected final TryPollDesc<E> describeTryPoll() {
        return new TryPollDesc<E>(this.getQueue());
    }
    
    @NotNull
    @Override
    public final SelectClause1<E> getOnReceive() {
        return (SelectClause1<E>)new AbstractChannel$onReceive.AbstractChannel$onReceive$1(this);
    }
    
    @NotNull
    @Override
    public final SelectClause1<E> getOnReceiveOrNull() {
        return (SelectClause1<E>)new AbstractChannel$onReceiveOrNull.AbstractChannel$onReceiveOrNull$1(this);
    }
    
    @NotNull
    @Override
    public final SelectClause1<ValueOrClosed<E>> getOnReceiveOrClosed() {
        return (SelectClause1<ValueOrClosed<E>>)new AbstractChannel$onReceiveOrClosed.AbstractChannel$onReceiveOrClosed$1(this);
    }
    
    private final <R> void registerSelectReceiveMode(final SelectInstance<? super R> select, final int receiveMode, final Function2<Object, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            if (this.isEmptyImpl()) {
                if (this.enqueueReceiveSelect((SelectInstance<? super Object>)select, (Function2<Object, ? super Continuation<? super Object>, ?>)block, receiveMode)) {
                    return;
                }
                continue;
            }
            else {
                final Object pollResult = this.pollSelectInternal(select);
                if (pollResult == SelectKt.getALREADY_SELECTED()) {
                    return;
                }
                if (pollResult == AbstractChannelKt.POLL_FAILED) {
                    continue;
                }
                if (pollResult == AtomicKt.RETRY_ATOMIC) {
                    continue;
                }
                this.tryStartBlockUnintercepted((Function2<Object, ? super Continuation<? super Object>, ?>)block, (SelectInstance<? super Object>)select, receiveMode, pollResult);
            }
        }
    }
    
    private final <R> void tryStartBlockUnintercepted(final Function2<Object, ? super Continuation<? super R>, ?> $this$tryStartBlockUnintercepted, final SelectInstance<? super R> select, final int receiveMode, final Object value) {
        if (value instanceof Closed) {
            switch (receiveMode) {
                case 0: {
                    throw StackTraceRecoveryKt.recoverStackTrace(((Closed)value).getReceiveException());
                }
                case 2: {
                    if (!select.trySelect()) {
                        return;
                    }
                    final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
                    final Throwable cause$iv = ((Closed)value).closeCause;
                    final int n = 0;
                    UndispatchedKt.startCoroutineUnintercepted((Function2<? super ValueOrClosed<Object>, ? super Continuation<? super Object>, ?>)$this$tryStartBlockUnintercepted, ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv))), select.getCompletion());
                    break;
                }
                case 1: {
                    if (((Closed)value).closeCause != null) {
                        throw StackTraceRecoveryKt.recoverStackTrace(((Closed)value).getReceiveException());
                    }
                    if (!select.trySelect()) {
                        return;
                    }
                    UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)$this$tryStartBlockUnintercepted, (Object)null, select.getCompletion());
                    break;
                }
            }
        }
        else if (receiveMode == 2) {
            final Object $this$toResult$iv = value;
            final int $i$f$toResult = 0;
            Object v;
            if ($this$toResult$iv instanceof Closed) {
                final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
                final Throwable cause$iv$iv = ((Closed)$this$toResult$iv).closeCause;
                final int n2 = 0;
                v = ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv$iv));
            }
            else {
                final ValueOrClosed.Companion companion3 = ValueOrClosed.Companion;
                final Object value$iv$iv = $this$toResult$iv;
                final int n3 = 0;
                v = ValueOrClosed.constructor-impl(value$iv$iv);
            }
            UndispatchedKt.startCoroutineUnintercepted((Function2<? super ValueOrClosed<Object>, ? super Continuation<? super Object>, ?>)$this$tryStartBlockUnintercepted, ValueOrClosed.box-impl(v), select.getCompletion());
        }
        else {
            UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)$this$tryStartBlockUnintercepted, value, select.getCompletion());
        }
    }
    
    private final <R> boolean enqueueReceiveSelect(final SelectInstance<? super R> select, final Function2<Object, ? super Continuation<? super R>, ?> block, final int receiveMode) {
        final ReceiveSelect node = new ReceiveSelect((AbstractChannel<Object>)this, (SelectInstance<? super Object>)select, block, receiveMode);
        final boolean result = this.enqueueReceive(node);
        if (result) {
            select.disposeOnSelect(node);
        }
        return result;
    }
    
    @Nullable
    @Override
    protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
        final ReceiveOrClosed it;
        final ReceiveOrClosed<E> receiveOrClosed = it = super.takeFirstReceiveOrPeekClosed();
        final int n = 0;
        if (it != null && !(it instanceof Closed)) {
            this.onReceiveDequeued();
        }
        return receiveOrClosed;
    }
    
    protected void onReceiveEnqueued() {
    }
    
    protected void onReceiveDequeued() {
    }
    
    private final void removeReceiveOnCancel(final CancellableContinuation<?> cont, final Receive<?> receive) {
        final CancelHandlerBase $this$asHandler$iv = new RemoveReceiveOnCancel(receive);
        final int $i$f$getAsHandler = 0;
        cont.invokeOnCancellation($this$asHandler$iv);
    }
    
    public AbstractChannel(@Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        super(onUndeliveredElement);
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0016\u0010\f\u001a\u0004\u0018\u00010\t2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/RemoveFirstDesc;", "queue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "failure", "", "affected", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "onPrepare", "prepareOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/PrepareOp;", "onRemoved", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    protected static final class TryPollDesc<E> extends RemoveFirstDesc<Send>
    {
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            return (affected instanceof Closed) ? affected : ((affected instanceof Send) ? null : AbstractChannelKt.POLL_FAILED);
        }
        
        @Nullable
        @Override
        public Object onPrepare(@NotNull final PrepareOp prepareOp) {
            final LockFreeLinkedListNode affected2 = prepareOp.affected;
            if (affected2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
            }
            final Send affected = (Send)affected2;
            final Symbol tryResumeSend = affected.tryResumeSend(prepareOp);
            if (tryResumeSend == null) {
                return LockFreeLinkedList_commonKt.REMOVE_PREPARED;
            }
            final Symbol token = tryResumeSend;
            if (token == AtomicKt.RETRY_ATOMIC) {
                return AtomicKt.RETRY_ATOMIC;
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                    throw new AssertionError();
                }
            }
            return null;
        }
        
        @Override
        public void onRemoved(@NotNull final LockFreeLinkedListNode affected) {
            if (affected == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
            }
            ((Send)affected).undeliveredElement();
        }
        
        public TryPollDesc(@NotNull final LockFreeLinkedListHead queue) {
            super(queue);
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/BeforeResumeCancelHandler;", "receive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/Receive;)V", "invoke", "", "cause", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class RemoveReceiveOnCancel extends BeforeResumeCancelHandler
    {
        private final Receive<?> receive;
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            if (this.receive.remove()) {
                AbstractChannel.this.onReceiveDequeued();
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "RemoveReceiveOnCancel[" + this.receive + ']';
        }
        
        public RemoveReceiveOnCancel(final Receive<?> receive) {
            this.receive = receive;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\f\u001a\u00020\rH\u0096B\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0011\u0010\u0010\u001a\u00020\rH\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0011\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\tR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$Itr;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelIterator;", "channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "(Lkotlinx/coroutines/channels/AbstractChannel;)V", "result", "", "getResult", "()Ljava/lang/Object;", "setResult", "(Ljava/lang/Object;)V", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextResult", "hasNextSuspend", "next", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class Itr<E> implements ChannelIterator<E>
    {
        @Nullable
        private Object result;
        @JvmField
        @NotNull
        public final AbstractChannel<E> channel;
        
        @Nullable
        public final Object getResult() {
            return this.result;
        }
        
        public final void setResult(@Nullable final Object <set-?>) {
            this.result = <set-?>;
        }
        
        @Nullable
        @Override
        public Object hasNext(@NotNull final Continuation<? super Boolean> $completion) {
            if (this.result != AbstractChannelKt.POLL_FAILED) {
                return Boxing.boxBoolean(this.hasNextResult(this.result));
            }
            this.result = this.channel.pollInternal();
            if (this.result != AbstractChannelKt.POLL_FAILED) {
                return Boxing.boxBoolean(this.hasNextResult(this.result));
            }
            return this.hasNextSuspend($completion);
        }
        
        private final boolean hasNextResult(final Object result) {
            if (!(result instanceof Closed)) {
                return true;
            }
            if (((Closed)result).closeCause != null) {
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getReceiveException());
            }
            return false;
        }
        
        @Nullable
        final /* synthetic */ Object hasNextSuspend(@NotNull final Continuation<? super Boolean> $completion) {
            final int $i$f$suspendCancellableCoroutineReusable = 0;
            final Continuation uCont$iv = $completion;
            final int n = 0;
            final CancellableContinuationImpl cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont$iv));
            final CancellableContinuation cont = cancellable$iv;
            final int n2 = 0;
            final ReceiveHasNext receive = new ReceiveHasNext((Itr<E>)this, cont);
            while (true) {
                while (!((AbstractChannel<Object>)this.channel).enqueueReceive(receive)) {
                    final Object result = this.channel.pollInternal();
                    this.setResult(result);
                    if (result instanceof Closed) {
                        if (((Closed)result).closeCause == null) {
                            final Continuation continuation = cont;
                            final Boolean boxBoolean = Boxing.boxBoolean(false);
                            final Continuation continuation2 = continuation;
                            final Result.Companion companion = Result.Companion;
                            continuation2.resumeWith(Result.constructor-impl(boxBoolean));
                        }
                        else {
                            final Continuation continuation3 = cont;
                            final Throwable receiveException = ((Closed)result).getReceiveException();
                            final Continuation continuation4 = continuation3;
                            final Result.Companion companion2 = Result.Companion;
                            continuation4.resumeWith(Result.constructor-impl(ResultKt.createFailure(receiveException)));
                        }
                    }
                    else {
                        if (result == AbstractChannelKt.POLL_FAILED) {
                            continue;
                        }
                        final CancellableContinuation cancellableContinuation = cont;
                        final Boolean boxBoolean2 = Boxing.boxBoolean(true);
                        final Function1<E, Unit> onUndeliveredElement = this.channel.onUndeliveredElement;
                        cancellableContinuation.resume(boxBoolean2, (onUndeliveredElement != null) ? OnUndeliveredElementKt.bindCancellationFun((Function1<? super Object, Unit>)onUndeliveredElement, result, cont.getContext()) : null);
                    }
                    final Object result2 = cancellable$iv.getResult();
                    if (result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended($completion);
                    }
                    return result2;
                }
                ((AbstractChannel<Object>)this.channel).removeReceiveOnCancel(cont, receive);
                continue;
            }
        }
        
        @Override
        public E next() {
            final Object result = this.result;
            if (result instanceof Closed) {
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getReceiveException());
            }
            if (result != AbstractChannelKt.POLL_FAILED) {
                this.result = AbstractChannelKt.POLL_FAILED;
                return (E)result;
            }
            throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
        }
        
        public Itr(@NotNull final AbstractChannel<E> channel) {
            this.channel = channel;
            this.result = AbstractChannelKt.POLL_FAILED;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J!\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0018R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "(Lkotlinx/coroutines/CancellableContinuation;I)V", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "resumeReceiveClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "resumeValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "tryResumeReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static class ReceiveElement<E> extends Receive<E>
    {
        @JvmField
        @NotNull
        public final CancellableContinuation<Object> cont;
        @JvmField
        public final int receiveMode;
        
        @Nullable
        public final Object resumeValue(final E value) {
            return switch (this.receiveMode) {
                case 2 -> {
                    final ValueOrClosed.Companion this_$iv = ValueOrClosed.Companion;
                    final int n = 0;
                    yield ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(value));
                }
                default -> value;
            };
        }
        
        @Nullable
        @Override
        public Symbol tryResumeReceive(final E value, @Nullable final PrepareOp otherOp) {
            final Object tryResume = this.cont.tryResume(this.resumeValue(value), (otherOp != null) ? otherOp.desc : null, this.resumeOnCancellationFun(value));
            if (tryResume != null) {
                final Object token = tryResume;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                        throw new AssertionError();
                    }
                }
                if (otherOp != null) {
                    otherOp.finishPrepare();
                }
                return CancellableContinuationImplKt.RESUME_TOKEN;
            }
            return null;
        }
        
        @Override
        public void completeResumeReceive(final E value) {
            this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            if (this.receiveMode == 1 && closed.closeCause == null) {
                final Continuation continuation = this.cont;
                final Object value = null;
                final Continuation continuation2 = continuation;
                final Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(value));
            }
            else if (this.receiveMode == 2) {
                final Continuation continuation3 = this.cont;
                final Closed $this$toResult$iv = closed;
                final int $i$f$toResult = 0;
                final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
                final Throwable cause$iv$iv = $this$toResult$iv.closeCause;
                final int n = 0;
                final ValueOrClosed<Object> box-impl = ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv$iv)));
                final Continuation continuation4 = continuation3;
                final Result.Companion companion3 = Result.Companion;
                continuation4.resumeWith(Result.constructor-impl(box-impl));
            }
            else {
                final Continuation continuation5 = this.cont;
                final Throwable receiveException = closed.getReceiveException();
                final Continuation continuation6 = continuation5;
                final Result.Companion companion4 = Result.Companion;
                continuation6.resumeWith(Result.constructor-impl(ResultKt.createFailure(receiveException)));
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveElement@" + DebugStringsKt.getHexAddress(this) + "[receiveMode=" + this.receiveMode + ']';
        }
        
        public ReceiveElement(@NotNull final CancellableContinuation<Object> cont, final int receiveMode) {
            this.cont = cont;
            this.receiveMode = receiveMode;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B;\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0001`\u000b¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010R&\u0010\b\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0001`\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$ReceiveElementWithUndeliveredHandler;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "onUndeliveredElement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlinx/coroutines/CancellableContinuation;ILkotlin/jvm/functions/Function1;)V", "resumeOnCancellationFun", "", "value", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class ReceiveElementWithUndeliveredHandler<E> extends ReceiveElement<E>
    {
        @JvmField
        @NotNull
        public final Function1<E, Unit> onUndeliveredElement;
        
        @Nullable
        @Override
        public Function1<Throwable, Unit> resumeOnCancellationFun(final E value) {
            return OnUndeliveredElementKt.bindCancellationFun(this.onUndeliveredElement, value, this.cont.getContext());
        }
        
        public ReceiveElementWithUndeliveredHandler(@NotNull final CancellableContinuation<Object> cont, final int receiveMode, @NotNull final Function1<? super E, Unit> onUndeliveredElement) {
            super(cont, receiveMode);
            this.onUndeliveredElement = (Function1<E, Unit>)onUndeliveredElement;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J!\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001aR\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$ReceiveHasNext;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "iterator", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$Itr;", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/channels/AbstractChannel$Itr;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "resumeOnCancellationFun", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "resumeReceiveClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static class ReceiveHasNext<E> extends Receive<E>
    {
        @JvmField
        @NotNull
        public final Itr<E> iterator;
        @JvmField
        @NotNull
        public final CancellableContinuation<Boolean> cont;
        
        @Nullable
        @Override
        public Symbol tryResumeReceive(final E value, @Nullable final PrepareOp otherOp) {
            final Object tryResume = this.cont.tryResume(true, (otherOp != null) ? otherOp.desc : null, this.resumeOnCancellationFun(value));
            if (tryResume != null) {
                final Object token = tryResume;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                        throw new AssertionError();
                    }
                }
                if (otherOp != null) {
                    otherOp.finishPrepare();
                }
                return CancellableContinuationImplKt.RESUME_TOKEN;
            }
            return null;
        }
        
        @Override
        public void completeResumeReceive(final E value) {
            this.iterator.setResult(value);
            this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            final Object token = (closed.closeCause == null) ? CancellableContinuation.DefaultImpls.tryResume$default(this.cont, false, null, 2, null) : this.cont.tryResumeWithException(closed.getReceiveException());
            if (token != null) {
                this.iterator.setResult(closed);
                this.cont.completeResume(token);
            }
        }
        
        @Nullable
        @Override
        public Function1<Throwable, Unit> resumeOnCancellationFun(final E value) {
            final Function1<E, Unit> onUndeliveredElement = this.iterator.channel.onUndeliveredElement;
            return (onUndeliveredElement != null) ? OnUndeliveredElementKt.bindCancellationFun(onUndeliveredElement, value, this.cont.getContext()) : null;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveHasNext@" + DebugStringsKt.getHexAddress(this);
        }
        
        public ReceiveHasNext(@NotNull final Itr<E> iterator, @NotNull final CancellableContinuation<? super Boolean> cont) {
            this.iterator = iterator;
            this.cont = (CancellableContinuation<Boolean>)cont;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004BR\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012$\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0016J#\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u00122\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J!\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0013\u001a\u00028\u00022\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010#R3\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect;", "R", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "dispose", "resumeOnCancellationFun", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "resumeReceiveClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class ReceiveSelect<R, E> extends Receive<E> implements DisposableHandle
    {
        @JvmField
        @NotNull
        public final AbstractChannel<E> channel;
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<Object, Continuation<? super R>, Object> block;
        @JvmField
        public final int receiveMode;
        
        @Nullable
        @Override
        public Symbol tryResumeReceive(final E value, @Nullable final PrepareOp otherOp) {
            return (Symbol)this.select.trySelectOther(otherOp);
        }
        
        @Override
        public void completeResumeReceive(final E value) {
            final Function2<Object, Continuation<? super R>, Object> block = this.block;
            Object box-impl;
            if (this.receiveMode == 2) {
                final ValueOrClosed.Companion this_$iv = ValueOrClosed.Companion;
                final int n = 0;
                box-impl = ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(value));
            }
            else {
                box-impl = value;
            }
            CancellableKt.startCoroutineCancellable((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, box-impl, (Continuation<? super Object>)this.select.getCompletion(), (Function1<? super Throwable, Unit>)this.resumeOnCancellationFun(value));
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            if (!this.select.trySelect()) {
                return;
            }
            switch (this.receiveMode) {
                case 0: {
                    this.select.resumeSelectWithException(closed.getReceiveException());
                    break;
                }
                case 2: {
                    final Function2<Object, Continuation<? super R>, Object> block = this.block;
                    final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
                    final Throwable cause$iv = closed.closeCause;
                    final int n = 0;
                    CancellableKt.startCoroutineCancellable$default(block, ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv))), this.select.getCompletion(), null, 4, null);
                    break;
                }
                case 1: {
                    if (closed.closeCause == null) {
                        CancellableKt.startCoroutineCancellable$default(this.block, null, this.select.getCompletion(), null, 4, null);
                        break;
                    }
                    this.select.resumeSelectWithException(closed.getReceiveException());
                    break;
                }
            }
        }
        
        @Override
        public void dispose() {
            if (this.remove()) {
                this.channel.onReceiveDequeued();
            }
        }
        
        @Nullable
        @Override
        public Function1<Throwable, Unit> resumeOnCancellationFun(final E value) {
            final Function1<E, Unit> onUndeliveredElement = this.channel.onUndeliveredElement;
            return (onUndeliveredElement != null) ? OnUndeliveredElementKt.bindCancellationFun(onUndeliveredElement, value, this.select.getCompletion().getContext()) : null;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveSelect@" + DebugStringsKt.getHexAddress(this) + '[' + this.select + ",receiveMode=" + this.receiveMode + ']';
        }
        
        public ReceiveSelect(@NotNull final AbstractChannel<E> channel, @NotNull final SelectInstance<? super R> select, @NotNull final Function2<Object, ? super Continuation<? super R>, ?> block, final int receiveMode) {
            this.channel = channel;
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<Object, Continuation<? super R>, Object>)block;
            this.receiveMode = receiveMode;
        }
    }
}
