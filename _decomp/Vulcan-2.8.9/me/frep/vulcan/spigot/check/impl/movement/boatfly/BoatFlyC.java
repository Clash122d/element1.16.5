// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Boat Fly", type = 'C', complexType = "Hover", description = "Hovering in a boat.")
public class BoatFlyC extends AbstractCheck
{
    private static int[] Vulcan_z;
    private static final String[] b;
    
    public BoatFlyC(final Vulcan_eR vulcan_eR) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          118241852980247
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          127598532482992
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_I:()[I
        //    45: astore          11
        //    47: aload_2        
        //    48: lload           5
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //    66: aload           11
        //    68: ifnonnull       95
        //    71: ifeq            1053
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           11
        //    97: ifnonnull       130
        //   100: ifeq            111
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: return         
        //   111: aload_0        
        //   112: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   122: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   127: instanceof      Lorg/bukkit/entity/Boat;
        //   130: istore          12
        //   132: aload_0        
        //   133: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   150: istore          13
        //   152: iload           13
        //   154: aload           11
        //   156: ifnonnull       180
        //   159: bipush          10
        //   161: if_icmple       1053
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iload           12
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: ifeq            1053
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   194: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   199: checkcast       Lorg/bukkit/entity/Boat;
        //   202: astore          14
        //   204: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   207: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:()Ljava/util/Map;
        //   210: aload           14
        //   212: invokeinterface org/bukkit/entity/Boat.getEntityId:()I
        //   217: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   220: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   225: ifeq            233
        //   228: return         
        //   229: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   232: athrow         
        //   233: aload_0        
        //   234: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   237: iconst_0       
        //   238: anewarray       Ljava/lang/Object;
        //   241: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   244: iconst_0       
        //   245: anewarray       Ljava/lang/Object;
        //   248: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)D
        //   251: dstore          15
        //   253: aload_0        
        //   254: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   257: iconst_0       
        //   258: anewarray       Ljava/lang/Object;
        //   261: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   264: iconst_0       
        //   265: anewarray       Ljava/lang/Object;
        //   268: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)D
        //   271: dstore          17
        //   273: dload           15
        //   275: dload           17
        //   277: dsub           
        //   278: invokestatic    java/lang/Math.abs:(D)D
        //   281: dstore          19
        //   283: aload_0        
        //   284: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   287: iconst_0       
        //   288: anewarray       Ljava/lang/Object;
        //   291: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   294: iconst_0       
        //   295: anewarray       Ljava/lang/Object;
        //   298: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)I
        //   301: istore          21
        //   303: dload           15
        //   305: ldc2_w          -0.05
        //   308: dcmpl          
        //   309: aload           11
        //   311: lload_3        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: ifle            345
        //   317: ifnonnull       343
        //   320: ifle            393
        //   323: goto            330
        //   326: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: dload           19
        //   332: ldc2_w          0.025
        //   335: dcmpg          
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: aload           11
        //   345: lload_3        
        //   346: lconst_0       
        //   347: lcmp           
        //   348: ifle            368
        //   351: ifnonnull       366
        //   354: ifge            393
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: iload           21
        //   366: aload           11
        //   368: ifnonnull       390
        //   371: iconst_5       
        //   372: if_icmple       393
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: iconst_1       
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: goto            394
        //   393: iconst_0       
        //   394: istore          22
        //   396: aload_0        
        //   397: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   400: iconst_0       
        //   401: anewarray       Ljava/lang/Object;
        //   404: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   407: iconst_0       
        //   408: anewarray       Ljava/lang/Object;
        //   411: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pX:([Ljava/lang/Object;)Z
        //   414: aload           11
        //   416: lload_3        
        //   417: lconst_0       
        //   418: lcmp           
        //   419: iflt            445
        //   422: ifnonnull       443
        //   425: ifeq            436
        //   428: goto            435
        //   431: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   434: athrow         
        //   435: return         
        //   436: iconst_0       
        //   437: anewarray       Ljava/lang/Object;
        //   440: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   443: aload           11
        //   445: ifnonnull       512
        //   448: ifeq            494
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: aload           14
        //   460: invokeinterface org/bukkit/entity/Boat.hasGravity:()Z
        //   465: aload           11
        //   467: lload_3        
        //   468: lconst_0       
        //   469: lcmp           
        //   470: iflt            514
        //   473: ifnonnull       512
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: ifne            494
        //   486: goto            493
        //   489: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   492: athrow         
        //   493: return         
        //   494: aload_0        
        //   495: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   498: iconst_0       
        //   499: anewarray       Ljava/lang/Object;
        //   502: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   505: iconst_0       
        //   506: anewarray       Ljava/lang/Object;
        //   509: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:([Ljava/lang/Object;)I
        //   512: aload           11
        //   514: ifnonnull       537
        //   517: bipush          50
        //   519: if_icmpge       540
        //   522: goto            529
        //   525: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: iconst_1       
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: goto            541
        //   540: iconst_0       
        //   541: istore          23
        //   543: aload_0        
        //   544: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   547: iconst_0       
        //   548: anewarray       Ljava/lang/Object;
        //   551: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   554: iconst_0       
        //   555: anewarray       Ljava/lang/Object;
        //   558: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ht:([Ljava/lang/Object;)I
        //   561: aload           11
        //   563: ifnonnull       586
        //   566: bipush          50
        //   568: if_icmpge       589
        //   571: goto            578
        //   574: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   577: athrow         
        //   578: iconst_1       
        //   579: goto            586
        //   582: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   585: athrow         
        //   586: goto            590
        //   589: iconst_0       
        //   590: istore          24
        //   592: aload_0        
        //   593: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   596: iconst_0       
        //   597: anewarray       Ljava/lang/Object;
        //   600: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   603: iconst_0       
        //   604: anewarray       Ljava/lang/Object;
        //   607: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)I
        //   610: aload           11
        //   612: ifnonnull       635
        //   615: bipush          50
        //   617: if_icmpge       638
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: iconst_1       
        //   628: goto            635
        //   631: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   634: athrow         
        //   635: goto            639
        //   638: iconst_0       
        //   639: istore          25
        //   641: aload_0        
        //   642: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   645: iconst_0       
        //   646: anewarray       Ljava/lang/Object;
        //   649: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   652: iconst_0       
        //   653: anewarray       Ljava/lang/Object;
        //   656: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H1:([Ljava/lang/Object;)I
        //   659: aload           11
        //   661: ifnonnull       684
        //   664: bipush          50
        //   666: if_icmpge       687
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: iconst_1       
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: goto            688
        //   687: iconst_0       
        //   688: istore          26
        //   690: aload_0        
        //   691: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   694: iconst_0       
        //   695: anewarray       Ljava/lang/Object;
        //   698: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   701: iconst_0       
        //   702: anewarray       Ljava/lang/Object;
        //   705: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)I
        //   708: aload           11
        //   710: ifnonnull       733
        //   713: bipush          50
        //   715: if_icmpge       736
        //   718: goto            725
        //   721: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: iconst_1       
        //   726: goto            733
        //   729: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   732: athrow         
        //   733: goto            737
        //   736: iconst_0       
        //   737: istore          27
        //   739: aload_0        
        //   740: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   743: iconst_0       
        //   744: anewarray       Ljava/lang/Object;
        //   747: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   750: iconst_0       
        //   751: anewarray       Ljava/lang/Object;
        //   754: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:([Ljava/lang/Object;)I
        //   757: istore          28
        //   759: iload           22
        //   761: aload           11
        //   763: lload_3        
        //   764: lconst_0       
        //   765: lcmp           
        //   766: ifle            786
        //   769: ifnonnull       784
        //   772: ifeq            1038
        //   775: goto            782
        //   778: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   781: athrow         
        //   782: iload           23
        //   784: aload           11
        //   786: lload_3        
        //   787: lconst_0       
        //   788: lcmp           
        //   789: iflt            809
        //   792: ifnonnull       807
        //   795: ifne            1038
        //   798: goto            805
        //   801: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   804: athrow         
        //   805: iload           24
        //   807: aload           11
        //   809: lload_3        
        //   810: lconst_0       
        //   811: lcmp           
        //   812: ifle            832
        //   815: ifnonnull       830
        //   818: ifne            1038
        //   821: goto            828
        //   824: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   827: athrow         
        //   828: iload           25
        //   830: aload           11
        //   832: lload_3        
        //   833: lconst_0       
        //   834: lcmp           
        //   835: iflt            855
        //   838: ifnonnull       853
        //   841: ifne            1038
        //   844: goto            851
        //   847: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   850: athrow         
        //   851: iload           26
        //   853: aload           11
        //   855: lload_3        
        //   856: lconst_0       
        //   857: lcmp           
        //   858: iflt            878
        //   861: ifnonnull       876
        //   864: ifne            1038
        //   867: goto            874
        //   870: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   873: athrow         
        //   874: iload           27
        //   876: aload           11
        //   878: lload_3        
        //   879: lconst_0       
        //   880: lcmp           
        //   881: ifle            901
        //   884: ifnonnull       899
        //   887: ifne            1038
        //   890: goto            897
        //   893: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   896: athrow         
        //   897: iload           28
        //   899: aload           11
        //   901: ifnonnull       964
        //   904: iconst_1       
        //   905: if_icmpne       1038
        //   908: goto            915
        //   911: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   914: athrow         
        //   915: aload_0        
        //   916: lload_3        
        //   917: lconst_0       
        //   918: lcmp           
        //   919: ifle            968
        //   922: aload           11
        //   924: ifnonnull       968
        //   927: goto            934
        //   930: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   933: athrow         
        //   934: lload           9
        //   936: iconst_1       
        //   937: anewarray       Ljava/lang/Object;
        //   940: dup_x2         
        //   941: dup_x2         
        //   942: pop            
        //   943: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   946: iconst_0       
        //   947: swap           
        //   948: aastore        
        //   949: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_p:([Ljava/lang/Object;)D
        //   952: aload_0        
        //   953: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_A:D
        //   956: dcmpl          
        //   957: goto            964
        //   960: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   963: athrow         
        //   964: ifle            1053
        //   967: aload_0        
        //   968: new             Ljava/lang/StringBuilder;
        //   971: dup            
        //   972: invokespecial   java/lang/StringBuilder.<init>:()V
        //   975: getstatic       me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.b:[Ljava/lang/String;
        //   978: iconst_0       
        //   979: aaload         
        //   980: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   983: dload           19
        //   985: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   988: getstatic       me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.b:[Ljava/lang/String;
        //   991: iconst_1       
        //   992: aaload         
        //   993: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   996: dload           15
        //   998: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1001: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1004: lload           7
        //  1006: iconst_2       
        //  1007: anewarray       Ljava/lang/Object;
        //  1010: dup_x2         
        //  1011: dup_x2         
        //  1012: pop            
        //  1013: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1016: iconst_1       
        //  1017: swap           
        //  1018: aastore        
        //  1019: dup_x1         
        //  1020: swap           
        //  1021: iconst_0       
        //  1022: swap           
        //  1023: aastore        
        //  1024: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_s:([Ljava/lang/Object;)V
        //  1027: lload_3        
        //  1028: lconst_0       
        //  1029: lcmp           
        //  1030: iflt            1046
        //  1033: aload           11
        //  1035: ifnull          1053
        //  1038: aload_0        
        //  1039: iconst_0       
        //  1040: anewarray       Ljava/lang/Object;
        //  1043: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.Vulcan_f:([Ljava/lang/Object;)V
        //  1046: goto            1053
        //  1049: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1052: athrow         
        //  1053: return         
        //    StackMapTable: 00 6C FF 00 4D 00 08 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 00 01 07 00 1A 03 49 07 00 1A 43 01 4A 07 00 1A 03 00 52 01 FF 00 24 00 0A 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 00 01 07 00 1A 03 44 07 00 1A 43 01 FF 00 30 00 0B 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 00 01 07 00 1A 03 FF 00 5C 00 0F 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 0F 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 0F 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 00 02 01 07 00 39 49 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 24 00 10 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 00 01 07 00 1A 03 00 46 01 FF 00 01 00 10 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 00 02 01 07 00 39 48 07 00 1A 03 54 07 00 1A 43 01 45 07 00 1A 03 00 51 01 FF 00 01 00 10 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 00 02 01 07 00 39 4A 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 11 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 12 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 13 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 14 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 28 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 07 00 54 03 03 03 01 01 01 01 01 01 01 01 00 02 01 07 00 39 49 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 08 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     88     91     95     Ljava/lang/RuntimeException;
        //  95     103    106    110    Ljava/lang/RuntimeException;
        //  152    164    167    171    Ljava/lang/RuntimeException;
        //  159    173    176    180    Ljava/lang/RuntimeException;
        //  204    229    229    233    Ljava/lang/RuntimeException;
        //  303    323    326    330    Ljava/lang/RuntimeException;
        //  320    336    339    343    Ljava/lang/RuntimeException;
        //  343    357    360    364    Ljava/lang/RuntimeException;
        //  366    375    378    382    Ljava/lang/RuntimeException;
        //  371    383    386    390    Ljava/lang/RuntimeException;
        //  396    428    431    435    Ljava/lang/RuntimeException;
        //  443    451    454    458    Ljava/lang/RuntimeException;
        //  448    476    479    483    Ljava/lang/RuntimeException;
        //  458    486    489    493    Ljava/lang/RuntimeException;
        //  512    522    525    529    Ljava/lang/RuntimeException;
        //  517    530    533    537    Ljava/lang/RuntimeException;
        //  543    571    574    578    Ljava/lang/RuntimeException;
        //  566    579    582    586    Ljava/lang/RuntimeException;
        //  592    620    623    627    Ljava/lang/RuntimeException;
        //  615    628    631    635    Ljava/lang/RuntimeException;
        //  641    669    672    676    Ljava/lang/RuntimeException;
        //  664    677    680    684    Ljava/lang/RuntimeException;
        //  690    718    721    725    Ljava/lang/RuntimeException;
        //  713    726    729    733    Ljava/lang/RuntimeException;
        //  759    775    778    782    Ljava/lang/RuntimeException;
        //  784    798    801    805    Ljava/lang/RuntimeException;
        //  807    821    824    828    Ljava/lang/RuntimeException;
        //  830    844    847    851    Ljava/lang/RuntimeException;
        //  853    867    870    874    Ljava/lang/RuntimeException;
        //  876    890    893    897    Ljava/lang/RuntimeException;
        //  899    908    911    915    Ljava/lang/RuntimeException;
        //  904    927    930    934    Ljava/lang/RuntimeException;
        //  915    957    960    964    Ljava/lang/RuntimeException;
        //  968    1046   1049   1053   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0458:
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
    
    public static void Vulcan_F(final int[] vulcan_z) {
        BoatFlyC.Vulcan_z = vulcan_z;
    }
    
    public static int[] Vulcan_I() {
        return BoatFlyC.Vulcan_z;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final int[] array = null;
        final String s;
        final int length = (s = "g\u0003T=7\u0016\b&\u0004R4/J\u0019;").length();
        Vulcan_F(array);
        int char1 = 6;
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 45);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 43;
                                case 1 -> 77;
                                case 2 -> 26;
                                case 3 -> 117;
                                case 4 -> 118;
                                case 5 -> 6;
                                default -> 109;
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
