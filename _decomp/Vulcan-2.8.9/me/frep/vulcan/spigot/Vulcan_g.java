// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.function.Function;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vulcan_g
{
    private final Vulcan_eR Vulcan_Y;
    private static int Vulcan_h;
    private static final long a;
    
    public boolean Vulcan_w(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_D vulcan_D = (Vulcan_D)array[1];
        final long n = Vulcan_g.a ^ longValue;
        int vulcan_g = Vulcan_g();
        boolean booleanValue;
        try {
            booleanValue = vulcan_D.Vulcan_h().apply(this.Vulcan_Y);
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_D(++vulcan_g);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return booleanValue;
    }
    
    public boolean Vulcan_s(final Object[] p0) {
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
        //    14: checkcast       [Lme/frep/vulcan/spigot/Vulcan_D;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_g.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          8956519042180
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_g.Vulcan_g:()I
        //    37: aload_2        
        //    38: astore          9
        //    40: aload           9
        //    42: arraylength    
        //    43: istore          10
        //    45: istore          7
        //    47: iconst_0       
        //    48: istore          11
        //    50: iload           11
        //    52: iload           10
        //    54: if_icmpge       156
        //    57: aload           9
        //    59: iload           11
        //    61: aaload         
        //    62: astore          12
        //    64: iload           7
        //    66: lload_3        
        //    67: lconst_0       
        //    68: lcmp           
        //    69: iflt            134
        //    72: ifne            132
        //    75: aload_0        
        //    76: lload           5
        //    78: aload           12
        //    80: iconst_2       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x1         
        //    85: swap           
        //    86: iconst_1       
        //    87: swap           
        //    88: aastore        
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_w:([Ljava/lang/Object;)Z
        //   101: iload           7
        //   103: ifne            157
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_g.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: ifeq            129
        //   116: goto            123
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_g.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: iconst_1       
        //   124: ireturn        
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_g.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: iinc            11, 1
        //   132: iload           7
        //   134: ifeq            50
        //   137: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   140: istore          8
        //   142: iinc            8, 1
        //   145: iload           8
        //   147: lload_3        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: iflt            66
        //   153: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   156: iconst_0       
        //   157: ireturn        
        //    StackMapTable: 00 0C FF 00 32 00 0A 07 00 02 07 00 39 07 00 3F 04 04 01 00 07 00 3F 01 01 00 00 FF 00 0F 00 0B 07 00 02 07 00 39 07 00 3F 04 04 01 00 07 00 3F 01 01 07 00 17 00 01 01 6A 07 00 0F 43 01 45 07 00 0F 03 41 07 00 0F 03 02 41 01 FA 00 15 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  64     106    109    113    Ljava/lang/RuntimeException;
        //  75     116    119    123    Ljava/lang/RuntimeException;
        //  113    125    125    129    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0113:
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
    
    public boolean Vulcan_L(final Object[] array) {
        return ((Function)array[0]).apply(this.Vulcan_Y);
    }
    
    public Vulcan_g(final Vulcan_eR vulcan_Y) {
        this.Vulcan_Y = vulcan_Y;
    }
    
    public static void Vulcan_D(final int vulcan_h) {
        Vulcan_g.Vulcan_h = vulcan_h;
    }
    
    public static int Vulcan_g() {
        return Vulcan_g.Vulcan_h;
    }
    
    public static int Vulcan__() {
        final int vulcan_g = Vulcan_g();
        try {
            if (vulcan_g == 0) {
                return 9;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-8435394007269606301L, 8111704120126075603L, MethodHandles.lookup().lookupClass()).a(229817263909476L);
        if (Vulcan_g() != 0) {
            Vulcan_D(18);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
