// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000J\u0006\u0010\u0013\u001a\u00020\u0000J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0000J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Segment;", "", "()V", "data", "", "pos", "", "limit", "shared", "", "owner", "([BIIZZ)V", "next", "prev", "compact", "", "pop", "push", "segment", "sharedCopy", "split", "byteCount", "unsharedCopy", "writeTo", "sink", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n" })
public final class Segment
{
    @NotNull
    public static final Companion Companion;
    @JvmField
    @NotNull
    public final byte[] data;
    @JvmField
    public int pos;
    @JvmField
    public int limit;
    @JvmField
    public boolean shared;
    @JvmField
    public boolean owner;
    @JvmField
    @Nullable
    public Segment next;
    @JvmField
    @Nullable
    public Segment prev;
    public static final int SIZE = 8192;
    public static final int SHARE_MINIMUM = 1024;
    
    public Segment() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }
    
    public Segment(@NotNull final byte[] data, final int pos, final int limit, final boolean shared, final boolean owner) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.pos = pos;
        this.limit = limit;
        this.shared = shared;
        this.owner = owner;
    }
    
    @NotNull
    public final Segment sharedCopy() {
        this.shared = true;
        return new Segment(this.data, this.pos, this.limit, true, false);
    }
    
    @NotNull
    public final Segment unsharedCopy() {
        final byte[] data = this.data;
        final byte[] copy = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
        return new Segment(copy, this.pos, this.limit, false, true);
    }
    
    @Nullable
    public final Segment pop() {
        final Segment result = (this.next != this) ? this.next : null;
        final Segment prev = this.prev;
        Intrinsics.checkNotNull(prev);
        prev.next = this.next;
        final Segment next = this.next;
        Intrinsics.checkNotNull(next);
        next.prev = this.prev;
        this.next = null;
        this.prev = null;
        return result;
    }
    
    @NotNull
    public final Segment push(@NotNull final Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        final Segment next = this.next;
        Intrinsics.checkNotNull(next);
        next.prev = segment;
        return this.next = segment;
    }
    
    @NotNull
    public final Segment split(final int byteCount) {
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            final int n = 0;
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        Segment prefix = null;
        if (byteCount >= 1024) {
            prefix = this.sharedCopy();
        }
        else {
            prefix = SegmentPool.take();
            ArraysKt___ArraysJvmKt.copyInto$default(this.data, prefix.data, 0, this.pos, this.pos + byteCount, 2, null);
        }
        prefix.limit = prefix.pos + byteCount;
        this.pos += byteCount;
        final Segment prev = this.prev;
        Intrinsics.checkNotNull(prev);
        prev.push(prefix);
        return prefix;
    }
    
    public final void compact() {
        if (this.prev == this) {
            final int n = 0;
            throw new IllegalStateException("cannot compact".toString());
        }
        final Segment prev = this.prev;
        Intrinsics.checkNotNull(prev);
        if (!prev.owner) {
            return;
        }
        final int byteCount = this.limit - this.pos;
        final int n2 = 8192;
        final Segment prev2 = this.prev;
        Intrinsics.checkNotNull(prev2);
        final int n3 = n2 - prev2.limit;
        final Segment prev3 = this.prev;
        Intrinsics.checkNotNull(prev3);
        int pos;
        if (prev3.shared) {
            pos = 0;
        }
        else {
            final Segment prev4 = this.prev;
            Intrinsics.checkNotNull(prev4);
            pos = prev4.pos;
        }
        final int availableByteCount = n3 + pos;
        if (byteCount > availableByteCount) {
            return;
        }
        final Segment prev5 = this.prev;
        Intrinsics.checkNotNull(prev5);
        this.writeTo(prev5, byteCount);
        this.pop();
        SegmentPool.recycle(this);
    }
    
    public final void writeTo(@NotNull final Segment sink, final int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.owner) {
            final int n = 0;
            throw new IllegalStateException("only owner can write".toString());
        }
        if (sink.limit + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            if (sink.limit + byteCount - sink.pos > 8192) {
                throw new IllegalArgumentException();
            }
            ArraysKt___ArraysJvmKt.copyInto$default(sink.data, sink.data, 0, sink.pos, sink.limit, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        ArraysKt___ArraysJvmKt.copyInto(this.data, sink.data, sink.limit, this.pos, this.pos + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Segment$Companion;", "", "()V", "SHARE_MINIMUM", "", "SIZE", "ru.elementcraft.commons.__libraries__.okio" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
