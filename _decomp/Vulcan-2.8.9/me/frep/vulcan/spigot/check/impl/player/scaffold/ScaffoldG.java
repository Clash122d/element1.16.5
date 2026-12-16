// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'G', complexType = "Speed", experimental = false, description = "Bridging too quickly.")
public class ScaffoldG extends AbstractCheck
{
    private long Vulcan_S;
    private static final String[] b;
    
    public ScaffoldG(final Vulcan_eR vulcan_eR) {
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
        //    61: ldc2_w          101805075176407
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          127598532482992
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          81541055647596
        //    78: lxor           
        //    79: lstore          14
        //    81: pop2           
        //    82: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    85: istore          16
        //    87: aload_2        
        //    88: iload           16
        //    90: ifne            143
        //    93: lload           14
        //    95: iconst_1       
        //    96: anewarray       Ljava/lang/Object;
        //    99: dup_x2         
        //   100: dup_x2         
        //   101: pop            
        //   102: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   105: iconst_0       
        //   106: swap           
        //   107: aastore        
        //   108: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   111: ifeq            770
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload_2        
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   146: astore          17
        //   148: aload           17
        //   150: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   153: iload           16
        //   155: lload_3        
        //   156: lconst_0       
        //   157: lcmp           
        //   158: ifle            196
        //   161: ifne            194
        //   164: ifne            317
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: aload           17
        //   176: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   179: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   184: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: iload           16
        //   196: lload_3        
        //   197: lconst_0       
        //   198: lcmp           
        //   199: iflt            242
        //   202: ifne            240
        //   205: ifne            317
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: aload_0        
        //   216: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   219: iconst_0       
        //   220: anewarray       Ljava/lang/Object;
        //   223: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   226: iconst_0       
        //   227: anewarray       Ljava/lang/Object;
        //   230: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)Z
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: iload           16
        //   242: lload_3        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: ifle            304
        //   248: ifne            302
        //   251: ifne            317
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload_0        
        //   262: iconst_1       
        //   263: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   266: dup            
        //   267: iconst_0       
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   271: aastore        
        //   272: lload           10
        //   274: iconst_2       
        //   275: anewarray       Ljava/lang/Object;
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_1       
        //   285: swap           
        //   286: aastore        
        //   287: dup_x1         
        //   288: swap           
        //   289: iconst_0       
        //   290: swap           
        //   291: aastore        
        //   292: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_H:([Ljava/lang/Object;)Z
        //   295: goto            302
        //   298: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: iload           16
        //   304: ifne            363
        //   307: ifeq            318
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: return         
        //   318: iload           5
        //   320: iload           6
        //   322: aload           17
        //   324: iload           7
        //   326: i2b            
        //   327: iconst_4       
        //   328: anewarray       Ljava/lang/Object;
        //   331: dup_x1         
        //   332: swap           
        //   333: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   336: iconst_3       
        //   337: swap           
        //   338: aastore        
        //   339: dup_x1         
        //   340: swap           
        //   341: iconst_2       
        //   342: swap           
        //   343: aastore        
        //   344: dup_x1         
        //   345: swap           
        //   346: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   349: iconst_1       
        //   350: swap           
        //   351: aastore        
        //   352: dup_x1         
        //   353: swap           
        //   354: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   357: iconst_0       
        //   358: swap           
        //   359: aastore        
        //   360: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   363: istore          18
        //   365: iload           18
        //   367: ifeq            770
        //   370: invokestatic    java/lang/System.currentTimeMillis:()J
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_S:J
        //   377: lsub           
        //   378: lstore          19
        //   380: aload_0        
        //   381: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   384: iconst_0       
        //   385: anewarray       Ljava/lang/Object;
        //   388: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_r:([Ljava/lang/Object;)F
        //   398: fstore          21
        //   400: aload_0        
        //   401: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   404: iconst_0       
        //   405: anewarray       Ljava/lang/Object;
        //   408: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)D
        //   418: dstore          22
        //   420: aload           17
        //   422: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   425: iconst_1       
        //   426: anewarray       Ljava/lang/Object;
        //   429: dup_x1         
        //   430: swap           
        //   431: iconst_0       
        //   432: swap           
        //   433: aastore        
        //   434: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_v:([Ljava/lang/Object;)Z
        //   437: istore          24
        //   439: dload           22
        //   441: ldc2_w          0.001
        //   444: dcmpg          
        //   445: iload           16
        //   447: lload_3        
        //   448: lconst_0       
        //   449: lcmp           
        //   450: ifle            479
        //   453: ifne            477
        //   456: ifge            562
        //   459: goto            466
        //   462: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   465: athrow         
        //   466: dload           22
        //   468: dconst_0       
        //   469: dcmpl          
        //   470: goto            477
        //   473: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   476: athrow         
        //   477: iload           16
        //   479: lload_3        
        //   480: lconst_0       
        //   481: lcmp           
        //   482: iflt            513
        //   485: ifne            511
        //   488: ifle            562
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: lload           19
        //   500: ldc2_w          300
        //   503: lcmp           
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: iload           16
        //   513: lload_3        
        //   514: lconst_0       
        //   515: lcmp           
        //   516: ifle            545
        //   519: ifne            543
        //   522: ifge            562
        //   525: goto            532
        //   528: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   531: athrow         
        //   532: fload           21
        //   534: fconst_2       
        //   535: fcmpg          
        //   536: goto            543
        //   539: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   542: athrow         
        //   543: iload           16
        //   545: ifne            559
        //   548: ifge            562
        //   551: goto            558
        //   554: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: iconst_1       
        //   559: goto            563
        //   562: iconst_0       
        //   563: istore          25
        //   565: iload           25
        //   567: iload           16
        //   569: lload_3        
        //   570: lconst_0       
        //   571: lcmp           
        //   572: ifle            598
        //   575: ifne            590
        //   578: ifeq            748
        //   581: goto            588
        //   584: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   587: athrow         
        //   588: iload           24
        //   590: lload_3        
        //   591: lconst_0       
        //   592: lcmp           
        //   593: ifle            654
        //   596: iload           16
        //   598: ifne            654
        //   601: ifne            748
        //   604: goto            611
        //   607: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   610: athrow         
        //   611: aload_0        
        //   612: iload           16
        //   614: ifne            764
        //   617: goto            624
        //   620: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   623: athrow         
        //   624: lload           12
        //   626: iconst_1       
        //   627: anewarray       Ljava/lang/Object;
        //   630: dup_x2         
        //   631: dup_x2         
        //   632: pop            
        //   633: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   636: iconst_0       
        //   637: swap           
        //   638: aastore        
        //   639: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_p:([Ljava/lang/Object;)D
        //   642: aload_0        
        //   643: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_A:D
        //   646: dcmpl          
        //   647: goto            654
        //   650: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   653: athrow         
        //   654: lload_3        
        //   655: lconst_0       
        //   656: lcmp           
        //   657: ifle            738
        //   660: ifle            763
        //   663: aload_0        
        //   664: new             Ljava/lang/StringBuilder;
        //   667: dup            
        //   668: invokespecial   java/lang/StringBuilder.<init>:()V
        //   671: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.b:[Ljava/lang/String;
        //   674: iconst_2       
        //   675: aaload         
        //   676: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   679: fload           21
        //   681: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   684: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.b:[Ljava/lang/String;
        //   687: iconst_1       
        //   688: aaload         
        //   689: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   692: lload           19
        //   694: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   697: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.b:[Ljava/lang/String;
        //   700: iconst_0       
        //   701: aaload         
        //   702: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   705: dload           22
        //   707: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   710: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   713: lload           8
        //   715: iconst_2       
        //   716: anewarray       Ljava/lang/Object;
        //   719: dup_x2         
        //   720: dup_x2         
        //   721: pop            
        //   722: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   725: iconst_1       
        //   726: swap           
        //   727: aastore        
        //   728: dup_x1         
        //   729: swap           
        //   730: iconst_0       
        //   731: swap           
        //   732: aastore        
        //   733: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_s:([Ljava/lang/Object;)V
        //   736: iload           16
        //   738: ifeq            763
        //   741: goto            748
        //   744: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   747: athrow         
        //   748: aload_0        
        //   749: iconst_0       
        //   750: anewarray       Ljava/lang/Object;
        //   753: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_f:([Ljava/lang/Object;)V
        //   756: goto            763
        //   759: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   762: athrow         
        //   763: aload_0        
        //   764: invokestatic    java/lang/System.currentTimeMillis:()J
        //   767: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldG.Vulcan_S:J
        //   770: return         
        //    StackMapTable: 00 3C FF 00 75 00 0C 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 00 01 07 00 1C 03 51 07 00 1C 43 07 00 36 FF 00 1A 00 0D 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 00 01 07 00 1C 03 4F 07 00 1C 43 01 FF 00 01 00 0D 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 00 02 01 01 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0D 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 00 02 01 01 4E 07 00 1C 03 64 07 00 1C 43 01 FF 00 01 00 0D 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 00 02 01 01 48 07 00 1C 03 00 6C 01 FF 00 62 00 12 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 00 01 07 00 1C 03 46 07 00 1C 43 01 FF 00 01 00 12 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 00 02 01 01 4E 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 12 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 00 02 01 01 4E 07 00 1C 03 46 07 00 1C 43 01 FF 00 01 00 12 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 00 02 01 01 48 07 00 1C 03 40 01 02 40 01 FF 00 14 00 13 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 01 00 01 07 00 1C 03 41 01 FF 00 07 00 13 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 07 00 50 01 04 02 03 01 01 00 02 01 01 48 07 00 1C 03 48 07 00 1C 43 07 00 02 59 07 00 1C 43 01 F7 00 53 01 45 07 00 1C 03 4A 07 00 1C 03 40 07 00 02 FF 00 05 00 0C 07 00 02 07 00 40 07 00 24 04 01 01 01 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  87     114    117    121    Ljava/lang/RuntimeException;
        //  93     136    139    143    Ljava/lang/RuntimeException;
        //  148    167    170    174    Ljava/lang/RuntimeException;
        //  164    187    190    194    Ljava/lang/RuntimeException;
        //  194    208    211    215    Ljava/lang/RuntimeException;
        //  205    233    236    240    Ljava/lang/RuntimeException;
        //  240    254    257    261    Ljava/lang/RuntimeException;
        //  251    295    298    302    Ljava/lang/RuntimeException;
        //  302    310    313    317    Ljava/lang/RuntimeException;
        //  439    459    462    466    Ljava/lang/RuntimeException;
        //  456    470    473    477    Ljava/lang/RuntimeException;
        //  477    491    494    498    Ljava/lang/RuntimeException;
        //  488    504    507    511    Ljava/lang/RuntimeException;
        //  511    525    528    532    Ljava/lang/RuntimeException;
        //  522    536    539    543    Ljava/lang/RuntimeException;
        //  543    551    554    558    Ljava/lang/RuntimeException;
        //  565    581    584    588    Ljava/lang/RuntimeException;
        //  590    604    607    611    Ljava/lang/RuntimeException;
        //  601    617    620    624    Ljava/lang/RuntimeException;
        //  611    647    650    654    Ljava/lang/RuntimeException;
        //  654    741    744    748    Ljava/lang/RuntimeException;
        //  663    756    759    763    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0611:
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
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "K\u000ef\nCkZ\u0019\u000eq\u0000Ii\u0002\u0007K\u000b`\u0005G~\u0002\u0006\n\u0001b\u0005C:").length();
        int char1 = 14;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 8);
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
                                case 0 -> 99;
                                case 1 -> 103;
                                case 2 -> 13;
                                case 3 -> 97;
                                case 4 -> 46;
                                case 5 -> 15;
                                default -> 55;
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
