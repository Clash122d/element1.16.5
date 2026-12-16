// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio.Timeout;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.RealBufferedSink;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080\b\u001a\r\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0080\b\u001a\r\u0010\u0005\u001a\u00020\u0004*\u00020\u0002H\u0080\b\u001a\r\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0080\b\u001a\r\u0010\u0007\u001a\u00020\b*\u00020\u0002H\u0080\b\u001a\r\u0010\t\u001a\u00020\n*\u00020\u0002H\u0080\b\u001a\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0080\b\u001a%\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0080\b\u001a\u001d\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0080\b\u001a%\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0080\b\u001a\u001d\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010\u0016\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\f\u001a\u00020\u0015H\u0080\b\u001a\u0015\u0010\u0017\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010\u0019\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001c\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010\u001e\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010 \u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0012H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\"\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010#\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\"\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010$\u001a\u00020\u0004*\u00020\u00022\u0006\u0010%\u001a\u00020\nH\u0080\b\u001a%\u0010$\u001a\u00020\u0004*\u00020\u00022\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0080\b\u001a\u0015\u0010(\u001a\u00020\u0004*\u00020\u00022\u0006\u0010)\u001a\u00020\u000fH\u0080\b¨\u0006*" }, d2 = { "commonClose", "", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSink;", "commonEmit", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "commonEmitCompleteSegments", "commonFlush", "commonTimeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "commonToString", "", "commonWrite", "source", "", "offset", "", "byteCount", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "", "byteString", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "commonWriteAll", "commonWriteByte", "b", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteIntLe", "commonWriteLong", "commonWriteLongLe", "commonWriteShort", "s", "commonWriteShortLe", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-RealBufferedSink")
@SourceDebugExtension({ "SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,219:1\n1#2:220\n51#3:221\n51#3:222\n51#3:223\n51#3:224\n51#3:225\n51#3:226\n51#3:227\n51#3:228\n51#3:229\n51#3:230\n51#3:231\n51#3:232\n51#3:233\n51#3:234\n51#3:235\n51#3:236\n51#3:237\n51#3:238\n51#3:239\n51#3:240\n51#3:241\n51#3:242\n51#3:243\n51#3:244\n51#3:245\n51#3:246\n51#3:247\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n*L\n35#1:221\n41#1:222\n51#1:223\n57#1:224\n67#1:225\n73#1:226\n79#1:227\n89#1:228\n96#1:229\n107#1:230\n117#1:231\n123#1:232\n129#1:233\n135#1:234\n141#1:235\n147#1:236\n153#1:237\n159#1:238\n165#1:239\n171#1:240\n172#1:241\n178#1:242\n179#1:243\n185#1:244\n186#1:245\n198#1:246\n199#1:247\n*E\n" })
public final class -RealBufferedSink
{
    public static final void commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final Buffer source, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        if ($this$commonWrite.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWrite;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.write(source, byteCount);
        $this$commonWrite.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final ByteString byteString) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        final int $i$f$commonWrite = 0;
        if ($this$commonWrite.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWrite;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.write(byteString);
        return $this$commonWrite.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final ByteString byteString, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        final int $i$f$commonWrite = 0;
        if ($this$commonWrite.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWrite;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.write(byteString, offset, byteCount);
        return $this$commonWrite.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteUtf8(@NotNull final RealBufferedSink $this$commonWriteUtf8, @NotNull final String string) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        final int $i$f$commonWriteUtf8 = 0;
        if ($this$commonWriteUtf8.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteUtf8;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeUtf8(string);
        return $this$commonWriteUtf8.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteUtf8(@NotNull final RealBufferedSink $this$commonWriteUtf8, @NotNull final String string, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        final int $i$f$commonWriteUtf8 = 0;
        if ($this$commonWriteUtf8.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteUtf8;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeUtf8(string, beginIndex, endIndex);
        return $this$commonWriteUtf8.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteUtf8CodePoint(@NotNull final RealBufferedSink $this$commonWriteUtf8CodePoint, final int codePoint) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8CodePoint, "<this>");
        final int $i$f$commonWriteUtf8CodePoint = 0;
        if ($this$commonWriteUtf8CodePoint.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteUtf8CodePoint;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeUtf8CodePoint(codePoint);
        return $this$commonWriteUtf8CodePoint.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final byte[] source) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        if ($this$commonWrite.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWrite;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.write(source);
        return $this$commonWrite.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final byte[] source, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        if ($this$commonWrite.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWrite;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.write(source, offset, byteCount);
        return $this$commonWrite.emitCompleteSegments();
    }
    
    public static final long commonWriteAll(@NotNull final RealBufferedSink $this$commonWriteAll, @NotNull final Source source) {
        Intrinsics.checkNotNullParameter($this$commonWriteAll, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWriteAll = 0;
        long totalBytesRead = 0L;
        while (true) {
            final RealBufferedSink this_$iv = $this$commonWriteAll;
            final int $i$f$getBuffer = 0;
            final long readCount = source.read(this_$iv.bufferField, 8192L);
            if (readCount == -1L) {
                break;
            }
            totalBytesRead += readCount;
            $this$commonWriteAll.emitCompleteSegments();
        }
        return totalBytesRead;
    }
    
    @NotNull
    public static final BufferedSink commonWrite(@NotNull final RealBufferedSink $this$commonWrite, @NotNull final Source source, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        long byteCount2 = byteCount;
        while (byteCount2 > 0L) {
            final RealBufferedSink this_$iv = $this$commonWrite;
            final int $i$f$getBuffer = 0;
            final long read = source.read(this_$iv.bufferField, byteCount2);
            if (read == -1L) {
                throw new EOFException();
            }
            byteCount2 -= read;
            $this$commonWrite.emitCompleteSegments();
        }
        return $this$commonWrite;
    }
    
    @NotNull
    public static final BufferedSink commonWriteByte(@NotNull final RealBufferedSink $this$commonWriteByte, final int b) {
        Intrinsics.checkNotNullParameter($this$commonWriteByte, "<this>");
        final int $i$f$commonWriteByte = 0;
        if ($this$commonWriteByte.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteByte;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeByte(b);
        return $this$commonWriteByte.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteShort(@NotNull final RealBufferedSink $this$commonWriteShort, final int s) {
        Intrinsics.checkNotNullParameter($this$commonWriteShort, "<this>");
        final int $i$f$commonWriteShort = 0;
        if ($this$commonWriteShort.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteShort;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeShort(s);
        return $this$commonWriteShort.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteShortLe(@NotNull final RealBufferedSink $this$commonWriteShortLe, final int s) {
        Intrinsics.checkNotNullParameter($this$commonWriteShortLe, "<this>");
        final int $i$f$commonWriteShortLe = 0;
        if ($this$commonWriteShortLe.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteShortLe;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeShortLe(s);
        return $this$commonWriteShortLe.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteInt(@NotNull final RealBufferedSink $this$commonWriteInt, final int i) {
        Intrinsics.checkNotNullParameter($this$commonWriteInt, "<this>");
        final int $i$f$commonWriteInt = 0;
        if ($this$commonWriteInt.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteInt;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeInt(i);
        return $this$commonWriteInt.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteIntLe(@NotNull final RealBufferedSink $this$commonWriteIntLe, final int i) {
        Intrinsics.checkNotNullParameter($this$commonWriteIntLe, "<this>");
        final int $i$f$commonWriteIntLe = 0;
        if ($this$commonWriteIntLe.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteIntLe;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeIntLe(i);
        return $this$commonWriteIntLe.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteLong(@NotNull final RealBufferedSink $this$commonWriteLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteLong, "<this>");
        final int $i$f$commonWriteLong = 0;
        if ($this$commonWriteLong.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteLong;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeLong(v);
        return $this$commonWriteLong.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteLongLe(@NotNull final RealBufferedSink $this$commonWriteLongLe, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteLongLe, "<this>");
        final int $i$f$commonWriteLongLe = 0;
        if ($this$commonWriteLongLe.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteLongLe;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeLongLe(v);
        return $this$commonWriteLongLe.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteDecimalLong(@NotNull final RealBufferedSink $this$commonWriteDecimalLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteDecimalLong, "<this>");
        final int $i$f$commonWriteDecimalLong = 0;
        if ($this$commonWriteDecimalLong.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteDecimalLong;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeDecimalLong(v);
        return $this$commonWriteDecimalLong.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonWriteHexadecimalUnsignedLong(@NotNull final RealBufferedSink $this$commonWriteHexadecimalUnsignedLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteHexadecimalUnsignedLong, "<this>");
        final int $i$f$commonWriteHexadecimalUnsignedLong = 0;
        if ($this$commonWriteHexadecimalUnsignedLong.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSink this_$iv = $this$commonWriteHexadecimalUnsignedLong;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeHexadecimalUnsignedLong(v);
        return $this$commonWriteHexadecimalUnsignedLong.emitCompleteSegments();
    }
    
    @NotNull
    public static final BufferedSink commonEmitCompleteSegments(@NotNull final RealBufferedSink $this$commonEmitCompleteSegments) {
        Intrinsics.checkNotNullParameter($this$commonEmitCompleteSegments, "<this>");
        final int $i$f$commonEmitCompleteSegments = 0;
        if ($this$commonEmitCompleteSegments.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        RealBufferedSink this_$iv = $this$commonEmitCompleteSegments;
        int $i$f$getBuffer = 0;
        final long byteCount = this_$iv.bufferField.completeSegmentByteCount();
        if (byteCount > 0L) {
            final Sink sink = $this$commonEmitCompleteSegments.sink;
            this_$iv = $this$commonEmitCompleteSegments;
            $i$f$getBuffer = 0;
            sink.write(this_$iv.bufferField, byteCount);
        }
        return $this$commonEmitCompleteSegments;
    }
    
    @NotNull
    public static final BufferedSink commonEmit(@NotNull final RealBufferedSink $this$commonEmit) {
        Intrinsics.checkNotNullParameter($this$commonEmit, "<this>");
        final int $i$f$commonEmit = 0;
        if ($this$commonEmit.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        RealBufferedSink this_$iv = $this$commonEmit;
        int $i$f$getBuffer = 0;
        final long byteCount = this_$iv.bufferField.size();
        if (byteCount > 0L) {
            final Sink sink = $this$commonEmit.sink;
            this_$iv = $this$commonEmit;
            $i$f$getBuffer = 0;
            sink.write(this_$iv.bufferField, byteCount);
        }
        return $this$commonEmit;
    }
    
    public static final void commonFlush(@NotNull final RealBufferedSink $this$commonFlush) {
        Intrinsics.checkNotNullParameter($this$commonFlush, "<this>");
        final int $i$f$commonFlush = 0;
        if ($this$commonFlush.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        RealBufferedSink this_$iv = $this$commonFlush;
        int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.size() > 0L) {
            final Sink sink = $this$commonFlush.sink;
            this_$iv = $this$commonFlush;
            $i$f$getBuffer = 0;
            final Buffer bufferField = this_$iv.bufferField;
            this_$iv = $this$commonFlush;
            $i$f$getBuffer = 0;
            sink.write(bufferField, this_$iv.bufferField.size());
        }
        $this$commonFlush.sink.flush();
    }
    
    public static final void commonClose(@NotNull final RealBufferedSink $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        final int $i$f$commonClose = 0;
        if ($this$commonClose.closed) {
            return;
        }
        Throwable thrown = null;
        try {
            RealBufferedSink this_$iv = $this$commonClose;
            int $i$f$getBuffer = 0;
            if (this_$iv.bufferField.size() > 0L) {
                final Sink sink = $this$commonClose.sink;
                this_$iv = $this$commonClose;
                $i$f$getBuffer = 0;
                final Buffer bufferField = this_$iv.bufferField;
                this_$iv = $this$commonClose;
                $i$f$getBuffer = 0;
                sink.write(bufferField, this_$iv.bufferField.size());
            }
        }
        catch (final Throwable e) {
            thrown = e;
        }
        try {
            $this$commonClose.sink.close();
        }
        catch (final Throwable e) {
            if (thrown == null) {
                thrown = e;
            }
        }
        $this$commonClose.closed = true;
        final Throwable t = thrown;
        if (t != null) {
            throw t;
        }
    }
    
    @NotNull
    public static final Timeout commonTimeout(@NotNull final RealBufferedSink $this$commonTimeout) {
        Intrinsics.checkNotNullParameter($this$commonTimeout, "<this>");
        final int $i$f$commonTimeout = 0;
        return $this$commonTimeout.sink.timeout();
    }
    
    @NotNull
    public static final String commonToString(@NotNull final RealBufferedSink $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        final int $i$f$commonToString = 0;
        return "buffer(" + $this$commonToString.sink + ')';
    }
}
