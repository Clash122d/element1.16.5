// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'H', complexType = "Rotations [3]", experimental = false, description = "Invalid rotations.")
public class ScaffoldH extends AbstractCheck
{
    private long Vulcan_h;
    private long Vulcan_o;
    private boolean Vulcan_U;
    private int Vulcan_x;
    private static final String[] b;
    
    public ScaffoldH(final Vulcan_eR vulcan_eR) {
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
        //    61: ldc2_w          22394429842471
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          101805075176407
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          127598532482992
        //    78: lxor           
        //    79: lstore          14
        //    81: dup2           
        //    82: ldc2_w          81541055647596
        //    85: lxor           
        //    86: lstore          16
        //    88: pop2           
        //    89: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    92: istore          18
        //    94: aload_2        
        //    95: lload           16
        //    97: iconst_1       
        //    98: anewarray       Ljava/lang/Object;
        //   101: dup_x2         
        //   102: dup_x2         
        //   103: pop            
        //   104: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   113: iload           18
        //   115: ifne            289
        //   118: ifeq            263
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: aload_2        
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   143: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   146: astore          19
        //   148: iload           18
        //   150: lload_3        
        //   151: lconst_0       
        //   152: lcmp           
        //   153: ifle            254
        //   156: ifne            252
        //   159: aload           19
        //   161: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   164: ifeq            179
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: return         
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_0        
        //   180: iload           5
        //   182: iload           6
        //   184: aload           19
        //   186: iload           7
        //   188: i2b            
        //   189: iconst_4       
        //   190: anewarray       Ljava/lang/Object;
        //   193: dup_x1         
        //   194: swap           
        //   195: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   198: iconst_3       
        //   199: swap           
        //   200: aastore        
        //   201: dup_x1         
        //   202: swap           
        //   203: iconst_2       
        //   204: swap           
        //   205: aastore        
        //   206: dup_x1         
        //   207: swap           
        //   208: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   211: iconst_1       
        //   212: swap           
        //   213: aastore        
        //   214: dup_x1         
        //   215: swap           
        //   216: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   219: iconst_0       
        //   220: swap           
        //   221: aastore        
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   225: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_U:Z
        //   228: aload_0        
        //   229: invokestatic    java/lang/System.currentTimeMillis:()J
        //   232: aload_0        
        //   233: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_h:J
        //   236: lsub           
        //   237: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_o:J
        //   240: aload_0        
        //   241: iconst_0       
        //   242: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_x:I
        //   245: aload_0        
        //   246: invokestatic    java/lang/System.currentTimeMillis:()J
        //   249: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_h:J
        //   252: iload           18
        //   254: lload_3        
        //   255: lconst_0       
        //   256: lcmp           
        //   257: iflt            282
        //   260: ifeq            863
        //   263: aload_2        
        //   264: lload           10
        //   266: iconst_1       
        //   267: anewarray       Ljava/lang/Object;
        //   270: dup_x2         
        //   271: dup_x2         
        //   272: pop            
        //   273: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   276: iconst_0       
        //   277: swap           
        //   278: aastore        
        //   279: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: iload           18
        //   291: lload_3        
        //   292: lconst_0       
        //   293: lcmp           
        //   294: iflt            330
        //   297: ifne            328
        //   300: ifeq            863
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload_0        
        //   311: dup            
        //   312: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_x:I
        //   315: iconst_1       
        //   316: iadd           
        //   317: dup_x1         
        //   318: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_x:I
        //   321: goto            328
        //   324: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: iload           18
        //   330: lload_3        
        //   331: lconst_0       
        //   332: lcmp           
        //   333: ifle            363
        //   336: ifne            361
        //   339: iconst_5       
        //   340: if_icmpge       863
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_U:Z
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: iload           18
        //   363: ifne            403
        //   366: ifeq            863
        //   369: goto            376
        //   372: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   375: athrow         
        //   376: aload_0        
        //   377: iload           18
        //   379: ifne            407
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_o:J
        //   392: ldc2_w          400
        //   395: lcmp           
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: ifge            863
        //   406: aload_0        
        //   407: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   410: iconst_0       
        //   411: anewarray       Ljava/lang/Object;
        //   414: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   417: iconst_0       
        //   418: anewarray       Ljava/lang/Object;
        //   421: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_N:([Ljava/lang/Object;)D
        //   424: dstore          19
        //   426: aload_0        
        //   427: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   430: iconst_0       
        //   431: anewarray       Ljava/lang/Object;
        //   434: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   437: iconst_0       
        //   438: anewarray       Ljava/lang/Object;
        //   441: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   444: fstore          21
        //   446: dload           19
        //   448: ldc2_w          -2.0
        //   451: dcmpg          
        //   452: iload           18
        //   454: ifne            529
        //   457: iflt            528
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: dload           19
        //   469: ldc2_w          200.0
        //   472: dcmpl          
        //   473: iload           18
        //   475: lload_3        
        //   476: lconst_0       
        //   477: lcmp           
        //   478: ifle            515
        //   481: ifne            513
        //   484: goto            491
        //   487: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: ifle            532
        //   494: goto            501
        //   497: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: fload           21
        //   503: ldc             0.55
        //   505: fcmpl          
        //   506: goto            513
        //   509: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   512: athrow         
        //   513: iload           18
        //   515: ifne            529
        //   518: ifle            532
        //   521: goto            528
        //   524: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   527: athrow         
        //   528: iconst_1       
        //   529: goto            533
        //   532: iconst_0       
        //   533: istore          22
        //   535: aload_0        
        //   536: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   539: iconst_0       
        //   540: anewarray       Ljava/lang/Object;
        //   543: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   546: iconst_0       
        //   547: anewarray       Ljava/lang/Object;
        //   550: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   553: dstore          23
        //   555: aload_0        
        //   556: iconst_1       
        //   557: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   560: dup            
        //   561: iconst_0       
        //   562: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   565: aastore        
        //   566: lload           12
        //   568: iconst_2       
        //   569: anewarray       Ljava/lang/Object;
        //   572: dup_x2         
        //   573: dup_x2         
        //   574: pop            
        //   575: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   578: iconst_1       
        //   579: swap           
        //   580: aastore        
        //   581: dup_x1         
        //   582: swap           
        //   583: iconst_0       
        //   584: swap           
        //   585: aastore        
        //   586: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_H:([Ljava/lang/Object;)Z
        //   589: iload           18
        //   591: ifne            645
        //   594: ifne            644
        //   597: goto            604
        //   600: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   603: athrow         
        //   604: aload_0        
        //   605: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   608: iconst_0       
        //   609: anewarray       Ljava/lang/Object;
        //   612: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   615: iconst_0       
        //   616: anewarray       Ljava/lang/Object;
        //   619: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)Z
        //   622: iload           18
        //   624: ifne            645
        //   627: goto            634
        //   630: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   633: athrow         
        //   634: ifeq            648
        //   637: goto            644
        //   640: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   643: athrow         
        //   644: iconst_1       
        //   645: goto            649
        //   648: iconst_0       
        //   649: istore          25
        //   651: iload           22
        //   653: iload           18
        //   655: lload_3        
        //   656: lconst_0       
        //   657: lcmp           
        //   658: iflt            678
        //   661: ifne            676
        //   664: ifeq            848
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: iload           25
        //   676: iload           18
        //   678: lload_3        
        //   679: lconst_0       
        //   680: lcmp           
        //   681: iflt            712
        //   684: ifne            710
        //   687: ifne            848
        //   690: goto            697
        //   693: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   696: athrow         
        //   697: dload           23
        //   699: ldc2_w          0.25
        //   702: dcmpl          
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: iload           18
        //   712: ifne            774
        //   715: ifle            848
        //   718: goto            725
        //   721: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: aload_0        
        //   726: lload_3        
        //   727: lconst_0       
        //   728: lcmp           
        //   729: ifle            778
        //   732: iload           18
        //   734: ifne            778
        //   737: goto            744
        //   740: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   743: athrow         
        //   744: lload           14
        //   746: iconst_1       
        //   747: anewarray       Ljava/lang/Object;
        //   750: dup_x2         
        //   751: dup_x2         
        //   752: pop            
        //   753: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   756: iconst_0       
        //   757: swap           
        //   758: aastore        
        //   759: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_p:([Ljava/lang/Object;)D
        //   762: aload_0        
        //   763: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_A:D
        //   766: dcmpl          
        //   767: goto            774
        //   770: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   773: athrow         
        //   774: ifle            863
        //   777: aload_0        
        //   778: new             Ljava/lang/StringBuilder;
        //   781: dup            
        //   782: invokespecial   java/lang/StringBuilder.<init>:()V
        //   785: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.b:[Ljava/lang/String;
        //   788: iconst_0       
        //   789: aaload         
        //   790: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   793: dload           19
        //   795: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   798: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.b:[Ljava/lang/String;
        //   801: iconst_1       
        //   802: aaload         
        //   803: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   806: fload           21
        //   808: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   811: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   814: lload           8
        //   816: iconst_2       
        //   817: anewarray       Ljava/lang/Object;
        //   820: dup_x2         
        //   821: dup_x2         
        //   822: pop            
        //   823: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   826: iconst_1       
        //   827: swap           
        //   828: aastore        
        //   829: dup_x1         
        //   830: swap           
        //   831: iconst_0       
        //   832: swap           
        //   833: aastore        
        //   834: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_s:([Ljava/lang/Object;)V
        //   837: lload_3        
        //   838: lconst_0       
        //   839: lcmp           
        //   840: ifle            856
        //   843: iload           18
        //   845: ifeq            863
        //   848: aload_0        
        //   849: iconst_0       
        //   850: anewarray       Ljava/lang/Object;
        //   853: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.Vulcan_f:([Ljava/lang/Object;)V
        //   856: goto            863
        //   859: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   862: athrow         
        //   863: return         
        //    StackMapTable: 00 48 FF 00 7C 00 0D 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 00 01 07 00 21 03 FF 00 29 00 0E 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 07 00 57 00 01 07 00 21 03 40 07 00 21 03 FB 00 48 41 01 FA 00 08 52 01 42 07 00 21 43 01 50 07 00 21 03 4D 07 00 21 43 01 FF 00 01 00 0D 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 00 02 01 01 4F 07 00 21 03 46 07 00 21 43 01 FF 00 01 00 0D 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 00 02 01 01 48 07 00 21 03 48 07 00 21 43 07 00 02 49 07 00 21 43 01 43 07 00 02 FF 00 37 00 0F 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 00 01 07 00 21 03 53 07 00 21 43 01 45 07 00 21 03 47 07 00 21 43 01 FF 00 01 00 0F 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 00 02 01 01 48 07 00 21 03 40 01 02 40 01 FF 00 42 00 11 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 01 03 00 01 07 00 21 03 59 07 00 21 43 01 45 07 00 21 03 40 01 02 40 01 FF 00 14 00 12 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 01 03 01 00 01 07 00 21 03 41 01 FF 00 01 00 12 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 01 03 01 00 02 01 01 4E 07 00 21 03 48 07 00 21 43 01 FF 00 01 00 12 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 03 02 01 03 01 00 02 01 01 48 07 00 21 03 4E 07 00 21 43 07 00 02 59 07 00 21 43 01 43 07 00 02 FB 00 45 07 42 07 00 21 FF 00 03 00 0D 07 00 02 07 00 47 07 00 29 04 01 01 01 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  94     121    124    128    Ljava/lang/RuntimeException;
        //  148    167    170    174    Ljava/lang/RuntimeException;
        //  159    175    175    179    Ljava/lang/RuntimeException;
        //  252    282    285    289    Ljava/lang/RuntimeException;
        //  289    303    306    310    Ljava/lang/RuntimeException;
        //  300    321    324    328    Ljava/lang/RuntimeException;
        //  328    343    346    350    Ljava/lang/RuntimeException;
        //  339    354    357    361    Ljava/lang/RuntimeException;
        //  361    369    372    376    Ljava/lang/RuntimeException;
        //  366    382    385    389    Ljava/lang/RuntimeException;
        //  376    396    399    403    Ljava/lang/RuntimeException;
        //  446    460    463    467    Ljava/lang/RuntimeException;
        //  457    484    487    491    Ljava/lang/RuntimeException;
        //  467    494    497    501    Ljava/lang/RuntimeException;
        //  491    506    509    513    Ljava/lang/RuntimeException;
        //  513    521    524    528    Ljava/lang/RuntimeException;
        //  555    597    600    604    Ljava/lang/RuntimeException;
        //  594    627    630    634    Ljava/lang/RuntimeException;
        //  604    637    640    644    Ljava/lang/RuntimeException;
        //  651    667    670    674    Ljava/lang/RuntimeException;
        //  676    690    693    697    Ljava/lang/RuntimeException;
        //  687    703    706    710    Ljava/lang/RuntimeException;
        //  710    718    721    725    Ljava/lang/RuntimeException;
        //  715    737    740    744    Ljava/lang/RuntimeException;
        //  725    767    770    774    Ljava/lang/RuntimeException;
        //  778    856    859    863    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0376:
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
        final int length = (s = "\u000fF\u001d\u0012\np\u0004IK\u0003N").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 127);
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
                                case 0 -> 22;
                                case 1 -> 80;
                                case 2 -> 12;
                                case 3 -> 12;
                                case 4 -> 25;
                                case 5 -> 50;
                                default -> 70;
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
