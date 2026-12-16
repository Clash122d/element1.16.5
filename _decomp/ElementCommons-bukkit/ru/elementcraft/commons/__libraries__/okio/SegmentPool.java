// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmStatic;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0007J\b\u0010\u0014\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001e\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0015" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/SegmentPool;", "", "()V", "HASH_BUCKET_COUNT", "", "LOCK", "Lru/elementcraft/commons/__libraries__/okio/Segment;", "MAX_SIZE", "getMAX_SIZE", "()I", "byteCount", "getByteCount", "hashBuckets", "", "Ljava/util/concurrent/atomic/AtomicReference;", "[Ljava/util/concurrent/atomic/AtomicReference;", "firstRef", "recycle", "", "segment", "take", "ru.elementcraft.commons.__libraries__.okio" })
public final class SegmentPool
{
    @NotNull
    public static final SegmentPool INSTANCE;
    private static final int MAX_SIZE;
    @NotNull
    private static final Segment LOCK;
    private static final int HASH_BUCKET_COUNT;
    @NotNull
    private static final AtomicReference<Segment>[] hashBuckets;
    
    private SegmentPool() {
    }
    
    public final int getMAX_SIZE() {
        return SegmentPool.MAX_SIZE;
    }
    
    public final int getByteCount() {
        final Segment segment = this.firstRef().get();
        if (segment == null) {
            return 0;
        }
        final Segment first = segment;
        return first.limit;
    }
    
    @JvmStatic
    @NotNull
    public static final Segment take() {
        final AtomicReference firstRef = SegmentPool.INSTANCE.firstRef();
        final Segment first = firstRef.getAndSet(SegmentPool.LOCK);
        if (first == SegmentPool.LOCK) {
            return new Segment();
        }
        if (first == null) {
            firstRef.set(null);
            return new Segment();
        }
        firstRef.set(first.next);
        first.next = null;
        first.limit = 0;
        return first;
    }
    
    @JvmStatic
    public static final void recycle(@NotNull final Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.next != null || segment.prev != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.shared) {
            return;
        }
        final AtomicReference firstRef = SegmentPool.INSTANCE.firstRef();
        final Segment first = firstRef.getAndSet(SegmentPool.LOCK);
        if (first == SegmentPool.LOCK) {
            return;
        }
        final Segment segment2 = first;
        final int n;
        final int firstLimit = n = ((segment2 != null) ? segment2.limit : 0);
        final SegmentPool instance = SegmentPool.INSTANCE;
        if (n >= SegmentPool.MAX_SIZE) {
            firstRef.set(first);
            return;
        }
        segment.next = first;
        segment.pos = 0;
        segment.limit = firstLimit + 8192;
        firstRef.set(segment);
    }
    
    private final AtomicReference<Segment> firstRef() {
        final int hashBucket = (int)(Thread.currentThread().getId() & SegmentPool.HASH_BUCKET_COUNT - 1L);
        return SegmentPool.hashBuckets[hashBucket];
    }
    
    static {
        INSTANCE = new SegmentPool();
        MAX_SIZE = 65536;
        LOCK = new Segment(new byte[0], 0, 0, false, false);
        HASH_BUCKET_COUNT = Integer.highestOneBit(Runtime.getRuntime().availableProcessors() * 2 - 1);
        int i = 0;
        final int hash_BUCKET_COUNT = SegmentPool.HASH_BUCKET_COUNT;
        final AtomicReference[] hashBuckets2 = new AtomicReference[hash_BUCKET_COUNT];
        while (i < hash_BUCKET_COUNT) {
            hashBuckets2[i] = new AtomicReference();
            ++i;
        }
        hashBuckets = hashBuckets2;
    }
}
