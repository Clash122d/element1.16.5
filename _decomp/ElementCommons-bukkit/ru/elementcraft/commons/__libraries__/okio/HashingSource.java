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
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\u001f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015H\u0016R\u0011\u0010\u0010\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/HashingSource;", "Lru/elementcraft/commons/__libraries__/okio/ForwardingSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "source", "digest", "Ljava/security/MessageDigest;", "(Lokio/Source;Ljava/security/MessageDigest;)V", "algorithm", "", "(Lokio/Source;Ljava/lang/String;)V", "mac", "Ljavax/crypto/Mac;", "(Lokio/Source;Ljavax/crypto/Mac;)V", "key", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "(Lokio/Source;Lokio/ByteString;Ljava/lang/String;)V", "hash", "()Lokio/ByteString;", "messageDigest", "-deprecated_hash", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
public final class HashingSource extends ForwardingSource implements Source
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final MessageDigest messageDigest;
    @Nullable
    private final Mac mac;
    
    public HashingSource(@NotNull final Source source, @NotNull final MessageDigest digest) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(digest, "digest");
        super(source);
        this.messageDigest = digest;
        this.mac = null;
    }
    
    public HashingSource(@NotNull final Source source, @NotNull final String algorithm) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        final MessageDigest instance = MessageDigest.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        this(source, instance);
    }
    
    public HashingSource(@NotNull final Source source, @NotNull final Mac mac) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mac, "mac");
        super(source);
        this.mac = mac;
        this.messageDigest = null;
    }
    
    public HashingSource(@NotNull final Source source, @NotNull final ByteString key, @NotNull final String algorithm) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "source"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* key */
        //     7: ldc             "key"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* algorithm */
        //    13: ldc             "algorithm"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* source */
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
        //    44: istore          $i$a$-apply-HashingSource$1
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
        //   113: invokespecial   ru/elementcraft/commons/__libraries__/okio/HashingSource.<init>:(Lru/elementcraft/commons/__libraries__/okio/Source;Ljavax/crypto/Mac;)V
        //   116: return         
        //    StackMapTable: 00 02 FF 00 53 00 0A 06 07 00 06 07 00 62 07 00 77 00 00 00 00 06 07 00 06 00 01 07 00 58 FF 00 12 00 0D 06 07 00 06 07 00 62 07 00 77 00 07 00 5B 07 00 5B 01 06 07 00 06 06 07 00 06 07 00 71 00 02 06 07 00 06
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
    public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final long result = super.read(sink, byteCount);
        if (result != -1L) {
            long start = sink.size() - result;
            long offset = sink.size();
            final Segment head = sink.head;
            Intrinsics.checkNotNull(head);
            Segment s;
            for (s = head; offset > start; offset -= s.limit - s.pos) {
                final Segment prev = s.prev;
                Intrinsics.checkNotNull(prev);
                s = prev;
            }
            while (offset < sink.size()) {
                final int pos = (int)(s.pos + start - offset);
                if (this.messageDigest != null) {
                    this.messageDigest.update(s.data, pos, s.limit - pos);
                }
                else {
                    final Mac mac = this.mac;
                    Intrinsics.checkNotNull(mac);
                    mac.update(s.data, pos, s.limit - pos);
                }
                offset = (start = offset + (s.limit - s.pos));
                final Segment next = s.next;
                Intrinsics.checkNotNull(next);
                s = next;
            }
        }
        return result;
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
    public static final HashingSource md5(@NotNull final Source source) {
        return HashingSource.Companion.md5(source);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource sha1(@NotNull final Source source) {
        return HashingSource.Companion.sha1(source);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource sha256(@NotNull final Source source) {
        return HashingSource.Companion.sha256(source);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource sha512(@NotNull final Source source) {
        return HashingSource.Companion.sha512(source);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha1(@NotNull final Source source, @NotNull final ByteString key) {
        return HashingSource.Companion.hmacSha1(source, key);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha256(@NotNull final Source source, @NotNull final ByteString key) {
        return HashingSource.Companion.hmacSha256(source, key);
    }
    
    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha512(@NotNull final Source source, @NotNull final ByteString key) {
        return HashingSource.Companion.hmacSha512(source, key);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/HashingSource$Companion;", "", "()V", "hmacSha1", "Lru/elementcraft/commons/__libraries__/okio/HashingSource;", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "key", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "hmacSha256", "hmacSha512", "md5", "sha1", "sha256", "sha512", "ru.elementcraft.commons.__libraries__.okio" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource md5(@NotNull final Source source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "MD5");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource sha1(@NotNull final Source source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-1");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource sha256(@NotNull final Source source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-256");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource sha512(@NotNull final Source source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-512");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource hmacSha1(@NotNull final Source source, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA1");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource hmacSha256(@NotNull final Source source, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA256");
        }
        
        @JvmStatic
        @NotNull
        public final HashingSource hmacSha512(@NotNull final Source source, @NotNull final ByteString key) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            return new HashingSource(source, key, "HmacSHA512");
        }
    }
}
