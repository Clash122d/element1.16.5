// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.EOFException;
import kotlin.text.Charsets;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.io.InputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.okio.internal.-ByteString;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import java.util.Arrays;
import java.security.InvalidKeyException;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import javax.crypto.Mac;
import java.security.MessageDigest;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Serializable;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 ]2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001]B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0011\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002J,\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0010H\u0010¢\u0006\u0002\b#J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0000J\u0013\u0010'\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010(H\u0096\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b,J\u0015\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020\tH\u0007¢\u0006\u0002\b-J\r\u0010.\u001a\u00020\tH\u0010¢\u0006\u0002\b/J\b\u0010\b\u001a\u00020\tH\u0016J\b\u00100\u001a\u00020\u0010H\u0016J\u001d\u00101\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0000H\u0010¢\u0006\u0002\b3J\u0010\u00104\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0000H\u0016J\u0010\u00105\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0000H\u0016J\u0010\u00106\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0000H\u0016J\u001a\u00107\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u00020\tH\u0017J\u001a\u00107\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u00108\u001a\u00020\tH\u0007J\r\u00109\u001a\u00020\u0004H\u0010¢\u0006\u0002\b:J\u0015\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020\tH\u0010¢\u0006\u0002\b=J\u001a\u0010>\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u00020\tH\u0017J\u001a\u0010>\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u00108\u001a\u00020\tH\u0007J\u0006\u0010?\u001a\u00020\u0000J(\u0010@\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J(\u0010@\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J\u0010\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020DH\u0002J\u0006\u0010E\u001a\u00020\u0000J\u0006\u0010F\u001a\u00020\u0000J\u0006\u0010G\u001a\u00020\u0000J\r\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0002\bHJ\u000e\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020\u0004J\u000e\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020\u0000J\u0010\u0010K\u001a\u00020\u00102\u0006\u0010L\u001a\u00020MH\u0016J\u001c\u0010N\u001a\u00020\u00002\b\b\u0002\u0010O\u001a\u00020\t2\b\b\u0002\u0010P\u001a\u00020\tH\u0017J\b\u0010Q\u001a\u00020\u0000H\u0016J\b\u0010R\u001a\u00020\u0000H\u0016J\b\u0010S\u001a\u00020\u0004H\u0016J\b\u0010T\u001a\u00020\u0010H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010U\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020WH\u0016J%\u0010U\u001a\u00020\u001c2\u0006\u0010X\u001a\u00020Y2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0010¢\u0006\u0002\bZJ\u0010\u0010[\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\\H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006^" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Ljava/io/Serializable;", "", "data", "", "([B)V", "getData$okio", "()[B", "hashCode", "", "getHashCode$okio", "()I", "setHashCode$okio", "(I)V", "size", "utf8", "", "getUtf8$okio", "()Ljava/lang/String;", "setUtf8$okio", "(Ljava/lang/String;)V", "asByteBuffer", "Ljava/nio/ByteBuffer;", "base64", "base64Url", "compareTo", "other", "copyInto", "", "offset", "target", "targetOffset", "byteCount", "digest", "algorithm", "digest$okio", "endsWith", "", "suffix", "equals", "", "get", "", "index", "getByte", "-deprecated_getByte", "getSize", "getSize$okio", "hex", "hmac", "key", "hmac$okio", "hmacSha1", "hmacSha256", "hmacSha512", "indexOf", "fromIndex", "internalArray", "internalArray$okio", "internalGet", "pos", "internalGet$okio", "lastIndexOf", "md5", "rangeEquals", "otherOffset", "readObject", "in", "Ljava/io/ObjectInputStream;", "sha1", "sha256", "sha512", "-deprecated_size", "startsWith", "prefix", "string", "charset", "Ljava/nio/charset/Charset;", "substring", "beginIndex", "endIndex", "toAsciiLowercase", "toAsciiUppercase", "toByteArray", "toString", "write", "out", "Ljava/io/OutputStream;", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "write$okio", "writeObject", "Ljava/io/ObjectOutputStream;", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n" })
public class ByteString implements Serializable, Comparable<ByteString>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final byte[] data;
    private transient int hashCode;
    @Nullable
    private transient String utf8;
    private static final long serialVersionUID = 1L;
    @JvmField
    @NotNull
    public static final ByteString EMPTY;
    
    public ByteString(@NotNull final byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
    
    @NotNull
    public final byte[] getData$okio() {
        return this.data;
    }
    
    public final int getHashCode$okio() {
        return this.hashCode;
    }
    
    public final void setHashCode$okio(final int <set-?>) {
        this.hashCode = <set-?>;
    }
    
    @Nullable
    public final String getUtf8$okio() {
        return this.utf8;
    }
    
    public final void setUtf8$okio(@Nullable final String <set-?>) {
        this.utf8 = <set-?>;
    }
    
    @NotNull
    public String utf8() {
        final ByteString $this$commonUtf8$iv = this;
        final int $i$f$commonUtf8 = 0;
        String result$iv = $this$commonUtf8$iv.getUtf8$okio();
        if (result$iv == null) {
            result$iv = _JvmPlatformKt.toUtf8String($this$commonUtf8$iv.internalArray$okio());
            $this$commonUtf8$iv.setUtf8$okio(result$iv);
        }
        return result$iv;
    }
    
    @NotNull
    public String string(@NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(this.data, charset);
    }
    
    @NotNull
    public String base64() {
        final ByteString $this$commonBase64$iv = this;
        final int $i$f$commonBase64 = 0;
        return -Base64.encodeBase64$default($this$commonBase64$iv.getData$okio(), null, 1, null);
    }
    
    @NotNull
    public final ByteString md5() {
        return this.digest$okio("MD5");
    }
    
    @NotNull
    public final ByteString sha1() {
        return this.digest$okio("SHA-1");
    }
    
    @NotNull
    public final ByteString sha256() {
        return this.digest$okio("SHA-256");
    }
    
    @NotNull
    public final ByteString sha512() {
        return this.digest$okio("SHA-512");
    }
    
    @NotNull
    public ByteString digest$okio(@NotNull final String algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        final MessageDigest $this$digest_u24lambda_u240 = MessageDigest.getInstance(algorithm);
        final int n = 0;
        $this$digest_u24lambda_u240.update(this.data, 0, this.size());
        final byte[] digestBytes = $this$digest_u24lambda_u240.digest();
        Intrinsics.checkNotNull(digestBytes);
        return new ByteString(digestBytes);
    }
    
    @NotNull
    public ByteString hmacSha1(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac$okio("HmacSHA1", key);
    }
    
    @NotNull
    public ByteString hmacSha256(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac$okio("HmacSHA256", key);
    }
    
    @NotNull
    public ByteString hmacSha512(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac$okio("HmacSHA512", key);
    }
    
    @NotNull
    public ByteString hmac$okio(@NotNull final String algorithm, @NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            final Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            final byte[] doFinal = mac.doFinal(this.data);
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return new ByteString(doFinal);
        }
        catch (final InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @NotNull
    public String base64Url() {
        final ByteString $this$commonBase64Url$iv = this;
        final int $i$f$commonBase64Url = 0;
        return -Base64.encodeBase64($this$commonBase64Url$iv.getData$okio(), -Base64.getBASE64_URL_SAFE());
    }
    
    @NotNull
    public String hex() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonHex$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonHex */
        //     4: aload_1         /* $this$commonHex$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //     8: arraylength    
        //     9: iconst_2       
        //    10: imul           
        //    11: newarray        C
        //    13: astore_3        /* result$iv */
        //    14: iconst_0       
        //    15: istore          c$iv
        //    17: aload_1         /* $this$commonHex$iv */
        //    18: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    21: astore          5
        //    23: iconst_0       
        //    24: istore          6
        //    26: aload           5
        //    28: arraylength    
        //    29: istore          7
        //    31: iload           6
        //    33: iload           7
        //    35: if_icmpge       107
        //    38: aload           5
        //    40: iload           6
        //    42: baload         
        //    43: istore          b$iv
        //    45: aload_3         /* result$iv */
        //    46: iload           c$iv
        //    48: iinc            c$iv, 1
        //    51: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //    54: iload           b$iv
        //    56: istore          9
        //    58: iconst_4       
        //    59: istore          other$iv$iv
        //    61: iconst_0       
        //    62: istore          $i$f$shr
        //    64: iload           $this$shr$iv$iv
        //    66: iload           other$iv$iv
        //    68: ishr           
        //    69: bipush          15
        //    71: iand           
        //    72: caload         
        //    73: castore        
        //    74: aload_3         /* result$iv */
        //    75: iload           c$iv
        //    77: iinc            c$iv, 1
        //    80: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //    83: iload           b$iv
        //    85: istore          9
        //    87: bipush          15
        //    89: istore          other$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$f$and
        //    94: iload           $this$and$iv$iv
        //    96: iload           other$iv$iv
        //    98: iand           
        //    99: caload         
        //   100: castore        
        //   101: iinc            6, 1
        //   104: goto            31
        //   107: aload_3         /* result$iv */
        //   108: invokestatic    kotlin/text/StringsKt.concatToString:([C)Ljava/lang/String;
        //   111: areturn        
        //    StackMapTable: 00 02 FF 00 1F 00 08 07 00 02 07 00 02 01 07 01 14 01 07 01 15 01 01 00 00 FB 00 4B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public ByteString toAsciiLowercase() {
        final ByteString $this$commonToAsciiLowercase$iv = this;
        final int $i$f$commonToAsciiLowercase = 0;
        for (int i$iv = 0; i$iv < $this$commonToAsciiLowercase$iv.getData$okio().length; ++i$iv) {
            byte c$iv = $this$commonToAsciiLowercase$iv.getData$okio()[i$iv];
            if (c$iv >= 65 && c$iv <= 90) {
                final byte[] data$okio = $this$commonToAsciiLowercase$iv.getData$okio();
                final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
                final byte[] lowercase$iv = copy;
                lowercase$iv[i$iv++] = (byte)(c$iv + 32);
                while (i$iv < lowercase$iv.length) {
                    c$iv = lowercase$iv[i$iv];
                    if (c$iv < 65 || c$iv > 90) {
                        ++i$iv;
                    }
                    else {
                        lowercase$iv[i$iv] = (byte)(c$iv + 32);
                        ++i$iv;
                    }
                }
                return new ByteString(lowercase$iv);
            }
        }
        return $this$commonToAsciiLowercase$iv;
    }
    
    @NotNull
    public ByteString toAsciiUppercase() {
        final ByteString $this$commonToAsciiUppercase$iv = this;
        final int $i$f$commonToAsciiUppercase = 0;
        for (int i$iv = 0; i$iv < $this$commonToAsciiUppercase$iv.getData$okio().length; ++i$iv) {
            byte c$iv = $this$commonToAsciiUppercase$iv.getData$okio()[i$iv];
            if (c$iv >= 97 && c$iv <= 122) {
                final byte[] data$okio = $this$commonToAsciiUppercase$iv.getData$okio();
                final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
                final byte[] lowercase$iv = copy;
                lowercase$iv[i$iv++] = (byte)(c$iv - 32);
                while (i$iv < lowercase$iv.length) {
                    c$iv = lowercase$iv[i$iv];
                    if (c$iv < 97 || c$iv > 122) {
                        ++i$iv;
                    }
                    else {
                        lowercase$iv[i$iv] = (byte)(c$iv - 32);
                        ++i$iv;
                    }
                }
                return new ByteString(lowercase$iv);
            }
        }
        return $this$commonToAsciiUppercase$iv;
    }
    
    @JvmOverloads
    @NotNull
    public ByteString substring(final int beginIndex, final int endIndex) {
        final ByteString $this$commonSubstring$iv = this;
        final int $i$f$commonSubstring = 0;
        final int endIndex$iv = -SegmentedByteString.resolveDefaultParameter($this$commonSubstring$iv, endIndex);
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (endIndex$iv > $this$commonSubstring$iv.getData$okio().length) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex > length(" + $this$commonSubstring$iv.getData$okio().length + ')').toString());
        }
        final int subLen$iv = endIndex$iv - beginIndex;
        if (subLen$iv < 0) {
            final int n3 = 0;
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        return (beginIndex == 0 && endIndex$iv == $this$commonSubstring$iv.getData$okio().length) ? $this$commonSubstring$iv : new ByteString(ArraysKt___ArraysJvmKt.copyOfRange($this$commonSubstring$iv.getData$okio(), beginIndex, endIndex$iv));
    }
    
    public static /* synthetic */ ByteString substring$default(final ByteString byteString, int beginIndex, int default__ByteString_size, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((n & 0x1) != 0x0) {
            beginIndex = 0;
        }
        if ((n & 0x2) != 0x0) {
            default__ByteString_size = -SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.substring(beginIndex, default__ByteString_size);
    }
    
    public byte internalGet$okio(final int pos) {
        final ByteString $this$commonGetByte$iv = this;
        final int $i$f$commonGetByte = 0;
        return $this$commonGetByte$iv.getData$okio()[pos];
    }
    
    @JvmName(name = "getByte")
    public final byte getByte(final int index) {
        return this.internalGet$okio(index);
    }
    
    @JvmName(name = "size")
    public final int size() {
        return this.getSize$okio();
    }
    
    public int getSize$okio() {
        final ByteString $this$commonGetSize$iv = this;
        final int $i$f$commonGetSize = 0;
        return $this$commonGetSize$iv.getData$okio().length;
    }
    
    @NotNull
    public byte[] toByteArray() {
        final ByteString $this$commonToByteArray$iv = this;
        final int $i$f$commonToByteArray = 0;
        final byte[] data$okio = $this$commonToByteArray$iv.getData$okio();
        final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
        return copy;
    }
    
    @NotNull
    public byte[] internalArray$okio() {
        final ByteString $this$commonInternalArray$iv = this;
        final int $i$f$commonInternalArray = 0;
        return $this$commonInternalArray$iv.getData$okio();
    }
    
    @NotNull
    public ByteBuffer asByteBuffer() {
        final ByteBuffer readOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(readOnlyBuffer, "asReadOnlyBuffer(...)");
        return readOnlyBuffer;
    }
    
    public void write(@NotNull final OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        out.write(this.data);
    }
    
    public void write$okio(@NotNull final Buffer buffer, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        -ByteString.commonWrite(this, buffer, offset, byteCount);
    }
    
    public boolean rangeEquals(final int offset, @NotNull final ByteString other, final int otherOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        final ByteString $this$commonRangeEquals$iv = this;
        final int $i$f$commonRangeEquals = 0;
        return other.rangeEquals(otherOffset, $this$commonRangeEquals$iv.getData$okio(), offset, byteCount);
    }
    
    public boolean rangeEquals(final int offset, @NotNull final byte[] other, final int otherOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        final ByteString $this$commonRangeEquals$iv = this;
        final int $i$f$commonRangeEquals = 0;
        return offset >= 0 && offset <= $this$commonRangeEquals$iv.getData$okio().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && -SegmentedByteString.arrayRangeEquals($this$commonRangeEquals$iv.getData$okio(), offset, other, otherOffset, byteCount);
    }
    
    public void copyInto(final int offset, @NotNull final byte[] target, final int targetOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(target, "target");
        final ByteString $this$commonCopyInto$iv = this;
        final int $i$f$commonCopyInto = 0;
        ArraysKt___ArraysJvmKt.copyInto($this$commonCopyInto$iv.getData$okio(), target, targetOffset, offset, offset + byteCount);
    }
    
    public final boolean startsWith(@NotNull final ByteString prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        final ByteString $this$commonStartsWith$iv = this;
        final int $i$f$commonStartsWith = 0;
        return $this$commonStartsWith$iv.rangeEquals(0, prefix, 0, prefix.size());
    }
    
    public final boolean startsWith(@NotNull final byte[] prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        final ByteString $this$commonStartsWith$iv = this;
        final int $i$f$commonStartsWith = 0;
        return $this$commonStartsWith$iv.rangeEquals(0, prefix, 0, prefix.length);
    }
    
    public final boolean endsWith(@NotNull final ByteString suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        final ByteString $this$commonEndsWith$iv = this;
        final int $i$f$commonEndsWith = 0;
        return $this$commonEndsWith$iv.rangeEquals($this$commonEndsWith$iv.size() - suffix.size(), suffix, 0, suffix.size());
    }
    
    public final boolean endsWith(@NotNull final byte[] suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        final ByteString $this$commonEndsWith$iv = this;
        final int $i$f$commonEndsWith = 0;
        return $this$commonEndsWith$iv.rangeEquals($this$commonEndsWith$iv.size() - suffix.length, suffix, 0, suffix.length);
    }
    
    @JvmOverloads
    public final int indexOf(@NotNull final ByteString other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.indexOf(other.internalArray$okio(), fromIndex);
    }
    
    public static /* synthetic */ int indexOf$default(final ByteString byteString, final ByteString other, int fromIndex, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((n & 0x2) != 0x0) {
            fromIndex = 0;
        }
        return byteString.indexOf(other, fromIndex);
    }
    
    @JvmOverloads
    public int indexOf(@NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        final ByteString $this$commonIndexOf$iv = this;
        final int $i$f$commonIndexOf = 0;
        final int limit$iv = $this$commonIndexOf$iv.getData$okio().length - other.length;
        int i$iv = Math.max(fromIndex, 0);
        if (i$iv <= limit$iv) {
            while (!-SegmentedByteString.arrayRangeEquals($this$commonIndexOf$iv.getData$okio(), i$iv, other, 0, other.length)) {
                if (i$iv == limit$iv) {
                    return -1;
                }
                ++i$iv;
            }
            return i$iv;
        }
        return -1;
    }
    
    public static /* synthetic */ int indexOf$default(final ByteString byteString, final byte[] other, int fromIndex, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((n & 0x2) != 0x0) {
            fromIndex = 0;
        }
        return byteString.indexOf(other, fromIndex);
    }
    
    @JvmOverloads
    public final int lastIndexOf(@NotNull final ByteString other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        final ByteString $this$commonLastIndexOf$iv = this;
        final int $i$f$commonLastIndexOf = 0;
        return $this$commonLastIndexOf$iv.lastIndexOf(other.internalArray$okio(), fromIndex);
    }
    
    public static /* synthetic */ int lastIndexOf$default(final ByteString byteString, final ByteString other, int default__ByteString_size, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((n & 0x2) != 0x0) {
            default__ByteString_size = -SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.lastIndexOf(other, default__ByteString_size);
    }
    
    @JvmOverloads
    public int lastIndexOf(@NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        final ByteString $this$commonLastIndexOf$iv = this;
        final int $i$f$commonLastIndexOf = 0;
        final int fromIndex$iv = -SegmentedByteString.resolveDefaultParameter($this$commonLastIndexOf$iv, fromIndex);
        final int limit$iv = $this$commonLastIndexOf$iv.getData$okio().length - other.length;
        for (int i$iv = Math.min(fromIndex$iv, limit$iv); -1 < i$iv; --i$iv) {
            if (-SegmentedByteString.arrayRangeEquals($this$commonLastIndexOf$iv.getData$okio(), i$iv, other, 0, other.length)) {
                return i$iv;
            }
        }
        return -1;
    }
    
    public static /* synthetic */ int lastIndexOf$default(final ByteString byteString, final byte[] other, int default__ByteString_size, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((n & 0x2) != 0x0) {
            default__ByteString_size = -SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.lastIndexOf(other, default__ByteString_size);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final ByteString $this$commonEquals$iv = this;
        final int $i$f$commonEquals = 0;
        return other == $this$commonEquals$iv || (other instanceof ByteString && (((ByteString)other).size() == $this$commonEquals$iv.getData$okio().length && ((ByteString)other).rangeEquals(0, $this$commonEquals$iv.getData$okio(), 0, $this$commonEquals$iv.getData$okio().length)));
    }
    
    @Override
    public int hashCode() {
        final ByteString $this$commonHashCode$iv = this;
        final int $i$f$commonHashCode = 0;
        final int result$iv = $this$commonHashCode$iv.getHashCode$okio();
        int n;
        if (result$iv != 0) {
            n = result$iv;
        }
        else {
            final int it$iv = Arrays.hashCode($this$commonHashCode$iv.getData$okio());
            final int n2 = 0;
            $this$commonHashCode$iv.setHashCode$okio(it$iv);
            n = it$iv;
        }
        return n;
    }
    
    @Override
    public int compareTo(@NotNull final ByteString other) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "other"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2        /* $this$commonCompareTo$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$commonCompareTo */
        //    11: aload_2         /* $this$commonCompareTo$iv */
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    15: istore          sizeA$iv
        //    17: aload_1         /* other */
        //    18: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    21: istore          sizeB$iv
        //    23: iconst_0       
        //    24: istore          i$iv
        //    26: iload           sizeA$iv
        //    28: iload           sizeB$iv
        //    30: invokestatic    java/lang/Math.min:(II)I
        //    33: istore          size$iv
        //    35: iload           i$iv
        //    37: iload           size$iv
        //    39: if_icmpge       116
        //    42: aload_2         /* $this$commonCompareTo$iv */
        //    43: iload           i$iv
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    48: istore          8
        //    50: sipush          255
        //    53: istore          other$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$and
        //    58: iload           $this$and$iv$iv
        //    60: iload           other$iv$iv
        //    62: iand           
        //    63: istore          byteA$iv
        //    65: aload_1         /* other */
        //    66: iload           i$iv
        //    68: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    71: istore          9
        //    73: sipush          255
        //    76: istore          other$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$and
        //    81: iload           $this$and$iv$iv
        //    83: iload           other$iv$iv
        //    85: iand           
        //    86: istore          byteB$iv
        //    88: iload           byteA$iv
        //    90: iload           byteB$iv
        //    92: if_icmpne       101
        //    95: iinc            i$iv, 1
        //    98: goto            35
        //   101: iload           byteA$iv
        //   103: iload           byteB$iv
        //   105: if_icmpge       112
        //   108: iconst_m1      
        //   109: goto            139
        //   112: iconst_1       
        //   113: goto            139
        //   116: iload           sizeA$iv
        //   118: iload           sizeB$iv
        //   120: if_icmpne       127
        //   123: iconst_0       
        //   124: goto            139
        //   127: iload           sizeA$iv
        //   129: iload           sizeB$iv
        //   131: if_icmpge       138
        //   134: iconst_m1      
        //   135: goto            139
        //   138: iconst_1       
        //   139: ireturn        
        //    StackMapTable: 00 07 FF 00 23 00 08 07 00 02 07 00 02 07 00 02 01 01 01 01 01 00 00 FF 00 41 00 0D 07 00 02 07 00 02 07 00 02 01 01 01 01 01 01 01 01 01 01 00 00 0A FF 00 03 00 08 07 00 02 07 00 02 07 00 02 01 01 01 01 01 00 00 0A 0A 40 01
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
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonToString$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonToString */
        //     4: aload_1         /* $this$commonToString$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //     8: arraylength    
        //     9: ifne            16
        //    12: iconst_1       
        //    13: goto            17
        //    16: iconst_0       
        //    17: ifeq            26
        //    20: ldc_w           "[size=0]"
        //    23: goto            435
        //    26: aload_1         /* $this$commonToString$iv */
        //    27: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    30: bipush          64
        //    32: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.access$codePointIndexToCharIndex:([BI)I
        //    35: istore_3        /* i$iv */
        //    36: iload_3         /* i$iv */
        //    37: iconst_m1      
        //    38: if_icmpne       297
        //    41: aload_1         /* $this$commonToString$iv */
        //    42: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    45: arraylength    
        //    46: bipush          64
        //    48: if_icmpgt       82
        //    51: new             Ljava/lang/StringBuilder;
        //    54: dup            
        //    55: invokespecial   java/lang/StringBuilder.<init>:()V
        //    58: ldc_w           "[hex="
        //    61: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    64: aload_1         /* $this$commonToString$iv */
        //    65: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: bipush          93
        //    73: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    76: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    79: goto            294
        //    82: new             Ljava/lang/StringBuilder;
        //    85: dup            
        //    86: invokespecial   java/lang/StringBuilder.<init>:()V
        //    89: ldc_w           "[size="
        //    92: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    95: aload_1         /* $this$commonToString$iv */
        //    96: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    99: arraylength    
        //   100: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   103: ldc_w           " hex="
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: aload_1         /* $this$commonToString$iv */
        //   110: astore          4
        //   112: iconst_0       
        //   113: istore          5
        //   115: bipush          64
        //   117: istore          endIndex$iv$iv
        //   119: iconst_0       
        //   120: istore          $i$f$commonSubstring
        //   122: aload           $this$commonSubstring$iv$iv
        //   124: iload           endIndex$iv$iv
        //   126: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.resolveDefaultParameter:(Lru/elementcraft/commons/__libraries__/okio/ByteString;I)I
        //   129: istore          endIndex$iv$iv
        //   131: nop            
        //   132: iload           endIndex$iv$iv
        //   134: aload           $this$commonSubstring$iv$iv
        //   136: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   139: arraylength    
        //   140: if_icmpgt       147
        //   143: iconst_1       
        //   144: goto            148
        //   147: iconst_0       
        //   148: ifne            199
        //   151: iconst_0       
        //   152: istore          $i$a$-require--ByteString$commonSubstring$2$iv$iv
        //   154: new             Ljava/lang/StringBuilder;
        //   157: dup            
        //   158: invokespecial   java/lang/StringBuilder.<init>:()V
        //   161: ldc_w           "endIndex > length("
        //   164: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   167: aload           $this$commonSubstring$iv$iv
        //   169: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   172: arraylength    
        //   173: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   176: bipush          41
        //   178: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   181: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   184: astore          null
        //   186: new             Ljava/lang/IllegalArgumentException;
        //   189: dup            
        //   190: aload           9
        //   192: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   195: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   198: athrow         
        //   199: iload           endIndex$iv$iv
        //   201: iload           beginIndex$iv$iv
        //   203: isub           
        //   204: istore          subLen$iv$iv
        //   206: iload           subLen$iv$iv
        //   208: iflt            215
        //   211: iconst_1       
        //   212: goto            216
        //   215: iconst_0       
        //   216: ifne            240
        //   219: iconst_0       
        //   220: istore          $i$a$-require--ByteString$commonSubstring$3$iv$iv
        //   222: ldc_w           "endIndex < beginIndex"
        //   225: astore          null
        //   227: new             Ljava/lang/IllegalArgumentException;
        //   230: dup            
        //   231: aload           11
        //   233: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   236: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   239: athrow         
        //   240: iload           endIndex$iv$iv
        //   242: aload           $this$commonSubstring$iv$iv
        //   244: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   247: arraylength    
        //   248: if_icmpne       256
        //   251: aload           $this$commonSubstring$iv$iv
        //   253: goto            279
        //   256: new             Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   259: dup            
        //   260: aload           $this$commonSubstring$iv$iv
        //   262: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   265: astore          9
        //   267: aload           9
        //   269: iload           beginIndex$iv$iv
        //   271: iload           endIndex$iv$iv
        //   273: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([BII)[B
        //   276: invokespecial   ru/elementcraft/commons/__libraries__/okio/ByteString.<init>:([B)V
        //   279: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   282: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   285: ldc_w           "\u2026]"
        //   288: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   291: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   294: goto            435
        //   297: aload_1         /* $this$commonToString$iv */
        //   298: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.utf8:()Ljava/lang/String;
        //   301: astore          text$iv
        //   303: aload           text$iv
        //   305: iconst_0       
        //   306: iload_3         /* i$iv */
        //   307: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   310: dup            
        //   311: ldc_w           "this as java.lang.String\u2026ing(startIndex, endIndex)"
        //   314: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   317: ldc_w           "\\"
        //   320: ldc_w           "\\\\"
        //   323: iconst_0       
        //   324: iconst_4       
        //   325: aconst_null    
        //   326: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   329: ldc_w           "\n"
        //   332: ldc_w           "\\n"
        //   335: iconst_0       
        //   336: iconst_4       
        //   337: aconst_null    
        //   338: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   341: ldc_w           "\r"
        //   344: ldc_w           "\\r"
        //   347: iconst_0       
        //   348: iconst_4       
        //   349: aconst_null    
        //   350: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   353: astore          safeText$iv
        //   355: iload_3         /* i$iv */
        //   356: aload           text$iv
        //   358: invokevirtual   java/lang/String.length:()I
        //   361: if_icmpge       408
        //   364: new             Ljava/lang/StringBuilder;
        //   367: dup            
        //   368: invokespecial   java/lang/StringBuilder.<init>:()V
        //   371: ldc_w           "[size="
        //   374: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   377: aload_1         /* $this$commonToString$iv */
        //   378: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   381: arraylength    
        //   382: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   385: ldc_w           " text="
        //   388: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   391: aload           safeText$iv
        //   393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   396: ldc_w           "\u2026]"
        //   399: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   402: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   405: goto            434
        //   408: new             Ljava/lang/StringBuilder;
        //   411: dup            
        //   412: invokespecial   java/lang/StringBuilder.<init>:()V
        //   415: ldc_w           "[text="
        //   418: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   421: aload           safeText$iv
        //   423: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   426: bipush          93
        //   428: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   431: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   434: nop            
        //   435: areturn        
        //    StackMapTable: 00 11 FD 00 10 07 00 02 01 40 01 08 FC 00 37 01 FF 00 40 00 09 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 01 07 01 49 FF 00 00 00 09 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 02 07 01 49 01 72 07 01 49 FF 00 0F 00 0B 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 01 00 01 07 01 49 FF 00 00 00 0B 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 01 00 02 07 01 49 01 57 07 01 49 4F 07 01 49 FF 00 16 00 0B 07 00 02 07 00 02 01 01 07 00 02 01 01 01 01 00 01 00 02 07 01 49 07 00 02 FF 00 0E 00 04 07 00 02 07 00 02 01 01 00 01 07 00 9F 02 FD 00 6E 07 00 9F 07 00 9F 59 07 00 9F FF 00 00 00 03 07 00 02 07 00 02 01 00 01 07 00 9F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void readObject(final ObjectInputStream in) throws IOException {
        final int dataLength = in.readInt();
        final ByteString byteString = ByteString.Companion.read(in, dataLength);
        final Field field = ByteString.class.getDeclaredField("data");
        field.setAccessible(true);
        field.set(this, byteString.data);
    }
    
    private final void writeObject(final ObjectOutputStream out) throws IOException {
        out.writeInt(this.data.length);
        out.write(this.data);
    }
    
    @Deprecated(message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_getByte")
    @java.lang.Deprecated
    public final byte -deprecated_getByte(final int index) {
        return this.getByte(index);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_size")
    @java.lang.Deprecated
    public final int -deprecated_size() {
        return this.size();
    }
    
    @JvmOverloads
    @NotNull
    public final ByteString substring(final int beginIndex) {
        return substring$default(this, beginIndex, 0, 2, null);
    }
    
    @JvmOverloads
    @NotNull
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }
    
    @JvmOverloads
    public final int indexOf(@NotNull final ByteString other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return indexOf$default(this, other, 0, 2, null);
    }
    
    @JvmOverloads
    public final int indexOf(@NotNull final byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return indexOf$default(this, other, 0, 2, null);
    }
    
    @JvmOverloads
    public final int lastIndexOf(@NotNull final ByteString other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return lastIndexOf$default(this, other, 0, 2, null);
    }
    
    @JvmOverloads
    public final int lastIndexOf(@NotNull final byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return lastIndexOf$default(this, other, 0, 2, null);
    }
    
    @JvmStatic
    @NotNull
    public static final ByteString of(@NotNull final byte... data) {
        return ByteString.Companion.of(data);
    }
    
    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final ByteString of(@NotNull final byte[] $this$of, final int offset, final int byteCount) {
        return ByteString.Companion.of($this$of, offset, byteCount);
    }
    
    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final ByteString of(@NotNull final ByteBuffer $this$of) {
        return ByteString.Companion.of($this$of);
    }
    
    @JvmStatic
    @NotNull
    public static final ByteString encodeUtf8(@NotNull final String $this$encodeUtf8) {
        return ByteString.Companion.encodeUtf8($this$encodeUtf8);
    }
    
    @JvmStatic
    @JvmName(name = "encodeString")
    @NotNull
    public static final ByteString encodeString(@NotNull final String $this$encodeString, @NotNull final Charset charset) {
        return ByteString.Companion.encodeString($this$encodeString, charset);
    }
    
    @JvmStatic
    @Nullable
    public static final ByteString decodeBase64(@NotNull final String $this$decodeBase64) {
        return ByteString.Companion.decodeBase64($this$decodeBase64);
    }
    
    @JvmStatic
    @NotNull
    public static final ByteString decodeHex(@NotNull final String $this$decodeHex) {
        return ByteString.Companion.decodeHex($this$decodeHex);
    }
    
    @JvmStatic
    @JvmName(name = "read")
    @NotNull
    public static final ByteString read(@NotNull final InputStream $this$read, final int byteCount) throws IOException {
        return ByteString.Companion.read($this$read, byteCount);
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = new ByteString(new byte[0]);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\fJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\b\u0016J\u0014\u0010\u0013\u001a\u00020\u00042\n\u0010\u0017\u001a\u00020\u0018\"\u00020\u0019H\u0007J%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0002\b\u0016J\u001d\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0002\b!J\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\tH\u0007J\f\u0010\u000b\u001a\u00020\u0004*\u00020\tH\u0007J\u001b\u0010\"\u001a\u00020\u0004*\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\b\rJ\f\u0010\u0011\u001a\u00020\u0004*\u00020\tH\u0007J\u0019\u0010#\u001a\u00020\u0004*\u00020 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0002\b\u001eJ\u0011\u0010$\u001a\u00020\u0004*\u00020\u0015H\u0007¢\u0006\u0002\b\u0013J%\u0010$\u001a\u00020\u0004*\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/ByteString$Companion;", "", "()V", "EMPTY", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "serialVersionUID", "", "decodeBase64", "string", "", "-deprecated_decodeBase64", "decodeHex", "-deprecated_decodeHex", "encodeString", "charset", "Ljava/nio/charset/Charset;", "-deprecated_encodeString", "encodeUtf8", "-deprecated_encodeUtf8", "of", "buffer", "Ljava/nio/ByteBuffer;", "-deprecated_of", "data", "", "", "array", "offset", "", "byteCount", "read", "inputstream", "Ljava/io/InputStream;", "-deprecated_read", "encode", "readByteString", "toByteString", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n271#2:365\n275#2,3:366\n282#2,3:369\n289#2,2:372\n295#2:374\n297#2,7:376\n1#3:375\n1#3:383\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n*L\n234#1:365\n239#1:366,3\n251#1:369,3\n259#1:372,2\n262#1:374\n262#1:376,7\n262#1:375\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final ByteString of(@NotNull final byte... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            final int $i$f$commonOf = 0;
            final byte[] copy = Arrays.copyOf(data, data.length);
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
            return new ByteString(copy);
        }
        
        @JvmStatic
        @JvmName(name = "of")
        @NotNull
        public final ByteString of(@NotNull final byte[] $this$toByteString, final int offset, final int byteCount) {
            Intrinsics.checkNotNullParameter($this$toByteString, "<this>");
            final byte[] $this$commonToByteString$iv = $this$toByteString;
            final int $i$f$commonToByteString = 0;
            final int byteCount$iv = -SegmentedByteString.resolveDefaultParameter($this$commonToByteString$iv, byteCount);
            -SegmentedByteString.checkOffsetAndCount($this$commonToByteString$iv.length, offset, byteCount$iv);
            return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange($this$commonToByteString$iv, offset, offset + byteCount$iv));
        }
        
        @JvmStatic
        @JvmName(name = "of")
        @NotNull
        public final ByteString of(@NotNull final ByteBuffer $this$toByteString) {
            Intrinsics.checkNotNullParameter($this$toByteString, "<this>");
            final byte[] copy = new byte[$this$toByteString.remaining()];
            $this$toByteString.get(copy);
            return new ByteString(copy);
        }
        
        @JvmStatic
        @NotNull
        public final ByteString encodeUtf8(@NotNull final String $this$encodeUtf8) {
            Intrinsics.checkNotNullParameter($this$encodeUtf8, "<this>");
            final String $this$commonEncodeUtf8$iv = $this$encodeUtf8;
            final int $i$f$commonEncodeUtf8 = 0;
            final ByteString byteString$iv = new ByteString(_JvmPlatformKt.asUtf8ToByteArray($this$commonEncodeUtf8$iv));
            byteString$iv.setUtf8$okio($this$commonEncodeUtf8$iv);
            return byteString$iv;
        }
        
        @JvmStatic
        @JvmName(name = "encodeString")
        @NotNull
        public final ByteString encodeString(@NotNull final String $this$encode, @NotNull final Charset charset) {
            Intrinsics.checkNotNullParameter($this$encode, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            final byte[] bytes = $this$encode.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }
        
        @JvmStatic
        @Nullable
        public final ByteString decodeBase64(@NotNull final String $this$decodeBase64) {
            Intrinsics.checkNotNullParameter($this$decodeBase64, "<this>");
            final String $this$commonDecodeBase64$iv = $this$decodeBase64;
            final int $i$f$commonDecodeBase64 = 0;
            final byte[] decoded$iv = -Base64.decodeBase64ToArray($this$commonDecodeBase64$iv);
            return (decoded$iv != null) ? new ByteString(decoded$iv) : null;
        }
        
        @JvmStatic
        @NotNull
        public final ByteString decodeHex(@NotNull final String $this$decodeHex) {
            Intrinsics.checkNotNullParameter($this$decodeHex, "<this>");
            final String $this$commonDecodeHex$iv = $this$decodeHex;
            final int $i$f$commonDecodeHex = 0;
            if ($this$commonDecodeHex$iv.length() % 2 != 0) {
                final int n = 0;
                throw new IllegalArgumentException(("Unexpected hex string: " + $this$commonDecodeHex$iv).toString());
            }
            final byte[] result$iv = new byte[$this$commonDecodeHex$iv.length() / 2];
            for (int i$iv = 0; i$iv < result$iv.length; ++i$iv) {
                final int d1$iv = -ByteString.access$decodeHexDigit($this$commonDecodeHex$iv.charAt(i$iv * 2)) << 4;
                final int d2$iv = -ByteString.access$decodeHexDigit($this$commonDecodeHex$iv.charAt(i$iv * 2 + 1));
                result$iv[i$iv] = (byte)(d1$iv + d2$iv);
            }
            return new ByteString(result$iv);
        }
        
        @JvmStatic
        @JvmName(name = "read")
        @NotNull
        public final ByteString read(@NotNull final InputStream $this$readByteString, final int byteCount) throws IOException {
            Intrinsics.checkNotNullParameter($this$readByteString, "<this>");
            if (byteCount < 0) {
                final int n = 0;
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            final byte[] result = new byte[byteCount];
            for (int offset = 0, read = 0; offset < byteCount; offset += read) {
                read = $this$readByteString.read(result, offset, byteCount - offset);
                if (read == -1) {
                    throw new EOFException();
                }
            }
            return new ByteString(result);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeBase64()", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.decodeBase64" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_decodeBase64")
        @Nullable
        @java.lang.Deprecated
        public final ByteString -deprecated_decodeBase64(@NotNull final String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return this.decodeBase64(string);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeHex()", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.decodeHex" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_decodeHex")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_decodeHex(@NotNull final String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return this.decodeHex(string);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encode(charset)", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.encode" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_encodeString")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_encodeString(@NotNull final String string, @NotNull final Charset charset) {
            Intrinsics.checkNotNullParameter(string, "string");
            Intrinsics.checkNotNullParameter(charset, "charset");
            return this.encodeString(string, charset);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encodeUtf8()", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.encodeUtf8" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_encodeUtf8")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_encodeUtf8(@NotNull final String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return this.encodeUtf8(string);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "buffer.toByteString()", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.toByteString" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_of")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_of(@NotNull final ByteBuffer buffer) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            return this.of(buffer);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "array.toByteString(offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.toByteString" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_of")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_of(@NotNull final byte[] array, final int offset, final int byteCount) {
            Intrinsics.checkNotNullParameter(array, "array");
            return this.of(array, offset, byteCount);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "inputstream.readByteString(byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okio.ByteString.Companion.readByteString" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_read")
        @NotNull
        @java.lang.Deprecated
        public final ByteString -deprecated_read(@NotNull final InputStream inputstream, final int byteCount) {
            Intrinsics.checkNotNullParameter(inputstream, "inputstream");
            return this.read(inputstream, byteCount);
        }
    }
}
