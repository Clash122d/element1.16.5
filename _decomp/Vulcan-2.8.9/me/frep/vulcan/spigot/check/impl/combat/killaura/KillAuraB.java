// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'B', complexType = "Acceleration", experimental = false, description = "Invalid acceleration.")
public class KillAuraB extends AbstractCheck
{
    private static final String b;
    
    public KillAuraB(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          487416504364
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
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
        //    55: dup2           
        //    56: ldc2_w          8846368903252
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    66: astore          17
        //    68: aload_2        
        //    69: lload           9
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    87: aload           17
        //    89: ifnonnull       129
        //    92: ifeq            842
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: aload           17
        //   105: ifnonnull       141
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_j:([Ljava/lang/Object;)I
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: iconst_3       
        //   130: if_icmpge       842
        //   133: aload_0        
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   158: dstore          18
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)D
        //   178: dstore          20
        //   180: aload_0        
        //   181: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   184: lload           5
        //   186: dup2_x1        
        //   187: pop2           
        //   188: ldc             0.21
        //   190: iconst_3       
        //   191: anewarray       Ljava/lang/Object;
        //   194: dup_x1         
        //   195: swap           
        //   196: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   199: iconst_2       
        //   200: swap           
        //   201: aastore        
        //   202: dup_x1         
        //   203: swap           
        //   204: iconst_1       
        //   205: swap           
        //   206: aastore        
        //   207: dup_x2         
        //   208: dup_x2         
        //   209: pop            
        //   210: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   213: iconst_0       
        //   214: swap           
        //   215: aastore        
        //   216: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   219: fstore          22
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   239: lstore          23
        //   241: aload_0        
        //   242: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:([Ljava/lang/Object;)Z
        //   259: istore          25
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   279: lload_3        
        //   280: lconst_0       
        //   281: lcmp           
        //   282: ifle            325
        //   285: aload           17
        //   287: ifnonnull       325
        //   290: ifnull          347
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload_0        
        //   301: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   304: iconst_0       
        //   305: anewarray       Ljava/lang/Object;
        //   308: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: instanceof      Lorg/bukkit/entity/Player;
        //   328: aload           17
        //   330: ifnonnull       344
        //   333: ifeq            347
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: iconst_1       
        //   344: goto            348
        //   347: iconst_0       
        //   348: istore          26
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   354: iconst_0       
        //   355: anewarray       Ljava/lang/Object;
        //   358: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   361: lload           15
        //   363: dup2_x1        
        //   364: pop2           
        //   365: iconst_2       
        //   366: anewarray       Ljava/lang/Object;
        //   369: dup_x1         
        //   370: swap           
        //   371: iconst_1       
        //   372: swap           
        //   373: aastore        
        //   374: dup_x2         
        //   375: dup_x2         
        //   376: pop            
        //   377: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   380: iconst_0       
        //   381: swap           
        //   382: aastore        
        //   383: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   386: lload_3        
        //   387: lconst_0       
        //   388: lcmp           
        //   389: iflt            450
        //   392: aload           17
        //   394: ifnonnull       450
        //   397: ifnull          475
        //   400: goto            407
        //   403: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   406: athrow         
        //   407: aload_0        
        //   408: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   418: lload           15
        //   420: dup2_x1        
        //   421: pop2           
        //   422: iconst_2       
        //   423: anewarray       Ljava/lang/Object;
        //   426: dup_x1         
        //   427: swap           
        //   428: iconst_1       
        //   429: swap           
        //   430: aastore        
        //   431: dup_x2         
        //   432: dup_x2         
        //   433: pop            
        //   434: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   437: iconst_0       
        //   438: swap           
        //   439: aastore        
        //   440: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   443: goto            450
        //   446: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.v_1_9:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   453: invokevirtual   io/github/repooper/packetevents/utils/player/ClientVersion.Vulcan_q:(Lio/github/repooper/packetevents/utils/player/ClientVersion;)Z
        //   456: aload           17
        //   458: ifnonnull       472
        //   461: ifeq            475
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: iconst_1       
        //   472: goto            476
        //   475: iconst_0       
        //   476: istore          27
        //   478: aload_0        
        //   479: iconst_1       
        //   480: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   483: dup            
        //   484: iconst_0       
        //   485: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   488: aastore        
        //   489: lload           11
        //   491: iconst_2       
        //   492: anewarray       Ljava/lang/Object;
        //   495: dup_x2         
        //   496: dup_x2         
        //   497: pop            
        //   498: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   501: iconst_1       
        //   502: swap           
        //   503: aastore        
        //   504: dup_x1         
        //   505: swap           
        //   506: iconst_0       
        //   507: swap           
        //   508: aastore        
        //   509: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_H:([Ljava/lang/Object;)Z
        //   512: istore          28
        //   514: dload           20
        //   516: ldc2_w          0.0025
        //   519: dcmpg          
        //   520: aload           17
        //   522: lload_3        
        //   523: lconst_0       
        //   524: lcmp           
        //   525: ifle            545
        //   528: ifnonnull       543
        //   531: ifge            676
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: iload           25
        //   543: aload           17
        //   545: lload_3        
        //   546: lconst_0       
        //   547: lcmp           
        //   548: iflt            579
        //   551: ifnonnull       577
        //   554: ifeq            676
        //   557: goto            564
        //   560: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   563: athrow         
        //   564: dload           18
        //   566: fload           22
        //   568: f2d            
        //   569: dcmpl          
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   576: athrow         
        //   577: aload           17
        //   579: lload_3        
        //   580: lconst_0       
        //   581: lcmp           
        //   582: iflt            613
        //   585: ifnonnull       611
        //   588: ifle            676
        //   591: goto            598
        //   594: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   597: athrow         
        //   598: lload           23
        //   600: ldc2_w          500
        //   603: lcmp           
        //   604: goto            611
        //   607: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   610: athrow         
        //   611: aload           17
        //   613: lload_3        
        //   614: lconst_0       
        //   615: lcmp           
        //   616: ifle            636
        //   619: ifnonnull       634
        //   622: ifge            676
        //   625: goto            632
        //   628: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   631: athrow         
        //   632: iload           26
        //   634: aload           17
        //   636: lload_3        
        //   637: lconst_0       
        //   638: lcmp           
        //   639: iflt            659
        //   642: ifnonnull       657
        //   645: ifeq            676
        //   648: goto            655
        //   651: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: iload           27
        //   657: aload           17
        //   659: ifnonnull       673
        //   662: ifeq            676
        //   665: goto            672
        //   668: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   671: athrow         
        //   672: iconst_1       
        //   673: goto            677
        //   676: iconst_0       
        //   677: istore          29
        //   679: iload           29
        //   681: aload           17
        //   683: lload_3        
        //   684: lconst_0       
        //   685: lcmp           
        //   686: iflt            706
        //   689: ifnonnull       704
        //   692: ifeq            827
        //   695: goto            702
        //   698: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   701: athrow         
        //   702: iload           28
        //   704: aload           17
        //   706: ifnonnull       768
        //   709: ifne            827
        //   712: goto            719
        //   715: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   718: athrow         
        //   719: aload_0        
        //   720: aload           17
        //   722: lload_3        
        //   723: lconst_0       
        //   724: lcmp           
        //   725: iflt            813
        //   728: ifnonnull       772
        //   731: goto            738
        //   734: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   737: athrow         
        //   738: lload           13
        //   740: iconst_1       
        //   741: anewarray       Ljava/lang/Object;
        //   744: dup_x2         
        //   745: dup_x2         
        //   746: pop            
        //   747: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   750: iconst_0       
        //   751: swap           
        //   752: aastore        
        //   753: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_p:([Ljava/lang/Object;)D
        //   756: aload_0        
        //   757: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_A:D
        //   760: dcmpl          
        //   761: goto            768
        //   764: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   767: athrow         
        //   768: ifle            842
        //   771: aload_0        
        //   772: new             Ljava/lang/StringBuilder;
        //   775: dup            
        //   776: invokespecial   java/lang/StringBuilder.<init>:()V
        //   779: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.b:Ljava/lang/String;
        //   782: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   785: dload           20
        //   787: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   790: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   793: lload           7
        //   795: iconst_2       
        //   796: anewarray       Ljava/lang/Object;
        //   799: dup_x2         
        //   800: dup_x2         
        //   801: pop            
        //   802: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   805: iconst_1       
        //   806: swap           
        //   807: aastore        
        //   808: dup_x1         
        //   809: swap           
        //   810: iconst_0       
        //   811: swap           
        //   812: aastore        
        //   813: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_s:([Ljava/lang/Object;)V
        //   816: lload_3        
        //   817: lconst_0       
        //   818: lcmp           
        //   819: ifle            835
        //   822: aload           17
        //   824: ifnull          842
        //   827: aload_0        
        //   828: iconst_0       
        //   829: anewarray       Ljava/lang/Object;
        //   832: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.Vulcan_f:([Ljava/lang/Object;)V
        //   835: goto            842
        //   838: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   841: athrow         
        //   842: return         
        //    StackMapTable: 00 45 FF 00 62 00 0B 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 9A 00 10 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 00 01 07 00 1A 03 54 07 00 1A 43 07 00 87 4D 07 00 1A 03 40 01 02 40 01 FF 00 36 00 11 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 00 01 07 00 1A 03 66 07 00 1A 43 07 00 93 50 07 00 1A 03 40 01 02 40 01 FF 00 3C 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 02 01 07 00 42 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 02 01 07 00 42 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 02 01 07 00 42 4E 07 00 1A 03 41 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 02 01 07 00 42 4E 07 00 1A 03 41 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 00 02 01 07 00 42 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 14 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 01 00 02 01 07 00 42 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 28 00 14 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 03 03 02 04 01 01 01 01 01 00 02 07 00 02 07 00 40 0D 07 42 07 00 1A FF 00 03 00 0B 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     108    111    115    Ljava/lang/RuntimeException;
        //  102    122    125    129    Ljava/lang/RuntimeException;
        //  129    134    137    141    Ljava/lang/RuntimeException;
        //  261    293    296    300    Ljava/lang/RuntimeException;
        //  290    318    321    325    Ljava/lang/RuntimeException;
        //  325    336    339    343    Ljava/lang/RuntimeException;
        //  350    400    403    407    Ljava/lang/RuntimeException;
        //  397    443    446    450    Ljava/lang/RuntimeException;
        //  450    464    467    471    Ljava/lang/RuntimeException;
        //  514    534    537    541    Ljava/lang/RuntimeException;
        //  543    557    560    564    Ljava/lang/RuntimeException;
        //  554    570    573    577    Ljava/lang/RuntimeException;
        //  577    591    594    598    Ljava/lang/RuntimeException;
        //  588    604    607    611    Ljava/lang/RuntimeException;
        //  611    625    628    632    Ljava/lang/RuntimeException;
        //  634    648    651    655    Ljava/lang/RuntimeException;
        //  657    665    668    672    Ljava/lang/RuntimeException;
        //  679    695    698    702    Ljava/lang/RuntimeException;
        //  704    712    715    719    Ljava/lang/RuntimeException;
        //  709    731    734    738    Ljava/lang/RuntimeException;
        //  719    761    764    768    Ljava/lang/RuntimeException;
        //  772    835    838    842    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
        final int n = n2 = (n3 = 55);
        final char[] charArray = "b ".toCharArray();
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
                        case 0 -> 52;
                        case 1 -> 42;
                        case 2 -> 89;
                        case 3 -> 72;
                        case 4 -> 36;
                        case 5 -> 46;
                        default -> 12;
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
