// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'C', complexType = "Repeated", description = "Repeated yaw values.")
public class AimC extends AbstractCheck
{
    private static final String b;
    
    public AimC(final Vulcan_eR vulcan_eR) {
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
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
        //    77: ifeq            137
        //    80: ifeq            413
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifeq            141
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   127: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_l:([Ljava/lang/Object;)Z
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifeq            413
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   158: fstore          14
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_J:([Ljava/lang/Object;)F
        //   178: fstore          15
        //   180: fload           14
        //   182: ldc             1.25
        //   184: fcmpl          
        //   185: iload           13
        //   187: lload_2        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            220
        //   193: ifeq            218
        //   196: ifle            270
        //   199: goto            206
        //   202: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: fload           15
        //   208: ldc             1.25
        //   210: fcmpl          
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: iload           13
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            253
        //   226: ifeq            251
        //   229: ifle            270
        //   232: goto            239
        //   235: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: fload           14
        //   241: fload           15
        //   243: fcmpl          
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: iload           13
        //   253: ifeq            267
        //   256: ifne            270
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: iconst_1       
        //   267: goto            271
        //   270: iconst_0       
        //   271: istore          16
        //   273: iload           16
        //   275: iload           13
        //   277: ifeq            339
        //   280: ifeq            398
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: aload_0        
        //   291: lload_2        
        //   292: lconst_0       
        //   293: lcmp           
        //   294: ifle            343
        //   297: iload           13
        //   299: ifeq            343
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: lload           11
        //   311: iconst_1       
        //   312: anewarray       Ljava/lang/Object;
        //   315: dup_x2         
        //   316: dup_x2         
        //   317: pop            
        //   318: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_p:([Ljava/lang/Object;)D
        //   327: aload_0        
        //   328: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_A:D
        //   331: dcmpl          
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: ifle            413
        //   342: aload_0        
        //   343: new             Ljava/lang/StringBuilder;
        //   346: dup            
        //   347: invokespecial   java/lang/StringBuilder.<init>:()V
        //   350: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimC.b:Ljava/lang/String;
        //   353: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   356: fload           14
        //   358: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   361: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   364: lload           5
        //   366: iconst_2       
        //   367: anewarray       Ljava/lang/Object;
        //   370: dup_x2         
        //   371: dup_x2         
        //   372: pop            
        //   373: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   376: iconst_1       
        //   377: swap           
        //   378: aastore        
        //   379: dup_x1         
        //   380: swap           
        //   381: iconst_0       
        //   382: swap           
        //   383: aastore        
        //   384: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_s:([Ljava/lang/Object;)V
        //   387: lload_2        
        //   388: lconst_0       
        //   389: lcmp           
        //   390: ifle            406
        //   393: iload           13
        //   395: ifne            413
        //   398: aload_0        
        //   399: iconst_0       
        //   400: anewarray       Ljava/lang/Object;
        //   403: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimC.Vulcan_f:([Ljava/lang/Object;)V
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: return         
        //    StackMapTable: 00 21 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 5D 07 00 18 43 01 43 07 00 02 FF 00 3C 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 02 01 01 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 0E 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 00 01 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 36 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     130    133    137    Ljava/lang/RuntimeException;
        //  180    199    202    206    Ljava/lang/RuntimeException;
        //  196    211    214    218    Ljava/lang/RuntimeException;
        //  218    232    235    239    Ljava/lang/RuntimeException;
        //  229    244    247    251    Ljava/lang/RuntimeException;
        //  251    259    262    266    Ljava/lang/RuntimeException;
        //  273    283    286    290    Ljava/lang/RuntimeException;
        //  280    302    305    309    Ljava/lang/RuntimeException;
        //  290    332    335    339    Ljava/lang/RuntimeException;
        //  343    406    409    413    Ljava/lang/RuntimeException;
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
        final int n = n2 = (n3 = 65);
        final char[] charArray = "\b:Y>v1f\u001bb".toCharArray();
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
                        case 0 -> 45;
                        case 1 -> 30;
                        case 2 -> 116;
                        case 3 -> 11;
                        case 4 -> 86;
                        case 5 -> 41;
                        default -> 70;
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
