// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.Serializable;

public final class Vulcan_sk extends Vulcan_si implements Serializable
{
    private static final long serialVersionUID = 71849363892720L;
    private final long Vulcan_W;
    private final long Vulcan_V;
    private transient Long Vulcan_z;
    private transient Long Vulcan_H;
    private transient int Vulcan_a;
    private transient String Vulcan_x;
    private static final long a;
    private static final String[] d;
    
    public Vulcan_sk(final long n) {
        this.Vulcan_z = null;
        this.Vulcan_H = null;
        this.Vulcan_a = 0;
        this.Vulcan_x = null;
        this.Vulcan_W = n;
        this.Vulcan_V = n;
    }
    
    public Vulcan_sk(final Number n) {
        final long n2 = Vulcan_sk.a ^ 0x1281E651D9ABL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        this.Vulcan_z = null;
        final AbstractCheck[] array = vulcan_t;
        Label_0099: {
            Number n3 = null;
            Label_0070: {
                Label_0053: {
                    try {
                        this.Vulcan_H = null;
                        this.Vulcan_a = 0;
                        this.Vulcan_x = null;
                        n3 = n;
                        if (array != null) {
                            break Label_0099;
                        }
                        if (n == null) {
                            break Label_0053;
                        }
                        break Label_0070;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n == null) {
                            throw new IllegalArgumentException(Vulcan_sk.d[1]);
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    this.Vulcan_W = n.longValue();
                    this.Vulcan_V = n.longValue();
                    if (array != null) {
                        break Label_0099;
                    }
                    n3 = n;
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (!(n3 instanceof Long)) {
                    return;
                }
                this.Vulcan_z = (Long)n;
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        this.Vulcan_H = (Long)n;
    }
    
    public Vulcan_sk(final long p0, final long p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          116574752058499
        //     6: lxor           
        //     7: lstore          5
        //     9: aload_0        
        //    10: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    13: aload_0        
        //    14: aconst_null    
        //    15: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_z:Ljava/lang/Long;
        //    18: aload_0        
        //    19: aconst_null    
        //    20: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_H:Ljava/lang/Long;
        //    23: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    26: aload_0        
        //    27: iconst_0       
        //    28: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_a:I
        //    31: astore          7
        //    33: aload_0        
        //    34: aconst_null    
        //    35: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_x:Ljava/lang/String;
        //    38: aload           7
        //    40: ifnonnull       90
        //    43: lload_3        
        //    44: lload_1        
        //    45: lcmp           
        //    46: ifge            78
        //    49: goto            56
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    55: athrow         
        //    56: aload_0        
        //    57: lload_3        
        //    58: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_W:J
        //    61: aload_0        
        //    62: lload_1        
        //    63: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_V:J
        //    66: aload           7
        //    68: ifnull          95
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    77: athrow         
        //    78: aload_0        
        //    79: lload_1        
        //    80: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_W:J
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    89: athrow         
        //    90: aload_0        
        //    91: lload_3        
        //    92: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_V:J
        //    95: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  33     49     52     56     Ljava/lang/IllegalArgumentException;
        //  43     71     74     78     Ljava/lang/IllegalArgumentException;
        //  56     83     86     90     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0056:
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
    
    public Vulcan_sk(final Number p0, final Number p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          27861599066714
        //     6: lxor           
        //     7: lstore_3       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_0        
        //    12: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    15: astore          5
        //    17: aload_0        
        //    18: aconst_null    
        //    19: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_z:Ljava/lang/Long;
        //    22: aload_0        
        //    23: aconst_null    
        //    24: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_H:Ljava/lang/Long;
        //    27: aload_0        
        //    28: iconst_0       
        //    29: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_a:I
        //    32: aload_0        
        //    33: aconst_null    
        //    34: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_x:Ljava/lang/String;
        //    37: aload_1        
        //    38: aload           5
        //    40: ifnonnull       54
        //    43: ifnull          69
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    52: athrow         
        //    53: aload_2        
        //    54: aload           5
        //    56: ifnonnull       87
        //    59: ifnonnull       86
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    68: athrow         
        //    69: new             Ljava/lang/IllegalArgumentException;
        //    72: dup            
        //    73: getstatic       ac/vulcan/anticheat/Vulcan_sk.d:[Ljava/lang/String;
        //    76: iconst_2       
        //    77: aaload         
        //    78: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    81: athrow         
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    85: athrow         
        //    86: aload_1        
        //    87: invokevirtual   java/lang/Number.longValue:()J
        //    90: lstore          6
        //    92: aload_2        
        //    93: invokevirtual   java/lang/Number.longValue:()J
        //    96: lstore          8
        //    98: lload           8
        //   100: lload           6
        //   102: lcmp           
        //   103: aload           5
        //   105: ifnonnull       221
        //   108: ifge            198
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   117: athrow         
        //   118: aload_0        
        //   119: lload           8
        //   121: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_W:J
        //   124: aload_0        
        //   125: lload           6
        //   127: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_V:J
        //   130: aload_2        
        //   131: instanceof      Ljava/lang/Long;
        //   134: aload           5
        //   136: ifnonnull       175
        //   139: goto            146
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   145: athrow         
        //   146: ifeq            171
        //   149: goto            156
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   155: athrow         
        //   156: aload_0        
        //   157: aload_2        
        //   158: checkcast       Ljava/lang/Long;
        //   161: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_z:Ljava/lang/Long;
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   170: athrow         
        //   171: aload_1        
        //   172: instanceof      Ljava/lang/Long;
        //   175: ifeq            273
        //   178: aload_0        
        //   179: aload_1        
        //   180: checkcast       Ljava/lang/Long;
        //   183: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_H:Ljava/lang/Long;
        //   186: aload           5
        //   188: ifnull          273
        //   191: goto            198
        //   194: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   197: athrow         
        //   198: aload_0        
        //   199: lload           6
        //   201: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_W:J
        //   204: aload_0        
        //   205: lload           8
        //   207: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_V:J
        //   210: aload_1        
        //   211: instanceof      Ljava/lang/Long;
        //   214: goto            221
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   220: athrow         
        //   221: aload           5
        //   223: ifnonnull       255
        //   226: ifeq            251
        //   229: goto            236
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   235: athrow         
        //   236: aload_0        
        //   237: aload_1        
        //   238: checkcast       Ljava/lang/Long;
        //   241: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_z:Ljava/lang/Long;
        //   244: goto            251
        //   247: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   250: athrow         
        //   251: aload_2        
        //   252: instanceof      Ljava/lang/Long;
        //   255: ifeq            273
        //   258: aload_0        
        //   259: aload_2        
        //   260: checkcast       Ljava/lang/Long;
        //   263: putfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_H:Ljava/lang/Long;
        //   266: goto            273
        //   269: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   272: athrow         
        //   273: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  17     46     49     53     Ljava/lang/IllegalArgumentException;
        //  54     62     65     69     Ljava/lang/IllegalArgumentException;
        //  59     82     82     86     Ljava/lang/IllegalArgumentException;
        //  98     111    114    118    Ljava/lang/IllegalArgumentException;
        //  108    139    142    146    Ljava/lang/IllegalArgumentException;
        //  118    149    152    156    Ljava/lang/IllegalArgumentException;
        //  146    164    167    171    Ljava/lang/IllegalArgumentException;
        //  175    191    194    198    Ljava/lang/IllegalArgumentException;
        //  178    214    217    221    Ljava/lang/IllegalArgumentException;
        //  221    229    232    236    Ljava/lang/IllegalArgumentException;
        //  226    244    247    251    Ljava/lang/IllegalArgumentException;
        //  255    266    269    273    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0118:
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
            Long n;
            try {
                final Long n2;
                n = (n2 = this.Vulcan_z);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_z;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_z = new Long(this.Vulcan_W);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_z;
    }
    
    public long Vulcan_B(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_W;
    }
    
    public int Vulcan_l(final Object[] array) {
        ((Long)array[0]).longValue();
        return (int)this.Vulcan_W;
    }
    
    public double Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        return (double)this.Vulcan_W;
    }
    
    public float Vulcan_T(final Object[] array) {
        ((Long)array[0]).longValue();
        return (float)this.Vulcan_W;
    }
    
    public Number Vulcan_d(final Object[] array) {
        ((Long)array[0]).longValue();
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0036: {
            Long n;
            try {
                final Long n2;
                n = (n2 = this.Vulcan_H);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_H;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_H = new Long(this.Vulcan_V);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_H;
    }
    
    public long Vulcan_w(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_V;
    }
    
    public int Vulcan_Q(final Object[] array) {
        ((Long)array[0]).longValue();
        return (int)this.Vulcan_V;
    }
    
    public double Vulcan_N(final Object[] array) {
        ((Long)array[0]).longValue();
        return (double)this.Vulcan_V;
    }
    
    public float Vulcan_v(final Object[] array) {
        ((Long)array[0]).longValue();
        return (float)this.Vulcan_V;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        final Number n = (Number)array[0];
        final long value = (long)array[1] ^ 0x2DB46127F98EL;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return this.Vulcan_I(new Object[] { new Long(n.longValue()), new Long(value) });
    }
    
    public boolean Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0069: {
            long n3 = 0L;
            long n2 = 0L;
            AbstractCheck[] array2 = null;
            Label_0056: {
                long n;
                try {
                    n = (n2 = (n3 = lcmp(longValue, this.Vulcan_W)));
                    array2 = vulcan_t;
                    if (longValue2 <= 0L) {
                        break Label_0069;
                    }
                    if (array2 != null) {
                        break Label_0069;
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
                    n3 = (n2 = lcmp(longValue, this.Vulcan_V));
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (array2 != null) {
                    return n3 != 0L;
                }
                if (n2 > 0) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        long n3 = true ? 1 : 0;
        return n3 != 0L;
        n3 = (false ? 1 : 0);
        return n3 != 0L;
    }
    
    public boolean Vulcan_u(final Object[] array) {
        final Vulcan_si vulcan_si = (Vulcan_si)array[0];
        final long longValue;
        final long n = longValue = (long)array[1];
        final long value = longValue ^ 0x6EC7B70496F4L;
        final long value2 = longValue ^ 0x76FFF0F50779L;
        final long n2 = longValue ^ 0x1375A220DE1BL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        try {
            if (vulcan_si == null) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        Label_0215: {
            boolean vulcan_I2 = false;
            boolean vulcan_I = false;
            AbstractCheck[] array2 = null;
            Label_0143: {
                boolean b;
                try {
                    b = (vulcan_I = (vulcan_I2 = this.Vulcan_I(new Object[] { new Long(vulcan_si.Vulcan_B(new Object[] { new Long(value) })), new Long(n2) })));
                    array2 = vulcan_t;
                    if (n <= 0L) {
                        break Label_0215;
                    }
                    if (array2 != null) {
                        break Label_0215;
                    }
                    if (b) {
                        break Label_0143;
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
                    vulcan_I2 = (vulcan_I = this.Vulcan_I(new Object[] { new Long(vulcan_si.Vulcan_w(new Object[] { new Long(value2) })), new Long(n2) }));
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (array2 != null) {
                    return vulcan_I2;
                }
                if (!vulcan_I) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        return true;
        vulcan_I2 = false;
        return vulcan_I2;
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
        //    21: ldc2_w          54279538338715
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          84593235305332
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          84593235305332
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
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    62: athrow         
        //    63: iconst_0       
        //    64: ireturn        
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    68: athrow         
        //    69: aload_2        
        //    70: aload_0        
        //    71: getfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_W:J
        //    74: lload           7
        //    76: iconst_2       
        //    77: anewarray       Ljava/lang/Object;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: new             Ljava/lang/Long;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: invokespecial   java/lang/Long.<init>:(J)V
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
        //   110: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_I:([Ljava/lang/Object;)Z
        //   113: aload           11
        //   115: ifnonnull       282
        //   118: ifne            281
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   127: athrow         
        //   128: aload_2        
        //   129: aload_0        
        //   130: getfield        ac/vulcan/anticheat/Vulcan_sk.Vulcan_V:J
        //   133: lload           7
        //   135: iconst_2       
        //   136: anewarray       Ljava/lang/Object;
        //   139: dup_x2         
        //   140: dup_x2         
        //   141: pop            
        //   142: new             Ljava/lang/Long;
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokespecial   java/lang/Long.<init>:(J)V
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
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_I:([Ljava/lang/Object;)Z
        //   172: aload           11
        //   174: ifnonnull       282
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: ifne            281
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   193: athrow         
        //   194: aload_0        
        //   195: aload_2        
        //   196: lload           5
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
        //   217: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_B:([Ljava/lang/Object;)J
        //   220: lload           9
        //   222: iconst_2       
        //   223: anewarray       Ljava/lang/Object;
        //   226: dup_x2         
        //   227: dup_x2         
        //   228: pop            
        //   229: new             Ljava/lang/Long;
        //   232: dup_x2         
        //   233: dup_x2         
        //   234: pop            
        //   235: invokespecial   java/lang/Long.<init>:(J)V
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
        //   256: invokevirtual   ac/vulcan/anticheat/Vulcan_sk.Vulcan_I:([Ljava/lang/Object;)Z
        //   259: aload           11
        //   261: ifnonnull       282
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   270: athrow         
        //   271: ifeq            285
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_sk.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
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
    
    public boolean equals(final Object o) {
        final long n = Vulcan_sk.a ^ 0x5547A4A27964L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = o;
                            o3 = o;
                            if (vulcan_t != null) {
                                break Label_0037;
                            }
                            final Vulcan_sk vulcan_sk = this;
                            if (o == vulcan_sk) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            final Vulcan_sk vulcan_sk = this;
                            if (o == vulcan_sk) {
                                return true;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_t != null) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof Vulcan_sk;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof Vulcan_sk;
                    if (!b) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final Vulcan_sk vulcan_sk2 = (Vulcan_sk)o2;
        Label_0109: {
            long n4 = 0L;
            long n3 = 0L;
            Label_0092: {
                long n2;
                try {
                    n2 = (n3 = (n4 = lcmp(this.Vulcan_W, vulcan_sk2.Vulcan_W)));
                    if (vulcan_t != null) {
                        break Label_0109;
                    }
                    if (n2 == 0) {
                        break Label_0092;
                    }
                    return false;
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
                try {
                    if (n2 != 0) {
                        return false;
                    }
                    n4 = (n3 = lcmp(this.Vulcan_V, vulcan_sk2.Vulcan_V));
                }
                catch (final IllegalArgumentException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (vulcan_t != null) {
                    return n4 != 0L;
                }
                if (n3 != 0) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex7) {
                throw a(ex7);
            }
        }
        long n4 = true ? 1 : 0;
        return n4 != 0L;
        n4 = (false ? 1 : 0);
        return n4 != 0L;
    }
    
    public int hashCode() {
        final long n = Vulcan_sk.a ^ 0x37F338AD6141L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0030: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = this.Vulcan_a);
                if (vulcan_t != null) {
                    return n3;
                }
                if (n2 == 0) {
                    break Label_0030;
                }
                return this.Vulcan_a;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    this.Vulcan_a = 17;
                    this.Vulcan_a = 37 * this.Vulcan_a + this.getClass().hashCode();
                    this.Vulcan_a = 37 * this.Vulcan_a + (int)(this.Vulcan_W ^ this.Vulcan_W >> 32);
                    this.Vulcan_a = 37 * this.Vulcan_a + (int)(this.Vulcan_V ^ this.Vulcan_V >> 32);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_a;
    }
    
    public String toString() {
        final long n = Vulcan_sk.a ^ 0x3619B19B7DEAL;
        final long value = n ^ 0x7A400EDC40E6L;
        final long n2 = n ^ 0x5281D07BEF9BL;
        final long n3 = n ^ 0x443D5D7D36FAL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        String vulcan_x = null;
        Label_0286: {
            try {
                vulcan_x = this.Vulcan_x;
                if (vulcan_t != null) {
                    return vulcan_x;
                }
                if (vulcan_x != null) {
                    break Label_0286;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final Vulcan__R vulcan__R = new Vulcan__R(32);
            vulcan__R.Vulcan_J(new Object[] { new Long(value), Vulcan_sk.d[0] });
            vulcan__R.Vulcan_k2(new Object[] { new Long(this.Vulcan_W), new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(44), new Long(n3) });
            vulcan__R.Vulcan_k2(new Object[] { new Long(this.Vulcan_V), new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(93), new Long(n3) });
            this.Vulcan_x = vulcan__R.toString();
        }
        final String vulcan_x2 = this.Vulcan_x;
        return vulcan_x;
    }
    
    public long[] Vulcan_K(final Object[] array) {
        final long n = Vulcan_sk.a ^ (long)array[0];
        final long[] array2 = new long[(int)(this.Vulcan_V - this.Vulcan_W + 1L)];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int i = 0;
        final AbstractCheck[] array3 = vulcan_t;
        long[] array4 = null;
    Label_0042:
        while (i < array2.length) {
            try {
                do {
                    if (n > 0L) {
                        array4 = array2;
                        if (array3 != null) {
                            return array4;
                        }
                        array4[i] = this.Vulcan_W + i;
                        ++i;
                    }
                    if (array3 != null) {
                        continue;
                    }
                    continue Label_0042;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            break;
        }
        return array4;
    }
    
    static {
        a = Vulcan_a.a(1314122178574538300L, 3885367459428286975L, null).a(62875246699906L);
        final String[] d2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = ".\tS\u0017\u0010\u000f\u001b(\u0000XP\u001b!R\u001e\rOP\u0018!L\bHS\u001f\u0001t]\u0019HS\u0005\u00198\u001c(\u0000XP\u001b!R\u001e\rO\u0003U9J\u000f\u001c\u001d\u001e\u001a \u001f\u001e\r\u001d\u001e\u00008S").length();
        int char1 = 6;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 42);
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
                            case 0 -> 86;
                            case 1 -> 66;
                            case 2 -> 23;
                            case 3 -> 90;
                            case 4 -> 95;
                            case 5 -> 126;
                            default -> 21;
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
        d = d2;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
