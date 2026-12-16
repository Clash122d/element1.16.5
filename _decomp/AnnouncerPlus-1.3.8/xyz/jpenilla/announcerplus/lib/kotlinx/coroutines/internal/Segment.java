// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u001bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0003\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00058&@&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\t8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;", "S", "", "id", "prev", "", "pointers", "<init>", "(JLkotlinx/coroutines/internal/Segment;I)V", "", "decPointers$kotlinx_coroutines_core", "()Z", "decPointers", "", "onSlotCleaned", "()V", "tryIncPointers$kotlinx_coroutines_core", "tryIncPointers", "J", "getId", "()J", "getMaxSlots", "()I", "maxSlots", "getRemoved", "removed", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;" })
public abstract class Segment<S extends Segment<S>> extends ConcurrentLinkedListNode<S>
{
    private volatile int cleanedAndPointers;
    private static final AtomicIntegerFieldUpdater cleanedAndPointers$FU;
    private final long id;
    
    public abstract int getMaxSlots();
    
    @Override
    public boolean getRemoved() {
        return this.cleanedAndPointers == this.getMaxSlots() && !this.isTail();
    }
    
    public final boolean tryIncPointers$kotlinx_coroutines_core() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1       
        //     2: ldc             65536
        //     4: istore_2        /* delta$iv */
        //     5: iconst_0       
        //     6: istore_3        /* $i$f$addConditionally */
        //     7: nop            
        //     8: aload_1         /* $this$addConditionally$iv */
        //     9: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.cleanedAndPointers:I
        //    12: istore          cur$iv
        //    14: iload           cur$iv
        //    16: istore          it
        //    18: iconst_0       
        //    19: istore          $i$a$-addConditionally-Segment$tryIncPointers$1
        //    21: iload           it
        //    23: aload_0         /* this */
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getMaxSlots:()I
        //    27: if_icmpne       37
        //    30: aload_0         /* this */
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.isTail:()Z
        //    34: ifeq            41
        //    37: iconst_1       
        //    38: goto            42
        //    41: iconst_0       
        //    42: ifne            49
        //    45: iconst_0       
        //    46: goto            73
        //    49: aload_1         /* $this$addConditionally$iv */
        //    50: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.cleanedAndPointers$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
        //    53: swap           
        //    54: iload           cur$iv
        //    56: iload           cur$iv
        //    58: iload_2         /* delta$iv */
        //    59: iadd           
        //    60: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.compareAndSet:(Ljava/lang/Object;II)Z
        //    63: ifeq            70
        //    66: iconst_1       
        //    67: goto            73
        //    70: goto            7
        //    73: ireturn        
        //    StackMapTable: 00 07 FE 00 07 07 00 02 01 01 FE 00 1D 01 01 01 03 40 01 06 14 42 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean decPointers$kotlinx_coroutines_core() {
        return Segment.cleanedAndPointers$FU.addAndGet(this, -65536) == this.getMaxSlots() && !this.isTail();
    }
    
    public final void onSlotCleaned() {
        if (Segment.cleanedAndPointers$FU.incrementAndGet(this) == this.getMaxSlots() && !this.isTail()) {
            this.remove();
        }
    }
    
    public final long getId() {
        return this.id;
    }
    
    public Segment(final long id, @Nullable final S prev, final int pointers) {
        super(prev);
        this.id = id;
        this.cleanedAndPointers = pointers << 16;
    }
    
    static {
        cleanedAndPointers$FU = AtomicIntegerFieldUpdater.newUpdater(Segment.class, "cleanedAndPointers");
    }
}
