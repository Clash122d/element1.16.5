// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\b\u0000\u0018\u0000 /*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002/0B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0013J-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\"\u0010#J3\u0010&\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0013\u0010)\u001a\u00020\u00058F@\u0006¢\u0006\u0006\u001a\u0004\b)\u0010\u0013R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0013\u0010.\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;", "", "E", "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", "element", "addLast", "(Ljava/lang/Object;)I", "", "state", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Core;", "allocateNextCopy", "(J)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "allocateOrGetNextCopy", "close", "()Z", "index", "fillPlaceholder", "(ILjava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "isClosed", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "markFrozen", "()J", "next", "()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "removeFirstOrNull", "()Ljava/lang/Object;", "oldHead", "newHead", "removeSlowPath", "(II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "I", "isEmpty", "mask", "Z", "getSize", "()I", "size", "Companion", "Placeholder", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class LockFreeTaskQueueCore<E>
{
    private final int mask;
    private volatile Object _next;
    private static final AtomicReferenceFieldUpdater _next$FU;
    private volatile long _state;
    private static final AtomicLongFieldUpdater _state$FU;
    private AtomicReferenceArray array;
    private final int capacity;
    private final boolean singleConsumer;
    public static final int INITIAL_CAPACITY = 8;
    public static final int CAPACITY_BITS = 30;
    public static final int MAX_CAPACITY_MASK = 1073741823;
    public static final int HEAD_SHIFT = 0;
    public static final long HEAD_MASK = 1073741823L;
    public static final int TAIL_SHIFT = 30;
    public static final long TAIL_MASK = 1152921503533105152L;
    public static final int FROZEN_SHIFT = 60;
    public static final long FROZEN_MASK = 1152921504606846976L;
    public static final int CLOSED_SHIFT = 61;
    public static final long CLOSED_MASK = 2305843009213693952L;
    public static final int MIN_ADD_SPIN_CAPACITY = 1024;
    @JvmField
    @NotNull
    public static final Symbol REMOVE_FROZEN;
    public static final int ADD_SUCCESS = 0;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_CLOSED = 2;
    public static final Companion Companion;
    
    public final boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //     7: lstore_2       
        //     8: astore_1        /* this_$iv */
        //     9: iconst_0       
        //    10: istore          $i$f$withState
        //    12: lload_2         /* $this$withState$iv */
        //    13: ldc2_w          1073741823
        //    16: land           
        //    17: iconst_0       
        //    18: lshr           
        //    19: l2i            
        //    20: istore          head$iv
        //    22: lload_2         /* $this$withState$iv */
        //    23: ldc2_w          1152921503533105152
        //    26: land           
        //    27: bipush          30
        //    29: lshr           
        //    30: l2i            
        //    31: istore          tail$iv
        //    33: iload           head$iv
        //    35: iload           tail$iv
        //    37: istore          7
        //    39: istore          head
        //    41: iconst_0       
        //    42: istore          $i$a$-withState-LockFreeTaskQueueCore$isEmpty$1
        //    44: iload           head
        //    46: iload           tail
        //    48: if_icmpne       55
        //    51: iconst_1       
        //    52: goto            57
        //    55: iconst_0       
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 37 00 09 07 00 02 07 00 43 04 01 01 01 01 01 01 00 00 41 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final int getSize() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //     7: lstore_2       
        //     8: astore_1        /* this_$iv */
        //     9: iconst_0       
        //    10: istore          $i$f$withState
        //    12: lload_2         /* $this$withState$iv */
        //    13: ldc2_w          1073741823
        //    16: land           
        //    17: iconst_0       
        //    18: lshr           
        //    19: l2i            
        //    20: istore          head$iv
        //    22: lload_2         /* $this$withState$iv */
        //    23: ldc2_w          1152921503533105152
        //    26: land           
        //    27: bipush          30
        //    29: lshr           
        //    30: l2i            
        //    31: istore          tail$iv
        //    33: iload           head$iv
        //    35: iload           tail$iv
        //    37: istore          7
        //    39: istore          head
        //    41: iconst_0       
        //    42: istore          $i$a$-withState-LockFreeTaskQueueCore$size$1
        //    44: iload           tail
        //    46: iload           head
        //    48: isub           
        //    49: ldc             1073741823
        //    51: iand           
        //    52: nop            
        //    53: ireturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean close() {
        final LockFreeTaskQueueCore $this$update$iv = this;
        final int $i$f$update = 0;
        while (true) {
            final long state;
            final long cur$iv = state = $this$update$iv._state;
            final int n = 0;
            if ((state & 0x2000000000000000L) != 0x0L) {
                return true;
            }
            if ((state & 0x1000000000000000L) != 0x0L) {
                return false;
            }
            final long upd$iv = state | 0x2000000000000000L;
            if (LockFreeTaskQueueCore._state$FU.compareAndSet($this$update$iv, cur$iv, upd$iv)) {
                return true;
            }
        }
    }
    
    public final int addLast(@NotNull final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$loop$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$loop */
        //     4: nop            
        //     5: aload_2         /* $this$loop$iv */
        //     6: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //     9: lstore          state
        //    11: iconst_0       
        //    12: istore          $i$a$-loop-LockFreeTaskQueueCore$addLast$1
        //    14: lload           state
        //    16: ldc2_w          3458764513820540928
        //    19: land           
        //    20: lconst_0       
        //    21: lcmp           
        //    22: ifeq            34
        //    25: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    28: lload           state
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.addFailReason:(J)I
        //    33: ireturn        
        //    34: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    37: lload           state
        //    39: lstore          7
        //    41: astore          this_$iv
        //    43: iconst_0       
        //    44: istore          $i$f$withState
        //    46: lload           $this$withState$iv
        //    48: ldc2_w          1073741823
        //    51: land           
        //    52: iconst_0       
        //    53: lshr           
        //    54: l2i            
        //    55: istore          head$iv
        //    57: lload           $this$withState$iv
        //    59: ldc2_w          1152921503533105152
        //    62: land           
        //    63: bipush          30
        //    65: lshr           
        //    66: l2i            
        //    67: istore          tail$iv
        //    69: iload           head$iv
        //    71: iload           tail$iv
        //    73: istore          13
        //    75: istore          head
        //    77: iconst_0       
        //    78: istore          $i$a$-withState-LockFreeTaskQueueCore$addLast$1$1
        //    80: aload_0         /* this */
        //    81: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    84: istore          mask
        //    86: iload           tail
        //    88: iconst_2       
        //    89: iadd           
        //    90: iload           mask
        //    92: iand           
        //    93: iload           head
        //    95: iload           mask
        //    97: iand           
        //    98: if_icmpne       103
        //   101: iconst_1       
        //   102: ireturn        
        //   103: aload_0         /* this */
        //   104: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //   107: ifne            157
        //   110: aload_0         /* this */
        //   111: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   114: iload           tail
        //   116: iload           mask
        //   118: iand           
        //   119: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   122: ifnull          157
        //   125: aload_0         /* this */
        //   126: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //   129: sipush          1024
        //   132: if_icmplt       152
        //   135: iload           tail
        //   137: iload           head
        //   139: isub           
        //   140: ldc             1073741823
        //   142: iand           
        //   143: aload_0         /* this */
        //   144: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //   147: iconst_1       
        //   148: ishr           
        //   149: if_icmple       154
        //   152: iconst_1       
        //   153: ireturn        
        //   154: goto            258
        //   157: iload           tail
        //   159: iconst_1       
        //   160: iadd           
        //   161: ldc             1073741823
        //   163: iand           
        //   164: istore          newTail
        //   166: aload_0         /* this */
        //   167: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   170: swap           
        //   171: lload           state
        //   173: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   176: lload           state
        //   178: iload           newTail
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateTail:(JI)J
        //   183: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   186: ifeq            255
        //   189: aload_0         /* this */
        //   190: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   193: iload           tail
        //   195: iload           mask
        //   197: iand           
        //   198: aload_1         /* element */
        //   199: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   202: aload_0         /* this */
        //   203: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   206: astore          cur
        //   208: nop            
        //   209: aload           cur
        //   211: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //   214: ldc2_w          1152921504606846976
        //   217: land           
        //   218: lconst_0       
        //   219: lcmp           
        //   220: ifne            226
        //   223: goto            253
        //   226: aload           cur
        //   228: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   231: iload           tail
        //   233: aload_1         /* element */
        //   234: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.fillPlaceholder:(ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   237: dup            
        //   238: ifnull          244
        //   241: goto            248
        //   244: pop            
        //   245: goto            253
        //   248: astore          cur
        //   250: goto            208
        //   253: iconst_0       
        //   254: ireturn        
        //   255: nop            
        //   256: nop            
        //   257: nop            
        //   258: goto            4
        //    Signature:
        //  (TE;)I
        //    StackMapTable: 00 0D FD 00 04 07 00 02 01 FD 00 1D 04 01 FF 00 44 00 0F 07 00 02 07 00 05 07 00 02 01 04 01 04 07 00 43 01 01 01 01 01 01 01 00 00 30 01 02 FD 00 32 01 07 00 02 11 51 07 00 02 43 07 00 02 04 FA 00 01 FA 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final LockFreeTaskQueueCore<E> fillPlaceholder(final int index, final E element) {
        final Object old = this.array.get(index & this.mask);
        if (old instanceof Placeholder && ((Placeholder)old).index == index) {
            this.array.set(index & this.mask, element);
            return this;
        }
        return null;
    }
    
    @Nullable
    public final Object removeFirstOrNull() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$loop$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$loop */
        //     4: nop            
        //     5: aload_1         /* $this$loop$iv */
        //     6: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //     9: lstore_3        /* state */
        //    10: iconst_0       
        //    11: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNull$1
        //    13: lload_3         /* state */
        //    14: ldc2_w          1152921504606846976
        //    17: land           
        //    18: lconst_0       
        //    19: lcmp           
        //    20: ifeq            27
        //    23: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    26: areturn        
        //    27: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    30: lload_3         /* state */
        //    31: lstore          6
        //    33: astore          this_$iv
        //    35: iconst_0       
        //    36: istore          $i$f$withState
        //    38: lload           $this$withState$iv
        //    40: ldc2_w          1073741823
        //    43: land           
        //    44: iconst_0       
        //    45: lshr           
        //    46: l2i            
        //    47: istore          head$iv
        //    49: lload           $this$withState$iv
        //    51: ldc2_w          1152921503533105152
        //    54: land           
        //    55: bipush          30
        //    57: lshr           
        //    58: l2i            
        //    59: istore          tail$iv
        //    61: iload           head$iv
        //    63: iload           tail$iv
        //    65: istore          12
        //    67: istore          head
        //    69: iconst_0       
        //    70: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNull$1$1
        //    72: iload           tail
        //    74: aload_0         /* this */
        //    75: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    78: iand           
        //    79: iload           head
        //    81: aload_0         /* this */
        //    82: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    85: iand           
        //    86: if_icmpne       91
        //    89: aconst_null    
        //    90: areturn        
        //    91: aload_0         /* this */
        //    92: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    95: iload           head
        //    97: aload_0         /* this */
        //    98: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   101: iand           
        //   102: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   105: astore          element
        //   107: aload           element
        //   109: ifnonnull       124
        //   112: aload_0         /* this */
        //   113: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //   116: ifeq            121
        //   119: aconst_null    
        //   120: areturn        
        //   121: goto            224
        //   124: aload           element
        //   126: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   129: ifeq            134
        //   132: aconst_null    
        //   133: areturn        
        //   134: iload           head
        //   136: iconst_1       
        //   137: iadd           
        //   138: ldc             1073741823
        //   140: iand           
        //   141: istore          newHead
        //   143: aload_0         /* this */
        //   144: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   147: swap           
        //   148: lload_3         /* state */
        //   149: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   152: lload_3         /* state */
        //   153: iload           newHead
        //   155: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   158: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   161: ifeq            182
        //   164: aload_0         /* this */
        //   165: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   168: iload           head
        //   170: aload_0         /* this */
        //   171: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   174: iand           
        //   175: aconst_null    
        //   176: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   179: aload           element
        //   181: areturn        
        //   182: aload_0         /* this */
        //   183: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //   186: ifne            192
        //   189: goto            224
        //   192: aload_0         /* this */
        //   193: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   196: astore          cur
        //   198: nop            
        //   199: aload           cur
        //   201: iload           head
        //   203: iload           newHead
        //   205: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.removeSlowPath:(II)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   208: dup            
        //   209: ifnull          215
        //   212: goto            219
        //   215: pop            
        //   216: aload           element
        //   218: areturn        
        //   219: astore          cur
        //   221: goto            198
        //   224: goto            4
        //    StackMapTable: 00 0C FD 00 04 07 00 02 01 FD 00 16 04 01 FF 00 3F 00 0D 07 00 02 07 00 02 01 04 01 04 07 00 43 01 01 01 01 01 01 00 00 FC 00 1D 07 00 05 02 09 FC 00 2F 01 09 FC 00 05 07 00 02 50 07 00 02 43 07 00 02 F9 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final LockFreeTaskQueueCore<E> removeSlowPath(final int oldHead, final int newHead) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$loop$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$loop
        //     5: nop            
        //     6: aload_3         /* $this$loop$iv */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //    10: lstore          state
        //    12: iconst_0       
        //    13: istore          $i$a$-loop-LockFreeTaskQueueCore$removeSlowPath$1
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    18: lload           state
        //    20: lstore          8
        //    22: astore          this_$iv
        //    24: iconst_0       
        //    25: istore          $i$f$withState
        //    27: lload           $this$withState$iv
        //    29: ldc2_w          1073741823
        //    32: land           
        //    33: iconst_0       
        //    34: lshr           
        //    35: l2i            
        //    36: istore          head$iv
        //    38: lload           $this$withState$iv
        //    40: ldc2_w          1152921503533105152
        //    43: land           
        //    44: bipush          30
        //    46: lshr           
        //    47: l2i            
        //    48: istore          tail$iv
        //    50: iload           head$iv
        //    52: iload           tail$iv
        //    54: istore          14
        //    56: istore          head
        //    58: iconst_0       
        //    59: istore          $i$a$-withState-LockFreeTaskQueueCore$removeSlowPath$1$1
        //    61: iconst_0       
        //    62: istore          17
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    67: ifeq            98
        //    70: iconst_0       
        //    71: istore          $i$a$-assert-LockFreeTaskQueueCore$removeSlowPath$1$1$1
        //    73: iload           head
        //    75: iload_1         /* oldHead */
        //    76: if_icmpne       83
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: ifne            98
        //    87: new             Ljava/lang/AssertionError;
        //    90: dup            
        //    91: invokespecial   java/lang/AssertionError.<init>:()V
        //    94: checkcast       Ljava/lang/Throwable;
        //    97: athrow         
        //    98: lload           state
        //   100: ldc2_w          1152921504606846976
        //   103: land           
        //   104: lconst_0       
        //   105: lcmp           
        //   106: ifeq            114
        //   109: aload_0         /* this */
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   113: areturn        
        //   114: aload_0         /* this */
        //   115: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   118: swap           
        //   119: lload           state
        //   121: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   124: lload           state
        //   126: iload_2         /* newHead */
        //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   130: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   133: ifeq            153
        //   136: aload_0         /* this */
        //   137: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   140: iload           head
        //   142: aload_0         /* this */
        //   143: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   146: iand           
        //   147: aconst_null    
        //   148: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   151: aconst_null    
        //   152: areturn        
        //   153: nop            
        //   154: nop            
        //   155: nop            
        //   156: goto            5
        //    Signature:
        //  (II)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore<TE;>;
        //    StackMapTable: 00 06 FD 00 05 07 00 02 01 FF 00 4D 00 11 07 00 02 01 01 07 00 02 01 04 01 04 07 00 43 01 01 01 01 01 01 01 01 00 00 40 01 FA 00 0D 0F 26
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final LockFreeTaskQueueCore<E> next() {
        return this.allocateOrGetNextCopy(this.markFrozen());
    }
    
    private final long markFrozen() {
        final LockFreeTaskQueueCore $this$updateAndGet$iv = this;
        final int $i$f$updateAndGet = 0;
        while (true) {
            final long state;
            final long cur$iv = state = $this$updateAndGet$iv._state;
            final int n = 0;
            if ((state & 0x1000000000000000L) != 0x0L) {
                return state;
            }
            final long upd$iv = state | 0x1000000000000000L;
            if (LockFreeTaskQueueCore._state$FU.compareAndSet($this$updateAndGet$iv, cur$iv, upd$iv)) {
                return upd$iv;
            }
        }
    }
    
    private final LockFreeTaskQueueCore<E> allocateOrGetNextCopy(final long state) {
        final LockFreeTaskQueueCore $this$loop$iv = this;
        final int $i$f$loop = 0;
        LockFreeTaskQueueCore next;
        while (true) {
            next = (LockFreeTaskQueueCore)$this$loop$iv._next;
            final int n = 0;
            if (next != null) {
                break;
            }
            LockFreeTaskQueueCore._next$FU.compareAndSet(this, null, this.allocateNextCopy(state));
        }
        return next;
    }
    
    private final LockFreeTaskQueueCore<E> allocateNextCopy(final long state) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this */
        //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //     8: iconst_2       
        //     9: imul           
        //    10: aload_0         /* this */
        //    11: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //    14: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.<init>:(IZ)V
        //    17: astore_3        /* next */
        //    18: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    21: lload_1         /* state */
        //    22: lstore          5
        //    24: astore          this_$iv
        //    26: iconst_0       
        //    27: istore          $i$f$withState
        //    29: lload           $this$withState$iv
        //    31: ldc2_w          1073741823
        //    34: land           
        //    35: iconst_0       
        //    36: lshr           
        //    37: l2i            
        //    38: istore          head$iv
        //    40: lload           $this$withState$iv
        //    42: ldc2_w          1152921503533105152
        //    45: land           
        //    46: bipush          30
        //    48: lshr           
        //    49: l2i            
        //    50: istore          tail$iv
        //    52: iload           head$iv
        //    54: iload           tail$iv
        //    56: istore          10
        //    58: istore          head
        //    60: iconst_0       
        //    61: istore          $i$a$-withState-LockFreeTaskQueueCore$allocateNextCopy$1
        //    63: iload           head
        //    65: istore          index
        //    67: iload           index
        //    69: aload_0         /* this */
        //    70: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    73: iand           
        //    74: iload           tail
        //    76: aload_0         /* this */
        //    77: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    80: iand           
        //    81: if_icmpeq       139
        //    84: aload_0         /* this */
        //    85: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    88: iload           index
        //    90: aload_0         /* this */
        //    91: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    94: iand           
        //    95: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    98: dup            
        //    99: ifnull          105
        //   102: goto            115
        //   105: pop            
        //   106: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   109: dup            
        //   110: iload           index
        //   112: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder.<init>:(I)V
        //   115: astore          value
        //   117: aload_3         /* next */
        //   118: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   121: iload           index
        //   123: aload_3         /* next */
        //   124: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   127: iand           
        //   128: aload           value
        //   130: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   133: iinc            index, 1
        //   136: goto            67
        //   139: aload_3         /* next */
        //   140: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   143: lload_1         /* state */
        //   144: ldc2_w          1152921504606846976
        //   147: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.wo:(JJ)J
        //   150: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //   153: nop            
        //   154: nop            
        //   155: aload_3         /* next */
        //   156: areturn        
        //    Signature:
        //  (J)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore<TE;>;
        //    StackMapTable: 00 04 FF 00 43 00 0C 07 00 02 04 07 00 02 07 00 43 04 01 01 01 01 01 01 01 00 00 65 07 00 05 49 07 00 05 17
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final <R> List<R> map(@NotNull final Function1<? super E, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this */
        //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //     8: invokespecial   java/util/ArrayList.<init>:(I)V
        //    11: astore_2        /* res */
        //    12: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    15: aload_0         /* this */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore._state:J
        //    19: lstore          4
        //    21: astore_3        /* this_$iv */
        //    22: iconst_0       
        //    23: istore          $i$f$withState
        //    25: lload           $this$withState$iv
        //    27: ldc2_w          1073741823
        //    30: land           
        //    31: iconst_0       
        //    32: lshr           
        //    33: l2i            
        //    34: istore          head$iv
        //    36: lload           $this$withState$iv
        //    38: ldc2_w          1152921503533105152
        //    41: land           
        //    42: bipush          30
        //    44: lshr           
        //    45: l2i            
        //    46: istore          tail$iv
        //    48: iload           head$iv
        //    50: iload           tail$iv
        //    52: istore          9
        //    54: istore          head
        //    56: iconst_0       
        //    57: istore          $i$a$-withState-LockFreeTaskQueueCore$map$1
        //    59: iload           head
        //    61: istore          index
        //    63: iload           index
        //    65: aload_0         /* this */
        //    66: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    69: iand           
        //    70: iload           tail
        //    72: aload_0         /* this */
        //    73: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    76: iand           
        //    77: if_icmpeq       128
        //    80: aload_0         /* this */
        //    81: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.array:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    84: iload           index
        //    86: aload_0         /* this */
        //    87: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    90: iand           
        //    91: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    94: astore          element
        //    96: aload           element
        //    98: ifnull          122
        //   101: aload           element
        //   103: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   106: ifne            122
        //   109: aload_2         /* res */
        //   110: aload_1         /* transform */
        //   111: aload           element
        //   113: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   118: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   121: pop            
        //   122: iinc            index, 1
        //   125: goto            63
        //   128: nop            
        //   129: nop            
        //   130: aload_2         /* res */
        //   131: checkcast       Ljava/util/List;
        //   134: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TE;+TR;>;)Ljava/util/List<TR;>;
        //    StackMapTable: 00 03 FF 00 3F 00 0C 07 00 02 07 00 FC 07 00 F9 07 00 43 04 01 01 01 01 01 01 01 00 00 FC 00 3A 07 00 05 FA 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean isClosed() {
        return (this._state & 0x2000000000000000L) != 0x0L;
    }
    
    public LockFreeTaskQueueCore(final int capacity, final boolean singleConsumer) {
        this.capacity = capacity;
        this.singleConsumer = singleConsumer;
        this.mask = this.capacity - 1;
        this._next = null;
        this._state = 0L;
        this.array = new AtomicReferenceArray(this.capacity);
        if (this.mask > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((this.capacity & this.mask) != 0x0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
    
    static {
        Companion = new Companion(null);
        REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");
        _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next");
        _state$FU = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;", "", "index", "", "(I)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Placeholder
    {
        @JvmField
        public final int index;
        
        public Placeholder(final int index) {
            this.index = index;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0016\u001a\u00020\u0004*\u00020\tJ\u0012\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0004J\u0012\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004JP\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0001\u0010\u001c*\u00020\t26\u0010\u001d\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u001c0\u001eH\u0086\b¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u00020\t*\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0086\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;", "", "()V", "ADD_CLOSED", "", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "CLOSED_MASK", "", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "MIN_ADD_SPIN_CAPACITY", "REMOVE_FROZEN", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "TAIL_MASK", "TAIL_SHIFT", "addFailReason", "updateHead", "newHead", "updateTail", "newTail", "withState", "T", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "head", "tail", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "wo", "other", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Companion
    {
        public final long wo(final long $this$wo, final long other) {
            return $this$wo & ~other;
        }
        
        public final long updateHead(final long $this$updateHead, final int newHead) {
            return this.wo($this$updateHead, 1073741823L) | (long)newHead << 0;
        }
        
        public final long updateTail(final long $this$updateTail, final int newTail) {
            return this.wo($this$updateTail, 1152921503533105152L) | (long)newTail << 30;
        }
        
        public final <T> T withState(final long $this$withState, @NotNull final Function2<? super Integer, ? super Integer, ? extends T> block) {
            final int $i$f$withState = 0;
            final int head = (int)(($this$withState & 0x3FFFFFFFL) >> 0);
            final int tail = (int)(($this$withState & 0xFFFFFFFC0000000L) >> 30);
            return (T)block.invoke(head, tail);
        }
        
        public final int addFailReason(final long $this$addFailReason) {
            return (($this$addFailReason & 0x2000000000000000L) != 0x0L) ? 2 : 1;
        }
        
        private Companion() {
        }
    }
}
