// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007" }, d2 = { "commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\n-Utf8.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -Utf8.kt\nokio/internal/_Utf8Kt\n+ 2 Utf8.kt\nokio/Utf8\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,60:1\n260#2,16:61\n277#2:78\n397#2,9:79\n127#2:88\n406#2,20:90\n279#2,3:110\n440#2,4:113\n127#2:117\n446#2,10:118\n127#2:128\n456#2,5:129\n127#2:134\n461#2,24:135\n283#2,3:159\n500#2,3:162\n286#2,12:165\n503#2:177\n127#2:178\n506#2,2:179\n127#2:181\n510#2,10:182\n127#2:192\n520#2,5:193\n127#2:198\n525#2,5:199\n127#2:204\n530#2,28:205\n302#2,6:233\n138#2,67:239\n68#3:77\n74#3:89\n*S KotlinDebug\n*F\n+ 1 -Utf8.kt\nokio/internal/_Utf8Kt\n*L\n34#1:61,16\n34#1:78\n34#1:79,9\n34#1:88\n34#1:90,20\n34#1:110,3\n34#1:113,4\n34#1:117\n34#1:118,10\n34#1:128\n34#1:129,5\n34#1:134\n34#1:135,24\n34#1:159,3\n34#1:162,3\n34#1:165,12\n34#1:177\n34#1:178\n34#1:179,2\n34#1:181\n34#1:182,10\n34#1:192\n34#1:193,5\n34#1:198\n34#1:199,5\n34#1:204\n34#1:205,28\n34#1:233,6\n50#1:239,67\n34#1:77\n34#1:89\n*E\n" })
public final class _Utf8Kt
{
    @NotNull
    public static final String commonToUtf8String(@NotNull final byte[] $this$commonToUtf8String, final int beginIndex, final int endIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_1         /* beginIndex */
        //     7: iflt            21
        //    10: iload_2         /* endIndex */
        //    11: aload_0         /* $this$commonToUtf8String */
        //    12: arraylength    
        //    13: if_icmpgt       21
        //    16: iload_1         /* beginIndex */
        //    17: iload_2         /* endIndex */
        //    18: if_icmple       67
        //    21: new             Ljava/lang/ArrayIndexOutOfBoundsException;
        //    24: dup            
        //    25: new             Ljava/lang/StringBuilder;
        //    28: dup            
        //    29: invokespecial   java/lang/StringBuilder.<init>:()V
        //    32: ldc             "size="
        //    34: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    37: aload_0         /* $this$commonToUtf8String */
        //    38: arraylength    
        //    39: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    42: ldc             " beginIndex="
        //    44: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    47: iload_1         /* beginIndex */
        //    48: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    51: ldc             " endIndex="
        //    53: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    56: iload_2         /* endIndex */
        //    57: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    60: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    63: invokespecial   java/lang/ArrayIndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //    66: athrow         
        //    67: iload_2         /* endIndex */
        //    68: iload_1         /* beginIndex */
        //    69: isub           
        //    70: newarray        C
        //    72: astore_3        /* chars */
        //    73: iconst_0       
        //    74: istore          length
        //    76: aload_0         /* $this$commonToUtf8String */
        //    77: astore          $this$processUtf16Chars$iv
        //    79: iconst_0       
        //    80: istore          $i$f$processUtf16Chars
        //    82: iload_1         /* beginIndex */
        //    83: istore          index$iv
        //    85: iload           index$iv
        //    87: iload_2         /* endIndex */
        //    88: if_icmpge       2351
        //    91: aload           $this$processUtf16Chars$iv
        //    93: iload           index$iv
        //    95: baload         
        //    96: istore          b0$iv
        //    98: nop            
        //    99: iload           b0$iv
        //   101: iflt            184
        //   104: iload           b0$iv
        //   106: i2c            
        //   107: istore          c
        //   109: iconst_0       
        //   110: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   112: aload_3         /* chars */
        //   113: iload           length
        //   115: istore          11
        //   117: iload           11
        //   119: iconst_1       
        //   120: iadd           
        //   121: istore          length
        //   123: iload           11
        //   125: iload           c
        //   127: castore        
        //   128: nop            
        //   129: nop            
        //   130: iload           index$iv
        //   132: iinc            index$iv, 1
        //   135: pop            
        //   136: iload           index$iv
        //   138: iload_2         /* endIndex */
        //   139: if_icmpge       85
        //   142: aload           $this$processUtf16Chars$iv
        //   144: iload           index$iv
        //   146: baload         
        //   147: iflt            85
        //   150: aload           $this$processUtf16Chars$iv
        //   152: iload           index$iv
        //   154: iinc            index$iv, 1
        //   157: baload         
        //   158: i2c            
        //   159: istore          c
        //   161: iconst_0       
        //   162: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   164: aload_3         /* chars */
        //   165: iload           length
        //   167: istore          11
        //   169: iload           11
        //   171: iconst_1       
        //   172: iadd           
        //   173: istore          length
        //   175: iload           11
        //   177: iload           c
        //   179: castore        
        //   180: nop            
        //   181: goto            136
        //   184: iload           b0$iv
        //   186: istore          12
        //   188: iconst_5       
        //   189: istore          other$iv$iv
        //   191: iconst_0       
        //   192: istore          $i$f$shr
        //   194: iload           $this$shr$iv$iv
        //   196: iload           other$iv$iv
        //   198: ishr           
        //   199: bipush          -2
        //   201: if_icmpne       483
        //   204: iload           index$iv
        //   206: aload           $this$processUtf16Chars$iv
        //   208: astore          $this$process2Utf8Bytes$iv$iv
        //   210: iconst_0       
        //   211: istore          $i$f$process2Utf8Bytes
        //   213: iload_2         /* endIndex */
        //   214: iload           index$iv
        //   216: iconst_1       
        //   217: iadd           
        //   218: if_icmpgt       268
        //   221: ldc             65533
        //   223: istore          14
        //   225: istore          15
        //   227: iconst_0       
        //   228: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1$iv
        //   230: iload           it$iv
        //   232: i2c            
        //   233: istore          c
        //   235: iconst_0       
        //   236: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   238: aload_3         /* chars */
        //   239: iload           length
        //   241: istore          11
        //   243: iload           11
        //   245: iconst_1       
        //   246: iadd           
        //   247: istore          length
        //   249: iload           11
        //   251: iload           c
        //   253: castore        
        //   254: nop            
        //   255: nop            
        //   256: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   259: astore          17
        //   261: iload           15
        //   263: nop            
        //   264: iconst_1       
        //   265: goto            477
        //   268: aload           $this$process2Utf8Bytes$iv$iv
        //   270: iload           index$iv
        //   272: baload         
        //   273: istore          b0$iv$iv
        //   275: aload           $this$process2Utf8Bytes$iv$iv
        //   277: iload           index$iv
        //   279: iconst_1       
        //   280: iadd           
        //   281: baload         
        //   282: istore          b1$iv$iv
        //   284: iconst_0       
        //   285: istore          $i$f$isUtf8Continuation
        //   287: iload           b1$iv$iv
        //   289: istore          21
        //   291: sipush          192
        //   294: istore          other$iv$iv$iv$iv
        //   296: iconst_0       
        //   297: istore          $i$f$and
        //   299: iload           $this$and$iv$iv$iv$iv
        //   301: iload           other$iv$iv$iv$iv
        //   303: iand           
        //   304: sipush          128
        //   307: if_icmpne       314
        //   310: iconst_1       
        //   311: goto            315
        //   314: iconst_0       
        //   315: ifne            365
        //   318: ldc             65533
        //   320: istore          14
        //   322: istore          15
        //   324: iconst_0       
        //   325: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1$iv
        //   327: iload           it$iv
        //   329: i2c            
        //   330: istore          c
        //   332: iconst_0       
        //   333: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   335: aload_3         /* chars */
        //   336: iload           length
        //   338: istore          11
        //   340: iload           11
        //   342: iconst_1       
        //   343: iadd           
        //   344: istore          length
        //   346: iload           11
        //   348: iload           c
        //   350: castore        
        //   351: nop            
        //   352: nop            
        //   353: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   356: astore          17
        //   358: iload           15
        //   360: nop            
        //   361: iconst_1       
        //   362: goto            477
        //   365: sipush          3968
        //   368: iload           b1$iv$iv
        //   370: ixor           
        //   371: iload           b0$iv$iv
        //   373: bipush          6
        //   375: ishl           
        //   376: ixor           
        //   377: istore          codePoint$iv$iv
        //   379: nop            
        //   380: iload           codePoint$iv$iv
        //   382: sipush          128
        //   385: if_icmpge       433
        //   388: ldc             65533
        //   390: istore          14
        //   392: istore          15
        //   394: iconst_0       
        //   395: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1$iv
        //   397: iload           it$iv
        //   399: i2c            
        //   400: istore          c
        //   402: iconst_0       
        //   403: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   405: aload_3         /* chars */
        //   406: iload           length
        //   408: istore          11
        //   410: iload           11
        //   412: iconst_1       
        //   413: iadd           
        //   414: istore          length
        //   416: iload           11
        //   418: iload           c
        //   420: castore        
        //   421: nop            
        //   422: nop            
        //   423: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   426: astore          17
        //   428: iload           15
        //   430: goto            476
        //   433: iload           codePoint$iv$iv
        //   435: istore          14
        //   437: istore          15
        //   439: iconst_0       
        //   440: istore          $i$a$-process2Utf8Bytes-Utf8$processUtf16Chars$1$iv
        //   442: iload           it$iv
        //   444: i2c            
        //   445: istore          c
        //   447: iconst_0       
        //   448: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   450: aload_3         /* chars */
        //   451: iload           length
        //   453: istore          11
        //   455: iload           11
        //   457: iconst_1       
        //   458: iadd           
        //   459: istore          length
        //   461: iload           11
        //   463: iload           c
        //   465: castore        
        //   466: nop            
        //   467: nop            
        //   468: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   471: astore          17
        //   473: iload           15
        //   475: nop            
        //   476: iconst_2       
        //   477: iadd           
        //   478: istore          index$iv
        //   480: goto            85
        //   483: iload           b0$iv
        //   485: istore          12
        //   487: iconst_4       
        //   488: istore          other$iv$iv
        //   490: iconst_0       
        //   491: istore          $i$f$shr
        //   493: iload           $this$shr$iv$iv
        //   495: iload           other$iv$iv
        //   497: ishr           
        //   498: bipush          -2
        //   500: if_icmpne       1003
        //   503: iload           index$iv
        //   505: aload           $this$processUtf16Chars$iv
        //   507: astore          $this$process3Utf8Bytes$iv$iv
        //   509: iconst_0       
        //   510: istore          $i$f$process3Utf8Bytes
        //   512: iload_2         /* endIndex */
        //   513: iload           index$iv
        //   515: iconst_2       
        //   516: iadd           
        //   517: if_icmpgt       622
        //   520: ldc             65533
        //   522: istore          14
        //   524: istore          15
        //   526: iconst_0       
        //   527: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   529: iload           it$iv
        //   531: i2c            
        //   532: istore          c
        //   534: iconst_0       
        //   535: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   537: aload_3         /* chars */
        //   538: iload           length
        //   540: istore          11
        //   542: iload           11
        //   544: iconst_1       
        //   545: iadd           
        //   546: istore          length
        //   548: iload           11
        //   550: iload           c
        //   552: castore        
        //   553: nop            
        //   554: nop            
        //   555: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   558: astore          17
        //   560: iload           15
        //   562: nop            
        //   563: iload_2         /* endIndex */
        //   564: iload           index$iv
        //   566: iconst_1       
        //   567: iadd           
        //   568: if_icmple       614
        //   571: aload           $this$process3Utf8Bytes$iv$iv
        //   573: iload           index$iv
        //   575: iconst_1       
        //   576: iadd           
        //   577: baload         
        //   578: istore          byte$iv$iv$iv
        //   580: iconst_0       
        //   581: istore          $i$f$isUtf8Continuation
        //   583: iload           byte$iv$iv$iv
        //   585: istore          20
        //   587: sipush          192
        //   590: istore          other$iv$iv$iv$iv
        //   592: iconst_0       
        //   593: istore          $i$f$and
        //   595: iload           $this$and$iv$iv$iv$iv
        //   597: iload           other$iv$iv$iv$iv
        //   599: iand           
        //   600: sipush          128
        //   603: if_icmpne       610
        //   606: iconst_1       
        //   607: goto            611
        //   610: iconst_0       
        //   611: ifne            618
        //   614: iconst_1       
        //   615: goto            997
        //   618: iconst_2       
        //   619: goto            997
        //   622: aload           $this$process3Utf8Bytes$iv$iv
        //   624: iload           index$iv
        //   626: baload         
        //   627: istore          b0$iv$iv
        //   629: aload           $this$process3Utf8Bytes$iv$iv
        //   631: iload           index$iv
        //   633: iconst_1       
        //   634: iadd           
        //   635: baload         
        //   636: istore          b1$iv$iv
        //   638: iconst_0       
        //   639: istore          $i$f$isUtf8Continuation
        //   641: iload           b1$iv$iv
        //   643: istore          21
        //   645: sipush          192
        //   648: istore          other$iv$iv$iv$iv
        //   650: iconst_0       
        //   651: istore          $i$f$and
        //   653: iload           $this$and$iv$iv$iv$iv
        //   655: iload           other$iv$iv$iv$iv
        //   657: iand           
        //   658: sipush          128
        //   661: if_icmpne       668
        //   664: iconst_1       
        //   665: goto            669
        //   668: iconst_0       
        //   669: ifne            719
        //   672: ldc             65533
        //   674: istore          14
        //   676: istore          15
        //   678: iconst_0       
        //   679: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   681: iload           it$iv
        //   683: i2c            
        //   684: istore          c
        //   686: iconst_0       
        //   687: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   689: aload_3         /* chars */
        //   690: iload           length
        //   692: istore          11
        //   694: iload           11
        //   696: iconst_1       
        //   697: iadd           
        //   698: istore          length
        //   700: iload           11
        //   702: iload           c
        //   704: castore        
        //   705: nop            
        //   706: nop            
        //   707: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   710: astore          17
        //   712: iload           15
        //   714: nop            
        //   715: iconst_1       
        //   716: goto            997
        //   719: aload           $this$process3Utf8Bytes$iv$iv
        //   721: iload           index$iv
        //   723: iconst_2       
        //   724: iadd           
        //   725: baload         
        //   726: istore          b2$iv$iv
        //   728: iconst_0       
        //   729: istore          $i$f$isUtf8Continuation
        //   731: iload           b2$iv$iv
        //   733: istore          22
        //   735: sipush          192
        //   738: istore          other$iv$iv$iv$iv
        //   740: iconst_0       
        //   741: istore          $i$f$and
        //   743: iload           $this$and$iv$iv$iv$iv
        //   745: iload           other$iv$iv$iv$iv
        //   747: iand           
        //   748: sipush          128
        //   751: if_icmpne       758
        //   754: iconst_1       
        //   755: goto            759
        //   758: iconst_0       
        //   759: ifne            809
        //   762: ldc             65533
        //   764: istore          14
        //   766: istore          15
        //   768: iconst_0       
        //   769: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   771: iload           it$iv
        //   773: i2c            
        //   774: istore          c
        //   776: iconst_0       
        //   777: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   779: aload_3         /* chars */
        //   780: iload           length
        //   782: istore          11
        //   784: iload           11
        //   786: iconst_1       
        //   787: iadd           
        //   788: istore          length
        //   790: iload           11
        //   792: iload           c
        //   794: castore        
        //   795: nop            
        //   796: nop            
        //   797: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   800: astore          17
        //   802: iload           15
        //   804: nop            
        //   805: iconst_2       
        //   806: goto            997
        //   809: ldc             -123008
        //   811: iload           b2$iv$iv
        //   813: ixor           
        //   814: iload           b1$iv$iv
        //   816: bipush          6
        //   818: ishl           
        //   819: ixor           
        //   820: iload           b0$iv$iv
        //   822: bipush          12
        //   824: ishl           
        //   825: ixor           
        //   826: istore          codePoint$iv$iv
        //   828: nop            
        //   829: iload           codePoint$iv$iv
        //   831: sipush          2048
        //   834: if_icmpge       882
        //   837: ldc             65533
        //   839: istore          14
        //   841: istore          15
        //   843: iconst_0       
        //   844: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   846: iload           it$iv
        //   848: i2c            
        //   849: istore          c
        //   851: iconst_0       
        //   852: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   854: aload_3         /* chars */
        //   855: iload           length
        //   857: istore          11
        //   859: iload           11
        //   861: iconst_1       
        //   862: iadd           
        //   863: istore          length
        //   865: iload           11
        //   867: iload           c
        //   869: castore        
        //   870: nop            
        //   871: nop            
        //   872: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   875: astore          17
        //   877: iload           15
        //   879: goto            996
        //   882: ldc             55296
        //   884: iload           codePoint$iv$iv
        //   886: if_icmpgt       904
        //   889: iload           codePoint$iv$iv
        //   891: ldc             57344
        //   893: if_icmpge       900
        //   896: iconst_1       
        //   897: goto            905
        //   900: iconst_0       
        //   901: goto            905
        //   904: iconst_0       
        //   905: ifeq            953
        //   908: ldc             65533
        //   910: istore          14
        //   912: istore          15
        //   914: iconst_0       
        //   915: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   917: iload           it$iv
        //   919: i2c            
        //   920: istore          c
        //   922: iconst_0       
        //   923: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   925: aload_3         /* chars */
        //   926: iload           length
        //   928: istore          11
        //   930: iload           11
        //   932: iconst_1       
        //   933: iadd           
        //   934: istore          length
        //   936: iload           11
        //   938: iload           c
        //   940: castore        
        //   941: nop            
        //   942: nop            
        //   943: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   946: astore          17
        //   948: iload           15
        //   950: goto            996
        //   953: iload           codePoint$iv$iv
        //   955: istore          14
        //   957: istore          15
        //   959: iconst_0       
        //   960: istore          $i$a$-process3Utf8Bytes-Utf8$processUtf16Chars$2$iv
        //   962: iload           it$iv
        //   964: i2c            
        //   965: istore          c
        //   967: iconst_0       
        //   968: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //   970: aload_3         /* chars */
        //   971: iload           length
        //   973: istore          11
        //   975: iload           11
        //   977: iconst_1       
        //   978: iadd           
        //   979: istore          length
        //   981: iload           11
        //   983: iload           c
        //   985: castore        
        //   986: nop            
        //   987: nop            
        //   988: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   991: astore          17
        //   993: iload           15
        //   995: nop            
        //   996: iconst_3       
        //   997: iadd           
        //   998: istore          index$iv
        //  1000: goto            85
        //  1003: iload           b0$iv
        //  1005: istore          12
        //  1007: iconst_3       
        //  1008: istore          other$iv$iv
        //  1010: iconst_0       
        //  1011: istore          $i$f$shr
        //  1013: iload           $this$shr$iv$iv
        //  1015: iload           other$iv$iv
        //  1017: ishr           
        //  1018: bipush          -2
        //  1020: if_icmpne       2317
        //  1023: iload           index$iv
        //  1025: aload           $this$processUtf16Chars$iv
        //  1027: astore          $this$process4Utf8Bytes$iv$iv
        //  1029: iconst_0       
        //  1030: istore          $i$f$process4Utf8Bytes
        //  1032: iload_2         /* endIndex */
        //  1033: iload           index$iv
        //  1035: iconst_3       
        //  1036: iadd           
        //  1037: if_icmpgt       1271
        //  1040: ldc             65533
        //  1042: istore          14
        //  1044: istore          15
        //  1046: iconst_0       
        //  1047: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1049: iload           codePoint$iv
        //  1051: ldc             65533
        //  1053: if_icmpeq       1123
        //  1056: iload           codePoint$iv
        //  1058: bipush          10
        //  1060: iushr          
        //  1061: ldc             55232
        //  1063: iadd           
        //  1064: i2c            
        //  1065: istore          c
        //  1067: iconst_0       
        //  1068: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1070: aload_3         /* chars */
        //  1071: iload           length
        //  1073: istore          11
        //  1075: iload           11
        //  1077: iconst_1       
        //  1078: iadd           
        //  1079: istore          length
        //  1081: iload           11
        //  1083: iload           c
        //  1085: castore        
        //  1086: nop            
        //  1087: nop            
        //  1088: iload           codePoint$iv
        //  1090: sipush          1023
        //  1093: iand           
        //  1094: ldc             56320
        //  1096: iadd           
        //  1097: i2c            
        //  1098: istore          c
        //  1100: iconst_0       
        //  1101: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1103: aload_3         /* chars */
        //  1104: iload           length
        //  1106: istore          11
        //  1108: iload           11
        //  1110: iconst_1       
        //  1111: iadd           
        //  1112: istore          length
        //  1114: iload           11
        //  1116: iload           c
        //  1118: castore        
        //  1119: nop            
        //  1120: goto            1148
        //  1123: ldc             65533
        //  1125: istore          c
        //  1127: iconst_0       
        //  1128: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1130: aload_3         /* chars */
        //  1131: iload           length
        //  1133: istore          11
        //  1135: iload           11
        //  1137: iconst_1       
        //  1138: iadd           
        //  1139: istore          length
        //  1141: iload           11
        //  1143: iload           c
        //  1145: castore        
        //  1146: nop            
        //  1147: nop            
        //  1148: nop            
        //  1149: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1152: astore          17
        //  1154: iload           15
        //  1156: nop            
        //  1157: iload_2         /* endIndex */
        //  1158: iload           index$iv
        //  1160: iconst_1       
        //  1161: iadd           
        //  1162: if_icmple       1208
        //  1165: aload           $this$process4Utf8Bytes$iv$iv
        //  1167: iload           index$iv
        //  1169: iconst_1       
        //  1170: iadd           
        //  1171: baload         
        //  1172: istore          byte$iv$iv$iv
        //  1174: iconst_0       
        //  1175: istore          $i$f$isUtf8Continuation
        //  1177: iload           byte$iv$iv$iv
        //  1179: istore          20
        //  1181: sipush          192
        //  1184: istore          other$iv$iv$iv$iv
        //  1186: iconst_0       
        //  1187: istore          $i$f$and
        //  1189: iload           $this$and$iv$iv$iv$iv
        //  1191: iload           other$iv$iv$iv$iv
        //  1193: iand           
        //  1194: sipush          128
        //  1197: if_icmpne       1204
        //  1200: iconst_1       
        //  1201: goto            1205
        //  1204: iconst_0       
        //  1205: ifne            1212
        //  1208: iconst_1       
        //  1209: goto            2311
        //  1212: iload_2         /* endIndex */
        //  1213: iload           index$iv
        //  1215: iconst_2       
        //  1216: iadd           
        //  1217: if_icmple       1263
        //  1220: aload           $this$process4Utf8Bytes$iv$iv
        //  1222: iload           index$iv
        //  1224: iconst_2       
        //  1225: iadd           
        //  1226: baload         
        //  1227: istore          byte$iv$iv$iv
        //  1229: iconst_0       
        //  1230: istore          $i$f$isUtf8Continuation
        //  1232: iload           byte$iv$iv$iv
        //  1234: istore          20
        //  1236: sipush          192
        //  1239: istore          other$iv$iv$iv$iv
        //  1241: iconst_0       
        //  1242: istore          $i$f$and
        //  1244: iload           $this$and$iv$iv$iv$iv
        //  1246: iload           other$iv$iv$iv$iv
        //  1248: iand           
        //  1249: sipush          128
        //  1252: if_icmpne       1259
        //  1255: iconst_1       
        //  1256: goto            1260
        //  1259: iconst_0       
        //  1260: ifne            1267
        //  1263: iconst_2       
        //  1264: goto            2311
        //  1267: iconst_3       
        //  1268: goto            2311
        //  1271: aload           $this$process4Utf8Bytes$iv$iv
        //  1273: iload           index$iv
        //  1275: baload         
        //  1276: istore          b0$iv$iv
        //  1278: aload           $this$process4Utf8Bytes$iv$iv
        //  1280: iload           index$iv
        //  1282: iconst_1       
        //  1283: iadd           
        //  1284: baload         
        //  1285: istore          b1$iv$iv
        //  1287: iconst_0       
        //  1288: istore          $i$f$isUtf8Continuation
        //  1290: iload           b1$iv$iv
        //  1292: istore          21
        //  1294: sipush          192
        //  1297: istore          other$iv$iv$iv$iv
        //  1299: iconst_0       
        //  1300: istore          $i$f$and
        //  1302: iload           $this$and$iv$iv$iv$iv
        //  1304: iload           other$iv$iv$iv$iv
        //  1306: iand           
        //  1307: sipush          128
        //  1310: if_icmpne       1317
        //  1313: iconst_1       
        //  1314: goto            1318
        //  1317: iconst_0       
        //  1318: ifne            1442
        //  1321: ldc             65533
        //  1323: istore          14
        //  1325: istore          15
        //  1327: iconst_0       
        //  1328: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1330: iload           codePoint$iv
        //  1332: ldc             65533
        //  1334: if_icmpeq       1404
        //  1337: iload           codePoint$iv
        //  1339: bipush          10
        //  1341: iushr          
        //  1342: ldc             55232
        //  1344: iadd           
        //  1345: i2c            
        //  1346: istore          c
        //  1348: iconst_0       
        //  1349: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1351: aload_3         /* chars */
        //  1352: iload           length
        //  1354: istore          11
        //  1356: iload           11
        //  1358: iconst_1       
        //  1359: iadd           
        //  1360: istore          length
        //  1362: iload           11
        //  1364: iload           c
        //  1366: castore        
        //  1367: nop            
        //  1368: nop            
        //  1369: iload           codePoint$iv
        //  1371: sipush          1023
        //  1374: iand           
        //  1375: ldc             56320
        //  1377: iadd           
        //  1378: i2c            
        //  1379: istore          c
        //  1381: iconst_0       
        //  1382: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1384: aload_3         /* chars */
        //  1385: iload           length
        //  1387: istore          11
        //  1389: iload           11
        //  1391: iconst_1       
        //  1392: iadd           
        //  1393: istore          length
        //  1395: iload           11
        //  1397: iload           c
        //  1399: castore        
        //  1400: nop            
        //  1401: goto            1429
        //  1404: ldc             65533
        //  1406: istore          c
        //  1408: iconst_0       
        //  1409: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1411: aload_3         /* chars */
        //  1412: iload           length
        //  1414: istore          11
        //  1416: iload           11
        //  1418: iconst_1       
        //  1419: iadd           
        //  1420: istore          length
        //  1422: iload           11
        //  1424: iload           c
        //  1426: castore        
        //  1427: nop            
        //  1428: nop            
        //  1429: nop            
        //  1430: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1433: astore          17
        //  1435: iload           15
        //  1437: nop            
        //  1438: iconst_1       
        //  1439: goto            2311
        //  1442: aload           $this$process4Utf8Bytes$iv$iv
        //  1444: iload           index$iv
        //  1446: iconst_2       
        //  1447: iadd           
        //  1448: baload         
        //  1449: istore          b2$iv$iv
        //  1451: iconst_0       
        //  1452: istore          $i$f$isUtf8Continuation
        //  1454: iload           b2$iv$iv
        //  1456: istore          22
        //  1458: sipush          192
        //  1461: istore          other$iv$iv$iv$iv
        //  1463: iconst_0       
        //  1464: istore          $i$f$and
        //  1466: iload           $this$and$iv$iv$iv$iv
        //  1468: iload           other$iv$iv$iv$iv
        //  1470: iand           
        //  1471: sipush          128
        //  1474: if_icmpne       1481
        //  1477: iconst_1       
        //  1478: goto            1482
        //  1481: iconst_0       
        //  1482: ifne            1606
        //  1485: ldc             65533
        //  1487: istore          14
        //  1489: istore          15
        //  1491: iconst_0       
        //  1492: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1494: iload           codePoint$iv
        //  1496: ldc             65533
        //  1498: if_icmpeq       1568
        //  1501: iload           codePoint$iv
        //  1503: bipush          10
        //  1505: iushr          
        //  1506: ldc             55232
        //  1508: iadd           
        //  1509: i2c            
        //  1510: istore          c
        //  1512: iconst_0       
        //  1513: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1515: aload_3         /* chars */
        //  1516: iload           length
        //  1518: istore          11
        //  1520: iload           11
        //  1522: iconst_1       
        //  1523: iadd           
        //  1524: istore          length
        //  1526: iload           11
        //  1528: iload           c
        //  1530: castore        
        //  1531: nop            
        //  1532: nop            
        //  1533: iload           codePoint$iv
        //  1535: sipush          1023
        //  1538: iand           
        //  1539: ldc             56320
        //  1541: iadd           
        //  1542: i2c            
        //  1543: istore          c
        //  1545: iconst_0       
        //  1546: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1548: aload_3         /* chars */
        //  1549: iload           length
        //  1551: istore          11
        //  1553: iload           11
        //  1555: iconst_1       
        //  1556: iadd           
        //  1557: istore          length
        //  1559: iload           11
        //  1561: iload           c
        //  1563: castore        
        //  1564: nop            
        //  1565: goto            1593
        //  1568: ldc             65533
        //  1570: istore          c
        //  1572: iconst_0       
        //  1573: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1575: aload_3         /* chars */
        //  1576: iload           length
        //  1578: istore          11
        //  1580: iload           11
        //  1582: iconst_1       
        //  1583: iadd           
        //  1584: istore          length
        //  1586: iload           11
        //  1588: iload           c
        //  1590: castore        
        //  1591: nop            
        //  1592: nop            
        //  1593: nop            
        //  1594: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1597: astore          17
        //  1599: iload           15
        //  1601: nop            
        //  1602: iconst_2       
        //  1603: goto            2311
        //  1606: aload           $this$process4Utf8Bytes$iv$iv
        //  1608: iload           index$iv
        //  1610: iconst_3       
        //  1611: iadd           
        //  1612: baload         
        //  1613: istore          b3$iv$iv
        //  1615: iconst_0       
        //  1616: istore          $i$f$isUtf8Continuation
        //  1618: iload           b3$iv$iv
        //  1620: istore          23
        //  1622: sipush          192
        //  1625: istore          other$iv$iv$iv$iv
        //  1627: iconst_0       
        //  1628: istore          $i$f$and
        //  1630: iload           $this$and$iv$iv$iv$iv
        //  1632: iload           other$iv$iv$iv$iv
        //  1634: iand           
        //  1635: sipush          128
        //  1638: if_icmpne       1645
        //  1641: iconst_1       
        //  1642: goto            1646
        //  1645: iconst_0       
        //  1646: ifne            1770
        //  1649: ldc             65533
        //  1651: istore          14
        //  1653: istore          15
        //  1655: iconst_0       
        //  1656: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1658: iload           codePoint$iv
        //  1660: ldc             65533
        //  1662: if_icmpeq       1732
        //  1665: iload           codePoint$iv
        //  1667: bipush          10
        //  1669: iushr          
        //  1670: ldc             55232
        //  1672: iadd           
        //  1673: i2c            
        //  1674: istore          c
        //  1676: iconst_0       
        //  1677: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1679: aload_3         /* chars */
        //  1680: iload           length
        //  1682: istore          11
        //  1684: iload           11
        //  1686: iconst_1       
        //  1687: iadd           
        //  1688: istore          length
        //  1690: iload           11
        //  1692: iload           c
        //  1694: castore        
        //  1695: nop            
        //  1696: nop            
        //  1697: iload           codePoint$iv
        //  1699: sipush          1023
        //  1702: iand           
        //  1703: ldc             56320
        //  1705: iadd           
        //  1706: i2c            
        //  1707: istore          c
        //  1709: iconst_0       
        //  1710: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1712: aload_3         /* chars */
        //  1713: iload           length
        //  1715: istore          11
        //  1717: iload           11
        //  1719: iconst_1       
        //  1720: iadd           
        //  1721: istore          length
        //  1723: iload           11
        //  1725: iload           c
        //  1727: castore        
        //  1728: nop            
        //  1729: goto            1757
        //  1732: ldc             65533
        //  1734: istore          c
        //  1736: iconst_0       
        //  1737: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1739: aload_3         /* chars */
        //  1740: iload           length
        //  1742: istore          11
        //  1744: iload           11
        //  1746: iconst_1       
        //  1747: iadd           
        //  1748: istore          length
        //  1750: iload           11
        //  1752: iload           c
        //  1754: castore        
        //  1755: nop            
        //  1756: nop            
        //  1757: nop            
        //  1758: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1761: astore          17
        //  1763: iload           15
        //  1765: nop            
        //  1766: iconst_3       
        //  1767: goto            2311
        //  1770: ldc             3678080
        //  1772: iload           b3$iv$iv
        //  1774: ixor           
        //  1775: iload           b2$iv$iv
        //  1777: bipush          6
        //  1779: ishl           
        //  1780: ixor           
        //  1781: iload           b1$iv$iv
        //  1783: bipush          12
        //  1785: ishl           
        //  1786: ixor           
        //  1787: iload           b0$iv$iv
        //  1789: bipush          18
        //  1791: ishl           
        //  1792: ixor           
        //  1793: istore          codePoint$iv$iv
        //  1795: nop            
        //  1796: iload           codePoint$iv$iv
        //  1798: ldc             1114111
        //  1800: if_icmple       1922
        //  1803: ldc             65533
        //  1805: istore          14
        //  1807: istore          15
        //  1809: iconst_0       
        //  1810: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1812: iload           codePoint$iv
        //  1814: ldc             65533
        //  1816: if_icmpeq       1886
        //  1819: iload           codePoint$iv
        //  1821: bipush          10
        //  1823: iushr          
        //  1824: ldc             55232
        //  1826: iadd           
        //  1827: i2c            
        //  1828: istore          c
        //  1830: iconst_0       
        //  1831: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1833: aload_3         /* chars */
        //  1834: iload           length
        //  1836: istore          11
        //  1838: iload           11
        //  1840: iconst_1       
        //  1841: iadd           
        //  1842: istore          length
        //  1844: iload           11
        //  1846: iload           c
        //  1848: castore        
        //  1849: nop            
        //  1850: nop            
        //  1851: iload           codePoint$iv
        //  1853: sipush          1023
        //  1856: iand           
        //  1857: ldc             56320
        //  1859: iadd           
        //  1860: i2c            
        //  1861: istore          c
        //  1863: iconst_0       
        //  1864: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1866: aload_3         /* chars */
        //  1867: iload           length
        //  1869: istore          11
        //  1871: iload           11
        //  1873: iconst_1       
        //  1874: iadd           
        //  1875: istore          length
        //  1877: iload           11
        //  1879: iload           c
        //  1881: castore        
        //  1882: nop            
        //  1883: goto            1911
        //  1886: ldc             65533
        //  1888: istore          c
        //  1890: iconst_0       
        //  1891: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1893: aload_3         /* chars */
        //  1894: iload           length
        //  1896: istore          11
        //  1898: iload           11
        //  1900: iconst_1       
        //  1901: iadd           
        //  1902: istore          length
        //  1904: iload           11
        //  1906: iload           c
        //  1908: castore        
        //  1909: nop            
        //  1910: nop            
        //  1911: nop            
        //  1912: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  1915: astore          17
        //  1917: iload           15
        //  1919: goto            2310
        //  1922: ldc             55296
        //  1924: iload           codePoint$iv$iv
        //  1926: if_icmpgt       1944
        //  1929: iload           codePoint$iv$iv
        //  1931: ldc             57344
        //  1933: if_icmpge       1940
        //  1936: iconst_1       
        //  1937: goto            1945
        //  1940: iconst_0       
        //  1941: goto            1945
        //  1944: iconst_0       
        //  1945: ifeq            2067
        //  1948: ldc             65533
        //  1950: istore          14
        //  1952: istore          15
        //  1954: iconst_0       
        //  1955: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  1957: iload           codePoint$iv
        //  1959: ldc             65533
        //  1961: if_icmpeq       2031
        //  1964: iload           codePoint$iv
        //  1966: bipush          10
        //  1968: iushr          
        //  1969: ldc             55232
        //  1971: iadd           
        //  1972: i2c            
        //  1973: istore          c
        //  1975: iconst_0       
        //  1976: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  1978: aload_3         /* chars */
        //  1979: iload           length
        //  1981: istore          11
        //  1983: iload           11
        //  1985: iconst_1       
        //  1986: iadd           
        //  1987: istore          length
        //  1989: iload           11
        //  1991: iload           c
        //  1993: castore        
        //  1994: nop            
        //  1995: nop            
        //  1996: iload           codePoint$iv
        //  1998: sipush          1023
        //  2001: iand           
        //  2002: ldc             56320
        //  2004: iadd           
        //  2005: i2c            
        //  2006: istore          c
        //  2008: iconst_0       
        //  2009: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2011: aload_3         /* chars */
        //  2012: iload           length
        //  2014: istore          11
        //  2016: iload           11
        //  2018: iconst_1       
        //  2019: iadd           
        //  2020: istore          length
        //  2022: iload           11
        //  2024: iload           c
        //  2026: castore        
        //  2027: nop            
        //  2028: goto            2056
        //  2031: ldc             65533
        //  2033: istore          c
        //  2035: iconst_0       
        //  2036: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2038: aload_3         /* chars */
        //  2039: iload           length
        //  2041: istore          11
        //  2043: iload           11
        //  2045: iconst_1       
        //  2046: iadd           
        //  2047: istore          length
        //  2049: iload           11
        //  2051: iload           c
        //  2053: castore        
        //  2054: nop            
        //  2055: nop            
        //  2056: nop            
        //  2057: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2060: astore          17
        //  2062: iload           15
        //  2064: goto            2310
        //  2067: iload           codePoint$iv$iv
        //  2069: ldc             65536
        //  2071: if_icmpge       2193
        //  2074: ldc             65533
        //  2076: istore          14
        //  2078: istore          15
        //  2080: iconst_0       
        //  2081: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  2083: iload           codePoint$iv
        //  2085: ldc             65533
        //  2087: if_icmpeq       2157
        //  2090: iload           codePoint$iv
        //  2092: bipush          10
        //  2094: iushr          
        //  2095: ldc             55232
        //  2097: iadd           
        //  2098: i2c            
        //  2099: istore          c
        //  2101: iconst_0       
        //  2102: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2104: aload_3         /* chars */
        //  2105: iload           length
        //  2107: istore          11
        //  2109: iload           11
        //  2111: iconst_1       
        //  2112: iadd           
        //  2113: istore          length
        //  2115: iload           11
        //  2117: iload           c
        //  2119: castore        
        //  2120: nop            
        //  2121: nop            
        //  2122: iload           codePoint$iv
        //  2124: sipush          1023
        //  2127: iand           
        //  2128: ldc             56320
        //  2130: iadd           
        //  2131: i2c            
        //  2132: istore          c
        //  2134: iconst_0       
        //  2135: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2137: aload_3         /* chars */
        //  2138: iload           length
        //  2140: istore          11
        //  2142: iload           11
        //  2144: iconst_1       
        //  2145: iadd           
        //  2146: istore          length
        //  2148: iload           11
        //  2150: iload           c
        //  2152: castore        
        //  2153: nop            
        //  2154: goto            2182
        //  2157: ldc             65533
        //  2159: istore          c
        //  2161: iconst_0       
        //  2162: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2164: aload_3         /* chars */
        //  2165: iload           length
        //  2167: istore          11
        //  2169: iload           11
        //  2171: iconst_1       
        //  2172: iadd           
        //  2173: istore          length
        //  2175: iload           11
        //  2177: iload           c
        //  2179: castore        
        //  2180: nop            
        //  2181: nop            
        //  2182: nop            
        //  2183: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2186: astore          17
        //  2188: iload           15
        //  2190: goto            2310
        //  2193: iload           codePoint$iv$iv
        //  2195: istore          14
        //  2197: istore          15
        //  2199: iconst_0       
        //  2200: istore          $i$a$-process4Utf8Bytes-Utf8$processUtf16Chars$3$iv
        //  2202: iload           codePoint$iv
        //  2204: ldc             65533
        //  2206: if_icmpeq       2276
        //  2209: iload           codePoint$iv
        //  2211: bipush          10
        //  2213: iushr          
        //  2214: ldc             55232
        //  2216: iadd           
        //  2217: i2c            
        //  2218: istore          c
        //  2220: iconst_0       
        //  2221: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2223: aload_3         /* chars */
        //  2224: iload           length
        //  2226: istore          11
        //  2228: iload           11
        //  2230: iconst_1       
        //  2231: iadd           
        //  2232: istore          length
        //  2234: iload           11
        //  2236: iload           c
        //  2238: castore        
        //  2239: nop            
        //  2240: nop            
        //  2241: iload           codePoint$iv
        //  2243: sipush          1023
        //  2246: iand           
        //  2247: ldc             56320
        //  2249: iadd           
        //  2250: i2c            
        //  2251: istore          c
        //  2253: iconst_0       
        //  2254: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2256: aload_3         /* chars */
        //  2257: iload           length
        //  2259: istore          11
        //  2261: iload           11
        //  2263: iconst_1       
        //  2264: iadd           
        //  2265: istore          length
        //  2267: iload           11
        //  2269: iload           c
        //  2271: castore        
        //  2272: nop            
        //  2273: goto            2301
        //  2276: ldc             65533
        //  2278: istore          c
        //  2280: iconst_0       
        //  2281: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2283: aload_3         /* chars */
        //  2284: iload           length
        //  2286: istore          11
        //  2288: iload           11
        //  2290: iconst_1       
        //  2291: iadd           
        //  2292: istore          length
        //  2294: iload           11
        //  2296: iload           c
        //  2298: castore        
        //  2299: nop            
        //  2300: nop            
        //  2301: nop            
        //  2302: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //  2305: astore          17
        //  2307: iload           15
        //  2309: nop            
        //  2310: iconst_4       
        //  2311: iadd           
        //  2312: istore          index$iv
        //  2314: goto            85
        //  2317: ldc             65533
        //  2319: istore          c
        //  2321: iconst_0       
        //  2322: istore          $i$a$-processUtf16Chars-_Utf8Kt$commonToUtf8String$1
        //  2324: aload_3         /* chars */
        //  2325: iload           length
        //  2327: istore          11
        //  2329: iload           11
        //  2331: iconst_1       
        //  2332: iadd           
        //  2333: istore          length
        //  2335: iload           11
        //  2337: iload           c
        //  2339: castore        
        //  2340: nop            
        //  2341: nop            
        //  2342: iload           index$iv
        //  2344: iinc            index$iv, 1
        //  2347: pop            
        //  2348: goto            85
        //  2351: nop            
        //  2352: aload_3         /* chars */
        //  2353: iconst_0       
        //  2354: iload           length
        //  2356: invokestatic    kotlin/text/StringsKt.concatToString:([CII)Ljava/lang/String;
        //  2359: areturn        
        //    StackMapTable: 00 4C 15 2D FF 00 11 00 08 07 00 47 01 01 07 00 49 01 07 00 47 01 01 00 00 FF 00 32 00 0C 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 00 00 F8 00 2F FF 00 53 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 01 01 FF 00 2D 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 71 01 F7 00 43 01 FF 00 2A 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 00 02 01 01 FF 00 05 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 01 01 01 00 00 FF 00 7E 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 01 01 FF 00 00 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 02 01 01 FF 00 02 00 12 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 00 01 01 FF 00 03 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 01 01 FF 00 03 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 01 01 FF 00 2D 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 71 01 FF 00 26 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 71 01 F7 00 48 01 51 01 43 01 FF 00 00 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 6F 01 FF 00 2A 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 00 02 01 01 FF 00 05 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 01 01 01 00 00 FF 00 77 00 11 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 00 FF 00 18 00 11 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 00 FF 00 37 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 01 01 FF 00 00 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 02 01 01 FF 00 02 00 12 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 00 01 01 FF 00 03 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 01 01 6E 01 FF 00 00 00 17 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 00 02 01 01 42 01 43 01 FF 00 03 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 01 01 FF 00 2D 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 00 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 02 01 01 FF 00 55 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 00 00 FF 00 18 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 00 00 FF 00 0C 00 18 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 00 01 01 FF 00 26 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 02 01 01 FF 00 55 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 00 00 FF 00 18 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 00 00 FF 00 0C 00 19 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 00 01 01 FF 00 26 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 55 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 18 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 0C 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 73 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 18 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 0A 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 51 01 43 01 FF 00 00 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 02 01 01 FF 00 55 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 18 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 0A 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 59 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 18 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 0A 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 00 00 00 01 01 01 01 01 01 01 01 00 01 01 FF 00 52 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 18 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 00 01 01 01 01 01 01 01 01 00 00 FF 00 08 00 1A 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 01 01 01 01 01 01 01 01 00 01 01 FF 00 00 00 12 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 01 01 01 07 00 47 01 01 01 01 07 00 4C 00 02 01 01 FF 00 05 00 0F 07 00 47 01 01 07 00 49 01 07 00 47 01 01 01 00 00 00 01 01 01 00 00 FF 00 21 00 08 07 00 47 01 01 07 00 49 01 07 00 47 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull final String $this$commonAsUtf8ToByteArray) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_4       
        //     7: aload_0         /* $this$commonAsUtf8ToByteArray */
        //     8: invokevirtual   java/lang/String.length:()I
        //    11: imul           
        //    12: newarray        B
        //    14: astore_1        /* bytes */
        //    15: iconst_0       
        //    16: istore_2        /* index */
        //    17: aload_0         /* $this$commonAsUtf8ToByteArray */
        //    18: invokevirtual   java/lang/String.length:()I
        //    21: istore_3       
        //    22: iload_2         /* index */
        //    23: iload_3        
        //    24: if_icmpge       676
        //    27: aload_0         /* $this$commonAsUtf8ToByteArray */
        //    28: iload_2         /* index */
        //    29: invokevirtual   java/lang/String.charAt:(I)C
        //    32: istore          b0
        //    34: iload           b0
        //    36: sipush          128
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //    42: iflt            664
        //    45: iconst_0       
        //    46: istore          size
        //    48: iload_2         /* index */
        //    49: istore          size
        //    51: aload_0         /* $this$commonAsUtf8ToByteArray */
        //    52: astore          6
        //    54: aload_0         /* $this$commonAsUtf8ToByteArray */
        //    55: invokevirtual   java/lang/String.length:()I
        //    58: istore          endIndex$iv
        //    60: iconst_0       
        //    61: istore          $i$f$processUtf8Bytes
        //    63: iload_2         /* index */
        //    64: istore          index$iv
        //    66: iload           index$iv
        //    68: iload           endIndex$iv
        //    70: if_icmpge       650
        //    73: aload           $this$processUtf8Bytes$iv
        //    75: iload           index$iv
        //    77: invokevirtual   java/lang/String.charAt:(I)C
        //    80: istore          c$iv
        //    82: nop            
        //    83: iload           c$iv
        //    85: sipush          128
        //    88: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //    91: ifge            182
        //    94: iload           c$iv
        //    96: i2b            
        //    97: istore          c
        //    99: iconst_0       
        //   100: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   102: aload_1         /* bytes */
        //   103: iload           size
        //   105: istore          13
        //   107: iload           13
        //   109: iconst_1       
        //   110: iadd           
        //   111: istore          size
        //   113: iload           13
        //   115: iload           c
        //   117: bastore        
        //   118: nop            
        //   119: nop            
        //   120: iinc            index$iv, 1
        //   123: iload           index$iv
        //   125: iload           endIndex$iv
        //   127: if_icmpge       66
        //   130: aload           $this$processUtf8Bytes$iv
        //   132: iload           index$iv
        //   134: invokevirtual   java/lang/String.charAt:(I)C
        //   137: sipush          128
        //   140: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   143: ifge            66
        //   146: aload           $this$processUtf8Bytes$iv
        //   148: iload           index$iv
        //   150: iinc            index$iv, 1
        //   153: invokevirtual   java/lang/String.charAt:(I)C
        //   156: i2b            
        //   157: istore          c
        //   159: iconst_0       
        //   160: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   162: aload_1         /* bytes */
        //   163: iload           size
        //   165: istore          13
        //   167: iload           13
        //   169: iconst_1       
        //   170: iadd           
        //   171: istore          size
        //   173: iload           13
        //   175: iload           c
        //   177: bastore        
        //   178: nop            
        //   179: goto            123
        //   182: iload           c$iv
        //   184: sipush          2048
        //   187: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   190: ifge            265
        //   193: iload           c$iv
        //   195: bipush          6
        //   197: ishr           
        //   198: sipush          192
        //   201: ior            
        //   202: i2b            
        //   203: istore          c
        //   205: iconst_0       
        //   206: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   208: aload_1         /* bytes */
        //   209: iload           size
        //   211: istore          13
        //   213: iload           13
        //   215: iconst_1       
        //   216: iadd           
        //   217: istore          size
        //   219: iload           13
        //   221: iload           c
        //   223: bastore        
        //   224: nop            
        //   225: nop            
        //   226: iload           c$iv
        //   228: bipush          63
        //   230: iand           
        //   231: sipush          128
        //   234: ior            
        //   235: i2b            
        //   236: istore          c
        //   238: iconst_0       
        //   239: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   241: aload_1         /* bytes */
        //   242: iload           size
        //   244: istore          13
        //   246: iload           13
        //   248: iconst_1       
        //   249: iadd           
        //   250: istore          size
        //   252: iload           13
        //   254: iload           c
        //   256: bastore        
        //   257: nop            
        //   258: nop            
        //   259: iinc            index$iv, 1
        //   262: goto            66
        //   265: ldc             55296
        //   267: iload           c$iv
        //   269: if_icmpgt       287
        //   272: iload           c$iv
        //   274: ldc             57344
        //   276: if_icmpge       283
        //   279: iconst_1       
        //   280: goto            288
        //   283: iconst_0       
        //   284: goto            288
        //   287: iconst_0       
        //   288: ifne            399
        //   291: iload           c$iv
        //   293: bipush          12
        //   295: ishr           
        //   296: sipush          224
        //   299: ior            
        //   300: i2b            
        //   301: istore          c
        //   303: iconst_0       
        //   304: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   306: aload_1         /* bytes */
        //   307: iload           size
        //   309: istore          13
        //   311: iload           13
        //   313: iconst_1       
        //   314: iadd           
        //   315: istore          size
        //   317: iload           13
        //   319: iload           c
        //   321: bastore        
        //   322: nop            
        //   323: nop            
        //   324: iload           c$iv
        //   326: bipush          6
        //   328: ishr           
        //   329: bipush          63
        //   331: iand           
        //   332: sipush          128
        //   335: ior            
        //   336: i2b            
        //   337: istore          c
        //   339: iconst_0       
        //   340: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   342: aload_1         /* bytes */
        //   343: iload           size
        //   345: istore          13
        //   347: iload           13
        //   349: iconst_1       
        //   350: iadd           
        //   351: istore          size
        //   353: iload           13
        //   355: iload           c
        //   357: bastore        
        //   358: nop            
        //   359: nop            
        //   360: iload           c$iv
        //   362: bipush          63
        //   364: iand           
        //   365: sipush          128
        //   368: ior            
        //   369: i2b            
        //   370: istore          c
        //   372: iconst_0       
        //   373: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   375: aload_1         /* bytes */
        //   376: iload           size
        //   378: istore          13
        //   380: iload           13
        //   382: iconst_1       
        //   383: iadd           
        //   384: istore          size
        //   386: iload           13
        //   388: iload           c
        //   390: bastore        
        //   391: nop            
        //   392: nop            
        //   393: iinc            index$iv, 1
        //   396: goto            66
        //   399: iload           c$iv
        //   401: ldc             56319
        //   403: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   406: ifgt            455
        //   409: iload           endIndex$iv
        //   411: iload           index$iv
        //   413: iconst_1       
        //   414: iadd           
        //   415: if_icmple       455
        //   418: aload           $this$processUtf8Bytes$iv
        //   420: iload           index$iv
        //   422: iconst_1       
        //   423: iadd           
        //   424: invokevirtual   java/lang/String.charAt:(I)C
        //   427: istore          11
        //   429: ldc             56320
        //   431: iload           11
        //   433: if_icmpgt       451
        //   436: iload           11
        //   438: ldc             57344
        //   440: if_icmpge       447
        //   443: iconst_1       
        //   444: goto            452
        //   447: iconst_0       
        //   448: goto            452
        //   451: iconst_0       
        //   452: ifne            486
        //   455: bipush          63
        //   457: istore          c
        //   459: iconst_0       
        //   460: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   462: aload_1         /* bytes */
        //   463: iload           size
        //   465: istore          14
        //   467: iload           14
        //   469: iconst_1       
        //   470: iadd           
        //   471: istore          size
        //   473: iload           14
        //   475: iload           c
        //   477: bastore        
        //   478: nop            
        //   479: nop            
        //   480: iinc            index$iv, 1
        //   483: goto            66
        //   486: iload           c$iv
        //   488: bipush          10
        //   490: ishl           
        //   491: aload           $this$processUtf8Bytes$iv
        //   493: iload           index$iv
        //   495: iconst_1       
        //   496: iadd           
        //   497: invokevirtual   java/lang/String.charAt:(I)C
        //   500: iadd           
        //   501: ldc             -56613888
        //   503: iadd           
        //   504: istore          codePoint$iv
        //   506: iload           codePoint$iv
        //   508: bipush          18
        //   510: ishr           
        //   511: sipush          240
        //   514: ior            
        //   515: i2b            
        //   516: istore          c
        //   518: iconst_0       
        //   519: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   521: aload_1         /* bytes */
        //   522: iload           size
        //   524: istore          14
        //   526: iload           14
        //   528: iconst_1       
        //   529: iadd           
        //   530: istore          size
        //   532: iload           14
        //   534: iload           c
        //   536: bastore        
        //   537: nop            
        //   538: nop            
        //   539: iload           codePoint$iv
        //   541: bipush          12
        //   543: ishr           
        //   544: bipush          63
        //   546: iand           
        //   547: sipush          128
        //   550: ior            
        //   551: i2b            
        //   552: istore          c
        //   554: iconst_0       
        //   555: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   557: aload_1         /* bytes */
        //   558: iload           size
        //   560: istore          14
        //   562: iload           14
        //   564: iconst_1       
        //   565: iadd           
        //   566: istore          size
        //   568: iload           14
        //   570: iload           c
        //   572: bastore        
        //   573: nop            
        //   574: nop            
        //   575: iload           codePoint$iv
        //   577: bipush          6
        //   579: ishr           
        //   580: bipush          63
        //   582: iand           
        //   583: sipush          128
        //   586: ior            
        //   587: i2b            
        //   588: istore          c
        //   590: iconst_0       
        //   591: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   593: aload_1         /* bytes */
        //   594: iload           size
        //   596: istore          14
        //   598: iload           14
        //   600: iconst_1       
        //   601: iadd           
        //   602: istore          size
        //   604: iload           14
        //   606: iload           c
        //   608: bastore        
        //   609: nop            
        //   610: nop            
        //   611: iload           codePoint$iv
        //   613: bipush          63
        //   615: iand           
        //   616: sipush          128
        //   619: ior            
        //   620: i2b            
        //   621: istore          c
        //   623: iconst_0       
        //   624: istore          $i$a$-processUtf8Bytes-_Utf8Kt$commonAsUtf8ToByteArray$1
        //   626: aload_1         /* bytes */
        //   627: iload           size
        //   629: istore          14
        //   631: iload           14
        //   633: iconst_1       
        //   634: iadd           
        //   635: istore          size
        //   637: iload           14
        //   639: iload           c
        //   641: bastore        
        //   642: nop            
        //   643: iinc            index$iv, 2
        //   646: nop            
        //   647: goto            66
        //   650: nop            
        //   651: aload_1         /* bytes */
        //   652: iload           size
        //   654: invokestatic    java/util/Arrays.copyOf:([BI)[B
        //   657: dup            
        //   658: ldc             "copyOf(this, newSize)"
        //   660: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   663: areturn        
        //   664: aload_1         /* bytes */
        //   665: iload_2         /* index */
        //   666: iload           b0
        //   668: i2b            
        //   669: bastore        
        //   670: iinc            index, 1
        //   673: goto            22
        //   676: aload_1         /* bytes */
        //   677: aload_0         /* $this$commonAsUtf8ToByteArray */
        //   678: invokevirtual   java/lang/String.length:()I
        //   681: invokestatic    java/util/Arrays.copyOf:([BI)[B
        //   684: dup            
        //   685: ldc             "copyOf(this, newSize)"
        //   687: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   690: areturn        
        //    StackMapTable: 00 11 FE 00 16 07 00 47 01 01 FF 00 2B 00 0A 07 00 89 07 00 47 01 01 01 01 07 00 89 01 01 01 00 00 FF 00 38 00 0E 07 00 89 07 00 47 01 01 01 01 07 00 89 01 01 01 01 01 01 01 00 00 F8 00 3A FB 00 52 11 03 40 01 FB 00 6E FC 00 2F 01 03 40 01 FA 00 02 FC 00 1E 01 F9 00 A3 FF 00 0D 00 05 07 00 89 07 00 47 01 01 01 00 00 FA 00 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
