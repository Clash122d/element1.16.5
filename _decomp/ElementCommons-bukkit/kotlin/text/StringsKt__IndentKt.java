// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.text;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0001\u001a\u0011\u0010\t\u001a\u00020\n*\u00020\u0001H\u0002¢\u0006\u0002\b\u000b\u001a!\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0002\b\u000e\u001aJ\u0010\u000f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0082\b¢\u0006\u0002\b\u0014¨\u0006\u0015" }, d2 = { "trimMargin", "", "marginPrefix", "replaceIndentByMargin", "newIndent", "trimIndent", "replaceIndent", "prependIndent", "indent", "indentWidth", "", "indentWidth$StringsKt__IndentKt", "getIndentFunction", "Lkotlin/Function1;", "getIndentFunction$StringsKt__IndentKt", "reindent", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "kotlin-stdlib" }, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({ "SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,129:1\n119#1,2:131\n121#1,4:146\n126#1,2:159\n119#1,2:168\n121#1,4:183\n126#1,2:190\n1#2:130\n1#2:156\n1#2:187\n1#2:211\n1577#3,11:133\n1872#3,2:144\n1874#3:157\n1588#3:158\n774#3:161\n865#3,2:162\n1557#3:164\n1628#3,3:165\n1577#3,11:170\n1872#3,2:181\n1874#3:188\n1588#3:189\n1577#3,11:198\n1872#3,2:209\n1874#3:212\n1588#3:213\n158#4,6:150\n158#4,6:192\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n42#1:131,2\n42#1:146,4\n42#1:159,2\n83#1:168,2\n83#1:183,4\n83#1:190,2\n42#1:156\n83#1:187\n120#1:211\n42#1:133,11\n42#1:144,2\n42#1:157\n42#1:158\n79#1:161\n79#1:162,2\n80#1:164\n80#1:165,3\n83#1:170,11\n83#1:181,2\n83#1:188\n83#1:189\n120#1:198,11\n120#1:209,2\n120#1:212\n120#1:213\n43#1:150,6\n107#1:192,6\n*E\n" })
class StringsKt__IndentKt extends StringsKt__AppendableKt
{
    @IntrinsicConstEvaluation
    @NotNull
    public static final String trimMargin(@NotNull final String $this$trimMargin, @NotNull final String marginPrefix) {
        Intrinsics.checkNotNullParameter($this$trimMargin, "<this>");
        Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        return replaceIndentByMargin($this$trimMargin, "", marginPrefix);
    }
    
    @NotNull
    public static final String replaceIndentByMargin(@NotNull final String $this$replaceIndentByMargin, @NotNull final String newIndent, @NotNull final String marginPrefix) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* newIndent */
        //     7: ldc             "newIndent"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* marginPrefix */
        //    13: ldc             "marginPrefix"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* marginPrefix */
        //    19: checkcast       Ljava/lang/CharSequence;
        //    22: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    25: ifne            32
        //    28: iconst_1       
        //    29: goto            33
        //    32: iconst_0       
        //    33: ifne            56
        //    36: iconst_0       
        //    37: istore          $i$a$-require-StringsKt__IndentKt$replaceIndentByMargin$1
        //    39: ldc             "marginPrefix must be non-blank string."
        //    41: astore          null
        //    43: new             Ljava/lang/IllegalArgumentException;
        //    46: dup            
        //    47: aload           4
        //    49: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    52: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    55: athrow         
        //    56: aload_0         /* $this$replaceIndentByMargin */
        //    57: checkcast       Ljava/lang/CharSequence;
        //    60: invokestatic    kotlin/text/StringsKt.lines:(Ljava/lang/CharSequence;)Ljava/util/List;
        //    63: astore_3        /* lines */
        //    64: aload_3         /* lines */
        //    65: astore          4
        //    67: aload_0         /* $this$replaceIndentByMargin */
        //    68: invokevirtual   java/lang/String.length:()I
        //    71: aload_1         /* newIndent */
        //    72: invokevirtual   java/lang/String.length:()I
        //    75: aload_3         /* lines */
        //    76: invokeinterface java/util/List.size:()I
        //    81: imul           
        //    82: iadd           
        //    83: istore          5
        //    85: aload_1         /* newIndent */
        //    86: invokestatic    kotlin/text/StringsKt__IndentKt.getIndentFunction$StringsKt__IndentKt:(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
        //    89: astore          indentAddFunction$iv
        //    91: iconst_0       
        //    92: istore          $i$f$reindent
        //    94: aload           $this$reindent$iv
        //    96: invokestatic    kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //    99: istore          lastIndex$iv
        //   101: aload           $this$reindent$iv
        //   103: checkcast       Ljava/lang/Iterable;
        //   106: astore          $this$mapIndexedNotNull$iv$iv
        //   108: iconst_0       
        //   109: istore          $i$f$mapIndexedNotNull
        //   111: aload           $this$mapIndexedNotNull$iv$iv
        //   113: astore          11
        //   115: new             Ljava/util/ArrayList;
        //   118: dup            
        //   119: invokespecial   java/util/ArrayList.<init>:()V
        //   122: checkcast       Ljava/util/Collection;
        //   125: astore          destination$iv$iv$iv
        //   127: iconst_0       
        //   128: istore          $i$f$mapIndexedNotNullTo
        //   130: aload           $this$mapIndexedNotNullTo$iv$iv$iv
        //   132: astore          $this$forEachIndexed$iv$iv$iv$iv
        //   134: iconst_0       
        //   135: istore          $i$f$forEachIndexed
        //   137: iconst_0       
        //   138: istore          index$iv$iv$iv$iv
        //   140: aload           $this$forEachIndexed$iv$iv$iv$iv
        //   142: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   147: astore          17
        //   149: aload           17
        //   151: invokeinterface java/util/Iterator.hasNext:()Z
        //   156: ifeq            428
        //   159: aload           17
        //   161: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   166: astore          item$iv$iv$iv$iv
        //   168: iload           index$iv$iv$iv$iv
        //   170: iinc            index$iv$iv$iv$iv, 1
        //   173: istore          19
        //   175: iload           19
        //   177: ifge            183
        //   180: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   183: iload           19
        //   185: aload           item$iv$iv$iv$iv
        //   187: astore          20
        //   189: istore          index$iv$iv$iv
        //   191: iconst_0       
        //   192: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv$iv
        //   194: iload           index$iv$iv$iv
        //   196: aload           element$iv$iv$iv
        //   198: checkcast       Ljava/lang/String;
        //   201: astore          23
        //   203: istore          index$iv
        //   205: iconst_0       
        //   206: istore          $i$a$-mapIndexedNotNull-StringsKt__IndentKt$reindent$1$iv
        //   208: iload           index$iv
        //   210: ifeq            220
        //   213: iload           index$iv
        //   215: iload           lastIndex$iv
        //   217: if_icmpne       235
        //   220: aload           value$iv
        //   222: checkcast       Ljava/lang/CharSequence;
        //   225: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   228: ifeq            235
        //   231: aconst_null    
        //   232: goto            400
        //   235: aload           value$iv
        //   237: astore          line
        //   239: iconst_0       
        //   240: istore          $i$a$-reindent-StringsKt__IndentKt$replaceIndentByMargin$2
        //   242: aload           line
        //   244: checkcast       Ljava/lang/CharSequence;
        //   247: astore          $this$indexOfFirst$iv
        //   249: iconst_0       
        //   250: istore          $i$f$indexOfFirst
        //   252: iconst_0       
        //   253: istore          index$iv
        //   255: aload           $this$indexOfFirst$iv
        //   257: invokeinterface java/lang/CharSequence.length:()I
        //   262: istore          31
        //   264: iload           index$iv
        //   266: iload           31
        //   268: if_icmpge       312
        //   271: aload           $this$indexOfFirst$iv
        //   273: iload           index$iv
        //   275: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   280: istore          it
        //   282: iconst_0       
        //   283: istore          $i$a$-indexOfFirst-StringsKt__IndentKt$replaceIndentByMargin$2$firstNonWhitespaceIndex$1
        //   285: iload           it
        //   287: invokestatic    kotlin/text/CharsKt.isWhitespace:(C)Z
        //   290: ifne            297
        //   293: iconst_1       
        //   294: goto            298
        //   297: iconst_0       
        //   298: ifeq            306
        //   301: iload           index$iv
        //   303: goto            313
        //   306: iinc            index$iv, 1
        //   309: goto            264
        //   312: iconst_m1      
        //   313: istore          firstNonWhitespaceIndex
        //   315: nop            
        //   316: iload           firstNonWhitespaceIndex
        //   318: iconst_m1      
        //   319: if_icmpne       326
        //   322: aconst_null    
        //   323: goto            377
        //   326: aload           line
        //   328: aload_2         /* marginPrefix */
        //   329: iload           firstNonWhitespaceIndex
        //   331: iconst_0       
        //   332: iconst_4       
        //   333: aconst_null    
        //   334: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z
        //   337: ifeq            376
        //   340: aload           line
        //   342: astore          28
        //   344: iload           firstNonWhitespaceIndex
        //   346: aload_2         /* marginPrefix */
        //   347: invokevirtual   java/lang/String.length:()I
        //   350: iadd           
        //   351: istore          29
        //   353: aload           28
        //   355: ldc             "null cannot be cast to non-null type java.lang.String"
        //   357: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   360: aload           28
        //   362: iload           29
        //   364: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   367: dup            
        //   368: ldc             "substring(...)"
        //   370: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   373: goto            377
        //   376: aconst_null    
        //   377: nop            
        //   378: dup            
        //   379: ifnull          397
        //   382: aload           indentAddFunction$iv
        //   384: swap           
        //   385: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   390: checkcast       Ljava/lang/String;
        //   393: dup            
        //   394: ifnonnull       400
        //   397: pop            
        //   398: aload           value$iv
        //   400: dup            
        //   401: ifnull          422
        //   404: astore          it$iv$iv$iv
        //   406: iconst_0       
        //   407: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv$iv
        //   409: aload           destination$iv$iv$iv
        //   411: aload           it$iv$iv$iv
        //   413: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   418: pop            
        //   419: goto            424
        //   422: pop            
        //   423: nop            
        //   424: nop            
        //   425: goto            149
        //   428: nop            
        //   429: aload           destination$iv$iv$iv
        //   431: checkcast       Ljava/util/List;
        //   434: nop            
        //   435: checkcast       Ljava/lang/Iterable;
        //   438: new             Ljava/lang/StringBuilder;
        //   441: dup            
        //   442: iload           resultSizeEstimate$iv
        //   444: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   447: checkcast       Ljava/lang/Appendable;
        //   450: ldc             "\n"
        //   452: checkcast       Ljava/lang/CharSequence;
        //   455: aconst_null    
        //   456: aconst_null    
        //   457: iconst_0       
        //   458: aconst_null    
        //   459: aconst_null    
        //   460: bipush          124
        //   462: aconst_null    
        //   463: invokestatic    kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   466: checkcast       Ljava/lang/StringBuilder;
        //   469: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   472: nop            
        //   473: areturn        
        //    StackMapTable: 00 15 20 40 01 16 FF 00 5C 00 12 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00 FD 00 21 07 00 50 01 FF 00 24 00 1A 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 00 00 0E FF 00 1C 00 20 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 07 00 5E 01 07 00 46 01 01 01 00 00 FD 00 20 01 01 40 01 07 F9 00 05 40 01 FE 00 0C 00 00 01 31 FF 00 00 00 23 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 07 00 5E 01 07 00 50 01 01 01 00 00 01 00 01 07 00 5E 53 07 00 5E FF 00 02 00 1A 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 00 01 07 00 5E 55 07 00 5E 01 FF 00 03 00 12 07 00 5E 07 00 5E 07 00 5E 07 00 64 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @IntrinsicConstEvaluation
    @NotNull
    public static final String trimIndent(@NotNull final String $this$trimIndent) {
        Intrinsics.checkNotNullParameter($this$trimIndent, "<this>");
        return replaceIndent($this$trimIndent, "");
    }
    
    @NotNull
    public static final String replaceIndent(@NotNull final String $this$replaceIndent, @NotNull final String newIndent) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* newIndent */
        //     7: ldc             "newIndent"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$replaceIndent */
        //    13: checkcast       Ljava/lang/CharSequence;
        //    16: invokestatic    kotlin/text/StringsKt.lines:(Ljava/lang/CharSequence;)Ljava/util/List;
        //    19: astore_2        /* lines */
        //    20: aload_2         /* lines */
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: astore          5
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$f$filter
        //    30: aload           $this$filter$iv
        //    32: astore          7
        //    34: new             Ljava/util/ArrayList;
        //    37: dup            
        //    38: invokespecial   java/util/ArrayList.<init>:()V
        //    41: checkcast       Ljava/util/Collection;
        //    44: astore          destination$iv$iv
        //    46: iconst_0       
        //    47: istore          $i$f$filterTo
        //    49: aload           $this$filterTo$iv$iv
        //    51: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    56: astore          10
        //    58: aload           10
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            120
        //    68: aload           10
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: astore          element$iv$iv
        //    77: aload           element$iv$iv
        //    79: checkcast       Ljava/lang/String;
        //    82: astore          p0
        //    84: iconst_0       
        //    85: istore          $i$a$-filter-StringsKt__IndentKt$replaceIndent$minCommonIndent$1
        //    87: aload           p0
        //    89: checkcast       Ljava/lang/CharSequence;
        //    92: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    95: ifne            102
        //    98: iconst_1       
        //    99: goto            103
        //   102: iconst_0       
        //   103: nop            
        //   104: ifeq            58
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            58
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: nop            
        //   126: checkcast       Ljava/lang/Iterable;
        //   129: astore          5
        //   131: nop            
        //   132: iconst_0       
        //   133: istore          $i$f$map
        //   135: aload           $this$map$iv
        //   137: astore          7
        //   139: new             Ljava/util/ArrayList;
        //   142: dup            
        //   143: aload           $this$map$iv
        //   145: bipush          10
        //   147: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   150: invokespecial   java/util/ArrayList.<init>:(I)V
        //   153: checkcast       Ljava/util/Collection;
        //   156: astore          destination$iv$iv
        //   158: iconst_0       
        //   159: istore          $i$f$mapTo
        //   161: aload           $this$mapTo$iv$iv
        //   163: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   168: astore          10
        //   170: aload           10
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            223
        //   180: aload           10
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: astore          item$iv$iv
        //   189: aload           destination$iv$iv
        //   191: aload           item$iv$iv
        //   193: checkcast       Ljava/lang/String;
        //   196: astore          12
        //   198: astore          30
        //   200: iconst_0       
        //   201: istore          $i$a$-map-StringsKt__IndentKt$replaceIndent$minCommonIndent$2
        //   203: aload           p0
        //   205: invokestatic    kotlin/text/StringsKt__IndentKt.indentWidth$StringsKt__IndentKt:(Ljava/lang/String;)I
        //   208: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   211: aload           30
        //   213: swap           
        //   214: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   219: pop            
        //   220: goto            170
        //   223: aload           destination$iv$iv
        //   225: checkcast       Ljava/util/List;
        //   228: nop            
        //   229: checkcast       Ljava/lang/Iterable;
        //   232: invokestatic    kotlin/collections/CollectionsKt.minOrNull:(Ljava/lang/Iterable;)Ljava/lang/Comparable;
        //   235: checkcast       Ljava/lang/Integer;
        //   238: dup            
        //   239: ifnull          248
        //   242: invokevirtual   java/lang/Integer.intValue:()I
        //   245: goto            250
        //   248: pop            
        //   249: iconst_0       
        //   250: istore_3        /* minCommonIndent */
        //   251: aload_2         /* lines */
        //   252: astore          4
        //   254: aload_0         /* $this$replaceIndent */
        //   255: invokevirtual   java/lang/String.length:()I
        //   258: aload_1         /* newIndent */
        //   259: invokevirtual   java/lang/String.length:()I
        //   262: aload_2         /* lines */
        //   263: invokeinterface java/util/List.size:()I
        //   268: imul           
        //   269: iadd           
        //   270: istore          5
        //   272: aload_1         /* newIndent */
        //   273: invokestatic    kotlin/text/StringsKt__IndentKt.getIndentFunction$StringsKt__IndentKt:(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
        //   276: astore          indentAddFunction$iv
        //   278: iconst_0       
        //   279: istore          $i$f$reindent
        //   281: aload           $this$reindent$iv
        //   283: invokestatic    kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //   286: istore          lastIndex$iv
        //   288: aload           $this$reindent$iv
        //   290: checkcast       Ljava/lang/Iterable;
        //   293: astore          $this$mapIndexedNotNull$iv$iv
        //   295: iconst_0       
        //   296: istore          $i$f$mapIndexedNotNull
        //   298: aload           $this$mapIndexedNotNull$iv$iv
        //   300: astore          11
        //   302: new             Ljava/util/ArrayList;
        //   305: dup            
        //   306: invokespecial   java/util/ArrayList.<init>:()V
        //   309: checkcast       Ljava/util/Collection;
        //   312: astore          destination$iv$iv$iv
        //   314: iconst_0       
        //   315: istore          $i$f$mapIndexedNotNullTo
        //   317: aload           $this$mapIndexedNotNullTo$iv$iv$iv
        //   319: astore          $this$forEachIndexed$iv$iv$iv$iv
        //   321: iconst_0       
        //   322: istore          $i$f$forEachIndexed
        //   324: iconst_0       
        //   325: istore          index$iv$iv$iv$iv
        //   327: aload           $this$forEachIndexed$iv$iv$iv$iv
        //   329: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   334: astore          17
        //   336: aload           17
        //   338: invokeinterface java/util/Iterator.hasNext:()Z
        //   343: ifeq            485
        //   346: aload           17
        //   348: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   353: astore          item$iv$iv$iv$iv
        //   355: iload           index$iv$iv$iv$iv
        //   357: iinc            index$iv$iv$iv$iv, 1
        //   360: istore          19
        //   362: iload           19
        //   364: ifge            370
        //   367: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   370: iload           19
        //   372: aload           item$iv$iv$iv$iv
        //   374: astore          20
        //   376: istore          index$iv$iv$iv
        //   378: iconst_0       
        //   379: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv$iv
        //   381: iload           index$iv$iv$iv
        //   383: aload           element$iv$iv$iv
        //   385: checkcast       Ljava/lang/String;
        //   388: astore          23
        //   390: istore          index$iv
        //   392: iconst_0       
        //   393: istore          $i$a$-mapIndexedNotNull-StringsKt__IndentKt$reindent$1$iv
        //   395: iload           index$iv
        //   397: ifeq            407
        //   400: iload           index$iv
        //   402: iload           lastIndex$iv
        //   404: if_icmpne       422
        //   407: aload           value$iv
        //   409: checkcast       Ljava/lang/CharSequence;
        //   412: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   415: ifeq            422
        //   418: aconst_null    
        //   419: goto            457
        //   422: aload           value$iv
        //   424: astore          line
        //   426: iconst_0       
        //   427: istore          $i$a$-reindent-StringsKt__IndentKt$replaceIndent$1
        //   429: aload           line
        //   431: iload_3         /* minCommonIndent */
        //   432: invokestatic    kotlin/text/StringsKt.drop:(Ljava/lang/String;I)Ljava/lang/String;
        //   435: dup            
        //   436: ifnull          454
        //   439: aload           indentAddFunction$iv
        //   441: swap           
        //   442: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   447: checkcast       Ljava/lang/String;
        //   450: dup            
        //   451: ifnonnull       457
        //   454: pop            
        //   455: aload           value$iv
        //   457: dup            
        //   458: ifnull          479
        //   461: astore          it$iv$iv$iv
        //   463: iconst_0       
        //   464: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv$iv
        //   466: aload           destination$iv$iv$iv
        //   468: aload           it$iv$iv$iv
        //   470: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   475: pop            
        //   476: goto            481
        //   479: pop            
        //   480: nop            
        //   481: nop            
        //   482: goto            336
        //   485: nop            
        //   486: aload           destination$iv$iv$iv
        //   488: checkcast       Ljava/util/List;
        //   491: nop            
        //   492: checkcast       Ljava/lang/Iterable;
        //   495: new             Ljava/lang/StringBuilder;
        //   498: dup            
        //   499: iload           resultSizeEstimate$iv
        //   501: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   504: checkcast       Ljava/lang/Appendable;
        //   507: ldc             "\n"
        //   509: checkcast       Ljava/lang/CharSequence;
        //   512: aconst_null    
        //   513: aconst_null    
        //   514: iconst_0       
        //   515: aconst_null    
        //   516: aconst_null    
        //   517: bipush          124
        //   519: aconst_null    
        //   520: invokestatic    kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   523: checkcast       Ljava/lang/StringBuilder;
        //   526: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   529: nop            
        //   530: areturn        
        //    StackMapTable: 00 11 FF 00 3A 00 0B 07 00 5E 07 00 5E 07 00 64 00 00 07 00 72 01 07 00 72 07 00 79 01 07 00 81 00 00 FE 00 2B 07 00 50 07 00 5E 01 40 01 F8 00 10 31 34 58 07 00 F6 41 01 FF 00 55 00 12 07 00 5E 07 00 5E 07 00 64 01 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00 FD 00 21 07 00 50 01 FF 00 24 00 1A 07 00 5E 07 00 5E 07 00 64 01 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 00 00 0E FF 00 1F 00 1C 07 00 5E 07 00 5E 07 00 64 01 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 07 00 5E 01 00 01 07 00 5E FF 00 02 00 1A 07 00 5E 07 00 5E 07 00 64 01 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 00 01 07 00 5E 55 07 00 5E 01 FF 00 03 00 12 07 00 5E 07 00 5E 07 00 64 01 07 00 64 01 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final String prependIndent(@NotNull final String $this$prependIndent, @NotNull final String indent) {
        Intrinsics.checkNotNullParameter($this$prependIndent, "<this>");
        Intrinsics.checkNotNullParameter(indent, "indent");
        return SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.map((Sequence<?>)StringsKt__StringsKt.lineSequence($this$prependIndent), (Function1<? super Object, ?>)StringsKt__IndentKt::prependIndent$lambda$5$StringsKt__IndentKt), "\n", null, null, 0, null, null, 62, null);
    }
    
    private static final int indentWidth$StringsKt__IndentKt(final String $this$indentWidth) {
        final CharSequence $this$indexOfFirst$iv = $this$indentWidth;
        final int $i$f$indexOfFirst = 0;
        while (true) {
            for (int index$iv = 0; index$iv < $this$indexOfFirst$iv.length(); ++index$iv) {
                final char it = $this$indexOfFirst$iv.charAt(index$iv);
                final int n = 0;
                if (!CharsKt__CharJVMKt.isWhitespace(it)) {
                    final int n2 = index$iv;
                    final int it2 = n2;
                    final int n3 = 0;
                    return (it2 == -1) ? $this$indentWidth.length() : it2;
                }
            }
            final int n2 = -1;
            continue;
        }
    }
    
    private static final Function1<String, String> getIndentFunction$StringsKt__IndentKt(final String indent) {
        return (indent.length() == 0) ? StringsKt__IndentKt::getIndentFunction$lambda$8$StringsKt__IndentKt : StringsKt__IndentKt::getIndentFunction$lambda$9$StringsKt__IndentKt;
    }
    
    private static final String reindent$StringsKt__IndentKt(final List<String> $this$reindent, final int resultSizeEstimate, final Function1<? super String, String> indentAddFunction, final Function1<? super String, String> indentCutFunction) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore          $i$f$reindent
        //     3: aload_0         /* $this$reindent */
        //     4: invokestatic    kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //     7: istore          lastIndex
        //     9: aload_0         /* $this$reindent */
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$mapIndexedNotNull$iv
        //    15: iconst_0       
        //    16: istore          $i$f$mapIndexedNotNull
        //    18: aload           $this$mapIndexedNotNull$iv
        //    20: astore          8
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: invokespecial   java/util/ArrayList.<init>:()V
        //    29: checkcast       Ljava/util/Collection;
        //    32: astore          destination$iv$iv
        //    34: iconst_0       
        //    35: istore          $i$f$mapIndexedNotNullTo
        //    37: aload           $this$mapIndexedNotNullTo$iv$iv
        //    39: astore          $this$forEachIndexed$iv$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$forEachIndexed
        //    44: iconst_0       
        //    45: istore          index$iv$iv$iv
        //    47: aload           $this$forEachIndexed$iv$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          14
        //    56: aload           14
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            225
        //    66: aload           14
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          item$iv$iv$iv
        //    75: iload           index$iv$iv$iv
        //    77: iinc            index$iv$iv$iv, 1
        //    80: istore          16
        //    82: iload           16
        //    84: ifge            113
        //    87: iconst_1       
        //    88: iconst_3       
        //    89: iconst_0       
        //    90: invokestatic    kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //    93: ifeq            102
        //    96: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //    99: goto            113
        //   102: new             Ljava/lang/ArithmeticException;
        //   105: dup            
        //   106: ldc_w           "Index overflow has happened."
        //   109: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   112: athrow         
        //   113: iload           16
        //   115: aload           item$iv$iv$iv
        //   117: astore          17
        //   119: istore          index$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv
        //   124: iload           index$iv$iv
        //   126: aload           element$iv$iv
        //   128: checkcast       Ljava/lang/String;
        //   131: astore          20
        //   133: istore          index
        //   135: iconst_0       
        //   136: istore          $i$a$-mapIndexedNotNull-StringsKt__IndentKt$reindent$1
        //   138: iload           index
        //   140: ifeq            150
        //   143: iload           index
        //   145: iload           lastIndex
        //   147: if_icmpne       165
        //   150: aload           value
        //   152: checkcast       Ljava/lang/CharSequence;
        //   155: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   158: ifeq            165
        //   161: aconst_null    
        //   162: goto            197
        //   165: aload_3         /* indentCutFunction */
        //   166: aload           value
        //   168: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   173: checkcast       Ljava/lang/String;
        //   176: dup            
        //   177: ifnull          194
        //   180: aload_2         /* indentAddFunction */
        //   181: swap           
        //   182: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   187: checkcast       Ljava/lang/String;
        //   190: dup            
        //   191: ifnonnull       197
        //   194: pop            
        //   195: aload           value
        //   197: dup            
        //   198: ifnull          219
        //   201: astore          it$iv$iv
        //   203: iconst_0       
        //   204: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv
        //   206: aload           destination$iv$iv
        //   208: aload           it$iv$iv
        //   210: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   215: pop            
        //   216: goto            221
        //   219: pop            
        //   220: nop            
        //   221: nop            
        //   222: goto            56
        //   225: nop            
        //   226: aload           destination$iv$iv
        //   228: checkcast       Ljava/util/List;
        //   231: nop            
        //   232: checkcast       Ljava/lang/Iterable;
        //   235: new             Ljava/lang/StringBuilder;
        //   238: dup            
        //   239: iload_1         /* resultSizeEstimate */
        //   240: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   243: checkcast       Ljava/lang/Appendable;
        //   246: ldc             "\n"
        //   248: checkcast       Ljava/lang/CharSequence;
        //   251: aconst_null    
        //   252: aconst_null    
        //   253: iconst_0       
        //   254: aconst_null    
        //   255: aconst_null    
        //   256: bipush          124
        //   258: aconst_null    
        //   259: invokestatic    kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   262: checkcast       Ljava/lang/StringBuilder;
        //   265: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   268: areturn        
        //    Signature:
        //  (Ljava/util/List<Ljava/lang/String;>;ILkotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/String;>;Lkotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/String;>;)Ljava/lang/String;
        //    StackMapTable: 00 0A FF 00 38 00 0F 07 00 64 01 07 00 7F 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00 FD 00 2D 07 00 50 01 0A FF 00 24 00 17 07 00 64 01 07 00 7F 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 07 00 50 01 07 00 50 01 01 07 00 5E 01 01 00 00 0E 5C 07 00 5E 42 07 00 5E 55 07 00 5E 01 FF 00 03 00 0F 07 00 64 01 07 00 7F 07 00 7F 01 01 07 00 72 01 07 00 72 07 00 79 01 07 00 72 01 01 07 00 81 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final String prependIndent$lambda$5$StringsKt__IndentKt(final String $indent, final String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt__StringsKt.isBlank(it) ? ((it.length() < $indent.length()) ? $indent : it) : ($indent + it);
    }
    
    private static final String getIndentFunction$lambda$8$StringsKt__IndentKt(final String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return line;
    }
    
    private static final String getIndentFunction$lambda$9$StringsKt__IndentKt(final String $indent, final String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return $indent + line;
    }
    
    public StringsKt__IndentKt() {
    }
}
