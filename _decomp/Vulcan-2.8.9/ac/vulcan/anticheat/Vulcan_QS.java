// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

class Vulcan_QS extends Vulcan_Qc
{
    private static final long b;
    
    public Vulcan_QS() {
    }
    
    public Vulcan_QS(final int n) {
        super(n);
    }
    
    private int Vulcan_d(final Object[] p0) {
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
        //    22: getstatic       ac/vulcan/anticheat/Vulcan_QS.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    31: iconst_0       
        //    32: istore          6
        //    34: aload_0        
        //    35: getfield        ac/vulcan/anticheat/Vulcan_QS.Vulcan_N:I
        //    38: iconst_1       
        //    39: isub           
        //    40: istore          7
        //    42: istore          5
        //    44: iload           6
        //    46: iload           7
        //    48: if_icmpgt       179
        //    51: iload           6
        //    53: iload           7
        //    55: iadd           
        //    56: iconst_1       
        //    57: iushr          
        //    58: istore          8
        //    60: aload_0        
        //    61: getfield        ac/vulcan/anticheat/Vulcan_QS.Vulcan_e:[I
        //    64: iload           8
        //    66: iaload         
        //    67: istore          9
        //    69: iload           9
        //    71: lload_3        
        //    72: lconst_0       
        //    73: lcmp           
        //    74: ifle            190
        //    77: iload_2        
        //    78: iload           5
        //    80: ifne            188
        //    83: iload           5
        //    85: ifne            144
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_QS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: if_icmpge       122
        //    98: goto            105
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_QS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: iload           8
        //   107: iconst_1       
        //   108: iadd           
        //   109: istore          6
        //   111: iload           5
        //   113: lload_3        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: ifle            176
        //   119: ifeq            174
        //   122: iload           9
        //   124: iload           5
        //   126: ifne            173
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_QS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iload_2        
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_QS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: if_icmple       164
        //   147: iload           8
        //   149: iconst_1       
        //   150: isub           
        //   151: istore          7
        //   153: iload           5
        //   155: lload_3        
        //   156: lconst_0       
        //   157: lcmp           
        //   158: iflt            176
        //   161: ifeq            174
        //   164: iload           8
        //   166: goto            173
        //   169: invokestatic    ac/vulcan/anticheat/Vulcan_QS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: ireturn        
        //   174: iload           5
        //   176: ifeq            44
        //   179: iload           6
        //   181: lload_3        
        //   182: lconst_0       
        //   183: lcmp           
        //   184: ifle            58
        //   187: iconst_1       
        //   188: iadd           
        //   189: ineg           
        //   190: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  69     88     91     95     Ljava/lang/RuntimeException;
        //  83     98     101    105    Ljava/lang/RuntimeException;
        //  111    129    132    136    Ljava/lang/RuntimeException;
        //  122    137    140    144    Ljava/lang/RuntimeException;
        //  153    166    169    173    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0122:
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
    
    public void Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = longValue;
        final long value = n ^ 0x73CFFB9CE668L;
        final long value2 = n ^ 0x512B4D0B2EF0L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        this.Vulcan_s(new Object[] { new Integer(this.Vulcan_N + 1), new Long(value) });
        final boolean b = vulcan_t;
        final int vulcan_d = this.Vulcan_d(new Object[] { new Integer(intValue), new Long(value2) });
        int n2 = 0;
        Label_0155: {
            try {
                n2 = vulcan_d;
                if (!b) {
                    break Label_0155;
                }
                if (n2 <= 0) {
                    break Label_0155;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        final int n3 = n2;
        System.arraycopy(this.Vulcan_e, n3, this.Vulcan_e, n3 + 1, this.Vulcan_N - n3);
        this.Vulcan_e[n3] = intValue;
        System.arraycopy(this.Vulcan_c, n3, this.Vulcan_c, n3 + 1, this.Vulcan_N - n3);
        this.Vulcan_c[n3] = s;
        ++this.Vulcan_N;
    }
    
    public String Vulcan_L(final Object[] array) {
        final int vulcan_d = this.Vulcan_d(new Object[] { new Integer((int)array[1]), new Long((long)array[0] ^ 0x61C43AAA2148L) });
        try {
            if (vulcan_d < 0) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_c[vulcan_d];
    }
    
    static {
        b = Vulcan_a.a(-4372829412269367239L, 6694813612149596185L, null).a(155849937335187L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
