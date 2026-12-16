// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

class Vulcan_em
{
    private final Object Vulcan_L;
    private final Object Vulcan_a;
    private static final long a;
    
    public Vulcan_em(final Object vulcan_L, final Object vulcan_a) {
        this.Vulcan_L = vulcan_L;
        this.Vulcan_a = vulcan_a;
    }
    
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          119499974768351
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    11: istore          4
        //    13: aload_0        
        //    14: iload           4
        //    16: ifeq            37
        //    19: aload_1        
        //    20: if_acmpne       36
        //    23: goto            30
        //    26: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    35: athrow         
        //    36: aload_1        
        //    37: iload           4
        //    39: ifeq            62
        //    42: instanceof      Lac/vulcan/anticheat/Vulcan_em;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lac/vulcan/anticheat/Vulcan_em;
        //    65: astore          5
        //    67: aload_0        
        //    68: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_L:Ljava/lang/Object;
        //    71: iload           4
        //    73: ifeq            112
        //    76: ifnonnull       108
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           5
        //    88: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_L:Ljava/lang/Object;
        //    91: ifnonnull       214
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: goto            135
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_0        
        //   109: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_L:Ljava/lang/Object;
        //   112: iload           4
        //   114: ifeq            146
        //   117: aload           5
        //   119: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_L:Ljava/lang/Object;
        //   122: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   125: ifeq            214
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_a:Ljava/lang/Object;
        //   139: goto            146
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: iload           4
        //   148: ifeq            187
        //   151: ifnonnull       183
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: aload           5
        //   163: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_a:Ljava/lang/Object;
        //   166: ifnonnull       214
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: goto            210
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: aload_0        
        //   184: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_a:Ljava/lang/Object;
        //   187: aload           5
        //   189: getfield        ac/vulcan/anticheat/Vulcan_em.Vulcan_a:Ljava/lang/Object;
        //   192: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   195: iload           4
        //   197: ifeq            211
        //   200: ifeq            214
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_em.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: iconst_1       
        //   211: goto            215
        //   214: iconst_0       
        //   215: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     23     26     30     Ljava/lang/RuntimeException;
        //  19     32     32     36     Ljava/lang/RuntimeException;
        //  37     48     51     55     Ljava/lang/RuntimeException;
        //  42     57     57     61     Ljava/lang/RuntimeException;
        //  67     79     82     86     Ljava/lang/RuntimeException;
        //  76     94     97     101    Ljava/lang/RuntimeException;
        //  86     104    104    108    Ljava/lang/RuntimeException;
        //  112    128    131    135    Ljava/lang/RuntimeException;
        //  117    139    142    146    Ljava/lang/RuntimeException;
        //  146    154    157    161    Ljava/lang/RuntimeException;
        //  151    169    172    176    Ljava/lang/RuntimeException;
        //  161    179    179    183    Ljava/lang/RuntimeException;
        //  187    203    206    210    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0086:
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
    
    public int hashCode() {
        final long n = Vulcan_em.a ^ 0x7D3BE6D83A87L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        int hashCode = 0;
        Object o4 = null;
        Label_0075: {
            Label_0063: {
                Object o3 = null;
                Label_0045: {
                    Object o2 = null;
                    Label_0042: {
                        Label_0030: {
                            Object o;
                            try {
                                o = (o2 = this.Vulcan_L);
                                if (!vulcan_p) {
                                    break Label_0042;
                                }
                                if (o == null) {
                                    break Label_0030;
                                }
                                break Label_0030;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (o == null) {
                                    hashCode = 0;
                                    break Label_0045;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        o2 = this.Vulcan_L;
                    }
                    hashCode = o2.hashCode();
                    try {
                        o3 = (o4 = this.Vulcan_a);
                        if (!vulcan_p) {
                            break Label_0075;
                        }
                        if (o3 == null) {
                            break Label_0063;
                        }
                        break Label_0063;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (o3 == null) {
                        final int hashCode2 = 0;
                        return hashCode + hashCode2;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            o4 = this.Vulcan_a;
        }
        final int hashCode2 = o4.hashCode();
        return hashCode + hashCode2;
    }
    
    public String toString() {
        return "[" + this.Vulcan_L + ':' + this.Vulcan_a + ']';
    }
    
    static {
        a = Vulcan_a.a(-519705381604229962L, -5009854942211780889L, null).a(28986508242360L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
