// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio.Timeout;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okio.PeekSource;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okio.-SegmentedByteString;
import ru.elementcraft.commons.__libraries__.okio.Options;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okio.Source;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.RealBufferedSource;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080\b\u001a\r\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0080\b\u001a%\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0080\b\u001a\u001d\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0080\b\u001a\u001d\u0010\r\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0080\b\u001a\r\u0010\u000f\u001a\u00020\u0010*\u00020\u0002H\u0080\b\u001a-\u0010\u0011\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0080\b\u001a%\u0010\u0016\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0080\b\u001a\u001d\u0010\u0016\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\u0015\u0010\u001a\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u001bH\u0080\b\u001a\r\u0010\u001c\u001a\u00020\b*\u00020\u0002H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u0018*\u00020\u0002H\u0080\b\u001a\u0015\u0010\u001d\u001a\u00020\u0018*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\r\u0010\u001e\u001a\u00020\f*\u00020\u0002H\u0080\b\u001a\u0015\u0010\u001e\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\r\u0010\u001f\u001a\u00020\u0006*\u00020\u0002H\u0080\b\u001a\u0015\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0080\b\u001a\u001d\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\r\u0010!\u001a\u00020\u0006*\u00020\u0002H\u0080\b\u001a\r\u0010\"\u001a\u00020\u0014*\u00020\u0002H\u0080\b\u001a\r\u0010#\u001a\u00020\u0014*\u00020\u0002H\u0080\b\u001a\r\u0010$\u001a\u00020\u0006*\u00020\u0002H\u0080\b\u001a\r\u0010%\u001a\u00020\u0006*\u00020\u0002H\u0080\b\u001a\r\u0010&\u001a\u00020'*\u00020\u0002H\u0080\b\u001a\r\u0010(\u001a\u00020'*\u00020\u0002H\u0080\b\u001a\r\u0010)\u001a\u00020**\u00020\u0002H\u0080\b\u001a\u0015\u0010)\u001a\u00020**\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\r\u0010+\u001a\u00020\u0014*\u00020\u0002H\u0080\b\u001a\u000f\u0010,\u001a\u0004\u0018\u00010**\u00020\u0002H\u0080\b\u001a\u0015\u0010-\u001a\u00020**\u00020\u00022\u0006\u0010.\u001a\u00020\u0006H\u0080\b\u001a\u0015\u0010/\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\u0015\u00100\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\u0015\u00101\u001a\u00020\u0014*\u00020\u00022\u0006\u00102\u001a\u000203H\u0080\b\u001a\u0015\u00104\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0080\b\u001a\r\u00105\u001a\u000206*\u00020\u0002H\u0080\b\u001a\r\u00107\u001a\u00020**\u00020\u0002H\u0080\b¨\u00068" }, d2 = { "commonClose", "", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;", "commonExhausted", "", "commonIndexOf", "", "b", "", "fromIndex", "toIndex", "bytes", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "commonIndexOfElement", "targetBytes", "commonPeek", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "commonRangeEquals", "offset", "bytesOffset", "", "byteCount", "commonRead", "sink", "", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "commonReadAll", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadIntLe", "commonReadLong", "commonReadLongLe", "commonReadShort", "", "commonReadShortLe", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonRequest", "commonRequire", "commonSelect", "options", "Lru/elementcraft/commons/__libraries__/okio/Options;", "commonSkip", "commonTimeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "commonToString", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-RealBufferedSource")
@SourceDebugExtension({ "SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,402:1\n1#2:403\n62#3:404\n62#3:405\n62#3:406\n62#3:407\n62#3:408\n62#3:409\n62#3:410\n62#3:411\n62#3:412\n62#3:413\n62#3:414\n62#3:415\n62#3:416\n62#3:417\n62#3:418\n62#3:419\n62#3:420\n62#3:421\n62#3:422\n62#3:423\n62#3:424\n62#3:425\n62#3:426\n62#3:428\n62#3:429\n62#3:430\n62#3:431\n62#3:432\n62#3:433\n62#3:434\n62#3:435\n62#3:436\n62#3:437\n62#3:438\n62#3:439\n62#3:440\n62#3:441\n62#3:442\n62#3:443\n62#3:444\n62#3:445\n62#3:446\n62#3:447\n62#3:449\n62#3:450\n62#3:451\n62#3:452\n62#3:453\n62#3:454\n62#3:455\n62#3:456\n62#3:457\n62#3:458\n62#3:459\n62#3:460\n62#3:461\n62#3:462\n62#3:463\n62#3:464\n62#3:465\n62#3:466\n62#3:467\n62#3:468\n62#3:469\n62#3:470\n62#3:471\n62#3:472\n62#3:473\n62#3:474\n62#3:475\n89#4:427\n89#4:448\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n*L\n41#1:404\n42#1:405\n46#1:406\n47#1:407\n52#1:408\n62#1:409\n63#1:410\n70#1:411\n74#1:412\n75#1:413\n80#1:414\n87#1:415\n94#1:416\n99#1:417\n107#1:418\n108#1:419\n113#1:420\n122#1:421\n123#1:422\n130#1:423\n136#1:424\n137#1:425\n141#1:426\n142#1:428\n150#1:429\n154#1:430\n159#1:431\n160#1:432\n163#1:433\n166#1:434\n167#1:435\n168#1:436\n174#1:437\n175#1:438\n180#1:439\n187#1:440\n188#1:441\n193#1:442\n201#1:443\n203#1:444\n204#1:445\n206#1:446\n209#1:447\n211#1:449\n219#1:450\n226#1:451\n231#1:452\n236#1:453\n241#1:454\n246#1:455\n251#1:456\n256#1:457\n264#1:458\n275#1:459\n283#1:460\n297#1:461\n304#1:462\n307#1:463\n308#1:464\n319#1:465\n324#1:466\n325#1:467\n338#1:468\n341#1:469\n342#1:470\n354#1:471\n357#1:472\n358#1:473\n383#1:474\n396#1:475\n141#1:427\n209#1:448\n*E\n" })
public final class -RealBufferedSource
{
    public static final long commonRead(@NotNull final RealBufferedSource $this$commonRead, @NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonRead = 0;
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if ($this$commonRead.closed) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSource this_$iv = $this$commonRead;
        final int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.size() == 0L) {
            final Source source = $this$commonRead.source;
            final RealBufferedSource this_$iv2 = $this$commonRead;
            final int $i$f$getBuffer2 = 0;
            final long read = source.read(this_$iv2.bufferField, 8192L);
            if (read == -1L) {
                return -1L;
            }
        }
        RealBufferedSource this_$iv2 = $this$commonRead;
        int $i$f$getBuffer2 = 0;
        final long toRead = Math.min(byteCount, this_$iv2.bufferField.size());
        this_$iv2 = $this$commonRead;
        $i$f$getBuffer2 = 0;
        return this_$iv2.bufferField.read(sink, toRead);
    }
    
    public static final boolean commonExhausted(@NotNull final RealBufferedSource $this$commonExhausted) {
        Intrinsics.checkNotNullParameter($this$commonExhausted, "<this>");
        final int $i$f$commonExhausted = 0;
        if ($this$commonExhausted.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        RealBufferedSource this_$iv = $this$commonExhausted;
        int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.exhausted()) {
            final Source source = $this$commonExhausted.source;
            this_$iv = $this$commonExhausted;
            $i$f$getBuffer = 0;
            if (source.read(this_$iv.bufferField, 8192L) == -1L) {
                return true;
            }
        }
        return false;
    }
    
    public static final void commonRequire(@NotNull final RealBufferedSource $this$commonRequire, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRequire, "<this>");
        final int $i$f$commonRequire = 0;
        if (!$this$commonRequire.request(byteCount)) {
            throw new EOFException();
        }
    }
    
    public static final boolean commonRequest(@NotNull final RealBufferedSource $this$commonRequest, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRequest, "<this>");
        final int $i$f$commonRequest = 0;
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if ($this$commonRequest.closed) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        Source source;
        RealBufferedSource this_$iv;
        do {
            this_$iv = $this$commonRequest;
            int $i$f$getBuffer = 0;
            if (this_$iv.bufferField.size() >= byteCount) {
                return true;
            }
            source = $this$commonRequest.source;
            this_$iv = $this$commonRequest;
            $i$f$getBuffer = 0;
        } while (source.read(this_$iv.bufferField, 8192L) != -1L);
        return false;
    }
    
    public static final byte commonReadByte(@NotNull final RealBufferedSource $this$commonReadByte) {
        Intrinsics.checkNotNullParameter($this$commonReadByte, "<this>");
        final int $i$f$commonReadByte = 0;
        $this$commonReadByte.require(1L);
        final RealBufferedSource this_$iv = $this$commonReadByte;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readByte();
    }
    
    @NotNull
    public static final ByteString commonReadByteString(@NotNull final RealBufferedSource $this$commonReadByteString) {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        final int $i$f$commonReadByteString = 0;
        RealBufferedSource this_$iv = $this$commonReadByteString;
        int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeAll($this$commonReadByteString.source);
        this_$iv = $this$commonReadByteString;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.readByteString();
    }
    
    @NotNull
    public static final ByteString commonReadByteString(@NotNull final RealBufferedSource $this$commonReadByteString, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        final int $i$f$commonReadByteString = 0;
        $this$commonReadByteString.require(byteCount);
        final RealBufferedSource this_$iv = $this$commonReadByteString;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readByteString(byteCount);
    }
    
    public static final int commonSelect(@NotNull final RealBufferedSource $this$commonSelect, @NotNull final Options options) {
        Intrinsics.checkNotNullParameter($this$commonSelect, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        final int $i$f$commonSelect = 0;
        if ($this$commonSelect.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        Source source = null;
        RealBufferedSource this_$iv = null;
        do {
            final RealBufferedSource this_$iv2 = $this$commonSelect;
            final int $i$f$getBuffer = 0;
            final int index = -Buffer.selectPrefix(this_$iv2.bufferField, options, true);
            switch (index) {
                case -1: {
                    return -1;
                }
                case -2: {
                    source = $this$commonSelect.source;
                    this_$iv = $this$commonSelect;
                    final int $i$f$getBuffer2 = 0;
                    continue;
                }
                default: {
                    final int selectedSize = options.getByteStrings$okio()[index].size();
                    final RealBufferedSource this_$iv3 = $this$commonSelect;
                    final int $i$f$getBuffer3 = 0;
                    this_$iv3.bufferField.skip(selectedSize);
                    return index;
                }
            }
        } while (source.read(this_$iv.bufferField, 8192L) != -1L);
        return -1;
    }
    
    @NotNull
    public static final byte[] commonReadByteArray(@NotNull final RealBufferedSource $this$commonReadByteArray) {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        final int $i$f$commonReadByteArray = 0;
        RealBufferedSource this_$iv = $this$commonReadByteArray;
        int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeAll($this$commonReadByteArray.source);
        this_$iv = $this$commonReadByteArray;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.readByteArray();
    }
    
    @NotNull
    public static final byte[] commonReadByteArray(@NotNull final RealBufferedSource $this$commonReadByteArray, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        final int $i$f$commonReadByteArray = 0;
        $this$commonReadByteArray.require(byteCount);
        final RealBufferedSource this_$iv = $this$commonReadByteArray;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readByteArray(byteCount);
    }
    
    public static final void commonReadFully(@NotNull final RealBufferedSource $this$commonReadFully, @NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadFully = 0;
        try {
            $this$commonReadFully.require(sink.length);
        }
        catch (final EOFException e) {
            int offset = 0;
            while (true) {
                final RealBufferedSource this_$iv = $this$commonReadFully;
                final int $i$f$getBuffer = 0;
                if (this_$iv.bufferField.size() <= 0L) {
                    throw e;
                }
                RealBufferedSource this_$iv2 = $this$commonReadFully;
                int $i$f$getBuffer2 = 0;
                final Buffer bufferField = this_$iv2.bufferField;
                final int offset2 = offset;
                this_$iv2 = $this$commonReadFully;
                $i$f$getBuffer2 = 0;
                final int read = bufferField.read(sink, offset2, (int)this_$iv2.bufferField.size());
                if (read == -1) {
                    throw new AssertionError();
                }
                offset += read;
            }
        }
        final RealBufferedSource this_$iv3 = $this$commonReadFully;
        final int $i$f$getBuffer3 = 0;
        this_$iv3.bufferField.readFully(sink);
    }
    
    public static final int commonRead(@NotNull final RealBufferedSource $this$commonRead, @NotNull final byte[] sink, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonRead = 0;
        -SegmentedByteString.checkOffsetAndCount(sink.length, offset, byteCount);
        final RealBufferedSource this_$iv = $this$commonRead;
        final int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.size() == 0L) {
            final Source source = $this$commonRead.source;
            final RealBufferedSource this_$iv2 = $this$commonRead;
            final int $i$f$getBuffer2 = 0;
            final long read = source.read(this_$iv2.bufferField, 8192L);
            if (read == -1L) {
                return -1;
            }
        }
        RealBufferedSource this_$iv3 = $this$commonRead;
        int $i$f$getBuffer3 = 0;
        final long b$iv = this_$iv3.bufferField.size();
        final int $i$f$minOf = 0;
        final int toRead = (int)Math.min(byteCount, b$iv);
        this_$iv3 = $this$commonRead;
        $i$f$getBuffer3 = 0;
        return this_$iv3.bufferField.read(sink, offset, toRead);
    }
    
    public static final void commonReadFully(@NotNull final RealBufferedSource $this$commonReadFully, @NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadFully = 0;
        try {
            $this$commonReadFully.require(byteCount);
        }
        catch (final EOFException e) {
            final RealBufferedSource this_$iv = $this$commonReadFully;
            final int $i$f$getBuffer = 0;
            sink.writeAll(this_$iv.bufferField);
            throw e;
        }
        final RealBufferedSource this_$iv2 = $this$commonReadFully;
        final int $i$f$getBuffer2 = 0;
        this_$iv2.bufferField.readFully(sink, byteCount);
    }
    
    public static final long commonReadAll(@NotNull final RealBufferedSource $this$commonReadAll, @NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter($this$commonReadAll, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadAll = 0;
        long totalBytesWritten = 0L;
        while (true) {
            final Source source = $this$commonReadAll.source;
            final RealBufferedSource this_$iv = $this$commonReadAll;
            final int $i$f$getBuffer = 0;
            if (source.read(this_$iv.bufferField, 8192L) == -1L) {
                break;
            }
            RealBufferedSource this_$iv2 = $this$commonReadAll;
            int $i$f$getBuffer2 = 0;
            final long emitByteCount = this_$iv2.bufferField.completeSegmentByteCount();
            if (emitByteCount <= 0L) {
                continue;
            }
            totalBytesWritten += emitByteCount;
            this_$iv2 = $this$commonReadAll;
            $i$f$getBuffer2 = 0;
            sink.write(this_$iv2.bufferField, emitByteCount);
        }
        RealBufferedSource this_$iv = $this$commonReadAll;
        int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.size() > 0L) {
            final long n = totalBytesWritten;
            this_$iv = $this$commonReadAll;
            $i$f$getBuffer = 0;
            totalBytesWritten = n + this_$iv.bufferField.size();
            this_$iv = $this$commonReadAll;
            $i$f$getBuffer = 0;
            final Buffer bufferField = this_$iv.bufferField;
            this_$iv = $this$commonReadAll;
            $i$f$getBuffer = 0;
            sink.write(bufferField, this_$iv.bufferField.size());
        }
        return totalBytesWritten;
    }
    
    @NotNull
    public static final String commonReadUtf8(@NotNull final RealBufferedSource $this$commonReadUtf8) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8, "<this>");
        final int $i$f$commonReadUtf8 = 0;
        RealBufferedSource this_$iv = $this$commonReadUtf8;
        int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeAll($this$commonReadUtf8.source);
        this_$iv = $this$commonReadUtf8;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.readUtf8();
    }
    
    @NotNull
    public static final String commonReadUtf8(@NotNull final RealBufferedSource $this$commonReadUtf8, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8, "<this>");
        final int $i$f$commonReadUtf8 = 0;
        $this$commonReadUtf8.require(byteCount);
        final RealBufferedSource this_$iv = $this$commonReadUtf8;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readUtf8(byteCount);
    }
    
    @Nullable
    public static final String commonReadUtf8Line(@NotNull final RealBufferedSource $this$commonReadUtf8Line) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8Line, "<this>");
        final int $i$f$commonReadUtf8Line = 0;
        final long newline = $this$commonReadUtf8Line.indexOf((byte)10);
        String s;
        if (newline == -1L) {
            RealBufferedSource this_$iv = $this$commonReadUtf8Line;
            int $i$f$getBuffer = 0;
            if (this_$iv.bufferField.size() != 0L) {
                this_$iv = $this$commonReadUtf8Line;
                $i$f$getBuffer = 0;
                s = $this$commonReadUtf8Line.readUtf8(this_$iv.bufferField.size());
            }
            else {
                s = null;
            }
        }
        else {
            final RealBufferedSource this_$iv = $this$commonReadUtf8Line;
            final int $i$f$getBuffer = 0;
            s = -Buffer.readUtf8Line(this_$iv.bufferField, newline);
        }
        return s;
    }
    
    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull final RealBufferedSource $this$commonReadUtf8LineStrict, final long limit) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_3        /* $i$f$commonReadUtf8LineStrict */
        //     8: lload_1         /* limit */
        //     9: lconst_0       
        //    10: lcmp           
        //    11: iflt            18
        //    14: iconst_1       
        //    15: goto            19
        //    18: iconst_0       
        //    19: ifne            60
        //    22: iconst_0       
        //    23: istore          $i$a$-require--RealBufferedSource$commonReadUtf8LineStrict$1
        //    25: new             Ljava/lang/StringBuilder;
        //    28: dup            
        //    29: invokespecial   java/lang/StringBuilder.<init>:()V
        //    32: ldc_w           "limit < 0: "
        //    35: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    38: lload_1         /* limit */
        //    39: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    42: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    45: astore          null
        //    47: new             Ljava/lang/IllegalArgumentException;
        //    50: dup            
        //    51: aload           5
        //    53: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    56: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    59: athrow         
        //    60: lload_1         /* limit */
        //    61: ldc2_w          9223372036854775807
        //    64: lcmp           
        //    65: ifne            74
        //    68: ldc2_w          9223372036854775807
        //    71: goto            77
        //    74: lload_1         /* limit */
        //    75: lconst_1       
        //    76: ladd           
        //    77: lstore          scanLength
        //    79: aload_0         /* $this$commonReadUtf8LineStrict */
        //    80: bipush          10
        //    82: lconst_0       
        //    83: lload           scanLength
        //    85: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.indexOf:(BJJ)J
        //    88: lstore          newline
        //    90: lload           newline
        //    92: ldc2_w          -1
        //    95: lcmp           
        //    96: ifeq            116
        //    99: aload_0         /* $this$commonReadUtf8LineStrict */
        //   100: astore          this_$iv
        //   102: iconst_0       
        //   103: istore          $i$f$getBuffer
        //   105: aload           this_$iv
        //   107: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   110: lload           newline
        //   112: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   115: areturn        
        //   116: lload           scanLength
        //   118: ldc2_w          9223372036854775807
        //   121: lcmp           
        //   122: ifge            206
        //   125: aload_0         /* $this$commonReadUtf8LineStrict */
        //   126: lload           scanLength
        //   128: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.request:(J)Z
        //   131: ifeq            206
        //   134: aload_0         /* $this$commonReadUtf8LineStrict */
        //   135: astore          this_$iv
        //   137: iconst_0       
        //   138: istore          $i$f$getBuffer
        //   140: aload           this_$iv
        //   142: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   145: lload           scanLength
        //   147: lconst_1       
        //   148: lsub           
        //   149: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   152: bipush          13
        //   154: if_icmpne       206
        //   157: aload_0         /* $this$commonReadUtf8LineStrict */
        //   158: lload           scanLength
        //   160: lconst_1       
        //   161: ladd           
        //   162: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.request:(J)Z
        //   165: ifeq            206
        //   168: aload_0         /* $this$commonReadUtf8LineStrict */
        //   169: astore          this_$iv
        //   171: iconst_0       
        //   172: istore          $i$f$getBuffer
        //   174: aload           this_$iv
        //   176: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   179: lload           scanLength
        //   181: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   184: bipush          10
        //   186: if_icmpne       206
        //   189: aload_0         /* $this$commonReadUtf8LineStrict */
        //   190: astore          this_$iv
        //   192: iconst_0       
        //   193: istore          $i$f$getBuffer
        //   195: aload           this_$iv
        //   197: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   200: lload           scanLength
        //   202: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   205: areturn        
        //   206: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   209: dup            
        //   210: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //   213: astore          data
        //   215: aload_0         /* $this$commonReadUtf8LineStrict */
        //   216: astore          this_$iv
        //   218: iconst_0       
        //   219: istore          $i$f$getBuffer
        //   221: aload           this_$iv
        //   223: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   226: aload           data
        //   228: lconst_0       
        //   229: bipush          32
        //   231: istore          9
        //   233: aload_0         /* $this$commonReadUtf8LineStrict */
        //   234: astore          this_$iv
        //   236: iconst_0       
        //   237: istore          $i$f$getBuffer
        //   239: aload           this_$iv
        //   241: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   244: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   247: lstore          b$iv
        //   249: iconst_0       
        //   250: istore          $i$f$minOf
        //   252: iload           a$iv
        //   254: i2l            
        //   255: lload           b$iv
        //   257: invokestatic    java/lang/Math.min:(JJ)J
        //   260: nop            
        //   261: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   264: pop            
        //   265: new             Ljava/io/EOFException;
        //   268: dup            
        //   269: new             Ljava/lang/StringBuilder;
        //   272: dup            
        //   273: invokespecial   java/lang/StringBuilder.<init>:()V
        //   276: ldc_w           "\\n not found: limit="
        //   279: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   282: aload_0         /* $this$commonReadUtf8LineStrict */
        //   283: astore          this_$iv
        //   285: iconst_0       
        //   286: istore          $i$f$getBuffer
        //   288: aload           this_$iv
        //   290: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   293: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   296: lload_1         /* limit */
        //   297: invokestatic    java/lang/Math.min:(JJ)J
        //   300: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   303: ldc_w           " content="
        //   306: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   309: aload           data
        //   311: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByteString:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   314: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   317: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   320: sipush          8230
        //   323: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   326: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   329: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   332: athrow         
        //    StackMapTable: 00 07 FC 00 12 01 40 01 28 0D 42 04 FD 00 26 04 04 FB 00 59
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int commonReadUtf8CodePoint(@NotNull final RealBufferedSource $this$commonReadUtf8CodePoint) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8CodePoint, "<this>");
        final int $i$f$commonReadUtf8CodePoint = 0;
        $this$commonReadUtf8CodePoint.require(1L);
        RealBufferedSource this_$iv = $this$commonReadUtf8CodePoint;
        int $i$f$getBuffer = 0;
        final int b0 = this_$iv.bufferField.getByte(0L);
        if ((b0 & 0xE0) == 0xC0) {
            $this$commonReadUtf8CodePoint.require(2L);
        }
        else if ((b0 & 0xF0) == 0xE0) {
            $this$commonReadUtf8CodePoint.require(3L);
        }
        else if ((b0 & 0xF8) == 0xF0) {
            $this$commonReadUtf8CodePoint.require(4L);
        }
        this_$iv = $this$commonReadUtf8CodePoint;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.readUtf8CodePoint();
    }
    
    public static final short commonReadShort(@NotNull final RealBufferedSource $this$commonReadShort) {
        Intrinsics.checkNotNullParameter($this$commonReadShort, "<this>");
        final int $i$f$commonReadShort = 0;
        $this$commonReadShort.require(2L);
        final RealBufferedSource this_$iv = $this$commonReadShort;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readShort();
    }
    
    public static final short commonReadShortLe(@NotNull final RealBufferedSource $this$commonReadShortLe) {
        Intrinsics.checkNotNullParameter($this$commonReadShortLe, "<this>");
        final int $i$f$commonReadShortLe = 0;
        $this$commonReadShortLe.require(2L);
        final RealBufferedSource this_$iv = $this$commonReadShortLe;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readShortLe();
    }
    
    public static final int commonReadInt(@NotNull final RealBufferedSource $this$commonReadInt) {
        Intrinsics.checkNotNullParameter($this$commonReadInt, "<this>");
        final int $i$f$commonReadInt = 0;
        $this$commonReadInt.require(4L);
        final RealBufferedSource this_$iv = $this$commonReadInt;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readInt();
    }
    
    public static final int commonReadIntLe(@NotNull final RealBufferedSource $this$commonReadIntLe) {
        Intrinsics.checkNotNullParameter($this$commonReadIntLe, "<this>");
        final int $i$f$commonReadIntLe = 0;
        $this$commonReadIntLe.require(4L);
        final RealBufferedSource this_$iv = $this$commonReadIntLe;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readIntLe();
    }
    
    public static final long commonReadLong(@NotNull final RealBufferedSource $this$commonReadLong) {
        Intrinsics.checkNotNullParameter($this$commonReadLong, "<this>");
        final int $i$f$commonReadLong = 0;
        $this$commonReadLong.require(8L);
        final RealBufferedSource this_$iv = $this$commonReadLong;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readLong();
    }
    
    public static final long commonReadLongLe(@NotNull final RealBufferedSource $this$commonReadLongLe) {
        Intrinsics.checkNotNullParameter($this$commonReadLongLe, "<this>");
        final int $i$f$commonReadLongLe = 0;
        $this$commonReadLongLe.require(8L);
        final RealBufferedSource this_$iv = $this$commonReadLongLe;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readLongLe();
    }
    
    public static final long commonReadDecimalLong(@NotNull final RealBufferedSource $this$commonReadDecimalLong) {
        Intrinsics.checkNotNullParameter($this$commonReadDecimalLong, "<this>");
        final int $i$f$commonReadDecimalLong = 0;
        $this$commonReadDecimalLong.require(1L);
        long pos = 0L;
        while ($this$commonReadDecimalLong.request(pos + 1L)) {
            final RealBufferedSource this_$iv = $this$commonReadDecimalLong;
            final int $i$f$getBuffer = 0;
            final byte b = this_$iv.bufferField.getByte(pos);
            if ((b < 48 || b > 57) && (pos != 0L || b != 45)) {
                if (pos == 0L) {
                    final StringBuilder append = new StringBuilder().append("Expected a digit or '-' but was 0x");
                    final String string = Integer.toString(b, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16)));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                    throw new NumberFormatException(append.append(string).toString());
                }
                break;
            }
            else {
                ++pos;
            }
        }
        final RealBufferedSource this_$iv2 = $this$commonReadDecimalLong;
        final int $i$f$getBuffer2 = 0;
        return this_$iv2.bufferField.readDecimalLong();
    }
    
    public static final long commonReadHexadecimalUnsignedLong(@NotNull final RealBufferedSource $this$commonReadHexadecimalUnsignedLong) {
        Intrinsics.checkNotNullParameter($this$commonReadHexadecimalUnsignedLong, "<this>");
        final int $i$f$commonReadHexadecimalUnsignedLong = 0;
        $this$commonReadHexadecimalUnsignedLong.require(1L);
        int pos = 0;
        while ($this$commonReadHexadecimalUnsignedLong.request(pos + 1)) {
            final RealBufferedSource this_$iv = $this$commonReadHexadecimalUnsignedLong;
            final int $i$f$getBuffer = 0;
            final byte b = this_$iv.bufferField.getByte(pos);
            if ((b < 48 || b > 57) && (b < 97 || b > 102) && (b < 65 || b > 70)) {
                if (pos == 0) {
                    final StringBuilder append = new StringBuilder().append("Expected leading [0-9a-fA-F] character but was 0x");
                    final String string = Integer.toString(b, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16)));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                    throw new NumberFormatException(append.append(string).toString());
                }
                break;
            }
            else {
                ++pos;
            }
        }
        final RealBufferedSource this_$iv2 = $this$commonReadHexadecimalUnsignedLong;
        final int $i$f$getBuffer2 = 0;
        return this_$iv2.bufferField.readHexadecimalUnsignedLong();
    }
    
    public static final void commonSkip(@NotNull final RealBufferedSource $this$commonSkip, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonSkip, "<this>");
        final int $i$f$commonSkip = 0;
        long byteCount2 = byteCount;
        if ($this$commonSkip.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        while (byteCount2 > 0L) {
            RealBufferedSource this_$iv = $this$commonSkip;
            int $i$f$getBuffer = 0;
            if (this_$iv.bufferField.size() == 0L) {
                final Source source = $this$commonSkip.source;
                this_$iv = $this$commonSkip;
                $i$f$getBuffer = 0;
                if (source.read(this_$iv.bufferField, 8192L) == -1L) {
                    throw new EOFException();
                }
            }
            RealBufferedSource this_$iv2 = $this$commonSkip;
            int $i$f$getBuffer2 = 0;
            final long toSkip = Math.min(byteCount2, this_$iv2.bufferField.size());
            this_$iv2 = $this$commonSkip;
            $i$f$getBuffer2 = 0;
            this_$iv2.bufferField.skip(toSkip);
            byteCount2 -= toSkip;
        }
    }
    
    public static final long commonIndexOf(@NotNull final RealBufferedSource $this$commonIndexOf, final byte b, final long fromIndex, final long toIndex) {
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        final int $i$f$commonIndexOf = 0;
        long fromIndex2 = 0L;
        fromIndex2 = fromIndex;
        if ($this$commonIndexOf.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        if (0L > fromIndex2 || fromIndex2 > toIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("fromIndex=" + fromIndex2 + " toIndex=" + toIndex).toString());
        }
        while (fromIndex2 < toIndex) {
            final RealBufferedSource this_$iv = $this$commonIndexOf;
            final int $i$f$getBuffer = 0;
            final long result = this_$iv.bufferField.indexOf(b, fromIndex2, toIndex);
            if (result != -1L) {
                return result;
            }
            RealBufferedSource this_$iv2 = $this$commonIndexOf;
            int $i$f$getBuffer2 = 0;
            final long lastBufferSize = this_$iv2.bufferField.size();
            if (lastBufferSize < toIndex) {
                final Source source = $this$commonIndexOf.source;
                this_$iv2 = $this$commonIndexOf;
                $i$f$getBuffer2 = 0;
                if (source.read(this_$iv2.bufferField, 8192L) != -1L) {
                    fromIndex2 = Math.max(fromIndex2, lastBufferSize);
                    continue;
                }
            }
            return -1L;
        }
        return -1L;
    }
    
    public static final long commonIndexOf(@NotNull final RealBufferedSource $this$commonIndexOf, @NotNull final ByteString bytes, final long fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final int $i$f$commonIndexOf = 0;
        long fromIndex2 = fromIndex;
        if ($this$commonIndexOf.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            final RealBufferedSource this_$iv = $this$commonIndexOf;
            final int $i$f$getBuffer = 0;
            final long result = this_$iv.bufferField.indexOf(bytes, fromIndex2);
            if (result != -1L) {
                return result;
            }
            RealBufferedSource this_$iv2 = $this$commonIndexOf;
            int $i$f$getBuffer2 = 0;
            final long lastBufferSize = this_$iv2.bufferField.size();
            final Source source = $this$commonIndexOf.source;
            this_$iv2 = $this$commonIndexOf;
            $i$f$getBuffer2 = 0;
            if (source.read(this_$iv2.bufferField, 8192L) == -1L) {
                return -1L;
            }
            fromIndex2 = Math.max(fromIndex2, lastBufferSize - bytes.size() + 1L);
        }
    }
    
    public static final long commonIndexOfElement(@NotNull final RealBufferedSource $this$commonIndexOfElement, @NotNull final ByteString targetBytes, final long fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonIndexOfElement, "<this>");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        final int $i$f$commonIndexOfElement = 0;
        long fromIndex2 = fromIndex;
        if ($this$commonIndexOfElement.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            final RealBufferedSource this_$iv = $this$commonIndexOfElement;
            final int $i$f$getBuffer = 0;
            final long result = this_$iv.bufferField.indexOfElement(targetBytes, fromIndex2);
            if (result != -1L) {
                return result;
            }
            RealBufferedSource this_$iv2 = $this$commonIndexOfElement;
            int $i$f$getBuffer2 = 0;
            final long lastBufferSize = this_$iv2.bufferField.size();
            final Source source = $this$commonIndexOfElement.source;
            this_$iv2 = $this$commonIndexOfElement;
            $i$f$getBuffer2 = 0;
            if (source.read(this_$iv2.bufferField, 8192L) == -1L) {
                return -1L;
            }
            fromIndex2 = Math.max(fromIndex2, lastBufferSize);
        }
    }
    
    public static final boolean commonRangeEquals(@NotNull final RealBufferedSource $this$commonRangeEquals, final long offset, @NotNull final ByteString bytes, final int bytesOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final int $i$f$commonRangeEquals = 0;
        if ($this$commonRangeEquals.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        if (offset < 0L || bytesOffset < 0 || byteCount < 0 || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; ++i) {
            final long bufferOffset = offset + i;
            if (!$this$commonRangeEquals.request(bufferOffset + 1L)) {
                return false;
            }
            final RealBufferedSource this_$iv = $this$commonRangeEquals;
            final int $i$f$getBuffer = 0;
            if (this_$iv.bufferField.getByte(bufferOffset) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    public static final BufferedSource commonPeek(@NotNull final RealBufferedSource $this$commonPeek) {
        Intrinsics.checkNotNullParameter($this$commonPeek, "<this>");
        final int $i$f$commonPeek = 0;
        return Okio.buffer(new PeekSource($this$commonPeek));
    }
    
    public static final void commonClose(@NotNull final RealBufferedSource $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        final int $i$f$commonClose = 0;
        if ($this$commonClose.closed) {
            return;
        }
        $this$commonClose.closed = true;
        $this$commonClose.source.close();
        final RealBufferedSource this_$iv = $this$commonClose;
        final int $i$f$getBuffer = 0;
        this_$iv.bufferField.clear();
    }
    
    @NotNull
    public static final Timeout commonTimeout(@NotNull final RealBufferedSource $this$commonTimeout) {
        Intrinsics.checkNotNullParameter($this$commonTimeout, "<this>");
        final int $i$f$commonTimeout = 0;
        return $this$commonTimeout.source.timeout();
    }
    
    @NotNull
    public static final String commonToString(@NotNull final RealBufferedSource $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        final int $i$f$commonToString = 0;
        return "buffer(" + $this$commonToString.source + ')';
    }
}
