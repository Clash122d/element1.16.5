// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Boat Fly", type = 'A', complexType = "Vertical", description = "Moving upwards in a boat.")
public class BoatFlyA extends AbstractCheck
{
    private static final String b;
    
    public BoatFlyA(final Vulcan_eR vulcan_eR) {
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
        //    71: ifeq            982
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: ifeq            99
        //    98: return         
        //    99: aload_0        
        //   100: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   110: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: ifle            159
        //   121: aload           11
        //   123: ifnonnull       159
        //   126: ifnull          181
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_0        
        //   137: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   140: iconst_0       
        //   141: anewarray       Ljava/lang/Object;
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   147: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: instanceof      Lorg/bukkit/entity/Boat;
        //   162: aload           11
        //   164: ifnonnull       178
        //   167: ifeq            181
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: iconst_1       
        //   178: goto            182
        //   181: iconst_0       
        //   182: istore          12
        //   184: aload_0        
        //   185: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   188: iconst_0       
        //   189: anewarray       Ljava/lang/Object;
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/Object;
        //   199: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   202: istore          13
        //   204: iload           12
        //   206: aload           11
        //   208: ifnonnull       223
        //   211: ifeq            982
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: iload           13
        //   223: bipush          10
        //   225: if_icmple       982
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   239: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   244: checkcast       Lorg/bukkit/entity/Boat;
        //   247: astore          14
        //   249: aload_0        
        //   250: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   253: iconst_0       
        //   254: anewarray       Ljava/lang/Object;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   260: iconst_0       
        //   261: anewarray       Ljava/lang/Object;
        //   264: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)D
        //   267: dstore          15
        //   269: aload_0        
        //   270: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   273: iconst_0       
        //   274: anewarray       Ljava/lang/Object;
        //   277: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   280: iconst_0       
        //   281: anewarray       Ljava/lang/Object;
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ht:([Ljava/lang/Object;)I
        //   287: aload           11
        //   289: ifnonnull       312
        //   292: bipush          100
        //   294: if_icmpge       315
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: iconst_1       
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   311: athrow         
        //   312: goto            316
        //   315: iconst_0       
        //   316: istore          17
        //   318: aload_0        
        //   319: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   322: iconst_0       
        //   323: anewarray       Ljava/lang/Object;
        //   326: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   329: iconst_0       
        //   330: anewarray       Ljava/lang/Object;
        //   333: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)I
        //   336: aload           11
        //   338: ifnonnull       361
        //   341: bipush          100
        //   343: if_icmpge       364
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: iconst_1       
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: goto            365
        //   364: iconst_0       
        //   365: istore          18
        //   367: aload_0        
        //   368: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   371: iconst_0       
        //   372: anewarray       Ljava/lang/Object;
        //   375: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H1:([Ljava/lang/Object;)I
        //   385: aload           11
        //   387: ifnonnull       410
        //   390: bipush          100
        //   392: if_icmpge       413
        //   395: goto            402
        //   398: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   401: athrow         
        //   402: iconst_1       
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: goto            414
        //   413: iconst_0       
        //   414: istore          19
        //   416: aload_0        
        //   417: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   420: iconst_0       
        //   421: anewarray       Ljava/lang/Object;
        //   424: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   427: iconst_0       
        //   428: anewarray       Ljava/lang/Object;
        //   431: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)I
        //   434: aload           11
        //   436: ifnonnull       459
        //   439: bipush          50
        //   441: if_icmpge       462
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: iconst_1       
        //   452: goto            459
        //   455: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   458: athrow         
        //   459: goto            463
        //   462: iconst_0       
        //   463: istore          20
        //   465: aload_0        
        //   466: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   476: iconst_0       
        //   477: anewarray       Ljava/lang/Object;
        //   480: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_U:([Ljava/lang/Object;)I
        //   483: aload           11
        //   485: ifnonnull       508
        //   488: bipush          40
        //   490: if_icmpge       511
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: iconst_1       
        //   501: goto            508
        //   504: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   507: athrow         
        //   508: goto            512
        //   511: iconst_0       
        //   512: istore          21
        //   514: aload_0        
        //   515: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   518: iconst_0       
        //   519: anewarray       Ljava/lang/Object;
        //   522: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   525: iconst_0       
        //   526: anewarray       Ljava/lang/Object;
        //   529: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yT:([Ljava/lang/Object;)Z
        //   532: istore          22
        //   534: iconst_0       
        //   535: anewarray       Ljava/lang/Object;
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   541: aload           11
        //   543: ifnonnull       613
        //   546: ifeq            592
        //   549: goto            556
        //   552: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   555: athrow         
        //   556: aload           14
        //   558: invokeinterface org/bukkit/entity/Boat.hasGravity:()Z
        //   563: aload           11
        //   565: lload_3        
        //   566: lconst_0       
        //   567: lcmp           
        //   568: iflt            615
        //   571: ifnonnull       613
        //   574: goto            581
        //   577: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   580: athrow         
        //   581: ifne            592
        //   584: goto            591
        //   587: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   590: athrow         
        //   591: return         
        //   592: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   595: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:()Ljava/util/Map;
        //   598: aload           14
        //   600: invokeinterface org/bukkit/entity/Boat.getEntityId:()I
        //   605: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   608: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   613: aload           11
        //   615: lload_3        
        //   616: lconst_0       
        //   617: lcmp           
        //   618: iflt            643
        //   621: ifnonnull       641
        //   624: ifeq            635
        //   627: goto            634
        //   630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   633: athrow         
        //   634: return         
        //   635: dload           15
        //   637: ldc2_w          0.01
        //   640: dcmpl          
        //   641: aload           11
        //   643: lload_3        
        //   644: lconst_0       
        //   645: lcmp           
        //   646: ifle            666
        //   649: ifnonnull       664
        //   652: ifle            967
        //   655: goto            662
        //   658: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   661: athrow         
        //   662: iload           18
        //   664: aload           11
        //   666: lload_3        
        //   667: lconst_0       
        //   668: lcmp           
        //   669: iflt            689
        //   672: ifnonnull       687
        //   675: ifne            967
        //   678: goto            685
        //   681: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   684: athrow         
        //   685: iload           17
        //   687: aload           11
        //   689: lload_3        
        //   690: lconst_0       
        //   691: lcmp           
        //   692: iflt            712
        //   695: ifnonnull       710
        //   698: ifne            967
        //   701: goto            708
        //   704: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   707: athrow         
        //   708: iload           19
        //   710: aload           11
        //   712: lload_3        
        //   713: lconst_0       
        //   714: lcmp           
        //   715: ifle            735
        //   718: ifnonnull       733
        //   721: ifne            967
        //   724: goto            731
        //   727: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   730: athrow         
        //   731: iload           20
        //   733: aload           11
        //   735: lload_3        
        //   736: lconst_0       
        //   737: lcmp           
        //   738: iflt            758
        //   741: ifnonnull       756
        //   744: ifne            967
        //   747: goto            754
        //   750: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   753: athrow         
        //   754: iload           21
        //   756: aload           11
        //   758: lload_3        
        //   759: lconst_0       
        //   760: lcmp           
        //   761: iflt            781
        //   764: ifnonnull       779
        //   767: ifne            967
        //   770: goto            777
        //   773: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   776: athrow         
        //   777: iload           22
        //   779: aload           11
        //   781: lload_3        
        //   782: lconst_0       
        //   783: lcmp           
        //   784: iflt            839
        //   787: ifnonnull       831
        //   790: ifeq            967
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: aload_0        
        //   801: lload           9
        //   803: iconst_1       
        //   804: anewarray       Ljava/lang/Object;
        //   807: dup_x2         
        //   808: dup_x2         
        //   809: pop            
        //   810: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   813: iconst_0       
        //   814: swap           
        //   815: aastore        
        //   816: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_p:([Ljava/lang/Object;)D
        //   819: aload_0        
        //   820: getfield        me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_A:D
        //   823: dcmpl          
        //   824: goto            831
        //   827: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   830: athrow         
        //   831: lload_3        
        //   832: lconst_0       
        //   833: lcmp           
        //   834: iflt            925
        //   837: aload           11
        //   839: ifnonnull       925
        //   842: ifle            982
        //   845: goto            852
        //   848: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   851: athrow         
        //   852: aload_0        
        //   853: new             Ljava/lang/StringBuilder;
        //   856: dup            
        //   857: invokespecial   java/lang/StringBuilder.<init>:()V
        //   860: getstatic       me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.b:Ljava/lang/String;
        //   863: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   866: dload           15
        //   868: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   871: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   874: lload           7
        //   876: iconst_2       
        //   877: anewarray       Ljava/lang/Object;
        //   880: dup_x2         
        //   881: dup_x2         
        //   882: pop            
        //   883: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   886: iconst_1       
        //   887: swap           
        //   888: aastore        
        //   889: dup_x1         
        //   890: swap           
        //   891: iconst_0       
        //   892: swap           
        //   893: aastore        
        //   894: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_s:([Ljava/lang/Object;)V
        //   897: aload           11
        //   899: lload_3        
        //   900: lconst_0       
        //   901: lcmp           
        //   902: ifle            964
        //   905: ifnonnull       956
        //   908: goto            915
        //   911: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   914: athrow         
        //   915: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yo:Z
        //   918: goto            925
        //   921: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   924: athrow         
        //   925: ifeq            982
        //   928: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   931: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   934: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   937: aload_0        
        //   938: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA;)Ljava/lang/Runnable;
        //   943: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   948: pop            
        //   949: goto            956
        //   952: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   955: athrow         
        //   956: lload_3        
        //   957: lconst_0       
        //   958: lcmp           
        //   959: ifle            975
        //   962: aload           11
        //   964: ifnull          982
        //   967: aload_0        
        //   968: iconst_0       
        //   969: anewarray       Ljava/lang/Object;
        //   972: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.Vulcan_f:([Ljava/lang/Object;)V
        //   975: goto            982
        //   978: invokestatic    me/frep/vulcan/spigot/check/impl/movement/boatfly/BoatFlyA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   981: athrow         
        //   982: return         
        //    StackMapTable: 00 67 FF 00 4D 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 00 01 07 00 18 03 49 07 00 18 43 01 03 60 07 00 18 03 52 07 00 18 43 07 00 55 4D 07 00 18 03 40 01 02 40 01 FF 00 22 00 0A 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 00 01 07 00 18 03 41 01 FF 00 4C 00 0C 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 27 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 01 07 00 18 03 54 07 00 18 43 01 45 07 00 18 03 00 54 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 00 45 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 07 00 57 03 01 01 01 01 01 01 00 02 01 07 00 3A 48 07 00 18 03 7A 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 47 07 00 3A 02 07 42 07 00 18 FF 00 03 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     88     91     95     Ljava/lang/RuntimeException;
        //  99     129    132    136    Ljava/lang/RuntimeException;
        //  126    152    155    159    Ljava/lang/RuntimeException;
        //  159    170    173    177    Ljava/lang/RuntimeException;
        //  204    214    217    221    Ljava/lang/RuntimeException;
        //  269    297    300    304    Ljava/lang/RuntimeException;
        //  292    305    308    312    Ljava/lang/RuntimeException;
        //  318    346    349    353    Ljava/lang/RuntimeException;
        //  341    354    357    361    Ljava/lang/RuntimeException;
        //  367    395    398    402    Ljava/lang/RuntimeException;
        //  390    403    406    410    Ljava/lang/RuntimeException;
        //  416    444    447    451    Ljava/lang/RuntimeException;
        //  439    452    455    459    Ljava/lang/RuntimeException;
        //  465    493    496    500    Ljava/lang/RuntimeException;
        //  488    501    504    508    Ljava/lang/RuntimeException;
        //  534    549    552    556    Ljava/lang/RuntimeException;
        //  546    574    577    581    Ljava/lang/RuntimeException;
        //  556    584    587    591    Ljava/lang/RuntimeException;
        //  613    627    630    634    Ljava/lang/RuntimeException;
        //  641    655    658    662    Ljava/lang/RuntimeException;
        //  664    678    681    685    Ljava/lang/RuntimeException;
        //  687    701    704    708    Ljava/lang/RuntimeException;
        //  710    724    727    731    Ljava/lang/RuntimeException;
        //  733    747    750    754    Ljava/lang/RuntimeException;
        //  756    770    773    777    Ljava/lang/RuntimeException;
        //  779    793    796    800    Ljava/lang/RuntimeException;
        //  790    824    827    831    Ljava/lang/RuntimeException;
        //  831    845    848    852    Ljava/lang/RuntimeException;
        //  842    908    911    915    Ljava/lang/RuntimeException;
        //  852    918    921    925    Ljava/lang/RuntimeException;
        //  925    949    952    956    Ljava/lang/RuntimeException;
        //  956    975    978    982    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0556:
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 75);
        final char[] charArray = "JG\u0002g[i_".toCharArray();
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
                        case 0 -> 101;
                        case 1 -> 105;
                        case 2 -> 37;
                        case 3 -> 88;
                        case 4 -> 113;
                        case 5 -> 123;
                        default -> 41;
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
