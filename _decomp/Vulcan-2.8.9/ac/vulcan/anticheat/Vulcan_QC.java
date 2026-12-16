// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

class Vulcan_Qc implements Vulcan__K
{
    protected final int Vulcan_Z;
    protected int Vulcan_N;
    protected String[] Vulcan_c;
    protected int[] Vulcan_e;
    private static final long a;
    
    public Vulcan_Qc() {
        this.Vulcan_N = 0;
        this.Vulcan_Z = 100;
        this.Vulcan_c = new String[this.Vulcan_Z];
        this.Vulcan_e = new int[this.Vulcan_Z];
    }
    
    public Vulcan_Qc(final int vulcan_Z) {
        this.Vulcan_N = 0;
        this.Vulcan_Z = vulcan_Z;
        this.Vulcan_c = new String[vulcan_Z];
        this.Vulcan_e = new int[vulcan_Z];
    }
    
    public void Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        this.Vulcan_s(new Object[] { new Integer(this.Vulcan_N + 1), new Long(longValue ^ 0x73CFFB9CE668L) });
        this.Vulcan_c[this.Vulcan_N] = s;
        this.Vulcan_e[this.Vulcan_N] = intValue;
        ++this.Vulcan_N;
    }
    
    protected void Vulcan_s(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = Vulcan_Qc.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int a = 0;
        int length = 0;
        Label_0056: {
            int n2;
            int n3;
            try {
                n2 = (a = intValue);
                n3 = (length = this.Vulcan_c.length);
                if (!vulcan_t) {
                    break Label_0056;
                }
                if (n2 > n3) {
                    break Label_0056;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                if (n2 <= n3) {
                    return;
                }
                a = intValue;
                length = this.Vulcan_N + this.Vulcan_Z;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        final int max = Math.max(a, length);
        final String[] vulcan_c = new String[max];
        System.arraycopy(this.Vulcan_c, 0, vulcan_c, 0, this.Vulcan_N);
        this.Vulcan_c = vulcan_c;
        final int[] vulcan_e = new int[max];
        System.arraycopy(this.Vulcan_e, 0, vulcan_e, 0, this.Vulcan_N);
        this.Vulcan_e = vulcan_e;
    }
    
    public String Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int n = 0;
        final boolean b = vulcan_t;
    Label_0040_Outer:
        while (true) {
            while (true) {
                Label_0093: {
                    if (n >= this.Vulcan_N) {
                        break Label_0093;
                    }
                    int n3 = 0;
                    Label_0090: {
                        Label_0085: {
                            Vulcan_Qc vulcan_Qc = null;
                            Label_0070: {
                                try {
                                    vulcan_Qc = this;
                                    if (!b) {
                                        return vulcan_Qc.Vulcan_c[n];
                                    }
                                    final int[] array2 = this.Vulcan_e;
                                    final int n2 = n;
                                    final int n4;
                                    n3 = (n4 = array2[n2]);
                                    final long n5 = longValue;
                                    final long n6 = 0L;
                                    final long n7 = lcmp(n5, n6);
                                    if (n7 < 0) {
                                        break Label_0090;
                                    }
                                    final int n8 = intValue;
                                    if (n4 == n8) {
                                        break Label_0070;
                                    }
                                    break Label_0085;
                                }
                                catch (final RuntimeException ex) {
                                    throw b(ex);
                                }
                                try {
                                    final int[] array2 = this.Vulcan_e;
                                    final int n2 = n;
                                    final int n4;
                                    n3 = (n4 = array2[n2]);
                                    final long n5 = longValue;
                                    final long n6 = 0L;
                                    final long n7 = lcmp(n5, n6);
                                    if (n7 < 0) {
                                        break Label_0090;
                                    }
                                    final int n8 = intValue;
                                    if (n4 != n8) {
                                        break Label_0085;
                                    }
                                    vulcan_Qc = this;
                                }
                                catch (final RuntimeException ex2) {
                                    throw b(ex2);
                                }
                            }
                            return vulcan_Qc.Vulcan_c[n];
                        }
                        ++n;
                        n3 = (b ? 1 : 0);
                    }
                    if (n3 == 0) {
                        break Label_0093;
                    }
                    continue Label_0040_Outer;
                }
                if (longValue >= 0L) {
                    return null;
                }
                continue;
            }
        }
    }
    
    public int Vulcan_v(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: pop            
        //    20: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    23: iconst_0       
        //    24: istore          6
        //    26: istore          5
        //    28: iload           6
        //    30: aload_0        
        //    31: getfield        ac/vulcan/anticheat/Vulcan_Qc.Vulcan_N:I
        //    34: if_icmpge       111
        //    37: aload_0        
        //    38: getfield        ac/vulcan/anticheat/Vulcan_Qc.Vulcan_c:[Ljava/lang/String;
        //    41: iload           6
        //    43: aaload         
        //    44: aload           4
        //    46: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    49: iload           5
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: ifle            62
        //    57: ifeq            118
        //    60: iload           5
        //    62: ifeq            102
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_Qc.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: lload_2        
        //    73: lconst_0       
        //    74: lcmp           
        //    75: iflt            108
        //    78: ifeq            103
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_Qc.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        ac/vulcan/anticheat/Vulcan_Qc.Vulcan_e:[I
        //    92: iload           6
        //    94: iaload         
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_Qc.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: ireturn        
        //   103: iinc            6, 1
        //   106: iload           5
        //   108: ifne            28
        //   111: lload_2        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            37
        //   117: iconst_m1      
        //   118: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  37     65     68     72     Ljava/lang/RuntimeException;
        //  60     81     84     88     Ljava/lang/RuntimeException;
        //  72     95     98     102    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0062:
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
        a = Vulcan_a.a(-4618782307480789750L, -9025633214150247574L, null).a(235416720176012L);
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
