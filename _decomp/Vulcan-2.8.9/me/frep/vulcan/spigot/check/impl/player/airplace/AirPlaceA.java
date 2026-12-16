// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.airplace;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Air Place", type = 'A', complexType = "Invalid", description = "Invalid block placement.")
public class AirPlaceA extends AbstractCheck
{
    private static String Vulcan_n;
    private static final String d;
    
    public AirPlaceA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          134151820718003
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          81541055647596
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          107593842713559
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.Vulcan_g:()Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: aload           15
        //    64: ifnonnull       117
        //    67: lload           11
        //    69: iconst_1       
        //    70: anewarray       Ljava/lang/Object;
        //    73: dup_x2         
        //    74: dup_x2         
        //    75: pop            
        //    76: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    79: iconst_0       
        //    80: swap           
        //    81: aastore        
        //    82: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //    85: ifeq            1138
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_2        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   120: astore          16
        //   122: aload_0        
        //   123: iconst_2       
        //   124: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   127: dup            
        //   128: iconst_0       
        //   129: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   132: aastore        
        //   133: dup            
        //   134: iconst_1       
        //   135: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   138: aastore        
        //   139: lload           9
        //   141: iconst_2       
        //   142: anewarray       Ljava/lang/Object;
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   151: iconst_1       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x1         
        //   155: swap           
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokevirtual   me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.Vulcan_H:([Ljava/lang/Object;)Z
        //   162: istore          17
        //   164: aload           16
        //   166: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   169: aload           15
        //   171: lload_3        
        //   172: lconst_0       
        //   173: lcmp           
        //   174: iflt            194
        //   177: ifnonnull       192
        //   180: ifne            213
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: iload           17
        //   192: aload           15
        //   194: lload_3        
        //   195: lconst_0       
        //   196: lcmp           
        //   197: ifle            229
        //   200: ifnonnull       227
        //   203: ifeq            214
        //   206: goto            213
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: return         
        //   214: aload           16
        //   216: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   219: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   224: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //   227: aload           15
        //   229: lload_3        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            292
        //   235: ifnonnull       290
        //   238: ifne            622
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload           16
        //   250: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   253: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   258: lload           5
        //   260: dup2_x1        
        //   261: pop2           
        //   262: iconst_2       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x1         
        //   267: swap           
        //   268: iconst_1       
        //   269: swap           
        //   270: aastore        
        //   271: dup_x2         
        //   272: dup_x2         
        //   273: pop            
        //   274: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   277: iconst_0       
        //   278: swap           
        //   279: aastore        
        //   280: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_b:([Ljava/lang/Object;)Z
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: aload           15
        //   292: lload_3        
        //   293: lconst_0       
        //   294: lcmp           
        //   295: iflt            342
        //   298: ifnonnull       340
        //   301: ifne            622
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: aload           16
        //   313: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   316: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   321: iconst_1       
        //   322: anewarray       Ljava/lang/Object;
        //   325: dup_x1         
        //   326: swap           
        //   327: iconst_0       
        //   328: swap           
        //   329: aastore        
        //   330: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jQ:([Ljava/lang/Object;)Z
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: aload           15
        //   342: lload_3        
        //   343: lconst_0       
        //   344: lcmp           
        //   345: ifle            403
        //   348: ifnonnull       401
        //   351: ifne            622
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: aload           16
        //   363: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   366: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   371: lload           13
        //   373: iconst_2       
        //   374: anewarray       Ljava/lang/Object;
        //   377: dup_x2         
        //   378: dup_x2         
        //   379: pop            
        //   380: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   383: iconst_1       
        //   384: swap           
        //   385: aastore        
        //   386: dup_x1         
        //   387: swap           
        //   388: iconst_0       
        //   389: swap           
        //   390: aastore        
        //   391: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_O:([Ljava/lang/Object;)Z
        //   394: goto            401
        //   397: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: aload           15
        //   403: lload_3        
        //   404: lconst_0       
        //   405: lcmp           
        //   406: ifle            453
        //   409: ifnonnull       451
        //   412: ifne            622
        //   415: goto            422
        //   418: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   421: athrow         
        //   422: aload           16
        //   424: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   427: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   432: iconst_1       
        //   433: anewarray       Ljava/lang/Object;
        //   436: dup_x1         
        //   437: swap           
        //   438: iconst_0       
        //   439: swap           
        //   440: aastore        
        //   441: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jW:([Ljava/lang/Object;)Z
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: aload           15
        //   453: lload_3        
        //   454: lconst_0       
        //   455: lcmp           
        //   456: ifle            503
        //   459: ifnonnull       501
        //   462: ifne            622
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aload           16
        //   474: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   477: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   482: iconst_1       
        //   483: anewarray       Ljava/lang/Object;
        //   486: dup_x1         
        //   487: swap           
        //   488: iconst_0       
        //   489: swap           
        //   490: aastore        
        //   491: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j3:([Ljava/lang/Object;)Z
        //   494: goto            501
        //   497: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: aload           15
        //   503: lload_3        
        //   504: lconst_0       
        //   505: lcmp           
        //   506: iflt            553
        //   509: ifnonnull       551
        //   512: ifne            622
        //   515: goto            522
        //   518: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: aload           16
        //   524: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   527: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   532: iconst_1       
        //   533: anewarray       Ljava/lang/Object;
        //   536: dup_x1         
        //   537: swap           
        //   538: iconst_0       
        //   539: swap           
        //   540: aastore        
        //   541: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j6:([Ljava/lang/Object;)Z
        //   544: goto            551
        //   547: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   550: athrow         
        //   551: aload           15
        //   553: lload_3        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            609
        //   559: ifnonnull       601
        //   562: ifne            622
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: aload           16
        //   574: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   577: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   582: iconst_1       
        //   583: anewarray       Ljava/lang/Object;
        //   586: dup_x1         
        //   587: swap           
        //   588: iconst_0       
        //   589: swap           
        //   590: aastore        
        //   591: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j:([Ljava/lang/Object;)Z
        //   594: goto            601
        //   597: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   600: athrow         
        //   601: lload_3        
        //   602: lconst_0       
        //   603: lcmp           
        //   604: iflt            633
        //   607: aload           15
        //   609: ifnonnull       633
        //   612: ifeq            623
        //   615: goto            622
        //   618: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   621: athrow         
        //   622: return         
        //   623: aload           16
        //   625: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   628: invokeinterface org/bukkit/block/Block.getX:()I
        //   633: aload           16
        //   635: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   638: invokeinterface org/bukkit/block/Block.getX:()I
        //   643: aload           15
        //   645: lload_3        
        //   646: lconst_0       
        //   647: lcmp           
        //   648: ifle            699
        //   651: ifnonnull       691
        //   654: if_icmpne       1138
        //   657: goto            664
        //   660: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   663: athrow         
        //   664: aload           16
        //   666: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   669: invokeinterface org/bukkit/block/Block.getY:()I
        //   674: aload           16
        //   676: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   679: invokeinterface org/bukkit/block/Block.getY:()I
        //   684: goto            691
        //   687: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   690: athrow         
        //   691: lload_3        
        //   692: lconst_0       
        //   693: lcmp           
        //   694: iflt            757
        //   697: aload           15
        //   699: ifnonnull       757
        //   702: if_icmpne       1138
        //   705: goto            712
        //   708: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   711: athrow         
        //   712: aload           16
        //   714: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   717: invokeinterface org/bukkit/block/Block.getZ:()I
        //   722: aload           15
        //   724: lload_3        
        //   725: lconst_0       
        //   726: lcmp           
        //   727: iflt            796
        //   730: ifnonnull       794
        //   733: goto            740
        //   736: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   739: athrow         
        //   740: aload           16
        //   742: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   745: invokeinterface org/bukkit/block/Block.getZ:()I
        //   750: goto            757
        //   753: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   756: athrow         
        //   757: if_icmpne       1138
        //   760: aload           16
        //   762: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   765: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   770: dconst_0       
        //   771: dconst_1       
        //   772: dconst_0       
        //   773: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   776: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   779: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   784: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   787: goto            794
        //   790: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   793: athrow         
        //   794: aload           15
        //   796: lload_3        
        //   797: lconst_0       
        //   798: lcmp           
        //   799: iflt            853
        //   802: ifnonnull       851
        //   805: ifeq            1138
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: aload           16
        //   817: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   820: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   825: dconst_0       
        //   826: ldc2_w          -1.0
        //   829: dconst_0       
        //   830: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   833: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   836: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   841: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   844: goto            851
        //   847: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   850: athrow         
        //   851: aload           15
        //   853: lload_3        
        //   854: lconst_0       
        //   855: lcmp           
        //   856: iflt            908
        //   859: ifnonnull       906
        //   862: ifeq            1138
        //   865: goto            872
        //   868: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   871: athrow         
        //   872: aload           16
        //   874: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   877: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   882: dconst_1       
        //   883: dconst_0       
        //   884: dconst_0       
        //   885: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   888: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   891: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   896: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   899: goto            906
        //   902: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   905: athrow         
        //   906: aload           15
        //   908: lload_3        
        //   909: lconst_0       
        //   910: lcmp           
        //   911: ifle            965
        //   914: ifnonnull       963
        //   917: ifeq            1138
        //   920: goto            927
        //   923: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   926: athrow         
        //   927: aload           16
        //   929: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   932: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   937: ldc2_w          -1.0
        //   940: dconst_0       
        //   941: dconst_0       
        //   942: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   945: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   948: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   953: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   956: goto            963
        //   959: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   962: athrow         
        //   963: aload           15
        //   965: lload_3        
        //   966: lconst_0       
        //   967: lcmp           
        //   968: ifle            1026
        //   971: ifnonnull       1018
        //   974: ifeq            1138
        //   977: goto            984
        //   980: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   983: athrow         
        //   984: aload           16
        //   986: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   989: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   994: dconst_0       
        //   995: dconst_0       
        //   996: dconst_1       
        //   997: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1000: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1003: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1008: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //  1011: goto            1018
        //  1014: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1017: athrow         
        //  1018: lload_3        
        //  1019: lconst_0       
        //  1020: lcmp           
        //  1021: iflt            1075
        //  1024: aload           15
        //  1026: ifnonnull       1075
        //  1029: ifeq            1138
        //  1032: goto            1039
        //  1035: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1038: athrow         
        //  1039: aload           16
        //  1041: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1044: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1049: dconst_0       
        //  1050: dconst_0       
        //  1051: ldc2_w          -1.0
        //  1054: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1057: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1060: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1065: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //  1068: goto            1075
        //  1071: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1074: athrow         
        //  1075: ifeq            1138
        //  1078: aload_0        
        //  1079: new             Ljava/lang/StringBuilder;
        //  1082: dup            
        //  1083: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1086: getstatic       me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.d:Ljava/lang/String;
        //  1089: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1092: aload           16
        //  1094: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1097: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1102: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1105: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1108: lload           7
        //  1110: iconst_2       
        //  1111: anewarray       Ljava/lang/Object;
        //  1114: dup_x2         
        //  1115: dup_x2         
        //  1116: pop            
        //  1117: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1120: iconst_1       
        //  1121: swap           
        //  1122: aastore        
        //  1123: dup_x1         
        //  1124: swap           
        //  1125: iconst_0       
        //  1126: swap           
        //  1127: aastore        
        //  1128: invokevirtual   me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.Vulcan_s:([Ljava/lang/Object;)V
        //  1131: goto            1138
        //  1134: invokestatic    me/frep/vulcan/spigot/check/impl/player/airplace/AirPlaceA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1137: athrow         
        //  1138: return         
        //    StackMapTable: 00 5C FF 00 5B 00 0A 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 00 01 07 00 19 03 51 07 00 19 43 07 00 31 FF 00 44 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 01 07 00 19 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 00 4C 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 65 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 58 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 63 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 58 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 58 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 58 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 58 07 00 19 43 01 FF 00 07 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 48 07 00 19 03 00 49 01 5A 07 00 19 03 56 07 00 19 FF 00 03 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 01 FF 00 07 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 03 01 01 07 00 3D 48 07 00 19 03 57 07 00 19 43 01 4C 07 00 19 FF 00 03 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 01 60 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 5F 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 5D 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 5F 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 4E 07 00 19 03 5D 07 00 19 43 01 FF 00 07 00 0C 07 00 02 07 00 3B 07 00 21 04 04 04 04 04 04 07 00 3D 07 00 4D 01 00 02 01 07 00 3D 48 07 00 19 03 5F 07 00 19 43 01 7A 07 00 19 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  67     110    113    117    Ljava/lang/RuntimeException;
        //  164    183    186    190    Ljava/lang/RuntimeException;
        //  192    206    209    213    Ljava/lang/RuntimeException;
        //  227    241    244    248    Ljava/lang/RuntimeException;
        //  238    283    286    290    Ljava/lang/RuntimeException;
        //  290    304    307    311    Ljava/lang/RuntimeException;
        //  301    333    336    340    Ljava/lang/RuntimeException;
        //  340    354    357    361    Ljava/lang/RuntimeException;
        //  351    394    397    401    Ljava/lang/RuntimeException;
        //  401    415    418    422    Ljava/lang/RuntimeException;
        //  412    444    447    451    Ljava/lang/RuntimeException;
        //  451    465    468    472    Ljava/lang/RuntimeException;
        //  462    494    497    501    Ljava/lang/RuntimeException;
        //  501    515    518    522    Ljava/lang/RuntimeException;
        //  512    544    547    551    Ljava/lang/RuntimeException;
        //  551    565    568    572    Ljava/lang/RuntimeException;
        //  562    594    597    601    Ljava/lang/RuntimeException;
        //  601    615    618    622    Ljava/lang/RuntimeException;
        //  633    657    660    664    Ljava/lang/RuntimeException;
        //  654    684    687    691    Ljava/lang/RuntimeException;
        //  691    705    708    712    Ljava/lang/RuntimeException;
        //  702    733    736    740    Ljava/lang/RuntimeException;
        //  712    750    753    757    Ljava/lang/RuntimeException;
        //  757    787    790    794    Ljava/lang/RuntimeException;
        //  794    808    811    815    Ljava/lang/RuntimeException;
        //  805    844    847    851    Ljava/lang/RuntimeException;
        //  851    865    868    872    Ljava/lang/RuntimeException;
        //  862    899    902    906    Ljava/lang/RuntimeException;
        //  906    920    923    927    Ljava/lang/RuntimeException;
        //  917    956    959    963    Ljava/lang/RuntimeException;
        //  963    977    980    984    Ljava/lang/RuntimeException;
        //  974    1011   1014   1018   Ljava/lang/RuntimeException;
        //  1018   1032   1035   1039   Ljava/lang/RuntimeException;
        //  1029   1068   1071   1075   Ljava/lang/RuntimeException;
        //  1075   1131   1134   1138   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0712:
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
    
    public static void Vulcan_l(final String vulcan_n) {
        AirPlaceA.Vulcan_n = vulcan_n;
    }
    
    public static String Vulcan_g() {
        return AirPlaceA.Vulcan_n;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_g() != null) {
            Vulcan_l("ayTuF");
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 114);
        final char[] charArray = "vk>y\u0014Fu".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0140: {
                if (length > 1) {
                    break Label_0140;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 102;
                        case 1 -> 117;
                        case 2 -> 35;
                        case 3 -> 104;
                        case 4 -> 13;
                        case 5 -> 9;
                        default -> 39;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                d = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
