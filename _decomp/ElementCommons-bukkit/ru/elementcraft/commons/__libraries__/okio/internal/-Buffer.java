// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio._JvmPlatformKt;
import ru.elementcraft.commons.__libraries__.okio.SegmentedByteString;
import ru.elementcraft.commons.__libraries__.okio.Source;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import ru.elementcraft.commons.__libraries__.okio.SegmentPool;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okio.-SegmentedByteString;
import ru.elementcraft.commons.__libraries__.okio.Options;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Segment;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\r\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0080\b\u001a\r\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0080\b\u001a\r\u0010\u0018\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\u0015*\u00020\u0015H\u0080\b\u001a%\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0017\u0010\u001e\u001a\u00020\f*\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0007*\u00020\u00172\u0006\u0010\"\u001a\u00020\nH\u0080\b\u001a\u0015\u0010#\u001a\u00020$*\u00020\u00152\u0006\u0010%\u001a\u00020\u0007H\u0080\b\u001a\r\u0010&\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a%\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010,\u001a\u00020\u0007*\u00020\u00152\u0006\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\r\u0010.\u001a\u00020\n*\u00020\u0017H\u0080\b\u001a-\u0010/\u001a\u00020\f*\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a%\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u00100\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00102\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u000203H\u0080\b\u001a\u0014\u00104\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\r\u00106\u001a\u00020$*\u00020\u0015H\u0080\b\u001a\r\u00107\u001a\u00020\u0001*\u00020\u0015H\u0080\b\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00108\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u00108\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\u0015\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010;\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010<\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\r\u0010=\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010>\u001a\u00020?*\u00020\u0015H\u0080\b\u001a\u0014\u0010@\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\u0015\u0010A\u001a\u00020B*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010C\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\u000f\u0010D\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0080\b\u001a\u0015\u0010E\u001a\u00020B*\u00020\u00152\u0006\u0010F\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010G\u001a\u00020\u0007*\u00020\u00172\u0006\u0010H\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010I\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010J\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020LH\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010N\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u0010N\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u000e*\u00020\u00152\u0006\u0010P\u001a\u00020\nH\u0080\b\u001a\u0015\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u0001H\u0080\b\u001a%\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0014*\u00020\u00152\u0006\u0010R\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a)\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010S\u001a\u00020+2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010U\u001a\u00020\u0007*\u00020\u00152\u0006\u0010R\u001a\u00020TH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0015*\u00020\u00152\u0006\u0010(\u001a\u00020\nH\u0080\b\u001a\u0015\u0010W\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Y\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Z\u001a\u00020\u0015*\u00020\u00152\u0006\u0010[\u001a\u00020\nH\u0080\b\u001a\u0015\u0010\\\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010]\u001a\u00020\u0015*\u00020\u00152\u0006\u0010^\u001a\u00020\nH\u0080\b\u001a%\u0010_\u001a\u00020\u0015*\u00020\u00152\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0080\b\u001a\u0015\u0010c\u001a\u00020\u0015*\u00020\u00152\u0006\u0010d\u001a\u00020\nH\u0080\b\u001a\u0014\u0010e\u001a\u00020B*\u00020\u00152\u0006\u0010f\u001a\u00020\u0007H\u0000\u001a?\u0010g\u001a\u0002Hh\"\u0004\b\u0000\u0010h*\u00020\u00152\u0006\u0010)\u001a\u00020\u00072\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002Hh0jH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010k\u001a\u001e\u0010l\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020\fH\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n" }, d2 = { "HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES$annotations", "()V", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", "segment", "Lru/elementcraft/commons/__libraries__/okio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "commonClose", "Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", "", "commonExpandBuffer", "minByteCount", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "commonIndexOfElement", "targetBytes", "commonNext", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "commonReadAndWriteUnsafe", "unsafeCursor", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUnsafe", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonResizeBuffer", "newSize", "commonSeek", "commonSelect", "options", "Lru/elementcraft/commons/__libraries__/okio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lru/elementcraft/commons/__libraries__/okio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", "T", "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-Buffer")
@SourceDebugExtension({ "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1730:1\n112#1,20:1753\n112#1,20:1786\n112#1:1806\n114#1,18:1808\n112#1,20:1826\n74#2:1731\n74#2:1732\n74#2:1733\n74#2:1734\n74#2:1735\n74#2:1736\n74#2:1737\n74#2:1738\n74#2:1739\n74#2:1740\n74#2:1741\n74#2:1742\n83#2:1743\n83#2:1744\n77#2:1745\n77#2:1746\n77#2:1747\n77#2:1748\n77#2:1749\n77#2:1750\n77#2:1751\n77#2:1752\n86#2:1773\n89#2:1775\n74#2:1776\n74#2:1777\n74#2:1778\n74#2:1779\n74#2:1780\n74#2:1781\n74#2:1782\n74#2:1783\n74#2:1784\n74#2:1785\n89#2:1807\n86#2:1846\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n*L\n415#1:1753,20\n1292#1:1786,20\n1323#1:1806\n1323#1:1808,18\n1357#1:1826,20\n178#1:1731\n202#1:1732\n321#1:1733\n326#1:1734\n349#1:1735\n350#1:1736\n351#1:1737\n352#1:1738\n358#1:1739\n359#1:1740\n360#1:1741\n361#1:1742\n385#1:1743\n386#1:1744\n392#1:1745\n393#1:1746\n394#1:1747\n395#1:1748\n396#1:1749\n397#1:1750\n398#1:1751\n399#1:1752\n427#1:1773\n888#1:1775\n906#1:1776\n908#1:1777\n912#1:1778\n914#1:1779\n918#1:1780\n920#1:1781\n924#1:1782\n926#1:1783\n946#1:1784\n949#1:1785\n1336#1:1807\n1676#1:1846\n*E\n" })
public final class -Buffer
{
    @NotNull
    private static final byte[] HEX_DIGIT_BYTES;
    public static final int SEGMENTING_THRESHOLD = 4096;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final long OVERFLOW_DIGIT_START = -7L;
    
    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return -Buffer.HEX_DIGIT_BYTES;
    }
    
    public static final boolean rangeEquals(@NotNull final Segment segment, final int segmentPos, @NotNull final byte[] bytes, final int bytesOffset, final int bytesLimit) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Segment segment2 = segment;
        int segmentPos2 = segmentPos;
        int segmentLimit = segment2.limit;
        byte[] data = segment2.data;
        for (int i = bytesOffset; i < bytesLimit; ++i) {
            if (segmentPos2 == segmentLimit) {
                final Segment next = segment2.next;
                Intrinsics.checkNotNull(next);
                segment2 = next;
                data = segment2.data;
                segmentPos2 = segment2.pos;
                segmentLimit = segment2.limit;
            }
            if (data[segmentPos2] != bytes[i]) {
                return false;
            }
            ++segmentPos2;
        }
        return true;
    }
    
    @NotNull
    public static final String readUtf8Line(@NotNull final Buffer $this$readUtf8Line, final long newline) {
        Intrinsics.checkNotNullParameter($this$readUtf8Line, "<this>");
        String s;
        if (newline > 0L && $this$readUtf8Line.getByte(newline - 1L) == 13) {
            final String result = $this$readUtf8Line.readUtf8(newline - 1L);
            $this$readUtf8Line.skip(2L);
            s = result;
        }
        else {
            final String result = $this$readUtf8Line.readUtf8(newline);
            $this$readUtf8Line.skip(1L);
            s = result;
        }
        return s;
    }
    
    public static final <T> T seek(@NotNull final Buffer $this$seek, final long fromIndex, @NotNull final Function2<? super Segment, ? super Long, ? extends T> lambda) {
        Intrinsics.checkNotNullParameter($this$seek, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        final int $i$f$seek = 0;
        final Segment head = $this$seek.head;
        if (head == null) {
            return (T)lambda.invoke(null, -1L);
        }
        Segment s = head;
        if ($this$seek.size() - fromIndex < fromIndex) {
            long offset;
            for (offset = $this$seek.size(); offset > fromIndex; offset -= s.limit - s.pos) {
                final Segment prev = s.prev;
                Intrinsics.checkNotNull(prev);
                s = prev;
            }
            return (T)lambda.invoke(s, offset);
        }
        long offset = 0L;
        while (true) {
            final long nextOffset = offset + (s.limit - s.pos);
            if (nextOffset > fromIndex) {
                break;
            }
            final Segment next = s.next;
            Intrinsics.checkNotNull(next);
            s = next;
            offset = nextOffset;
        }
        return (T)lambda.invoke(s, offset);
    }
    
    public static final int selectPrefix(@NotNull final Buffer $this$selectPrefix, @NotNull final Options options, final boolean selectTruncated) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* options */
        //     7: ldc             "options"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$selectPrefix */
        //    13: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    16: dup            
        //    17: ifnonnull       32
        //    20: pop            
        //    21: iload_2         /* selectTruncated */
        //    22: ifeq            30
        //    25: bipush          -2
        //    27: goto            31
        //    30: iconst_m1      
        //    31: ireturn        
        //    32: astore_3        /* head */
        //    33: aload_3         /* head */
        //    34: astore          s
        //    36: aload_3         /* head */
        //    37: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    40: astore          data
        //    42: aload_3         /* head */
        //    43: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    46: istore          pos
        //    48: aload_3         /* head */
        //    49: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    52: istore          limit
        //    54: aload_1         /* options */
        //    55: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Options.getTrie$okio:()[I
        //    58: astore          trie
        //    60: iconst_0       
        //    61: istore          triePos
        //    63: iconst_m1      
        //    64: istore          prefixIndex
        //    66: nop            
        //    67: aload           trie
        //    69: iload           triePos
        //    71: iinc            triePos, 1
        //    74: iaload         
        //    75: istore          scanOrSelect
        //    77: aload           trie
        //    79: iload           triePos
        //    81: iinc            triePos, 1
        //    84: iaload         
        //    85: istore          possiblePrefixIndex
        //    87: iload           possiblePrefixIndex
        //    89: iconst_m1      
        //    90: if_icmpeq       97
        //    93: iload           possiblePrefixIndex
        //    95: istore          prefixIndex
        //    97: iconst_0       
        //    98: istore          nextStep
        //   100: aload           s
        //   102: ifnonnull       108
        //   105: goto            394
        //   108: iload           scanOrSelect
        //   110: ifge            254
        //   113: iconst_m1      
        //   114: iload           scanOrSelect
        //   116: imul           
        //   117: istore          scanByteCount
        //   119: iload           triePos
        //   121: iload           scanByteCount
        //   123: iadd           
        //   124: istore          trieLimit
        //   126: nop            
        //   127: aload           data
        //   129: iload           pos
        //   131: iinc            pos, 1
        //   134: baload         
        //   135: istore          17
        //   137: sipush          255
        //   140: istore          other$iv
        //   142: iconst_0       
        //   143: istore          $i$f$and
        //   145: iload           $this$and$iv
        //   147: iload           other$iv
        //   149: iand           
        //   150: istore          byte
        //   152: iload           byte
        //   154: aload           trie
        //   156: iload           triePos
        //   158: iinc            triePos, 1
        //   161: iaload         
        //   162: if_icmpeq       168
        //   165: iload           prefixIndex
        //   167: ireturn        
        //   168: iload           triePos
        //   170: iload           trieLimit
        //   172: if_icmpne       179
        //   175: iconst_1       
        //   176: goto            180
        //   179: iconst_0       
        //   180: istore          scanComplete
        //   182: iload           pos
        //   184: iload           limit
        //   186: if_icmpne       239
        //   189: aload           s
        //   191: dup            
        //   192: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   195: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   198: dup            
        //   199: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   202: astore          s
        //   204: aload           s
        //   206: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   209: istore          pos
        //   211: aload           s
        //   213: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   216: astore          data
        //   218: aload           s
        //   220: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   223: istore          limit
        //   225: aload           s
        //   227: aload_3         /* head */
        //   228: if_acmpne       239
        //   231: iload           scanComplete
        //   233: ifeq            394
        //   236: aconst_null    
        //   237: astore          s
        //   239: iload           scanComplete
        //   241: ifeq            126
        //   244: aload           trie
        //   246: iload           triePos
        //   248: iaload         
        //   249: istore          nextStep
        //   251: goto            378
        //   254: iload           scanOrSelect
        //   256: istore          selectChoiceCount
        //   258: aload           data
        //   260: iload           pos
        //   262: iinc            pos, 1
        //   265: baload         
        //   266: istore          16
        //   268: sipush          255
        //   271: istore          other$iv
        //   273: iconst_0       
        //   274: istore          $i$f$and
        //   276: iload           $this$and$iv
        //   278: iload           other$iv
        //   280: iand           
        //   281: istore          byte
        //   283: iload           triePos
        //   285: iload           selectChoiceCount
        //   287: iadd           
        //   288: istore          selectLimit
        //   290: nop            
        //   291: iload           triePos
        //   293: iload           selectLimit
        //   295: if_icmpne       301
        //   298: iload           prefixIndex
        //   300: ireturn        
        //   301: iload           byte
        //   303: aload           trie
        //   305: iload           triePos
        //   307: iaload         
        //   308: if_icmpne       324
        //   311: aload           trie
        //   313: iload           triePos
        //   315: iload           selectChoiceCount
        //   317: iadd           
        //   318: iaload         
        //   319: istore          nextStep
        //   321: goto            330
        //   324: iinc            triePos, 1
        //   327: goto            290
        //   330: iload           pos
        //   332: iload           limit
        //   334: if_icmpne       378
        //   337: aload           s
        //   339: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   342: dup            
        //   343: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   346: astore          s
        //   348: aload           s
        //   350: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   353: istore          pos
        //   355: aload           s
        //   357: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   360: astore          data
        //   362: aload           s
        //   364: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   367: istore          limit
        //   369: aload           s
        //   371: aload_3         /* head */
        //   372: if_acmpne       378
        //   375: aconst_null    
        //   376: astore          s
        //   378: iload           nextStep
        //   380: iflt            386
        //   383: iload           nextStep
        //   385: ireturn        
        //   386: iload           nextStep
        //   388: ineg           
        //   389: istore          triePos
        //   391: goto            66
        //   394: iload_2         /* selectTruncated */
        //   395: ifeq            401
        //   398: bipush          -2
        //   400: ireturn        
        //   401: iload           prefixIndex
        //   403: ireturn        
        //    StackMapTable: 00 14 1E 40 01 40 07 00 9E FF 00 21 00 0B 07 00 87 07 00 E7 01 07 00 9E 07 00 9E 07 00 A4 01 01 07 00 ED 01 01 00 00 FD 00 1E 01 01 FC 00 0A 01 FD 00 11 01 01 FF 00 29 00 14 07 00 87 07 00 E7 01 07 00 9E 07 00 9E 07 00 A4 01 01 07 00 ED 01 01 01 01 01 01 01 01 01 01 01 00 00 0A 40 01 3A FF 00 0E 00 0E 07 00 87 07 00 E7 01 07 00 9E 07 00 9E 07 00 A4 01 01 07 00 ED 01 01 01 01 01 00 00 FF 00 23 00 13 07 00 87 07 00 E7 01 07 00 9E 07 00 9E 07 00 A4 01 01 07 00 ED 01 01 01 01 01 01 01 01 01 01 00 00 0A 16 05 2F 07 FF 00 07 00 0E 07 00 87 07 00 E7 01 07 00 9E 07 00 9E 07 00 A4 01 01 07 00 ED 01 01 01 01 01 00 00 06
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static /* synthetic */ int selectPrefix$default(final Buffer $this$selectPrefix, final Options options, boolean selectTruncated, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            selectTruncated = false;
        }
        return selectPrefix($this$selectPrefix, options, selectTruncated);
    }
    
    @NotNull
    public static final Buffer commonCopyTo(@NotNull final Buffer $this$commonCopyTo, @NotNull final Buffer out, final long offset, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonCopyTo, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        final int $i$f$commonCopyTo = 0;
        long offset2 = offset;
        long byteCount2 = byteCount;
        -SegmentedByteString.checkOffsetAndCount($this$commonCopyTo.size(), offset2, byteCount2);
        if (byteCount2 == 0L) {
            return $this$commonCopyTo;
        }
        out.setSize$okio(out.size() + byteCount2);
        Segment s = $this$commonCopyTo.head;
        while (true) {
            final long n = offset2;
            final Segment object = s;
            Intrinsics.checkNotNull(object);
            if (n < object.limit - s.pos) {
                break;
            }
            offset2 -= s.limit - s.pos;
            s = s.next;
        }
        while (byteCount2 > 0L) {
            final Segment object2 = s;
            Intrinsics.checkNotNull(object2);
            final Segment copy = object2.sharedCopy();
            copy.pos += (int)offset2;
            copy.limit = Math.min(copy.pos + (int)byteCount2, copy.limit);
            if (out.head == null) {
                copy.prev = copy;
                copy.next = copy.prev;
                out.head = copy.next;
            }
            else {
                final Segment head = out.head;
                Intrinsics.checkNotNull(head);
                final Segment prev = head.prev;
                Intrinsics.checkNotNull(prev);
                prev.push(copy);
            }
            byteCount2 -= copy.limit - copy.pos;
            offset2 = 0L;
            s = s.next;
        }
        return $this$commonCopyTo;
    }
    
    public static final long commonCompleteSegmentByteCount(@NotNull final Buffer $this$commonCompleteSegmentByteCount) {
        Intrinsics.checkNotNullParameter($this$commonCompleteSegmentByteCount, "<this>");
        final int $i$f$commonCompleteSegmentByteCount = 0;
        long result = $this$commonCompleteSegmentByteCount.size();
        if (result == 0L) {
            return 0L;
        }
        final Segment head = $this$commonCompleteSegmentByteCount.head;
        Intrinsics.checkNotNull(head);
        final Segment prev = head.prev;
        Intrinsics.checkNotNull(prev);
        final Segment tail = prev;
        if (tail.limit < 8192 && tail.owner) {
            result -= tail.limit - tail.pos;
        }
        return result;
    }
    
    public static final byte commonReadByte(@NotNull final Buffer $this$commonReadByte) {
        Intrinsics.checkNotNullParameter($this$commonReadByte, "<this>");
        final int $i$f$commonReadByte = 0;
        if ($this$commonReadByte.size() == 0L) {
            throw new EOFException();
        }
        final Segment head = $this$commonReadByte.head;
        Intrinsics.checkNotNull(head);
        final Segment segment = head;
        int pos = segment.pos;
        final int limit = segment.limit;
        final byte[] data = segment.data;
        final byte b = data[pos++];
        $this$commonReadByte.setSize$okio($this$commonReadByte.size() - 1L);
        if (pos == limit) {
            $this$commonReadByte.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        else {
            segment.pos = pos;
        }
        return b;
    }
    
    public static final short commonReadShort(@NotNull final Buffer $this$commonReadShort) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonReadShort */
        //     8: aload_0         /* $this$commonReadShort */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    12: ldc2_w          2
        //    15: lcmp           
        //    16: ifge            27
        //    19: new             Ljava/io/EOFException;
        //    22: dup            
        //    23: invokespecial   java/io/EOFException.<init>:()V
        //    26: athrow         
        //    27: aload_0         /* $this$commonReadShort */
        //    28: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    31: dup            
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    35: astore_2        /* segment */
        //    36: aload_2         /* segment */
        //    37: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    40: istore_3        /* pos */
        //    41: aload_2         /* segment */
        //    42: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    45: istore          limit
        //    47: iload           limit
        //    49: iload_3         /* pos */
        //    50: isub           
        //    51: iconst_2       
        //    52: if_icmpge       103
        //    55: aload_0         /* $this$commonReadShort */
        //    56: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    59: istore          6
        //    61: sipush          255
        //    64: istore          other$iv
        //    66: iconst_0       
        //    67: istore          $i$f$and
        //    69: iload           $this$and$iv
        //    71: iload           other$iv
        //    73: iand           
        //    74: bipush          8
        //    76: ishl           
        //    77: aload_0         /* $this$commonReadShort */
        //    78: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    81: istore          6
        //    83: sipush          255
        //    86: istore          other$iv
        //    88: iconst_0       
        //    89: istore          $i$f$and
        //    91: iload           $this$and$iv
        //    93: iload           other$iv
        //    95: iand           
        //    96: ior            
        //    97: istore          s
        //    99: iload           s
        //   101: i2s            
        //   102: ireturn        
        //   103: aload_2         /* segment */
        //   104: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   107: astore          data
        //   109: aload           data
        //   111: iload_3         /* pos */
        //   112: iinc            pos, 1
        //   115: baload         
        //   116: istore          7
        //   118: sipush          255
        //   121: istore          other$iv
        //   123: iconst_0       
        //   124: istore          $i$f$and
        //   126: iload           $this$and$iv
        //   128: iload           other$iv
        //   130: iand           
        //   131: bipush          8
        //   133: ishl           
        //   134: aload           data
        //   136: iload_3         /* pos */
        //   137: iinc            pos, 1
        //   140: baload         
        //   141: istore          7
        //   143: sipush          255
        //   146: istore          other$iv
        //   148: iconst_0       
        //   149: istore          $i$f$and
        //   151: iload           $this$and$iv
        //   153: iload           other$iv
        //   155: iand           
        //   156: ior            
        //   157: istore          s
        //   159: aload_0         /* $this$commonReadShort */
        //   160: aload_0         /* $this$commonReadShort */
        //   161: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   164: ldc2_w          2
        //   167: lsub           
        //   168: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   171: iload_3         /* pos */
        //   172: iload           limit
        //   174: if_icmpne       192
        //   177: aload_0         /* $this$commonReadShort */
        //   178: aload_2         /* segment */
        //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   182: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   185: aload_2         /* segment */
        //   186: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   189: goto            197
        //   192: aload_2         /* segment */
        //   193: iload_3         /* pos */
        //   194: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   197: iload           s
        //   199: i2s            
        //   200: ireturn        
        //    StackMapTable: 00 04 FC 00 1B 01 FE 00 4B 07 00 9E 01 01 FF 00 58 00 0A 07 00 87 01 07 00 9E 01 01 07 00 A4 01 01 01 01 00 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int commonReadInt(@NotNull final Buffer $this$commonReadInt) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonReadInt */
        //     8: aload_0         /* $this$commonReadInt */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    12: ldc2_w          4
        //    15: lcmp           
        //    16: ifge            27
        //    19: new             Ljava/io/EOFException;
        //    22: dup            
        //    23: invokespecial   java/io/EOFException.<init>:()V
        //    26: athrow         
        //    27: aload_0         /* $this$commonReadInt */
        //    28: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    31: dup            
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    35: astore_2        /* segment */
        //    36: aload_2         /* segment */
        //    37: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    40: istore_3        /* pos */
        //    41: aload_2         /* segment */
        //    42: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    45: istore          limit
        //    47: iload           limit
        //    49: iload_3         /* pos */
        //    50: isub           
        //    51: i2l            
        //    52: ldc2_w          4
        //    55: lcmp           
        //    56: ifge            148
        //    59: aload_0         /* $this$commonReadInt */
        //    60: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    63: istore          5
        //    65: sipush          255
        //    68: istore          other$iv
        //    70: iconst_0       
        //    71: istore          $i$f$and
        //    73: iload           $this$and$iv
        //    75: iload           other$iv
        //    77: iand           
        //    78: bipush          24
        //    80: ishl           
        //    81: aload_0         /* $this$commonReadInt */
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    85: istore          5
        //    87: sipush          255
        //    90: istore          other$iv
        //    92: iconst_0       
        //    93: istore          $i$f$and
        //    95: iload           $this$and$iv
        //    97: iload           other$iv
        //    99: iand           
        //   100: bipush          16
        //   102: ishl           
        //   103: ior            
        //   104: aload_0         /* $this$commonReadInt */
        //   105: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //   108: istore          5
        //   110: sipush          255
        //   113: istore          other$iv
        //   115: iconst_0       
        //   116: istore          $i$f$and
        //   118: iload           $this$and$iv
        //   120: iload           other$iv
        //   122: iand           
        //   123: bipush          8
        //   125: ishl           
        //   126: ior            
        //   127: aload_0         /* $this$commonReadInt */
        //   128: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //   131: istore          5
        //   133: sipush          255
        //   136: istore          other$iv
        //   138: iconst_0       
        //   139: istore          $i$f$and
        //   141: iload           $this$and$iv
        //   143: iload           other$iv
        //   145: iand           
        //   146: ior            
        //   147: ireturn        
        //   148: aload_2         /* segment */
        //   149: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   152: astore          data
        //   154: aload           data
        //   156: iload_3         /* pos */
        //   157: iinc            pos, 1
        //   160: baload         
        //   161: istore          7
        //   163: sipush          255
        //   166: istore          other$iv
        //   168: iconst_0       
        //   169: istore          $i$f$and
        //   171: iload           $this$and$iv
        //   173: iload           other$iv
        //   175: iand           
        //   176: bipush          24
        //   178: ishl           
        //   179: aload           data
        //   181: iload_3         /* pos */
        //   182: iinc            pos, 1
        //   185: baload         
        //   186: istore          7
        //   188: sipush          255
        //   191: istore          other$iv
        //   193: iconst_0       
        //   194: istore          $i$f$and
        //   196: iload           $this$and$iv
        //   198: iload           other$iv
        //   200: iand           
        //   201: bipush          16
        //   203: ishl           
        //   204: ior            
        //   205: aload           data
        //   207: iload_3         /* pos */
        //   208: iinc            pos, 1
        //   211: baload         
        //   212: istore          7
        //   214: sipush          255
        //   217: istore          other$iv
        //   219: iconst_0       
        //   220: istore          $i$f$and
        //   222: iload           $this$and$iv
        //   224: iload           other$iv
        //   226: iand           
        //   227: bipush          8
        //   229: ishl           
        //   230: ior            
        //   231: aload           data
        //   233: iload_3         /* pos */
        //   234: iinc            pos, 1
        //   237: baload         
        //   238: istore          7
        //   240: sipush          255
        //   243: istore          other$iv
        //   245: iconst_0       
        //   246: istore          $i$f$and
        //   248: iload           $this$and$iv
        //   250: iload           other$iv
        //   252: iand           
        //   253: ior            
        //   254: istore          i
        //   256: aload_0         /* $this$commonReadInt */
        //   257: aload_0         /* $this$commonReadInt */
        //   258: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   261: ldc2_w          4
        //   264: lsub           
        //   265: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   268: iload_3         /* pos */
        //   269: iload           limit
        //   271: if_icmpne       289
        //   274: aload_0         /* $this$commonReadInt */
        //   275: aload_2         /* segment */
        //   276: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   279: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   282: aload_2         /* segment */
        //   283: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   286: goto            294
        //   289: aload_2         /* segment */
        //   290: iload_3         /* pos */
        //   291: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   294: iload           i
        //   296: ireturn        
        //    StackMapTable: 00 04 FC 00 1B 01 FE 00 78 07 00 9E 01 01 FF 00 8C 00 0A 07 00 87 01 07 00 9E 01 01 07 00 A4 01 01 01 01 00 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final long commonReadLong(@NotNull final Buffer $this$commonReadLong) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonReadLong */
        //     8: aload_0         /* $this$commonReadLong */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    12: ldc2_w          8
        //    15: lcmp           
        //    16: ifge            27
        //    19: new             Ljava/io/EOFException;
        //    22: dup            
        //    23: invokespecial   java/io/EOFException.<init>:()V
        //    26: athrow         
        //    27: aload_0         /* $this$commonReadLong */
        //    28: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    31: dup            
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    35: astore_2        /* segment */
        //    36: aload_2         /* segment */
        //    37: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    40: istore_3        /* pos */
        //    41: aload_2         /* segment */
        //    42: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    45: istore          limit
        //    47: iload           limit
        //    49: iload_3         /* pos */
        //    50: isub           
        //    51: i2l            
        //    52: ldc2_w          8
        //    55: lcmp           
        //    56: ifge            104
        //    59: aload_0         /* $this$commonReadLong */
        //    60: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readInt:()I
        //    63: istore          5
        //    65: ldc2_w          4294967295
        //    68: lstore          other$iv
        //    70: iconst_0       
        //    71: istore          $i$f$and
        //    73: iload           $this$and$iv
        //    75: i2l            
        //    76: lload           other$iv
        //    78: land           
        //    79: bipush          32
        //    81: lshl           
        //    82: aload_0         /* $this$commonReadLong */
        //    83: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readInt:()I
        //    86: istore          5
        //    88: ldc2_w          4294967295
        //    91: lstore          other$iv
        //    93: iconst_0       
        //    94: istore          $i$f$and
        //    96: iload           $this$and$iv
        //    98: i2l            
        //    99: lload           other$iv
        //   101: land           
        //   102: lor            
        //   103: lreturn        
        //   104: aload_2         /* segment */
        //   105: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   108: astore          data
        //   110: aload           data
        //   112: iload_3         /* pos */
        //   113: iinc            pos, 1
        //   116: baload         
        //   117: istore          8
        //   119: ldc2_w          255
        //   122: lstore          other$iv
        //   124: iconst_0       
        //   125: istore          $i$f$and
        //   127: iload           $this$and$iv
        //   129: i2l            
        //   130: lload           other$iv
        //   132: land           
        //   133: bipush          56
        //   135: lshl           
        //   136: aload           data
        //   138: iload_3         /* pos */
        //   139: iinc            pos, 1
        //   142: baload         
        //   143: istore          8
        //   145: ldc2_w          255
        //   148: lstore          other$iv
        //   150: iconst_0       
        //   151: istore          $i$f$and
        //   153: iload           $this$and$iv
        //   155: i2l            
        //   156: lload           other$iv
        //   158: land           
        //   159: bipush          48
        //   161: lshl           
        //   162: lor            
        //   163: aload           data
        //   165: iload_3         /* pos */
        //   166: iinc            pos, 1
        //   169: baload         
        //   170: istore          8
        //   172: ldc2_w          255
        //   175: lstore          other$iv
        //   177: iconst_0       
        //   178: istore          $i$f$and
        //   180: iload           $this$and$iv
        //   182: i2l            
        //   183: lload           other$iv
        //   185: land           
        //   186: bipush          40
        //   188: lshl           
        //   189: lor            
        //   190: aload           data
        //   192: iload_3         /* pos */
        //   193: iinc            pos, 1
        //   196: baload         
        //   197: istore          8
        //   199: ldc2_w          255
        //   202: lstore          other$iv
        //   204: iconst_0       
        //   205: istore          $i$f$and
        //   207: iload           $this$and$iv
        //   209: i2l            
        //   210: lload           other$iv
        //   212: land           
        //   213: bipush          32
        //   215: lshl           
        //   216: lor            
        //   217: aload           data
        //   219: iload_3         /* pos */
        //   220: iinc            pos, 1
        //   223: baload         
        //   224: istore          8
        //   226: ldc2_w          255
        //   229: lstore          other$iv
        //   231: iconst_0       
        //   232: istore          $i$f$and
        //   234: iload           $this$and$iv
        //   236: i2l            
        //   237: lload           other$iv
        //   239: land           
        //   240: bipush          24
        //   242: lshl           
        //   243: lor            
        //   244: aload           data
        //   246: iload_3         /* pos */
        //   247: iinc            pos, 1
        //   250: baload         
        //   251: istore          8
        //   253: ldc2_w          255
        //   256: lstore          other$iv
        //   258: iconst_0       
        //   259: istore          $i$f$and
        //   261: iload           $this$and$iv
        //   263: i2l            
        //   264: lload           other$iv
        //   266: land           
        //   267: bipush          16
        //   269: lshl           
        //   270: lor            
        //   271: aload           data
        //   273: iload_3         /* pos */
        //   274: iinc            pos, 1
        //   277: baload         
        //   278: istore          8
        //   280: ldc2_w          255
        //   283: lstore          other$iv
        //   285: iconst_0       
        //   286: istore          $i$f$and
        //   288: iload           $this$and$iv
        //   290: i2l            
        //   291: lload           other$iv
        //   293: land           
        //   294: bipush          8
        //   296: lshl           
        //   297: lor            
        //   298: aload           data
        //   300: iload_3         /* pos */
        //   301: iinc            pos, 1
        //   304: baload         
        //   305: istore          8
        //   307: ldc2_w          255
        //   310: lstore          other$iv
        //   312: iconst_0       
        //   313: istore          $i$f$and
        //   315: iload           $this$and$iv
        //   317: i2l            
        //   318: lload           other$iv
        //   320: land           
        //   321: lor            
        //   322: lstore          v
        //   324: aload_0         /* $this$commonReadLong */
        //   325: aload_0         /* $this$commonReadLong */
        //   326: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   329: ldc2_w          8
        //   332: lsub           
        //   333: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   336: iload_3         /* pos */
        //   337: iload           limit
        //   339: if_icmpne       357
        //   342: aload_0         /* $this$commonReadLong */
        //   343: aload_2         /* segment */
        //   344: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   347: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   350: aload_2         /* segment */
        //   351: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   354: goto            362
        //   357: aload_2         /* segment */
        //   358: iload_3         /* pos */
        //   359: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   362: lload           v
        //   364: lreturn        
        //    StackMapTable: 00 04 FC 00 1B 01 FE 00 4C 07 00 9E 01 01 FF 00 FC 00 0A 07 00 87 01 07 00 9E 01 01 07 00 A4 04 01 04 01 00 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final byte commonGet(@NotNull final Buffer $this$commonGet, final long pos) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_3        /* $i$f$commonGet */
        //     8: aload_0         /* $this$commonGet */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    12: lload_1         /* pos */
        //    13: lconst_1       
        //    14: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    17: aload_0         /* $this$commonGet */
        //    18: astore          $this$seek$iv
        //    20: iconst_0       
        //    21: istore          $i$f$seek
        //    23: aload           $this$seek$iv
        //    25: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    28: dup            
        //    29: ifnonnull       67
        //    32: pop            
        //    33: aconst_null    
        //    34: ldc2_w          -1
        //    37: lstore          6
        //    39: astore          s
        //    41: iconst_0       
        //    42: istore          $i$a$-seek--Buffer$commonGet$1
        //    44: aload           s
        //    46: dup            
        //    47: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    50: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    53: aload           s
        //    55: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    58: i2l            
        //    59: lload_1         /* pos */
        //    60: ladd           
        //    61: lload           offset
        //    63: lsub           
        //    64: l2i            
        //    65: baload         
        //    66: ireturn        
        //    67: astore          s$iv
        //    69: aload           $this$seek$iv
        //    71: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    74: lload_1         /* pos */
        //    75: lsub           
        //    76: lload_1         /* pos */
        //    77: lcmp           
        //    78: ifge            160
        //    81: aload           $this$seek$iv
        //    83: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    86: lstore          offset$iv
        //    88: lload           offset$iv
        //    90: lload_1         /* pos */
        //    91: lcmp           
        //    92: ifle            126
        //    95: aload           s$iv
        //    97: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   100: dup            
        //   101: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   104: astore          s$iv
        //   106: lload           offset$iv
        //   108: aload           s$iv
        //   110: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   113: aload           s$iv
        //   115: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   118: isub           
        //   119: i2l            
        //   120: lsub           
        //   121: lstore          offset$iv
        //   123: goto            88
        //   126: aload           s$iv
        //   128: lload           offset$iv
        //   130: lstore          13
        //   132: astore          s
        //   134: iconst_0       
        //   135: istore          $i$a$-seek--Buffer$commonGet$1
        //   137: aload           s
        //   139: dup            
        //   140: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   143: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   146: aload           s
        //   148: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   151: i2l            
        //   152: lload_1         /* pos */
        //   153: ladd           
        //   154: lload           offset
        //   156: lsub           
        //   157: l2i            
        //   158: baload         
        //   159: ireturn        
        //   160: lconst_0       
        //   161: lstore          offset$iv
        //   163: nop            
        //   164: lload           offset$iv
        //   166: aload           s$iv
        //   168: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   171: aload           s$iv
        //   173: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   176: isub           
        //   177: i2l            
        //   178: ladd           
        //   179: lstore          nextOffset$iv
        //   181: lload           nextOffset$iv
        //   183: lload_1         /* pos */
        //   184: lcmp           
        //   185: ifgt            206
        //   188: aload           s$iv
        //   190: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   193: dup            
        //   194: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   197: astore          s$iv
        //   199: lload           nextOffset$iv
        //   201: lstore          offset$iv
        //   203: goto            163
        //   206: aload           s$iv
        //   208: lload           offset$iv
        //   210: lstore          17
        //   212: astore          s
        //   214: iconst_0       
        //   215: istore          $i$a$-seek--Buffer$commonGet$1
        //   217: aload           s
        //   219: dup            
        //   220: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   223: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   226: aload           s
        //   228: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   231: i2l            
        //   232: lload_1         /* pos */
        //   233: ladd           
        //   234: lload           offset
        //   236: lsub           
        //   237: l2i            
        //   238: baload         
        //   239: ireturn        
        //    StackMapTable: 00 06 FF 00 43 00 05 07 00 87 04 01 07 00 87 01 00 01 07 00 9E FF 00 14 00 0B 07 00 87 04 01 07 00 87 01 00 00 00 00 07 00 9E 04 00 00 25 FA 00 21 FC 00 02 04 FF 00 2A 00 0A 07 00 87 04 01 07 00 87 01 04 00 00 07 00 9E 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void commonClear(@NotNull final Buffer $this$commonClear) {
        Intrinsics.checkNotNullParameter($this$commonClear, "<this>");
        final int $i$f$commonClear = 0;
        $this$commonClear.skip($this$commonClear.size());
    }
    
    public static final void commonSkip(@NotNull final Buffer $this$commonSkip, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonSkip, "<this>");
        final int $i$f$commonSkip = 0;
        long byteCount2 = byteCount;
        while (byteCount2 > 0L) {
            final Segment head2 = $this$commonSkip.head;
            if (head2 == null) {
                throw new EOFException();
            }
            final Segment head = head2;
            final int b$iv = head.limit - head.pos;
            final int $i$f$minOf = 0;
            final int toSkip = (int)Math.min(byteCount2, b$iv);
            $this$commonSkip.setSize$okio($this$commonSkip.size() - toSkip);
            byteCount2 -= toSkip;
            head.pos += toSkip;
            if (head.pos != head.limit) {
                continue;
            }
            $this$commonSkip.head = head.pop();
            SegmentPool.recycle(head);
        }
    }
    
    @NotNull
    public static final Buffer commonWrite(@NotNull final Buffer $this$commonWrite, @NotNull final ByteString byteString, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        final int $i$f$commonWrite = 0;
        byteString.write$okio($this$commonWrite, offset, byteCount);
        return $this$commonWrite;
    }
    
    @NotNull
    public static final Buffer commonWriteDecimalLong(@NotNull final Buffer $this$commonWriteDecimalLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteDecimalLong, "<this>");
        final int $i$f$commonWriteDecimalLong = 0;
        long v2 = v;
        if (v2 == 0L) {
            return $this$commonWriteDecimalLong.writeByte(48);
        }
        boolean negative = false;
        if (v2 < 0L) {
            v2 = -v2;
            if (v2 < 0L) {
                return $this$commonWriteDecimalLong.writeUtf8("-9223372036854775808");
            }
            negative = true;
        }
        int width = (v2 < 100000000L) ? ((v2 < 10000L) ? ((v2 < 100L) ? ((v2 < 10L) ? 1 : 2) : ((v2 < 1000L) ? 3 : 4)) : ((v2 < 1000000L) ? ((v2 < 100000L) ? 5 : 6) : ((v2 < 10000000L) ? 7 : 8))) : ((v2 < 1000000000000L) ? ((v2 < 10000000000L) ? ((v2 < 1000000000L) ? 9 : 10) : ((v2 < 100000000000L) ? 11 : 12)) : ((v2 < 1000000000000000L) ? ((v2 < 10000000000000L) ? 13 : ((v2 < 100000000000000L) ? 14 : 15)) : ((v2 < 100000000000000000L) ? ((v2 < 10000000000000000L) ? 16 : 17) : ((v2 < 1000000000000000000L) ? 18 : 19))));
        if (negative) {
            ++width;
        }
        final Segment tail = $this$commonWriteDecimalLong.writableSegment$okio(width);
        final byte[] data = tail.data;
        int pos = tail.limit + width;
        while (v2 != 0L) {
            final int digit = (int)(v2 % 10);
            data[--pos] = getHEX_DIGIT_BYTES()[digit];
            v2 /= 10;
        }
        if (negative) {
            data[--pos] = 45;
        }
        tail.limit += width;
        $this$commonWriteDecimalLong.setSize$okio($this$commonWriteDecimalLong.size() + width);
        return $this$commonWriteDecimalLong;
    }
    
    @NotNull
    public static final Buffer commonWriteHexadecimalUnsignedLong(@NotNull final Buffer $this$commonWriteHexadecimalUnsignedLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteHexadecimalUnsignedLong, "<this>");
        final int $i$f$commonWriteHexadecimalUnsignedLong = 0;
        long v2 = v;
        if (v2 == 0L) {
            return $this$commonWriteHexadecimalUnsignedLong.writeByte(48);
        }
        long x = v2;
        x |= x >>> 1;
        x |= x >>> 2;
        x |= x >>> 4;
        x |= x >>> 8;
        x |= x >>> 16;
        x |= x >>> 32;
        x -= (x >>> 1 & 0x5555555555555555L);
        x = (x >>> 2 & 0x3333333333333333L) + (x & 0x3333333333333333L);
        x = ((x >>> 4) + x & 0xF0F0F0F0F0F0F0FL);
        x += x >>> 8;
        x += x >>> 16;
        x = (x & 0x3FL) + (x >>> 32 & 0x3FL);
        final int width = (int)((x + 3) / 4);
        final Segment tail = $this$commonWriteHexadecimalUnsignedLong.writableSegment$okio(width);
        final byte[] data = tail.data;
        for (int pos = tail.limit + width - 1, start = tail.limit; pos >= start; --pos) {
            data[pos] = getHEX_DIGIT_BYTES()[(int)(v2 & 0xFL)];
            v2 >>>= 4;
        }
        tail.limit += width;
        $this$commonWriteHexadecimalUnsignedLong.setSize$okio($this$commonWriteHexadecimalUnsignedLong.size() + width);
        return $this$commonWriteHexadecimalUnsignedLong;
    }
    
    @NotNull
    public static final Segment commonWritableSegment(@NotNull final Buffer $this$commonWritableSegment, final int minimumCapacity) {
        Intrinsics.checkNotNullParameter($this$commonWritableSegment, "<this>");
        final int $i$f$commonWritableSegment = 0;
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            final int n = 0;
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        if ($this$commonWritableSegment.head == null) {
            final Segment result = SegmentPool.take();
            $this$commonWritableSegment.head = result;
            result.prev = result;
            return result.next = result;
        }
        final Segment head = $this$commonWritableSegment.head;
        Intrinsics.checkNotNull(head);
        final Segment prev;
        Segment tail = prev = head.prev;
        Intrinsics.checkNotNull(prev);
        if (prev.limit + minimumCapacity > 8192 || !tail.owner) {
            tail = tail.push(SegmentPool.take());
        }
        return tail;
    }
    
    @NotNull
    public static final Buffer commonWrite(@NotNull final Buffer $this$commonWrite, @NotNull final byte[] source) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        return $this$commonWrite.write(source, 0, source.length);
    }
    
    @NotNull
    public static final Buffer commonWrite(@NotNull final Buffer $this$commonWrite, @NotNull final byte[] source, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        int offset2 = offset;
        -SegmentedByteString.checkOffsetAndCount(source.length, offset2, byteCount);
        Segment tail;
        int toCopy;
        for (int limit = offset2 + byteCount; offset2 < limit; offset2 += toCopy, tail.limit += toCopy) {
            tail = $this$commonWrite.writableSegment$okio(1);
            toCopy = Math.min(limit - offset2, 8192 - tail.limit);
            ArraysKt___ArraysJvmKt.copyInto(source, tail.data, tail.limit, offset2, offset2 + toCopy);
        }
        $this$commonWrite.setSize$okio($this$commonWrite.size() + byteCount);
        return $this$commonWrite;
    }
    
    @NotNull
    public static final byte[] commonReadByteArray(@NotNull final Buffer $this$commonReadByteArray) {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        final int $i$f$commonReadByteArray = 0;
        return $this$commonReadByteArray.readByteArray($this$commonReadByteArray.size());
    }
    
    @NotNull
    public static final byte[] commonReadByteArray(@NotNull final Buffer $this$commonReadByteArray, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadByteArray, "<this>");
        final int $i$f$commonReadByteArray = 0;
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteArray.size() < byteCount) {
            throw new EOFException();
        }
        final byte[] result = new byte[(int)byteCount];
        $this$commonReadByteArray.readFully(result);
        return result;
    }
    
    public static final int commonRead(@NotNull final Buffer $this$commonRead, @NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonRead = 0;
        return $this$commonRead.read(sink, 0, sink.length);
    }
    
    public static final void commonReadFully(@NotNull final Buffer $this$commonReadFully, @NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadFully = 0;
        int read;
        for (int offset = 0; offset < sink.length; offset += read) {
            read = $this$commonReadFully.read(sink, offset, sink.length - offset);
            if (read == -1) {
                throw new EOFException();
            }
        }
    }
    
    public static final int commonRead(@NotNull final Buffer $this$commonRead, @NotNull final byte[] sink, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonRead = 0;
        -SegmentedByteString.checkOffsetAndCount(sink.length, offset, byteCount);
        final Segment head = $this$commonRead.head;
        if (head == null) {
            return -1;
        }
        final Segment s = head;
        final int toCopy = Math.min(byteCount, s.limit - s.pos);
        ArraysKt___ArraysJvmKt.copyInto(s.data, sink, offset, s.pos, s.pos + toCopy);
        s.pos += toCopy;
        $this$commonRead.setSize$okio($this$commonRead.size() - toCopy);
        if (s.pos == s.limit) {
            $this$commonRead.head = s.pop();
            SegmentPool.recycle(s);
        }
        return toCopy;
    }
    
    public static final long commonReadDecimalLong(@NotNull final Buffer $this$commonReadDecimalLong) {
        Intrinsics.checkNotNullParameter($this$commonReadDecimalLong, "<this>");
        final int $i$f$commonReadDecimalLong = 0;
        if ($this$commonReadDecimalLong.size() == 0L) {
            throw new EOFException();
        }
        long value = 0L;
        int seen = 0;
        boolean negative = false;
        boolean done = false;
        long overflowDigit = -7L;
        do {
            final Segment head = $this$commonReadDecimalLong.head;
            Intrinsics.checkNotNull(head);
            final Segment segment = head;
            final byte[] data = segment.data;
            int pos;
            int limit;
            for (pos = segment.pos, limit = segment.limit; pos < limit; ++pos, ++seen) {
                final byte b = data[pos];
                if (b >= 48 && b <= 57) {
                    final int digit = 48 - b;
                    if (value < -922337203685477580L || (value == -922337203685477580L && digit < overflowDigit)) {
                        final Buffer buffer = new Buffer().writeDecimalLong(value).writeByte((int)b);
                        if (!negative) {
                            buffer.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + buffer.readUtf8());
                    }
                    value *= 10L;
                    value += digit;
                }
                else {
                    if (b != 45 || seen != 0) {
                        done = true;
                        break;
                    }
                    negative = true;
                    --overflowDigit;
                }
            }
            if (pos == limit) {
                $this$commonReadDecimalLong.head = segment.pop();
                SegmentPool.recycle(segment);
            }
            else {
                segment.pos = pos;
            }
        } while (!done && $this$commonReadDecimalLong.head != null);
        $this$commonReadDecimalLong.setSize$okio($this$commonReadDecimalLong.size() - seen);
        final int minimumSeen = negative ? 2 : 1;
        if (seen >= minimumSeen) {
            return negative ? value : (-value);
        }
        if ($this$commonReadDecimalLong.size() == 0L) {
            throw new EOFException();
        }
        final String expected = negative ? "Expected a digit" : "Expected a digit or '-'";
        throw new NumberFormatException(expected + " but was 0x" + -SegmentedByteString.toHexString($this$commonReadDecimalLong.getByte(0L)));
    }
    
    public static final long commonReadHexadecimalUnsignedLong(@NotNull final Buffer $this$commonReadHexadecimalUnsignedLong) {
        Intrinsics.checkNotNullParameter($this$commonReadHexadecimalUnsignedLong, "<this>");
        final int $i$f$commonReadHexadecimalUnsignedLong = 0;
        if ($this$commonReadHexadecimalUnsignedLong.size() == 0L) {
            throw new EOFException();
        }
        long value = 0L;
        int seen = 0;
        boolean done = false;
        do {
            final Segment head = $this$commonReadHexadecimalUnsignedLong.head;
            Intrinsics.checkNotNull(head);
            final Segment segment = head;
            final byte[] data = segment.data;
            int pos;
            int limit;
            for (pos = segment.pos, limit = segment.limit; pos < limit; ++pos, ++seen) {
                int digit = 0;
                final byte b = data[pos];
                if (b >= 48 && b <= 57) {
                    digit = b - 48;
                }
                else if (b >= 97 && b <= 102) {
                    digit = b - 97 + 10;
                }
                else if (b >= 65 && b <= 70) {
                    digit = b - 65 + 10;
                }
                else {
                    if (seen == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + -SegmentedByteString.toHexString(b));
                    }
                    done = true;
                    break;
                }
                if ((value & 0xF000000000000000L) != 0x0L) {
                    final Buffer buffer = new Buffer().writeHexadecimalUnsignedLong(value).writeByte((int)b);
                    throw new NumberFormatException("Number too large: " + buffer.readUtf8());
                }
                value <<= 4;
                value |= digit;
            }
            if (pos == limit) {
                $this$commonReadHexadecimalUnsignedLong.head = segment.pop();
                SegmentPool.recycle(segment);
            }
            else {
                segment.pos = pos;
            }
        } while (!done && $this$commonReadHexadecimalUnsignedLong.head != null);
        $this$commonReadHexadecimalUnsignedLong.setSize$okio($this$commonReadHexadecimalUnsignedLong.size() - seen);
        return value;
    }
    
    @NotNull
    public static final ByteString commonReadByteString(@NotNull final Buffer $this$commonReadByteString) {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        final int $i$f$commonReadByteString = 0;
        return $this$commonReadByteString.readByteString($this$commonReadByteString.size());
    }
    
    @NotNull
    public static final ByteString commonReadByteString(@NotNull final Buffer $this$commonReadByteString, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadByteString, "<this>");
        final int $i$f$commonReadByteString = 0;
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteString.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount >= 4096L) {
            final ByteString it = $this$commonReadByteString.snapshot((int)byteCount);
            final int n2 = 0;
            $this$commonReadByteString.skip(byteCount);
            return it;
        }
        return new ByteString($this$commonReadByteString.readByteArray(byteCount));
    }
    
    public static final int commonSelect(@NotNull final Buffer $this$commonSelect, @NotNull final Options options) {
        Intrinsics.checkNotNullParameter($this$commonSelect, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        final int $i$f$commonSelect = 0;
        final int index = selectPrefix$default($this$commonSelect, options, false, 2, null);
        if (index == -1) {
            return -1;
        }
        final int selectedSize = options.getByteStrings$okio()[index].size();
        $this$commonSelect.skip(selectedSize);
        return index;
    }
    
    public static final void commonReadFully(@NotNull final Buffer $this$commonReadFully, @NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadFully, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadFully = 0;
        if ($this$commonReadFully.size() < byteCount) {
            sink.write($this$commonReadFully, $this$commonReadFully.size());
            throw new EOFException();
        }
        sink.write($this$commonReadFully, byteCount);
    }
    
    public static final long commonReadAll(@NotNull final Buffer $this$commonReadAll, @NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter($this$commonReadAll, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonReadAll = 0;
        final long byteCount = $this$commonReadAll.size();
        if (byteCount > 0L) {
            sink.write($this$commonReadAll, byteCount);
        }
        return byteCount;
    }
    
    @NotNull
    public static final String commonReadUtf8(@NotNull final Buffer $this$commonReadUtf8, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8, "<this>");
        final int $i$f$commonReadUtf8 = 0;
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadUtf8.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0L) {
            return "";
        }
        final Segment head = $this$commonReadUtf8.head;
        Intrinsics.checkNotNull(head);
        final Segment s = head;
        if (s.pos + byteCount > s.limit) {
            return _Utf8Kt.commonToUtf8String$default($this$commonReadUtf8.readByteArray(byteCount), 0, 0, 3, null);
        }
        final String result = _Utf8Kt.commonToUtf8String(s.data, s.pos, s.pos + (int)byteCount);
        s.pos += (int)byteCount;
        $this$commonReadUtf8.setSize$okio($this$commonReadUtf8.size() - byteCount);
        if (s.pos == s.limit) {
            $this$commonReadUtf8.head = s.pop();
            SegmentPool.recycle(s);
        }
        return result;
    }
    
    @Nullable
    public static final String commonReadUtf8Line(@NotNull final Buffer $this$commonReadUtf8Line) {
        Intrinsics.checkNotNullParameter($this$commonReadUtf8Line, "<this>");
        final int $i$f$commonReadUtf8Line = 0;
        final long newline = $this$commonReadUtf8Line.indexOf((byte)10);
        return (newline != -1L) ? readUtf8Line($this$commonReadUtf8Line, newline) : (($this$commonReadUtf8Line.size() != 0L) ? $this$commonReadUtf8Line.readUtf8($this$commonReadUtf8Line.size()) : null);
    }
    
    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull final Buffer $this$commonReadUtf8LineStrict, final long limit) {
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
        //    23: istore          $i$a$-require--Buffer$commonReadUtf8LineStrict$1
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
        //    85: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.indexOf:(BJJ)J
        //    88: lstore          newline
        //    90: lload           newline
        //    92: ldc2_w          -1
        //    95: lcmp           
        //    96: ifeq            106
        //    99: aload_0         /* $this$commonReadUtf8LineStrict */
        //   100: lload           newline
        //   102: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   105: areturn        
        //   106: lload           scanLength
        //   108: aload_0         /* $this$commonReadUtf8LineStrict */
        //   109: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   112: lcmp           
        //   113: ifge            147
        //   116: aload_0         /* $this$commonReadUtf8LineStrict */
        //   117: lload           scanLength
        //   119: lconst_1       
        //   120: lsub           
        //   121: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   124: bipush          13
        //   126: if_icmpne       147
        //   129: aload_0         /* $this$commonReadUtf8LineStrict */
        //   130: lload           scanLength
        //   132: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   135: bipush          10
        //   137: if_icmpne       147
        //   140: aload_0         /* $this$commonReadUtf8LineStrict */
        //   141: lload           scanLength
        //   143: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   146: areturn        
        //   147: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   150: dup            
        //   151: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //   154: astore          data
        //   156: aload_0         /* $this$commonReadUtf8LineStrict */
        //   157: aload           data
        //   159: lconst_0       
        //   160: bipush          32
        //   162: istore          9
        //   164: aload_0         /* $this$commonReadUtf8LineStrict */
        //   165: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   168: lstore          b$iv
        //   170: iconst_0       
        //   171: istore          $i$f$minOf
        //   173: iload           a$iv
        //   175: i2l            
        //   176: lload           b$iv
        //   178: invokestatic    java/lang/Math.min:(JJ)J
        //   181: nop            
        //   182: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   185: pop            
        //   186: new             Ljava/io/EOFException;
        //   189: dup            
        //   190: new             Ljava/lang/StringBuilder;
        //   193: dup            
        //   194: invokespecial   java/lang/StringBuilder.<init>:()V
        //   197: ldc_w           "\\n not found: limit="
        //   200: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   203: nop            
        //   204: aload_0         /* $this$commonReadUtf8LineStrict */
        //   205: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   208: lload_1         /* limit */
        //   209: invokestatic    java/lang/Math.min:(JJ)J
        //   212: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   215: ldc_w           " content="
        //   218: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   221: aload           data
        //   223: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByteString:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   226: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   229: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   232: sipush          8230
        //   235: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   238: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   241: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   244: athrow         
        //    StackMapTable: 00 07 FC 00 12 01 40 01 28 0D 42 04 FD 00 1C 04 04 28
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int commonReadUtf8CodePoint(@NotNull final Buffer $this$commonReadUtf8CodePoint) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonReadUtf8CodePoint */
        //     8: aload_0         /* $this$commonReadUtf8CodePoint */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    12: lconst_0       
        //    13: lcmp           
        //    14: ifne            25
        //    17: new             Ljava/io/EOFException;
        //    20: dup            
        //    21: invokespecial   java/io/EOFException.<init>:()V
        //    24: athrow         
        //    25: aload_0         /* $this$commonReadUtf8CodePoint */
        //    26: lconst_0       
        //    27: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //    30: istore_2        /* b0 */
        //    31: iconst_0       
        //    32: istore_3        /* codePoint */
        //    33: iconst_0       
        //    34: istore          byteCount
        //    36: iconst_0       
        //    37: istore          min
        //    39: nop            
        //    40: iload_2         /* b0 */
        //    41: istore          6
        //    43: sipush          128
        //    46: istore          other$iv
        //    48: iconst_0       
        //    49: istore          $i$f$and
        //    51: iload           $this$and$iv
        //    53: iload           other$iv
        //    55: iand           
        //    56: ifne            84
        //    59: iload_2         /* b0 */
        //    60: istore          6
        //    62: bipush          127
        //    64: istore          other$iv
        //    66: iconst_0       
        //    67: istore          $i$f$and
        //    69: iload           $this$and$iv
        //    71: iload           other$iv
        //    73: iand           
        //    74: istore_3        /* codePoint */
        //    75: iconst_1       
        //    76: istore          byteCount
        //    78: iconst_0       
        //    79: istore          min
        //    81: goto            240
        //    84: iload_2         /* b0 */
        //    85: istore          6
        //    87: sipush          224
        //    90: istore          other$iv
        //    92: iconst_0       
        //    93: istore          $i$f$and
        //    95: iload           $this$and$iv
        //    97: iload           other$iv
        //    99: iand           
        //   100: sipush          192
        //   103: if_icmpne       133
        //   106: iload_2         /* b0 */
        //   107: istore          6
        //   109: bipush          31
        //   111: istore          other$iv
        //   113: iconst_0       
        //   114: istore          $i$f$and
        //   116: iload           $this$and$iv
        //   118: iload           other$iv
        //   120: iand           
        //   121: istore_3        /* codePoint */
        //   122: iconst_2       
        //   123: istore          byteCount
        //   125: sipush          128
        //   128: istore          min
        //   130: goto            240
        //   133: iload_2         /* b0 */
        //   134: istore          6
        //   136: sipush          240
        //   139: istore          other$iv
        //   141: iconst_0       
        //   142: istore          $i$f$and
        //   144: iload           $this$and$iv
        //   146: iload           other$iv
        //   148: iand           
        //   149: sipush          224
        //   152: if_icmpne       182
        //   155: iload_2         /* b0 */
        //   156: istore          6
        //   158: bipush          15
        //   160: istore          other$iv
        //   162: iconst_0       
        //   163: istore          $i$f$and
        //   165: iload           $this$and$iv
        //   167: iload           other$iv
        //   169: iand           
        //   170: istore_3        /* codePoint */
        //   171: iconst_3       
        //   172: istore          byteCount
        //   174: sipush          2048
        //   177: istore          min
        //   179: goto            240
        //   182: iload_2         /* b0 */
        //   183: istore          6
        //   185: sipush          248
        //   188: istore          other$iv
        //   190: iconst_0       
        //   191: istore          $i$f$and
        //   193: iload           $this$and$iv
        //   195: iload           other$iv
        //   197: iand           
        //   198: sipush          240
        //   201: if_icmpne       231
        //   204: iload_2         /* b0 */
        //   205: istore          6
        //   207: bipush          7
        //   209: istore          other$iv
        //   211: iconst_0       
        //   212: istore          $i$f$and
        //   214: iload           $this$and$iv
        //   216: iload           other$iv
        //   218: iand           
        //   219: istore_3        /* codePoint */
        //   220: iconst_4       
        //   221: istore          byteCount
        //   223: ldc_w           65536
        //   226: istore          min
        //   228: goto            240
        //   231: aload_0         /* $this$commonReadUtf8CodePoint */
        //   232: lconst_1       
        //   233: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   236: ldc_w           65533
        //   239: ireturn        
        //   240: aload_0         /* $this$commonReadUtf8CodePoint */
        //   241: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   244: iload           byteCount
        //   246: i2l            
        //   247: lcmp           
        //   248: ifge            311
        //   251: new             Ljava/io/EOFException;
        //   254: dup            
        //   255: new             Ljava/lang/StringBuilder;
        //   258: dup            
        //   259: invokespecial   java/lang/StringBuilder.<init>:()V
        //   262: ldc_w           "size < "
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: iload           byteCount
        //   270: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   273: ldc_w           ": "
        //   276: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   279: aload_0         /* $this$commonReadUtf8CodePoint */
        //   280: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   283: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   286: ldc_w           " (to read code point prefixed 0x"
        //   289: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   292: iload_2         /* b0 */
        //   293: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.toHexString:(B)Ljava/lang/String;
        //   296: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   299: bipush          41
        //   301: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   304: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   307: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   310: athrow         
        //   311: iconst_1       
        //   312: istore          i
        //   314: iload           i
        //   316: iload           byteCount
        //   318: if_icmpge       397
        //   321: aload_0         /* $this$commonReadUtf8CodePoint */
        //   322: iload           i
        //   324: i2l            
        //   325: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   328: istore          b
        //   330: iload           b
        //   332: istore          8
        //   334: sipush          192
        //   337: istore          other$iv
        //   339: iconst_0       
        //   340: istore          $i$f$and
        //   342: iload           $this$and$iv
        //   344: iload           other$iv
        //   346: iand           
        //   347: sipush          128
        //   350: if_icmpne       380
        //   353: iload_3         /* codePoint */
        //   354: bipush          6
        //   356: ishl           
        //   357: istore_3        /* codePoint */
        //   358: iload_3         /* codePoint */
        //   359: iload           b
        //   361: istore          8
        //   363: bipush          63
        //   365: istore          other$iv
        //   367: iconst_0       
        //   368: istore          $i$f$and
        //   370: iload           $this$and$iv
        //   372: iload           other$iv
        //   374: iand           
        //   375: ior            
        //   376: istore_3        /* codePoint */
        //   377: goto            391
        //   380: aload_0         /* $this$commonReadUtf8CodePoint */
        //   381: iload           i
        //   383: i2l            
        //   384: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   387: ldc_w           65533
        //   390: ireturn        
        //   391: iinc            i, 1
        //   394: goto            314
        //   397: aload_0         /* $this$commonReadUtf8CodePoint */
        //   398: iload           byteCount
        //   400: i2l            
        //   401: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   404: nop            
        //   405: iload_3         /* codePoint */
        //   406: ldc_w           1114111
        //   409: if_icmple       418
        //   412: ldc_w           65533
        //   415: goto            463
        //   418: ldc_w           55296
        //   421: iload_3         /* codePoint */
        //   422: if_icmpgt       440
        //   425: iload_3         /* codePoint */
        //   426: ldc_w           57344
        //   429: if_icmpge       436
        //   432: iconst_1       
        //   433: goto            441
        //   436: iconst_0       
        //   437: goto            441
        //   440: iconst_0       
        //   441: ifeq            450
        //   444: ldc_w           65533
        //   447: goto            463
        //   450: iload_3         /* codePoint */
        //   451: iload           min
        //   453: if_icmpge       462
        //   456: ldc_w           65533
        //   459: goto            463
        //   462: iload_3         /* codePoint */
        //   463: ireturn        
        //    StackMapTable: 00 12 FC 00 19 01 FF 00 3A 00 09 07 00 87 01 01 01 01 01 01 01 01 00 00 30 30 30 08 FB 00 46 02 FD 00 41 01 01 0A F9 00 05 14 11 03 40 01 08 0B 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Buffer commonWriteUtf8(@NotNull final Buffer $this$commonWriteUtf8, @NotNull final String string, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        final int $i$f$commonWriteUtf8 = 0;
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        int i = beginIndex;
        while (i < endIndex) {
            int c = string.charAt(i);
            if (c < 128) {
                final Segment tail = $this$commonWriteUtf8.writableSegment$okio(1);
                final byte[] data = tail.data;
                final int segmentOffset = tail.limit - i;
                final int runLimit = Math.min(endIndex, 8192 - segmentOffset);
                data[segmentOffset + i++] = (byte)c;
                while (i < runLimit) {
                    c = string.charAt(i);
                    if (c >= 128) {
                        break;
                    }
                    data[segmentOffset + i++] = (byte)c;
                }
                final int runSize = i + segmentOffset - tail.limit;
                tail.limit += runSize;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + runSize);
            }
            else if (c < 2048) {
                final Segment tail = $this$commonWriteUtf8.writableSegment$okio(2);
                tail.data[tail.limit] = (byte)(c >> 6 | 0xC0);
                tail.data[tail.limit + 1] = (byte)((c & 0x3F) | 0x80);
                tail.limit += 2;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 2L);
                ++i;
            }
            else if (c < 55296 || c > 57343) {
                final Segment tail = $this$commonWriteUtf8.writableSegment$okio(3);
                tail.data[tail.limit] = (byte)(c >> 12 | 0xE0);
                tail.data[tail.limit + 1] = (byte)((c >> 6 & 0x3F) | 0x80);
                tail.data[tail.limit + 2] = (byte)((c & 0x3F) | 0x80);
                tail.limit += 3;
                $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 3L);
                ++i;
            }
            else {
                final int low = (i + 1 < endIndex) ? string.charAt(i + 1) : '\0';
                if (c > 56319 || 56320 > low || low >= 57344) {
                    $this$commonWriteUtf8.writeByte(63);
                    ++i;
                }
                else {
                    final int codePoint = 65536 + ((c & 0x3FF) << 10 | (low & 0x3FF));
                    final Segment tail2 = $this$commonWriteUtf8.writableSegment$okio(4);
                    tail2.data[tail2.limit] = (byte)(codePoint >> 18 | 0xF0);
                    tail2.data[tail2.limit + 1] = (byte)((codePoint >> 12 & 0x3F) | 0x80);
                    tail2.data[tail2.limit + 2] = (byte)((codePoint >> 6 & 0x3F) | 0x80);
                    tail2.data[tail2.limit + 3] = (byte)((codePoint & 0x3F) | 0x80);
                    tail2.limit += 4;
                    $this$commonWriteUtf8.setSize$okio($this$commonWriteUtf8.size() + 4L);
                    i += 2;
                }
            }
        }
        return $this$commonWriteUtf8;
    }
    
    @NotNull
    public static final Buffer commonWriteUtf8CodePoint(@NotNull final Buffer $this$commonWriteUtf8CodePoint, final int codePoint) {
        Intrinsics.checkNotNullParameter($this$commonWriteUtf8CodePoint, "<this>");
        final int $i$f$commonWriteUtf8CodePoint = 0;
        if (codePoint < 128) {
            $this$commonWriteUtf8CodePoint.writeByte(codePoint);
        }
        else if (codePoint < 2048) {
            final Segment tail = $this$commonWriteUtf8CodePoint.writableSegment$okio(2);
            tail.data[tail.limit] = (byte)(codePoint >> 6 | 0xC0);
            tail.data[tail.limit + 1] = (byte)((codePoint & 0x3F) | 0x80);
            tail.limit += 2;
            $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 2L);
        }
        else if (55296 <= codePoint && codePoint < 57344) {
            $this$commonWriteUtf8CodePoint.writeByte(63);
        }
        else if (codePoint < 65536) {
            final Segment tail = $this$commonWriteUtf8CodePoint.writableSegment$okio(3);
            tail.data[tail.limit] = (byte)(codePoint >> 12 | 0xE0);
            tail.data[tail.limit + 1] = (byte)((codePoint >> 6 & 0x3F) | 0x80);
            tail.data[tail.limit + 2] = (byte)((codePoint & 0x3F) | 0x80);
            tail.limit += 3;
            $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 3L);
        }
        else {
            if (codePoint > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + -SegmentedByteString.toHexString(codePoint));
            }
            final Segment tail = $this$commonWriteUtf8CodePoint.writableSegment$okio(4);
            tail.data[tail.limit] = (byte)(codePoint >> 18 | 0xF0);
            tail.data[tail.limit + 1] = (byte)((codePoint >> 12 & 0x3F) | 0x80);
            tail.data[tail.limit + 2] = (byte)((codePoint >> 6 & 0x3F) | 0x80);
            tail.data[tail.limit + 3] = (byte)((codePoint & 0x3F) | 0x80);
            tail.limit += 4;
            $this$commonWriteUtf8CodePoint.setSize$okio($this$commonWriteUtf8CodePoint.size() + 4L);
        }
        return $this$commonWriteUtf8CodePoint;
    }
    
    public static final long commonWriteAll(@NotNull final Buffer $this$commonWriteAll, @NotNull final Source source) {
        Intrinsics.checkNotNullParameter($this$commonWriteAll, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWriteAll = 0;
        long totalBytesRead = 0L;
        while (true) {
            final long readCount = source.read($this$commonWriteAll, 8192L);
            if (readCount == -1L) {
                break;
            }
            totalBytesRead += readCount;
        }
        return totalBytesRead;
    }
    
    @NotNull
    public static final Buffer commonWrite(@NotNull final Buffer $this$commonWrite, @NotNull final Source source, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        long read;
        for (long byteCount2 = byteCount; byteCount2 > 0L; byteCount2 -= read) {
            read = source.read($this$commonWrite, byteCount2);
            if (read == -1L) {
                throw new EOFException();
            }
        }
        return $this$commonWrite;
    }
    
    @NotNull
    public static final Buffer commonWriteByte(@NotNull final Buffer $this$commonWriteByte, final int b) {
        Intrinsics.checkNotNullParameter($this$commonWriteByte, "<this>");
        final int $i$f$commonWriteByte = 0;
        final Segment tail = $this$commonWriteByte.writableSegment$okio(1);
        tail.data[tail.limit++] = (byte)b;
        $this$commonWriteByte.setSize$okio($this$commonWriteByte.size() + 1L);
        return $this$commonWriteByte;
    }
    
    @NotNull
    public static final Buffer commonWriteShort(@NotNull final Buffer $this$commonWriteShort, final int s) {
        Intrinsics.checkNotNullParameter($this$commonWriteShort, "<this>");
        final int $i$f$commonWriteShort = 0;
        final Segment tail = $this$commonWriteShort.writableSegment$okio(2);
        final byte[] data = tail.data;
        int limit = tail.limit;
        data[limit++] = (byte)(s >>> 8 & 0xFF);
        data[limit++] = (byte)(s & 0xFF);
        tail.limit = limit;
        $this$commonWriteShort.setSize$okio($this$commonWriteShort.size() + 2L);
        return $this$commonWriteShort;
    }
    
    @NotNull
    public static final Buffer commonWriteInt(@NotNull final Buffer $this$commonWriteInt, final int i) {
        Intrinsics.checkNotNullParameter($this$commonWriteInt, "<this>");
        final int $i$f$commonWriteInt = 0;
        final Segment tail = $this$commonWriteInt.writableSegment$okio(4);
        final byte[] data = tail.data;
        int limit = tail.limit;
        data[limit++] = (byte)(i >>> 24 & 0xFF);
        data[limit++] = (byte)(i >>> 16 & 0xFF);
        data[limit++] = (byte)(i >>> 8 & 0xFF);
        data[limit++] = (byte)(i & 0xFF);
        tail.limit = limit;
        $this$commonWriteInt.setSize$okio($this$commonWriteInt.size() + 4L);
        return $this$commonWriteInt;
    }
    
    @NotNull
    public static final Buffer commonWriteLong(@NotNull final Buffer $this$commonWriteLong, final long v) {
        Intrinsics.checkNotNullParameter($this$commonWriteLong, "<this>");
        final int $i$f$commonWriteLong = 0;
        final Segment tail = $this$commonWriteLong.writableSegment$okio(8);
        final byte[] data = tail.data;
        int limit = tail.limit;
        data[limit++] = (byte)(v >>> 56 & 0xFFL);
        data[limit++] = (byte)(v >>> 48 & 0xFFL);
        data[limit++] = (byte)(v >>> 40 & 0xFFL);
        data[limit++] = (byte)(v >>> 32 & 0xFFL);
        data[limit++] = (byte)(v >>> 24 & 0xFFL);
        data[limit++] = (byte)(v >>> 16 & 0xFFL);
        data[limit++] = (byte)(v >>> 8 & 0xFFL);
        data[limit++] = (byte)(v & 0xFFL);
        tail.limit = limit;
        $this$commonWriteLong.setSize$okio($this$commonWriteLong.size() + 8L);
        return $this$commonWriteLong;
    }
    
    public static final void commonWrite(@NotNull final Buffer $this$commonWrite, @NotNull final Buffer source, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        final int $i$f$commonWrite = 0;
        long byteCount2 = byteCount;
        if (source == $this$commonWrite) {
            final int n = 0;
            throw new IllegalArgumentException("source == this".toString());
        }
        -SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount2);
        while (byteCount2 > 0L) {
            final long n2 = byteCount2;
            final Segment head = source.head;
            Intrinsics.checkNotNull(head);
            final int limit = head.limit;
            final Segment head2 = source.head;
            Intrinsics.checkNotNull(head2);
            if (n2 < limit - head2.pos) {
                Segment prev;
                if ($this$commonWrite.head != null) {
                    final Segment head3 = $this$commonWrite.head;
                    Intrinsics.checkNotNull(head3);
                    prev = head3.prev;
                }
                else {
                    prev = null;
                }
                final Segment tail = prev;
                if (tail != null && tail.owner && byteCount2 + tail.limit - (tail.shared ? 0 : tail.pos) <= 8192L) {
                    final Segment head4 = source.head;
                    Intrinsics.checkNotNull(head4);
                    head4.writeTo(tail, (int)byteCount2);
                    source.setSize$okio(source.size() - byteCount2);
                    $this$commonWrite.setSize$okio($this$commonWrite.size() + byteCount2);
                    return;
                }
                final Segment head5 = source.head;
                Intrinsics.checkNotNull(head5);
                source.head = head5.split((int)byteCount2);
            }
            final Segment head6;
            final Segment segmentToMove = head6 = source.head;
            Intrinsics.checkNotNull(head6);
            final long movedByteCount = head6.limit - segmentToMove.pos;
            source.head = segmentToMove.pop();
            if ($this$commonWrite.head == null) {
                $this$commonWrite.head = segmentToMove;
                segmentToMove.prev = segmentToMove;
                segmentToMove.next = segmentToMove.prev;
            }
            else {
                final Segment head7 = $this$commonWrite.head;
                Intrinsics.checkNotNull(head7);
                final Segment prev2;
                Segment tail2 = prev2 = head7.prev;
                Intrinsics.checkNotNull(prev2);
                tail2 = prev2.push(segmentToMove);
                tail2.compact();
            }
            source.setSize$okio(source.size() - movedByteCount);
            $this$commonWrite.setSize$okio($this$commonWrite.size() + movedByteCount);
            byteCount2 -= movedByteCount;
        }
    }
    
    public static final long commonRead(@NotNull final Buffer $this$commonRead, @NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRead, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final int $i$f$commonRead = 0;
        long byteCount2 = 0L;
        byteCount2 = byteCount;
        if (byteCount2 < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount2).toString());
        }
        if ($this$commonRead.size() == 0L) {
            return -1L;
        }
        if (byteCount2 > $this$commonRead.size()) {
            byteCount2 = $this$commonRead.size();
        }
        sink.write($this$commonRead, byteCount2);
        return byteCount2;
    }
    
    public static final long commonIndexOf(@NotNull final Buffer $this$commonIndexOf, final byte b, final long fromIndex, final long toIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore          $i$f$commonIndexOf
        //     9: lconst_0       
        //    10: lstore          fromIndex
        //    12: lload_2         /* fromIndex */
        //    13: lstore          fromIndex
        //    15: lconst_0       
        //    16: lstore          toIndex
        //    18: lload           toIndex
        //    20: lstore          toIndex
        //    22: lconst_0       
        //    23: lload           fromIndex
        //    25: lcmp           
        //    26: ifgt            45
        //    29: lload           fromIndex
        //    31: lload           toIndex
        //    33: lcmp           
        //    34: ifgt            41
        //    37: iconst_1       
        //    38: goto            46
        //    41: iconst_0       
        //    42: goto            46
        //    45: iconst_0       
        //    46: ifne            112
        //    49: iconst_0       
        //    50: istore          $i$a$-require--Buffer$commonIndexOf$1
        //    52: new             Ljava/lang/StringBuilder;
        //    55: dup            
        //    56: invokespecial   java/lang/StringBuilder.<init>:()V
        //    59: ldc_w           "size="
        //    62: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    65: aload_0         /* $this$commonIndexOf */
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    69: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    72: ldc_w           " fromIndex="
        //    75: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    78: lload           fromIndex
        //    80: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    83: ldc_w           " toIndex="
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: lload           toIndex
        //    91: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    94: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    97: astore          null
        //    99: new             Ljava/lang/IllegalArgumentException;
        //   102: dup            
        //   103: aload           8
        //   105: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   108: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   111: athrow         
        //   112: lload           toIndex
        //   114: aload_0         /* $this$commonIndexOf */
        //   115: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   118: lcmp           
        //   119: ifle            128
        //   122: aload_0         /* $this$commonIndexOf */
        //   123: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   126: lstore          toIndex
        //   128: lload           fromIndex
        //   130: lload           toIndex
        //   132: lcmp           
        //   133: ifne            140
        //   136: ldc2_w          -1
        //   139: lreturn        
        //   140: aload_0         /* $this$commonIndexOf */
        //   141: astore          7
        //   143: lload           fromIndex
        //   145: lstore          fromIndex$iv
        //   147: iconst_0       
        //   148: istore          $i$f$seek
        //   150: aload           $this$seek$iv
        //   152: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   155: dup            
        //   156: ifnonnull       175
        //   159: pop            
        //   160: aconst_null    
        //   161: ldc2_w          -1
        //   164: lstore          11
        //   166: astore          s
        //   168: iconst_0       
        //   169: istore          $i$a$-seek--Buffer$commonIndexOf$2
        //   171: ldc2_w          -1
        //   174: lreturn        
        //   175: astore          s$iv
        //   177: aload           $this$seek$iv
        //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   182: lload           fromIndex$iv
        //   184: lsub           
        //   185: lload           fromIndex$iv
        //   187: lcmp           
        //   188: ifge            393
        //   191: aload           $this$seek$iv
        //   193: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   196: lstore          offset$iv
        //   198: lload           offset$iv
        //   200: lload           fromIndex$iv
        //   202: lcmp           
        //   203: ifle            237
        //   206: aload           s$iv
        //   208: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   211: dup            
        //   212: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   215: astore          s$iv
        //   217: lload           offset$iv
        //   219: aload           s$iv
        //   221: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   224: aload           s$iv
        //   226: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   229: isub           
        //   230: i2l            
        //   231: lsub           
        //   232: lstore          offset$iv
        //   234: goto            198
        //   237: aload           s$iv
        //   239: lload           offset$iv
        //   241: lstore          11
        //   243: astore          s
        //   245: iconst_0       
        //   246: istore          $i$a$-seek--Buffer$commonIndexOf$2
        //   248: aload           s
        //   250: dup            
        //   251: ifnonnull       259
        //   254: pop            
        //   255: ldc2_w          -1
        //   258: lreturn        
        //   259: astore          s
        //   261: lload           offset
        //   263: lstore          offset
        //   265: lload           offset
        //   267: lload           toIndex
        //   269: lcmp           
        //   270: ifge            389
        //   273: aload           s
        //   275: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   278: astore          data
        //   280: aload           s
        //   282: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   285: i2l            
        //   286: aload           s
        //   288: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   291: i2l            
        //   292: lload           toIndex
        //   294: ladd           
        //   295: lload           offset
        //   297: lsub           
        //   298: invokestatic    java/lang/Math.min:(JJ)J
        //   301: l2i            
        //   302: istore          limit
        //   304: aload           s
        //   306: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   309: i2l            
        //   310: lload           fromIndex
        //   312: ladd           
        //   313: lload           offset
        //   315: lsub           
        //   316: l2i            
        //   317: istore          pos
        //   319: iload           pos
        //   321: iload           limit
        //   323: if_icmpge       354
        //   326: aload           data
        //   328: iload           pos
        //   330: baload         
        //   331: iload_1         /* b */
        //   332: if_icmpne       348
        //   335: iload           pos
        //   337: aload           s
        //   339: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   342: isub           
        //   343: i2l            
        //   344: lload           offset
        //   346: ladd           
        //   347: lreturn        
        //   348: iinc            pos, 1
        //   351: goto            319
        //   354: lload           offset
        //   356: aload           s
        //   358: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   361: aload           s
        //   363: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   366: isub           
        //   367: i2l            
        //   368: ladd           
        //   369: lstore          offset
        //   371: lload           offset
        //   373: lstore          fromIndex
        //   375: aload           s
        //   377: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   380: dup            
        //   381: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   384: astore          s
        //   386: goto            265
        //   389: ldc2_w          -1
        //   392: lreturn        
        //   393: lconst_0       
        //   394: lstore          offset$iv
        //   396: nop            
        //   397: lload           offset$iv
        //   399: aload           s$iv
        //   401: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   404: aload           s$iv
        //   406: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   409: isub           
        //   410: i2l            
        //   411: ladd           
        //   412: lstore          nextOffset$iv
        //   414: lload           nextOffset$iv
        //   416: lload           fromIndex$iv
        //   418: lcmp           
        //   419: ifgt            440
        //   422: aload           s$iv
        //   424: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   427: dup            
        //   428: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   431: astore          s$iv
        //   433: lload           nextOffset$iv
        //   435: lstore          offset$iv
        //   437: goto            396
        //   440: aload           s$iv
        //   442: lload           offset$iv
        //   444: lstore          26
        //   446: astore          s
        //   448: iconst_0       
        //   449: istore          $i$a$-seek--Buffer$commonIndexOf$2
        //   451: aload           s
        //   453: dup            
        //   454: ifnonnull       462
        //   457: pop            
        //   458: ldc2_w          -1
        //   461: lreturn        
        //   462: astore          s
        //   464: lload           offset
        //   466: lstore          offset
        //   468: lload           offset
        //   470: lload           toIndex
        //   472: lcmp           
        //   473: ifge            592
        //   476: aload           s
        //   478: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   481: astore          data
        //   483: aload           s
        //   485: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   488: i2l            
        //   489: aload           s
        //   491: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   494: i2l            
        //   495: lload           toIndex
        //   497: ladd           
        //   498: lload           offset
        //   500: lsub           
        //   501: invokestatic    java/lang/Math.min:(JJ)J
        //   504: l2i            
        //   505: istore          limit
        //   507: aload           s
        //   509: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   512: i2l            
        //   513: lload           fromIndex
        //   515: ladd           
        //   516: lload           offset
        //   518: lsub           
        //   519: l2i            
        //   520: istore          pos
        //   522: iload           pos
        //   524: iload           limit
        //   526: if_icmpge       557
        //   529: aload           data
        //   531: iload           pos
        //   533: baload         
        //   534: iload_1         /* b */
        //   535: if_icmpne       551
        //   538: iload           pos
        //   540: aload           s
        //   542: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   545: isub           
        //   546: i2l            
        //   547: lload           offset
        //   549: ladd           
        //   550: lreturn        
        //   551: iinc            pos, 1
        //   554: goto            522
        //   557: lload           offset
        //   559: aload           s
        //   561: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   564: aload           s
        //   566: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   569: isub           
        //   570: i2l            
        //   571: ladd           
        //   572: lstore          offset
        //   574: lload           offset
        //   576: lstore          fromIndex
        //   578: aload           s
        //   580: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   583: dup            
        //   584: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   587: astore          s
        //   589: goto            468
        //   592: ldc2_w          -1
        //   595: lreturn        
        //    StackMapTable: 00 18 FF 00 29 00 23 07 00 87 01 04 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 03 40 01 FB 00 41 0F 0B FF 00 22 00 22 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 01 07 00 9E FF 00 16 00 21 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 26 FF 00 15 00 20 07 00 87 01 04 04 01 07 00 87 04 01 04 07 00 9E 01 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 01 07 00 9E FF 00 05 00 1F 07 00 87 01 04 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 35 00 1F 07 00 87 01 04 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 01 01 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 1C 05 FF 00 22 00 1F 07 00 87 01 04 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 03 00 22 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 02 00 21 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 2B 00 20 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 15 00 1F 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 00 00 00 00 00 04 04 00 01 07 00 9E FF 00 05 00 1E 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 04 00 00 FF 00 35 00 1E 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 01 04 04 00 00 1C 05 FF 00 22 00 1E 07 00 87 01 04 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final long commonIndexOf(@NotNull final Buffer $this$commonIndexOf, @NotNull final ByteString bytes, final long fromIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* bytes */
        //     7: ldc             "bytes"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$commonIndexOf
        //    15: lconst_0       
        //    16: lstore          fromIndex
        //    18: lload_2         /* fromIndex */
        //    19: lstore          fromIndex
        //    21: aload_1         /* bytes */
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    25: ifle            32
        //    28: iconst_1       
        //    29: goto            33
        //    32: iconst_0       
        //    33: ifne            57
        //    36: iconst_0       
        //    37: istore          $i$a$-require--Buffer$commonIndexOf$3
        //    39: ldc_w           "bytes is empty"
        //    42: astore          null
        //    44: new             Ljava/lang/IllegalArgumentException;
        //    47: dup            
        //    48: aload           6
        //    50: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    53: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    56: athrow         
        //    57: lload           fromIndex
        //    59: lconst_0       
        //    60: lcmp           
        //    61: iflt            68
        //    64: iconst_1       
        //    65: goto            69
        //    68: iconst_0       
        //    69: ifne            111
        //    72: iconst_0       
        //    73: istore          $i$a$-require--Buffer$commonIndexOf$4
        //    75: new             Ljava/lang/StringBuilder;
        //    78: dup            
        //    79: invokespecial   java/lang/StringBuilder.<init>:()V
        //    82: ldc_w           "fromIndex < 0: "
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: lload           fromIndex
        //    90: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    93: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    96: astore          null
        //    98: new             Ljava/lang/IllegalArgumentException;
        //   101: dup            
        //   102: aload           6
        //   104: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   107: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   110: athrow         
        //   111: aload_0         /* $this$commonIndexOf */
        //   112: astore          5
        //   114: lload           fromIndex
        //   116: lstore          fromIndex$iv
        //   118: iconst_0       
        //   119: istore          $i$f$seek
        //   121: aload           $this$seek$iv
        //   123: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   126: dup            
        //   127: ifnonnull       146
        //   130: pop            
        //   131: aconst_null    
        //   132: ldc2_w          -1
        //   135: lstore          9
        //   137: astore          s
        //   139: iconst_0       
        //   140: istore          $i$a$-seek--Buffer$commonIndexOf$5
        //   142: ldc2_w          -1
        //   145: lreturn        
        //   146: astore          s$iv
        //   148: aload           $this$seek$iv
        //   150: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   153: lload           fromIndex$iv
        //   155: lsub           
        //   156: lload           fromIndex$iv
        //   158: lcmp           
        //   159: ifge            424
        //   162: aload           $this$seek$iv
        //   164: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   167: lstore          offset$iv
        //   169: lload           offset$iv
        //   171: lload           fromIndex$iv
        //   173: lcmp           
        //   174: ifle            208
        //   177: aload           s$iv
        //   179: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   182: dup            
        //   183: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   186: astore          s$iv
        //   188: lload           offset$iv
        //   190: aload           s$iv
        //   192: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   195: aload           s$iv
        //   197: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   200: isub           
        //   201: i2l            
        //   202: lsub           
        //   203: lstore          offset$iv
        //   205: goto            169
        //   208: aload           s$iv
        //   210: lload           offset$iv
        //   212: lstore          9
        //   214: astore          s
        //   216: iconst_0       
        //   217: istore          $i$a$-seek--Buffer$commonIndexOf$5
        //   219: aload           s
        //   221: dup            
        //   222: ifnonnull       230
        //   225: pop            
        //   226: ldc2_w          -1
        //   229: lreturn        
        //   230: astore          s
        //   232: lload           offset
        //   234: lstore          offset
        //   236: aload_1         /* bytes */
        //   237: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   240: astore          targetByteArray
        //   242: aload           targetByteArray
        //   244: iconst_0       
        //   245: baload         
        //   246: istore          b0
        //   248: aload_1         /* bytes */
        //   249: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   252: istore          bytesSize
        //   254: aload_0         /* $this$commonIndexOf */
        //   255: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   258: iload           bytesSize
        //   260: i2l            
        //   261: lsub           
        //   262: lconst_1       
        //   263: ladd           
        //   264: lstore          resultLimit
        //   266: lload           offset
        //   268: lload           resultLimit
        //   270: lcmp           
        //   271: ifge            420
        //   274: aload           s
        //   276: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   279: astore          data
        //   281: aload           s
        //   283: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   286: istore          22
        //   288: aload           s
        //   290: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   293: i2l            
        //   294: lload           resultLimit
        //   296: ladd           
        //   297: lload           offset
        //   299: lsub           
        //   300: lstore          b$iv
        //   302: iconst_0       
        //   303: istore          $i$f$minOf
        //   305: iload           a$iv
        //   307: i2l            
        //   308: lload           b$iv
        //   310: invokestatic    java/lang/Math.min:(JJ)J
        //   313: nop            
        //   314: l2i            
        //   315: istore          segmentLimit
        //   317: aload           s
        //   319: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   322: i2l            
        //   323: lload           fromIndex
        //   325: ladd           
        //   326: lload           offset
        //   328: lsub           
        //   329: l2i            
        //   330: istore          pos
        //   332: iload           pos
        //   334: iload           segmentLimit
        //   336: if_icmpge       385
        //   339: aload           data
        //   341: iload           pos
        //   343: baload         
        //   344: iload           b0
        //   346: if_icmpne       379
        //   349: aload           s
        //   351: iload           pos
        //   353: iconst_1       
        //   354: iadd           
        //   355: aload           targetByteArray
        //   357: iconst_1       
        //   358: iload           bytesSize
        //   360: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.rangeEquals:(Lru/elementcraft/commons/__libraries__/okio/Segment;I[BII)Z
        //   363: ifeq            379
        //   366: iload           pos
        //   368: aload           s
        //   370: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   373: isub           
        //   374: i2l            
        //   375: lload           offset
        //   377: ladd           
        //   378: lreturn        
        //   379: iinc            pos, 1
        //   382: goto            332
        //   385: lload           offset
        //   387: aload           s
        //   389: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   392: aload           s
        //   394: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   397: isub           
        //   398: i2l            
        //   399: ladd           
        //   400: lstore          offset
        //   402: lload           offset
        //   404: lstore          fromIndex
        //   406: aload           s
        //   408: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   411: dup            
        //   412: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   415: astore          s
        //   417: goto            266
        //   420: ldc2_w          -1
        //   423: lreturn        
        //   424: lconst_0       
        //   425: lstore          offset$iv
        //   427: nop            
        //   428: lload           offset$iv
        //   430: aload           s$iv
        //   432: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   435: aload           s$iv
        //   437: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   440: isub           
        //   441: i2l            
        //   442: ladd           
        //   443: lstore          nextOffset$iv
        //   445: lload           nextOffset$iv
        //   447: lload           fromIndex$iv
        //   449: lcmp           
        //   450: ifgt            471
        //   453: aload           s$iv
        //   455: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   458: dup            
        //   459: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   462: astore          s$iv
        //   464: lload           nextOffset$iv
        //   466: lstore          offset$iv
        //   468: goto            427
        //   471: aload           s$iv
        //   473: lload           offset$iv
        //   475: lstore          32
        //   477: astore          s
        //   479: iconst_0       
        //   480: istore          $i$a$-seek--Buffer$commonIndexOf$5
        //   482: aload           s
        //   484: dup            
        //   485: ifnonnull       493
        //   488: pop            
        //   489: ldc2_w          -1
        //   492: lreturn        
        //   493: astore          s
        //   495: lload           offset
        //   497: lstore          offset
        //   499: aload_1         /* bytes */
        //   500: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   503: astore          targetByteArray
        //   505: aload           targetByteArray
        //   507: iconst_0       
        //   508: baload         
        //   509: istore          b0
        //   511: aload_1         /* bytes */
        //   512: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   515: istore          bytesSize
        //   517: aload_0         /* $this$commonIndexOf */
        //   518: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   521: iload           bytesSize
        //   523: i2l            
        //   524: lsub           
        //   525: lconst_1       
        //   526: ladd           
        //   527: lstore          resultLimit
        //   529: lload           offset
        //   531: lload           resultLimit
        //   533: lcmp           
        //   534: ifge            683
        //   537: aload           s
        //   539: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   542: astore          data
        //   544: aload           s
        //   546: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   549: istore          44
        //   551: aload           s
        //   553: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   556: i2l            
        //   557: lload           resultLimit
        //   559: ladd           
        //   560: lload           offset
        //   562: lsub           
        //   563: lstore          b$iv
        //   565: iconst_0       
        //   566: istore          $i$f$minOf
        //   568: iload           a$iv
        //   570: i2l            
        //   571: lload           b$iv
        //   573: invokestatic    java/lang/Math.min:(JJ)J
        //   576: nop            
        //   577: l2i            
        //   578: istore          segmentLimit
        //   580: aload           s
        //   582: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   585: i2l            
        //   586: lload           fromIndex
        //   588: ladd           
        //   589: lload           offset
        //   591: lsub           
        //   592: l2i            
        //   593: istore          pos
        //   595: iload           pos
        //   597: iload           segmentLimit
        //   599: if_icmpge       648
        //   602: aload           data
        //   604: iload           pos
        //   606: baload         
        //   607: iload           b0
        //   609: if_icmpne       642
        //   612: aload           s
        //   614: iload           pos
        //   616: iconst_1       
        //   617: iadd           
        //   618: aload           targetByteArray
        //   620: iconst_1       
        //   621: iload           bytesSize
        //   623: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.rangeEquals:(Lru/elementcraft/commons/__libraries__/okio/Segment;I[BII)Z
        //   626: ifeq            642
        //   629: iload           pos
        //   631: aload           s
        //   633: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   636: isub           
        //   637: i2l            
        //   638: lload           offset
        //   640: ladd           
        //   641: lreturn        
        //   642: iinc            pos, 1
        //   645: goto            595
        //   648: lload           offset
        //   650: aload           s
        //   652: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   655: aload           s
        //   657: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   660: isub           
        //   661: i2l            
        //   662: ladd           
        //   663: lstore          offset
        //   665: lload           offset
        //   667: lstore          fromIndex
        //   669: aload           s
        //   671: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   674: dup            
        //   675: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   678: astore          s
        //   680: goto            529
        //   683: ldc2_w          -1
        //   686: lreturn        
        //    StackMapTable: 00 18 FF 00 20 00 31 07 00 87 07 01 67 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 40 01 17 0A 40 01 29 FF 00 22 00 30 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 16 00 2F 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 26 FF 00 15 00 2E 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 23 00 2C 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 01 01 04 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 41 00 2B 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 01 01 04 07 00 A4 01 04 01 01 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 2E 05 FF 00 22 00 2C 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 01 01 04 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 03 00 30 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 02 00 2F 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 2B 00 2E 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 15 00 2D 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 23 00 2B 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 01 04 00 00 00 00 00 00 04 00 00 FF 00 41 00 2A 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 01 04 07 00 A4 01 04 01 01 04 00 00 2E 05 FF 00 22 00 2B 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 01 04 00 00 00 00 00 00 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final long commonIndexOfElement(@NotNull final Buffer $this$commonIndexOfElement, @NotNull final ByteString targetBytes, final long fromIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* targetBytes */
        //     7: ldc_w           "targetBytes"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore          $i$f$commonIndexOfElement
        //    16: lconst_0       
        //    17: lstore          fromIndex
        //    19: lload_2         /* fromIndex */
        //    20: lstore          fromIndex
        //    22: lload           fromIndex
        //    24: lconst_0       
        //    25: lcmp           
        //    26: iflt            33
        //    29: iconst_1       
        //    30: goto            34
        //    33: iconst_0       
        //    34: ifne            76
        //    37: iconst_0       
        //    38: istore          $i$a$-require--Buffer$commonIndexOfElement$1
        //    40: new             Ljava/lang/StringBuilder;
        //    43: dup            
        //    44: invokespecial   java/lang/StringBuilder.<init>:()V
        //    47: ldc_w           "fromIndex < 0: "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: lload           fromIndex
        //    55: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    58: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    61: astore          null
        //    63: new             Ljava/lang/IllegalArgumentException;
        //    66: dup            
        //    67: aload           6
        //    69: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    72: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    75: athrow         
        //    76: aload_0         /* $this$commonIndexOfElement */
        //    77: astore          5
        //    79: lload           fromIndex
        //    81: lstore          fromIndex$iv
        //    83: iconst_0       
        //    84: istore          $i$f$seek
        //    86: aload           $this$seek$iv
        //    88: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    91: dup            
        //    92: ifnonnull       111
        //    95: pop            
        //    96: aconst_null    
        //    97: ldc2_w          -1
        //   100: lstore          9
        //   102: astore          s
        //   104: iconst_0       
        //   105: istore          $i$a$-seek--Buffer$commonIndexOfElement$2
        //   107: ldc2_w          -1
        //   110: lreturn        
        //   111: astore          s$iv
        //   113: aload           $this$seek$iv
        //   115: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   118: lload           fromIndex$iv
        //   120: lsub           
        //   121: lload           fromIndex$iv
        //   123: lcmp           
        //   124: ifge            496
        //   127: aload           $this$seek$iv
        //   129: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   132: lstore          offset$iv
        //   134: lload           offset$iv
        //   136: lload           fromIndex$iv
        //   138: lcmp           
        //   139: ifle            173
        //   142: aload           s$iv
        //   144: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   147: dup            
        //   148: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   151: astore          s$iv
        //   153: lload           offset$iv
        //   155: aload           s$iv
        //   157: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   160: aload           s$iv
        //   162: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   165: isub           
        //   166: i2l            
        //   167: lsub           
        //   168: lstore          offset$iv
        //   170: goto            134
        //   173: aload           s$iv
        //   175: lload           offset$iv
        //   177: lstore          9
        //   179: astore          s
        //   181: iconst_0       
        //   182: istore          $i$a$-seek--Buffer$commonIndexOfElement$2
        //   184: aload           s
        //   186: dup            
        //   187: ifnonnull       195
        //   190: pop            
        //   191: ldc2_w          -1
        //   194: lreturn        
        //   195: astore          s
        //   197: lload           offset
        //   199: lstore          offset
        //   201: aload_1         /* targetBytes */
        //   202: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   205: iconst_2       
        //   206: if_icmpne       344
        //   209: aload_1         /* targetBytes */
        //   210: iconst_0       
        //   211: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   214: istore          b0
        //   216: aload_1         /* targetBytes */
        //   217: iconst_1       
        //   218: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   221: istore          b1
        //   223: lload           offset
        //   225: aload_0         /* $this$commonIndexOfElement */
        //   226: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   229: lcmp           
        //   230: ifge            492
        //   233: aload           s
        //   235: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   238: astore          data
        //   240: aload           s
        //   242: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   245: i2l            
        //   246: lload           fromIndex
        //   248: ladd           
        //   249: lload           offset
        //   251: lsub           
        //   252: l2i            
        //   253: istore          pos
        //   255: aload           s
        //   257: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   260: istore          limit
        //   262: iload           pos
        //   264: iload           limit
        //   266: if_icmpge       309
        //   269: aload           data
        //   271: iload           pos
        //   273: baload         
        //   274: istore          b
        //   276: iload           b
        //   278: iload           b0
        //   280: if_icmpeq       290
        //   283: iload           b
        //   285: iload           b1
        //   287: if_icmpne       303
        //   290: iload           pos
        //   292: aload           s
        //   294: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   297: isub           
        //   298: i2l            
        //   299: lload           offset
        //   301: ladd           
        //   302: lreturn        
        //   303: iinc            pos, 1
        //   306: goto            262
        //   309: lload           offset
        //   311: aload           s
        //   313: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   316: aload           s
        //   318: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   321: isub           
        //   322: i2l            
        //   323: ladd           
        //   324: lstore          offset
        //   326: lload           offset
        //   328: lstore          fromIndex
        //   330: aload           s
        //   332: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   335: dup            
        //   336: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   339: astore          s
        //   341: goto            223
        //   344: aload_1         /* targetBytes */
        //   345: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   348: astore          targetByteArray
        //   350: lload           offset
        //   352: aload_0         /* $this$commonIndexOfElement */
        //   353: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   356: lcmp           
        //   357: ifge            492
        //   360: aload           s
        //   362: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   365: astore          data
        //   367: aload           s
        //   369: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   372: i2l            
        //   373: lload           fromIndex
        //   375: ladd           
        //   376: lload           offset
        //   378: lsub           
        //   379: l2i            
        //   380: istore          pos
        //   382: aload           s
        //   384: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   387: istore          limit
        //   389: iload           pos
        //   391: iload           limit
        //   393: if_icmpge       457
        //   396: aload           data
        //   398: iload           pos
        //   400: baload         
        //   401: istore          b
        //   403: iconst_0       
        //   404: istore          21
        //   406: aload           targetByteArray
        //   408: arraylength    
        //   409: istore          22
        //   411: iload           21
        //   413: iload           22
        //   415: if_icmpge       451
        //   418: aload           targetByteArray
        //   420: iload           21
        //   422: baload         
        //   423: istore          t
        //   425: iload           b
        //   427: iload           t
        //   429: if_icmpne       445
        //   432: iload           pos
        //   434: aload           s
        //   436: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   439: isub           
        //   440: i2l            
        //   441: lload           offset
        //   443: ladd           
        //   444: lreturn        
        //   445: iinc            21, 1
        //   448: goto            411
        //   451: iinc            pos, 1
        //   454: goto            389
        //   457: lload           offset
        //   459: aload           s
        //   461: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   464: aload           s
        //   466: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   469: isub           
        //   470: i2l            
        //   471: ladd           
        //   472: lstore          offset
        //   474: lload           offset
        //   476: lstore          fromIndex
        //   478: aload           s
        //   480: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   483: dup            
        //   484: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   487: astore          s
        //   489: goto            350
        //   492: ldc2_w          -1
        //   495: lreturn        
        //   496: lconst_0       
        //   497: lstore          offset$iv
        //   499: nop            
        //   500: lload           offset$iv
        //   502: aload           s$iv
        //   504: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   507: aload           s$iv
        //   509: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   512: isub           
        //   513: i2l            
        //   514: ladd           
        //   515: lstore          nextOffset$iv
        //   517: lload           nextOffset$iv
        //   519: lload           fromIndex$iv
        //   521: lcmp           
        //   522: ifgt            543
        //   525: aload           s$iv
        //   527: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   530: dup            
        //   531: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   534: astore          s$iv
        //   536: lload           nextOffset$iv
        //   538: lstore          offset$iv
        //   540: goto            499
        //   543: aload           s$iv
        //   545: lload           offset$iv
        //   547: lstore          29
        //   549: astore          s
        //   551: iconst_0       
        //   552: istore          $i$a$-seek--Buffer$commonIndexOfElement$2
        //   554: aload           s
        //   556: dup            
        //   557: ifnonnull       565
        //   560: pop            
        //   561: ldc2_w          -1
        //   564: lreturn        
        //   565: astore          s
        //   567: lload           offset
        //   569: lstore          offset
        //   571: aload_1         /* targetBytes */
        //   572: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   575: iconst_2       
        //   576: if_icmpne       714
        //   579: aload_1         /* targetBytes */
        //   580: iconst_0       
        //   581: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   584: istore          b0
        //   586: aload_1         /* targetBytes */
        //   587: iconst_1       
        //   588: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   591: istore          b1
        //   593: lload           offset
        //   595: aload_0         /* $this$commonIndexOfElement */
        //   596: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   599: lcmp           
        //   600: ifge            862
        //   603: aload           s
        //   605: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   608: astore          data
        //   610: aload           s
        //   612: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   615: i2l            
        //   616: lload           fromIndex
        //   618: ladd           
        //   619: lload           offset
        //   621: lsub           
        //   622: l2i            
        //   623: istore          pos
        //   625: aload           s
        //   627: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   630: istore          limit
        //   632: iload           pos
        //   634: iload           limit
        //   636: if_icmpge       679
        //   639: aload           data
        //   641: iload           pos
        //   643: baload         
        //   644: istore          b
        //   646: iload           b
        //   648: iload           b0
        //   650: if_icmpeq       660
        //   653: iload           b
        //   655: iload           b1
        //   657: if_icmpne       673
        //   660: iload           pos
        //   662: aload           s
        //   664: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   667: isub           
        //   668: i2l            
        //   669: lload           offset
        //   671: ladd           
        //   672: lreturn        
        //   673: iinc            pos, 1
        //   676: goto            632
        //   679: lload           offset
        //   681: aload           s
        //   683: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   686: aload           s
        //   688: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   691: isub           
        //   692: i2l            
        //   693: ladd           
        //   694: lstore          offset
        //   696: lload           offset
        //   698: lstore          fromIndex
        //   700: aload           s
        //   702: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   705: dup            
        //   706: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   709: astore          s
        //   711: goto            593
        //   714: aload_1         /* targetBytes */
        //   715: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   718: astore          targetByteArray
        //   720: lload           offset
        //   722: aload_0         /* $this$commonIndexOfElement */
        //   723: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   726: lcmp           
        //   727: ifge            862
        //   730: aload           s
        //   732: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   735: astore          data
        //   737: aload           s
        //   739: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   742: i2l            
        //   743: lload           fromIndex
        //   745: ladd           
        //   746: lload           offset
        //   748: lsub           
        //   749: l2i            
        //   750: istore          pos
        //   752: aload           s
        //   754: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   757: istore          limit
        //   759: iload           pos
        //   761: iload           limit
        //   763: if_icmpge       827
        //   766: aload           data
        //   768: iload           pos
        //   770: baload         
        //   771: istore          b
        //   773: iconst_0       
        //   774: istore          23
        //   776: aload           targetByteArray
        //   778: arraylength    
        //   779: istore          36
        //   781: iload           23
        //   783: iload           36
        //   785: if_icmpge       821
        //   788: aload           targetByteArray
        //   790: iload           23
        //   792: baload         
        //   793: istore          t
        //   795: iload           b
        //   797: iload           t
        //   799: if_icmpne       815
        //   802: iload           pos
        //   804: aload           s
        //   806: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   809: isub           
        //   810: i2l            
        //   811: lload           offset
        //   813: ladd           
        //   814: lreturn        
        //   815: iinc            23, 1
        //   818: goto            781
        //   821: iinc            pos, 1
        //   824: goto            759
        //   827: lload           offset
        //   829: aload           s
        //   831: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   834: aload           s
        //   836: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   839: isub           
        //   840: i2l            
        //   841: ladd           
        //   842: lstore          offset
        //   844: lload           offset
        //   846: lstore          fromIndex
        //   848: aload           s
        //   850: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   853: dup            
        //   854: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   857: astore          s
        //   859: goto            720
        //   862: ldc2_w          -1
        //   865: lreturn        
        //    StackMapTable: 00 25 FF 00 21 00 26 07 00 87 07 01 67 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 40 01 29 FF 00 22 00 25 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 16 00 24 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 26 FF 00 15 00 23 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 1B 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 01 01 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 26 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 01 01 07 00 A4 01 01 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 1B 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 01 01 07 00 A4 01 01 01 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 0C FF 00 05 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 01 01 07 00 A4 01 01 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 22 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 26 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 07 00 A4 01 01 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 15 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 07 00 A4 01 01 01 01 01 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 21 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 07 00 A4 01 01 01 01 01 01 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 07 00 A4 01 01 01 01 01 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 07 00 A4 07 00 A4 01 01 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 22 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 04 07 00 9E 01 07 00 9E 04 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 03 00 25 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 02 00 24 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 2B 00 23 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 15 00 22 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 00 00 00 00 00 04 00 01 07 00 9E FF 00 1B 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 01 01 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 26 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 01 01 07 00 A4 01 01 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 1B 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 01 01 07 00 A4 01 01 01 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 0C FF 00 05 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 01 01 07 00 A4 01 01 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 22 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 05 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 26 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 A4 01 01 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 15 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 A4 01 01 01 01 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 00 04 00 00 FF 00 21 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 A4 01 01 01 01 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 01 04 00 00 FF 00 05 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 A4 01 01 01 01 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 01 00 04 00 00 FF 00 05 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 07 00 A4 07 00 A4 01 01 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00 FF 00 22 00 21 07 00 87 07 01 67 04 01 07 00 87 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 9E 04 04 04 07 00 9E 01 07 00 9E 04 00 00 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean commonRangeEquals(@NotNull final Buffer $this$commonRangeEquals, final long offset, @NotNull final ByteString bytes, final int bytesOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final int $i$f$commonRangeEquals = 0;
        if (offset < 0L || bytesOffset < 0 || byteCount < 0 || $this$commonRangeEquals.size() - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; ++i) {
            if ($this$commonRangeEquals.getByte(offset + i) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }
    
    public static final boolean commonEquals(@NotNull final Buffer $this$commonEquals, @Nullable final Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        final int $i$f$commonEquals = 0;
        if ($this$commonEquals == other) {
            return true;
        }
        if (!(other instanceof Buffer)) {
            return false;
        }
        if ($this$commonEquals.size() != ((Buffer)other).size()) {
            return false;
        }
        if ($this$commonEquals.size() == 0L) {
            return true;
        }
        final Segment head = $this$commonEquals.head;
        Intrinsics.checkNotNull(head);
        Segment sa = head;
        final Segment head2 = ((Buffer)other).head;
        Intrinsics.checkNotNull(head2);
        Segment sb = head2;
        int posA = sa.pos;
        int posB = sb.pos;
        for (long pos = 0L, count = 0L; pos < $this$commonEquals.size(); pos += count) {
            for (long count = Math.min(sa.limit - posA, sb.limit - posB), i = 0L; i < count; ++i) {
                if (sa.data[posA++] != sb.data[posB++]) {
                    return false;
                }
            }
            if (posA == sa.limit) {
                final Segment next = sa.next;
                Intrinsics.checkNotNull(next);
                sa = next;
                posA = sa.pos;
            }
            if (posB == sb.limit) {
                final Segment next2 = sb.next;
                Intrinsics.checkNotNull(next2);
                sb = next2;
                posB = sb.pos;
            }
        }
        return true;
    }
    
    public static final int commonHashCode(@NotNull final Buffer $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        final int $i$f$commonHashCode = 0;
        final Segment head = $this$commonHashCode.head;
        if (head == null) {
            return 0;
        }
        Segment s = head;
        int result = 1;
        do {
            for (int pos = s.pos, limit = s.limit; pos < limit; ++pos) {
                result = 31 * result + s.data[pos];
            }
            final Segment next = s.next;
            Intrinsics.checkNotNull(next);
            s = next;
        } while (s != $this$commonHashCode.head);
        return result;
    }
    
    @NotNull
    public static final Buffer commonCopy(@NotNull final Buffer $this$commonCopy) {
        Intrinsics.checkNotNullParameter($this$commonCopy, "<this>");
        final int $i$f$commonCopy = 0;
        final Buffer result = new Buffer();
        if ($this$commonCopy.size() == 0L) {
            return result;
        }
        final Segment head2 = $this$commonCopy.head;
        Intrinsics.checkNotNull(head2);
        final Segment head = head2;
        final Segment headCopy = head.sharedCopy();
        result.head = headCopy;
        headCopy.prev = result.head;
        headCopy.next = headCopy.prev;
        for (Segment s = head.next; s != head; s = s.next) {
            final Segment prev = headCopy.prev;
            Intrinsics.checkNotNull(prev);
            final Segment object = s;
            Intrinsics.checkNotNull(object);
            prev.push(object.sharedCopy());
        }
        result.setSize$okio($this$commonCopy.size());
        return result;
    }
    
    @NotNull
    public static final ByteString commonSnapshot(@NotNull final Buffer $this$commonSnapshot) {
        Intrinsics.checkNotNullParameter($this$commonSnapshot, "<this>");
        final int $i$f$commonSnapshot = 0;
        if ($this$commonSnapshot.size() > 2147483647L) {
            final int n = 0;
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + $this$commonSnapshot.size()).toString());
        }
        return $this$commonSnapshot.snapshot((int)$this$commonSnapshot.size());
    }
    
    @NotNull
    public static final ByteString commonSnapshot(@NotNull final Buffer $this$commonSnapshot, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonSnapshot, "<this>");
        final int $i$f$commonSnapshot = 0;
        if (byteCount == 0) {
            return ByteString.EMPTY;
        }
        -SegmentedByteString.checkOffsetAndCount($this$commonSnapshot.size(), 0L, byteCount);
        int offset = 0;
        int segmentCount = 0;
        for (Segment s = $this$commonSnapshot.head; offset < byteCount; offset += s.limit - s.pos, ++segmentCount, s = s.next) {
            final Segment object = s;
            Intrinsics.checkNotNull(object);
            if (object.limit == s.pos) {
                throw new AssertionError((Object)"s.limit == s.pos");
            }
        }
        final byte[][] segments = new byte[segmentCount][];
        final int[] directory = new int[segmentCount * 2];
        offset = 0;
        segmentCount = 0;
        for (Segment s = $this$commonSnapshot.head; offset < byteCount; offset += s.limit - s.pos, directory[segmentCount] = Math.min(offset, byteCount), directory[segmentCount + ((Object[])segments).length] = s.pos, s.shared = true, ++segmentCount, s = s.next) {
            final byte[][] array = segments;
            final int n = segmentCount;
            final Segment object2 = s;
            Intrinsics.checkNotNull(object2);
            array[n] = object2.data;
        }
        return new SegmentedByteString(segments, directory);
    }
    
    @NotNull
    public static final Buffer.UnsafeCursor commonReadUnsafe(@NotNull final Buffer $this$commonReadUnsafe, @NotNull final Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter($this$commonReadUnsafe, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        final Buffer.UnsafeCursor unsafeCursor2 = -SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursor2.buffer != null) {
            final int n = 0;
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor2.buffer = $this$commonReadUnsafe;
        unsafeCursor2.readWrite = false;
        return unsafeCursor2;
    }
    
    @NotNull
    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(@NotNull final Buffer $this$commonReadAndWriteUnsafe, @NotNull final Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter($this$commonReadAndWriteUnsafe, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        final Buffer.UnsafeCursor unsafeCursor2 = -SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursor2.buffer != null) {
            final int n = 0;
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor2.buffer = $this$commonReadAndWriteUnsafe;
        unsafeCursor2.readWrite = true;
        return unsafeCursor2;
    }
    
    public static final int commonNext(@NotNull final Buffer.UnsafeCursor $this$commonNext) {
        Intrinsics.checkNotNullParameter($this$commonNext, "<this>");
        final int $i$f$commonNext = 0;
        final long offset = $this$commonNext.offset;
        final Buffer buffer = $this$commonNext.buffer;
        Intrinsics.checkNotNull(buffer);
        if (offset == buffer.size()) {
            final int n = 0;
            throw new IllegalStateException("no more bytes".toString());
        }
        return ($this$commonNext.offset == -1L) ? $this$commonNext.seek(0L) : $this$commonNext.seek($this$commonNext.offset + ($this$commonNext.end - $this$commonNext.start));
    }
    
    public static final int commonSeek(@NotNull final Buffer.UnsafeCursor $this$commonSeek, final long offset) {
        Intrinsics.checkNotNullParameter($this$commonSeek, "<this>");
        final int $i$f$commonSeek = 0;
        final Buffer buffer2 = $this$commonSeek.buffer;
        if (buffer2 == null) {
            final int n = 0;
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        final Buffer buffer = buffer2;
        if (offset < -1L || offset > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + buffer.size());
        }
        if (offset == -1L || offset == buffer.size()) {
            $this$commonSeek.setSegment$okio(null);
            $this$commonSeek.offset = offset;
            $this$commonSeek.data = null;
            $this$commonSeek.start = -1;
            return $this$commonSeek.end = -1;
        }
        long min = 0L;
        long max = buffer.size();
        Segment head = buffer.head;
        Segment tail = buffer.head;
        if ($this$commonSeek.getSegment$okio() != null) {
            final long offset2 = $this$commonSeek.offset;
            final int start = $this$commonSeek.start;
            final Segment segment$okio = $this$commonSeek.getSegment$okio();
            Intrinsics.checkNotNull(segment$okio);
            final long segmentOffset = offset2 - (start - segment$okio.pos);
            if (segmentOffset > offset) {
                max = segmentOffset;
                tail = $this$commonSeek.getSegment$okio();
            }
            else {
                min = segmentOffset;
                head = $this$commonSeek.getSegment$okio();
            }
        }
        Segment next = null;
        long nextOffset = 0L;
        if (max - offset > offset - min) {
            next = head;
            nextOffset = min;
            while (true) {
                final long n2 = nextOffset;
                final Segment object = next;
                Intrinsics.checkNotNull(object);
                if (offset < n2 + (object.limit - next.pos)) {
                    break;
                }
                nextOffset += next.limit - next.pos;
                next = next.next;
            }
        }
        else {
            Segment object2;
            long n3;
            Segment object3;
            for (next = tail, nextOffset = max; nextOffset > offset; nextOffset = n3 - (object3.limit - next.pos)) {
                object2 = next;
                Intrinsics.checkNotNull(object2);
                next = object2.prev;
                n3 = nextOffset;
                object3 = next;
                Intrinsics.checkNotNull(object3);
            }
        }
        if ($this$commonSeek.readWrite) {
            final Segment object4 = next;
            Intrinsics.checkNotNull(object4);
            if (object4.shared) {
                final Segment unsharedNext = next.unsharedCopy();
                if (buffer.head == next) {
                    buffer.head = unsharedNext;
                }
                next = next.push(unsharedNext);
                final Segment prev = next.prev;
                Intrinsics.checkNotNull(prev);
                prev.pop();
            }
        }
        $this$commonSeek.setSegment$okio(next);
        $this$commonSeek.offset = offset;
        final Segment object5 = next;
        Intrinsics.checkNotNull(object5);
        $this$commonSeek.data = object5.data;
        $this$commonSeek.start = next.pos + (int)(offset - nextOffset);
        $this$commonSeek.end = next.limit;
        return $this$commonSeek.end - $this$commonSeek.start;
    }
    
    public static final long commonResizeBuffer(@NotNull final Buffer.UnsafeCursor $this$commonResizeBuffer, final long newSize) {
        Intrinsics.checkNotNullParameter($this$commonResizeBuffer, "<this>");
        final int $i$f$commonResizeBuffer = 0;
        final Buffer buffer2 = $this$commonResizeBuffer.buffer;
        if (buffer2 == null) {
            final int n = 0;
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        final Buffer buffer = buffer2;
        if (!$this$commonResizeBuffer.readWrite) {
            final int n2 = 0;
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        final long oldSize = buffer.size();
        if (newSize <= oldSize) {
            if (newSize < 0L) {
                final int n3 = 0;
                throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
            }
            int tailSize;
            for (long bytesToSubtract = oldSize - newSize; bytesToSubtract > 0L; bytesToSubtract -= tailSize) {
                final Segment head = buffer.head;
                Intrinsics.checkNotNull(head);
                final Segment prev;
                final Segment tail = prev = head.prev;
                Intrinsics.checkNotNull(prev);
                tailSize = prev.limit - tail.pos;
                if (tailSize > bytesToSubtract) {
                    tail.limit -= (int)bytesToSubtract;
                    break;
                }
                buffer.head = tail.pop();
                SegmentPool.recycle(tail);
            }
            $this$commonResizeBuffer.setSegment$okio(null);
            $this$commonResizeBuffer.offset = newSize;
            $this$commonResizeBuffer.data = null;
            $this$commonResizeBuffer.start = -1;
            $this$commonResizeBuffer.end = -1;
        }
        else if (newSize > oldSize) {
            boolean needsToSeek = true;
            long bytesToAdd = newSize - oldSize;
            while (bytesToAdd > 0L) {
                final Segment tail2 = buffer.writableSegment$okio(1);
                final int b$iv = 8192 - tail2.limit;
                final int $i$f$minOf = 0;
                final int segmentBytesToAdd = (int)Math.min(bytesToAdd, b$iv);
                tail2.limit += segmentBytesToAdd;
                bytesToAdd -= segmentBytesToAdd;
                if (needsToSeek) {
                    $this$commonResizeBuffer.setSegment$okio(tail2);
                    $this$commonResizeBuffer.offset = oldSize;
                    $this$commonResizeBuffer.data = tail2.data;
                    $this$commonResizeBuffer.start = tail2.limit - segmentBytesToAdd;
                    $this$commonResizeBuffer.end = tail2.limit;
                    needsToSeek = false;
                }
            }
        }
        buffer.setSize$okio(newSize);
        return oldSize;
    }
    
    public static final long commonExpandBuffer(@NotNull final Buffer.UnsafeCursor $this$commonExpandBuffer, final int minByteCount) {
        Intrinsics.checkNotNullParameter($this$commonExpandBuffer, "<this>");
        final int $i$f$commonExpandBuffer = 0;
        if (minByteCount <= 0) {
            final int n = 0;
            throw new IllegalArgumentException(("minByteCount <= 0: " + minByteCount).toString());
        }
        if (minByteCount > 8192) {
            final int n2 = 0;
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + minByteCount).toString());
        }
        final Buffer buffer2 = $this$commonExpandBuffer.buffer;
        if (buffer2 == null) {
            final int n3 = 0;
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        final Buffer buffer = buffer2;
        if (!$this$commonExpandBuffer.readWrite) {
            final int n4 = 0;
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
        }
        final long oldSize = buffer.size();
        final Segment tail = buffer.writableSegment$okio(minByteCount);
        final int result = 8192 - tail.limit;
        tail.limit = 8192;
        buffer.setSize$okio(oldSize + result);
        $this$commonExpandBuffer.setSegment$okio(tail);
        $this$commonExpandBuffer.offset = oldSize;
        $this$commonExpandBuffer.data = tail.data;
        $this$commonExpandBuffer.start = 8192 - result;
        $this$commonExpandBuffer.end = 8192;
        return result;
    }
    
    public static final void commonClose(@NotNull final Buffer.UnsafeCursor $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        final int $i$f$commonClose = 0;
        if ($this$commonClose.buffer == null) {
            final int n = 0;
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        $this$commonClose.buffer = null;
        $this$commonClose.setSegment$okio(null);
        $this$commonClose.offset = -1L;
        $this$commonClose.data = null;
        $this$commonClose.start = -1;
        $this$commonClose.end = -1;
    }
    
    static {
        HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    }
}
