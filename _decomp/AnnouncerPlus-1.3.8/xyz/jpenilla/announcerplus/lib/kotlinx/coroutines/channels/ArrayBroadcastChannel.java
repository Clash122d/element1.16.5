// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ConcurrentKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.concurrent.locks.Lock;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000K2\b\u0012\u0004\u0012\u00028\u00000L:\u0001IB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\r2\u000e\u0010\u0007\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J4\u0010'\u001a\u00020\r2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$H\u0082\u0010¢\u0006\u0004\b'\u0010(R\u001e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0)8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\u000600j\u0002`18\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106R$\u0010;\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\b8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\b8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=R$\u0010A\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b?\u00106\"\u0004\b@\u0010\u0005R2\u0010D\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0Bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$`C8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER$\u0010H\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010:¨\u0006J" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;", "E", "", "capacity", "<init>", "(I)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", "cancelInternal", "checkSubOffers", "()V", "close", "", "computeMinHead", "()J", "index", "elementAt", "(J)Ljava/lang/Object;", "element", "", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "addSub", "removeSub", "updateHead", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;)V", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ReentrantLock;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "I", "getCapacity", "()I", "value", "getHead", "setHead", "(J)V", "head", "isBufferAlwaysFull", "()Z", "isBufferFull", "getSize", "setSize", "size", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SubscribersList;", "subscribers", "Ljava/util/List;", "getTail", "setTail", "tail", "Subscriber", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractSendChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BroadcastChannel;" })
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E>
{
    private final ReentrantLock bufferLock;
    private final Object[] buffer;
    private volatile long _head;
    private volatile long _tail;
    private volatile int _size;
    private final List<Subscriber<E>> subscribers;
    private final int capacity;
    
    private final long getHead() {
        return this._head;
    }
    
    private final void setHead(final long value) {
        this._head = value;
    }
    
    private final long getTail() {
        return this._tail;
    }
    
    private final void setTail(final long value) {
        this._tail = value;
    }
    
    private final int getSize() {
        return this._size;
    }
    
    private final void setSize(final int value) {
        this._size = value;
    }
    
    @Override
    protected boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected boolean isBufferFull() {
        return this.getSize() >= this.capacity;
    }
    
    @NotNull
    @Override
    public ReceiveChannel<E> openSubscription() {
        final Subscriber it = new Subscriber((ArrayBroadcastChannel<E>)this);
        final int n = 0;
        updateHead$default(this, it, null, 2, null);
        return it;
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        if (!super.close(cause)) {
            return false;
        }
        this.checkSubOffers();
        return true;
    }
    
    @Override
    public void cancel(@Nullable final CancellationException cause) {
        this.cancelInternal(cause);
    }
    
    private final boolean cancelInternal(final Throwable cause) {
        final boolean it = this.close(cause);
        final int n = 0;
        for (final Subscriber sub : this.subscribers) {
            sub.cancelInternal$kotlinx_coroutines_core(cause);
        }
        return it;
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        final ReentrantLock $this$withLock$iv = this.bufferLock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                final Closed it = closedForSend;
                final int n2 = 0;
                return it;
            }
            final int size = this.getSize();
            if (size >= this.capacity) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            final long tail = this.getTail();
            this.buffer[(int)(tail % this.capacity)] = element;
            this.setSize(size + 1);
            this.setTail(tail + 1L);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.checkSubOffers();
        return AbstractChannelKt.OFFER_SUCCESS;
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        final ReentrantLock $this$withLock$iv = this.bufferLock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                final Closed it = closedForSend;
                final int n2 = 0;
                return it;
            }
            final int size = this.getSize();
            if (size >= this.capacity) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            if (!select.trySelect()) {
                return SelectKt.getALREADY_SELECTED();
            }
            final long tail = this.getTail();
            this.buffer[(int)(tail % this.capacity)] = element;
            this.setSize(size + 1);
            this.setTail(tail + 1L);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.checkSubOffers();
        return AbstractChannelKt.OFFER_SUCCESS;
    }
    
    private final void checkSubOffers() {
        boolean updated = false;
        boolean hasSubs = false;
        for (final Subscriber sub : this.subscribers) {
            hasSubs = true;
            if (sub.checkOffer()) {
                updated = true;
            }
        }
        if (updated || !hasSubs) {
            updateHead$default(this, null, null, 3, null);
        }
    }
    
    private final void updateHead(Subscriber<E> addSub, Subscriber<E> removeSub) {
        while (true) {
            Object send = null;
            final ReentrantLock $this$withLock$iv = this.bufferLock;
            final int $i$f$withLock = 0;
            final Lock lock = $this$withLock$iv;
            lock.lock();
            Label_0409: {
                try {
                    final int n = 0;
                    if (addSub != null) {
                        addSub.setSubHead(this.getTail());
                        final boolean wasEmpty = this.subscribers.isEmpty();
                        this.subscribers.add(addSub);
                        if (!wasEmpty) {
                            return;
                        }
                    }
                    if (removeSub != null) {
                        this.subscribers.remove(removeSub);
                        if (this.getHead() != removeSub.getSubHead()) {
                            return;
                        }
                    }
                    final long minHead = this.computeMinHead();
                    final long tail = this.getTail();
                    long head = this.getHead();
                    final long targetHead = RangesKt___RangesKt.coerceAtMost(minHead, tail);
                    if (targetHead <= head) {
                        return;
                    }
                    int size = this.getSize();
                    while (head < targetHead) {
                        this.buffer[(int)(head % this.capacity)] = null;
                        final boolean wasFull = size >= this.capacity;
                        ++head;
                        this.setHead(head);
                        this.setSize(--size);
                        if (wasFull) {
                            while (true) {
                                final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
                                if (takeFirstSendOrPeekClosed == null) {
                                    break;
                                }
                                send = takeFirstSendOrPeekClosed;
                                if (send instanceof Closed) {
                                    break;
                                }
                                final Object object = send;
                                Intrinsics.checkNotNull(object);
                                final Symbol token = ((Send)object).tryResumeSend(null);
                                if (token == null) {
                                    continue;
                                }
                                if (DebugKt.getASSERTIONS_ENABLED()) {
                                    final int n2 = 0;
                                    if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                                        throw new AssertionError();
                                    }
                                }
                                final Object[] buffer = this.buffer;
                                final int n3 = (int)(tail % this.capacity);
                                final Object o = send;
                                if (o == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
                                }
                                buffer[n3] = ((Send)o).getPollResult();
                                this.setSize(size + 1);
                                this.setTail(tail + 1L);
                                final Unit instance = Unit.INSTANCE;
                                break Label_0409;
                            }
                        }
                    }
                    return;
                }
                finally {
                    lock.unlock();
                }
            }
            final Object object2 = send;
            Intrinsics.checkNotNull(object2);
            ((Send)object2).completeResumeSend();
            this.checkSubOffers();
            addSub = null;
            removeSub = null;
        }
    }
    
    static /* synthetic */ void updateHead$default(final ArrayBroadcastChannel arrayBroadcastChannel, Subscriber addSub, Subscriber removeSub, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            addSub = null;
        }
        if ((n & 0x2) != 0x0) {
            removeSub = null;
        }
        arrayBroadcastChannel.updateHead(addSub, removeSub);
    }
    
    private final long computeMinHead() {
        long minHead = Long.MAX_VALUE;
        for (final Subscriber sub : this.subscribers) {
            minHead = RangesKt___RangesKt.coerceAtMost(minHead, sub.getSubHead());
        }
        return minHead;
    }
    
    private final E elementAt(final long index) {
        return (E)this.buffer[(int)(index % this.capacity)];
    }
    
    @NotNull
    @Override
    protected String getBufferDebugString() {
        return "(buffer:capacity=" + this.buffer.length + ",size=" + this.getSize() + ')';
    }
    
    public final int getCapacity() {
        return this.capacity;
    }
    
    public ArrayBroadcastChannel(final int capacity) {
        super(null);
        this.capacity = capacity;
        if (this.capacity < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + this.capacity + " was specified").toString());
        }
        this.bufferLock = new ReentrantLock();
        this.buffer = new Object[this.capacity];
        this._head = 0L;
        this._tail = 0L;
        this._size = 0;
        this.subscribers = ConcurrentKt.subscriberList();
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010'2\b\u0012\u0004\u0012\u00028\u00010(B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00068T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\bR\u0016\u0010\u0018\u001a\u00020\u00068T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0016\u0010\u0019\u001a\u00020\u00068T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\bR\u0016\u0010\u001a\u001a\u00020\u00068T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00060\"j\u0002`#8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;", "broadcastChannel", "<init>", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "", "checkOffer", "()Z", "", "cause", "close", "(Ljava/lang/Throwable;)Z", "needsToCheckOfferWithoutLock", "", "peekUnderLock", "()Ljava/lang/Object;", "pollInternal", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;", "isBufferAlwaysEmpty", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "", "value", "getSubHead", "()J", "setSubHead", "(J)V", "subHead", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ReentrantLock;", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;" })
    private static final class Subscriber<E> extends AbstractChannel<E> implements ReceiveChannel<E>
    {
        private final ReentrantLock subLock;
        private volatile long _subHead;
        private final ArrayBroadcastChannel<E> broadcastChannel;
        
        public final long getSubHead() {
            return this._subHead;
        }
        
        public final void setSubHead(final long value) {
            this._subHead = value;
        }
        
        @Override
        protected boolean isBufferAlwaysEmpty() {
            return false;
        }
        
        @Override
        protected boolean isBufferEmpty() {
            return this.getSubHead() >= ((ArrayBroadcastChannel<Object>)this.broadcastChannel).getTail();
        }
        
        @Override
        protected boolean isBufferAlwaysFull() {
            throw new IllegalStateException("Should not be used".toString());
        }
        
        @Override
        protected boolean isBufferFull() {
            throw new IllegalStateException("Should not be used".toString());
        }
        
        @Override
        public boolean close(@Nullable final Throwable cause) {
            final boolean wasClosed = super.close(cause);
            if (wasClosed) {
                ArrayBroadcastChannel.updateHead$default((ArrayBroadcastChannel<Object>)this.broadcastChannel, null, this, 1, null);
                final ReentrantLock $this$withLock$iv = this.subLock;
                final int $i$f$withLock = 0;
                final Lock lock = $this$withLock$iv;
                lock.lock();
                try {
                    final int n = 0;
                    this.setSubHead(((ArrayBroadcastChannel<Object>)this.broadcastChannel).getTail());
                    final Unit instance = Unit.INSTANCE;
                }
                finally {
                    lock.unlock();
                }
            }
            return wasClosed;
        }
        
        public final boolean checkOffer() {
            boolean updated = false;
            Closed closed = null;
            while (this.needsToCheckOfferWithoutLock()) {
                if (!this.subLock.tryLock()) {
                    break;
                }
                ReceiveOrClosed receive = null;
                Object result = null;
                try {
                    result = this.peekUnderLock();
                    if (result == AbstractChannelKt.POLL_FAILED) {
                        continue;
                    }
                    if (result instanceof Closed) {
                        closed = (Closed)result;
                        break;
                    }
                    final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
                    if (takeFirstReceiveOrPeekClosed == null) {
                        break;
                    }
                    receive = takeFirstReceiveOrPeekClosed;
                    if (receive instanceof Closed) {
                        break;
                    }
                    final Symbol tryResumeReceive = receive.tryResumeReceive(result, null);
                    if (tryResumeReceive == null) {
                        continue;
                    }
                    final Symbol token = tryResumeReceive;
                    if (DebugKt.getASSERTIONS_ENABLED()) {
                        final int n = 0;
                        if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                            throw new AssertionError();
                        }
                    }
                    final long subHead = this.getSubHead();
                    this.setSubHead(subHead + 1L);
                    updated = true;
                }
                finally {
                    this.subLock.unlock();
                }
                final ReceiveOrClosed object = receive;
                Intrinsics.checkNotNull(object);
                object.completeResumeReceive(result);
            }
            final Closed closed2 = closed;
            if (closed2 != null) {
                final Closed it = closed2;
                final int n2 = 0;
                this.close(it.closeCause);
            }
            return updated;
        }
        
        @Nullable
        @Override
        protected Object pollInternal() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: istore_1        /* updated */
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subLock:Ljava/util/concurrent/locks/ReentrantLock;
            //     6: astore_3        /* $this$withLock$iv */
            //     7: iconst_0       
            //     8: istore          $i$f$withLock
            //    10: aload_3         /* $this$withLock$iv */
            //    11: checkcast       Ljava/util/concurrent/locks/Lock;
            //    14: astore          5
            //    16: iconst_0       
            //    17: istore          6
            //    19: iconst_0       
            //    20: istore          7
            //    22: aload           5
            //    24: invokeinterface java/util/concurrent/locks/Lock.lock:()V
            //    29: nop            
            //    30: iconst_0       
            //    31: istore          $i$a$-withLock-ArrayBroadcastChannel$Subscriber$pollInternal$result$1
            //    33: aload_0         /* this */
            //    34: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.peekUnderLock:()Ljava/lang/Object;
            //    37: astore          result
            //    39: nop            
            //    40: aload           result
            //    42: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //    45: ifeq            51
            //    48: goto            78
            //    51: aload           result
            //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannelKt.POLL_FAILED:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
            //    56: if_acmpne       62
            //    59: goto            78
            //    62: aload_0         /* this */
            //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.getSubHead:()J
            //    66: lstore          subHead
            //    68: aload_0         /* this */
            //    69: lload           subHead
            //    71: lconst_1       
            //    72: ladd           
            //    73: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.setSubHead:(J)V
            //    76: iconst_1       
            //    77: istore_1        /* updated */
            //    78: aload           result
            //    80: nop            
            //    81: astore          7
            //    83: aload           5
            //    85: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //    90: aload           7
            //    92: goto            107
            //    95: astore          7
            //    97: aload           5
            //    99: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   104: aload           7
            //   106: athrow         
            //   107: nop            
            //   108: astore_2        /* result */
            //   109: aload_2         /* result */
            //   110: dup            
            //   111: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //   114: ifne            119
            //   117: pop            
            //   118: aconst_null    
            //   119: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //   122: dup            
            //   123: ifnull          152
            //   126: astore_3       
            //   127: iconst_0       
            //   128: istore          4
            //   130: iconst_0       
            //   131: istore          5
            //   133: aload_3        
            //   134: astore          it
            //   136: iconst_0       
            //   137: istore          $i$a$-also-ArrayBroadcastChannel$Subscriber$pollInternal$1
            //   139: aload_0         /* this */
            //   140: aload           it
            //   142: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.close:(Ljava/lang/Throwable;)Z
            //   148: pop            
            //   149: goto            153
            //   152: pop            
            //   153: aload_0         /* this */
            //   154: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.checkOffer:()Z
            //   157: ifeq            162
            //   160: iconst_1       
            //   161: istore_1        /* updated */
            //   162: iload_1         /* updated */
            //   163: ifeq            177
            //   166: aload_0         /* this */
            //   167: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.broadcastChannel:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;
            //   170: aconst_null    
            //   171: aconst_null    
            //   172: iconst_3       
            //   173: aconst_null    
            //   174: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel.updateHead$default:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;ILjava/lang/Object;)V
            //   177: aload_2         /* result */
            //   178: areturn        
            //    StackMapTable: 00 0A FF 00 33 00 0A 07 00 02 01 00 07 00 73 01 07 00 62 01 01 01 07 00 4E 00 00 0A 0F FF 00 10 00 07 07 00 02 01 00 07 00 73 01 07 00 62 01 00 01 07 00 57 FF 00 0B 00 0A 07 00 02 01 00 07 00 73 01 07 00 62 01 07 00 4E 01 07 00 4E 00 01 07 00 4E FF 00 0B 00 0A 07 00 02 01 07 00 4E 07 00 73 01 07 00 62 01 07 00 4E 01 07 00 4E 00 01 07 00 4E 60 07 00 7C FF 00 00 00 0A 07 00 02 01 07 00 4E 07 00 4E 01 00 00 00 01 07 00 4E 00 00 08 0E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  29     83     95     107    Any
            //  95     97     95     107    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
            //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
            //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        @Override
        protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: istore_2        /* updated */
            //     2: aload_0         /* this */
            //     3: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subLock:Ljava/util/concurrent/locks/ReentrantLock;
            //     6: astore          $this$withLock$iv
            //     8: iconst_0       
            //     9: istore          $i$f$withLock
            //    11: aload           $this$withLock$iv
            //    13: checkcast       Ljava/util/concurrent/locks/Lock;
            //    16: astore          6
            //    18: iconst_0       
            //    19: istore          7
            //    21: iconst_0       
            //    22: istore          8
            //    24: aload           6
            //    26: invokeinterface java/util/concurrent/locks/Lock.lock:()V
            //    31: nop            
            //    32: iconst_0       
            //    33: istore          $i$a$-withLock-ArrayBroadcastChannel$Subscriber$pollSelectInternal$result$1
            //    35: aload_0         /* this */
            //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.peekUnderLock:()Ljava/lang/Object;
            //    39: astore          result
            //    41: nop            
            //    42: aload           result
            //    44: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //    47: ifeq            53
            //    50: goto            97
            //    53: aload           result
            //    55: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannelKt.POLL_FAILED:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
            //    58: if_acmpne       64
            //    61: goto            97
            //    64: aload_1         /* select */
            //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance.trySelect:()Z
            //    70: ifne            81
            //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.getALREADY_SELECTED:()Ljava/lang/Object;
            //    76: astore          result
            //    78: goto            97
            //    81: aload_0         /* this */
            //    82: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.getSubHead:()J
            //    85: lstore          subHead
            //    87: aload_0         /* this */
            //    88: lload           subHead
            //    90: lconst_1       
            //    91: ladd           
            //    92: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.setSubHead:(J)V
            //    95: iconst_1       
            //    96: istore_2        /* updated */
            //    97: aload           result
            //    99: nop            
            //   100: astore          8
            //   102: aload           6
            //   104: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   109: aload           8
            //   111: goto            126
            //   114: astore          8
            //   116: aload           6
            //   118: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   123: aload           8
            //   125: athrow         
            //   126: nop            
            //   127: astore_3        /* result */
            //   128: aload_3         /* result */
            //   129: dup            
            //   130: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //   133: ifne            138
            //   136: pop            
            //   137: aconst_null    
            //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;
            //   141: dup            
            //   142: ifnull          173
            //   145: astore          4
            //   147: iconst_0       
            //   148: istore          5
            //   150: iconst_0       
            //   151: istore          6
            //   153: aload           4
            //   155: astore          it
            //   157: iconst_0       
            //   158: istore          $i$a$-also-ArrayBroadcastChannel$Subscriber$pollSelectInternal$1
            //   160: aload_0         /* this */
            //   161: aload           it
            //   163: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //   166: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.close:(Ljava/lang/Throwable;)Z
            //   169: pop            
            //   170: goto            174
            //   173: pop            
            //   174: aload_0         /* this */
            //   175: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.checkOffer:()Z
            //   178: ifeq            183
            //   181: iconst_1       
            //   182: istore_2        /* updated */
            //   183: iload_2         /* updated */
            //   184: ifeq            198
            //   187: aload_0         /* this */
            //   188: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.broadcastChannel:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;
            //   191: aconst_null    
            //   192: aconst_null    
            //   193: iconst_3       
            //   194: aconst_null    
            //   195: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel.updateHead$default:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;ILjava/lang/Object;)V
            //   198: aload_3         /* result */
            //   199: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance<*>;)Ljava/lang/Object;
            //    StackMapTable: 00 0B FF 00 35 00 0B 07 00 02 07 00 C5 01 00 07 00 73 01 07 00 62 01 01 01 07 00 4E 00 00 0A 10 0F FF 00 10 00 08 07 00 02 07 00 C5 01 00 07 00 73 01 07 00 62 01 00 01 07 00 57 FF 00 0B 00 0B 07 00 02 07 00 C5 01 00 07 00 73 01 07 00 62 01 07 00 4E 01 07 00 4E 00 01 07 00 4E FF 00 0B 00 0B 07 00 02 07 00 C5 01 07 00 4E 07 00 73 01 07 00 62 01 07 00 4E 01 07 00 4E 00 01 07 00 4E 62 07 00 7C FF 00 00 00 0B 07 00 02 07 00 C5 01 07 00 4E 07 00 4E 01 00 00 00 01 07 00 4E 00 00 08 0E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  31     102    114    126    Any
            //  114    116    114    126    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
            //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
            //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final boolean needsToCheckOfferWithoutLock() {
            return this.getClosedForReceive() == null && (!this.isBufferEmpty() || this.broadcastChannel.getClosedForReceive() != null);
        }
        
        private final Object peekUnderLock() {
            final long subHead = this.getSubHead();
            final Closed closedBroadcast = this.broadcastChannel.getClosedForReceive();
            final long tail = ((ArrayBroadcastChannel<Object>)this.broadcastChannel).getTail();
            if (subHead >= tail) {
                Object poll_FAILED;
                Closed closedForReceive;
                if ((closedForReceive = (Closed)(poll_FAILED = closedBroadcast)) == null) {
                    poll_FAILED = (closedForReceive = this.getClosedForReceive());
                }
                if (closedForReceive == null) {
                    poll_FAILED = AbstractChannelKt.POLL_FAILED;
                }
                return poll_FAILED;
            }
            final Object result = ((ArrayBroadcastChannel<Object>)this.broadcastChannel).elementAt(subHead);
            final Closed closedSub = this.getClosedForReceive();
            if (closedSub != null) {
                return closedSub;
            }
            return result;
        }
        
        public Subscriber(@NotNull final ArrayBroadcastChannel<E> broadcastChannel) {
            super(null);
            this.broadcastChannel = broadcastChannel;
            this.subLock = new ReentrantLock();
            this._subHead = 0L;
        }
    }
}
