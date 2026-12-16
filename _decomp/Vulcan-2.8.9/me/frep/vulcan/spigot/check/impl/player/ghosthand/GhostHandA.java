// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.ghosthand;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Ghost Hand", type = 'A', complexType = "Bed", description = "Invalid bed break.")
public class GhostHandA extends AbstractCheck
{
    private static int[] Vulcan_E;
    private static final String[] b;
    
    public GhostHandA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          14058534127157
        //    32: lxor           
        //    33: lstore          7
        //    35: pop2           
        //    36: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_J:()[I
        //    39: astore          9
        //    41: aload           4
        //    43: aload           9
        //    45: ifnonnull       99
        //    48: lload           7
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_Q:([Ljava/lang/Object;)Z
        //    66: ifeq            2987
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: aload           4
        //    78: iconst_0       
        //    79: anewarray       Ljava/lang/Object;
        //    82: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: checkcast       Lorg/bukkit/event/block/BlockBreakEvent;
        //   102: astore          10
        //   104: aload           10
        //   106: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   109: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   114: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   117: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   120: iconst_4       
        //   121: aaload         
        //   122: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   125: aload           9
        //   127: ifnonnull       168
        //   130: ifeq            2987
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           10
        //   142: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   145: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   150: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   153: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   156: iconst_5       
        //   157: aaload         
        //   158: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: ifne            2987
        //   171: aconst_null    
        //   172: astore          11
        //   174: aload_0        
        //   175: getfield        me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   185: iconst_0       
        //   186: anewarray       Ljava/lang/Object;
        //   189: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   192: aload           10
        //   194: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   197: invokeinterface org/bukkit/block/Block.getY:()I
        //   202: i2d            
        //   203: dcmpg          
        //   204: aload           9
        //   206: ifnonnull       260
        //   209: ifge            220
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: return         
        //   220: aload           10
        //   222: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   225: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   230: dconst_0       
        //   231: dconst_0       
        //   232: dconst_1       
        //   233: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   236: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   239: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   244: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   247: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   250: astore          21
        //   252: aload           21
        //   254: bipush          6
        //   256: aaload         
        //   257: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   260: ifeq            268
        //   263: getstatic       org/bukkit/block/BlockFace.SOUTH:Lorg/bukkit/block/BlockFace;
        //   266: astore          11
        //   268: aload           10
        //   270: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   273: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   278: ldc2_w          -1.0
        //   281: dconst_0       
        //   282: dconst_0       
        //   283: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   286: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   289: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   294: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   297: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   300: bipush          6
        //   302: aaload         
        //   303: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   306: aload           9
        //   308: lload_2        
        //   309: lconst_0       
        //   310: lcmp           
        //   311: iflt            376
        //   314: ifnonnull       374
        //   317: ifeq            332
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //   330: astore          11
        //   332: aload           10
        //   334: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   337: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   342: dconst_0       
        //   343: dconst_0       
        //   344: ldc2_w          -1.0
        //   347: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   350: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   353: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   358: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   361: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   364: astore          21
        //   366: aload           21
        //   368: bipush          6
        //   370: aaload         
        //   371: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   374: aload           9
        //   376: ifnonnull       434
        //   379: ifeq            394
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: getstatic       org/bukkit/block/BlockFace.NORTH:Lorg/bukkit/block/BlockFace;
        //   392: astore          11
        //   394: aload           10
        //   396: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   399: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   404: dconst_1       
        //   405: dconst_0       
        //   406: dconst_0       
        //   407: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   410: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   413: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   418: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   421: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //   424: astore          21
        //   426: aload           21
        //   428: bipush          6
        //   430: aaload         
        //   431: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   434: ifeq            442
        //   437: getstatic       org/bukkit/block/BlockFace.EAST:Lorg/bukkit/block/BlockFace;
        //   440: astore          11
        //   442: aload           11
        //   444: ifnonnull       452
        //   447: return         
        //   448: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   451: athrow         
        //   452: new             Ljava/util/ArrayList;
        //   455: dup            
        //   456: invokespecial   java/util/ArrayList.<init>:()V
        //   459: astore          12
        //   461: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA$1.Vulcan_l:[I
        //   464: aload           11
        //   466: invokevirtual   org/bukkit/block/BlockFace.ordinal:()I
        //   469: iaload         
        //   470: aload           9
        //   472: lload_2        
        //   473: lconst_0       
        //   474: lcmp           
        //   475: iflt            874
        //   478: ifnonnull       872
        //   481: tableswitch {
        //                2: 516
        //                3: 1138
        //                4: 1766
        //                5: 2388
        //          default: 2987
        //        }
        //   512: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   515: athrow         
        //   516: aload           12
        //   518: aload           10
        //   520: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   523: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   528: dconst_0       
        //   529: ldc2_w          -1.0
        //   532: dconst_0       
        //   533: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   536: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   539: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   544: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   549: pop            
        //   550: aload           12
        //   552: aload           10
        //   554: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   557: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   562: dconst_0       
        //   563: ldc2_w          -1.0
        //   566: dconst_1       
        //   567: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   570: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   573: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   578: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   583: pop            
        //   584: aload           12
        //   586: aload           10
        //   588: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   591: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   596: dconst_0       
        //   597: dconst_0       
        //   598: ldc2_w          -1.0
        //   601: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   604: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   607: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   612: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   617: pop            
        //   618: aload           12
        //   620: aload           10
        //   622: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   625: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   630: ldc2_w          -1.0
        //   633: dconst_0       
        //   634: dconst_0       
        //   635: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   638: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   641: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   646: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   651: pop            
        //   652: aload           12
        //   654: aload           10
        //   656: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   659: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   664: dconst_1       
        //   665: dconst_0       
        //   666: dconst_0       
        //   667: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   670: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   673: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   678: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   683: pop            
        //   684: aload           12
        //   686: aload           10
        //   688: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   691: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   696: ldc2_w          -1.0
        //   699: dconst_0       
        //   700: dconst_1       
        //   701: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   704: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   707: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   712: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   717: pop            
        //   718: aload           12
        //   720: aload           10
        //   722: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   725: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   730: dconst_1       
        //   731: dconst_0       
        //   732: dconst_1       
        //   733: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   736: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   739: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   744: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   749: pop            
        //   750: aload           12
        //   752: aload           10
        //   754: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   757: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   762: dconst_0       
        //   763: dconst_0       
        //   764: ldc2_w          2.0
        //   767: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   770: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   773: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   778: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   783: pop            
        //   784: aload           12
        //   786: aload           10
        //   788: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   791: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   796: dconst_0       
        //   797: dconst_1       
        //   798: dconst_0       
        //   799: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   802: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   805: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   810: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   815: pop            
        //   816: aload           12
        //   818: aload           10
        //   820: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //   823: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   828: dconst_0       
        //   829: dconst_1       
        //   830: dconst_1       
        //   831: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   834: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   837: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   842: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   847: pop            
        //   848: aload           12
        //   850: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //   855: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   860: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //   865: goto            872
        //   868: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   871: athrow         
        //   872: aload           9
        //   874: lload_2        
        //   875: lconst_0       
        //   876: lcmp           
        //   877: iflt            919
        //   880: ifnonnull       917
        //   883: ifeq            936
        //   886: goto            893
        //   889: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   892: athrow         
        //   893: aload           12
        //   895: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //   900: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //   905: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //   910: goto            917
        //   913: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   916: athrow         
        //   917: aload           9
        //   919: ifnonnull       933
        //   922: ifeq            936
        //   925: goto            932
        //   928: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   931: athrow         
        //   932: iconst_1       
        //   933: goto            937
        //   936: iconst_0       
        //   937: istore          13
        //   939: aload           12
        //   941: iconst_0       
        //   942: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //   947: pop            
        //   948: aload           12
        //   950: iconst_0       
        //   951: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //   956: pop            
        //   957: aload           12
        //   959: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //   964: invokedynamic   BootstrapMethod #2, test:()Ljava/util/function/Predicate;
        //   969: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //   974: istore          14
        //   976: iload           13
        //   978: aload           9
        //   980: ifnonnull       1111
        //   983: ifne            1023
        //   986: goto            993
        //   989: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   992: athrow         
        //   993: iload           14
        //   995: lload_2        
        //   996: lconst_0       
        //   997: lcmp           
        //   998: iflt            1111
        //  1001: aload           9
        //  1003: ifnonnull       1111
        //  1006: goto            1013
        //  1009: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1012: athrow         
        //  1013: ifeq            2987
        //  1016: goto            1023
        //  1019: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1022: athrow         
        //  1023: aload_0        
        //  1024: new             Ljava/lang/StringBuilder;
        //  1027: dup            
        //  1028: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1031: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  1034: iconst_2       
        //  1035: aaload         
        //  1036: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1039: aload           11
        //  1041: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1044: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  1047: iconst_0       
        //  1048: aaload         
        //  1049: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1052: aload           12
        //  1054: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1057: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1060: lload           5
        //  1062: iconst_2       
        //  1063: anewarray       Ljava/lang/Object;
        //  1066: dup_x2         
        //  1067: dup_x2         
        //  1068: pop            
        //  1069: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1072: iconst_1       
        //  1073: swap           
        //  1074: aastore        
        //  1075: dup_x1         
        //  1076: swap           
        //  1077: iconst_0       
        //  1078: swap           
        //  1079: aastore        
        //  1080: invokevirtual   me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_s:([Ljava/lang/Object;)V
        //  1083: aload           9
        //  1085: lload_2        
        //  1086: lconst_0       
        //  1087: lcmp           
        //  1088: ifle            1135
        //  1091: ifnonnull       1127
        //  1094: goto            1101
        //  1097: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1100: athrow         
        //  1101: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ru:Z
        //  1104: goto            1111
        //  1107: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1110: athrow         
        //  1111: ifeq            2987
        //  1114: aload           10
        //  1116: iconst_1       
        //  1117: invokevirtual   org/bukkit/event/block/BlockBreakEvent.setCancelled:(Z)V
        //  1120: goto            1127
        //  1123: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1126: athrow         
        //  1127: lload_2        
        //  1128: lconst_0       
        //  1129: lcmp           
        //  1130: iflt            1476
        //  1133: aload           9
        //  1135: ifnull          2987
        //  1138: aload           12
        //  1140: aload           10
        //  1142: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1145: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1150: dconst_0       
        //  1151: ldc2_w          -1.0
        //  1154: dconst_0       
        //  1155: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1158: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1161: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1166: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1171: pop            
        //  1172: aload           12
        //  1174: aload           10
        //  1176: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1179: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1184: dconst_0       
        //  1185: ldc2_w          -1.0
        //  1188: ldc2_w          -1.0
        //  1191: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1194: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1197: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1202: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1207: pop            
        //  1208: aload           12
        //  1210: aload           10
        //  1212: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1215: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1220: dconst_0       
        //  1221: dconst_0       
        //  1222: dconst_1       
        //  1223: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1226: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1229: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1234: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1239: pop            
        //  1240: aload           12
        //  1242: aload           10
        //  1244: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1247: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1252: ldc2_w          -1.0
        //  1255: dconst_0       
        //  1256: dconst_0       
        //  1257: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1260: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1263: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1268: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1273: pop            
        //  1274: aload           12
        //  1276: aload           10
        //  1278: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1281: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1286: dconst_1       
        //  1287: dconst_0       
        //  1288: dconst_0       
        //  1289: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1292: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1295: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1300: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1305: pop            
        //  1306: aload           12
        //  1308: aload           10
        //  1310: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1313: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1318: ldc2_w          -1.0
        //  1321: dconst_0       
        //  1322: ldc2_w          -1.0
        //  1325: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1328: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1331: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1336: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1341: pop            
        //  1342: aload           12
        //  1344: aload           10
        //  1346: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1349: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1354: dconst_1       
        //  1355: dconst_0       
        //  1356: ldc2_w          -1.0
        //  1359: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1362: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1365: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1370: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1375: pop            
        //  1376: aload           12
        //  1378: aload           10
        //  1380: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1383: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1388: dconst_0       
        //  1389: dconst_0       
        //  1390: ldc2_w          -2.0
        //  1393: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1396: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1399: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1404: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1409: pop            
        //  1410: aload           12
        //  1412: aload           10
        //  1414: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1417: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1422: dconst_0       
        //  1423: dconst_1       
        //  1424: dconst_0       
        //  1425: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1428: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1431: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1436: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1441: pop            
        //  1442: aload           12
        //  1444: aload           10
        //  1446: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1449: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1454: dconst_0       
        //  1455: dconst_1       
        //  1456: ldc2_w          -1.0
        //  1459: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1462: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1465: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1470: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1475: pop            
        //  1476: aload           12
        //  1478: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  1483: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //  1488: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  1493: aload           9
        //  1495: lload_2        
        //  1496: lconst_0       
        //  1497: lcmp           
        //  1498: ifle            1547
        //  1501: ifnonnull       1545
        //  1504: goto            1511
        //  1507: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1510: athrow         
        //  1511: ifeq            1564
        //  1514: goto            1521
        //  1517: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1520: athrow         
        //  1521: aload           12
        //  1523: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  1528: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //  1533: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  1538: goto            1545
        //  1541: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1544: athrow         
        //  1545: aload           9
        //  1547: ifnonnull       1561
        //  1550: ifeq            1564
        //  1553: goto            1560
        //  1556: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1559: athrow         
        //  1560: iconst_1       
        //  1561: goto            1565
        //  1564: iconst_0       
        //  1565: istore          15
        //  1567: aload           12
        //  1569: iconst_0       
        //  1570: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  1575: pop            
        //  1576: aload           12
        //  1578: iconst_0       
        //  1579: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  1584: pop            
        //  1585: aload           12
        //  1587: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  1592: invokedynamic   BootstrapMethod #2, test:()Ljava/util/function/Predicate;
        //  1597: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  1602: istore          16
        //  1604: iload           15
        //  1606: aload           9
        //  1608: ifnonnull       1739
        //  1611: ifne            1651
        //  1614: goto            1621
        //  1617: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1620: athrow         
        //  1621: iload           16
        //  1623: lload_2        
        //  1624: lconst_0       
        //  1625: lcmp           
        //  1626: iflt            1739
        //  1629: aload           9
        //  1631: ifnonnull       1739
        //  1634: goto            1641
        //  1637: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1640: athrow         
        //  1641: ifeq            2987
        //  1644: goto            1651
        //  1647: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1650: athrow         
        //  1651: aload_0        
        //  1652: new             Ljava/lang/StringBuilder;
        //  1655: dup            
        //  1656: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1659: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  1662: iconst_1       
        //  1663: aaload         
        //  1664: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1667: aload           11
        //  1669: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1672: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  1675: iconst_3       
        //  1676: aaload         
        //  1677: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1680: aload           12
        //  1682: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1685: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1688: lload           5
        //  1690: iconst_2       
        //  1691: anewarray       Ljava/lang/Object;
        //  1694: dup_x2         
        //  1695: dup_x2         
        //  1696: pop            
        //  1697: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1700: iconst_1       
        //  1701: swap           
        //  1702: aastore        
        //  1703: dup_x1         
        //  1704: swap           
        //  1705: iconst_0       
        //  1706: swap           
        //  1707: aastore        
        //  1708: invokevirtual   me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_s:([Ljava/lang/Object;)V
        //  1711: aload           9
        //  1713: lload_2        
        //  1714: lconst_0       
        //  1715: lcmp           
        //  1716: iflt            1763
        //  1719: ifnonnull       1755
        //  1722: goto            1729
        //  1725: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1728: athrow         
        //  1729: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ru:Z
        //  1732: goto            1739
        //  1735: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1738: athrow         
        //  1739: ifeq            2987
        //  1742: aload           10
        //  1744: iconst_1       
        //  1745: invokevirtual   org/bukkit/event/block/BlockBreakEvent.setCancelled:(Z)V
        //  1748: goto            1755
        //  1751: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1754: athrow         
        //  1755: lload_2        
        //  1756: lconst_0       
        //  1757: lcmp           
        //  1758: ifle            2098
        //  1761: aload           9
        //  1763: ifnull          2987
        //  1766: aload           12
        //  1768: aload           10
        //  1770: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1773: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1778: dconst_0       
        //  1779: ldc2_w          -1.0
        //  1782: dconst_0       
        //  1783: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1786: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1789: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1794: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1799: pop            
        //  1800: aload           12
        //  1802: aload           10
        //  1804: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1807: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1812: dconst_1       
        //  1813: ldc2_w          -1.0
        //  1816: dconst_0       
        //  1817: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1820: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1823: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1828: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1833: pop            
        //  1834: aload           12
        //  1836: aload           10
        //  1838: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1841: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1846: ldc2_w          -1.0
        //  1849: dconst_0       
        //  1850: dconst_0       
        //  1851: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1854: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1857: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1862: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1867: pop            
        //  1868: aload           12
        //  1870: aload           10
        //  1872: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1875: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1880: dconst_0       
        //  1881: dconst_0       
        //  1882: dconst_1       
        //  1883: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1886: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1889: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1894: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1899: pop            
        //  1900: aload           12
        //  1902: aload           10
        //  1904: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1907: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1912: dconst_0       
        //  1913: dconst_0       
        //  1914: ldc2_w          -1.0
        //  1917: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1920: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1923: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1928: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1933: pop            
        //  1934: aload           12
        //  1936: aload           10
        //  1938: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1941: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1946: dconst_1       
        //  1947: dconst_0       
        //  1948: dconst_1       
        //  1949: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1952: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1955: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1960: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1965: pop            
        //  1966: aload           12
        //  1968: aload           10
        //  1970: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  1973: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  1978: dconst_1       
        //  1979: dconst_0       
        //  1980: ldc2_w          -1.0
        //  1983: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  1986: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  1989: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  1994: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1999: pop            
        //  2000: aload           12
        //  2002: aload           10
        //  2004: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2007: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2012: ldc2_w          2.0
        //  2015: dconst_0       
        //  2016: dconst_0       
        //  2017: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2020: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2023: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2028: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2033: pop            
        //  2034: aload           12
        //  2036: aload           10
        //  2038: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2041: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2046: dconst_0       
        //  2047: dconst_1       
        //  2048: dconst_0       
        //  2049: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2052: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2055: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2060: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2065: pop            
        //  2066: aload           12
        //  2068: aload           10
        //  2070: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2073: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2078: dconst_1       
        //  2079: dconst_1       
        //  2080: dconst_0       
        //  2081: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2084: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2087: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2092: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2097: pop            
        //  2098: aload           12
        //  2100: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2105: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //  2110: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2115: aload           9
        //  2117: lload_2        
        //  2118: lconst_0       
        //  2119: lcmp           
        //  2120: ifle            2169
        //  2123: ifnonnull       2167
        //  2126: goto            2133
        //  2129: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2132: athrow         
        //  2133: ifeq            2186
        //  2136: goto            2143
        //  2139: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2142: athrow         
        //  2143: aload           12
        //  2145: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2150: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //  2155: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2160: goto            2167
        //  2163: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2166: athrow         
        //  2167: aload           9
        //  2169: ifnonnull       2183
        //  2172: ifeq            2186
        //  2175: goto            2182
        //  2178: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2181: athrow         
        //  2182: iconst_1       
        //  2183: goto            2187
        //  2186: iconst_0       
        //  2187: istore          17
        //  2189: aload           12
        //  2191: iconst_0       
        //  2192: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  2197: pop            
        //  2198: aload           12
        //  2200: iconst_0       
        //  2201: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  2206: pop            
        //  2207: aload           12
        //  2209: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2214: invokedynamic   BootstrapMethod #2, test:()Ljava/util/function/Predicate;
        //  2219: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2224: istore          18
        //  2226: iload           17
        //  2228: aload           9
        //  2230: ifnonnull       2361
        //  2233: ifne            2273
        //  2236: goto            2243
        //  2239: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2242: athrow         
        //  2243: iload           18
        //  2245: lload_2        
        //  2246: lconst_0       
        //  2247: lcmp           
        //  2248: ifle            2361
        //  2251: aload           9
        //  2253: ifnonnull       2361
        //  2256: goto            2263
        //  2259: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2262: athrow         
        //  2263: ifeq            2987
        //  2266: goto            2273
        //  2269: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2272: athrow         
        //  2273: aload_0        
        //  2274: new             Ljava/lang/StringBuilder;
        //  2277: dup            
        //  2278: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2281: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  2284: iconst_1       
        //  2285: aaload         
        //  2286: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2289: aload           11
        //  2291: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2294: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  2297: iconst_3       
        //  2298: aaload         
        //  2299: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2302: aload           12
        //  2304: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2307: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2310: lload           5
        //  2312: iconst_2       
        //  2313: anewarray       Ljava/lang/Object;
        //  2316: dup_x2         
        //  2317: dup_x2         
        //  2318: pop            
        //  2319: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2322: iconst_1       
        //  2323: swap           
        //  2324: aastore        
        //  2325: dup_x1         
        //  2326: swap           
        //  2327: iconst_0       
        //  2328: swap           
        //  2329: aastore        
        //  2330: invokevirtual   me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_s:([Ljava/lang/Object;)V
        //  2333: aload           9
        //  2335: lload_2        
        //  2336: lconst_0       
        //  2337: lcmp           
        //  2338: iflt            2385
        //  2341: ifnonnull       2377
        //  2344: goto            2351
        //  2347: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2350: athrow         
        //  2351: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ru:Z
        //  2354: goto            2361
        //  2357: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2360: athrow         
        //  2361: ifeq            2987
        //  2364: aload           10
        //  2366: iconst_1       
        //  2367: invokevirtual   org/bukkit/event/block/BlockBreakEvent.setCancelled:(Z)V
        //  2370: goto            2377
        //  2373: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2376: athrow         
        //  2377: lload_2        
        //  2378: lconst_0       
        //  2379: lcmp           
        //  2380: ifle            2726
        //  2383: aload           9
        //  2385: ifnull          2987
        //  2388: aload           12
        //  2390: aload           10
        //  2392: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2395: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2400: dconst_0       
        //  2401: ldc2_w          -1.0
        //  2404: dconst_0       
        //  2405: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2408: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2411: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2416: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2421: pop            
        //  2422: aload           12
        //  2424: aload           10
        //  2426: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2429: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2434: ldc2_w          -1.0
        //  2437: ldc2_w          -1.0
        //  2440: dconst_0       
        //  2441: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2444: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2447: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2452: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2457: pop            
        //  2458: aload           12
        //  2460: aload           10
        //  2462: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2465: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2470: dconst_1       
        //  2471: dconst_0       
        //  2472: dconst_0       
        //  2473: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2476: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2479: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2484: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2489: pop            
        //  2490: aload           12
        //  2492: aload           10
        //  2494: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2497: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2502: dconst_0       
        //  2503: dconst_0       
        //  2504: dconst_1       
        //  2505: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2508: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2511: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2516: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2521: pop            
        //  2522: aload           12
        //  2524: aload           10
        //  2526: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2529: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2534: dconst_0       
        //  2535: dconst_0       
        //  2536: ldc2_w          -1.0
        //  2539: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2542: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2545: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2550: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2555: pop            
        //  2556: aload           12
        //  2558: aload           10
        //  2560: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2563: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2568: ldc2_w          -1.0
        //  2571: dconst_0       
        //  2572: dconst_1       
        //  2573: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2576: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2579: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2584: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2589: pop            
        //  2590: aload           12
        //  2592: aload           10
        //  2594: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2597: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2602: ldc2_w          -1.0
        //  2605: dconst_0       
        //  2606: ldc2_w          -1.0
        //  2609: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2612: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2615: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2620: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2625: pop            
        //  2626: aload           12
        //  2628: aload           10
        //  2630: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2633: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2638: ldc2_w          -2.0
        //  2641: dconst_0       
        //  2642: dconst_0       
        //  2643: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2646: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2649: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2654: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2659: pop            
        //  2660: aload           12
        //  2662: aload           10
        //  2664: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2667: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2672: dconst_0       
        //  2673: dconst_1       
        //  2674: dconst_0       
        //  2675: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2678: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2681: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2686: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2691: pop            
        //  2692: aload           12
        //  2694: aload           10
        //  2696: invokevirtual   org/bukkit/event/block/BlockBreakEvent.getBlock:()Lorg/bukkit/block/Block;
        //  2699: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //  2704: ldc2_w          -1.0
        //  2707: dconst_1       
        //  2708: dconst_0       
        //  2709: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2712: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //  2715: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //  2720: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  2725: pop            
        //  2726: aload           12
        //  2728: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2733: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //  2738: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2743: aload           9
        //  2745: lload_2        
        //  2746: lconst_0       
        //  2747: lcmp           
        //  2748: iflt            2797
        //  2751: ifnonnull       2795
        //  2754: goto            2761
        //  2757: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2760: athrow         
        //  2761: ifeq            2814
        //  2764: goto            2771
        //  2767: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2770: athrow         
        //  2771: aload           12
        //  2773: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2778: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //  2783: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2788: goto            2795
        //  2791: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2794: athrow         
        //  2795: aload           9
        //  2797: ifnonnull       2811
        //  2800: ifeq            2814
        //  2803: goto            2810
        //  2806: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2809: athrow         
        //  2810: iconst_1       
        //  2811: goto            2815
        //  2814: iconst_0       
        //  2815: istore          19
        //  2817: aload           12
        //  2819: iconst_0       
        //  2820: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  2825: pop            
        //  2826: aload           12
        //  2828: iconst_0       
        //  2829: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  2834: pop            
        //  2835: aload           12
        //  2837: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //  2842: invokedynamic   BootstrapMethod #2, test:()Ljava/util/function/Predicate;
        //  2847: invokeinterface java/util/stream/Stream.allMatch:(Ljava/util/function/Predicate;)Z
        //  2852: istore          20
        //  2854: iload           19
        //  2856: aload           9
        //  2858: ifnonnull       2971
        //  2861: ifne            2901
        //  2864: goto            2871
        //  2867: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2870: athrow         
        //  2871: iload           20
        //  2873: lload_2        
        //  2874: lconst_0       
        //  2875: lcmp           
        //  2876: iflt            2971
        //  2879: aload           9
        //  2881: ifnonnull       2971
        //  2884: goto            2891
        //  2887: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2890: athrow         
        //  2891: ifeq            2987
        //  2894: goto            2901
        //  2897: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2900: athrow         
        //  2901: aload_0        
        //  2902: new             Ljava/lang/StringBuilder;
        //  2905: dup            
        //  2906: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2909: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  2912: iconst_1       
        //  2913: aaload         
        //  2914: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2917: aload           11
        //  2919: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2922: getstatic       me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.b:[Ljava/lang/String;
        //  2925: iconst_3       
        //  2926: aaload         
        //  2927: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2930: aload           12
        //  2932: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2935: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2938: lload           5
        //  2940: iconst_2       
        //  2941: anewarray       Ljava/lang/Object;
        //  2944: dup_x2         
        //  2945: dup_x2         
        //  2946: pop            
        //  2947: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2950: iconst_1       
        //  2951: swap           
        //  2952: aastore        
        //  2953: dup_x1         
        //  2954: swap           
        //  2955: iconst_0       
        //  2956: swap           
        //  2957: aastore        
        //  2958: invokevirtual   me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.Vulcan_s:([Ljava/lang/Object;)V
        //  2961: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ru:Z
        //  2964: goto            2971
        //  2967: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2970: athrow         
        //  2971: ifeq            2987
        //  2974: aload           10
        //  2976: iconst_1       
        //  2977: invokevirtual   org/bukkit/event/block/BlockBreakEvent.setCancelled:(Z)V
        //  2980: goto            2987
        //  2983: invokestatic    me/frep/vulcan/spigot/check/impl/player/ghosthand/GhostHandA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2986: athrow         
        //  2987: return         
        //    StackMapTable: 00 83 FF 00 48 00 07 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 00 01 07 00 1A 03 52 07 00 1A 43 07 00 2C FF 00 24 00 08 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 00 01 07 00 1A 03 57 07 00 1A 43 01 FF 00 2E 00 09 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 05 00 01 07 00 1A 03 00 67 01 FF 00 07 00 09 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 00 00 76 07 00 1A 03 04 69 01 FF 00 01 00 09 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 00 02 01 07 00 37 48 07 00 1A 03 04 67 01 07 45 07 00 1A 03 FF 00 3B 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 01 07 00 1A 03 F7 01 5F 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 02 01 07 00 37 4E 07 00 1A 03 53 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 02 01 07 00 37 48 07 00 1A 03 40 01 02 40 01 FF 00 33 00 0C 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 01 01 00 01 07 00 1A 03 4F 07 00 1A 43 01 45 07 00 1A 03 F7 00 49 07 00 1A 03 45 07 00 1A 43 01 4B 07 00 1A 03 47 07 00 37 F9 00 02 FB 01 51 5E 07 00 1A 43 01 45 07 00 1A 03 53 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 02 01 07 00 37 48 07 00 1A 03 40 01 02 40 01 FF 00 33 00 0E 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 00 01 01 00 01 07 00 1A 03 4F 07 00 1A 43 01 45 07 00 1A 03 F7 00 49 07 00 1A 03 45 07 00 1A 43 01 4B 07 00 1A 03 47 07 00 37 FF 00 02 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 00 FB 01 4B 5E 07 00 1A 43 01 45 07 00 1A 03 53 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 02 01 07 00 37 48 07 00 1A 03 40 01 02 40 01 FF 00 33 00 10 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 00 00 00 01 01 00 01 07 00 1A 03 4F 07 00 1A 43 01 45 07 00 1A 03 F7 00 49 07 00 1A 03 45 07 00 1A 43 01 4B 07 00 1A 03 47 07 00 37 FF 00 02 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 00 FB 01 51 5E 07 00 1A 43 01 45 07 00 1A 03 53 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 02 01 07 00 37 48 07 00 1A 03 40 01 02 40 01 FF 00 33 00 12 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 07 00 47 07 00 84 07 00 95 00 00 00 00 00 00 01 01 00 01 07 00 1A 03 4F 07 00 1A 43 01 45 07 00 1A 03 F7 00 41 07 00 1A 43 01 4B 07 00 1A FF 00 03 00 07 07 00 02 07 00 36 04 07 00 22 04 04 07 00 37 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  41     69     72     76     Ljava/lang/RuntimeException;
        //  48     92     95     99     Ljava/lang/RuntimeException;
        //  104    133    136    140    Ljava/lang/RuntimeException;
        //  130    161    164    168    Ljava/lang/RuntimeException;
        //  174    212    215    219    Ljava/lang/RuntimeException;
        //  268    320    323    327    Ljava/lang/RuntimeException;
        //  374    382    385    389    Ljava/lang/RuntimeException;
        //  442    448    448    452    Ljava/lang/RuntimeException;
        //  461    512    512    516    Ljava/lang/RuntimeException;
        //  481    865    868    872    Ljava/lang/RuntimeException;
        //  872    886    889    893    Ljava/lang/RuntimeException;
        //  883    910    913    917    Ljava/lang/RuntimeException;
        //  917    925    928    932    Ljava/lang/RuntimeException;
        //  976    986    989    993    Ljava/lang/RuntimeException;
        //  983    1006   1009   1013   Ljava/lang/RuntimeException;
        //  993    1016   1019   1023   Ljava/lang/RuntimeException;
        //  1013   1094   1097   1101   Ljava/lang/RuntimeException;
        //  1023   1104   1107   1111   Ljava/lang/RuntimeException;
        //  1111   1120   1123   1127   Ljava/lang/RuntimeException;
        //  1127   1504   1507   1511   Ljava/lang/RuntimeException;
        //  1138   1514   1517   1521   Ljava/lang/RuntimeException;
        //  1511   1538   1541   1545   Ljava/lang/RuntimeException;
        //  1545   1553   1556   1560   Ljava/lang/RuntimeException;
        //  1604   1614   1617   1621   Ljava/lang/RuntimeException;
        //  1611   1634   1637   1641   Ljava/lang/RuntimeException;
        //  1621   1644   1647   1651   Ljava/lang/RuntimeException;
        //  1641   1722   1725   1729   Ljava/lang/RuntimeException;
        //  1651   1732   1735   1739   Ljava/lang/RuntimeException;
        //  1739   1748   1751   1755   Ljava/lang/RuntimeException;
        //  1755   2126   2129   2133   Ljava/lang/RuntimeException;
        //  1766   2136   2139   2143   Ljava/lang/RuntimeException;
        //  2133   2160   2163   2167   Ljava/lang/RuntimeException;
        //  2167   2175   2178   2182   Ljava/lang/RuntimeException;
        //  2226   2236   2239   2243   Ljava/lang/RuntimeException;
        //  2233   2256   2259   2263   Ljava/lang/RuntimeException;
        //  2243   2266   2269   2273   Ljava/lang/RuntimeException;
        //  2263   2344   2347   2351   Ljava/lang/RuntimeException;
        //  2273   2354   2357   2361   Ljava/lang/RuntimeException;
        //  2361   2370   2373   2377   Ljava/lang/RuntimeException;
        //  2377   2754   2757   2761   Ljava/lang/RuntimeException;
        //  2388   2764   2767   2771   Ljava/lang/RuntimeException;
        //  2761   2788   2791   2795   Ljava/lang/RuntimeException;
        //  2795   2803   2806   2810   Ljava/lang/RuntimeException;
        //  2854   2864   2867   2871   Ljava/lang/RuntimeException;
        //  2861   2884   2887   2891   Ljava/lang/RuntimeException;
        //  2871   2894   2897   2901   Ljava/lang/RuntimeException;
        //  2891   2964   2967   2971   Ljava/lang/RuntimeException;
        //  2971   2980   2983   2987   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0993:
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
    
    public static void Vulcan_I(final int[] vulcan_E) {
        GhostHandA.Vulcan_E = vulcan_E;
    }
    
    public static int[] Vulcan_J() {
        return GhostHandA.Vulcan_E;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[7];
        int n = 0;
        final int[] array = null;
        String s;
        int n2 = (s = "(\u001dGMD&\n5\nl\u0016YGD9\u0010g\u0011\u0016\nl\u0016YGD9\u0010g\u0011\u0016\b(\u001dGMD&\n5\u0003J:o").length();
        Vulcan_I(array);
        int n3 = 8;
        int n4 = -1;
    Label_0027:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 83));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0256: {
                            if (length > 1) {
                                break Label_0256;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 91;
                                    case 1 -> 44;
                                    case 2 -> 120;
                                    case 3 -> 113;
                                    case 4 -> 116;
                                    case 5 -> 30;
                                    default -> 42;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0027;
                            }
                            n2 = (s = "d\u0014A^F \u001c\u0003d\u0014A").length();
                            n3 = 7;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0027;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 125)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
