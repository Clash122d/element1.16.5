// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0007\u001a\u00020\b\"\u000e\b\u0000\u0010\t\u0018\u0001*\u00060\u0001j\u0002`\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\b0\fH\u0086\bJ\u0010\u0010\r\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\nH\u0014J\u0006\u0010\u000e\u001a\u00020\u0004J\r\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "()V", "isEmpty", "", "()Z", "isRemoved", "forEach", "", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Node;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "nextIfRemoved", "remove", "validate", "validate$kotlinx_coroutines_core", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class LockFreeLinkedListHead extends LockFreeLinkedListNode
{
    public final boolean isEmpty() {
        return this.getNext() == this;
    }
    
    @Override
    public final boolean remove() {
        throw new IllegalStateException("head cannot be removed".toString());
    }
    
    @Override
    public boolean isRemoved() {
        return false;
    }
    
    @Nullable
    @Override
    protected LockFreeLinkedListNode nextIfRemoved() {
        return null;
    }
    
    public final void validate$kotlinx_coroutines_core() {
        LockFreeLinkedListNode prev = this;
        final Object next2 = this.getNext();
        if (next2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        LockFreeLinkedListNode next;
        for (LockFreeLinkedListNode cur = (LockFreeLinkedListNode)next2; Intrinsics.areEqual(cur, this) ^ true; cur = next) {
            next = cur.getNextNode();
            cur.validateNode$kotlinx_coroutines_core(prev, next);
            prev = cur;
        }
        final LockFreeLinkedListNode prev2 = prev;
        final Object next3 = this.getNext();
        if (next3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        this.validateNode$kotlinx_coroutines_core(prev2, (LockFreeLinkedListNode)next3);
    }
}
