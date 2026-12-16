// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceArray;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Segment;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u001fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;", "", "id", "prev", "", "pointers", "<init>", "(JLkotlinx/coroutines/sync/SemaphoreSegment;I)V", "index", "", "cancel", "(I)V", "", "expected", "value", "", "cas", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "get", "(I)Ljava/lang/Object;", "getAndSet", "(ILjava/lang/Object;)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "getMaxSlots", "()I", "maxSlots", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;" })
final class SemaphoreSegment extends Segment<SemaphoreSegment>
{
    @NotNull
    AtomicReferenceArray acquirers;
    
    @Override
    public int getMaxSlots() {
        return SemaphoreKt.access$getSEGMENT_SIZE$p();
    }
    
    @Nullable
    public final Object get(final int index) {
        final int $i$f$get = 0;
        return this.acquirers.get(index);
    }
    
    public final void set(final int index, @Nullable final Object value) {
        final int $i$f$set = 0;
        this.acquirers.set(index, value);
    }
    
    public final boolean cas(final int index, @Nullable final Object expected, @Nullable final Object value) {
        final int $i$f$cas = 0;
        return this.acquirers.compareAndSet(index, expected, value);
    }
    
    @Nullable
    public final Object getAndSet(final int index, @Nullable final Object value) {
        final int $i$f$getAndSet = 0;
        return this.acquirers.getAndSet(index, value);
    }
    
    public final void cancel(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getCANCELLED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //     5: astore_3        /* value$iv */
        //     6: iconst_0       
        //     7: istore          $i$f$set
        //     9: aload_2         /* this_$iv */
        //    10: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    13: iload_1         /* index */
        //    14: aload_3         /* value$iv */
        //    15: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //    18: nop            
        //    19: aload_0         /* this */
        //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.onSlotCleaned:()V
        //    23: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SemaphoreSegment[id=" + this.getId() + ", hashCode=" + this.hashCode() + ']';
    }
    
    public SemaphoreSegment(final long id, @Nullable final SemaphoreSegment prev, final int pointers) {
        super(id, prev, pointers);
        this.acquirers = new AtomicReferenceArray(SemaphoreKt.access$getSEGMENT_SIZE$p());
    }
}
