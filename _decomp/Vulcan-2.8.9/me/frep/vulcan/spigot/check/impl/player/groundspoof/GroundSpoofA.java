// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Ground Spoof", type = 'A', complexType = "Spoof", description = "Spoofed onGround value.")
public class GroundSpoofA extends AbstractCheck
{
    private static final String[] b;
    
    public GroundSpoofA(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          38415638806639
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_H:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           5
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            823
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            143
        //   113: ifnonnull       141
        //   116: ifne            823
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_0        
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_n:([Ljava/lang/Object;)Z
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload           13
        //   143: ifnonnull       181
        //   146: ifne            823
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: istore          14
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   201: istore          15
        //   203: aload_0        
        //   204: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   207: iconst_0       
        //   208: anewarray       Ljava/lang/Object;
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   214: iconst_0       
        //   215: anewarray       Ljava/lang/Object;
        //   218: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   221: dstore          16
        //   223: dload           16
        //   225: invokestatic    java/lang/Math.abs:(D)D
        //   228: ldc2_w          0.3116
        //   231: dsub           
        //   232: ldc2_w          0.005
        //   235: dcmpg          
        //   236: aload           13
        //   238: lload_2        
        //   239: lconst_0       
        //   240: lcmp           
        //   241: ifle            278
        //   244: ifnonnull       276
        //   247: ifgt            258
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: return         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //   276: aload           13
        //   278: ifnonnull       301
        //   281: bipush          20
        //   283: if_icmpge       304
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: iconst_1       
        //   294: goto            301
        //   297: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: goto            305
        //   304: iconst_0       
        //   305: istore          18
        //   307: aload_0        
        //   308: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   318: iconst_0       
        //   319: anewarray       Ljava/lang/Object;
        //   322: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HH:([Ljava/lang/Object;)I
        //   325: istore          19
        //   327: aload_0        
        //   328: bipush          27
        //   330: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   333: dup            
        //   334: iconst_0       
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   338: aastore        
        //   339: dup            
        //   340: iconst_1       
        //   341: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   344: aastore        
        //   345: dup            
        //   346: iconst_2       
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   350: aastore        
        //   351: dup            
        //   352: iconst_3       
        //   353: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   356: aastore        
        //   357: dup            
        //   358: iconst_4       
        //   359: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   362: aastore        
        //   363: dup            
        //   364: iconst_5       
        //   365: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   368: aastore        
        //   369: dup            
        //   370: bipush          6
        //   372: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   375: aastore        
        //   376: dup            
        //   377: bipush          7
        //   379: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   382: aastore        
        //   383: dup            
        //   384: bipush          8
        //   386: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   389: aastore        
        //   390: dup            
        //   391: bipush          9
        //   393: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   396: aastore        
        //   397: dup            
        //   398: bipush          10
        //   400: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   403: aastore        
        //   404: dup            
        //   405: bipush          11
        //   407: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   410: aastore        
        //   411: dup            
        //   412: bipush          12
        //   414: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   417: aastore        
        //   418: dup            
        //   419: bipush          13
        //   421: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   424: aastore        
        //   425: dup            
        //   426: bipush          14
        //   428: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   431: aastore        
        //   432: dup            
        //   433: bipush          15
        //   435: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   438: aastore        
        //   439: dup            
        //   440: bipush          16
        //   442: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   445: aastore        
        //   446: dup            
        //   447: bipush          17
        //   449: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   452: aastore        
        //   453: dup            
        //   454: bipush          18
        //   456: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   459: aastore        
        //   460: dup            
        //   461: bipush          19
        //   463: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   466: aastore        
        //   467: dup            
        //   468: bipush          20
        //   470: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   473: aastore        
        //   474: dup            
        //   475: bipush          21
        //   477: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   480: aastore        
        //   481: dup            
        //   482: bipush          22
        //   484: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   487: aastore        
        //   488: dup            
        //   489: bipush          23
        //   491: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   494: aastore        
        //   495: dup            
        //   496: bipush          24
        //   498: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   501: aastore        
        //   502: dup            
        //   503: bipush          25
        //   505: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   508: aastore        
        //   509: dup            
        //   510: bipush          26
        //   512: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   515: aastore        
        //   516: lload           9
        //   518: iconst_2       
        //   519: anewarray       Ljava/lang/Object;
        //   522: dup_x2         
        //   523: dup_x2         
        //   524: pop            
        //   525: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   528: iconst_1       
        //   529: swap           
        //   530: aastore        
        //   531: dup_x1         
        //   532: swap           
        //   533: iconst_0       
        //   534: swap           
        //   535: aastore        
        //   536: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_H:([Ljava/lang/Object;)Z
        //   539: istore          20
        //   541: iload           15
        //   543: aload           13
        //   545: lload_2        
        //   546: lconst_0       
        //   547: lcmp           
        //   548: iflt            568
        //   551: ifnonnull       566
        //   554: ifeq            619
        //   557: goto            564
        //   560: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   563: athrow         
        //   564: iload           14
        //   566: aload           13
        //   568: lload_2        
        //   569: lconst_0       
        //   570: lcmp           
        //   571: iflt            602
        //   574: ifnonnull       600
        //   577: ifeq            619
        //   580: goto            587
        //   583: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   586: athrow         
        //   587: dload           16
        //   589: ldc2_w          -0.20000000298023224
        //   592: dcmpg          
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: aload           13
        //   602: ifnonnull       616
        //   605: ifge            619
        //   608: goto            615
        //   611: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   614: athrow         
        //   615: iconst_1       
        //   616: goto            620
        //   619: iconst_0       
        //   620: istore          21
        //   622: iload           21
        //   624: aload           13
        //   626: lload_2        
        //   627: lconst_0       
        //   628: lcmp           
        //   629: iflt            649
        //   632: ifnonnull       647
        //   635: ifeq            808
        //   638: goto            645
        //   641: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   644: athrow         
        //   645: iload           20
        //   647: aload           13
        //   649: lload_2        
        //   650: lconst_0       
        //   651: lcmp           
        //   652: ifle            672
        //   655: ifnonnull       670
        //   658: ifne            808
        //   661: goto            668
        //   664: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   667: athrow         
        //   668: iload           18
        //   670: aload           13
        //   672: ifnonnull       734
        //   675: ifne            808
        //   678: goto            685
        //   681: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   684: athrow         
        //   685: aload_0        
        //   686: aload           13
        //   688: lload_2        
        //   689: lconst_0       
        //   690: lcmp           
        //   691: ifle            794
        //   694: ifnonnull       738
        //   697: goto            704
        //   700: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: lload           11
        //   706: iconst_1       
        //   707: anewarray       Ljava/lang/Object;
        //   710: dup_x2         
        //   711: dup_x2         
        //   712: pop            
        //   713: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   716: iconst_0       
        //   717: swap           
        //   718: aastore        
        //   719: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_p:([Ljava/lang/Object;)D
        //   722: aload_0        
        //   723: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_A:D
        //   726: dcmpl          
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: ifle            823
        //   737: aload_0        
        //   738: new             Ljava/lang/StringBuilder;
        //   741: dup            
        //   742: invokespecial   java/lang/StringBuilder.<init>:()V
        //   745: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.b:[Ljava/lang/String;
        //   748: iconst_0       
        //   749: aaload         
        //   750: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   753: dload           16
        //   755: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   758: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.b:[Ljava/lang/String;
        //   761: iconst_1       
        //   762: aaload         
        //   763: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   766: iload           19
        //   768: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   771: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   774: lload           7
        //   776: iconst_2       
        //   777: anewarray       Ljava/lang/Object;
        //   780: dup_x2         
        //   781: dup_x2         
        //   782: pop            
        //   783: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   786: iconst_1       
        //   787: swap           
        //   788: aastore        
        //   789: dup_x1         
        //   790: swap           
        //   791: iconst_0       
        //   792: swap           
        //   793: aastore        
        //   794: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_s:([Ljava/lang/Object;)V
        //   797: lload_2        
        //   798: lconst_0       
        //   799: lcmp           
        //   800: iflt            816
        //   803: aload           13
        //   805: ifnull          823
        //   808: aload_0        
        //   809: iconst_0       
        //   810: anewarray       Ljava/lang/Object;
        //   813: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.Vulcan_f:([Ljava/lang/Object;)V
        //   816: goto            823
        //   819: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   822: athrow         
        //   823: return         
        //    StackMapTable: 00 3A FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 18 03 54 07 00 18 43 01 FF 00 47 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 00 01 07 00 18 03 00 51 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 00 02 01 07 00 3C 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 FE 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 37 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 01 03 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  116    134    137    141    Ljava/lang/RuntimeException;
        //  141    149    152    156    Ljava/lang/RuntimeException;
        //  146    174    177    181    Ljava/lang/RuntimeException;
        //  223    250    253    257    Ljava/lang/RuntimeException;
        //  276    286    289    293    Ljava/lang/RuntimeException;
        //  281    294    297    301    Ljava/lang/RuntimeException;
        //  541    557    560    564    Ljava/lang/RuntimeException;
        //  566    580    583    587    Ljava/lang/RuntimeException;
        //  577    593    596    600    Ljava/lang/RuntimeException;
        //  600    608    611    615    Ljava/lang/RuntimeException;
        //  622    638    641    645    Ljava/lang/RuntimeException;
        //  647    661    664    668    Ljava/lang/RuntimeException;
        //  670    678    681    685    Ljava/lang/RuntimeException;
        //  675    697    700    704    Ljava/lang/RuntimeException;
        //  685    727    730    734    Ljava/lang/RuntimeException;
        //  738    816    819    823    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0685:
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
        final int length = (s = "\u0017\u0014\u001bH&7z\u0007S\u0005\u001e_,\u001dz").length();
        int char1 = 7;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 75);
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
                                case 0 -> 56;
                                case 1 -> 58;
                                case 2 -> 60;
                                case 3 -> 119;
                                case 4 -> 12;
                                case 5 -> 37;
                                default -> 12;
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
