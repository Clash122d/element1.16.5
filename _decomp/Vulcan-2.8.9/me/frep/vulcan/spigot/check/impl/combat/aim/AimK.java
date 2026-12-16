// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'K', complexType = "Linear", experimental = false, description = "Not constant rotations.")
public class AimK extends AbstractCheck
{
    private static final String[] b;
    
    public AimK(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          22394429842471
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          68954236463835
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    60: istore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            124
        //    87: ifeq            981
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            136
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/Object;
        //   114: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_j:([Ljava/lang/Object;)I
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: iconst_3       
        //   125: if_icmpge       981
        //   128: aload_0        
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   153: fstore          16
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   166: iconst_0       
        //   167: anewarray       Ljava/lang/Object;
        //   170: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   173: fstore          17
        //   175: aload_0        
        //   176: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_J:([Ljava/lang/Object;)F
        //   193: fstore          18
        //   195: aload_0        
        //   196: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   199: iconst_0       
        //   200: anewarray       Ljava/lang/Object;
        //   203: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   206: iconst_0       
        //   207: anewarray       Ljava/lang/Object;
        //   210: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_L:([Ljava/lang/Object;)F
        //   213: fstore          19
        //   215: fload           16
        //   217: f2d            
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   221: dmul           
        //   222: d2l            
        //   223: fload           18
        //   225: f2d            
        //   226: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   229: dmul           
        //   230: d2l            
        //   231: lload           9
        //   233: iconst_3       
        //   234: anewarray       Ljava/lang/Object;
        //   237: dup_x2         
        //   238: dup_x2         
        //   239: pop            
        //   240: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   243: iconst_2       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   252: iconst_1       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_0       
        //   262: swap           
        //   263: aastore        
        //   264: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)J
        //   267: l2d            
        //   268: dstore          20
        //   270: fload           17
        //   272: f2d            
        //   273: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   276: dmul           
        //   277: d2l            
        //   278: fload           19
        //   280: f2d            
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   284: dmul           
        //   285: d2l            
        //   286: lload           9
        //   288: iconst_3       
        //   289: anewarray       Ljava/lang/Object;
        //   292: dup_x2         
        //   293: dup_x2         
        //   294: pop            
        //   295: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   298: iconst_2       
        //   299: swap           
        //   300: aastore        
        //   301: dup_x2         
        //   302: dup_x2         
        //   303: pop            
        //   304: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   307: iconst_1       
        //   308: swap           
        //   309: aastore        
        //   310: dup_x2         
        //   311: dup_x2         
        //   312: pop            
        //   313: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)J
        //   322: l2d            
        //   323: dstore          22
        //   325: dload           20
        //   327: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   330: ddiv           
        //   331: dstore          24
        //   333: dload           22
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   338: ddiv           
        //   339: dstore          26
        //   341: fload           16
        //   343: f2d            
        //   344: dload           24
        //   346: ddiv           
        //   347: dstore          28
        //   349: fload           17
        //   351: f2d            
        //   352: dload           26
        //   354: ddiv           
        //   355: dstore          30
        //   357: fload           18
        //   359: f2d            
        //   360: dload           24
        //   362: ddiv           
        //   363: dstore          32
        //   365: fload           19
        //   367: f2d            
        //   368: dload           26
        //   370: ddiv           
        //   371: dstore          34
        //   373: fload           16
        //   375: ldc             0.1
        //   377: fcmpl          
        //   378: iload           15
        //   380: lload_2        
        //   381: lconst_0       
        //   382: lcmp           
        //   383: iflt            413
        //   386: ifne            411
        //   389: ifle            981
        //   392: goto            399
        //   395: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   398: athrow         
        //   399: fload           17
        //   401: ldc             0.1
        //   403: fcmpl          
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: iload           15
        //   413: lload_2        
        //   414: lconst_0       
        //   415: lcmp           
        //   416: iflt            446
        //   419: ifne            444
        //   422: ifle            981
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: fload           16
        //   434: ldc             20.0
        //   436: fcmpg          
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: iload           15
        //   446: ifne            471
        //   449: ifge            981
        //   452: goto            459
        //   455: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   458: athrow         
        //   459: fload           17
        //   461: ldc             20.0
        //   463: fcmpg          
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: ifge            981
        //   474: dload           28
        //   476: dload           32
        //   478: drem           
        //   479: dstore          36
        //   481: dload           30
        //   483: dload           34
        //   485: drem           
        //   486: dstore          38
        //   488: dload           36
        //   490: invokestatic    java/lang/Math.floor:(D)D
        //   493: dload           36
        //   495: dsub           
        //   496: invokestatic    java/lang/Math.abs:(D)D
        //   499: dstore          40
        //   501: dload           38
        //   503: invokestatic    java/lang/Math.floor:(D)D
        //   506: dload           38
        //   508: dsub           
        //   509: invokestatic    java/lang/Math.abs:(D)D
        //   512: dstore          42
        //   514: dload           36
        //   516: ldc2_w          60.0
        //   519: dcmpl          
        //   520: iload           15
        //   522: lload_2        
        //   523: lconst_0       
        //   524: lcmp           
        //   525: iflt            556
        //   528: ifne            554
        //   531: ifle            573
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: dload           40
        //   543: ldc2_w          0.1
        //   546: dcmpl          
        //   547: goto            554
        //   550: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   553: athrow         
        //   554: iload           15
        //   556: ifne            570
        //   559: ifle            573
        //   562: goto            569
        //   565: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   568: athrow         
        //   569: iconst_1       
        //   570: goto            574
        //   573: iconst_0       
        //   574: istore          44
        //   576: dload           38
        //   578: ldc2_w          60.0
        //   581: dcmpl          
        //   582: iload           15
        //   584: lload_2        
        //   585: lconst_0       
        //   586: lcmp           
        //   587: ifle            618
        //   590: ifne            616
        //   593: ifle            635
        //   596: goto            603
        //   599: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   602: athrow         
        //   603: dload           42
        //   605: ldc2_w          0.1
        //   608: dcmpl          
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: iload           15
        //   618: ifne            632
        //   621: ifle            635
        //   624: goto            631
        //   627: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   630: athrow         
        //   631: iconst_1       
        //   632: goto            636
        //   635: iconst_0       
        //   636: istore          45
        //   638: aload_0        
        //   639: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   642: iconst_0       
        //   643: anewarray       Ljava/lang/Object;
        //   646: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   649: iconst_0       
        //   650: anewarray       Ljava/lang/Object;
        //   653: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        //   656: i2d            
        //   657: dstore          46
        //   659: dload           46
        //   661: ldc2_w          100.0
        //   664: dcmpg          
        //   665: iload           15
        //   667: lload_2        
        //   668: lconst_0       
        //   669: lcmp           
        //   670: ifle            701
        //   673: ifne            699
        //   676: ifge            718
        //   679: goto            686
        //   682: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   685: athrow         
        //   686: dload           46
        //   688: ldc2_w          -1.0
        //   691: dcmpl          
        //   692: goto            699
        //   695: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   698: athrow         
        //   699: iload           15
        //   701: ifne            715
        //   704: ifle            718
        //   707: goto            714
        //   710: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   713: athrow         
        //   714: iconst_1       
        //   715: goto            719
        //   718: iconst_0       
        //   719: istore          48
        //   721: aload_0        
        //   722: iconst_1       
        //   723: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   726: dup            
        //   727: iconst_0       
        //   728: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   731: aastore        
        //   732: lload           11
        //   734: iconst_2       
        //   735: anewarray       Ljava/lang/Object;
        //   738: dup_x2         
        //   739: dup_x2         
        //   740: pop            
        //   741: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   744: iconst_1       
        //   745: swap           
        //   746: aastore        
        //   747: dup_x1         
        //   748: swap           
        //   749: iconst_0       
        //   750: swap           
        //   751: aastore        
        //   752: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_H:([Ljava/lang/Object;)Z
        //   755: istore          49
        //   757: iload           44
        //   759: iload           15
        //   761: lload_2        
        //   762: lconst_0       
        //   763: lcmp           
        //   764: ifle            784
        //   767: ifne            782
        //   770: ifeq            966
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: iload           45
        //   782: iload           15
        //   784: lload_2        
        //   785: lconst_0       
        //   786: lcmp           
        //   787: ifle            807
        //   790: ifne            805
        //   793: ifeq            966
        //   796: goto            803
        //   799: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   802: athrow         
        //   803: iload           49
        //   805: iload           15
        //   807: lload_2        
        //   808: lconst_0       
        //   809: lcmp           
        //   810: ifle            830
        //   813: ifne            828
        //   816: ifne            966
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: iload           48
        //   828: iload           15
        //   830: ifne            892
        //   833: ifne            966
        //   836: goto            843
        //   839: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   842: athrow         
        //   843: aload_0        
        //   844: lload_2        
        //   845: lconst_0       
        //   846: lcmp           
        //   847: ifle            896
        //   850: iload           15
        //   852: ifne            896
        //   855: goto            862
        //   858: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   861: athrow         
        //   862: lload           13
        //   864: iconst_1       
        //   865: anewarray       Ljava/lang/Object;
        //   868: dup_x2         
        //   869: dup_x2         
        //   870: pop            
        //   871: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   874: iconst_0       
        //   875: swap           
        //   876: aastore        
        //   877: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_p:([Ljava/lang/Object;)D
        //   880: aload_0        
        //   881: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_A:D
        //   884: dcmpl          
        //   885: goto            892
        //   888: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   891: athrow         
        //   892: ifle            981
        //   895: aload_0        
        //   896: new             Ljava/lang/StringBuilder;
        //   899: dup            
        //   900: invokespecial   java/lang/StringBuilder.<init>:()V
        //   903: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimK.b:[Ljava/lang/String;
        //   906: iconst_1       
        //   907: aaload         
        //   908: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   911: fload           16
        //   913: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   916: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimK.b:[Ljava/lang/String;
        //   919: iconst_0       
        //   920: aaload         
        //   921: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   924: fload           17
        //   926: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   929: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   932: lload           5
        //   934: iconst_2       
        //   935: anewarray       Ljava/lang/Object;
        //   938: dup_x2         
        //   939: dup_x2         
        //   940: pop            
        //   941: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   944: iconst_1       
        //   945: swap           
        //   946: aastore        
        //   947: dup_x1         
        //   948: swap           
        //   949: iconst_0       
        //   950: swap           
        //   951: aastore        
        //   952: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_s:([Ljava/lang/Object;)V
        //   955: lload_2        
        //   956: lconst_0       
        //   957: lcmp           
        //   958: ifle            974
        //   961: iload           15
        //   963: ifeq            981
        //   966: aload_0        
        //   967: iconst_0       
        //   968: anewarray       Ljava/lang/Object;
        //   971: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimK.Vulcan_f:([Ljava/lang/Object;)V
        //   974: goto            981
        //   977: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   980: athrow         
        //   981: return         
        //    StackMapTable: 00 4B FF 00 5D 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 01 02 00 16 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 00 01 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 00 02 01 01 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 00 02 01 01 48 07 00 1A 03 47 07 00 1A 43 01 FF 00 41 00 1A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 1A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 18 00 1B 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 1B 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 2D 00 1D 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 1D 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 38 00 1F 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 1F 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 01 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 1F 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 01 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 1F 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 02 02 03 03 03 03 03 03 03 03 03 03 03 03 01 01 03 01 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     117    120    124    Ljava/lang/RuntimeException;
        //  124    129    132    136    Ljava/lang/RuntimeException;
        //  373    392    395    399    Ljava/lang/RuntimeException;
        //  389    404    407    411    Ljava/lang/RuntimeException;
        //  411    425    428    432    Ljava/lang/RuntimeException;
        //  422    437    440    444    Ljava/lang/RuntimeException;
        //  444    452    455    459    Ljava/lang/RuntimeException;
        //  449    464    467    471    Ljava/lang/RuntimeException;
        //  514    534    537    541    Ljava/lang/RuntimeException;
        //  531    547    550    554    Ljava/lang/RuntimeException;
        //  554    562    565    569    Ljava/lang/RuntimeException;
        //  576    596    599    603    Ljava/lang/RuntimeException;
        //  593    609    612    616    Ljava/lang/RuntimeException;
        //  616    624    627    631    Ljava/lang/RuntimeException;
        //  659    679    682    686    Ljava/lang/RuntimeException;
        //  676    692    695    699    Ljava/lang/RuntimeException;
        //  699    707    710    714    Ljava/lang/RuntimeException;
        //  757    773    776    780    Ljava/lang/RuntimeException;
        //  782    796    799    803    Ljava/lang/RuntimeException;
        //  805    819    822    826    Ljava/lang/RuntimeException;
        //  828    836    839    843    Ljava/lang/RuntimeException;
        //  833    855    858    862    Ljava/lang/RuntimeException;
        //  843    885    888    892    Ljava/lang/RuntimeException;
        //  896    974    977    981    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "C?|P]8\f\n/zT\u0014\t\u0007>uHH\u0000=\u0014f").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 77);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 46;
                                case 1 -> 22;
                                case 2 -> 84;
                                case 3 -> 113;
                                case 4 -> 100;
                                case 5 -> 20;
                                default -> 17;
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
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
