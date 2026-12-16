// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'V', complexType = "Null Vehicle", description = "Spoofed SteerVehicle packets.")
public class BadPacketsV extends AbstractCheck
{
    private static final String[] b;
    
    public BadPacketsV(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          56857080497635
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          38415638806639
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           5
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_k:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       922
        //    85: ifeq            896
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    99: lload_3        
        //   100: lconst_0       
        //   101: lcmp           
        //   102: iflt            154
        //   105: aload           15
        //   107: ifnonnull       154
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: anewarray       Ljava/lang/Object;
        //   121: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_H:([Ljava/lang/Object;)J
        //   131: ldc2_w          1500
        //   134: lcmp           
        //   135: ifle            150
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: return         
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //   168: lload_3        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            214
        //   174: aload           15
        //   176: ifnonnull       214
        //   179: ifnull          238
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload_0        
        //   190: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   193: iconst_0       
        //   194: anewarray       Ljava/lang/Object;
        //   197: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   200: iconst_0       
        //   201: anewarray       Ljava/lang/Object;
        //   204: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //   207: goto            214
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: invokeinterface java/util/List.isEmpty:()Z
        //   219: aload           15
        //   221: ifnonnull       235
        //   224: ifeq            238
        //   227: goto            234
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: iconst_1       
        //   235: goto            239
        //   238: iconst_0       
        //   239: istore          16
        //   241: aload_0        
        //   242: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   252: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   257: ifnonnull       268
        //   260: iconst_1       
        //   261: goto            269
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iconst_0       
        //   269: istore          17
        //   271: aload_0        
        //   272: iconst_3       
        //   273: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   276: dup            
        //   277: iconst_0       
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   281: aastore        
        //   282: dup            
        //   283: iconst_1       
        //   284: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   287: aastore        
        //   288: dup            
        //   289: iconst_2       
        //   290: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   293: aastore        
        //   294: lload           11
        //   296: iconst_2       
        //   297: anewarray       Ljava/lang/Object;
        //   300: dup_x2         
        //   301: dup_x2         
        //   302: pop            
        //   303: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   306: iconst_1       
        //   307: swap           
        //   308: aastore        
        //   309: dup_x1         
        //   310: swap           
        //   311: iconst_0       
        //   312: swap           
        //   313: aastore        
        //   314: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_H:([Ljava/lang/Object;)Z
        //   317: istore          18
        //   319: iconst_0       
        //   320: anewarray       Ljava/lang/Object;
        //   323: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_L:([Ljava/lang/Object;)Z
        //   326: ifeq            418
        //   329: aload_0        
        //   330: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   333: iconst_0       
        //   334: anewarray       Ljava/lang/Object;
        //   337: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   340: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   345: lload_3        
        //   346: lconst_0       
        //   347: lcmp           
        //   348: iflt            396
        //   351: aload           15
        //   353: ifnonnull       396
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: ifnull          418
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   377: iconst_0       
        //   378: anewarray       Ljava/lang/Object;
        //   381: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   384: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: instanceof      Lorg/bukkit/entity/ArmorStand;
        //   399: aload           15
        //   401: ifnonnull       415
        //   404: ifeq            418
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: iconst_1       
        //   415: goto            419
        //   418: iconst_0       
        //   419: istore          19
        //   421: aload_0        
        //   422: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   425: iconst_0       
        //   426: anewarray       Ljava/lang/Object;
        //   429: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   432: iconst_0       
        //   433: anewarray       Ljava/lang/Object;
        //   436: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)Z
        //   439: istore          20
        //   441: aload_0        
        //   442: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   445: iconst_0       
        //   446: anewarray       Ljava/lang/Object;
        //   449: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   452: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   457: lload_3        
        //   458: lconst_0       
        //   459: lcmp           
        //   460: ifle            501
        //   463: aload           15
        //   465: ifnonnull       501
        //   468: ifnull          523
        //   471: goto            478
        //   474: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   477: athrow         
        //   478: aload_0        
        //   479: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   482: iconst_0       
        //   483: anewarray       Ljava/lang/Object;
        //   486: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   489: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   494: goto            501
        //   497: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: instanceof      Lorg/bukkit/entity/Player;
        //   504: aload           15
        //   506: ifnonnull       520
        //   509: ifeq            523
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: iconst_1       
        //   520: goto            524
        //   523: iconst_0       
        //   524: istore          21
        //   526: iload           17
        //   528: aload           15
        //   530: lload_3        
        //   531: lconst_0       
        //   532: lcmp           
        //   533: ifle            553
        //   536: ifnonnull       551
        //   539: ifeq            876
        //   542: goto            549
        //   545: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   548: athrow         
        //   549: iload           16
        //   551: aload           15
        //   553: lload_3        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            576
        //   559: ifnonnull       574
        //   562: ifeq            876
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: iload           19
        //   574: aload           15
        //   576: lload_3        
        //   577: lconst_0       
        //   578: lcmp           
        //   579: iflt            599
        //   582: ifnonnull       597
        //   585: ifne            876
        //   588: goto            595
        //   591: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   594: athrow         
        //   595: iload           18
        //   597: aload           15
        //   599: lload_3        
        //   600: lconst_0       
        //   601: lcmp           
        //   602: iflt            622
        //   605: ifnonnull       620
        //   608: ifne            876
        //   611: goto            618
        //   614: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   617: athrow         
        //   618: iload           21
        //   620: aload           15
        //   622: lload_3        
        //   623: lconst_0       
        //   624: lcmp           
        //   625: ifle            645
        //   628: ifnonnull       643
        //   631: ifne            876
        //   634: goto            641
        //   637: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   640: athrow         
        //   641: iload           20
        //   643: aload           15
        //   645: lload_3        
        //   646: lconst_0       
        //   647: lcmp           
        //   648: ifle            703
        //   651: ifnonnull       695
        //   654: ifne            876
        //   657: goto            664
        //   660: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   663: athrow         
        //   664: aload_0        
        //   665: lload           13
        //   667: iconst_1       
        //   668: anewarray       Ljava/lang/Object;
        //   671: dup_x2         
        //   672: dup_x2         
        //   673: pop            
        //   674: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   677: iconst_0       
        //   678: swap           
        //   679: aastore        
        //   680: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_p:([Ljava/lang/Object;)D
        //   683: aload_0        
        //   684: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_A:D
        //   687: dcmpl          
        //   688: goto            695
        //   691: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   694: athrow         
        //   695: lload_3        
        //   696: lconst_0       
        //   697: lcmp           
        //   698: iflt            834
        //   701: aload           15
        //   703: ifnonnull       834
        //   706: ifle            891
        //   709: goto            716
        //   712: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   715: athrow         
        //   716: aload_0        
        //   717: new             Ljava/lang/StringBuilder;
        //   720: dup            
        //   721: invokespecial   java/lang/StringBuilder.<init>:()V
        //   724: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.b:[Ljava/lang/String;
        //   727: iconst_0       
        //   728: aaload         
        //   729: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   732: aload_0        
        //   733: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   736: iconst_0       
        //   737: anewarray       Ljava/lang/Object;
        //   740: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   743: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   748: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   751: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.b:[Ljava/lang/String;
        //   754: iconst_1       
        //   755: aaload         
        //   756: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   759: aload_0        
        //   760: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   763: iconst_0       
        //   764: anewarray       Ljava/lang/Object;
        //   767: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   770: iconst_0       
        //   771: anewarray       Ljava/lang/Object;
        //   774: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //   777: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   780: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   783: lload           7
        //   785: iconst_2       
        //   786: anewarray       Ljava/lang/Object;
        //   789: dup_x2         
        //   790: dup_x2         
        //   791: pop            
        //   792: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   795: iconst_1       
        //   796: swap           
        //   797: aastore        
        //   798: dup_x1         
        //   799: swap           
        //   800: iconst_0       
        //   801: swap           
        //   802: aastore        
        //   803: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_s:([Ljava/lang/Object;)V
        //   806: aload           15
        //   808: lload_3        
        //   809: lconst_0       
        //   810: lcmp           
        //   811: iflt            867
        //   814: ifnonnull       865
        //   817: goto            824
        //   820: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   823: athrow         
        //   824: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_k:Z
        //   827: goto            834
        //   830: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   833: athrow         
        //   834: ifeq            891
        //   837: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   840: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   843: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   846: aload_0        
        //   847: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV;)Ljava/lang/Runnable;
        //   852: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   857: pop            
        //   858: goto            865
        //   861: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   864: athrow         
        //   865: aload           15
        //   867: lload_3        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: iflt            893
        //   873: ifnull          891
        //   876: aload_0        
        //   877: iconst_0       
        //   878: anewarray       Ljava/lang/Object;
        //   881: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_f:([Ljava/lang/Object;)V
        //   884: goto            891
        //   887: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   890: athrow         
        //   891: aload           15
        //   893: ifnull          953
        //   896: aload_2        
        //   897: lload           9
        //   899: iconst_1       
        //   900: anewarray       Ljava/lang/Object;
        //   903: dup_x2         
        //   904: dup_x2         
        //   905: pop            
        //   906: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   909: iconst_0       
        //   910: swap           
        //   911: aastore        
        //   912: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: ifeq            953
        //   925: aload_0        
        //   926: ldc2_w          0.045
        //   929: iconst_1       
        //   930: anewarray       Ljava/lang/Object;
        //   933: dup_x2         
        //   934: dup_x2         
        //   935: pop            
        //   936: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   939: iconst_0       
        //   940: swap           
        //   941: aastore        
        //   942: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.Vulcan_d:([Ljava/lang/Object;)D
        //   945: pop2           
        //   946: goto            953
        //   949: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   952: athrow         
        //   953: return         
        //    StackMapTable: 00 54 FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 51 07 00 18 43 07 00 48 57 07 00 18 03 40 07 00 18 03 43 07 00 48 5E 07 00 18 03 54 07 00 18 43 07 00 60 4F 07 00 18 03 40 01 02 40 01 FF 00 18 00 0B 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 00 01 07 00 18 03 40 01 FF 00 59 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 00 01 07 00 18 43 07 00 83 45 07 00 18 03 52 07 00 18 43 07 00 83 4D 07 00 18 03 40 01 02 40 01 FF 00 36 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 00 01 07 00 18 03 52 07 00 18 43 07 00 83 4D 07 00 18 03 40 01 02 40 01 FF 00 14 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 01 01 01 01 00 02 01 07 00 3E 48 07 00 18 03 F7 00 67 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3E 08 4A 07 00 18 03 41 07 00 3E FF 00 02 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 00 55 07 00 18 43 01 5A 07 00 18 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     110    113    117    Ljava/lang/RuntimeException;
        //  95     138    141    145    Ljava/lang/RuntimeException;
        //  117    146    146    150    Ljava/lang/RuntimeException;
        //  154    182    185    189    Ljava/lang/RuntimeException;
        //  179    207    210    214    Ljava/lang/RuntimeException;
        //  214    227    230    234    Ljava/lang/RuntimeException;
        //  241    264    264    268    Ljava/lang/RuntimeException;
        //  319    356    359    363    Ljava/lang/RuntimeException;
        //  329    366    369    373    Ljava/lang/RuntimeException;
        //  363    389    392    396    Ljava/lang/RuntimeException;
        //  396    407    410    414    Ljava/lang/RuntimeException;
        //  441    471    474    478    Ljava/lang/RuntimeException;
        //  468    494    497    501    Ljava/lang/RuntimeException;
        //  501    512    515    519    Ljava/lang/RuntimeException;
        //  526    542    545    549    Ljava/lang/RuntimeException;
        //  551    565    568    572    Ljava/lang/RuntimeException;
        //  574    588    591    595    Ljava/lang/RuntimeException;
        //  597    611    614    618    Ljava/lang/RuntimeException;
        //  620    634    637    641    Ljava/lang/RuntimeException;
        //  643    657    660    664    Ljava/lang/RuntimeException;
        //  654    688    691    695    Ljava/lang/RuntimeException;
        //  695    709    712    716    Ljava/lang/RuntimeException;
        //  706    817    820    824    Ljava/lang/RuntimeException;
        //  716    827    830    834    Ljava/lang/RuntimeException;
        //  834    858    861    865    Ljava/lang/RuntimeException;
        //  865    884    887    891    Ljava/lang/RuntimeException;
        //  891    915    918    922    Ljava/lang/RuntimeException;
        //  922    946    949    953    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
        final int length = (s = "5c6\u0002\fD6~\ncc0\u001f\u0006\\:&uc").length();
        int char1 = 8;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 63);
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
                                case 0 -> 124;
                                case 1 -> 57;
                                case 2 -> 97;
                                case 3 -> 84;
                                case 4 -> 80;
                                case 5 -> 23;
                                default -> 108;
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
