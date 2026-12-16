// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'F', complexType = "Straight", description = "Invalid yaw change.")
public class AimF extends AbstractCheck
{
    private static final String[] b;
    
    public AimF(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          53825466244348
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          22394429842471
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          61205304270316
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    60: istore          15
        //    62: aload           4
        //    64: lload           9
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            144
        //    87: ifeq            738
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            148
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: lload           7
        //   112: iconst_3       
        //   113: iconst_2       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x1         
        //   118: swap           
        //   119: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   122: iconst_1       
        //   123: swap           
        //   124: aastore        
        //   125: dup_x2         
        //   126: dup_x2         
        //   127: pop            
        //   128: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_l:([Ljava/lang/Object;)Z
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifeq            738
        //   147: aload_0        
        //   148: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   165: fstore          16
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   185: fstore          17
        //   187: aload_0        
        //   188: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   191: iconst_0       
        //   192: anewarray       Ljava/lang/Object;
        //   195: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   198: iconst_0       
        //   199: anewarray       Ljava/lang/Object;
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   205: fstore          18
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   211: iconst_0       
        //   212: anewarray       Ljava/lang/Object;
        //   215: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_k:([Ljava/lang/Object;)D
        //   225: dstore          19
        //   227: aload_0        
        //   228: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   231: iconst_0       
        //   232: anewarray       Ljava/lang/Object;
        //   235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   245: astore          21
        //   247: aload           21
        //   249: iload           15
        //   251: lload_2        
        //   252: lconst_0       
        //   253: lcmp           
        //   254: iflt            274
        //   257: ifne            272
        //   260: ifnull          290
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: aload           21
        //   272: iload           15
        //   274: ifne            297
        //   277: instanceof      Lorg/bukkit/entity/Player;
        //   280: ifne            295
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: return         
        //   291: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: aload           21
        //   297: checkcast       Lorg/bukkit/entity/Player;
        //   300: astore          22
        //   302: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   305: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   308: aload           22
        //   310: iconst_1       
        //   311: anewarray       Ljava/lang/Object;
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   322: astore          23
        //   324: aload           23
        //   326: iload           15
        //   328: lload_2        
        //   329: lconst_0       
        //   330: lcmp           
        //   331: iflt            351
        //   334: ifne            350
        //   337: ifnonnull       348
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: return         
        //   348: aload           23
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   357: lload           13
        //   359: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   362: iconst_2       
        //   363: anewarray       Ljava/lang/Object;
        //   366: dup_x1         
        //   367: swap           
        //   368: iconst_1       
        //   369: swap           
        //   370: aastore        
        //   371: dup_x2         
        //   372: dup_x2         
        //   373: pop            
        //   374: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_w:([Ljava/lang/Object;)Z
        //   383: istore          24
        //   385: fload           17
        //   387: fconst_0       
        //   388: fcmpl          
        //   389: iload           15
        //   391: lload_2        
        //   392: lconst_0       
        //   393: lcmp           
        //   394: iflt            424
        //   397: ifne            422
        //   400: ifne            557
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: fload           16
        //   412: ldc             1.825
        //   414: fcmpl          
        //   415: goto            422
        //   418: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   421: athrow         
        //   422: iload           15
        //   424: lload_2        
        //   425: lconst_0       
        //   426: lcmp           
        //   427: ifle            460
        //   430: ifne            458
        //   433: ifle            557
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: fload           18
        //   445: invokestatic    java/lang/Math.abs:(F)F
        //   448: ldc             60.0
        //   450: fcmpg          
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: iload           15
        //   460: lload_2        
        //   461: lconst_0       
        //   462: lcmp           
        //   463: ifle            492
        //   466: ifne            490
        //   469: ifge            557
        //   472: goto            479
        //   475: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   478: athrow         
        //   479: dload           19
        //   481: dconst_1       
        //   482: dcmpl          
        //   483: goto            490
        //   486: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   489: athrow         
        //   490: iload           15
        //   492: lload_2        
        //   493: lconst_0       
        //   494: lcmp           
        //   495: ifle            540
        //   498: ifne            538
        //   501: ifle            557
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: aload           23
        //   513: iconst_0       
        //   514: anewarray       Ljava/lang/Object;
        //   517: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   520: iconst_0       
        //   521: anewarray       Ljava/lang/Object;
        //   524: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   527: ldc2_w          0.03
        //   530: dcmpl          
        //   531: goto            538
        //   534: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: iload           15
        //   540: ifne            554
        //   543: ifle            557
        //   546: goto            553
        //   549: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   552: athrow         
        //   553: iconst_1       
        //   554: goto            558
        //   557: iconst_0       
        //   558: istore          25
        //   560: iload           25
        //   562: iload           15
        //   564: lload_2        
        //   565: lconst_0       
        //   566: lcmp           
        //   567: iflt            587
        //   570: ifne            585
        //   573: ifeq            723
        //   576: goto            583
        //   579: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: iload           24
        //   585: iload           15
        //   587: ifne            649
        //   590: ifne            723
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: aload_0        
        //   601: lload_2        
        //   602: lconst_0       
        //   603: lcmp           
        //   604: ifle            653
        //   607: iload           15
        //   609: ifne            653
        //   612: goto            619
        //   615: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   618: athrow         
        //   619: lload           11
        //   621: iconst_1       
        //   622: anewarray       Ljava/lang/Object;
        //   625: dup_x2         
        //   626: dup_x2         
        //   627: pop            
        //   628: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   631: iconst_0       
        //   632: swap           
        //   633: aastore        
        //   634: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_p:([Ljava/lang/Object;)D
        //   637: aload_0        
        //   638: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_A:D
        //   641: dcmpl          
        //   642: goto            649
        //   645: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   648: athrow         
        //   649: ifle            738
        //   652: aload_0        
        //   653: new             Ljava/lang/StringBuilder;
        //   656: dup            
        //   657: invokespecial   java/lang/StringBuilder.<init>:()V
        //   660: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimF.b:[Ljava/lang/String;
        //   663: iconst_1       
        //   664: aaload         
        //   665: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   668: fload           16
        //   670: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   673: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimF.b:[Ljava/lang/String;
        //   676: iconst_0       
        //   677: aaload         
        //   678: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   681: fload           17
        //   683: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   686: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   689: lload           5
        //   691: iconst_2       
        //   692: anewarray       Ljava/lang/Object;
        //   695: dup_x2         
        //   696: dup_x2         
        //   697: pop            
        //   698: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   701: iconst_1       
        //   702: swap           
        //   703: aastore        
        //   704: dup_x1         
        //   705: swap           
        //   706: iconst_0       
        //   707: swap           
        //   708: aastore        
        //   709: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_s:([Ljava/lang/Object;)V
        //   712: lload_2        
        //   713: lconst_0       
        //   714: lcmp           
        //   715: ifle            731
        //   718: iload           15
        //   720: ifeq            738
        //   723: aload_0        
        //   724: iconst_0       
        //   725: anewarray       Ljava/lang/Object;
        //   728: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimF.Vulcan_f:([Ljava/lang/Object;)V
        //   731: goto            738
        //   734: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   737: athrow         
        //   738: return         
        //    StackMapTable: 00 3D FF 00 5D 00 0A 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 5D 07 00 18 43 01 43 07 00 02 FF 00 75 00 0F 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 00 01 07 00 18 03 41 07 00 6D FF 00 01 00 0F 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 00 02 07 00 6D 01 4B 07 00 18 03 40 07 00 18 03 41 07 00 6D FF 00 2D 00 11 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 00 01 07 00 18 03 00 41 07 00 4E FF 00 00 00 11 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 00 02 07 00 4E 01 FF 00 36 00 12 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 4E 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 4E 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 4E 07 00 18 03 56 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 13 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 02 02 02 03 07 00 6D 07 00 6F 07 00 4E 01 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 45 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     137    140    144    Ljava/lang/RuntimeException;
        //  247    263    266    270    Ljava/lang/RuntimeException;
        //  272    283    286    290    Ljava/lang/RuntimeException;
        //  277    291    291    295    Ljava/lang/RuntimeException;
        //  324    340    343    347    Ljava/lang/RuntimeException;
        //  385    403    406    410    Ljava/lang/RuntimeException;
        //  400    415    418    422    Ljava/lang/RuntimeException;
        //  422    436    439    443    Ljava/lang/RuntimeException;
        //  433    451    454    458    Ljava/lang/RuntimeException;
        //  458    472    475    479    Ljava/lang/RuntimeException;
        //  469    483    486    490    Ljava/lang/RuntimeException;
        //  490    504    507    511    Ljava/lang/RuntimeException;
        //  501    531    534    538    Ljava/lang/RuntimeException;
        //  538    546    549    553    Ljava/lang/RuntimeException;
        //  560    576    579    583    Ljava/lang/RuntimeException;
        //  585    593    596    600    Ljava/lang/RuntimeException;
        //  590    612    615    619    Ljava/lang/RuntimeException;
        //  600    642    645    649    Ljava/lang/RuntimeException;
        //  653    731    734    738    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
        final int length = (s = "\u0014a\tcG;:]q\u000fg\u000e\tP`\u0000{R\u0003\u000bC8").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 61);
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
                                case 0 -> 9;
                                case 1 -> 56;
                                case 2 -> 81;
                                case 3 -> 50;
                                case 4 -> 14;
                                case 5 -> 103;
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
