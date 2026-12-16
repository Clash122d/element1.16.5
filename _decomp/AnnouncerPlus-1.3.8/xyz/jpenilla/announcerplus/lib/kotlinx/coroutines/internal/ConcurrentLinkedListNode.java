// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\t\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u001aB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u0004\u0018\u00018\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0007J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u00020\b8F@\u0006¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00008B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0019\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0002\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010 \u001a\u00020\b8&@&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\nR\u0016\u0010\"\u001a\u00028\u00008B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0016¨\u0006#" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;", "N", "prev", "<init>", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)V", "", "cleanPrev", "()V", "", "markAsClosed", "()Z", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "onClosedAction", "nextOrIfClosed", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "remove", "value", "trySetNext", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z", "isTail", "getLeftmostAliveNode", "()Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "leftmostAliveNode", "getNext", "next", "", "getNextOrClosed", "()Ljava/lang/Object;", "nextOrClosed", "getPrev", "getRemoved", "removed", "getRightmostAliveNode", "rightmostAliveNode", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>>
{
    private volatile Object _next;
    private static final AtomicReferenceFieldUpdater _next$FU;
    private volatile Object _prev;
    private static final AtomicReferenceFieldUpdater _prev$FU;
    
    private final Object getNextOrClosed() {
        return this._next;
    }
    
    @Nullable
    public final N nextOrIfClosed(@NotNull final Function0 onClosedAction) {
        final int $i$f$nextOrIfClosed = 0;
        final Object it = this.getNextOrClosed();
        final int n = 0;
        if (it == ConcurrentLinkedListKt.access$getCLOSED$p()) {
            onClosedAction.invoke();
            throw new KotlinNothingValueException();
        }
        return (N)it;
    }
    
    @Nullable
    public final N getNext() {
        final ConcurrentLinkedListNode this_$iv = this;
        final int $i$f$nextOrIfClosed = 0;
        final Object it$iv = this_$iv.getNextOrClosed();
        final int n = 0;
        if (it$iv == ConcurrentLinkedListKt.access$getCLOSED$p()) {
            final int n2 = 0;
            return null;
        }
        return (N)it$iv;
    }
    
    public final boolean trySetNext(@NotNull final N value) {
        return ConcurrentLinkedListNode._next$FU.compareAndSet(this, null, value);
    }
    
    public final boolean isTail() {
        return this.getNext() == null;
    }
    
    @Nullable
    public final N getPrev() {
        return (N)this._prev;
    }
    
    public final void cleanPrev() {
        ConcurrentLinkedListNode._prev$FU.lazySet(this, null);
    }
    
    public final boolean markAsClosed() {
        return ConcurrentLinkedListNode._next$FU.compareAndSet(this, null, ConcurrentLinkedListKt.access$getCLOSED$p());
    }
    
    public abstract boolean getRemoved();
    
    public final void remove() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this.getRemoved()) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (this.isTail()) {
                throw new AssertionError();
            }
        }
        while (true) {
            final ConcurrentLinkedListNode prev = this.getLeftmostAliveNode();
            final ConcurrentLinkedListNode next = this.getRightmostAliveNode();
            if ((next._prev = prev) != null) {
                prev._next = next;
            }
            if (next.getRemoved()) {
                continue;
            }
            if (prev != null && prev.getRemoved()) {
                continue;
            }
            break;
        }
    }
    
    private final N getLeftmostAliveNode() {
        ConcurrentLinkedListNode cur;
        for (cur = this.getPrev(); cur != null && cur.getRemoved(); cur = (ConcurrentLinkedListNode)cur._prev) {}
        return (N)cur;
    }
    
    private final N getRightmostAliveNode() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.isTail()) {
                throw new AssertionError();
            }
        }
        final Object next = this.getNext();
        Intrinsics.checkNotNull(next);
        ConcurrentLinkedListNode cur;
        ConcurrentLinkedListNode next2;
        for (cur = (ConcurrentLinkedListNode)next; cur.getRemoved(); cur = next2) {
            next2 = cur.getNext();
            Intrinsics.checkNotNull(next2);
        }
        return (N)cur;
    }
    
    public ConcurrentLinkedListNode(@Nullable final N prev) {
        this._next = null;
        this._prev = prev;
    }
    
    static {
        _next$FU = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next");
        _prev$FU = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev");
    }
}
