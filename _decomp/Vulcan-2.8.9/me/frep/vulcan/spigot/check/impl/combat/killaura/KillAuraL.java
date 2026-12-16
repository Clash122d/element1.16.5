// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'L', complexType = "Strafe", experimental = true, description = "Impossible strafe.")
public class KillAuraL extends AbstractCheck
{
    private static AbstractCheck[] Vulcan_t;
    private static final String[] b;
    
    public KillAuraL(final Vulcan_eR vulcan_eR) {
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
        //    92: ifeq            1020
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: aload           17
        //   105: ifnonnull       141
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_j:([Ljava/lang/Object;)I
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: iconst_3       
        //   130: if_icmpge       1020
        //   133: aload_0        
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   158: dstore          18
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)D
        //   178: dstore          20
        //   180: aload_0        
        //   181: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   184: lload           5
        //   186: dup2_x1        
        //   187: pop2           
        //   188: ldc             0.275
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
        //   222: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   239: lstore          23
        //   241: aload_0        
        //   242: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:([Ljava/lang/Object;)Z
        //   259: istore          25
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   279: lload_3        
        //   280: lconst_0       
        //   281: lcmp           
        //   282: iflt            325
        //   285: aload           17
        //   287: ifnonnull       325
        //   290: ifnull          347
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload_0        
        //   301: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   304: iconst_0       
        //   305: anewarray       Ljava/lang/Object;
        //   308: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: instanceof      Lorg/bukkit/entity/Player;
        //   328: aload           17
        //   330: ifnonnull       344
        //   333: ifeq            347
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: iconst_1       
        //   344: goto            348
        //   347: iconst_0       
        //   348: istore          26
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   389: ifle            450
        //   392: aload           17
        //   394: ifnonnull       450
        //   397: ifnull          475
        //   400: goto            407
        //   403: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   406: athrow         
        //   407: aload_0        
        //   408: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   446: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.v_1_9:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   453: invokevirtual   io/github/repooper/packetevents/utils/player/ClientVersion.Vulcan_q:(Lio/github/repooper/packetevents/utils/player/ClientVersion;)Z
        //   456: aload           17
        //   458: ifnonnull       472
        //   461: ifeq            475
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: iconst_1       
        //   472: goto            476
        //   475: iconst_0       
        //   476: istore          27
        //   478: aload_0        
        //   479: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   482: iconst_0       
        //   483: anewarray       Ljava/lang/Object;
        //   486: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   489: invokeinterface org/bukkit/entity/Player.getMaximumNoDamageTicks:()I
        //   494: aload           17
        //   496: ifnonnull       599
        //   499: bipush          18
        //   501: if_icmplt       591
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: iload           26
        //   513: aload           17
        //   515: lload_3        
        //   516: lconst_0       
        //   517: lcmp           
        //   518: iflt            576
        //   521: ifnonnull       574
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: ifeq            602
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: aload_0        
        //   542: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   545: iconst_0       
        //   546: anewarray       Ljava/lang/Object;
        //   549: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   552: iconst_0       
        //   553: anewarray       Ljava/lang/Object;
        //   556: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   559: checkcast       Lorg/bukkit/entity/Player;
        //   562: invokeinterface org/bukkit/entity/Player.getMaximumNoDamageTicks:()I
        //   567: goto            574
        //   570: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: aload           17
        //   576: ifnonnull       599
        //   579: bipush          18
        //   581: if_icmpge       602
        //   584: goto            591
        //   587: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   590: athrow         
        //   591: iconst_1       
        //   592: goto            599
        //   595: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   598: athrow         
        //   599: goto            603
        //   602: iconst_0       
        //   603: istore          28
        //   605: aload_0        
        //   606: iconst_1       
        //   607: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   610: dup            
        //   611: iconst_0       
        //   612: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   615: aastore        
        //   616: lload           11
        //   618: iconst_2       
        //   619: anewarray       Ljava/lang/Object;
        //   622: dup_x2         
        //   623: dup_x2         
        //   624: pop            
        //   625: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   628: iconst_1       
        //   629: swap           
        //   630: aastore        
        //   631: dup_x1         
        //   632: swap           
        //   633: iconst_0       
        //   634: swap           
        //   635: aastore        
        //   636: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_H:([Ljava/lang/Object;)Z
        //   639: istore          29
        //   641: dload           20
        //   643: ldc2_w          0.0025
        //   646: dcmpg          
        //   647: aload           17
        //   649: lload_3        
        //   650: lconst_0       
        //   651: lcmp           
        //   652: iflt            672
        //   655: ifnonnull       670
        //   658: ifge            803
        //   661: goto            668
        //   664: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   667: athrow         
        //   668: iload           25
        //   670: aload           17
        //   672: lload_3        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: iflt            706
        //   678: ifnonnull       704
        //   681: ifne            803
        //   684: goto            691
        //   687: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   690: athrow         
        //   691: dload           18
        //   693: fload           22
        //   695: f2d            
        //   696: dcmpl          
        //   697: goto            704
        //   700: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: aload           17
        //   706: lload_3        
        //   707: lconst_0       
        //   708: lcmp           
        //   709: ifle            740
        //   712: ifnonnull       738
        //   715: ifle            803
        //   718: goto            725
        //   721: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: lload           23
        //   727: ldc2_w          500
        //   730: lcmp           
        //   731: goto            738
        //   734: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   737: athrow         
        //   738: aload           17
        //   740: lload_3        
        //   741: lconst_0       
        //   742: lcmp           
        //   743: ifle            763
        //   746: ifnonnull       761
        //   749: ifge            803
        //   752: goto            759
        //   755: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   758: athrow         
        //   759: iload           26
        //   761: aload           17
        //   763: lload_3        
        //   764: lconst_0       
        //   765: lcmp           
        //   766: ifle            786
        //   769: ifnonnull       784
        //   772: ifeq            803
        //   775: goto            782
        //   778: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   781: athrow         
        //   782: iload           27
        //   784: aload           17
        //   786: ifnonnull       800
        //   789: ifeq            803
        //   792: goto            799
        //   795: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   798: athrow         
        //   799: iconst_1       
        //   800: goto            804
        //   803: iconst_0       
        //   804: istore          30
        //   806: iload           30
        //   808: aload           17
        //   810: lload_3        
        //   811: lconst_0       
        //   812: lcmp           
        //   813: ifle            833
        //   816: ifnonnull       831
        //   819: ifeq            1005
        //   822: goto            829
        //   825: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   828: athrow         
        //   829: iload           29
        //   831: aload           17
        //   833: lload_3        
        //   834: lconst_0       
        //   835: lcmp           
        //   836: iflt            856
        //   839: ifnonnull       854
        //   842: ifne            1005
        //   845: goto            852
        //   848: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   851: athrow         
        //   852: iload           28
        //   854: aload           17
        //   856: ifnonnull       918
        //   859: ifne            1005
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: aload_0        
        //   870: aload           17
        //   872: lload_3        
        //   873: lconst_0       
        //   874: lcmp           
        //   875: iflt            991
        //   878: ifnonnull       922
        //   881: goto            888
        //   884: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   887: athrow         
        //   888: lload           13
        //   890: iconst_1       
        //   891: anewarray       Ljava/lang/Object;
        //   894: dup_x2         
        //   895: dup_x2         
        //   896: pop            
        //   897: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   900: iconst_0       
        //   901: swap           
        //   902: aastore        
        //   903: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_p:([Ljava/lang/Object;)D
        //   906: aload_0        
        //   907: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_A:D
        //   910: dcmpl          
        //   911: goto            918
        //   914: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   917: athrow         
        //   918: ifle            1020
        //   921: aload_0        
        //   922: new             Ljava/lang/StringBuilder;
        //   925: dup            
        //   926: invokespecial   java/lang/StringBuilder.<init>:()V
        //   929: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.b:[Ljava/lang/String;
        //   932: iconst_1       
        //   933: aaload         
        //   934: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   937: dload           18
        //   939: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   942: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.b:[Ljava/lang/String;
        //   945: iconst_0       
        //   946: aaload         
        //   947: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   950: dload           20
        //   952: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   955: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.b:[Ljava/lang/String;
        //   958: iconst_2       
        //   959: aaload         
        //   960: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   963: lload           23
        //   965: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   968: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   971: lload           7
        //   973: iconst_2       
        //   974: anewarray       Ljava/lang/Object;
        //   977: dup_x2         
        //   978: dup_x2         
        //   979: pop            
        //   980: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   983: iconst_1       
        //   984: swap           
        //   985: aastore        
        //   986: dup_x1         
        //   987: swap           
        //   988: iconst_0       
        //   989: swap           
        //   990: aastore        
        //   991: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_s:([Ljava/lang/Object;)V
        //   994: lload_3        
        //   995: lconst_0       
        //   996: lcmp           
        //   997: ifle            1013
        //  1000: aload           17
        //  1002: ifnull          1020
        //  1005: aload_0        
        //  1006: iconst_0       
        //  1007: anewarray       Ljava/lang/Object;
        //  1010: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_f:([Ljava/lang/Object;)V
        //  1013: goto            1020
        //  1016: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1019: athrow         
        //  1020: return         
        //    StackMapTable: 00 58 FF 00 62 00 0B 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 00 01 07 00 1C 03 48 07 00 1C 43 07 00 02 49 07 00 1C 43 01 47 07 00 1C 43 07 00 02 FF 00 9A 00 10 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 00 01 07 00 1C 03 54 07 00 1C 43 07 00 86 4D 07 00 1C 03 40 01 02 40 01 FF 00 36 00 11 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 00 01 07 00 1C 03 66 07 00 1C 43 07 00 92 50 07 00 1C 03 40 01 02 40 01 FF 00 1E 00 12 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 00 01 07 00 1C 03 4F 07 00 1C 43 01 45 07 00 1C 03 5C 07 00 1C 43 01 FF 00 01 00 12 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 00 02 01 07 00 41 4A 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 3C 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 01 07 00 1C 03 41 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 02 01 07 00 41 4E 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 02 01 07 00 41 4E 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 02 01 07 00 41 4E 07 00 1C 03 41 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 02 01 07 00 41 4E 07 00 1C 03 41 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 00 02 01 07 00 41 48 07 00 1C 03 40 01 02 40 01 FF 00 14 00 15 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 01 00 01 07 00 1C 03 41 01 FF 00 01 00 15 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 01 00 02 01 07 00 41 4E 07 00 1C 03 41 01 FF 00 01 00 15 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 01 00 02 01 07 00 41 48 07 00 1C 03 4E 07 00 1C 43 07 00 02 59 07 00 1C 43 01 43 07 00 02 FF 00 44 00 15 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 03 03 02 04 01 01 01 01 01 01 00 02 07 00 02 07 00 40 0D 07 42 07 00 1C FF 00 03 00 0B 07 00 02 07 00 40 07 00 24 04 04 04 04 04 04 04 07 00 41 00 00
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
        //  478    504    507    511    Ljava/lang/RuntimeException;
        //  499    524    527    531    Ljava/lang/RuntimeException;
        //  511    534    537    541    Ljava/lang/RuntimeException;
        //  531    567    570    574    Ljava/lang/RuntimeException;
        //  574    584    587    591    Ljava/lang/RuntimeException;
        //  579    592    595    599    Ljava/lang/RuntimeException;
        //  641    661    664    668    Ljava/lang/RuntimeException;
        //  670    684    687    691    Ljava/lang/RuntimeException;
        //  681    697    700    704    Ljava/lang/RuntimeException;
        //  704    718    721    725    Ljava/lang/RuntimeException;
        //  715    731    734    738    Ljava/lang/RuntimeException;
        //  738    752    755    759    Ljava/lang/RuntimeException;
        //  761    775    778    782    Ljava/lang/RuntimeException;
        //  784    792    795    799    Ljava/lang/RuntimeException;
        //  806    822    825    829    Ljava/lang/RuntimeException;
        //  831    845    848    852    Ljava/lang/RuntimeException;
        //  854    862    865    869    Ljava/lang/RuntimeException;
        //  859    881    884    888    Ljava/lang/RuntimeException;
        //  869    911    914    918    Ljava/lang/RuntimeException;
        //  922    1013   1016   1020   Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_C(final AbstractCheck[] vulcan_t) {
        KillAuraL.Vulcan_t = vulcan_t;
    }
    
    public static AbstractCheck[] Vulcan_U() {
        return KillAuraL.Vulcan_t;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[3];
        int n = 0;
        final AbstractCheck[] array = null;
        final String s;
        final int length = (s = "vE\u0007\u00022\u0019\u0003vW\u0007").length();
        Vulcan_C(array);
        int char1 = 3;
        int index = -1;
        Label_0025: {
            break Label_0025;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 78);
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
                                case 0 -> 24;
                                case 1 -> 106;
                                case 2 -> 116;
                                case 3 -> 94;
                                case 4 -> 89;
                                case 5 -> 33;
                                default -> 30;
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
