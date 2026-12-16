// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'A', complexType = "A", description = "Moving too quickly.", experimental = true)
public class InvalidA extends AbstractCheck
{
    private static final String[] b;
    
    public InvalidA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          487416504364
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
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
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       110
        //    85: ifeq            963
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            174
        //   118: ifnonnull       172
        //   121: ifne            963
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: iconst_1       
        //   133: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   136: dup            
        //   137: iconst_0       
        //   138: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   141: aastore        
        //   142: lload           11
        //   144: iconst_2       
        //   145: anewarray       Ljava/lang/Object;
        //   148: dup_x2         
        //   149: dup_x2         
        //   150: pop            
        //   151: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   154: iconst_1       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_0       
        //   160: swap           
        //   161: aastore        
        //   162: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_H:([Ljava/lang/Object;)Z
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: aload           15
        //   174: lload_3        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            218
        //   180: ifnonnull       216
        //   183: ifeq            235
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   204: invokeinterface org/bukkit/entity/Player.getAllowFlight:()Z
        //   209: goto            216
        //   212: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: aload           15
        //   218: ifnonnull       232
        //   221: ifne            235
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: iconst_1       
        //   232: goto            236
        //   235: iconst_0       
        //   236: istore          16
        //   238: aload_0        
        //   239: bipush          13
        //   241: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   244: dup            
        //   245: iconst_0       
        //   246: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   249: aastore        
        //   250: dup            
        //   251: iconst_1       
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   255: aastore        
        //   256: dup            
        //   257: iconst_2       
        //   258: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   261: aastore        
        //   262: dup            
        //   263: iconst_3       
        //   264: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   267: aastore        
        //   268: dup            
        //   269: iconst_4       
        //   270: getstatic       me/frep/vulcan/spigot/Vulcan_D.RESPAWN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   273: aastore        
        //   274: dup            
        //   275: iconst_5       
        //   276: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   279: aastore        
        //   280: dup            
        //   281: bipush          6
        //   283: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   286: aastore        
        //   287: dup            
        //   288: bipush          7
        //   290: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   293: aastore        
        //   294: dup            
        //   295: bipush          8
        //   297: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   300: aastore        
        //   301: dup            
        //   302: bipush          9
        //   304: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   307: aastore        
        //   308: dup            
        //   309: bipush          10
        //   311: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   314: aastore        
        //   315: dup            
        //   316: bipush          11
        //   318: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   321: aastore        
        //   322: dup            
        //   323: bipush          12
        //   325: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   328: aastore        
        //   329: lload           11
        //   331: iconst_2       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x2         
        //   336: dup_x2         
        //   337: pop            
        //   338: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   341: iconst_1       
        //   342: swap           
        //   343: aastore        
        //   344: dup_x1         
        //   345: swap           
        //   346: iconst_0       
        //   347: swap           
        //   348: aastore        
        //   349: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_H:([Ljava/lang/Object;)Z
        //   352: istore          17
        //   354: aload_0        
        //   355: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   358: iconst_0       
        //   359: anewarray       Ljava/lang/Object;
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   365: iconst_0       
        //   366: anewarray       Ljava/lang/Object;
        //   369: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   372: dstore          18
        //   374: aload_0        
        //   375: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   385: iconst_0       
        //   386: anewarray       Ljava/lang/Object;
        //   389: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)F
        //   392: f2d            
        //   393: dstore          20
        //   395: aload_0        
        //   396: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   399: lload           5
        //   401: dup2_x1        
        //   402: pop2           
        //   403: ldc             1.2
        //   405: iconst_3       
        //   406: anewarray       Ljava/lang/Object;
        //   409: dup_x1         
        //   410: swap           
        //   411: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   414: iconst_2       
        //   415: swap           
        //   416: aastore        
        //   417: dup_x1         
        //   418: swap           
        //   419: iconst_1       
        //   420: swap           
        //   421: aastore        
        //   422: dup_x2         
        //   423: dup_x2         
        //   424: pop            
        //   425: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   428: iconst_0       
        //   429: swap           
        //   430: aastore        
        //   431: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   434: f2d            
        //   435: dstore          22
        //   437: aload_0        
        //   438: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   441: iconst_0       
        //   442: anewarray       Ljava/lang/Object;
        //   445: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   448: iconst_0       
        //   449: anewarray       Ljava/lang/Object;
        //   452: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   455: bipush          30
        //   457: aload           15
        //   459: ifnonnull       519
        //   462: if_icmpge       499
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: dload           22
        //   474: aload_0        
        //   475: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   478: iconst_0       
        //   479: anewarray       Ljava/lang/Object;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   485: iconst_0       
        //   486: anewarray       Ljava/lang/Object;
        //   489: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //   492: ldc2_w          0.05
        //   495: dadd           
        //   496: dadd           
        //   497: dstore          22
        //   499: aload_0        
        //   500: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   503: iconst_0       
        //   504: anewarray       Ljava/lang/Object;
        //   507: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   510: iconst_0       
        //   511: anewarray       Ljava/lang/Object;
        //   514: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_V:([Ljava/lang/Object;)I
        //   517: bipush          30
        //   519: if_icmpge       530
        //   522: dload           22
        //   524: ldc2_w          0.5
        //   527: dadd           
        //   528: dstore          22
        //   530: dload           18
        //   532: dload           22
        //   534: dsub           
        //   535: dstore          24
        //   537: aload_0        
        //   538: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   541: iconst_0       
        //   542: anewarray       Ljava/lang/Object;
        //   545: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   548: iconst_0       
        //   549: anewarray       Ljava/lang/Object;
        //   552: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //   555: istore          26
        //   557: aload_0        
        //   558: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   561: iconst_0       
        //   562: anewarray       Ljava/lang/Object;
        //   565: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   568: iconst_0       
        //   569: anewarray       Ljava/lang/Object;
        //   572: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)I
        //   575: aload           15
        //   577: ifnonnull       600
        //   580: bipush          50
        //   582: if_icmpge       603
        //   585: goto            592
        //   588: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   591: athrow         
        //   592: iconst_1       
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: goto            604
        //   603: iconst_0       
        //   604: istore          27
        //   606: dload           22
        //   608: ldc2_w          1.2
        //   611: dcmpg          
        //   612: aload           15
        //   614: lload_3        
        //   615: lconst_0       
        //   616: lcmp           
        //   617: iflt            642
        //   620: ifnonnull       640
        //   623: ifge            638
        //   626: goto            633
        //   629: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   632: athrow         
        //   633: ldc2_w          1.2
        //   636: dstore          22
        //   638: iload           17
        //   640: aload           15
        //   642: lload_3        
        //   643: lconst_0       
        //   644: lcmp           
        //   645: iflt            665
        //   648: ifnonnull       663
        //   651: ifne            948
        //   654: goto            661
        //   657: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   660: athrow         
        //   661: iload           16
        //   663: aload           15
        //   665: lload_3        
        //   666: lconst_0       
        //   667: lcmp           
        //   668: iflt            698
        //   671: ifnonnull       696
        //   674: ifeq            948
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: dload           18
        //   686: dload           22
        //   688: dcmpl          
        //   689: goto            696
        //   692: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   695: athrow         
        //   696: aload           15
        //   698: lload_3        
        //   699: lconst_0       
        //   700: lcmp           
        //   701: ifle            732
        //   704: ifnonnull       730
        //   707: ifle            948
        //   710: goto            717
        //   713: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   716: athrow         
        //   717: dload           20
        //   719: ldc2_w          0.10999999940395355
        //   722: dcmpg          
        //   723: goto            730
        //   726: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   729: athrow         
        //   730: aload           15
        //   732: lload_3        
        //   733: lconst_0       
        //   734: lcmp           
        //   735: iflt            761
        //   738: ifnonnull       753
        //   741: ifge            948
        //   744: goto            751
        //   747: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   750: athrow         
        //   751: iload           27
        //   753: lload_3        
        //   754: lconst_0       
        //   755: lcmp           
        //   756: iflt            823
        //   759: aload           15
        //   761: ifnonnull       823
        //   764: ifne            948
        //   767: goto            774
        //   770: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   773: athrow         
        //   774: aload_0        
        //   775: aload           15
        //   777: lload_3        
        //   778: lconst_0       
        //   779: lcmp           
        //   780: iflt            934
        //   783: ifnonnull       878
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: lload           13
        //   795: iconst_1       
        //   796: anewarray       Ljava/lang/Object;
        //   799: dup_x2         
        //   800: dup_x2         
        //   801: pop            
        //   802: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   805: iconst_0       
        //   806: swap           
        //   807: aastore        
        //   808: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_p:([Ljava/lang/Object;)D
        //   811: aload_0        
        //   812: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_A:D
        //   815: dcmpl          
        //   816: goto            823
        //   819: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   822: athrow         
        //   823: lload_3        
        //   824: lconst_0       
        //   825: lcmp           
        //   826: iflt            836
        //   829: ifgt            870
        //   832: dload           24
        //   834: dconst_1       
        //   835: dcmpl          
        //   836: lload_3        
        //   837: lconst_0       
        //   838: lcmp           
        //   839: iflt            866
        //   842: aload           15
        //   844: ifnonnull       866
        //   847: goto            854
        //   850: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   853: athrow         
        //   854: ifle            963
        //   857: goto            864
        //   860: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   863: athrow         
        //   864: iload           26
        //   866: iconst_5       
        //   867: if_icmple       963
        //   870: aload_0        
        //   871: goto            878
        //   874: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   877: athrow         
        //   878: new             Ljava/lang/StringBuilder;
        //   881: dup            
        //   882: invokespecial   java/lang/StringBuilder.<init>:()V
        //   885: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.b:[Ljava/lang/String;
        //   888: iconst_1       
        //   889: aaload         
        //   890: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   893: dload           18
        //   895: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   898: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.b:[Ljava/lang/String;
        //   901: iconst_0       
        //   902: aaload         
        //   903: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   906: dload           22
        //   908: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   911: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   914: lload           7
        //   916: iconst_2       
        //   917: anewarray       Ljava/lang/Object;
        //   920: dup_x2         
        //   921: dup_x2         
        //   922: pop            
        //   923: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   926: iconst_1       
        //   927: swap           
        //   928: aastore        
        //   929: dup_x1         
        //   930: swap           
        //   931: iconst_0       
        //   932: swap           
        //   933: aastore        
        //   934: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_s:([Ljava/lang/Object;)V
        //   937: lload_3        
        //   938: lconst_0       
        //   939: lcmp           
        //   940: ifle            956
        //   943: aload           15
        //   945: ifnull          963
        //   948: aload_0        
        //   949: iconst_0       
        //   950: anewarray       Ljava/lang/Object;
        //   953: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.Vulcan_f:([Ljava/lang/Object;)V
        //   956: goto            963
        //   959: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   962: athrow         
        //   963: return         
        //    StackMapTable: 00 49 FF 00 5B 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 00 01 07 00 1A 03 4A 07 00 1A 43 01 50 07 00 1A 03 64 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 00 02 01 07 00 40 4E 07 00 1A 03 52 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 00 02 01 07 00 40 48 07 00 1A 03 40 01 02 40 01 FF 00 E7 00 0F 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 00 01 07 00 1A 03 1A FF 00 13 00 0F 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 00 02 01 01 0A FF 00 39 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 18 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 01 07 00 1A 03 04 41 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 01 07 00 40 4E 07 00 1A 03 41 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 01 07 00 40 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 01 07 00 40 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 01 07 00 40 4E 07 00 1A 03 41 01 FF 00 07 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 01 07 00 40 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 4C 01 4D 07 00 1A 43 01 45 07 00 1A 03 41 01 03 43 07 00 1A 43 07 00 02 FF 00 37 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 01 01 03 03 03 03 01 01 00 02 07 00 02 07 00 3E 0D 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 07 00 40 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    124    127    131    Ljava/lang/RuntimeException;
        //  121    165    168    172    Ljava/lang/RuntimeException;
        //  172    186    189    193    Ljava/lang/RuntimeException;
        //  183    209    212    216    Ljava/lang/RuntimeException;
        //  216    224    227    231    Ljava/lang/RuntimeException;
        //  437    465    468    472    Ljava/lang/RuntimeException;
        //  557    585    588    592    Ljava/lang/RuntimeException;
        //  580    593    596    600    Ljava/lang/RuntimeException;
        //  606    626    629    633    Ljava/lang/RuntimeException;
        //  640    654    657    661    Ljava/lang/RuntimeException;
        //  663    677    680    684    Ljava/lang/RuntimeException;
        //  674    689    692    696    Ljava/lang/RuntimeException;
        //  696    710    713    717    Ljava/lang/RuntimeException;
        //  707    723    726    730    Ljava/lang/RuntimeException;
        //  730    744    747    751    Ljava/lang/RuntimeException;
        //  753    767    770    774    Ljava/lang/RuntimeException;
        //  764    786    789    793    Ljava/lang/RuntimeException;
        //  774    816    819    823    Ljava/lang/RuntimeException;
        //  823    847    850    854    Ljava/lang/RuntimeException;
        //  832    857    860    864    Ljava/lang/RuntimeException;
        //  866    871    874    878    Ljava/lang/RuntimeException;
        //  878    956    959    963    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0774:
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
        final int length = (s = "=[*(>\u0004yn\u0011m").length();
        int char1 = 5;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 52);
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
                                case 0 -> 41;
                                case 1 -> 2;
                                case 2 -> 127;
                                case 3 -> 100;
                                case 4 -> 55;
                                case 5 -> 87;
                                default -> 9;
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
