// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\r\u0010 \u001a\u00020\u0015H\u0010¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\u001d\u0010$\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0001H\u0010¢\u0006\u0002\b&J\u0018\u0010'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0015H\u0016J\r\u0010)\u001a\u00020\u0004H\u0010¢\u0006\u0002\b*J\u0015\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0015H\u0010¢\u0006\u0002\b.J\u0018\u0010/\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0015H\u0016J(\u00100\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J(\u00100\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u000204H\u0016J\u0018\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015H\u0016J\b\u00108\u001a\u00020\u0001H\u0016J\b\u00109\u001a\u00020\u0001H\u0016J\b\u0010:\u001a\u00020\u0004H\u0016J\b\u0010;\u001a\u00020\u0001H\u0002J\b\u0010<\u001a\u00020\u0010H\u0016J\u0010\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0016J%\u0010=\u001a\u00020\u00132\u0006\u0010@\u001a\u00020A2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0010¢\u0006\u0002\bBJ\b\u0010C\u001a\u00020DH\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006E" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "segments", "", "", "directory", "", "([[B[I)V", "getDirectory$okio", "()[I", "getSegments$okio", "()[[B", "[[B", "asByteBuffer", "Ljava/nio/ByteBuffer;", "base64", "", "base64Url", "copyInto", "", "offset", "", "target", "targetOffset", "byteCount", "digest", "algorithm", "digest$okio", "equals", "", "other", "", "getSize", "getSize$okio", "hashCode", "hex", "hmac", "key", "hmac$okio", "indexOf", "fromIndex", "internalArray", "internalArray$okio", "internalGet", "", "pos", "internalGet$okio", "lastIndexOf", "rangeEquals", "otherOffset", "string", "charset", "Ljava/nio/charset/Charset;", "substring", "beginIndex", "endIndex", "toAsciiLowercase", "toAsciiUppercase", "toByteArray", "toByteString", "toString", "write", "out", "Ljava/io/OutputStream;", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "write$okio", "writeReplace", "Ljava/lang/Object;", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n" })
public final class SegmentedByteString extends ByteString
{
    @NotNull
    private final transient byte[][] segments;
    @NotNull
    private final transient int[] directory;
    
    public SegmentedByteString(@NotNull final byte[][] segments, @NotNull final int[] directory) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        super(ByteString.EMPTY.getData$okio());
        this.segments = segments;
        this.directory = directory;
    }
    
    @NotNull
    public final byte[][] getSegments$okio() {
        return this.segments;
    }
    
    @NotNull
    public final int[] getDirectory$okio() {
        return this.directory;
    }
    
    @NotNull
    @Override
    public String string(@NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return this.toByteString().string(charset);
    }
    
    @NotNull
    @Override
    public String base64() {
        return this.toByteString().base64();
    }
    
    @NotNull
    @Override
    public String hex() {
        return this.toByteString().hex();
    }
    
    @NotNull
    @Override
    public ByteString toAsciiLowercase() {
        return this.toByteString().toAsciiLowercase();
    }
    
    @NotNull
    @Override
    public ByteString toAsciiUppercase() {
        return this.toByteString().toAsciiUppercase();
    }
    
    @NotNull
    @Override
    public ByteString digest$okio(@NotNull final String algorithm) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "algorithm"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* algorithm */
        //     7: invokestatic    java/security/MessageDigest.getInstance:(Ljava/lang/String;)Ljava/security/MessageDigest;
        //    10: astore_3        /* $this$digest_u24lambda_u241 */
        //    11: iconst_0       
        //    12: istore          $i$a$-run-SegmentedByteString$digest$digestBytes$1
        //    14: aload_0         /* this */
        //    15: astore          $this$forEachSegment$iv
        //    17: iconst_0       
        //    18: istore          $i$f$forEachSegment
        //    20: aload           $this$forEachSegment$iv
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    25: checkcast       [Ljava/lang/Object;
        //    28: arraylength    
        //    29: istore          segmentCount$iv
        //    31: iconst_0       
        //    32: istore          s$iv
        //    34: iconst_0       
        //    35: istore          pos$iv
        //    37: iload           s$iv
        //    39: iload           segmentCount$iv
        //    41: if_icmpge       113
        //    44: aload           $this$forEachSegment$iv
        //    46: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    49: iload           segmentCount$iv
        //    51: iload           s$iv
        //    53: iadd           
        //    54: iaload         
        //    55: istore          segmentPos$iv
        //    57: aload           $this$forEachSegment$iv
        //    59: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    62: iload           s$iv
        //    64: iaload         
        //    65: istore          nextSegmentOffset$iv
        //    67: aload           $this$forEachSegment$iv
        //    69: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    72: iload           s$iv
        //    74: aaload         
        //    75: iload           segmentPos$iv
        //    77: iload           nextSegmentOffset$iv
        //    79: iload           pos$iv
        //    81: isub           
        //    82: istore          12
        //    84: istore          13
        //    86: astore          data
        //    88: iconst_0       
        //    89: istore          $i$a$-forEachSegment-SegmentedByteString$digest$digestBytes$1$1
        //    91: aload_3         /* $this$digest_u24lambda_u241 */
        //    92: aload           data
        //    94: iload           offset
        //    96: iload           byteCount
        //    98: invokevirtual   java/security/MessageDigest.update:([BII)V
        //   101: nop            
        //   102: nop            
        //   103: iload           nextSegmentOffset$iv
        //   105: istore          pos$iv
        //   107: iinc            s$iv, 1
        //   110: goto            37
        //   113: nop            
        //   114: aload_3         /* $this$digest_u24lambda_u241 */
        //   115: invokevirtual   java/security/MessageDigest.digest:()[B
        //   118: nop            
        //   119: astore_2        /* digestBytes */
        //   120: new             Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   123: dup            
        //   124: aload_2         /* digestBytes */
        //   125: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   128: aload_2         /* digestBytes */
        //   129: invokespecial   ru/elementcraft/commons/__libraries__/okio/ByteString.<init>:([B)V
        //   132: areturn        
        //    StackMapTable: 00 02 FF 00 25 00 0A 07 00 02 07 00 89 00 07 00 7F 01 07 00 02 01 01 01 01 00 00 FB 00 4B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public ByteString hmac$okio(@NotNull final String algorithm, @NotNull final ByteString key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "algorithm"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* key */
        //     7: ldc             "key"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: nop            
        //    13: aload_1         /* algorithm */
        //    14: invokestatic    javax/crypto/Mac.getInstance:(Ljava/lang/String;)Ljavax/crypto/Mac;
        //    17: astore_3        /* mac */
        //    18: aload_3         /* mac */
        //    19: new             Ljavax/crypto/spec/SecretKeySpec;
        //    22: dup            
        //    23: aload_2         /* key */
        //    24: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.toByteArray:()[B
        //    27: aload_1         /* algorithm */
        //    28: invokespecial   javax/crypto/spec/SecretKeySpec.<init>:([BLjava/lang/String;)V
        //    31: checkcast       Ljava/security/Key;
        //    34: invokevirtual   javax/crypto/Mac.init:(Ljava/security/Key;)V
        //    37: aload_0         /* this */
        //    38: astore          $this$forEachSegment$iv
        //    40: iconst_0       
        //    41: istore          $i$f$forEachSegment
        //    43: aload           $this$forEachSegment$iv
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    48: checkcast       [Ljava/lang/Object;
        //    51: arraylength    
        //    52: istore          segmentCount$iv
        //    54: iconst_0       
        //    55: istore          s$iv
        //    57: iconst_0       
        //    58: istore          pos$iv
        //    60: iload           s$iv
        //    62: iload           segmentCount$iv
        //    64: if_icmpge       136
        //    67: aload           $this$forEachSegment$iv
        //    69: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    72: iload           segmentCount$iv
        //    74: iload           s$iv
        //    76: iadd           
        //    77: iaload         
        //    78: istore          segmentPos$iv
        //    80: aload           $this$forEachSegment$iv
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    85: iload           s$iv
        //    87: iaload         
        //    88: istore          nextSegmentOffset$iv
        //    90: aload           $this$forEachSegment$iv
        //    92: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    95: iload           s$iv
        //    97: aaload         
        //    98: iload           segmentPos$iv
        //   100: iload           nextSegmentOffset$iv
        //   102: iload           pos$iv
        //   104: isub           
        //   105: istore          11
        //   107: istore          12
        //   109: astore          data
        //   111: iconst_0       
        //   112: istore          $i$a$-forEachSegment-SegmentedByteString$hmac$1
        //   114: aload_3         /* mac */
        //   115: aload           data
        //   117: iload           offset
        //   119: iload           byteCount
        //   121: invokevirtual   javax/crypto/Mac.update:([BII)V
        //   124: nop            
        //   125: nop            
        //   126: iload           nextSegmentOffset$iv
        //   128: istore          pos$iv
        //   130: iinc            s$iv, 1
        //   133: goto            60
        //   136: nop            
        //   137: new             Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   140: dup            
        //   141: aload_3         /* mac */
        //   142: invokevirtual   javax/crypto/Mac.doFinal:()[B
        //   145: dup            
        //   146: ldc             "doFinal(...)"
        //   148: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   151: invokespecial   ru/elementcraft/commons/__libraries__/okio/ByteString.<init>:([B)V
        //   154: areturn        
        //   155: astore_3        /* mac */
        //   156: new             Ljava/lang/IllegalArgumentException;
        //   159: dup            
        //   160: aload_3         /* e */
        //   161: checkcast       Ljava/lang/Throwable;
        //   164: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/Throwable;)V
        //   167: athrow         
        //    StackMapTable: 00 03 FF 00 3C 00 09 07 00 02 07 00 89 07 00 04 07 00 AB 07 00 02 01 01 01 01 00 00 FB 00 4B FF 00 12 00 03 07 00 02 07 00 89 07 00 04 00 01 07 00 A8
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                               
        //  -----  -----  -----  -----  -----------------------------------
        //  12     155    155    168    Ljava/security/InvalidKeyException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String base64Url() {
        return this.toByteString().base64Url();
    }
    
    @NotNull
    @Override
    public ByteString substring(final int beginIndex, final int endIndex) {
        final SegmentedByteString $this$commonSubstring$iv = this;
        final int $i$f$commonSubstring = 0;
        final int endIndex$iv = -SegmentedByteString.resolveDefaultParameter($this$commonSubstring$iv, endIndex);
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (endIndex$iv > $this$commonSubstring$iv.size()) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex=" + endIndex$iv + " > length(" + $this$commonSubstring$iv.size() + ')').toString());
        }
        final int subLen$iv = endIndex$iv - beginIndex;
        if (subLen$iv < 0) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex=" + endIndex$iv + " < beginIndex=" + beginIndex).toString());
        }
        ByteString empty;
        if (beginIndex == 0 && endIndex$iv == $this$commonSubstring$iv.size()) {
            empty = $this$commonSubstring$iv;
        }
        else if (beginIndex == endIndex$iv) {
            empty = ByteString.EMPTY;
        }
        else {
            final int beginSegment$iv = ru.elementcraft.commons.__libraries__.okio.internal.-SegmentedByteString.segment($this$commonSubstring$iv, beginIndex);
            final int endSegment$iv = ru.elementcraft.commons.__libraries__.okio.internal.-SegmentedByteString.segment($this$commonSubstring$iv, endIndex$iv - 1);
            final byte[][] newSegments$iv = ArraysKt___ArraysJvmKt.copyOfRange($this$commonSubstring$iv.getSegments$okio(), beginSegment$iv, endSegment$iv + 1);
            final int[] newDirectory$iv = new int[newSegments$iv.length * 2];
            int index$iv = 0;
            int s$iv = beginSegment$iv;
            if (s$iv <= endSegment$iv) {
                while (true) {
                    newDirectory$iv[index$iv] = Math.min($this$commonSubstring$iv.getDirectory$okio()[s$iv] - beginIndex, subLen$iv);
                    newDirectory$iv[index$iv++ + ((Object[])newSegments$iv).length] = $this$commonSubstring$iv.getDirectory$okio()[s$iv + $this$commonSubstring$iv.getSegments$okio().length];
                    if (s$iv == endSegment$iv) {
                        break;
                    }
                    ++s$iv;
                }
            }
            final int segmentOffset$iv = (beginSegment$iv == 0) ? 0 : $this$commonSubstring$iv.getDirectory$okio()[beginSegment$iv - 1];
            final int length = newSegments$iv.length;
            newDirectory$iv[length] += beginIndex - segmentOffset$iv;
            empty = new SegmentedByteString(newSegments$iv, newDirectory$iv);
        }
        return empty;
    }
    
    @Override
    public byte internalGet$okio(final int pos) {
        final SegmentedByteString $this$commonInternalGet$iv = this;
        final int $i$f$commonInternalGet = 0;
        -SegmentedByteString.checkOffsetAndCount($this$commonInternalGet$iv.getDirectory$okio()[$this$commonInternalGet$iv.getSegments$okio().length - 1], pos, 1L);
        final int segment$iv = ru.elementcraft.commons.__libraries__.okio.internal.-SegmentedByteString.segment($this$commonInternalGet$iv, pos);
        final int segmentOffset$iv = (segment$iv == 0) ? 0 : $this$commonInternalGet$iv.getDirectory$okio()[segment$iv - 1];
        final int segmentPos$iv = $this$commonInternalGet$iv.getDirectory$okio()[segment$iv + $this$commonInternalGet$iv.getSegments$okio().length];
        return $this$commonInternalGet$iv.getSegments$okio()[segment$iv][pos - segmentOffset$iv + segmentPos$iv];
    }
    
    @Override
    public int getSize$okio() {
        final SegmentedByteString $this$commonGetSize$iv = this;
        final int $i$f$commonGetSize = 0;
        return $this$commonGetSize$iv.getDirectory$okio()[$this$commonGetSize$iv.getSegments$okio().length - 1];
    }
    
    @NotNull
    @Override
    public byte[] toByteArray() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonToByteArray$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonToByteArray */
        //     4: aload_1         /* $this$commonToByteArray$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //     8: newarray        B
        //    10: astore_3        /* result$iv */
        //    11: iconst_0       
        //    12: istore          resultPos$iv
        //    14: aload_1         /* $this$commonToByteArray$iv */
        //    15: astore          $this$forEachSegment$iv$iv
        //    17: iconst_0       
        //    18: istore          $i$f$forEachSegment
        //    20: aload           $this$forEachSegment$iv$iv
        //    22: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    25: checkcast       [Ljava/lang/Object;
        //    28: arraylength    
        //    29: istore          segmentCount$iv$iv
        //    31: iconst_0       
        //    32: istore          s$iv$iv
        //    34: iconst_0       
        //    35: istore          pos$iv$iv
        //    37: iload           s$iv$iv
        //    39: iload           segmentCount$iv$iv
        //    41: if_icmpge       126
        //    44: aload           $this$forEachSegment$iv$iv
        //    46: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    49: iload           segmentCount$iv$iv
        //    51: iload           s$iv$iv
        //    53: iadd           
        //    54: iaload         
        //    55: istore          segmentPos$iv$iv
        //    57: aload           $this$forEachSegment$iv$iv
        //    59: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    62: iload           s$iv$iv
        //    64: iaload         
        //    65: istore          nextSegmentOffset$iv$iv
        //    67: aload           $this$forEachSegment$iv$iv
        //    69: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    72: iload           s$iv$iv
        //    74: aaload         
        //    75: iload           segmentPos$iv$iv
        //    77: iload           nextSegmentOffset$iv$iv
        //    79: iload           pos$iv$iv
        //    81: isub           
        //    82: istore          12
        //    84: istore          13
        //    86: astore          data$iv
        //    88: iconst_0       
        //    89: istore          $i$a$-forEachSegment--SegmentedByteString$commonToByteArray$1$iv
        //    91: aload           data$iv
        //    93: aload_3         /* result$iv */
        //    94: iload           resultPos$iv
        //    96: iload           offset$iv
        //    98: iload           offset$iv
        //   100: iload           byteCount$iv
        //   102: iadd           
        //   103: invokestatic    kotlin/collections/ArraysKt.copyInto:([B[BIII)[B
        //   106: pop            
        //   107: iload           resultPos$iv
        //   109: iload           byteCount$iv
        //   111: iadd           
        //   112: istore          resultPos$iv
        //   114: nop            
        //   115: nop            
        //   116: iload           nextSegmentOffset$iv$iv
        //   118: istore          pos$iv$iv
        //   120: iinc            s$iv$iv, 1
        //   123: goto            37
        //   126: nop            
        //   127: aload_3         /* result$iv */
        //   128: areturn        
        //    StackMapTable: 00 02 FF 00 25 00 0A 07 00 02 07 00 02 01 07 01 2C 01 07 00 02 01 01 01 01 00 00 FB 00 58
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public ByteBuffer asByteBuffer() {
        final ByteBuffer readOnlyBuffer = ByteBuffer.wrap(this.toByteArray()).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(readOnlyBuffer, "asReadOnlyBuffer(...)");
        return readOnlyBuffer;
    }
    
    @Override
    public void write(@NotNull final OutputStream out) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "out"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2        /* $this$forEachSegment$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$forEachSegment */
        //    11: aload_2         /* $this$forEachSegment$iv */
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    15: checkcast       [Ljava/lang/Object;
        //    18: arraylength    
        //    19: istore          segmentCount$iv
        //    21: iconst_0       
        //    22: istore          s$iv
        //    24: iconst_0       
        //    25: istore          pos$iv
        //    27: iload           s$iv
        //    29: iload           segmentCount$iv
        //    31: if_icmpge       100
        //    34: aload_2         /* $this$forEachSegment$iv */
        //    35: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    38: iload           segmentCount$iv
        //    40: iload           s$iv
        //    42: iadd           
        //    43: iaload         
        //    44: istore          segmentPos$iv
        //    46: aload_2         /* $this$forEachSegment$iv */
        //    47: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    50: iload           s$iv
        //    52: iaload         
        //    53: istore          nextSegmentOffset$iv
        //    55: aload_2         /* $this$forEachSegment$iv */
        //    56: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    59: iload           s$iv
        //    61: aaload         
        //    62: iload           segmentPos$iv
        //    64: iload           nextSegmentOffset$iv
        //    66: iload           pos$iv
        //    68: isub           
        //    69: istore          9
        //    71: istore          10
        //    73: astore          data
        //    75: iconst_0       
        //    76: istore          $i$a$-forEachSegment-SegmentedByteString$write$1
        //    78: aload_1         /* out */
        //    79: aload           data
        //    81: iload           offset
        //    83: iload           byteCount
        //    85: invokevirtual   java/io/OutputStream.write:([BII)V
        //    88: nop            
        //    89: nop            
        //    90: iload           nextSegmentOffset$iv
        //    92: istore          pos$iv
        //    94: iinc            s$iv, 1
        //    97: goto            27
        //   100: nop            
        //   101: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 02 FF 00 1B 00 07 07 00 02 07 01 50 07 00 02 01 01 01 01 00 00 FB 00 48
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void write$okio(@NotNull final Buffer buffer, final int offset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "buffer"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonWrite$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonWrite
        //    13: aload           $this$commonWrite$iv
        //    15: astore          6
        //    17: iload_2         /* offset */
        //    18: iload_3         /* byteCount */
        //    19: iadd           
        //    20: istore          endIndex$iv$iv
        //    22: iconst_0       
        //    23: istore          $i$f$forEachSegment
        //    25: aload           $this$forEachSegment$iv$iv
        //    27: iload_2         /* offset */
        //    28: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    31: istore          s$iv$iv
        //    33: iload_2         /* offset */
        //    34: istore          pos$iv$iv
        //    36: iload           pos$iv$iv
        //    38: iload           endIndex$iv$iv
        //    40: if_icmpge       235
        //    43: iload           s$iv$iv
        //    45: ifne            52
        //    48: iconst_0       
        //    49: goto            62
        //    52: aload           $this$forEachSegment$iv$iv
        //    54: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    57: iload           s$iv$iv
        //    59: iconst_1       
        //    60: isub           
        //    61: iaload         
        //    62: istore          segmentOffset$iv$iv
        //    64: aload           $this$forEachSegment$iv$iv
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    69: iload           s$iv$iv
        //    71: iaload         
        //    72: iload           segmentOffset$iv$iv
        //    74: isub           
        //    75: istore          segmentSize$iv$iv
        //    77: aload           $this$forEachSegment$iv$iv
        //    79: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    82: aload           $this$forEachSegment$iv$iv
        //    84: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    87: checkcast       [Ljava/lang/Object;
        //    90: arraylength    
        //    91: iload           s$iv$iv
        //    93: iadd           
        //    94: iaload         
        //    95: istore          segmentPos$iv$iv
        //    97: iload           endIndex$iv$iv
        //    99: iload           segmentOffset$iv$iv
        //   101: iload           segmentSize$iv$iv
        //   103: iadd           
        //   104: invokestatic    java/lang/Math.min:(II)I
        //   107: iload           pos$iv$iv
        //   109: isub           
        //   110: istore          byteCount$iv$iv
        //   112: iload           segmentPos$iv$iv
        //   114: iload           pos$iv$iv
        //   116: iload           segmentOffset$iv$iv
        //   118: isub           
        //   119: iadd           
        //   120: istore          offset$iv$iv
        //   122: aload           $this$forEachSegment$iv$iv
        //   124: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   127: iload           s$iv$iv
        //   129: aaload         
        //   130: iload           offset$iv$iv
        //   132: iload           byteCount$iv$iv
        //   134: istore          16
        //   136: istore          17
        //   138: astore          data$iv
        //   140: iconst_0       
        //   141: istore          $i$a$-forEachSegment--SegmentedByteString$commonWrite$1$iv
        //   143: new             Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   146: dup            
        //   147: aload           data$iv
        //   149: iload           offset$iv
        //   151: iload           offset$iv
        //   153: iload           byteCount$iv
        //   155: iadd           
        //   156: iconst_1       
        //   157: iconst_0       
        //   158: invokespecial   ru/elementcraft/commons/__libraries__/okio/Segment.<init>:([BIIZZ)V
        //   161: astore          segment$iv
        //   163: aload_1         /* buffer */
        //   164: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   167: ifnonnull       199
        //   170: aload           segment$iv
        //   172: aload           segment$iv
        //   174: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   177: aload           segment$iv
        //   179: aload           segment$iv
        //   181: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   184: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   187: aload_1         /* buffer */
        //   188: aload           segment$iv
        //   190: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   193: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   196: goto            220
        //   199: aload_1         /* buffer */
        //   200: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   203: dup            
        //   204: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   207: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   210: dup            
        //   211: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   214: aload           segment$iv
        //   216: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.push:(Lru/elementcraft/commons/__libraries__/okio/Segment;)Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   219: pop            
        //   220: nop            
        //   221: nop            
        //   222: iload           pos$iv$iv
        //   224: iload           byteCount$iv$iv
        //   226: iadd           
        //   227: istore          pos$iv$iv
        //   229: iinc            s$iv$iv, 1
        //   232: goto            36
        //   235: nop            
        //   236: aload_1         /* buffer */
        //   237: aload_1         /* buffer */
        //   238: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   241: iload_3         /* byteCount */
        //   242: i2l            
        //   243: ladd           
        //   244: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   247: nop            
        //   248: return         
        //    StackMapTable: 00 06 FF 00 24 00 0B 07 00 02 07 01 57 01 01 07 00 02 01 07 00 02 01 01 01 01 00 00 0F 49 01 FF 00 88 00 15 07 00 02 07 01 57 01 01 07 00 02 01 07 00 02 01 01 01 01 01 01 01 01 01 01 01 07 01 2C 01 07 01 59 00 00 14 FF 00 0E 00 0B 07 00 02 07 01 57 01 01 07 00 02 01 07 00 02 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean rangeEquals(final int offset, @NotNull final ByteString other, final int otherOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "other"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonRangeEquals$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonRangeEquals
        //    13: iload_1         /* offset */
        //    14: iflt            29
        //    17: iload_1         /* offset */
        //    18: aload           $this$commonRangeEquals$iv
        //    20: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    23: iload           byteCount
        //    25: isub           
        //    26: if_icmple       33
        //    29: iconst_0       
        //    30: goto            213
        //    33: iconst_0       
        //    34: istore          otherOffset$iv
        //    36: iload_3         /* otherOffset */
        //    37: istore          otherOffset$iv
        //    39: aload           $this$commonRangeEquals$iv
        //    41: astore          8
        //    43: iload_1         /* offset */
        //    44: iload           byteCount
        //    46: iadd           
        //    47: istore          endIndex$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$forEachSegment
        //    52: aload           $this$forEachSegment$iv$iv
        //    54: iload_1         /* offset */
        //    55: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    58: istore          s$iv$iv
        //    60: iload_1         /* offset */
        //    61: istore          pos$iv$iv
        //    63: iload           pos$iv$iv
        //    65: iload           endIndex$iv$iv
        //    67: if_icmpge       211
        //    70: iload           s$iv$iv
        //    72: ifne            79
        //    75: iconst_0       
        //    76: goto            89
        //    79: aload           $this$forEachSegment$iv$iv
        //    81: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    84: iload           s$iv$iv
        //    86: iconst_1       
        //    87: isub           
        //    88: iaload         
        //    89: istore          segmentOffset$iv$iv
        //    91: aload           $this$forEachSegment$iv$iv
        //    93: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    96: iload           s$iv$iv
        //    98: iaload         
        //    99: iload           segmentOffset$iv$iv
        //   101: isub           
        //   102: istore          segmentSize$iv$iv
        //   104: aload           $this$forEachSegment$iv$iv
        //   106: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   109: aload           $this$forEachSegment$iv$iv
        //   111: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   114: checkcast       [Ljava/lang/Object;
        //   117: arraylength    
        //   118: iload           s$iv$iv
        //   120: iadd           
        //   121: iaload         
        //   122: istore          segmentPos$iv$iv
        //   124: iload           endIndex$iv$iv
        //   126: iload           segmentOffset$iv$iv
        //   128: iload           segmentSize$iv$iv
        //   130: iadd           
        //   131: invokestatic    java/lang/Math.min:(II)I
        //   134: iload           pos$iv$iv
        //   136: isub           
        //   137: istore          byteCount$iv$iv
        //   139: iload           segmentPos$iv$iv
        //   141: iload           pos$iv$iv
        //   143: iload           segmentOffset$iv$iv
        //   145: isub           
        //   146: iadd           
        //   147: istore          offset$iv$iv
        //   149: aload           $this$forEachSegment$iv$iv
        //   151: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   154: iload           s$iv$iv
        //   156: aaload         
        //   157: iload           offset$iv$iv
        //   159: iload           byteCount$iv$iv
        //   161: istore          18
        //   163: istore          19
        //   165: astore          data$iv
        //   167: iconst_0       
        //   168: istore          $i$a$-forEachSegment--SegmentedByteString$commonRangeEquals$1$iv
        //   170: aload_2         /* other */
        //   171: iload           otherOffset$iv
        //   173: aload           data$iv
        //   175: iload           offset$iv
        //   177: iload           byteCount$iv
        //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.rangeEquals:(I[BII)Z
        //   182: ifne            189
        //   185: iconst_0       
        //   186: goto            213
        //   189: iload           otherOffset$iv
        //   191: iload           byteCount$iv
        //   193: iadd           
        //   194: istore          otherOffset$iv
        //   196: nop            
        //   197: nop            
        //   198: iload           pos$iv$iv
        //   200: iload           byteCount$iv$iv
        //   202: iadd           
        //   203: istore          pos$iv$iv
        //   205: iinc            s$iv$iv, 1
        //   208: goto            63
        //   211: nop            
        //   212: iconst_1       
        //   213: ireturn        
        //    StackMapTable: 00 08 FD 00 1D 07 00 02 01 03 FF 00 1D 00 0D 07 00 02 01 07 00 04 01 01 07 00 02 01 01 07 00 02 01 01 01 01 00 00 0F 49 01 FF 00 63 00 16 07 00 02 01 07 00 04 01 01 07 00 02 01 01 07 00 02 01 01 01 01 01 01 01 01 01 01 01 07 01 2C 01 00 00 FF 00 15 00 0D 07 00 02 01 07 00 04 01 01 07 00 02 01 01 07 00 02 01 01 01 01 00 00 FF 00 01 00 07 07 00 02 01 07 00 04 01 01 07 00 02 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean rangeEquals(final int offset, @NotNull final byte[] other, final int otherOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "other"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonRangeEquals$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonRangeEquals
        //    13: iload_1         /* offset */
        //    14: iflt            42
        //    17: iload_1         /* offset */
        //    18: aload           $this$commonRangeEquals$iv
        //    20: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    23: iload           byteCount
        //    25: isub           
        //    26: if_icmpgt       42
        //    29: iload_3         /* otherOffset */
        //    30: iflt            42
        //    33: iload_3         /* otherOffset */
        //    34: aload_2         /* other */
        //    35: arraylength    
        //    36: iload           byteCount
        //    38: isub           
        //    39: if_icmple       46
        //    42: iconst_0       
        //    43: goto            226
        //    46: iconst_0       
        //    47: istore          otherOffset$iv
        //    49: iload_3         /* otherOffset */
        //    50: istore          otherOffset$iv
        //    52: aload           $this$commonRangeEquals$iv
        //    54: astore          8
        //    56: iload_1         /* offset */
        //    57: iload           byteCount
        //    59: iadd           
        //    60: istore          endIndex$iv$iv
        //    62: iconst_0       
        //    63: istore          $i$f$forEachSegment
        //    65: aload           $this$forEachSegment$iv$iv
        //    67: iload_1         /* offset */
        //    68: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    71: istore          s$iv$iv
        //    73: iload_1         /* offset */
        //    74: istore          pos$iv$iv
        //    76: iload           pos$iv$iv
        //    78: iload           endIndex$iv$iv
        //    80: if_icmpge       224
        //    83: iload           s$iv$iv
        //    85: ifne            92
        //    88: iconst_0       
        //    89: goto            102
        //    92: aload           $this$forEachSegment$iv$iv
        //    94: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    97: iload           s$iv$iv
        //    99: iconst_1       
        //   100: isub           
        //   101: iaload         
        //   102: istore          segmentOffset$iv$iv
        //   104: aload           $this$forEachSegment$iv$iv
        //   106: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   109: iload           s$iv$iv
        //   111: iaload         
        //   112: iload           segmentOffset$iv$iv
        //   114: isub           
        //   115: istore          segmentSize$iv$iv
        //   117: aload           $this$forEachSegment$iv$iv
        //   119: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   122: aload           $this$forEachSegment$iv$iv
        //   124: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   127: checkcast       [Ljava/lang/Object;
        //   130: arraylength    
        //   131: iload           s$iv$iv
        //   133: iadd           
        //   134: iaload         
        //   135: istore          segmentPos$iv$iv
        //   137: iload           endIndex$iv$iv
        //   139: iload           segmentOffset$iv$iv
        //   141: iload           segmentSize$iv$iv
        //   143: iadd           
        //   144: invokestatic    java/lang/Math.min:(II)I
        //   147: iload           pos$iv$iv
        //   149: isub           
        //   150: istore          byteCount$iv$iv
        //   152: iload           segmentPos$iv$iv
        //   154: iload           pos$iv$iv
        //   156: iload           segmentOffset$iv$iv
        //   158: isub           
        //   159: iadd           
        //   160: istore          offset$iv$iv
        //   162: aload           $this$forEachSegment$iv$iv
        //   164: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   167: iload           s$iv$iv
        //   169: aaload         
        //   170: iload           offset$iv$iv
        //   172: iload           byteCount$iv$iv
        //   174: istore          18
        //   176: istore          19
        //   178: astore          data$iv
        //   180: iconst_0       
        //   181: istore          $i$a$-forEachSegment--SegmentedByteString$commonRangeEquals$2$iv
        //   183: aload           data$iv
        //   185: iload           offset$iv
        //   187: aload_2         /* other */
        //   188: iload           otherOffset$iv
        //   190: iload           byteCount$iv
        //   192: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.arrayRangeEquals:([BI[BII)Z
        //   195: ifne            202
        //   198: iconst_0       
        //   199: goto            226
        //   202: iload           otherOffset$iv
        //   204: iload           byteCount$iv
        //   206: iadd           
        //   207: istore          otherOffset$iv
        //   209: nop            
        //   210: nop            
        //   211: iload           pos$iv$iv
        //   213: iload           byteCount$iv$iv
        //   215: iadd           
        //   216: istore          pos$iv$iv
        //   218: iinc            s$iv$iv, 1
        //   221: goto            76
        //   224: nop            
        //   225: iconst_1       
        //   226: ireturn        
        //    StackMapTable: 00 08 FD 00 2A 07 00 02 01 03 FF 00 1D 00 0D 07 00 02 01 07 01 2C 01 01 07 00 02 01 01 07 00 02 01 01 01 01 00 00 0F 49 01 FF 00 63 00 16 07 00 02 01 07 01 2C 01 01 07 00 02 01 01 07 00 02 01 01 01 01 01 01 01 01 01 01 01 07 01 2C 01 00 00 FF 00 15 00 0D 07 00 02 01 07 01 2C 01 01 07 00 02 01 01 07 00 02 01 01 01 01 00 00 FF 00 01 00 07 07 00 02 01 07 01 2C 01 01 07 00 02 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void copyInto(final int offset, @NotNull final byte[] target, final int targetOffset, final int byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "target"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonCopyInto$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonCopyInto
        //    13: aload           $this$commonCopyInto$iv
        //    15: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.size:()I
        //    18: i2l            
        //    19: iload_1         /* offset */
        //    20: i2l            
        //    21: iload           byteCount
        //    23: i2l            
        //    24: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    27: aload_2         /* target */
        //    28: arraylength    
        //    29: i2l            
        //    30: iload_3         /* targetOffset */
        //    31: i2l            
        //    32: iload           byteCount
        //    34: i2l            
        //    35: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    38: iconst_0       
        //    39: istore          targetOffset$iv
        //    41: iload_3         /* targetOffset */
        //    42: istore          targetOffset$iv
        //    44: aload           $this$commonCopyInto$iv
        //    46: astore          8
        //    48: iload_1         /* offset */
        //    49: iload           byteCount
        //    51: iadd           
        //    52: istore          endIndex$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$forEachSegment
        //    57: aload           $this$forEachSegment$iv$iv
        //    59: iload_1         /* offset */
        //    60: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-SegmentedByteString.segment:(Lru/elementcraft/commons/__libraries__/okio/SegmentedByteString;I)I
        //    63: istore          s$iv$iv
        //    65: iload_1         /* offset */
        //    66: istore          pos$iv$iv
        //    68: iload           pos$iv$iv
        //    70: iload           endIndex$iv$iv
        //    72: if_icmpge       213
        //    75: iload           s$iv$iv
        //    77: ifne            84
        //    80: iconst_0       
        //    81: goto            94
        //    84: aload           $this$forEachSegment$iv$iv
        //    86: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    89: iload           s$iv$iv
        //    91: iconst_1       
        //    92: isub           
        //    93: iaload         
        //    94: istore          segmentOffset$iv$iv
        //    96: aload           $this$forEachSegment$iv$iv
        //    98: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   101: iload           s$iv$iv
        //   103: iaload         
        //   104: iload           segmentOffset$iv$iv
        //   106: isub           
        //   107: istore          segmentSize$iv$iv
        //   109: aload           $this$forEachSegment$iv$iv
        //   111: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //   114: aload           $this$forEachSegment$iv$iv
        //   116: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   119: checkcast       [Ljava/lang/Object;
        //   122: arraylength    
        //   123: iload           s$iv$iv
        //   125: iadd           
        //   126: iaload         
        //   127: istore          segmentPos$iv$iv
        //   129: iload           endIndex$iv$iv
        //   131: iload           segmentOffset$iv$iv
        //   133: iload           segmentSize$iv$iv
        //   135: iadd           
        //   136: invokestatic    java/lang/Math.min:(II)I
        //   139: iload           pos$iv$iv
        //   141: isub           
        //   142: istore          byteCount$iv$iv
        //   144: iload           segmentPos$iv$iv
        //   146: iload           pos$iv$iv
        //   148: iload           segmentOffset$iv$iv
        //   150: isub           
        //   151: iadd           
        //   152: istore          offset$iv$iv
        //   154: aload           $this$forEachSegment$iv$iv
        //   156: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //   159: iload           s$iv$iv
        //   161: aaload         
        //   162: iload           offset$iv$iv
        //   164: iload           byteCount$iv$iv
        //   166: istore          18
        //   168: istore          19
        //   170: astore          data$iv
        //   172: iconst_0       
        //   173: istore          $i$a$-forEachSegment--SegmentedByteString$commonCopyInto$1$iv
        //   175: aload           data$iv
        //   177: aload_2         /* target */
        //   178: iload           targetOffset$iv
        //   180: iload           offset$iv
        //   182: iload           offset$iv
        //   184: iload           byteCount$iv
        //   186: iadd           
        //   187: invokestatic    kotlin/collections/ArraysKt.copyInto:([B[BIII)[B
        //   190: pop            
        //   191: iload           targetOffset$iv
        //   193: iload           byteCount$iv
        //   195: iadd           
        //   196: istore          targetOffset$iv
        //   198: nop            
        //   199: nop            
        //   200: iload           pos$iv$iv
        //   202: iload           byteCount$iv$iv
        //   204: iadd           
        //   205: istore          pos$iv$iv
        //   207: iinc            s$iv$iv, 1
        //   210: goto            68
        //   213: nop            
        //   214: nop            
        //   215: return         
        //    StackMapTable: 00 04 FF 00 44 00 0D 07 00 02 01 07 01 2C 01 01 07 00 02 01 01 07 00 02 01 01 01 01 00 00 0F 49 01 FB 00 76
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public int indexOf(@NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.toByteString().indexOf(other, fromIndex);
    }
    
    @Override
    public int lastIndexOf(@NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.toByteString().lastIndexOf(other, fromIndex);
    }
    
    private final ByteString toByteString() {
        return new ByteString(this.toByteArray());
    }
    
    @NotNull
    @Override
    public byte[] internalArray$okio() {
        return this.toByteArray();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final SegmentedByteString $this$commonEquals$iv = this;
        final int $i$f$commonEquals = 0;
        return other == $this$commonEquals$iv || (other instanceof ByteString && (((ByteString)other).size() == $this$commonEquals$iv.size() && $this$commonEquals$iv.rangeEquals(0, (ByteString)other, 0, $this$commonEquals$iv.size())));
    }
    
    @Override
    public int hashCode() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonHashCode$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonHashCode */
        //     4: iconst_0       
        //     5: istore_3        /* result$iv */
        //     6: aload_1         /* $this$commonHashCode$iv */
        //     7: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getHashCode$okio:()I
        //    10: istore_3        /* result$iv */
        //    11: iload_3         /* result$iv */
        //    12: ifeq            19
        //    15: iload_3         /* result$iv */
        //    16: goto            152
        //    19: iconst_1       
        //    20: istore_3        /* result$iv */
        //    21: aload_1         /* $this$commonHashCode$iv */
        //    22: astore          $this$forEachSegment$iv$iv
        //    24: iconst_0       
        //    25: istore          $i$f$forEachSegment
        //    27: aload           $this$forEachSegment$iv$iv
        //    29: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    32: checkcast       [Ljava/lang/Object;
        //    35: arraylength    
        //    36: istore          segmentCount$iv$iv
        //    38: iconst_0       
        //    39: istore          s$iv$iv
        //    41: iconst_0       
        //    42: istore          pos$iv$iv
        //    44: iload           s$iv$iv
        //    46: iload           segmentCount$iv$iv
        //    48: if_icmpge       145
        //    51: aload           $this$forEachSegment$iv$iv
        //    53: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    56: iload           segmentCount$iv$iv
        //    58: iload           s$iv$iv
        //    60: iadd           
        //    61: iaload         
        //    62: istore          segmentPos$iv$iv
        //    64: aload           $this$forEachSegment$iv$iv
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getDirectory$okio:()[I
        //    69: iload           s$iv$iv
        //    71: iaload         
        //    72: istore          nextSegmentOffset$iv$iv
        //    74: aload           $this$forEachSegment$iv$iv
        //    76: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.getSegments$okio:()[[B
        //    79: iload           s$iv$iv
        //    81: aaload         
        //    82: iload           segmentPos$iv$iv
        //    84: iload           nextSegmentOffset$iv$iv
        //    86: iload           pos$iv$iv
        //    88: isub           
        //    89: istore          11
        //    91: istore          12
        //    93: astore          data$iv
        //    95: iconst_0       
        //    96: istore          $i$a$-forEachSegment--SegmentedByteString$commonHashCode$1$iv
        //    98: iload           offset$iv
        //   100: istore          i$iv
        //   102: iload           offset$iv
        //   104: iload           byteCount$iv
        //   106: iadd           
        //   107: istore          limit$iv
        //   109: iload           i$iv
        //   111: iload           limit$iv
        //   113: if_icmpge       133
        //   116: bipush          31
        //   118: iload_3         /* result$iv */
        //   119: imul           
        //   120: aload           data$iv
        //   122: iload           i$iv
        //   124: baload         
        //   125: iadd           
        //   126: istore_3        /* result$iv */
        //   127: iinc            i$iv, 1
        //   130: goto            109
        //   133: nop            
        //   134: nop            
        //   135: iload           nextSegmentOffset$iv$iv
        //   137: istore          pos$iv$iv
        //   139: iinc            s$iv$iv, 1
        //   142: goto            44
        //   145: nop            
        //   146: aload_1         /* $this$commonHashCode$iv */
        //   147: iload_3         /* result$iv */
        //   148: invokevirtual   ru/elementcraft/commons/__libraries__/okio/SegmentedByteString.setHashCode$okio:(I)V
        //   151: iload_3         /* result$iv */
        //   152: ireturn        
        //    StackMapTable: 00 06 FE 00 13 07 00 02 01 01 FF 00 18 00 09 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 00 FF 00 40 00 11 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 01 01 01 01 07 01 2C 01 01 01 00 00 17 FF 00 0B 00 09 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 00 FF 00 06 00 04 07 00 02 07 00 02 01 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.toByteString().toString();
    }
    
    private final Object writeReplace() {
        final ByteString byteString = this.toByteString();
        Intrinsics.checkNotNull(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }
}
