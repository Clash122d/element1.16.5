// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\f\b\u0017\u0018\u00002\u00020C:\u0005JKLMNB\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u0003¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000b\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000f\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0003\u0012\u0004\u0012\u00020\t0\rH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0003\u0012\u0004\u0012\u00020\t0\r2\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\f\b\u0000\u0010\u001c*\u00060\u0000j\u0002`\u00032\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00030 ¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\u00060\u0000j\u0002`\u00032\n\u0010#\u001a\u00060\u0000j\u0002`\u0003H\u0082\u0010¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0002¢\u0006\u0004\b&\u0010\u0007J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0002J\u000f\u0010(\u001a\u00020\u0005H\u0001¢\u0006\u0004\b(\u0010\u0002J,\u0010*\u001a\u00020)2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0081\b¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J.\u00100\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001c\u0018\u00012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\rH\u0086\b¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003¢\u0006\u0004\b2\u0010-J\u0017\u00103\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0001¢\u0006\u0004\b3\u0010-J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J/\u0010<\u001a\u00020;2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u00032\u0006\u0010:\u001a\u00020)H\u0001¢\u0006\u0004\b<\u0010=J'\u0010A\u001a\u00020\u00052\n\u0010>\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0000¢\u0006\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\t8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010/R\u0013\u0010\u0013\u001a\u00020C8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00038F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010-R\u0017\u0010I\u001a\u00060\u0000j\u0002`\u00038F@\u0006¢\u0006\u0006\u001a\u0004\bH\u0010-¨\u0006O" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "<init>", "()V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "current", "findPrevNonRemoved", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "helpRemove", "helpRemovePrev", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "nextIfRemoved", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "remove", "()Z", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "removeOrNext", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "", "getNext", "()Ljava/lang/Object;", "getNextNode", "nextNode", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "PrepareOp", "RemoveFirstDesc", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@InternalCoroutinesApi
public class LockFreeLinkedListNode
{
    volatile Object _next;
    static final AtomicReferenceFieldUpdater _next$FU;
    volatile Object _prev;
    static final AtomicReferenceFieldUpdater _prev$FU;
    private volatile Object _removedRef;
    private static final AtomicReferenceFieldUpdater _removedRef$FU;
    
    private final Removed removed() {
        Removed removed;
        if ((removed = (Removed)this._removedRef) == null) {
            final Removed it = new Removed(this);
            final int n = 0;
            LockFreeLinkedListNode._removedRef$FU.lazySet(this, it);
            removed = it;
        }
        return removed;
    }
    
    @PublishedApi
    @NotNull
    public final CondAddOp makeCondAddOp(@NotNull final LockFreeLinkedListNode node, @NotNull final Function0<Boolean> condition) {
        final int $i$f$makeCondAddOp = 0;
        return (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
    }
    
    public boolean isRemoved() {
        return this.getNext() instanceof Removed;
    }
    
    @NotNull
    public final Object getNext() {
        final LockFreeLinkedListNode $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object next;
        while (true) {
            next = $this$loop$iv._next;
            final int n = 0;
            if (!(next instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor)next).perform(this);
        }
        return next;
    }
    
    @NotNull
    public final LockFreeLinkedListNode getNextNode() {
        return LockFreeLinkedListKt.unwrap(this.getNext());
    }
    
    @NotNull
    public final LockFreeLinkedListNode getPrevNode() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        if ((lockFreeLinkedListNode = this.correctPrev(null)) == null) {
            lockFreeLinkedListNode = this.findPrevNonRemoved((LockFreeLinkedListNode)this._prev);
        }
        return lockFreeLinkedListNode;
    }
    
    private final LockFreeLinkedListNode findPrevNonRemoved(LockFreeLinkedListNode current) {
        while (current.isRemoved()) {
            current = (LockFreeLinkedListNode)current._prev;
        }
        return current;
    }
    
    public final boolean addOneIfEmpty(@NotNull final LockFreeLinkedListNode node) {
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, this);
        while (true) {
            final Object next = this.getNext();
            if (next != this) {
                return false;
            }
            if (LockFreeLinkedListNode._next$FU.compareAndSet(this, this, node)) {
                node.finishAdd(this);
                return true;
            }
        }
    }
    
    public final void addLast(@NotNull final LockFreeLinkedListNode node) {
        while (!this.getPrevNode().addNext(node, this)) {}
    }
    
    @NotNull
    public final <T extends LockFreeLinkedListNode> AddLastDesc<T> describeAddLast(@NotNull final T node) {
        return new AddLastDesc<T>(this, node);
    }
    
    public final boolean addLastIf(@NotNull final LockFreeLinkedListNode node, @NotNull final Function0<Boolean> condition) {
        final int $i$f$addLastIf = 0;
        final LockFreeLinkedListNode this_$iv = this;
        final int $i$f$makeCondAddOp = 0;
        final CondAddOp condAdd = (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
        while (true) {
            final LockFreeLinkedListNode prev = this.getPrevNode();
            switch (prev.tryCondAddNext(node, this, condAdd)) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    public final boolean addLastIfPrev(@NotNull final LockFreeLinkedListNode node, @NotNull final Function1<? super LockFreeLinkedListNode, Boolean> predicate) {
        final int $i$f$addLastIfPrev = 0;
        while (true) {
            final LockFreeLinkedListNode prev = this.getPrevNode();
            if (!predicate.invoke(prev)) {
                return false;
            }
            if (prev.addNext(node, this)) {
                return true;
            }
        }
    }
    
    public final boolean addLastIfPrevAndIf(@NotNull final LockFreeLinkedListNode node, @NotNull final Function1<? super LockFreeLinkedListNode, Boolean> predicate, @NotNull final Function0<Boolean> condition) {
        final int $i$f$addLastIfPrevAndIf = 0;
        final LockFreeLinkedListNode this_$iv = this;
        final int $i$f$makeCondAddOp = 0;
        final CondAddOp condAdd = (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
        while (true) {
            final LockFreeLinkedListNode prev = this.getPrevNode();
            if (!predicate.invoke(prev)) {
                return false;
            }
            switch (prev.tryCondAddNext(node, this, condAdd)) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    @PublishedApi
    public final boolean addNext(@NotNull final LockFreeLinkedListNode node, @NotNull final LockFreeLinkedListNode next) {
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, next);
        if (!LockFreeLinkedListNode._next$FU.compareAndSet(this, next, node)) {
            return false;
        }
        node.finishAdd(next);
        return true;
    }
    
    @PublishedApi
    public final int tryCondAddNext(@NotNull final LockFreeLinkedListNode node, @NotNull final LockFreeLinkedListNode next, @NotNull final CondAddOp condAdd) {
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, next);
        condAdd.oldNext = next;
        if (!LockFreeLinkedListNode._next$FU.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return (condAdd.perform(this) == null) ? 1 : 2;
    }
    
    public boolean remove() {
        return this.removeOrNext() == null;
    }
    
    @PublishedApi
    @Nullable
    public final LockFreeLinkedListNode removeOrNext() {
        while (true) {
            final Object next = this.getNext();
            if (next instanceof Removed) {
                return ((Removed)next).ref;
            }
            if (next == this) {
                return (LockFreeLinkedListNode)next;
            }
            final Object o = next;
            if (o == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final Removed removed = ((LockFreeLinkedListNode)o).removed();
            if (LockFreeLinkedListNode._next$FU.compareAndSet(this, next, removed)) {
                ((LockFreeLinkedListNode)next).correctPrev(null);
                return null;
            }
        }
    }
    
    public final void helpRemove() {
        final Object next = this.getNext();
        if (next == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Removed");
        }
        ((Removed)next).ref.correctPrev(null);
    }
    
    @PublishedApi
    public final void helpRemovePrev() {
        LockFreeLinkedListNode node = this;
        while (true) {
            final Object next = node.getNext();
            if (!(next instanceof Removed)) {
                break;
            }
            node = ((Removed)next).ref;
        }
        node.correctPrev(null);
    }
    
    @Nullable
    public final LockFreeLinkedListNode removeFirstOrNull() {
        while (true) {
            final Object next = this.getNext();
            if (next == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first = (LockFreeLinkedListNode)next;
            if (first == this) {
                return null;
            }
            if (first.remove()) {
                return first;
            }
            first.helpRemove();
        }
    }
    
    @NotNull
    public final RemoveFirstDesc<LockFreeLinkedListNode> describeRemoveFirst() {
        return new RemoveFirstDesc<LockFreeLinkedListNode>(this);
    }
    
    private final void finishAdd(final LockFreeLinkedListNode next) {
        final LockFreeLinkedListNode $this$loop$iv = next;
        final int $i$f$loop = 0;
        while (true) {
            final LockFreeLinkedListNode nextPrev = (LockFreeLinkedListNode)$this$loop$iv._prev;
            final int n = 0;
            if (this.getNext() != next) {
                return;
            }
            if (LockFreeLinkedListNode._prev$FU.compareAndSet(next, nextPrev, this)) {
                if (this.isRemoved()) {
                    next.correctPrev(null);
                }
            }
        }
    }
    
    @Nullable
    protected LockFreeLinkedListNode nextIfRemoved() {
        Object next;
        if (!((next = this.getNext()) instanceof Removed)) {
            next = null;
        }
        final Removed removed = (Removed)next;
        return (removed != null) ? removed.ref : null;
    }
    
    private final LockFreeLinkedListNode correctPrev(final OpDescriptor op) {
        while (true) {
            LockFreeLinkedListNode prev;
            final LockFreeLinkedListNode oldPrev = prev = (LockFreeLinkedListNode)this._prev;
            LockFreeLinkedListNode last = null;
            while (true) {
                final Object prevNext = prev._next;
                if (prevNext == this) {
                    if (oldPrev == prev) {
                        return prev;
                    }
                    if (!LockFreeLinkedListNode._prev$FU.compareAndSet(this, oldPrev, prev)) {
                        break;
                    }
                    return prev;
                }
                else {
                    if (this.isRemoved()) {
                        return null;
                    }
                    if (prevNext == op) {
                        return prev;
                    }
                    if (prevNext instanceof OpDescriptor) {
                        if (op != null && op.isEarlierThan((OpDescriptor)prevNext)) {
                            return null;
                        }
                        ((OpDescriptor)prevNext).perform(prev);
                        break;
                    }
                    else if (prevNext instanceof Removed) {
                        if (last != null) {
                            if (!LockFreeLinkedListNode._next$FU.compareAndSet(last, prev, ((Removed)prevNext).ref)) {
                                break;
                            }
                            prev = last;
                            last = null;
                        }
                        else {
                            prev = (LockFreeLinkedListNode)prev._prev;
                        }
                    }
                    else {
                        last = prev;
                        final Object o = prevNext;
                        if (o == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                        }
                        prev = (LockFreeLinkedListNode)o;
                    }
                }
            }
        }
    }
    
    public final void validateNode$kotlinx_coroutines_core(@NotNull final LockFreeLinkedListNode prev, @NotNull final LockFreeLinkedListNode next) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (prev != this._prev) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (next != this._next) {
                throw new AssertionError();
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }
    
    public LockFreeLinkedListNode() {
        this._next = this;
        this._prev = this;
        this._removedRef = null;
    }
    
    static {
        _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
        _prev$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
        _removedRef$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    @PublishedApi
    public abstract static class CondAddOp extends AtomicOp<LockFreeLinkedListNode>
    {
        @JvmField
        @Nullable
        public LockFreeLinkedListNode oldNext;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode newNode;
        
        @Override
        public void complete(@NotNull final LockFreeLinkedListNode affected, @Nullable final Object failure) {
            final boolean success = failure == null;
            final LockFreeLinkedListNode update = success ? this.newNode : this.oldNext;
            if (update != null && LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, update) && success) {
                final LockFreeLinkedListNode newNode = this.newNode;
                final LockFreeLinkedListNode oldNext = this.oldNext;
                Intrinsics.checkNotNull(oldNext);
                newNode.finishAdd(oldNext);
            }
        }
        
        public CondAddOp(@NotNull final LockFreeLinkedListNode newNode) {
            this.newNode = newNode;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020!B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0001j\u0002`\u00022\n\u0010\t\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\b\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\t\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u00102\n\u0010\b\u001a\u00060\u0001j\u0002`\u00022\n\u0010\t\u001a\u00060\u0001j\u0002`\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u00028\u00008\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001e\u0010\u001f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u0004\u001a\u00060\u0001j\u0002`\u00028\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001d¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "T", "queue", "node", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "next", "", "finishOnSuccess", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "prepareOp", "finishPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)V", "", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "getOriginalNext", "originalNext", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;" })
    public static class AddLastDesc<T extends LockFreeLinkedListNode> extends AbstractAtomicDesc
    {
        private volatile Object _affectedNode;
        private static final AtomicReferenceFieldUpdater _affectedNode$FU;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode queue;
        @JvmField
        @NotNull
        public final T node;
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            return this.queue.correctPrev(op);
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getAffectedNode() {
            return (LockFreeLinkedListNode)this._affectedNode;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getOriginalNext() {
            return this.queue;
        }
        
        @Override
        protected boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            return next != this.queue;
        }
        
        @Override
        public void finishPrepare(@NotNull final PrepareOp prepareOp) {
            AddLastDesc._affectedNode$FU.compareAndSet(this, null, prepareOp.affected);
        }
        
        @NotNull
        @Override
        public Object updatedNext(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            LockFreeLinkedListNode._prev$FU.compareAndSet(this.node, this.node, affected);
            LockFreeLinkedListNode._next$FU.compareAndSet(this.node, this.node, this.queue);
            return this.node;
        }
        
        @Override
        protected void finishOnSuccess(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            this.node.finishAdd(this.queue);
        }
        
        public AddLastDesc(@NotNull final LockFreeLinkedListNode queue, @NotNull final T node) {
            this.queue = queue;
            this.node = node;
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (this.node._next != this.node || this.node._prev != this.node) {
                    throw new AssertionError();
                }
            }
            this._affectedNode = null;
        }
        
        static {
            _affectedNode$FU = AtomicReferenceFieldUpdater.newUpdater(AddLastDesc.class, Object.class, "_affectedNode");
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020(B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u0003H\u0014¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\f2\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u000b\u001a\u00060\u0002j\u0002`\u0003H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u000b\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001e\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0019\u0010&\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006'" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "queue", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "", "failure", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "next", "", "finishOnSuccess", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "prepareOp", "finishPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)V", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "getOriginalNext", "originalNext", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "getResult", "()Ljava/lang/Object;", "getResult$annotations", "()V", "result", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;" })
    public static class RemoveFirstDesc<T> extends AbstractAtomicDesc
    {
        private volatile Object _affectedNode;
        private static final AtomicReferenceFieldUpdater _affectedNode$FU;
        private volatile Object _originalNext;
        private static final AtomicReferenceFieldUpdater _originalNext$FU;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode queue;
        
        public final T getResult() {
            final LockFreeLinkedListNode affectedNode = this.getAffectedNode();
            Intrinsics.checkNotNull(affectedNode);
            return (T)affectedNode;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            final LockFreeLinkedListNode $this$loop$iv = this.queue;
            final int $i$f$loop = 0;
            while (true) {
                final Object next = $this$loop$iv._next;
                final int n = 0;
                if (next instanceof OpDescriptor) {
                    if (op.isEarlierThan((OpDescriptor)next)) {
                        return null;
                    }
                    ((OpDescriptor)next).perform(this.queue);
                }
                else {
                    final Object o = next;
                    if (o == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    return (LockFreeLinkedListNode)o;
                }
            }
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getAffectedNode() {
            return (LockFreeLinkedListNode)this._affectedNode;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getOriginalNext() {
            return (LockFreeLinkedListNode)this._originalNext;
        }
        
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            return (affected == this.queue) ? LockFreeLinkedListKt.getLIST_EMPTY() : null;
        }
        
        @Override
        protected final boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            if (!(next instanceof Removed)) {
                return false;
            }
            ((Removed)next).ref.helpRemovePrev();
            return true;
        }
        
        @Override
        public void finishPrepare(@NotNull final PrepareOp prepareOp) {
            RemoveFirstDesc._affectedNode$FU.compareAndSet(this, null, prepareOp.affected);
            RemoveFirstDesc._originalNext$FU.compareAndSet(this, null, prepareOp.next);
        }
        
        @NotNull
        @Override
        public final Object updatedNext(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            return next.removed();
        }
        
        @Override
        protected final void finishOnSuccess(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            next.correctPrev(null);
        }
        
        public RemoveFirstDesc(@NotNull final LockFreeLinkedListNode queue) {
            this.queue = queue;
            this._affectedNode = null;
            this._originalNext = null;
        }
        
        static {
            _affectedNode$FU = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_affectedNode");
            _originalNext$FU = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_originalNext");
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0002\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "affected", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "next", "desc", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;)V", "atomicOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "finishPrepare", "", "perform", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class PrepareOp extends OpDescriptor
    {
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode affected;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode next;
        @JvmField
        @NotNull
        public final AbstractAtomicDesc desc;
        
        @NotNull
        @Override
        public AtomicOp<?> getAtomicOp() {
            return this.desc.getAtomicOp();
        }
        
        @Nullable
        @Override
        public Object perform(@Nullable final Object affected) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (affected != this.affected) {
                    throw new AssertionError();
                }
            }
            if (affected == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode)affected;
            final Object decision = this.desc.onPrepare(this);
            if (decision == LockFreeLinkedList_commonKt.REMOVE_PREPARED) {
                final LockFreeLinkedListNode next = this.next;
                final Removed removed = next.removed();
                if (LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, removed)) {
                    this.desc.onRemoved((LockFreeLinkedListNode)affected);
                    next.correctPrev(null);
                }
                return LockFreeLinkedList_commonKt.REMOVE_PREPARED;
            }
            final Object consensus = (decision != null) ? this.getAtomicOp().decide(decision) : this.getAtomicOp().getConsensus();
            final Object update = (consensus == AtomicKt.NO_DECISION) ? this.getAtomicOp() : ((consensus == null) ? this.desc.updatedNext((LockFreeLinkedListNode)affected, this.next) : this.next);
            LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, update);
            return null;
        }
        
        public final void finishPrepare() {
            this.desc.finishPrepare(this);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "PrepareOp(op=" + this.getAtomicOp() + ')';
        }
        
        public PrepareOp(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next, @NotNull final AbstractAtomicDesc desc) {
            this.affected = affected;
            this.next = next;
            this.desc = desc;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0014J \u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0017\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0016J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0019\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0018\u0010\u001b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00052\u0006\u0010\f\u001a\u00020\u001cH\u0014J \u0010\u001d\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H&R\u001a\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicDesc;", "()V", "affectedNode", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "originalNext", "getOriginalNext", "complete", "", "op", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "failure", "", "affected", "finishOnSuccess", "next", "finishPrepare", "prepareOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "onPrepare", "onRemoved", "prepare", "retry", "", "takeAffectedNode", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "updatedNext", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public abstract static class AbstractAtomicDesc extends AtomicDesc
    {
        @Nullable
        protected abstract LockFreeLinkedListNode getAffectedNode();
        
        @Nullable
        protected abstract LockFreeLinkedListNode getOriginalNext();
        
        @Nullable
        protected LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            final LockFreeLinkedListNode affectedNode = this.getAffectedNode();
            Intrinsics.checkNotNull(affectedNode);
            return affectedNode;
        }
        
        @Nullable
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            return null;
        }
        
        protected boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            return false;
        }
        
        protected abstract void finishOnSuccess(@NotNull final LockFreeLinkedListNode p0, @NotNull final LockFreeLinkedListNode p1);
        
        @NotNull
        public abstract Object updatedNext(@NotNull final LockFreeLinkedListNode p0, @NotNull final LockFreeLinkedListNode p1);
        
        public abstract void finishPrepare(@NotNull final PrepareOp p0);
        
        @Nullable
        public Object onPrepare(@NotNull final PrepareOp prepareOp) {
            this.finishPrepare(prepareOp);
            return null;
        }
        
        public void onRemoved(@NotNull final LockFreeLinkedListNode affected) {
        }
        
        @Nullable
        @Override
        public final Object prepare(@NotNull final AtomicOp<?> op) {
            while (true) {
                final LockFreeLinkedListNode takeAffectedNode = this.takeAffectedNode(op);
                if (takeAffectedNode == null) {
                    return AtomicKt.RETRY_ATOMIC;
                }
                final LockFreeLinkedListNode affected = takeAffectedNode;
                final Object next = affected._next;
                if (next == op) {
                    return null;
                }
                if (op.isDecided()) {
                    return null;
                }
                if (next instanceof OpDescriptor) {
                    if (op.isEarlierThan((OpDescriptor)next)) {
                        return AtomicKt.RETRY_ATOMIC;
                    }
                    ((OpDescriptor)next).perform(affected);
                }
                else {
                    final Object failure = this.failure(affected);
                    if (failure != null) {
                        return failure;
                    }
                    if (this.retry(affected, next)) {
                        continue;
                    }
                    final LockFreeLinkedListNode affected2 = affected;
                    final Object o = next;
                    if (o == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    final PrepareOp prepareOp = new PrepareOp(affected2, (LockFreeLinkedListNode)o, this);
                    if (!LockFreeLinkedListNode._next$FU.compareAndSet(affected, next, prepareOp)) {
                        continue;
                    }
                    try {
                        final Object prepFail = prepareOp.perform(affected);
                        if (prepFail == LockFreeLinkedList_commonKt.REMOVE_PREPARED) {
                            continue;
                        }
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            final int n = 0;
                            if (prepFail != null) {
                                throw new AssertionError();
                            }
                        }
                        return null;
                    }
                    catch (final Throwable e) {
                        LockFreeLinkedListNode._next$FU.compareAndSet(affected, prepareOp, next);
                        throw e;
                    }
                }
            }
        }
        
        @Override
        public final void complete(@NotNull final AtomicOp<?> op, @Nullable final Object failure) {
            final boolean success = failure == null;
            final LockFreeLinkedListNode affectedNode2 = this.getAffectedNode();
            if (affectedNode2 == null) {
                final AbstractAtomicDesc $this$run = this;
                final int n = 0;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n2 = 0;
                    if (success) {
                        throw new AssertionError();
                    }
                }
                return;
            }
            final LockFreeLinkedListNode affectedNode = affectedNode2;
            final LockFreeLinkedListNode originalNext2 = this.getOriginalNext();
            if (originalNext2 != null) {
                final LockFreeLinkedListNode originalNext = originalNext2;
                final Object update = success ? this.updatedNext(affectedNode, originalNext) : originalNext;
                if (LockFreeLinkedListNode._next$FU.compareAndSet(affectedNode, op, update) && success) {
                    this.finishOnSuccess(affectedNode, originalNext);
                }
                return;
            }
            final AbstractAtomicDesc $this$run2 = this;
            final int n3 = 0;
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n4 = 0;
                if (success) {
                    throw new AssertionError();
                }
            }
        }
    }
}
