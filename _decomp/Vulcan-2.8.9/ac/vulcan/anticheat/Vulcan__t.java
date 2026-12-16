// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan__t
{
    private static final int Vulcan_Y = 0;
    private static final int Vulcan_T = 1;
    private static final int Vulcan_A = 2;
    private static final int Vulcan_V = 3;
    private static final int Vulcan_B = 10;
    private static final int Vulcan_I = 11;
    private int Vulcan_D;
    private int Vulcan_F;
    private long Vulcan_n;
    private long Vulcan_q;
    private static final long a;
    private static final String[] b;
    
    public Vulcan__t() {
        this.Vulcan_D = 0;
        this.Vulcan_F = 10;
        this.Vulcan_n = -1L;
        this.Vulcan_q = -1L;
    }
    
    public void Vulcan_M(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Vulcan__t vulcan__t = null;
        boolean vulcan_D = false;
        Label_0118: {
            Label_0082: {
                int n3 = 0;
                Label_0060: {
                    Label_0043: {
                        int n2;
                        try {
                            n2 = (n3 = this.Vulcan_D);
                            if (!vulcan_p) {
                                break Label_0082;
                            }
                            final int n4 = 2;
                            if (n2 == n4) {
                                break Label_0043;
                            }
                            break Label_0060;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            final int n4 = 2;
                            if (n2 == n4) {
                                throw new IllegalStateException(Vulcan__t.b[5]);
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        vulcan__t = this;
                        vulcan_D = vulcan_p;
                        if (n < 0L) {
                            break Label_0118;
                        }
                        if (!vulcan_D) {
                            break Label_0118;
                        }
                        n3 = this.Vulcan_D;
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n3 != 0) {
                        throw new IllegalStateException(Vulcan__t.b[8]);
                    }
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            this.Vulcan_q = -1L;
            this.Vulcan_n = System.currentTimeMillis();
            vulcan__t = this;
        }
        vulcan__t.Vulcan_D = (vulcan_D ? 1 : 0);
    }
    
    public void Vulcan_r(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       ac/vulcan/anticheat/Vulcan__t.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //    27: iconst_1       
        //    28: iload           4
        //    30: ifne            116
        //    33: if_icmpeq       93
        //    36: goto            43
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    42: athrow         
        //    43: aload_0        
        //    44: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //    47: iconst_3       
        //    48: lload_2        
        //    49: lconst_0       
        //    50: lcmp           
        //    51: ifle            116
        //    54: iload           4
        //    56: ifne            116
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    65: athrow         
        //    66: if_icmpeq       93
        //    69: goto            76
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    75: athrow         
        //    76: new             Ljava/lang/IllegalStateException;
        //    79: dup            
        //    80: getstatic       ac/vulcan/anticheat/Vulcan__t.b:[Ljava/lang/String;
        //    83: iconst_0       
        //    84: aaload         
        //    85: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    88: athrow         
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    92: athrow         
        //    93: aload_0        
        //    94: iload           4
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            135
        //   102: ifne            134
        //   105: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //   108: iconst_1       
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   115: athrow         
        //   116: if_icmpne       133
        //   119: aload_0        
        //   120: invokestatic    java/lang/System.currentTimeMillis:()J
        //   123: putfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_q:J
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   132: athrow         
        //   133: aload_0        
        //   134: iconst_2       
        //   135: putfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //   138: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  23     36     39     43     Ljava/lang/IllegalStateException;
        //  33     59     62     66     Ljava/lang/IllegalStateException;
        //  43     69     72     76     Ljava/lang/IllegalStateException;
        //  66     89     89     93     Ljava/lang/IllegalStateException;
        //  93     109    112    116    Ljava/lang/IllegalStateException;
        //  116    126    129    133    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    public void Vulcan_p(final Object[] array) {
        this.Vulcan_D = 0;
        this.Vulcan_F = 10;
        this.Vulcan_n = -1L;
        this.Vulcan_q = -1L;
    }
    
    public void Vulcan_w(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Vulcan__t vulcan__t = null;
        Label_0068: {
            Label_0043: {
                try {
                    vulcan__t = this;
                    if (!vulcan_p) {
                        break Label_0068;
                    }
                    final int n2 = this.Vulcan_D;
                    final int n3 = 1;
                    if (n2 != n3) {
                        break Label_0043;
                    }
                    break Label_0043;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = this.Vulcan_D;
                    final int n3 = 1;
                    if (n2 != n3) {
                        throw new IllegalStateException(Vulcan__t.b[2]);
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            this.Vulcan_q = System.currentTimeMillis();
            vulcan__t = this;
        }
        vulcan__t.Vulcan_F = 11;
    }
    
    public void Vulcan_E(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Vulcan__t vulcan__t = null;
        Label_0070: {
            Label_0044: {
                try {
                    vulcan__t = this;
                    if (vulcan_i) {
                        break Label_0070;
                    }
                    final int n2 = this.Vulcan_F;
                    final int n3 = 11;
                    if (n2 != n3) {
                        break Label_0044;
                    }
                    break Label_0044;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = this.Vulcan_F;
                    final int n3 = 11;
                    if (n2 != n3) {
                        throw new IllegalStateException(Vulcan__t.b[7]);
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            this.Vulcan_q = -1L;
            vulcan__t = this;
        }
        vulcan__t.Vulcan_F = 10;
    }
    
    public void Vulcan_W(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Vulcan__t vulcan__t = null;
        Label_0069: {
            Label_0043: {
                try {
                    vulcan__t = this;
                    if (!vulcan_p) {
                        break Label_0069;
                    }
                    final int n2 = this.Vulcan_D;
                    final int n3 = 1;
                    if (n2 != n3) {
                        break Label_0043;
                    }
                    break Label_0043;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = this.Vulcan_D;
                    final int n3 = 1;
                    if (n2 != n3) {
                        throw new IllegalStateException(Vulcan__t.b[9]);
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            this.Vulcan_q = System.currentTimeMillis();
            vulcan__t = this;
        }
        vulcan__t.Vulcan_D = 3;
    }
    
    public void Vulcan_t(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Vulcan__t vulcan__t = null;
        Label_0085: {
            Label_0043: {
                try {
                    vulcan__t = this;
                    if (!vulcan_p) {
                        break Label_0085;
                    }
                    final int n2 = this.Vulcan_D;
                    final int n3 = 3;
                    if (n2 != n3) {
                        break Label_0043;
                    }
                    break Label_0043;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = this.Vulcan_D;
                    final int n3 = 3;
                    if (n2 != n3) {
                        throw new IllegalStateException(Vulcan__t.b[4]);
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            this.Vulcan_n += System.currentTimeMillis() - this.Vulcan_q;
            this.Vulcan_q = -1L;
            vulcan__t = this;
        }
        vulcan__t.Vulcan_D = 1;
    }
    
    public long Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Integer;
        //    18: invokevirtual   java/lang/Integer.intValue:()I
        //    21: istore_2       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore_3       
        //    32: pop            
        //    33: iload           4
        //    35: i2l            
        //    36: bipush          56
        //    38: lshl           
        //    39: iload_2        
        //    40: i2l            
        //    41: bipush          32
        //    43: lshl           
        //    44: bipush          8
        //    46: lushr          
        //    47: lor            
        //    48: iload_3        
        //    49: i2l            
        //    50: bipush          40
        //    52: lshl           
        //    53: bipush          40
        //    55: lushr          
        //    56: lor            
        //    57: getstatic       ac/vulcan/anticheat/Vulcan__t.a:J
        //    60: lxor           
        //    61: lstore          5
        //    63: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    66: istore          7
        //    68: aload_0        
        //    69: iload           7
        //    71: ifne            128
        //    74: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //    77: iconst_2       
        //    78: if_icmpeq       120
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //    92: iload           7
        //    94: iload           4
        //    96: iflt            143
        //    99: ifne            141
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   108: athrow         
        //   109: iconst_3       
        //   110: if_icmpne       137
        //   113: goto            120
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   119: athrow         
        //   120: aload_0        
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   127: athrow         
        //   128: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_q:J
        //   131: aload_0        
        //   132: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_n:J
        //   135: lsub           
        //   136: lreturn        
        //   137: aload_0        
        //   138: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //   141: iload           7
        //   143: iload_2        
        //   144: iflt            171
        //   147: ifne            170
        //   150: ifne            166
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   159: athrow         
        //   160: lconst_0       
        //   161: lreturn        
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   165: athrow         
        //   166: aload_0        
        //   167: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_D:I
        //   170: iconst_1       
        //   171: if_icmpne       187
        //   174: invokestatic    java/lang/System.currentTimeMillis:()J
        //   177: aload_0        
        //   178: getfield        ac/vulcan/anticheat/Vulcan__t.Vulcan_n:J
        //   181: lsub           
        //   182: lreturn        
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan__t.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   186: athrow         
        //   187: new             Ljava/lang/RuntimeException;
        //   190: dup            
        //   191: getstatic       ac/vulcan/anticheat/Vulcan__t.b:[Ljava/lang/String;
        //   194: iconst_3       
        //   195: aaload         
        //   196: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;)V
        //   199: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  68     81     84     88     Ljava/lang/IllegalStateException;
        //  74     102    105    109    Ljava/lang/IllegalStateException;
        //  88     113    116    120    Ljava/lang/IllegalStateException;
        //  109    121    124    128    Ljava/lang/IllegalStateException;
        //  141    153    156    160    Ljava/lang/IllegalStateException;
        //  150    162    162    166    Ljava/lang/IllegalStateException;
        //  170    183    183    187    Ljava/lang/IllegalStateException;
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
    
    public long Vulcan_R(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Label_0044: {
            try {
                final Vulcan__t vulcan__t = this;
                if (vulcan_i) {
                    return vulcan__t.Vulcan_q - this.Vulcan_n;
                }
                final int n2 = this.Vulcan_F;
                final int n3 = 11;
                if (n2 != n3) {
                    break Label_0044;
                }
                break Label_0044;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final int n2 = this.Vulcan_F;
                final int n3 = 11;
                if (n2 != n3) {
                    throw new IllegalStateException(Vulcan__t.b[1]);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final Vulcan__t vulcan__t = this;
        return vulcan__t.Vulcan_q - this.Vulcan_n;
    }
    
    public long Vulcan_d(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Label_0042: {
            try {
                final Vulcan__t vulcan__t = this;
                if (vulcan_i) {
                    return vulcan__t.Vulcan_n;
                }
                final int n2 = this.Vulcan_D;
                if (n2 == 0) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final int n2 = this.Vulcan_D;
                if (n2 == 0) {
                    throw new IllegalStateException(Vulcan__t.b[6]);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final Vulcan__t vulcan__t = this;
        return vulcan__t.Vulcan_n;
    }
    
    public String toString() {
        final long n = Vulcan__t.a ^ 0x21620E5F044EL;
        final long n2 = n ^ 0x2644CC8BE537L;
        return Vulcan_QU.Vulcan_f(new Object[] { new Long(this.Vulcan_L(new Object[] { new Integer((byte)(n2 >>> 56)), new Integer((int)(n2 << 8 >>> 32)), new Integer((int)(n2 << 40 >>> 40)) })), new Long(n ^ 0xA8AC61ED21AL) });
    }
    
    public String Vulcan_i(final Object[] array) {
        final long n = Vulcan__t.a ^ (long)array[0];
        return Vulcan_QU.Vulcan_f(new Object[] { new Long(this.Vulcan_R(new Object[] { new Long(n ^ 0x2668A4264BA4L) })), new Long(n ^ 0x3CC5678F3315L) });
    }
    
    static {
        a = Vulcan_a.a(1949277414930297315L, 75070418915879286L, null).a(196500378037625L);
        final String[] b2 = new String[10];
        int n = 0;
        final String s;
        final int length = (s = "4x0\u0017)TC\u0004d\u007f\u000e-\u0015Y\bx\u007f\u0015+[Y\u000eb8I~/4x0\u0017)TC\u0004d\u007f\n+FCGn:G-E[\u000ex\u007f\u00131\u0015P\u0002x\u007f\u00136P\u0017\u0014|3\u000e*\u0015C\u000ea:I~\u001a4x0\u0017)TC\u0004d\u007f\u000e-\u0015Y\bx\u007f\u0015+[Y\u000eb8I~#.`3\u00029T[G~*\t0\\Y\u0000,,\u0013?ARGd>\u0014~ZT\u0004y-\u0002:\u001b\u0017'4x0\u0017)TC\u0004d\u007f\n+FCGn:G-@D\u0017i1\u0003;Q\u0017\u0013c\u007f\u0015;FB\niqG04x0\u0017)TC\u0004d\u007f\n+FCGn:G,PD\u0002x\u007f\u0005;SX\u0015i\u007f\u0005;\\Y\u0000,-\u0002-AV\u0015x:\u0003p\u0015\u001e4x0\u0017)TC\u0004d\u007f\u000f?F\u0017\tc+G<PR\t,,\u0013?GC\u0002h\u001e4x0\u0017)TC\u0004d\u007f\u000f?F\u0017\tc+G<PR\t,,\u00172\\CI,").length();
        int char1 = 26;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 76);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 43;
                            case 1 -> 64;
                            case 2 -> 19;
                            case 3 -> 43;
                            case 4 -> 18;
                            case 5 -> 121;
                            default -> 123;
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
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "?s;\u001c\"_H\u000fot\r9LY\rc-L&J]\u001es1\b{\u001e&?s;\u001c\"_H\u000fot\u0001 MHLe1L'KR\u0002n:\u000buJSLt!\u001f%[R\b)t").length();
        int char2 = 27;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 71);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0368: {
                    if (length4 > 1) {
                        break Label_0368;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 43;
                            case 1 -> 64;
                            case 2 -> 19;
                            case 3 -> 43;
                            case 4 -> 18;
                            case 5 -> 121;
                            default -> 123;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
    }
    
    private static IllegalStateException a(final IllegalStateException ex) {
        return ex;
    }
}
