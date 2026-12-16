// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan__y implements Vulcan__5
{
    static final Vulcan__y Vulcan_a;
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 2;
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D(new Object[] { array[0], new Integer(((Calendar)array[1]).get(2) + 1), new Long((long)array[2] ^ 0x4DE23447804BL) });
    }
    
    public final void Vulcan_D(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: pop            
        //    30: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    33: istore          6
        //    35: iload           6
        //    37: lload_3        
        //    38: lconst_0       
        //    39: lcmp           
        //    40: ifle            47
        //    43: ifne            103
        //    46: iload_2        
        //    47: bipush          10
        //    49: if_icmpge       82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan__y.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: aload           5
        //    61: iload_2        
        //    62: bipush          48
        //    64: iadd           
        //    65: i2c            
        //    66: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //    69: pop            
        //    70: iload           6
        //    72: ifeq            117
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan__y.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: aload           5
        //    84: iload_2        
        //    85: bipush          10
        //    87: idiv           
        //    88: bipush          48
        //    90: iadd           
        //    91: i2c            
        //    92: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //    95: pop            
        //    96: goto            103
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan__y.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           5
        //   105: iload_2        
        //   106: bipush          10
        //   108: irem           
        //   109: bipush          48
        //   111: iadd           
        //   112: i2c            
        //   113: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   116: pop            
        //   117: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  35     52     55     59     Ljava/lang/RuntimeException;
        //  46     75     78     82     Ljava/lang/RuntimeException;
        //  59     96     99     103    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0047:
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
    
    static {
        Vulcan_a = new Vulcan__y();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
