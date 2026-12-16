// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'H', complexType = "Negative", experimental = false, description = "Invalid sensitivity.")
public class AimH extends AbstractCheck
{
    private static final String[] b;
    
    public AimH(final Vulcan_eR vulcan_eR) {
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
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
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
        //    82: ifeq            122
        //    85: ifeq            727
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iload           15
        //    98: ifeq            134
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_j:([Ljava/lang/Object;)I
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: iconst_3       
        //   123: if_icmpge       727
        //   126: aload_0        
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_N:([Ljava/lang/Object;)D
        //   151: dstore          16
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   171: f2d            
        //   172: dstore          18
        //   174: aload_0        
        //   175: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   185: iconst_0       
        //   186: anewarray       Ljava/lang/Object;
        //   189: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   192: astore          20
        //   194: aload           20
        //   196: iload           15
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            221
        //   204: ifeq            219
        //   207: ifnull          237
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload           20
        //   219: iload           15
        //   221: ifeq            244
        //   224: instanceof      Lorg/bukkit/entity/Player;
        //   227: ifne            242
        //   230: goto            237
        //   233: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   236: athrow         
        //   237: return         
        //   238: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   241: athrow         
        //   242: aload           20
        //   244: checkcast       Lorg/bukkit/entity/Player;
        //   247: astore          21
        //   249: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   252: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   255: aload           21
        //   257: iconst_1       
        //   258: anewarray       Ljava/lang/Object;
        //   261: dup_x1         
        //   262: swap           
        //   263: iconst_0       
        //   264: swap           
        //   265: aastore        
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   269: astore          22
        //   271: aload           22
        //   273: ifnonnull       281
        //   276: return         
        //   277: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: aload_0        
        //   282: iconst_1       
        //   283: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   286: dup            
        //   287: iconst_0       
        //   288: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   291: aastore        
        //   292: lload           11
        //   294: iconst_2       
        //   295: anewarray       Ljava/lang/Object;
        //   298: dup_x2         
        //   299: dup_x2         
        //   300: pop            
        //   301: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   304: iconst_1       
        //   305: swap           
        //   306: aastore        
        //   307: dup_x1         
        //   308: swap           
        //   309: iconst_0       
        //   310: swap           
        //   311: aastore        
        //   312: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_H:([Ljava/lang/Object;)Z
        //   315: istore          23
        //   317: aload_0        
        //   318: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   321: iconst_0       
        //   322: anewarray       Ljava/lang/Object;
        //   325: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   328: lload           5
        //   330: iconst_1       
        //   331: anewarray       Ljava/lang/Object;
        //   334: dup_x2         
        //   335: dup_x2         
        //   336: pop            
        //   337: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_D:([Ljava/lang/Object;)Z
        //   346: istore          24
        //   348: dload           16
        //   350: ldc2_w          -1.0
        //   353: dcmpg          
        //   354: iload           15
        //   356: lload_3        
        //   357: lconst_0       
        //   358: lcmp           
        //   359: ifle            390
        //   362: ifeq            388
        //   365: ifge            523
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: dload           18
        //   377: ldc2_w          20.0
        //   380: dcmpg          
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: iload           15
        //   390: lload_3        
        //   391: lconst_0       
        //   392: lcmp           
        //   393: iflt            424
        //   396: ifeq            422
        //   399: ifge            523
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: dload           18
        //   411: ldc2_w          0.25
        //   414: dcmpl          
        //   415: goto            422
        //   418: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   421: athrow         
        //   422: iload           15
        //   424: lload_3        
        //   425: lconst_0       
        //   426: lcmp           
        //   427: ifle            458
        //   430: ifeq            456
        //   433: ifle            523
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: dload           18
        //   445: ldc2_w          1.25
        //   448: dcmpl          
        //   449: goto            456
        //   452: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   455: athrow         
        //   456: iload           15
        //   458: lload_3        
        //   459: lconst_0       
        //   460: lcmp           
        //   461: iflt            506
        //   464: ifeq            504
        //   467: ifle            523
        //   470: goto            477
        //   473: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   476: athrow         
        //   477: aload           22
        //   479: iconst_0       
        //   480: anewarray       Ljava/lang/Object;
        //   483: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   486: iconst_0       
        //   487: anewarray       Ljava/lang/Object;
        //   490: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   493: ldc2_w          0.01
        //   496: dcmpl          
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: iload           15
        //   506: ifeq            520
        //   509: ifle            523
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: iconst_1       
        //   520: goto            524
        //   523: iconst_0       
        //   524: istore          25
        //   526: iload           25
        //   528: iload           15
        //   530: lload_3        
        //   531: lconst_0       
        //   532: lcmp           
        //   533: ifle            553
        //   536: ifeq            551
        //   539: ifeq            712
        //   542: goto            549
        //   545: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   548: athrow         
        //   549: iload           23
        //   551: iload           15
        //   553: lload_3        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            576
        //   559: ifeq            574
        //   562: ifne            712
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: iload           24
        //   574: iload           15
        //   576: ifeq            638
        //   579: ifne            712
        //   582: goto            589
        //   585: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: aload_0        
        //   590: lload_3        
        //   591: lconst_0       
        //   592: lcmp           
        //   593: ifle            642
        //   596: iload           15
        //   598: ifeq            642
        //   601: goto            608
        //   604: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   607: athrow         
        //   608: lload           13
        //   610: iconst_1       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x2         
        //   615: dup_x2         
        //   616: pop            
        //   617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_p:([Ljava/lang/Object;)D
        //   626: aload_0        
        //   627: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_A:D
        //   630: dcmpl          
        //   631: goto            638
        //   634: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   637: athrow         
        //   638: ifle            727
        //   641: aload_0        
        //   642: new             Ljava/lang/StringBuilder;
        //   645: dup            
        //   646: invokespecial   java/lang/StringBuilder.<init>:()V
        //   649: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimH.b:[Ljava/lang/String;
        //   652: iconst_0       
        //   653: aaload         
        //   654: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   657: dload           16
        //   659: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   662: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimH.b:[Ljava/lang/String;
        //   665: iconst_1       
        //   666: aaload         
        //   667: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   670: dload           18
        //   672: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   675: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   678: lload           7
        //   680: iconst_2       
        //   681: anewarray       Ljava/lang/Object;
        //   684: dup_x2         
        //   685: dup_x2         
        //   686: pop            
        //   687: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   690: iconst_1       
        //   691: swap           
        //   692: aastore        
        //   693: dup_x1         
        //   694: swap           
        //   695: iconst_0       
        //   696: swap           
        //   697: aastore        
        //   698: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_s:([Ljava/lang/Object;)V
        //   701: lload_3        
        //   702: lconst_0       
        //   703: lcmp           
        //   704: iflt            720
        //   707: iload           15
        //   709: ifne            727
        //   712: aload_0        
        //   713: iconst_0       
        //   714: anewarray       Ljava/lang/Object;
        //   717: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimH.Vulcan_f:([Ljava/lang/Object;)V
        //   720: goto            727
        //   723: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   726: athrow         
        //   727: return         
        //    StackMapTable: 00 3F FF 00 5B 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 4E 00 0D 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 00 01 07 00 1A 03 41 07 00 65 FF 00 01 00 0D 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 00 02 07 00 65 01 4B 07 00 1A 03 40 07 00 1A 03 41 07 00 65 FF 00 20 00 0F 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 00 01 07 00 1A 03 FF 00 59 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 00 02 01 01 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 00 02 01 01 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 00 02 01 01 4E 07 00 1A 03 56 07 00 1A 43 01 FF 00 01 00 11 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 12 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 03 03 07 00 65 07 00 67 07 00 4C 01 01 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3E 07 00 22 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     101    104    108    Ljava/lang/RuntimeException;
        //  95     115    118    122    Ljava/lang/RuntimeException;
        //  122    127    130    134    Ljava/lang/RuntimeException;
        //  194    210    213    217    Ljava/lang/RuntimeException;
        //  219    230    233    237    Ljava/lang/RuntimeException;
        //  224    238    238    242    Ljava/lang/RuntimeException;
        //  271    277    277    281    Ljava/lang/RuntimeException;
        //  348    368    371    375    Ljava/lang/RuntimeException;
        //  365    381    384    388    Ljava/lang/RuntimeException;
        //  388    402    405    409    Ljava/lang/RuntimeException;
        //  399    415    418    422    Ljava/lang/RuntimeException;
        //  422    436    439    443    Ljava/lang/RuntimeException;
        //  433    449    452    456    Ljava/lang/RuntimeException;
        //  456    470    473    477    Ljava/lang/RuntimeException;
        //  467    497    500    504    Ljava/lang/RuntimeException;
        //  504    512    515    519    Ljava/lang/RuntimeException;
        //  526    542    545    549    Ljava/lang/RuntimeException;
        //  551    565    568    572    Ljava/lang/RuntimeException;
        //  574    582    585    589    Ljava/lang/RuntimeException;
        //  579    601    604    608    Ljava/lang/RuntimeException;
        //  589    631    634    638    Ljava/lang/RuntimeException;
        //  642    720    723    727    Ljava/lang/RuntimeException;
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
        final int length = (s = "\u0018~d(x\b\f^so%`Tz\u0017ci!)").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 49);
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
                                case 0 -> 79;
                                case 1 -> 38;
                                case 2 -> 59;
                                case 3 -> 120;
                                case 4 -> 37;
                                case 5 -> 4;
                                default -> 27;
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
