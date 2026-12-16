// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'L', complexType = "Direction", description = "Switching directions too quickly.")
public class AimL extends AbstractCheck
{
    private float Vulcan_M;
    private int Vulcan_i;
    private static final String b;
    
    public AimL(final Vulcan_eR vulcan_eR) {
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
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    53: istore          13
        //    55: aload           4
        //    57: lload           9
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifne            137
        //    80: ifeq            554
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifne            141
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: lload           7
        //   105: iconst_3       
        //   106: iconst_2       
        //   107: anewarray       Ljava/lang/Object;
        //   110: dup_x1         
        //   111: swap           
        //   112: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   115: iconst_1       
        //   116: swap           
        //   117: aastore        
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_l:([Ljava/lang/Object;)Z
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifeq            554
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   158: fstore          14
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:([Ljava/lang/Object;)F
        //   178: fstore          15
        //   180: fload           14
        //   182: fload           15
        //   184: fsub           
        //   185: fstore          16
        //   187: fload           16
        //   189: fconst_0       
        //   190: fcmpg          
        //   191: iload           13
        //   193: lload_2        
        //   194: lconst_0       
        //   195: lcmp           
        //   196: ifle            259
        //   199: ifne            257
        //   202: ifge            246
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: aload_0        
        //   213: iload           13
        //   215: lload_2        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: iflt            308
        //   221: ifne            307
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_M:F
        //   234: fconst_0       
        //   235: fcmpl          
        //   236: ifgt            306
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: fload           16
        //   248: fconst_0       
        //   249: fcmpl          
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: iload           13
        //   259: ifne            303
        //   262: ifle            322
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: aload_0        
        //   273: iload           13
        //   275: lload_2        
        //   276: lconst_0       
        //   277: lcmp           
        //   278: iflt            336
        //   281: ifne            330
        //   284: goto            291
        //   287: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_M:F
        //   294: fconst_0       
        //   295: fcmpg          
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: ifge            322
        //   306: aload_0        
        //   307: iconst_0       
        //   308: putfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_i:I
        //   311: iload           13
        //   313: lload_2        
        //   314: lconst_0       
        //   315: lcmp           
        //   316: ifle            343
        //   319: ifeq            339
        //   322: aload_0        
        //   323: goto            330
        //   326: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: dup            
        //   331: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_i:I
        //   334: iconst_1       
        //   335: iadd           
        //   336: putfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_i:I
        //   339: aload_0        
        //   340: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_i:I
        //   343: iload           13
        //   345: lload_2        
        //   346: lconst_0       
        //   347: lcmp           
        //   348: ifle            381
        //   351: ifne            379
        //   354: ifne            398
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: fload           16
        //   366: invokestatic    java/lang/Math.abs:(F)F
        //   369: ldc             5.0
        //   371: fcmpl          
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: iload           13
        //   381: ifne            395
        //   384: ifle            398
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: iconst_1       
        //   395: goto            399
        //   398: iconst_0       
        //   399: istore          17
        //   401: iload           17
        //   403: lload_2        
        //   404: lconst_0       
        //   405: lcmp           
        //   406: ifle            467
        //   409: iload           13
        //   411: ifne            467
        //   414: ifeq            533
        //   417: goto            424
        //   420: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   423: athrow         
        //   424: aload_0        
        //   425: iload           13
        //   427: ifne            549
        //   430: goto            437
        //   433: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   436: athrow         
        //   437: lload           11
        //   439: iconst_1       
        //   440: anewarray       Ljava/lang/Object;
        //   443: dup_x2         
        //   444: dup_x2         
        //   445: pop            
        //   446: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   449: iconst_0       
        //   450: swap           
        //   451: aastore        
        //   452: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_p:([Ljava/lang/Object;)D
        //   455: aload_0        
        //   456: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_A:D
        //   459: dcmpl          
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: lload_2        
        //   468: lconst_0       
        //   469: lcmp           
        //   470: iflt            523
        //   473: ifle            548
        //   476: aload_0        
        //   477: new             Ljava/lang/StringBuilder;
        //   480: dup            
        //   481: invokespecial   java/lang/StringBuilder.<init>:()V
        //   484: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimL.b:Ljava/lang/String;
        //   487: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   490: fload           16
        //   492: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   495: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   498: lload           5
        //   500: iconst_2       
        //   501: anewarray       Ljava/lang/Object;
        //   504: dup_x2         
        //   505: dup_x2         
        //   506: pop            
        //   507: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   510: iconst_1       
        //   511: swap           
        //   512: aastore        
        //   513: dup_x1         
        //   514: swap           
        //   515: iconst_0       
        //   516: swap           
        //   517: aastore        
        //   518: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_s:([Ljava/lang/Object;)V
        //   521: iload           13
        //   523: ifeq            548
        //   526: goto            533
        //   529: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   532: athrow         
        //   533: aload_0        
        //   534: iconst_0       
        //   535: anewarray       Ljava/lang/Object;
        //   538: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_u:([Ljava/lang/Object;)V
        //   541: goto            548
        //   544: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   547: athrow         
        //   548: aload_0        
        //   549: fload           16
        //   551: putfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimL.Vulcan_M:F
        //   554: return         
        //    StackMapTable: 00 36 FF 00 56 00 09 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 00 01 07 00 1C 03 48 07 00 1C 43 07 00 02 5D 07 00 1C 43 01 43 07 00 02 FF 00 42 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 00 01 07 00 1C 03 4E 07 00 1C 43 07 00 02 4A 07 00 1C 03 46 07 00 1C 43 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 00 02 01 01 48 07 00 1C 03 4E 07 00 1C 43 07 00 02 47 07 00 1C 43 01 02 40 07 00 02 FF 00 00 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 00 02 07 00 02 01 0D 43 07 00 1C 43 07 00 02 FF 00 05 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 00 02 07 00 02 01 02 43 01 50 07 00 1C 03 4A 07 00 1C 43 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 00 02 01 01 48 07 00 1C 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 02 02 02 01 00 01 07 00 1C 03 48 07 00 1C 43 07 00 02 59 07 00 1C 43 01 77 01 45 07 00 1C 03 4A 07 00 1C 03 40 07 00 02 FF 00 04 00 09 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     130    133    137    Ljava/lang/RuntimeException;
        //  187    205    208    212    Ljava/lang/RuntimeException;
        //  202    224    227    231    Ljava/lang/RuntimeException;
        //  212    239    242    246    Ljava/lang/RuntimeException;
        //  231    250    253    257    Ljava/lang/RuntimeException;
        //  257    265    268    272    Ljava/lang/RuntimeException;
        //  262    284    287    291    Ljava/lang/RuntimeException;
        //  272    296    299    303    Ljava/lang/RuntimeException;
        //  307    323    326    330    Ljava/lang/RuntimeException;
        //  339    357    360    364    Ljava/lang/RuntimeException;
        //  354    372    375    379    Ljava/lang/RuntimeException;
        //  379    387    390    394    Ljava/lang/RuntimeException;
        //  401    417    420    424    Ljava/lang/RuntimeException;
        //  414    430    433    437    Ljava/lang/RuntimeException;
        //  424    460    463    467    Ljava/lang/RuntimeException;
        //  467    526    529    533    Ljava/lang/RuntimeException;
        //  476    541    544    548    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
        final int n = n2 = (n3 = 52);
        final char[] charArray = "n0.\u0019Rt\u000e~6*P".toCharArray();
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
                        case 0 -> 62;
                        case 1 -> 97;
                        case 2 -> 118;
                        case 3 -> 89;
                        case 4 -> 7;
                        case 5 -> 16;
                        default -> 83;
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
