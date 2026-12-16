// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'D', complexType = "Straight", experimental = false, description = "Invalid pitch change.")
public class AimD extends AbstractCheck
{
    private static final String[] b;
    
    public AimD(final Vulcan_eR vulcan_eR) {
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
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
        //    52: istore          13
        //    54: aload_2        
        //    55: lload           9
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifeq            135
        //    78: ifeq            661
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iload           13
        //    91: ifeq            139
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: lload           7
        //   103: iconst_3       
        //   104: iconst_2       
        //   105: anewarray       Ljava/lang/Object;
        //   108: dup_x1         
        //   109: swap           
        //   110: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   113: iconst_1       
        //   114: swap           
        //   115: aastore        
        //   116: dup_x2         
        //   117: dup_x2         
        //   118: pop            
        //   119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   122: iconst_0       
        //   123: swap           
        //   124: aastore        
        //   125: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_l:([Ljava/lang/Object;)Z
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: ifeq            661
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   156: fstore          14
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   176: fstore          15
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   196: fstore          16
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   202: iconst_0       
        //   203: anewarray       Ljava/lang/Object;
        //   206: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   209: iconst_0       
        //   210: anewarray       Ljava/lang/Object;
        //   213: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_k:([Ljava/lang/Object;)D
        //   216: dstore          17
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   236: astore          19
        //   238: aload           19
        //   240: iload           13
        //   242: lload_3        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: iflt            265
        //   248: ifeq            263
        //   251: ifnull          281
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload           19
        //   263: iload           13
        //   265: ifeq            288
        //   268: instanceof      Lorg/bukkit/entity/Player;
        //   271: ifne            286
        //   274: goto            281
        //   277: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: return         
        //   282: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: aload           19
        //   288: checkcast       Lorg/bukkit/entity/Player;
        //   291: astore          20
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   296: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   299: aload           20
        //   301: iconst_1       
        //   302: anewarray       Ljava/lang/Object;
        //   305: dup_x1         
        //   306: swap           
        //   307: iconst_0       
        //   308: swap           
        //   309: aastore        
        //   310: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   313: astore          21
        //   315: lload_3        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: ifle            331
        //   321: aload           21
        //   323: ifnonnull       331
        //   326: return         
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: fload           15
        //   333: ldc             2.75
        //   335: fcmpl          
        //   336: iload           13
        //   338: lload_3        
        //   339: lconst_0       
        //   340: lcmp           
        //   341: ifle            370
        //   344: ifeq            368
        //   347: ifle            503
        //   350: goto            357
        //   353: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: fload           16
        //   359: fconst_0       
        //   360: fcmpl          
        //   361: goto            368
        //   364: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   367: athrow         
        //   368: iload           13
        //   370: lload_3        
        //   371: lconst_0       
        //   372: lcmp           
        //   373: ifle            406
        //   376: ifeq            404
        //   379: ifne            503
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: fload           14
        //   391: invokestatic    java/lang/Math.abs:(F)F
        //   394: ldc             65.0
        //   396: fcmpg          
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: iload           13
        //   406: lload_3        
        //   407: lconst_0       
        //   408: lcmp           
        //   409: iflt            438
        //   412: ifeq            436
        //   415: ifge            503
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: dload           17
        //   427: dconst_1       
        //   428: dcmpl          
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: iload           13
        //   438: lload_3        
        //   439: lconst_0       
        //   440: lcmp           
        //   441: ifle            486
        //   444: ifeq            484
        //   447: ifle            503
        //   450: goto            457
        //   453: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: aload           21
        //   459: iconst_0       
        //   460: anewarray       Ljava/lang/Object;
        //   463: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   466: iconst_0       
        //   467: anewarray       Ljava/lang/Object;
        //   470: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   473: ldc2_w          0.03
        //   476: dcmpl          
        //   477: goto            484
        //   480: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   483: athrow         
        //   484: iload           13
        //   486: ifeq            500
        //   489: ifle            503
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   498: athrow         
        //   499: iconst_1       
        //   500: goto            504
        //   503: iconst_0       
        //   504: istore          22
        //   506: iload           22
        //   508: iload           13
        //   510: ifeq            572
        //   513: ifeq            646
        //   516: goto            523
        //   519: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   522: athrow         
        //   523: aload_0        
        //   524: lload_3        
        //   525: lconst_0       
        //   526: lcmp           
        //   527: iflt            576
        //   530: iload           13
        //   532: ifeq            576
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: lload           11
        //   544: iconst_1       
        //   545: anewarray       Ljava/lang/Object;
        //   548: dup_x2         
        //   549: dup_x2         
        //   550: pop            
        //   551: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   554: iconst_0       
        //   555: swap           
        //   556: aastore        
        //   557: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_p:([Ljava/lang/Object;)D
        //   560: aload_0        
        //   561: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_A:D
        //   564: dcmpl          
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: ifle            661
        //   575: aload_0        
        //   576: new             Ljava/lang/StringBuilder;
        //   579: dup            
        //   580: invokespecial   java/lang/StringBuilder.<init>:()V
        //   583: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimD.b:[Ljava/lang/String;
        //   586: iconst_0       
        //   587: aaload         
        //   588: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   591: fload           15
        //   593: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   596: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimD.b:[Ljava/lang/String;
        //   599: iconst_1       
        //   600: aaload         
        //   601: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   604: fload           16
        //   606: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   609: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   612: lload           5
        //   614: iconst_2       
        //   615: anewarray       Ljava/lang/Object;
        //   618: dup_x2         
        //   619: dup_x2         
        //   620: pop            
        //   621: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   624: iconst_1       
        //   625: swap           
        //   626: aastore        
        //   627: dup_x1         
        //   628: swap           
        //   629: iconst_0       
        //   630: swap           
        //   631: aastore        
        //   632: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_s:([Ljava/lang/Object;)V
        //   635: lload_3        
        //   636: lconst_0       
        //   637: lcmp           
        //   638: iflt            654
        //   641: iload           13
        //   643: ifne            661
        //   646: aload_0        
        //   647: iconst_0       
        //   648: anewarray       Ljava/lang/Object;
        //   651: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimD.Vulcan_f:([Ljava/lang/Object;)V
        //   654: goto            661
        //   657: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   660: athrow         
        //   661: return         
        //    StackMapTable: 00 36 FF 00 54 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 5D 07 00 1A 43 01 43 07 00 02 FF 00 75 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 00 01 07 00 1A 03 41 07 00 6E FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 00 02 07 00 6E 01 4B 07 00 1A 03 40 07 00 1A 03 41 07 00 6E FF 00 26 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 00 01 07 00 1A 03 55 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 00 02 01 01 4E 07 00 1A 03 4A 07 00 1A 43 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 00 02 01 01 4E 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 00 02 01 01 4E 07 00 1A 03 56 07 00 1A 43 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 0E 00 11 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 07 00 6E 07 00 70 07 00 4E 01 00 01 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     128    131    135    Ljava/lang/RuntimeException;
        //  238    254    257    261    Ljava/lang/RuntimeException;
        //  263    274    277    281    Ljava/lang/RuntimeException;
        //  268    282    282    286    Ljava/lang/RuntimeException;
        //  315    327    327    331    Ljava/lang/RuntimeException;
        //  331    350    353    357    Ljava/lang/RuntimeException;
        //  347    361    364    368    Ljava/lang/RuntimeException;
        //  368    382    385    389    Ljava/lang/RuntimeException;
        //  379    397    400    404    Ljava/lang/RuntimeException;
        //  404    418    421    425    Ljava/lang/RuntimeException;
        //  415    429    432    436    Ljava/lang/RuntimeException;
        //  436    450    453    457    Ljava/lang/RuntimeException;
        //  447    477    480    484    Ljava/lang/RuntimeException;
        //  484    492    495    499    Ljava/lang/RuntimeException;
        //  506    516    519    523    Ljava/lang/RuntimeException;
        //  513    535    538    542    Ljava/lang/RuntimeException;
        //  523    565    568    572    Ljava/lang/RuntimeException;
        //  576    654    657    661    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0088:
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
        final int length = (s = "\u000f\u0019b\u001do\u001di\u001cA\fK\u0018k\u0005z%X\u0002\bm\u00013").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 110);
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
                                case 0 -> 5;
                                case 1 -> 18;
                                case 2 -> 96;
                                case 3 -> 7;
                                case 4 -> 96;
                                case 5 -> 42;
                                default -> 102;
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
