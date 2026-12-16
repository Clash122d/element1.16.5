// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'Q', complexType = "GCD Modulo", description = "GCD bypass flaw detected.")
public class AimQ extends AbstractCheck
{
    private static final String[] b;
    
    public AimQ(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          22394429842471
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          61933837691838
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
        //    55: lload           7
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
        //    75: ifeq            103
        //    78: ifeq            670
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_j:([Ljava/lang/Object;)I
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            115
        //   111: ifeq            161
        //   114: iconst_3       
        //   115: if_icmpge       670
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   136: lload           9
        //   138: iconst_1       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x2         
        //   143: dup_x2         
        //   144: pop            
        //   145: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_b:([Ljava/lang/Object;)Z
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: istore          14
        //   163: iload           14
        //   165: ifeq            670
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:([Ljava/lang/Object;)D
        //   186: dstore          15
        //   188: dload           15
        //   190: iload           13
        //   192: ifeq            216
        //   195: ldc2_w          0.01
        //   198: dcmpg          
        //   199: ifge            214
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: dload           15
        //   216: d2f            
        //   217: ldc             0.6
        //   219: fmul           
        //   220: ldc             0.2
        //   222: fadd           
        //   223: fstore          17
        //   225: fload           17
        //   227: fload           17
        //   229: fmul           
        //   230: fload           17
        //   232: fmul           
        //   233: ldc             1.2
        //   235: fmul           
        //   236: fstore          18
        //   238: aload_0        
        //   239: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   242: iconst_0       
        //   243: anewarray       Ljava/lang/Object;
        //   246: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   249: iconst_0       
        //   250: anewarray       Ljava/lang/Object;
        //   253: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   256: fstore          19
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   276: fstore          20
        //   278: fload           19
        //   280: fload           19
        //   282: fload           18
        //   284: frem           
        //   285: fsub           
        //   286: fstore          21
        //   288: fload           20
        //   290: fload           20
        //   292: fload           18
        //   294: frem           
        //   295: fsub           
        //   296: fstore          22
        //   298: fload           19
        //   300: fload           21
        //   302: fsub           
        //   303: invokestatic    java/lang/Math.abs:(F)F
        //   306: fstore          23
        //   308: fload           20
        //   310: fload           22
        //   312: fsub           
        //   313: invokestatic    java/lang/Math.abs:(F)F
        //   316: fstore          24
        //   318: aload_0        
        //   319: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   322: iconst_0       
        //   323: anewarray       Ljava/lang/Object;
        //   326: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   329: iconst_0       
        //   330: anewarray       Ljava/lang/Object;
        //   333: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   336: fstore          25
        //   338: aload_0        
        //   339: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   342: iconst_0       
        //   343: anewarray       Ljava/lang/Object;
        //   346: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   349: iconst_0       
        //   350: anewarray       Ljava/lang/Object;
        //   353: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   356: fstore          26
        //   358: fload           25
        //   360: fload           26
        //   362: fadd           
        //   363: fstore          27
        //   365: aload_0        
        //   366: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   376: iconst_0       
        //   377: anewarray       Ljava/lang/Object;
        //   380: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_k:([Ljava/lang/Object;)D
        //   383: dstore          28
        //   385: fload           23
        //   387: fconst_0       
        //   388: fcmpl          
        //   389: iload           13
        //   391: ifeq            448
        //   394: ifeq            436
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: fload           24
        //   406: fconst_0       
        //   407: fcmpl          
        //   408: iload           13
        //   410: lload_3        
        //   411: lconst_0       
        //   412: lcmp           
        //   413: iflt            450
        //   416: ifeq            448
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: ifne            467
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: fload           27
        //   438: ldc             0.75
        //   440: fcmpl          
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: iload           13
        //   450: ifeq            464
        //   453: ifle            467
        //   456: goto            463
        //   459: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   462: athrow         
        //   463: iconst_1       
        //   464: goto            468
        //   467: iconst_0       
        //   468: istore          30
        //   470: iload           30
        //   472: iload           13
        //   474: lload_3        
        //   475: lconst_0       
        //   476: lcmp           
        //   477: ifle            506
        //   480: ifeq            504
        //   483: ifeq            655
        //   486: goto            493
        //   489: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   492: athrow         
        //   493: dload           28
        //   495: dconst_1       
        //   496: dcmpl          
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: iload           13
        //   506: ifeq            568
        //   509: ifle            655
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: aload_0        
        //   520: lload_3        
        //   521: lconst_0       
        //   522: lcmp           
        //   523: ifle            572
        //   526: iload           13
        //   528: ifeq            572
        //   531: goto            538
        //   534: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: lload           11
        //   540: iconst_1       
        //   541: anewarray       Ljava/lang/Object;
        //   544: dup_x2         
        //   545: dup_x2         
        //   546: pop            
        //   547: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   550: iconst_0       
        //   551: swap           
        //   552: aastore        
        //   553: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_p:([Ljava/lang/Object;)D
        //   556: aload_0        
        //   557: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_A:D
        //   560: dcmpl          
        //   561: goto            568
        //   564: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   567: athrow         
        //   568: ifle            670
        //   571: aload_0        
        //   572: new             Ljava/lang/StringBuilder;
        //   575: dup            
        //   576: invokespecial   java/lang/StringBuilder.<init>:()V
        //   579: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.b:[Ljava/lang/String;
        //   582: iconst_0       
        //   583: aaload         
        //   584: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   587: fload           23
        //   589: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   592: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.b:[Ljava/lang/String;
        //   595: iconst_1       
        //   596: aaload         
        //   597: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   600: fload           24
        //   602: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   605: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.b:[Ljava/lang/String;
        //   608: iconst_2       
        //   609: aaload         
        //   610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   613: fload           27
        //   615: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   618: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   621: lload           5
        //   623: iconst_2       
        //   624: anewarray       Ljava/lang/Object;
        //   627: dup_x2         
        //   628: dup_x2         
        //   629: pop            
        //   630: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   633: iconst_1       
        //   634: swap           
        //   635: aastore        
        //   636: dup_x1         
        //   637: swap           
        //   638: iconst_0       
        //   639: swap           
        //   640: aastore        
        //   641: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_s:([Ljava/lang/Object;)V
        //   644: lload_3        
        //   645: lconst_0       
        //   646: lcmp           
        //   647: iflt            663
        //   650: iload           13
        //   652: ifne            670
        //   655: aload_0        
        //   656: iconst_0       
        //   657: anewarray       Ljava/lang/Object;
        //   660: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.Vulcan_f:([Ljava/lang/Object;)V
        //   663: goto            670
        //   666: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimQ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   669: athrow         
        //   670: return         
        //    StackMapTable: 00 2C FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 01 07 00 18 03 4A 07 00 18 43 01 FF 00 0B 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 02 01 01 45 07 00 18 03 5F 07 00 18 43 01 FF 00 2B 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 00 01 07 00 18 03 40 07 00 18 03 41 03 FF 00 B7 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 02 02 02 02 02 02 02 02 02 02 02 03 00 01 07 00 18 03 51 07 00 18 43 01 45 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 02 02 02 02 02 02 02 02 02 02 02 03 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 02 02 02 02 02 02 02 02 02 02 02 03 01 00 01 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 02 02 02 02 02 02 02 02 02 02 02 03 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 52 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    118    121    125    Ljava/lang/RuntimeException;
        //  114    154    157    161    Ljava/lang/RuntimeException;
        //  188    202    205    209    Ljava/lang/RuntimeException;
        //  195    210    210    214    Ljava/lang/RuntimeException;
        //  385    397    400    404    Ljava/lang/RuntimeException;
        //  394    419    422    426    Ljava/lang/RuntimeException;
        //  404    429    432    436    Ljava/lang/RuntimeException;
        //  426    441    444    448    Ljava/lang/RuntimeException;
        //  448    456    459    463    Ljava/lang/RuntimeException;
        //  470    486    489    493    Ljava/lang/RuntimeException;
        //  483    497    500    504    Ljava/lang/RuntimeException;
        //  504    512    515    519    Ljava/lang/RuntimeException;
        //  509    531    534    538    Ljava/lang/RuntimeException;
        //  519    561    564    568    Ljava/lang/RuntimeException;
        //  572    663    666    670    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0115:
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
        final int length = (s = "\u000b\u000b:dH}|\u0017\u0018(NB~'\u0011R\u001a$TBs^\u001b\f+ES~t\u0011\u000fp\nR\t\"MCrt\u0017\u000ep").length();
        int char1 = 14;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 58);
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
                                case 0 -> 72;
                                case 1 -> 80;
                                case 2 -> 119;
                                case 3 -> 26;
                                case 4 -> 27;
                                case 5 -> 33;
                                default -> 32;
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
