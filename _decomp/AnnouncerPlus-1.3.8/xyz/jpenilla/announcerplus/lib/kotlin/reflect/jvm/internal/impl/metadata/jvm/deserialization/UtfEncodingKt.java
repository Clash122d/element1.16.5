// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nutfEncoding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utfEncoding.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/UtfEncodingKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n37#2,2:74\n1#3:76\n*S KotlinDebug\n*F\n+ 1 utfEncoding.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/UtfEncodingKt\n*L\n55#1:74,2\n*E\n" })
public final class UtfEncodingKt
{
    @NotNull
    public static final byte[] stringsToBytes(@NotNull final String[] strings) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "strings"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* strings */
        //     7: astore_2       
        //     8: iconst_0       
        //     9: istore_3       
        //    10: iconst_0       
        //    11: istore          4
        //    13: aload_2        
        //    14: arraylength    
        //    15: istore          5
        //    17: iload           4
        //    19: iload           5
        //    21: if_icmpge       59
        //    24: aload_2        
        //    25: iload           4
        //    27: aaload         
        //    28: astore          6
        //    30: iload_3        
        //    31: aload           6
        //    33: astore          7
        //    35: istore          9
        //    37: iconst_0       
        //    38: istore          $i$a$-sumOfInt-UtfEncodingKt$stringsToBytes$resultLength$1
        //    40: aload           it
        //    42: invokevirtual   java/lang/String.length:()I
        //    45: istore          10
        //    47: iload           9
        //    49: iload           10
        //    51: iadd           
        //    52: istore_3       
        //    53: iinc            4, 1
        //    56: goto            17
        //    59: iload_3        
        //    60: istore_1        /* resultLength */
        //    61: iload_1         /* resultLength */
        //    62: newarray        B
        //    64: astore_2        /* result */
        //    65: iconst_0       
        //    66: istore_3        /* i */
        //    67: iconst_0       
        //    68: istore          4
        //    70: aload_0         /* strings */
        //    71: arraylength    
        //    72: istore          5
        //    74: iload           4
        //    76: iload           5
        //    78: if_icmpge       130
        //    81: aload_0         /* strings */
        //    82: iload           4
        //    84: aaload         
        //    85: astore          s
        //    87: iconst_0       
        //    88: istore          si
        //    90: aload           s
        //    92: invokevirtual   java/lang/String.length:()I
        //    95: istore          8
        //    97: iload           si
        //    99: iload           8
        //   101: if_icmpge       124
        //   104: aload_2         /* result */
        //   105: iload_3         /* i */
        //   106: iinc            i, 1
        //   109: aload           s
        //   111: iload           si
        //   113: invokevirtual   java/lang/String.charAt:(I)C
        //   116: i2b            
        //   117: bastore        
        //   118: iinc            si, 1
        //   121: goto            97
        //   124: iinc            4, 1
        //   127: goto            74
        //   130: iload_3         /* i */
        //   131: aload_2         /* result */
        //   132: arraylength    
        //   133: if_icmpne       140
        //   136: iconst_1       
        //   137: goto            141
        //   140: iconst_0       
        //   141: istore          4
        //   143: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   146: ifeq            171
        //   149: iload           4
        //   151: ifne            171
        //   154: iconst_0       
        //   155: istore          $i$a$-assert-UtfEncodingKt$stringsToBytes$1
        //   157: ldc             "Should have reached the end"
        //   159: astore          null
        //   161: new             Ljava/lang/AssertionError;
        //   164: dup            
        //   165: aload           5
        //   167: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   170: athrow         
        //   171: aload_2         /* result */
        //   172: areturn        
        //    StackMapTable: 00 09 FF 00 11 00 06 07 00 15 00 07 00 15 01 01 01 00 00 FF 00 29 00 04 07 00 15 00 00 01 00 00 FF 00 0E 00 06 07 00 15 00 07 00 1D 01 01 01 00 00 FE 00 16 07 00 17 01 01 F8 00 1A FF 00 05 00 04 00 00 07 00 1D 01 00 00 FA 00 09 40 01 1D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
