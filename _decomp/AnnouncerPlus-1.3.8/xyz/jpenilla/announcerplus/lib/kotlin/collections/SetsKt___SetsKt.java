// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004\u001a,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004¨\u0006\r" }, d2 = { "minus", "", "T", "element", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "elements", "", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "minusElement", "plus", "plusElement", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt")
@SourceDebugExtension({ "SMAP\n_Sets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n865#2,2:141\n855#2,2:143\n1#3:145\n*S KotlinDebug\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n*L\n29#1:141,2\n53#1:143,2\n*E\n" })
class SetsKt___SetsKt extends SetsKt__SetsKt
{
    @NotNull
    public static final <T> Set<T> minus(@NotNull final Set<? extends T> $this$minus, final T element) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        final LinkedHashSet result = new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity($this$minus.size()));
        boolean removed = false;
        final Iterable $this$filterTo$iv = $this$minus;
        final int $i$f$filterTo = 0;
        for (final Object it : $this$filterTo$iv) {
            final Object element$iv = it;
            final int n = 0;
            boolean b;
            if (!removed && Intrinsics.areEqual(it, element)) {
                removed = true;
                b = false;
            }
            else {
                b = true;
            }
            if (b) {
                result.add(element$iv);
            }
        }
        return result;
    }
    
    @NotNull
    public static final <T> Set<T> minus(@NotNull final Set<? extends T> $this$minus, @NotNull final T[] elements) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)$this$minus);
        CollectionsKt__MutableCollectionsKt.removeAll(result, elements);
        return result;
    }
    
    @NotNull
    public static final <T> Set<T> minus(@NotNull final Set<? extends T> $this$minus, @NotNull final Iterable<? extends T> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* elements */
        //     7: ldc             "elements"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* elements */
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.convertToListIfNotCollection:(Ljava/lang/Iterable;)Ljava/util/Collection;
        //    16: astore_2        /* other */
        //    17: aload_2         /* other */
        //    18: invokeinterface java/util/Collection.isEmpty:()Z
        //    23: ifeq            34
        //    26: aload_0         /* $this$minus */
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //    33: areturn        
        //    34: aload_2         /* other */
        //    35: instanceof      Ljava/util/Set;
        //    38: ifeq            125
        //    41: aload_0         /* $this$minus */
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore_3       
        //    46: new             Ljava/util/LinkedHashSet;
        //    49: dup            
        //    50: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv
        //    58: iconst_0       
        //    59: istore          $i$f$filterNotTo
        //    61: aload_3         /* $this$filterNotTo$iv */
        //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    67: astore          6
        //    69: aload           6
        //    71: invokeinterface java/util/Iterator.hasNext:()Z
        //    76: ifeq            119
        //    79: aload           6
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv
        //    88: aload           element$iv
        //    90: astore          it
        //    92: iconst_0       
        //    93: istore          $i$a$-filterNotTo-SetsKt___SetsKt$minus$2
        //    95: aload_2         /* other */
        //    96: aload           it
        //    98: invokeinterface java/util/Collection.contains:(Ljava/lang/Object;)Z
        //   103: ifne            69
        //   106: aload           destination$iv
        //   108: aload           element$iv
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            69
        //   119: aload           destination$iv
        //   121: checkcast       Ljava/util/Set;
        //   124: areturn        
        //   125: new             Ljava/util/LinkedHashSet;
        //   128: dup            
        //   129: aload_0         /* $this$minus */
        //   130: checkcast       Ljava/util/Collection;
        //   133: invokespecial   java/util/LinkedHashSet.<init>:(Ljava/util/Collection;)V
        //   136: astore_3        /* result */
        //   137: aload_3         /* result */
        //   138: aload_2         /* other */
        //   139: invokevirtual   java/util/LinkedHashSet.removeAll:(Ljava/util/Collection;)Z
        //   142: pop            
        //   143: aload_3         /* result */
        //   144: checkcast       Ljava/util/Set;
        //   147: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/util/Set<+TT;>;Ljava/lang/Iterable<+TT;>;)Ljava/util/Set<TT;>;
        //    StackMapTable: 00 04 FC 00 22 07 00 5B FF 00 22 00 07 07 00 35 07 00 45 07 00 5B 07 00 45 07 00 5B 01 07 00 4D 00 00 31 FF 00 05 00 03 07 00 35 07 00 45 07 00 5B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T> Set<T> minus(@NotNull final Set<? extends T> $this$minus, @NotNull final Sequence<? extends T> elements) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)$this$minus);
        CollectionsKt__MutableCollectionsKt.removeAll((Collection<? super Object>)result, (Sequence<?>)elements);
        return result;
    }
    
    @InlineOnly
    private static final <T> Set<T> minusElement(final Set<? extends T> $this$minusElement, final T element) {
        Intrinsics.checkNotNullParameter($this$minusElement, "<this>");
        return (Set<T>)minus($this$minusElement, (Object)element);
    }
    
    @NotNull
    public static final <T> Set<T> plus(@NotNull final Set<? extends T> $this$plus, final T element) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        final LinkedHashSet result = new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity($this$plus.size() + 1));
        result.addAll($this$plus);
        result.add(element);
        return result;
    }
    
    @NotNull
    public static final <T> Set<T> plus(@NotNull final Set<? extends T> $this$plus, @NotNull final T[] elements) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        final LinkedHashSet result = new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity($this$plus.size() + elements.length));
        result.addAll($this$plus);
        CollectionsKt__MutableCollectionsKt.addAll(result, elements);
        return result;
    }
    
    @NotNull
    public static final <T> Set<T> plus(@NotNull final Set<? extends T> $this$plus, @NotNull final Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        final Integer collectionSizeOrNull = CollectionsKt__IterablesKt.collectionSizeOrNull((Iterable<?>)elements);
        int expectedSize;
        if (collectionSizeOrNull != null) {
            final int it = collectionSizeOrNull.intValue();
            final int n = 0;
            expectedSize = $this$plus.size() + it;
        }
        else {
            expectedSize = $this$plus.size() * 2;
        }
        final LinkedHashSet result = new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(expectedSize));
        result.addAll($this$plus);
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)result, (Iterable<?>)elements);
        return result;
    }
    
    @NotNull
    public static final <T> Set<T> plus(@NotNull final Set<? extends T> $this$plus, @NotNull final Sequence<? extends T> elements) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        final LinkedHashSet result = new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity($this$plus.size() * 2));
        result.addAll($this$plus);
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)result, (Sequence<?>)elements);
        return result;
    }
    
    @InlineOnly
    private static final <T> Set<T> plusElement(final Set<? extends T> $this$plusElement, final T element) {
        Intrinsics.checkNotNullParameter($this$plusElement, "<this>");
        return (Set<T>)plus($this$plusElement, (Object)element);
    }
    
    public SetsKt___SetsKt() {
    }
}
