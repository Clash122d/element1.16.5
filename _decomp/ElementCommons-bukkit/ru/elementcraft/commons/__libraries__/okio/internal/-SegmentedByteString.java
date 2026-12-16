// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import ru.elementcraft.commons.__libraries__.okio.SegmentedByteString;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a-\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0017\u0010\u000e\u001a\u00020\u000f*\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0080\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0080\b\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a]\u0010!\u001a\u00020\u0007*\u00020\b2K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0080\b\u00f8\u0001\u0000\u001aj\u0010!\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0082\b\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006(" }, d2 = { "binarySearch", "", "", "value", "fromIndex", "toIndex", "commonCopyInto", "", "Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;", "offset", "target", "", "targetOffset", "byteCount", "commonEquals", "", "other", "", "commonGetSize", "commonHashCode", "commonInternalGet", "", "pos", "commonRangeEquals", "otherOffset", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", "segment", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({ "SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n" })
public final class -SegmentedByteString
{
    public static final int binarySearch(@NotNull final int[] $this$binarySearch, final int value, final int fromIndex, final int toIndex) {
        Intrinsics.checkNotNullParameter($this$binarySearch, "<this>");
        int left = fromIndex;
        int right = toIndex - 1;
        while (left <= right) {
            final int mid = left + right >>> 1;
            final int midVal = $this$binarySearch[mid];
            if (midVal < value) {
                left = mid + 1;
            }
            else {
                if (midVal <= value) {
                    return mid;
                }
                right = mid - 1;
            }
        }
        return -left - 1;
    }
    
    public static final int segment(@NotNull final SegmentedByteString $this$segment, final int pos) {
        Intrinsics.checkNotNullParameter($this$segment, "<this>");
        final int i = binarySearch($this$segment.getDirectory$okio(), pos + 1, 0, $this$segment.getSegments$okio().length);
        return (i >= 0) ? i : (~i);
    }
    
    public static final void forEachSegment(@NotNull final SegmentedByteString $this$forEachSegment, @NotNull final Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter($this$forEachSegment, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        final int $i$f$forEachSegment = 0;
        final int segmentCount = $this$forEachSegment.getSegments$okio().length;
        int s = 0;
        int pos = 0;
        while (s < segmentCount) {
            final int segmentPos = $this$forEachSegment.getDirectory$okio()[segmentCount + s];
            final int nextSegmentOffset = $this$forEachSegment.getDirectory$okio()[s];
            action.invoke($this$forEachSegment.getSegments$okio()[s], segmentPos, nextSegmentOffset - pos);
            pos = nextSegmentOffset;
            ++s;
        }
    }
    
    private static final void forEachSegment(final SegmentedByteString $this$forEachSegment, final int beginIndex, final int endIndex, final Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        final int $i$f$forEachSegment = 0;
        int byteCount;
        for (int s = segment($this$forEachSegment, beginIndex), pos = beginIndex; pos < endIndex; pos += byteCount, ++s) {
            final int segmentOffset = (s == 0) ? 0 : $this$forEachSegment.getDirectory$okio()[s - 1];
            final int segmentSize = $this$forEachSegment.getDirectory$okio()[s] - segmentOffset;
            final int segmentPos = $this$forEachSegment.getDirectory$okio()[$this$forEachSegment.getSegments$okio().length + s];
            byteCount = Math.min(endIndex, segmentOffset + segmentSize) - pos;
            final int offset = segmentPos + (pos - segmentOffset);
            action.invoke($this$forEachSegment.getSegments$okio()[s], offset, byteCount);
        }
    }
    
    @NotNull
    public static final ByteString commonSubstring(@NotNull final SegmentedByteString $this$commonSubstring, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$commonSubstring, "<this>");
        final int $i$f$commonSubstring = 0;
        final int endIndex2 = ru.elementcraft.commons.__libraries__.okio.-SegmentedByteString.resolveDefaultParameter($this$commonSubstring, endIndex);
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (endIndex2 > $this$commonSubstring.size()) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex=" + endIndex2 + " > length(" + $this$commonSubstring.size() + ')').toString());
        }
        final int subLen = endIndex2 - beginIndex;
        if (subLen < 0) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex=" + endIndex2 + " < beginIndex=" + beginIndex).toString());
        }
        if (beginIndex == 0 && endIndex2 == $this$commonSubstring.size()) {
            return $this$commonSubstring;
        }
        if (beginIndex == endIndex2) {
            return ByteString.EMPTY;
        }
        final int beginSegment = segment($this$commonSubstring, beginIndex);
        final int endSegment = segment($this$commonSubstring, endIndex2 - 1);
        final byte[][] newSegments = ArraysKt___ArraysJvmKt.copyOfRange($this$commonSubstring.getSegments$okio(), beginSegment, endSegment + 1);
        final int[] newDirectory = new int[newSegments.length * 2];
        int index = 0;
        int s = beginSegment;
        if (s <= endSegment) {
            while (true) {
                newDirectory[index] = Math.min($this$commonSubstring.getDirectory$okio()[s] - beginIndex, subLen);
                newDirectory[index++ + ((Object[])newSegments).length] = $this$commonSubstring.getDirectory$okio()[s + $this$commonSubstring.getSegments$okio().length];
                if (s == endSegment) {
                    break;
                }
                ++s;
            }
        }
        final int segmentOffset = (beginSegment == 0) ? 0 : $this$commonSubstring.getDirectory$okio()[beginSegment - 1];
        final int length = newSegments.length;
        newDirectory[length] += beginIndex - segmentOffset;
        return new SegmentedByteString(newSegments, newDirectory);
    }
    
    public static final byte commonInternalGet(@NotNull final SegmentedByteString $this$commonInternalGet, final int pos) {
        Intrinsics.checkNotNullParameter($this$commonInternalGet, "<this>");
        final int $i$f$commonInternalGet = 0;
        ru.elementcraft.commons.__libraries__.okio.-SegmentedByteString.checkOffsetAndCount($this$commonInternalGet.getDirectory$okio()[$this$commonInternalGet.getSegments$okio().length - 1], pos, 1L);
        final int segment = segment($this$commonInternalGet, pos);
        final int segmentOffset = (segment == 0) ? 0 : $this$commonInternalGet.getDirectory$okio()[segment - 1];
        final int segmentPos = $this$commonInternalGet.getDirectory$okio()[segment + $this$commonInternalGet.getSegments$okio().length];
        return $this$commonInternalGet.getSegments$okio()[segment][pos - segmentOffset + segmentPos];
    }
    
    public static final int commonGetSize(@NotNull final SegmentedByteString $this$commonGetSize) {
        Intrinsics.checkNotNullParameter($this$commonGetSize, "<this>");
        final int $i$f$commonGetSize = 0;
        return $this$commonGetSize.getDirectory$okio()[$this$commonGetSize.getSegments$okio().length - 1];
    }
    
    @NotNull
    public static final byte[] commonToByteArray(@NotNull final SegmentedByteString $this$commonToByteArray) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonToByteArray */
        //     8: aload_0         /* $this$commonToByteArray */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    12: newarray        B
        //    14: astore_2        /* result */
        //    15: iconst_0       
        //    16: istore_3        /* resultPos */
        //    17: aload_0         /* $this$commonToByteArray */
        //    18: astore          $this$forEachSegment$iv
        //    20: iconst_0       
        //    21: istore          $i$f$forEachSegment
        //    23: aload           $this$forEachSegment$iv
        //    25: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    28: checkcast       [Ljava/lang/Object;
        //    31: arraylength    
        //    32: istore          segmentCount$iv
        //    34: iconst_0       
        //    35: istore          s$iv
        //    37: iconst_0       
        //    38: istore          pos$iv
        //    40: iload           s$iv
        //    42: iload           segmentCount$iv
        //    44: if_icmpge       126
        //    47: aload           $this$forEachSegment$iv
        //    49: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    52: iload           segmentCount$iv
        //    54: iload           s$iv
        //    56: iadd           
        //    57: iaload         
        //    58: istore          segmentPos$iv
        //    60: aload           $this$forEachSegment$iv
        //    62: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    65: iload           s$iv
        //    67: iaload         
        //    68: istore          nextSegmentOffset$iv
        //    70: aload           $this$forEachSegment$iv
        //    72: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    75: iload           s$iv
        //    77: aaload         
        //    78: iload           segmentPos$iv
        //    80: iload           nextSegmentOffset$iv
        //    82: iload           pos$iv
        //    84: isub           
        //    85: istore          11
        //    87: istore          12
        //    89: astore          data
        //    91: iconst_0       
        //    92: istore          $i$a$-forEachSegment--SegmentedByteString$commonToByteArray$1
        //    94: aload           data
        //    96: aload_2         /* result */
        //    97: iload_3         /* resultPos */
        //    98: iload           offset
        //   100: iload           offset
        //   102: iload           byteCount
        //   104: iadd           
        //   105: invokestatic    kotlin/collections/ArraysKt.copyInto:([B[BIII)[B
        //   108: pop            
        //   109: iload_3         /* resultPos */
        //   110: iload           byteCount
        //   112: iadd           
        //   113: istore_3        /* resultPos */
        //   114: nop            
        //   115: nop            
        //   116: iload           nextSegmentOffset$iv
        //   118: istore          pos$iv
        //   120: iinc            s$iv, 1
        //   123: goto            40
        //   126: nop            
        //   127: aload_2         /* result */
        //   128: areturn        
        //    StackMapTable: 00 02 FF 00 28 00 09 07 00 51 01 07 00 D9 01 07 00 51 01 01 01 01 00 00 FB 00 55
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void commonWrite(@NotNull final SegmentedByteString $this$commonWrite, @NotNull final Buffer buffer, final int offset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* buffer */
        //     7: ldc             "buffer"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$commonWrite
        //    15: aload_0         /* $this$commonWrite */
        //    16: astore          5
        //    18: iload_2         /* offset */
        //    19: iload_3         /* byteCount */
        //    20: iadd           
        //    21: istore          endIndex$iv
        //    23: iconst_0       
        //    24: istore          $i$f$forEachSegment
        //    26: aload           $this$forEachSegment$iv
        //    28: iload_2         /* offset */
        //    29: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    32: istore          s$iv
        //    34: iload_2         /* offset */
        //    35: istore          pos$iv
        //    37: iload           pos$iv
        //    39: iload           endIndex$iv
        //    41: if_icmpge       236
        //    44: iload           s$iv
        //    46: ifne            53
        //    49: iconst_0       
        //    50: goto            63
        //    53: aload           $this$forEachSegment$iv
        //    55: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    58: iload           s$iv
        //    60: iconst_1       
        //    61: isub           
        //    62: iaload         
        //    63: istore          segmentOffset$iv
        //    65: aload           $this$forEachSegment$iv
        //    67: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    70: iload           s$iv
        //    72: iaload         
        //    73: iload           segmentOffset$iv
        //    75: isub           
        //    76: istore          segmentSize$iv
        //    78: aload           $this$forEachSegment$iv
        //    80: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    83: aload           $this$forEachSegment$iv
        //    85: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    88: checkcast       [Ljava/lang/Object;
        //    91: arraylength    
        //    92: iload           s$iv
        //    94: iadd           
        //    95: iaload         
        //    96: istore          segmentPos$iv
        //    98: iload           endIndex$iv
        //   100: iload           segmentOffset$iv
        //   102: iload           segmentSize$iv
        //   104: iadd           
        //   105: invokestatic    java/lang/Math.min:(II)I
        //   108: iload           pos$iv
        //   110: isub           
        //   111: istore          byteCount$iv
        //   113: iload           segmentPos$iv
        //   115: iload           pos$iv
        //   117: iload           segmentOffset$iv
        //   119: isub           
        //   120: iadd           
        //   121: istore          offset$iv
        //   123: aload           $this$forEachSegment$iv
        //   125: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   128: iload           s$iv
        //   130: aaload         
        //   131: iload           offset$iv
        //   133: iload           byteCount$iv
        //   135: istore          15
        //   137: istore          16
        //   139: astore          data
        //   141: iconst_0       
        //   142: istore          $i$a$-forEachSegment--SegmentedByteString$commonWrite$1
        //   144: new             Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   147: dup            
        //   148: aload           data
        //   150: iload           offset
        //   152: iload           offset
        //   154: iload           byteCount
        //   156: iadd           
        //   157: iconst_1       
        //   158: iconst_0       
        //   159: invokespecial   ru/elementcraft/commons/__libraries__/okio/Segment.<init>:([BIIZZ)V
        //   162: astore          segment
        //   164: aload_1         /* buffer */
        //   165: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   168: ifnonnull       200
        //   171: aload           segment
        //   173: aload           segment
        //   175: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   178: aload           segment
        //   180: aload           segment
        //   182: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   185: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   188: aload_1         /* buffer */
        //   189: aload           segment
        //   191: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   194: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   197: goto            221
        //   200: aload_1         /* buffer */
        //   201: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   204: dup            
        //   205: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   208: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   211: dup            
        //   212: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   215: aload           segment
        //   217: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.push:(Lru/elementcraft/commons/__libraries__/okio/Segment;)Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   220: pop            
        //   221: nop            
        //   222: nop            
        //   223: iload           pos$iv
        //   225: iload           byteCount$iv
        //   227: iadd           
        //   228: istore          pos$iv
        //   230: iinc            s$iv, 1
        //   233: goto            37
        //   236: nop            
        //   237: aload_1         /* buffer */
        //   238: aload_1         /* buffer */
        //   239: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   242: iload_3         /* byteCount */
        //   243: i2l            
        //   244: ladd           
        //   245: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   248: return         
        //    StackMapTable: 00 06 FF 00 25 00 0A 07 00 51 07 00 EC 01 01 01 07 00 51 01 01 01 01 00 00 0F 49 01 FF 00 88 00 14 07 00 51 07 00 EC 01 01 01 07 00 51 01 01 01 01 01 01 01 01 01 01 01 07 00 D9 01 07 00 EE 00 00 14 FF 00 0E 00 0A 07 00 51 07 00 EC 01 01 01 07 00 51 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean commonRangeEquals(@NotNull final SegmentedByteString $this$commonRangeEquals, final int offset, @NotNull final ByteString other, final int otherOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* other */
        //     7: ldc_w           "other"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore          $i$f$commonRangeEquals
        //    16: iload_1         /* offset */
        //    17: iflt            31
        //    20: iload_1         /* offset */
        //    21: aload_0         /* $this$commonRangeEquals */
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    25: iload           byteCount
        //    27: isub           
        //    28: if_icmple       33
        //    31: iconst_0       
        //    32: ireturn        
        //    33: iconst_0       
        //    34: istore          otherOffset
        //    36: iload_3         /* otherOffset */
        //    37: istore          otherOffset
        //    39: aload_0         /* $this$commonRangeEquals */
        //    40: astore          7
        //    42: iload_1         /* offset */
        //    43: iload           byteCount
        //    45: iadd           
        //    46: istore          endIndex$iv
        //    48: iconst_0       
        //    49: istore          $i$f$forEachSegment
        //    51: aload           $this$forEachSegment$iv
        //    53: iload_1         /* offset */
        //    54: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    57: istore          s$iv
        //    59: iload_1         /* offset */
        //    60: istore          pos$iv
        //    62: iload           pos$iv
        //    64: iload           endIndex$iv
        //    66: if_icmpge       208
        //    69: iload           s$iv
        //    71: ifne            78
        //    74: iconst_0       
        //    75: goto            88
        //    78: aload           $this$forEachSegment$iv
        //    80: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    83: iload           s$iv
        //    85: iconst_1       
        //    86: isub           
        //    87: iaload         
        //    88: istore          segmentOffset$iv
        //    90: aload           $this$forEachSegment$iv
        //    92: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    95: iload           s$iv
        //    97: iaload         
        //    98: iload           segmentOffset$iv
        //   100: isub           
        //   101: istore          segmentSize$iv
        //   103: aload           $this$forEachSegment$iv
        //   105: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   108: aload           $this$forEachSegment$iv
        //   110: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   113: checkcast       [Ljava/lang/Object;
        //   116: arraylength    
        //   117: iload           s$iv
        //   119: iadd           
        //   120: iaload         
        //   121: istore          segmentPos$iv
        //   123: iload           endIndex$iv
        //   125: iload           segmentOffset$iv
        //   127: iload           segmentSize$iv
        //   129: iadd           
        //   130: invokestatic    java/lang/Math.min:(II)I
        //   133: iload           pos$iv
        //   135: isub           
        //   136: istore          byteCount$iv
        //   138: iload           segmentPos$iv
        //   140: iload           pos$iv
        //   142: iload           segmentOffset$iv
        //   144: isub           
        //   145: iadd           
        //   146: istore          offset$iv
        //   148: aload           $this$forEachSegment$iv
        //   150: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   153: iload           s$iv
        //   155: aaload         
        //   156: iload           offset$iv
        //   158: iload           byteCount$iv
        //   160: istore          17
        //   162: istore          18
        //   164: astore          data
        //   166: iconst_0       
        //   167: istore          $i$a$-forEachSegment--SegmentedByteString$commonRangeEquals$1
        //   169: aload_2         /* other */
        //   170: iload           otherOffset
        //   172: aload           data
        //   174: iload           offset
        //   176: iload           byteCount
        //   178: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.rangeEquals:(I[BII)Z
        //   181: ifne            186
        //   184: iconst_0       
        //   185: ireturn        
        //   186: iload           otherOffset
        //   188: iload           byteCount
        //   190: iadd           
        //   191: istore          otherOffset
        //   193: nop            
        //   194: nop            
        //   195: iload           pos$iv
        //   197: iload           byteCount$iv
        //   199: iadd           
        //   200: istore          pos$iv
        //   202: iinc            s$iv, 1
        //   205: goto            62
        //   208: nop            
        //   209: iconst_1       
        //   210: ireturn        
        //    StackMapTable: 00 07 FC 00 1F 01 01 FF 00 1C 00 0C 07 00 51 01 07 00 84 01 01 01 01 07 00 51 01 01 01 01 00 00 0F 49 01 FF 00 61 00 15 07 00 51 01 07 00 84 01 01 01 01 07 00 51 01 01 01 01 01 01 01 01 01 01 01 07 00 D9 01 00 00 FF 00 15 00 0C 07 00 51 01 07 00 84 01 01 01 01 07 00 51 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean commonRangeEquals(@NotNull final SegmentedByteString $this$commonRangeEquals, final int offset, @NotNull final byte[] other, final int otherOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* other */
        //     7: ldc_w           "other"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore          $i$f$commonRangeEquals
        //    16: iload_1         /* offset */
        //    17: iflt            44
        //    20: iload_1         /* offset */
        //    21: aload_0         /* $this$commonRangeEquals */
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    25: iload           byteCount
        //    27: isub           
        //    28: if_icmpgt       44
        //    31: iload_3         /* otherOffset */
        //    32: iflt            44
        //    35: iload_3         /* otherOffset */
        //    36: aload_2         /* other */
        //    37: arraylength    
        //    38: iload           byteCount
        //    40: isub           
        //    41: if_icmple       46
        //    44: iconst_0       
        //    45: ireturn        
        //    46: iconst_0       
        //    47: istore          otherOffset
        //    49: iload_3         /* otherOffset */
        //    50: istore          otherOffset
        //    52: aload_0         /* $this$commonRangeEquals */
        //    53: astore          7
        //    55: iload_1         /* offset */
        //    56: iload           byteCount
        //    58: iadd           
        //    59: istore          endIndex$iv
        //    61: iconst_0       
        //    62: istore          $i$f$forEachSegment
        //    64: aload           $this$forEachSegment$iv
        //    66: iload_1         /* offset */
        //    67: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    70: istore          s$iv
        //    72: iload_1         /* offset */
        //    73: istore          pos$iv
        //    75: iload           pos$iv
        //    77: iload           endIndex$iv
        //    79: if_icmpge       221
        //    82: iload           s$iv
        //    84: ifne            91
        //    87: iconst_0       
        //    88: goto            101
        //    91: aload           $this$forEachSegment$iv
        //    93: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    96: iload           s$iv
        //    98: iconst_1       
        //    99: isub           
        //   100: iaload         
        //   101: istore          segmentOffset$iv
        //   103: aload           $this$forEachSegment$iv
        //   105: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   108: iload           s$iv
        //   110: iaload         
        //   111: iload           segmentOffset$iv
        //   113: isub           
        //   114: istore          segmentSize$iv
        //   116: aload           $this$forEachSegment$iv
        //   118: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   121: aload           $this$forEachSegment$iv
        //   123: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   126: checkcast       [Ljava/lang/Object;
        //   129: arraylength    
        //   130: iload           s$iv
        //   132: iadd           
        //   133: iaload         
        //   134: istore          segmentPos$iv
        //   136: iload           endIndex$iv
        //   138: iload           segmentOffset$iv
        //   140: iload           segmentSize$iv
        //   142: iadd           
        //   143: invokestatic    java/lang/Math.min:(II)I
        //   146: iload           pos$iv
        //   148: isub           
        //   149: istore          byteCount$iv
        //   151: iload           segmentPos$iv
        //   153: iload           pos$iv
        //   155: iload           segmentOffset$iv
        //   157: isub           
        //   158: iadd           
        //   159: istore          offset$iv
        //   161: aload           $this$forEachSegment$iv
        //   163: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   166: iload           s$iv
        //   168: aaload         
        //   169: iload           offset$iv
        //   171: iload           byteCount$iv
        //   173: istore          17
        //   175: istore          18
        //   177: astore          data
        //   179: iconst_0       
        //   180: istore          $i$a$-forEachSegment--SegmentedByteString$commonRangeEquals$2
        //   182: aload           data
        //   184: iload           offset
        //   186: aload_2         /* other */
        //   187: iload           otherOffset
        //   189: iload           byteCount
        //   191: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.arrayRangeEquals:([BI[BII)Z
        //   194: ifne            199
        //   197: iconst_0       
        //   198: ireturn        
        //   199: iload           otherOffset
        //   201: iload           byteCount
        //   203: iadd           
        //   204: istore          otherOffset
        //   206: nop            
        //   207: nop            
        //   208: iload           pos$iv
        //   210: iload           byteCount$iv
        //   212: iadd           
        //   213: istore          pos$iv
        //   215: iinc            s$iv, 1
        //   218: goto            75
        //   221: nop            
        //   222: iconst_1       
        //   223: ireturn        
        //    StackMapTable: 00 07 FC 00 2C 01 01 FF 00 1C 00 0C 07 00 51 01 07 00 D9 01 01 01 01 07 00 51 01 01 01 01 00 00 0F 49 01 FF 00 61 00 15 07 00 51 01 07 00 D9 01 01 01 01 07 00 51 01 01 01 01 01 01 01 01 01 01 01 07 00 D9 01 00 00 FF 00 15 00 0C 07 00 51 01 07 00 D9 01 01 01 01 07 00 51 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void commonCopyInto(@NotNull final SegmentedByteString $this$commonCopyInto, final int offset, @NotNull final byte[] target, final int targetOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* target */
        //     7: ldc_w           "target"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore          $i$f$commonCopyInto
        //    16: aload_0         /* $this$commonCopyInto */
        //    17: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    20: i2l            
        //    21: iload_1         /* offset */
        //    22: i2l            
        //    23: iload           byteCount
        //    25: i2l            
        //    26: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    29: aload_2         /* target */
        //    30: arraylength    
        //    31: i2l            
        //    32: iload_3         /* targetOffset */
        //    33: i2l            
        //    34: iload           byteCount
        //    36: i2l            
        //    37: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    40: iconst_0       
        //    41: istore          targetOffset
        //    43: iload_3         /* targetOffset */
        //    44: istore          targetOffset
        //    46: aload_0         /* $this$commonCopyInto */
        //    47: astore          7
        //    49: iload_1         /* offset */
        //    50: iload           byteCount
        //    52: iadd           
        //    53: istore          endIndex$iv
        //    55: iconst_0       
        //    56: istore          $i$f$forEachSegment
        //    58: aload           $this$forEachSegment$iv
        //    60: iload_1         /* offset */
        //    61: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    64: istore          s$iv
        //    66: iload_1         /* offset */
        //    67: istore          pos$iv
        //    69: iload           pos$iv
        //    71: iload           endIndex$iv
        //    73: if_icmpge       214
        //    76: iload           s$iv
        //    78: ifne            85
        //    81: iconst_0       
        //    82: goto            95
        //    85: aload           $this$forEachSegment$iv
        //    87: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    90: iload           s$iv
        //    92: iconst_1       
        //    93: isub           
        //    94: iaload         
        //    95: istore          segmentOffset$iv
        //    97: aload           $this$forEachSegment$iv
        //    99: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   102: iload           s$iv
        //   104: iaload         
        //   105: iload           segmentOffset$iv
        //   107: isub           
        //   108: istore          segmentSize$iv
        //   110: aload           $this$forEachSegment$iv
        //   112: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   115: aload           $this$forEachSegment$iv
        //   117: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   120: checkcast       [Ljava/lang/Object;
        //   123: arraylength    
        //   124: iload           s$iv
        //   126: iadd           
        //   127: iaload         
        //   128: istore          segmentPos$iv
        //   130: iload           endIndex$iv
        //   132: iload           segmentOffset$iv
        //   134: iload           segmentSize$iv
        //   136: iadd           
        //   137: invokestatic    java/lang/Math.min:(II)I
        //   140: iload           pos$iv
        //   142: isub           
        //   143: istore          byteCount$iv
        //   145: iload           segmentPos$iv
        //   147: iload           pos$iv
        //   149: iload           segmentOffset$iv
        //   151: isub           
        //   152: iadd           
        //   153: istore          offset$iv
        //   155: aload           $this$forEachSegment$iv
        //   157: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   160: iload           s$iv
        //   162: aaload         
        //   163: iload           offset$iv
        //   165: iload           byteCount$iv
        //   167: istore          17
        //   169: istore          18
        //   171: astore          data
        //   173: iconst_0       
        //   174: istore          $i$a$-forEachSegment--SegmentedByteString$commonCopyInto$1
        //   176: aload           data
        //   178: aload_2         /* target */
        //   179: iload           targetOffset
        //   181: iload           offset
        //   183: iload           offset
        //   185: iload           byteCount
        //   187: iadd           
        //   188: invokestatic    kotlin/collections/ArraysKt.copyInto:([B[BIII)[B
        //   191: pop            
        //   192: iload           targetOffset
        //   194: iload           byteCount
        //   196: iadd           
        //   197: istore          targetOffset
        //   199: nop            
        //   200: nop            
        //   201: iload           pos$iv
        //   203: iload           byteCount$iv
        //   205: iadd           
        //   206: istore          pos$iv
        //   208: iinc            s$iv, 1
        //   211: goto            69
        //   214: nop            
        //   215: return         
        //    StackMapTable: 00 04 FF 00 45 00 0C 07 00 51 01 07 00 D9 01 01 01 01 07 00 51 01 01 01 01 00 00 0F 49 01 FB 00 76
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean commonEquals(@NotNull final SegmentedByteString $this$commonEquals, @Nullable final Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        final int $i$f$commonEquals = 0;
        return other == $this$commonEquals || (other instanceof ByteString && (((ByteString)other).size() == $this$commonEquals.size() && $this$commonEquals.rangeEquals(0, (ByteString)other, 0, $this$commonEquals.size())));
    }
    
    public static final int commonHashCode(@NotNull final SegmentedByteString $this$commonHashCode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonHashCode */
        //     8: iconst_0       
        //     9: istore_2        /* result */
        //    10: aload_0         /* $this$commonHashCode */
        //    11: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getHashCode$okio:()I
        //    14: istore_2        /* result */
        //    15: iload_2         /* result */
        //    16: ifeq            21
        //    19: iload_2         /* result */
        //    20: ireturn        
        //    21: iconst_1       
        //    22: istore_2        /* result */
        //    23: aload_0         /* $this$commonHashCode */
        //    24: astore_3        /* $this$forEachSegment$iv */
        //    25: iconst_0       
        //    26: istore          $i$f$forEachSegment
        //    28: aload_3         /* $this$forEachSegment$iv */
        //    29: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    32: checkcast       [Ljava/lang/Object;
        //    35: arraylength    
        //    36: istore          segmentCount$iv
        //    38: iconst_0       
        //    39: istore          s$iv
        //    41: iconst_0       
        //    42: istore          pos$iv
        //    44: iload           s$iv
        //    46: iload           segmentCount$iv
        //    48: if_icmpge       142
        //    51: aload_3         /* $this$forEachSegment$iv */
        //    52: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    55: iload           segmentCount$iv
        //    57: iload           s$iv
        //    59: iadd           
        //    60: iaload         
        //    61: istore          segmentPos$iv
        //    63: aload_3         /* $this$forEachSegment$iv */
        //    64: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    67: iload           s$iv
        //    69: iaload         
        //    70: istore          nextSegmentOffset$iv
        //    72: aload_3         /* $this$forEachSegment$iv */
        //    73: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    76: iload           s$iv
        //    78: aaload         
        //    79: iload           segmentPos$iv
        //    81: iload           nextSegmentOffset$iv
        //    83: iload           pos$iv
        //    85: isub           
        //    86: istore          10
        //    88: istore          11
        //    90: astore          data
        //    92: iconst_0       
        //    93: istore          $i$a$-forEachSegment--SegmentedByteString$commonHashCode$1
        //    95: iload           offset
        //    97: istore          i
        //    99: iload           offset
        //   101: iload           byteCount
        //   103: iadd           
        //   104: istore          limit
        //   106: iload           i
        //   108: iload           limit
        //   110: if_icmpge       130
        //   113: bipush          31
        //   115: iload_2         /* result */
        //   116: imul           
        //   117: aload           data
        //   119: iload           i
        //   121: baload         
        //   122: iadd           
        //   123: istore_2        /* result */
        //   124: iinc            i, 1
        //   127: goto            106
        //   130: nop            
        //   131: nop            
        //   132: iload           nextSegmentOffset$iv
        //   134: istore          pos$iv
        //   136: iinc            s$iv, 1
        //   139: goto            44
        //   142: nop            
        //   143: aload_0         /* $this$commonHashCode */
        //   144: iload_2         /* result */
        //   145: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.setHashCode$okio:(I)V
        //   148: iload_2         /* result */
        //   149: ireturn        
        //    StackMapTable: 00 05 FD 00 15 01 01 FF 00 16 00 08 07 00 51 01 01 07 00 51 01 01 01 01 00 00 FF 00 3D 00 10 07 00 51 01 01 07 00 51 01 01 01 01 01 01 01 01 07 00 D9 01 01 01 00 00 17 FF 00 0B 00 08 07 00 51 01 01 07 00 51 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
