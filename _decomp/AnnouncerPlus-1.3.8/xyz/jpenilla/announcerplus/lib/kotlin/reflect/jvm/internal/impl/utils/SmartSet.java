// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ArrayIteratorKt;
import java.util.NoSuchElementException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableIterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collections;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractMutableSet;

@SourceDebugExtension({ "SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n" })
public final class SmartSet<T> extends AbstractMutableSet<T>
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private Object data;
    private int size;
    
    private SmartSet() {
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    public void setSize(final int <set-?>) {
        this.size = <set-?>;
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        Iterator<T> iterator;
        if (this.size() == 0) {
            iterator = Collections.emptySet().iterator();
        }
        else if (this.size() == 1) {
            iterator = new SingletonIterator<T>((T)this.data);
        }
        else if (this.size() < 5) {
            final Object data = this.data;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            iterator = new ArrayIterator<T>((Object[])data);
        }
        else {
            final Object data2 = this.data;
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            iterator = TypeIntrinsics.asMutableSet(data2).iterator();
        }
        return iterator;
    }
    
    @Override
    public boolean add(final T element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //     5: ifne            16
        //     8: aload_0         /* this */
        //     9: aload_1         /* element */
        //    10: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //    13: goto            202
        //    16: aload_0         /* this */
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //    20: iconst_1       
        //    21: if_icmpne       61
        //    24: aload_0         /* this */
        //    25: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //    28: aload_1         /* element */
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    32: ifeq            37
        //    35: iconst_0       
        //    36: ireturn        
        //    37: aload_0         /* this */
        //    38: iconst_2       
        //    39: anewarray       Ljava/lang/Object;
        //    42: astore_2       
        //    43: aload_2        
        //    44: iconst_0       
        //    45: aload_0         /* this */
        //    46: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //    49: aastore        
        //    50: aload_2        
        //    51: iconst_1       
        //    52: aload_1         /* element */
        //    53: aastore        
        //    54: aload_2        
        //    55: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //    58: goto            202
        //    61: aload_0         /* this */
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //    65: iconst_5       
        //    66: if_icmpge       176
        //    69: aload_0         /* this */
        //    70: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //    73: dup            
        //    74: ldc             "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>"
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: checkcast       [Ljava/lang/Object;
        //    82: astore_2        /* arr */
        //    83: aload_2         /* arr */
        //    84: aload_1         /* element */
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
        //    88: ifeq            93
        //    91: iconst_0       
        //    92: ireturn        
        //    93: aload_0         /* this */
        //    94: aload_0         /* this */
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //    98: iconst_4       
        //    99: if_icmpne       133
        //   102: aload_2         /* arr */
        //   103: aload_2         /* arr */
        //   104: arraylength    
        //   105: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.linkedSetOf:([Ljava/lang/Object;)Ljava/util/LinkedHashSet;
        //   111: astore_3       
        //   112: aload_3        
        //   113: astore          4
        //   115: astore          6
        //   117: iconst_0       
        //   118: istore          $i$a$-apply-SmartSet$add$1
        //   120: aload           $this$add_u24lambda_u240
        //   122: aload_1         /* element */
        //   123: invokevirtual   java/util/LinkedHashSet.add:(Ljava/lang/Object;)Z
        //   126: pop            
        //   127: aload           6
        //   129: aload_3        
        //   130: goto            170
        //   133: aload_2         /* arr */
        //   134: aload_0         /* this */
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //   138: iconst_1       
        //   139: iadd           
        //   140: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   143: dup            
        //   144: ldc             "copyOf(...)"
        //   146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   149: astore_3       
        //   150: aload_3        
        //   151: astore          4
        //   153: astore          6
        //   155: iconst_0       
        //   156: istore          $i$a$-apply-SmartSet$add$2
        //   158: aload           $this$add_u24lambda_u241
        //   160: aload           $this$add_u24lambda_u241
        //   162: arraylength    
        //   163: iconst_1       
        //   164: isub           
        //   165: aload_1         /* element */
        //   166: aastore        
        //   167: aload           6
        //   169: aload_3        
        //   170: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //   173: goto            202
        //   176: aload_0         /* this */
        //   177: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.data:Ljava/lang/Object;
        //   180: dup            
        //   181: ldc             "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>"
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   186: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.asMutableSet:(Ljava/lang/Object;)Ljava/util/Set;
        //   189: astore_2        /* set */
        //   190: aload_2         /* set */
        //   191: aload_1         /* element */
        //   192: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   197: ifne            202
        //   200: iconst_0       
        //   201: ireturn        
        //   202: aload_0         /* this */
        //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.size:()I
        //   206: istore_2       
        //   207: aload_0         /* this */
        //   208: iload_2        
        //   209: iconst_1       
        //   210: iadd           
        //   211: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.setSize:(I)V
        //   214: iconst_1       
        //   215: ireturn        
        //    Signature:
        //  (TT;)Z
        //    StackMapTable: 00 08 10 14 17 FC 00 1F 07 00 46 67 07 00 02 FF 00 24 00 01 07 00 02 00 02 07 00 02 07 00 5A FC 00 05 07 00 5A FA 00 19
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void clear() {
        this.data = null;
        this.setSize(0);
    }
    
    @Override
    public boolean contains(final Object element) {
        boolean b;
        if (this.size() == 0) {
            b = false;
        }
        else if (this.size() == 1) {
            b = Intrinsics.areEqual(this.data, element);
        }
        else if (this.size() < 5) {
            final Object data = this.data;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            b = ArraysKt___ArraysKt.contains((Object[])data, element);
        }
        else {
            final Object data2 = this.data;
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
            b = ((Set)data2).contains(element);
        }
        return b;
    }
    
    @JvmStatic
    @NotNull
    public static final <T> SmartSet<T> create() {
        return SmartSet.Companion.create();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final <T> SmartSet<T> create() {
            return new SmartSet<T>(null);
        }
        
        @JvmStatic
        @NotNull
        public final <T> SmartSet<T> create(@NotNull final Collection<? extends T> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            final SmartSet $this$create_u24lambda_u240 = new SmartSet(null);
            final int n = 0;
            $this$create_u24lambda_u240.addAll(set);
            return $this$create_u24lambda_u240;
        }
    }
    
    private static final class SingletonIterator<T> implements Iterator<T>, KMutableIterator
    {
        private final T element;
        private boolean hasNext;
        
        public SingletonIterator(final T element) {
            this.element = element;
            this.hasNext = true;
        }
        
        @Override
        public T next() {
            if (this.hasNext) {
                this.hasNext = false;
                return this.element;
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @NotNull
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class ArrayIterator<T> implements Iterator<T>, KMutableIterator
    {
        @NotNull
        private final Iterator<T> arrayIterator;
        
        public ArrayIterator(@NotNull final T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.arrayIterator = ArrayIteratorKt.iterator(array);
        }
        
        @Override
        public boolean hasNext() {
            return this.arrayIterator.hasNext();
        }
        
        @Override
        public T next() {
            return this.arrayIterator.next();
        }
        
        @NotNull
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
