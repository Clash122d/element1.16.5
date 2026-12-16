// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.util.Vector;
import org.bukkit.block.BlockFace;
import java.util.ArrayList;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.List;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'N', complexType = "Expand", description = "Invalid block face.", experimental = true)
public class ScaffoldN extends AbstractCheck
{
    private List Vulcan_E;
    private static final long b;
    private static final String[] d;
    
    public ScaffoldN(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_E = new ArrayList();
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
        //    21: ldc2_w          32612076220854
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          132514113689135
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
        //    56: ldc2_w          81541055647596
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    66: istore          17
        //    68: aload_2        
        //    69: iload           17
        //    71: ifne            124
        //    74: lload           15
        //    76: iconst_1       
        //    77: anewarray       Ljava/lang/Object;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //    92: ifeq            1331
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_2        
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/Object;
        //   114: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   127: astore          18
        //   129: aload           18
        //   131: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   134: iload           17
        //   136: lload_3        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: ifle            186
        //   142: ifne            184
        //   145: ifne            284
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload           18
        //   157: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   160: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   165: iconst_1       
        //   166: anewarray       Ljava/lang/Object;
        //   169: dup_x1         
        //   170: swap           
        //   171: iconst_0       
        //   172: swap           
        //   173: aastore        
        //   174: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jM:([Ljava/lang/Object;)Z
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           17
        //   186: lload_3        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: iflt            227
        //   192: ifne            225
        //   195: ifne            284
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: aload           18
        //   207: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   210: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: iload           17
        //   227: ifne            281
        //   230: ifne            284
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: aload           18
        //   242: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   245: iload           17
        //   247: ifne            290
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   262: iconst_1       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x1         
        //   267: swap           
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jh:([Ljava/lang/Object;)Z
        //   274: goto            281
        //   277: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: ifeq            285
        //   284: return         
        //   285: aload           18
        //   287: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   290: astore          19
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_E:Ljava/util/List;
        //   296: aload           18
        //   298: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   301: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   306: iload           17
        //   308: ifne            1330
        //   311: ifeq            1319
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: aload           18
        //   323: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   326: invokeinterface org/bukkit/block/Block.getY:()I
        //   331: i2d            
        //   332: aload_0        
        //   333: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   336: iconst_0       
        //   337: anewarray       Ljava/lang/Object;
        //   340: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   343: iconst_0       
        //   344: anewarray       Ljava/lang/Object;
        //   347: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   350: dcmpg          
        //   351: iload           17
        //   353: ifne            374
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: ifge            377
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: iconst_1       
        //   374: goto            378
        //   377: iconst_0       
        //   378: istore          20
        //   380: aload           18
        //   382: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   385: aload           18
        //   387: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   390: invokeinterface org/bukkit/block/Block.getFace:(Lorg/bukkit/block/Block;)Lorg/bukkit/block/BlockFace;
        //   395: astore          21
        //   397: iconst_0       
        //   398: anewarray       Ljava/lang/Object;
        //   401: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   404: ifeq            438
        //   407: aload_0        
        //   408: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   418: iconst_0       
        //   419: anewarray       Ljava/lang/Object;
        //   422: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   425: astore          22
        //   427: lload_3        
        //   428: lconst_0       
        //   429: lcmp           
        //   430: ifle            458
        //   433: iload           17
        //   435: ifeq            458
        //   438: aload_0        
        //   439: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   442: iconst_0       
        //   443: anewarray       Ljava/lang/Object;
        //   446: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   449: iconst_0       
        //   450: anewarray       Ljava/lang/Object;
        //   453: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   456: astore          22
        //   458: aload           22
        //   460: ifnull          493
        //   463: aload           21
        //   465: lload_3        
        //   466: lconst_0       
        //   467: lcmp           
        //   468: ifle            496
        //   471: iload           17
        //   473: ifne            496
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: ifnonnull       494
        //   486: goto            493
        //   489: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   492: athrow         
        //   493: return         
        //   494: aload           21
        //   496: getstatic       org/bukkit/block/BlockFace.DOWN:Lorg/bukkit/block/BlockFace;
        //   499: iload           17
        //   501: lload_3        
        //   502: lconst_0       
        //   503: lcmp           
        //   504: ifle            534
        //   507: ifne            532
        //   510: if_acmpeq       562
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: aload           21
        //   522: getstatic       org/bukkit/block/BlockFace.UP:Lorg/bukkit/block/BlockFace;
        //   525: goto            532
        //   528: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   531: athrow         
        //   532: iload           17
        //   534: ifne            559
        //   537: if_acmpeq       562
        //   540: goto            547
        //   543: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   546: athrow         
        //   547: aload           21
        //   549: getstatic       org/bukkit/block/BlockFace.SELF:Lorg/bukkit/block/BlockFace;
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: if_acmpne       563
        //   562: return         
        //   563: aload_0        
        //   564: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   567: iconst_0       
        //   568: anewarray       Ljava/lang/Object;
        //   571: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   574: iconst_0       
        //   575: anewarray       Ljava/lang/Object;
        //   578: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   581: aload           18
        //   583: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   586: invokeinterface org/bukkit/block/Block.getX:()I
        //   591: i2d            
        //   592: dsub           
        //   593: invokestatic    java/lang/Math.abs:(D)D
        //   596: dstore          23
        //   598: aload_0        
        //   599: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   602: iconst_0       
        //   603: anewarray       Ljava/lang/Object;
        //   606: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   609: iconst_0       
        //   610: anewarray       Ljava/lang/Object;
        //   613: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   616: aload           18
        //   618: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   621: invokeinterface org/bukkit/block/Block.getZ:()I
        //   626: i2d            
        //   627: dsub           
        //   628: invokestatic    java/lang/Math.abs:(D)D
        //   631: dstore          25
        //   633: dload           23
        //   635: dload           25
        //   637: iconst_2       
        //   638: anewarray       Ljava/lang/Object;
        //   641: dup_x2         
        //   642: dup_x2         
        //   643: pop            
        //   644: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   647: iconst_1       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x2         
        //   651: dup_x2         
        //   652: pop            
        //   653: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   662: dstore          27
        //   664: aload           18
        //   666: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   669: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   674: invokevirtual   org/bukkit/Location.getBlockX:()I
        //   677: istore          29
        //   679: aload           18
        //   681: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   684: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //   689: invokevirtual   org/bukkit/Location.getBlockZ:()I
        //   692: istore          30
        //   694: aload_0        
        //   695: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   698: iconst_0       
        //   699: anewarray       Ljava/lang/Object;
        //   702: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   705: iconst_0       
        //   706: anewarray       Ljava/lang/Object;
        //   709: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:([Ljava/lang/Object;)I
        //   712: istore          31
        //   714: aload_0        
        //   715: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   718: iconst_0       
        //   719: anewarray       Ljava/lang/Object;
        //   722: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   725: iconst_0       
        //   726: anewarray       Ljava/lang/Object;
        //   729: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HQ:([Ljava/lang/Object;)I
        //   732: istore          32
        //   734: iload           29
        //   736: iload           17
        //   738: lload_3        
        //   739: lconst_0       
        //   740: lcmp           
        //   741: iflt            749
        //   744: ifne            793
        //   747: iload           31
        //   749: if_icmpeq       785
        //   752: goto            759
        //   755: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   758: athrow         
        //   759: iload           30
        //   761: iload           17
        //   763: ifne            793
        //   766: goto            773
        //   769: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   772: athrow         
        //   773: iload           32
        //   775: if_icmpne       796
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: iconst_1       
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: goto            797
        //   796: iconst_0       
        //   797: istore          33
        //   799: aload           22
        //   801: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   804: iload           17
        //   806: lload_3        
        //   807: lconst_0       
        //   808: lcmp           
        //   809: iflt            829
        //   812: ifne            827
        //   815: ifeq            903
        //   818: goto            825
        //   821: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   824: athrow         
        //   825: iload           20
        //   827: iload           17
        //   829: lload_3        
        //   830: lconst_0       
        //   831: lcmp           
        //   832: ifle            863
        //   835: ifne            861
        //   838: ifeq            903
        //   841: goto            848
        //   844: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   847: athrow         
        //   848: dload           27
        //   850: ldc2_w          1.85
        //   853: dcmpl          
        //   854: goto            861
        //   857: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   860: athrow         
        //   861: iload           17
        //   863: lload_3        
        //   864: lconst_0       
        //   865: lcmp           
        //   866: iflt            886
        //   869: ifne            884
        //   872: ifle            903
        //   875: goto            882
        //   878: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   881: athrow         
        //   882: iload           33
        //   884: iload           17
        //   886: ifne            900
        //   889: ifeq            903
        //   892: goto            899
        //   895: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   898: athrow         
        //   899: iconst_1       
        //   900: goto            904
        //   903: iconst_0       
        //   904: istore          34
        //   906: aload_0        
        //   907: iconst_2       
        //   908: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   911: dup            
        //   912: iconst_0       
        //   913: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   916: aastore        
        //   917: dup            
        //   918: iconst_1       
        //   919: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   922: aastore        
        //   923: lload           11
        //   925: iconst_2       
        //   926: anewarray       Ljava/lang/Object;
        //   929: dup_x2         
        //   930: dup_x2         
        //   931: pop            
        //   932: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   935: iconst_1       
        //   936: swap           
        //   937: aastore        
        //   938: dup_x1         
        //   939: swap           
        //   940: iconst_0       
        //   941: swap           
        //   942: aastore        
        //   943: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_H:([Ljava/lang/Object;)Z
        //   946: istore          35
        //   948: iload           34
        //   950: iload           17
        //   952: ifne            967
        //   955: ifeq            1310
        //   958: goto            965
        //   961: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   964: athrow         
        //   965: iload           35
        //   967: ifne            1310
        //   970: new             Lme/frep/vulcan/spigot/Vulcan_F;
        //   973: dup            
        //   974: aload_0        
        //   975: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   978: iconst_0       
        //   979: anewarray       Ljava/lang/Object;
        //   982: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   985: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   990: invokevirtual   org/bukkit/Location.toVector:()Lorg/bukkit/util/Vector;
        //   993: aload_0        
        //   994: aload_0        
        //   995: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   998: iconst_0       
        //   999: anewarray       Ljava/lang/Object;
        //  1002: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  1005: iconst_0       
        //  1006: anewarray       Ljava/lang/Object;
        //  1009: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //  1012: lload           5
        //  1014: dup2_x1        
        //  1015: pop2           
        //  1016: aload_0        
        //  1017: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1020: iconst_0       
        //  1021: anewarray       Ljava/lang/Object;
        //  1024: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  1027: iconst_0       
        //  1028: anewarray       Ljava/lang/Object;
        //  1031: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //  1034: iconst_3       
        //  1035: anewarray       Ljava/lang/Object;
        //  1038: dup_x1         
        //  1039: swap           
        //  1040: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  1043: iconst_2       
        //  1044: swap           
        //  1045: aastore        
        //  1046: dup_x1         
        //  1047: swap           
        //  1048: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  1051: iconst_1       
        //  1052: swap           
        //  1053: aastore        
        //  1054: dup_x2         
        //  1055: dup_x2         
        //  1056: pop            
        //  1057: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1060: iconst_0       
        //  1061: swap           
        //  1062: aastore        
        //  1063: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  1066: invokespecial   me/frep/vulcan/spigot/Vulcan_F.<init>:(Lorg/bukkit/util/Vector;Lorg/bukkit/util/Vector;)V
        //  1069: astore          36
        //  1071: aload           36
        //  1073: aload_0        
        //  1074: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1077: iconst_0       
        //  1078: anewarray       Ljava/lang/Object;
        //  1081: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1084: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //  1089: lload           9
        //  1091: dup2_x1        
        //  1092: pop2           
        //  1093: ldc2_w          3.0
        //  1096: dconst_1       
        //  1097: iconst_4       
        //  1098: anewarray       Ljava/lang/Object;
        //  1101: dup_x2         
        //  1102: dup_x2         
        //  1103: pop            
        //  1104: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1107: iconst_3       
        //  1108: swap           
        //  1109: aastore        
        //  1110: dup_x2         
        //  1111: dup_x2         
        //  1112: pop            
        //  1113: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1116: iconst_2       
        //  1117: swap           
        //  1118: aastore        
        //  1119: dup_x1         
        //  1120: swap           
        //  1121: iconst_1       
        //  1122: swap           
        //  1123: aastore        
        //  1124: dup_x2         
        //  1125: dup_x2         
        //  1126: pop            
        //  1127: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1130: iconst_0       
        //  1131: swap           
        //  1132: aastore        
        //  1133: invokevirtual   me/frep/vulcan/spigot/Vulcan_F.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //  1136: astore          37
        //  1138: aload           37
        //  1140: invokeinterface java/util/List.isEmpty:()Z
        //  1145: lload_3        
        //  1146: lconst_0       
        //  1147: lcmp           
        //  1148: ifle            1209
        //  1151: iload           17
        //  1153: ifne            1209
        //  1156: ifne            1295
        //  1159: goto            1166
        //  1162: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1165: athrow         
        //  1166: aload_0        
        //  1167: iload           17
        //  1169: ifne            1311
        //  1172: goto            1179
        //  1175: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1178: athrow         
        //  1179: lload           13
        //  1181: iconst_1       
        //  1182: anewarray       Ljava/lang/Object;
        //  1185: dup_x2         
        //  1186: dup_x2         
        //  1187: pop            
        //  1188: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1191: iconst_0       
        //  1192: swap           
        //  1193: aastore        
        //  1194: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_p:([Ljava/lang/Object;)D
        //  1197: aload_0        
        //  1198: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_A:D
        //  1201: dcmpl          
        //  1202: goto            1209
        //  1205: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1208: athrow         
        //  1209: lload_3        
        //  1210: lconst_0       
        //  1211: lcmp           
        //  1212: iflt            1285
        //  1215: ifle            1310
        //  1218: aload_0        
        //  1219: new             Ljava/lang/StringBuilder;
        //  1222: dup            
        //  1223: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1226: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.d:[Ljava/lang/String;
        //  1229: iconst_1       
        //  1230: aaload         
        //  1231: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1234: dload           27
        //  1236: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1239: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.d:[Ljava/lang/String;
        //  1242: iconst_0       
        //  1243: aaload         
        //  1244: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1247: aload           37
        //  1249: invokeinterface java/util/List.size:()I
        //  1254: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1257: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1260: lload           7
        //  1262: iconst_2       
        //  1263: anewarray       Ljava/lang/Object;
        //  1266: dup_x2         
        //  1267: dup_x2         
        //  1268: pop            
        //  1269: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1272: iconst_1       
        //  1273: swap           
        //  1274: aastore        
        //  1275: dup_x1         
        //  1276: swap           
        //  1277: iconst_0       
        //  1278: swap           
        //  1279: aastore        
        //  1280: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_s:([Ljava/lang/Object;)V
        //  1283: iload           17
        //  1285: ifeq            1310
        //  1288: goto            1295
        //  1291: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1294: athrow         
        //  1295: aload_0        
        //  1296: iconst_0       
        //  1297: anewarray       Ljava/lang/Object;
        //  1300: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_f:([Ljava/lang/Object;)V
        //  1303: goto            1310
        //  1306: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1309: athrow         
        //  1310: aload_0        
        //  1311: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_E:Ljava/util/List;
        //  1314: invokeinterface java/util/List.clear:()V
        //  1319: aload_0        
        //  1320: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.Vulcan_E:Ljava/util/List;
        //  1323: aload           19
        //  1325: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1330: pop            
        //  1331: return         
        //    StackMapTable: 00 62 FF 00 62 00 0B 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 00 01 07 00 25 03 51 07 00 25 43 07 00 41 FF 00 1A 00 0C 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 00 01 07 00 25 03 58 07 00 25 43 01 FF 00 01 00 0C 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 00 02 01 01 4E 07 00 25 03 4F 07 00 25 43 01 FF 00 01 00 0C 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 00 02 01 01 48 07 00 25 03 4C 07 00 25 43 07 00 64 53 07 00 25 43 01 02 00 44 07 00 64 FF 00 1A 00 0D 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 00 01 07 00 25 03 65 07 00 25 43 01 45 07 00 25 03 40 01 02 40 01 FD 00 3B 01 07 00 A2 FC 00 13 07 00 A7 54 07 00 25 43 07 00 A2 45 07 00 25 03 00 41 07 00 A2 53 07 00 25 03 47 07 00 25 FF 00 03 00 10 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 00 02 07 00 A2 07 00 A2 FF 00 01 00 10 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 00 03 07 00 A2 07 00 A2 01 48 07 00 25 03 47 07 00 25 FF 00 03 00 10 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 00 02 07 00 A2 07 00 A2 02 00 FF 00 B9 00 17 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 00 02 01 01 45 07 00 25 03 49 07 00 25 43 01 47 07 00 25 03 43 07 00 25 43 01 02 40 01 FF 00 17 00 18 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 00 01 07 00 25 03 41 01 FF 00 01 00 18 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 00 02 01 01 4E 07 00 25 03 48 07 00 25 43 01 FF 00 01 00 18 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 00 02 01 01 4E 07 00 25 03 41 01 FF 00 01 00 18 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 00 02 01 01 48 07 00 25 03 40 01 02 40 01 FF 00 38 00 1A 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 01 01 00 01 07 00 25 03 41 01 FF 00 C2 00 1C 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 01 07 00 A2 07 00 A7 03 03 03 01 01 01 01 01 01 01 07 00 F3 07 00 79 00 01 07 00 25 03 48 07 00 25 43 07 00 02 59 07 00 25 43 01 F7 00 4B 01 45 07 00 25 03 4A 07 00 25 F9 00 03 40 07 00 02 FF 00 07 00 0D 07 00 02 07 00 4B 07 00 2D 04 04 04 04 04 04 04 01 07 00 5B 07 00 64 00 00 4A 01 F9 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  74     117    120    124    Ljava/lang/RuntimeException;
        //  129    148    151    155    Ljava/lang/RuntimeException;
        //  145    177    180    184    Ljava/lang/RuntimeException;
        //  184    198    201    205    Ljava/lang/RuntimeException;
        //  195    218    221    225    Ljava/lang/RuntimeException;
        //  225    233    236    240    Ljava/lang/RuntimeException;
        //  230    250    253    257    Ljava/lang/RuntimeException;
        //  240    274    277    281    Ljava/lang/RuntimeException;
        //  292    314    317    321    Ljava/lang/RuntimeException;
        //  311    356    359    363    Ljava/lang/RuntimeException;
        //  321    366    369    373    Ljava/lang/RuntimeException;
        //  458    476    479    483    Ljava/lang/RuntimeException;
        //  463    486    489    493    Ljava/lang/RuntimeException;
        //  496    513    516    520    Ljava/lang/RuntimeException;
        //  510    525    528    532    Ljava/lang/RuntimeException;
        //  532    540    543    547    Ljava/lang/RuntimeException;
        //  537    552    555    559    Ljava/lang/RuntimeException;
        //  734    752    755    759    Ljava/lang/RuntimeException;
        //  747    766    769    773    Ljava/lang/RuntimeException;
        //  759    778    781    785    Ljava/lang/RuntimeException;
        //  773    786    789    793    Ljava/lang/RuntimeException;
        //  799    818    821    825    Ljava/lang/RuntimeException;
        //  827    841    844    848    Ljava/lang/RuntimeException;
        //  838    854    857    861    Ljava/lang/RuntimeException;
        //  861    875    878    882    Ljava/lang/RuntimeException;
        //  884    892    895    899    Ljava/lang/RuntimeException;
        //  948    958    961    965    Ljava/lang/RuntimeException;
        //  1138   1159   1162   1166   Ljava/lang/RuntimeException;
        //  1156   1172   1175   1179   Ljava/lang/RuntimeException;
        //  1166   1202   1205   1209   Ljava/lang/RuntimeException;
        //  1209   1288   1291   1295   Ljava/lang/RuntimeException;
        //  1218   1303   1306   1310   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0240:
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
    
    private BlockFace Vulcan_e(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long l = ScaffoldN.b ^ longValue ^ 0x37B7E729F38FL;
        final boolean vulcan_W = ScaffoldO.Vulcan_W();
        float f = (floatValue - 90.0f) % 360.0f;
        final boolean b = vulcan_W;
        float n2 = 0.0f;
        Label_0074: {
            float n;
            try {
                n = (n2 = f);
                if (b) {
                    break Label_0074;
                }
                final float n3 = 0.0f;
                final float n4 = fcmpg(n, n3);
                if (n4 < 0) {
                    break Label_0074;
                }
                return this.Vulcan_l(new Object[] { f, l });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final float n3 = 0.0f;
                final float n4 = fcmpg(n, n3);
                if (n4 >= 0) {
                    return this.Vulcan_l(new Object[] { f, l });
                }
                n2 = (float)(f + 360.0);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        f = n2;
        return this.Vulcan_l(new Object[] { f, l });
    }
    
    private BlockFace Vulcan_l(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_p:()Z
        //    32: istore          5
        //    34: fconst_0       
        //    35: fload           4
        //    37: fcmpg          
        //    38: iload           5
        //    40: ifeq            101
        //    43: ifgt            95
        //    46: goto            53
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: fload           4
        //    55: ldc_w           45.0
        //    58: fcmpg          
        //    59: iload           5
        //    61: lload_2        
        //    62: lconst_0       
        //    63: lcmp           
        //    64: ifle            103
        //    67: ifeq            101
        //    70: goto            77
        //    73: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: ifge            95
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //    90: areturn        
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: ldc_w           45.0
        //    98: fload           4
        //   100: fcmpg          
        //   101: iload           5
        //   103: ifeq            164
        //   106: ifgt            158
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: fload           4
        //   118: ldc_w           135.0
        //   121: fcmpg          
        //   122: iload           5
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            166
        //   130: ifeq            164
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: ifge            158
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: getstatic       org/bukkit/block/BlockFace.NORTH:Lorg/bukkit/block/BlockFace;
        //   153: areturn        
        //   154: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: ldc_w           135.0
        //   161: fload           4
        //   163: fcmpg          
        //   164: iload           5
        //   166: ifeq            227
        //   169: ifgt            221
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: fload           4
        //   181: ldc_w           225.0
        //   184: fcmpg          
        //   185: iload           5
        //   187: lload_2        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: iflt            229
        //   193: ifeq            227
        //   196: goto            203
        //   199: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: ifge            221
        //   206: goto            213
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: getstatic       org/bukkit/block/BlockFace.EAST:Lorg/bukkit/block/BlockFace;
        //   216: areturn        
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: ldc_w           225.0
        //   224: fload           4
        //   226: fcmpg          
        //   227: iload           5
        //   229: ifeq            290
        //   232: ifgt            284
        //   235: goto            242
        //   238: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   241: athrow         
        //   242: fload           4
        //   244: ldc_w           315.0
        //   247: fcmpg          
        //   248: iload           5
        //   250: lload_2        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: ifle            298
        //   256: ifeq            290
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: ifge            284
        //   269: goto            276
        //   272: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   275: athrow         
        //   276: getstatic       org/bukkit/block/BlockFace.SOUTH:Lorg/bukkit/block/BlockFace;
        //   279: areturn        
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: ldc_w           315.0
        //   287: fload           4
        //   289: fcmpg          
        //   290: lload_2        
        //   291: lconst_0       
        //   292: lcmp           
        //   293: iflt            325
        //   296: iload           5
        //   298: ifeq            325
        //   301: ifgt            336
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: fload           4
        //   313: f2d            
        //   314: ldc2_w          360.0
        //   317: dcmpg          
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: ifge            336
        //   328: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //   331: areturn        
        //   332: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: getstatic       org/bukkit/block/BlockFace.SELF:Lorg/bukkit/block/BlockFace;
        //   339: areturn        
        //    StackMapTable: 00 2E FF 00 31 00 05 07 00 02 07 00 4B 04 02 01 00 01 07 00 25 03 53 07 00 25 43 01 45 07 00 25 03 43 07 00 25 03 45 01 FF 00 01 00 05 07 00 02 07 00 4B 04 02 01 00 02 01 01 48 07 00 25 03 53 07 00 25 43 01 45 07 00 25 03 43 07 00 25 03 45 01 FF 00 01 00 05 07 00 02 07 00 4B 04 02 01 00 02 01 01 48 07 00 25 03 53 07 00 25 43 01 45 07 00 25 03 43 07 00 25 03 45 01 FF 00 01 00 05 07 00 02 07 00 4B 04 02 01 00 02 01 01 48 07 00 25 03 53 07 00 25 43 01 45 07 00 25 03 43 07 00 25 03 45 01 FF 00 07 00 05 07 00 02 07 00 4B 04 02 01 00 02 01 01 48 07 00 25 03 49 07 00 25 43 01 46 07 00 25 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  43     70     73     77     Ljava/lang/RuntimeException;
        //  53     80     83     87     Ljava/lang/RuntimeException;
        //  77     91     91     95     Ljava/lang/RuntimeException;
        //  101    109    112    116    Ljava/lang/RuntimeException;
        //  106    133    136    140    Ljava/lang/RuntimeException;
        //  116    143    146    150    Ljava/lang/RuntimeException;
        //  140    154    154    158    Ljava/lang/RuntimeException;
        //  164    172    175    179    Ljava/lang/RuntimeException;
        //  169    196    199    203    Ljava/lang/RuntimeException;
        //  179    206    209    213    Ljava/lang/RuntimeException;
        //  203    217    217    221    Ljava/lang/RuntimeException;
        //  227    235    238    242    Ljava/lang/RuntimeException;
        //  232    259    262    266    Ljava/lang/RuntimeException;
        //  242    269    272    276    Ljava/lang/RuntimeException;
        //  266    280    280    284    Ljava/lang/RuntimeException;
        //  290    304    307    311    Ljava/lang/RuntimeException;
        //  301    318    321    325    Ljava/lang/RuntimeException;
        //  325    332    332    336    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public Vector Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final float floatValue2 = (float)array[2];
        final long n = ScaffoldN.b ^ longValue;
        final Vector vector = new Vector();
        final double n2 = floatValue;
        final double n3 = floatValue2;
        final boolean vulcan_W = ScaffoldO.Vulcan_W();
        vector.setY(-Math.sin(Math.toRadians(n3)));
        final double cos = Math.cos(Math.toRadians(n3));
        vector.setX(-cos * Math.sin(Math.toRadians(n2)));
        final boolean b = vulcan_W;
        vector.setZ(cos * Math.cos(Math.toRadians(n2)));
        final Vector vector2 = vector;
        if (b) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return vector2;
    }
    
    static {
        b = Vulcan_a.a(1823199040908802375L, 6514582749228807002L, MethodHandles.lookup().lookupClass()).a(99014195429934L);
        final long n = ScaffoldN.b ^ 0x582D863F1F8L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u0080v°\u0093®°\u001d¨\u00108\u0086\u001a°\u0016\u00f5\u00e4\u008e8\u0003\u00e9\u0082/#E\u008e").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
