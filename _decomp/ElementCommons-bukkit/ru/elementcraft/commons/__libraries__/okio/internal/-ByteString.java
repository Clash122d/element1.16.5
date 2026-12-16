// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio.Buffer;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.-SegmentedByteString;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.okio.-Base64;
import ru.elementcraft.commons.__libraries__.okio._JvmPlatformKt;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000R\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0080\b\u001a\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0080\b\u001a-\u0010\u0016\u001a\u00020\u0017*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u000f\u0010\u001c\u001a\u0004\u0018\u00010\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001e\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\tH\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0080\b\u001a\u0017\u0010\"\u001a\u00020 *\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0080\b\u001a\u0015\u0010$\u001a\u00020%*\u00020\f2\u0006\u0010&\u001a\u00020\u0007H\u0080\b\u001a\r\u0010'\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010(\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010)\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u001d\u0010*\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\r\u0010,\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\tH\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\fH\u0080\b\u001a\u001d\u00102\u001a\u00020\f*\u00020\f2\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0080\b\u001a\r\u00105\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00106\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00107\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u00108\u001a\u00020\f*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010:\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a$\u0010;\u001a\u00020\u0017*\u00020\f2\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006>" }, d2 = { "HEX_DIGIT_CHARS", "", "getHEX_DIGIT_CHARS$annotations", "()V", "getHEX_DIGIT_CHARS", "()[C", "codePointIndexToCharIndex", "", "s", "", "codePointCount", "commonOf", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "data", "decodeHexDigit", "c", "", "commonBase64", "", "commonBase64Url", "commonCompareTo", "other", "commonCopyInto", "", "offset", "target", "targetOffset", "byteCount", "commonDecodeBase64", "commonDecodeHex", "commonEncodeUtf8", "commonEndsWith", "", "suffix", "commonEquals", "", "commonGetByte", "", "pos", "commonGetSize", "commonHashCode", "commonHex", "commonIndexOf", "fromIndex", "commonInternalArray", "commonLastIndexOf", "commonRangeEquals", "otherOffset", "commonStartsWith", "prefix", "commonSubstring", "beginIndex", "endIndex", "commonToAsciiLowercase", "commonToAsciiUppercase", "commonToByteArray", "commonToByteString", "commonToString", "commonUtf8", "commonWrite", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-ByteString")
@SourceDebugExtension({ "SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utf8.kt\nokio/Utf8\n*L\n1#1,363:1\n131#1,2:369\n133#1,9:372\n68#2:364\n74#2:365\n74#2:367\n74#2:368\n68#2:396\n74#2:408\n1#3:366\n1#3:371\n212#4,7:381\n122#4:388\n219#4,5:389\n122#4:394\n226#4:395\n228#4:397\n397#4,2:398\n122#4:400\n400#4,6:401\n127#4:407\n406#4:409\n122#4:410\n407#4,13:411\n122#4:424\n422#4:425\n122#4:426\n425#4:427\n230#4,3:428\n440#4,3:431\n122#4:434\n443#4:435\n127#4:436\n446#4,10:437\n127#4:447\n456#4:448\n122#4:449\n457#4,4:450\n127#4:454\n461#4:455\n122#4:456\n462#4,14:457\n122#4:471\n477#4,2:472\n122#4:474\n481#4:475\n122#4:476\n484#4:477\n234#4,3:478\n500#4,3:481\n122#4:484\n503#4:485\n127#4:486\n506#4,2:487\n127#4:489\n510#4,10:490\n127#4:500\n520#4:501\n122#4:502\n521#4,4:503\n127#4:507\n525#4:508\n122#4:509\n526#4,4:510\n127#4:514\n530#4:515\n122#4:516\n531#4,15:517\n122#4:532\n547#4,2:533\n122#4:535\n550#4,2:536\n122#4:538\n554#4:539\n122#4:540\n557#4:541\n241#4:542\n122#4:543\n242#4,5:544\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n*L\n329#1:369,2\n329#1:372,9\n67#1:364\n68#1:365\n258#1:367\n259#1:368\n348#1:396\n348#1:408\n329#1:371\n348#1:381,7\n353#1:388\n348#1:389,5\n353#1:394\n348#1:395\n348#1:397\n348#1:398,2\n353#1:400\n348#1:401,6\n348#1:407\n348#1:409\n353#1:410\n348#1:411,13\n353#1:424\n348#1:425\n353#1:426\n348#1:427\n348#1:428,3\n348#1:431,3\n353#1:434\n348#1:435\n348#1:436\n348#1:437,10\n348#1:447\n348#1:448\n353#1:449\n348#1:450,4\n348#1:454\n348#1:455\n353#1:456\n348#1:457,14\n353#1:471\n348#1:472,2\n353#1:474\n348#1:475\n353#1:476\n348#1:477\n348#1:478,3\n348#1:481,3\n353#1:484\n348#1:485\n348#1:486\n348#1:487,2\n348#1:489\n348#1:490,10\n348#1:500\n348#1:501\n353#1:502\n348#1:503,4\n348#1:507\n348#1:508\n353#1:509\n348#1:510,4\n348#1:514\n348#1:515\n353#1:516\n348#1:517,15\n353#1:532\n348#1:533,2\n353#1:535\n348#1:536,2\n353#1:538\n348#1:539\n353#1:540\n348#1:541\n348#1:542\n353#1:543\n348#1:544,5\n*E\n" })
public final class -ByteString
{
    @NotNull
    private static final char[] HEX_DIGIT_CHARS;
    
    @NotNull
    public static final String commonUtf8(@NotNull final ByteString $this$commonUtf8) {
        Intrinsics.checkNotNullParameter($this$commonUtf8, "<this>");
        final int $i$f$commonUtf8 = 0;
        String result = $this$commonUtf8.getUtf8$okio();
        if (result == null) {
            result = _JvmPlatformKt.toUtf8String($this$commonUtf8.internalArray$okio());
            $this$commonUtf8.setUtf8$okio(result);
        }
        return result;
    }
    
    @NotNull
    public static final String commonBase64(@NotNull final ByteString $this$commonBase64) {
        Intrinsics.checkNotNullParameter($this$commonBase64, "<this>");
        final int $i$f$commonBase64 = 0;
        return -Base64.encodeBase64$default($this$commonBase64.getData$okio(), null, 1, null);
    }
    
    @NotNull
    public static final String commonBase64Url(@NotNull final ByteString $this$commonBase64Url) {
        Intrinsics.checkNotNullParameter($this$commonBase64Url, "<this>");
        final int $i$f$commonBase64Url = 0;
        return -Base64.encodeBase64($this$commonBase64Url.getData$okio(), -Base64.getBASE64_URL_SAFE());
    }
    
    @NotNull
    public static final char[] getHEX_DIGIT_CHARS() {
        return -ByteString.HEX_DIGIT_CHARS;
    }
    
    @NotNull
    public static final String commonHex(@NotNull final ByteString $this$commonHex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonHex */
        //     8: aload_0         /* $this$commonHex */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    12: arraylength    
        //    13: iconst_2       
        //    14: imul           
        //    15: newarray        C
        //    17: astore_2        /* result */
        //    18: iconst_0       
        //    19: istore_3        /* c */
        //    20: aload_0         /* $this$commonHex */
        //    21: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    24: astore          4
        //    26: iconst_0       
        //    27: istore          5
        //    29: aload           4
        //    31: arraylength    
        //    32: istore          6
        //    34: iload           5
        //    36: iload           6
        //    38: if_icmpge       108
        //    41: aload           4
        //    43: iload           5
        //    45: baload         
        //    46: istore          b
        //    48: aload_2         /* result */
        //    49: iload_3         /* c */
        //    50: iinc            c, 1
        //    53: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //    56: iload           b
        //    58: istore          8
        //    60: iconst_4       
        //    61: istore          other$iv
        //    63: iconst_0       
        //    64: istore          $i$f$shr
        //    66: iload           $this$shr$iv
        //    68: iload           other$iv
        //    70: ishr           
        //    71: bipush          15
        //    73: iand           
        //    74: caload         
        //    75: castore        
        //    76: aload_2         /* result */
        //    77: iload_3         /* c */
        //    78: iinc            c, 1
        //    81: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //    84: iload           b
        //    86: istore          8
        //    88: bipush          15
        //    90: istore          other$iv
        //    92: iconst_0       
        //    93: istore          $i$f$and
        //    95: iload           $this$and$iv
        //    97: iload           other$iv
        //    99: iand           
        //   100: caload         
        //   101: castore        
        //   102: iinc            5, 1
        //   105: goto            34
        //   108: aload_2         /* result */
        //   109: invokestatic    kotlin/text/StringsKt.concatToString:([C)Ljava/lang/String;
        //   112: areturn        
        //    StackMapTable: 00 02 FF 00 22 00 07 07 00 60 01 07 00 90 01 07 00 92 01 01 00 00 FB 00 49
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final ByteString commonToAsciiLowercase(@NotNull final ByteString $this$commonToAsciiLowercase) {
        Intrinsics.checkNotNullParameter($this$commonToAsciiLowercase, "<this>");
        final int $i$f$commonToAsciiLowercase = 0;
        for (int i = 0; i < $this$commonToAsciiLowercase.getData$okio().length; ++i) {
            byte c = $this$commonToAsciiLowercase.getData$okio()[i];
            if (c >= 65 && c <= 90) {
                final byte[] data$okio = $this$commonToAsciiLowercase.getData$okio();
                final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
                final byte[] lowercase = copy;
                lowercase[i++] = (byte)(c + 32);
                while (i < lowercase.length) {
                    c = lowercase[i];
                    if (c < 65 || c > 90) {
                        ++i;
                    }
                    else {
                        lowercase[i] = (byte)(c + 32);
                        ++i;
                    }
                }
                return new ByteString(lowercase);
            }
        }
        return $this$commonToAsciiLowercase;
    }
    
    @NotNull
    public static final ByteString commonToAsciiUppercase(@NotNull final ByteString $this$commonToAsciiUppercase) {
        Intrinsics.checkNotNullParameter($this$commonToAsciiUppercase, "<this>");
        final int $i$f$commonToAsciiUppercase = 0;
        for (int i = 0; i < $this$commonToAsciiUppercase.getData$okio().length; ++i) {
            byte c = $this$commonToAsciiUppercase.getData$okio()[i];
            if (c >= 97 && c <= 122) {
                final byte[] data$okio = $this$commonToAsciiUppercase.getData$okio();
                final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
                Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
                final byte[] lowercase = copy;
                lowercase[i++] = (byte)(c - 32);
                while (i < lowercase.length) {
                    c = lowercase[i];
                    if (c < 97 || c > 122) {
                        ++i;
                    }
                    else {
                        lowercase[i] = (byte)(c - 32);
                        ++i;
                    }
                }
                return new ByteString(lowercase);
            }
        }
        return $this$commonToAsciiUppercase;
    }
    
    @NotNull
    public static final ByteString commonSubstring(@NotNull final ByteString $this$commonSubstring, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$commonSubstring, "<this>");
        final int $i$f$commonSubstring = 0;
        final int endIndex2 = -SegmentedByteString.resolveDefaultParameter($this$commonSubstring, endIndex);
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (endIndex2 > $this$commonSubstring.getData$okio().length) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex > length(" + $this$commonSubstring.getData$okio().length + ')').toString());
        }
        final int subLen = endIndex2 - beginIndex;
        if (subLen < 0) {
            final int n3 = 0;
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        if (beginIndex == 0 && endIndex2 == $this$commonSubstring.getData$okio().length) {
            return $this$commonSubstring;
        }
        return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange($this$commonSubstring.getData$okio(), beginIndex, endIndex2));
    }
    
    public static final byte commonGetByte(@NotNull final ByteString $this$commonGetByte, final int pos) {
        Intrinsics.checkNotNullParameter($this$commonGetByte, "<this>");
        final int $i$f$commonGetByte = 0;
        return $this$commonGetByte.getData$okio()[pos];
    }
    
    public static final int commonGetSize(@NotNull final ByteString $this$commonGetSize) {
        Intrinsics.checkNotNullParameter($this$commonGetSize, "<this>");
        final int $i$f$commonGetSize = 0;
        return $this$commonGetSize.getData$okio().length;
    }
    
    @NotNull
    public static final byte[] commonToByteArray(@NotNull final ByteString $this$commonToByteArray) {
        Intrinsics.checkNotNullParameter($this$commonToByteArray, "<this>");
        final int $i$f$commonToByteArray = 0;
        final byte[] data$okio = $this$commonToByteArray.getData$okio();
        final byte[] copy = Arrays.copyOf(data$okio, data$okio.length);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
        return copy;
    }
    
    @NotNull
    public static final byte[] commonInternalArray(@NotNull final ByteString $this$commonInternalArray) {
        Intrinsics.checkNotNullParameter($this$commonInternalArray, "<this>");
        final int $i$f$commonInternalArray = 0;
        return $this$commonInternalArray.getData$okio();
    }
    
    public static final boolean commonRangeEquals(@NotNull final ByteString $this$commonRangeEquals, final int offset, @NotNull final ByteString other, final int otherOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonRangeEquals = 0;
        return other.rangeEquals(otherOffset, $this$commonRangeEquals.getData$okio(), offset, byteCount);
    }
    
    public static final boolean commonRangeEquals(@NotNull final ByteString $this$commonRangeEquals, final int offset, @NotNull final byte[] other, final int otherOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonRangeEquals, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonRangeEquals = 0;
        return offset >= 0 && offset <= $this$commonRangeEquals.getData$okio().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && -SegmentedByteString.arrayRangeEquals($this$commonRangeEquals.getData$okio(), offset, other, otherOffset, byteCount);
    }
    
    public static final void commonCopyInto(@NotNull final ByteString $this$commonCopyInto, final int offset, @NotNull final byte[] target, final int targetOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonCopyInto, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        final int $i$f$commonCopyInto = 0;
        ArraysKt___ArraysJvmKt.copyInto($this$commonCopyInto.getData$okio(), target, targetOffset, offset, offset + byteCount);
    }
    
    public static final boolean commonStartsWith(@NotNull final ByteString $this$commonStartsWith, @NotNull final ByteString prefix) {
        Intrinsics.checkNotNullParameter($this$commonStartsWith, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        final int $i$f$commonStartsWith = 0;
        return $this$commonStartsWith.rangeEquals(0, prefix, 0, prefix.size());
    }
    
    public static final boolean commonStartsWith(@NotNull final ByteString $this$commonStartsWith, @NotNull final byte[] prefix) {
        Intrinsics.checkNotNullParameter($this$commonStartsWith, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        final int $i$f$commonStartsWith = 0;
        return $this$commonStartsWith.rangeEquals(0, prefix, 0, prefix.length);
    }
    
    public static final boolean commonEndsWith(@NotNull final ByteString $this$commonEndsWith, @NotNull final ByteString suffix) {
        Intrinsics.checkNotNullParameter($this$commonEndsWith, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        final int $i$f$commonEndsWith = 0;
        return $this$commonEndsWith.rangeEquals($this$commonEndsWith.size() - suffix.size(), suffix, 0, suffix.size());
    }
    
    public static final boolean commonEndsWith(@NotNull final ByteString $this$commonEndsWith, @NotNull final byte[] suffix) {
        Intrinsics.checkNotNullParameter($this$commonEndsWith, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        final int $i$f$commonEndsWith = 0;
        return $this$commonEndsWith.rangeEquals($this$commonEndsWith.size() - suffix.length, suffix, 0, suffix.length);
    }
    
    public static final int commonIndexOf(@NotNull final ByteString $this$commonIndexOf, @NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonIndexOf = 0;
        final int limit = $this$commonIndexOf.getData$okio().length - other.length;
        int i = Math.max(fromIndex, 0);
        if (i <= limit) {
            while (!-SegmentedByteString.arrayRangeEquals($this$commonIndexOf.getData$okio(), i, other, 0, other.length)) {
                if (i == limit) {
                    return -1;
                }
                ++i;
            }
            return i;
        }
        return -1;
    }
    
    public static final int commonLastIndexOf(@NotNull final ByteString $this$commonLastIndexOf, @NotNull final ByteString other, final int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonLastIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonLastIndexOf = 0;
        return $this$commonLastIndexOf.lastIndexOf(other.internalArray$okio(), fromIndex);
    }
    
    public static final int commonLastIndexOf(@NotNull final ByteString $this$commonLastIndexOf, @NotNull final byte[] other, final int fromIndex) {
        Intrinsics.checkNotNullParameter($this$commonLastIndexOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        final int $i$f$commonLastIndexOf = 0;
        final int fromIndex2 = -SegmentedByteString.resolveDefaultParameter($this$commonLastIndexOf, fromIndex);
        final int limit = $this$commonLastIndexOf.getData$okio().length - other.length;
        for (int i = Math.min(fromIndex2, limit); -1 < i; --i) {
            if (-SegmentedByteString.arrayRangeEquals($this$commonLastIndexOf.getData$okio(), i, other, 0, other.length)) {
                return i;
            }
        }
        return -1;
    }
    
    public static final boolean commonEquals(@NotNull final ByteString $this$commonEquals, @Nullable final Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        final int $i$f$commonEquals = 0;
        return other == $this$commonEquals || (other instanceof ByteString && (((ByteString)other).size() == $this$commonEquals.getData$okio().length && ((ByteString)other).rangeEquals(0, $this$commonEquals.getData$okio(), 0, $this$commonEquals.getData$okio().length)));
    }
    
    public static final int commonHashCode(@NotNull final ByteString $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        final int $i$f$commonHashCode = 0;
        final int result = $this$commonHashCode.getHashCode$okio();
        if (result != 0) {
            return result;
        }
        final int it = Arrays.hashCode($this$commonHashCode.getData$okio());
        final int n = 0;
        $this$commonHashCode.setHashCode$okio(it);
        return it;
    }
    
    public static final int commonCompareTo(@NotNull final ByteString $this$commonCompareTo, @NotNull final ByteString other) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* other */
        //     7: ldc             "other"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_2        /* $i$f$commonCompareTo */
        //    14: aload_0         /* $this$commonCompareTo */
        //    15: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    18: istore_3        /* sizeA */
        //    19: aload_1         /* other */
        //    20: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    23: istore          sizeB
        //    25: iconst_0       
        //    26: istore          i
        //    28: iload_3         /* sizeA */
        //    29: iload           sizeB
        //    31: invokestatic    java/lang/Math.min:(II)I
        //    34: istore          size
        //    36: iload           i
        //    38: iload           size
        //    40: if_icmpge       115
        //    43: aload_0         /* $this$commonCompareTo */
        //    44: iload           i
        //    46: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    49: istore          8
        //    51: sipush          255
        //    54: istore          other$iv
        //    56: iconst_0       
        //    57: istore          $i$f$and
        //    59: iload           $this$and$iv
        //    61: iload           other$iv
        //    63: iand           
        //    64: istore          byteA
        //    66: aload_1         /* other */
        //    67: iload           i
        //    69: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //    72: istore          9
        //    74: sipush          255
        //    77: istore          other$iv
        //    79: iconst_0       
        //    80: istore          $i$f$and
        //    82: iload           $this$and$iv
        //    84: iload           other$iv
        //    86: iand           
        //    87: istore          byteB
        //    89: iload           byteA
        //    91: iload           byteB
        //    93: if_icmpne       102
        //    96: iinc            i, 1
        //    99: goto            36
        //   102: iload           byteA
        //   104: iload           byteB
        //   106: if_icmpge       113
        //   109: iconst_m1      
        //   110: goto            114
        //   113: iconst_1       
        //   114: ireturn        
        //   115: iload_3         /* sizeA */
        //   116: iload           sizeB
        //   118: if_icmpne       123
        //   121: iconst_0       
        //   122: ireturn        
        //   123: iload_3         /* sizeA */
        //   124: iload           sizeB
        //   126: if_icmpge       133
        //   129: iconst_m1      
        //   130: goto            134
        //   133: iconst_1       
        //   134: ireturn        
        //    StackMapTable: 00 08 FF 00 24 00 07 07 00 60 07 00 60 01 01 01 01 01 00 00 FF 00 41 00 0C 07 00 60 07 00 60 01 01 01 01 01 01 01 01 01 01 00 00 0A 40 01 FF 00 00 00 07 07 00 60 07 00 60 01 01 01 01 01 00 00 07 09 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final ByteString commonOf(@NotNull final byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int $i$f$commonOf = 0;
        final byte[] copy = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, size)");
        return new ByteString(copy);
    }
    
    @NotNull
    public static final ByteString commonToByteString(@NotNull final byte[] $this$commonToByteString, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonToByteString, "<this>");
        final int $i$f$commonToByteString = 0;
        final int byteCount2 = -SegmentedByteString.resolveDefaultParameter($this$commonToByteString, byteCount);
        -SegmentedByteString.checkOffsetAndCount($this$commonToByteString.length, offset, byteCount2);
        return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange($this$commonToByteString, offset, offset + byteCount2));
    }
    
    @NotNull
    public static final ByteString commonEncodeUtf8(@NotNull final String $this$commonEncodeUtf8) {
        Intrinsics.checkNotNullParameter($this$commonEncodeUtf8, "<this>");
        final int $i$f$commonEncodeUtf8 = 0;
        final ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray($this$commonEncodeUtf8));
        byteString.setUtf8$okio($this$commonEncodeUtf8);
        return byteString;
    }
    
    @Nullable
    public static final ByteString commonDecodeBase64(@NotNull final String $this$commonDecodeBase64) {
        Intrinsics.checkNotNullParameter($this$commonDecodeBase64, "<this>");
        final int $i$f$commonDecodeBase64 = 0;
        final byte[] decoded = -Base64.decodeBase64ToArray($this$commonDecodeBase64);
        return (decoded != null) ? new ByteString(decoded) : null;
    }
    
    @NotNull
    public static final ByteString commonDecodeHex(@NotNull final String $this$commonDecodeHex) {
        Intrinsics.checkNotNullParameter($this$commonDecodeHex, "<this>");
        final int $i$f$commonDecodeHex = 0;
        if ($this$commonDecodeHex.length() % 2 != 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Unexpected hex string: " + $this$commonDecodeHex).toString());
        }
        final byte[] result = new byte[$this$commonDecodeHex.length() / 2];
        for (int i = 0; i < result.length; ++i) {
            final int d1 = decodeHexDigit($this$commonDecodeHex.charAt(i * 2)) << 4;
            final int d2 = decodeHexDigit($this$commonDecodeHex.charAt(i * 2 + 1));
            result[i] = (byte)(d1 + d2);
        }
        return new ByteString(result);
    }
    
    public static final void commonWrite(@NotNull final ByteString $this$commonWrite, @NotNull final Buffer buffer, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonWrite, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.write($this$commonWrite.getData$okio(), offset, byteCount);
    }
    
    private static final int decodeHexDigit(final char c) {
        int n;
        if ('0' <= c && c < ':') {
            n = c - '0';
        }
        else if ('a' <= c && c < 'g') {
            n = c - 'a' + 10;
        }
        else {
            if ('A' > c || c >= 'G') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
            n = c - 'A' + 10;
        }
        return n;
    }
    
    @NotNull
    public static final String commonToString(@NotNull final ByteString $this$commonToString) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$commonToString */
        //     8: aload_0         /* $this$commonToString */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    12: arraylength    
        //    13: ifne            20
        //    16: iconst_1       
        //    17: goto            21
        //    20: iconst_0       
        //    21: ifeq            28
        //    24: ldc_w           "[size=0]"
        //    27: areturn        
        //    28: aload_0         /* $this$commonToString */
        //    29: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    32: bipush          64
        //    34: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.access$codePointIndexToCharIndex:([BI)I
        //    37: istore_2        /* i */
        //    38: iload_2         /* i */
        //    39: iconst_m1      
        //    40: if_icmpne       288
        //    43: aload_0         /* $this$commonToString */
        //    44: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //    47: arraylength    
        //    48: bipush          64
        //    50: if_icmpgt       84
        //    53: new             Ljava/lang/StringBuilder;
        //    56: dup            
        //    57: invokespecial   java/lang/StringBuilder.<init>:()V
        //    60: ldc_w           "[hex="
        //    63: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    66: aload_0         /* $this$commonToString */
        //    67: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //    70: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    73: bipush          93
        //    75: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    78: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    81: goto            287
        //    84: new             Ljava/lang/StringBuilder;
        //    87: dup            
        //    88: invokespecial   java/lang/StringBuilder.<init>:()V
        //    91: ldc_w           "[size="
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: aload_0         /* $this$commonToString */
        //    98: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   101: arraylength    
        //   102: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   105: ldc_w           " hex="
        //   108: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   111: aload_0         /* $this$commonToString */
        //   112: astore_3       
        //   113: iconst_0       
        //   114: istore          4
        //   116: bipush          64
        //   118: istore          endIndex$iv
        //   120: iconst_0       
        //   121: istore          $i$f$commonSubstring
        //   123: aload_3         /* $this$commonSubstring$iv */
        //   124: iload           endIndex$iv
        //   126: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.resolveDefaultParameter:(Lru/elementcraft/commons/__libraries__/okio/ByteString;I)I
        //   129: istore          endIndex$iv
        //   131: nop            
        //   132: iload           endIndex$iv
        //   134: aload_3         /* $this$commonSubstring$iv */
        //   135: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   138: arraylength    
        //   139: if_icmpgt       146
        //   142: iconst_1       
        //   143: goto            147
        //   146: iconst_0       
        //   147: ifne            196
        //   150: iconst_0       
        //   151: istore          $i$a$-require--ByteString$commonSubstring$2$iv
        //   153: new             Ljava/lang/StringBuilder;
        //   156: dup            
        //   157: invokespecial   java/lang/StringBuilder.<init>:()V
        //   160: ldc             "endIndex > length("
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   165: aload_3         /* $this$commonSubstring$iv */
        //   166: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   169: arraylength    
        //   170: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   173: bipush          41
        //   175: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   181: astore          null
        //   183: new             Ljava/lang/IllegalArgumentException;
        //   186: dup            
        //   187: aload           8
        //   189: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   192: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   195: athrow         
        //   196: iload           endIndex$iv
        //   198: iload           beginIndex$iv
        //   200: isub           
        //   201: istore          subLen$iv
        //   203: iload           subLen$iv
        //   205: iflt            212
        //   208: iconst_1       
        //   209: goto            213
        //   212: iconst_0       
        //   213: ifne            236
        //   216: iconst_0       
        //   217: istore          $i$a$-require--ByteString$commonSubstring$3$iv
        //   219: ldc             "endIndex < beginIndex"
        //   221: astore          null
        //   223: new             Ljava/lang/IllegalArgumentException;
        //   226: dup            
        //   227: aload           10
        //   229: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   232: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   235: athrow         
        //   236: iload           endIndex$iv
        //   238: aload_3         /* $this$commonSubstring$iv */
        //   239: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   242: arraylength    
        //   243: if_icmpne       250
        //   246: aload_3         /* $this$commonSubstring$iv */
        //   247: goto            272
        //   250: new             Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   253: dup            
        //   254: aload_3         /* $this$commonSubstring$iv */
        //   255: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   258: astore          8
        //   260: aload           8
        //   262: iload           beginIndex$iv
        //   264: iload           endIndex$iv
        //   266: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([BII)[B
        //   269: invokespecial   ru/elementcraft/commons/__libraries__/okio/ByteString.<init>:([B)V
        //   272: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   275: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   278: ldc_w           "\u2026]"
        //   281: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   284: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   287: areturn        
        //   288: aload_0         /* $this$commonToString */
        //   289: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.utf8:()Ljava/lang/String;
        //   292: astore_3        /* text */
        //   293: aload_3         /* text */
        //   294: iconst_0       
        //   295: iload_2         /* i */
        //   296: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   299: dup            
        //   300: ldc_w           "this as java.lang.String\u2026ing(startIndex, endIndex)"
        //   303: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   306: ldc_w           "\\"
        //   309: ldc_w           "\\\\"
        //   312: iconst_0       
        //   313: iconst_4       
        //   314: aconst_null    
        //   315: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   318: ldc_w           "\n"
        //   321: ldc_w           "\\n"
        //   324: iconst_0       
        //   325: iconst_4       
        //   326: aconst_null    
        //   327: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   330: ldc_w           "\r"
        //   333: ldc_w           "\\r"
        //   336: iconst_0       
        //   337: iconst_4       
        //   338: aconst_null    
        //   339: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   342: astore          safeText
        //   344: iload_2         /* i */
        //   345: aload_3         /* text */
        //   346: invokevirtual   java/lang/String.length:()I
        //   349: if_icmpge       396
        //   352: new             Ljava/lang/StringBuilder;
        //   355: dup            
        //   356: invokespecial   java/lang/StringBuilder.<init>:()V
        //   359: ldc_w           "[size="
        //   362: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   365: aload_0         /* $this$commonToString */
        //   366: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getData$okio:()[B
        //   369: arraylength    
        //   370: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   373: ldc_w           " text="
        //   376: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   379: aload           safeText
        //   381: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   384: ldc_w           "\u2026]"
        //   387: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   390: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   393: goto            422
        //   396: new             Ljava/lang/StringBuilder;
        //   399: dup            
        //   400: invokespecial   java/lang/StringBuilder.<init>:()V
        //   403: ldc_w           "[text="
        //   406: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   409: aload           safeText
        //   411: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   414: bipush          93
        //   416: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   419: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   422: areturn        
        //    StackMapTable: 00 10 FC 00 14 01 40 01 06 FC 00 37 01 FF 00 3D 00 08 07 00 60 01 01 07 00 60 01 01 01 01 00 01 07 00 CB FF 00 00 00 08 07 00 60 01 01 07 00 60 01 01 01 01 00 02 07 00 CB 01 70 07 00 CB FF 00 0F 00 0A 07 00 60 01 01 07 00 60 01 01 01 01 00 01 00 01 07 00 CB FF 00 00 00 0A 07 00 60 01 01 07 00 60 01 01 01 01 00 01 00 02 07 00 CB 01 56 07 00 CB 4D 07 00 CB FF 00 15 00 0A 07 00 60 01 01 07 00 60 01 01 01 01 00 01 00 02 07 00 CB 07 00 60 FF 00 0E 00 03 07 00 60 01 01 00 01 07 00 74 00 FD 00 6B 07 00 74 07 00 74 59 07 00 74
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final int codePointIndexToCharIndex(final byte[] s, final int codePointCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* charCount */
        //     2: iconst_0       
        //     3: istore_3        /* j */
        //     4: aload_0         /* s */
        //     5: astore          4
        //     7: iconst_0       
        //     8: istore          5
        //    10: aload_0         /* s */
        //    11: arraylength    
        //    12: istore          endIndex$iv
        //    14: iconst_0       
        //    15: istore          $i$f$processUtf8CodePoints
        //    17: iload           beginIndex$iv
        //    19: istore          index$iv
        //    21: iload           index$iv
        //    23: iload           endIndex$iv
        //    25: if_icmpge       3870
        //    28: aload           $this$processUtf8CodePoints$iv
        //    30: iload           index$iv
        //    32: baload         
        //    33: istore          b0$iv
        //    35: nop            
        //    36: iload           b0$iv
        //    38: iflt            326
        //    41: iload           b0$iv
        //    43: istore          c
        //    45: iconst_0       
        //    46: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //    48: iload_3         /* j */
        //    49: istore          12
        //    51: iload           12
        //    53: iconst_1       
        //    54: iadd           
        //    55: istore_3        /* j */
        //    56: iload           12
        //    58: iload_1         /* codePointCount */
        //    59: if_icmpne       64
        //    62: iload_2         /* charCount */
        //    63: ireturn        
        //    64: iload           c
        //    66: bipush          10
        //    68: if_icmpeq       141
        //    71: iload           c
        //    73: bipush          13
        //    75: if_icmpeq       141
        //    78: iconst_0       
        //    79: istore          $i$f$isIsoControl
        //    81: iconst_0       
        //    82: iload           c
        //    84: if_icmpgt       102
        //    87: iload           c
        //    89: bipush          32
        //    91: if_icmpge       98
        //    94: iconst_1       
        //    95: goto            103
        //    98: iconst_0       
        //    99: goto            103
        //   102: iconst_0       
        //   103: ifne            133
        //   106: bipush          127
        //   108: iload           c
        //   110: if_icmpgt       129
        //   113: iload           c
        //   115: sipush          160
        //   118: if_icmpge       125
        //   121: iconst_1       
        //   122: goto            130
        //   125: iconst_0       
        //   126: goto            130
        //   129: iconst_0       
        //   130: ifeq            137
        //   133: iconst_1       
        //   134: goto            138
        //   137: iconst_0       
        //   138: ifne            149
        //   141: iload           c
        //   143: ldc_w           65533
        //   146: if_icmpne       151
        //   149: iconst_m1      
        //   150: ireturn        
        //   151: iload_2         /* charCount */
        //   152: iload           c
        //   154: ldc_w           65536
        //   157: if_icmpge       164
        //   160: iconst_1       
        //   161: goto            165
        //   164: iconst_2       
        //   165: iadd           
        //   166: istore_2        /* charCount */
        //   167: nop            
        //   168: nop            
        //   169: iload           index$iv
        //   171: iinc            index$iv, 1
        //   174: pop            
        //   175: iload           index$iv
        //   177: iload           endIndex$iv
        //   179: if_icmpge       21
        //   182: aload           $this$processUtf8CodePoints$iv
        //   184: iload           index$iv
        //   186: baload         
        //   187: iflt            21
        //   190: aload           $this$processUtf8CodePoints$iv
        //   192: iload           index$iv
        //   194: iinc            index$iv, 1
        //   197: baload         
        //   198: istore          c
        //   200: iconst_0       
        //   201: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //   203: iload_3         /* j */
        //   204: istore          12
        //   206: iload           12
        //   208: iconst_1       
        //   209: iadd           
        //   210: istore_3        /* j */
        //   211: iload           12
        //   213: iload_1         /* codePointCount */
        //   214: if_icmpne       219
        //   217: iload_2         /* charCount */
        //   218: ireturn        
        //   219: iload           c
        //   221: bipush          10
        //   223: if_icmpeq       296
        //   226: iload           c
        //   228: bipush          13
        //   230: if_icmpeq       296
        //   233: iconst_0       
        //   234: istore          $i$f$isIsoControl
        //   236: iconst_0       
        //   237: iload           c
        //   239: if_icmpgt       257
        //   242: iload           c
        //   244: bipush          32
        //   246: if_icmpge       253
        //   249: iconst_1       
        //   250: goto            258
        //   253: iconst_0       
        //   254: goto            258
        //   257: iconst_0       
        //   258: ifne            288
        //   261: bipush          127
        //   263: iload           c
        //   265: if_icmpgt       284
        //   268: iload           c
        //   270: sipush          160
        //   273: if_icmpge       280
        //   276: iconst_1       
        //   277: goto            285
        //   280: iconst_0       
        //   281: goto            285
        //   284: iconst_0       
        //   285: ifeq            292
        //   288: iconst_1       
        //   289: goto            293
        //   292: iconst_0       
        //   293: ifne            304
        //   296: iload           c
        //   298: ldc_w           65533
        //   301: if_icmpne       306
        //   304: iconst_m1      
        //   305: ireturn        
        //   306: iload_2         /* charCount */
        //   307: iload           c
        //   309: ldc_w           65536
        //   312: if_icmpge       319
        //   315: iconst_1       
        //   316: goto            320
        //   319: iconst_2       
        //   320: iadd           
        //   321: istore_2        /* charCount */
        //   322: nop            
        //   323: goto            175
        //   326: iload           b0$iv
        //   328: istore          13
        //   330: iconst_5       
        //   331: istore          other$iv$iv
        //   333: iconst_0       
        //   334: istore          $i$f$shr
        //   336: iload           $this$shr$iv$iv
        //   338: iload           other$iv$iv
        //   340: ishr           
        //   341: bipush          -2
        //   343: if_icmpne       1037
        //   346: iload           index$iv
        //   348: aload           $this$processUtf8CodePoints$iv
        //   350: astore          $this$process2Utf8Bytes$iv$iv
        //   352: iconst_0       
        //   353: istore          $i$f$process2Utf8Bytes
        //   355: iload           endIndex$iv
        //   357: iload           index$iv
        //   359: iconst_1       
        //   360: iadd           
        //   361: if_icmpgt       514
        //   364: ldc_w           65533
        //   367: istore          15
        //   369: istore          16
        //   371: iconst_0       
        //   372: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1$iv
        //   374: iload           it$iv
        //   376: istore          c
        //   378: iconst_0       
        //   379: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //   381: iload_3         /* j */
        //   382: istore          12
        //   384: iload           12
        //   386: iconst_1       
        //   387: iadd           
        //   388: istore_3        /* j */
        //   389: iload           12
        //   391: iload_1         /* codePointCount */
        //   392: if_icmpne       397
        //   395: iload_2         /* charCount */
        //   396: ireturn        
        //   397: iload           c
        //   399: bipush          10
        //   401: if_icmpeq       474
        //   404: iload           c
        //   406: bipush          13
        //   408: if_icmpeq       474
        //   411: iconst_0       
        //   412: istore          $i$f$isIsoControl
        //   414: iconst_0       
        //   415: iload           c
        //   417: if_icmpgt       435
        //   420: iload           c
        //   422: bipush          32
        //   424: if_icmpge       431
        //   427: iconst_1       
        //   428: goto            436
        //   431: iconst_0       
        //   432: goto            436
        //   435: iconst_0       
        //   436: ifne            466
        //   439: bipush          127
        //   441: iload           c
        //   443: if_icmpgt       462
        //   446: iload           c
        //   448: sipush          160
        //   451: if_icmpge       458
        //   454: iconst_1       
        //   455: goto            463
        //   458: iconst_0       
        //   459: goto            463
        //   462: iconst_0       
        //   463: ifeq            470
        //   466: iconst_1       
        //   467: goto            471
        //   470: iconst_0       
        //   471: ifne            482
        //   474: iload           c
        //   476: ldc_w           65533
        //   479: if_icmpne       484
        //   482: iconst_m1      
        //   483: ireturn        
        //   484: iload_2         /* charCount */
        //   485: iload           c
        //   487: ldc_w           65536
        //   490: if_icmpge       497
        //   493: iconst_1       
        //   494: goto            498
        //   497: iconst_2       
        //   498: iadd           
        //   499: istore_2        /* charCount */
        //   500: nop            
        //   501: nop            
        //   502: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   505: astore          18
        //   507: iload           16
        //   509: nop            
        //   510: iconst_1       
        //   511: goto            1031
        //   514: aload           $this$process2Utf8Bytes$iv$iv
        //   516: iload           index$iv
        //   518: baload         
        //   519: istore          b0$iv$iv
        //   521: aload           $this$process2Utf8Bytes$iv$iv
        //   523: iload           index$iv
        //   525: iconst_1       
        //   526: iadd           
        //   527: baload         
        //   528: istore          b1$iv$iv
        //   530: iconst_0       
        //   531: istore          $i$f$isUtf8Continuation
        //   533: iload           b1$iv$iv
        //   535: istore          22
        //   537: sipush          192
        //   540: istore          other$iv$iv$iv$iv
        //   542: iconst_0       
        //   543: istore          $i$f$and
        //   545: iload           $this$and$iv$iv$iv$iv
        //   547: iload           other$iv$iv$iv$iv
        //   549: iand           
        //   550: sipush          128
        //   553: if_icmpne       560
        //   556: iconst_1       
        //   557: goto            561
        //   560: iconst_0       
        //   561: ifne            714
        //   564: ldc_w           65533
        //   567: istore          15
        //   569: istore          16
        //   571: iconst_0       
        //   572: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1$iv
        //   574: iload           it$iv
        //   576: istore          c
        //   578: iconst_0       
        //   579: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //   581: iload_3         /* j */
        //   582: istore          12
        //   584: iload           12
        //   586: iconst_1       
        //   587: iadd           
        //   588: istore_3        /* j */
        //   589: iload           12
        //   591: iload_1         /* codePointCount */
        //   592: if_icmpne       597
        //   595: iload_2         /* charCount */
        //   596: ireturn        
        //   597: iload           c
        //   599: bipush          10
        //   601: if_icmpeq       674
        //   604: iload           c
        //   606: bipush          13
        //   608: if_icmpeq       674
        //   611: iconst_0       
        //   612: istore          $i$f$isIsoControl
        //   614: iconst_0       
        //   615: iload           c
        //   617: if_icmpgt       635
        //   620: iload           c
        //   622: bipush          32
        //   624: if_icmpge       631
        //   627: iconst_1       
        //   628: goto            636
        //   631: iconst_0       
        //   632: goto            636
        //   635: iconst_0       
        //   636: ifne            666
        //   639: bipush          127
        //   641: iload           c
        //   643: if_icmpgt       662
        //   646: iload           c
        //   648: sipush          160
        //   651: if_icmpge       658
        //   654: iconst_1       
        //   655: goto            663
        //   658: iconst_0       
        //   659: goto            663
        //   662: iconst_0       
        //   663: ifeq            670
        //   666: iconst_1       
        //   667: goto            671
        //   670: iconst_0       
        //   671: ifne            682
        //   674: iload           c
        //   676: ldc_w           65533
        //   679: if_icmpne       684
        //   682: iconst_m1      
        //   683: ireturn        
        //   684: iload_2         /* charCount */
        //   685: iload           c
        //   687: ldc_w           65536
        //   690: if_icmpge       697
        //   693: iconst_1       
        //   694: goto            698
        //   697: iconst_2       
        //   698: iadd           
        //   699: istore_2        /* charCount */
        //   700: nop            
        //   701: nop            
        //   702: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   705: astore          18
        //   707: iload           16
        //   709: nop            
        //   710: iconst_1       
        //   711: goto            1031
        //   714: sipush          3968
        //   717: iload           b1$iv$iv
        //   719: ixor           
        //   720: iload           b0$iv$iv
        //   722: bipush          6
        //   724: ishl           
        //   725: ixor           
        //   726: istore          codePoint$iv$iv
        //   728: nop            
        //   729: iload           codePoint$iv$iv
        //   731: sipush          128
        //   734: if_icmpge       885
        //   737: ldc_w           65533
        //   740: istore          15
        //   742: istore          16
        //   744: iconst_0       
        //   745: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1$iv
        //   747: iload           it$iv
        //   749: istore          c
        //   751: iconst_0       
        //   752: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //   754: iload_3         /* j */
        //   755: istore          12
        //   757: iload           12
        //   759: iconst_1       
        //   760: iadd           
        //   761: istore_3        /* j */
        //   762: iload           12
        //   764: iload_1         /* codePointCount */
        //   765: if_icmpne       770
        //   768: iload_2         /* charCount */
        //   769: ireturn        
        //   770: iload           c
        //   772: bipush          10
        //   774: if_icmpeq       847
        //   777: iload           c
        //   779: bipush          13
        //   781: if_icmpeq       847
        //   784: iconst_0       
        //   785: istore          $i$f$isIsoControl
        //   787: iconst_0       
        //   788: iload           c
        //   790: if_icmpgt       808
        //   793: iload           c
        //   795: bipush          32
        //   797: if_icmpge       804
        //   800: iconst_1       
        //   801: goto            809
        //   804: iconst_0       
        //   805: goto            809
        //   808: iconst_0       
        //   809: ifne            839
        //   812: bipush          127
        //   814: iload           c
        //   816: if_icmpgt       835
        //   819: iload           c
        //   821: sipush          160
        //   824: if_icmpge       831
        //   827: iconst_1       
        //   828: goto            836
        //   831: iconst_0       
        //   832: goto            836
        //   835: iconst_0       
        //   836: ifeq            843
        //   839: iconst_1       
        //   840: goto            844
        //   843: iconst_0       
        //   844: ifne            855
        //   847: iload           c
        //   849: ldc_w           65533
        //   852: if_icmpne       857
        //   855: iconst_m1      
        //   856: ireturn        
        //   857: iload_2         /* charCount */
        //   858: iload           c
        //   860: ldc_w           65536
        //   863: if_icmpge       870
        //   866: iconst_1       
        //   867: goto            871
        //   870: iconst_2       
        //   871: iadd           
        //   872: istore_2        /* charCount */
        //   873: nop            
        //   874: nop            
        //   875: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   878: astore          18
        //   880: iload           16
        //   882: goto            1030
        //   885: iload           codePoint$iv$iv
        //   887: istore          15
        //   889: istore          16
        //   891: iconst_0       
        //   892: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1$iv
        //   894: iload           it$iv
        //   896: istore          c
        //   898: iconst_0       
        //   899: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //   901: iload_3         /* j */
        //   902: istore          12
        //   904: iload           12
        //   906: iconst_1       
        //   907: iadd           
        //   908: istore_3        /* j */
        //   909: iload           12
        //   911: iload_1         /* codePointCount */
        //   912: if_icmpne       917
        //   915: iload_2         /* charCount */
        //   916: ireturn        
        //   917: iload           c
        //   919: bipush          10
        //   921: if_icmpeq       994
        //   924: iload           c
        //   926: bipush          13
        //   928: if_icmpeq       994
        //   931: iconst_0       
        //   932: istore          $i$f$isIsoControl
        //   934: iconst_0       
        //   935: iload           c
        //   937: if_icmpgt       955
        //   940: iload           c
        //   942: bipush          32
        //   944: if_icmpge       951
        //   947: iconst_1       
        //   948: goto            956
        //   951: iconst_0       
        //   952: goto            956
        //   955: iconst_0       
        //   956: ifne            986
        //   959: bipush          127
        //   961: iload           c
        //   963: if_icmpgt       982
        //   966: iload           c
        //   968: sipush          160
        //   971: if_icmpge       978
        //   974: iconst_1       
        //   975: goto            983
        //   978: iconst_0       
        //   979: goto            983
        //   982: iconst_0       
        //   983: ifeq            990
        //   986: iconst_1       
        //   987: goto            991
        //   990: iconst_0       
        //   991: ifne            1002
        //   994: iload           c
        //   996: ldc_w           65533
        //   999: if_icmpne       1004
        //  1002: iconst_m1      
        //  1003: ireturn        
        //  1004: iload_2         /* charCount */
        //  1005: iload           c
        //  1007: ldc_w           65536
        //  1010: if_icmpge       1017
        //  1013: iconst_1       
        //  1014: goto            1018
        //  1017: iconst_2       
        //  1018: iadd           
        //  1019: istore_2        /* charCount */
        //  1020: nop            
        //  1021: nop            
        //  1022: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1025: astore          18
        //  1027: iload           16
        //  1029: nop            
        //  1030: iconst_2       
        //  1031: iadd           
        //  1032: istore          index$iv
        //  1034: goto            21
        //  1037: iload           b0$iv
        //  1039: istore          13
        //  1041: iconst_4       
        //  1042: istore          other$iv$iv
        //  1044: iconst_0       
        //  1045: istore          $i$f$shr
        //  1047: iload           $this$shr$iv$iv
        //  1049: iload           other$iv$iv
        //  1051: ishr           
        //  1052: bipush          -2
        //  1054: if_icmpne       2179
        //  1057: iload           index$iv
        //  1059: aload           $this$processUtf8CodePoints$iv
        //  1061: astore          $this$process3Utf8Bytes$iv$iv
        //  1063: iconst_0       
        //  1064: istore          $i$f$process3Utf8Bytes
        //  1066: iload           endIndex$iv
        //  1068: iload           index$iv
        //  1070: iconst_2       
        //  1071: iadd           
        //  1072: if_icmpgt       1281
        //  1075: ldc_w           65533
        //  1078: istore          15
        //  1080: istore          16
        //  1082: iconst_0       
        //  1083: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  1085: iload           it$iv
        //  1087: istore          c
        //  1089: iconst_0       
        //  1090: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  1092: iload_3         /* j */
        //  1093: istore          12
        //  1095: iload           12
        //  1097: iconst_1       
        //  1098: iadd           
        //  1099: istore_3        /* j */
        //  1100: iload           12
        //  1102: iload_1         /* codePointCount */
        //  1103: if_icmpne       1108
        //  1106: iload_2         /* charCount */
        //  1107: ireturn        
        //  1108: iload           c
        //  1110: bipush          10
        //  1112: if_icmpeq       1185
        //  1115: iload           c
        //  1117: bipush          13
        //  1119: if_icmpeq       1185
        //  1122: iconst_0       
        //  1123: istore          $i$f$isIsoControl
        //  1125: iconst_0       
        //  1126: iload           c
        //  1128: if_icmpgt       1146
        //  1131: iload           c
        //  1133: bipush          32
        //  1135: if_icmpge       1142
        //  1138: iconst_1       
        //  1139: goto            1147
        //  1142: iconst_0       
        //  1143: goto            1147
        //  1146: iconst_0       
        //  1147: ifne            1177
        //  1150: bipush          127
        //  1152: iload           c
        //  1154: if_icmpgt       1173
        //  1157: iload           c
        //  1159: sipush          160
        //  1162: if_icmpge       1169
        //  1165: iconst_1       
        //  1166: goto            1174
        //  1169: iconst_0       
        //  1170: goto            1174
        //  1173: iconst_0       
        //  1174: ifeq            1181
        //  1177: iconst_1       
        //  1178: goto            1182
        //  1181: iconst_0       
        //  1182: ifne            1193
        //  1185: iload           c
        //  1187: ldc_w           65533
        //  1190: if_icmpne       1195
        //  1193: iconst_m1      
        //  1194: ireturn        
        //  1195: iload_2         /* charCount */
        //  1196: iload           c
        //  1198: ldc_w           65536
        //  1201: if_icmpge       1208
        //  1204: iconst_1       
        //  1205: goto            1209
        //  1208: iconst_2       
        //  1209: iadd           
        //  1210: istore_2        /* charCount */
        //  1211: nop            
        //  1212: nop            
        //  1213: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1216: astore          18
        //  1218: iload           16
        //  1220: nop            
        //  1221: iload           endIndex$iv
        //  1223: iload           index$iv
        //  1225: iconst_1       
        //  1226: iadd           
        //  1227: if_icmple       1273
        //  1230: aload           $this$process3Utf8Bytes$iv$iv
        //  1232: iload           index$iv
        //  1234: iconst_1       
        //  1235: iadd           
        //  1236: baload         
        //  1237: istore          byte$iv$iv$iv
        //  1239: iconst_0       
        //  1240: istore          $i$f$isUtf8Continuation
        //  1242: iload           byte$iv$iv$iv
        //  1244: istore          21
        //  1246: sipush          192
        //  1249: istore          other$iv$iv$iv$iv
        //  1251: iconst_0       
        //  1252: istore          $i$f$and
        //  1254: iload           $this$and$iv$iv$iv$iv
        //  1256: iload           other$iv$iv$iv$iv
        //  1258: iand           
        //  1259: sipush          128
        //  1262: if_icmpne       1269
        //  1265: iconst_1       
        //  1266: goto            1270
        //  1269: iconst_0       
        //  1270: ifne            1277
        //  1273: iconst_1       
        //  1274: goto            2173
        //  1277: iconst_2       
        //  1278: goto            2173
        //  1281: aload           $this$process3Utf8Bytes$iv$iv
        //  1283: iload           index$iv
        //  1285: baload         
        //  1286: istore          b0$iv$iv
        //  1288: aload           $this$process3Utf8Bytes$iv$iv
        //  1290: iload           index$iv
        //  1292: iconst_1       
        //  1293: iadd           
        //  1294: baload         
        //  1295: istore          b1$iv$iv
        //  1297: iconst_0       
        //  1298: istore          $i$f$isUtf8Continuation
        //  1300: iload           b1$iv$iv
        //  1302: istore          22
        //  1304: sipush          192
        //  1307: istore          other$iv$iv$iv$iv
        //  1309: iconst_0       
        //  1310: istore          $i$f$and
        //  1312: iload           $this$and$iv$iv$iv$iv
        //  1314: iload           other$iv$iv$iv$iv
        //  1316: iand           
        //  1317: sipush          128
        //  1320: if_icmpne       1327
        //  1323: iconst_1       
        //  1324: goto            1328
        //  1327: iconst_0       
        //  1328: ifne            1481
        //  1331: ldc_w           65533
        //  1334: istore          15
        //  1336: istore          16
        //  1338: iconst_0       
        //  1339: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  1341: iload           it$iv
        //  1343: istore          c
        //  1345: iconst_0       
        //  1346: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  1348: iload_3         /* j */
        //  1349: istore          12
        //  1351: iload           12
        //  1353: iconst_1       
        //  1354: iadd           
        //  1355: istore_3        /* j */
        //  1356: iload           12
        //  1358: iload_1         /* codePointCount */
        //  1359: if_icmpne       1364
        //  1362: iload_2         /* charCount */
        //  1363: ireturn        
        //  1364: iload           c
        //  1366: bipush          10
        //  1368: if_icmpeq       1441
        //  1371: iload           c
        //  1373: bipush          13
        //  1375: if_icmpeq       1441
        //  1378: iconst_0       
        //  1379: istore          $i$f$isIsoControl
        //  1381: iconst_0       
        //  1382: iload           c
        //  1384: if_icmpgt       1402
        //  1387: iload           c
        //  1389: bipush          32
        //  1391: if_icmpge       1398
        //  1394: iconst_1       
        //  1395: goto            1403
        //  1398: iconst_0       
        //  1399: goto            1403
        //  1402: iconst_0       
        //  1403: ifne            1433
        //  1406: bipush          127
        //  1408: iload           c
        //  1410: if_icmpgt       1429
        //  1413: iload           c
        //  1415: sipush          160
        //  1418: if_icmpge       1425
        //  1421: iconst_1       
        //  1422: goto            1430
        //  1425: iconst_0       
        //  1426: goto            1430
        //  1429: iconst_0       
        //  1430: ifeq            1437
        //  1433: iconst_1       
        //  1434: goto            1438
        //  1437: iconst_0       
        //  1438: ifne            1449
        //  1441: iload           c
        //  1443: ldc_w           65533
        //  1446: if_icmpne       1451
        //  1449: iconst_m1      
        //  1450: ireturn        
        //  1451: iload_2         /* charCount */
        //  1452: iload           c
        //  1454: ldc_w           65536
        //  1457: if_icmpge       1464
        //  1460: iconst_1       
        //  1461: goto            1465
        //  1464: iconst_2       
        //  1465: iadd           
        //  1466: istore_2        /* charCount */
        //  1467: nop            
        //  1468: nop            
        //  1469: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1472: astore          18
        //  1474: iload           16
        //  1476: nop            
        //  1477: iconst_1       
        //  1478: goto            2173
        //  1481: aload           $this$process3Utf8Bytes$iv$iv
        //  1483: iload           index$iv
        //  1485: iconst_2       
        //  1486: iadd           
        //  1487: baload         
        //  1488: istore          b2$iv$iv
        //  1490: iconst_0       
        //  1491: istore          $i$f$isUtf8Continuation
        //  1493: iload           b2$iv$iv
        //  1495: istore          23
        //  1497: sipush          192
        //  1500: istore          other$iv$iv$iv$iv
        //  1502: iconst_0       
        //  1503: istore          $i$f$and
        //  1505: iload           $this$and$iv$iv$iv$iv
        //  1507: iload           other$iv$iv$iv$iv
        //  1509: iand           
        //  1510: sipush          128
        //  1513: if_icmpne       1520
        //  1516: iconst_1       
        //  1517: goto            1521
        //  1520: iconst_0       
        //  1521: ifne            1674
        //  1524: ldc_w           65533
        //  1527: istore          15
        //  1529: istore          16
        //  1531: iconst_0       
        //  1532: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  1534: iload           it$iv
        //  1536: istore          c
        //  1538: iconst_0       
        //  1539: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  1541: iload_3         /* j */
        //  1542: istore          12
        //  1544: iload           12
        //  1546: iconst_1       
        //  1547: iadd           
        //  1548: istore_3        /* j */
        //  1549: iload           12
        //  1551: iload_1         /* codePointCount */
        //  1552: if_icmpne       1557
        //  1555: iload_2         /* charCount */
        //  1556: ireturn        
        //  1557: iload           c
        //  1559: bipush          10
        //  1561: if_icmpeq       1634
        //  1564: iload           c
        //  1566: bipush          13
        //  1568: if_icmpeq       1634
        //  1571: iconst_0       
        //  1572: istore          $i$f$isIsoControl
        //  1574: iconst_0       
        //  1575: iload           c
        //  1577: if_icmpgt       1595
        //  1580: iload           c
        //  1582: bipush          32
        //  1584: if_icmpge       1591
        //  1587: iconst_1       
        //  1588: goto            1596
        //  1591: iconst_0       
        //  1592: goto            1596
        //  1595: iconst_0       
        //  1596: ifne            1626
        //  1599: bipush          127
        //  1601: iload           c
        //  1603: if_icmpgt       1622
        //  1606: iload           c
        //  1608: sipush          160
        //  1611: if_icmpge       1618
        //  1614: iconst_1       
        //  1615: goto            1623
        //  1618: iconst_0       
        //  1619: goto            1623
        //  1622: iconst_0       
        //  1623: ifeq            1630
        //  1626: iconst_1       
        //  1627: goto            1631
        //  1630: iconst_0       
        //  1631: ifne            1642
        //  1634: iload           c
        //  1636: ldc_w           65533
        //  1639: if_icmpne       1644
        //  1642: iconst_m1      
        //  1643: ireturn        
        //  1644: iload_2         /* charCount */
        //  1645: iload           c
        //  1647: ldc_w           65536
        //  1650: if_icmpge       1657
        //  1653: iconst_1       
        //  1654: goto            1658
        //  1657: iconst_2       
        //  1658: iadd           
        //  1659: istore_2        /* charCount */
        //  1660: nop            
        //  1661: nop            
        //  1662: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1665: astore          18
        //  1667: iload           16
        //  1669: nop            
        //  1670: iconst_2       
        //  1671: goto            2173
        //  1674: ldc_w           -123008
        //  1677: iload           b2$iv$iv
        //  1679: ixor           
        //  1680: iload           b1$iv$iv
        //  1682: bipush          6
        //  1684: ishl           
        //  1685: ixor           
        //  1686: iload           b0$iv$iv
        //  1688: bipush          12
        //  1690: ishl           
        //  1691: ixor           
        //  1692: istore          codePoint$iv$iv
        //  1694: nop            
        //  1695: iload           codePoint$iv$iv
        //  1697: sipush          2048
        //  1700: if_icmpge       1851
        //  1703: ldc_w           65533
        //  1706: istore          15
        //  1708: istore          16
        //  1710: iconst_0       
        //  1711: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  1713: iload           it$iv
        //  1715: istore          c
        //  1717: iconst_0       
        //  1718: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  1720: iload_3         /* j */
        //  1721: istore          12
        //  1723: iload           12
        //  1725: iconst_1       
        //  1726: iadd           
        //  1727: istore_3        /* j */
        //  1728: iload           12
        //  1730: iload_1         /* codePointCount */
        //  1731: if_icmpne       1736
        //  1734: iload_2         /* charCount */
        //  1735: ireturn        
        //  1736: iload           c
        //  1738: bipush          10
        //  1740: if_icmpeq       1813
        //  1743: iload           c
        //  1745: bipush          13
        //  1747: if_icmpeq       1813
        //  1750: iconst_0       
        //  1751: istore          $i$f$isIsoControl
        //  1753: iconst_0       
        //  1754: iload           c
        //  1756: if_icmpgt       1774
        //  1759: iload           c
        //  1761: bipush          32
        //  1763: if_icmpge       1770
        //  1766: iconst_1       
        //  1767: goto            1775
        //  1770: iconst_0       
        //  1771: goto            1775
        //  1774: iconst_0       
        //  1775: ifne            1805
        //  1778: bipush          127
        //  1780: iload           c
        //  1782: if_icmpgt       1801
        //  1785: iload           c
        //  1787: sipush          160
        //  1790: if_icmpge       1797
        //  1793: iconst_1       
        //  1794: goto            1802
        //  1797: iconst_0       
        //  1798: goto            1802
        //  1801: iconst_0       
        //  1802: ifeq            1809
        //  1805: iconst_1       
        //  1806: goto            1810
        //  1809: iconst_0       
        //  1810: ifne            1821
        //  1813: iload           c
        //  1815: ldc_w           65533
        //  1818: if_icmpne       1823
        //  1821: iconst_m1      
        //  1822: ireturn        
        //  1823: iload_2         /* charCount */
        //  1824: iload           c
        //  1826: ldc_w           65536
        //  1829: if_icmpge       1836
        //  1832: iconst_1       
        //  1833: goto            1837
        //  1836: iconst_2       
        //  1837: iadd           
        //  1838: istore_2        /* charCount */
        //  1839: nop            
        //  1840: nop            
        //  1841: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1844: astore          18
        //  1846: iload           16
        //  1848: goto            2172
        //  1851: ldc_w           55296
        //  1854: iload           codePoint$iv$iv
        //  1856: if_icmpgt       1875
        //  1859: iload           codePoint$iv$iv
        //  1861: ldc_w           57344
        //  1864: if_icmpge       1871
        //  1867: iconst_1       
        //  1868: goto            1876
        //  1871: iconst_0       
        //  1872: goto            1876
        //  1875: iconst_0       
        //  1876: ifeq            2027
        //  1879: ldc_w           65533
        //  1882: istore          15
        //  1884: istore          16
        //  1886: iconst_0       
        //  1887: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  1889: iload           it$iv
        //  1891: istore          c
        //  1893: iconst_0       
        //  1894: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  1896: iload_3         /* j */
        //  1897: istore          12
        //  1899: iload           12
        //  1901: iconst_1       
        //  1902: iadd           
        //  1903: istore_3        /* j */
        //  1904: iload           12
        //  1906: iload_1         /* codePointCount */
        //  1907: if_icmpne       1912
        //  1910: iload_2         /* charCount */
        //  1911: ireturn        
        //  1912: iload           c
        //  1914: bipush          10
        //  1916: if_icmpeq       1989
        //  1919: iload           c
        //  1921: bipush          13
        //  1923: if_icmpeq       1989
        //  1926: iconst_0       
        //  1927: istore          $i$f$isIsoControl
        //  1929: iconst_0       
        //  1930: iload           c
        //  1932: if_icmpgt       1950
        //  1935: iload           c
        //  1937: bipush          32
        //  1939: if_icmpge       1946
        //  1942: iconst_1       
        //  1943: goto            1951
        //  1946: iconst_0       
        //  1947: goto            1951
        //  1950: iconst_0       
        //  1951: ifne            1981
        //  1954: bipush          127
        //  1956: iload           c
        //  1958: if_icmpgt       1977
        //  1961: iload           c
        //  1963: sipush          160
        //  1966: if_icmpge       1973
        //  1969: iconst_1       
        //  1970: goto            1978
        //  1973: iconst_0       
        //  1974: goto            1978
        //  1977: iconst_0       
        //  1978: ifeq            1985
        //  1981: iconst_1       
        //  1982: goto            1986
        //  1985: iconst_0       
        //  1986: ifne            1997
        //  1989: iload           c
        //  1991: ldc_w           65533
        //  1994: if_icmpne       1999
        //  1997: iconst_m1      
        //  1998: ireturn        
        //  1999: iload_2         /* charCount */
        //  2000: iload           c
        //  2002: ldc_w           65536
        //  2005: if_icmpge       2012
        //  2008: iconst_1       
        //  2009: goto            2013
        //  2012: iconst_2       
        //  2013: iadd           
        //  2014: istore_2        /* charCount */
        //  2015: nop            
        //  2016: nop            
        //  2017: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2020: astore          18
        //  2022: iload           16
        //  2024: goto            2172
        //  2027: iload           codePoint$iv$iv
        //  2029: istore          15
        //  2031: istore          16
        //  2033: iconst_0       
        //  2034: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2$iv
        //  2036: iload           it$iv
        //  2038: istore          c
        //  2040: iconst_0       
        //  2041: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  2043: iload_3         /* j */
        //  2044: istore          12
        //  2046: iload           12
        //  2048: iconst_1       
        //  2049: iadd           
        //  2050: istore_3        /* j */
        //  2051: iload           12
        //  2053: iload_1         /* codePointCount */
        //  2054: if_icmpne       2059
        //  2057: iload_2         /* charCount */
        //  2058: ireturn        
        //  2059: iload           c
        //  2061: bipush          10
        //  2063: if_icmpeq       2136
        //  2066: iload           c
        //  2068: bipush          13
        //  2070: if_icmpeq       2136
        //  2073: iconst_0       
        //  2074: istore          $i$f$isIsoControl
        //  2076: iconst_0       
        //  2077: iload           c
        //  2079: if_icmpgt       2097
        //  2082: iload           c
        //  2084: bipush          32
        //  2086: if_icmpge       2093
        //  2089: iconst_1       
        //  2090: goto            2098
        //  2093: iconst_0       
        //  2094: goto            2098
        //  2097: iconst_0       
        //  2098: ifne            2128
        //  2101: bipush          127
        //  2103: iload           c
        //  2105: if_icmpgt       2124
        //  2108: iload           c
        //  2110: sipush          160
        //  2113: if_icmpge       2120
        //  2116: iconst_1       
        //  2117: goto            2125
        //  2120: iconst_0       
        //  2121: goto            2125
        //  2124: iconst_0       
        //  2125: ifeq            2132
        //  2128: iconst_1       
        //  2129: goto            2133
        //  2132: iconst_0       
        //  2133: ifne            2144
        //  2136: iload           c
        //  2138: ldc_w           65533
        //  2141: if_icmpne       2146
        //  2144: iconst_m1      
        //  2145: ireturn        
        //  2146: iload_2         /* charCount */
        //  2147: iload           c
        //  2149: ldc_w           65536
        //  2152: if_icmpge       2159
        //  2155: iconst_1       
        //  2156: goto            2160
        //  2159: iconst_2       
        //  2160: iadd           
        //  2161: istore_2        /* charCount */
        //  2162: nop            
        //  2163: nop            
        //  2164: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2167: astore          18
        //  2169: iload           16
        //  2171: nop            
        //  2172: iconst_3       
        //  2173: iadd           
        //  2174: istore          index$iv
        //  2176: goto            21
        //  2179: iload           b0$iv
        //  2181: istore          13
        //  2183: iconst_3       
        //  2184: istore          other$iv$iv
        //  2186: iconst_0       
        //  2187: istore          $i$f$shr
        //  2189: iload           $this$shr$iv$iv
        //  2191: iload           other$iv$iv
        //  2193: ishr           
        //  2194: bipush          -2
        //  2196: if_icmpne       3732
        //  2199: iload           index$iv
        //  2201: aload           $this$processUtf8CodePoints$iv
        //  2203: astore          $this$process4Utf8Bytes$iv$iv
        //  2205: iconst_0       
        //  2206: istore          $i$f$process4Utf8Bytes
        //  2208: iload           endIndex$iv
        //  2210: iload           index$iv
        //  2212: iconst_3       
        //  2213: iadd           
        //  2214: if_icmpgt       2479
        //  2217: ldc_w           65533
        //  2220: istore          15
        //  2222: istore          16
        //  2224: iconst_0       
        //  2225: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  2227: iload           it$iv
        //  2229: istore          c
        //  2231: iconst_0       
        //  2232: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  2234: iload_3         /* j */
        //  2235: istore          12
        //  2237: iload           12
        //  2239: iconst_1       
        //  2240: iadd           
        //  2241: istore_3        /* j */
        //  2242: iload           12
        //  2244: iload_1         /* codePointCount */
        //  2245: if_icmpne       2250
        //  2248: iload_2         /* charCount */
        //  2249: ireturn        
        //  2250: iload           c
        //  2252: bipush          10
        //  2254: if_icmpeq       2327
        //  2257: iload           c
        //  2259: bipush          13
        //  2261: if_icmpeq       2327
        //  2264: iconst_0       
        //  2265: istore          $i$f$isIsoControl
        //  2267: iconst_0       
        //  2268: iload           c
        //  2270: if_icmpgt       2288
        //  2273: iload           c
        //  2275: bipush          32
        //  2277: if_icmpge       2284
        //  2280: iconst_1       
        //  2281: goto            2289
        //  2284: iconst_0       
        //  2285: goto            2289
        //  2288: iconst_0       
        //  2289: ifne            2319
        //  2292: bipush          127
        //  2294: iload           c
        //  2296: if_icmpgt       2315
        //  2299: iload           c
        //  2301: sipush          160
        //  2304: if_icmpge       2311
        //  2307: iconst_1       
        //  2308: goto            2316
        //  2311: iconst_0       
        //  2312: goto            2316
        //  2315: iconst_0       
        //  2316: ifeq            2323
        //  2319: iconst_1       
        //  2320: goto            2324
        //  2323: iconst_0       
        //  2324: ifne            2335
        //  2327: iload           c
        //  2329: ldc_w           65533
        //  2332: if_icmpne       2337
        //  2335: iconst_m1      
        //  2336: ireturn        
        //  2337: iload_2         /* charCount */
        //  2338: iload           c
        //  2340: ldc_w           65536
        //  2343: if_icmpge       2350
        //  2346: iconst_1       
        //  2347: goto            2351
        //  2350: iconst_2       
        //  2351: iadd           
        //  2352: istore_2        /* charCount */
        //  2353: nop            
        //  2354: nop            
        //  2355: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2358: astore          18
        //  2360: iload           16
        //  2362: nop            
        //  2363: iload           endIndex$iv
        //  2365: iload           index$iv
        //  2367: iconst_1       
        //  2368: iadd           
        //  2369: if_icmple       2415
        //  2372: aload           $this$process4Utf8Bytes$iv$iv
        //  2374: iload           index$iv
        //  2376: iconst_1       
        //  2377: iadd           
        //  2378: baload         
        //  2379: istore          byte$iv$iv$iv
        //  2381: iconst_0       
        //  2382: istore          $i$f$isUtf8Continuation
        //  2384: iload           byte$iv$iv$iv
        //  2386: istore          21
        //  2388: sipush          192
        //  2391: istore          other$iv$iv$iv$iv
        //  2393: iconst_0       
        //  2394: istore          $i$f$and
        //  2396: iload           $this$and$iv$iv$iv$iv
        //  2398: iload           other$iv$iv$iv$iv
        //  2400: iand           
        //  2401: sipush          128
        //  2404: if_icmpne       2411
        //  2407: iconst_1       
        //  2408: goto            2412
        //  2411: iconst_0       
        //  2412: ifne            2419
        //  2415: iconst_1       
        //  2416: goto            3726
        //  2419: iload           endIndex$iv
        //  2421: iload           index$iv
        //  2423: iconst_2       
        //  2424: iadd           
        //  2425: if_icmple       2471
        //  2428: aload           $this$process4Utf8Bytes$iv$iv
        //  2430: iload           index$iv
        //  2432: iconst_2       
        //  2433: iadd           
        //  2434: baload         
        //  2435: istore          byte$iv$iv$iv
        //  2437: iconst_0       
        //  2438: istore          $i$f$isUtf8Continuation
        //  2440: iload           byte$iv$iv$iv
        //  2442: istore          21
        //  2444: sipush          192
        //  2447: istore          other$iv$iv$iv$iv
        //  2449: iconst_0       
        //  2450: istore          $i$f$and
        //  2452: iload           $this$and$iv$iv$iv$iv
        //  2454: iload           other$iv$iv$iv$iv
        //  2456: iand           
        //  2457: sipush          128
        //  2460: if_icmpne       2467
        //  2463: iconst_1       
        //  2464: goto            2468
        //  2467: iconst_0       
        //  2468: ifne            2475
        //  2471: iconst_2       
        //  2472: goto            3726
        //  2475: iconst_3       
        //  2476: goto            3726
        //  2479: aload           $this$process4Utf8Bytes$iv$iv
        //  2481: iload           index$iv
        //  2483: baload         
        //  2484: istore          b0$iv$iv
        //  2486: aload           $this$process4Utf8Bytes$iv$iv
        //  2488: iload           index$iv
        //  2490: iconst_1       
        //  2491: iadd           
        //  2492: baload         
        //  2493: istore          b1$iv$iv
        //  2495: iconst_0       
        //  2496: istore          $i$f$isUtf8Continuation
        //  2498: iload           b1$iv$iv
        //  2500: istore          22
        //  2502: sipush          192
        //  2505: istore          other$iv$iv$iv$iv
        //  2507: iconst_0       
        //  2508: istore          $i$f$and
        //  2510: iload           $this$and$iv$iv$iv$iv
        //  2512: iload           other$iv$iv$iv$iv
        //  2514: iand           
        //  2515: sipush          128
        //  2518: if_icmpne       2525
        //  2521: iconst_1       
        //  2522: goto            2526
        //  2525: iconst_0       
        //  2526: ifne            2679
        //  2529: ldc_w           65533
        //  2532: istore          15
        //  2534: istore          16
        //  2536: iconst_0       
        //  2537: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  2539: iload           it$iv
        //  2541: istore          c
        //  2543: iconst_0       
        //  2544: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  2546: iload_3         /* j */
        //  2547: istore          12
        //  2549: iload           12
        //  2551: iconst_1       
        //  2552: iadd           
        //  2553: istore_3        /* j */
        //  2554: iload           12
        //  2556: iload_1         /* codePointCount */
        //  2557: if_icmpne       2562
        //  2560: iload_2         /* charCount */
        //  2561: ireturn        
        //  2562: iload           c
        //  2564: bipush          10
        //  2566: if_icmpeq       2639
        //  2569: iload           c
        //  2571: bipush          13
        //  2573: if_icmpeq       2639
        //  2576: iconst_0       
        //  2577: istore          $i$f$isIsoControl
        //  2579: iconst_0       
        //  2580: iload           c
        //  2582: if_icmpgt       2600
        //  2585: iload           c
        //  2587: bipush          32
        //  2589: if_icmpge       2596
        //  2592: iconst_1       
        //  2593: goto            2601
        //  2596: iconst_0       
        //  2597: goto            2601
        //  2600: iconst_0       
        //  2601: ifne            2631
        //  2604: bipush          127
        //  2606: iload           c
        //  2608: if_icmpgt       2627
        //  2611: iload           c
        //  2613: sipush          160
        //  2616: if_icmpge       2623
        //  2619: iconst_1       
        //  2620: goto            2628
        //  2623: iconst_0       
        //  2624: goto            2628
        //  2627: iconst_0       
        //  2628: ifeq            2635
        //  2631: iconst_1       
        //  2632: goto            2636
        //  2635: iconst_0       
        //  2636: ifne            2647
        //  2639: iload           c
        //  2641: ldc_w           65533
        //  2644: if_icmpne       2649
        //  2647: iconst_m1      
        //  2648: ireturn        
        //  2649: iload_2         /* charCount */
        //  2650: iload           c
        //  2652: ldc_w           65536
        //  2655: if_icmpge       2662
        //  2658: iconst_1       
        //  2659: goto            2663
        //  2662: iconst_2       
        //  2663: iadd           
        //  2664: istore_2        /* charCount */
        //  2665: nop            
        //  2666: nop            
        //  2667: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2670: astore          18
        //  2672: iload           16
        //  2674: nop            
        //  2675: iconst_1       
        //  2676: goto            3726
        //  2679: aload           $this$process4Utf8Bytes$iv$iv
        //  2681: iload           index$iv
        //  2683: iconst_2       
        //  2684: iadd           
        //  2685: baload         
        //  2686: istore          b2$iv$iv
        //  2688: iconst_0       
        //  2689: istore          $i$f$isUtf8Continuation
        //  2691: iload           b2$iv$iv
        //  2693: istore          23
        //  2695: sipush          192
        //  2698: istore          other$iv$iv$iv$iv
        //  2700: iconst_0       
        //  2701: istore          $i$f$and
        //  2703: iload           $this$and$iv$iv$iv$iv
        //  2705: iload           other$iv$iv$iv$iv
        //  2707: iand           
        //  2708: sipush          128
        //  2711: if_icmpne       2718
        //  2714: iconst_1       
        //  2715: goto            2719
        //  2718: iconst_0       
        //  2719: ifne            2872
        //  2722: ldc_w           65533
        //  2725: istore          15
        //  2727: istore          16
        //  2729: iconst_0       
        //  2730: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  2732: iload           it$iv
        //  2734: istore          c
        //  2736: iconst_0       
        //  2737: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  2739: iload_3         /* j */
        //  2740: istore          12
        //  2742: iload           12
        //  2744: iconst_1       
        //  2745: iadd           
        //  2746: istore_3        /* j */
        //  2747: iload           12
        //  2749: iload_1         /* codePointCount */
        //  2750: if_icmpne       2755
        //  2753: iload_2         /* charCount */
        //  2754: ireturn        
        //  2755: iload           c
        //  2757: bipush          10
        //  2759: if_icmpeq       2832
        //  2762: iload           c
        //  2764: bipush          13
        //  2766: if_icmpeq       2832
        //  2769: iconst_0       
        //  2770: istore          $i$f$isIsoControl
        //  2772: iconst_0       
        //  2773: iload           c
        //  2775: if_icmpgt       2793
        //  2778: iload           c
        //  2780: bipush          32
        //  2782: if_icmpge       2789
        //  2785: iconst_1       
        //  2786: goto            2794
        //  2789: iconst_0       
        //  2790: goto            2794
        //  2793: iconst_0       
        //  2794: ifne            2824
        //  2797: bipush          127
        //  2799: iload           c
        //  2801: if_icmpgt       2820
        //  2804: iload           c
        //  2806: sipush          160
        //  2809: if_icmpge       2816
        //  2812: iconst_1       
        //  2813: goto            2821
        //  2816: iconst_0       
        //  2817: goto            2821
        //  2820: iconst_0       
        //  2821: ifeq            2828
        //  2824: iconst_1       
        //  2825: goto            2829
        //  2828: iconst_0       
        //  2829: ifne            2840
        //  2832: iload           c
        //  2834: ldc_w           65533
        //  2837: if_icmpne       2842
        //  2840: iconst_m1      
        //  2841: ireturn        
        //  2842: iload_2         /* charCount */
        //  2843: iload           c
        //  2845: ldc_w           65536
        //  2848: if_icmpge       2855
        //  2851: iconst_1       
        //  2852: goto            2856
        //  2855: iconst_2       
        //  2856: iadd           
        //  2857: istore_2        /* charCount */
        //  2858: nop            
        //  2859: nop            
        //  2860: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2863: astore          18
        //  2865: iload           16
        //  2867: nop            
        //  2868: iconst_2       
        //  2869: goto            3726
        //  2872: aload           $this$process4Utf8Bytes$iv$iv
        //  2874: iload           index$iv
        //  2876: iconst_3       
        //  2877: iadd           
        //  2878: baload         
        //  2879: istore          b3$iv$iv
        //  2881: iconst_0       
        //  2882: istore          $i$f$isUtf8Continuation
        //  2884: iload           b3$iv$iv
        //  2886: istore          24
        //  2888: sipush          192
        //  2891: istore          other$iv$iv$iv$iv
        //  2893: iconst_0       
        //  2894: istore          $i$f$and
        //  2896: iload           $this$and$iv$iv$iv$iv
        //  2898: iload           other$iv$iv$iv$iv
        //  2900: iand           
        //  2901: sipush          128
        //  2904: if_icmpne       2911
        //  2907: iconst_1       
        //  2908: goto            2912
        //  2911: iconst_0       
        //  2912: ifne            3065
        //  2915: ldc_w           65533
        //  2918: istore          15
        //  2920: istore          16
        //  2922: iconst_0       
        //  2923: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  2925: iload           it$iv
        //  2927: istore          c
        //  2929: iconst_0       
        //  2930: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  2932: iload_3         /* j */
        //  2933: istore          12
        //  2935: iload           12
        //  2937: iconst_1       
        //  2938: iadd           
        //  2939: istore_3        /* j */
        //  2940: iload           12
        //  2942: iload_1         /* codePointCount */
        //  2943: if_icmpne       2948
        //  2946: iload_2         /* charCount */
        //  2947: ireturn        
        //  2948: iload           c
        //  2950: bipush          10
        //  2952: if_icmpeq       3025
        //  2955: iload           c
        //  2957: bipush          13
        //  2959: if_icmpeq       3025
        //  2962: iconst_0       
        //  2963: istore          $i$f$isIsoControl
        //  2965: iconst_0       
        //  2966: iload           c
        //  2968: if_icmpgt       2986
        //  2971: iload           c
        //  2973: bipush          32
        //  2975: if_icmpge       2982
        //  2978: iconst_1       
        //  2979: goto            2987
        //  2982: iconst_0       
        //  2983: goto            2987
        //  2986: iconst_0       
        //  2987: ifne            3017
        //  2990: bipush          127
        //  2992: iload           c
        //  2994: if_icmpgt       3013
        //  2997: iload           c
        //  2999: sipush          160
        //  3002: if_icmpge       3009
        //  3005: iconst_1       
        //  3006: goto            3014
        //  3009: iconst_0       
        //  3010: goto            3014
        //  3013: iconst_0       
        //  3014: ifeq            3021
        //  3017: iconst_1       
        //  3018: goto            3022
        //  3021: iconst_0       
        //  3022: ifne            3033
        //  3025: iload           c
        //  3027: ldc_w           65533
        //  3030: if_icmpne       3035
        //  3033: iconst_m1      
        //  3034: ireturn        
        //  3035: iload_2         /* charCount */
        //  3036: iload           c
        //  3038: ldc_w           65536
        //  3041: if_icmpge       3048
        //  3044: iconst_1       
        //  3045: goto            3049
        //  3048: iconst_2       
        //  3049: iadd           
        //  3050: istore_2        /* charCount */
        //  3051: nop            
        //  3052: nop            
        //  3053: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  3056: astore          18
        //  3058: iload           16
        //  3060: nop            
        //  3061: iconst_3       
        //  3062: goto            3726
        //  3065: ldc_w           3678080
        //  3068: iload           b3$iv$iv
        //  3070: ixor           
        //  3071: iload           b2$iv$iv
        //  3073: bipush          6
        //  3075: ishl           
        //  3076: ixor           
        //  3077: iload           b1$iv$iv
        //  3079: bipush          12
        //  3081: ishl           
        //  3082: ixor           
        //  3083: iload           b0$iv$iv
        //  3085: bipush          18
        //  3087: ishl           
        //  3088: ixor           
        //  3089: istore          codePoint$iv$iv
        //  3091: nop            
        //  3092: iload           codePoint$iv$iv
        //  3094: ldc_w           1114111
        //  3097: if_icmple       3248
        //  3100: ldc_w           65533
        //  3103: istore          15
        //  3105: istore          16
        //  3107: iconst_0       
        //  3108: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  3110: iload           it$iv
        //  3112: istore          c
        //  3114: iconst_0       
        //  3115: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  3117: iload_3         /* j */
        //  3118: istore          12
        //  3120: iload           12
        //  3122: iconst_1       
        //  3123: iadd           
        //  3124: istore_3        /* j */
        //  3125: iload           12
        //  3127: iload_1         /* codePointCount */
        //  3128: if_icmpne       3133
        //  3131: iload_2         /* charCount */
        //  3132: ireturn        
        //  3133: iload           c
        //  3135: bipush          10
        //  3137: if_icmpeq       3210
        //  3140: iload           c
        //  3142: bipush          13
        //  3144: if_icmpeq       3210
        //  3147: iconst_0       
        //  3148: istore          $i$f$isIsoControl
        //  3150: iconst_0       
        //  3151: iload           c
        //  3153: if_icmpgt       3171
        //  3156: iload           c
        //  3158: bipush          32
        //  3160: if_icmpge       3167
        //  3163: iconst_1       
        //  3164: goto            3172
        //  3167: iconst_0       
        //  3168: goto            3172
        //  3171: iconst_0       
        //  3172: ifne            3202
        //  3175: bipush          127
        //  3177: iload           c
        //  3179: if_icmpgt       3198
        //  3182: iload           c
        //  3184: sipush          160
        //  3187: if_icmpge       3194
        //  3190: iconst_1       
        //  3191: goto            3199
        //  3194: iconst_0       
        //  3195: goto            3199
        //  3198: iconst_0       
        //  3199: ifeq            3206
        //  3202: iconst_1       
        //  3203: goto            3207
        //  3206: iconst_0       
        //  3207: ifne            3218
        //  3210: iload           c
        //  3212: ldc_w           65533
        //  3215: if_icmpne       3220
        //  3218: iconst_m1      
        //  3219: ireturn        
        //  3220: iload_2         /* charCount */
        //  3221: iload           c
        //  3223: ldc_w           65536
        //  3226: if_icmpge       3233
        //  3229: iconst_1       
        //  3230: goto            3234
        //  3233: iconst_2       
        //  3234: iadd           
        //  3235: istore_2        /* charCount */
        //  3236: nop            
        //  3237: nop            
        //  3238: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  3241: astore          18
        //  3243: iload           16
        //  3245: goto            3725
        //  3248: ldc_w           55296
        //  3251: iload           codePoint$iv$iv
        //  3253: if_icmpgt       3272
        //  3256: iload           codePoint$iv$iv
        //  3258: ldc_w           57344
        //  3261: if_icmpge       3268
        //  3264: iconst_1       
        //  3265: goto            3273
        //  3268: iconst_0       
        //  3269: goto            3273
        //  3272: iconst_0       
        //  3273: ifeq            3424
        //  3276: ldc_w           65533
        //  3279: istore          15
        //  3281: istore          16
        //  3283: iconst_0       
        //  3284: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  3286: iload           it$iv
        //  3288: istore          c
        //  3290: iconst_0       
        //  3291: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  3293: iload_3         /* j */
        //  3294: istore          12
        //  3296: iload           12
        //  3298: iconst_1       
        //  3299: iadd           
        //  3300: istore_3        /* j */
        //  3301: iload           12
        //  3303: iload_1         /* codePointCount */
        //  3304: if_icmpne       3309
        //  3307: iload_2         /* charCount */
        //  3308: ireturn        
        //  3309: iload           c
        //  3311: bipush          10
        //  3313: if_icmpeq       3386
        //  3316: iload           c
        //  3318: bipush          13
        //  3320: if_icmpeq       3386
        //  3323: iconst_0       
        //  3324: istore          $i$f$isIsoControl
        //  3326: iconst_0       
        //  3327: iload           c
        //  3329: if_icmpgt       3347
        //  3332: iload           c
        //  3334: bipush          32
        //  3336: if_icmpge       3343
        //  3339: iconst_1       
        //  3340: goto            3348
        //  3343: iconst_0       
        //  3344: goto            3348
        //  3347: iconst_0       
        //  3348: ifne            3378
        //  3351: bipush          127
        //  3353: iload           c
        //  3355: if_icmpgt       3374
        //  3358: iload           c
        //  3360: sipush          160
        //  3363: if_icmpge       3370
        //  3366: iconst_1       
        //  3367: goto            3375
        //  3370: iconst_0       
        //  3371: goto            3375
        //  3374: iconst_0       
        //  3375: ifeq            3382
        //  3378: iconst_1       
        //  3379: goto            3383
        //  3382: iconst_0       
        //  3383: ifne            3394
        //  3386: iload           c
        //  3388: ldc_w           65533
        //  3391: if_icmpne       3396
        //  3394: iconst_m1      
        //  3395: ireturn        
        //  3396: iload_2         /* charCount */
        //  3397: iload           c
        //  3399: ldc_w           65536
        //  3402: if_icmpge       3409
        //  3405: iconst_1       
        //  3406: goto            3410
        //  3409: iconst_2       
        //  3410: iadd           
        //  3411: istore_2        /* charCount */
        //  3412: nop            
        //  3413: nop            
        //  3414: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  3417: astore          18
        //  3419: iload           16
        //  3421: goto            3725
        //  3424: iload           codePoint$iv$iv
        //  3426: ldc_w           65536
        //  3429: if_icmpge       3580
        //  3432: ldc_w           65533
        //  3435: istore          15
        //  3437: istore          16
        //  3439: iconst_0       
        //  3440: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  3442: iload           it$iv
        //  3444: istore          c
        //  3446: iconst_0       
        //  3447: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  3449: iload_3         /* j */
        //  3450: istore          12
        //  3452: iload           12
        //  3454: iconst_1       
        //  3455: iadd           
        //  3456: istore_3        /* j */
        //  3457: iload           12
        //  3459: iload_1         /* codePointCount */
        //  3460: if_icmpne       3465
        //  3463: iload_2         /* charCount */
        //  3464: ireturn        
        //  3465: iload           c
        //  3467: bipush          10
        //  3469: if_icmpeq       3542
        //  3472: iload           c
        //  3474: bipush          13
        //  3476: if_icmpeq       3542
        //  3479: iconst_0       
        //  3480: istore          $i$f$isIsoControl
        //  3482: iconst_0       
        //  3483: iload           c
        //  3485: if_icmpgt       3503
        //  3488: iload           c
        //  3490: bipush          32
        //  3492: if_icmpge       3499
        //  3495: iconst_1       
        //  3496: goto            3504
        //  3499: iconst_0       
        //  3500: goto            3504
        //  3503: iconst_0       
        //  3504: ifne            3534
        //  3507: bipush          127
        //  3509: iload           c
        //  3511: if_icmpgt       3530
        //  3514: iload           c
        //  3516: sipush          160
        //  3519: if_icmpge       3526
        //  3522: iconst_1       
        //  3523: goto            3531
        //  3526: iconst_0       
        //  3527: goto            3531
        //  3530: iconst_0       
        //  3531: ifeq            3538
        //  3534: iconst_1       
        //  3535: goto            3539
        //  3538: iconst_0       
        //  3539: ifne            3550
        //  3542: iload           c
        //  3544: ldc_w           65533
        //  3547: if_icmpne       3552
        //  3550: iconst_m1      
        //  3551: ireturn        
        //  3552: iload_2         /* charCount */
        //  3553: iload           c
        //  3555: ldc_w           65536
        //  3558: if_icmpge       3565
        //  3561: iconst_1       
        //  3562: goto            3566
        //  3565: iconst_2       
        //  3566: iadd           
        //  3567: istore_2        /* charCount */
        //  3568: nop            
        //  3569: nop            
        //  3570: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  3573: astore          18
        //  3575: iload           16
        //  3577: goto            3725
        //  3580: iload           codePoint$iv$iv
        //  3582: istore          15
        //  3584: istore          16
        //  3586: iconst_0       
        //  3587: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3$iv
        //  3589: iload           it$iv
        //  3591: istore          c
        //  3593: iconst_0       
        //  3594: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  3596: iload_3         /* j */
        //  3597: istore          12
        //  3599: iload           12
        //  3601: iconst_1       
        //  3602: iadd           
        //  3603: istore_3        /* j */
        //  3604: iload           12
        //  3606: iload_1         /* codePointCount */
        //  3607: if_icmpne       3612
        //  3610: iload_2         /* charCount */
        //  3611: ireturn        
        //  3612: iload           c
        //  3614: bipush          10
        //  3616: if_icmpeq       3689
        //  3619: iload           c
        //  3621: bipush          13
        //  3623: if_icmpeq       3689
        //  3626: iconst_0       
        //  3627: istore          $i$f$isIsoControl
        //  3629: iconst_0       
        //  3630: iload           c
        //  3632: if_icmpgt       3650
        //  3635: iload           c
        //  3637: bipush          32
        //  3639: if_icmpge       3646
        //  3642: iconst_1       
        //  3643: goto            3651
        //  3646: iconst_0       
        //  3647: goto            3651
        //  3650: iconst_0       
        //  3651: ifne            3681
        //  3654: bipush          127
        //  3656: iload           c
        //  3658: if_icmpgt       3677
        //  3661: iload           c
        //  3663: sipush          160
        //  3666: if_icmpge       3673
        //  3669: iconst_1       
        //  3670: goto            3678
        //  3673: iconst_0       
        //  3674: goto            3678
        //  3677: iconst_0       
        //  3678: ifeq            3685
        //  3681: iconst_1       
        //  3682: goto            3686
        //  3685: iconst_0       
        //  3686: ifne            3697
        //  3689: iload           c
        //  3691: ldc_w           65533
        //  3694: if_icmpne       3699
        //  3697: iconst_m1      
        //  3698: ireturn        
        //  3699: iload_2         /* charCount */
        //  3700: iload           c
        //  3702: ldc_w           65536
        //  3705: if_icmpge       3712
        //  3708: iconst_1       
        //  3709: goto            3713
        //  3712: iconst_2       
        //  3713: iadd           
        //  3714: istore_2        /* charCount */
        //  3715: nop            
        //  3716: nop            
        //  3717: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  3720: astore          18
        //  3722: iload           16
        //  3724: nop            
        //  3725: iconst_4       
        //  3726: iadd           
        //  3727: istore          index$iv
        //  3729: goto            21
        //  3732: ldc_w           65533
        //  3735: istore          c
        //  3737: iconst_0       
        //  3738: istore          $i$a$-processUtf8CodePoints--ByteString$codePointIndexToCharIndex$1
        //  3740: iload_3         /* j */
        //  3741: istore          12
        //  3743: iload           12
        //  3745: iconst_1       
        //  3746: iadd           
        //  3747: istore_3        /* j */
        //  3748: iload           12
        //  3750: iload_1         /* codePointCount */
        //  3751: if_icmpne       3756
        //  3754: iload_2         /* charCount */
        //  3755: ireturn        
        //  3756: iload           c
        //  3758: bipush          10
        //  3760: if_icmpeq       3833
        //  3763: iload           c
        //  3765: bipush          13
        //  3767: if_icmpeq       3833
        //  3770: iconst_0       
        //  3771: istore          $i$f$isIsoControl
        //  3773: iconst_0       
        //  3774: iload           c
        //  3776: if_icmpgt       3794
        //  3779: iload           c
        //  3781: bipush          32
        //  3783: if_icmpge       3790
        //  3786: iconst_1       
        //  3787: goto            3795
        //  3790: iconst_0       
        //  3791: goto            3795
        //  3794: iconst_0       
        //  3795: ifne            3825
        //  3798: bipush          127
        //  3800: iload           c
        //  3802: if_icmpgt       3821
        //  3805: iload           c
        //  3807: sipush          160
        //  3810: if_icmpge       3817
        //  3813: iconst_1       
        //  3814: goto            3822
        //  3817: iconst_0       
        //  3818: goto            3822
        //  3821: iconst_0       
        //  3822: ifeq            3829
        //  3825: iconst_1       
        //  3826: goto            3830
        //  3829: iconst_0       
        //  3830: ifne            3841
        //  3833: iload           c
        //  3835: ldc_w           65533
        //  3838: if_icmpne       3843
        //  3841: iconst_m1      
        //  3842: ireturn        
        //  3843: iload_2         /* charCount */
        //  3844: iload           c
        //  3846: ldc_w           65536
        //  3849: if_icmpge       3856
        //  3852: iconst_1       
        //  3853: goto            3857
        //  3856: iconst_2       
        //  3857: iadd           
        //  3858: istore_2        /* charCount */
        //  3859: nop            
        //  3860: nop            
        //  3861: iload           index$iv
        //  3863: iinc            index$iv, 1
        //  3866: pop            
        //  3867: goto            21
        //  3870: nop            
        //  3871: iload_2         /* charCount */
        //  3872: ireturn        
        //    StackMapTable: 01 75 FF 00 15 00 09 07 00 92 01 01 01 07 00 92 01 01 01 01 00 00 FF 00 2A 00 0D 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 0D 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 00 02 01 01 09 2B 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 0D 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 00 02 01 01 F8 00 05 FF 00 46 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 02 01 01 FF 00 0F 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 01 01 FF 00 2D 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 37 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 1F 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 0B 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 01 00 01 01 FF 00 00 00 13 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 00 02 01 01 FF 00 05 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 01 01 01 00 00 FF 00 46 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 02 01 01 FF 00 3B 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 01 01 FF 00 00 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 02 01 01 FF 00 02 00 13 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 00 01 01 FF 00 03 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 01 01 FF 00 03 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 01 01 FF 00 2D 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 26 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 3D 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 53 01 43 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 1F 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 0B 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 13 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 00 02 01 01 FF 00 05 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 01 01 01 00 00 FF 00 46 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 12 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 02 01 01 FF 00 3B 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 01 01 FF 00 00 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 02 01 01 FF 00 02 00 13 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 00 01 01 FF 00 03 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 01 01 6F 01 FF 00 00 00 18 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 00 02 01 01 42 01 43 01 FF 00 03 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 01 01 FF 00 2D 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 19 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 26 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 1A 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 26 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0F 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 43 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 53 01 43 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 23 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 28 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0D 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 07 00 92 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 1F 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0B 00 1B 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 13 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 07 00 92 01 01 01 01 07 01 BB 00 02 01 01 FF 00 05 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 00 00 00 01 01 01 00 00 FF 00 17 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 01 01 01 00 00 21 03 40 01 15 03 40 01 02 03 40 01 02 07 01 4C 01 FF 00 00 00 10 07 00 92 01 01 01 07 00 92 01 01 01 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 0C 00 09 07 00 92 01 01 01 07 00 92 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        HEX_DIGIT_CHARS = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
    }
}
