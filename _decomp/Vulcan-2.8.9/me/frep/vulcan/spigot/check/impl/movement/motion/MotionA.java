// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'A', complexType = "Constant", description = "Repeated vertical motions.")
public class MotionA extends AbstractCheck
{
    private static final String b;
    
    public MotionA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          73208193498323
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_a:()[Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            792
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: ifnonnull       147
        //   110: ifne            792
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: aload           13
        //   123: ifnonnull       151
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_n:([Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifne            792
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   168: dstore          14
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   174: iconst_0       
        //   175: anewarray       Ljava/lang/Object;
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   188: dstore          16
        //   190: dload           14
        //   192: ldc2_w          0.11760000228882461
        //   195: dsub           
        //   196: invokestatic    java/lang/Math.abs:(D)D
        //   199: ldc2_w          0.001
        //   202: dcmpg          
        //   203: aload           13
        //   205: ifnonnull       219
        //   208: ifgt            222
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: iconst_1       
        //   219: goto            223
        //   222: iconst_0       
        //   223: istore          18
        //   225: iload           18
        //   227: aload           13
        //   229: lload_2        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            269
        //   235: ifnonnull       267
        //   238: ifeq            249
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: return         
        //   249: aload_0        
        //   250: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   253: iconst_0       
        //   254: anewarray       Ljava/lang/Object;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   260: iconst_0       
        //   261: anewarray       Ljava/lang/Object;
        //   264: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:([Ljava/lang/Object;)I
        //   267: aload           13
        //   269: ifnonnull       292
        //   272: bipush          20
        //   274: if_icmpge       295
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: iconst_1       
        //   285: goto            292
        //   288: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: goto            296
        //   295: iconst_0       
        //   296: istore          19
        //   298: aload_0        
        //   299: bipush          32
        //   301: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   304: dup            
        //   305: iconst_0       
        //   306: getstatic       me/frep/vulcan/spigot/Vulcan_D.HALF_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   309: aastore        
        //   310: dup            
        //   311: iconst_1       
        //   312: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   315: aastore        
        //   316: dup            
        //   317: iconst_2       
        //   318: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   321: aastore        
        //   322: dup            
        //   323: iconst_3       
        //   324: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   327: aastore        
        //   328: dup            
        //   329: iconst_4       
        //   330: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   333: aastore        
        //   334: dup            
        //   335: iconst_5       
        //   336: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   339: aastore        
        //   340: dup            
        //   341: bipush          6
        //   343: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   346: aastore        
        //   347: dup            
        //   348: bipush          7
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: aastore        
        //   354: dup            
        //   355: bipush          8
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: aastore        
        //   361: dup            
        //   362: bipush          9
        //   364: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   367: aastore        
        //   368: dup            
        //   369: bipush          10
        //   371: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   374: aastore        
        //   375: dup            
        //   376: bipush          11
        //   378: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   381: aastore        
        //   382: dup            
        //   383: bipush          12
        //   385: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   388: aastore        
        //   389: dup            
        //   390: bipush          13
        //   392: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   395: aastore        
        //   396: dup            
        //   397: bipush          14
        //   399: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   402: aastore        
        //   403: dup            
        //   404: bipush          15
        //   406: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   409: aastore        
        //   410: dup            
        //   411: bipush          16
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   416: aastore        
        //   417: dup            
        //   418: bipush          17
        //   420: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   423: aastore        
        //   424: dup            
        //   425: bipush          18
        //   427: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   430: aastore        
        //   431: dup            
        //   432: bipush          19
        //   434: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   437: aastore        
        //   438: dup            
        //   439: bipush          20
        //   441: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   444: aastore        
        //   445: dup            
        //   446: bipush          21
        //   448: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   451: aastore        
        //   452: dup            
        //   453: bipush          22
        //   455: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   458: aastore        
        //   459: dup            
        //   460: bipush          23
        //   462: getstatic       me/frep/vulcan/spigot/Vulcan_D.LENIENT_SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   465: aastore        
        //   466: dup            
        //   467: bipush          24
        //   469: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   472: aastore        
        //   473: dup            
        //   474: bipush          25
        //   476: getstatic       me/frep/vulcan/spigot/Vulcan_D.KELP:Lme/frep/vulcan/spigot/Vulcan_D;
        //   479: aastore        
        //   480: dup            
        //   481: bipush          26
        //   483: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   486: aastore        
        //   487: dup            
        //   488: bipush          27
        //   490: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   493: aastore        
        //   494: dup            
        //   495: bipush          28
        //   497: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   500: aastore        
        //   501: dup            
        //   502: bipush          29
        //   504: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   507: aastore        
        //   508: dup            
        //   509: bipush          30
        //   511: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   514: aastore        
        //   515: dup            
        //   516: bipush          31
        //   518: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAKE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   521: aastore        
        //   522: lload           9
        //   524: iconst_2       
        //   525: anewarray       Ljava/lang/Object;
        //   528: dup_x2         
        //   529: dup_x2         
        //   530: pop            
        //   531: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   534: iconst_1       
        //   535: swap           
        //   536: aastore        
        //   537: dup_x1         
        //   538: swap           
        //   539: iconst_0       
        //   540: swap           
        //   541: aastore        
        //   542: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_H:([Ljava/lang/Object;)Z
        //   545: istore          20
        //   547: dload           14
        //   549: dconst_0       
        //   550: dcmpl          
        //   551: aload           13
        //   553: lload_2        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            586
        //   559: ifnonnull       584
        //   562: ifle            603
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: dload           14
        //   574: dload           16
        //   576: dcmpl          
        //   577: goto            584
        //   580: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   583: athrow         
        //   584: aload           13
        //   586: ifnonnull       600
        //   589: ifne            603
        //   592: goto            599
        //   595: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   598: athrow         
        //   599: iconst_1       
        //   600: goto            604
        //   603: iconst_0       
        //   604: istore          21
        //   606: iload           21
        //   608: aload           13
        //   610: lload_2        
        //   611: lconst_0       
        //   612: lcmp           
        //   613: iflt            633
        //   616: ifnonnull       631
        //   619: ifeq            777
        //   622: goto            629
        //   625: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   628: athrow         
        //   629: iload           20
        //   631: aload           13
        //   633: lload_2        
        //   634: lconst_0       
        //   635: lcmp           
        //   636: iflt            656
        //   639: ifnonnull       654
        //   642: ifne            777
        //   645: goto            652
        //   648: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   651: athrow         
        //   652: iload           19
        //   654: aload           13
        //   656: ifnonnull       718
        //   659: ifne            777
        //   662: goto            669
        //   665: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   668: athrow         
        //   669: aload_0        
        //   670: aload           13
        //   672: lload_2        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: ifle            763
        //   678: ifnonnull       722
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: lload           11
        //   690: iconst_1       
        //   691: anewarray       Ljava/lang/Object;
        //   694: dup_x2         
        //   695: dup_x2         
        //   696: pop            
        //   697: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   700: iconst_0       
        //   701: swap           
        //   702: aastore        
        //   703: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_p:([Ljava/lang/Object;)D
        //   706: aload_0        
        //   707: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_A:D
        //   710: dcmpl          
        //   711: goto            718
        //   714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   717: athrow         
        //   718: ifle            792
        //   721: aload_0        
        //   722: new             Ljava/lang/StringBuilder;
        //   725: dup            
        //   726: invokespecial   java/lang/StringBuilder.<init>:()V
        //   729: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.b:Ljava/lang/String;
        //   732: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   735: dload           14
        //   737: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   740: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   743: lload           5
        //   745: iconst_2       
        //   746: anewarray       Ljava/lang/Object;
        //   749: dup_x2         
        //   750: dup_x2         
        //   751: pop            
        //   752: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   755: iconst_1       
        //   756: swap           
        //   757: aastore        
        //   758: dup_x1         
        //   759: swap           
        //   760: iconst_0       
        //   761: swap           
        //   762: aastore        
        //   763: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_s:([Ljava/lang/Object;)V
        //   766: lload_2        
        //   767: lconst_0       
        //   768: lcmp           
        //   769: iflt            785
        //   772: aload           13
        //   774: ifnull          792
        //   777: aload_0        
        //   778: iconst_0       
        //   779: anewarray       Ljava/lang/Object;
        //   782: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.Vulcan_f:([Ljava/lang/Object;)V
        //   785: goto            792
        //   788: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   791: athrow         
        //   792: return         
        //    StackMapTable: 00 39 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 3E 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 00 01 07 00 18 03 40 01 02 40 01 FF 00 14 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 00 01 07 00 18 03 00 51 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 00 02 01 07 00 3C 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 01 0F 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    113    116    120    Ljava/lang/RuntimeException;
        //  110    126    129    133    Ljava/lang/RuntimeException;
        //  120    140    143    147    Ljava/lang/RuntimeException;
        //  190    211    214    218    Ljava/lang/RuntimeException;
        //  225    241    244    248    Ljava/lang/RuntimeException;
        //  267    277    280    284    Ljava/lang/RuntimeException;
        //  272    285    288    292    Ljava/lang/RuntimeException;
        //  547    565    568    572    Ljava/lang/RuntimeException;
        //  562    577    580    584    Ljava/lang/RuntimeException;
        //  584    592    595    599    Ljava/lang/RuntimeException;
        //  606    622    625    629    Ljava/lang/RuntimeException;
        //  631    645    648    652    Ljava/lang/RuntimeException;
        //  654    662    665    669    Ljava/lang/RuntimeException;
        //  659    681    684    688    Ljava/lang/RuntimeException;
        //  669    711    714    718    Ljava/lang/RuntimeException;
        //  722    785    788    792    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0120:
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 81);
        final char[] charArray = "gDd\n\u0012Z6".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 82;
                        case 1 -> 112;
                        case 2 -> 89;
                        case 3 -> 47;
                        case 4 -> 34;
                        case 5 -> 82;
                        default -> 90;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
