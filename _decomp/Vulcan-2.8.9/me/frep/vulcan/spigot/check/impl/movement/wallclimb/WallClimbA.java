// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.wallclimb;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Wall Climb", type = 'A', complexType = "Spider", description = "Climbing up a wall.")
public class WallClimbA extends AbstractCheck
{
    private int Vulcan_Q;
    private static int Vulcan_g;
    private static final String[] b;
    
    public WallClimbA(final Vulcan_eR vulcan_eR) {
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_n:()I
        //    53: istore          13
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
        //    75: ifeq            1446
        //    78: aload_0        
        //    79: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //    96: dconst_1       
        //    97: drem           
        //    98: invokestatic    java/lang/Math.abs:(D)D
        //   101: dstore          14
        //   103: aload_0        
        //   104: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   114: iconst_0       
        //   115: anewarray       Ljava/lang/Object;
        //   118: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   121: dconst_1       
        //   122: drem           
        //   123: invokestatic    java/lang/Math.abs:(D)D
        //   126: dstore          16
        //   128: aload_0        
        //   129: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   146: dstore          18
        //   148: dload           18
        //   150: ldc2_w          0.20000004768371582
        //   153: dsub           
        //   154: invokestatic    java/lang/Math.abs:(D)D
        //   157: dstore          20
        //   159: dload           20
        //   161: ldc2_w          0.001
        //   164: dcmpg          
        //   165: iload           13
        //   167: lload_2        
        //   168: lconst_0       
        //   169: lcmp           
        //   170: iflt            211
        //   173: ifeq            209
        //   176: ifge            187
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: return         
        //   187: aload_0        
        //   188: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   191: iconst_0       
        //   192: anewarray       Ljava/lang/Object;
        //   195: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   198: iconst_0       
        //   199: anewarray       Ljava/lang/Object;
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   205: ldc2_w          1.25
        //   208: dcmpg          
        //   209: iload           13
        //   211: ifeq            285
        //   214: ifge            267
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_0        
        //   225: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   228: iconst_0       
        //   229: anewarray       Ljava/lang/Object;
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   235: iconst_0       
        //   236: anewarray       Ljava/lang/Object;
        //   239: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   242: dconst_0       
        //   243: dcmpl          
        //   244: iload           13
        //   246: ifeq            285
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: ifle            267
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: return         
        //   267: aload_0        
        //   268: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   271: iconst_0       
        //   272: anewarray       Ljava/lang/Object;
        //   275: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   278: iconst_0       
        //   279: anewarray       Ljava/lang/Object;
        //   282: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yn:([Ljava/lang/Object;)Z
        //   285: istore          22
        //   287: dload           14
        //   289: ldc2_w          0.67
        //   292: dcmpl          
        //   293: iload           13
        //   295: lload_2        
        //   296: lconst_0       
        //   297: lcmp           
        //   298: iflt            357
        //   301: ifeq            355
        //   304: ifle            342
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: dload           14
        //   316: ldc2_w          0.73
        //   319: dcmpg          
        //   320: iload           13
        //   322: ifeq            529
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: iflt            528
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: dload           16
        //   344: ldc2_w          0.67
        //   347: dcmpl          
        //   348: goto            355
        //   351: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: iload           13
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: ifle            419
        //   363: ifeq            417
        //   366: ifle            404
        //   369: goto            376
        //   372: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   375: athrow         
        //   376: dload           16
        //   378: ldc2_w          0.73
        //   381: dcmpg          
        //   382: iload           13
        //   384: ifeq            529
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: iflt            528
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: dload           14
        //   406: ldc2_w          0.27
        //   409: dcmpl          
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: iload           13
        //   419: lload_2        
        //   420: lconst_0       
        //   421: lcmp           
        //   422: ifle            481
        //   425: ifeq            479
        //   428: ifle            466
        //   431: goto            438
        //   434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   437: athrow         
        //   438: dload           14
        //   440: ldc2_w          0.33
        //   443: dcmpg          
        //   444: iload           13
        //   446: ifeq            529
        //   449: goto            456
        //   452: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   455: athrow         
        //   456: iflt            528
        //   459: goto            466
        //   462: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   465: athrow         
        //   466: dload           16
        //   468: ldc2_w          0.27
        //   471: dcmpl          
        //   472: goto            479
        //   475: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   478: athrow         
        //   479: iload           13
        //   481: lload_2        
        //   482: lconst_0       
        //   483: lcmp           
        //   484: iflt            515
        //   487: ifeq            513
        //   490: ifle            532
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: dload           16
        //   502: ldc2_w          0.33
        //   505: dcmpg          
        //   506: goto            513
        //   509: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   512: athrow         
        //   513: iload           13
        //   515: ifeq            529
        //   518: ifge            532
        //   521: goto            528
        //   524: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   527: athrow         
        //   528: iconst_1       
        //   529: goto            533
        //   532: iconst_0       
        //   533: istore          23
        //   535: iload           13
        //   537: lload_2        
        //   538: lconst_0       
        //   539: lcmp           
        //   540: ifle            577
        //   543: ifeq            575
        //   546: iload           23
        //   548: ifeq            586
        //   551: goto            558
        //   554: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: aload_0        
        //   559: dup            
        //   560: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //   563: iconst_1       
        //   564: iadd           
        //   565: putfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: iload           13
        //   577: lload_2        
        //   578: lconst_0       
        //   579: lcmp           
        //   580: ifle            605
        //   583: ifne            598
        //   586: aload_0        
        //   587: iconst_0       
        //   588: putfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //   591: goto            598
        //   594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   597: athrow         
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   605: ifeq            639
        //   608: aload_0        
        //   609: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   612: iconst_0       
        //   613: anewarray       Ljava/lang/Object;
        //   616: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   619: iconst_0       
        //   620: anewarray       Ljava/lang/Object;
        //   623: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   626: astore          24
        //   628: lload_2        
        //   629: lconst_0       
        //   630: lcmp           
        //   631: ifle            659
        //   634: iload           13
        //   636: ifne            659
        //   639: aload_0        
        //   640: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   643: iconst_0       
        //   644: anewarray       Ljava/lang/Object;
        //   647: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   650: iconst_0       
        //   651: anewarray       Ljava/lang/Object;
        //   654: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   657: astore          24
        //   659: aload           24
        //   661: lload_2        
        //   662: lconst_0       
        //   663: lcmp           
        //   664: iflt            684
        //   667: iload           13
        //   669: ifeq            684
        //   672: ifnull          702
        //   675: goto            682
        //   678: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   681: athrow         
        //   682: aload           24
        //   684: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   687: ifne            702
        //   690: aload_0        
        //   691: iconst_0       
        //   692: putfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //   695: goto            702
        //   698: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   701: athrow         
        //   702: aload_0        
        //   703: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   706: iconst_0       
        //   707: anewarray       Ljava/lang/Object;
        //   710: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   713: iconst_0       
        //   714: anewarray       Ljava/lang/Object;
        //   717: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)Ljava/util/List;
        //   720: iload           13
        //   722: ifeq            760
        //   725: ifnull          1446
        //   728: goto            735
        //   731: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   734: athrow         
        //   735: aload_0        
        //   736: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   739: iconst_0       
        //   740: anewarray       Ljava/lang/Object;
        //   743: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   746: iconst_0       
        //   747: anewarray       Ljava/lang/Object;
        //   750: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)Ljava/util/List;
        //   753: goto            760
        //   756: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   759: athrow         
        //   760: ifnull          1446
        //   763: iconst_0       
        //   764: istore          25
        //   766: iconst_0       
        //   767: istore          26
        //   769: aload_0        
        //   770: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   773: iconst_0       
        //   774: anewarray       Ljava/lang/Object;
        //   777: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   780: iconst_0       
        //   781: anewarray       Ljava/lang/Object;
        //   784: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)Ljava/util/List;
        //   787: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   792: astore          27
        //   794: aload           27
        //   796: invokeinterface java/util/Iterator.hasNext:()Z
        //   801: ifeq            844
        //   804: aload           27
        //   806: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   811: checkcast       Lorg/bukkit/Material;
        //   814: astore          28
        //   816: aload           28
        //   818: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   821: iload           13
        //   823: ifeq            882
        //   826: ifeq            839
        //   829: goto            836
        //   832: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   835: athrow         
        //   836: iinc            25, 1
        //   839: iload           13
        //   841: ifne            794
        //   844: aload_0        
        //   845: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   848: iconst_0       
        //   849: anewarray       Ljava/lang/Object;
        //   852: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   855: iconst_0       
        //   856: anewarray       Ljava/lang/Object;
        //   859: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)Ljava/util/List;
        //   862: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   867: lload_2        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: iflt            811
        //   873: astore          27
        //   875: aload           27
        //   877: invokeinterface java/util/Iterator.hasNext:()Z
        //   882: ifeq            931
        //   885: aload           27
        //   887: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   892: checkcast       Lorg/bukkit/Material;
        //   895: astore          28
        //   897: aload           28
        //   899: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   902: iload           13
        //   904: lload_2        
        //   905: lconst_0       
        //   906: lcmp           
        //   907: ifle            943
        //   910: ifeq            941
        //   913: ifeq            926
        //   916: goto            923
        //   919: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   922: athrow         
        //   923: iinc            26, 1
        //   926: iload           13
        //   928: ifne            875
        //   931: aload_0        
        //   932: lload_2        
        //   933: lconst_0       
        //   934: lcmp           
        //   935: iflt            892
        //   938: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //   941: iload           13
        //   943: lload_2        
        //   944: lconst_0       
        //   945: lcmp           
        //   946: ifle            978
        //   949: ifeq            976
        //   952: iconst_5       
        //   953: if_icmple       1033
        //   956: goto            963
        //   959: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   962: athrow         
        //   963: dload           18
        //   965: ldc2_w          0.1
        //   968: dcmpl          
        //   969: goto            976
        //   972: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   975: athrow         
        //   976: iload           13
        //   978: lload_2        
        //   979: lconst_0       
        //   980: lcmp           
        //   981: ifle            1001
        //   984: ifeq            999
        //   987: ifle            1033
        //   990: goto            997
        //   993: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   996: athrow         
        //   997: iload           25
        //   999: iload           13
        //  1001: lload_2        
        //  1002: lconst_0       
        //  1003: lcmp           
        //  1004: ifle            1012
        //  1007: ifeq            1030
        //  1010: iload           26
        //  1012: if_icmpne       1033
        //  1015: goto            1022
        //  1018: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1021: athrow         
        //  1022: iconst_1       
        //  1023: goto            1030
        //  1026: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1029: athrow         
        //  1030: goto            1034
        //  1033: iconst_0       
        //  1034: istore          27
        //  1036: aload_0        
        //  1037: bipush          26
        //  1039: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1042: dup            
        //  1043: iconst_0       
        //  1044: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1047: aastore        
        //  1048: dup            
        //  1049: iconst_1       
        //  1050: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1053: aastore        
        //  1054: dup            
        //  1055: iconst_2       
        //  1056: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1059: aastore        
        //  1060: dup            
        //  1061: iconst_3       
        //  1062: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1065: aastore        
        //  1066: dup            
        //  1067: iconst_4       
        //  1068: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1071: aastore        
        //  1072: dup            
        //  1073: iconst_5       
        //  1074: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1077: aastore        
        //  1078: dup            
        //  1079: bipush          6
        //  1081: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1084: aastore        
        //  1085: dup            
        //  1086: bipush          7
        //  1088: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1091: aastore        
        //  1092: dup            
        //  1093: bipush          8
        //  1095: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1098: aastore        
        //  1099: dup            
        //  1100: bipush          9
        //  1102: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1105: aastore        
        //  1106: dup            
        //  1107: bipush          10
        //  1109: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1112: aastore        
        //  1113: dup            
        //  1114: bipush          11
        //  1116: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1119: aastore        
        //  1120: dup            
        //  1121: bipush          12
        //  1123: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1126: aastore        
        //  1127: dup            
        //  1128: bipush          13
        //  1130: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1133: aastore        
        //  1134: dup            
        //  1135: bipush          14
        //  1137: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1140: aastore        
        //  1141: dup            
        //  1142: bipush          15
        //  1144: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1147: aastore        
        //  1148: dup            
        //  1149: bipush          16
        //  1151: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1154: aastore        
        //  1155: dup            
        //  1156: bipush          17
        //  1158: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1161: aastore        
        //  1162: dup            
        //  1163: bipush          18
        //  1165: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1168: aastore        
        //  1169: dup            
        //  1170: bipush          19
        //  1172: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1175: aastore        
        //  1176: dup            
        //  1177: bipush          20
        //  1179: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1182: aastore        
        //  1183: dup            
        //  1184: bipush          21
        //  1186: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1189: aastore        
        //  1190: dup            
        //  1191: bipush          22
        //  1193: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1196: aastore        
        //  1197: dup            
        //  1198: bipush          23
        //  1200: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1203: aastore        
        //  1204: dup            
        //  1205: bipush          24
        //  1207: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1210: aastore        
        //  1211: dup            
        //  1212: bipush          25
        //  1214: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1217: aastore        
        //  1218: lload           9
        //  1220: iconst_2       
        //  1221: anewarray       Ljava/lang/Object;
        //  1224: dup_x2         
        //  1225: dup_x2         
        //  1226: pop            
        //  1227: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1230: iconst_1       
        //  1231: swap           
        //  1232: aastore        
        //  1233: dup_x1         
        //  1234: swap           
        //  1235: iconst_0       
        //  1236: swap           
        //  1237: aastore        
        //  1238: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1241: istore          28
        //  1243: iload           27
        //  1245: iload           13
        //  1247: lload_2        
        //  1248: lconst_0       
        //  1249: lcmp           
        //  1250: ifle            1270
        //  1253: ifeq            1268
        //  1256: ifeq            1431
        //  1259: goto            1266
        //  1262: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1265: athrow         
        //  1266: iload           28
        //  1268: iload           13
        //  1270: lload_2        
        //  1271: lconst_0       
        //  1272: lcmp           
        //  1273: ifle            1293
        //  1276: ifeq            1291
        //  1279: ifne            1431
        //  1282: goto            1289
        //  1285: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1288: athrow         
        //  1289: iload           22
        //  1291: iload           13
        //  1293: ifeq            1355
        //  1296: ifeq            1431
        //  1299: goto            1306
        //  1302: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1305: athrow         
        //  1306: aload_0        
        //  1307: lload_2        
        //  1308: lconst_0       
        //  1309: lcmp           
        //  1310: ifle            1359
        //  1313: iload           13
        //  1315: ifeq            1359
        //  1318: goto            1325
        //  1321: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1324: athrow         
        //  1325: lload           11
        //  1327: iconst_1       
        //  1328: anewarray       Ljava/lang/Object;
        //  1331: dup_x2         
        //  1332: dup_x2         
        //  1333: pop            
        //  1334: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1337: iconst_0       
        //  1338: swap           
        //  1339: aastore        
        //  1340: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_p:([Ljava/lang/Object;)D
        //  1343: aload_0        
        //  1344: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_A:D
        //  1347: dcmpl          
        //  1348: goto            1355
        //  1351: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1354: athrow         
        //  1355: ifle            1446
        //  1358: aload_0        
        //  1359: new             Ljava/lang/StringBuilder;
        //  1362: dup            
        //  1363: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1366: getstatic       me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.b:[Ljava/lang/String;
        //  1369: iconst_0       
        //  1370: aaload         
        //  1371: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1374: dload           18
        //  1376: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1379: getstatic       me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.b:[Ljava/lang/String;
        //  1382: iconst_1       
        //  1383: aaload         
        //  1384: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1387: aload_0        
        //  1388: getfield        me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_Q:I
        //  1391: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1394: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1397: lload           5
        //  1399: iconst_2       
        //  1400: anewarray       Ljava/lang/Object;
        //  1403: dup_x2         
        //  1404: dup_x2         
        //  1405: pop            
        //  1406: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1409: iconst_1       
        //  1410: swap           
        //  1411: aastore        
        //  1412: dup_x1         
        //  1413: swap           
        //  1414: iconst_0       
        //  1415: swap           
        //  1416: aastore        
        //  1417: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_s:([Ljava/lang/Object;)V
        //  1420: lload_2        
        //  1421: lconst_0       
        //  1422: lcmp           
        //  1423: ifle            1439
        //  1426: iload           13
        //  1428: ifne            1446
        //  1431: aload_0        
        //  1432: iconst_0       
        //  1433: anewarray       Ljava/lang/Object;
        //  1436: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.Vulcan_f:([Ljava/lang/Object;)V
        //  1439: goto            1446
        //  1442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/wallclimb/WallClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1445: athrow         
        //  1446: return         
        //    StackMapTable: 00 78 FF 00 B6 00 0D 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 00 01 07 00 1B 03 00 55 01 FF 00 01 00 0D 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 00 02 01 01 48 07 00 1B 03 5B 07 00 1B 43 01 45 07 00 1B 03 00 51 01 FF 00 18 00 0E 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 00 01 07 00 1B 03 4D 07 00 1B 43 01 45 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 0E 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 00 02 01 01 4E 07 00 1B 03 4D 07 00 1B 43 01 45 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 0E 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 00 02 01 01 4E 07 00 1B 03 4D 07 00 1B 43 01 45 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 0E 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 00 02 01 01 4E 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 0E 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 00 02 01 01 48 07 00 1B 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 00 01 07 00 1B 03 4C 07 00 1B 03 41 01 08 47 07 00 1B 03 46 01 21 FC 00 13 07 00 84 52 07 00 1B 03 41 07 00 84 4D 07 00 1B 03 5C 07 00 1B 03 54 07 00 1B 43 07 00 92 FE 00 21 01 01 07 00 98 50 07 00 31 FF 00 14 00 14 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 07 00 84 00 01 07 00 1B 03 02 FA 00 04 1E 46 01 49 07 00 31 FF 00 1A 00 14 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 07 00 84 00 01 07 00 1B 03 02 FA 00 04 49 01 FF 00 01 00 13 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 00 02 01 01 4F 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 13 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 00 02 01 01 4E 07 00 1B 03 41 01 FF 00 01 00 13 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 00 02 01 01 FF 00 0A 00 13 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 07 00 98 00 02 01 01 45 07 00 1B 03 43 07 00 1B 43 01 02 40 01 FF 00 E3 00 14 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 01 01 00 01 07 00 1B 03 41 01 FF 00 01 00 14 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 01 01 00 02 01 01 4E 07 00 1B 03 41 01 FF 00 01 00 14 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 03 03 03 03 01 01 07 00 84 01 01 01 01 00 02 01 01 48 07 00 1B 03 4E 07 00 1B 43 07 00 02 59 07 00 1B 43 01 43 07 00 02 FB 00 47 07 42 07 00 1B FF 00 03 00 09 07 00 02 07 00 5B 04 07 00 23 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  159    179    182    186    Ljava/lang/RuntimeException;
        //  209    217    220    224    Ljava/lang/RuntimeException;
        //  214    249    252    256    Ljava/lang/RuntimeException;
        //  224    259    262    266    Ljava/lang/RuntimeException;
        //  287    307    310    314    Ljava/lang/RuntimeException;
        //  304    325    328    332    Ljava/lang/RuntimeException;
        //  314    335    338    342    Ljava/lang/RuntimeException;
        //  332    348    351    355    Ljava/lang/RuntimeException;
        //  355    369    372    376    Ljava/lang/RuntimeException;
        //  366    387    390    394    Ljava/lang/RuntimeException;
        //  376    397    400    404    Ljava/lang/RuntimeException;
        //  394    410    413    417    Ljava/lang/RuntimeException;
        //  417    431    434    438    Ljava/lang/RuntimeException;
        //  428    449    452    456    Ljava/lang/RuntimeException;
        //  438    459    462    466    Ljava/lang/RuntimeException;
        //  456    472    475    479    Ljava/lang/RuntimeException;
        //  479    493    496    500    Ljava/lang/RuntimeException;
        //  490    506    509    513    Ljava/lang/RuntimeException;
        //  513    521    524    528    Ljava/lang/RuntimeException;
        //  535    551    554    558    Ljava/lang/RuntimeException;
        //  546    568    571    575    Ljava/lang/RuntimeException;
        //  575    591    594    598    Ljava/lang/RuntimeException;
        //  659    675    678    682    Ljava/lang/RuntimeException;
        //  684    695    698    702    Ljava/lang/RuntimeException;
        //  702    728    731    735    Ljava/lang/RuntimeException;
        //  725    753    756    760    Ljava/lang/RuntimeException;
        //  816    829    832    836    Ljava/lang/RuntimeException;
        //  897    916    919    923    Ljava/lang/RuntimeException;
        //  941    956    959    963    Ljava/lang/RuntimeException;
        //  952    969    972    976    Ljava/lang/RuntimeException;
        //  976    990    993    997    Ljava/lang/RuntimeException;
        //  999    1015   1018   1022   Ljava/lang/RuntimeException;
        //  1010   1023   1026   1030   Ljava/lang/RuntimeException;
        //  1243   1259   1262   1266   Ljava/lang/RuntimeException;
        //  1268   1282   1285   1289   Ljava/lang/RuntimeException;
        //  1291   1299   1302   1306   Ljava/lang/RuntimeException;
        //  1296   1318   1321   1325   Ljava/lang/RuntimeException;
        //  1306   1348   1351   1355   Ljava/lang/RuntimeException;
        //  1359   1439   1442   1446   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0224:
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
    
    public static void Vulcan_o(final int vulcan_g) {
        WallClimbA.Vulcan_g = vulcan_g;
    }
    
    public static int Vulcan_n() {
        return WallClimbA.Vulcan_g;
    }
    
    public static int Vulcan_i() {
        final int vulcan_n = Vulcan_n();
        try {
            if (vulcan_n == 0) {
                return 38;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        final int n = 50;
        int n2 = 0;
        Vulcan_o(n);
        final String s;
        final int length = (s = "gq{H:\u001bL\u0007#`~_01L").length();
        int char1 = 7;
        int index = -1;
        Label_0028: {
            break Label_0028;
            do {
                char1 = s.charAt(index);
                int n5;
                int n4;
                final int n3 = n4 = (n5 = 63);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n6 = 0;
                while (true) {
                    Label_0199: {
                        if (length2 > 1) {
                            break Label_0199;
                        }
                        n5 = (n4 = n6);
                        do {
                            final char c = charArray[n4];
                            charArray[n5] = (char)(c ^ (n3 ^ switch (n6 % 7) {
                                case 0 -> 60;
                                case 1 -> 43;
                                case 2 -> 40;
                                case 3 -> 3;
                                case 4 -> 100;
                                case 5 -> 125;
                                default -> 78;
                            }));
                            ++n6;
                        } while (n3 == 0);
                    }
                    if (length2 > n6) {
                        continue;
                    }
                    break;
                }
                b2[n2++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
