// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public final class Vulcan_Qr
{
    private final Number Vulcan_U;
    private final Number Vulcan_q;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_Qr(final Number n) {
        final long n2 = Vulcan_Qr.a ^ 0xBA561567373L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final boolean b = vulcan_t;
        Label_0033: {
            try {
                if (!b) {
                    return;
                }
                final Number n3 = n;
                if (n3 == null) {
                    break Label_0033;
                }
                break Label_0033;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final Number n3 = n;
                if (n3 == null) {
                    throw new NullPointerException(Vulcan_Qr.b[1]);
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_U = n;
        this.Vulcan_q = n;
    }
    
    public Vulcan_Qr(final Number vulcan_U, final Number vulcan_q) {
        final long n = Vulcan_Qr.a ^ 0x54E7C3C716C6L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        final boolean b = vulcan_P;
        Label_0117: {
            Label_0084: {
                Label_0066: {
                    Number n3 = null;
                    Label_0051: {
                        Label_0033: {
                            try {
                                final Number n2 = vulcan_U;
                                n3 = vulcan_U;
                                if (b) {
                                    break Label_0051;
                                }
                                if (vulcan_U == null) {
                                    break Label_0033;
                                }
                                break Label_0033;
                            }
                            catch (final NullPointerException ex) {
                                throw a(ex);
                            }
                            try {
                                if (vulcan_U == null) {
                                    throw new NullPointerException(Vulcan_Qr.b[0]);
                                }
                            }
                            catch (final NullPointerException ex2) {
                                throw a(ex2);
                            }
                        }
                        final Number n2 = vulcan_q;
                        n3 = vulcan_q;
                        try {
                            if (b) {
                                break Label_0084;
                            }
                            if (n3 == null) {
                                break Label_0066;
                            }
                            break Label_0066;
                        }
                        catch (final NullPointerException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n3 == null) {
                            throw new NullPointerException(Vulcan_Qr.b[2]);
                        }
                    }
                    catch (final NullPointerException ex4) {
                        throw a(ex4);
                    }
                }
                final Number n2 = vulcan_q;
                try {
                    if (n2.doubleValue() >= vulcan_U.doubleValue()) {
                        break Label_0117;
                    }
                    final Vulcan_Qr vulcan_Qr = this;
                    final Vulcan_Qr vulcan_Qr2 = this;
                    final Number n4 = vulcan_U;
                    vulcan_Qr2.Vulcan_q = n4;
                    vulcan_Qr.Vulcan_U = n4;
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0117;
                    }
                    return;
                }
                catch (final NullPointerException ex5) {
                    throw a(ex5);
                }
            }
            try {
                final Vulcan_Qr vulcan_Qr = this;
                final Vulcan_Qr vulcan_Qr2 = this;
                final Number n4 = vulcan_U;
                vulcan_Qr2.Vulcan_q = n4;
                vulcan_Qr.Vulcan_U = n4;
                final boolean b2 = b;
                if (b2) {
                    this.Vulcan_U = vulcan_U;
                    this.Vulcan_q = vulcan_q;
                }
            }
            catch (final NullPointerException ex6) {
                throw a(ex6);
            }
        }
    }
    
    public Number Vulcan_U(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public Number Vulcan_e(final Object[] array) {
        return this.Vulcan_q;
    }
    
    public boolean Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final Number n = (Number)array[1];
        final long n2 = Vulcan_Qr.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0104: {
            double n6 = 0.0;
            double n5 = 0.0;
            boolean b = false;
            Label_0085: {
                double n4 = 0.0;
                Label_0056: {
                    Label_0052: {
                        Number n3;
                        try {
                            final Number vulcan_U;
                            n3 = (vulcan_U = n);
                            if (vulcan_P) {
                                break Label_0056;
                            }
                            if (n3 == null) {
                                return false;
                            }
                            break Label_0052;
                        }
                        catch (final NullPointerException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n3 == null) {
                                return false;
                            }
                        }
                        catch (final NullPointerException ex2) {
                            throw a(ex2);
                        }
                    }
                    Number vulcan_U = this.Vulcan_U;
                    try {
                        n4 = (n5 = (n6 = dcmpl(vulcan_U.doubleValue(), n.doubleValue())));
                        b = vulcan_P;
                        if (n2 <= 0L) {
                            break Label_0104;
                        }
                        if (b) {
                            break Label_0104;
                        }
                        if (n4 <= 0) {
                            break Label_0085;
                        }
                        return false;
                    }
                    catch (final NullPointerException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n4 > 0) {
                        return false;
                    }
                    n6 = (n5 = dcmpg(this.Vulcan_q.doubleValue(), n.doubleValue()));
                }
                catch (final NullPointerException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (b) {
                    return n6 != 0.0;
                }
                if (n5 < 0) {
                    return false;
                }
            }
            catch (final NullPointerException ex5) {
                throw a(ex5);
            }
        }
        double n6 = true ? 1 : 0;
        return n6 != 0.0;
        n6 = (false ? 1 : 0);
        return n6 != 0.0;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_Qr vulcan_Qr = (Vulcan_Qr)array[1];
        final long n = Vulcan_Qr.a ^ longValue;
        final long n2 = n ^ 0x33EFE5158448L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0161: {
            boolean vulcan_a2 = false;
            boolean vulcan_a = false;
            boolean b2 = false;
            Label_0118: {
                boolean b = false;
                Label_0062: {
                    Label_0061: {
                        Vulcan_Qr vulcan_Qr2;
                        try {
                            final Vulcan_Qr vulcan_Qr3;
                            vulcan_Qr2 = (vulcan_Qr3 = vulcan_Qr);
                            if (vulcan_P) {
                                break Label_0062;
                            }
                            if (vulcan_Qr2 == null) {
                                return false;
                            }
                            break Label_0061;
                        }
                        catch (final NullPointerException ex) {
                            throw a(ex);
                        }
                        try {
                            if (vulcan_Qr2 == null) {
                                return false;
                            }
                        }
                        catch (final NullPointerException ex2) {
                            throw a(ex2);
                        }
                    }
                    Vulcan_Qr vulcan_Qr3 = this;
                    try {
                        b = (vulcan_a = (vulcan_a2 = vulcan_Qr3.Vulcan_a(new Object[] { new Long(n2), vulcan_Qr.Vulcan_U })));
                        b2 = vulcan_P;
                        if (n < 0L) {
                            break Label_0161;
                        }
                        if (b2) {
                            break Label_0161;
                        }
                        if (b) {
                            break Label_0118;
                        }
                        return false;
                    }
                    catch (final NullPointerException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (!b) {
                        return false;
                    }
                    vulcan_a2 = (vulcan_a = this.Vulcan_a(new Object[] { new Long(n2), vulcan_Qr.Vulcan_q }));
                }
                catch (final NullPointerException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (b2) {
                    return vulcan_a2;
                }
                if (!vulcan_a) {
                    return false;
                }
            }
            catch (final NullPointerException ex5) {
                throw a(ex5);
            }
        }
        return true;
        vulcan_a2 = false;
        return vulcan_a2;
    }
    
    public boolean Vulcan_i(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lac/vulcan/anticheat/Vulcan_Qr;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_Qr.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          161739190317
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          53089605081971
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          9
        //    47: aload           4
        //    49: iload           9
        //    51: ifne            72
        //    54: ifnonnull       70
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //    63: athrow         
        //    64: iconst_0       
        //    65: ireturn        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //    69: athrow         
        //    70: aload           4
        //    72: aload_0        
        //    73: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_U:Ljava/lang/Number;
        //    76: lload           5
        //    78: dup2_x1        
        //    79: pop2           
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
        //    92: new             Ljava/lang/Long;
        //    95: dup_x2         
        //    96: dup_x2         
        //    97: pop            
        //    98: invokespecial   java/lang/Long.<init>:(J)V
        //   101: iconst_0       
        //   102: swap           
        //   103: aastore        
        //   104: invokevirtual   ac/vulcan/anticheat/Vulcan_Qr.Vulcan_a:([Ljava/lang/Object;)Z
        //   107: iload           9
        //   109: ifne            236
        //   112: ifne            235
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   121: athrow         
        //   122: aload           4
        //   124: aload_0        
        //   125: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_q:Ljava/lang/Number;
        //   128: lload           5
        //   130: dup2_x1        
        //   131: pop2           
        //   132: iconst_2       
        //   133: anewarray       Ljava/lang/Object;
        //   136: dup_x1         
        //   137: swap           
        //   138: iconst_1       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x2         
        //   142: dup_x2         
        //   143: pop            
        //   144: new             Ljava/lang/Long;
        //   147: dup_x2         
        //   148: dup_x2         
        //   149: pop            
        //   150: invokespecial   java/lang/Long.<init>:(J)V
        //   153: iconst_0       
        //   154: swap           
        //   155: aastore        
        //   156: invokevirtual   ac/vulcan/anticheat/Vulcan_Qr.Vulcan_a:([Ljava/lang/Object;)Z
        //   159: iload           9
        //   161: ifne            236
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   170: athrow         
        //   171: ifne            235
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   180: athrow         
        //   181: aload_0        
        //   182: lload           7
        //   184: aload           4
        //   186: iconst_2       
        //   187: anewarray       Ljava/lang/Object;
        //   190: dup_x1         
        //   191: swap           
        //   192: iconst_1       
        //   193: swap           
        //   194: aastore        
        //   195: dup_x2         
        //   196: dup_x2         
        //   197: pop            
        //   198: new             Ljava/lang/Long;
        //   201: dup_x2         
        //   202: dup_x2         
        //   203: pop            
        //   204: invokespecial   java/lang/Long.<init>:(J)V
        //   207: iconst_0       
        //   208: swap           
        //   209: aastore        
        //   210: invokevirtual   ac/vulcan/anticheat/Vulcan_Qr.Vulcan_D:([Ljava/lang/Object;)Z
        //   213: iload           9
        //   215: ifne            236
        //   218: goto            225
        //   221: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   224: athrow         
        //   225: ifeq            239
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   234: athrow         
        //   235: iconst_1       
        //   236: goto            240
        //   239: iconst_0       
        //   240: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  47     57     60     64     Ljava/lang/NullPointerException;
        //  54     66     66     70     Ljava/lang/NullPointerException;
        //  72     115    118    122    Ljava/lang/NullPointerException;
        //  112    164    167    171    Ljava/lang/NullPointerException;
        //  122    174    177    181    Ljava/lang/NullPointerException;
        //  171    218    221    225    Ljava/lang/NullPointerException;
        //  181    228    231    235    Ljava/lang/NullPointerException;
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
    
    public boolean equals(final Object o) {
        final long n = Vulcan_Qr.a ^ 0x75E8518A28D2L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = o;
                            o3 = o;
                            if (vulcan_P) {
                                break Label_0037;
                            }
                            final Vulcan_Qr vulcan_Qr = this;
                            if (o == vulcan_Qr) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final NullPointerException ex) {
                            throw a(ex);
                        }
                        try {
                            final Vulcan_Qr vulcan_Qr = this;
                            if (o == vulcan_Qr) {
                                return true;
                            }
                        }
                        catch (final NullPointerException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_P) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof Vulcan_Qr;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final NullPointerException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof Vulcan_Qr;
                    if (!b) {
                        return false;
                    }
                }
                catch (final NullPointerException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final Vulcan_Qr vulcan_Qr2 = (Vulcan_Qr)o2;
        Label_0113: {
            boolean equals2 = false;
            boolean equals = false;
            Label_0094: {
                boolean b2;
                try {
                    b2 = (equals = (equals2 = this.Vulcan_U.equals(vulcan_Qr2.Vulcan_U)));
                    if (vulcan_P) {
                        break Label_0113;
                    }
                    if (b2) {
                        break Label_0094;
                    }
                    return false;
                }
                catch (final NullPointerException ex5) {
                    throw a(ex5);
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    equals2 = (equals = this.Vulcan_q.equals(vulcan_Qr2.Vulcan_q));
                }
                catch (final NullPointerException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (vulcan_P) {
                    return equals2;
                }
                if (!equals) {
                    return false;
                }
            }
            catch (final NullPointerException ex7) {
                throw a(ex7);
            }
        }
        return true;
        equals2 = false;
        return equals2;
    }
    
    public int hashCode() {
        return 37 * (37 * 17 + this.Vulcan_U.hashCode()) + this.Vulcan_q.hashCode();
    }
    
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          67986891524970
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          16562162287665
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          53755644578545
        //    19: lxor           
        //    20: lstore          5
        //    22: pop2           
        //    23: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    26: new             Lac/vulcan/anticheat/Vulcan__R;
        //    29: dup            
        //    30: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:()V
        //    33: astore          8
        //    35: istore          7
        //    37: iload           7
        //    39: ifeq            181
        //    42: aload_0        
        //    43: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_U:Ljava/lang/Number;
        //    46: invokevirtual   java/lang/Number.doubleValue:()D
        //    49: dconst_0       
        //    50: dcmpg          
        //    51: ifge            186
        //    54: goto            61
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //    60: athrow         
        //    61: aload           8
        //    63: bipush          40
        //    65: lload           5
        //    67: iconst_2       
        //    68: anewarray       Ljava/lang/Object;
        //    71: dup_x2         
        //    72: dup_x2         
        //    73: pop            
        //    74: new             Ljava/lang/Long;
        //    77: dup_x2         
        //    78: dup_x2         
        //    79: pop            
        //    80: invokespecial   java/lang/Long.<init>:(J)V
        //    83: iconst_1       
        //    84: swap           
        //    85: aastore        
        //    86: dup_x1         
        //    87: swap           
        //    88: new             Ljava/lang/Integer;
        //    91: dup_x1         
        //    92: swap           
        //    93: invokespecial   java/lang/Integer.<init>:(I)V
        //    96: iconst_0       
        //    97: swap           
        //    98: aastore        
        //    99: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   102: aload_0        
        //   103: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_U:Ljava/lang/Number;
        //   106: lload_3        
        //   107: iconst_2       
        //   108: anewarray       Ljava/lang/Object;
        //   111: dup_x2         
        //   112: dup_x2         
        //   113: pop            
        //   114: new             Ljava/lang/Long;
        //   117: dup_x2         
        //   118: dup_x2         
        //   119: pop            
        //   120: invokespecial   java/lang/Long.<init>:(J)V
        //   123: iconst_1       
        //   124: swap           
        //   125: aastore        
        //   126: dup_x1         
        //   127: swap           
        //   128: iconst_0       
        //   129: swap           
        //   130: aastore        
        //   131: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   134: bipush          41
        //   136: lload           5
        //   138: iconst_2       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x2         
        //   143: dup_x2         
        //   144: pop            
        //   145: new             Ljava/lang/Long;
        //   148: dup_x2         
        //   149: dup_x2         
        //   150: pop            
        //   151: invokespecial   java/lang/Long.<init>:(J)V
        //   154: iconst_1       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: new             Ljava/lang/Integer;
        //   162: dup_x1         
        //   163: swap           
        //   164: invokespecial   java/lang/Integer.<init>:(I)V
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   173: pop            
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   180: athrow         
        //   181: iload           7
        //   183: ifne            228
        //   186: aload           8
        //   188: aload_0        
        //   189: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_U:Ljava/lang/Number;
        //   192: lload_3        
        //   193: iconst_2       
        //   194: anewarray       Ljava/lang/Object;
        //   197: dup_x2         
        //   198: dup_x2         
        //   199: pop            
        //   200: new             Ljava/lang/Long;
        //   203: dup_x2         
        //   204: dup_x2         
        //   205: pop            
        //   206: invokespecial   java/lang/Long.<init>:(J)V
        //   209: iconst_1       
        //   210: swap           
        //   211: aastore        
        //   212: dup_x1         
        //   213: swap           
        //   214: iconst_0       
        //   215: swap           
        //   216: aastore        
        //   217: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   220: pop            
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   227: athrow         
        //   228: aload           8
        //   230: bipush          45
        //   232: lload           5
        //   234: iconst_2       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: new             Ljava/lang/Long;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokespecial   java/lang/Long.<init>:(J)V
        //   250: iconst_1       
        //   251: swap           
        //   252: aastore        
        //   253: dup_x1         
        //   254: swap           
        //   255: new             Ljava/lang/Integer;
        //   258: dup_x1         
        //   259: swap           
        //   260: invokespecial   java/lang/Integer.<init>:(I)V
        //   263: iconst_0       
        //   264: swap           
        //   265: aastore        
        //   266: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   269: iload           7
        //   271: ifeq            460
        //   274: pop            
        //   275: aload_0        
        //   276: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_q:Ljava/lang/Number;
        //   279: invokevirtual   java/lang/Number.doubleValue:()D
        //   282: dconst_0       
        //   283: dcmpg          
        //   284: ifge            419
        //   287: goto            294
        //   290: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   293: athrow         
        //   294: aload           8
        //   296: bipush          40
        //   298: lload           5
        //   300: iconst_2       
        //   301: anewarray       Ljava/lang/Object;
        //   304: dup_x2         
        //   305: dup_x2         
        //   306: pop            
        //   307: new             Ljava/lang/Long;
        //   310: dup_x2         
        //   311: dup_x2         
        //   312: pop            
        //   313: invokespecial   java/lang/Long.<init>:(J)V
        //   316: iconst_1       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x1         
        //   320: swap           
        //   321: new             Ljava/lang/Integer;
        //   324: dup_x1         
        //   325: swap           
        //   326: invokespecial   java/lang/Integer.<init>:(I)V
        //   329: iconst_0       
        //   330: swap           
        //   331: aastore        
        //   332: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   335: aload_0        
        //   336: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_q:Ljava/lang/Number;
        //   339: lload_3        
        //   340: iconst_2       
        //   341: anewarray       Ljava/lang/Object;
        //   344: dup_x2         
        //   345: dup_x2         
        //   346: pop            
        //   347: new             Ljava/lang/Long;
        //   350: dup_x2         
        //   351: dup_x2         
        //   352: pop            
        //   353: invokespecial   java/lang/Long.<init>:(J)V
        //   356: iconst_1       
        //   357: swap           
        //   358: aastore        
        //   359: dup_x1         
        //   360: swap           
        //   361: iconst_0       
        //   362: swap           
        //   363: aastore        
        //   364: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   367: bipush          41
        //   369: lload           5
        //   371: iconst_2       
        //   372: anewarray       Ljava/lang/Object;
        //   375: dup_x2         
        //   376: dup_x2         
        //   377: pop            
        //   378: new             Ljava/lang/Long;
        //   381: dup_x2         
        //   382: dup_x2         
        //   383: pop            
        //   384: invokespecial   java/lang/Long.<init>:(J)V
        //   387: iconst_1       
        //   388: swap           
        //   389: aastore        
        //   390: dup_x1         
        //   391: swap           
        //   392: new             Ljava/lang/Integer;
        //   395: dup_x1         
        //   396: swap           
        //   397: invokespecial   java/lang/Integer.<init>:(I)V
        //   400: iconst_0       
        //   401: swap           
        //   402: aastore        
        //   403: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   406: pop            
        //   407: iload           7
        //   409: ifne            461
        //   412: goto            419
        //   415: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   418: athrow         
        //   419: aload           8
        //   421: aload_0        
        //   422: getfield        ac/vulcan/anticheat/Vulcan_Qr.Vulcan_q:Ljava/lang/Number;
        //   425: lload_3        
        //   426: iconst_2       
        //   427: anewarray       Ljava/lang/Object;
        //   430: dup_x2         
        //   431: dup_x2         
        //   432: pop            
        //   433: new             Ljava/lang/Long;
        //   436: dup_x2         
        //   437: dup_x2         
        //   438: pop            
        //   439: invokespecial   java/lang/Long.<init>:(J)V
        //   442: iconst_1       
        //   443: swap           
        //   444: aastore        
        //   445: dup_x1         
        //   446: swap           
        //   447: iconst_0       
        //   448: swap           
        //   449: aastore        
        //   450: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   453: goto            460
        //   456: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   459: athrow         
        //   460: pop            
        //   461: aload           8
        //   463: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   466: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   469: ifeq            496
        //   472: iload           7
        //   474: ifeq            492
        //   477: goto            484
        //   480: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   483: athrow         
        //   484: iconst_0       
        //   485: goto            493
        //   488: invokestatic    ac/vulcan/anticheat/Vulcan_Qr.a:(Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
        //   491: athrow         
        //   492: iconst_1       
        //   493: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_K:(Z)V
        //   496: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  37     54     57     61     Ljava/lang/NullPointerException;
        //  42     174    177    181    Ljava/lang/NullPointerException;
        //  181    221    224    228    Ljava/lang/NullPointerException;
        //  228    287    290    294    Ljava/lang/NullPointerException;
        //  274    412    415    419    Ljava/lang/NullPointerException;
        //  294    453    456    460    Ljava/lang/NullPointerException;
        //  461    477    480    484    Ljava/lang/NullPointerException;
        //  472    488    488    492    Ljava/lang/NullPointerException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0294:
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
        a = Vulcan_a.a(4014385643792613125L, 1801556199409522437L, null).a(276125080491536L);
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "\b\u0018+u,3<5\u001d;8a,30\u0005+u,/!(P :5z09P  -6\u001b\b\u0018+u//?>\u0015<u,/!(P :5z09P  -6\"\b\u0018+u,;*5\u001d;8a,30\u0005+u,/!(P :5z09P  -6").length();
        int char1 = 34;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 94);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0170: {
                    if (length2 > 1) {
                        break Label_0170;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 2;
                            case 1 -> 46;
                            case 2 -> 16;
                            case 3 -> 11;
                            case 4 -> 31;
                            case 5 -> 4;
                            default -> 12;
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
        b = b2;
    }
    
    private static NullPointerException a(final NullPointerException ex) {
        return ex;
    }
}
