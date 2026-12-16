// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.text;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.IntrinsicConstEvaluation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0002\b\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0002\b\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001aJ\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0082\b¢\u0006\u0002\b\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u001a\u001e\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u001a\f\u0010\u0013\u001a\u00020\u0002*\u00020\u0002H\u0007\u001a\u0016\u0010\u0014\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0007¨\u0006\u0015" }, d2 = { "getIndentFunction", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "indent", "getIndentFunction$StringsKt__IndentKt", "indentWidth", "", "indentWidth$StringsKt__IndentKt", "prependIndent", "reindent", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "replaceIndent", "newIndent", "replaceIndentByMargin", "marginPrefix", "trimIndent", "trimMargin", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt")
@SourceDebugExtension({ "SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,123:1\n113#1,2:125\n115#1,4:140\n120#1,2:153\n113#1,2:162\n115#1,4:177\n120#1,2:184\n1#2:124\n1#2:150\n1#2:181\n1#2:205\n1577#3,11:127\n1872#3,2:138\n1874#3:151\n1588#3:152\n774#3:155\n865#3,2:156\n1557#3:158\n1628#3,3:159\n1577#3,11:164\n1872#3,2:175\n1874#3:182\n1588#3:183\n1577#3,11:192\n1872#3,2:203\n1874#3:206\n1588#3:207\n158#4,6:144\n158#4,6:186\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n38#1:125,2\n38#1:140,4\n38#1:153,2\n78#1:162,2\n78#1:177,4\n78#1:184,2\n38#1:150\n78#1:181\n114#1:205\n38#1:127,11\n38#1:138,2\n38#1:151\n38#1:152\n74#1:155\n74#1:156,2\n75#1:158\n75#1:159,3\n78#1:164,11\n78#1:175,2\n78#1:182\n78#1:183\n114#1:192,11\n114#1:203,2\n114#1:206\n114#1:207\n39#1:144,6\n101#1:186,6\n*E\n" })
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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* newIndent */
        //     7: ldc             "newIndent"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* marginPrefix */
        //    13: ldc             "marginPrefix"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* marginPrefix */
        //    19: checkcast       Ljava/lang/CharSequence;
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    25: ifne            32
        //    28: iconst_1       
        //    29: goto            33
        //    32: iconst_0       
        //    33: istore_3       
        //    34: iload_3        
        //    35: ifne            58
        //    38: iconst_0       
        //    39: istore          $i$a$-require-StringsKt__IndentKt$replaceIndentByMargin$1
        //    41: ldc             "marginPrefix must be non-blank string."
        //    43: astore          null
        //    45: new             Ljava/lang/IllegalArgumentException;
        //    48: dup            
        //    49: aload           4
        //    51: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    54: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    57: athrow         
        //    58: aload_0         /* $this$replaceIndentByMargin */
        //    59: checkcast       Ljava/lang/CharSequence;
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.lines:(Ljava/lang/CharSequence;)Ljava/util/List;
        //    65: astore_3        /* lines */
        //    66: aload_3         /* lines */
        //    67: astore          4
        //    69: aload_0         /* $this$replaceIndentByMargin */
        //    70: invokevirtual   java/lang/String.length:()I
        //    73: aload_1         /* newIndent */
        //    74: invokevirtual   java/lang/String.length:()I
        //    77: aload_3         /* lines */
        //    78: invokeinterface java/util/List.size:()I
        //    83: imul           
        //    84: iadd           
        //    85: istore          5
        //    87: aload_1         /* newIndent */
        //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt__IndentKt.getIndentFunction$StringsKt__IndentKt:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    91: astore          indentAddFunction$iv
        //    93: iconst_0       
        //    94: istore          $i$f$reindent
        //    96: aload           $this$reindent$iv
        //    98: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //   101: istore          lastIndex$iv
        //   103: aload           $this$reindent$iv
        //   105: checkcast       Ljava/lang/Iterable;
        //   108: astore          $this$mapIndexedNotNull$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$mapIndexedNotNull
        //   113: aload           $this$mapIndexedNotNull$iv$iv
        //   115: astore          11
        //   117: new             Ljava/util/ArrayList;
        //   120: dup            
        //   121: invokespecial   java/util/ArrayList.<init>:()V
        //   124: checkcast       Ljava/util/Collection;
        //   127: astore          destination$iv$iv$iv
        //   129: iconst_0       
        //   130: istore          $i$f$mapIndexedNotNullTo
        //   132: aload           $this$mapIndexedNotNullTo$iv$iv$iv
        //   134: astore          $this$forEachIndexed$iv$iv$iv$iv
        //   136: iconst_0       
        //   137: istore          $i$f$forEachIndexed
        //   139: iconst_0       
        //   140: istore          index$iv$iv$iv$iv
        //   142: aload           $this$forEachIndexed$iv$iv$iv$iv
        //   144: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   149: astore          17
        //   151: aload           17
        //   153: invokeinterface java/util/Iterator.hasNext:()Z
        //   158: ifeq            437
        //   161: aload           17
        //   163: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   168: astore          item$iv$iv$iv$iv
        //   170: iload           index$iv$iv$iv$iv
        //   172: iinc            index$iv$iv$iv$iv, 1
        //   175: istore          19
        //   177: iload           19
        //   179: ifge            185
        //   182: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   185: iload           19
        //   187: aload           item$iv$iv$iv$iv
        //   189: astore          20
        //   191: istore          index$iv$iv$iv
        //   193: iconst_0       
        //   194: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv$iv
        //   196: iload           index$iv$iv$iv
        //   198: aload           element$iv$iv$iv
        //   200: checkcast       Ljava/lang/String;
        //   203: astore          23
        //   205: istore          index$iv
        //   207: iconst_0       
        //   208: istore          $i$a$-mapIndexedNotNull-StringsKt__IndentKt$reindent$1$iv
        //   210: iload           index$iv
        //   212: ifeq            222
        //   215: iload           index$iv
        //   217: iload           lastIndex$iv
        //   219: if_icmpne       237
        //   222: aload           value$iv
        //   224: checkcast       Ljava/lang/CharSequence;
        //   227: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   230: ifeq            237
        //   233: aconst_null    
        //   234: goto            405
        //   237: aload           value$iv
        //   239: astore          line
        //   241: iconst_0       
        //   242: istore          $i$a$-reindent-StringsKt__IndentKt$replaceIndentByMargin$2
        //   244: aload           line
        //   246: checkcast       Ljava/lang/CharSequence;
        //   249: astore          $this$indexOfFirst$iv
        //   251: iconst_0       
        //   252: istore          $i$f$indexOfFirst
        //   254: iconst_0       
        //   255: istore          index$iv
        //   257: aload           $this$indexOfFirst$iv
        //   259: invokeinterface java/lang/CharSequence.length:()I
        //   264: istore          31
        //   266: iload           index$iv
        //   268: iload           31
        //   270: if_icmpge       314
        //   273: aload           $this$indexOfFirst$iv
        //   275: iload           index$iv
        //   277: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   282: istore          it
        //   284: iconst_0       
        //   285: istore          $i$a$-indexOfFirst-StringsKt__IndentKt$replaceIndentByMargin$2$firstNonWhitespaceIndex$1
        //   287: iload           it
        //   289: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/CharsKt.isWhitespace:(C)Z
        //   292: ifne            299
        //   295: iconst_1       
        //   296: goto            300
        //   299: iconst_0       
        //   300: ifeq            308
        //   303: iload           index$iv
        //   305: goto            315
        //   308: iinc            index$iv, 1
        //   311: goto            266
        //   314: iconst_m1      
        //   315: istore          firstNonWhitespaceIndex
        //   317: nop            
        //   318: iload           firstNonWhitespaceIndex
        //   320: iconst_m1      
        //   321: if_icmpne       328
        //   324: aconst_null    
        //   325: goto            379
        //   328: aload           line
        //   330: aload_2         /* marginPrefix */
        //   331: iload           firstNonWhitespaceIndex
        //   333: iconst_0       
        //   334: iconst_4       
        //   335: aconst_null    
        //   336: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z
        //   339: ifeq            378
        //   342: aload           line
        //   344: astore          28
        //   346: iload           firstNonWhitespaceIndex
        //   348: aload_2         /* marginPrefix */
        //   349: invokevirtual   java/lang/String.length:()I
        //   352: iadd           
        //   353: istore          29
        //   355: aload           28
        //   357: ldc             "null cannot be cast to non-null type java.lang.String"
        //   359: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   362: aload           28
        //   364: iload           29
        //   366: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   369: dup            
        //   370: ldc             "substring(...)"
        //   372: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   375: goto            379
        //   378: aconst_null    
        //   379: nop            
        //   380: dup            
        //   381: ifnull          402
        //   384: astore          35
        //   386: aload           indentAddFunction$iv
        //   388: aload           35
        //   390: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   395: checkcast       Ljava/lang/String;
        //   398: dup            
        //   399: ifnonnull       405
        //   402: pop            
        //   403: aload           value$iv
        //   405: dup            
        //   406: ifnull          431
        //   409: astore          36
        //   411: aload           36
        //   413: astore          it$iv$iv$iv
        //   415: iconst_0       
        //   416: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv$iv
        //   418: aload           destination$iv$iv$iv
        //   420: aload           it$iv$iv$iv
        //   422: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   427: pop            
        //   428: goto            433
        //   431: pop            
        //   432: nop            
        //   433: nop            
        //   434: goto            151
        //   437: nop            
        //   438: aload           destination$iv$iv$iv
        //   440: checkcast       Ljava/util/List;
        //   443: nop            
        //   444: checkcast       Ljava/lang/Iterable;
        //   447: new             Ljava/lang/StringBuilder;
        //   450: dup            
        //   451: iload           resultSizeEstimate$iv
        //   453: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   456: checkcast       Ljava/lang/Appendable;
        //   459: ldc             "\n"
        //   461: checkcast       Ljava/lang/CharSequence;
        //   464: aconst_null    
        //   465: aconst_null    
        //   466: iconst_0       
        //   467: aconst_null    
        //   468: aconst_null    
        //   469: bipush          124
        //   471: aconst_null    
        //   472: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   475: checkcast       Ljava/lang/StringBuilder;
        //   478: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   481: astore          39
        //   483: aload           39
        //   485: ldc             "toString(...)"
        //   487: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   490: aload           39
        //   492: nop            
        //   493: areturn        
        //    StackMapTable: 00 15 20 40 01 FC 00 18 01 FF 00 5C 00 12 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00 FD 00 21 07 00 56 01 FF 00 24 00 1A 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 00 00 0E FF 00 1C 00 20 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 07 00 64 01 07 00 4C 01 01 01 00 00 FD 00 20 01 01 40 01 07 F9 00 05 40 01 FE 00 0C 00 00 01 31 FF 00 00 00 23 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 07 00 64 01 07 00 56 01 01 01 00 00 01 00 01 07 00 64 56 07 00 64 FF 00 02 00 1A 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 00 01 07 00 64 59 07 00 64 01 FF 00 03 00 12 07 00 64 07 00 64 07 00 64 07 00 6A 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00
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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* newIndent */
        //     7: ldc             "newIndent"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$replaceIndent */
        //    13: checkcast       Ljava/lang/CharSequence;
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.lines:(Ljava/lang/CharSequence;)Ljava/util/List;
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
        //    65: ifeq            119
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
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    95: ifne            102
        //    98: iconst_1       
        //    99: goto            103
        //   102: iconst_0       
        //   103: ifeq            58
        //   106: aload           destination$iv$iv
        //   108: aload           element$iv$iv
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            58
        //   119: aload           destination$iv$iv
        //   121: checkcast       Ljava/util/List;
        //   124: nop            
        //   125: checkcast       Ljava/lang/Iterable;
        //   128: astore          5
        //   130: nop            
        //   131: iconst_0       
        //   132: istore          $i$f$map
        //   134: aload           $this$map$iv
        //   136: astore          7
        //   138: new             Ljava/util/ArrayList;
        //   141: dup            
        //   142: aload           $this$map$iv
        //   144: bipush          10
        //   146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   149: invokespecial   java/util/ArrayList.<init>:(I)V
        //   152: checkcast       Ljava/util/Collection;
        //   155: astore          destination$iv$iv
        //   157: iconst_0       
        //   158: istore          $i$f$mapTo
        //   160: aload           $this$mapTo$iv$iv
        //   162: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   167: astore          10
        //   169: aload           10
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            222
        //   179: aload           10
        //   181: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   186: astore          item$iv$iv
        //   188: aload           destination$iv$iv
        //   190: aload           item$iv$iv
        //   192: checkcast       Ljava/lang/String;
        //   195: astore          12
        //   197: astore          33
        //   199: iconst_0       
        //   200: istore          $i$a$-map-StringsKt__IndentKt$replaceIndent$minCommonIndent$2
        //   202: aload           p0
        //   204: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt__IndentKt.indentWidth$StringsKt__IndentKt:(Ljava/lang/String;)I
        //   207: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   210: aload           33
        //   212: swap           
        //   213: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   218: pop            
        //   219: goto            169
        //   222: aload           destination$iv$iv
        //   224: checkcast       Ljava/util/List;
        //   227: nop            
        //   228: checkcast       Ljava/lang/Iterable;
        //   231: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.minOrNull:(Ljava/lang/Iterable;)Ljava/lang/Comparable;
        //   234: checkcast       Ljava/lang/Integer;
        //   237: dup            
        //   238: ifnull          247
        //   241: invokevirtual   java/lang/Integer.intValue:()I
        //   244: goto            249
        //   247: pop            
        //   248: iconst_0       
        //   249: istore_3        /* minCommonIndent */
        //   250: aload_2         /* lines */
        //   251: astore          4
        //   253: aload_0         /* $this$replaceIndent */
        //   254: invokevirtual   java/lang/String.length:()I
        //   257: aload_1         /* newIndent */
        //   258: invokevirtual   java/lang/String.length:()I
        //   261: aload_2         /* lines */
        //   262: invokeinterface java/util/List.size:()I
        //   267: imul           
        //   268: iadd           
        //   269: istore          5
        //   271: aload_1         /* newIndent */
        //   272: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt__IndentKt.getIndentFunction$StringsKt__IndentKt:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   275: astore          indentAddFunction$iv
        //   277: iconst_0       
        //   278: istore          $i$f$reindent
        //   280: aload           $this$reindent$iv
        //   282: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //   285: istore          lastIndex$iv
        //   287: aload           $this$reindent$iv
        //   289: checkcast       Ljava/lang/Iterable;
        //   292: astore          $this$mapIndexedNotNull$iv$iv
        //   294: iconst_0       
        //   295: istore          $i$f$mapIndexedNotNull
        //   297: aload           $this$mapIndexedNotNull$iv$iv
        //   299: astore          11
        //   301: new             Ljava/util/ArrayList;
        //   304: dup            
        //   305: invokespecial   java/util/ArrayList.<init>:()V
        //   308: checkcast       Ljava/util/Collection;
        //   311: astore          destination$iv$iv$iv
        //   313: iconst_0       
        //   314: istore          $i$f$mapIndexedNotNullTo
        //   316: aload           $this$mapIndexedNotNullTo$iv$iv$iv
        //   318: astore          $this$forEachIndexed$iv$iv$iv$iv
        //   320: iconst_0       
        //   321: istore          $i$f$forEachIndexed
        //   323: iconst_0       
        //   324: istore          index$iv$iv$iv$iv
        //   326: aload           $this$forEachIndexed$iv$iv$iv$iv
        //   328: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   333: astore          17
        //   335: aload           17
        //   337: invokeinterface java/util/Iterator.hasNext:()Z
        //   342: ifeq            491
        //   345: aload           17
        //   347: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   352: astore          item$iv$iv$iv$iv
        //   354: iload           index$iv$iv$iv$iv
        //   356: iinc            index$iv$iv$iv$iv, 1
        //   359: istore          19
        //   361: iload           19
        //   363: ifge            369
        //   366: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   369: iload           19
        //   371: aload           item$iv$iv$iv$iv
        //   373: astore          20
        //   375: istore          index$iv$iv$iv
        //   377: iconst_0       
        //   378: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv$iv
        //   380: iload           index$iv$iv$iv
        //   382: aload           element$iv$iv$iv
        //   384: checkcast       Ljava/lang/String;
        //   387: astore          23
        //   389: istore          index$iv
        //   391: iconst_0       
        //   392: istore          $i$a$-mapIndexedNotNull-StringsKt__IndentKt$reindent$1$iv
        //   394: iload           index$iv
        //   396: ifeq            406
        //   399: iload           index$iv
        //   401: iload           lastIndex$iv
        //   403: if_icmpne       421
        //   406: aload           value$iv
        //   408: checkcast       Ljava/lang/CharSequence;
        //   411: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   414: ifeq            421
        //   417: aconst_null    
        //   418: goto            459
        //   421: aload           value$iv
        //   423: astore          line
        //   425: iconst_0       
        //   426: istore          $i$a$-reindent-StringsKt__IndentKt$replaceIndent$1
        //   428: aload           line
        //   430: iload_3         /* minCommonIndent */
        //   431: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.drop:(Ljava/lang/String;I)Ljava/lang/String;
        //   434: dup            
        //   435: ifnull          456
        //   438: astore          28
        //   440: aload           indentAddFunction$iv
        //   442: aload           28
        //   444: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   449: checkcast       Ljava/lang/String;
        //   452: dup            
        //   453: ifnonnull       459
        //   456: pop            
        //   457: aload           value$iv
        //   459: dup            
        //   460: ifnull          485
        //   463: astore          29
        //   465: aload           29
        //   467: astore          it$iv$iv$iv
        //   469: iconst_0       
        //   470: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv$iv
        //   472: aload           destination$iv$iv$iv
        //   474: aload           it$iv$iv$iv
        //   476: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   481: pop            
        //   482: goto            487
        //   485: pop            
        //   486: nop            
        //   487: nop            
        //   488: goto            335
        //   491: nop            
        //   492: aload           destination$iv$iv$iv
        //   494: checkcast       Ljava/util/List;
        //   497: nop            
        //   498: checkcast       Ljava/lang/Iterable;
        //   501: new             Ljava/lang/StringBuilder;
        //   504: dup            
        //   505: iload           resultSizeEstimate$iv
        //   507: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   510: checkcast       Ljava/lang/Appendable;
        //   513: ldc             "\n"
        //   515: checkcast       Ljava/lang/CharSequence;
        //   518: aconst_null    
        //   519: aconst_null    
        //   520: iconst_0       
        //   521: aconst_null    
        //   522: aconst_null    
        //   523: bipush          124
        //   525: aconst_null    
        //   526: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   529: checkcast       Ljava/lang/StringBuilder;
        //   532: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   535: astore          32
        //   537: aload           32
        //   539: ldc             "toString(...)"
        //   541: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   544: aload           32
        //   546: nop            
        //   547: areturn        
        //    StackMapTable: 00 11 FF 00 3A 00 0B 07 00 64 07 00 64 07 00 6A 00 00 07 00 78 01 07 00 78 07 00 7F 01 07 00 87 00 00 FE 00 2B 07 00 56 07 00 64 01 40 01 F8 00 0F 31 34 58 07 00 FE 41 01 FF 00 55 00 12 07 00 64 07 00 64 07 00 6A 01 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00 FD 00 21 07 00 56 01 FF 00 24 00 1A 07 00 64 07 00 64 07 00 6A 01 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 00 00 0E FF 00 22 00 1C 07 00 64 07 00 64 07 00 6A 01 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 07 00 64 01 00 01 07 00 64 FF 00 02 00 1A 07 00 64 07 00 64 07 00 6A 01 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 00 01 07 00 64 59 07 00 64 01 FF 00 03 00 12 07 00 64 07 00 64 07 00 6A 01 07 00 6A 01 07 00 85 01 01 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00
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
        return SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.map((Sequence<?>)StringsKt__StringsKt.lineSequence($this$prependIndent), (Function1<? super Object, ?>)new StringsKt__IndentKt$prependIndent.StringsKt__IndentKt$prependIndent$1(indent)), "\n", null, null, 0, null, null, 62, null);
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
        return (Function1<String, String>)((indent.length() == 0) ? StringsKt__IndentKt$getIndentFunction.StringsKt__IndentKt$getIndentFunction$1.INSTANCE : ((Function1)new StringsKt__IndentKt$getIndentFunction.StringsKt__IndentKt$getIndentFunction$2(indent)));
    }
    
    private static final String reindent$StringsKt__IndentKt(final List<String> $this$reindent, final int resultSizeEstimate, final Function1<? super String, String> indentAddFunction, final Function1<? super String, String> indentCutFunction) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore          $i$f$reindent
        //     3: aload_0         /* $this$reindent */
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
        //     7: istore          lastIndex
        //     9: aload_0         /* $this$reindent */
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$mapIndexedNotNull$iv
        //    15: iconst_0       
        //    16: istore          $i$f$mapIndexedNotNull
        //    18: aload           $this$mapIndexedNotNull$iv
        //    20: astore          9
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
        //    54: astore          15
        //    56: aload           15
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            232
        //    66: aload           15
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          item$iv$iv$iv
        //    75: iload           index$iv$iv$iv
        //    77: iinc            index$iv$iv$iv, 1
        //    80: istore          17
        //    82: iload           17
        //    84: ifge            113
        //    87: iconst_1       
        //    88: iconst_3       
        //    89: iconst_0       
        //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //    93: ifeq            102
        //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //    99: goto            113
        //   102: new             Ljava/lang/ArithmeticException;
        //   105: dup            
        //   106: ldc_w           "Index overflow has happened."
        //   109: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   112: athrow         
        //   113: iload           17
        //   115: aload           item$iv$iv$iv
        //   117: astore          18
        //   119: istore          index$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv
        //   124: iload           index$iv$iv
        //   126: aload           element$iv$iv
        //   128: checkcast       Ljava/lang/String;
        //   131: astore          21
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
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   158: ifeq            165
        //   161: aconst_null    
        //   162: goto            200
        //   165: aload_3         /* indentCutFunction */
        //   166: aload           value
        //   168: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   173: checkcast       Ljava/lang/String;
        //   176: dup            
        //   177: ifnull          197
        //   180: astore          24
        //   182: aload_2         /* indentAddFunction */
        //   183: aload           24
        //   185: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   190: checkcast       Ljava/lang/String;
        //   193: dup            
        //   194: ifnonnull       200
        //   197: pop            
        //   198: aload           value
        //   200: dup            
        //   201: ifnull          226
        //   204: astore          25
        //   206: aload           25
        //   208: astore          it$iv$iv
        //   210: iconst_0       
        //   211: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv
        //   213: aload           destination$iv$iv
        //   215: aload           it$iv$iv
        //   217: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   222: pop            
        //   223: goto            228
        //   226: pop            
        //   227: nop            
        //   228: nop            
        //   229: goto            56
        //   232: nop            
        //   233: aload           destination$iv$iv
        //   235: checkcast       Ljava/util/List;
        //   238: nop            
        //   239: checkcast       Ljava/lang/Iterable;
        //   242: new             Ljava/lang/StringBuilder;
        //   245: dup            
        //   246: iload_1         /* resultSizeEstimate */
        //   247: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   250: checkcast       Ljava/lang/Appendable;
        //   253: ldc             "\n"
        //   255: checkcast       Ljava/lang/CharSequence;
        //   258: aconst_null    
        //   259: aconst_null    
        //   260: iconst_0       
        //   261: aconst_null    
        //   262: aconst_null    
        //   263: bipush          124
        //   265: aconst_null    
        //   266: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   269: checkcast       Ljava/lang/StringBuilder;
        //   272: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   275: astore          6
        //   277: aload           6
        //   279: ldc             "toString(...)"
        //   281: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   284: aload           6
        //   286: areturn        
        //    Signature:
        //  (Ljava/util/List<Ljava/lang/String;>;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/String;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/String;>;)Ljava/lang/String;
        //    StackMapTable: 00 0A FF 00 38 00 10 07 00 6A 01 07 00 85 07 00 85 01 01 00 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00 FD 00 2D 07 00 56 01 0A FF 00 24 00 18 07 00 6A 01 07 00 85 07 00 85 01 01 00 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 07 00 56 01 07 00 56 01 01 07 00 64 01 01 00 00 0E 5F 07 00 64 42 07 00 64 59 07 00 64 01 FF 00 03 00 10 07 00 6A 01 07 00 85 07 00 85 01 01 00 07 00 78 01 07 00 78 07 00 7F 01 07 00 78 01 01 07 00 87 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public StringsKt__IndentKt() {
    }
}
