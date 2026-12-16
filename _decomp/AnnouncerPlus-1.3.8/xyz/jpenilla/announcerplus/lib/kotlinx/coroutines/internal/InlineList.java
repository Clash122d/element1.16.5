// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0080@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00f8\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J$\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\fH\u0086\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0086\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u00f8\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0017" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/InlineList;", "E", "", "holder", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "equals", "", "other", "forEachReversed", "", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "forEachReversed-impl", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "hashCode", "", "plus", "element", "plus-UZ7vuAc", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class InlineList<E>
{
    private final Object holder = holder;
    
    @NotNull
    public static final Object plus-UZ7vuAc(final Object $this, final E element) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (element instanceof List) {
                throw new AssertionError();
            }
        }
        Object o;
        if ($this == null) {
            o = constructor-impl(element);
        }
        else if ($this instanceof ArrayList) {
            if ($this == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<E> /* = java.util.ArrayList<E> */");
            }
            ((ArrayList)$this).add(element);
            o = constructor-impl($this);
        }
        else {
            final ArrayList list = new ArrayList(4);
            list.add($this);
            list.add(element);
            o = constructor-impl(list);
        }
        return o;
    }
    
    public static final void forEachReversed-impl(final Object $this, @NotNull final Function1<? super E, Unit> action) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$forEachReversed */
        //     3: aload_0         /* $this */
        //     4: astore_3       
        //     5: aload_3        
        //     6: ifnonnull       10
        //     9: return         
        //    10: aload_3        
        //    11: instanceof      Ljava/util/ArrayList;
        //    14: ifne            28
        //    17: aload_1         /* action */
        //    18: aload_0         /* $this */
        //    19: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    24: pop            
        //    25: goto            85
        //    28: aload_0         /* $this */
        //    29: dup            
        //    30: ifnonnull       43
        //    33: new             Ljava/lang/NullPointerException;
        //    36: dup            
        //    37: ldc             "null cannot be cast to non-null type kotlin.collections.ArrayList<E> /* = java.util.ArrayList<E> */"
        //    39: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    42: athrow         
        //    43: checkcast       Ljava/util/ArrayList;
        //    46: astore          list
        //    48: aload           list
        //    50: invokevirtual   java/util/ArrayList.size:()I
        //    53: iconst_1       
        //    54: isub           
        //    55: istore          5
        //    57: iconst_0       
        //    58: istore          6
        //    60: iload           5
        //    62: iflt            85
        //    65: aload_1         /* action */
        //    66: aload           list
        //    68: iload           i
        //    70: invokevirtual   java/util/ArrayList.get:(I)Ljava/lang/Object;
        //    73: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    78: pop            
        //    79: iinc            i, -1
        //    82: goto            60
        //    85: return         
        //    Signature:
        //  (Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TE;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)V
        //    StackMapTable: 00 05 FD 00 0A 01 07 00 05 11 4E 07 00 05 FE 00 10 07 00 42 01 01 F8 00 18
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static Object constructor-impl(@Nullable final Object holder) {
        return holder;
    }
    
    @NotNull
    public static String toString-impl(final Object obj) {
        return "InlineList(holder=" + obj + ")";
    }
    
    public static int hashCode-impl(final Object o) {
        return (o != null) ? o.hashCode() : 0;
    }
    
    public static boolean equals-impl(final Object first, @Nullable final Object o) {
        return o instanceof InlineList && Intrinsics.areEqual(first, ((InlineList)o).unbox-impl());
    }
    
    public static final boolean equals-impl0(@Nullable final Object p1, @Nullable final Object p2) {
        return Intrinsics.areEqual(p1, p2);
    }
    
    @Nullable
    public final /* synthetic */ Object unbox-impl() {
        return this.holder;
    }
    
    @Override
    public String toString() {
        return toString-impl(this.holder);
    }
    
    @Override
    public int hashCode() {
        return hashCode-impl(this.holder);
    }
    
    @Override
    public boolean equals(final Object o) {
        return equals-impl(this.holder, o);
    }
}
