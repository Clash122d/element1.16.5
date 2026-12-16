// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Boat Fly", type = 'B', complexType = "Vertical", description = "Moving too quickly horizontally.")
public class BoatFlyB extends AbstractCheck
{
    private static final String[] b;
    
    public BoatFlyB(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          118241852980247
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_I:()[I
        //    53: astore          13
        //    55: aload           4
        //    57: lload           5
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       104
        //    80: ifeq            1107
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: iconst_0       
        //    91: anewarray       Ljava/lang/Object;
        //    94: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload           13
        //   106: ifnonnull       139
        //   109: ifeq            120
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: return         
        //   120: aload_0        
        //   121: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   131: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   136: instanceof      Lorg/bukkit/entity/Boat;
        //   139: istore          14
        //   141: aload_0        
        //   142: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   145: iconst_0       
        //   146: anewarray       Ljava/lang/Object;
        //   149: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   152: iconst_0       
        //   153: anewarray       Ljava/lang/Object;
        //   156: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   159: istore          15
        //   161: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_O:()Ljava/lang/String;
        //   167: astore          16
        //   169: iload           15
        //   171: aload           13
        //   173: ifnonnull       197
        //   176: bipush          10
        //   178: if_icmple       1107
        //   181: goto            188
        //   184: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: iload           14
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: ifeq            1107
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   211: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   216: checkcast       Lorg/bukkit/entity/Boat;
        //   219: astore          17
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:([Ljava/lang/Object;)D
        //   239: dstore          18
        //   241: aload_0        
        //   242: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)D
        //   259: dstore          20
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:([Ljava/lang/Object;)I
        //   279: aload           13
        //   281: ifnonnull       304
        //   284: bipush          100
        //   286: if_icmpge       307
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: iconst_1       
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: goto            308
        //   307: iconst_0       
        //   308: istore          22
        //   310: aload_0        
        //   311: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   314: iconst_0       
        //   315: anewarray       Ljava/lang/Object;
        //   318: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   321: iconst_0       
        //   322: anewarray       Ljava/lang/Object;
        //   325: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ht:([Ljava/lang/Object;)I
        //   328: aload           13
        //   330: ifnonnull       353
        //   333: bipush          100
        //   335: if_icmpge       356
        //   338: goto            345
        //   341: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: iconst_1       
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: goto            357
        //   356: iconst_0       
        //   357: istore          23
        //   359: aload_0        
        //   360: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   363: iconst_0       
        //   364: anewarray       Ljava/lang/Object;
        //   367: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   370: iconst_0       
        //   371: anewarray       Ljava/lang/Object;
        //   374: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)I
        //   377: aload           13
        //   379: ifnonnull       402
        //   382: bipush          100
        //   384: if_icmpge       405
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: iconst_1       
        //   395: goto            402
        //   398: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   401: athrow         
        //   402: goto            406
        //   405: iconst_0       
        //   406: istore          24
        //   408: aload_0        
        //   409: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   412: iconst_0       
        //   413: anewarray       Ljava/lang/Object;
        //   416: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   419: iconst_0       
        //   420: anewarray       Ljava/lang/Object;
        //   423: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H1:([Ljava/lang/Object;)I
        //   426: aload           13
        //   428: ifnonnull       451
        //   431: bipush          100
        //   433: if_icmpge       454
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: iconst_1       
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: goto            455
        //   454: iconst_0       
        //   455: istore          25
        //   457: aload_0        
        //   458: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   461: iconst_0       
        //   462: anewarray       Ljava/lang/Object;
        //   465: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   468: iconst_0       
        //   469: anewarray       Ljava/lang/Object;
        //   472: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)I
        //   475: aload           13
        //   477: ifnonnull       500
        //   480: bipush          100
        //   482: if_icmpge       503
        //   485: goto            492
        //   488: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: iconst_1       
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: goto            504
        //   503: iconst_0       
        //   504: istore          26
        //   506: aload_0        
        //   507: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   510: iconst_0       
        //   511: anewarray       Ljava/lang/Object;
        //   514: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   517: iconst_0       
        //   518: anewarray       Ljava/lang/Object;
        //   521: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:([Ljava/lang/Object;)I
        //   524: istore          27
        //   526: lload_2        
        //   527: lconst_0       
        //   528: lcmp           
        //   529: iflt            542
        //   532: aload           17
        //   534: ifnonnull       542
        //   537: return         
        //   538: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   549: aload           13
        //   551: ifnonnull       615
        //   554: ifeq            594
        //   557: goto            564
        //   560: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   563: athrow         
        //   564: aload           17
        //   566: invokeinterface org/bukkit/entity/Boat.hasGravity:()Z
        //   571: aload           13
        //   573: ifnonnull       615
        //   576: goto            583
        //   579: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: ifne            594
        //   586: goto            593
        //   589: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: return         
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   597: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:()Ljava/util/Map;
        //   600: aload           17
        //   602: invokeinterface org/bukkit/entity/Boat.getEntityId:()I
        //   607: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   610: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   615: ifeq            619
        //   618: return         
        //   619: ldc2_w          0.25
        //   622: dstore          28
        //   624: aload_0        
        //   625: iconst_1       
        //   626: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   629: dup            
        //   630: iconst_0       
        //   631: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   634: aastore        
        //   635: lload           9
        //   637: iconst_2       
        //   638: anewarray       Ljava/lang/Object;
        //   641: dup_x2         
        //   642: dup_x2         
        //   643: pop            
        //   644: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   647: iconst_1       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x1         
        //   651: swap           
        //   652: iconst_0       
        //   653: swap           
        //   654: aastore        
        //   655: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_H:([Ljava/lang/Object;)Z
        //   658: aload           13
        //   660: lload_2        
        //   661: lconst_0       
        //   662: lcmp           
        //   663: iflt            694
        //   666: ifnonnull       692
        //   669: ifeq            687
        //   672: goto            679
        //   675: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   678: athrow         
        //   679: dload           28
        //   681: ldc2_w          0.2
        //   684: dadd           
        //   685: dstore          28
        //   687: dload           18
        //   689: dload           28
        //   691: dcmpl          
        //   692: aload           13
        //   694: lload_2        
        //   695: lconst_0       
        //   696: lcmp           
        //   697: ifle            728
        //   700: ifnonnull       726
        //   703: ifle            860
        //   706: goto            713
        //   709: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   712: athrow         
        //   713: dload           20
        //   715: ldc2_w          -0.05
        //   718: dcmpl          
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: aload           13
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: iflt            751
        //   734: ifnonnull       749
        //   737: ifle            860
        //   740: goto            747
        //   743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: iload           23
        //   749: aload           13
        //   751: lload_2        
        //   752: lconst_0       
        //   753: lcmp           
        //   754: iflt            774
        //   757: ifnonnull       772
        //   760: ifne            860
        //   763: goto            770
        //   766: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   769: athrow         
        //   770: iload           24
        //   772: aload           13
        //   774: lload_2        
        //   775: lconst_0       
        //   776: lcmp           
        //   777: ifle            797
        //   780: ifnonnull       795
        //   783: ifne            860
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: iload           25
        //   795: aload           13
        //   797: lload_2        
        //   798: lconst_0       
        //   799: lcmp           
        //   800: iflt            820
        //   803: ifnonnull       818
        //   806: ifne            860
        //   809: goto            816
        //   812: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   815: athrow         
        //   816: iload           22
        //   818: aload           13
        //   820: lload_2        
        //   821: lconst_0       
        //   822: lcmp           
        //   823: iflt            843
        //   826: ifnonnull       841
        //   829: ifne            860
        //   832: goto            839
        //   835: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   838: athrow         
        //   839: iload           26
        //   841: aload           13
        //   843: ifnonnull       857
        //   846: ifne            860
        //   849: goto            856
        //   852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   855: athrow         
        //   856: iconst_1       
        //   857: goto            861
        //   860: iconst_0       
        //   861: istore          30
        //   863: iload           30
        //   865: aload           13
        //   867: lload_2        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: ifle            890
        //   873: ifnonnull       888
        //   876: ifeq            1092
        //   879: goto            886
        //   882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: iload           27
        //   888: aload           13
        //   890: lload_2        
        //   891: lconst_0       
        //   892: lcmp           
        //   893: iflt            949
        //   896: ifnonnull       941
        //   899: iconst_1       
        //   900: if_icmpne       1092
        //   903: goto            910
        //   906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: aload_0        
        //   911: lload           11
        //   913: iconst_1       
        //   914: anewarray       Ljava/lang/Object;
        //   917: dup_x2         
        //   918: dup_x2         
        //   919: pop            
        //   920: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   923: iconst_0       
        //   924: swap           
        //   925: aastore        
        //   926: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_p:([Ljava/lang/Object;)D
        //   929: aload_0        
        //   930: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_A:D
        //   933: dcmpl          
        //   934: goto            941
        //   937: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   940: athrow         
        //   941: lload_2        
        //   942: lconst_0       
        //   943: lcmp           
        //   944: iflt            1050
        //   947: aload           13
        //   949: ifnonnull       1050
        //   952: ifle            1107
        //   955: goto            962
        //   958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   961: athrow         
        //   962: aload_0        
        //   963: new             Ljava/lang/StringBuilder;
        //   966: dup            
        //   967: invokespecial   java/lang/StringBuilder.<init>:()V
        //   970: getstatic       me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.b:[Ljava/lang/String;
        //   973: iconst_0       
        //   974: aaload         
        //   975: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   978: dload           18
        //   980: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   983: getstatic       me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.b:[Ljava/lang/String;
        //   986: iconst_1       
        //   987: aaload         
        //   988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   991: dload           20
        //   993: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   996: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   999: lload           7
        //  1001: iconst_2       
        //  1002: anewarray       Ljava/lang/Object;
        //  1005: dup_x2         
        //  1006: dup_x2         
        //  1007: pop            
        //  1008: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1011: iconst_1       
        //  1012: swap           
        //  1013: aastore        
        //  1014: dup_x1         
        //  1015: swap           
        //  1016: iconst_0       
        //  1017: swap           
        //  1018: aastore        
        //  1019: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_s:([Ljava/lang/Object;)V
        //  1022: aload           13
        //  1024: lload_2        
        //  1025: lconst_0       
        //  1026: lcmp           
        //  1027: ifle            1089
        //  1030: ifnonnull       1081
        //  1033: goto            1040
        //  1036: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1039: athrow         
        //  1040: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yE:Z
        //  1043: goto            1050
        //  1046: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1049: athrow         
        //  1050: ifeq            1107
        //  1053: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1056: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1059: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1062: aload_0        
        //  1063: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB;)Ljava/lang/Runnable;
        //  1068: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1073: pop            
        //  1074: goto            1081
        //  1077: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1080: athrow         
        //  1081: lload_2        
        //  1082: lconst_0       
        //  1083: lcmp           
        //  1084: ifle            1100
        //  1087: aload           13
        //  1089: ifnull          1107
        //  1092: aload_0        
        //  1093: iconst_0       
        //  1094: anewarray       Ljava/lang/Object;
        //  1097: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.Vulcan_f:([Ljava/lang/Object;)V
        //  1100: goto            1107
        //  1103: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1106: athrow         
        //  1107: return         
        //    StackMapTable: 00 6E FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 49 07 00 18 43 01 4A 07 00 18 03 00 52 01 FF 00 2C 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 00 01 07 00 18 03 44 07 00 18 43 01 FF 00 5E 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 21 00 15 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 00 01 07 00 18 03 51 07 00 18 03 4E 07 00 18 43 01 45 07 00 18 03 00 54 01 03 FF 00 37 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 01 07 00 18 03 07 44 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 16 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 17 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 17 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 01 00 02 01 07 00 3C 4F 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 17 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 07 00 6D 07 00 57 03 03 01 01 01 01 01 01 03 01 00 02 01 07 00 3C 48 07 00 18 03 F7 00 49 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 47 07 00 3C 02 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     97     100    104    Ljava/lang/RuntimeException;
        //  104    112    115    119    Ljava/lang/RuntimeException;
        //  169    181    184    188    Ljava/lang/RuntimeException;
        //  176    190    193    197    Ljava/lang/RuntimeException;
        //  261    289    292    296    Ljava/lang/RuntimeException;
        //  284    297    300    304    Ljava/lang/RuntimeException;
        //  310    338    341    345    Ljava/lang/RuntimeException;
        //  333    346    349    353    Ljava/lang/RuntimeException;
        //  359    387    390    394    Ljava/lang/RuntimeException;
        //  382    395    398    402    Ljava/lang/RuntimeException;
        //  408    436    439    443    Ljava/lang/RuntimeException;
        //  431    444    447    451    Ljava/lang/RuntimeException;
        //  457    485    488    492    Ljava/lang/RuntimeException;
        //  480    493    496    500    Ljava/lang/RuntimeException;
        //  526    538    538    542    Ljava/lang/RuntimeException;
        //  542    557    560    564    Ljava/lang/RuntimeException;
        //  554    576    579    583    Ljava/lang/RuntimeException;
        //  564    586    589    593    Ljava/lang/RuntimeException;
        //  624    672    675    679    Ljava/lang/RuntimeException;
        //  692    706    709    713    Ljava/lang/RuntimeException;
        //  703    719    722    726    Ljava/lang/RuntimeException;
        //  726    740    743    747    Ljava/lang/RuntimeException;
        //  749    763    766    770    Ljava/lang/RuntimeException;
        //  772    786    789    793    Ljava/lang/RuntimeException;
        //  795    809    812    816    Ljava/lang/RuntimeException;
        //  818    832    835    839    Ljava/lang/RuntimeException;
        //  841    849    852    856    Ljava/lang/RuntimeException;
        //  863    879    882    886    Ljava/lang/RuntimeException;
        //  888    903    906    910    Ljava/lang/RuntimeException;
        //  899    934    937    941    Ljava/lang/RuntimeException;
        //  941    955    958    962    Ljava/lang/RuntimeException;
        //  952    1033   1036   1040   Ljava/lang/RuntimeException;
        //  962    1043   1046   1050   Ljava/lang/RuntimeException;
        //  1050   1074   1077   1081   Ljava/lang/RuntimeException;
        //  1081   1100   1103   1107   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0564:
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
    
    private void lambda$handle$0() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\u000blll$\u0000CR\bOmet19@R").length();
        int char1 = 8;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 75);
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
                                case 0 -> 36;
                                case 1 -> 66;
                                case 2 -> 75;
                                case 3 -> 83;
                                case 4 -> 14;
                                case 5 -> 19;
                                default -> 82;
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
