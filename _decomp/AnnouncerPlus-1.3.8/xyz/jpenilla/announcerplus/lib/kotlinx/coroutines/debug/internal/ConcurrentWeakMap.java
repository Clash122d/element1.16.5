// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractMutableSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableMap;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import java.util.NoSuchElementException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.atomic.AtomicReferenceArray;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractMutableMap;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*:\u0003&'(B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u00002\b\u0010\u0013\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u000eR(\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a0\u00198V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010#\u001a\u00020 8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006)" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "K", "V", "", "weakRefQueue", "<init>", "(Z)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/HashedWeakRef;", "w", "", "cleanWeakRef", "(Lkotlinx/coroutines/debug/internal/HashedWeakRef;)V", "clear", "()V", "decrementSize", "key", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putSynchronized", "remove", "runWeakRefQueueCleaningLoopUntilInterrupted", "", "", "getEntries", "()Ljava/util/Set;", "entries", "getKeys", "keys", "", "getSize", "()I", "size", "Ljava/lang/ref/ReferenceQueue;", "Ljava/lang/ref/ReferenceQueue;", "Core", "Entry", "KeyValueSet", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/AbstractMutableMap;" })
public final class ConcurrentWeakMap<K, V> extends AbstractMutableMap<K, V>
{
    private volatile int _size;
    private static final AtomicIntegerFieldUpdater _size$FU;
    volatile Object core;
    private final ReferenceQueue<K> weakRefQueue;
    
    public int getSize() {
        return this._size;
    }
    
    private final void decrementSize() {
        ConcurrentWeakMap._size$FU.decrementAndGet(this);
    }
    
    @Nullable
    @Override
    public V get(@NotNull final Object key) {
        if (key != null) {
            return ((Core)this.core).getImpl(key);
        }
        return null;
    }
    
    @Nullable
    @Override
    public V put(@NotNull final K key, @NotNull final V value) {
        Object oldValue = Core.putImpl$default((Core)this.core, key, value, null, 4, null);
        if (oldValue == ConcurrentWeakMapKt.access$getREHASH$p()) {
            oldValue = this.putSynchronized(key, value);
        }
        if (oldValue == null) {
            ConcurrentWeakMap._size$FU.incrementAndGet(this);
        }
        return (V)oldValue;
    }
    
    @Nullable
    @Override
    public V remove(@NotNull final Object key) {
        if (key != null) {
            Object oldValue = Core.putImpl$default((Core)this.core, key, null, null, 4, null);
            if (oldValue == ConcurrentWeakMapKt.access$getREHASH$p()) {
                oldValue = this.putSynchronized(key, null);
            }
            if (oldValue != null) {
                ConcurrentWeakMap._size$FU.decrementAndGet(this);
            }
            return (V)oldValue;
        }
        return null;
    }
    
    private final synchronized V putSynchronized(final K key, final V value) {
        Core curCore = (Core)this.core;
        Object oldValue;
        while (true) {
            oldValue = Core.putImpl$default(curCore, key, value, null, 4, null);
            if (oldValue != ConcurrentWeakMapKt.access$getREHASH$p()) {
                break;
            }
            curCore = curCore.rehash();
            this.core = curCore;
        }
        return (V)oldValue;
    }
    
    @NotNull
    public Set<K> getKeys() {
        return new KeyValueSet<K>((Function2<? super K, ? super V, ? extends K>)ConcurrentWeakMap$keys.ConcurrentWeakMap$keys$1.INSTANCE);
    }
    
    @NotNull
    @Override
    public Set<Map.Entry<K, V>> getEntries() {
        return new KeyValueSet<Map.Entry<K, V>>((Function2<? super K, ? super V, ? extends Map.Entry<K, V>>)ConcurrentWeakMap$entries.ConcurrentWeakMap$entries$1.INSTANCE);
    }
    
    @Override
    public void clear() {
        for (final Object k : this.keySet()) {
            this.remove(k);
        }
    }
    
    public final void runWeakRefQueueCleaningLoopUntilInterrupted() {
        if (this.weakRefQueue == null) {
            final int n = 0;
            throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
        }
        try {
            while (true) {
                final Reference<? extends K> remove = this.weakRefQueue.remove();
                if (remove == null) {
                    break;
                }
                this.cleanWeakRef((HashedWeakRef<?>)remove);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    private final void cleanWeakRef(final HashedWeakRef<?> w) {
        ((Core)this.core).cleanWeakRef(w);
    }
    
    public ConcurrentWeakMap(final boolean weakRefQueue) {
        this._size = 0;
        this.core = new Core(16);
        this.weakRefQueue = (weakRefQueue ? new ReferenceQueue<K>() : null);
    }
    
    public ConcurrentWeakMap() {
        this(false, 1, null);
    }
    
    public static final /* synthetic */ ReferenceQueue access$getWeakRefQueue$p(final ConcurrentWeakMap $this) {
        return $this.weakRefQueue;
    }
    
    static {
        _size$FU = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0018:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\u0013\"\u0004\b\u0002\u0010\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\n\u001a\u00028\u00002\b\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00120\u0000R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010 R\u0016\u0010!\u001a\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\"\u001a\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "", "allocated", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;I)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/HashedWeakRef;", "weakRef", "", "cleanWeakRef", "(Lkotlinx/coroutines/debug/internal/HashedWeakRef;)V", "key", "getImpl", "(Ljava/lang/Object;)Ljava/lang/Object;", "hash", "index", "(I)I", "E", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "factory", "", "keyValueIterator", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "value", "weakKey0", "", "putImpl", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/debug/internal/HashedWeakRef;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "rehash", "()Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "removeCleanedAt", "(I)V", "I", "shift", "threshold", "KeyValueIterator", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class Core
    {
        private final int shift;
        private final int threshold;
        private volatile int load;
        private static final AtomicIntegerFieldUpdater load$FU;
        AtomicReferenceArray keys;
        AtomicReferenceArray values;
        private final int allocated;
        
        private final int index(final int hash) {
            return hash * -1640531527 >>> this.shift;
        }
        
        @Nullable
        public final V getImpl(@NotNull final K key) {
            int index = this.index(key.hashCode());
            while (true) {
                final HashedWeakRef hashedWeakRef = this.keys.get(index);
                if (hashedWeakRef == null) {
                    return null;
                }
                final HashedWeakRef w = hashedWeakRef;
                final Object k = w.get();
                if (Intrinsics.areEqual(key, k)) {
                    final Object value = this.values.get(index);
                    return (V)((value instanceof Marked) ? ((Marked)value).ref : value);
                }
                if (k == null) {
                    this.removeCleanedAt(index);
                }
                if (index == 0) {
                    index = this.allocated;
                }
                --index;
            }
        }
        
        private final void removeCleanedAt(final int index) {
            while (true) {
                final Object value = this.values.get(index);
                if (value == null) {
                    return;
                }
                final Object oldValue = value;
                if (oldValue instanceof Marked) {
                    return;
                }
                if (this.values.compareAndSet(index, oldValue, null)) {
                    ConcurrentWeakMap.this.decrementSize();
                }
            }
        }
        
        @Nullable
        public final Object putImpl(@NotNull final K key, @Nullable final V value, @Nullable final HashedWeakRef<K> weakKey0) {
            int index = this.index(key.hashCode());
            boolean loadIncremented = false;
            HashedWeakRef weakKey = weakKey0;
            while (true) {
                final HashedWeakRef w = this.keys.get(index);
                if (w == null) {
                    if (value == null) {
                        return null;
                    }
                    if (!loadIncremented) {
                        final Core $this$update$iv = this;
                        final int $i$f$update = 0;
                        while (true) {
                            final int n;
                            final int cur$iv = n = $this$update$iv.load;
                            final int n2 = 0;
                            if (n >= this.threshold) {
                                return ConcurrentWeakMapKt.access$getREHASH$p();
                            }
                            final int upd$iv = n + 1;
                            if (Core.load$FU.compareAndSet($this$update$iv, cur$iv, upd$iv)) {
                                loadIncremented = true;
                                break;
                            }
                        }
                    }
                    if (weakKey == null) {
                        weakKey = new HashedWeakRef((T)key, ConcurrentWeakMap.access$getWeakRefQueue$p(ConcurrentWeakMap.this));
                    }
                    if (this.keys.compareAndSet(index, null, weakKey)) {
                        break;
                    }
                    continue;
                }
                else {
                    final Object k = w.get();
                    if (Intrinsics.areEqual(key, k)) {
                        if (loadIncremented) {
                            Core.load$FU.decrementAndGet(this);
                        }
                        break;
                    }
                    if (k == null) {
                        this.removeCleanedAt(index);
                    }
                    if (index == 0) {
                        index = this.allocated;
                    }
                    --index;
                }
            }
            Object oldValue = null;
            while (true) {
                oldValue = this.values.get(index);
                if (oldValue instanceof Marked) {
                    return ConcurrentWeakMapKt.access$getREHASH$p();
                }
                if (this.values.compareAndSet(index, oldValue, value)) {
                    return oldValue;
                }
            }
        }
        
        public static /* synthetic */ Object putImpl$default(final Core core, final Object key, final Object value, HashedWeakRef weakKey0, final int n, final Object o) {
            if ((n & 0x4) != 0x0) {
                weakKey0 = null;
            }
            return core.putImpl(key, value, (HashedWeakRef<Object>)weakKey0);
        }
        
        @NotNull
        public final Core rehash() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_0         /* this */
            //     2: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.this$0:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;
            //     5: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap.size:()I
            //     8: iconst_4       
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //    12: istore_2       
            //    13: iconst_0       
            //    14: istore_3       
            //    15: iload_2        
            //    16: invokestatic    java/lang/Integer.highestOneBit:(I)I
            //    19: iconst_4       
            //    20: imul           
            //    21: istore_1        /* newCapacity */
            //    22: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;
            //    25: dup            
            //    26: aload_0         /* this */
            //    27: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.this$0:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;
            //    30: iload_1         /* newCapacity */
            //    31: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;I)V
            //    34: astore_2        /* newCore */
            //    35: iconst_0       
            //    36: istore_3       
            //    37: aload_0         /* this */
            //    38: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.allocated:I
            //    41: istore          4
            //    43: iload_3        
            //    44: iload           4
            //    46: if_icmpge       240
            //    49: aload_0         /* this */
            //    50: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.keys:Ljava/util/concurrent/atomic/AtomicReferenceArray;
            //    53: iload_3         /* index */
            //    54: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
            //    57: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/HashedWeakRef;
            //    60: astore          w
            //    62: aload           w
            //    64: dup            
            //    65: ifnull          74
            //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/HashedWeakRef.get:()Ljava/lang/Object;
            //    71: goto            76
            //    74: pop            
            //    75: aconst_null    
            //    76: astore          k
            //    78: aload           w
            //    80: ifnull          93
            //    83: aload           k
            //    85: ifnonnull       93
            //    88: aload_0         /* this */
            //    89: iload_3         /* index */
            //    90: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.removeCleanedAt:(I)V
            //    93: aconst_null    
            //    94: astore          value
            //    96: nop            
            //    97: aload_0         /* this */
            //    98: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.values:Ljava/util/concurrent/atomic/AtomicReferenceArray;
            //   101: iload_3         /* index */
            //   102: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
            //   105: astore          value
            //   107: aload           value
            //   109: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/Marked;
            //   112: ifeq            128
            //   115: aload           value
            //   117: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/Marked;
            //   120: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/Marked.ref:Ljava/lang/Object;
            //   123: astore          value
            //   125: goto            152
            //   128: aload_0         /* this */
            //   129: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.values:Ljava/util/concurrent/atomic/AtomicReferenceArray;
            //   132: iload_3         /* index */
            //   133: aload           value
            //   135: aload           value
            //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMapKt.access$mark:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/Marked;
            //   140: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.compareAndSet:(ILjava/lang/Object;Ljava/lang/Object;)Z
            //   143: ifeq            149
            //   146: goto            152
            //   149: goto            96
            //   152: aload           k
            //   154: ifnull          234
            //   157: aload           value
            //   159: ifnull          234
            //   162: aload_2         /* newCore */
            //   163: aload           k
            //   165: aload           value
            //   167: aload           w
            //   169: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core.putImpl:(Ljava/lang/Object;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/HashedWeakRef;)Ljava/lang/Object;
            //   172: astore          oldValue
            //   174: aload           oldValue
            //   176: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMapKt.access$getREHASH$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
            //   179: if_acmpne       185
            //   182: goto            0
            //   185: aload           oldValue
            //   187: ifnonnull       194
            //   190: iconst_1       
            //   191: goto            195
            //   194: iconst_0       
            //   195: istore          9
            //   197: iconst_0       
            //   198: istore          10
            //   200: iconst_0       
            //   201: istore          11
            //   203: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
            //   206: ifeq            234
            //   209: iload           9
            //   211: ifne            234
            //   214: iconst_0       
            //   215: istore          12
            //   217: ldc             "Assertion failed"
            //   219: astore          12
            //   221: new             Ljava/lang/AssertionError;
            //   224: dup            
            //   225: aload           12
            //   227: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
            //   230: checkcast       Ljava/lang/Throwable;
            //   233: athrow         
            //   234: iinc            index, 1
            //   237: goto            43
            //   240: aload_2         /* newCore */
            //   241: areturn        
            //    Signature:
            //  ()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core; [from metadata: ()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap<TK;TV;>.Core;]
            //  
            //    StackMapTable: 00 0E 00 FF 00 2A 00 05 07 00 02 01 07 00 02 01 01 00 00 FF 00 1E 00 06 07 00 02 01 07 00 02 01 01 07 00 55 00 01 07 00 55 41 07 00 04 FC 00 10 07 00 04 FC 00 02 07 00 04 1F 14 02 FC 00 20 07 00 04 08 40 01 FA 00 26 F8 00 05
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public final void cleanWeakRef(@NotNull final HashedWeakRef<?> weakRef) {
            int index = this.index(weakRef.hash);
            while (true) {
                final HashedWeakRef hashedWeakRef = this.keys.get(index);
                if (hashedWeakRef == null) {
                    return;
                }
                final HashedWeakRef w = hashedWeakRef;
                if (w == weakRef) {
                    this.removeCleanedAt(index);
                    return;
                }
                if (index == 0) {
                    index = this.allocated;
                }
                --index;
            }
        }
        
        @NotNull
        public final <E> Iterator<E> keyValueIterator(@NotNull final Function2<? super K, ? super V, ? extends E> factory) {
            return new KeyValueIterator<E>(factory);
        }
        
        public Core(final int allocated) {
            this.allocated = allocated;
            this.shift = Integer.numberOfLeadingZeros(this.allocated) + 1;
            this.threshold = 2 * this.allocated / 3;
            this.load = 0;
            this.keys = new AtomicReferenceArray(this.allocated);
            this.values = new AtomicReferenceArray(this.allocated);
        }
        
        public static final /* synthetic */ int access$getAllocated$p(final Core $this) {
            return $this.allocated;
        }
        
        static {
            load$FU = AtomicIntegerFieldUpdater.newUpdater(Core.class, "load");
        }
        
        @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0002J\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u000e\u0010\u000f\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00028\u0001X\u0082.¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator;", "E", "", "factory", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;Lkotlin/jvm/functions/Function2;)V", "index", "", "key", "Ljava/lang/Object;", "value", "findNext", "", "hasNext", "", "next", "()Ljava/lang/Object;", "remove", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
        private final class KeyValueIterator<E> implements Iterator<E>, KMutableIterator
        {
            private int index;
            private K key;
            private V value;
            private final Function2<K, V, E> factory;
            
            private final void findNext() {
                while (true) {
                    ++this.index;
                    if (this.index >= Core.access$getAllocated$p(Core.this)) {
                        return;
                    }
                    final HashedWeakRef hashedWeakRef = Core.this.keys.get(this.index);
                    if (hashedWeakRef == null) {
                        continue;
                    }
                    final Object value2 = hashedWeakRef.get();
                    if (value2 == null) {
                        continue;
                    }
                    this.key = (K)value2;
                    Object value = Core.this.values.get(this.index);
                    if (value instanceof Marked) {
                        value = ((Marked)value).ref;
                    }
                    if (value != null) {
                        this.value = (V)value;
                    }
                }
            }
            
            @Override
            public boolean hasNext() {
                return this.index < Core.access$getAllocated$p(Core.this);
            }
            
            @Override
            public E next() {
                if (this.index >= Core.access$getAllocated$p(Core.this)) {
                    throw new NoSuchElementException();
                }
                final Function2<K, V, E> factory = this.factory;
                final K key = this.key;
                if (key == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("key");
                }
                final V value = this.value;
                if (value == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("value");
                }
                final Object it;
                final E e = (E)(it = factory.invoke(key, value));
                final int n = 0;
                this.findNext();
                return e;
            }
            
            @NotNull
            public Void remove() {
                ConcurrentWeakMapKt.access$noImpl();
                throw new KotlinNothingValueException();
            }
            
            public KeyValueIterator(final Function2<? super K, ? super V, ? extends E> factory) {
                this.factory = (Function2<K, V, E>)factory;
                this.index = -1;
                this.findNext();
            }
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\u000b\u001a\u00028\u00032\u0006\u0010\f\u001a\u00028\u0003H\u0016¢\u0006\u0002\u0010\rR\u0016\u0010\u0004\u001a\u00028\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00028\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$Entry;", "K", "V", "", "key", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getValue", "setValue", "newValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class Entry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry
    {
        private final K key;
        private final V value;
        
        @Override
        public V setValue(final V newValue) {
            ConcurrentWeakMapKt.access$noImpl();
            throw new KotlinNothingValueException();
        }
        
        @Override
        public K getKey() {
            return this.key;
        }
        
        @Override
        public V getValue() {
            return this.value;
        }
        
        public Entry(final K key, final V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010)\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\rJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\u000fH\u0096\u0002R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap$KeyValueSet;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/AbstractMutableSet;", "factory", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;Lkotlin/jvm/functions/Function2;)V", "size", "", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "iterator", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class KeyValueSet<E> extends AbstractMutableSet<E>
    {
        private final Function2<K, V, E> factory;
        
        @Override
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }
        
        @Override
        public boolean add(final E element) {
            ConcurrentWeakMapKt.access$noImpl();
            throw new KotlinNothingValueException();
        }
        
        @NotNull
        @Override
        public Iterator<E> iterator() {
            return ((Core)ConcurrentWeakMap.this.core).keyValueIterator((Function2<? super K, ? super V, ? extends E>)this.factory);
        }
        
        public KeyValueSet(final Function2<? super K, ? super V, ? extends E> factory) {
            this.factory = (Function2<K, V, E>)factory;
        }
    }
}
