// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Random;

public class Vulcan_Qm
{
    private static final Random Vulcan_A;
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_S(final Object[] array) {
        return Vulcan_O(new Object[] { new Integer((int)array[1]), new Boolean(false), new Long(Vulcan_Qm.a ^ (long)array[0] ^ 0x5F26F4D25C70L), new Boolean(false) });
    }
    
    public static String Vulcan_w(final Object[] array) {
        return Vulcan_N(new Object[] { new Integer((int)array[1]), new Integer(32), new Long(Vulcan_Qm.a ^ (long)array[0] ^ 0x77FD0BE2414L), new Integer(127), new Boolean(false), new Boolean(false) });
    }
    
    public static String Vulcan_K(final Object[] array) {
        return Vulcan_O(new Object[] { new Integer((int)array[0]), new Boolean(true), new Long(Vulcan_Qm.a ^ (long)array[1] ^ 0x570670361D80L), new Boolean(false) });
    }
    
    public static String Vulcan_i(final Object[] array) {
        return Vulcan_O(new Object[] { new Integer((int)array[1]), new Boolean(true), new Long(Vulcan_Qm.a ^ (long)array[0] ^ 0xF52E7275970L), new Boolean(true) });
    }
    
    public static String Vulcan_h(final Object[] array) {
        return Vulcan_O(new Object[] { new Integer((int)array[1]), new Boolean(false), new Long(Vulcan_Qm.a ^ (long)array[0] ^ 0x4DBB2D51D300L), new Boolean(true) });
    }
    
    public static String Vulcan_O(final Object[] array) {
        return Vulcan_N(new Object[] { new Integer((int)array[0]), new Integer(0), new Long(Vulcan_Qm.a ^ (long)array[2] ^ 0x27D273594863L), new Integer(0), new Boolean((boolean)array[1]), new Boolean((boolean)array[3]) });
    }
    
    public static String Vulcan_N(final Object[] array) {
        return Vulcan_u(new Object[] { new Integer((int)array[0]), new Integer((int)array[1]), new Integer((int)array[3]), new Boolean((boolean)array[4]), new Boolean((boolean)array[5]), new Long(Vulcan_Qm.a ^ (long)array[2] ^ 0x75C178115E87L), null, Vulcan_Qm.Vulcan_A });
    }
    
    public static String Vulcan_A(final Object[] array) {
        return Vulcan_u(new Object[] { new Integer((int)array[0]), new Integer((int)array[2]), new Integer((int)array[3]), new Boolean((boolean)array[4]), new Boolean((boolean)array[5]), new Long(Vulcan_Qm.a ^ (long)array[1] ^ 0x3C35F339D175L), array[6], Vulcan_Qm.Vulcan_A });
    }
    
    public static String Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore_3       
        //    32: dup            
        //    33: iconst_3       
        //    34: aaload         
        //    35: checkcast       Ljava/lang/Boolean;
        //    38: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    41: istore          9
        //    43: dup            
        //    44: iconst_4       
        //    45: aaload         
        //    46: checkcast       Ljava/lang/Boolean;
        //    49: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    52: istore          6
        //    54: dup            
        //    55: iconst_5       
        //    56: aaload         
        //    57: checkcast       Ljava/lang/Long;
        //    60: invokevirtual   java/lang/Long.longValue:()J
        //    63: lstore          7
        //    65: dup            
        //    66: bipush          6
        //    68: aaload         
        //    69: checkcast       [C
        //    72: astore          5
        //    74: dup            
        //    75: bipush          7
        //    77: aaload         
        //    78: checkcast       Ljava/util/Random;
        //    81: astore_1       
        //    82: pop            
        //    83: getstatic       ac/vulcan/anticheat/Vulcan_Qm.a:J
        //    86: lload           7
        //    88: lxor           
        //    89: lstore          7
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    94: istore          10
        //    96: iload_2        
        //    97: iload           10
        //    99: ifne            120
        //   102: ifne            119
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   111: athrow         
        //   112: ldc             ""
        //   114: areturn        
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   118: athrow         
        //   119: iload_2        
        //   120: iload           10
        //   122: lload           7
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            188
        //   129: ifne            186
        //   132: ifge            184
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   141: athrow         
        //   142: new             Ljava/lang/IllegalArgumentException;
        //   145: dup            
        //   146: new             Ljava/lang/StringBuffer;
        //   149: dup            
        //   150: invokespecial   java/lang/StringBuffer.<init>:()V
        //   153: getstatic       ac/vulcan/anticheat/Vulcan_Qm.b:[Ljava/lang/String;
        //   156: iconst_1       
        //   157: aaload         
        //   158: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   161: iload_2        
        //   162: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   165: getstatic       ac/vulcan/anticheat/Vulcan_Qm.b:[Ljava/lang/String;
        //   168: iconst_0       
        //   169: aaload         
        //   170: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   173: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   176: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   179: athrow         
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: iload           4
        //   186: iload           10
        //   188: ifne            279
        //   191: ifne            278
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   200: athrow         
        //   201: iload_3        
        //   202: iload           10
        //   204: ifne            279
        //   207: goto            214
        //   210: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   213: athrow         
        //   214: ifne            278
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   223: athrow         
        //   224: bipush          123
        //   226: istore_3       
        //   227: bipush          32
        //   229: istore          4
        //   231: iload           9
        //   233: iload           10
        //   235: ifne            279
        //   238: ifne            278
        //   241: goto            248
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   247: athrow         
        //   248: iload           6
        //   250: iload           10
        //   252: ifne            279
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   261: athrow         
        //   262: ifne            278
        //   265: goto            272
        //   268: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   271: athrow         
        //   272: iconst_0       
        //   273: istore          4
        //   275: ldc             2147483647
        //   277: istore_3       
        //   278: iload_2        
        //   279: newarray        C
        //   281: astore          11
        //   283: iload_3        
        //   284: iload           4
        //   286: isub           
        //   287: istore          12
        //   289: iload_2        
        //   290: iinc            2, -1
        //   293: ifeq            915
        //   296: aload           5
        //   298: iload           10
        //   300: lload           7
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            362
        //   307: ifne            353
        //   310: ifnonnull       344
        //   313: goto            320
        //   316: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   319: athrow         
        //   320: aload_1        
        //   321: iload           12
        //   323: invokevirtual   java/util/Random.nextInt:(I)I
        //   326: iload           4
        //   328: iadd           
        //   329: i2c            
        //   330: istore          13
        //   332: iload           10
        //   334: lload           7
        //   336: lconst_0       
        //   337: lcmp           
        //   338: iflt            367
        //   341: ifeq            365
        //   344: aload           5
        //   346: goto            353
        //   349: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   352: athrow         
        //   353: aload_1        
        //   354: iload           12
        //   356: invokevirtual   java/util/Random.nextInt:(I)I
        //   359: iload           4
        //   361: iadd           
        //   362: caload         
        //   363: istore          13
        //   365: iload           9
        //   367: iload           10
        //   369: lload           7
        //   371: lconst_0       
        //   372: lcmp           
        //   373: ifle            420
        //   376: ifne            418
        //   379: ifeq            416
        //   382: goto            389
        //   385: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   388: athrow         
        //   389: iload           13
        //   391: invokestatic    java/lang/Character.isLetter:(C)Z
        //   394: iload           10
        //   396: ifne            517
        //   399: goto            406
        //   402: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   405: athrow         
        //   406: ifne            515
        //   409: goto            416
        //   412: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   415: athrow         
        //   416: iload           6
        //   418: iload           10
        //   420: lload           7
        //   422: lconst_0       
        //   423: lcmp           
        //   424: ifle            471
        //   427: ifne            469
        //   430: ifeq            467
        //   433: goto            440
        //   436: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   439: athrow         
        //   440: iload           13
        //   442: invokestatic    java/lang/Character.isDigit:(C)Z
        //   445: iload           10
        //   447: ifne            517
        //   450: goto            457
        //   453: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   456: athrow         
        //   457: ifne            515
        //   460: goto            467
        //   463: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   466: athrow         
        //   467: iload           9
        //   469: iload           10
        //   471: lload           7
        //   473: lconst_0       
        //   474: lcmp           
        //   475: iflt            495
        //   478: ifne            493
        //   481: ifne            900
        //   484: goto            491
        //   487: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   490: athrow         
        //   491: iload           6
        //   493: iload           10
        //   495: lload           7
        //   497: lconst_0       
        //   498: lcmp           
        //   499: iflt            519
        //   502: ifne            517
        //   505: ifne            900
        //   508: goto            515
        //   511: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   514: athrow         
        //   515: iload           13
        //   517: ldc             56320
        //   519: iload           10
        //   521: ifne            668
        //   524: if_icmplt       657
        //   527: goto            534
        //   530: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   533: athrow         
        //   534: iload           13
        //   536: ldc             57343
        //   538: iload           10
        //   540: lload           7
        //   542: lconst_0       
        //   543: lcmp           
        //   544: ifle            670
        //   547: ifne            668
        //   550: goto            557
        //   553: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   556: athrow         
        //   557: lload           7
        //   559: lconst_0       
        //   560: lcmp           
        //   561: iflt            661
        //   564: if_icmpgt       657
        //   567: goto            574
        //   570: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   573: athrow         
        //   574: iload_2        
        //   575: lload           7
        //   577: lconst_0       
        //   578: lcmp           
        //   579: iflt            640
        //   582: ifne            614
        //   585: goto            592
        //   588: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   591: athrow         
        //   592: iinc            2, 1
        //   595: iload           10
        //   597: lload           7
        //   599: lconst_0       
        //   600: lcmp           
        //   601: iflt            912
        //   604: ifeq            910
        //   607: goto            614
        //   610: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   613: athrow         
        //   614: aload           11
        //   616: iload_2        
        //   617: iload           13
        //   619: castore        
        //   620: iinc            2, -1
        //   623: aload           11
        //   625: iload_2        
        //   626: ldc             55296
        //   628: aload_1        
        //   629: sipush          128
        //   632: invokevirtual   java/util/Random.nextInt:(I)I
        //   635: iadd           
        //   636: i2c            
        //   637: castore        
        //   638: iload           10
        //   640: lload           7
        //   642: lconst_0       
        //   643: lcmp           
        //   644: ifle            912
        //   647: ifeq            910
        //   650: goto            657
        //   653: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   656: athrow         
        //   657: iload           13
        //   659: ldc             55296
        //   661: goto            668
        //   664: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   667: athrow         
        //   668: iload           10
        //   670: ifne            817
        //   673: if_icmplt       806
        //   676: goto            683
        //   679: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   682: athrow         
        //   683: iload           13
        //   685: ldc             56191
        //   687: iload           10
        //   689: lload           7
        //   691: lconst_0       
        //   692: lcmp           
        //   693: iflt            826
        //   696: ifne            817
        //   699: goto            706
        //   702: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   705: athrow         
        //   706: lload           7
        //   708: lconst_0       
        //   709: lcmp           
        //   710: ifle            810
        //   713: if_icmpgt       806
        //   716: goto            723
        //   719: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   722: athrow         
        //   723: iload_2        
        //   724: lload           7
        //   726: lconst_0       
        //   727: lcmp           
        //   728: ifle            789
        //   731: ifne            763
        //   734: goto            741
        //   737: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   740: athrow         
        //   741: iinc            2, 1
        //   744: iload           10
        //   746: lload           7
        //   748: lconst_0       
        //   749: lcmp           
        //   750: iflt            912
        //   753: ifeq            910
        //   756: goto            763
        //   759: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   762: athrow         
        //   763: aload           11
        //   765: iload_2        
        //   766: ldc             56320
        //   768: aload_1        
        //   769: sipush          128
        //   772: invokevirtual   java/util/Random.nextInt:(I)I
        //   775: iadd           
        //   776: i2c            
        //   777: castore        
        //   778: iinc            2, -1
        //   781: aload           11
        //   783: iload_2        
        //   784: iload           13
        //   786: castore        
        //   787: iload           10
        //   789: lload           7
        //   791: lconst_0       
        //   792: lcmp           
        //   793: iflt            912
        //   796: ifeq            910
        //   799: goto            806
        //   802: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   805: athrow         
        //   806: iload           13
        //   808: ldc             56192
        //   810: goto            817
        //   813: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   816: athrow         
        //   817: lload           7
        //   819: lconst_0       
        //   820: lcmp           
        //   821: ifle            850
        //   824: iload           10
        //   826: ifne            850
        //   829: if_icmplt       875
        //   832: goto            839
        //   835: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   838: athrow         
        //   839: iload           13
        //   841: ldc             56319
        //   843: goto            850
        //   846: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   849: athrow         
        //   850: if_icmpgt       875
        //   853: iinc            2, 1
        //   856: iload           10
        //   858: lload           7
        //   860: lconst_0       
        //   861: lcmp           
        //   862: iflt            912
        //   865: ifeq            910
        //   868: goto            875
        //   871: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   874: athrow         
        //   875: aload           11
        //   877: iload_2        
        //   878: iload           13
        //   880: castore        
        //   881: iload           10
        //   883: lload           7
        //   885: lconst_0       
        //   886: lcmp           
        //   887: ifle            912
        //   890: ifeq            910
        //   893: goto            900
        //   896: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   899: athrow         
        //   900: iinc            2, 1
        //   903: goto            910
        //   906: invokestatic    ac/vulcan/anticheat/Vulcan_Qm.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   909: athrow         
        //   910: iload           10
        //   912: ifeq            289
        //   915: lload           7
        //   917: lconst_0       
        //   918: lcmp           
        //   919: iflt            296
        //   922: new             Ljava/lang/String;
        //   925: dup            
        //   926: aload           11
        //   928: invokespecial   java/lang/String.<init>:([C)V
        //   931: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  96     105    108    112    Ljava/lang/IllegalArgumentException;
        //  102    115    115    119    Ljava/lang/IllegalArgumentException;
        //  120    135    138    142    Ljava/lang/IllegalArgumentException;
        //  132    180    180    184    Ljava/lang/IllegalArgumentException;
        //  186    194    197    201    Ljava/lang/IllegalArgumentException;
        //  191    207    210    214    Ljava/lang/IllegalArgumentException;
        //  201    217    220    224    Ljava/lang/IllegalArgumentException;
        //  231    241    244    248    Ljava/lang/IllegalArgumentException;
        //  238    255    258    262    Ljava/lang/IllegalArgumentException;
        //  248    265    268    272    Ljava/lang/IllegalArgumentException;
        //  296    313    316    320    Ljava/lang/IllegalArgumentException;
        //  332    346    349    353    Ljava/lang/IllegalArgumentException;
        //  365    382    385    389    Ljava/lang/IllegalArgumentException;
        //  379    399    402    406    Ljava/lang/IllegalArgumentException;
        //  389    409    412    416    Ljava/lang/IllegalArgumentException;
        //  418    433    436    440    Ljava/lang/IllegalArgumentException;
        //  430    450    453    457    Ljava/lang/IllegalArgumentException;
        //  440    460    463    467    Ljava/lang/IllegalArgumentException;
        //  469    484    487    491    Ljava/lang/IllegalArgumentException;
        //  493    508    511    515    Ljava/lang/IllegalArgumentException;
        //  517    527    530    534    Ljava/lang/IllegalArgumentException;
        //  524    550    553    557    Ljava/lang/IllegalArgumentException;
        //  534    567    570    574    Ljava/lang/IllegalArgumentException;
        //  557    585    588    592    Ljava/lang/IllegalArgumentException;
        //  574    607    610    614    Ljava/lang/IllegalArgumentException;
        //  592    650    653    657    Ljava/lang/IllegalArgumentException;
        //  614    661    664    668    Ljava/lang/IllegalArgumentException;
        //  668    676    679    683    Ljava/lang/IllegalArgumentException;
        //  673    699    702    706    Ljava/lang/IllegalArgumentException;
        //  683    716    719    723    Ljava/lang/IllegalArgumentException;
        //  706    734    737    741    Ljava/lang/IllegalArgumentException;
        //  723    756    759    763    Ljava/lang/IllegalArgumentException;
        //  741    799    802    806    Ljava/lang/IllegalArgumentException;
        //  763    810    813    817    Ljava/lang/IllegalArgumentException;
        //  817    832    835    839    Ljava/lang/IllegalArgumentException;
        //  829    843    846    850    Ljava/lang/IllegalArgumentException;
        //  850    868    871    875    Ljava/lang/IllegalArgumentException;
        //  853    893    896    900    Ljava/lang/IllegalArgumentException;
        //  875    903    906    910    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0201:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    public static String Vulcan_f(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = Vulcan_Qm.a ^ longValue;
        final long value = n ^ 0x1B8F961FE6F3L;
        final long n2 = n ^ 0x1FE041E54FF5L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0073: {
            String s2;
            try {
                final String vulcan_G;
                s2 = (vulcan_G = s);
                if (vulcan_P) {
                    return vulcan_G;
                }
                if (s2 == null) {
                    break Label_0073;
                }
                return Vulcan_G(new Object[] { new Long(n2), new Integer(intValue), s.toCharArray() });
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return Vulcan_u(new Object[] { new Integer(intValue), new Integer(0), new Integer(0), new Boolean(false), new Boolean(false), new Long(value), null, Vulcan_Qm.Vulcan_A });
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_G(new Object[] { new Long(n2), new Integer(intValue), s.toCharArray() });
    }
    
    public static String Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final char[] array2 = (char[])array[2];
        final long n = Vulcan_Qm.a ^ longValue ^ 0x6D9A908F0D47L;
        try {
            if (array2 == null) {
                return Vulcan_u(new Object[] { new Integer(intValue), new Integer(0), new Integer(0), new Boolean(false), new Boolean(false), new Long(n), null, Vulcan_Qm.Vulcan_A });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_u(new Object[] { new Integer(intValue), new Integer(0), new Integer(array2.length), new Boolean(false), new Boolean(false), new Long(n), array2, Vulcan_Qm.Vulcan_A });
    }
    
    static {
        a = Vulcan_a.a(-1378357794280029912L, 3665458705920211261L, null).a(179006361783626L);
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "'\u000f)&EX\btF.nHS[7H\u001fU\u0003+sLN\u000fb\u0002ztHS\u001fh\u000bzu]O\u0012i\u0001zjLS\u001cs\u000ez").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 25);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 30;
                            case 1 -> 127;
                            case 2 -> 67;
                            case 3 -> 31;
                            case 4 -> 48;
                            case 5 -> 36;
                            default -> 98;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b2;
        Vulcan_A = new Random();
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
