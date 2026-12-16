// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.encoding;

import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "base64DecodeMap", "", "getBase64DecodeMap$annotations", "()V", "base64EncodeMap", "", "base64UrlDecodeMap", "getBase64UrlDecodeMap$annotations", "base64UrlEncodeMap", "isInMimeAlphabet", "", "symbol", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nBase64.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,643:1\n13421#2,3:644\n13421#2,3:647\n*S KotlinDebug\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n*L\n580#1:644,3\n597#1:647,3\n*E\n" })
public final class Base64Kt
{
    @NotNull
    private static final byte[] base64EncodeMap;
    @NotNull
    private static final int[] base64DecodeMap;
    @NotNull
    private static final byte[] base64UrlEncodeMap;
    @NotNull
    private static final int[] base64UrlDecodeMap;
    
    @SinceKotlin(version = "1.8")
    @ExperimentalEncodingApi
    public static final boolean isInMimeAlphabet(final int symbol) {
        return 0 <= symbol && symbol < Base64Kt.base64DecodeMap.length && Base64Kt.base64DecodeMap[symbol] != -1;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: newarray        B
        //     4: astore_0       
        //     5: aload_0        
        //     6: iconst_0       
        //     7: bipush          65
        //     9: bastore        
        //    10: aload_0        
        //    11: iconst_1       
        //    12: bipush          66
        //    14: bastore        
        //    15: aload_0        
        //    16: iconst_2       
        //    17: bipush          67
        //    19: bastore        
        //    20: aload_0        
        //    21: iconst_3       
        //    22: bipush          68
        //    24: bastore        
        //    25: aload_0        
        //    26: iconst_4       
        //    27: bipush          69
        //    29: bastore        
        //    30: aload_0        
        //    31: iconst_5       
        //    32: bipush          70
        //    34: bastore        
        //    35: aload_0        
        //    36: bipush          6
        //    38: bipush          71
        //    40: bastore        
        //    41: aload_0        
        //    42: bipush          7
        //    44: bipush          72
        //    46: bastore        
        //    47: aload_0        
        //    48: bipush          8
        //    50: bipush          73
        //    52: bastore        
        //    53: aload_0        
        //    54: bipush          9
        //    56: bipush          74
        //    58: bastore        
        //    59: aload_0        
        //    60: bipush          10
        //    62: bipush          75
        //    64: bastore        
        //    65: aload_0        
        //    66: bipush          11
        //    68: bipush          76
        //    70: bastore        
        //    71: aload_0        
        //    72: bipush          12
        //    74: bipush          77
        //    76: bastore        
        //    77: aload_0        
        //    78: bipush          13
        //    80: bipush          78
        //    82: bastore        
        //    83: aload_0        
        //    84: bipush          14
        //    86: bipush          79
        //    88: bastore        
        //    89: aload_0        
        //    90: bipush          15
        //    92: bipush          80
        //    94: bastore        
        //    95: aload_0        
        //    96: bipush          16
        //    98: bipush          81
        //   100: bastore        
        //   101: aload_0        
        //   102: bipush          17
        //   104: bipush          82
        //   106: bastore        
        //   107: aload_0        
        //   108: bipush          18
        //   110: bipush          83
        //   112: bastore        
        //   113: aload_0        
        //   114: bipush          19
        //   116: bipush          84
        //   118: bastore        
        //   119: aload_0        
        //   120: bipush          20
        //   122: bipush          85
        //   124: bastore        
        //   125: aload_0        
        //   126: bipush          21
        //   128: bipush          86
        //   130: bastore        
        //   131: aload_0        
        //   132: bipush          22
        //   134: bipush          87
        //   136: bastore        
        //   137: aload_0        
        //   138: bipush          23
        //   140: bipush          88
        //   142: bastore        
        //   143: aload_0        
        //   144: bipush          24
        //   146: bipush          89
        //   148: bastore        
        //   149: aload_0        
        //   150: bipush          25
        //   152: bipush          90
        //   154: bastore        
        //   155: aload_0        
        //   156: bipush          26
        //   158: bipush          97
        //   160: bastore        
        //   161: aload_0        
        //   162: bipush          27
        //   164: bipush          98
        //   166: bastore        
        //   167: aload_0        
        //   168: bipush          28
        //   170: bipush          99
        //   172: bastore        
        //   173: aload_0        
        //   174: bipush          29
        //   176: bipush          100
        //   178: bastore        
        //   179: aload_0        
        //   180: bipush          30
        //   182: bipush          101
        //   184: bastore        
        //   185: aload_0        
        //   186: bipush          31
        //   188: bipush          102
        //   190: bastore        
        //   191: aload_0        
        //   192: bipush          32
        //   194: bipush          103
        //   196: bastore        
        //   197: aload_0        
        //   198: bipush          33
        //   200: bipush          104
        //   202: bastore        
        //   203: aload_0        
        //   204: bipush          34
        //   206: bipush          105
        //   208: bastore        
        //   209: aload_0        
        //   210: bipush          35
        //   212: bipush          106
        //   214: bastore        
        //   215: aload_0        
        //   216: bipush          36
        //   218: bipush          107
        //   220: bastore        
        //   221: aload_0        
        //   222: bipush          37
        //   224: bipush          108
        //   226: bastore        
        //   227: aload_0        
        //   228: bipush          38
        //   230: bipush          109
        //   232: bastore        
        //   233: aload_0        
        //   234: bipush          39
        //   236: bipush          110
        //   238: bastore        
        //   239: aload_0        
        //   240: bipush          40
        //   242: bipush          111
        //   244: bastore        
        //   245: aload_0        
        //   246: bipush          41
        //   248: bipush          112
        //   250: bastore        
        //   251: aload_0        
        //   252: bipush          42
        //   254: bipush          113
        //   256: bastore        
        //   257: aload_0        
        //   258: bipush          43
        //   260: bipush          114
        //   262: bastore        
        //   263: aload_0        
        //   264: bipush          44
        //   266: bipush          115
        //   268: bastore        
        //   269: aload_0        
        //   270: bipush          45
        //   272: bipush          116
        //   274: bastore        
        //   275: aload_0        
        //   276: bipush          46
        //   278: bipush          117
        //   280: bastore        
        //   281: aload_0        
        //   282: bipush          47
        //   284: bipush          118
        //   286: bastore        
        //   287: aload_0        
        //   288: bipush          48
        //   290: bipush          119
        //   292: bastore        
        //   293: aload_0        
        //   294: bipush          49
        //   296: bipush          120
        //   298: bastore        
        //   299: aload_0        
        //   300: bipush          50
        //   302: bipush          121
        //   304: bastore        
        //   305: aload_0        
        //   306: bipush          51
        //   308: bipush          122
        //   310: bastore        
        //   311: aload_0        
        //   312: bipush          52
        //   314: bipush          48
        //   316: bastore        
        //   317: aload_0        
        //   318: bipush          53
        //   320: bipush          49
        //   322: bastore        
        //   323: aload_0        
        //   324: bipush          54
        //   326: bipush          50
        //   328: bastore        
        //   329: aload_0        
        //   330: bipush          55
        //   332: bipush          51
        //   334: bastore        
        //   335: aload_0        
        //   336: bipush          56
        //   338: bipush          52
        //   340: bastore        
        //   341: aload_0        
        //   342: bipush          57
        //   344: bipush          53
        //   346: bastore        
        //   347: aload_0        
        //   348: bipush          58
        //   350: bipush          54
        //   352: bastore        
        //   353: aload_0        
        //   354: bipush          59
        //   356: bipush          55
        //   358: bastore        
        //   359: aload_0        
        //   360: bipush          60
        //   362: bipush          56
        //   364: bastore        
        //   365: aload_0        
        //   366: bipush          61
        //   368: bipush          57
        //   370: bastore        
        //   371: aload_0        
        //   372: bipush          62
        //   374: bipush          43
        //   376: bastore        
        //   377: aload_0        
        //   378: bipush          63
        //   380: bipush          47
        //   382: bastore        
        //   383: aload_0        
        //   384: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64EncodeMap:[B
        //   387: sipush          256
        //   390: newarray        I
        //   392: astore_0       
        //   393: aload_0        
        //   394: astore_1        /* $this$base64DecodeMap_u24lambda_u241 */
        //   395: iconst_0       
        //   396: istore_2        /* $i$a$-apply-Base64Kt$base64DecodeMap$1 */
        //   397: aload_1         /* $this$base64DecodeMap_u24lambda_u241 */
        //   398: iconst_m1      
        //   399: iconst_0       
        //   400: iconst_0       
        //   401: bipush          6
        //   403: aconst_null    
        //   404: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.fill$default:([IIIIILjava/lang/Object;)V
        //   407: aload_1         /* $this$base64DecodeMap_u24lambda_u241 */
        //   408: bipush          61
        //   410: bipush          -2
        //   412: iastore        
        //   413: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64EncodeMap:[B
        //   416: astore_3        /* $this$forEachIndexed$iv */
        //   417: iconst_0       
        //   418: istore          $i$f$forEachIndexed
        //   420: iconst_0       
        //   421: istore          index$iv
        //   423: iconst_0       
        //   424: istore          6
        //   426: aload_3         /* $this$forEachIndexed$iv */
        //   427: arraylength    
        //   428: istore          7
        //   430: iload           6
        //   432: iload           7
        //   434: if_icmpge       471
        //   437: aload_3         /* $this$forEachIndexed$iv */
        //   438: iload           6
        //   440: baload         
        //   441: istore          item$iv
        //   443: iload           index$iv
        //   445: iinc            index$iv, 1
        //   448: iload           item$iv
        //   450: istore          9
        //   452: istore          index
        //   454: iconst_0       
        //   455: istore          $i$a$-forEachIndexed-Base64Kt$base64DecodeMap$1$1
        //   457: aload_1         /* $this$base64DecodeMap_u24lambda_u241 */
        //   458: iload           symbol
        //   460: iload           index
        //   462: iastore        
        //   463: nop            
        //   464: nop            
        //   465: iinc            6, 1
        //   468: goto            430
        //   471: nop            
        //   472: nop            
        //   473: aload_0        
        //   474: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64DecodeMap:[I
        //   477: bipush          64
        //   479: newarray        B
        //   481: astore_0       
        //   482: aload_0        
        //   483: iconst_0       
        //   484: bipush          65
        //   486: bastore        
        //   487: aload_0        
        //   488: iconst_1       
        //   489: bipush          66
        //   491: bastore        
        //   492: aload_0        
        //   493: iconst_2       
        //   494: bipush          67
        //   496: bastore        
        //   497: aload_0        
        //   498: iconst_3       
        //   499: bipush          68
        //   501: bastore        
        //   502: aload_0        
        //   503: iconst_4       
        //   504: bipush          69
        //   506: bastore        
        //   507: aload_0        
        //   508: iconst_5       
        //   509: bipush          70
        //   511: bastore        
        //   512: aload_0        
        //   513: bipush          6
        //   515: bipush          71
        //   517: bastore        
        //   518: aload_0        
        //   519: bipush          7
        //   521: bipush          72
        //   523: bastore        
        //   524: aload_0        
        //   525: bipush          8
        //   527: bipush          73
        //   529: bastore        
        //   530: aload_0        
        //   531: bipush          9
        //   533: bipush          74
        //   535: bastore        
        //   536: aload_0        
        //   537: bipush          10
        //   539: bipush          75
        //   541: bastore        
        //   542: aload_0        
        //   543: bipush          11
        //   545: bipush          76
        //   547: bastore        
        //   548: aload_0        
        //   549: bipush          12
        //   551: bipush          77
        //   553: bastore        
        //   554: aload_0        
        //   555: bipush          13
        //   557: bipush          78
        //   559: bastore        
        //   560: aload_0        
        //   561: bipush          14
        //   563: bipush          79
        //   565: bastore        
        //   566: aload_0        
        //   567: bipush          15
        //   569: bipush          80
        //   571: bastore        
        //   572: aload_0        
        //   573: bipush          16
        //   575: bipush          81
        //   577: bastore        
        //   578: aload_0        
        //   579: bipush          17
        //   581: bipush          82
        //   583: bastore        
        //   584: aload_0        
        //   585: bipush          18
        //   587: bipush          83
        //   589: bastore        
        //   590: aload_0        
        //   591: bipush          19
        //   593: bipush          84
        //   595: bastore        
        //   596: aload_0        
        //   597: bipush          20
        //   599: bipush          85
        //   601: bastore        
        //   602: aload_0        
        //   603: bipush          21
        //   605: bipush          86
        //   607: bastore        
        //   608: aload_0        
        //   609: bipush          22
        //   611: bipush          87
        //   613: bastore        
        //   614: aload_0        
        //   615: bipush          23
        //   617: bipush          88
        //   619: bastore        
        //   620: aload_0        
        //   621: bipush          24
        //   623: bipush          89
        //   625: bastore        
        //   626: aload_0        
        //   627: bipush          25
        //   629: bipush          90
        //   631: bastore        
        //   632: aload_0        
        //   633: bipush          26
        //   635: bipush          97
        //   637: bastore        
        //   638: aload_0        
        //   639: bipush          27
        //   641: bipush          98
        //   643: bastore        
        //   644: aload_0        
        //   645: bipush          28
        //   647: bipush          99
        //   649: bastore        
        //   650: aload_0        
        //   651: bipush          29
        //   653: bipush          100
        //   655: bastore        
        //   656: aload_0        
        //   657: bipush          30
        //   659: bipush          101
        //   661: bastore        
        //   662: aload_0        
        //   663: bipush          31
        //   665: bipush          102
        //   667: bastore        
        //   668: aload_0        
        //   669: bipush          32
        //   671: bipush          103
        //   673: bastore        
        //   674: aload_0        
        //   675: bipush          33
        //   677: bipush          104
        //   679: bastore        
        //   680: aload_0        
        //   681: bipush          34
        //   683: bipush          105
        //   685: bastore        
        //   686: aload_0        
        //   687: bipush          35
        //   689: bipush          106
        //   691: bastore        
        //   692: aload_0        
        //   693: bipush          36
        //   695: bipush          107
        //   697: bastore        
        //   698: aload_0        
        //   699: bipush          37
        //   701: bipush          108
        //   703: bastore        
        //   704: aload_0        
        //   705: bipush          38
        //   707: bipush          109
        //   709: bastore        
        //   710: aload_0        
        //   711: bipush          39
        //   713: bipush          110
        //   715: bastore        
        //   716: aload_0        
        //   717: bipush          40
        //   719: bipush          111
        //   721: bastore        
        //   722: aload_0        
        //   723: bipush          41
        //   725: bipush          112
        //   727: bastore        
        //   728: aload_0        
        //   729: bipush          42
        //   731: bipush          113
        //   733: bastore        
        //   734: aload_0        
        //   735: bipush          43
        //   737: bipush          114
        //   739: bastore        
        //   740: aload_0        
        //   741: bipush          44
        //   743: bipush          115
        //   745: bastore        
        //   746: aload_0        
        //   747: bipush          45
        //   749: bipush          116
        //   751: bastore        
        //   752: aload_0        
        //   753: bipush          46
        //   755: bipush          117
        //   757: bastore        
        //   758: aload_0        
        //   759: bipush          47
        //   761: bipush          118
        //   763: bastore        
        //   764: aload_0        
        //   765: bipush          48
        //   767: bipush          119
        //   769: bastore        
        //   770: aload_0        
        //   771: bipush          49
        //   773: bipush          120
        //   775: bastore        
        //   776: aload_0        
        //   777: bipush          50
        //   779: bipush          121
        //   781: bastore        
        //   782: aload_0        
        //   783: bipush          51
        //   785: bipush          122
        //   787: bastore        
        //   788: aload_0        
        //   789: bipush          52
        //   791: bipush          48
        //   793: bastore        
        //   794: aload_0        
        //   795: bipush          53
        //   797: bipush          49
        //   799: bastore        
        //   800: aload_0        
        //   801: bipush          54
        //   803: bipush          50
        //   805: bastore        
        //   806: aload_0        
        //   807: bipush          55
        //   809: bipush          51
        //   811: bastore        
        //   812: aload_0        
        //   813: bipush          56
        //   815: bipush          52
        //   817: bastore        
        //   818: aload_0        
        //   819: bipush          57
        //   821: bipush          53
        //   823: bastore        
        //   824: aload_0        
        //   825: bipush          58
        //   827: bipush          54
        //   829: bastore        
        //   830: aload_0        
        //   831: bipush          59
        //   833: bipush          55
        //   835: bastore        
        //   836: aload_0        
        //   837: bipush          60
        //   839: bipush          56
        //   841: bastore        
        //   842: aload_0        
        //   843: bipush          61
        //   845: bipush          57
        //   847: bastore        
        //   848: aload_0        
        //   849: bipush          62
        //   851: bipush          45
        //   853: bastore        
        //   854: aload_0        
        //   855: bipush          63
        //   857: bipush          95
        //   859: bastore        
        //   860: aload_0        
        //   861: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64UrlEncodeMap:[B
        //   864: sipush          256
        //   867: newarray        I
        //   869: astore_0       
        //   870: aload_0        
        //   871: astore_1        /* $this$base64UrlDecodeMap_u24lambda_u243 */
        //   872: iconst_0       
        //   873: istore_2        /* $i$a$-apply-Base64Kt$base64UrlDecodeMap$1 */
        //   874: aload_1         /* $this$base64UrlDecodeMap_u24lambda_u243 */
        //   875: iconst_m1      
        //   876: iconst_0       
        //   877: iconst_0       
        //   878: bipush          6
        //   880: aconst_null    
        //   881: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.fill$default:([IIIIILjava/lang/Object;)V
        //   884: aload_1         /* $this$base64UrlDecodeMap_u24lambda_u243 */
        //   885: bipush          61
        //   887: bipush          -2
        //   889: iastore        
        //   890: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64UrlEncodeMap:[B
        //   893: astore_3        /* $this$forEachIndexed$iv */
        //   894: iconst_0       
        //   895: istore          $i$f$forEachIndexed
        //   897: iconst_0       
        //   898: istore          index$iv
        //   900: iconst_0       
        //   901: istore          6
        //   903: aload_3         /* $this$forEachIndexed$iv */
        //   904: arraylength    
        //   905: istore          7
        //   907: iload           6
        //   909: iload           7
        //   911: if_icmpge       948
        //   914: aload_3         /* $this$forEachIndexed$iv */
        //   915: iload           6
        //   917: baload         
        //   918: istore          item$iv
        //   920: iload           index$iv
        //   922: iinc            index$iv, 1
        //   925: iload           item$iv
        //   927: istore          9
        //   929: istore          index
        //   931: iconst_0       
        //   932: istore          $i$a$-forEachIndexed-Base64Kt$base64UrlDecodeMap$1$1
        //   934: aload_1         /* $this$base64UrlDecodeMap_u24lambda_u243 */
        //   935: iload           symbol
        //   937: iload           index
        //   939: iastore        
        //   940: nop            
        //   941: nop            
        //   942: iinc            6, 1
        //   945: goto            907
        //   948: nop            
        //   949: nop            
        //   950: aload_0        
        //   951: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64Kt.base64UrlDecodeMap:[I
        //   954: return         
        //    StackMapTable: 00 04 FF 01 AE 00 08 07 00 3E 07 00 3E 01 07 00 3F 01 01 01 01 00 00 28 FB 01 B3 28
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
