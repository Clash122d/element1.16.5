// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.util.RandomAccess;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\n\u0010\rJ\u0016\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\tH\u0096\u0002¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0096\u0002J'\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006\"\u0004\b\u0001\u0010\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006H\u0014¢\u0006\u0002\u0010\u001dJ\u0015\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0014¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010 \u001a\u00020\tJ\u0013\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00028\u0000¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\tJ\u0015\u0010'\u001a\u00020\t*\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0082\bR\u0018\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006(" }, d2 = { "Lkotlin/collections/RingBuffer;", "T", "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "buffer", "", "", "filledSize", "", "<init>", "([Ljava/lang/Object;I)V", "capacity", "(I)V", "[Ljava/lang/Object;", "startIndex", "value", "size", "getSize", "()I", "get", "index", "(I)Ljava/lang/Object;", "isFull", "", "iterator", "", "toArray", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "expanded", "maxCapacity", "add", "", "element", "(Ljava/lang/Object;)V", "removeFirst", "n", "forward", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n" })
final class RingBuffer<T> extends AbstractList<T> implements RandomAccess
{
    @NotNull
    private final Object[] buffer;
    private final int capacity;
    private int startIndex;
    private int size;
    
    public RingBuffer(@NotNull final Object[] buffer, final int filledSize) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.buffer = buffer;
        if (filledSize < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + filledSize).toString());
        }
        if (filledSize > this.buffer.length) {
            final int n2 = 0;
            throw new IllegalArgumentException(("ring buffer filled size: " + filledSize + " cannot be larger than the buffer size: " + this.buffer.length).toString());
        }
        this.capacity = this.buffer.length;
        this.size = filledSize;
    }
    
    public RingBuffer(final int capacity) {
        this(new Object[capacity], 0);
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    @Override
    public T get(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: iload_1         /* index */
        //     4: aload_0         /* this */
        //     5: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //     8: invokevirtual   kotlin/collections/AbstractList$Companion.checkElementIndex$kotlin_stdlib:(II)V
        //    11: aload_0         /* this */
        //    12: getfield        kotlin/collections/RingBuffer.buffer:[Ljava/lang/Object;
        //    15: aload_0         /* this */
        //    16: astore_2       
        //    17: aload_0         /* this */
        //    18: getfield        kotlin/collections/RingBuffer.startIndex:I
        //    21: istore_3        /* $this$forward$iv */
        //    22: iconst_0       
        //    23: istore          $i$f$forward
        //    25: iload_3         /* $this$forward$iv */
        //    26: iload_1         /* index */
        //    27: iadd           
        //    28: aload_2         /* this_$iv */
        //    29: invokestatic    kotlin/collections/RingBuffer.access$getCapacity$p:(Lkotlin/collections/RingBuffer;)I
        //    32: irem           
        //    33: aaload         
        //    34: areturn        
        //    Signature:
        //  (I)TT;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean isFull() {
        return this.size() == this.capacity;
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        return (Iterator<T>)new RingBuffer$iterator.RingBuffer$iterator$1(this);
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        T[] copy;
        if (array.length < this.size()) {
            Intrinsics.checkNotNullExpressionValue(copy = Arrays.copyOf(array, this.size()), "copyOf(...)");
        }
        else {
            copy = array;
        }
        final Object[] result = copy;
        final int size = this.size();
        int widx = 0;
        for (int idx = this.startIndex; widx < size && idx < this.capacity; ++widx, ++idx) {
            result[widx] = this.buffer[idx];
        }
        for (int idx = 0; widx < size; ++widx, ++idx) {
            result[widx] = this.buffer[idx];
        }
        return CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(size, result);
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return this.toArray(new Object[this.size()]);
    }
    
    @NotNull
    public final RingBuffer<T> expanded(final int maxCapacity) {
        final int newCapacity = RangesKt___RangesKt.coerceAtMost(this.capacity + (this.capacity >> 1) + 1, maxCapacity);
        Object[] array;
        if (this.startIndex == 0) {
            Intrinsics.checkNotNullExpressionValue(array = Arrays.copyOf(this.buffer, newCapacity), "copyOf(...)");
        }
        else {
            array = this.toArray(new Object[newCapacity]);
        }
        final Object[] newBuffer = array;
        return new RingBuffer<T>(newBuffer, this.size());
    }
    
    public final void add(final T element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/collections/RingBuffer.isFull:()Z
        //     4: ifeq            17
        //     7: new             Ljava/lang/IllegalStateException;
        //    10: dup            
        //    11: ldc             "ring buffer is full"
        //    13: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    16: athrow         
        //    17: aload_0         /* this */
        //    18: getfield        kotlin/collections/RingBuffer.buffer:[Ljava/lang/Object;
        //    21: aload_0         /* this */
        //    22: astore_2       
        //    23: aload_0         /* this */
        //    24: getfield        kotlin/collections/RingBuffer.startIndex:I
        //    27: istore_3       
        //    28: aload_0         /* this */
        //    29: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //    32: istore          n$iv
        //    34: iconst_0       
        //    35: istore          $i$f$forward
        //    37: iload_3         /* $this$forward$iv */
        //    38: iload           n$iv
        //    40: iadd           
        //    41: aload_2         /* this_$iv */
        //    42: invokestatic    kotlin/collections/RingBuffer.access$getCapacity$p:(Lkotlin/collections/RingBuffer;)I
        //    45: irem           
        //    46: aload_1         /* element */
        //    47: aastore        
        //    48: aload_0         /* this */
        //    49: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //    52: istore_2       
        //    53: aload_0         /* this */
        //    54: iload_2        
        //    55: iconst_1       
        //    56: iadd           
        //    57: putfield        kotlin/collections/RingBuffer.size:I
        //    60: return         
        //    Signature:
        //  (TT;)V
        //    StackMapTable: 00 01 11
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void removeFirst(final int n) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iflt            8
        //     4: iconst_1       
        //     5: goto            9
        //     8: iconst_0       
        //     9: ifne            46
        //    12: iconst_0       
        //    13: istore_3        /* $i$a$-require-RingBuffer$removeFirst$1 */
        //    14: new             Ljava/lang/StringBuilder;
        //    17: dup            
        //    18: invokespecial   java/lang/StringBuilder.<init>:()V
        //    21: ldc             "n shouldn't be negative but it is "
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: iload_1         /* n */
        //    27: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    30: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    33: astore_3        /* $i$a$-require-RingBuffer$removeFirst$1 */
        //    34: new             Ljava/lang/IllegalArgumentException;
        //    37: dup            
        //    38: aload_3        
        //    39: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    42: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    45: athrow         
        //    46: iload_1         /* n */
        //    47: aload_0         /* this */
        //    48: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //    51: if_icmpgt       58
        //    54: iconst_1       
        //    55: goto            59
        //    58: iconst_0       
        //    59: ifne            108
        //    62: iconst_0       
        //    63: istore_3        /* $i$a$-require-RingBuffer$removeFirst$2 */
        //    64: new             Ljava/lang/StringBuilder;
        //    67: dup            
        //    68: invokespecial   java/lang/StringBuilder.<init>:()V
        //    71: ldc             "n shouldn't be greater than the buffer size: n = "
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: iload_1         /* n */
        //    77: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    80: ldc             ", size = "
        //    82: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    85: aload_0         /* this */
        //    86: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //    89: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    92: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    95: astore_3        /* $i$a$-require-RingBuffer$removeFirst$2 */
        //    96: new             Ljava/lang/IllegalArgumentException;
        //    99: dup            
        //   100: aload_3        
        //   101: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   104: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   107: athrow         
        //   108: iload_1         /* n */
        //   109: ifle            193
        //   112: aload_0         /* this */
        //   113: getfield        kotlin/collections/RingBuffer.startIndex:I
        //   116: istore_2        /* start */
        //   117: aload_0         /* this */
        //   118: astore          4
        //   120: iload_2         /* start */
        //   121: istore          $this$forward$iv
        //   123: iconst_0       
        //   124: istore          $i$f$forward
        //   126: iload           $this$forward$iv
        //   128: iload_1         /* n */
        //   129: iadd           
        //   130: aload           this_$iv
        //   132: invokestatic    kotlin/collections/RingBuffer.access$getCapacity$p:(Lkotlin/collections/RingBuffer;)I
        //   135: irem           
        //   136: istore_3        /* end */
        //   137: iload_2         /* start */
        //   138: iload_3         /* end */
        //   139: if_icmple       168
        //   142: aload_0         /* this */
        //   143: getfield        kotlin/collections/RingBuffer.buffer:[Ljava/lang/Object;
        //   146: aconst_null    
        //   147: iload_2         /* start */
        //   148: aload_0         /* this */
        //   149: getfield        kotlin/collections/RingBuffer.capacity:I
        //   152: invokestatic    kotlin/collections/ArraysKt.fill:([Ljava/lang/Object;Ljava/lang/Object;II)V
        //   155: aload_0         /* this */
        //   156: getfield        kotlin/collections/RingBuffer.buffer:[Ljava/lang/Object;
        //   159: aconst_null    
        //   160: iconst_0       
        //   161: iload_3         /* end */
        //   162: invokestatic    kotlin/collections/ArraysKt.fill:([Ljava/lang/Object;Ljava/lang/Object;II)V
        //   165: goto            178
        //   168: aload_0         /* this */
        //   169: getfield        kotlin/collections/RingBuffer.buffer:[Ljava/lang/Object;
        //   172: aconst_null    
        //   173: iload_2         /* start */
        //   174: iload_3         /* end */
        //   175: invokestatic    kotlin/collections/ArraysKt.fill:([Ljava/lang/Object;Ljava/lang/Object;II)V
        //   178: aload_0         /* this */
        //   179: iload_3         /* end */
        //   180: putfield        kotlin/collections/RingBuffer.startIndex:I
        //   183: aload_0         /* this */
        //   184: aload_0         /* this */
        //   185: invokevirtual   kotlin/collections/RingBuffer.size:()I
        //   188: iload_1         /* n */
        //   189: isub           
        //   190: putfield        kotlin/collections/RingBuffer.size:I
        //   193: return         
        //    StackMapTable: 00 09 08 40 01 24 0B 40 01 30 FF 00 3B 00 07 07 00 02 01 01 01 07 00 02 01 01 00 00 09 FF 00 0E 00 02 07 00 02 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final int forward(final int $this$forward, final int n) {
        final int $i$f$forward = 0;
        return ($this$forward + n) % access$getCapacity$p(this);
    }
    
    public static final /* synthetic */ int access$getCapacity$p(final RingBuffer $this) {
        return $this.capacity;
    }
}
