// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'I', complexType = "Motion", description = "Invalid motion.")
public class ElytraI extends AbstractCheck
{
    private static final String b;
    
    public ElytraI(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          73208193498323
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
        //    52: astore          13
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
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    73: aload           13
        //    75: ifnull          103
        //    78: ifeq            508
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            140
        //   111: ifnull          138
        //   114: ifne            508
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload           13
        //   140: ifnull          190
        //   143: ifne            193
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: aload           13
        //   159: ifnull          198
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: ifne            194
        //   193: return         
        //   194: aload_0        
        //   195: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   198: iconst_0       
        //   199: anewarray       Ljava/lang/Object;
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   205: iconst_0       
        //   206: anewarray       Ljava/lang/Object;
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   212: dstore          14
        //   214: ldc2_w          0.1
        //   217: dload           14
        //   219: ldc2_w          0.1
        //   222: drem           
        //   223: drem           
        //   224: dstore          16
        //   226: aload_0        
        //   227: bipush          8
        //   229: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   232: dup            
        //   233: iconst_0       
        //   234: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   237: aastore        
        //   238: dup            
        //   239: iconst_1       
        //   240: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   243: aastore        
        //   244: dup            
        //   245: iconst_2       
        //   246: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   249: aastore        
        //   250: dup            
        //   251: iconst_3       
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   255: aastore        
        //   256: dup            
        //   257: iconst_4       
        //   258: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   261: aastore        
        //   262: dup            
        //   263: iconst_5       
        //   264: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   267: aastore        
        //   268: dup            
        //   269: bipush          6
        //   271: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   274: aastore        
        //   275: dup            
        //   276: bipush          7
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   281: aastore        
        //   282: lload           9
        //   284: iconst_2       
        //   285: anewarray       Ljava/lang/Object;
        //   288: dup_x2         
        //   289: dup_x2         
        //   290: pop            
        //   291: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   294: iconst_1       
        //   295: swap           
        //   296: aastore        
        //   297: dup_x1         
        //   298: swap           
        //   299: iconst_0       
        //   300: swap           
        //   301: aastore        
        //   302: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_H:([Ljava/lang/Object;)Z
        //   305: istore          18
        //   307: dload           16
        //   309: ldc2_w          1.0E-8
        //   312: dcmpg          
        //   313: aload           13
        //   315: lload_3        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: iflt            338
        //   321: ifnull          336
        //   324: ifge            493
        //   327: goto            334
        //   330: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: iload           18
        //   336: aload           13
        //   338: lload_3        
        //   339: lconst_0       
        //   340: lcmp           
        //   341: ifle            372
        //   344: ifnull          370
        //   347: ifne            493
        //   350: goto            357
        //   353: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: dload           14
        //   359: ldc2_w          0.1
        //   362: dcmpl          
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: aload           13
        //   372: ifnull          434
        //   375: ifle            493
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: aload_0        
        //   386: aload           13
        //   388: lload_3        
        //   389: lconst_0       
        //   390: lcmp           
        //   391: iflt            459
        //   394: ifnull          438
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: lload           11
        //   406: iconst_1       
        //   407: anewarray       Ljava/lang/Object;
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   416: iconst_0       
        //   417: swap           
        //   418: aastore        
        //   419: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_p:([Ljava/lang/Object;)D
        //   422: aload_0        
        //   423: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_A:D
        //   426: dcmpl          
        //   427: goto            434
        //   430: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   433: athrow         
        //   434: ifle            508
        //   437: aload_0        
        //   438: new             Ljava/lang/StringBuilder;
        //   441: dup            
        //   442: invokespecial   java/lang/StringBuilder.<init>:()V
        //   445: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.b:Ljava/lang/String;
        //   448: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   451: dload           14
        //   453: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   456: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   459: lload           5
        //   461: iconst_2       
        //   462: anewarray       Ljava/lang/Object;
        //   465: dup_x2         
        //   466: dup_x2         
        //   467: pop            
        //   468: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   471: iconst_1       
        //   472: swap           
        //   473: aastore        
        //   474: dup_x1         
        //   475: swap           
        //   476: iconst_0       
        //   477: swap           
        //   478: aastore        
        //   479: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_s:([Ljava/lang/Object;)V
        //   482: lload_3        
        //   483: lconst_0       
        //   484: lcmp           
        //   485: iflt            501
        //   488: aload           13
        //   490: ifnonnull       508
        //   493: aload_0        
        //   494: iconst_0       
        //   495: anewarray       Ljava/lang/Object;
        //   498: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.Vulcan_f:([Ljava/lang/Object;)V
        //   501: goto            508
        //   504: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   507: athrow         
        //   508: return         
        //    StackMapTable: 00 27 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 49 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 18 03 4B 07 00 18 43 07 00 4D 50 07 00 18 43 01 02 00 43 07 00 4D FF 00 83 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 00 02 01 07 00 3C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 14 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    117    120    124    Ljava/lang/RuntimeException;
        //  114    131    134    138    Ljava/lang/RuntimeException;
        //  138    146    149    153    Ljava/lang/RuntimeException;
        //  143    162    165    169    Ljava/lang/RuntimeException;
        //  153    183    186    190    Ljava/lang/RuntimeException;
        //  307    327    330    334    Ljava/lang/RuntimeException;
        //  336    350    353    357    Ljava/lang/RuntimeException;
        //  347    363    366    370    Ljava/lang/RuntimeException;
        //  370    378    381    385    Ljava/lang/RuntimeException;
        //  375    397    400    404    Ljava/lang/RuntimeException;
        //  385    427    430    434    Ljava/lang/RuntimeException;
        //  438    501    504    508    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0153:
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
        final int n = n2 = (n3 = 53);
        final char[] charArray = "+q\u001fE\u0001FBr".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 122;
                        case 1 -> 33;
                        case 2 -> 70;
                        case 3 -> 4;
                        case 4 -> 85;
                        case 5 -> 43;
                        default -> 45;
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
