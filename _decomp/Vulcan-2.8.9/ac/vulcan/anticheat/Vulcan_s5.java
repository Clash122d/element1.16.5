// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.Serializable;

public final class Vulcan_s5 extends Vulcan_si implements Serializable
{
    private static final long serialVersionUID = 71849363892750L;
    private final float Vulcan_r;
    private final float Vulcan_w;
    private transient Float Vulcan_b;
    private transient Float Vulcan_Z;
    private transient int Vulcan_f;
    private transient String Vulcan_a;
    private static final long a;
    private static final String[] d;
    
    public Vulcan_s5(final float n) {
        final long n2 = Vulcan_s5.a ^ 0x78EE5B5A3816L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        this.Vulcan_b = null;
        this.Vulcan_Z = null;
        final AbstractCheck[] array = vulcan_t;
        Label_0056: {
            try {
                this.Vulcan_f = 0;
                this.Vulcan_a = null;
                if (array != null) {
                    return;
                }
                final float n3 = n;
                final boolean b = Float.isNaN(n3);
                if (b) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final float n3 = n;
                final boolean b = Float.isNaN(n3);
                if (b) {
                    throw new IllegalArgumentException(Vulcan_s5.d[0]);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_r = n;
        this.Vulcan_w = n;
    }
    
    public Vulcan_s5(final Number n) {
        final long n2 = Vulcan_s5.a ^ 0x6195895EECAL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        this.Vulcan_b = null;
        this.Vulcan_Z = null;
        this.Vulcan_f = 0;
        final AbstractCheck[] array = vulcan_t;
        Label_0158: {
            Label_0137: {
                boolean naN = false;
                Label_0122: {
                    Label_0108: {
                        boolean b = false;
                        Label_0086: {
                            Label_0053: {
                                try {
                                    this.Vulcan_a = null;
                                    if (array != null) {
                                        break Label_0086;
                                    }
                                    final Number n3 = n;
                                    if (n3 == null) {
                                        break Label_0053;
                                    }
                                    break Label_0053;
                                }
                                catch (final IllegalArgumentException ex) {
                                    throw a(ex);
                                }
                                try {
                                    final Number n3 = n;
                                    if (n3 == null) {
                                        throw new IllegalArgumentException(Vulcan_s5.d[3]);
                                    }
                                }
                                catch (final IllegalArgumentException ex2) {
                                    throw a(ex2);
                                }
                            }
                            this.Vulcan_r = n.floatValue();
                            this.Vulcan_w = n.floatValue();
                            try {
                                final boolean naN2;
                                b = (naN = (naN2 = Float.isNaN(this.Vulcan_r)));
                                if (array != null) {
                                    break Label_0122;
                                }
                                if (!b) {
                                    break Label_0108;
                                }
                                break Label_0137;
                            }
                            catch (final IllegalArgumentException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                break Label_0137;
                            }
                            final boolean naN2 = naN = Float.isNaN(this.Vulcan_w);
                        }
                        catch (final IllegalArgumentException ex4) {
                            throw a(ex4);
                        }
                    }
                    try {
                        if (array != null) {
                            break Label_0158;
                        }
                        if (naN) {
                            break Label_0137;
                        }
                        break Label_0137;
                    }
                    catch (final IllegalArgumentException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (naN) {
                        throw new IllegalArgumentException(Vulcan_s5.d[4]);
                    }
                }
                catch (final IllegalArgumentException ex6) {
                    throw a(ex6);
                }
            }
            boolean naN2 = n instanceof Float;
            try {
                if (naN2) {
                    this.Vulcan_b = (Float)n;
                    this.Vulcan_Z = (Float)n;
                }
            }
            catch (final IllegalArgumentException ex7) {
                throw a(ex7);
            }
        }
    }
    
    public Vulcan_s5(final float n, final float n2) {
        final long n3 = Vulcan_s5.a ^ 0x4ED90C965901L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        this.Vulcan_b = null;
        this.Vulcan_Z = null;
        this.Vulcan_f = 0;
        this.Vulcan_a = null;
        final AbstractCheck[] array = vulcan_t;
        Label_0128: {
            Label_0103: {
                Label_0082: {
                    int naN = 0;
                    Label_0067: {
                        Label_0056: {
                            int n4;
                            try {
                                final float naN2;
                                n4 = (naN = (int)(naN2 = (Float.isNaN(n) ? 1 : 0)));
                                if (array != null) {
                                    break Label_0067;
                                }
                                if (n4 == 0) {
                                    break Label_0056;
                                }
                                break Label_0082;
                            }
                            catch (final IllegalArgumentException ex) {
                                throw a(ex);
                            }
                            try {
                                if (n4 != 0) {
                                    break Label_0082;
                                }
                                final float naN2 = naN = (Float.isNaN(n2) ? 1 : 0);
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (array != null) {
                                break Label_0103;
                            }
                            if (naN != 0) {
                                break Label_0082;
                            }
                            break Label_0082;
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (naN != 0) {
                            throw new IllegalArgumentException(Vulcan_s5.d[6]);
                        }
                    }
                    catch (final IllegalArgumentException ex4) {
                        throw a(ex4);
                    }
                }
                float naN2 = fcmpg(n2, n);
                try {
                    if (naN2 >= 0) {
                        break Label_0128;
                    }
                    final Vulcan_s5 vulcan_s5 = this;
                    final float n5 = n2;
                    vulcan_s5.Vulcan_r = n5;
                    final Vulcan_s5 vulcan_s6 = this;
                    final float n6 = n;
                    vulcan_s6.Vulcan_w = n6;
                    final AbstractCheck[] array2 = array;
                    if (array2 != null) {
                        break Label_0128;
                    }
                    return;
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            try {
                final Vulcan_s5 vulcan_s5 = this;
                final float n5 = n2;
                vulcan_s5.Vulcan_r = n5;
                final Vulcan_s5 vulcan_s6 = this;
                final float n6 = n;
                vulcan_s6.Vulcan_w = n6;
                final AbstractCheck[] array2 = array;
                if (array2 != null) {
                    this.Vulcan_r = n;
                    this.Vulcan_w = n2;
                }
            }
            catch (final IllegalArgumentException ex6) {
                throw a(ex6);
            }
        }
    }
    
    public Vulcan_s5(final Number p0, final Number p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          122101991733536
        //     6: lxor           
        //     7: lstore_3       
        //     8: aload_0        
        //     9: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    12: aload_0        
        //    13: aconst_null    
        //    14: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_b:Ljava/lang/Float;
        //    17: aload_0        
        //    18: aconst_null    
        //    19: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_Z:Ljava/lang/Float;
        //    22: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    25: aload_0        
        //    26: iconst_0       
        //    27: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_f:I
        //    30: astore          5
        //    32: aload_0        
        //    33: aconst_null    
        //    34: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_a:Ljava/lang/String;
        //    37: aload_1        
        //    38: aload           5
        //    40: ifnonnull       54
        //    43: ifnull          69
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    52: athrow         
        //    53: aload_2        
        //    54: aload           5
        //    56: ifnonnull       87
        //    59: ifnonnull       86
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    68: athrow         
        //    69: new             Ljava/lang/IllegalArgumentException;
        //    72: dup            
        //    73: getstatic       ac/vulcan/anticheat/Vulcan_s5.d:[Ljava/lang/String;
        //    76: iconst_1       
        //    77: aaload         
        //    78: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    81: athrow         
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    85: athrow         
        //    86: aload_1        
        //    87: invokevirtual   java/lang/Number.floatValue:()F
        //    90: fstore          6
        //    92: aload_2        
        //    93: invokevirtual   java/lang/Number.floatValue:()F
        //    96: fstore          7
        //    98: fload           6
        //   100: invokestatic    java/lang/Float.isNaN:(F)Z
        //   103: aload           5
        //   105: ifnonnull       130
        //   108: ifne            145
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   117: athrow         
        //   118: fload           7
        //   120: invokestatic    java/lang/Float.isNaN:(F)Z
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   129: athrow         
        //   130: aload           5
        //   132: ifnonnull       167
        //   135: ifeq            162
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   144: athrow         
        //   145: new             Ljava/lang/IllegalArgumentException;
        //   148: dup            
        //   149: getstatic       ac/vulcan/anticheat/Vulcan_s5.d:[Ljava/lang/String;
        //   152: iconst_2       
        //   153: aaload         
        //   154: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   157: athrow         
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   161: athrow         
        //   162: fload           7
        //   164: fload           6
        //   166: fcmpg          
        //   167: aload           5
        //   169: ifnonnull       285
        //   172: ifge            262
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   181: athrow         
        //   182: aload_0        
        //   183: fload           7
        //   185: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_r:F
        //   188: aload_0        
        //   189: fload           6
        //   191: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_w:F
        //   194: aload_2        
        //   195: instanceof      Ljava/lang/Float;
        //   198: aload           5
        //   200: ifnonnull       239
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   209: athrow         
        //   210: ifeq            235
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   219: athrow         
        //   220: aload_0        
        //   221: aload_2        
        //   222: checkcast       Ljava/lang/Float;
        //   225: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_b:Ljava/lang/Float;
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   234: athrow         
        //   235: aload_1        
        //   236: instanceof      Ljava/lang/Float;
        //   239: ifeq            337
        //   242: aload_0        
        //   243: aload_1        
        //   244: checkcast       Ljava/lang/Float;
        //   247: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_Z:Ljava/lang/Float;
        //   250: aload           5
        //   252: ifnull          337
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   261: athrow         
        //   262: aload_0        
        //   263: fload           6
        //   265: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_r:F
        //   268: aload_0        
        //   269: fload           7
        //   271: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_w:F
        //   274: aload_1        
        //   275: instanceof      Ljava/lang/Float;
        //   278: goto            285
        //   281: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   284: athrow         
        //   285: aload           5
        //   287: ifnonnull       319
        //   290: ifeq            315
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   299: athrow         
        //   300: aload_0        
        //   301: aload_1        
        //   302: checkcast       Ljava/lang/Float;
        //   305: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_b:Ljava/lang/Float;
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   314: athrow         
        //   315: aload_2        
        //   316: instanceof      Ljava/lang/Float;
        //   319: ifeq            337
        //   322: aload_0        
        //   323: aload_2        
        //   324: checkcast       Ljava/lang/Float;
        //   327: putfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_Z:Ljava/lang/Float;
        //   330: goto            337
        //   333: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   336: athrow         
        //   337: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   340: ifeq            357
        //   343: iconst_2       
        //   344: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //   347: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_X:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //   350: goto            357
        //   353: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   356: athrow         
        //   357: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  32     46     49     53     Ljava/lang/IllegalArgumentException;
        //  54     62     65     69     Ljava/lang/IllegalArgumentException;
        //  59     82     82     86     Ljava/lang/IllegalArgumentException;
        //  98     111    114    118    Ljava/lang/IllegalArgumentException;
        //  108    123    126    130    Ljava/lang/IllegalArgumentException;
        //  130    138    141    145    Ljava/lang/IllegalArgumentException;
        //  135    158    158    162    Ljava/lang/IllegalArgumentException;
        //  167    175    178    182    Ljava/lang/IllegalArgumentException;
        //  172    203    206    210    Ljava/lang/IllegalArgumentException;
        //  182    213    216    220    Ljava/lang/IllegalArgumentException;
        //  210    228    231    235    Ljava/lang/IllegalArgumentException;
        //  239    255    258    262    Ljava/lang/IllegalArgumentException;
        //  242    278    281    285    Ljava/lang/IllegalArgumentException;
        //  285    293    296    300    Ljava/lang/IllegalArgumentException;
        //  290    308    311    315    Ljava/lang/IllegalArgumentException;
        //  319    330    333    337    Ljava/lang/IllegalArgumentException;
        //  337    350    353    357    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0182:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public Number Vulcan_l(final Object[] array) {
        ((Long)array[0]).longValue();
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0036: {
            Float n;
            try {
                final Float n2;
                n = (n2 = this.Vulcan_b);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_b;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_b = new Float(this.Vulcan_r);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_b;
    }
    
    public long Vulcan_B(final Object[] array) {
        ((Long)array[0]).longValue();
        return (long)this.Vulcan_r;
    }
    
    public int Vulcan_l(final Object[] array) {
        ((Long)array[0]).longValue();
        return (int)this.Vulcan_r;
    }
    
    public double Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_r;
    }
    
    public float Vulcan_T(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_r;
    }
    
    public Number Vulcan_d(final Object[] array) {
        ((Long)array[0]).longValue();
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0036: {
            Float n;
            try {
                final Float n2;
                n = (n2 = this.Vulcan_Z);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_Z;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_Z = new Float(this.Vulcan_w);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_Z;
    }
    
    public long Vulcan_w(final Object[] array) {
        ((Long)array[0]).longValue();
        return (long)this.Vulcan_w;
    }
    
    public int Vulcan_Q(final Object[] array) {
        ((Long)array[0]).longValue();
        return (int)this.Vulcan_w;
    }
    
    public double Vulcan_N(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_w;
    }
    
    public float Vulcan_v(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_w;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        final Number n = (Number)array[0];
        final long value = (long)array[1] ^ 0x7CE462EEF84AL;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return this.Vulcan_S(new Object[] { new Long(value), new Float(n.floatValue()) });
    }
    
    public boolean Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0070: {
            float n3 = 0.0f;
            float n2 = 0.0f;
            AbstractCheck[] array2 = null;
            Label_0056: {
                float n;
                try {
                    n = (n2 = (n3 = fcmpl(floatValue, this.Vulcan_r)));
                    array2 = vulcan_t;
                    if (longValue < 0L) {
                        break Label_0070;
                    }
                    if (array2 != null) {
                        break Label_0070;
                    }
                    if (n >= 0) {
                        break Label_0056;
                    }
                    return false;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (n < 0) {
                        return false;
                    }
                    n3 = (n2 = fcmpg(floatValue, this.Vulcan_w));
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (array2 != null) {
                    return n3 != 0.0f;
                }
                if (n2 > 0) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        float n3 = true ? 1 : 0;
        return n3 != 0.0f;
        n3 = (false ? 1 : 0);
        return n3 != 0.0f;
    }
    
    public boolean Vulcan_u(final Object[] array) {
        final Vulcan_si vulcan_si = (Vulcan_si)array[0];
        final long longValue;
        final long n = longValue = (long)array[1];
        final long value = longValue ^ 0x76A888280F5EL;
        final long n2 = longValue ^ 0x4225A1E9DFDFL;
        final long value2 = longValue ^ 0x62AA23EA5477L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        try {
            if (vulcan_si == null) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        Label_0219: {
            boolean vulcan_S2 = false;
            boolean vulcan_S = false;
            AbstractCheck[] array2 = null;
            Label_0146: {
                boolean b;
                try {
                    b = (vulcan_S = (vulcan_S2 = this.Vulcan_S(new Object[] { new Long(n2), new Float(vulcan_si.Vulcan_T(new Object[] { new Long(value2) })) })));
                    array2 = vulcan_t;
                    if (n < 0L) {
                        break Label_0219;
                    }
                    if (array2 != null) {
                        break Label_0219;
                    }
                    if (b) {
                        break Label_0146;
                    }
                    return false;
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    vulcan_S2 = (vulcan_S = this.Vulcan_S(new Object[] { new Long(n2), new Float(vulcan_si.Vulcan_v(new Object[] { new Long(value) })) }));
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (array2 != null) {
                    return vulcan_S2;
                }
                if (!vulcan_S) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        return true;
        vulcan_S2 = false;
        return vulcan_S2;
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lac/vulcan/anticheat/Vulcan_si;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          32710042362544
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          32710042362544
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          67278053255448
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    45: astore          11
        //    47: aload_2        
        //    48: aload           11
        //    50: ifnonnull       70
        //    53: ifnonnull       69
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    62: athrow         
        //    63: iconst_0       
        //    64: ireturn        
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    68: athrow         
        //    69: aload_2        
        //    70: aload_0        
        //    71: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_r:F
        //    74: lload           5
        //    76: dup2_x1        
        //    77: pop2           
        //    78: iconst_2       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x1         
        //    83: swap           
        //    84: new             Ljava/lang/Boolean;
        //    87: dup_x1         
        //    88: swap           
        //    89: invokespecial   java/lang/Float.<init>:(F)V
        //    92: iconst_1       
        //    93: swap           
        //    94: aastore        
        //    95: dup_x2         
        //    96: dup_x2         
        //    97: pop            
        //    98: new             Ljava/lang/Long;
        //   101: dup_x2         
        //   102: dup_x2         
        //   103: pop            
        //   104: invokespecial   java/lang/Long.<init>:(J)V
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_S:([Ljava/lang/Object;)Z
        //   113: aload           11
        //   115: ifnonnull       282
        //   118: ifne            281
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   127: athrow         
        //   128: aload_2        
        //   129: aload_0        
        //   130: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_w:F
        //   133: lload           5
        //   135: dup2_x1        
        //   136: pop2           
        //   137: iconst_2       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x1         
        //   142: swap           
        //   143: new             Ljava/lang/Boolean;
        //   146: dup_x1         
        //   147: swap           
        //   148: invokespecial   java/lang/Float.<init>:(F)V
        //   151: iconst_1       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: new             Ljava/lang/Long;
        //   160: dup_x2         
        //   161: dup_x2         
        //   162: pop            
        //   163: invokespecial   java/lang/Long.<init>:(J)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_S:([Ljava/lang/Object;)Z
        //   172: aload           11
        //   174: ifnonnull       282
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: ifne            281
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   193: athrow         
        //   194: aload_0        
        //   195: aload_2        
        //   196: lload           9
        //   198: iconst_1       
        //   199: anewarray       Ljava/lang/Object;
        //   202: dup_x2         
        //   203: dup_x2         
        //   204: pop            
        //   205: new             Ljava/lang/Long;
        //   208: dup_x2         
        //   209: dup_x2         
        //   210: pop            
        //   211: invokespecial   java/lang/Long.<init>:(J)V
        //   214: iconst_0       
        //   215: swap           
        //   216: aastore        
        //   217: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_T:([Ljava/lang/Object;)F
        //   220: lload           7
        //   222: dup2_x1        
        //   223: pop2           
        //   224: iconst_2       
        //   225: anewarray       Ljava/lang/Object;
        //   228: dup_x1         
        //   229: swap           
        //   230: new             Ljava/lang/Boolean;
        //   233: dup_x1         
        //   234: swap           
        //   235: invokespecial   java/lang/Float.<init>:(F)V
        //   238: iconst_1       
        //   239: swap           
        //   240: aastore        
        //   241: dup_x2         
        //   242: dup_x2         
        //   243: pop            
        //   244: new             Ljava/lang/Long;
        //   247: dup_x2         
        //   248: dup_x2         
        //   249: pop            
        //   250: invokespecial   java/lang/Long.<init>:(J)V
        //   253: iconst_0       
        //   254: swap           
        //   255: aastore        
        //   256: invokevirtual   ac/vulcan/anticheat/Vulcan_s5.Vulcan_S:([Ljava/lang/Object;)Z
        //   259: aload           11
        //   261: ifnonnull       282
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   270: athrow         
        //   271: ifeq            285
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   280: athrow         
        //   281: iconst_1       
        //   282: goto            286
        //   285: iconst_0       
        //   286: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  47     56     59     63     Ljava/lang/IllegalArgumentException;
        //  53     65     65     69     Ljava/lang/IllegalArgumentException;
        //  70     121    124    128    Ljava/lang/IllegalArgumentException;
        //  118    177    180    184    Ljava/lang/IllegalArgumentException;
        //  128    187    190    194    Ljava/lang/IllegalArgumentException;
        //  184    264    267    271    Ljava/lang/IllegalArgumentException;
        //  194    274    277    281    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0128:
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
    
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          48854462368958
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: astore          4
        //    13: aload_1        
        //    14: aload           4
        //    16: ifnonnull       37
        //    19: aload_0        
        //    20: if_acmpne       36
        //    23: goto            30
        //    26: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    35: athrow         
        //    36: aload_1        
        //    37: aload           4
        //    39: ifnonnull       62
        //    42: instanceof      Lac/vulcan/anticheat/Vulcan_s5;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lac/vulcan/anticheat/Vulcan_s5;
        //    65: astore          5
        //    67: aload_0        
        //    68: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_r:F
        //    71: invokestatic    java/lang/Float.floatToIntBits:(F)I
        //    74: aload           5
        //    76: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_r:F
        //    79: invokestatic    java/lang/Float.floatToIntBits:(F)I
        //    82: aload           4
        //    84: ifnonnull       131
        //    87: if_icmpne       138
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    96: athrow         
        //    97: aload_0        
        //    98: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_w:F
        //   101: invokestatic    java/lang/Float.floatToIntBits:(F)I
        //   104: aload           4
        //   106: ifnonnull       135
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   115: athrow         
        //   116: aload           5
        //   118: getfield        ac/vulcan/anticheat/Vulcan_s5.Vulcan_w:F
        //   121: invokestatic    java/lang/Float.floatToIntBits:(F)I
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_s5.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   130: athrow         
        //   131: if_icmpne       138
        //   134: iconst_1       
        //   135: goto            139
        //   138: iconst_0       
        //   139: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  13     23     26     30     Ljava/lang/IllegalArgumentException;
        //  19     32     32     36     Ljava/lang/IllegalArgumentException;
        //  37     48     51     55     Ljava/lang/IllegalArgumentException;
        //  42     57     57     61     Ljava/lang/IllegalArgumentException;
        //  67     90     93     97     Ljava/lang/IllegalArgumentException;
        //  87     109    112    116    Ljava/lang/IllegalArgumentException;
        //  97     124    127    131    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
        final long n = Vulcan_s5.a ^ 0x1B1211928EA8L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0030: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = this.Vulcan_f);
                if (vulcan_t != null) {
                    return n3;
                }
                if (n2 == 0) {
                    break Label_0030;
                }
                return this.Vulcan_f;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    this.Vulcan_f = 17;
                    this.Vulcan_f = 37 * this.Vulcan_f + this.getClass().hashCode();
                    this.Vulcan_f = 37 * this.Vulcan_f + Float.floatToIntBits(this.Vulcan_r);
                    this.Vulcan_f = 37 * this.Vulcan_f + Float.floatToIntBits(this.Vulcan_w);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_f;
    }
    
    public String toString() {
        final long n = Vulcan_s5.a ^ 0x5D1C620EFA10L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        String vulcan_a = null;
        Label_0097: {
            try {
                vulcan_a = this.Vulcan_a;
                if (vulcan_t != null) {
                    return vulcan_a;
                }
                if (vulcan_a != null) {
                    break Label_0097;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final StringBuffer sb = new StringBuffer(32);
            sb.append(Vulcan_s5.d[5]);
            sb.append(this.Vulcan_r);
            sb.append(',');
            sb.append(this.Vulcan_w);
            sb.append(']');
            this.Vulcan_a = sb.toString();
        }
        final String vulcan_a2 = this.Vulcan_a;
        return vulcan_a;
    }
    
    static {
        a = Vulcan_a.a(-3497942612895502756L, 1640077565297171480L, null).a(229074964409813L);
        final String[] d2 = new String[7];
        int n = 0;
        final String s;
        final int length = (s = "\"\u001c5\u0014uV%\u0014\u0011\"\u0014vV;\u0002T>[o\u0003*\u0013T\u001eUU\u001c\"\u001c5\u0014uV%\u0014\u0011\"G;N=\u0005\u0000pZtWh\u0014\u0011pZnO$\u001b\"\u001c5\u0014uV%\u0014\u0011\"G;N=\u0005\u0000pZtWh\u0014\u0011pzzm\u001b\"\u001c5\u0014uV%\u0014\u0011\"\u0014vV;\u0002T>[o\u0003*\u0013T>AwO\u001a\"\u001c5\u0014uV%\u0014\u0011\"\u0014vV;\u0002T>[o\u0003*\u0013T\u001eUU").length();
        int char1 = 26;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 108);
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
                            case 0 -> 26;
                            case 1 -> 24;
                            case 2 -> 60;
                            case 3 -> 88;
                            case 4 -> 119;
                            case 5 -> 79;
                            default -> 36;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "M|W:\u0017\u0011\u001bKu\\}\u001c?L}xK.R'Tli\u00193\u001d>\u0001}x\u0019\u0013\u0013\u0004").length();
        int char2 = 6;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 5);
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
                            case 0 -> 26;
                            case 1 -> 24;
                            case 2 -> 60;
                            case 3 -> 88;
                            case 4 -> 119;
                            case 5 -> 79;
                            default -> 36;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        d = d2;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
