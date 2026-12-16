// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan_es implements Vulcan__5
{
    private final int Vulcan_T;
    
    Vulcan_es(final int vulcan_T) {
        this.Vulcan_T = vulcan_T;
    }
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 4;
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D(new Object[] { array[0], new Integer(((Calendar)array[1]).get(this.Vulcan_T)), new Long((long)array[2] ^ 0x4DE23447804BL) });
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
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Long;
        //    24: invokevirtual   java/lang/Long.longValue:()J
        //    27: lstore          4
        //    29: pop            
        //    30: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    33: istore          6
        //    35: iload_3        
        //    36: bipush          10
        //    38: lload           4
        //    40: lconst_0       
        //    41: lcmp           
        //    42: ifle            92
        //    45: iload           6
        //    47: ifne            92
        //    50: if_icmpge       82
        //    53: goto            60
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_es.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    59: athrow         
        //    60: aload_2        
        //    61: iload_3        
        //    62: bipush          48
        //    64: iadd           
        //    65: i2c            
        //    66: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //    69: pop            
        //    70: iload           6
        //    72: ifeq            149
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_es.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: iload_3        
        //    83: bipush          100
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_es.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: if_icmpge       133
        //    95: aload_2        
        //    96: iload_3        
        //    97: bipush          10
        //    99: idiv           
        //   100: bipush          48
        //   102: iadd           
        //   103: i2c            
        //   104: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   107: pop            
        //   108: aload_2        
        //   109: iload_3        
        //   110: bipush          10
        //   112: irem           
        //   113: bipush          48
        //   115: iadd           
        //   116: i2c            
        //   117: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   120: pop            
        //   121: iload           6
        //   123: ifeq            149
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_es.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_2        
        //   134: iload_3        
        //   135: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   138: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   141: pop            
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_es.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  35     53     56     60     Ljava/lang/RuntimeException;
        //  50     75     78     82     Ljava/lang/RuntimeException;
        //  60     85     88     92     Ljava/lang/RuntimeException;
        //  92     126    129    133    Ljava/lang/RuntimeException;
        //  95     142    145    149    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0060:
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
