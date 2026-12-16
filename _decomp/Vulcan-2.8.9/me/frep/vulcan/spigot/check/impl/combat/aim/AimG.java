// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'G', complexType = "Ratio", description = "Too large yaw change.")
public class AimG extends AbstractCheck
{
    private static final String[] b;
    
    public AimG(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          53825466244348
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          22394429842471
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          61205304270316
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    59: istore          15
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
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    80: iload           15
        //    82: ifne            142
        //    85: ifeq            691
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iload           15
        //    98: ifne            146
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: lload           7
        //   110: iconst_2       
        //   111: iconst_2       
        //   112: anewarray       Ljava/lang/Object;
        //   115: dup_x1         
        //   116: swap           
        //   117: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   120: iconst_1       
        //   121: swap           
        //   122: aastore        
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_l:([Ljava/lang/Object;)Z
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            691
        //   145: aload_0        
        //   146: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   156: iconst_0       
        //   157: anewarray       Ljava/lang/Object;
        //   160: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   163: fstore          16
        //   165: aload_0        
        //   166: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   183: fstore          17
        //   185: aload_0        
        //   186: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   196: iconst_0       
        //   197: anewarray       Ljava/lang/Object;
        //   200: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   203: fstore          18
        //   205: aload_0        
        //   206: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   209: iconst_0       
        //   210: anewarray       Ljava/lang/Object;
        //   213: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   216: iconst_0       
        //   217: anewarray       Ljava/lang/Object;
        //   220: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_k:([Ljava/lang/Object;)D
        //   223: dstore          19
        //   225: aload_0        
        //   226: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   236: iconst_0       
        //   237: anewarray       Ljava/lang/Object;
        //   240: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   243: astore          21
        //   245: aload           21
        //   247: iload           15
        //   249: lload_3        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: ifle            272
        //   255: ifne            270
        //   258: ifnull          288
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: aload           21
        //   270: iload           15
        //   272: ifne            295
        //   275: instanceof      Lorg/bukkit/entity/Player;
        //   278: ifne            293
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: return         
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload           21
        //   295: checkcast       Lorg/bukkit/entity/Player;
        //   298: astore          22
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   303: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   306: aload           22
        //   308: iconst_1       
        //   309: anewarray       Ljava/lang/Object;
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   320: astore          23
        //   322: aload           23
        //   324: iload           15
        //   326: lload_3        
        //   327: lconst_0       
        //   328: lcmp           
        //   329: iflt            349
        //   332: ifne            348
        //   335: ifnonnull       346
        //   338: goto            345
        //   341: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: return         
        //   346: aload           23
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   355: lload           13
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: iconst_2       
        //   361: anewarray       Ljava/lang/Object;
        //   364: dup_x1         
        //   365: swap           
        //   366: iconst_1       
        //   367: swap           
        //   368: aastore        
        //   369: dup_x2         
        //   370: dup_x2         
        //   371: pop            
        //   372: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   375: iconst_0       
        //   376: swap           
        //   377: aastore        
        //   378: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_w:([Ljava/lang/Object;)Z
        //   381: istore          24
        //   383: fload           16
        //   385: ldc             15.0
        //   387: fcmpl          
        //   388: iload           15
        //   390: lload_3        
        //   391: lconst_0       
        //   392: lcmp           
        //   393: iflt            425
        //   396: ifne            423
        //   399: ifle            510
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: fload           17
        //   411: f2d            
        //   412: ldc2_w          0.1
        //   415: dcmpg          
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: iload           15
        //   425: lload_3        
        //   426: lconst_0       
        //   427: lcmp           
        //   428: iflt            461
        //   431: ifne            459
        //   434: ifge            510
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: fload           18
        //   446: invokestatic    java/lang/Math.abs:(F)F
        //   449: ldc             65.0
        //   451: fcmpg          
        //   452: goto            459
        //   455: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   458: athrow         
        //   459: iload           15
        //   461: lload_3        
        //   462: lconst_0       
        //   463: lcmp           
        //   464: ifle            493
        //   467: ifne            491
        //   470: ifge            510
        //   473: goto            480
        //   476: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   479: athrow         
        //   480: dload           19
        //   482: dconst_1       
        //   483: dcmpl          
        //   484: goto            491
        //   487: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: iload           15
        //   493: ifne            507
        //   496: ifle            510
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: iconst_1       
        //   507: goto            511
        //   510: iconst_0       
        //   511: istore          25
        //   513: iload           25
        //   515: iload           15
        //   517: lload_3        
        //   518: lconst_0       
        //   519: lcmp           
        //   520: iflt            540
        //   523: ifne            538
        //   526: ifeq            676
        //   529: goto            536
        //   532: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   535: athrow         
        //   536: iload           24
        //   538: iload           15
        //   540: ifne            602
        //   543: ifne            676
        //   546: goto            553
        //   549: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   552: athrow         
        //   553: aload_0        
        //   554: lload_3        
        //   555: lconst_0       
        //   556: lcmp           
        //   557: ifle            606
        //   560: iload           15
        //   562: ifne            606
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: lload           11
        //   574: iconst_1       
        //   575: anewarray       Ljava/lang/Object;
        //   578: dup_x2         
        //   579: dup_x2         
        //   580: pop            
        //   581: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   584: iconst_0       
        //   585: swap           
        //   586: aastore        
        //   587: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_p:([Ljava/lang/Object;)D
        //   590: aload_0        
        //   591: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_A:D
        //   594: dcmpl          
        //   595: goto            602
        //   598: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   601: athrow         
        //   602: ifle            691
        //   605: aload_0        
        //   606: new             Ljava/lang/StringBuilder;
        //   609: dup            
        //   610: invokespecial   java/lang/StringBuilder.<init>:()V
        //   613: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimG.b:[Ljava/lang/String;
        //   616: iconst_1       
        //   617: aaload         
        //   618: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   621: fload           16
        //   623: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   626: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimG.b:[Ljava/lang/String;
        //   629: iconst_0       
        //   630: aaload         
        //   631: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   634: fload           17
        //   636: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   639: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   642: lload           5
        //   644: iconst_2       
        //   645: anewarray       Ljava/lang/Object;
        //   648: dup_x2         
        //   649: dup_x2         
        //   650: pop            
        //   651: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   654: iconst_1       
        //   655: swap           
        //   656: aastore        
        //   657: dup_x1         
        //   658: swap           
        //   659: iconst_0       
        //   660: swap           
        //   661: aastore        
        //   662: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_s:([Ljava/lang/Object;)V
        //   665: lload_3        
        //   666: lconst_0       
        //   667: lcmp           
        //   668: ifle            684
        //   671: iload           15
        //   673: ifeq            691
        //   676: aload_0        
        //   677: iconst_0       
        //   678: anewarray       Ljava/lang/Object;
        //   681: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimG.Vulcan_f:([Ljava/lang/Object;)V
        //   684: goto            691
        //   687: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   690: athrow         
        //   691: return         
        //    StackMapTable: 00 38 FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 5D 07 00 18 43 01 43 07 00 02 FF 00 75 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 00 01 07 00 18 03 41 07 00 6D FF 00 01 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 00 02 07 00 6D 01 4B 07 00 18 03 40 07 00 18 03 41 07 00 6D FF 00 2D 00 11 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 00 01 07 00 18 03 00 41 07 00 4E FF 00 00 00 11 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 00 02 07 00 4E 01 FF 00 37 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 01 07 00 18 03 49 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 4E 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 4E 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 13 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 45 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     101    104    108    Ljava/lang/RuntimeException;
        //  95     135    138    142    Ljava/lang/RuntimeException;
        //  245    261    264    268    Ljava/lang/RuntimeException;
        //  270    281    284    288    Ljava/lang/RuntimeException;
        //  275    289    289    293    Ljava/lang/RuntimeException;
        //  322    338    341    345    Ljava/lang/RuntimeException;
        //  383    402    405    409    Ljava/lang/RuntimeException;
        //  399    416    419    423    Ljava/lang/RuntimeException;
        //  423    437    440    444    Ljava/lang/RuntimeException;
        //  434    452    455    459    Ljava/lang/RuntimeException;
        //  459    473    476    480    Ljava/lang/RuntimeException;
        //  470    484    487    491    Ljava/lang/RuntimeException;
        //  491    499    502    506    Ljava/lang/RuntimeException;
        //  513    529    532    536    Ljava/lang/RuntimeException;
        //  538    546    549    553    Ljava/lang/RuntimeException;
        //  543    565    568    572    Ljava/lang/RuntimeException;
        //  553    595    598    602    Ljava/lang/RuntimeException;
        //  606    684    687    691    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
        final int length = (s = "\u00050\u0011\u001f\\1\u0010L \u0017\u001b\u0015\tA1\u0018\u0007I\t!Ri").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 43);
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
                                case 0 -> 14;
                                case 1 -> 127;
                                case 2 -> 95;
                                case 3 -> 88;
                                case 4 -> 3;
                                case 5 -> 123;
                                default -> 107;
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
