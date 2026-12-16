// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.collections.builders;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import java.util.Arrays;
import kotlin.collections.AbstractList;
import java.util.Set;
import java.util.Collection;
import java.io.NotSerializableException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableMap;
import java.io.Serializable;
import java.util.Map;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0081\u0001*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00060\u0004j\u0002`\u0005:\f\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001BG\b\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0013J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020!H\u0016J\u0015\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020!2\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010,J\u0018\u0010.\u001a\u0004\u0018\u00018\u00012\u0006\u0010+\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010/J\u001f\u00100\u001a\u0004\u0018\u00018\u00012\u0006\u0010+\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00101J\u001e\u00102\u001a\u0002032\u0014\u00104\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&H\u0016J\u0017\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010+\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\b\u00106\u001a\u000203H\u0016J\u0013\u0010B\u001a\u00020!2\b\u0010C\u001a\u0004\u0018\u00010(H\u0096\u0002J\b\u0010D\u001a\u00020\rH\u0016J\b\u0010E\u001a\u00020FH\u0016J\b\u0010K\u001a\u000203H\u0002J\r\u0010L\u001a\u000203H\u0000¢\u0006\u0002\bMJ\u0010\u0010N\u001a\u0002032\u0006\u0010O\u001a\u00020\rH\u0002J\u0010\u0010P\u001a\u00020!2\u0006\u0010Q\u001a\u00020\rH\u0002J\u0010\u0010R\u001a\u0002032\u0006\u0010S\u001a\u00020\rH\u0002J\u0013\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0002¢\u0006\u0002\u0010UJ\u0015\u0010V\u001a\u00020\r2\u0006\u0010+\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010WJ\u0010\u0010X\u001a\u0002032\u0006\u0010Y\u001a\u00020!H\u0002J\u0010\u0010Z\u001a\u0002032\u0006\u0010[\u001a\u00020\rH\u0002J\u0010\u0010\\\u001a\u00020!2\u0006\u0010]\u001a\u00020\rH\u0002J\u0015\u0010^\u001a\u00020\r2\u0006\u0010+\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010WJ\u0015\u0010_\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010WJ\u0017\u0010`\u001a\u00020\r2\u0006\u0010+\u001a\u00028\u0000H\u0000¢\u0006\u0004\ba\u0010WJ\u0017\u0010b\u001a\u00020!2\u0006\u0010+\u001a\u00028\u0000H\u0000¢\u0006\u0004\bc\u0010,J\u0010\u0010d\u001a\u0002032\u0006\u0010e\u001a\u00020\rH\u0002J\u0010\u0010f\u001a\u0002032\u0006\u0010g\u001a\u00020\rH\u0002J!\u0010h\u001a\u00020!2\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010jH\u0000¢\u0006\u0002\bkJ\u0018\u0010l\u001a\u00020!2\u000e\u0010C\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030&H\u0002J\u0019\u0010m\u001a\u00020!2\n\u0010n\u001a\u0006\u0012\u0002\b\u00030oH\u0000¢\u0006\u0002\bpJ\u001c\u0010q\u001a\u00020!2\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010jH\u0002J\"\u0010r\u001a\u00020!2\u0018\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010j0oH\u0002J!\u0010s\u001a\u00020!2\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010jH\u0000¢\u0006\u0002\btJ\u0017\u0010u\u001a\u00020!2\u0006\u0010v\u001a\u00028\u0001H\u0000¢\u0006\u0004\bw\u0010,J\u0019\u0010x\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010yH\u0000¢\u0006\u0002\bzJ\u0019\u0010{\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010|H\u0000¢\u0006\u0002\b}J\u001a\u0010~\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u007fH\u0000¢\u0006\u0003\b\u0080\u0001R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u0000088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00010<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R&\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010@088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010:R\u0014\u0010G\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u001aR\u0014\u0010I\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u001a¨\u0006\u0087\u0001" }, d2 = { "Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "keysArray", "", "valuesArray", "presenceArray", "", "hashArray", "maxProbeDistance", "", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "[Ljava/lang/Object;", "hashShift", "modCount", "value", "size", "getSize", "()I", "keysView", "Lkotlin/collections/builders/MapBuilderKeys;", "valuesView", "Lkotlin/collections/builders/MapBuilderValues;", "entriesView", "Lkotlin/collections/builders/MapBuilderEntries;", "", "isReadOnly", "isReadOnly$kotlin_stdlib", "()Z", "build", "", "writeReplace", "", "isEmpty", "containsKey", "key", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "", "from", "remove", "clear", "keys", "", "getKeys", "()Ljava/util/Set;", "values", "", "getValues", "()Ljava/util/Collection;", "entries", "", "getEntries", "equals", "other", "hashCode", "toString", "", "capacity", "getCapacity$kotlin_stdlib", "hashSize", "getHashSize", "registerModification", "checkIsMutable", "checkIsMutable$kotlin_stdlib", "ensureExtraCapacity", "n", "shouldCompact", "extraCapacity", "ensureCapacity", "minCapacity", "allocateValuesArray", "()[Ljava/lang/Object;", "hash", "(Ljava/lang/Object;)I", "compact", "updateHashArray", "rehash", "newHashSize", "putRehash", "i", "findKey", "findValue", "addKey", "addKey$kotlin_stdlib", "removeKey", "removeKey$kotlin_stdlib", "removeEntryAt", "index", "removeHashAt", "removedHash", "containsEntry", "entry", "", "containsEntry$kotlin_stdlib", "contentEquals", "containsAllEntries", "m", "", "containsAllEntries$kotlin_stdlib", "putEntry", "putAllEntries", "removeEntry", "removeEntry$kotlin_stdlib", "removeValue", "element", "removeValue$kotlin_stdlib", "keysIterator", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "keysIterator$kotlin_stdlib", "valuesIterator", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "valuesIterator$kotlin_stdlib", "entriesIterator", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "entriesIterator$kotlin_stdlib", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n1#2:748\n*E\n" })
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private K[] keysArray;
    @Nullable
    private V[] valuesArray;
    @NotNull
    private int[] presenceArray;
    @NotNull
    private int[] hashArray;
    private int maxProbeDistance;
    private int length;
    private int hashShift;
    private int modCount;
    private int size;
    @Nullable
    private MapBuilderKeys<K> keysView;
    @Nullable
    private MapBuilderValues<V> valuesView;
    @Nullable
    private MapBuilderEntries<K, V> entriesView;
    private boolean isReadOnly;
    private static final int MAGIC = -1640531527;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int TOMBSTONE = -1;
    @NotNull
    private static final MapBuilder Empty;
    
    private MapBuilder(final K[] keysArray, final V[] valuesArray, final int[] presenceArray, final int[] hashArray, final int maxProbeDistance, final int length) {
        this.keysArray = keysArray;
        this.valuesArray = valuesArray;
        this.presenceArray = presenceArray;
        this.hashArray = hashArray;
        this.maxProbeDistance = maxProbeDistance;
        this.length = length;
        this.hashShift = MapBuilder.Companion.computeShift(this.getHashSize());
    }
    
    public int getSize() {
        return this.size;
    }
    
    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }
    
    public MapBuilder() {
        this(8);
    }
    
    public MapBuilder(final int initialCapacity) {
        this(ListBuilderKt.arrayOfUninitializedElements(initialCapacity), null, new int[initialCapacity], new int[MapBuilder.Companion.computeHashSize(initialCapacity)], 2, 0);
    }
    
    @NotNull
    public final Map<K, V> build() {
        this.checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        Map map;
        if (this.size() > 0) {
            map = this;
        }
        else {
            final MapBuilder empty = MapBuilder.Empty;
            Intrinsics.checkNotNull(empty, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
            map = empty;
        }
        return map;
    }
    
    private final Object writeReplace() {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.findKey(key) >= 0;
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.findValue(value) >= 0;
    }
    
    @Nullable
    @Override
    public V get(final Object key) {
        final int index = this.findKey(key);
        if (index < 0) {
            return null;
        }
        final V[] valuesArray = this.valuesArray;
        Intrinsics.checkNotNull(valuesArray);
        return valuesArray[index];
    }
    
    @Nullable
    @Override
    public V put(final K key, final V value) {
        this.checkIsMutable$kotlin_stdlib();
        final int index = this.addKey$kotlin_stdlib(key);
        final Object[] valuesArray = this.allocateValuesArray();
        if (index < 0) {
            final Object oldValue = valuesArray[-index - 1];
            valuesArray[-index - 1] = value;
            return (V)oldValue;
        }
        valuesArray[index] = value;
        return null;
    }
    
    @Override
    public void putAll(@NotNull final Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.checkIsMutable$kotlin_stdlib();
        this.putAllEntries(from.entrySet());
    }
    
    @Nullable
    @Override
    public V remove(final Object key) {
        this.checkIsMutable$kotlin_stdlib();
        final int index = this.findKey(key);
        if (index < 0) {
            return null;
        }
        final V[] valuesArray = this.valuesArray;
        Intrinsics.checkNotNull(valuesArray);
        final Object oldValue = valuesArray[index];
        this.removeEntryAt(index);
        return (V)oldValue;
    }
    
    @Override
    public void clear() {
        this.checkIsMutable$kotlin_stdlib();
        int i = 0;
        final int n = this.length - 1;
        if (i <= n) {
            while (true) {
                final int hash = this.presenceArray[i];
                if (hash >= 0) {
                    this.hashArray[hash] = 0;
                    this.presenceArray[i] = -1;
                }
                if (i == n) {
                    break;
                }
                ++i;
            }
        }
        ListBuilderKt.resetRange(this.keysArray, 0, this.length);
        final V[] valuesArray = this.valuesArray;
        if (valuesArray != null) {
            ListBuilderKt.resetRange(valuesArray, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.registerModification();
    }
    
    @NotNull
    public Set<K> getKeys() {
        final MapBuilderKeys cur = this.keysView;
        Set set;
        if (cur == null) {
            final MapBuilderKeys new1 = new MapBuilderKeys((MapBuilder<E, ?>)this);
            this.keysView = new1;
            set = new1;
        }
        else {
            set = cur;
        }
        return set;
    }
    
    @NotNull
    public Collection<V> getValues() {
        final MapBuilderValues cur = this.valuesView;
        Collection collection;
        if (cur == null) {
            final MapBuilderValues new1 = new MapBuilderValues((MapBuilder<?, V>)this);
            this.valuesView = new1;
            collection = new1;
        }
        else {
            collection = cur;
        }
        return collection;
    }
    
    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        final MapBuilderEntries cur = this.entriesView;
        if (cur == null) {
            final MapBuilderEntries new1 = new MapBuilderEntries((MapBuilder<K, V>)this);
            this.entriesView = new1;
            return new1;
        }
        return cur;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other == this || (other instanceof Map && this.contentEquals((Map<?, ?>)other));
    }
    
    @Override
    public int hashCode() {
        int result = 0;
        final EntriesItr it = this.entriesIterator$kotlin_stdlib();
        while (it.hasNext()) {
            result += it.nextHashCode$kotlin_stdlib();
        }
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(2 + this.size() * 3);
        sb.append("{");
        int i = 0;
        final EntriesItr it = this.entriesIterator$kotlin_stdlib();
        while (it.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            it.nextAppendString(sb);
            ++i;
        }
        sb.append("}");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }
    
    private final int getHashSize() {
        return this.hashArray.length;
    }
    
    private final void registerModification() {
        ++this.modCount;
    }
    
    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }
    
    private final void ensureExtraCapacity(final int n) {
        if (this.shouldCompact(n)) {
            this.compact(true);
        }
        else {
            this.ensureCapacity(this.length + n);
        }
    }
    
    private final boolean shouldCompact(final int extraCapacity) {
        final int spareCapacity = this.getCapacity$kotlin_stdlib() - this.length;
        final int gaps = this.length - this.size();
        return spareCapacity < extraCapacity && gaps + spareCapacity >= extraCapacity && gaps >= this.getCapacity$kotlin_stdlib() / 4;
    }
    
    private final void ensureCapacity(final int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > this.getCapacity$kotlin_stdlib()) {
            final int newSize = AbstractList.Companion.newCapacity$kotlin_stdlib(this.getCapacity$kotlin_stdlib(), minCapacity);
            this.keysArray = ListBuilderKt.copyOfUninitializedElements(this.keysArray, newSize);
            final V[] valuesArray = this.valuesArray;
            this.valuesArray = (V[])((valuesArray != null) ? ListBuilderKt.copyOfUninitializedElements(valuesArray, newSize) : null);
            final int[] copy = Arrays.copyOf(this.presenceArray, newSize);
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
            this.presenceArray = copy;
            final int newHashSize = MapBuilder.Companion.computeHashSize(newSize);
            if (newHashSize > this.getHashSize()) {
                this.rehash(newHashSize);
            }
        }
    }
    
    private final V[] allocateValuesArray() {
        final Object[] curValuesArray = this.valuesArray;
        if (curValuesArray != null) {
            return (V[])curValuesArray;
        }
        final Object[] newValuesArray = ListBuilderKt.arrayOfUninitializedElements(this.getCapacity$kotlin_stdlib());
        return this.valuesArray = (V[])newValuesArray;
    }
    
    private final int hash(final K key) {
        return ((key != null) ? key.hashCode() : 0) * -1640531527 >>> this.hashShift;
    }
    
    private final void compact(final boolean updateHashArray) {
        int i = 0;
        int j = 0;
        final Object[] valuesArray = this.valuesArray;
        while (i < this.length) {
            final int hash = this.presenceArray[i];
            if (hash >= 0) {
                this.keysArray[j] = this.keysArray[i];
                if (valuesArray != null) {
                    valuesArray[j] = valuesArray[i];
                }
                if (updateHashArray) {
                    this.presenceArray[j] = hash;
                    this.hashArray[hash] = j + 1;
                }
                ++j;
            }
            ++i;
        }
        ListBuilderKt.resetRange(this.keysArray, j, this.length);
        final Object[] $this$resetRange = valuesArray;
        if ($this$resetRange != null) {
            ListBuilderKt.resetRange($this$resetRange, j, this.length);
        }
        this.length = j;
    }
    
    private final void rehash(final int newHashSize) {
        this.registerModification();
        if (this.length > this.size()) {
            this.compact(false);
        }
        this.hashArray = new int[newHashSize];
        this.hashShift = MapBuilder.Companion.computeShift(newHashSize);
        int i = 0;
        while (i < this.length) {
            if (!this.putRehash(i++)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }
    
    private final boolean putRehash(final int i) {
        int hash = this.hash(this.keysArray[i]);
        int probesLeft = this.maxProbeDistance;
        while (true) {
            final int index = this.hashArray[hash];
            if (index == 0) {
                this.hashArray[hash] = i + 1;
                this.presenceArray[i] = hash;
                return true;
            }
            if (--probesLeft < 0) {
                return false;
            }
            if (hash-- != 0) {
                continue;
            }
            hash = this.getHashSize() - 1;
        }
    }
    
    private final int findKey(final K key) {
        int hash = this.hash(key);
        int probesLeft = this.maxProbeDistance;
        while (true) {
            final int index = this.hashArray[hash];
            if (index == 0) {
                return -1;
            }
            if (index > 0 && Intrinsics.areEqual(this.keysArray[index - 1], key)) {
                return index - 1;
            }
            if (--probesLeft < 0) {
                return -1;
            }
            if (hash-- != 0) {
                continue;
            }
            hash = this.getHashSize() - 1;
        }
    }
    
    private final int findValue(final V value) {
        int i = this.length;
        while (--i >= 0) {
            if (this.presenceArray[i] >= 0) {
                final V[] valuesArray = this.valuesArray;
                Intrinsics.checkNotNull(valuesArray);
                if (Intrinsics.areEqual(valuesArray[i], value)) {
                    return i;
                }
                continue;
            }
        }
        return -1;
    }
    
    public final int addKey$kotlin_stdlib(final K key) {
        this.checkIsMutable$kotlin_stdlib();
        while (true) {
            int hash = this.hash(key);
            final int tentativeMaxProbeDistance = RangesKt___RangesKt.coerceAtMost(this.maxProbeDistance * 2, this.getHashSize() / 2);
            int probeDistance = 0;
            while (true) {
                final int index = this.hashArray[hash];
                if (index <= 0) {
                    if (this.length >= this.getCapacity$kotlin_stdlib()) {
                        this.ensureExtraCapacity(1);
                        break;
                    }
                    final int putIndex = this.length++;
                    this.keysArray[putIndex] = key;
                    this.presenceArray[putIndex] = hash;
                    this.hashArray[hash] = putIndex + 1;
                    this.size = this.size() + 1;
                    this.registerModification();
                    if (probeDistance > this.maxProbeDistance) {
                        this.maxProbeDistance = probeDistance;
                    }
                    return putIndex;
                }
                else {
                    if (Intrinsics.areEqual(this.keysArray[index - 1], key)) {
                        return -index;
                    }
                    if (++probeDistance > tentativeMaxProbeDistance) {
                        this.rehash(this.getHashSize() * 2);
                        break;
                    }
                    if (hash-- != 0) {
                        continue;
                    }
                    hash = this.getHashSize() - 1;
                }
            }
        }
    }
    
    public final boolean removeKey$kotlin_stdlib(final K key) {
        this.checkIsMutable$kotlin_stdlib();
        final int index = this.findKey(key);
        if (index < 0) {
            return false;
        }
        this.removeEntryAt(index);
        return true;
    }
    
    private final void removeEntryAt(final int index) {
        ListBuilderKt.resetAt(this.keysArray, index);
        final V[] valuesArray = this.valuesArray;
        if (valuesArray != null) {
            ListBuilderKt.resetAt(valuesArray, index);
        }
        this.removeHashAt(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = this.size() - 1;
        this.registerModification();
    }
    
    private final void removeHashAt(final int removedHash) {
        int hash = removedHash;
        int hole = removedHash;
        int probeDistance = 0;
        int patchAttemptsLeft = RangesKt___RangesKt.coerceAtMost(this.maxProbeDistance * 2, this.getHashSize() / 2);
        do {
            if (hash-- == 0) {
                hash = this.getHashSize() - 1;
            }
            if (++probeDistance > this.maxProbeDistance) {
                this.hashArray[hole] = 0;
                return;
            }
            final int index = this.hashArray[hash];
            if (index == 0) {
                this.hashArray[hole] = 0;
                return;
            }
            if (index < 0) {
                this.hashArray[hole] = -1;
                hole = hash;
                probeDistance = 0;
            }
            else {
                final int otherHash = this.hash(this.keysArray[index - 1]);
                if ((otherHash - hash & this.getHashSize() - 1) < probeDistance) {
                    continue;
                }
                this.hashArray[hole] = index;
                this.presenceArray[index - 1] = hole;
                hole = hash;
                probeDistance = 0;
            }
        } while (--patchAttemptsLeft >= 0);
        this.hashArray[hole] = -1;
    }
    
    public final boolean containsEntry$kotlin_stdlib(@NotNull final Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        final int index = this.findKey(entry.getKey());
        if (index < 0) {
            return false;
        }
        final V[] valuesArray = this.valuesArray;
        Intrinsics.checkNotNull(valuesArray);
        return Intrinsics.areEqual(valuesArray[index], entry.getValue());
    }
    
    private final boolean contentEquals(final Map<?, ?> other) {
        return this.size() == other.size() && this.containsAllEntries$kotlin_stdlib(other.entrySet());
    }
    
    public final boolean containsAllEntries$kotlin_stdlib(@NotNull final Collection<?> m) {
        Intrinsics.checkNotNullParameter(m, "m");
        for (final Object entry : m) {
            try {
                if (entry == null || !this.containsEntry$kotlin_stdlib((Map.Entry<? extends K, ? extends V>)entry)) {
                    return false;
                }
                continue;
            }
            catch (final ClassCastException e) {
                return false;
            }
            break;
        }
        return true;
    }
    
    private final boolean putEntry(final Map.Entry<? extends K, ? extends V> entry) {
        final int index = this.addKey$kotlin_stdlib(entry.getKey());
        final Object[] valuesArray = this.allocateValuesArray();
        if (index >= 0) {
            valuesArray[index] = entry.getValue();
            return true;
        }
        final Object oldValue = valuesArray[-index - 1];
        if (!Intrinsics.areEqual(entry.getValue(), oldValue)) {
            valuesArray[-index - 1] = entry.getValue();
            return true;
        }
        return false;
    }
    
    private final boolean putAllEntries(final Collection<? extends Map.Entry<? extends K, ? extends V>> from) {
        if (from.isEmpty()) {
            return false;
        }
        this.ensureExtraCapacity(from.size());
        final Iterator it = from.iterator();
        boolean updated = false;
        while (it.hasNext()) {
            if (this.putEntry(it.next())) {
                updated = true;
            }
        }
        return updated;
    }
    
    public final boolean removeEntry$kotlin_stdlib(@NotNull final Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.checkIsMutable$kotlin_stdlib();
        final int index = this.findKey(entry.getKey());
        if (index < 0) {
            return false;
        }
        final V[] valuesArray = this.valuesArray;
        Intrinsics.checkNotNull(valuesArray);
        if (!Intrinsics.areEqual(valuesArray[index], entry.getValue())) {
            return false;
        }
        this.removeEntryAt(index);
        return true;
    }
    
    public final boolean removeValue$kotlin_stdlib(final V element) {
        this.checkIsMutable$kotlin_stdlib();
        final int index = this.findValue(element);
        if (index < 0) {
            return false;
        }
        this.removeEntryAt(index);
        return true;
    }
    
    @NotNull
    public final KeysItr<K, V> keysIterator$kotlin_stdlib() {
        return new KeysItr<K, V>(this);
    }
    
    @NotNull
    public final ValuesItr<K, V> valuesIterator$kotlin_stdlib() {
        return new ValuesItr<K, V>(this);
    }
    
    @NotNull
    public final EntriesItr<K, V> entriesIterator$kotlin_stdlib() {
        return new EntriesItr<K, V>(this);
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    @Override
    public final /* bridge */ Set<K> keySet() {
        return this.getKeys();
    }
    
    @Override
    public final /* bridge */ Collection<V> values() {
        return this.getValues();
    }
    
    @Override
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return this.getEntries();
    }
    
    public static final /* synthetic */ MapBuilder access$getEmpty$cp() {
        return MapBuilder.Empty;
    }
    
    public static final /* synthetic */ int access$getModCount$p(final MapBuilder $this) {
        return $this.modCount;
    }
    
    public static final /* synthetic */ int access$getLength$p(final MapBuilder $this) {
        return $this.length;
    }
    
    public static final /* synthetic */ int[] access$getPresenceArray$p(final MapBuilder $this) {
        return $this.presenceArray;
    }
    
    public static final /* synthetic */ Object[] access$getKeysArray$p(final MapBuilder $this) {
        return $this.keysArray;
    }
    
    public static final /* synthetic */ Object[] access$getValuesArray$p(final MapBuilder $this) {
        return $this.valuesArray;
    }
    
    static {
        Companion = new Companion(null);
        final MapBuilder it = new MapBuilder(0);
        final int n = 0;
        it.isReadOnly = true;
        Empty = it;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012" }, d2 = { "Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "MAGIC", "", "INITIAL_CAPACITY", "INITIAL_MAX_PROBE_DISTANCE", "TOMBSTONE", "Empty", "Lkotlin/collections/builders/MapBuilder;", "", "getEmpty$kotlin_stdlib", "()Lkotlin/collections/builders/MapBuilder;", "computeHashSize", "capacity", "computeShift", "hashSize", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final MapBuilder getEmpty$kotlin_stdlib() {
            return MapBuilder.access$getEmpty$cp();
        }
        
        private final int computeHashSize(final int capacity) {
            return Integer.highestOneBit(RangesKt___RangesKt.coerceAtLeast(capacity, 1) * 3);
        }
        
        private final int computeShift(final int hashSize) {
            return Integer.numberOfLeadingZeros(hashSize) + 1;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0015J\r\u0010\u001a\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u001bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lkotlin/collections/builders/MapBuilder$Itr;", "K", "V", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "getMap$kotlin_stdlib", "()Lkotlin/collections/builders/MapBuilder;", "index", "", "getIndex$kotlin_stdlib", "()I", "setIndex$kotlin_stdlib", "(I)V", "lastIndex", "getLastIndex$kotlin_stdlib", "setLastIndex$kotlin_stdlib", "expectedModCount", "initNext", "", "initNext$kotlin_stdlib", "hasNext", "", "remove", "checkForComodification", "checkForComodification$kotlin_stdlib", "kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n1#2:748\n*E\n" })
    public static class Itr<K, V>
    {
        @NotNull
        private final MapBuilder<K, V> map;
        private int index;
        private int lastIndex;
        private int expectedModCount;
        
        public Itr(@NotNull final MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = MapBuilder.access$getModCount$p((MapBuilder<Object, Object>)this.map);
            this.initNext$kotlin_stdlib();
        }
        
        @NotNull
        public final MapBuilder<K, V> getMap$kotlin_stdlib() {
            return this.map;
        }
        
        public final int getIndex$kotlin_stdlib() {
            return this.index;
        }
        
        public final void setIndex$kotlin_stdlib(final int <set-?>) {
            this.index = <set-?>;
        }
        
        public final int getLastIndex$kotlin_stdlib() {
            return this.lastIndex;
        }
        
        public final void setLastIndex$kotlin_stdlib(final int <set-?>) {
            this.lastIndex = <set-?>;
        }
        
        public final void initNext$kotlin_stdlib() {
            while (this.index < MapBuilder.access$getLength$p((MapBuilder<Object, Object>)this.map) && MapBuilder.access$getPresenceArray$p((MapBuilder<Object, Object>)this.map)[this.index] < 0) {
                ++this.index;
            }
        }
        
        public final boolean hasNext() {
            return this.index < MapBuilder.access$getLength$p((MapBuilder<Object, Object>)this.map);
        }
        
        public final void remove() {
            this.checkForComodification$kotlin_stdlib();
            if (this.lastIndex == -1) {
                final int n = 0;
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            this.map.checkIsMutable$kotlin_stdlib();
            ((MapBuilder<Object, Object>)this.map).removeEntryAt(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = MapBuilder.access$getModCount$p((MapBuilder<Object, Object>)this.map);
        }
        
        public final void checkForComodification$kotlin_stdlib() {
            if (MapBuilder.access$getModCount$p((MapBuilder<Object, Object>)this.map) != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib" })
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator
    {
        public KeysItr(@NotNull final MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            super(map);
        }
        
        @Override
        public K next() {
            this.checkForComodification$kotlin_stdlib();
            if (this.getIndex$kotlin_stdlib() >= MapBuilder.access$getLength$p(this.getMap$kotlin_stdlib())) {
                throw new NoSuchElementException();
            }
            final int index$kotlin_stdlib = this.getIndex$kotlin_stdlib();
            this.setIndex$kotlin_stdlib(index$kotlin_stdlib + 1);
            this.setLastIndex$kotlin_stdlib(index$kotlin_stdlib);
            final Object result = MapBuilder.access$getKeysArray$p(this.getMap$kotlin_stdlib())[this.getLastIndex$kotlin_stdlib()];
            this.initNext$kotlin_stdlib();
            return (K)result;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib" })
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator
    {
        public ValuesItr(@NotNull final MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            super(map);
        }
        
        @Override
        public V next() {
            this.checkForComodification$kotlin_stdlib();
            if (this.getIndex$kotlin_stdlib() >= MapBuilder.access$getLength$p(this.getMap$kotlin_stdlib())) {
                throw new NoSuchElementException();
            }
            final int index$kotlin_stdlib = this.getIndex$kotlin_stdlib();
            this.setIndex$kotlin_stdlib(index$kotlin_stdlib + 1);
            this.setLastIndex$kotlin_stdlib(index$kotlin_stdlib);
            final Object[] access$getValuesArray$p = MapBuilder.access$getValuesArray$p(this.getMap$kotlin_stdlib());
            Intrinsics.checkNotNull(access$getValuesArray$p);
            final Object result = access$getValuesArray$p[this.getLastIndex$kotlin_stdlib()];
            this.initNext$kotlin_stdlib();
            return (V)result;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00050\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000bH\u0096\u0002J\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013¨\u0006\u0014" }, d2 = { "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "nextHashCode", "", "nextHashCode$kotlin_stdlib", "nextAppendString", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "kotlin-stdlib" })
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator
    {
        public EntriesItr(@NotNull final MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            super(map);
        }
        
        @NotNull
        @Override
        public EntryRef<K, V> next() {
            this.checkForComodification$kotlin_stdlib();
            if (this.getIndex$kotlin_stdlib() >= MapBuilder.access$getLength$p(this.getMap$kotlin_stdlib())) {
                throw new NoSuchElementException();
            }
            final int index$kotlin_stdlib = this.getIndex$kotlin_stdlib();
            this.setIndex$kotlin_stdlib(index$kotlin_stdlib + 1);
            this.setLastIndex$kotlin_stdlib(index$kotlin_stdlib);
            final EntryRef result = new EntryRef((MapBuilder<K, V>)this.getMap$kotlin_stdlib(), this.getLastIndex$kotlin_stdlib());
            this.initNext$kotlin_stdlib();
            return result;
        }
        
        public final int nextHashCode$kotlin_stdlib() {
            if (this.getIndex$kotlin_stdlib() >= MapBuilder.access$getLength$p(this.getMap$kotlin_stdlib())) {
                throw new NoSuchElementException();
            }
            final int index$kotlin_stdlib = this.getIndex$kotlin_stdlib();
            this.setIndex$kotlin_stdlib(index$kotlin_stdlib + 1);
            this.setLastIndex$kotlin_stdlib(index$kotlin_stdlib);
            final Object o = MapBuilder.access$getKeysArray$p(this.getMap$kotlin_stdlib())[this.getLastIndex$kotlin_stdlib()];
            final int n = (o != null) ? o.hashCode() : 0;
            final Object[] access$getValuesArray$p = MapBuilder.access$getValuesArray$p(this.getMap$kotlin_stdlib());
            Intrinsics.checkNotNull(access$getValuesArray$p);
            final Object o2 = access$getValuesArray$p[this.getLastIndex$kotlin_stdlib()];
            final int result = n ^ ((o2 != null) ? o2.hashCode() : 0);
            this.initNext$kotlin_stdlib();
            return result;
        }
        
        public final void nextAppendString(@NotNull final StringBuilder sb) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            if (this.getIndex$kotlin_stdlib() >= MapBuilder.access$getLength$p(this.getMap$kotlin_stdlib())) {
                throw new NoSuchElementException();
            }
            final int index$kotlin_stdlib = this.getIndex$kotlin_stdlib();
            this.setIndex$kotlin_stdlib(index$kotlin_stdlib + 1);
            this.setLastIndex$kotlin_stdlib(index$kotlin_stdlib);
            final Object key = MapBuilder.access$getKeysArray$p(this.getMap$kotlin_stdlib())[this.getLastIndex$kotlin_stdlib()];
            if (key == this.getMap$kotlin_stdlib()) {
                sb.append("(this Map)");
            }
            else {
                sb.append(key);
            }
            sb.append('=');
            final Object[] access$getValuesArray$p = MapBuilder.access$getValuesArray$p(this.getMap$kotlin_stdlib());
            Intrinsics.checkNotNull(access$getValuesArray$p);
            final Object value = access$getValuesArray$p[this.getLastIndex$kotlin_stdlib()];
            if (value == this.getMap$kotlin_stdlib()) {
                sb.append("(this Map)");
            }
            else {
                sb.append(value);
            }
            this.initNext$kotlin_stdlib();
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B#\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0010\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00028\u0003H\u0016¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c" }, d2 = { "Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", "V", "", "map", "Lkotlin/collections/builders/MapBuilder;", "index", "", "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "expectedModCount", "key", "getKey", "()Ljava/lang/Object;", "value", "getValue", "setValue", "newValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "equals", "", "other", "", "hashCode", "toString", "", "checkForComodification", "", "kotlin-stdlib" })
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry
    {
        @NotNull
        private final MapBuilder<K, V> map;
        private final int index;
        private final int expectedModCount;
        
        public EntryRef(@NotNull final MapBuilder<K, V> map, final int index) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.index = index;
            this.expectedModCount = MapBuilder.access$getModCount$p((MapBuilder<Object, Object>)this.map);
        }
        
        @Override
        public K getKey() {
            this.checkForComodification();
            return (K)MapBuilder.access$getKeysArray$p((MapBuilder<Object, Object>)this.map)[this.index];
        }
        
        @Override
        public V getValue() {
            this.checkForComodification();
            final Object[] access$getValuesArray$p = MapBuilder.access$getValuesArray$p((MapBuilder<Object, Object>)this.map);
            Intrinsics.checkNotNull(access$getValuesArray$p);
            return (V)access$getValuesArray$p[this.index];
        }
        
        @Override
        public V setValue(final V newValue) {
            this.checkForComodification();
            this.map.checkIsMutable$kotlin_stdlib();
            final Object[] valuesArray = ((MapBuilder<Object, Object>)this.map).allocateValuesArray();
            final Object oldValue = valuesArray[this.index];
            valuesArray[this.index] = newValue;
            return (V)oldValue;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof Map.Entry && Intrinsics.areEqual(((Map.Entry)other).getKey(), this.getKey()) && Intrinsics.areEqual(((Map.Entry)other).getValue(), this.getValue());
        }
        
        @Override
        public int hashCode() {
            final K key = this.getKey();
            final int n = (key != null) ? key.hashCode() : 0;
            final V value = this.getValue();
            return n ^ ((value != null) ? value.hashCode() : 0);
        }
        
        @NotNull
        @Override
        public String toString() {
            return new StringBuilder().append(this.getKey()).append('=').append(this.getValue()).toString();
        }
        
        private final void checkForComodification() {
            if (MapBuilder.access$getModCount$p((MapBuilder<Object, Object>)this.map) != this.expectedModCount) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }
    }
}
