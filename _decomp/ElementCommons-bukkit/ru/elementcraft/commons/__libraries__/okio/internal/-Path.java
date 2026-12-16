// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Path;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\u001a\u0015\u0010\u0014\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u0017\u0010\u0016\u001a\u00020\u0017*\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\r*\u00020\u000eH\u0080\b\u001a\r\u0010\u001a\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001b\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001c\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\r\u0010\u001f\u001a\u00020\u0001*\u00020\u000eH\u0080\b\u001a\r\u0010 \u001a\u00020\u000e*\u00020\u000eH\u0080\b\u001a\u000f\u0010!\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0015\u0010\"\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001c\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\u000f\u0010'\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0)*\u00020\u000eH\u0080\b\u001a\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010)*\u00020\u000eH\u0080\b\u001a\u0014\u0010+\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\r\u0010,\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\u0014\u0010-\u001a\u0004\u0018\u00010.*\u00020\u000eH\u0080\b¢\u0006\u0002\u0010/\u001a\f\u00100\u001a\u00020\u0017*\u00020\u000eH\u0002\u001a\f\u00101\u001a\u00020\r*\u00020\u000eH\u0002\u001a\u0014\u00102\u001a\u00020\u0017*\u00020&2\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0014\u00103\u001a\u00020\u000e*\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\f\u00104\u001a\u00020\u0001*\u000205H\u0002\u001a\f\u00104\u001a\u00020\u0001*\u00020\u001eH\u0002\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u00066" }, d2 = { "ANY_SLASH", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "getANY_SLASH$annotations", "()V", "BACKSLASH", "getBACKSLASH$annotations", "DOT", "getDOT$annotations", "DOT_DOT", "getDOT_DOT$annotations", "SLASH", "getSLASH$annotations", "indexOfLastSlash", "", "Lru/elementcraft/commons/__libraries__/okio/Path;", "getIndexOfLastSlash", "(Lokio/Path;)I", "slash", "getSlash", "(Lokio/Path;)Lokio/ByteString;", "commonCompareTo", "other", "commonEquals", "", "", "commonHashCode", "commonIsAbsolute", "commonIsRelative", "commonIsRoot", "commonName", "", "commonNameBytes", "commonNormalized", "commonParent", "commonRelativeTo", "commonResolve", "child", "normalize", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "commonRoot", "commonSegments", "", "commonSegmentsBytes", "commonToPath", "commonToString", "commonVolumeLetter", "", "(Lokio/Path;)Ljava/lang/Character;", "lastSegmentIsDotDot", "rootLength", "startsWithVolumeLetterAndColon", "toPath", "toSlash", "", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-Path")
@SourceDebugExtension({ "SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,406:1\n59#1,22:407\n209#1:433\n209#1:434\n1549#2:429\n1620#2,3:430\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n53#1:407,22\n199#1:433\n204#1:434\n53#1:429\n53#1:430,3\n*E\n" })
public final class -Path
{
    @NotNull
    private static final ByteString SLASH;
    @NotNull
    private static final ByteString BACKSLASH;
    @NotNull
    private static final ByteString ANY_SLASH;
    @NotNull
    private static final ByteString DOT;
    @NotNull
    private static final ByteString DOT_DOT;
    
    @Nullable
    public static final Path commonRoot(@NotNull final Path $this$commonRoot) {
        Intrinsics.checkNotNullParameter($this$commonRoot, "<this>");
        final int $i$f$commonRoot = 0;
        final int rootLength = rootLength($this$commonRoot);
        return (rootLength == -1) ? null : new Path($this$commonRoot.getBytes$okio().substring(0, rootLength));
    }
    
    @NotNull
    public static final List<String> commonSegments(@NotNull final Path $this$commonSegments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonSegments */
        //     8: aload_0         /* $this$commonSegments */
        //     9: astore_2        /* $this$commonSegmentsBytes$iv */
        //    10: iconst_0       
        //    11: istore_3        /* $i$f$commonSegmentsBytes */
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/List;
        //    22: astore          result$iv
        //    24: aload_2         /* $this$commonSegmentsBytes$iv */
        //    25: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.access$rootLength:(Lru/elementcraft/commons/__libraries__/okio/Path;)I
        //    28: istore          segmentStart$iv
        //    30: iload           segmentStart$iv
        //    32: iconst_m1      
        //    33: if_icmpne       42
        //    36: iconst_0       
        //    37: istore          segmentStart$iv
        //    39: goto            71
        //    42: iload           segmentStart$iv
        //    44: aload_2         /* $this$commonSegmentsBytes$iv */
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    48: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    51: if_icmpge       71
        //    54: aload_2         /* $this$commonSegmentsBytes$iv */
        //    55: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    58: iload           segmentStart$iv
        //    60: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    63: bipush          92
        //    65: if_icmpne       71
        //    68: iinc            segmentStart$iv, 1
        //    71: iload           segmentStart$iv
        //    73: istore          i$iv
        //    75: aload_2         /* $this$commonSegmentsBytes$iv */
        //    76: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    79: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    82: istore          7
        //    84: iload           i$iv
        //    86: iload           7
        //    88: if_icmpge       153
        //    91: aload_2         /* $this$commonSegmentsBytes$iv */
        //    92: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    95: iload           i$iv
        //    97: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   100: bipush          47
        //   102: if_icmpeq       119
        //   105: aload_2         /* $this$commonSegmentsBytes$iv */
        //   106: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   109: iload           i$iv
        //   111: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   114: bipush          92
        //   116: if_icmpne       147
        //   119: aload           result$iv
        //   121: checkcast       Ljava/util/Collection;
        //   124: aload_2         /* $this$commonSegmentsBytes$iv */
        //   125: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   128: iload           segmentStart$iv
        //   130: iload           i$iv
        //   132: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.substring:(II)Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   135: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   140: pop            
        //   141: iload           i$iv
        //   143: iconst_1       
        //   144: iadd           
        //   145: istore          segmentStart$iv
        //   147: iinc            i$iv, 1
        //   150: goto            84
        //   153: iload           segmentStart$iv
        //   155: aload_2         /* $this$commonSegmentsBytes$iv */
        //   156: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   159: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   162: if_icmpge       192
        //   165: aload           result$iv
        //   167: checkcast       Ljava/util/Collection;
        //   170: aload_2         /* $this$commonSegmentsBytes$iv */
        //   171: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   174: iload           segmentStart$iv
        //   176: aload_2         /* $this$commonSegmentsBytes$iv */
        //   177: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   180: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   183: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.substring:(II)Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   186: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   191: pop            
        //   192: aload           result$iv
        //   194: checkcast       Ljava/lang/Iterable;
        //   197: astore_2       
        //   198: nop            
        //   199: iconst_0       
        //   200: istore_3        /* $i$f$map */
        //   201: aload_2         /* $this$map$iv */
        //   202: astore          4
        //   204: new             Ljava/util/ArrayList;
        //   207: dup            
        //   208: aload_2         /* $this$map$iv */
        //   209: bipush          10
        //   211: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   214: invokespecial   java/util/ArrayList.<init>:(I)V
        //   217: checkcast       Ljava/util/Collection;
        //   220: astore          destination$iv$iv
        //   222: iconst_0       
        //   223: istore          $i$f$mapTo
        //   225: aload           $this$mapTo$iv$iv
        //   227: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   232: astore          7
        //   234: aload           7
        //   236: invokeinterface java/util/Iterator.hasNext:()Z
        //   241: ifeq            284
        //   244: aload           7
        //   246: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   251: astore          item$iv$iv
        //   253: aload           destination$iv$iv
        //   255: aload           item$iv$iv
        //   257: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   260: astore          9
        //   262: astore          11
        //   264: iconst_0       
        //   265: istore          $i$a$-map--Path$commonSegments$1
        //   267: aload           it
        //   269: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.utf8:()Ljava/lang/String;
        //   272: aload           11
        //   274: swap           
        //   275: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   280: pop            
        //   281: goto            234
        //   284: aload           destination$iv$iv
        //   286: checkcast       Ljava/util/List;
        //   289: nop            
        //   290: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 09 FF 00 2A 00 06 07 00 51 01 07 00 51 01 07 00 77 01 00 00 1C FD 00 0C 01 01 22 1B 05 26 FF 00 29 00 08 07 00 51 01 07 00 87 01 07 00 87 07 00 81 01 07 00 96 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final List<ByteString> commonSegmentsBytes(@NotNull final Path $this$commonSegmentsBytes) {
        Intrinsics.checkNotNullParameter($this$commonSegmentsBytes, "<this>");
        final int $i$f$commonSegmentsBytes = 0;
        final List result = new ArrayList();
        int segmentStart = rootLength($this$commonSegmentsBytes);
        if (segmentStart == -1) {
            segmentStart = 0;
        }
        else if (segmentStart < $this$commonSegmentsBytes.getBytes$okio().size() && $this$commonSegmentsBytes.getBytes$okio().getByte(segmentStart) == 92) {
            ++segmentStart;
        }
        for (int i = segmentStart; i < $this$commonSegmentsBytes.getBytes$okio().size(); ++i) {
            if ($this$commonSegmentsBytes.getBytes$okio().getByte(i) == 47 || $this$commonSegmentsBytes.getBytes$okio().getByte(i) == 92) {
                result.add($this$commonSegmentsBytes.getBytes$okio().substring(segmentStart, i));
                segmentStart = i + 1;
            }
        }
        if (segmentStart < $this$commonSegmentsBytes.getBytes$okio().size()) {
            result.add($this$commonSegmentsBytes.getBytes$okio().substring(segmentStart, $this$commonSegmentsBytes.getBytes$okio().size()));
        }
        return result;
    }
    
    private static final int rootLength(final Path $this$rootLength) {
        if ($this$rootLength.getBytes$okio().size() == 0) {
            return -1;
        }
        if ($this$rootLength.getBytes$okio().getByte(0) == 47) {
            return 1;
        }
        if ($this$rootLength.getBytes$okio().getByte(0) == 92) {
            if ($this$rootLength.getBytes$okio().size() > 2 && $this$rootLength.getBytes$okio().getByte(1) == 92) {
                int uncRootEnd = $this$rootLength.getBytes$okio().indexOf(-Path.BACKSLASH, 2);
                if (uncRootEnd == -1) {
                    uncRootEnd = $this$rootLength.getBytes$okio().size();
                }
                return uncRootEnd;
            }
            return 1;
        }
        else {
            if ($this$rootLength.getBytes$okio().size() <= 2 || $this$rootLength.getBytes$okio().getByte(1) != 58 || $this$rootLength.getBytes$okio().getByte(2) != 92) {
                return -1;
            }
            final char c = (char)$this$rootLength.getBytes$okio().getByte(0);
            if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
                return -1;
            }
            return 3;
        }
    }
    
    public static final boolean commonIsAbsolute(@NotNull final Path $this$commonIsAbsolute) {
        Intrinsics.checkNotNullParameter($this$commonIsAbsolute, "<this>");
        final int $i$f$commonIsAbsolute = 0;
        return rootLength($this$commonIsAbsolute) != -1;
    }
    
    public static final boolean commonIsRelative(@NotNull final Path $this$commonIsRelative) {
        Intrinsics.checkNotNullParameter($this$commonIsRelative, "<this>");
        final int $i$f$commonIsRelative = 0;
        return rootLength($this$commonIsRelative) == -1;
    }
    
    @Nullable
    public static final Character commonVolumeLetter(@NotNull final Path $this$commonVolumeLetter) {
        Intrinsics.checkNotNullParameter($this$commonVolumeLetter, "<this>");
        final int $i$f$commonVolumeLetter = 0;
        if (ByteString.indexOf$default($this$commonVolumeLetter.getBytes$okio(), access$getSLASH$p(), 0, 2, null) != -1) {
            return null;
        }
        if ($this$commonVolumeLetter.getBytes$okio().size() < 2) {
            return null;
        }
        if ($this$commonVolumeLetter.getBytes$okio().getByte(1) != 58) {
            return null;
        }
        final char c = (char)$this$commonVolumeLetter.getBytes$okio().getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return c;
    }
    
    private static final int getIndexOfLastSlash(final Path $this$indexOfLastSlash) {
        final int lastSlash = ByteString.lastIndexOf$default($this$indexOfLastSlash.getBytes$okio(), -Path.SLASH, 0, 2, null);
        if (lastSlash != -1) {
            return lastSlash;
        }
        return ByteString.lastIndexOf$default($this$indexOfLastSlash.getBytes$okio(), -Path.BACKSLASH, 0, 2, null);
    }
    
    @NotNull
    public static final ByteString commonNameBytes(@NotNull final Path $this$commonNameBytes) {
        Intrinsics.checkNotNullParameter($this$commonNameBytes, "<this>");
        final int $i$f$commonNameBytes = 0;
        final int lastSlash = getIndexOfLastSlash($this$commonNameBytes);
        return (lastSlash != -1) ? ByteString.substring$default($this$commonNameBytes.getBytes$okio(), lastSlash + 1, 0, 2, null) : (($this$commonNameBytes.volumeLetter() != null && $this$commonNameBytes.getBytes$okio().size() == 2) ? ByteString.EMPTY : $this$commonNameBytes.getBytes$okio());
    }
    
    @NotNull
    public static final String commonName(@NotNull final Path $this$commonName) {
        Intrinsics.checkNotNullParameter($this$commonName, "<this>");
        final int $i$f$commonName = 0;
        return $this$commonName.nameBytes().utf8();
    }
    
    @Nullable
    public static final Path commonParent(@NotNull final Path $this$commonParent) {
        Intrinsics.checkNotNullParameter($this$commonParent, "<this>");
        final int $i$f$commonParent = 0;
        if (Intrinsics.areEqual($this$commonParent.getBytes$okio(), access$getDOT$p()) || Intrinsics.areEqual($this$commonParent.getBytes$okio(), access$getSLASH$p()) || Intrinsics.areEqual($this$commonParent.getBytes$okio(), access$getBACKSLASH$p()) || lastSegmentIsDotDot($this$commonParent)) {
            return null;
        }
        final int lastSlash = getIndexOfLastSlash($this$commonParent);
        if (lastSlash == 2 && $this$commonParent.volumeLetter() != null) {
            if ($this$commonParent.getBytes$okio().size() == 3) {
                return null;
            }
            return new Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 3, 1, null));
        }
        else {
            if (lastSlash == 1 && $this$commonParent.getBytes$okio().startsWith(access$getBACKSLASH$p())) {
                return null;
            }
            if (lastSlash == -1 && $this$commonParent.volumeLetter() != null) {
                if ($this$commonParent.getBytes$okio().size() == 2) {
                    return null;
                }
                return new Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 2, 1, null));
            }
            else {
                if (lastSlash == -1) {
                    return new Path(access$getDOT$p());
                }
                if (lastSlash == 0) {
                    return new Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, 1, 1, null));
                }
                return new Path(ByteString.substring$default($this$commonParent.getBytes$okio(), 0, lastSlash, 1, null));
            }
        }
    }
    
    private static final boolean lastSegmentIsDotDot(final Path $this$lastSegmentIsDotDot) {
        if ($this$lastSegmentIsDotDot.getBytes$okio().endsWith(-Path.DOT_DOT)) {
            if ($this$lastSegmentIsDotDot.getBytes$okio().size() == 2) {
                return true;
            }
            if ($this$lastSegmentIsDotDot.getBytes$okio().rangeEquals($this$lastSegmentIsDotDot.getBytes$okio().size() - 3, -Path.SLASH, 0, 1)) {
                return true;
            }
            if ($this$lastSegmentIsDotDot.getBytes$okio().rangeEquals($this$lastSegmentIsDotDot.getBytes$okio().size() - 3, -Path.BACKSLASH, 0, 1)) {
                return true;
            }
        }
        return false;
    }
    
    public static final boolean commonIsRoot(@NotNull final Path $this$commonIsRoot) {
        Intrinsics.checkNotNullParameter($this$commonIsRoot, "<this>");
        final int $i$f$commonIsRoot = 0;
        return rootLength($this$commonIsRoot) == $this$commonIsRoot.getBytes$okio().size();
    }
    
    @NotNull
    public static final Path commonResolve(@NotNull final Path $this$commonResolve, @NotNull final String child, final boolean normalize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* child */
        //     7: ldc_w           "child"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_3        /* $i$f$commonResolve */
        //    15: aload_0         /* $this$commonResolve */
        //    16: astore          4
        //    18: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    21: dup            
        //    22: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    25: aload_1         /* child */
        //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeUtf8:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    29: astore          child$iv
        //    31: iconst_0       
        //    32: istore          $i$f$commonResolve
        //    34: aload           $this$commonResolve$iv
        //    36: aload           child$iv
        //    38: iconst_0       
        //    39: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    42: iload_2         /* normalize */
        //    43: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    46: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Path commonResolve(@NotNull final Path $this$commonResolve, @NotNull final ByteString child, final boolean normalize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* child */
        //     7: ldc_w           "child"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: iconst_0       
        //    14: istore_3        /* $i$f$commonResolve */
        //    15: aload_0         /* $this$commonResolve */
        //    16: astore          4
        //    18: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    21: dup            
        //    22: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    25: aload_1         /* child */
        //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.write:(Lru/elementcraft/commons/__libraries__/okio/ByteString;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    29: astore          child$iv
        //    31: iconst_0       
        //    32: istore          $i$f$commonResolve
        //    34: aload           $this$commonResolve$iv
        //    36: aload           child$iv
        //    38: iconst_0       
        //    39: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    42: iload_2         /* normalize */
        //    43: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    46: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Path commonResolve(@NotNull final Path $this$commonResolve, @NotNull final Buffer child, final boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        final int $i$f$commonResolve = 0;
        return commonResolve($this$commonResolve, toPath(child, false), normalize);
    }
    
    @NotNull
    public static final Path commonResolve(@NotNull final Path $this$commonResolve, @NotNull final Path child, final boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonResolve, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.isAbsolute() || child.volumeLetter() != null) {
            return child;
        }
        ByteString byteString;
        if ((byteString = getSlash($this$commonResolve)) == null && (byteString = getSlash(child)) == null) {
            byteString = toSlash(Path.DIRECTORY_SEPARATOR);
        }
        final ByteString slash = byteString;
        final Buffer buffer = new Buffer();
        buffer.write($this$commonResolve.getBytes$okio());
        if (buffer.size() > 0L) {
            buffer.write(slash);
        }
        buffer.write(child.getBytes$okio());
        return toPath(buffer, normalize);
    }
    
    @NotNull
    public static final Path commonRelativeTo(@NotNull final Path $this$commonRelativeTo, @NotNull final Path other) {
        Intrinsics.checkNotNullParameter($this$commonRelativeTo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonRelativeTo = 0;
        if (!Intrinsics.areEqual($this$commonRelativeTo.getRoot(), other.getRoot())) {
            final int n = 0;
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + $this$commonRelativeTo + " and " + other).toString());
        }
        List thisSegments;
        List otherSegments;
        int firstNewSegmentIndex;
        int minSegmentsSize;
        for (thisSegments = $this$commonRelativeTo.getSegmentsBytes(), otherSegments = other.getSegmentsBytes(), firstNewSegmentIndex = 0, minSegmentsSize = Math.min(thisSegments.size(), otherSegments.size()); firstNewSegmentIndex < minSegmentsSize && Intrinsics.areEqual(thisSegments.get(firstNewSegmentIndex), otherSegments.get(firstNewSegmentIndex)); ++firstNewSegmentIndex) {}
        if (firstNewSegmentIndex == minSegmentsSize && $this$commonRelativeTo.getBytes$okio().size() == other.getBytes$okio().size()) {
            return Path.Companion.get$default(Path.Companion, ".", false, 1, null);
        }
        if (otherSegments.subList(firstNewSegmentIndex, otherSegments.size()).indexOf(access$getDOT_DOT$p()) != -1) {
            final int n2 = 0;
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + $this$commonRelativeTo + " and " + other).toString());
        }
        final Buffer buffer = new Buffer();
        ByteString byteString;
        if ((byteString = getSlash(other)) == null && (byteString = getSlash($this$commonRelativeTo)) == null) {
            byteString = toSlash(Path.DIRECTORY_SEPARATOR);
        }
        final ByteString slash = byteString;
        for (int i = firstNewSegmentIndex; i < otherSegments.size(); ++i) {
            buffer.write(access$getDOT_DOT$p());
            buffer.write(slash);
        }
        for (int i = firstNewSegmentIndex; i < thisSegments.size(); ++i) {
            buffer.write((ByteString)thisSegments.get(i));
            buffer.write(slash);
        }
        return toPath(buffer, false);
    }
    
    @NotNull
    public static final Path commonNormalized(@NotNull final Path $this$commonNormalized) {
        Intrinsics.checkNotNullParameter($this$commonNormalized, "<this>");
        final int $i$f$commonNormalized = 0;
        return Path.Companion.get($this$commonNormalized.toString(), true);
    }
    
    private static final ByteString getSlash(final Path $this$slash) {
        return (ByteString.indexOf$default($this$slash.getBytes$okio(), -Path.SLASH, 0, 2, null) != -1) ? -Path.SLASH : ((ByteString.indexOf$default($this$slash.getBytes$okio(), -Path.BACKSLASH, 0, 2, null) != -1) ? -Path.BACKSLASH : null);
    }
    
    public static final int commonCompareTo(@NotNull final Path $this$commonCompareTo, @NotNull final Path other) {
        Intrinsics.checkNotNullParameter($this$commonCompareTo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonCompareTo = 0;
        return $this$commonCompareTo.getBytes$okio().compareTo(other.getBytes$okio());
    }
    
    public static final boolean commonEquals(@NotNull final Path $this$commonEquals, @Nullable final Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        final int $i$f$commonEquals = 0;
        return other instanceof Path && Intrinsics.areEqual(((Path)other).getBytes$okio(), $this$commonEquals.getBytes$okio());
    }
    
    public static final int commonHashCode(@NotNull final Path $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        final int $i$f$commonHashCode = 0;
        return $this$commonHashCode.getBytes$okio().hashCode();
    }
    
    @NotNull
    public static final String commonToString(@NotNull final Path $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        final int $i$f$commonToString = 0;
        return $this$commonToString.getBytes$okio().utf8();
    }
    
    @NotNull
    public static final Path commonToPath(@NotNull final String $this$commonToPath, final boolean normalize) {
        Intrinsics.checkNotNullParameter($this$commonToPath, "<this>");
        return toPath(new Buffer().writeUtf8($this$commonToPath), normalize);
    }
    
    @NotNull
    public static final Path toPath(@NotNull final Buffer $this$toPath, final boolean normalize) {
        Intrinsics.checkNotNullParameter($this$toPath, "<this>");
        ByteString slash = null;
        final Buffer result = new Buffer();
        int leadingSlashCount = 0;
        while ($this$toPath.rangeEquals(0L, -Path.SLASH) || $this$toPath.rangeEquals(0L, -Path.BACKSLASH)) {
            final byte byte1 = $this$toPath.readByte();
            ByteString slash2;
            if ((slash2 = slash) == null) {
                slash2 = toSlash(byte1);
            }
            slash = slash2;
            ++leadingSlashCount;
        }
        final boolean windowsUncPath = leadingSlashCount >= 2 && Intrinsics.areEqual(slash, -Path.BACKSLASH);
        if (windowsUncPath) {
            final Buffer buffer = result;
            final ByteString byteString = slash;
            Intrinsics.checkNotNull(byteString);
            buffer.write(byteString);
            result.write(slash);
        }
        else if (leadingSlashCount > 0) {
            final Buffer buffer2 = result;
            final ByteString byteString2 = slash;
            Intrinsics.checkNotNull(byteString2);
            buffer2.write(byteString2);
        }
        else {
            final long limit = $this$toPath.indexOfElement(-Path.ANY_SLASH);
            ByteString byteString3;
            if ((byteString3 = slash) == null) {
                byteString3 = ((limit == -1L) ? toSlash(Path.DIRECTORY_SEPARATOR) : toSlash($this$toPath.getByte(limit)));
            }
            slash = byteString3;
            if (startsWithVolumeLetterAndColon($this$toPath, slash)) {
                if (limit == 2L) {
                    result.write($this$toPath, 3L);
                }
                else {
                    result.write($this$toPath, 2L);
                }
            }
        }
        final boolean absolute = result.size() > 0L;
        final List canonicalParts = new ArrayList();
        while (!$this$toPath.exhausted()) {
            final long limit2 = $this$toPath.indexOfElement(-Path.ANY_SLASH);
            ByteString part = null;
            if (limit2 == -1L) {
                part = $this$toPath.readByteString();
            }
            else {
                part = $this$toPath.readByteString(limit2);
                $this$toPath.readByte();
            }
            if (Intrinsics.areEqual(part, -Path.DOT_DOT)) {
                if (absolute && canonicalParts.isEmpty()) {
                    continue;
                }
                if (!normalize || (!absolute && (canonicalParts.isEmpty() || Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List<?>)canonicalParts), -Path.DOT_DOT)))) {
                    canonicalParts.add(part);
                }
                else {
                    if (windowsUncPath && canonicalParts.size() == 1) {
                        continue;
                    }
                    CollectionsKt__MutableCollectionsKt.removeLastOrNull((List<Object>)canonicalParts);
                }
            }
            else {
                if (Intrinsics.areEqual(part, -Path.DOT) || Intrinsics.areEqual(part, ByteString.EMPTY)) {
                    continue;
                }
                canonicalParts.add(part);
            }
        }
        for (int i = 0; i < canonicalParts.size(); ++i) {
            if (i > 0) {
                result.write(slash);
            }
            result.write((ByteString)canonicalParts.get(i));
        }
        if (result.size() == 0L) {
            result.write(-Path.DOT);
        }
        return new Path(result.readByteString());
    }
    
    private static final ByteString toSlash(final String $this$toSlash) {
        ByteString byteString;
        if (Intrinsics.areEqual($this$toSlash, "/")) {
            byteString = -Path.SLASH;
        }
        else {
            if (!Intrinsics.areEqual($this$toSlash, "\\")) {
                throw new IllegalArgumentException("not a directory separator: " + $this$toSlash);
            }
            byteString = -Path.BACKSLASH;
        }
        return byteString;
    }
    
    private static final ByteString toSlash(final byte $this$toSlash) {
        return switch ($this$toSlash) {
            case 47 -> -Path.SLASH;
            case 92 -> -Path.BACKSLASH;
            default -> throw new IllegalArgumentException("not a directory separator: " + $this$toSlash);
        };
    }
    
    private static final boolean startsWithVolumeLetterAndColon(final Buffer $this$startsWithVolumeLetterAndColon, final ByteString slash) {
        if (!Intrinsics.areEqual(slash, -Path.BACKSLASH)) {
            return false;
        }
        if ($this$startsWithVolumeLetterAndColon.size() < 2L) {
            return false;
        }
        if ($this$startsWithVolumeLetterAndColon.getByte(1L) != 58) {
            return false;
        }
        final char b = (char)$this$startsWithVolumeLetterAndColon.getByte(0L);
        return ('a' <= b && b < '{') || ('A' <= b && b < '[');
    }
    
    public static final /* synthetic */ ByteString access$getSLASH$p() {
        return -Path.SLASH;
    }
    
    public static final /* synthetic */ ByteString access$getDOT$p() {
        return -Path.DOT;
    }
    
    public static final /* synthetic */ ByteString access$getBACKSLASH$p() {
        return -Path.BACKSLASH;
    }
    
    public static final /* synthetic */ ByteString access$getDOT_DOT$p() {
        return -Path.DOT_DOT;
    }
    
    static {
        SLASH = ByteString.Companion.encodeUtf8("/");
        BACKSLASH = ByteString.Companion.encodeUtf8("\\");
        ANY_SLASH = ByteString.Companion.encodeUtf8("/\\");
        DOT = ByteString.Companion.encodeUtf8(".");
        DOT_DOT = ByteString.Companion.encodeUtf8("..");
    }
}
