// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.fastbreak;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Fast Break", type = 'A', complexType = "Delay", description = "Breaking blocks too quickly.")
public class FastBreakA extends AbstractCheck
{
    private long Vulcan_h;
    private static int Vulcan_M;
    private static final String[] b;
    
    public FastBreakA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          24686935670595
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          14058534127157
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          129684479416455
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          101805075176407
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          127598532482992
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          101947016802837
        //    67: lxor           
        //    68: lstore          17
        //    70: pop2           
        //    71: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_D:()I
        //    74: istore          19
        //    76: aload           4
        //    78: lload           7
        //    80: iconst_1       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    90: iconst_0       
        //    91: swap           
        //    92: aastore        
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_O:([Ljava/lang/Object;)Z
        //    96: iload           19
        //    98: ifeq            1078
        //   101: ifeq            1046
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aload           4
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   127: checkcast       Lorg/bukkit/event/player/PlayerInteractEvent;
        //   130: astore          21
        //   132: aload           21
        //   134: iload           19
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            172
        //   142: ifeq            170
        //   145: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   148: getstatic       org/bukkit/event/block/Action.LEFT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   151: if_acmpne       229
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: aload           21
        //   163: goto            170
        //   166: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: iload           19
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            205
        //   178: ifeq            203
        //   181: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.isCancelled:()Z
        //   184: ifne            229
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: aload           21
        //   196: goto            203
        //   199: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: iload           19
        //   205: ifeq            236
        //   208: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   211: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //   216: getstatic       org/bukkit/GameMode.SURVIVAL:Lorg/bukkit/GameMode;
        //   219: if_acmpeq       234
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: return         
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: aload           21
        //   236: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   239: astore          22
        //   241: aload           22
        //   243: lload_2        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: ifle            266
        //   249: iload           19
        //   251: ifeq            266
        //   254: ifnull          976
        //   257: goto            264
        //   260: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: aload           22
        //   266: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   271: iload           19
        //   273: lload_2        
        //   274: lconst_0       
        //   275: lcmp           
        //   276: iflt            310
        //   279: ifeq            309
        //   282: getstatic       org/bukkit/Material.AIR:Lorg/bukkit/Material;
        //   285: if_acmpeq       976
        //   288: goto            295
        //   291: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: aload           22
        //   297: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: iconst_1       
        //   310: anewarray       Ljava/lang/Object;
        //   313: dup_x1         
        //   314: swap           
        //   315: iconst_0       
        //   316: swap           
        //   317: aastore        
        //   318: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Y:([Ljava/lang/Object;)Z
        //   321: iload           19
        //   323: lload_2        
        //   324: lconst_0       
        //   325: lcmp           
        //   326: ifle            361
        //   329: ifeq            359
        //   332: ifne            976
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: aload           22
        //   344: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   349: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   352: goto            359
        //   355: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   358: athrow         
        //   359: iload           19
        //   361: lload_2        
        //   362: lconst_0       
        //   363: lcmp           
        //   364: ifle            407
        //   367: ifeq            405
        //   370: ifne            976
        //   373: goto            380
        //   376: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: aload           22
        //   382: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   387: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   390: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   393: iconst_2       
        //   394: aaload         
        //   395: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: iload           19
        //   407: lload_2        
        //   408: lconst_0       
        //   409: lcmp           
        //   410: ifle            467
        //   413: ifeq            465
        //   416: ifne            976
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: aload           22
        //   428: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   433: lload           11
        //   435: dup2_x1        
        //   436: pop2           
        //   437: iconst_2       
        //   438: anewarray       Ljava/lang/Object;
        //   441: dup_x1         
        //   442: swap           
        //   443: iconst_1       
        //   444: swap           
        //   445: aastore        
        //   446: dup_x2         
        //   447: dup_x2         
        //   448: pop            
        //   449: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   452: iconst_0       
        //   453: swap           
        //   454: aastore        
        //   455: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jj:([Ljava/lang/Object;)Z
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: iload           19
        //   467: lload_2        
        //   468: lconst_0       
        //   469: lcmp           
        //   470: ifle            514
        //   473: ifeq            512
        //   476: ifne            976
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: aload           22
        //   488: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   493: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   496: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   499: bipush          14
        //   501: aaload         
        //   502: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   505: goto            512
        //   508: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   511: athrow         
        //   512: iload           19
        //   514: lload_2        
        //   515: lconst_0       
        //   516: lcmp           
        //   517: iflt            561
        //   520: ifeq            559
        //   523: ifne            976
        //   526: goto            533
        //   529: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   532: athrow         
        //   533: aload           22
        //   535: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   540: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   543: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   546: bipush          7
        //   548: aaload         
        //   549: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: iload           19
        //   561: lload_2        
        //   562: lconst_0       
        //   563: lcmp           
        //   564: iflt            608
        //   567: ifeq            606
        //   570: ifne            976
        //   573: goto            580
        //   576: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   579: athrow         
        //   580: aload           22
        //   582: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   587: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   590: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   593: bipush          11
        //   595: aaload         
        //   596: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   599: goto            606
        //   602: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   605: athrow         
        //   606: iload           19
        //   608: lload_2        
        //   609: lconst_0       
        //   610: lcmp           
        //   611: ifle            655
        //   614: ifeq            653
        //   617: ifne            976
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: aload           22
        //   629: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   634: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   637: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   640: bipush          12
        //   642: aaload         
        //   643: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   646: goto            653
        //   649: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   652: athrow         
        //   653: iload           19
        //   655: lload_2        
        //   656: lconst_0       
        //   657: lcmp           
        //   658: iflt            701
        //   661: ifeq            699
        //   664: ifne            976
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: aload           22
        //   676: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   681: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   684: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   687: iconst_1       
        //   688: aaload         
        //   689: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   692: goto            699
        //   695: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   698: athrow         
        //   699: iload           19
        //   701: lload_2        
        //   702: lconst_0       
        //   703: lcmp           
        //   704: ifle            748
        //   707: ifeq            746
        //   710: ifne            976
        //   713: goto            720
        //   716: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   719: athrow         
        //   720: aload           22
        //   722: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   727: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   730: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   733: bipush          19
        //   735: aaload         
        //   736: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   739: goto            746
        //   742: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   745: athrow         
        //   746: iload           19
        //   748: lload_2        
        //   749: lconst_0       
        //   750: lcmp           
        //   751: iflt            795
        //   754: ifeq            793
        //   757: ifne            976
        //   760: goto            767
        //   763: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   766: athrow         
        //   767: aload           22
        //   769: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   774: iconst_1       
        //   775: anewarray       Ljava/lang/Object;
        //   778: dup_x1         
        //   779: swap           
        //   780: iconst_0       
        //   781: swap           
        //   782: aastore        
        //   783: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jY:([Ljava/lang/Object;)Z
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: iload           19
        //   795: lload_2        
        //   796: lconst_0       
        //   797: lcmp           
        //   798: ifle            841
        //   801: ifeq            839
        //   804: ifne            976
        //   807: goto            814
        //   810: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   813: athrow         
        //   814: aload           22
        //   816: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   821: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   824: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   827: iconst_4       
        //   828: aaload         
        //   829: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   832: goto            839
        //   835: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   838: athrow         
        //   839: iload           19
        //   841: lload_2        
        //   842: lconst_0       
        //   843: lcmp           
        //   844: ifle            888
        //   847: ifeq            886
        //   850: ifne            976
        //   853: goto            860
        //   856: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   859: athrow         
        //   860: aload           22
        //   862: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   867: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   870: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   873: bipush          20
        //   875: aaload         
        //   876: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   879: goto            886
        //   882: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: iload           19
        //   888: lload_2        
        //   889: lconst_0       
        //   890: lcmp           
        //   891: iflt            935
        //   894: ifeq            933
        //   897: ifne            976
        //   900: goto            907
        //   903: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   906: athrow         
        //   907: aload           22
        //   909: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   914: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   917: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   920: bipush          9
        //   922: aaload         
        //   923: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   926: goto            933
        //   929: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   932: athrow         
        //   933: iload           19
        //   935: ifeq            973
        //   938: ifne            976
        //   941: goto            948
        //   944: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   947: athrow         
        //   948: aload           22
        //   950: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   955: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   958: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //   961: iconst_5       
        //   962: aaload         
        //   963: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   966: goto            973
        //   969: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   972: athrow         
        //   973: ifeq            977
        //   976: return         
        //   977: aload_0        
        //   978: invokestatic    java/lang/System.currentTimeMillis:()J
        //   981: aload           22
        //   983: aload           21
        //   985: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   988: lload           17
        //   990: dup2_x1        
        //   991: pop2           
        //   992: iconst_3       
        //   993: anewarray       Ljava/lang/Object;
        //   996: dup_x1         
        //   997: swap           
        //   998: iconst_2       
        //   999: swap           
        //  1000: aastore        
        //  1001: dup_x2         
        //  1002: dup_x2         
        //  1003: pop            
        //  1004: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1007: iconst_1       
        //  1008: swap           
        //  1009: aastore        
        //  1010: dup_x1         
        //  1011: swap           
        //  1012: iconst_0       
        //  1013: swap           
        //  1014: aastore        
        //  1015: invokestatic    me/frep/vulcan/spigot/Vulcan_k.Vulcan_l:([Ljava/lang/Object;)J
        //  1018: ladd           
        //  1019: putfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_h:J
        //  1022: iload           19
        //  1024: lload_2        
        //  1025: lconst_0       
        //  1026: lcmp           
        //  1027: iflt            1036
        //  1030: ifne            2580
        //  1033: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  1036: istore          20
        //  1038: iinc            20, 1
        //  1041: iload           20
        //  1043: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  1046: aload           4
        //  1048: iload           19
        //  1050: ifeq            1104
        //  1053: lload           9
        //  1055: iconst_1       
        //  1056: anewarray       Ljava/lang/Object;
        //  1059: dup_x2         
        //  1060: dup_x2         
        //  1061: pop            
        //  1062: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1065: iconst_0       
        //  1066: swap           
        //  1067: aastore        
        //  1068: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1071: goto            1078
        //  1074: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1077: athrow         
        //  1078: ifeq            2580
        //  1081: aload           4
        //  1083: iconst_0       
        //  1084: anewarray       Ljava/lang/Object;
        //  1087: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1090: iconst_0       
        //  1091: anewarray       Ljava/lang/Object;
        //  1094: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //  1097: goto            1104
        //  1100: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1103: athrow         
        //  1104: checkcast       Lorg/bukkit/event/block/BlockBreakEvent;
        //  1107: astore          21
        //  1109: aload           21
        //  1111: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1114: astore          22
        //  1116: aload           21
        //  1118: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //  1121: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //  1126: getstatic       org/bukkit/GameMode.SURVIVAL:Lorg/bukkit/GameMode;
        //  1129: if_acmpne       2322
        //  1132: aload_0        
        //  1133: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1136: iconst_0       
        //  1137: anewarray       Ljava/lang/Object;
        //  1140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1143: iconst_0       
        //  1144: anewarray       Ljava/lang/Object;
        //  1147: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_K:([Ljava/lang/Object;)Z
        //  1150: iload           19
        //  1152: lload_2        
        //  1153: lconst_0       
        //  1154: lcmp           
        //  1155: iflt            1209
        //  1158: ifeq            1207
        //  1161: goto            1168
        //  1164: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1167: athrow         
        //  1168: ifne            2322
        //  1171: goto            1178
        //  1174: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1177: athrow         
        //  1178: aload           21
        //  1180: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1183: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1188: iconst_1       
        //  1189: anewarray       Ljava/lang/Object;
        //  1192: dup_x1         
        //  1193: swap           
        //  1194: iconst_0       
        //  1195: swap           
        //  1196: aastore        
        //  1197: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_J:([Ljava/lang/Object;)Z
        //  1200: goto            1207
        //  1203: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1206: athrow         
        //  1207: iload           19
        //  1209: lload_2        
        //  1210: lconst_0       
        //  1211: lcmp           
        //  1212: iflt            1271
        //  1215: ifeq            1269
        //  1218: ifne            2322
        //  1221: goto            1228
        //  1224: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1227: athrow         
        //  1228: aload_0        
        //  1229: iconst_1       
        //  1230: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1233: dup            
        //  1234: iconst_0       
        //  1235: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1238: aastore        
        //  1239: lload           13
        //  1241: iconst_2       
        //  1242: anewarray       Ljava/lang/Object;
        //  1245: dup_x2         
        //  1246: dup_x2         
        //  1247: pop            
        //  1248: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1251: iconst_1       
        //  1252: swap           
        //  1253: aastore        
        //  1254: dup_x1         
        //  1255: swap           
        //  1256: iconst_0       
        //  1257: swap           
        //  1258: aastore        
        //  1259: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1262: goto            1269
        //  1265: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1268: athrow         
        //  1269: iload           19
        //  1271: lload_2        
        //  1272: lconst_0       
        //  1273: lcmp           
        //  1274: ifle            1321
        //  1277: ifeq            1319
        //  1280: ifne            2322
        //  1283: goto            1290
        //  1286: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1289: athrow         
        //  1290: aload           21
        //  1292: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1295: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1300: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1303: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1306: bipush          15
        //  1308: aaload         
        //  1309: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1312: goto            1319
        //  1315: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1318: athrow         
        //  1319: iload           19
        //  1321: lload_2        
        //  1322: lconst_0       
        //  1323: lcmp           
        //  1324: ifle            1371
        //  1327: ifeq            1369
        //  1330: ifne            2322
        //  1333: goto            1340
        //  1336: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1339: athrow         
        //  1340: aload_0        
        //  1341: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1344: iconst_0       
        //  1345: anewarray       Ljava/lang/Object;
        //  1348: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1351: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //  1356: getstatic       org/bukkit/enchantments/Enchantment.DIG_SPEED:Lorg/bukkit/enchantments/Enchantment;
        //  1359: invokevirtual   org/bukkit/inventory/ItemStack.getEnchantmentLevel:(Lorg/bukkit/enchantments/Enchantment;)I
        //  1362: goto            1369
        //  1365: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1368: athrow         
        //  1369: iload           19
        //  1371: lload_2        
        //  1372: lconst_0       
        //  1373: lcmp           
        //  1374: ifle            1418
        //  1377: ifeq            1416
        //  1380: iconst_5       
        //  1381: if_icmpgt       2322
        //  1384: goto            1391
        //  1387: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1390: athrow         
        //  1391: aload_0        
        //  1392: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1395: iconst_0       
        //  1396: anewarray       Ljava/lang/Object;
        //  1399: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1402: iconst_0       
        //  1403: anewarray       Ljava/lang/Object;
        //  1406: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)Z
        //  1409: goto            1416
        //  1412: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1415: athrow         
        //  1416: iload           19
        //  1418: lload_2        
        //  1419: lconst_0       
        //  1420: lcmp           
        //  1421: ifle            1451
        //  1424: ifeq            1449
        //  1427: ifne            2322
        //  1430: goto            1437
        //  1433: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1436: athrow         
        //  1437: aload           21
        //  1439: invokevirtual   org/bukkit/event/block/BlockBreakEvent.isCancelled:()Z
        //  1442: goto            1449
        //  1445: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1448: athrow         
        //  1449: iload           19
        //  1451: lload_2        
        //  1452: lconst_0       
        //  1453: lcmp           
        //  1454: iflt            1501
        //  1457: ifeq            1499
        //  1460: ifne            2322
        //  1463: goto            1470
        //  1466: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1469: athrow         
        //  1470: aload           21
        //  1472: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1475: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1480: iconst_1       
        //  1481: anewarray       Ljava/lang/Object;
        //  1484: dup_x1         
        //  1485: swap           
        //  1486: iconst_0       
        //  1487: swap           
        //  1488: aastore        
        //  1489: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jr:([Ljava/lang/Object;)Z
        //  1492: goto            1499
        //  1495: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1498: athrow         
        //  1499: iload           19
        //  1501: lload_2        
        //  1502: lconst_0       
        //  1503: lcmp           
        //  1504: iflt            1551
        //  1507: ifeq            1549
        //  1510: ifne            2322
        //  1513: goto            1520
        //  1516: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1519: athrow         
        //  1520: aload           21
        //  1522: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1525: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1530: iconst_1       
        //  1531: anewarray       Ljava/lang/Object;
        //  1534: dup_x1         
        //  1535: swap           
        //  1536: iconst_0       
        //  1537: swap           
        //  1538: aastore        
        //  1539: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_l:([Ljava/lang/Object;)Z
        //  1542: goto            1549
        //  1545: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1548: athrow         
        //  1549: iload           19
        //  1551: lload_2        
        //  1552: lconst_0       
        //  1553: lcmp           
        //  1554: iflt            1592
        //  1557: ifeq            1590
        //  1560: ifne            2322
        //  1563: goto            1570
        //  1566: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1569: athrow         
        //  1570: aload           21
        //  1572: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1575: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1580: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //  1583: goto            1590
        //  1586: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1589: athrow         
        //  1590: iload           19
        //  1592: lload_2        
        //  1593: lconst_0       
        //  1594: lcmp           
        //  1595: iflt            1633
        //  1598: ifeq            1631
        //  1601: ifne            2322
        //  1604: goto            1611
        //  1607: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1610: athrow         
        //  1611: aload           21
        //  1613: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1616: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1621: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_h:(Lorg/bukkit/Material;)Z
        //  1624: goto            1631
        //  1627: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1630: athrow         
        //  1631: iload           19
        //  1633: lload_2        
        //  1634: lconst_0       
        //  1635: lcmp           
        //  1636: ifle            1680
        //  1639: ifeq            1678
        //  1642: ifne            2322
        //  1645: goto            1652
        //  1648: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1651: athrow         
        //  1652: aload           22
        //  1654: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1659: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1662: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1665: bipush          10
        //  1667: aaload         
        //  1668: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1671: goto            1678
        //  1674: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1677: athrow         
        //  1678: iload           19
        //  1680: lload_2        
        //  1681: lconst_0       
        //  1682: lcmp           
        //  1683: iflt            1727
        //  1686: ifeq            1725
        //  1689: ifne            2322
        //  1692: goto            1699
        //  1695: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1698: athrow         
        //  1699: aload           22
        //  1701: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1706: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1709: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1712: bipush          13
        //  1714: aaload         
        //  1715: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1718: goto            1725
        //  1721: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1724: athrow         
        //  1725: iload           19
        //  1727: lload_2        
        //  1728: lconst_0       
        //  1729: lcmp           
        //  1730: ifle            1787
        //  1733: ifeq            1785
        //  1736: ifne            2322
        //  1739: goto            1746
        //  1742: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1745: athrow         
        //  1746: aload           22
        //  1748: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1753: lload           11
        //  1755: dup2_x1        
        //  1756: pop2           
        //  1757: iconst_2       
        //  1758: anewarray       Ljava/lang/Object;
        //  1761: dup_x1         
        //  1762: swap           
        //  1763: iconst_1       
        //  1764: swap           
        //  1765: aastore        
        //  1766: dup_x2         
        //  1767: dup_x2         
        //  1768: pop            
        //  1769: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1772: iconst_0       
        //  1773: swap           
        //  1774: aastore        
        //  1775: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jj:([Ljava/lang/Object;)Z
        //  1778: goto            1785
        //  1781: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1784: athrow         
        //  1785: iload           19
        //  1787: lload_2        
        //  1788: lconst_0       
        //  1789: lcmp           
        //  1790: ifle            1834
        //  1793: ifeq            1832
        //  1796: ifne            2322
        //  1799: goto            1806
        //  1802: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1805: athrow         
        //  1806: aload           22
        //  1808: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1813: iconst_1       
        //  1814: anewarray       Ljava/lang/Object;
        //  1817: dup_x1         
        //  1818: swap           
        //  1819: iconst_0       
        //  1820: swap           
        //  1821: aastore        
        //  1822: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Y:([Ljava/lang/Object;)Z
        //  1825: goto            1832
        //  1828: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1831: athrow         
        //  1832: iload           19
        //  1834: lload_2        
        //  1835: lconst_0       
        //  1836: lcmp           
        //  1837: iflt            1880
        //  1840: ifeq            1878
        //  1843: ifne            2322
        //  1846: goto            1853
        //  1849: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1852: athrow         
        //  1853: aload           22
        //  1855: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1860: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1863: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1866: iconst_0       
        //  1867: aaload         
        //  1868: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1871: goto            1878
        //  1874: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1877: athrow         
        //  1878: iload           19
        //  1880: lload_2        
        //  1881: lconst_0       
        //  1882: lcmp           
        //  1883: iflt            1927
        //  1886: ifeq            1925
        //  1889: ifne            2322
        //  1892: goto            1899
        //  1895: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1898: athrow         
        //  1899: aload           22
        //  1901: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1906: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1909: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1912: bipush          17
        //  1914: aaload         
        //  1915: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1918: goto            1925
        //  1921: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1924: athrow         
        //  1925: iload           19
        //  1927: lload_2        
        //  1928: lconst_0       
        //  1929: lcmp           
        //  1930: iflt            1974
        //  1933: ifeq            1972
        //  1936: ifne            2322
        //  1939: goto            1946
        //  1942: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1945: athrow         
        //  1946: aload           22
        //  1948: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1953: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  1956: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  1959: bipush          18
        //  1961: aaload         
        //  1962: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  1965: goto            1972
        //  1968: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1971: athrow         
        //  1972: iload           19
        //  1974: lload_2        
        //  1975: lconst_0       
        //  1976: lcmp           
        //  1977: iflt            2021
        //  1980: ifeq            2019
        //  1983: ifne            2322
        //  1986: goto            1993
        //  1989: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1992: athrow         
        //  1993: aload           22
        //  1995: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2000: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2003: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2006: bipush          16
        //  2008: aaload         
        //  2009: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  2012: goto            2019
        //  2015: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2018: athrow         
        //  2019: iload           19
        //  2021: lload_2        
        //  2022: lconst_0       
        //  2023: lcmp           
        //  2024: iflt            2068
        //  2027: ifeq            2066
        //  2030: ifne            2322
        //  2033: goto            2040
        //  2036: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2039: athrow         
        //  2040: aload           22
        //  2042: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2047: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2050: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2053: bipush          22
        //  2055: aaload         
        //  2056: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  2059: goto            2066
        //  2062: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2065: athrow         
        //  2066: iload           19
        //  2068: lload_2        
        //  2069: lconst_0       
        //  2070: lcmp           
        //  2071: ifle            2115
        //  2074: ifeq            2113
        //  2077: ifne            2322
        //  2080: goto            2087
        //  2083: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2086: athrow         
        //  2087: aload           22
        //  2089: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2094: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2097: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2100: bipush          15
        //  2102: aaload         
        //  2103: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //  2106: goto            2113
        //  2109: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2112: athrow         
        //  2113: iload           19
        //  2115: lload_2        
        //  2116: lconst_0       
        //  2117: lcmp           
        //  2118: ifle            2162
        //  2121: ifeq            2160
        //  2124: ifne            2322
        //  2127: goto            2134
        //  2130: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2133: athrow         
        //  2134: aload           22
        //  2136: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2141: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2144: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2147: bipush          8
        //  2149: aaload         
        //  2150: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  2153: goto            2160
        //  2156: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2159: athrow         
        //  2160: iload           19
        //  2162: lload_2        
        //  2163: lconst_0       
        //  2164: lcmp           
        //  2165: ifle            2209
        //  2168: ifeq            2207
        //  2171: ifne            2322
        //  2174: goto            2181
        //  2177: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2180: athrow         
        //  2181: aload           22
        //  2183: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2188: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2191: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2194: bipush          6
        //  2196: aaload         
        //  2197: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  2200: goto            2207
        //  2203: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2206: athrow         
        //  2207: iload           19
        //  2209: lload_2        
        //  2210: lconst_0       
        //  2211: lcmp           
        //  2212: ifle            2256
        //  2215: ifeq            2254
        //  2218: ifne            2322
        //  2221: goto            2228
        //  2224: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2227: athrow         
        //  2228: aload           22
        //  2230: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2235: iconst_1       
        //  2236: anewarray       Ljava/lang/Object;
        //  2239: dup_x1         
        //  2240: swap           
        //  2241: iconst_0       
        //  2242: swap           
        //  2243: aastore        
        //  2244: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jY:([Ljava/lang/Object;)Z
        //  2247: goto            2254
        //  2250: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2253: athrow         
        //  2254: iload           19
        //  2256: lload_2        
        //  2257: lconst_0       
        //  2258: lcmp           
        //  2259: ifle            2303
        //  2262: ifeq            2301
        //  2265: ifne            2322
        //  2268: goto            2275
        //  2271: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2274: athrow         
        //  2275: aload           22
        //  2277: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2282: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //  2285: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2288: bipush          10
        //  2290: aaload         
        //  2291: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  2294: goto            2301
        //  2297: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2300: athrow         
        //  2301: iload           19
        //  2303: lload_2        
        //  2304: lconst_0       
        //  2305: lcmp           
        //  2306: ifle            2332
        //  2309: ifeq            2330
        //  2312: ifeq            2323
        //  2315: goto            2322
        //  2318: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2321: athrow         
        //  2322: return         
        //  2323: iconst_0       
        //  2324: anewarray       Ljava/lang/Object;
        //  2327: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  2330: iload           19
        //  2332: ifeq            2365
        //  2335: ifeq            2369
        //  2338: goto            2345
        //  2341: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2344: athrow         
        //  2345: aload           21
        //  2347: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //  2350: getstatic       org/bukkit/potion/PotionEffectType.FAST_DIGGING:Lorg/bukkit/potion/PotionEffectType;
        //  2353: invokeinterface org/bukkit/entity/Player.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2358: goto            2365
        //  2361: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2364: athrow         
        //  2365: ifeq            2369
        //  2368: return         
        //  2369: invokestatic    java/lang/System.currentTimeMillis:()J
        //  2372: aload_0        
        //  2373: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_h:J
        //  2376: lsub           
        //  2377: l2d            
        //  2378: dstore          23
        //  2380: dload           23
        //  2382: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MM:I
        //  2385: i2d            
        //  2386: dcmpg          
        //  2387: iload           19
        //  2389: ifeq            2451
        //  2392: ifge            2565
        //  2395: goto            2402
        //  2398: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2401: athrow         
        //  2402: aload_0        
        //  2403: lload_2        
        //  2404: lconst_0       
        //  2405: lcmp           
        //  2406: ifle            2455
        //  2409: iload           19
        //  2411: ifeq            2455
        //  2414: goto            2421
        //  2417: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2420: athrow         
        //  2421: lload           15
        //  2423: iconst_1       
        //  2424: anewarray       Ljava/lang/Object;
        //  2427: dup_x2         
        //  2428: dup_x2         
        //  2429: pop            
        //  2430: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2433: iconst_0       
        //  2434: swap           
        //  2435: aastore        
        //  2436: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_p:([Ljava/lang/Object;)D
        //  2439: aload_0        
        //  2440: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_A:D
        //  2443: dcmpl          
        //  2444: goto            2451
        //  2447: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2450: athrow         
        //  2451: ifle            2580
        //  2454: aload_0        
        //  2455: new             Ljava/lang/StringBuilder;
        //  2458: dup            
        //  2459: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2462: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2465: bipush          21
        //  2467: aaload         
        //  2468: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2471: aload           21
        //  2473: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2476: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2481: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2484: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2487: bipush          23
        //  2489: aaload         
        //  2490: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2493: dload           23
        //  2495: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2498: getstatic       me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.b:[Ljava/lang/String;
        //  2501: iconst_3       
        //  2502: aaload         
        //  2503: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2506: aload_0        
        //  2507: getfield        me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2510: iconst_0       
        //  2511: anewarray       Ljava/lang/Object;
        //  2514: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2517: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //  2522: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //  2525: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2528: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2531: lload           5
        //  2533: iconst_2       
        //  2534: anewarray       Ljava/lang/Object;
        //  2537: dup_x2         
        //  2538: dup_x2         
        //  2539: pop            
        //  2540: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2543: iconst_1       
        //  2544: swap           
        //  2545: aastore        
        //  2546: dup_x1         
        //  2547: swap           
        //  2548: iconst_0       
        //  2549: swap           
        //  2550: aastore        
        //  2551: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_s:([Ljava/lang/Object;)V
        //  2554: lload_2        
        //  2555: lconst_0       
        //  2556: lcmp           
        //  2557: iflt            2573
        //  2560: iload           19
        //  2562: ifne            2580
        //  2565: aload_0        
        //  2566: iconst_0       
        //  2567: anewarray       Ljava/lang/Object;
        //  2570: invokevirtual   me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.Vulcan_f:([Ljava/lang/Object;)V
        //  2573: goto            2580
        //  2576: invokestatic    me/frep/vulcan/spigot/check/impl/player/fastbreak/FastBreakA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2579: athrow         
        //  2580: return         
        //    StackMapTable: 00 F5 FF 00 6B 00 0C 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 01 07 00 1C 03 FF 00 2D 00 0E 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 00 01 07 00 1C 03 44 07 00 1C 43 07 00 52 FF 00 01 00 0E 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 00 02 07 00 52 01 51 07 00 1C 03 44 07 00 1C 43 07 00 52 FF 00 01 00 0E 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 00 02 07 00 52 01 53 07 00 1C 03 40 07 00 1C 03 41 07 00 52 FF 00 17 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 01 07 00 1C 03 41 07 00 76 58 07 00 1C 03 49 07 00 1C 43 07 00 7C FF 00 00 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 07 00 7C 01 5B 07 00 1C 03 4C 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 62 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 52 07 00 76 00 02 01 01 48 07 00 1C 03 54 07 00 1C 43 01 02 00 7A 01 F8 00 09 5B 07 00 1C 43 01 55 07 00 1C 43 07 00 38 FF 00 3B 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 01 07 00 1C 43 01 45 07 00 1C 03 58 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 64 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 58 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 58 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4F 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 47 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 58 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 58 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 4F 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 4F 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 62 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 55 07 00 1C 43 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 4E 07 00 1C 03 00 46 01 FF 00 01 00 0F 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 00 02 01 01 48 07 00 1C 03 4F 07 00 1C 43 01 03 FF 00 1C 00 10 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 07 00 B6 07 00 76 03 00 01 07 00 1C 03 4E 07 00 1C 43 07 00 02 59 07 00 1C 43 01 43 07 00 02 FB 00 6D 07 42 07 00 1C FF 00 03 00 0C 07 00 02 07 00 42 04 07 00 24 04 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     104    107    111    Ljava/lang/RuntimeException;
        //  132    154    157    161    Ljava/lang/RuntimeException;
        //  145    163    166    170    Ljava/lang/RuntimeException;
        //  170    187    190    194    Ljava/lang/RuntimeException;
        //  181    196    199    203    Ljava/lang/RuntimeException;
        //  203    222    225    229    Ljava/lang/RuntimeException;
        //  208    230    230    234    Ljava/lang/RuntimeException;
        //  241    257    260    264    Ljava/lang/RuntimeException;
        //  266    288    291    295    Ljava/lang/RuntimeException;
        //  282    302    305    309    Ljava/lang/RuntimeException;
        //  309    335    338    342    Ljava/lang/RuntimeException;
        //  332    352    355    359    Ljava/lang/RuntimeException;
        //  359    373    376    380    Ljava/lang/RuntimeException;
        //  370    398    401    405    Ljava/lang/RuntimeException;
        //  405    419    422    426    Ljava/lang/RuntimeException;
        //  416    458    461    465    Ljava/lang/RuntimeException;
        //  465    479    482    486    Ljava/lang/RuntimeException;
        //  476    505    508    512    Ljava/lang/RuntimeException;
        //  512    526    529    533    Ljava/lang/RuntimeException;
        //  523    552    555    559    Ljava/lang/RuntimeException;
        //  559    573    576    580    Ljava/lang/RuntimeException;
        //  570    599    602    606    Ljava/lang/RuntimeException;
        //  606    620    623    627    Ljava/lang/RuntimeException;
        //  617    646    649    653    Ljava/lang/RuntimeException;
        //  653    667    670    674    Ljava/lang/RuntimeException;
        //  664    692    695    699    Ljava/lang/RuntimeException;
        //  699    713    716    720    Ljava/lang/RuntimeException;
        //  710    739    742    746    Ljava/lang/RuntimeException;
        //  746    760    763    767    Ljava/lang/RuntimeException;
        //  757    786    789    793    Ljava/lang/RuntimeException;
        //  793    807    810    814    Ljava/lang/RuntimeException;
        //  804    832    835    839    Ljava/lang/RuntimeException;
        //  839    853    856    860    Ljava/lang/RuntimeException;
        //  850    879    882    886    Ljava/lang/RuntimeException;
        //  886    900    903    907    Ljava/lang/RuntimeException;
        //  897    926    929    933    Ljava/lang/RuntimeException;
        //  933    941    944    948    Ljava/lang/RuntimeException;
        //  938    966    969    973    Ljava/lang/RuntimeException;
        //  1046   1071   1074   1078   Ljava/lang/RuntimeException;
        //  1078   1097   1100   1104   Ljava/lang/RuntimeException;
        //  1116   1161   1164   1168   Ljava/lang/RuntimeException;
        //  1132   1171   1174   1178   Ljava/lang/RuntimeException;
        //  1168   1200   1203   1207   Ljava/lang/RuntimeException;
        //  1207   1221   1224   1228   Ljava/lang/RuntimeException;
        //  1218   1262   1265   1269   Ljava/lang/RuntimeException;
        //  1269   1283   1286   1290   Ljava/lang/RuntimeException;
        //  1280   1312   1315   1319   Ljava/lang/RuntimeException;
        //  1319   1333   1336   1340   Ljava/lang/RuntimeException;
        //  1330   1362   1365   1369   Ljava/lang/RuntimeException;
        //  1369   1384   1387   1391   Ljava/lang/RuntimeException;
        //  1380   1409   1412   1416   Ljava/lang/RuntimeException;
        //  1416   1430   1433   1437   Ljava/lang/RuntimeException;
        //  1427   1442   1445   1449   Ljava/lang/RuntimeException;
        //  1449   1463   1466   1470   Ljava/lang/RuntimeException;
        //  1460   1492   1495   1499   Ljava/lang/RuntimeException;
        //  1499   1513   1516   1520   Ljava/lang/RuntimeException;
        //  1510   1542   1545   1549   Ljava/lang/RuntimeException;
        //  1549   1563   1566   1570   Ljava/lang/RuntimeException;
        //  1560   1583   1586   1590   Ljava/lang/RuntimeException;
        //  1590   1604   1607   1611   Ljava/lang/RuntimeException;
        //  1601   1624   1627   1631   Ljava/lang/RuntimeException;
        //  1631   1645   1648   1652   Ljava/lang/RuntimeException;
        //  1642   1671   1674   1678   Ljava/lang/RuntimeException;
        //  1678   1692   1695   1699   Ljava/lang/RuntimeException;
        //  1689   1718   1721   1725   Ljava/lang/RuntimeException;
        //  1725   1739   1742   1746   Ljava/lang/RuntimeException;
        //  1736   1778   1781   1785   Ljava/lang/RuntimeException;
        //  1785   1799   1802   1806   Ljava/lang/RuntimeException;
        //  1796   1825   1828   1832   Ljava/lang/RuntimeException;
        //  1832   1846   1849   1853   Ljava/lang/RuntimeException;
        //  1843   1871   1874   1878   Ljava/lang/RuntimeException;
        //  1878   1892   1895   1899   Ljava/lang/RuntimeException;
        //  1889   1918   1921   1925   Ljava/lang/RuntimeException;
        //  1925   1939   1942   1946   Ljava/lang/RuntimeException;
        //  1936   1965   1968   1972   Ljava/lang/RuntimeException;
        //  1972   1986   1989   1993   Ljava/lang/RuntimeException;
        //  1983   2012   2015   2019   Ljava/lang/RuntimeException;
        //  2019   2033   2036   2040   Ljava/lang/RuntimeException;
        //  2030   2059   2062   2066   Ljava/lang/RuntimeException;
        //  2066   2080   2083   2087   Ljava/lang/RuntimeException;
        //  2077   2106   2109   2113   Ljava/lang/RuntimeException;
        //  2113   2127   2130   2134   Ljava/lang/RuntimeException;
        //  2124   2153   2156   2160   Ljava/lang/RuntimeException;
        //  2160   2174   2177   2181   Ljava/lang/RuntimeException;
        //  2171   2200   2203   2207   Ljava/lang/RuntimeException;
        //  2207   2221   2224   2228   Ljava/lang/RuntimeException;
        //  2218   2247   2250   2254   Ljava/lang/RuntimeException;
        //  2254   2268   2271   2275   Ljava/lang/RuntimeException;
        //  2265   2294   2297   2301   Ljava/lang/RuntimeException;
        //  2301   2315   2318   2322   Ljava/lang/RuntimeException;
        //  2330   2338   2341   2345   Ljava/lang/RuntimeException;
        //  2335   2358   2361   2365   Ljava/lang/RuntimeException;
        //  2380   2395   2398   2402   Ljava/lang/RuntimeException;
        //  2392   2414   2417   2421   Ljava/lang/RuntimeException;
        //  2402   2444   2447   2451   Ljava/lang/RuntimeException;
        //  2455   2573   2576   2580   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_1168:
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
    
    public static void Vulcan_r(final int vulcan_M) {
        FastBreakA.Vulcan_M = vulcan_M;
    }
    
    public static int Vulcan_D() {
        return FastBreakA.Vulcan_M;
    }
    
    public static int Vulcan_F() {
        final int vulcan_D = Vulcan_D();
        try {
            if (vulcan_D == 0) {
                return 68;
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
        final String[] b2 = new String[24];
        final int n = 115;
        int n2 = 0;
        String s;
        int n3 = (s = "CH!A%1\fE\u000eMF!E%;\u000eEX=M8 \u000b\u0004DH P\u0006 s\u0000m\u001bI\u0004FN=G\tNH;G58\u0017CL\u000eMF!E%;\u000eEX=M8 \u000b\bCH!A%1\fE\u0012CO&Q28\u001dDX-M8?\u000bHB#D\bMR<J%;\u0017M\u0004FN=G\u0004TU.R\bII)G$ \u001dD\u0004DH P\u0005WF;G%\bII)G$ \u001dD\tNH;G58\u0017CL\u0005SD:N<\bMR<J%;\u0017M\u0012CO&Q28\u001dDX-M8?\u000bHB#D\u0005SD:N<\u0006bk\u0000a\u001cI").length();
        Vulcan_r(n);
        int n4 = 8;
        int n5 = -1;
    Label_0029:
        while (true) {
            while (true) {
                int n9;
                int n8;
                int n7;
                int n6 = n7 = (n8 = (n9 = 121));
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n10 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n11 = 0;
                    while (true) {
                        Label_0260: {
                            if (length > 1) {
                                break Label_0260;
                            }
                            n8 = (n7 = n11);
                            do {
                                final char c = charArray[n7];
                                charArray[n8] = (char)(c ^ (n6 ^ switch (n11 % 7) {
                                    case 0 -> 121;
                                    case 1 -> 126;
                                    case 2 -> 22;
                                    case 3 -> 123;
                                    case 4 -> 14;
                                    case 5 -> 13;
                                    default -> 33;
                                }));
                                ++n11;
                            } while (n9 == 0);
                        }
                        if (length > n11) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n10) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0029;
                            }
                            n3 = (s = "z{\u0000|\u0006\u000eM(J?g").length();
                            n4 = 4;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0029;
                        }
                    }
                    n6 = (n7 = (n8 = (n9 = 87)));
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n10 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
