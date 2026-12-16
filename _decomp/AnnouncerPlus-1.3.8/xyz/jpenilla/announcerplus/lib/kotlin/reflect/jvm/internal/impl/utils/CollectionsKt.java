// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ncollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1216#2,2:114\n1246#2,4:116\n1#3:120\n*S KotlinDebug\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n22#1:114,2\n22#1:116,4\n*E\n" })
public final class CollectionsKt
{
    @NotNull
    public static final <K> Map<K, Integer> mapToIndex(@NotNull final Iterable<? extends K> $this$mapToIndex) {
        Intrinsics.checkNotNullParameter($this$mapToIndex, "<this>");
        final LinkedHashMap map = new LinkedHashMap();
        final Iterator<? extends K> iterator = $this$mapToIndex.iterator();
        int n = 0;
        while (iterator.hasNext()) {
            final int index = n;
            ++n;
            final Object k = iterator.next();
            map.put(k, index);
        }
        return map;
    }
    
    public static final <T> void addIfNotNull(@NotNull final Collection<T> $this$addIfNotNull, @Nullable final T t) {
        Intrinsics.checkNotNullParameter($this$addIfNotNull, "<this>");
        if (t != null) {
            $this$addIfNotNull.add(t);
        }
    }
    
    @NotNull
    public static final <K, V> HashMap<K, V> newHashMapWithExpectedSize(final int expectedSize) {
        return new HashMap<K, V>(capacity(expectedSize));
    }
    
    @NotNull
    public static final <E> HashSet<E> newHashSetWithExpectedSize(final int expectedSize) {
        return new HashSet<E>(capacity(expectedSize));
    }
    
    @NotNull
    public static final <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(final int expectedSize) {
        return new LinkedHashSet<E>(capacity(expectedSize));
    }
    
    private static final int capacity(final int expectedSize) {
        return (expectedSize < 3) ? 3 : (expectedSize + expectedSize / 3 + 1);
    }
    
    @NotNull
    public static final <T> List<T> compact(@NotNull final ArrayList<T> $this$compact) {
        Intrinsics.checkNotNullParameter($this$compact, "<this>");
        return switch ($this$compact.size()) {
            case 0 -> CollectionsKt__CollectionsKt.emptyList();
            case 1 -> CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt___CollectionsKt.first((List<? extends T>)$this$compact));
            default -> {
                final ArrayList $this$compact_u24lambda_u241 = $this$compact;
                final int n = 0;
                $this$compact_u24lambda_u241.trimToSize();
                yield $this$compact;
            }
        };
    }
}
