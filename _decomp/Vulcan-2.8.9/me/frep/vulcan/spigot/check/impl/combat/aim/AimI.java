// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'I', complexType = "Constant", experimental = false, description = "Not constant rotations.")
public class AimI extends AbstractCheck
{
    private static final String[] b;
    
    public AimI(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          41053263677636
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          22394429842471
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          68954236463835
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          101805075176407
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          127598532482992
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    66: istore          17
        //    68: aload_2        
        //    69: lload           9
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    87: iload           17
        //    89: ifne            129
        //    92: ifeq            731
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iload           17
        //   105: ifne            141
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_j:([Ljava/lang/Object;)I
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: iconst_3       
        //   130: if_icmpge       731
        //   133: aload_0        
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   158: fstore          18
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_L:([Ljava/lang/Object;)F
        //   178: fstore          19
        //   180: aload_0        
        //   181: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   184: iconst_0       
        //   185: anewarray       Ljava/lang/Object;
        //   188: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   191: iconst_0       
        //   192: anewarray       Ljava/lang/Object;
        //   195: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   198: fstore          20
        //   200: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   203: fload           18
        //   205: f2d            
        //   206: dmul           
        //   207: d2l            
        //   208: lstore          21
        //   210: getstatic       me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_B:D
        //   213: fload           19
        //   215: f2d            
        //   216: dmul           
        //   217: d2l            
        //   218: lstore          23
        //   220: aload_0        
        //   221: iconst_1       
        //   222: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   225: dup            
        //   226: iconst_0       
        //   227: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   230: aastore        
        //   231: lload           13
        //   233: iconst_2       
        //   234: anewarray       Ljava/lang/Object;
        //   237: dup_x2         
        //   238: dup_x2         
        //   239: pop            
        //   240: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   243: iconst_1       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x1         
        //   247: swap           
        //   248: iconst_0       
        //   249: swap           
        //   250: aastore        
        //   251: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_H:([Ljava/lang/Object;)Z
        //   254: istore          25
        //   256: lload           21
        //   258: lload           23
        //   260: lload           11
        //   262: iconst_3       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x2         
        //   267: dup_x2         
        //   268: pop            
        //   269: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   272: iconst_2       
        //   273: swap           
        //   274: aastore        
        //   275: dup_x2         
        //   276: dup_x2         
        //   277: pop            
        //   278: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   281: iconst_1       
        //   282: swap           
        //   283: aastore        
        //   284: dup_x2         
        //   285: dup_x2         
        //   286: pop            
        //   287: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   290: iconst_0       
        //   291: swap           
        //   292: aastore        
        //   293: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)J
        //   296: lstore          26
        //   298: aload_0        
        //   299: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   302: iconst_0       
        //   303: anewarray       Ljava/lang/Object;
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   309: lload           5
        //   311: iconst_1       
        //   312: anewarray       Ljava/lang/Object;
        //   315: dup_x2         
        //   316: dup_x2         
        //   317: pop            
        //   318: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_D:([Ljava/lang/Object;)Z
        //   327: istore          28
        //   329: fload           20
        //   331: ldc             0.25
        //   333: fcmpl          
        //   334: iload           17
        //   336: lload_3        
        //   337: lconst_0       
        //   338: lcmp           
        //   339: ifle            369
        //   342: ifne            367
        //   345: ifle            452
        //   348: goto            355
        //   351: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: fload           18
        //   357: ldc             0.25
        //   359: fcmpl          
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: iload           17
        //   369: lload_3        
        //   370: lconst_0       
        //   371: lcmp           
        //   372: ifle            402
        //   375: ifne            400
        //   378: ifle            452
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: fload           18
        //   390: ldc             20.0
        //   392: fcmpg          
        //   393: goto            400
        //   396: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   399: athrow         
        //   400: iload           17
        //   402: lload_3        
        //   403: lconst_0       
        //   404: lcmp           
        //   405: ifle            435
        //   408: ifne            433
        //   411: ifge            452
        //   414: goto            421
        //   417: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   420: athrow         
        //   421: fload           20
        //   423: ldc             20.0
        //   425: fcmpg          
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   432: athrow         
        //   433: iload           17
        //   435: ifne            449
        //   438: ifge            452
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: iconst_1       
        //   449: goto            453
        //   452: iconst_0       
        //   453: istore          29
        //   455: iload           25
        //   457: iload           17
        //   459: lload_3        
        //   460: lconst_0       
        //   461: lcmp           
        //   462: ifle            493
        //   465: ifne            491
        //   468: ifne            510
        //   471: goto            478
        //   474: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   477: athrow         
        //   478: lload           26
        //   480: ldc2_w          131072
        //   483: lcmp           
        //   484: goto            491
        //   487: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: iload           17
        //   493: ifne            507
        //   496: ifge            510
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: iconst_1       
        //   507: goto            511
        //   510: iconst_0       
        //   511: istore          30
        //   513: iload           30
        //   515: iload           17
        //   517: lload_3        
        //   518: lconst_0       
        //   519: lcmp           
        //   520: iflt            540
        //   523: ifne            538
        //   526: ifeq            716
        //   529: goto            536
        //   532: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   535: athrow         
        //   536: iload           29
        //   538: iload           17
        //   540: lload_3        
        //   541: lconst_0       
        //   542: lcmp           
        //   543: iflt            563
        //   546: ifne            561
        //   549: ifeq            716
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: iload           28
        //   561: iload           17
        //   563: ifne            625
        //   566: ifne            716
        //   569: goto            576
        //   572: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   575: athrow         
        //   576: aload_0        
        //   577: lload_3        
        //   578: lconst_0       
        //   579: lcmp           
        //   580: ifle            629
        //   583: iload           17
        //   585: ifne            629
        //   588: goto            595
        //   591: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   594: athrow         
        //   595: lload           15
        //   597: iconst_1       
        //   598: anewarray       Ljava/lang/Object;
        //   601: dup_x2         
        //   602: dup_x2         
        //   603: pop            
        //   604: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   607: iconst_0       
        //   608: swap           
        //   609: aastore        
        //   610: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_p:([Ljava/lang/Object;)D
        //   613: aload_0        
        //   614: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_A:D
        //   617: dcmpl          
        //   618: goto            625
        //   621: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   624: athrow         
        //   625: ifle            731
        //   628: aload_0        
        //   629: new             Ljava/lang/StringBuilder;
        //   632: dup            
        //   633: invokespecial   java/lang/StringBuilder.<init>:()V
        //   636: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimI.b:[Ljava/lang/String;
        //   639: iconst_0       
        //   640: aaload         
        //   641: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   644: lload           26
        //   646: ldc2_w          1000
        //   649: ldiv           
        //   650: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   653: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimI.b:[Ljava/lang/String;
        //   656: iconst_2       
        //   657: aaload         
        //   658: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   661: fload           18
        //   663: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   666: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimI.b:[Ljava/lang/String;
        //   669: iconst_1       
        //   670: aaload         
        //   671: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   674: fload           20
        //   676: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   679: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   682: lload           7
        //   684: iconst_2       
        //   685: anewarray       Ljava/lang/Object;
        //   688: dup_x2         
        //   689: dup_x2         
        //   690: pop            
        //   691: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   694: iconst_1       
        //   695: swap           
        //   696: aastore        
        //   697: dup_x1         
        //   698: swap           
        //   699: iconst_0       
        //   700: swap           
        //   701: aastore        
        //   702: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_s:([Ljava/lang/Object;)V
        //   705: lload_3        
        //   706: lconst_0       
        //   707: lcmp           
        //   708: iflt            724
        //   711: iload           17
        //   713: ifeq            731
        //   716: aload_0        
        //   717: iconst_0       
        //   718: anewarray       Ljava/lang/Object;
        //   721: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimI.Vulcan_f:([Ljava/lang/Object;)V
        //   724: goto            731
        //   727: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   730: athrow         
        //   731: return         
        //    StackMapTable: 00 39 FF 00 62 00 0B 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 D1 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 00 01 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 00 02 01 01 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 00 02 01 01 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 14 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 01 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 15 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 15 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 01 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 15 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 02 02 02 04 04 01 04 01 01 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 56 07 42 07 00 1A FF 00 03 00 0B 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     108    111    115    Ljava/lang/RuntimeException;
        //  102    122    125    129    Ljava/lang/RuntimeException;
        //  129    134    137    141    Ljava/lang/RuntimeException;
        //  329    348    351    355    Ljava/lang/RuntimeException;
        //  345    360    363    367    Ljava/lang/RuntimeException;
        //  367    381    384    388    Ljava/lang/RuntimeException;
        //  378    393    396    400    Ljava/lang/RuntimeException;
        //  400    414    417    421    Ljava/lang/RuntimeException;
        //  411    426    429    433    Ljava/lang/RuntimeException;
        //  433    441    444    448    Ljava/lang/RuntimeException;
        //  455    471    474    478    Ljava/lang/RuntimeException;
        //  468    484    487    491    Ljava/lang/RuntimeException;
        //  491    499    502    506    Ljava/lang/RuntimeException;
        //  513    529    532    536    Ljava/lang/RuntimeException;
        //  538    552    555    559    Ljava/lang/RuntimeException;
        //  561    569    572    576    Ljava/lang/RuntimeException;
        //  566    588    591    595    Ljava/lang/RuntimeException;
        //  576    618    621    625    Ljava/lang/RuntimeException;
        //  629    724    727    731    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
        final int length = (s = "\u001d&&SvE_\u0001t\nO-7^vMi\u000e>o\fO-7^vM`\u0006=1Z?").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 56);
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
                                case 0 -> 87;
                                case 1 -> 113;
                                case 2 -> 106;
                                case 3 -> 10;
                                case 4 -> 58;
                                case 5 -> 20;
                                default -> 8;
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
