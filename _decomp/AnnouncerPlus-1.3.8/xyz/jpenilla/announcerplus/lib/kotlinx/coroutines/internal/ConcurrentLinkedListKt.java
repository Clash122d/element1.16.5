// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001ao\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0004*\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u000628\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00000\bH\u0082\b\u00f8\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0011\u001a\u00020\u00108\u0002@\u0003X\u0083\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\"\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;", "N", "close", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;", "S", "", "id", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "prev", "createNewSegment", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed;", "findSegmentInternal", "(Lkotlinx/coroutines/internal/Segment;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "CLOSED", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getCLOSED$annotations", "()V", "", "POINTERS_SHIFT", "I", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ConcurrentLinkedListKt
{
    private static final int POINTERS_SHIFT = 16;
    private static final Symbol CLOSED;
    
    private static final <S extends Segment<S>> Object findSegmentInternal(final S $this$findSegmentInternal, final long id, final Function2<? super Long, ? super S, ? extends S> createNewSegment) {
        final int $i$f$findSegmentInternal = 0;
        Segment cur = $this$findSegmentInternal;
        while (cur.getId() < id || cur.getRemoved()) {
            final ConcurrentLinkedListNode this_$iv = cur;
            final int $i$f$nextOrIfClosed = 0;
            final Object it$iv = ConcurrentLinkedListNode.access$getNextOrClosed$p(this_$iv);
            final int n = 0;
            if (it$iv == access$getCLOSED$p()) {
                final int n2 = 0;
                return SegmentOrClosed.constructor-impl(access$getCLOSED$p());
            }
            final Segment next = (Segment)it$iv;
            if (next != null) {
                cur = next;
            }
            else {
                final Segment newTail = (Segment)createNewSegment.invoke(Long.valueOf(cur.getId() + 1L), (Object)cur);
                if (!cur.trySetNext(newTail)) {
                    continue;
                }
                if (cur.getRemoved()) {
                    cur.remove();
                }
                cur = newTail;
            }
        }
        return SegmentOrClosed.constructor-impl(cur);
    }
    
    @NotNull
    public static final <N extends ConcurrentLinkedListNode<N>> N close(@NotNull final N $this$close) {
        Object cur = $this$close;
        while (true) {
            final ConcurrentLinkedListNode this_$iv = (ConcurrentLinkedListNode)cur;
            final int $i$f$nextOrIfClosed = 0;
            final Object it$iv = ConcurrentLinkedListNode.access$getNextOrClosed$p(this_$iv);
            final int n = 0;
            if (it$iv == access$getCLOSED$p()) {
                final int n2 = 0;
                return (N)cur;
            }
            final ConcurrentLinkedListNode next = (ConcurrentLinkedListNode)it$iv;
            if (next == null) {
                if (((ConcurrentLinkedListNode)cur).markAsClosed()) {
                    return (N)cur;
                }
                continue;
            }
            else {
                cur = next;
            }
        }
    }
    
    public static final /* synthetic */ Symbol access$getCLOSED$p() {
        return ConcurrentLinkedListKt.CLOSED;
    }
    
    static {
        CLOSED = new Symbol("CLOSED");
    }
}
