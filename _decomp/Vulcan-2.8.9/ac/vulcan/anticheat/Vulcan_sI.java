// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;

public abstract class Vulcan_si
{
    private static AbstractCheck[] Vulcan_E;
    private static final long b;
    private static final String c;
    
    public abstract Number Vulcan_l(final Object[] p0);
    
    public long Vulcan_B(final Object[] array) {
        return this.Vulcan_l(new Object[] { new Long((long)array[0] ^ 0x48A12D4B73CCL) }).longValue();
    }
    
    public int Vulcan_l(final Object[] array) {
        return this.Vulcan_l(new Object[] { new Long((long)array[0] ^ 0x298A17C6D675L) }).intValue();
    }
    
    public double Vulcan_a(final Object[] array) {
        return this.Vulcan_l(new Object[] { new Long((long)array[0] ^ 0x387858B0E780L) }).doubleValue();
    }
    
    public float Vulcan_T(final Object[] array) {
        return this.Vulcan_l(new Object[] { new Long((long)array[0] ^ 0x44CCB9A5B14FL) }).floatValue();
    }
    
    public abstract Number Vulcan_d(final Object[] p0);
    
    public long Vulcan_w(final Object[] array) {
        return this.Vulcan_d(new Object[] { new Long((long)array[0] ^ 0x64A50CF891C9L) }).longValue();
    }
    
    public int Vulcan_Q(final Object[] array) {
        return this.Vulcan_d(new Object[] { new Long((long)array[0] ^ 0xA1FD9B4C779L) }).intValue();
    }
    
    public double Vulcan_N(final Object[] array) {
        return this.Vulcan_d(new Object[] { new Long((long)array[0] ^ 0x1BFBF3B59C1DL) }).doubleValue();
    }
    
    public float Vulcan_v(final Object[] array) {
        return this.Vulcan_d(new Object[] { new Long((long)array[0] ^ 0x64F2742599EEL) }).floatValue();
    }
    
    public abstract boolean Vulcan_D(final Object[] p0);
    
    public boolean Vulcan_a(final Object[] array) {
        final Number n = (Number)array[0];
        final long value = Vulcan_si.b ^ (long)array[1] ^ 0x64956F558901L;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_I(new Object[] { new Long(n.longValue()), new Long(value) });
    }
    
    public boolean Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long value = longValue2 ^ 0x7DB2152448EFL;
        final long value2 = longValue2 ^ 0x658A52D5D962L;
        final AbstractCheck[] vulcan_t = Vulcan_t();
        Label_0121: {
            long n3 = 0L;
            long n2 = 0L;
            Label_0087: {
                long n;
                try {
                    n = (n2 = (n3 = lcmp(longValue, this.Vulcan_B(new Object[] { new Long(value) }))));
                    if (vulcan_t != null) {
                        break Label_0121;
                    }
                    if (n >= 0) {
                        break Label_0087;
                    }
                    return false;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (n < 0) {
                        return false;
                    }
                    n3 = (n2 = lcmp(longValue, this.Vulcan_w(new Object[] { new Long(value2) })));
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_t != null) {
                    return n3 != 0L;
                }
                if (n2 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        long n3 = true ? 1 : 0;
        return n3 != 0L;
        n3 = (false ? 1 : 0);
        return n3 != 0L;
    }
    
    public boolean Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Number n = (Number)array[1];
        final long value = Vulcan_si.b ^ longValue ^ 0x17DB4937B6A7L;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_E(new Object[] { new Integer(n.intValue()), new Long(value) });
    }
    
    public boolean Vulcan_E(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: lload_3        
        //    23: dup2           
        //    24: ldc2_w          118430283133864
        //    27: lxor           
        //    28: lstore          5
        //    30: dup2           
        //    31: ldc2_w          136475182403884
        //    34: lxor           
        //    35: lstore          7
        //    37: pop2           
        //    38: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    41: astore          9
        //    43: iload_2        
        //    44: aload_0        
        //    45: lload           7
        //    47: iconst_1       
        //    48: anewarray       Ljava/lang/Object;
        //    51: dup_x2         
        //    52: dup_x2         
        //    53: pop            
        //    54: new             Ljava/lang/Long;
        //    57: dup_x2         
        //    58: dup_x2         
        //    59: pop            
        //    60: invokespecial   java/lang/Long.<init>:(J)V
        //    63: iconst_0       
        //    64: swap           
        //    65: aastore        
        //    66: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_l:([Ljava/lang/Object;)I
        //    69: aload           9
        //    71: ifnonnull       129
        //    74: if_icmplt       136
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: iload_2        
        //    85: aload           9
        //    87: ifnonnull       133
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: lload           5
        //   100: iconst_1       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x2         
        //   105: dup_x2         
        //   106: pop            
        //   107: new             Ljava/lang/Long;
        //   110: dup_x2         
        //   111: dup_x2         
        //   112: pop            
        //   113: invokespecial   java/lang/Long.<init>:(J)V
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_Q:([Ljava/lang/Object;)I
        //   122: goto            129
        //   125: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: if_icmpgt       136
        //   132: iconst_1       
        //   133: goto            137
        //   136: iconst_0       
        //   137: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     77     80     84     Ljava/lang/RuntimeException;
        //  74     90     93     97     Ljava/lang/RuntimeException;
        //  84     122    125    129    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0084:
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
    
    public boolean Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final Number n = (Number)array[1];
        final long value = Vulcan_si.b ^ longValue ^ 0x78A919BFABB3L;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_y(new Object[] { new Double(n.doubleValue()), new Long(value) });
    }
    
    public boolean Vulcan_y(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final long value = longValue ^ 0x156C79910034L;
        final long value2 = longValue ^ 0x2D3B4D60821L;
        final long n = longValue ^ 0x1E547998169CL;
        final AbstractCheck[] vulcan_t = Vulcan_t();
        final int vulcan_j = Vulcan_W.Vulcan_j(new Object[] { new Double(this.Vulcan_a(new Object[] { new Long(value2) })), new Double(doubleValue), new Long(n) });
        final AbstractCheck[] array2 = vulcan_t;
        final int vulcan_j2 = Vulcan_W.Vulcan_j(new Object[] { new Double(this.Vulcan_N(new Object[] { new Long(value) })), new Double(doubleValue), new Long(n) });
        Label_0235: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = vulcan_j);
                if (array2 != null) {
                    break Label_0235;
                }
                if (n2 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final int n4;
            int n3 = n4 = vulcan_j2;
            try {
                if (array2 != null) {
                    return n3 != 0;
                }
                if (n2 < 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        int n3 = 1;
        return n3 != 0;
        n3 = 0;
        return n3 != 0;
    }
    
    public boolean Vulcan_O(final Object[] array) {
        final long longValue = (long)array[0];
        final Number n = (Number)array[1];
        final long value = Vulcan_si.b ^ longValue ^ 0x399BC6C3F562L;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_S(new Object[] { new Long(value), new Float(n.floatValue()) });
    }
    
    public boolean Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = longValue;
        final long value = n ^ 0x348D29C1D081L;
        final long n2 = n ^ 0x3523DD24D85DL;
        final long value2 = n ^ 0x208F82038BA8L;
        final AbstractCheck[] vulcan_t = Vulcan_t();
        final int vulcan_g = Vulcan_W.Vulcan_g(new Object[] { new Long(n2), new Float(this.Vulcan_T(new Object[] { new Long(value2) })), new Float(floatValue) });
        final AbstractCheck[] array2 = vulcan_t;
        final int vulcan_g2 = Vulcan_W.Vulcan_g(new Object[] { new Long(n2), new Float(this.Vulcan_v(new Object[] { new Long(value) })), new Float(floatValue) });
        Label_0232: {
            int n3;
            try {
                final int n4;
                n3 = (n4 = vulcan_g);
                if (array2 != null) {
                    break Label_0232;
                }
                if (n3 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final int n5;
            int n4 = n5 = vulcan_g2;
            try {
                if (array2 != null) {
                    return n4 != 0;
                }
                if (n3 < 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        int n4 = 1;
        return n4 != 0;
        n4 = 0;
        return n4 != 0;
    }
    
    public boolean Vulcan_u(final Object[] array) {
        final Vulcan_si vulcan_si = (Vulcan_si)array[0];
        final long longValue;
        final long n = longValue = (long)array[1];
        final long value = longValue ^ 0x125AFC0D96B0L;
        final long value2 = longValue ^ 0x26669A4FE538L;
        final long n2 = longValue ^ 0x3EC1C3072795L;
        final AbstractCheck[] vulcan_t = Vulcan_t();
        Label_0207: {
            boolean vulcan_D2 = false;
            boolean vulcan_D = false;
            AbstractCheck[] array2 = null;
            Label_0145: {
                boolean b = false;
                Label_0070: {
                    Label_0069: {
                        Vulcan_si vulcan_si2;
                        try {
                            final Vulcan_si vulcan_si3;
                            vulcan_si2 = (vulcan_si3 = vulcan_si);
                            if (vulcan_t != null) {
                                break Label_0070;
                            }
                            if (vulcan_si2 == null) {
                                return false;
                            }
                            break Label_0069;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (vulcan_si2 == null) {
                                return false;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    Vulcan_si vulcan_si3 = this;
                    try {
                        b = (vulcan_D = (vulcan_D2 = vulcan_si3.Vulcan_D(new Object[] { vulcan_si.Vulcan_l(new Object[] { new Long(value2) }), new Long(n2) })));
                        array2 = vulcan_t;
                        if (n < 0L) {
                            break Label_0207;
                        }
                        if (array2 != null) {
                            break Label_0207;
                        }
                        if (b) {
                            break Label_0145;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (!b) {
                        return false;
                    }
                    vulcan_D2 = (vulcan_D = this.Vulcan_D(new Object[] { vulcan_si.Vulcan_d(new Object[] { new Long(value) }), new Long(n2) }));
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (array2 != null) {
                    return vulcan_D2;
                }
                if (!vulcan_D) {
                    return false;
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return true;
        vulcan_D2 = false;
        return vulcan_D2;
    }
    
    public boolean Vulcan_e(final Object[] p0) {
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
        //    14: checkcast       Lac/vulcan/anticheat/Vulcan_si;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          85490175896543
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          134126960285783
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          107045694626554
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    46: astore          11
        //    48: aload           4
        //    50: aload           11
        //    52: ifnonnull       73
        //    55: ifnonnull       71
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: iconst_0       
        //    66: ireturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: aload           4
        //    73: aload_0        
        //    74: lload           7
        //    76: iconst_1       
        //    77: anewarray       Ljava/lang/Object;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: new             Ljava/lang/Long;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: invokespecial   java/lang/Long.<init>:(J)V
        //    92: iconst_0       
        //    93: swap           
        //    94: aastore        
        //    95: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/Number;
        //    98: lload           9
        //   100: iconst_2       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x2         
        //   105: dup_x2         
        //   106: pop            
        //   107: new             Ljava/lang/Long;
        //   110: dup_x2         
        //   111: dup_x2         
        //   112: pop            
        //   113: invokespecial   java/lang/Long.<init>:(J)V
        //   116: iconst_1       
        //   117: swap           
        //   118: aastore        
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_0       
        //   122: swap           
        //   123: aastore        
        //   124: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_D:([Ljava/lang/Object;)Z
        //   127: aload           11
        //   129: ifnonnull       299
        //   132: ifne            298
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload           4
        //   144: aload_0        
        //   145: lload           5
        //   147: iconst_1       
        //   148: anewarray       Ljava/lang/Object;
        //   151: dup_x2         
        //   152: dup_x2         
        //   153: pop            
        //   154: new             Ljava/lang/Long;
        //   157: dup_x2         
        //   158: dup_x2         
        //   159: pop            
        //   160: invokespecial   java/lang/Long.<init>:(J)V
        //   163: iconst_0       
        //   164: swap           
        //   165: aastore        
        //   166: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Number;
        //   169: lload           9
        //   171: iconst_2       
        //   172: anewarray       Ljava/lang/Object;
        //   175: dup_x2         
        //   176: dup_x2         
        //   177: pop            
        //   178: new             Ljava/lang/Long;
        //   181: dup_x2         
        //   182: dup_x2         
        //   183: pop            
        //   184: invokespecial   java/lang/Long.<init>:(J)V
        //   187: iconst_1       
        //   188: swap           
        //   189: aastore        
        //   190: dup_x1         
        //   191: swap           
        //   192: iconst_0       
        //   193: swap           
        //   194: aastore        
        //   195: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_D:([Ljava/lang/Object;)Z
        //   198: aload           11
        //   200: ifnonnull       299
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: ifne            298
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: aload_0        
        //   221: aload           4
        //   223: lload           7
        //   225: iconst_1       
        //   226: anewarray       Ljava/lang/Object;
        //   229: dup_x2         
        //   230: dup_x2         
        //   231: pop            
        //   232: new             Ljava/lang/Long;
        //   235: dup_x2         
        //   236: dup_x2         
        //   237: pop            
        //   238: invokespecial   java/lang/Long.<init>:(J)V
        //   241: iconst_0       
        //   242: swap           
        //   243: aastore        
        //   244: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/Number;
        //   247: lload           9
        //   249: iconst_2       
        //   250: anewarray       Ljava/lang/Object;
        //   253: dup_x2         
        //   254: dup_x2         
        //   255: pop            
        //   256: new             Ljava/lang/Long;
        //   259: dup_x2         
        //   260: dup_x2         
        //   261: pop            
        //   262: invokespecial   java/lang/Long.<init>:(J)V
        //   265: iconst_1       
        //   266: swap           
        //   267: aastore        
        //   268: dup_x1         
        //   269: swap           
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_D:([Ljava/lang/Object;)Z
        //   276: aload           11
        //   278: ifnonnull       299
        //   281: goto            288
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: ifeq            302
        //   291: goto            298
        //   294: invokestatic    ac/vulcan/anticheat/Vulcan_si.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: iconst_1       
        //   299: goto            303
        //   302: iconst_0       
        //   303: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     58     61     65     Ljava/lang/RuntimeException;
        //  55     67     67     71     Ljava/lang/RuntimeException;
        //  73     135    138    142    Ljava/lang/RuntimeException;
        //  132    203    206    210    Ljava/lang/RuntimeException;
        //  142    213    216    220    Ljava/lang/RuntimeException;
        //  210    281    284    288    Ljava/lang/RuntimeException;
        //  220    291    294    298    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0142:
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
    
    public boolean equals(final Object o) {
        final long n = Vulcan_si.b ^ 0x955F718454AL;
        final long n2 = n ^ 0x74DA55E09DBDL;
        final long n3 = n ^ 0x40E633A2EE35L;
        final AbstractCheck[] vulcan_t = Vulcan_t();
        Object class1 = null;
        Label_0098: {
            Label_0097: {
                Class<?> clazz = null;
                Label_0069: {
                    Label_0053: {
                        Label_0052: {
                            try {
                                final Object o2 = o;
                                final Object o3 = o;
                                if (vulcan_t != null) {
                                    break Label_0053;
                                }
                                final Vulcan_si vulcan_si = this;
                                if (o == vulcan_si) {
                                    return true;
                                }
                                break Label_0052;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                final Vulcan_si vulcan_si = this;
                                if (o == vulcan_si) {
                                    return true;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        final Object o2 = o;
                        final Object o3 = o;
                        try {
                            if (vulcan_t != null) {
                                break Label_0069;
                            }
                            if (o3 == null) {
                                return false;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    final Object o2 = o;
                    try {
                        clazz = (Class<?>)(class1 = o2.getClass());
                        if (vulcan_t != null) {
                            break Label_0098;
                        }
                        final Vulcan_si vulcan_si2 = this;
                        final Class<? extends Vulcan_si> clazz2 = vulcan_si2.getClass();
                        if (clazz != clazz2) {
                            return false;
                        }
                        break Label_0097;
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    final Vulcan_si vulcan_si2 = this;
                    final Class<? extends Vulcan_si> clazz2 = vulcan_si2.getClass();
                    if (clazz != clazz2) {
                        return false;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            class1 = o;
        }
        final Vulcan_si vulcan_si3 = (Vulcan_si)class1;
        Label_0233: {
            boolean equals2 = false;
            boolean equals = false;
            Label_0172: {
                boolean b;
                try {
                    b = (equals = (equals2 = this.Vulcan_l(new Object[] { new Long(n3) }).equals(vulcan_si3.Vulcan_l(new Object[] { new Long(n3) }))));
                    if (vulcan_t != null) {
                        break Label_0233;
                    }
                    if (b) {
                        break Label_0172;
                    }
                    return false;
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    equals2 = (equals = this.Vulcan_d(new Object[] { new Long(n2) }).equals(vulcan_si3.Vulcan_d(new Object[] { new Long(n2) })));
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            try {
                if (vulcan_t != null) {
                    return equals2;
                }
                if (!equals) {
                    return false;
                }
            }
            catch (final RuntimeException ex8) {
                throw a(ex8);
            }
        }
        return true;
        equals2 = false;
        return equals2;
    }
    
    public int hashCode() {
        final long n = Vulcan_si.b ^ 0x38AF91B96E60L;
        return 37 * (37 * (37 * 17 + this.getClass().hashCode()) + this.Vulcan_l(new Object[] { new Long(n ^ 0x711C5503C51FL) }).hashCode()) + this.Vulcan_d(new Object[] { new Long(n ^ 0x45203341B697L) }).hashCode();
    }
    
    public String toString() {
        final long n = Vulcan_si.b ^ 0x3EC0B29BB70BL;
        final long value = n ^ 0x434F10636FFCL;
        final long value2 = n ^ 0x7C686D85F324L;
        final long n2 = n ^ 0x7DE6E5F1CBF8L;
        final long value3 = n ^ 0x777376211C74L;
        final long n3 = n ^ 0x42153E248538L;
        final Vulcan__R vulcan__R = new Vulcan__R(32);
        vulcan__R.Vulcan_J(new Object[] { new Long(value2), Vulcan_si.c });
        vulcan__R.Vulcan_Q(new Object[] { this.Vulcan_l(new Object[] { new Long(value3) }), new Long(n2) });
        vulcan__R.Vulcan_X(new Object[] { new Integer(44), new Long(n3) });
        vulcan__R.Vulcan_Q(new Object[] { this.Vulcan_d(new Object[] { new Long(value) }), new Long(n2) });
        vulcan__R.Vulcan_X(new Object[] { new Integer(93), new Long(n3) });
        return vulcan__R.toString();
    }
    
    public static void Vulcan_X(final AbstractCheck[] vulcan_E) {
        Vulcan_si.Vulcan_E = vulcan_E;
    }
    
    public static AbstractCheck[] Vulcan_t() {
        return Vulcan_si.Vulcan_E;
    }
    
    static {
        b = Vulcan_a.a(-84857493808096500L, 8915755554405141676L, null).a(245666358953883L);
        if (Vulcan_t() != null) {
            Vulcan_X(new AbstractCheck[4]);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 102);
        final char[] charArray = "h\b\u0000\u0000-/".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0151: {
                if (length > 1) {
                    break Label_0151;
                }
                n3 = (n2 = n4);
                do {
                    final char c2 = charArray[n2];
                    charArray[n3] = (char)(c2 ^ (n ^ switch (n4 % 7) {
                        case 0 -> 92;
                        case 1 -> 15;
                        case 2 -> 8;
                        case 3 -> 1;
                        case 4 -> 46;
                        case 5 -> 18;
                        default -> 122;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                c = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
