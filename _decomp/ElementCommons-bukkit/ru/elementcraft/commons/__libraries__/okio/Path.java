// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import java.nio.file.Paths;
import java.io.File;
import kotlin.jvm.JvmName;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.internal.-Path;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001.B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0000H\u0096\u0002J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\rH\u0087\u0002¢\u0006\u0002\b\"J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0002\b\"J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0002\b\"J\u0013\u0010#\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010$H\u0096\u0002J\b\u0010%\u001a\u00020\u001eH\u0016J\u0006\u0010&\u001a\u00020\u0000J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000J\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020\bJ\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\bJ\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\bJ\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u0006/" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Path;", "", "bytes", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "(Lokio/ByteString;)V", "getBytes$okio", "()Lokio/ByteString;", "isAbsolute", "", "()Z", "isRelative", "isRoot", "name", "", "()Ljava/lang/String;", "nameBytes", "parent", "()Lokio/Path;", "root", "getRoot", "segments", "", "getSegments", "()Ljava/util/List;", "segmentsBytes", "getSegmentsBytes", "volumeLetter", "", "()Ljava/lang/Character;", "compareTo", "", "other", "div", "child", "resolve", "equals", "", "hashCode", "normalized", "relativeTo", "normalize", "toFile", "Ljava/io/File;", "toNioPath", "Ljava/nio/file/Path;", "toString", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/Path\n+ 2 Path.kt\nokio/internal/-Path\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n45#2,3:133\n53#2,28:136\n59#2,22:168\n112#2:190\n117#2:191\n122#2,6:192\n139#2,5:198\n149#2:203\n154#2,25:204\n194#2:229\n199#2,11:230\n204#2,6:241\n199#2,11:247\n204#2,6:258\n228#2,36:264\n268#2:300\n282#2:301\n287#2:302\n292#2:303\n297#2:304\n1549#3:164\n1620#3,3:165\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/Path\n*L\n44#1:133,3\n47#1:136,28\n50#1:168,22\n53#1:190\n56#1:191\n60#1:192,6\n64#1:198,5\n68#1:203\n72#1:204,25\n75#1:229\n78#1:230,11\n81#1:241,6\n87#1:247,11\n90#1:258,6\n95#1:264,36\n97#1:300\n104#1:301\n106#1:302\n108#1:303\n110#1:304\n47#1:164\n47#1:165,3\n*E\n" })
public final class Path implements Comparable<Path>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final ByteString bytes;
    @JvmField
    @NotNull
    public static final String DIRECTORY_SEPARATOR;
    
    public Path(@NotNull final ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.bytes = bytes;
    }
    
    @NotNull
    public final ByteString getBytes$okio() {
        return this.bytes;
    }
    
    @Nullable
    public final Path getRoot() {
        final Path $this$commonRoot$iv = this;
        final int $i$f$commonRoot = 0;
        final int rootLength$iv = -Path.access$rootLength($this$commonRoot$iv);
        return (rootLength$iv == -1) ? null : new Path($this$commonRoot$iv.getBytes$okio().substring(0, rootLength$iv));
    }
    
    @NotNull
    public final List<String> getSegments() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonSegments$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonSegments */
        //     4: aload_1         /* $this$commonSegments$iv */
        //     5: astore_3        /* $this$commonSegmentsBytes$iv$iv */
        //     6: iconst_0       
        //     7: istore          $i$f$commonSegmentsBytes
        //     9: new             Ljava/util/ArrayList;
        //    12: dup            
        //    13: invokespecial   java/util/ArrayList.<init>:()V
        //    16: checkcast       Ljava/util/List;
        //    19: astore          result$iv$iv
        //    21: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //    22: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.access$rootLength:(Lru/elementcraft/commons/__libraries__/okio/Path;)I
        //    25: istore          segmentStart$iv$iv
        //    27: iload           segmentStart$iv$iv
        //    29: iconst_m1      
        //    30: if_icmpne       39
        //    33: iconst_0       
        //    34: istore          segmentStart$iv$iv
        //    36: goto            68
        //    39: iload           segmentStart$iv$iv
        //    41: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //    42: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    48: if_icmpge       68
        //    51: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //    52: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    55: iload           segmentStart$iv$iv
        //    57: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    60: bipush          92
        //    62: if_icmpne       68
        //    65: iinc            segmentStart$iv$iv, 1
        //    68: iload           segmentStart$iv$iv
        //    70: istore          i$iv$iv
        //    72: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //    73: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    76: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    79: istore          8
        //    81: iload           i$iv$iv
        //    83: iload           8
        //    85: if_icmpge       150
        //    88: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //    89: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    92: iload           i$iv$iv
        //    94: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    97: bipush          47
        //    99: if_icmpeq       116
        //   102: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //   103: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   106: iload           i$iv$iv
        //   108: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   111: bipush          92
        //   113: if_icmpne       144
        //   116: aload           result$iv$iv
        //   118: checkcast       Ljava/util/Collection;
        //   121: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //   122: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   125: iload           segmentStart$iv$iv
        //   127: iload           i$iv$iv
        //   129: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.substring:(II)Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: iload           i$iv$iv
        //   140: iconst_1       
        //   141: iadd           
        //   142: istore          segmentStart$iv$iv
        //   144: iinc            i$iv$iv, 1
        //   147: goto            81
        //   150: iload           segmentStart$iv$iv
        //   152: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //   153: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   156: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   159: if_icmpge       189
        //   162: aload           result$iv$iv
        //   164: checkcast       Ljava/util/Collection;
        //   167: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //   168: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   171: iload           segmentStart$iv$iv
        //   173: aload_3         /* $this$commonSegmentsBytes$iv$iv */
        //   174: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.getBytes$okio:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   177: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   180: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.substring:(II)Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   183: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   188: pop            
        //   189: aload           result$iv$iv
        //   191: checkcast       Ljava/lang/Iterable;
        //   194: astore_3       
        //   195: nop            
        //   196: iconst_0       
        //   197: istore          $i$f$map
        //   199: aload_3         /* $this$map$iv$iv */
        //   200: astore          5
        //   202: new             Ljava/util/ArrayList;
        //   205: dup            
        //   206: aload_3         /* $this$map$iv$iv */
        //   207: bipush          10
        //   209: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   212: invokespecial   java/util/ArrayList.<init>:(I)V
        //   215: checkcast       Ljava/util/Collection;
        //   218: astore          destination$iv$iv$iv
        //   220: iconst_0       
        //   221: istore          $i$f$mapTo
        //   223: aload           $this$mapTo$iv$iv$iv
        //   225: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   230: astore          8
        //   232: aload           8
        //   234: invokeinterface java/util/Iterator.hasNext:()Z
        //   239: ifeq            282
        //   242: aload           8
        //   244: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   249: astore          item$iv$iv$iv
        //   251: aload           destination$iv$iv$iv
        //   253: aload           item$iv$iv$iv
        //   255: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   258: astore          10
        //   260: astore          11
        //   262: iconst_0       
        //   263: istore          $i$a$-map--Path$commonSegments$1$iv
        //   265: aload           it$iv
        //   267: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.utf8:()Ljava/lang/String;
        //   270: aload           11
        //   272: swap           
        //   273: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   278: pop            
        //   279: goto            232
        //   282: aload           destination$iv$iv$iv
        //   284: checkcast       Ljava/util/List;
        //   287: nop            
        //   288: nop            
        //   289: areturn        
        //    Signature:
        //  ()Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 09 FF 00 27 00 07 07 00 02 07 00 02 01 07 00 02 01 07 00 73 01 00 00 1C FD 00 0C 01 01 22 1B 05 26 FF 00 2A 00 09 07 00 02 07 00 02 01 07 00 83 01 07 00 83 07 00 7D 01 07 00 92 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<ByteString> getSegmentsBytes() {
        final Path $this$commonSegmentsBytes$iv = this;
        final int $i$f$commonSegmentsBytes = 0;
        final List result$iv = new ArrayList();
        int segmentStart$iv = -Path.access$rootLength($this$commonSegmentsBytes$iv);
        if (segmentStart$iv == -1) {
            segmentStart$iv = 0;
        }
        else if (segmentStart$iv < $this$commonSegmentsBytes$iv.getBytes$okio().size() && $this$commonSegmentsBytes$iv.getBytes$okio().getByte(segmentStart$iv) == 92) {
            ++segmentStart$iv;
        }
        for (int i$iv = segmentStart$iv; i$iv < $this$commonSegmentsBytes$iv.getBytes$okio().size(); ++i$iv) {
            if ($this$commonSegmentsBytes$iv.getBytes$okio().getByte(i$iv) == 47 || $this$commonSegmentsBytes$iv.getBytes$okio().getByte(i$iv) == 92) {
                result$iv.add($this$commonSegmentsBytes$iv.getBytes$okio().substring(segmentStart$iv, i$iv));
                segmentStart$iv = i$iv + 1;
            }
        }
        if (segmentStart$iv < $this$commonSegmentsBytes$iv.getBytes$okio().size()) {
            result$iv.add($this$commonSegmentsBytes$iv.getBytes$okio().substring(segmentStart$iv, $this$commonSegmentsBytes$iv.getBytes$okio().size()));
        }
        return result$iv;
    }
    
    public final boolean isAbsolute() {
        final Path $this$commonIsAbsolute$iv = this;
        final int $i$f$commonIsAbsolute = 0;
        return -Path.access$rootLength($this$commonIsAbsolute$iv) != -1;
    }
    
    public final boolean isRelative() {
        final Path $this$commonIsRelative$iv = this;
        final int $i$f$commonIsRelative = 0;
        return -Path.access$rootLength($this$commonIsRelative$iv) == -1;
    }
    
    @JvmName(name = "volumeLetter")
    @Nullable
    public final Character volumeLetter() {
        final Path $this$commonVolumeLetter$iv = this;
        final int $i$f$commonVolumeLetter = 0;
        Character c;
        if (ByteString.indexOf$default($this$commonVolumeLetter$iv.getBytes$okio(), -Path.access$getSLASH$p(), 0, 2, null) != -1) {
            c = null;
        }
        else if ($this$commonVolumeLetter$iv.getBytes$okio().size() < 2) {
            c = null;
        }
        else if ($this$commonVolumeLetter$iv.getBytes$okio().getByte(1) != 58) {
            c = null;
        }
        else {
            final char c$iv = (char)$this$commonVolumeLetter$iv.getBytes$okio().getByte(0);
            c = ((('a' > c$iv || c$iv >= '{') && ('A' > c$iv || c$iv >= '[')) ? null : Character.valueOf(c$iv));
        }
        return c;
    }
    
    @JvmName(name = "nameBytes")
    @NotNull
    public final ByteString nameBytes() {
        final Path $this$commonNameBytes$iv = this;
        final int $i$f$commonNameBytes = 0;
        final int lastSlash$iv = -Path.access$getIndexOfLastSlash($this$commonNameBytes$iv);
        return (lastSlash$iv != -1) ? ByteString.substring$default($this$commonNameBytes$iv.getBytes$okio(), lastSlash$iv + 1, 0, 2, null) : (($this$commonNameBytes$iv.volumeLetter() != null && $this$commonNameBytes$iv.getBytes$okio().size() == 2) ? ByteString.EMPTY : $this$commonNameBytes$iv.getBytes$okio());
    }
    
    @JvmName(name = "name")
    @NotNull
    public final String name() {
        final Path $this$commonName$iv = this;
        final int $i$f$commonName = 0;
        return $this$commonName$iv.nameBytes().utf8();
    }
    
    @JvmName(name = "parent")
    @Nullable
    public final Path parent() {
        final Path $this$commonParent$iv = this;
        final int $i$f$commonParent = 0;
        Path path;
        if (Intrinsics.areEqual($this$commonParent$iv.getBytes$okio(), -Path.access$getDOT$p()) || Intrinsics.areEqual($this$commonParent$iv.getBytes$okio(), -Path.access$getSLASH$p()) || Intrinsics.areEqual($this$commonParent$iv.getBytes$okio(), -Path.access$getBACKSLASH$p()) || -Path.access$lastSegmentIsDotDot($this$commonParent$iv)) {
            path = null;
        }
        else {
            final int lastSlash$iv = -Path.access$getIndexOfLastSlash($this$commonParent$iv);
            path = ((lastSlash$iv == 2 && $this$commonParent$iv.volumeLetter() != null) ? (($this$commonParent$iv.getBytes$okio().size() == 3) ? null : new Path(ByteString.substring$default($this$commonParent$iv.getBytes$okio(), 0, 3, 1, null))) : ((lastSlash$iv == 1 && $this$commonParent$iv.getBytes$okio().startsWith(-Path.access$getBACKSLASH$p())) ? null : ((lastSlash$iv == -1 && $this$commonParent$iv.volumeLetter() != null) ? (($this$commonParent$iv.getBytes$okio().size() == 2) ? null : new Path(ByteString.substring$default($this$commonParent$iv.getBytes$okio(), 0, 2, 1, null))) : ((lastSlash$iv == -1) ? new Path(-Path.access$getDOT$p()) : ((lastSlash$iv == 0) ? new Path(ByteString.substring$default($this$commonParent$iv.getBytes$okio(), 0, 1, 1, null)) : new Path(ByteString.substring$default($this$commonParent$iv.getBytes$okio(), 0, lastSlash$iv, 1, null)))))));
        }
        return path;
    }
    
    public final boolean isRoot() {
        final Path $this$commonIsRoot$iv = this;
        final int $i$f$commonIsRoot = 0;
        return -Path.access$rootLength($this$commonIsRoot$iv) == $this$commonIsRoot$iv.getBytes$okio().size();
    }
    
    @JvmName(name = "resolve")
    @NotNull
    public final Path resolve(@NotNull final String child) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "child"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2       
        //     8: iconst_0       
        //     9: istore_3        /* normalize$iv */
        //    10: iconst_0       
        //    11: istore          $i$f$commonResolve
        //    13: aload_2         /* $this$commonResolve$iv */
        //    14: astore          5
        //    16: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    19: dup            
        //    20: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    23: aload_1         /* child */
        //    24: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeUtf8:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    27: astore          child$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$commonResolve
        //    32: aload           $this$commonResolve$iv$iv
        //    34: aload           child$iv$iv
        //    36: iconst_0       
        //    37: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    40: iload_3         /* normalize$iv */
        //    41: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    44: nop            
        //    45: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmName(name = "resolve")
    @NotNull
    public final Path resolve(@NotNull final ByteString child) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "child"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2       
        //     8: iconst_0       
        //     9: istore_3        /* normalize$iv */
        //    10: iconst_0       
        //    11: istore          $i$f$commonResolve
        //    13: aload_2         /* $this$commonResolve$iv */
        //    14: astore          5
        //    16: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    19: dup            
        //    20: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    23: aload_1         /* child */
        //    24: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.write:(Lru/elementcraft/commons/__libraries__/okio/ByteString;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    27: astore          child$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$commonResolve
        //    32: aload           $this$commonResolve$iv$iv
        //    34: aload           child$iv$iv
        //    36: iconst_0       
        //    37: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    40: iload_3         /* normalize$iv */
        //    41: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    44: nop            
        //    45: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmName(name = "resolve")
    @NotNull
    public final Path resolve(@NotNull final Path child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return -Path.commonResolve(this, child, false);
    }
    
    @NotNull
    public final Path resolve(@NotNull final String child, final boolean normalize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "child"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_3        /* $this$commonResolve$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$commonResolve
        //    11: aload_3         /* $this$commonResolve$iv */
        //    12: astore          5
        //    14: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    17: dup            
        //    18: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    21: aload_1         /* child */
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeUtf8:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    25: astore          child$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$commonResolve
        //    30: aload           $this$commonResolve$iv$iv
        //    32: aload           child$iv$iv
        //    34: iconst_0       
        //    35: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    38: iload_2         /* normalize */
        //    39: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    42: nop            
        //    43: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Path resolve(@NotNull final ByteString child, final boolean normalize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "child"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_3        /* $this$commonResolve$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$commonResolve
        //    11: aload_3         /* $this$commonResolve$iv */
        //    12: astore          5
        //    14: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    17: dup            
        //    18: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    21: aload_1         /* child */
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.write:(Lru/elementcraft/commons/__libraries__/okio/ByteString;)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    25: astore          child$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$commonResolve
        //    30: aload           $this$commonResolve$iv$iv
        //    32: aload           child$iv$iv
        //    34: iconst_0       
        //    35: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.toPath:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    38: iload_2         /* normalize */
        //    39: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Path.commonResolve:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;Z)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    42: nop            
        //    43: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Path resolve(@NotNull final Path child, final boolean normalize) {
        Intrinsics.checkNotNullParameter(child, "child");
        return -Path.commonResolve(this, child, normalize);
    }
    
    @NotNull
    public final Path relativeTo(@NotNull final Path other) {
        Intrinsics.checkNotNullParameter(other, "other");
        final Path $this$commonRelativeTo$iv = this;
        final int $i$f$commonRelativeTo = 0;
        if (!Intrinsics.areEqual($this$commonRelativeTo$iv.getRoot(), other.getRoot())) {
            final int n = 0;
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + $this$commonRelativeTo$iv + " and " + other).toString());
        }
        List thisSegments$iv;
        List otherSegments$iv;
        int firstNewSegmentIndex$iv;
        int minSegmentsSize$iv;
        for (thisSegments$iv = $this$commonRelativeTo$iv.getSegmentsBytes(), otherSegments$iv = other.getSegmentsBytes(), firstNewSegmentIndex$iv = 0, minSegmentsSize$iv = Math.min(thisSegments$iv.size(), otherSegments$iv.size()); firstNewSegmentIndex$iv < minSegmentsSize$iv && Intrinsics.areEqual(thisSegments$iv.get(firstNewSegmentIndex$iv), otherSegments$iv.get(firstNewSegmentIndex$iv)); ++firstNewSegmentIndex$iv) {}
        Path path;
        if (firstNewSegmentIndex$iv == minSegmentsSize$iv && $this$commonRelativeTo$iv.getBytes$okio().size() == other.getBytes$okio().size()) {
            path = Path.Companion.get$default(Path.Companion, ".", false, 1, null);
        }
        else {
            if (otherSegments$iv.subList(firstNewSegmentIndex$iv, otherSegments$iv.size()).indexOf(-Path.access$getDOT_DOT$p()) != -1) {
                final int n2 = 0;
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + $this$commonRelativeTo$iv + " and " + other).toString());
            }
            final Buffer buffer$iv = new Buffer();
            ByteString byteString;
            if ((byteString = -Path.access$getSlash(other)) == null && (byteString = -Path.access$getSlash($this$commonRelativeTo$iv)) == null) {
                byteString = -Path.access$toSlash(Path.DIRECTORY_SEPARATOR);
            }
            final ByteString slash$iv = byteString;
            for (int i$iv = firstNewSegmentIndex$iv; i$iv < otherSegments$iv.size(); ++i$iv) {
                buffer$iv.write(-Path.access$getDOT_DOT$p());
                buffer$iv.write(slash$iv);
            }
            for (int i$iv = firstNewSegmentIndex$iv; i$iv < thisSegments$iv.size(); ++i$iv) {
                buffer$iv.write((ByteString)thisSegments$iv.get(i$iv));
                buffer$iv.write(slash$iv);
            }
            path = -Path.toPath(buffer$iv, false);
        }
        return path;
    }
    
    @NotNull
    public final Path normalized() {
        final Path $this$commonNormalized$iv = this;
        final int $i$f$commonNormalized = 0;
        return Path.Companion.get($this$commonNormalized$iv.toString(), true);
    }
    
    @NotNull
    public final File toFile() {
        return new File(this.toString());
    }
    
    @NotNull
    public final java.nio.file.Path toNioPath() {
        final java.nio.file.Path value = Paths.get(this.toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public int compareTo(@NotNull final Path other) {
        Intrinsics.checkNotNullParameter(other, "other");
        final Path $this$commonCompareTo$iv = this;
        final int $i$f$commonCompareTo = 0;
        return $this$commonCompareTo$iv.getBytes$okio().compareTo(other.getBytes$okio());
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final Path $this$commonEquals$iv = this;
        final int $i$f$commonEquals = 0;
        return other instanceof Path && Intrinsics.areEqual(((Path)other).getBytes$okio(), $this$commonEquals$iv.getBytes$okio());
    }
    
    @Override
    public int hashCode() {
        final Path $this$commonHashCode$iv = this;
        final int $i$f$commonHashCode = 0;
        return $this$commonHashCode$iv.getBytes$okio().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        final Path $this$commonToString$iv = this;
        final int $i$f$commonToString = 0;
        return $this$commonToString$iv.getBytes$okio().utf8();
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final String $this$get, final boolean normalize) {
        return Path.Companion.get($this$get, normalize);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final File $this$get, final boolean normalize) {
        return Path.Companion.get($this$get, normalize);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final java.nio.file.Path $this$get, final boolean normalize) {
        return Path.Companion.get($this$get, normalize);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final String $this$get) {
        return Path.Companion.get($this$get);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final File $this$get) {
        return Path.Companion.get($this$get);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @JvmOverloads
    @NotNull
    public static final Path get(@NotNull final java.nio.file.Path $this$get) {
        return Path.Companion.get($this$get);
    }
    
    static {
        Companion = new Companion(null);
        final String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        DIRECTORY_SEPARATOR = separator;
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nJ\u001b\u0010\u0005\u001a\u00020\u0006*\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nJ\u001b\u0010\f\u001a\u00020\u0006*\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Path$Companion;", "", "()V", "DIRECTORY_SEPARATOR", "", "toOkioPath", "Lru/elementcraft/commons/__libraries__/okio/Path;", "Ljava/io/File;", "normalize", "", "get", "Ljava/nio/file/Path;", "toPath", "ru.elementcraft.commons.__libraries__.okio" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final String $this$toPath, final boolean normalize) {
            Intrinsics.checkNotNullParameter($this$toPath, "<this>");
            return -Path.commonToPath($this$toPath, normalize);
        }
        
        public static /* synthetic */ Path get$default(final Companion companion, final String $this$toPath, boolean normalize, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                normalize = false;
            }
            return companion.get($this$toPath, normalize);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final File $this$toOkioPath, final boolean normalize) {
            Intrinsics.checkNotNullParameter($this$toOkioPath, "<this>");
            final String string = $this$toOkioPath.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return this.get(string, normalize);
        }
        
        public static /* synthetic */ Path get$default(final Companion companion, final File $this$toOkioPath, boolean normalize, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                normalize = false;
            }
            return companion.get($this$toOkioPath, normalize);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final java.nio.file.Path $this$toOkioPath, final boolean normalize) {
            Intrinsics.checkNotNullParameter($this$toOkioPath, "<this>");
            return this.get($this$toOkioPath.toString(), normalize);
        }
        
        public static /* synthetic */ Path get$default(final Companion companion, final java.nio.file.Path $this$toOkioPath, boolean normalize, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                normalize = false;
            }
            return companion.get($this$toOkioPath, normalize);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final String $this$toPath) {
            Intrinsics.checkNotNullParameter($this$toPath, "<this>");
            return get$default(this, $this$toPath, false, 1, null);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final File $this$toOkioPath) {
            Intrinsics.checkNotNullParameter($this$toOkioPath, "<this>");
            return get$default(this, $this$toOkioPath, false, 1, null);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @JvmOverloads
        @NotNull
        public final Path get(@NotNull final java.nio.file.Path $this$toOkioPath) {
            Intrinsics.checkNotNullParameter($this$toOkioPath, "<this>");
            return get$default(this, $this$toOkioPath, false, 1, null);
        }
    }
}
