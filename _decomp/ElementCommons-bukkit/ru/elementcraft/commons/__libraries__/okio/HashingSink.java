// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import javax.crypto.Mac;
import org.jetbrains.annotations.Nullable;
import java.security.MessageDigest;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\u001f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0010\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/HashingSink;", "Lru/elementcraft/commons/__libraries__/okio/ForwardingSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "sink", "digest", "Ljava/security/MessageDigest;", "(Lokio/Sink;Ljava/security/MessageDigest;)V", "algorithm", "", "(Lokio/Sink;Ljava/lang/String;)V", "mac", "Ljavax/crypto/Mac;", "(Lokio/Sink;Ljavax/crypto/Mac;)V", "key", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "(Lokio/Sink;Lokio/ByteString;Ljava/lang/String;)V", "hash", "()Lokio/ByteString;", "messageDigest", "-deprecated_hash", "write", "", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nHashingSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n86#2:149\n*S KotlinDebug\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n*L\n75#1:149\n*E\n" })
public final class HashingSink extends ForwardingSink implements Sink
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final MessageDigest messageDigest;
    @Nullable
    private final Mac mac;
    
    public HashingSink(@NotNull final Sink sink, @NotNull final MessageDigest digest) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(digest, "digest");
        super(sink);
        this.messageDigest = digest;
        this.mac = null;
    }
    
    public HashingSink(@NotNull final Sink sink, @NotNull final String algorithm) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        final MessageDigest instance = MessageDigest.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        this(sink, instance);
    }
    
    public HashingSink(@NotNull final Sink sink, @NotNull final Mac mac) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(mac, "mac");
        super(sink);
        this.mac = mac;
        this.messageDigest = null;
    }
    
    public HashingSink(@NotNull final Sink sink, @NotNull final ByteString key, @NotNull final String algorithm) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "sink"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* key */
        //     7: ldc             "key"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* algorithm */
        //    13: ldc             "algorithm"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* sink */
        //    20: astore          9
        //    22: astore          8
        //    24: nop            
        //    25: aload           8
        //    27: aload           9
        //    29: aload_3         /* algorithm */
        //    30: invokestatic    javax/crypto/Mac.getInstance:(Ljava/lang/String;)Ljavax/crypto/Mac;
        //    33: astore          5
        //    35: aload           5
        //    37: astore          6
        //    39: astore          11
        //    41: astore          10
        //    43: iconst_0       
        //    44: istore          $i$a$-apply-HashingSink$1
        //    46: aload           $this$_init__u24lambda_u240
        //    48: new             Ljavax/crypto/spec/SecretKeySpec;
        //    51: dup            
        //    52: aload_2         /* key */
        //    53: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.toByteArray:()[B
        //    56: aload_3         /* algorithm */
        //    57: invokespecial   javax/crypto/spec/SecretKeySpec.<init>:([BLjava/lang/String;)V
        //    60: checkcast       Ljava/security/Key;
        //    63: invokevirtual   javax/crypto/Mac.init:(Ljava/security/Key;)V
        //    66: nop            
        //    67: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    70: astore          12
        //    72: aload           10
        //    74: aload           11
        //    76: aload           5
        //    78: astore          5
        //    80: goto            102
        //    83: astore          6
        //    85: aload           8
        //    87: aload           9
        //    89: new             Ljava/lang/IllegalArgumentException;
        //    92: dup            
        //    93: aload           e
        //    95: checkcast       Ljava/lang/Throwable;
        //    98: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/Throwable;)V
        //   101: athrow         
        //   102: aload           5
        //   104: astore          4
        //   106: aload           4
        //   108: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   111: aload           4
        //   113: invokespecial   ru/elementcraft/commons/__libraries__/okio/HashingSink.<init>:(Lru/elementcraft/commons/__libraries__/okio/Sink;Ljavax/crypto/Mac;)V
        //   116: return         
        //    StackMapTable: 00 02 FF 00 53 00 0A 06 07 00 06 07 00 65 07 00 7A 00 00 00 00 06 07 00 06 00 01 07 00 5B FF 00 12 00 0D 06 07 00 06 07 00 65 07 00 7A 00 07 00 5E 07 00 5E 01 06 07 00 06 06 07 00 06 07 00 74 00 02 06 07 00 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                               
        //  -----  -----  -----  -----  -----------------------------------
        //  24     80     83     102    Ljava/security/InvalidKeyException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "source"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* source */
        //     7: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    10: lconst_0       
        //    11: lload_2         /* byteCount */
        //    12: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    15: lconst_0       
        //    16: lstore          hashedCount
        //    18: aload_1         /* source */
        //    19: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    22: dup            
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    26: astore          s
        //    28: lload           hashedCount
        //    30: lload_2         /* byteCount */
        //    31: lcmp           
        //    32: ifge            143
        //    35: lload_2         /* byteCount */
        //    36: lload           hashedCount
        //    38: lsub           
        //    39: lstore          8
        //    41: aload           s
        //    43: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    46: aload           s
        //    48: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    51: isub           
        //    52: istore          b$iv
        //    54: iconst_0       
        //    55: istore          $i$f$minOf
        //    57: lload           a$iv
        //    59: iload           b$iv
        //    61: i2l            
        //    62: invokestatic    java/lang/Math.min:(JJ)J
        //    65: nop            
        //    66: l2i            
        //    67: istore          toHash
        //    69: aload_0         /* this */
        //    70: getfield        ru/elementcraft/commons/__libraries__/okio/HashingSink.messageDigest:Ljava/security/MessageDigest;
        //    73: ifnull          98
        //    76: aload_0         /* this */
        //    77: getfield        ru/elementcraft/commons/__libraries__/okio/HashingSink.messageDigest:Ljava/security/MessageDigest;
        //    80: aload           s
        //    82: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    85: aload           s
        //    87: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    90: iload           toHash
        //    92: invokevirtual   java/security/MessageDigest.update:([BII)V
        //    95: goto            121
        //    98: aload_0         /* this */
        //    99: getfield        ru/elementcraft/commons/__libraries__/okio/HashingSink.mac:Ljavax/crypto/Mac;
        //   102: dup            
        //   103: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   106: aload           s
        //   108: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   111: aload           s
        //   113: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   116: iload           toHash
        //   118: invokevirtual   javax/crypto/Mac.update:([BII)V
        //   121: lload           hashedCount
        //   123: iload           toHash
        //   125: i2l            
        //   126: ladd           
        //   127: lstore          hashedCount
        //   129: aload           s
        //   131: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   134: dup            
        //   135: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   138: astore          s
        //   140: goto            28
        //   143: aload_0         /* this */
        //   144: aload_1         /* source */
        //   145: lload_2         /* byteCount */
        //   146: invokespecial   ru/elementcraft/commons/__libraries__/okio/ForwardingSink.write:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)V
        //   149: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 04 FD 00 1C 04 07 00 A2 FF 00 45 00 09 07 00 02 07 00 92 04 04 07 00 A2 01 04 01 01 00 00 16 FF 00 15 00 05 07 00 02 07 00 92 04 04 07 00 A2 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmName(name = "hash")
    @NotNull
    public final ByteString hash() {
        byte[] array;
        if (this.messageDigest != null) {
            array = this.messageDigest.digest();
        }
        else {
            final Mac mac = this.mac;
            Intrinsics.checkNotNull(mac);
            array = mac.doFinal();
        }
        final byte[] result = array;
        Intrinsics.checkNotNull(result);
        return new ByteString(result);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "hash", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_hash")
    @NotNull
    @java.lang.Deprecated
    public final ByteString -deprecated_hash() {
        return this.hash();
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink md5(@NotNull final Sink sink) {
        return HashingSink.Companion.md5(sink);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink sha1(@NotNull final Sink sink) {
        return HashingSink.Companion.sha1(sink);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink sha256(@NotNull final Sink sink) {
        return HashingSink.Companion.sha256(sink);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink sha512(@NotNull final Sink sink) {
        return HashingSink.Companion.sha512(sink);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink hmacSha1(@NotNull final Sink sink, @NotNull final ByteString key) {
        return HashingSink.Companion.hmacSha1(sink, key);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink hmacSha256(@NotNull final Sink sink, @NotNull final ByteString key) {
        return HashingSink.Companion.hmacSha256(sink, key);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSink hmacSha512(@NotNull final Sink sink, @NotNull final ByteString key) {
        return HashingSink.Companion.hmacSha512(sink, key);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/HashingSink$Companion;", "", "()V", "hmacSha1", "Lru/elementcraft/commons/__libraries__/okio/HashingSink;", "sink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "key", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "hmacSha256", "hmacSha512", "md5", "sha1", "sha256", "sha512", "ru.elementcraft.commons.__libraries__.okio" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink md5(@NotNull final Sink sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "MD5");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink sha1(@NotNull final Sink sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-1");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink sha256(@NotNull final Sink sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-256");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink sha512(@NotNull final Sink sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-512");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink hmacSha1(@NotNull final Sink sink, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA1");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink hmacSha256(@NotNull final Sink sink, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA256");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSink hmacSha512(@NotNull final Sink sink, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSink(sink, key, "HmacSHA512");
        }
    }
}
