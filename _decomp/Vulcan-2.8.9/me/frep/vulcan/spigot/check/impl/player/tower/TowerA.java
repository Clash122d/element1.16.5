// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.tower;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Tower", type = 'A', complexType = "Limit", experimental = false, description = "Towering too quickly.")
public class TowerA extends AbstractCheck
{
    private long Vulcan_W;
    private static int[] Vulcan_X;
    private static final String[] b;
    
    public TowerA(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          31756329093795
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          45283433148973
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
        //    56: dup2           
        //    57: ldc2_w          81541055647596
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          114413041225892
        //    67: lxor           
        //    68: lstore          17
        //    70: pop2           
        //    71: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_r:()[I
        //    74: astore          19
        //    76: aload           4
        //    78: aload           19
        //    80: ifnull          134
        //    83: lload           15
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   101: ifeq            1031
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aload           4
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   137: astore          20
        //   139: aload           20
        //   141: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   144: aload           19
        //   146: ifnull          179
        //   149: ifne            182
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload           20
        //   161: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   164: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   169: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifne            183
        //   182: return         
        //   183: invokestatic    java/lang/System.currentTimeMillis:()J
        //   186: aload_0        
        //   187: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_W:J
        //   190: lsub           
        //   191: lstore          21
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   211: dstore          23
        //   213: aload_0        
        //   214: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   224: iconst_0       
        //   225: anewarray       Ljava/lang/Object;
        //   228: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   231: dstore          25
        //   233: aload_0        
        //   234: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   237: iconst_0       
        //   238: anewarray       Ljava/lang/Object;
        //   241: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   244: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   249: invokevirtual   org/bukkit/Location.getBlockX:()I
        //   252: aload           19
        //   254: ifnull          288
        //   257: aload           20
        //   259: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   262: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   267: invokevirtual   org/bukkit/Location.getBlockX:()I
        //   270: if_icmpne       291
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: iconst_1       
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: goto            292
        //   291: iconst_0       
        //   292: istore          27
        //   294: aload_0        
        //   295: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   298: iconst_0       
        //   299: anewarray       Ljava/lang/Object;
        //   302: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   305: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   310: invokevirtual   org/bukkit/Location.getBlockZ:()I
        //   313: aload           19
        //   315: ifnull          349
        //   318: aload           20
        //   320: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   323: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   328: invokevirtual   org/bukkit/Location.getBlockZ:()I
        //   331: if_icmpne       352
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: iconst_1       
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: goto            353
        //   352: iconst_0       
        //   353: istore          28
        //   355: aload           20
        //   357: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   360: aload           20
        //   362: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   365: invokeinterface org/bukkit/block/Block.getFace:(Lorg/bukkit/block/Block;)Lorg/bukkit/block/BlockFace;
        //   370: astore          29
        //   372: aload           20
        //   374: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   377: iconst_1       
        //   378: anewarray       Ljava/lang/Object;
        //   381: dup_x1         
        //   382: swap           
        //   383: iconst_0       
        //   384: swap           
        //   385: aastore        
        //   386: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_v:([Ljava/lang/Object;)Z
        //   389: aload           19
        //   391: ifnull          559
        //   394: ifne            558
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: aload           20
        //   406: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   409: lload           17
        //   411: iconst_2       
        //   412: anewarray       Ljava/lang/Object;
        //   415: dup_x2         
        //   416: dup_x2         
        //   417: pop            
        //   418: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   421: iconst_1       
        //   422: swap           
        //   423: aastore        
        //   424: dup_x1         
        //   425: swap           
        //   426: iconst_0       
        //   427: swap           
        //   428: aastore        
        //   429: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_S5:([Ljava/lang/Object;)Z
        //   432: aload           19
        //   434: ifnull          559
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: ifne            558
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: aload           20
        //   456: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   459: lload           9
        //   461: dup2_x1        
        //   462: pop2           
        //   463: iconst_2       
        //   464: anewarray       Ljava/lang/Object;
        //   467: dup_x1         
        //   468: swap           
        //   469: iconst_1       
        //   470: swap           
        //   471: aastore        
        //   472: dup_x2         
        //   473: dup_x2         
        //   474: pop            
        //   475: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   478: iconst_0       
        //   479: swap           
        //   480: aastore        
        //   481: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_i:([Ljava/lang/Object;)Z
        //   484: aload           19
        //   486: ifnull          559
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: ifne            558
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: aload           20
        //   508: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   511: lload           5
        //   513: dup2_x1        
        //   514: pop2           
        //   515: iconst_2       
        //   516: anewarray       Ljava/lang/Object;
        //   519: dup_x1         
        //   520: swap           
        //   521: iconst_1       
        //   522: swap           
        //   523: aastore        
        //   524: dup_x2         
        //   525: dup_x2         
        //   526: pop            
        //   527: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   530: iconst_0       
        //   531: swap           
        //   532: aastore        
        //   533: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_I:([Ljava/lang/Object;)Z
        //   536: aload           19
        //   538: ifnull          559
        //   541: goto            548
        //   544: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   547: athrow         
        //   548: ifeq            562
        //   551: goto            558
        //   554: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: iconst_1       
        //   559: goto            563
        //   562: iconst_0       
        //   563: istore          30
        //   565: aload_0        
        //   566: bipush          10
        //   568: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   571: dup            
        //   572: iconst_0       
        //   573: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   576: aastore        
        //   577: dup            
        //   578: iconst_1       
        //   579: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   582: aastore        
        //   583: dup            
        //   584: iconst_2       
        //   585: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   588: aastore        
        //   589: dup            
        //   590: iconst_3       
        //   591: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   594: aastore        
        //   595: dup            
        //   596: iconst_4       
        //   597: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   600: aastore        
        //   601: dup            
        //   602: iconst_5       
        //   603: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   606: aastore        
        //   607: dup            
        //   608: bipush          6
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   613: aastore        
        //   614: dup            
        //   615: bipush          7
        //   617: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   620: aastore        
        //   621: dup            
        //   622: bipush          8
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   627: aastore        
        //   628: dup            
        //   629: bipush          9
        //   631: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   634: aastore        
        //   635: lload           11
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
        //   655: invokevirtual   me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_H:([Ljava/lang/Object;)Z
        //   658: istore          31
        //   660: aload           29
        //   662: getstatic       org/bukkit/block/BlockFace.UP:Lorg/bukkit/block/BlockFace;
        //   665: if_acmpne       819
        //   668: iload           27
        //   670: aload           19
        //   672: lload_2        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: iflt            702
        //   678: ifnull          700
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: ifeq            819
        //   691: goto            698
        //   694: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   697: athrow         
        //   698: iload           28
        //   700: aload           19
        //   702: lload_2        
        //   703: lconst_0       
        //   704: lcmp           
        //   705: ifle            736
        //   708: ifnull          734
        //   711: ifeq            819
        //   714: goto            721
        //   717: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   720: athrow         
        //   721: lload           21
        //   723: ldc2_w          250
        //   726: lcmp           
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: aload           19
        //   736: lload_2        
        //   737: lconst_0       
        //   738: lcmp           
        //   739: iflt            768
        //   742: ifnull          766
        //   745: ifge            819
        //   748: goto            755
        //   751: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   754: athrow         
        //   755: dload           25
        //   757: dconst_0       
        //   758: dcmpl          
        //   759: goto            766
        //   762: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   765: athrow         
        //   766: aload           19
        //   768: lload_2        
        //   769: lconst_0       
        //   770: lcmp           
        //   771: ifle            802
        //   774: ifnull          800
        //   777: ifle            819
        //   780: goto            787
        //   783: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   786: athrow         
        //   787: dload           23
        //   789: ldc2_w          0.1
        //   792: dcmpg          
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: aload           19
        //   802: ifnull          816
        //   805: ifge            819
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: iconst_1       
        //   816: goto            820
        //   819: iconst_0       
        //   820: istore          32
        //   822: iload           32
        //   824: aload           19
        //   826: lload_2        
        //   827: lconst_0       
        //   828: lcmp           
        //   829: ifle            849
        //   832: ifnull          847
        //   835: ifeq            1009
        //   838: goto            845
        //   841: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   844: athrow         
        //   845: iload           31
        //   847: aload           19
        //   849: lload_2        
        //   850: lconst_0       
        //   851: lcmp           
        //   852: ifle            878
        //   855: ifnull          870
        //   858: ifne            1009
        //   861: goto            868
        //   864: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   867: athrow         
        //   868: iload           30
        //   870: lload_2        
        //   871: lconst_0       
        //   872: lcmp           
        //   873: iflt            934
        //   876: aload           19
        //   878: ifnull          934
        //   881: ifne            1009
        //   884: goto            891
        //   887: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   890: athrow         
        //   891: aload_0        
        //   892: aload           19
        //   894: ifnull          1025
        //   897: goto            904
        //   900: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   903: athrow         
        //   904: lload           13
        //   906: iconst_1       
        //   907: anewarray       Ljava/lang/Object;
        //   910: dup_x2         
        //   911: dup_x2         
        //   912: pop            
        //   913: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   916: iconst_0       
        //   917: swap           
        //   918: aastore        
        //   919: invokevirtual   me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_p:([Ljava/lang/Object;)D
        //   922: aload_0        
        //   923: getfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_A:D
        //   926: dcmpl          
        //   927: goto            934
        //   930: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   933: athrow         
        //   934: ifle            1024
        //   937: aload_0        
        //   938: new             Ljava/lang/StringBuilder;
        //   941: dup            
        //   942: invokespecial   java/lang/StringBuilder.<init>:()V
        //   945: getstatic       me/frep/vulcan/spigot/check/impl/player/tower/TowerA.b:[Ljava/lang/String;
        //   948: iconst_0       
        //   949: aaload         
        //   950: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   953: lload           21
        //   955: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   958: getstatic       me/frep/vulcan/spigot/check/impl/player/tower/TowerA.b:[Ljava/lang/String;
        //   961: iconst_1       
        //   962: aaload         
        //   963: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   966: dload           25
        //   968: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   971: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   974: lload           7
        //   976: iconst_2       
        //   977: anewarray       Ljava/lang/Object;
        //   980: dup_x2         
        //   981: dup_x2         
        //   982: pop            
        //   983: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   986: iconst_1       
        //   987: swap           
        //   988: aastore        
        //   989: dup_x1         
        //   990: swap           
        //   991: iconst_0       
        //   992: swap           
        //   993: aastore        
        //   994: invokevirtual   me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_s:([Ljava/lang/Object;)V
        //   997: aload           19
        //   999: ifnonnull       1024
        //  1002: goto            1009
        //  1005: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1008: athrow         
        //  1009: aload_0        
        //  1010: iconst_0       
        //  1011: anewarray       Ljava/lang/Object;
        //  1014: invokevirtual   me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_f:([Ljava/lang/Object;)V
        //  1017: goto            1024
        //  1020: invokestatic    me/frep/vulcan/spigot/check/impl/player/tower/TowerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1023: athrow         
        //  1024: aload_0        
        //  1025: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1028: putfield        me/frep/vulcan/spigot/check/impl/player/tower/TowerA.Vulcan_W:J
        //  1031: return         
        //    StackMapTable: 00 55 FF 00 6B 00 0C 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 00 01 07 00 1E 03 52 07 00 1E 43 07 00 3A FF 00 14 00 0D 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 00 01 07 00 1E 03 4F 07 00 1E 43 01 02 00 FF 00 5C 00 10 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 00 01 07 00 1E 03 43 07 00 1E 43 01 02 40 01 FF 00 2C 00 11 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 00 01 07 00 1E 03 43 07 00 1E 43 01 02 40 01 FF 00 2E 00 13 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 00 01 07 00 1E 03 63 07 00 1E 43 01 45 07 00 1E 03 65 07 00 1E 43 01 45 07 00 1E 03 65 07 00 1E 43 01 45 07 00 1E 03 40 01 02 40 01 FF 00 78 00 15 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 00 01 07 00 1E 43 01 45 07 00 1E 03 41 01 FF 00 01 00 15 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 00 02 01 07 00 45 4E 07 00 1E 03 48 07 00 1E 43 01 FF 00 01 00 15 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 00 02 01 07 00 45 4E 07 00 1E 03 46 07 00 1E 43 01 FF 00 01 00 15 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 00 02 01 07 00 45 4E 07 00 1E 03 48 07 00 1E 43 01 FF 00 01 00 15 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 00 02 01 07 00 45 48 07 00 1E 03 40 01 02 40 01 FF 00 14 00 16 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 01 00 01 07 00 1E 03 41 01 FF 00 01 00 16 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 01 00 02 01 07 00 45 4E 07 00 1E 03 41 01 FF 00 07 00 16 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 07 00 55 04 03 03 01 01 07 00 A4 01 01 01 00 02 01 07 00 45 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 F7 00 46 07 00 1E 03 4A 07 00 1E 03 40 07 00 02 FF 00 05 00 0C 07 00 02 07 00 44 04 07 00 26 04 04 04 04 04 04 04 07 00 45 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     104    107    111    Ljava/lang/RuntimeException;
        //  83     127    130    134    Ljava/lang/RuntimeException;
        //  139    152    155    159    Ljava/lang/RuntimeException;
        //  149    172    175    179    Ljava/lang/RuntimeException;
        //  233    273    276    280    Ljava/lang/RuntimeException;
        //  257    281    284    288    Ljava/lang/RuntimeException;
        //  294    334    337    341    Ljava/lang/RuntimeException;
        //  318    342    345    349    Ljava/lang/RuntimeException;
        //  372    397    400    404    Ljava/lang/RuntimeException;
        //  394    437    440    444    Ljava/lang/RuntimeException;
        //  404    447    450    454    Ljava/lang/RuntimeException;
        //  444    489    492    496    Ljava/lang/RuntimeException;
        //  454    499    502    506    Ljava/lang/RuntimeException;
        //  496    541    544    548    Ljava/lang/RuntimeException;
        //  506    551    554    558    Ljava/lang/RuntimeException;
        //  660    681    684    688    Ljava/lang/RuntimeException;
        //  668    691    694    698    Ljava/lang/RuntimeException;
        //  700    714    717    721    Ljava/lang/RuntimeException;
        //  711    727    730    734    Ljava/lang/RuntimeException;
        //  734    748    751    755    Ljava/lang/RuntimeException;
        //  745    759    762    766    Ljava/lang/RuntimeException;
        //  766    780    783    787    Ljava/lang/RuntimeException;
        //  777    793    796    800    Ljava/lang/RuntimeException;
        //  800    808    811    815    Ljava/lang/RuntimeException;
        //  822    838    841    845    Ljava/lang/RuntimeException;
        //  847    861    864    868    Ljava/lang/RuntimeException;
        //  870    884    887    891    Ljava/lang/RuntimeException;
        //  881    897    900    904    Ljava/lang/RuntimeException;
        //  891    927    930    934    Ljava/lang/RuntimeException;
        //  934    1002   1005   1009   Ljava/lang/RuntimeException;
        //  937    1017   1020   1024   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0404:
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
    
    public static void Vulcan_d(final int[] vulcan_X) {
        TowerA.Vulcan_X = vulcan_X;
    }
    
    public static int[] Vulcan_r() {
        return TowerA.Vulcan_X;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        final int[] array = { 0 };
        int n = 0;
        final String s;
        final int length = (s = "_Ihi\u0001\u0010\b\u001bHad\fL0\u0006").length();
        int char1 = 6;
        Vulcan_d(array);
        int index = -1;
        Label_0029: {
            break Label_0029;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 53);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0200: {
                        if (length2 > 1) {
                            break Label_0200;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 14;
                                case 1 -> 25;
                                case 2 -> 49;
                                case 3 -> 61;
                                case 4 -> 77;
                                case 5 -> 24;
                                default -> 92;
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
