// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'N', complexType = "Small Yaw", experimental = false, description = "Too small yaw change.")
public class AimN extends AbstractCheck
{
    private static final String[] b;
    
    public AimN(final Vulcan_eR vulcan_eR) {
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
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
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
        //    84: ifeq            144
        //    87: ifeq            657
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifeq            148
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   134: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_l:([Ljava/lang/Object;)Z
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifeq            657
        //   147: aload_0        
        //   148: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   165: fstore          16
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   185: fstore          17
        //   187: fload           16
        //   189: f2d            
        //   190: ldc2_w          0.05
        //   193: dcmpg          
        //   194: iload           15
        //   196: lload_2        
        //   197: lconst_0       
        //   198: lcmp           
        //   199: iflt            228
        //   202: ifeq            226
        //   205: ifge            277
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: fload           16
        //   217: fconst_0       
        //   218: fcmpl          
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: iload           15
        //   228: lload_2        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: iflt            260
        //   234: ifeq            258
        //   237: ifle            277
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: fload           17
        //   249: fconst_0       
        //   250: fcmpl          
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: iload           15
        //   260: ifeq            274
        //   263: ifne            277
        //   266: goto            273
        //   269: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   272: athrow         
        //   273: iconst_1       
        //   274: goto            278
        //   277: iconst_0       
        //   278: istore          18
        //   280: aload_0        
        //   281: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   284: iconst_0       
        //   285: anewarray       Ljava/lang/Object;
        //   288: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   291: iconst_0       
        //   292: anewarray       Ljava/lang/Object;
        //   295: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   298: astore          19
        //   300: aload           19
        //   302: iload           15
        //   304: lload_2        
        //   305: lconst_0       
        //   306: lcmp           
        //   307: ifle            327
        //   310: ifeq            325
        //   313: ifnull          343
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: aload           19
        //   325: iload           15
        //   327: ifeq            350
        //   330: instanceof      Lorg/bukkit/entity/Player;
        //   333: ifne            348
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: return         
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: aload           19
        //   350: checkcast       Lorg/bukkit/entity/Player;
        //   353: astore          20
        //   355: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   358: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   361: aload           20
        //   363: iconst_1       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x1         
        //   368: swap           
        //   369: iconst_0       
        //   370: swap           
        //   371: aastore        
        //   372: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   375: astore          21
        //   377: aload           21
        //   379: iload           15
        //   381: lload_2        
        //   382: lconst_0       
        //   383: lcmp           
        //   384: ifle            404
        //   387: ifeq            403
        //   390: ifnonnull       401
        //   393: goto            400
        //   396: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   399: athrow         
        //   400: return         
        //   401: aload           21
        //   403: iconst_0       
        //   404: anewarray       Ljava/lang/Object;
        //   407: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   410: iconst_0       
        //   411: anewarray       Ljava/lang/Object;
        //   414: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   417: ldc2_w          0.03
        //   420: dcmpg          
        //   421: iload           15
        //   423: ifeq            477
        //   426: ifge            437
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: return         
        //   437: aload_0        
        //   438: iconst_2       
        //   439: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   442: dup            
        //   443: iconst_0       
        //   444: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   447: aastore        
        //   448: dup            
        //   449: iconst_1       
        //   450: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   453: aastore        
        //   454: lload           11
        //   456: iconst_2       
        //   457: anewarray       Ljava/lang/Object;
        //   460: dup_x2         
        //   461: dup_x2         
        //   462: pop            
        //   463: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   466: iconst_1       
        //   467: swap           
        //   468: aastore        
        //   469: dup_x1         
        //   470: swap           
        //   471: iconst_0       
        //   472: swap           
        //   473: aastore        
        //   474: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_H:([Ljava/lang/Object;)Z
        //   477: istore          22
        //   479: iload           18
        //   481: iload           15
        //   483: lload_2        
        //   484: lconst_0       
        //   485: lcmp           
        //   486: ifle            506
        //   489: ifeq            504
        //   492: ifeq            642
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: iload           22
        //   504: iload           15
        //   506: ifeq            568
        //   509: ifne            642
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: aload_0        
        //   520: lload_2        
        //   521: lconst_0       
        //   522: lcmp           
        //   523: iflt            572
        //   526: iload           15
        //   528: ifeq            572
        //   531: goto            538
        //   534: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: lload           13
        //   540: iconst_1       
        //   541: anewarray       Ljava/lang/Object;
        //   544: dup_x2         
        //   545: dup_x2         
        //   546: pop            
        //   547: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   550: iconst_0       
        //   551: swap           
        //   552: aastore        
        //   553: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_p:([Ljava/lang/Object;)D
        //   556: aload_0        
        //   557: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_A:D
        //   560: dcmpl          
        //   561: goto            568
        //   564: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   567: athrow         
        //   568: ifle            657
        //   571: aload_0        
        //   572: new             Ljava/lang/StringBuilder;
        //   575: dup            
        //   576: invokespecial   java/lang/StringBuilder.<init>:()V
        //   579: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimN.b:[Ljava/lang/String;
        //   582: iconst_1       
        //   583: aaload         
        //   584: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   587: fload           16
        //   589: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   592: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimN.b:[Ljava/lang/String;
        //   595: iconst_0       
        //   596: aaload         
        //   597: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   600: fload           17
        //   602: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   605: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   608: lload           5
        //   610: iconst_2       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x2         
        //   615: dup_x2         
        //   616: pop            
        //   617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   620: iconst_1       
        //   621: swap           
        //   622: aastore        
        //   623: dup_x1         
        //   624: swap           
        //   625: iconst_0       
        //   626: swap           
        //   627: aastore        
        //   628: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_s:([Ljava/lang/Object;)V
        //   631: lload_2        
        //   632: lconst_0       
        //   633: lcmp           
        //   634: ifle            650
        //   637: iload           15
        //   639: ifne            657
        //   642: aload_0        
        //   643: iconst_0       
        //   644: anewarray       Ljava/lang/Object;
        //   647: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimN.Vulcan_f:([Ljava/lang/Object;)V
        //   650: goto            657
        //   653: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   656: athrow         
        //   657: return         
        //    StackMapTable: 00 37 FF 00 5D 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 5D 07 00 1A 43 01 43 07 00 02 FF 00 3E 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 00 01 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 00 02 01 01 4E 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 28 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 00 01 07 00 1A 03 41 07 00 6B FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 00 02 07 00 6B 01 4B 07 00 1A 03 40 07 00 1A 03 41 07 00 6B FF 00 2D 00 10 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 07 00 6D 07 00 50 00 01 07 00 1A 03 00 41 07 00 50 FF 00 00 00 10 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 07 00 6D 07 00 50 00 02 07 00 50 01 5B 07 00 1A 03 00 67 01 FF 00 14 00 11 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 07 00 6D 07 00 50 01 00 01 07 00 1A 03 41 01 FF 00 01 00 11 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 07 00 6B 07 00 6D 07 00 50 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     137    140    144    Ljava/lang/RuntimeException;
        //  187    208    211    215    Ljava/lang/RuntimeException;
        //  205    219    222    226    Ljava/lang/RuntimeException;
        //  226    240    243    247    Ljava/lang/RuntimeException;
        //  237    251    254    258    Ljava/lang/RuntimeException;
        //  258    266    269    273    Ljava/lang/RuntimeException;
        //  300    316    319    323    Ljava/lang/RuntimeException;
        //  325    336    339    343    Ljava/lang/RuntimeException;
        //  330    344    344    348    Ljava/lang/RuntimeException;
        //  377    393    396    400    Ljava/lang/RuntimeException;
        //  403    429    432    436    Ljava/lang/RuntimeException;
        //  479    495    498    502    Ljava/lang/RuntimeException;
        //  504    512    515    519    Ljava/lang/RuntimeException;
        //  509    531    534    538    Ljava/lang/RuntimeException;
        //  519    561    564    568    Ljava/lang/RuntimeException;
        //  572    650    653    657    Ljava/lang/RuntimeException;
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
        final int length = (s = "@\u000e\t0sOy\t\u001e\u000f4:\t\u0004\u000f\u0000(fwH\u0017W").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 16);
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
                                case 0 -> 112;
                                case 1 -> 122;
                                case 2 -> 124;
                                case 3 -> 76;
                                case 4 -> 23;
                                case 5 -> 62;
                                default -> 57;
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
