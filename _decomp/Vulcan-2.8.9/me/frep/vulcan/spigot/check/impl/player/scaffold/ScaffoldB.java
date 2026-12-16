// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'B', complexType = "Interact", experimental = false, description = "Invalid interact.")
public class ScaffoldB extends AbstractCheck
{
    private long Vulcan_C;
    private static final String[] b;
    
    public ScaffoldB(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          134294113324725
        //    24: lxor           
        //    25: dup2           
        //    26: bipush          32
        //    28: lushr          
        //    29: l2i            
        //    30: istore          5
        //    32: dup2           
        //    33: bipush          32
        //    35: lshl           
        //    36: bipush          40
        //    38: lushr          
        //    39: l2i            
        //    40: istore          6
        //    42: dup2           
        //    43: bipush          56
        //    45: lshl           
        //    46: bipush          56
        //    48: lushr          
        //    49: l2i            
        //    50: istore          7
        //    52: pop2           
        //    53: dup2           
        //    54: ldc2_w          99927444616179
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          45283433148973
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          76867106558576
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          101805075176407
        //    78: lxor           
        //    79: lstore          14
        //    81: dup2           
        //    82: ldc2_w          127598532482992
        //    85: lxor           
        //    86: lstore          16
        //    88: dup2           
        //    89: ldc2_w          81541055647596
        //    92: lxor           
        //    93: lstore          18
        //    95: dup2           
        //    96: ldc2_w          101746221169358
        //    99: lxor           
        //   100: lstore          20
        //   102: pop2           
        //   103: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //   106: istore          22
        //   108: aload_2        
        //   109: iload           22
        //   111: ifne            164
        //   114: lload           18
        //   116: iconst_1       
        //   117: anewarray       Ljava/lang/Object;
        //   120: dup_x2         
        //   121: dup_x2         
        //   122: pop            
        //   123: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   126: iconst_0       
        //   127: swap           
        //   128: aastore        
        //   129: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   132: ifeq            803
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload_2        
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   157: goto            164
        //   160: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   167: astore          23
        //   169: aload           23
        //   171: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   174: iload           22
        //   176: ifne            235
        //   179: ifeq            190
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: return         
        //   190: iload           5
        //   192: iload           6
        //   194: aload           23
        //   196: iload           7
        //   198: i2b            
        //   199: iconst_4       
        //   200: anewarray       Ljava/lang/Object;
        //   203: dup_x1         
        //   204: swap           
        //   205: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   208: iconst_3       
        //   209: swap           
        //   210: aastore        
        //   211: dup_x1         
        //   212: swap           
        //   213: iconst_2       
        //   214: swap           
        //   215: aastore        
        //   216: dup_x1         
        //   217: swap           
        //   218: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   221: iconst_1       
        //   222: swap           
        //   223: aastore        
        //   224: dup_x1         
        //   225: swap           
        //   226: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   229: iconst_0       
        //   230: swap           
        //   231: aastore        
        //   232: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   235: istore          24
        //   237: invokestatic    java/lang/System.currentTimeMillis:()J
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_C:J
        //   244: lsub           
        //   245: lstore          25
        //   247: aload           23
        //   249: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   252: aload           23
        //   254: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   257: invokeinterface org/bukkit/block/Block.getFace:(Lorg/bukkit/block/Block;)Lorg/bukkit/block/BlockFace;
        //   262: astore          27
        //   264: aload           23
        //   266: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   269: lload           10
        //   271: dup2_x1        
        //   272: pop2           
        //   273: iconst_2       
        //   274: anewarray       Ljava/lang/Object;
        //   277: dup_x1         
        //   278: swap           
        //   279: iconst_1       
        //   280: swap           
        //   281: aastore        
        //   282: dup_x2         
        //   283: dup_x2         
        //   284: pop            
        //   285: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   288: iconst_0       
        //   289: swap           
        //   290: aastore        
        //   291: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_i:([Ljava/lang/Object;)Z
        //   294: iload           22
        //   296: ifne            461
        //   299: ifne            460
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: aload           23
        //   311: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   314: lload           12
        //   316: dup2_x1        
        //   317: pop2           
        //   318: iconst_2       
        //   319: anewarray       Ljava/lang/Object;
        //   322: dup_x1         
        //   323: swap           
        //   324: iconst_1       
        //   325: swap           
        //   326: aastore        
        //   327: dup_x2         
        //   328: dup_x2         
        //   329: pop            
        //   330: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   333: iconst_0       
        //   334: swap           
        //   335: aastore        
        //   336: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:([Ljava/lang/Object;)Z
        //   339: iload           22
        //   341: ifne            461
        //   344: goto            351
        //   347: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   350: athrow         
        //   351: ifne            460
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: aload           23
        //   363: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   366: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   371: iconst_1       
        //   372: anewarray       Ljava/lang/Object;
        //   375: dup_x1         
        //   376: swap           
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j3:([Ljava/lang/Object;)Z
        //   383: iload           22
        //   385: ifne            461
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: ifne            460
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: aload           23
        //   407: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   410: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   415: lload           20
        //   417: iconst_2       
        //   418: anewarray       Ljava/lang/Object;
        //   421: dup_x2         
        //   422: dup_x2         
        //   423: pop            
        //   424: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   427: iconst_1       
        //   428: swap           
        //   429: aastore        
        //   430: dup_x1         
        //   431: swap           
        //   432: iconst_0       
        //   433: swap           
        //   434: aastore        
        //   435: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_G:([Ljava/lang/Object;)Z
        //   438: iload           22
        //   440: ifne            461
        //   443: goto            450
        //   446: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: ifeq            464
        //   453: goto            460
        //   456: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   459: athrow         
        //   460: iconst_1       
        //   461: goto            465
        //   464: iconst_0       
        //   465: istore          28
        //   467: aload_0        
        //   468: iconst_5       
        //   469: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   472: dup            
        //   473: iconst_0       
        //   474: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   477: aastore        
        //   478: dup            
        //   479: iconst_1       
        //   480: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   483: aastore        
        //   484: dup            
        //   485: iconst_2       
        //   486: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   489: aastore        
        //   490: dup            
        //   491: iconst_3       
        //   492: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   495: aastore        
        //   496: dup            
        //   497: iconst_4       
        //   498: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   501: aastore        
        //   502: lload           14
        //   504: iconst_2       
        //   505: anewarray       Ljava/lang/Object;
        //   508: dup_x2         
        //   509: dup_x2         
        //   510: pop            
        //   511: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   514: iconst_1       
        //   515: swap           
        //   516: aastore        
        //   517: dup_x1         
        //   518: swap           
        //   519: iconst_0       
        //   520: swap           
        //   521: aastore        
        //   522: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_H:([Ljava/lang/Object;)Z
        //   525: istore          29
        //   527: iload           24
        //   529: ifeq            579
        //   532: aload           27
        //   534: getstatic       org/bukkit/block/BlockFace.SELF:Lorg/bukkit/block/BlockFace;
        //   537: if_acmpne       579
        //   540: goto            547
        //   543: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   546: athrow         
        //   547: lload           25
        //   549: ldc2_w          300
        //   552: lcmp           
        //   553: iload           22
        //   555: ifne            576
        //   558: goto            565
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: ifge            579
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: iconst_1       
        //   576: goto            580
        //   579: iconst_0       
        //   580: istore          30
        //   582: iload           30
        //   584: iload           22
        //   586: lload_3        
        //   587: lconst_0       
        //   588: lcmp           
        //   589: iflt            609
        //   592: ifne            607
        //   595: ifeq            781
        //   598: goto            605
        //   601: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   604: athrow         
        //   605: iload           29
        //   607: iload           22
        //   609: lload_3        
        //   610: lconst_0       
        //   611: lcmp           
        //   612: iflt            638
        //   615: ifne            630
        //   618: ifne            781
        //   621: goto            628
        //   624: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   627: athrow         
        //   628: iload           28
        //   630: lload_3        
        //   631: lconst_0       
        //   632: lcmp           
        //   633: ifle            694
        //   636: iload           22
        //   638: ifne            694
        //   641: ifne            781
        //   644: goto            651
        //   647: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   650: athrow         
        //   651: aload_0        
        //   652: iload           22
        //   654: ifne            797
        //   657: goto            664
        //   660: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   663: athrow         
        //   664: lload           16
        //   666: iconst_1       
        //   667: anewarray       Ljava/lang/Object;
        //   670: dup_x2         
        //   671: dup_x2         
        //   672: pop            
        //   673: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   676: iconst_0       
        //   677: swap           
        //   678: aastore        
        //   679: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_p:([Ljava/lang/Object;)D
        //   682: aload_0        
        //   683: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_A:D
        //   686: dcmpl          
        //   687: goto            694
        //   690: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   693: athrow         
        //   694: lload_3        
        //   695: lconst_0       
        //   696: lcmp           
        //   697: iflt            771
        //   700: ifle            796
        //   703: aload_0        
        //   704: new             Ljava/lang/StringBuilder;
        //   707: dup            
        //   708: invokespecial   java/lang/StringBuilder.<init>:()V
        //   711: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.b:[Ljava/lang/String;
        //   714: iconst_1       
        //   715: aaload         
        //   716: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   719: lload           25
        //   721: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   724: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.b:[Ljava/lang/String;
        //   727: iconst_0       
        //   728: aaload         
        //   729: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   732: aload           27
        //   734: invokevirtual   org/bukkit/block/BlockFace.toString:()Ljava/lang/String;
        //   737: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   740: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   743: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   746: lload           8
        //   748: iconst_2       
        //   749: anewarray       Ljava/lang/Object;
        //   752: dup_x2         
        //   753: dup_x2         
        //   754: pop            
        //   755: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   758: iconst_1       
        //   759: swap           
        //   760: aastore        
        //   761: dup_x1         
        //   762: swap           
        //   763: iconst_0       
        //   764: swap           
        //   765: aastore        
        //   766: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_s:([Ljava/lang/Object;)V
        //   769: iload           22
        //   771: ifeq            796
        //   774: goto            781
        //   777: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   780: athrow         
        //   781: aload_0        
        //   782: iconst_0       
        //   783: anewarray       Ljava/lang/Object;
        //   786: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_f:([Ljava/lang/Object;)V
        //   789: goto            796
        //   792: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   795: athrow         
        //   796: aload_0        
        //   797: invokestatic    java/lang/System.currentTimeMillis:()J
        //   800: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldB.Vulcan_C:J
        //   803: return         
        //    StackMapTable: 00 37 FF 00 8A 00 0F 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 00 01 07 00 1C 03 51 07 00 1C 43 07 00 3C FF 00 14 00 10 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 00 01 07 00 1C 03 00 6C 01 FF 00 45 00 13 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 01 04 07 00 7E 00 01 07 00 1C 03 65 07 00 1C 43 01 45 07 00 1C 03 5D 07 00 1C 43 01 45 07 00 1C 03 68 07 00 1C 43 01 45 07 00 1C 03 40 01 02 40 01 FF 00 4D 00 15 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 01 04 07 00 7E 01 01 00 01 07 00 1C 03 4D 07 00 1C 43 01 45 07 00 1C 03 40 01 02 40 01 FF 00 14 00 16 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 01 04 07 00 7E 01 01 01 00 01 07 00 1C 03 41 01 FF 00 01 00 16 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 01 04 07 00 7E 01 01 01 00 02 01 01 4E 07 00 1C 03 41 01 FF 00 07 00 16 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 07 00 56 01 04 07 00 7E 01 01 01 00 02 01 01 48 07 00 1C 03 48 07 00 1C 43 07 00 02 59 07 00 1C 43 01 F7 00 4C 01 45 07 00 1C 03 4A 07 00 1C 03 40 07 00 02 FF 00 05 00 0F 07 00 02 07 00 46 07 00 24 04 01 01 01 04 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  108    135    138    142    Ljava/lang/RuntimeException;
        //  114    157    160    164    Ljava/lang/RuntimeException;
        //  169    182    185    189    Ljava/lang/RuntimeException;
        //  264    302    305    309    Ljava/lang/RuntimeException;
        //  299    344    347    351    Ljava/lang/RuntimeException;
        //  309    354    357    361    Ljava/lang/RuntimeException;
        //  351    388    391    395    Ljava/lang/RuntimeException;
        //  361    398    401    405    Ljava/lang/RuntimeException;
        //  395    443    446    450    Ljava/lang/RuntimeException;
        //  405    453    456    460    Ljava/lang/RuntimeException;
        //  527    540    543    547    Ljava/lang/RuntimeException;
        //  532    558    561    565    Ljava/lang/RuntimeException;
        //  547    568    571    575    Ljava/lang/RuntimeException;
        //  582    598    601    605    Ljava/lang/RuntimeException;
        //  607    621    624    628    Ljava/lang/RuntimeException;
        //  630    644    647    651    Ljava/lang/RuntimeException;
        //  641    657    660    664    Ljava/lang/RuntimeException;
        //  651    687    690    694    Ljava/lang/RuntimeException;
        //  694    774    777    781    Ljava/lang/RuntimeException;
        //  703    789    792    796    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0309:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "}+IBCL\u00069(D@_L").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 103);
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
                                case 0 -> 58;
                                case 1 -> 42;
                                case 2 -> 79;
                                case 3 -> 70;
                                case 4 -> 65;
                                case 5 -> 22;
                                default -> 52;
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
