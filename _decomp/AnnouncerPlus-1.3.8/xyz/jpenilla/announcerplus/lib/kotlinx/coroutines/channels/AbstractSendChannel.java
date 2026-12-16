// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedList_commonKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListKt;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.UndeliveredElementException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OnUndeliveredElementKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListHead;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u000005:\u0004abcdB)\u0012 \u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u000e\u0012\u0002\b\u00030\u0011j\u0006\u0012\u0002\b\u0003`\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0010\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u00032\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0002¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00032\u0018\u0010$\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`#H\u0016¢\u0006\u0004\b%\u0010\u0007J\u0019\u0010&\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010-\u001a\u0006\u0012\u0002\b\u00030,H\u0014¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u000200H\u0014¢\u0006\u0004\b1\u00102JX\u00108\u001a\u00020\u0003\"\u0004\b\u0001\u001032\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010,2\u0006\u0010\u0010\u001a\u00028\u00002(\u00107\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000106\u0012\u0006\u0012\u0004\u0018\u00010\u001a04H\u0002\u00f8\u0001\u0000¢\u0006\u0004\b8\u00109J\u001b\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0004\b\u0019\u0010:J\u001d\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010;2\u0006\u0010\u0010\u001a\u00028\u0000H\u0004¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b>\u0010:J\u0017\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010;H\u0014¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0018H\u0004¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ+\u0010F\u001a\u00020\u0003*\u0006\u0012\u0002\b\u0003062\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0002¢\u0006\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020C8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\bH\u0010ER\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u001c\u0010N\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bM\u0010KR\u0016\u0010O\u001a\u00020\n8$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\n8$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010PR\u0013\u0010R\u001a\u00020\n8F@\u0006¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0016\u0010S\u001a\u00020\n8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010PR\u0016\u0010T\u001a\u00020\n8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bT\u0010PR%\u0010X\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000050U8F@\u0006¢\u0006\u0006\u001a\u0004\bV\u0010WR0\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00048\u0004@\u0005X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010YR\u001c\u0010[\u001a\u00020Z8\u0004@\u0004X\u0084\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020C8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "cause", "", "close", "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "closed", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "helpCloseAndGetSendException", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/Closed;)Ljava/lang/Throwable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "helpCloseAndResumeWithSendException", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlinx/coroutines/channels/Closed;)V", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "isBufferAlwaysFull", "()Z", "isBufferFull", "isClosedForSend", "isFull", "isFullImpl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendSelect", "TryOfferDesc", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class AbstractSendChannel<E> implements SendChannel<E>
{
    @NotNull
    private final LockFreeLinkedListHead queue;
    private volatile Object onCloseHandler;
    private static final AtomicReferenceFieldUpdater onCloseHandler$FU;
    @JvmField
    @Nullable
    protected final Function1<E, Unit> onUndeliveredElement;
    
    @NotNull
    protected final LockFreeLinkedListHead getQueue() {
        return this.queue;
    }
    
    protected abstract boolean isBufferAlwaysFull();
    
    protected abstract boolean isBufferFull();
    
    @NotNull
    protected Object offerInternal(final E element) {
        while (true) {
            final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
            if (takeFirstReceiveOrPeekClosed == null) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            final ReceiveOrClosed receive = takeFirstReceiveOrPeekClosed;
            final Symbol token = receive.tryResumeReceive(element, null);
            if (token != null) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                        throw new AssertionError();
                    }
                }
                receive.completeResumeReceive(element);
                return receive.getOfferResult();
            }
        }
    }
    
    @NotNull
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        final TryOfferDesc offerOp = this.describeTryOffer(element);
        final Object failure = select.performAtomicTrySelect(offerOp);
        if (failure != null) {
            return failure;
        }
        final ReceiveOrClosed receive = (ReceiveOrClosed)((LockFreeLinkedListNode.RemoveFirstDesc)offerOp).getResult();
        receive.completeResumeReceive(element);
        return receive.getOfferResult();
    }
    
    @Nullable
    protected final Closed<?> getClosedForSend() {
        LockFreeLinkedListNode prevNode;
        if (!((prevNode = this.queue.getPrevNode()) instanceof Closed)) {
            prevNode = null;
        }
        final Closed closed = (Closed)prevNode;
        Closed<?> closed2;
        if (closed != null) {
            final Closed it = closed;
            final int n = 0;
            this.helpClose(it);
            closed2 = it;
        }
        else {
            closed2 = null;
        }
        return closed2;
    }
    
    @Nullable
    protected final Closed<?> getClosedForReceive() {
        LockFreeLinkedListNode nextNode;
        if (!((nextNode = this.queue.getNextNode()) instanceof Closed)) {
            nextNode = null;
        }
        final Closed closed = (Closed)nextNode;
        Closed<?> closed2;
        if (closed != null) {
            final Closed it = closed;
            final int n = 0;
            this.helpClose(it);
            closed2 = it;
        }
        else {
            closed2 = null;
        }
        return closed2;
    }
    
    @Nullable
    protected final Send takeFirstSendOrPeekClosed() {
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$removeFirstIfIsInstanceOfOrPeekIf = 0;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            final Object next = this_$iv.getNext();
            if (next == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first$iv = (LockFreeLinkedListNode)next;
            if (first$iv == this_$iv) {
                lockFreeLinkedListNode = null;
                break;
            }
            if (!(first$iv instanceof Send)) {
                lockFreeLinkedListNode = null;
                break;
            }
            final Send it = (Send)first$iv;
            final int n = 0;
            if (it instanceof Closed && !first$iv.isRemoved()) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            final LockFreeLinkedListNode next$iv = first$iv.removeOrNext();
            if (next$iv == null) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            next$iv.helpRemovePrev();
        }
        return (Send)lockFreeLinkedListNode;
    }
    
    @Nullable
    protected final ReceiveOrClosed<?> sendBuffered(final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel.queue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;
        //     4: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //     7: astore_2       
        //     8: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;
        //    11: dup            
        //    12: aload_1         /* element */
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendBuffered.<init>:(Ljava/lang/Object;)V
        //    16: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    19: astore_3        /* node$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$addLastIfPrev
        //    23: nop            
        //    24: aload_2         /* this_$iv */
        //    25: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.getPrevNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    28: astore          prev$iv
        //    30: aload           prev$iv
        //    32: astore          prev
        //    34: iconst_0       
        //    35: istore          $i$a$-addLastIfPrev-AbstractSendChannel$sendBuffered$1
        //    37: aload           prev
        //    39: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;
        //    42: ifeq            51
        //    45: aload           prev
        //    47: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;
        //    50: areturn        
        //    51: iconst_1       
        //    52: ifne            58
        //    55: goto            74
        //    58: aload           prev$iv
        //    60: aload_3         /* node$iv */
        //    61: aload_2         /* this_$iv */
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.addNext:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;)Z
        //    65: ifeq            71
        //    68: goto            74
        //    71: goto            23
        //    74: aconst_null    
        //    75: areturn        
        //    Signature:
        //  (TE;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed<*>;
        //    StackMapTable: 00 05 FE 00 17 07 00 D6 07 00 D6 01 FE 00 1B 07 00 D6 07 00 D6 01 06 0C 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected final LockFreeLinkedListNode.AddLastDesc<?> describeSendBuffered(final E element) {
        return new SendBufferedDesc(this.queue, element);
    }
    
    @Override
    public final boolean isClosedForSend() {
        return this.getClosedForSend() != null;
    }
    
    @Override
    public boolean isFull() {
        return this.isFullImpl();
    }
    
    protected final boolean isFullImpl() {
        return !(this.queue.getNextNode() instanceof ReceiveOrClosed) && this.isBufferFull();
    }
    
    @Nullable
    @Override
    public final Object send(final E element, @NotNull final Continuation<? super Unit> $completion) {
        if (this.offerInternal(element) == AbstractChannelKt.OFFER_SUCCESS) {
            return Unit.INSTANCE;
        }
        final Object sendSuspend = this.sendSuspend(element, $completion);
        if (sendSuspend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return sendSuspend;
        }
        return Unit.INSTANCE;
    }
    
    @Override
    public final boolean offer(final E element) {
        final Object result = this.offerInternal(element);
        if (result == AbstractChannelKt.OFFER_SUCCESS) {
            return true;
        }
        if (result == AbstractChannelKt.OFFER_FAILED) {
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                throw StackTraceRecoveryKt.recoverStackTrace(this.helpCloseAndGetSendException(element, closedForSend));
            }
            return false;
        }
        else {
            if (result instanceof Closed) {
                throw StackTraceRecoveryKt.recoverStackTrace(this.helpCloseAndGetSendException(element, (Closed<?>)result));
            }
            throw new IllegalStateException(("offerInternal returned " + result).toString());
        }
    }
    
    private final Throwable helpCloseAndGetSendException(final E element, final Closed<?> closed) {
        this.helpClose(closed);
        final Function1<E, Unit> onUndeliveredElement = this.onUndeliveredElement;
        if (onUndeliveredElement != null) {
            final UndeliveredElementException callUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(onUndeliveredElement, element, null, 2, null);
            if (callUndeliveredElementCatchingException$default != null) {
                final UndeliveredElementException it = callUndeliveredElementCatchingException$default;
                final int n = 0;
                ExceptionsKt__ExceptionsKt.addSuppressed(it, closed.getSendException());
                throw it;
            }
        }
        return closed.getSendException();
    }
    
    @Nullable
    final /* synthetic */ Object sendSuspend(final E element, @NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendCancellableCoroutineReusable = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont$iv));
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        while (true) {
            if (this.isFullImpl()) {
                final SendElement send = (this.onUndeliveredElement == null) ? new SendElement((E)element, cont) : new SendElementWithUndeliveredHandler(element, cont, this.onUndeliveredElement);
                final Object enqueueResult = this.enqueueSend(send);
                if (enqueueResult == null) {
                    CancellableContinuationKt.removeOnCancellation(cont, send);
                    break;
                }
                if (enqueueResult instanceof Closed) {
                    this.helpCloseAndResumeWithSendException(cont, element, (Closed)enqueueResult);
                    break;
                }
                if (enqueueResult != AbstractChannelKt.ENQUEUE_FAILED) {
                    if (!(enqueueResult instanceof Receive)) {
                        throw new IllegalStateException(("enqueueSend returned " + enqueueResult).toString());
                    }
                }
            }
            final Object offerResult = this.offerInternal(element);
            if (offerResult == AbstractChannelKt.OFFER_SUCCESS) {
                final Continuation continuation = cont;
                final Unit instance = Unit.INSTANCE;
                final Continuation continuation2 = continuation;
                final Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(instance));
                break;
            }
            if (offerResult == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (offerResult instanceof Closed) {
                this.helpCloseAndResumeWithSendException(cont, element, (Closed)offerResult);
                break;
            }
            throw new IllegalStateException(("offerInternal returned " + offerResult).toString());
        }
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    private final void helpCloseAndResumeWithSendException(final Continuation<?> $this$helpCloseAndResumeWithSendException, final E element, final Closed<?> closed) {
        this.helpClose(closed);
        final Throwable sendException = closed.getSendException();
        final Function1<E, Unit> onUndeliveredElement = this.onUndeliveredElement;
        if (onUndeliveredElement != null) {
            final UndeliveredElementException callUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(onUndeliveredElement, element, null, 2, null);
            if (callUndeliveredElementCatchingException$default != null) {
                final UndeliveredElementException it = callUndeliveredElementCatchingException$default;
                final int n = 0;
                ExceptionsKt__ExceptionsKt.addSuppressed(it, sendException);
                final Result.Companion companion = Result.Companion;
                $this$helpCloseAndResumeWithSendException.resumeWith(Result.constructor-impl(ResultKt.createFailure(it)));
                return;
            }
        }
        final Result.Companion companion2 = Result.Companion;
        $this$helpCloseAndResumeWithSendException.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException)));
    }
    
    @Nullable
    protected Object enqueueSend(@NotNull final Send send) {
        if (this.isBufferAlwaysFull()) {
            final LockFreeLinkedListNode this_$iv = this.queue;
            final int $i$f$addLastIfPrev = 0;
            LockFreeLinkedListNode prev$iv;
            do {
                final LockFreeLinkedListNode prev;
                prev$iv = (prev = this_$iv.getPrevNode());
                final int n = 0;
                if (prev instanceof ReceiveOrClosed) {
                    return prev;
                }
                if (!true) {
                    break;
                }
            } while (!prev$iv.addNext(send, this_$iv));
        }
        else {
            final LockFreeLinkedListNode this_$iv = this.queue;
            final int $i$f$addLastIfPrevAndIf = 0;
            final LockFreeLinkedListNode this_$iv$iv = this_$iv;
            final int $i$f$makeCondAddOp = 0;
            final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(send, send, this) {
                @Nullable
                @Override
                public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                    final int n = 0;
                    return this.this$0.isBufferFull() ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                }
            };
            boolean b = false;
        Label_0183:
            while (true) {
                final LockFreeLinkedListNode prev2;
                final LockFreeLinkedListNode prev$iv = prev2 = this_$iv.getPrevNode();
                final int n2 = 0;
                if (prev2 instanceof ReceiveOrClosed) {
                    return prev2;
                }
                if (!true) {
                    b = false;
                    break;
                }
                switch (prev$iv.tryCondAddNext(send, this_$iv, condAdd$iv)) {
                    case 1: {
                        b = true;
                        break Label_0183;
                    }
                    case 2: {
                        b = false;
                        break Label_0183;
                    }
                    default: {
                        continue;
                    }
                }
            }
            if (!b) {
                return AbstractChannelKt.ENQUEUE_FAILED;
            }
        }
        return null;
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        final Closed closed = new Closed(cause);
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$addLastIfPrev = 0;
        boolean b;
        while (true) {
            final LockFreeLinkedListNode it;
            final LockFreeLinkedListNode prev$iv = it = this_$iv.getPrevNode();
            final int n = 0;
            if (it instanceof Closed) {
                b = false;
                break;
            }
            if (prev$iv.addNext(closed, this_$iv)) {
                b = true;
                break;
            }
        }
        final boolean closeAdded = b;
        Closed closed2;
        if (closeAdded) {
            closed2 = closed;
        }
        else {
            final LockFreeLinkedListNode prevNode = this.queue.getPrevNode();
            if (prevNode == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
            }
            closed2 = (Closed)prevNode;
        }
        final Closed actuallyClosed = closed2;
        this.helpClose(actuallyClosed);
        if (closeAdded) {
            this.invokeOnCloseHandler(cause);
        }
        return closeAdded;
    }
    
    private final void invokeOnCloseHandler(final Throwable cause) {
        final Object handler = this.onCloseHandler;
        if (handler != null && handler != AbstractChannelKt.HANDLER_INVOKED && AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
            ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(handler, 1)).invoke(cause);
        }
    }
    
    @Override
    public void invokeOnClose(@NotNull final Function1<? super Throwable, Unit> handler) {
        if (AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, null, handler)) {
            final Closed closedToken = this.getClosedForSend();
            if (closedToken != null && AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
                handler.invoke(closedToken.closeCause);
            }
            return;
        }
        final Object value = this.onCloseHandler;
        if (value == AbstractChannelKt.HANDLER_INVOKED) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + value);
    }
    
    private final void helpClose(final Closed<?> closed) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iconst_1       
        //     2: aconst_null    
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/InlineList.constructor-impl$default:(Ljava/lang/Object;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)Ljava/lang/Object;
        //     6: astore_2        /* closedList */
        //     7: nop            
        //     8: aload_1         /* closed */
        //     9: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed.getPrevNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    12: dup            
        //    13: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;
        //    16: ifne            21
        //    19: pop            
        //    20: aconst_null    
        //    21: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;
        //    24: dup            
        //    25: ifnull          31
        //    28: goto            35
        //    31: pop            
        //    32: goto            59
        //    35: astore_3        /* previous */
        //    36: aload_3         /* previous */
        //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive.remove:()Z
        //    40: ifne            50
        //    43: aload_3         /* previous */
        //    44: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive.helpRemove:()V
        //    47: goto            7
        //    50: aload_2         /* closedList */
        //    51: aload_3         /* previous */
        //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/InlineList.plus-UZ7vuAc:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    55: astore_2        /* closedList */
        //    56: goto            7
        //    59: aload_2         /* closedList */
        //    60: astore_3        /* $this$iv */
        //    61: iconst_0       
        //    62: istore          $i$f$forEachReversed
        //    64: aload_3         /* $this$iv */
        //    65: astore          5
        //    67: aload           5
        //    69: ifnonnull       75
        //    72: goto            167
        //    75: aload           5
        //    77: instanceof      Ljava/util/ArrayList;
        //    80: ifne            101
        //    83: aload_3         /* $this$iv */
        //    84: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;
        //    87: astore          it
        //    89: iconst_0       
        //    90: istore          $i$a$-forEachReversed-AbstractSendChannel$helpClose$1
        //    92: aload           it
        //    94: aload_1         /* closed */
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive.resumeReceiveClosed:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;)V
        //    98: goto            166
        //   101: aload_3         /* $this$iv */
        //   102: dup            
        //   103: ifnonnull       117
        //   106: new             Ljava/lang/NullPointerException;
        //   109: dup            
        //   110: ldc_w           "null cannot be cast to non-null type kotlin.collections.ArrayList<E> /* = java.util.ArrayList<E> */"
        //   113: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   116: athrow         
        //   117: checkcast       Ljava/util/ArrayList;
        //   120: astore          list$iv
        //   122: aload           list$iv
        //   124: invokevirtual   java/util/ArrayList.size:()I
        //   127: iconst_1       
        //   128: isub           
        //   129: istore          7
        //   131: iconst_0       
        //   132: istore          8
        //   134: iload           7
        //   136: iflt            166
        //   139: aload           list$iv
        //   141: iload           i$iv
        //   143: invokevirtual   java/util/ArrayList.get:(I)Ljava/lang/Object;
        //   146: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;
        //   149: astore          it
        //   151: iconst_0       
        //   152: istore          $i$a$-forEachReversed-AbstractSendChannel$helpClose$1
        //   154: aload           it
        //   156: aload_1         /* closed */
        //   157: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive.resumeReceiveClosed:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;)V
        //   160: iinc            i$iv, -1
        //   163: goto            134
        //   166: nop            
        //   167: aload_0         /* this */
        //   168: aload_1         /* closed */
        //   169: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   172: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel.onClosedIdempotent:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;)V
        //   175: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed<*>;)V
        //    StackMapTable: 00 0C FC 00 07 07 00 05 4D 07 00 D6 49 07 01 86 43 07 01 86 FC 00 0E 07 01 86 FA 00 08 FE 00 0F 07 00 05 01 07 00 05 19 4F 07 00 05 FE 00 10 07 02 07 01 01 FF 00 1F 00 08 07 00 02 07 00 D4 07 00 05 07 00 05 01 07 00 05 07 00 05 01 00 00 F9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected void onClosedIdempotent(@NotNull final LockFreeLinkedListNode closed) {
    }
    
    @Nullable
    protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$removeFirstIfIsInstanceOfOrPeekIf = 0;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            final Object next = this_$iv.getNext();
            if (next == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first$iv = (LockFreeLinkedListNode)next;
            if (first$iv == this_$iv) {
                lockFreeLinkedListNode = null;
                break;
            }
            if (!(first$iv instanceof ReceiveOrClosed)) {
                lockFreeLinkedListNode = null;
                break;
            }
            final ReceiveOrClosed it = (ReceiveOrClosed)first$iv;
            final int n = 0;
            if (it instanceof Closed && !first$iv.isRemoved()) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            final LockFreeLinkedListNode next$iv = first$iv.removeOrNext();
            if (next$iv == null) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            next$iv.helpRemovePrev();
        }
        return (ReceiveOrClosed<E>)lockFreeLinkedListNode;
    }
    
    @NotNull
    protected final TryOfferDesc<E> describeTryOffer(final E element) {
        return new TryOfferDesc<E>(element, this.queue);
    }
    
    @NotNull
    @Override
    public final SelectClause2<E, SendChannel<E>> getOnSend() {
        return (SelectClause2<E, SendChannel<E>>)new AbstractSendChannel$onSend.AbstractSendChannel$onSend$1(this);
    }
    
    private final <R> void registerSelectSend(final SelectInstance<? super R> select, final E element, final Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            if (this.isFullImpl()) {
                final SendSelect node = new SendSelect(element, (AbstractSendChannel<Object>)this, (SelectInstance<? super Object>)select, block);
                final Object enqueueResult = this.enqueueSend(node);
                if (enqueueResult == null) {
                    select.disposeOnSelect(node);
                    return;
                }
                if (enqueueResult instanceof Closed) {
                    throw StackTraceRecoveryKt.recoverStackTrace(this.helpCloseAndGetSendException(element, (Closed<?>)enqueueResult));
                }
                if (enqueueResult != AbstractChannelKt.ENQUEUE_FAILED) {
                    if (!(enqueueResult instanceof Receive)) {
                        throw new IllegalStateException(("enqueueSend returned " + enqueueResult + ' ').toString());
                    }
                }
            }
            final Object offerResult = this.offerSelectInternal(element, select);
            if (offerResult == SelectKt.getALREADY_SELECTED()) {
                return;
            }
            if (offerResult == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (offerResult == AtomicKt.RETRY_ATOMIC) {
                continue;
            }
            if (offerResult == AbstractChannelKt.OFFER_SUCCESS) {
                UndispatchedKt.startCoroutineUnintercepted((Function2<? super AbstractSendChannel, ? super Continuation<? super Object>, ?>)block, this, select.getCompletion());
                return;
            }
            if (offerResult instanceof Closed) {
                throw StackTraceRecoveryKt.recoverStackTrace(this.helpCloseAndGetSendException(element, (Closed<?>)offerResult));
            }
            throw new IllegalStateException(("offerSelectInternal returned " + offerResult).toString());
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this) + '{' + this.getQueueDebugStateString() + '}' + this.getBufferDebugString();
    }
    
    private final String getQueueDebugStateString() {
        final LockFreeLinkedListNode head = this.queue.getNextNode();
        if (head == this.queue) {
            return "EmptyQueue";
        }
        final LockFreeLinkedListNode lockFreeLinkedListNode = head;
        String result = (lockFreeLinkedListNode instanceof Closed) ? head.toString() : ((lockFreeLinkedListNode instanceof Receive) ? "ReceiveQueued" : ((lockFreeLinkedListNode instanceof Send) ? "SendQueued" : ("UNEXPECTED:" + head)));
        final LockFreeLinkedListNode tail = this.queue.getPrevNode();
        if (tail != head) {
            result = result + ",queueSize=" + this.countQueueSize();
            if (tail instanceof Closed) {
                result = result + ",closedForSend=" + tail;
            }
        }
        return result;
    }
    
    private final int countQueueSize() {
        int size = 0;
        final LockFreeLinkedListHead this_$iv = this.queue;
        final int $i$f$forEach = 0;
        final Object next = this_$iv.getNext();
        if (next == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode cur$iv = (LockFreeLinkedListNode)next; Intrinsics.areEqual(cur$iv, this_$iv) ^ true; cur$iv = cur$iv.getNextNode()) {
            if (cur$iv instanceof LockFreeLinkedListNode) {
                final LockFreeLinkedListNode it = cur$iv;
                final int n = 0;
                size++;
            }
        }
        return size;
    }
    
    @NotNull
    protected String getBufferDebugString() {
        return "";
    }
    
    public AbstractSendChannel(@Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        this.onUndeliveredElement = (Function1<E, Unit>)onUndeliveredElement;
        this.queue = new LockFreeLinkedListHead();
        this.onCloseHandler = null;
    }
    
    static {
        onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(AbstractSendChannel.class, Object.class, "onCloseHandler");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AddLastDesc;", "queue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "failure", "", "affected", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static class SendBufferedDesc<E> extends AddLastDesc<SendBuffered<? extends E>>
    {
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            return (affected instanceof Closed) ? affected : ((affected instanceof ReceiveOrClosed) ? AbstractChannelKt.OFFER_FAILED : null);
        }
        
        public SendBufferedDesc(@NotNull final LockFreeLinkedListHead queue, final E element) {
            super(queue, new SendBuffered<Object>(element));
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011H\u0016R\u0012\u0010\u0005\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/RemoveFirstDesc;", "element", "queue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "Ljava/lang/Object;", "failure", "", "affected", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "onPrepare", "prepareOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/PrepareOp;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    protected static final class TryOfferDesc<E> extends RemoveFirstDesc<ReceiveOrClosed<? super E>>
    {
        @JvmField
        public final E element;
        
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            return (affected instanceof Closed) ? affected : ((affected instanceof ReceiveOrClosed) ? null : AbstractChannelKt.OFFER_FAILED);
        }
        
        @Nullable
        @Override
        public Object onPrepare(@NotNull final PrepareOp prepareOp) {
            final LockFreeLinkedListNode affected2 = prepareOp.affected;
            if (affected2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveOrClosed<E>");
            }
            final ReceiveOrClosed affected = (ReceiveOrClosed)affected2;
            final Symbol tryResumeReceive = affected.tryResumeReceive(this.element, prepareOp);
            if (tryResumeReceive == null) {
                return LockFreeLinkedList_commonKt.REMOVE_PREPARED;
            }
            final Symbol token = tryResumeReceive;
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
        
        public TryOfferDesc(final E element, @NotNull final LockFreeLinkedListHead queue) {
            super(queue);
            this.element = element;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u00032\u00020\u0004BV\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\t\u0012(\u0010\n\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0014\u0010\u0017\u001a\u00020\u00152\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0015H\u0016R7\u0010\n\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendSelect;", "E", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "pollResult", "channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel;", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/AbstractSendChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;", "getPollResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "completeResumeSend", "", "dispose", "resumeSendClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "undeliveredElement", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class SendSelect<E, R> extends Send implements DisposableHandle
    {
        private final E pollResult;
        @JvmField
        @NotNull
        public final AbstractSendChannel<E> channel;
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<SendChannel<? super E>, Continuation<? super R>, Object> block;
        
        @Nullable
        @Override
        public Symbol tryResumeSend(@Nullable final PrepareOp otherOp) {
            return (Symbol)this.select.trySelectOther(otherOp);
        }
        
        @Override
        public void completeResumeSend() {
            CancellableKt.startCoroutineCancellable$default(this.block, this.channel, this.select.getCompletion(), null, 4, null);
        }
        
        @Override
        public void dispose() {
            if (!this.remove()) {
                return;
            }
            this.undeliveredElement();
        }
        
        @Override
        public void resumeSendClosed(@NotNull final Closed<?> closed) {
            if (this.select.trySelect()) {
                this.select.resumeSelectWithException(closed.getSendException());
            }
        }
        
        @Override
        public void undeliveredElement() {
            final Function1<E, Unit> onUndeliveredElement = this.channel.onUndeliveredElement;
            if (onUndeliveredElement != null) {
                OnUndeliveredElementKt.callUndeliveredElement((Function1<? super Object, Unit>)onUndeliveredElement, this.getPollResult(), this.select.getCompletion().getContext());
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SendSelect@" + DebugStringsKt.getHexAddress(this) + '(' + this.getPollResult() + ")[" + this.channel + ", " + this.select + ']';
        }
        
        @Override
        public E getPollResult() {
            return this.pollResult;
        }
        
        public SendSelect(final E pollResult, @NotNull final AbstractSendChannel<E> channel, @NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ?> block) {
            this.pollResult = pollResult;
            this.channel = channel;
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<SendChannel<? super E>, Continuation<? super R>, Object>)block;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0014\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0012\u0010\u0003\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "element", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "pollResult", "", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "resumeSendClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class SendBuffered<E> extends Send
    {
        @JvmField
        public final E element;
        
        @Nullable
        @Override
        public Object getPollResult() {
            return this.element;
        }
        
        @Nullable
        @Override
        public Symbol tryResumeSend(@Nullable final PrepareOp otherOp) {
            final Symbol it = CancellableContinuationImplKt.RESUME_TOKEN;
            final int n = 0;
            if (otherOp != null) {
                otherOp.finishPrepare();
            }
            return it;
        }
        
        @Override
        public void completeResumeSend() {
        }
        
        @Override
        public void resumeSendClosed(@NotNull final Closed<?> closed) {
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SendBuffered@" + DebugStringsKt.getHexAddress(this) + '(' + this.element + ')';
        }
        
        public SendBuffered(final E element) {
            this.element = element;
        }
    }
}
