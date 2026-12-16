// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

final class Vulcan_Qg extends Vulcan_QN
{
    private final char Vulcan_J;
    
    Vulcan_Qg(final char vulcan_J) {
        this.Vulcan_J = vulcan_J;
    }
    
    public int Vulcan_K(final Object[] p0) {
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
        //    10: lstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       [C
        //    18: astore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          6
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore          7
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Ljava/lang/Integer;
        //    47: invokevirtual   java/lang/Integer.intValue:()I
        //    50: istore_2       
        //    51: pop            
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    55: istore          8
        //    57: aload_0        
        //    58: getfield        ac/vulcan/anticheat/Vulcan_Qg.Vulcan_J:C
        //    61: iload           8
        //    63: lload           4
        //    65: lconst_0       
        //    66: lcmp           
        //    67: ifle            77
        //    70: ifeq            95
        //    73: aload_3        
        //    74: iload           6
        //    76: caload         
        //    77: if_icmpne       98
        //    80: goto            87
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_Qg.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: iconst_1       
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_Qg.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: goto            99
        //    98: iconst_0       
        //    99: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  57     80     83     87     Ljava/lang/RuntimeException;
        //  73     88     91     95     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0077:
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
}
