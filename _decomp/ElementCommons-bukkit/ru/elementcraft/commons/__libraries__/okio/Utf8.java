// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\b\u00f8\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 " }, d2 = { "HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", "size", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "Utf8")
@SourceDebugExtension({ "SMAP\nUtf8.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utf8.kt\nokio/Utf8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,559:1\n397#1,9:563\n127#1:572\n406#1,20:574\n440#1,4:595\n127#1:599\n446#1,10:601\n127#1:611\n456#1,5:612\n127#1:617\n461#1,24:618\n500#1,4:643\n127#1:647\n506#1,2:649\n127#1:651\n510#1,10:652\n127#1:662\n520#1,5:663\n127#1:668\n525#1,5:669\n127#1:674\n530#1,28:675\n397#1,9:704\n127#1:713\n406#1,20:715\n440#1,4:736\n127#1:740\n446#1,10:742\n127#1:752\n456#1,5:753\n127#1:758\n461#1,24:759\n500#1,4:784\n127#1:788\n506#1,2:790\n127#1:792\n510#1,10:793\n127#1:803\n520#1,5:804\n127#1:809\n525#1,5:810\n127#1:815\n530#1,28:816\n127#1:844\n127#1:846\n127#1:848\n127#1:850\n127#1:852\n127#1:854\n127#1:856\n127#1:858\n127#1:860\n1#2:560\n74#3:561\n68#3:562\n74#3:573\n68#3:594\n74#3:600\n68#3:642\n74#3:648\n68#3:703\n74#3:714\n68#3:735\n74#3:741\n68#3:783\n74#3:789\n74#3:845\n74#3:847\n74#3:849\n74#3:851\n74#3:853\n74#3:855\n74#3:857\n74#3:859\n74#3:861\n*S KotlinDebug\n*F\n+ 1 Utf8.kt\nokio/Utf8\n*L\n228#1:563,9\n228#1:572\n228#1:574,20\n232#1:595,4\n232#1:599\n232#1:601,10\n232#1:611\n232#1:612,5\n232#1:617\n232#1:618,24\n236#1:643,4\n236#1:647\n236#1:649,2\n236#1:651\n236#1:652,10\n236#1:662\n236#1:663,5\n236#1:668\n236#1:669,5\n236#1:674\n236#1:675,28\n277#1:704,9\n277#1:713\n277#1:715,20\n281#1:736,4\n281#1:740\n281#1:742,10\n281#1:752\n281#1:753,5\n281#1:758\n281#1:759,24\n285#1:784,4\n285#1:788\n285#1:790,2\n285#1:792\n285#1:793,10\n285#1:803\n285#1:804,5\n285#1:809\n285#1:810,5\n285#1:815\n285#1:816,28\n405#1:844\n443#1:846\n455#1:848\n460#1:850\n503#1:852\n507#1:854\n519#1:856\n524#1:858\n529#1:860\n127#1:561\n226#1:562\n228#1:573\n230#1:594\n232#1:600\n234#1:642\n236#1:648\n275#1:703\n277#1:714\n279#1:735\n281#1:741\n283#1:783\n285#1:789\n405#1:845\n443#1:847\n455#1:849\n460#1:851\n503#1:853\n507#1:855\n519#1:857\n524#1:859\n529#1:861\n*E\n" })
public final class Utf8
{
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = '\ufffd';
    public static final int REPLACEMENT_CODE_POINT = 65533;
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    
    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull final String $this$utf8Size, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$utf8Size, "<this>");
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > $this$utf8Size.length()) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + $this$utf8Size.length()).toString());
        }
        long result = 0L;
        int i = beginIndex;
        while (i < endIndex) {
            final int c = $this$utf8Size.charAt(i);
            if (c < 128) {
                ++result;
                ++i;
            }
            else if (c < 2048) {
                result += 2;
                ++i;
            }
            else if (c < 55296 || c > 57343) {
                result += 3;
                ++i;
            }
            else {
                final int low = (i + 1 < endIndex) ? $this$utf8Size.charAt(i + 1) : '\0';
                if (c > 56319 || low < 56320 || low > 57343) {
                    ++result;
                    ++i;
                }
                else {
                    result += 4;
                    i += 2;
                }
            }
        }
        return result;
    }
    
    public static /* synthetic */ long size$default(final String $this$utf8Size, int beginIndex, int length, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            beginIndex = 0;
        }
        if ((n & 0x2) != 0x0) {
            length = $this$utf8Size.length();
        }
        return size($this$utf8Size, beginIndex, length);
    }
    
    public static final boolean isIsoControl(final int codePoint) {
        final int $i$f$isIsoControl = 0;
        return (0 <= codePoint && codePoint < 32) || (127 <= codePoint && codePoint < 160);
    }
    
    public static final boolean isUtf8Continuation(final byte byte) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_1        /* $i$f$isUtf8Continuation */
        //     2: iload_0         /* byte */
        //     3: istore_2       
        //     4: sipush          192
        //     7: istore_3        /* other$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$and
        //    11: iload_2         /* $this$and$iv */
        //    12: iload_3         /* other$iv */
        //    13: iand           
        //    14: sipush          128
        //    17: if_icmpne       24
        //    20: iconst_1       
        //    21: goto            25
        //    24: iconst_0       
        //    25: ireturn        
        //    StackMapTable: 00 02 FF 00 18 00 05 01 01 01 01 01 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void processUtf8Bytes(@NotNull final String $this$processUtf8Bytes, final int beginIndex, final int endIndex, @NotNull final Function1<? super Byte, Unit> yield) {
        Intrinsics.checkNotNullParameter($this$processUtf8Bytes, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        final int $i$f$processUtf8Bytes = 0;
        int index = beginIndex;
        while (index < endIndex) {
            final char c = $this$processUtf8Bytes.charAt(index);
            if (Intrinsics.compare(c, 128) < 0) {
                yield.invoke((byte)c);
                ++index;
                while (index < endIndex && Intrinsics.compare($this$processUtf8Bytes.charAt(index), 128) < 0) {
                    yield.invoke((byte)$this$processUtf8Bytes.charAt(index++));
                }
            }
            else if (Intrinsics.compare(c, 2048) < 0) {
                yield.invoke((byte)(c >> 6 | 0xC0));
                yield.invoke((byte)((c & '?') | 0x80));
                ++index;
            }
            else if ('\ud800' > c || c >= '\ue000') {
                yield.invoke((byte)(c >> 12 | 0xE0));
                yield.invoke((byte)((c >> 6 & 0x3F) | 0x80));
                yield.invoke((byte)((c & '?') | 0x80));
                ++index;
            }
            else {
                if (Intrinsics.compare(c, 56319) <= 0 && endIndex > index + 1) {
                    final char char1 = $this$processUtf8Bytes.charAt(index + 1);
                    if ('\udc00' <= char1 && char1 < '\ue000') {
                        final int codePoint = (c << 10) + $this$processUtf8Bytes.charAt(index + 1) - 56613888;
                        yield.invoke((byte)(codePoint >> 18 | 0xF0));
                        yield.invoke((byte)((codePoint >> 12 & 0x3F) | 0x80));
                        yield.invoke((byte)((codePoint >> 6 & 0x3F) | 0x80));
                        yield.invoke((byte)((codePoint & 0x3F) | 0x80));
                        index += 2;
                        continue;
                    }
                }
                yield.invoke((Byte)63);
                ++index;
            }
        }
    }
    
    public static final void processUtf8CodePoints(@NotNull final byte[] $this$processUtf8CodePoints, final int beginIndex, final int endIndex, @NotNull final Function1<? super Integer, Unit> yield) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* yield */
        //     7: ldc             "yield"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$processUtf8CodePoints
        //    15: iload_1         /* beginIndex */
        //    16: istore          index
        //    18: iload           index
        //    20: iload_2         /* endIndex */
        //    21: if_icmpge       1388
        //    24: aload_0         /* $this$processUtf8CodePoints */
        //    25: iload           index
        //    27: baload         
        //    28: istore          b0
        //    30: nop            
        //    31: iload           b0
        //    33: iflt            84
        //    36: aload_3         /* yield */
        //    37: iload           b0
        //    39: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    42: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    47: pop            
        //    48: iinc            index, 1
        //    51: iload           index
        //    53: iload_2         /* endIndex */
        //    54: if_icmpge       18
        //    57: aload_0         /* $this$processUtf8CodePoints */
        //    58: iload           index
        //    60: baload         
        //    61: iflt            18
        //    64: aload_3         /* yield */
        //    65: aload_0         /* $this$processUtf8CodePoints */
        //    66: iload           index
        //    68: iinc            index, 1
        //    71: baload         
        //    72: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    75: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    80: pop            
        //    81: goto            51
        //    84: iload           b0
        //    86: istore          7
        //    88: iconst_5       
        //    89: istore          other$iv
        //    91: iconst_0       
        //    92: istore          $i$f$shr
        //    94: iload           $this$shr$iv
        //    96: iload           other$iv
        //    98: ishr           
        //    99: bipush          -2
        //   101: if_icmpne       326
        //   104: iload           index
        //   106: aload_0         /* $this$processUtf8CodePoints */
        //   107: astore          $this$process2Utf8Bytes$iv
        //   109: iconst_0       
        //   110: istore          $i$f$process2Utf8Bytes
        //   112: iload_2         /* endIndex */
        //   113: iload           index
        //   115: iconst_1       
        //   116: iadd           
        //   117: if_icmpgt       153
        //   120: ldc             65533
        //   122: istore          9
        //   124: istore          19
        //   126: iconst_0       
        //   127: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1
        //   129: aload_3         /* yield */
        //   130: iload           it
        //   132: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   135: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   140: pop            
        //   141: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   144: astore          20
        //   146: iload           19
        //   148: nop            
        //   149: iconst_1       
        //   150: goto            320
        //   153: aload           $this$process2Utf8Bytes$iv
        //   155: iload           index
        //   157: baload         
        //   158: istore          b0$iv
        //   160: aload           $this$process2Utf8Bytes$iv
        //   162: iload           index
        //   164: iconst_1       
        //   165: iadd           
        //   166: baload         
        //   167: istore          b1$iv
        //   169: iconst_0       
        //   170: istore          $i$f$isUtf8Continuation
        //   172: iload           b1$iv
        //   174: istore          14
        //   176: sipush          192
        //   179: istore          other$iv$iv$iv
        //   181: iconst_0       
        //   182: istore          $i$f$and
        //   184: iload           $this$and$iv$iv$iv
        //   186: iload           other$iv$iv$iv
        //   188: iand           
        //   189: sipush          128
        //   192: if_icmpne       199
        //   195: iconst_1       
        //   196: goto            200
        //   199: iconst_0       
        //   200: ifne            236
        //   203: ldc             65533
        //   205: istore          9
        //   207: istore          19
        //   209: iconst_0       
        //   210: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1
        //   212: aload_3         /* yield */
        //   213: iload           it
        //   215: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   218: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   223: pop            
        //   224: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   227: astore          20
        //   229: iload           19
        //   231: nop            
        //   232: iconst_1       
        //   233: goto            320
        //   236: sipush          3968
        //   239: iload           b1$iv
        //   241: ixor           
        //   242: iload           b0$iv
        //   244: bipush          6
        //   246: ishl           
        //   247: ixor           
        //   248: istore          codePoint$iv
        //   250: nop            
        //   251: iload           codePoint$iv
        //   253: sipush          128
        //   256: if_icmpge       290
        //   259: ldc             65533
        //   261: istore          9
        //   263: istore          19
        //   265: iconst_0       
        //   266: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1
        //   268: aload_3         /* yield */
        //   269: iload           it
        //   271: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   274: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   279: pop            
        //   280: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   283: astore          20
        //   285: iload           19
        //   287: goto            319
        //   290: iload           codePoint$iv
        //   292: istore          9
        //   294: istore          19
        //   296: iconst_0       
        //   297: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf8CodePoints$1
        //   299: aload_3         /* yield */
        //   300: iload           it
        //   302: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   305: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   310: pop            
        //   311: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   314: astore          20
        //   316: iload           19
        //   318: nop            
        //   319: iconst_2       
        //   320: iadd           
        //   321: istore          index
        //   323: goto            18
        //   326: iload           b0
        //   328: istore          7
        //   330: iconst_4       
        //   331: istore          other$iv
        //   333: iconst_0       
        //   334: istore          $i$f$shr
        //   336: iload           $this$shr$iv
        //   338: iload           other$iv
        //   340: ishr           
        //   341: bipush          -2
        //   343: if_icmpne       761
        //   346: iload           index
        //   348: aload_0         /* $this$processUtf8CodePoints */
        //   349: astore          $this$process3Utf8Bytes$iv
        //   351: iconst_0       
        //   352: istore          $i$f$process3Utf8Bytes
        //   354: iload_2         /* endIndex */
        //   355: iload           index
        //   357: iconst_2       
        //   358: iadd           
        //   359: if_icmpgt       450
        //   362: ldc             65533
        //   364: istore          9
        //   366: istore          19
        //   368: iconst_0       
        //   369: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   371: aload_3         /* yield */
        //   372: iload           it
        //   374: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   377: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   382: pop            
        //   383: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   386: astore          20
        //   388: iload           19
        //   390: nop            
        //   391: iload_2         /* endIndex */
        //   392: iload           index
        //   394: iconst_1       
        //   395: iadd           
        //   396: if_icmple       442
        //   399: aload           $this$process3Utf8Bytes$iv
        //   401: iload           index
        //   403: iconst_1       
        //   404: iadd           
        //   405: baload         
        //   406: istore          byte$iv$iv
        //   408: iconst_0       
        //   409: istore          $i$f$isUtf8Continuation
        //   411: iload           byte$iv$iv
        //   413: istore          13
        //   415: sipush          192
        //   418: istore          other$iv$iv$iv
        //   420: iconst_0       
        //   421: istore          $i$f$and
        //   423: iload           $this$and$iv$iv$iv
        //   425: iload           other$iv$iv$iv
        //   427: iand           
        //   428: sipush          128
        //   431: if_icmpne       438
        //   434: iconst_1       
        //   435: goto            439
        //   438: iconst_0       
        //   439: ifne            446
        //   442: iconst_1       
        //   443: goto            755
        //   446: iconst_2       
        //   447: goto            755
        //   450: aload           $this$process3Utf8Bytes$iv
        //   452: iload           index
        //   454: baload         
        //   455: istore          b0$iv
        //   457: aload           $this$process3Utf8Bytes$iv
        //   459: iload           index
        //   461: iconst_1       
        //   462: iadd           
        //   463: baload         
        //   464: istore          b1$iv
        //   466: iconst_0       
        //   467: istore          $i$f$isUtf8Continuation
        //   469: iload           b1$iv
        //   471: istore          14
        //   473: sipush          192
        //   476: istore          other$iv$iv$iv
        //   478: iconst_0       
        //   479: istore          $i$f$and
        //   481: iload           $this$and$iv$iv$iv
        //   483: iload           other$iv$iv$iv
        //   485: iand           
        //   486: sipush          128
        //   489: if_icmpne       496
        //   492: iconst_1       
        //   493: goto            497
        //   496: iconst_0       
        //   497: ifne            533
        //   500: ldc             65533
        //   502: istore          9
        //   504: istore          19
        //   506: iconst_0       
        //   507: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   509: aload_3         /* yield */
        //   510: iload           it
        //   512: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   515: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   520: pop            
        //   521: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   524: astore          20
        //   526: iload           19
        //   528: nop            
        //   529: iconst_1       
        //   530: goto            755
        //   533: aload           $this$process3Utf8Bytes$iv
        //   535: iload           index
        //   537: iconst_2       
        //   538: iadd           
        //   539: baload         
        //   540: istore          b2$iv
        //   542: iconst_0       
        //   543: istore          $i$f$isUtf8Continuation
        //   545: iload           b2$iv
        //   547: istore          15
        //   549: sipush          192
        //   552: istore          other$iv$iv$iv
        //   554: iconst_0       
        //   555: istore          $i$f$and
        //   557: iload           $this$and$iv$iv$iv
        //   559: iload           other$iv$iv$iv
        //   561: iand           
        //   562: sipush          128
        //   565: if_icmpne       572
        //   568: iconst_1       
        //   569: goto            573
        //   572: iconst_0       
        //   573: ifne            609
        //   576: ldc             65533
        //   578: istore          9
        //   580: istore          19
        //   582: iconst_0       
        //   583: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   585: aload_3         /* yield */
        //   586: iload           it
        //   588: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   591: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   596: pop            
        //   597: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   600: astore          20
        //   602: iload           19
        //   604: nop            
        //   605: iconst_2       
        //   606: goto            755
        //   609: ldc             -123008
        //   611: iload           b2$iv
        //   613: ixor           
        //   614: iload           b1$iv
        //   616: bipush          6
        //   618: ishl           
        //   619: ixor           
        //   620: iload           b0$iv
        //   622: bipush          12
        //   624: ishl           
        //   625: ixor           
        //   626: istore          codePoint$iv
        //   628: nop            
        //   629: iload           codePoint$iv
        //   631: sipush          2048
        //   634: if_icmpge       668
        //   637: ldc             65533
        //   639: istore          9
        //   641: istore          19
        //   643: iconst_0       
        //   644: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   646: aload_3         /* yield */
        //   647: iload           it
        //   649: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   652: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   657: pop            
        //   658: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   661: astore          20
        //   663: iload           19
        //   665: goto            754
        //   668: ldc             55296
        //   670: iload           codePoint$iv
        //   672: if_icmpgt       690
        //   675: iload           codePoint$iv
        //   677: ldc             57344
        //   679: if_icmpge       686
        //   682: iconst_1       
        //   683: goto            691
        //   686: iconst_0       
        //   687: goto            691
        //   690: iconst_0       
        //   691: ifeq            725
        //   694: ldc             65533
        //   696: istore          9
        //   698: istore          19
        //   700: iconst_0       
        //   701: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   703: aload_3         /* yield */
        //   704: iload           it
        //   706: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   709: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   714: pop            
        //   715: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   718: astore          20
        //   720: iload           19
        //   722: goto            754
        //   725: iload           codePoint$iv
        //   727: istore          9
        //   729: istore          19
        //   731: iconst_0       
        //   732: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf8CodePoints$2
        //   734: aload_3         /* yield */
        //   735: iload           it
        //   737: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   740: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   745: pop            
        //   746: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   749: astore          20
        //   751: iload           19
        //   753: nop            
        //   754: iconst_3       
        //   755: iadd           
        //   756: istore          index
        //   758: goto            18
        //   761: iload           b0
        //   763: istore          7
        //   765: iconst_3       
        //   766: istore          other$iv
        //   768: iconst_0       
        //   769: istore          $i$f$shr
        //   771: iload           $this$shr$iv
        //   773: iload           other$iv
        //   775: ishr           
        //   776: bipush          -2
        //   778: if_icmpne       1370
        //   781: iload           index
        //   783: aload_0         /* $this$processUtf8CodePoints */
        //   784: astore          $this$process4Utf8Bytes$iv
        //   786: iconst_0       
        //   787: istore          $i$f$process4Utf8Bytes
        //   789: iload_2         /* endIndex */
        //   790: iload           index
        //   792: iconst_3       
        //   793: iadd           
        //   794: if_icmpgt       940
        //   797: ldc             65533
        //   799: istore          9
        //   801: istore          19
        //   803: iconst_0       
        //   804: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //   806: aload_3         /* yield */
        //   807: iload           it
        //   809: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   812: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   817: pop            
        //   818: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   821: astore          20
        //   823: iload           19
        //   825: nop            
        //   826: iload_2         /* endIndex */
        //   827: iload           index
        //   829: iconst_1       
        //   830: iadd           
        //   831: if_icmple       877
        //   834: aload           $this$process4Utf8Bytes$iv
        //   836: iload           index
        //   838: iconst_1       
        //   839: iadd           
        //   840: baload         
        //   841: istore          byte$iv$iv
        //   843: iconst_0       
        //   844: istore          $i$f$isUtf8Continuation
        //   846: iload           byte$iv$iv
        //   848: istore          13
        //   850: sipush          192
        //   853: istore          other$iv$iv$iv
        //   855: iconst_0       
        //   856: istore          $i$f$and
        //   858: iload           $this$and$iv$iv$iv
        //   860: iload           other$iv$iv$iv
        //   862: iand           
        //   863: sipush          128
        //   866: if_icmpne       873
        //   869: iconst_1       
        //   870: goto            874
        //   873: iconst_0       
        //   874: ifne            881
        //   877: iconst_1       
        //   878: goto            1364
        //   881: iload_2         /* endIndex */
        //   882: iload           index
        //   884: iconst_2       
        //   885: iadd           
        //   886: if_icmple       932
        //   889: aload           $this$process4Utf8Bytes$iv
        //   891: iload           index
        //   893: iconst_2       
        //   894: iadd           
        //   895: baload         
        //   896: istore          byte$iv$iv
        //   898: iconst_0       
        //   899: istore          $i$f$isUtf8Continuation
        //   901: iload           byte$iv$iv
        //   903: istore          13
        //   905: sipush          192
        //   908: istore          other$iv$iv$iv
        //   910: iconst_0       
        //   911: istore          $i$f$and
        //   913: iload           $this$and$iv$iv$iv
        //   915: iload           other$iv$iv$iv
        //   917: iand           
        //   918: sipush          128
        //   921: if_icmpne       928
        //   924: iconst_1       
        //   925: goto            929
        //   928: iconst_0       
        //   929: ifne            936
        //   932: iconst_2       
        //   933: goto            1364
        //   936: iconst_3       
        //   937: goto            1364
        //   940: aload           $this$process4Utf8Bytes$iv
        //   942: iload           index
        //   944: baload         
        //   945: istore          b0$iv
        //   947: aload           $this$process4Utf8Bytes$iv
        //   949: iload           index
        //   951: iconst_1       
        //   952: iadd           
        //   953: baload         
        //   954: istore          b1$iv
        //   956: iconst_0       
        //   957: istore          $i$f$isUtf8Continuation
        //   959: iload           b1$iv
        //   961: istore          14
        //   963: sipush          192
        //   966: istore          other$iv$iv$iv
        //   968: iconst_0       
        //   969: istore          $i$f$and
        //   971: iload           $this$and$iv$iv$iv
        //   973: iload           other$iv$iv$iv
        //   975: iand           
        //   976: sipush          128
        //   979: if_icmpne       986
        //   982: iconst_1       
        //   983: goto            987
        //   986: iconst_0       
        //   987: ifne            1023
        //   990: ldc             65533
        //   992: istore          9
        //   994: istore          19
        //   996: iconst_0       
        //   997: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //   999: aload_3         /* yield */
        //  1000: iload           it
        //  1002: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1005: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1010: pop            
        //  1011: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1014: astore          20
        //  1016: iload           19
        //  1018: nop            
        //  1019: iconst_1       
        //  1020: goto            1364
        //  1023: aload           $this$process4Utf8Bytes$iv
        //  1025: iload           index
        //  1027: iconst_2       
        //  1028: iadd           
        //  1029: baload         
        //  1030: istore          b2$iv
        //  1032: iconst_0       
        //  1033: istore          $i$f$isUtf8Continuation
        //  1035: iload           b2$iv
        //  1037: istore          15
        //  1039: sipush          192
        //  1042: istore          other$iv$iv$iv
        //  1044: iconst_0       
        //  1045: istore          $i$f$and
        //  1047: iload           $this$and$iv$iv$iv
        //  1049: iload           other$iv$iv$iv
        //  1051: iand           
        //  1052: sipush          128
        //  1055: if_icmpne       1062
        //  1058: iconst_1       
        //  1059: goto            1063
        //  1062: iconst_0       
        //  1063: ifne            1099
        //  1066: ldc             65533
        //  1068: istore          9
        //  1070: istore          19
        //  1072: iconst_0       
        //  1073: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1075: aload_3         /* yield */
        //  1076: iload           it
        //  1078: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1081: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1086: pop            
        //  1087: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1090: astore          20
        //  1092: iload           19
        //  1094: nop            
        //  1095: iconst_2       
        //  1096: goto            1364
        //  1099: aload           $this$process4Utf8Bytes$iv
        //  1101: iload           index
        //  1103: iconst_3       
        //  1104: iadd           
        //  1105: baload         
        //  1106: istore          b3$iv
        //  1108: iconst_0       
        //  1109: istore          $i$f$isUtf8Continuation
        //  1111: iload           b3$iv
        //  1113: istore          16
        //  1115: sipush          192
        //  1118: istore          other$iv$iv$iv
        //  1120: iconst_0       
        //  1121: istore          $i$f$and
        //  1123: iload           $this$and$iv$iv$iv
        //  1125: iload           other$iv$iv$iv
        //  1127: iand           
        //  1128: sipush          128
        //  1131: if_icmpne       1138
        //  1134: iconst_1       
        //  1135: goto            1139
        //  1138: iconst_0       
        //  1139: ifne            1175
        //  1142: ldc             65533
        //  1144: istore          9
        //  1146: istore          19
        //  1148: iconst_0       
        //  1149: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1151: aload_3         /* yield */
        //  1152: iload           it
        //  1154: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1157: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1162: pop            
        //  1163: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1166: astore          20
        //  1168: iload           19
        //  1170: nop            
        //  1171: iconst_3       
        //  1172: goto            1364
        //  1175: ldc             3678080
        //  1177: iload           b3$iv
        //  1179: ixor           
        //  1180: iload           b2$iv
        //  1182: bipush          6
        //  1184: ishl           
        //  1185: ixor           
        //  1186: iload           b1$iv
        //  1188: bipush          12
        //  1190: ishl           
        //  1191: ixor           
        //  1192: iload           b0$iv
        //  1194: bipush          18
        //  1196: ishl           
        //  1197: ixor           
        //  1198: istore          codePoint$iv
        //  1200: nop            
        //  1201: iload           codePoint$iv
        //  1203: ldc             1114111
        //  1205: if_icmple       1239
        //  1208: ldc             65533
        //  1210: istore          9
        //  1212: istore          19
        //  1214: iconst_0       
        //  1215: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1217: aload_3         /* yield */
        //  1218: iload           it
        //  1220: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1223: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1228: pop            
        //  1229: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1232: astore          20
        //  1234: iload           19
        //  1236: goto            1363
        //  1239: ldc             55296
        //  1241: iload           codePoint$iv
        //  1243: if_icmpgt       1261
        //  1246: iload           codePoint$iv
        //  1248: ldc             57344
        //  1250: if_icmpge       1257
        //  1253: iconst_1       
        //  1254: goto            1262
        //  1257: iconst_0       
        //  1258: goto            1262
        //  1261: iconst_0       
        //  1262: ifeq            1296
        //  1265: ldc             65533
        //  1267: istore          9
        //  1269: istore          19
        //  1271: iconst_0       
        //  1272: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1274: aload_3         /* yield */
        //  1275: iload           it
        //  1277: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1280: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1285: pop            
        //  1286: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1289: astore          20
        //  1291: iload           19
        //  1293: goto            1363
        //  1296: iload           codePoint$iv
        //  1298: ldc             65536
        //  1300: if_icmpge       1334
        //  1303: ldc             65533
        //  1305: istore          9
        //  1307: istore          19
        //  1309: iconst_0       
        //  1310: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1312: aload_3         /* yield */
        //  1313: iload           it
        //  1315: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1318: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1323: pop            
        //  1324: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1327: astore          20
        //  1329: iload           19
        //  1331: goto            1363
        //  1334: iload           codePoint$iv
        //  1336: istore          9
        //  1338: istore          19
        //  1340: iconst_0       
        //  1341: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf8CodePoints$3
        //  1343: aload_3         /* yield */
        //  1344: iload           it
        //  1346: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1349: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1354: pop            
        //  1355: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1358: astore          20
        //  1360: iload           19
        //  1362: nop            
        //  1363: iconst_4       
        //  1364: iadd           
        //  1365: istore          index
        //  1367: goto            18
        //  1370: aload_3         /* yield */
        //  1371: ldc             65533
        //  1373: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1376: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1381: pop            
        //  1382: iinc            index, 1
        //  1385: goto            18
        //  1388: return         
        //    Signature:
        //  ([BIILkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 3A FD 00 12 01 01 FC 00 20 01 20 FF 00 44 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 63 01 75 01 FF 00 1C 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 6F 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 FF 00 02 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 63 01 FF 00 26 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 63 01 7A 01 51 01 43 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 61 01 FF 00 1C 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 6F 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 FF 00 02 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 6E 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 42 01 43 01 FF 00 03 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 63 01 FF 00 26 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 63 01 FF 00 26 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 63 01 F7 00 3F 01 51 01 43 01 FF 00 00 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 61 01 65 01 FF 00 1C 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 11 00 06 07 00 B1 01 01 07 00 98 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void processUtf16Chars(@NotNull final byte[] $this$processUtf16Chars, final int beginIndex, final int endIndex, @NotNull final Function1<? super Character, Unit> yield) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* yield */
        //     7: ldc             "yield"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$processUtf16Chars
        //    15: iload_1         /* beginIndex */
        //    16: istore          index
        //    18: iload           index
        //    20: iload_2         /* endIndex */
        //    21: if_icmpge       1800
        //    24: aload_0         /* $this$processUtf16Chars */
        //    25: iload           index
        //    27: baload         
        //    28: istore          b0
        //    30: nop            
        //    31: iload           b0
        //    33: iflt            86
        //    36: aload_3         /* yield */
        //    37: iload           b0
        //    39: i2c            
        //    40: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    43: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    48: pop            
        //    49: iinc            index, 1
        //    52: iload           index
        //    54: iload_2         /* endIndex */
        //    55: if_icmpge       18
        //    58: aload_0         /* $this$processUtf16Chars */
        //    59: iload           index
        //    61: baload         
        //    62: iflt            18
        //    65: aload_3         /* yield */
        //    66: aload_0         /* $this$processUtf16Chars */
        //    67: iload           index
        //    69: iinc            index, 1
        //    72: baload         
        //    73: i2c            
        //    74: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    77: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    82: pop            
        //    83: goto            52
        //    86: iload           b0
        //    88: istore          7
        //    90: iconst_5       
        //    91: istore          other$iv
        //    93: iconst_0       
        //    94: istore          $i$f$shr
        //    96: iload           $this$shr$iv
        //    98: iload           other$iv
        //   100: ishr           
        //   101: bipush          -2
        //   103: if_icmpne       332
        //   106: iload           index
        //   108: aload_0         /* $this$processUtf16Chars */
        //   109: astore          $this$process2Utf8Bytes$iv
        //   111: iconst_0       
        //   112: istore          $i$f$process2Utf8Bytes
        //   114: iload_2         /* endIndex */
        //   115: iload           index
        //   117: iconst_1       
        //   118: iadd           
        //   119: if_icmpgt       156
        //   122: ldc             65533
        //   124: istore          9
        //   126: istore          19
        //   128: iconst_0       
        //   129: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1
        //   131: aload_3         /* yield */
        //   132: iload           it
        //   134: i2c            
        //   135: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   138: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   143: pop            
        //   144: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   147: astore          20
        //   149: iload           19
        //   151: nop            
        //   152: iconst_1       
        //   153: goto            326
        //   156: aload           $this$process2Utf8Bytes$iv
        //   158: iload           index
        //   160: baload         
        //   161: istore          b0$iv
        //   163: aload           $this$process2Utf8Bytes$iv
        //   165: iload           index
        //   167: iconst_1       
        //   168: iadd           
        //   169: baload         
        //   170: istore          b1$iv
        //   172: iconst_0       
        //   173: istore          $i$f$isUtf8Continuation
        //   175: iload           b1$iv
        //   177: istore          14
        //   179: sipush          192
        //   182: istore          other$iv$iv$iv
        //   184: iconst_0       
        //   185: istore          $i$f$and
        //   187: iload           $this$and$iv$iv$iv
        //   189: iload           other$iv$iv$iv
        //   191: iand           
        //   192: sipush          128
        //   195: if_icmpne       202
        //   198: iconst_1       
        //   199: goto            203
        //   202: iconst_0       
        //   203: ifne            240
        //   206: ldc             65533
        //   208: istore          9
        //   210: istore          19
        //   212: iconst_0       
        //   213: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1
        //   215: aload_3         /* yield */
        //   216: iload           it
        //   218: i2c            
        //   219: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   222: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   227: pop            
        //   228: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   231: astore          20
        //   233: iload           19
        //   235: nop            
        //   236: iconst_1       
        //   237: goto            326
        //   240: sipush          3968
        //   243: iload           b1$iv
        //   245: ixor           
        //   246: iload           b0$iv
        //   248: bipush          6
        //   250: ishl           
        //   251: ixor           
        //   252: istore          codePoint$iv
        //   254: nop            
        //   255: iload           codePoint$iv
        //   257: sipush          128
        //   260: if_icmpge       295
        //   263: ldc             65533
        //   265: istore          9
        //   267: istore          19
        //   269: iconst_0       
        //   270: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1
        //   272: aload_3         /* yield */
        //   273: iload           it
        //   275: i2c            
        //   276: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   279: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   284: pop            
        //   285: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   288: astore          20
        //   290: iload           19
        //   292: goto            325
        //   295: iload           codePoint$iv
        //   297: istore          9
        //   299: istore          19
        //   301: iconst_0       
        //   302: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1
        //   304: aload_3         /* yield */
        //   305: iload           it
        //   307: i2c            
        //   308: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   311: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   316: pop            
        //   317: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   320: astore          20
        //   322: iload           19
        //   324: nop            
        //   325: iconst_2       
        //   326: iadd           
        //   327: istore          index
        //   329: goto            18
        //   332: iload           b0
        //   334: istore          7
        //   336: iconst_4       
        //   337: istore          other$iv
        //   339: iconst_0       
        //   340: istore          $i$f$shr
        //   342: iload           $this$shr$iv
        //   344: iload           other$iv
        //   346: ishr           
        //   347: bipush          -2
        //   349: if_icmpne       773
        //   352: iload           index
        //   354: aload_0         /* $this$processUtf16Chars */
        //   355: astore          $this$process3Utf8Bytes$iv
        //   357: iconst_0       
        //   358: istore          $i$f$process3Utf8Bytes
        //   360: iload_2         /* endIndex */
        //   361: iload           index
        //   363: iconst_2       
        //   364: iadd           
        //   365: if_icmpgt       457
        //   368: ldc             65533
        //   370: istore          9
        //   372: istore          19
        //   374: iconst_0       
        //   375: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   377: aload_3         /* yield */
        //   378: iload           it
        //   380: i2c            
        //   381: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   384: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   389: pop            
        //   390: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   393: astore          20
        //   395: iload           19
        //   397: nop            
        //   398: iload_2         /* endIndex */
        //   399: iload           index
        //   401: iconst_1       
        //   402: iadd           
        //   403: if_icmple       449
        //   406: aload           $this$process3Utf8Bytes$iv
        //   408: iload           index
        //   410: iconst_1       
        //   411: iadd           
        //   412: baload         
        //   413: istore          byte$iv$iv
        //   415: iconst_0       
        //   416: istore          $i$f$isUtf8Continuation
        //   418: iload           byte$iv$iv
        //   420: istore          13
        //   422: sipush          192
        //   425: istore          other$iv$iv$iv
        //   427: iconst_0       
        //   428: istore          $i$f$and
        //   430: iload           $this$and$iv$iv$iv
        //   432: iload           other$iv$iv$iv
        //   434: iand           
        //   435: sipush          128
        //   438: if_icmpne       445
        //   441: iconst_1       
        //   442: goto            446
        //   445: iconst_0       
        //   446: ifne            453
        //   449: iconst_1       
        //   450: goto            767
        //   453: iconst_2       
        //   454: goto            767
        //   457: aload           $this$process3Utf8Bytes$iv
        //   459: iload           index
        //   461: baload         
        //   462: istore          b0$iv
        //   464: aload           $this$process3Utf8Bytes$iv
        //   466: iload           index
        //   468: iconst_1       
        //   469: iadd           
        //   470: baload         
        //   471: istore          b1$iv
        //   473: iconst_0       
        //   474: istore          $i$f$isUtf8Continuation
        //   476: iload           b1$iv
        //   478: istore          14
        //   480: sipush          192
        //   483: istore          other$iv$iv$iv
        //   485: iconst_0       
        //   486: istore          $i$f$and
        //   488: iload           $this$and$iv$iv$iv
        //   490: iload           other$iv$iv$iv
        //   492: iand           
        //   493: sipush          128
        //   496: if_icmpne       503
        //   499: iconst_1       
        //   500: goto            504
        //   503: iconst_0       
        //   504: ifne            541
        //   507: ldc             65533
        //   509: istore          9
        //   511: istore          19
        //   513: iconst_0       
        //   514: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   516: aload_3         /* yield */
        //   517: iload           it
        //   519: i2c            
        //   520: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   523: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   528: pop            
        //   529: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   532: astore          20
        //   534: iload           19
        //   536: nop            
        //   537: iconst_1       
        //   538: goto            767
        //   541: aload           $this$process3Utf8Bytes$iv
        //   543: iload           index
        //   545: iconst_2       
        //   546: iadd           
        //   547: baload         
        //   548: istore          b2$iv
        //   550: iconst_0       
        //   551: istore          $i$f$isUtf8Continuation
        //   553: iload           b2$iv
        //   555: istore          15
        //   557: sipush          192
        //   560: istore          other$iv$iv$iv
        //   562: iconst_0       
        //   563: istore          $i$f$and
        //   565: iload           $this$and$iv$iv$iv
        //   567: iload           other$iv$iv$iv
        //   569: iand           
        //   570: sipush          128
        //   573: if_icmpne       580
        //   576: iconst_1       
        //   577: goto            581
        //   580: iconst_0       
        //   581: ifne            618
        //   584: ldc             65533
        //   586: istore          9
        //   588: istore          19
        //   590: iconst_0       
        //   591: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   593: aload_3         /* yield */
        //   594: iload           it
        //   596: i2c            
        //   597: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   600: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   605: pop            
        //   606: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   609: astore          20
        //   611: iload           19
        //   613: nop            
        //   614: iconst_2       
        //   615: goto            767
        //   618: ldc             -123008
        //   620: iload           b2$iv
        //   622: ixor           
        //   623: iload           b1$iv
        //   625: bipush          6
        //   627: ishl           
        //   628: ixor           
        //   629: iload           b0$iv
        //   631: bipush          12
        //   633: ishl           
        //   634: ixor           
        //   635: istore          codePoint$iv
        //   637: nop            
        //   638: iload           codePoint$iv
        //   640: sipush          2048
        //   643: if_icmpge       678
        //   646: ldc             65533
        //   648: istore          9
        //   650: istore          19
        //   652: iconst_0       
        //   653: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   655: aload_3         /* yield */
        //   656: iload           it
        //   658: i2c            
        //   659: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   662: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   667: pop            
        //   668: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   671: astore          20
        //   673: iload           19
        //   675: goto            766
        //   678: ldc             55296
        //   680: iload           codePoint$iv
        //   682: if_icmpgt       700
        //   685: iload           codePoint$iv
        //   687: ldc             57344
        //   689: if_icmpge       696
        //   692: iconst_1       
        //   693: goto            701
        //   696: iconst_0       
        //   697: goto            701
        //   700: iconst_0       
        //   701: ifeq            736
        //   704: ldc             65533
        //   706: istore          9
        //   708: istore          19
        //   710: iconst_0       
        //   711: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   713: aload_3         /* yield */
        //   714: iload           it
        //   716: i2c            
        //   717: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   720: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   725: pop            
        //   726: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   729: astore          20
        //   731: iload           19
        //   733: goto            766
        //   736: iload           codePoint$iv
        //   738: istore          9
        //   740: istore          19
        //   742: iconst_0       
        //   743: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2
        //   745: aload_3         /* yield */
        //   746: iload           it
        //   748: i2c            
        //   749: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   752: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   757: pop            
        //   758: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   761: astore          20
        //   763: iload           19
        //   765: nop            
        //   766: iconst_3       
        //   767: iadd           
        //   768: istore          index
        //   770: goto            18
        //   773: iload           b0
        //   775: istore          7
        //   777: iconst_3       
        //   778: istore          other$iv
        //   780: iconst_0       
        //   781: istore          $i$f$shr
        //   783: iload           $this$shr$iv
        //   785: iload           other$iv
        //   787: ishr           
        //   788: bipush          -2
        //   790: if_icmpne       1782
        //   793: iload           index
        //   795: aload_0         /* $this$processUtf16Chars */
        //   796: astore          $this$process4Utf8Bytes$iv
        //   798: iconst_0       
        //   799: istore          $i$f$process4Utf8Bytes
        //   801: iload_2         /* endIndex */
        //   802: iload           index
        //   804: iconst_3       
        //   805: iadd           
        //   806: if_icmpgt       1002
        //   809: ldc             65533
        //   811: istore          9
        //   813: istore          19
        //   815: iconst_0       
        //   816: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //   818: iload           codePoint
        //   820: ldc             65533
        //   822: if_icmpeq       867
        //   825: aload_3         /* yield */
        //   826: iload           codePoint
        //   828: bipush          10
        //   830: iushr          
        //   831: ldc             55232
        //   833: iadd           
        //   834: i2c            
        //   835: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   838: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   843: pop            
        //   844: aload_3         /* yield */
        //   845: iload           codePoint
        //   847: sipush          1023
        //   850: iand           
        //   851: ldc             56320
        //   853: iadd           
        //   854: i2c            
        //   855: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   858: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   863: pop            
        //   864: goto            879
        //   867: aload_3         /* yield */
        //   868: ldc             65533
        //   870: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //   873: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   878: pop            
        //   879: nop            
        //   880: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   883: astore          20
        //   885: iload           19
        //   887: nop            
        //   888: iload_2         /* endIndex */
        //   889: iload           index
        //   891: iconst_1       
        //   892: iadd           
        //   893: if_icmple       939
        //   896: aload           $this$process4Utf8Bytes$iv
        //   898: iload           index
        //   900: iconst_1       
        //   901: iadd           
        //   902: baload         
        //   903: istore          byte$iv$iv
        //   905: iconst_0       
        //   906: istore          $i$f$isUtf8Continuation
        //   908: iload           byte$iv$iv
        //   910: istore          13
        //   912: sipush          192
        //   915: istore          other$iv$iv$iv
        //   917: iconst_0       
        //   918: istore          $i$f$and
        //   920: iload           $this$and$iv$iv$iv
        //   922: iload           other$iv$iv$iv
        //   924: iand           
        //   925: sipush          128
        //   928: if_icmpne       935
        //   931: iconst_1       
        //   932: goto            936
        //   935: iconst_0       
        //   936: ifne            943
        //   939: iconst_1       
        //   940: goto            1776
        //   943: iload_2         /* endIndex */
        //   944: iload           index
        //   946: iconst_2       
        //   947: iadd           
        //   948: if_icmple       994
        //   951: aload           $this$process4Utf8Bytes$iv
        //   953: iload           index
        //   955: iconst_2       
        //   956: iadd           
        //   957: baload         
        //   958: istore          byte$iv$iv
        //   960: iconst_0       
        //   961: istore          $i$f$isUtf8Continuation
        //   963: iload           byte$iv$iv
        //   965: istore          13
        //   967: sipush          192
        //   970: istore          other$iv$iv$iv
        //   972: iconst_0       
        //   973: istore          $i$f$and
        //   975: iload           $this$and$iv$iv$iv
        //   977: iload           other$iv$iv$iv
        //   979: iand           
        //   980: sipush          128
        //   983: if_icmpne       990
        //   986: iconst_1       
        //   987: goto            991
        //   990: iconst_0       
        //   991: ifne            998
        //   994: iconst_2       
        //   995: goto            1776
        //   998: iconst_3       
        //   999: goto            1776
        //  1002: aload           $this$process4Utf8Bytes$iv
        //  1004: iload           index
        //  1006: baload         
        //  1007: istore          b0$iv
        //  1009: aload           $this$process4Utf8Bytes$iv
        //  1011: iload           index
        //  1013: iconst_1       
        //  1014: iadd           
        //  1015: baload         
        //  1016: istore          b1$iv
        //  1018: iconst_0       
        //  1019: istore          $i$f$isUtf8Continuation
        //  1021: iload           b1$iv
        //  1023: istore          14
        //  1025: sipush          192
        //  1028: istore          other$iv$iv$iv
        //  1030: iconst_0       
        //  1031: istore          $i$f$and
        //  1033: iload           $this$and$iv$iv$iv
        //  1035: iload           other$iv$iv$iv
        //  1037: iand           
        //  1038: sipush          128
        //  1041: if_icmpne       1048
        //  1044: iconst_1       
        //  1045: goto            1049
        //  1048: iconst_0       
        //  1049: ifne            1135
        //  1052: ldc             65533
        //  1054: istore          9
        //  1056: istore          19
        //  1058: iconst_0       
        //  1059: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1061: iload           codePoint
        //  1063: ldc             65533
        //  1065: if_icmpeq       1110
        //  1068: aload_3         /* yield */
        //  1069: iload           codePoint
        //  1071: bipush          10
        //  1073: iushr          
        //  1074: ldc             55232
        //  1076: iadd           
        //  1077: i2c            
        //  1078: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1081: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1086: pop            
        //  1087: aload_3         /* yield */
        //  1088: iload           codePoint
        //  1090: sipush          1023
        //  1093: iand           
        //  1094: ldc             56320
        //  1096: iadd           
        //  1097: i2c            
        //  1098: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1101: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1106: pop            
        //  1107: goto            1122
        //  1110: aload_3         /* yield */
        //  1111: ldc             65533
        //  1113: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1116: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1121: pop            
        //  1122: nop            
        //  1123: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1126: astore          20
        //  1128: iload           19
        //  1130: nop            
        //  1131: iconst_1       
        //  1132: goto            1776
        //  1135: aload           $this$process4Utf8Bytes$iv
        //  1137: iload           index
        //  1139: iconst_2       
        //  1140: iadd           
        //  1141: baload         
        //  1142: istore          b2$iv
        //  1144: iconst_0       
        //  1145: istore          $i$f$isUtf8Continuation
        //  1147: iload           b2$iv
        //  1149: istore          15
        //  1151: sipush          192
        //  1154: istore          other$iv$iv$iv
        //  1156: iconst_0       
        //  1157: istore          $i$f$and
        //  1159: iload           $this$and$iv$iv$iv
        //  1161: iload           other$iv$iv$iv
        //  1163: iand           
        //  1164: sipush          128
        //  1167: if_icmpne       1174
        //  1170: iconst_1       
        //  1171: goto            1175
        //  1174: iconst_0       
        //  1175: ifne            1261
        //  1178: ldc             65533
        //  1180: istore          9
        //  1182: istore          19
        //  1184: iconst_0       
        //  1185: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1187: iload           codePoint
        //  1189: ldc             65533
        //  1191: if_icmpeq       1236
        //  1194: aload_3         /* yield */
        //  1195: iload           codePoint
        //  1197: bipush          10
        //  1199: iushr          
        //  1200: ldc             55232
        //  1202: iadd           
        //  1203: i2c            
        //  1204: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1207: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1212: pop            
        //  1213: aload_3         /* yield */
        //  1214: iload           codePoint
        //  1216: sipush          1023
        //  1219: iand           
        //  1220: ldc             56320
        //  1222: iadd           
        //  1223: i2c            
        //  1224: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1227: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1232: pop            
        //  1233: goto            1248
        //  1236: aload_3         /* yield */
        //  1237: ldc             65533
        //  1239: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1242: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1247: pop            
        //  1248: nop            
        //  1249: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1252: astore          20
        //  1254: iload           19
        //  1256: nop            
        //  1257: iconst_2       
        //  1258: goto            1776
        //  1261: aload           $this$process4Utf8Bytes$iv
        //  1263: iload           index
        //  1265: iconst_3       
        //  1266: iadd           
        //  1267: baload         
        //  1268: istore          b3$iv
        //  1270: iconst_0       
        //  1271: istore          $i$f$isUtf8Continuation
        //  1273: iload           b3$iv
        //  1275: istore          16
        //  1277: sipush          192
        //  1280: istore          other$iv$iv$iv
        //  1282: iconst_0       
        //  1283: istore          $i$f$and
        //  1285: iload           $this$and$iv$iv$iv
        //  1287: iload           other$iv$iv$iv
        //  1289: iand           
        //  1290: sipush          128
        //  1293: if_icmpne       1300
        //  1296: iconst_1       
        //  1297: goto            1301
        //  1300: iconst_0       
        //  1301: ifne            1387
        //  1304: ldc             65533
        //  1306: istore          9
        //  1308: istore          19
        //  1310: iconst_0       
        //  1311: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1313: iload           codePoint
        //  1315: ldc             65533
        //  1317: if_icmpeq       1362
        //  1320: aload_3         /* yield */
        //  1321: iload           codePoint
        //  1323: bipush          10
        //  1325: iushr          
        //  1326: ldc             55232
        //  1328: iadd           
        //  1329: i2c            
        //  1330: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1333: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1338: pop            
        //  1339: aload_3         /* yield */
        //  1340: iload           codePoint
        //  1342: sipush          1023
        //  1345: iand           
        //  1346: ldc             56320
        //  1348: iadd           
        //  1349: i2c            
        //  1350: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1353: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1358: pop            
        //  1359: goto            1374
        //  1362: aload_3         /* yield */
        //  1363: ldc             65533
        //  1365: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1368: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1373: pop            
        //  1374: nop            
        //  1375: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1378: astore          20
        //  1380: iload           19
        //  1382: nop            
        //  1383: iconst_3       
        //  1384: goto            1776
        //  1387: ldc             3678080
        //  1389: iload           b3$iv
        //  1391: ixor           
        //  1392: iload           b2$iv
        //  1394: bipush          6
        //  1396: ishl           
        //  1397: ixor           
        //  1398: iload           b1$iv
        //  1400: bipush          12
        //  1402: ishl           
        //  1403: ixor           
        //  1404: iload           b0$iv
        //  1406: bipush          18
        //  1408: ishl           
        //  1409: ixor           
        //  1410: istore          codePoint$iv
        //  1412: nop            
        //  1413: iload           codePoint$iv
        //  1415: ldc             1114111
        //  1417: if_icmple       1501
        //  1420: ldc             65533
        //  1422: istore          9
        //  1424: istore          19
        //  1426: iconst_0       
        //  1427: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1429: iload           codePoint
        //  1431: ldc             65533
        //  1433: if_icmpeq       1478
        //  1436: aload_3         /* yield */
        //  1437: iload           codePoint
        //  1439: bipush          10
        //  1441: iushr          
        //  1442: ldc             55232
        //  1444: iadd           
        //  1445: i2c            
        //  1446: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1449: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1454: pop            
        //  1455: aload_3         /* yield */
        //  1456: iload           codePoint
        //  1458: sipush          1023
        //  1461: iand           
        //  1462: ldc             56320
        //  1464: iadd           
        //  1465: i2c            
        //  1466: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1469: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1474: pop            
        //  1475: goto            1490
        //  1478: aload_3         /* yield */
        //  1479: ldc             65533
        //  1481: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1484: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1489: pop            
        //  1490: nop            
        //  1491: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1494: astore          20
        //  1496: iload           19
        //  1498: goto            1775
        //  1501: ldc             55296
        //  1503: iload           codePoint$iv
        //  1505: if_icmpgt       1523
        //  1508: iload           codePoint$iv
        //  1510: ldc             57344
        //  1512: if_icmpge       1519
        //  1515: iconst_1       
        //  1516: goto            1524
        //  1519: iconst_0       
        //  1520: goto            1524
        //  1523: iconst_0       
        //  1524: ifeq            1608
        //  1527: ldc             65533
        //  1529: istore          9
        //  1531: istore          19
        //  1533: iconst_0       
        //  1534: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1536: iload           codePoint
        //  1538: ldc             65533
        //  1540: if_icmpeq       1585
        //  1543: aload_3         /* yield */
        //  1544: iload           codePoint
        //  1546: bipush          10
        //  1548: iushr          
        //  1549: ldc             55232
        //  1551: iadd           
        //  1552: i2c            
        //  1553: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1556: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1561: pop            
        //  1562: aload_3         /* yield */
        //  1563: iload           codePoint
        //  1565: sipush          1023
        //  1568: iand           
        //  1569: ldc             56320
        //  1571: iadd           
        //  1572: i2c            
        //  1573: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1576: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1581: pop            
        //  1582: goto            1597
        //  1585: aload_3         /* yield */
        //  1586: ldc             65533
        //  1588: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1591: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1596: pop            
        //  1597: nop            
        //  1598: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1601: astore          20
        //  1603: iload           19
        //  1605: goto            1775
        //  1608: iload           codePoint$iv
        //  1610: ldc             65536
        //  1612: if_icmpge       1696
        //  1615: ldc             65533
        //  1617: istore          9
        //  1619: istore          19
        //  1621: iconst_0       
        //  1622: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1624: iload           codePoint
        //  1626: ldc             65533
        //  1628: if_icmpeq       1673
        //  1631: aload_3         /* yield */
        //  1632: iload           codePoint
        //  1634: bipush          10
        //  1636: iushr          
        //  1637: ldc             55232
        //  1639: iadd           
        //  1640: i2c            
        //  1641: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1644: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1649: pop            
        //  1650: aload_3         /* yield */
        //  1651: iload           codePoint
        //  1653: sipush          1023
        //  1656: iand           
        //  1657: ldc             56320
        //  1659: iadd           
        //  1660: i2c            
        //  1661: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1664: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1669: pop            
        //  1670: goto            1685
        //  1673: aload_3         /* yield */
        //  1674: ldc             65533
        //  1676: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1679: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1684: pop            
        //  1685: nop            
        //  1686: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1689: astore          20
        //  1691: iload           19
        //  1693: goto            1775
        //  1696: iload           codePoint$iv
        //  1698: istore          9
        //  1700: istore          19
        //  1702: iconst_0       
        //  1703: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3
        //  1705: iload           codePoint
        //  1707: ldc             65533
        //  1709: if_icmpeq       1754
        //  1712: aload_3         /* yield */
        //  1713: iload           codePoint
        //  1715: bipush          10
        //  1717: iushr          
        //  1718: ldc             55232
        //  1720: iadd           
        //  1721: i2c            
        //  1722: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1725: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1730: pop            
        //  1731: aload_3         /* yield */
        //  1732: iload           codePoint
        //  1734: sipush          1023
        //  1737: iand           
        //  1738: ldc             56320
        //  1740: iadd           
        //  1741: i2c            
        //  1742: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1745: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1750: pop            
        //  1751: goto            1766
        //  1754: aload_3         /* yield */
        //  1755: ldc             65533
        //  1757: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1760: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1765: pop            
        //  1766: nop            
        //  1767: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1770: astore          20
        //  1772: iload           19
        //  1774: nop            
        //  1775: iconst_4       
        //  1776: iadd           
        //  1777: istore          index
        //  1779: goto            18
        //  1782: aload_3         /* yield */
        //  1783: ldc             65533
        //  1785: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //  1788: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1793: pop            
        //  1794: iinc            index, 1
        //  1797: goto            18
        //  1800: return         
        //    Signature:
        //  ([BIILkotlin/jvm/functions/Function1<-Ljava/lang/Character;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 4A FD 00 12 01 01 FC 00 21 01 21 FF 00 45 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 64 01 76 01 FF 00 1D 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 70 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 FF 00 02 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 64 01 FF 00 26 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 64 01 7B 01 51 01 43 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 62 01 FF 00 1D 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 5D 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 00 00 0B FF 00 37 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 FF 00 02 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 01 01 FF 00 03 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 01 01 6E 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 00 00 00 01 07 00 AB 00 02 01 01 42 01 43 01 FF 00 03 00 0A 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 FF 00 2D 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 02 01 01 FF 00 3C 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 00 00 01 00 00 0B FF 00 0C 00 11 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 00 01 01 FF 00 26 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 3C 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 00 01 00 00 0B FF 00 0C 00 12 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 00 01 01 FF 00 26 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 3C 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 00 00 0B FF 00 0C 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 5A 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 00 00 0B FF 00 0A 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 51 01 43 01 FF 00 00 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 3C 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 00 00 0B FF 00 0A 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 40 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 00 00 0B FF 00 0A 00 13 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 39 00 14 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 00 00 0B FF 00 08 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 01 01 01 01 01 01 01 01 01 07 00 AB 00 01 01 FF 00 00 00 15 07 00 B1 01 01 07 00 98 01 01 01 07 00 B1 01 01 01 00 00 00 00 00 00 00 00 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 11 00 06 07 00 B1 01 01 07 00 98 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int process2Utf8Bytes(@NotNull final byte[] $this$process2Utf8Bytes, final int beginIndex, final int endIndex, @NotNull final Function1<? super Integer, Unit> yield) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* yield */
        //     7: ldc             "yield"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$process2Utf8Bytes
        //    15: iload_2         /* endIndex */
        //    16: iload_1         /* beginIndex */
        //    17: iconst_1       
        //    18: iadd           
        //    19: if_icmpgt       36
        //    22: aload_3         /* yield */
        //    23: ldc             65533
        //    25: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    28: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: pop            
        //    34: iconst_1       
        //    35: ireturn        
        //    36: aload_0         /* $this$process2Utf8Bytes */
        //    37: iload_1         /* beginIndex */
        //    38: baload         
        //    39: istore          b0
        //    41: aload_0         /* $this$process2Utf8Bytes */
        //    42: iload_1         /* beginIndex */
        //    43: iconst_1       
        //    44: iadd           
        //    45: baload         
        //    46: istore          b1
        //    48: iconst_0       
        //    49: istore          $i$f$isUtf8Continuation
        //    51: iload           b1
        //    53: istore          8
        //    55: sipush          192
        //    58: istore          other$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$and
        //    63: iload           $this$and$iv$iv
        //    65: iload           other$iv$iv
        //    67: iand           
        //    68: sipush          128
        //    71: if_icmpne       78
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ifne            96
        //    82: aload_3         /* yield */
        //    83: ldc             65533
        //    85: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    88: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    93: pop            
        //    94: iconst_1       
        //    95: ireturn        
        //    96: sipush          3968
        //    99: iload           b1
        //   101: ixor           
        //   102: iload           b0
        //   104: bipush          6
        //   106: ishl           
        //   107: ixor           
        //   108: istore          codePoint
        //   110: nop            
        //   111: iload           codePoint
        //   113: sipush          128
        //   116: if_icmpge       134
        //   119: aload_3         /* yield */
        //   120: ldc             65533
        //   122: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   125: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   130: pop            
        //   131: goto            146
        //   134: aload_3         /* yield */
        //   135: iload           codePoint
        //   137: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   140: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   145: pop            
        //   146: iconst_2       
        //   147: ireturn        
        //    Signature:
        //  ([BIILkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lkotlin/Unit;>;)I
        //    StackMapTable: 00 06 FC 00 24 01 FF 00 29 00 0B 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 01 00 00 40 01 10 25 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int process3Utf8Bytes(@NotNull final byte[] $this$process3Utf8Bytes, final int beginIndex, final int endIndex, @NotNull final Function1<? super Integer, Unit> yield) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* yield */
        //     7: ldc             "yield"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$process3Utf8Bytes
        //    15: iload_2         /* endIndex */
        //    16: iload_1         /* beginIndex */
        //    17: iconst_2       
        //    18: iadd           
        //    19: if_icmpgt       86
        //    22: aload_3         /* yield */
        //    23: ldc             65533
        //    25: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    28: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: pop            
        //    34: iload_2         /* endIndex */
        //    35: iload_1         /* beginIndex */
        //    36: iconst_1       
        //    37: iadd           
        //    38: if_icmple       82
        //    41: aload_0         /* $this$process3Utf8Bytes */
        //    42: iload_1         /* beginIndex */
        //    43: iconst_1       
        //    44: iadd           
        //    45: baload         
        //    46: istore          byte$iv
        //    48: iconst_0       
        //    49: istore          $i$f$isUtf8Continuation
        //    51: iload           byte$iv
        //    53: istore          7
        //    55: sipush          192
        //    58: istore          other$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$and
        //    63: iload           $this$and$iv$iv
        //    65: iload           other$iv$iv
        //    67: iand           
        //    68: sipush          128
        //    71: if_icmpne       78
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ifne            84
        //    82: iconst_1       
        //    83: ireturn        
        //    84: iconst_2       
        //    85: ireturn        
        //    86: aload_0         /* $this$process3Utf8Bytes */
        //    87: iload_1         /* beginIndex */
        //    88: baload         
        //    89: istore          b0
        //    91: aload_0         /* $this$process3Utf8Bytes */
        //    92: iload_1         /* beginIndex */
        //    93: iconst_1       
        //    94: iadd           
        //    95: baload         
        //    96: istore          b1
        //    98: iconst_0       
        //    99: istore          $i$f$isUtf8Continuation
        //   101: iload           b1
        //   103: istore          8
        //   105: sipush          192
        //   108: istore          other$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$and
        //   113: iload           $this$and$iv$iv
        //   115: iload           other$iv$iv
        //   117: iand           
        //   118: sipush          128
        //   121: if_icmpne       128
        //   124: iconst_1       
        //   125: goto            129
        //   128: iconst_0       
        //   129: ifne            146
        //   132: aload_3         /* yield */
        //   133: ldc             65533
        //   135: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   138: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   143: pop            
        //   144: iconst_1       
        //   145: ireturn        
        //   146: aload_0         /* $this$process3Utf8Bytes */
        //   147: iload_1         /* beginIndex */
        //   148: iconst_2       
        //   149: iadd           
        //   150: baload         
        //   151: istore          b2
        //   153: iconst_0       
        //   154: istore          $i$f$isUtf8Continuation
        //   156: iload           b2
        //   158: istore          9
        //   160: sipush          192
        //   163: istore          other$iv$iv
        //   165: iconst_0       
        //   166: istore          $i$f$and
        //   168: iload           $this$and$iv$iv
        //   170: iload           other$iv$iv
        //   172: iand           
        //   173: sipush          128
        //   176: if_icmpne       183
        //   179: iconst_1       
        //   180: goto            184
        //   183: iconst_0       
        //   184: ifne            201
        //   187: aload_3         /* yield */
        //   188: ldc             65533
        //   190: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   193: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   198: pop            
        //   199: iconst_2       
        //   200: ireturn        
        //   201: ldc             -123008
        //   203: iload           b2
        //   205: ixor           
        //   206: iload           b1
        //   208: bipush          6
        //   210: ishl           
        //   211: ixor           
        //   212: iload           b0
        //   214: bipush          12
        //   216: ishl           
        //   217: ixor           
        //   218: istore          codePoint
        //   220: nop            
        //   221: iload           codePoint
        //   223: sipush          2048
        //   226: if_icmpge       244
        //   229: aload_3         /* yield */
        //   230: ldc             65533
        //   232: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   235: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   240: pop            
        //   241: goto            297
        //   244: ldc             55296
        //   246: iload           codePoint
        //   248: if_icmpgt       266
        //   251: iload           codePoint
        //   253: ldc             57344
        //   255: if_icmpge       262
        //   258: iconst_1       
        //   259: goto            267
        //   262: iconst_0       
        //   263: goto            267
        //   266: iconst_0       
        //   267: ifeq            285
        //   270: aload_3         /* yield */
        //   271: ldc             65533
        //   273: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   276: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   281: pop            
        //   282: goto            297
        //   285: aload_3         /* yield */
        //   286: iload           codePoint
        //   288: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   291: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   296: pop            
        //   297: iconst_3       
        //   298: ireturn        
        //    Signature:
        //  ([BIILkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lkotlin/Unit;>;)I
        //    StackMapTable: 00 11 FF 00 4E 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 40 01 FF 00 02 00 05 07 00 B1 01 01 07 00 98 01 00 00 FF 00 01 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 FF 00 01 00 05 07 00 B1 01 01 07 00 98 01 00 00 FF 00 29 00 0B 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 01 00 00 40 01 10 FC 00 24 01 40 01 10 2A 11 03 40 01 11 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int process4Utf8Bytes(@NotNull final byte[] $this$process4Utf8Bytes, final int beginIndex, final int endIndex, @NotNull final Function1<? super Integer, Unit> yield) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* yield */
        //     7: ldc             "yield"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore          $i$f$process4Utf8Bytes
        //    15: iload_2         /* endIndex */
        //    16: iload_1         /* beginIndex */
        //    17: iconst_3       
        //    18: iadd           
        //    19: if_icmpgt       136
        //    22: aload_3         /* yield */
        //    23: ldc             65533
        //    25: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    28: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: pop            
        //    34: iload_2         /* endIndex */
        //    35: iload_1         /* beginIndex */
        //    36: iconst_1       
        //    37: iadd           
        //    38: if_icmple       82
        //    41: aload_0         /* $this$process4Utf8Bytes */
        //    42: iload_1         /* beginIndex */
        //    43: iconst_1       
        //    44: iadd           
        //    45: baload         
        //    46: istore          byte$iv
        //    48: iconst_0       
        //    49: istore          $i$f$isUtf8Continuation
        //    51: iload           byte$iv
        //    53: istore          7
        //    55: sipush          192
        //    58: istore          other$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$and
        //    63: iload           $this$and$iv$iv
        //    65: iload           other$iv$iv
        //    67: iand           
        //    68: sipush          128
        //    71: if_icmpne       78
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ifne            84
        //    82: iconst_1       
        //    83: ireturn        
        //    84: iload_2         /* endIndex */
        //    85: iload_1         /* beginIndex */
        //    86: iconst_2       
        //    87: iadd           
        //    88: if_icmple       132
        //    91: aload_0         /* $this$process4Utf8Bytes */
        //    92: iload_1         /* beginIndex */
        //    93: iconst_2       
        //    94: iadd           
        //    95: baload         
        //    96: istore          byte$iv
        //    98: iconst_0       
        //    99: istore          $i$f$isUtf8Continuation
        //   101: iload           byte$iv
        //   103: istore          7
        //   105: sipush          192
        //   108: istore          other$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$and
        //   113: iload           $this$and$iv$iv
        //   115: iload           other$iv$iv
        //   117: iand           
        //   118: sipush          128
        //   121: if_icmpne       128
        //   124: iconst_1       
        //   125: goto            129
        //   128: iconst_0       
        //   129: ifne            134
        //   132: iconst_2       
        //   133: ireturn        
        //   134: iconst_3       
        //   135: ireturn        
        //   136: aload_0         /* $this$process4Utf8Bytes */
        //   137: iload_1         /* beginIndex */
        //   138: baload         
        //   139: istore          b0
        //   141: aload_0         /* $this$process4Utf8Bytes */
        //   142: iload_1         /* beginIndex */
        //   143: iconst_1       
        //   144: iadd           
        //   145: baload         
        //   146: istore          b1
        //   148: iconst_0       
        //   149: istore          $i$f$isUtf8Continuation
        //   151: iload           b1
        //   153: istore          8
        //   155: sipush          192
        //   158: istore          other$iv$iv
        //   160: iconst_0       
        //   161: istore          $i$f$and
        //   163: iload           $this$and$iv$iv
        //   165: iload           other$iv$iv
        //   167: iand           
        //   168: sipush          128
        //   171: if_icmpne       178
        //   174: iconst_1       
        //   175: goto            179
        //   178: iconst_0       
        //   179: ifne            196
        //   182: aload_3         /* yield */
        //   183: ldc             65533
        //   185: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   188: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   193: pop            
        //   194: iconst_1       
        //   195: ireturn        
        //   196: aload_0         /* $this$process4Utf8Bytes */
        //   197: iload_1         /* beginIndex */
        //   198: iconst_2       
        //   199: iadd           
        //   200: baload         
        //   201: istore          b2
        //   203: iconst_0       
        //   204: istore          $i$f$isUtf8Continuation
        //   206: iload           b2
        //   208: istore          9
        //   210: sipush          192
        //   213: istore          other$iv$iv
        //   215: iconst_0       
        //   216: istore          $i$f$and
        //   218: iload           $this$and$iv$iv
        //   220: iload           other$iv$iv
        //   222: iand           
        //   223: sipush          128
        //   226: if_icmpne       233
        //   229: iconst_1       
        //   230: goto            234
        //   233: iconst_0       
        //   234: ifne            251
        //   237: aload_3         /* yield */
        //   238: ldc             65533
        //   240: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   243: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   248: pop            
        //   249: iconst_2       
        //   250: ireturn        
        //   251: aload_0         /* $this$process4Utf8Bytes */
        //   252: iload_1         /* beginIndex */
        //   253: iconst_3       
        //   254: iadd           
        //   255: baload         
        //   256: istore          b3
        //   258: iconst_0       
        //   259: istore          $i$f$isUtf8Continuation
        //   261: iload           b3
        //   263: istore          10
        //   265: sipush          192
        //   268: istore          other$iv$iv
        //   270: iconst_0       
        //   271: istore          $i$f$and
        //   273: iload           $this$and$iv$iv
        //   275: iload           other$iv$iv
        //   277: iand           
        //   278: sipush          128
        //   281: if_icmpne       288
        //   284: iconst_1       
        //   285: goto            289
        //   288: iconst_0       
        //   289: ifne            306
        //   292: aload_3         /* yield */
        //   293: ldc             65533
        //   295: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   298: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   303: pop            
        //   304: iconst_3       
        //   305: ireturn        
        //   306: ldc             3678080
        //   308: iload           b3
        //   310: ixor           
        //   311: iload           b2
        //   313: bipush          6
        //   315: ishl           
        //   316: ixor           
        //   317: iload           b1
        //   319: bipush          12
        //   321: ishl           
        //   322: ixor           
        //   323: iload           b0
        //   325: bipush          18
        //   327: ishl           
        //   328: ixor           
        //   329: istore          codePoint
        //   331: nop            
        //   332: iload           codePoint
        //   334: ldc             1114111
        //   336: if_icmple       354
        //   339: aload_3         /* yield */
        //   340: ldc             65533
        //   342: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   345: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   350: pop            
        //   351: goto            429
        //   354: ldc             55296
        //   356: iload           codePoint
        //   358: if_icmpgt       376
        //   361: iload           codePoint
        //   363: ldc             57344
        //   365: if_icmpge       372
        //   368: iconst_1       
        //   369: goto            377
        //   372: iconst_0       
        //   373: goto            377
        //   376: iconst_0       
        //   377: ifeq            395
        //   380: aload_3         /* yield */
        //   381: ldc             65533
        //   383: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   386: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   391: pop            
        //   392: goto            429
        //   395: iload           codePoint
        //   397: ldc             65536
        //   399: if_icmpge       417
        //   402: aload_3         /* yield */
        //   403: ldc             65533
        //   405: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   408: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   413: pop            
        //   414: goto            429
        //   417: aload_3         /* yield */
        //   418: iload           codePoint
        //   420: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   423: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   428: pop            
        //   429: iconst_4       
        //   430: ireturn        
        //    Signature:
        //  ([BIILkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lkotlin/Unit;>;)I
        //    StackMapTable: 00 19 FF 00 4E 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 40 01 FF 00 02 00 05 07 00 B1 01 01 07 00 98 01 00 00 FF 00 01 00 0A 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 00 00 2B 40 01 02 01 FF 00 01 00 05 07 00 B1 01 01 07 00 98 01 00 00 FF 00 29 00 0B 07 00 B1 01 01 07 00 98 01 01 01 01 01 01 01 00 00 40 01 10 FC 00 24 01 40 01 10 FC 00 24 01 40 01 10 2F 11 03 40 01 11 15 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull final String $this$utf8Size, final int beginIndex) {
        Intrinsics.checkNotNullParameter($this$utf8Size, "<this>");
        return size$default($this$utf8Size, beginIndex, 0, 2, null);
    }
    
    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull final String $this$utf8Size) {
        Intrinsics.checkNotNullParameter($this$utf8Size, "<this>");
        return size$default($this$utf8Size, 0, 0, 3, null);
    }
}
