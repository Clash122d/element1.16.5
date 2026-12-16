// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'D', complexType = "Rotations", experimental = false, description = "Invalid rotations.")
public class ScaffoldD extends AbstractCheck
{
    private long Vulcan_P;
    private long Vulcan_v;
    private boolean Vulcan_D;
    private int Vulcan_g;
    private static final String[] b;
    
    public ScaffoldD(final Vulcan_eR vulcan_eR) {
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
        //    55: ldc2_w          99927444616179
        //    58: lxor           
        //    59: lstore          8
        //    61: dup2           
        //    62: ldc2_w          22394429842471
        //    65: lxor           
        //    66: lstore          10
        //    68: dup2           
        //    69: ldc2_w          68954236463835
        //    72: lxor           
        //    73: lstore          12
        //    75: dup2           
        //    76: ldc2_w          101805075176407
        //    79: lxor           
        //    80: lstore          14
        //    82: dup2           
        //    83: ldc2_w          127598532482992
        //    86: lxor           
        //    87: lstore          16
        //    89: dup2           
        //    90: ldc2_w          81541055647596
        //    93: lxor           
        //    94: lstore          18
        //    96: pop2           
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //   100: istore          20
        //   102: aload           4
        //   104: lload           18
        //   106: iconst_1       
        //   107: anewarray       Ljava/lang/Object;
        //   110: dup_x2         
        //   111: dup_x2         
        //   112: pop            
        //   113: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   122: iload           20
        //   124: ifne            300
        //   127: ifeq            273
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload           4
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   153: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   156: astore          21
        //   158: iload           20
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            264
        //   166: ifne            262
        //   169: aload           21
        //   171: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   174: ifeq            189
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: return         
        //   185: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload_0        
        //   190: iload           5
        //   192: iload           6
        //   194: aload           21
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
        //   235: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_D:Z
        //   238: aload_0        
        //   239: invokestatic    java/lang/System.currentTimeMillis:()J
        //   242: aload_0        
        //   243: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_P:J
        //   246: lsub           
        //   247: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_v:J
        //   250: aload_0        
        //   251: iconst_0       
        //   252: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_g:I
        //   255: aload_0        
        //   256: invokestatic    java/lang/System.currentTimeMillis:()J
        //   259: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_P:J
        //   262: iload           20
        //   264: lload_2        
        //   265: lconst_0       
        //   266: lcmp           
        //   267: iflt            293
        //   270: ifeq            869
        //   273: aload           4
        //   275: lload           10
        //   277: iconst_1       
        //   278: anewarray       Ljava/lang/Object;
        //   281: dup_x2         
        //   282: dup_x2         
        //   283: pop            
        //   284: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   287: iconst_0       
        //   288: swap           
        //   289: aastore        
        //   290: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: iload           20
        //   302: lload_2        
        //   303: lconst_0       
        //   304: lcmp           
        //   305: ifle            341
        //   308: ifne            339
        //   311: ifeq            869
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: aload_0        
        //   322: dup            
        //   323: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_g:I
        //   326: iconst_1       
        //   327: iadd           
        //   328: dup_x1         
        //   329: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_g:I
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: iload           20
        //   341: lload_2        
        //   342: lconst_0       
        //   343: lcmp           
        //   344: iflt            375
        //   347: ifne            373
        //   350: bipush          6
        //   352: if_icmpge       869
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: aload_0        
        //   363: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_D:Z
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: iload           20
        //   375: ifne            415
        //   378: ifeq            869
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: aload_0        
        //   389: iload           20
        //   391: ifne            419
        //   394: goto            401
        //   397: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_v:J
        //   404: ldc2_w          400
        //   407: lcmp           
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: ifge            869
        //   418: aload_0        
        //   419: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   422: iconst_0       
        //   423: anewarray       Ljava/lang/Object;
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   429: iconst_0       
        //   430: anewarray       Ljava/lang/Object;
        //   433: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_L:([Ljava/lang/Object;)F
        //   436: fstore          21
        //   438: aload_0        
        //   439: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   442: iconst_0       
        //   443: anewarray       Ljava/lang/Object;
        //   446: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   449: iconst_0       
        //   450: anewarray       Ljava/lang/Object;
        //   453: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   456: fstore          22
        //   458: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   461: fload           22
        //   463: f2d            
        //   464: dmul           
        //   465: d2l            
        //   466: lstore          23
        //   468: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   471: fload           21
        //   473: f2d            
        //   474: dmul           
        //   475: d2l            
        //   476: lstore          25
        //   478: lload           23
        //   480: lload           25
        //   482: lload           12
        //   484: iconst_3       
        //   485: anewarray       Ljava/lang/Object;
        //   488: dup_x2         
        //   489: dup_x2         
        //   490: pop            
        //   491: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   494: iconst_2       
        //   495: swap           
        //   496: aastore        
        //   497: dup_x2         
        //   498: dup_x2         
        //   499: pop            
        //   500: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   503: iconst_1       
        //   504: swap           
        //   505: aastore        
        //   506: dup_x2         
        //   507: dup_x2         
        //   508: pop            
        //   509: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   512: iconst_0       
        //   513: swap           
        //   514: aastore        
        //   515: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)J
        //   518: lstore          27
        //   520: aload_0        
        //   521: iconst_1       
        //   522: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   525: dup            
        //   526: iconst_0       
        //   527: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   530: aastore        
        //   531: lload           14
        //   533: iconst_2       
        //   534: anewarray       Ljava/lang/Object;
        //   537: dup_x2         
        //   538: dup_x2         
        //   539: pop            
        //   540: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   543: iconst_1       
        //   544: swap           
        //   545: aastore        
        //   546: dup_x1         
        //   547: swap           
        //   548: iconst_0       
        //   549: swap           
        //   550: aastore        
        //   551: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_H:([Ljava/lang/Object;)Z
        //   554: iload           20
        //   556: ifne            610
        //   559: ifne            609
        //   562: goto            569
        //   565: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   568: athrow         
        //   569: aload_0        
        //   570: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   573: iconst_0       
        //   574: anewarray       Ljava/lang/Object;
        //   577: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   580: iconst_0       
        //   581: anewarray       Ljava/lang/Object;
        //   584: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)Z
        //   587: iload           20
        //   589: ifne            610
        //   592: goto            599
        //   595: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   598: athrow         
        //   599: ifeq            613
        //   602: goto            609
        //   605: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: iconst_1       
        //   610: goto            614
        //   613: iconst_0       
        //   614: istore          29
        //   616: lload           27
        //   618: ldc2_w          131072
        //   621: lcmp           
        //   622: iload           20
        //   624: lload_2        
        //   625: lconst_0       
        //   626: lcmp           
        //   627: ifle            656
        //   630: ifne            654
        //   633: ifge            854
        //   636: goto            643
        //   639: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   642: athrow         
        //   643: lload           27
        //   645: lconst_0       
        //   646: lcmp           
        //   647: goto            654
        //   650: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   653: athrow         
        //   654: iload           20
        //   656: lload_2        
        //   657: lconst_0       
        //   658: lcmp           
        //   659: ifle            691
        //   662: ifne            689
        //   665: ifle            854
        //   668: goto            675
        //   671: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   674: athrow         
        //   675: fload           22
        //   677: f2d            
        //   678: ldc2_w          0.5
        //   681: dcmpl          
        //   682: goto            689
        //   685: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   688: athrow         
        //   689: iload           20
        //   691: lload_2        
        //   692: lconst_0       
        //   693: lcmp           
        //   694: iflt            714
        //   697: ifne            712
        //   700: ifle            854
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: iload           29
        //   712: iload           20
        //   714: ifne            776
        //   717: ifne            854
        //   720: goto            727
        //   723: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   726: athrow         
        //   727: aload_0        
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: iflt            780
        //   734: iload           20
        //   736: ifne            780
        //   739: goto            746
        //   742: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   745: athrow         
        //   746: lload           16
        //   748: iconst_1       
        //   749: anewarray       Ljava/lang/Object;
        //   752: dup_x2         
        //   753: dup_x2         
        //   754: pop            
        //   755: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   758: iconst_0       
        //   759: swap           
        //   760: aastore        
        //   761: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_p:([Ljava/lang/Object;)D
        //   764: aload_0        
        //   765: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_A:D
        //   768: dcmpl          
        //   769: goto            776
        //   772: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   775: athrow         
        //   776: ifle            869
        //   779: aload_0        
        //   780: new             Ljava/lang/StringBuilder;
        //   783: dup            
        //   784: invokespecial   java/lang/StringBuilder.<init>:()V
        //   787: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.b:[Ljava/lang/String;
        //   790: iconst_0       
        //   791: aaload         
        //   792: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   795: lload           27
        //   797: ldc2_w          100
        //   800: ldiv           
        //   801: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   804: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.b:[Ljava/lang/String;
        //   807: iconst_1       
        //   808: aaload         
        //   809: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   812: fload           22
        //   814: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   817: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   820: lload           8
        //   822: iconst_2       
        //   823: anewarray       Ljava/lang/Object;
        //   826: dup_x2         
        //   827: dup_x2         
        //   828: pop            
        //   829: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   832: iconst_1       
        //   833: swap           
        //   834: aastore        
        //   835: dup_x1         
        //   836: swap           
        //   837: iconst_0       
        //   838: swap           
        //   839: aastore        
        //   840: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_s:([Ljava/lang/Object;)V
        //   843: lload_2        
        //   844: lconst_0       
        //   845: lcmp           
        //   846: iflt            862
        //   849: iload           20
        //   851: ifeq            869
        //   854: aload_0        
        //   855: iconst_0       
        //   856: anewarray       Ljava/lang/Object;
        //   859: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.Vulcan_f:([Ljava/lang/Object;)V
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: return         
        //    StackMapTable: 00 3F FF 00 85 00 0E 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 00 01 07 00 21 03 FF 00 2A 00 0F 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 07 00 58 00 01 07 00 21 03 40 07 00 21 03 FB 00 48 41 01 FA 00 08 53 01 42 07 00 21 43 01 50 07 00 21 03 4D 07 00 21 43 01 FF 00 01 00 0E 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 00 02 01 01 50 07 00 21 03 46 07 00 21 43 01 FF 00 01 00 0E 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 00 02 01 01 48 07 00 21 03 48 07 00 21 43 07 00 02 49 07 00 21 43 01 43 07 00 02 FF 00 91 00 13 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 02 02 04 04 04 00 01 07 00 21 03 59 07 00 21 43 01 45 07 00 21 03 40 01 02 40 01 FF 00 18 00 14 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 02 02 04 04 04 01 00 01 07 00 21 03 46 07 00 21 43 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 02 02 04 04 04 01 00 02 01 01 4E 07 00 21 03 49 07 00 21 43 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 02 02 04 04 04 01 00 02 01 01 4E 07 00 21 03 41 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 02 02 04 04 04 01 00 02 01 01 48 07 00 21 03 4E 07 00 21 43 07 00 02 59 07 00 21 43 01 43 07 00 02 FB 00 49 07 42 07 00 21 FF 00 03 00 0E 07 00 02 07 00 48 04 07 00 29 01 01 01 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  102    130    133    137    Ljava/lang/RuntimeException;
        //  158    177    180    184    Ljava/lang/RuntimeException;
        //  169    185    185    189    Ljava/lang/RuntimeException;
        //  262    293    296    300    Ljava/lang/RuntimeException;
        //  300    314    317    321    Ljava/lang/RuntimeException;
        //  311    332    335    339    Ljava/lang/RuntimeException;
        //  339    355    358    362    Ljava/lang/RuntimeException;
        //  350    366    369    373    Ljava/lang/RuntimeException;
        //  373    381    384    388    Ljava/lang/RuntimeException;
        //  378    394    397    401    Ljava/lang/RuntimeException;
        //  388    408    411    415    Ljava/lang/RuntimeException;
        //  520    562    565    569    Ljava/lang/RuntimeException;
        //  559    592    595    599    Ljava/lang/RuntimeException;
        //  569    602    605    609    Ljava/lang/RuntimeException;
        //  616    636    639    643    Ljava/lang/RuntimeException;
        //  633    647    650    654    Ljava/lang/RuntimeException;
        //  654    668    671    675    Ljava/lang/RuntimeException;
        //  665    682    685    689    Ljava/lang/RuntimeException;
        //  689    703    706    710    Ljava/lang/RuntimeException;
        //  712    720    723    727    Ljava/lang/RuntimeException;
        //  717    739    742    746    Ljava/lang/RuntimeException;
        //  727    769    772    776    Ljava/lang/RuntimeException;
        //  780    862    865    869    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0388:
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
        final int length = (s = ")b[B\u0016\u0017R50\u0004{i_\u001e").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 106);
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
                                case 0 -> 49;
                                case 1 -> 103;
                                case 2 -> 69;
                                case 3 -> 73;
                                case 4 -> 8;
                                case 5 -> 20;
                                default -> 87;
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
