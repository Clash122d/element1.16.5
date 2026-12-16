// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'F', complexType = "Packet", description = "Invalid rotations")
public class ScaffoldF extends AbstractCheck
{
    private long Vulcan_g;
    private long Vulcan_Q;
    private long Vulcan_q;
    private long Vulcan_N;
    private boolean Vulcan_z;
    private boolean Vulcan_w;
    private static final String[] b;
    
    public ScaffoldF(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          134294113324725
        //    25: lxor           
        //    26: dup2           
        //    27: bipush          32
        //    29: lushr          
        //    30: l2i            
        //    31: istore          5
        //    33: dup2           
        //    34: bipush          32
        //    36: lshl           
        //    37: bipush          40
        //    39: lushr          
        //    40: l2i            
        //    41: istore          6
        //    43: dup2           
        //    44: bipush          56
        //    46: lshl           
        //    47: bipush          56
        //    49: lushr          
        //    50: l2i            
        //    51: istore          7
        //    53: pop2           
        //    54: dup2           
        //    55: ldc2_w          487416504364
        //    58: lxor           
        //    59: lstore          8
        //    61: dup2           
        //    62: ldc2_w          99927444616179
        //    65: lxor           
        //    66: lstore          10
        //    68: dup2           
        //    69: ldc2_w          73208193498323
        //    72: lxor           
        //    73: lstore          12
        //    75: dup2           
        //    76: ldc2_w          69226156387839
        //    79: lxor           
        //    80: lstore          14
        //    82: dup2           
        //    83: ldc2_w          5205288039344
        //    86: lxor           
        //    87: lstore          16
        //    89: dup2           
        //    90: ldc2_w          101805075176407
        //    93: lxor           
        //    94: lstore          18
        //    96: dup2           
        //    97: ldc2_w          127598532482992
        //   100: lxor           
        //   101: lstore          20
        //   103: dup2           
        //   104: ldc2_w          81541055647596
        //   107: lxor           
        //   108: lstore          22
        //   110: pop2           
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //   114: istore          24
        //   116: aload           4
        //   118: lload           22
        //   120: iconst_1       
        //   121: anewarray       Ljava/lang/Object;
        //   124: dup_x2         
        //   125: dup_x2         
        //   126: pop            
        //   127: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   130: iconst_0       
        //   131: swap           
        //   132: aastore        
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   136: iload           24
        //   138: ifne            372
        //   141: ifeq            345
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload           4
        //   153: iconst_0       
        //   154: anewarray       Ljava/lang/Object;
        //   157: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   167: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   170: astore          25
        //   172: aload           25
        //   174: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   177: iload           24
        //   179: lload_2        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: ifle            229
        //   185: ifne            227
        //   188: ifne            265
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload           25
        //   200: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   203: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   208: iconst_1       
        //   209: anewarray       Ljava/lang/Object;
        //   212: dup_x1         
        //   213: swap           
        //   214: iconst_0       
        //   215: swap           
        //   216: aastore        
        //   217: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jM:([Ljava/lang/Object;)Z
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: iload           24
        //   229: ifne            262
        //   232: ifne            265
        //   235: goto            242
        //   238: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   241: athrow         
        //   242: aload           25
        //   244: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   247: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   252: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   255: goto            262
        //   258: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: ifne            266
        //   265: return         
        //   266: aload_0        
        //   267: iload           5
        //   269: iload           6
        //   271: aload           25
        //   273: iload           7
        //   275: i2b            
        //   276: iconst_4       
        //   277: anewarray       Ljava/lang/Object;
        //   280: dup_x1         
        //   281: swap           
        //   282: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   285: iconst_3       
        //   286: swap           
        //   287: aastore        
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_2       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   298: iconst_1       
        //   299: swap           
        //   300: aastore        
        //   301: dup_x1         
        //   302: swap           
        //   303: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   306: iconst_0       
        //   307: swap           
        //   308: aastore        
        //   309: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   312: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_z:Z
        //   315: aload_0        
        //   316: invokestatic    java/lang/System.currentTimeMillis:()J
        //   319: aload_0        
        //   320: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_g:J
        //   323: lsub           
        //   324: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_Q:J
        //   327: aload_0        
        //   328: invokestatic    java/lang/System.currentTimeMillis:()J
        //   331: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_g:J
        //   334: iload           24
        //   336: lload_2        
        //   337: lconst_0       
        //   338: lcmp           
        //   339: ifle            1008
        //   342: ifeq            1005
        //   345: aload           4
        //   347: lload           14
        //   349: iconst_1       
        //   350: anewarray       Ljava/lang/Object;
        //   353: dup_x2         
        //   354: dup_x2         
        //   355: pop            
        //   356: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   359: iconst_0       
        //   360: swap           
        //   361: aastore        
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: iload           24
        //   374: ifne            546
        //   377: ifeq            519
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: aload_0        
        //   388: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //   398: astore          25
        //   400: iload           24
        //   402: ifne            501
        //   405: aload           25
        //   407: lload           16
        //   409: iconst_1       
        //   410: anewarray       Ljava/lang/Object;
        //   413: dup_x2         
        //   414: dup_x2         
        //   415: pop            
        //   416: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   419: iconst_0       
        //   420: swap           
        //   421: aastore        
        //   422: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   425: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.START_SNEAKING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   428: if_acmpeq       477
        //   431: goto            438
        //   434: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   437: athrow         
        //   438: lload_2        
        //   439: lconst_0       
        //   440: lcmp           
        //   441: ifle            508
        //   444: aload           25
        //   446: lload           16
        //   448: iconst_1       
        //   449: anewarray       Ljava/lang/Object;
        //   452: dup_x2         
        //   453: dup_x2         
        //   454: pop            
        //   455: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   458: iconst_0       
        //   459: swap           
        //   460: aastore        
        //   461: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   464: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.STOP_SNEAKING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   467: if_acmpne       508
        //   470: goto            477
        //   473: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   476: athrow         
        //   477: aload_0        
        //   478: invokestatic    java/lang/System.currentTimeMillis:()J
        //   481: aload_0        
        //   482: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_q:J
        //   485: lsub           
        //   486: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_N:J
        //   489: aload_0        
        //   490: iconst_1       
        //   491: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_w:Z
        //   494: goto            501
        //   497: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: aload_0        
        //   502: invokestatic    java/lang/System.currentTimeMillis:()J
        //   505: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_q:J
        //   508: iload           24
        //   510: lload_2        
        //   511: lconst_0       
        //   512: lcmp           
        //   513: ifle            1008
        //   516: ifeq            1005
        //   519: aload           4
        //   521: lload           12
        //   523: iconst_1       
        //   524: anewarray       Ljava/lang/Object;
        //   527: dup_x2         
        //   528: dup_x2         
        //   529: pop            
        //   530: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   533: iconst_0       
        //   534: swap           
        //   535: aastore        
        //   536: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //   539: goto            546
        //   542: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: ifeq            1005
        //   549: aload_0        
        //   550: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   553: iconst_0       
        //   554: anewarray       Ljava/lang/Object;
        //   557: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   560: iconst_0       
        //   561: anewarray       Ljava/lang/Object;
        //   564: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   567: dstore          25
        //   569: aload_0        
        //   570: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   573: lload           8
        //   575: dup2_x1        
        //   576: pop2           
        //   577: ldc             0.27
        //   579: iconst_3       
        //   580: anewarray       Ljava/lang/Object;
        //   583: dup_x1         
        //   584: swap           
        //   585: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   588: iconst_2       
        //   589: swap           
        //   590: aastore        
        //   591: dup_x1         
        //   592: swap           
        //   593: iconst_1       
        //   594: swap           
        //   595: aastore        
        //   596: dup_x2         
        //   597: dup_x2         
        //   598: pop            
        //   599: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   602: iconst_0       
        //   603: swap           
        //   604: aastore        
        //   605: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   608: f2d            
        //   609: dstore          27
        //   611: aload_0        
        //   612: iconst_4       
        //   613: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   616: dup            
        //   617: iconst_0       
        //   618: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   621: aastore        
        //   622: dup            
        //   623: iconst_1       
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   627: aastore        
        //   628: dup            
        //   629: iconst_2       
        //   630: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   633: aastore        
        //   634: dup            
        //   635: iconst_3       
        //   636: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   639: aastore        
        //   640: lload           18
        //   642: iconst_2       
        //   643: anewarray       Ljava/lang/Object;
        //   646: dup_x2         
        //   647: dup_x2         
        //   648: pop            
        //   649: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   652: iconst_1       
        //   653: swap           
        //   654: aastore        
        //   655: dup_x1         
        //   656: swap           
        //   657: iconst_0       
        //   658: swap           
        //   659: aastore        
        //   660: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_H:([Ljava/lang/Object;)Z
        //   663: istore          29
        //   665: aload_0        
        //   666: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_w:Z
        //   669: iload           24
        //   671: lload_2        
        //   672: lconst_0       
        //   673: lcmp           
        //   674: ifle            703
        //   677: ifne            701
        //   680: ifeq            789
        //   683: goto            690
        //   686: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   689: athrow         
        //   690: aload_0        
        //   691: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_z:Z
        //   694: goto            701
        //   697: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   700: athrow         
        //   701: iload           24
        //   703: lload_2        
        //   704: lconst_0       
        //   705: lcmp           
        //   706: ifle            736
        //   709: ifne            734
        //   712: ifeq            789
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: dload           25
        //   724: dload           27
        //   726: dcmpl          
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: iload           24
        //   736: lload_2        
        //   737: lconst_0       
        //   738: lcmp           
        //   739: ifle            772
        //   742: ifne            770
        //   745: ifle            789
        //   748: goto            755
        //   751: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   754: athrow         
        //   755: aload_0        
        //   756: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_Q:J
        //   759: ldc2_w          400
        //   762: lcmp           
        //   763: goto            770
        //   766: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   769: athrow         
        //   770: iload           24
        //   772: ifne            786
        //   775: ifge            789
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: iconst_1       
        //   786: goto            790
        //   789: iconst_0       
        //   790: istore          30
        //   792: iload           30
        //   794: iload           24
        //   796: lload_2        
        //   797: lconst_0       
        //   798: lcmp           
        //   799: iflt            825
        //   802: ifne            817
        //   805: ifeq            985
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: iload           29
        //   817: lload_2        
        //   818: lconst_0       
        //   819: lcmp           
        //   820: ifle            887
        //   823: iload           24
        //   825: ifne            887
        //   828: ifne            985
        //   831: goto            838
        //   834: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   837: athrow         
        //   838: aload_0        
        //   839: iload           24
        //   841: lload_2        
        //   842: lconst_0       
        //   843: lcmp           
        //   844: iflt            1002
        //   847: ifne            1001
        //   850: goto            857
        //   853: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   856: athrow         
        //   857: lload           20
        //   859: iconst_1       
        //   860: anewarray       Ljava/lang/Object;
        //   863: dup_x2         
        //   864: dup_x2         
        //   865: pop            
        //   866: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   869: iconst_0       
        //   870: swap           
        //   871: aastore        
        //   872: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_p:([Ljava/lang/Object;)D
        //   875: aload_0        
        //   876: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_A:D
        //   879: dcmpl          
        //   880: goto            887
        //   883: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   886: athrow         
        //   887: lload_2        
        //   888: lconst_0       
        //   889: lcmp           
        //   890: ifle            975
        //   893: ifle            1000
        //   896: aload_0        
        //   897: new             Ljava/lang/StringBuilder;
        //   900: dup            
        //   901: invokespecial   java/lang/StringBuilder.<init>:()V
        //   904: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.b:[Ljava/lang/String;
        //   907: iconst_0       
        //   908: aaload         
        //   909: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   912: aload_0        
        //   913: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_Q:J
        //   916: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   919: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.b:[Ljava/lang/String;
        //   922: iconst_1       
        //   923: aaload         
        //   924: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   927: dload           25
        //   929: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   932: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.b:[Ljava/lang/String;
        //   935: iconst_2       
        //   936: aaload         
        //   937: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   940: aload_0        
        //   941: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_N:J
        //   944: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   947: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   950: lload           10
        //   952: iconst_2       
        //   953: anewarray       Ljava/lang/Object;
        //   956: dup_x2         
        //   957: dup_x2         
        //   958: pop            
        //   959: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   962: iconst_1       
        //   963: swap           
        //   964: aastore        
        //   965: dup_x1         
        //   966: swap           
        //   967: iconst_0       
        //   968: swap           
        //   969: aastore        
        //   970: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_s:([Ljava/lang/Object;)V
        //   973: iload           24
        //   975: ifeq            1000
        //   978: goto            985
        //   981: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   984: athrow         
        //   985: aload_0        
        //   986: iconst_0       
        //   987: anewarray       Ljava/lang/Object;
        //   990: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_f:([Ljava/lang/Object;)V
        //   993: goto            1000
        //   996: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   999: athrow         
        //  1000: aload_0        
        //  1001: iconst_0       
        //  1002: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.Vulcan_w:Z
        //  1005: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //  1008: lload_2        
        //  1009: lconst_0       
        //  1010: lcmp           
        //  1011: iflt            1019
        //  1014: ifne            1041
        //  1017: iload           24
        //  1019: ifeq            1037
        //  1022: goto            1029
        //  1025: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1028: athrow         
        //  1029: iconst_0       
        //  1030: goto            1038
        //  1033: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1036: athrow         
        //  1037: iconst_1       
        //  1038: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_i:(Z)V
        //  1041: return         
        //    StackMapTable: 00 4A FF 00 93 00 10 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 00 01 07 00 20 03 FF 00 2A 00 11 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 07 00 5C 00 01 07 00 20 03 58 07 00 20 43 01 FF 00 01 00 11 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 48 07 00 20 03 4F 07 00 20 43 01 02 00 FA 00 4E 56 07 00 20 43 01 4A 07 00 20 03 FF 00 2E 00 11 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 07 00 96 00 01 07 00 20 03 62 07 00 20 03 53 07 00 20 03 06 FA 00 0A 56 07 00 20 43 01 FF 00 8B 00 13 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 00 01 07 00 20 03 46 07 00 20 43 01 FF 00 01 00 13 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 00 02 01 01 4E 07 00 20 03 47 07 00 20 43 01 FF 00 01 00 13 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 00 02 01 01 4E 07 00 20 03 4A 07 00 20 43 01 FF 00 01 00 13 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 00 02 01 01 48 07 00 20 03 40 01 02 40 01 FF 00 14 00 14 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 01 00 01 07 00 20 03 41 01 FF 00 07 00 14 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 01 00 02 01 01 48 07 00 20 03 4E 07 00 20 43 07 00 02 59 07 00 20 43 01 F7 00 57 01 45 07 00 20 03 4A 07 00 20 03 40 07 00 02 FF 00 00 00 14 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 03 03 01 01 00 02 07 00 02 01 FF 00 02 00 10 07 00 02 07 00 4C 04 07 00 28 01 01 01 04 04 04 04 04 04 04 04 01 00 00 42 01 4A 01 45 07 00 20 03 43 07 00 20 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  116    144    147    151    Ljava/lang/RuntimeException;
        //  172    191    194    198    Ljava/lang/RuntimeException;
        //  188    220    223    227    Ljava/lang/RuntimeException;
        //  227    235    238    242    Ljava/lang/RuntimeException;
        //  232    255    258    262    Ljava/lang/RuntimeException;
        //  266    365    368    372    Ljava/lang/RuntimeException;
        //  372    380    383    387    Ljava/lang/RuntimeException;
        //  400    431    434    438    Ljava/lang/RuntimeException;
        //  405    470    473    477    Ljava/lang/RuntimeException;
        //  438    494    497    501    Ljava/lang/RuntimeException;
        //  508    539    542    546    Ljava/lang/RuntimeException;
        //  665    683    686    690    Ljava/lang/RuntimeException;
        //  680    694    697    701    Ljava/lang/RuntimeException;
        //  701    715    718    722    Ljava/lang/RuntimeException;
        //  712    727    730    734    Ljava/lang/RuntimeException;
        //  734    748    751    755    Ljava/lang/RuntimeException;
        //  745    763    766    770    Ljava/lang/RuntimeException;
        //  770    778    781    785    Ljava/lang/RuntimeException;
        //  792    808    811    815    Ljava/lang/RuntimeException;
        //  817    831    834    838    Ljava/lang/RuntimeException;
        //  828    850    853    857    Ljava/lang/RuntimeException;
        //  838    880    883    887    Ljava/lang/RuntimeException;
        //  887    978    981    985    Ljava/lang/RuntimeException;
        //  896    993    996    1000   Ljava/lang/RuntimeException;
        //  1005   1022   1025   1029   Ljava/lang/RuntimeException;
        //  1017   1033   1033   1037   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0438:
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
        final int length = (s = "\n^>n\u0016^\u0007N_7c\u001b\u0002C\u0004NH62").length();
        int char1 = 6;
        int index = -1;
        Label_0023: {
            break Label_0023;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 97);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 15;
                                case 1 -> 90;
                                case 2 -> 51;
                                case 3 -> 110;
                                case 4 -> 14;
                                case 5 -> 2;
                                default -> 31;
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
