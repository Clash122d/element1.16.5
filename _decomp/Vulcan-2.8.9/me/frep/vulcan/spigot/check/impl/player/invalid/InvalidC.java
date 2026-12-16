// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'C', complexType = "Y", description = "Too large Y-Axis movement.")
public class InvalidC extends AbstractCheck
{
    private static final String b;
    
    public InvalidC(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          73208193498323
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            815
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: ifnonnull       147
        //   110: ifne            815
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: aload           13
        //   123: ifnonnull       151
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_n:([Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifne            815
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   168: dstore          14
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   174: iconst_0       
        //   175: anewarray       Ljava/lang/Object;
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)I
        //   188: aload           13
        //   190: ifnonnull       213
        //   193: bipush          80
        //   195: if_icmpge       216
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iconst_1       
        //   206: goto            213
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: goto            217
        //   216: iconst_0       
        //   217: istore          16
        //   219: aload_0        
        //   220: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   223: iconst_0       
        //   224: anewarray       Ljava/lang/Object;
        //   227: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   230: iconst_0       
        //   231: anewarray       Ljava/lang/Object;
        //   234: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_ty:([Ljava/lang/Object;)I
        //   237: aload           13
        //   239: ifnonnull       262
        //   242: bipush          40
        //   244: if_icmpge       265
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: iconst_1       
        //   255: goto            262
        //   258: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: goto            266
        //   265: iconst_0       
        //   266: istore          17
        //   268: invokestatic    java/lang/System.currentTimeMillis:()J
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   275: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //   278: lsub           
        //   279: ldc2_w          10000
        //   282: lcmp           
        //   283: aload           13
        //   285: ifnonnull       299
        //   288: ifge            302
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: iconst_1       
        //   299: goto            303
        //   302: iconst_0       
        //   303: istore          18
        //   305: aload_0        
        //   306: bipush          18
        //   308: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   311: dup            
        //   312: iconst_0       
        //   313: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   316: aastore        
        //   317: dup            
        //   318: iconst_1       
        //   319: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   322: aastore        
        //   323: dup            
        //   324: iconst_2       
        //   325: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   328: aastore        
        //   329: dup            
        //   330: iconst_3       
        //   331: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   334: aastore        
        //   335: dup            
        //   336: iconst_4       
        //   337: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   340: aastore        
        //   341: dup            
        //   342: iconst_5       
        //   343: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   346: aastore        
        //   347: dup            
        //   348: bipush          6
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: aastore        
        //   354: dup            
        //   355: bipush          7
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: aastore        
        //   361: dup            
        //   362: bipush          8
        //   364: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   367: aastore        
        //   368: dup            
        //   369: bipush          9
        //   371: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   374: aastore        
        //   375: dup            
        //   376: bipush          10
        //   378: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   381: aastore        
        //   382: dup            
        //   383: bipush          11
        //   385: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   388: aastore        
        //   389: dup            
        //   390: bipush          12
        //   392: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   395: aastore        
        //   396: dup            
        //   397: bipush          13
        //   399: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   402: aastore        
        //   403: dup            
        //   404: bipush          14
        //   406: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   409: aastore        
        //   410: dup            
        //   411: bipush          15
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   416: aastore        
        //   417: dup            
        //   418: bipush          16
        //   420: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   423: aastore        
        //   424: dup            
        //   425: bipush          17
        //   427: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   430: aastore        
        //   431: lload           9
        //   433: iconst_2       
        //   434: anewarray       Ljava/lang/Object;
        //   437: dup_x2         
        //   438: dup_x2         
        //   439: pop            
        //   440: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   443: iconst_1       
        //   444: swap           
        //   445: aastore        
        //   446: dup_x1         
        //   447: swap           
        //   448: iconst_0       
        //   449: swap           
        //   450: aastore        
        //   451: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_H:([Ljava/lang/Object;)Z
        //   454: istore          19
        //   456: dload           14
        //   458: invokestatic    java/lang/Math.abs:(D)D
        //   461: ldc2_w          3.9210000038146973
        //   464: dcmpl          
        //   465: aload           13
        //   467: ifnonnull       481
        //   470: ifle            484
        //   473: goto            480
        //   476: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   479: athrow         
        //   480: iconst_1       
        //   481: goto            485
        //   484: iconst_0       
        //   485: istore          20
        //   487: iload           20
        //   489: aload           13
        //   491: lload_2        
        //   492: lconst_0       
        //   493: lcmp           
        //   494: iflt            514
        //   497: ifnonnull       512
        //   500: ifeq            800
        //   503: goto            510
        //   506: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   509: athrow         
        //   510: iload           19
        //   512: aload           13
        //   514: lload_2        
        //   515: lconst_0       
        //   516: lcmp           
        //   517: iflt            537
        //   520: ifnonnull       535
        //   523: ifne            800
        //   526: goto            533
        //   529: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   532: athrow         
        //   533: iload           16
        //   535: aload           13
        //   537: lload_2        
        //   538: lconst_0       
        //   539: lcmp           
        //   540: iflt            560
        //   543: ifnonnull       558
        //   546: ifne            800
        //   549: goto            556
        //   552: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   555: athrow         
        //   556: iload           17
        //   558: aload           13
        //   560: lload_2        
        //   561: lconst_0       
        //   562: lcmp           
        //   563: iflt            589
        //   566: ifnonnull       581
        //   569: ifne            800
        //   572: goto            579
        //   575: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   578: athrow         
        //   579: iload           18
        //   581: lload_2        
        //   582: lconst_0       
        //   583: lcmp           
        //   584: iflt            645
        //   587: aload           13
        //   589: ifnonnull       645
        //   592: ifne            800
        //   595: goto            602
        //   598: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   601: athrow         
        //   602: aload_0        
        //   603: aload           13
        //   605: ifnonnull       745
        //   608: goto            615
        //   611: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   614: athrow         
        //   615: lload           11
        //   617: iconst_1       
        //   618: anewarray       Ljava/lang/Object;
        //   621: dup_x2         
        //   622: dup_x2         
        //   623: pop            
        //   624: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   627: iconst_0       
        //   628: swap           
        //   629: aastore        
        //   630: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_p:([Ljava/lang/Object;)D
        //   633: aload_0        
        //   634: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_A:D
        //   637: dcmpl          
        //   638: goto            645
        //   641: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   644: athrow         
        //   645: lload_2        
        //   646: lconst_0       
        //   647: lcmp           
        //   648: iflt            660
        //   651: ifgt            744
        //   654: dload           14
        //   656: ldc2_w          4.0
        //   659: dcmpl          
        //   660: aload           13
        //   662: ifnonnull       741
        //   665: goto            672
        //   668: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   671: athrow         
        //   672: ifle            815
        //   675: goto            682
        //   678: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   681: athrow         
        //   682: aload_0        
        //   683: aload           13
        //   685: lload_2        
        //   686: lconst_0       
        //   687: lcmp           
        //   688: iflt            786
        //   691: ifnonnull       745
        //   694: goto            701
        //   697: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   700: athrow         
        //   701: iconst_1       
        //   702: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   705: dup            
        //   706: iconst_0       
        //   707: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   710: aastore        
        //   711: lload           9
        //   713: iconst_2       
        //   714: anewarray       Ljava/lang/Object;
        //   717: dup_x2         
        //   718: dup_x2         
        //   719: pop            
        //   720: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   723: iconst_1       
        //   724: swap           
        //   725: aastore        
        //   726: dup_x1         
        //   727: swap           
        //   728: iconst_0       
        //   729: swap           
        //   730: aastore        
        //   731: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_H:([Ljava/lang/Object;)Z
        //   734: goto            741
        //   737: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   740: athrow         
        //   741: ifeq            815
        //   744: aload_0        
        //   745: new             Ljava/lang/StringBuilder;
        //   748: dup            
        //   749: invokespecial   java/lang/StringBuilder.<init>:()V
        //   752: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.b:Ljava/lang/String;
        //   755: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   758: dload           14
        //   760: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   763: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   766: lload           5
        //   768: iconst_2       
        //   769: anewarray       Ljava/lang/Object;
        //   772: dup_x2         
        //   773: dup_x2         
        //   774: pop            
        //   775: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   778: iconst_1       
        //   779: swap           
        //   780: aastore        
        //   781: dup_x1         
        //   782: swap           
        //   783: iconst_0       
        //   784: swap           
        //   785: aastore        
        //   786: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_s:([Ljava/lang/Object;)V
        //   789: lload_2        
        //   790: lconst_0       
        //   791: lcmp           
        //   792: iflt            808
        //   795: aload           13
        //   797: ifnull          815
        //   800: aload_0        
        //   801: iconst_0       
        //   802: anewarray       Ljava/lang/Object;
        //   805: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.Vulcan_f:([Ljava/lang/Object;)V
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: return         
        //    StackMapTable: 00 47 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 31 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 1B 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 AC 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 07 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 48 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 47 07 00 18 43 01 45 07 00 18 03 4E 07 00 18 43 07 00 02 63 07 00 18 43 01 02 40 07 00 02 FF 00 28 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    113    116    120    Ljava/lang/RuntimeException;
        //  110    126    129    133    Ljava/lang/RuntimeException;
        //  120    140    143    147    Ljava/lang/RuntimeException;
        //  170    198    201    205    Ljava/lang/RuntimeException;
        //  193    206    209    213    Ljava/lang/RuntimeException;
        //  219    247    250    254    Ljava/lang/RuntimeException;
        //  242    255    258    262    Ljava/lang/RuntimeException;
        //  268    291    294    298    Ljava/lang/RuntimeException;
        //  456    473    476    480    Ljava/lang/RuntimeException;
        //  487    503    506    510    Ljava/lang/RuntimeException;
        //  512    526    529    533    Ljava/lang/RuntimeException;
        //  535    549    552    556    Ljava/lang/RuntimeException;
        //  558    572    575    579    Ljava/lang/RuntimeException;
        //  581    595    598    602    Ljava/lang/RuntimeException;
        //  592    608    611    615    Ljava/lang/RuntimeException;
        //  602    638    641    645    Ljava/lang/RuntimeException;
        //  645    665    668    672    Ljava/lang/RuntimeException;
        //  654    675    678    682    Ljava/lang/RuntimeException;
        //  672    694    697    701    Ljava/lang/RuntimeException;
        //  682    734    737    741    Ljava/lang/RuntimeException;
        //  745    808    811    815    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0120:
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 77);
        final char[] charArray = "u]\u000f'?2g".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 92;
                        case 1 -> 117;
                        case 2 -> 46;
                        case 3 -> 30;
                        case 4 -> 19;
                        case 5 -> 38;
                        default -> 23;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
