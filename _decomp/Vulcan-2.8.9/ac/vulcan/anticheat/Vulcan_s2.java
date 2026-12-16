// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.Serializable;

public final class Vulcan_s2 extends Vulcan_si implements Serializable
{
    private static final long serialVersionUID = 71849363892730L;
    private final int Vulcan_M;
    private final int Vulcan_J;
    private transient Integer Vulcan_X;
    private transient Integer Vulcan_i;
    private transient int Vulcan_v;
    private transient String Vulcan_o;
    private static final long a;
    private static final String[] d;
    
    public Vulcan_s2(final int n) {
        this.Vulcan_X = null;
        this.Vulcan_i = null;
        this.Vulcan_v = 0;
        this.Vulcan_o = null;
        this.Vulcan_M = n;
        this.Vulcan_J = n;
    }
    
    public Vulcan_s2(final Number n) {
        final long n2 = Vulcan_s2.a ^ 0x70D74FD3F022L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final AbstractCheck[] array = vulcan_t;
        Label_0099: {
            Number n3 = null;
            Label_0070: {
                Label_0053: {
                    try {
                        this.Vulcan_X = null;
                        this.Vulcan_i = null;
                        this.Vulcan_v = 0;
                        this.Vulcan_o = null;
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
                            throw new IllegalArgumentException(Vulcan_s2.d[0]);
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    this.Vulcan_M = n.intValue();
                    this.Vulcan_J = n.intValue();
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
                if (!(n3 instanceof Integer)) {
                    return;
                }
                this.Vulcan_X = (Integer)n;
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        this.Vulcan_i = (Integer)n;
    }
    
    public Vulcan_s2(final int p0, final int p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          67894006867137
        //     6: lxor           
        //     7: lstore_3       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_0        
        //    12: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    15: aload_0        
        //    16: aconst_null    
        //    17: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_X:Ljava/lang/Integer;
        //    20: aload_0        
        //    21: aconst_null    
        //    22: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_i:Ljava/lang/Integer;
        //    25: aload_0        
        //    26: iconst_0       
        //    27: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_v:I
        //    30: astore          5
        //    32: aload_0        
        //    33: aconst_null    
        //    34: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_o:Ljava/lang/String;
        //    37: aload           5
        //    39: ifnonnull       88
        //    42: iload_2        
        //    43: iload_1        
        //    44: if_icmpge       76
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    53: athrow         
        //    54: aload_0        
        //    55: iload_2        
        //    56: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    59: aload_0        
        //    60: iload_1        
        //    61: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //    64: aload           5
        //    66: ifnull          93
        //    69: goto            76
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    75: athrow         
        //    76: aload_0        
        //    77: iload_1        
        //    78: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iload_2        
        //    90: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //    93: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  32     47     50     54     Ljava/lang/IllegalArgumentException;
        //  42     69     72     76     Ljava/lang/IllegalArgumentException;
        //  54     81     84     88     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0054:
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
    
    public Vulcan_s2(final Number p0, final Number p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          2297387862540
        //     6: lxor           
        //     7: lstore_3       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_0        
        //    12: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    15: aload_0        
        //    16: aconst_null    
        //    17: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_X:Ljava/lang/Integer;
        //    20: aload_0        
        //    21: aconst_null    
        //    22: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_i:Ljava/lang/Integer;
        //    25: astore          5
        //    27: aload_0        
        //    28: iconst_0       
        //    29: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_v:I
        //    32: aload_0        
        //    33: aconst_null    
        //    34: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_o:Ljava/lang/String;
        //    37: aload_1        
        //    38: aload           5
        //    40: ifnonnull       54
        //    43: ifnull          69
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    52: athrow         
        //    53: aload_2        
        //    54: aload           5
        //    56: ifnonnull       87
        //    59: ifnonnull       86
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    68: athrow         
        //    69: new             Ljava/lang/IllegalArgumentException;
        //    72: dup            
        //    73: getstatic       ac/vulcan/anticheat/Vulcan_s2.d:[Ljava/lang/String;
        //    76: iconst_1       
        //    77: aaload         
        //    78: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    81: athrow         
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    85: athrow         
        //    86: aload_1        
        //    87: invokevirtual   java/lang/Number.intValue:()I
        //    90: istore          6
        //    92: aload_2        
        //    93: invokevirtual   java/lang/Number.intValue:()I
        //    96: istore          7
        //    98: iload           7
        //   100: aload           5
        //   102: ifnonnull       220
        //   105: iload           6
        //   107: if_icmpge       197
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   116: athrow         
        //   117: aload_0        
        //   118: iload           7
        //   120: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //   123: aload_0        
        //   124: iload           6
        //   126: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //   129: aload_2        
        //   130: instanceof      Ljava/lang/Integer;
        //   133: aload           5
        //   135: ifnonnull       174
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   144: athrow         
        //   145: ifeq            170
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   154: athrow         
        //   155: aload_0        
        //   156: aload_2        
        //   157: checkcast       Ljava/lang/Integer;
        //   160: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_X:Ljava/lang/Integer;
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   169: athrow         
        //   170: aload_1        
        //   171: instanceof      Ljava/lang/Integer;
        //   174: ifeq            272
        //   177: aload_0        
        //   178: aload_1        
        //   179: checkcast       Ljava/lang/Integer;
        //   182: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_i:Ljava/lang/Integer;
        //   185: aload           5
        //   187: ifnull          272
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   196: athrow         
        //   197: aload_0        
        //   198: iload           6
        //   200: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //   203: aload_0        
        //   204: iload           7
        //   206: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //   209: aload_1        
        //   210: instanceof      Ljava/lang/Integer;
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   219: athrow         
        //   220: aload           5
        //   222: ifnonnull       254
        //   225: ifeq            250
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   234: athrow         
        //   235: aload_0        
        //   236: aload_1        
        //   237: checkcast       Ljava/lang/Integer;
        //   240: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_X:Ljava/lang/Integer;
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   249: athrow         
        //   250: aload_2        
        //   251: instanceof      Ljava/lang/Integer;
        //   254: ifeq            272
        //   257: aload_0        
        //   258: aload_2        
        //   259: checkcast       Ljava/lang/Integer;
        //   262: putfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_i:Ljava/lang/Integer;
        //   265: goto            272
        //   268: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   271: athrow         
        //   272: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  27     46     49     53     Ljava/lang/IllegalArgumentException;
        //  54     62     65     69     Ljava/lang/IllegalArgumentException;
        //  59     82     82     86     Ljava/lang/IllegalArgumentException;
        //  98     110    113    117    Ljava/lang/IllegalArgumentException;
        //  105    138    141    145    Ljava/lang/IllegalArgumentException;
        //  117    148    151    155    Ljava/lang/IllegalArgumentException;
        //  145    163    166    170    Ljava/lang/IllegalArgumentException;
        //  174    190    193    197    Ljava/lang/IllegalArgumentException;
        //  177    213    216    220    Ljava/lang/IllegalArgumentException;
        //  220    228    231    235    Ljava/lang/IllegalArgumentException;
        //  225    243    246    250    Ljava/lang/IllegalArgumentException;
        //  254    265    268    272    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0117:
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
            Integer n;
            try {
                final Integer n2;
                n = (n2 = this.Vulcan_X);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_X;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_X = new Integer(this.Vulcan_M);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_X;
    }
    
    public long Vulcan_B(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_M;
    }
    
    public int Vulcan_l(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_M;
    }
    
    public double Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_M;
    }
    
    public float Vulcan_T(final Object[] array) {
        ((Long)array[0]).longValue();
        return (float)this.Vulcan_M;
    }
    
    public Number Vulcan_d(final Object[] array) {
        ((Long)array[0]).longValue();
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0036: {
            Integer n;
            try {
                final Integer n2;
                n = (n2 = this.Vulcan_i);
                if (vulcan_t != null) {
                    return n2;
                }
                if (n == null) {
                    break Label_0036;
                }
                return this.Vulcan_i;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n == null) {
                    this.Vulcan_i = new Integer(this.Vulcan_J);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_i;
    }
    
    public long Vulcan_w(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_J;
    }
    
    public int Vulcan_Q(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_J;
    }
    
    public double Vulcan_N(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_J;
    }
    
    public float Vulcan_v(final Object[] array) {
        ((Long)array[0]).longValue();
        return (float)this.Vulcan_J;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        final Number n = (Number)array[0];
        final long value = (long)array[1] ^ 0x4D32D44A85F4L;
        try {
            if (n == null) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex) {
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
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    26: astore          5
        //    28: iload           4
        //    30: aload_0        
        //    31: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    34: aload           5
        //    36: ifnonnull       74
        //    39: if_icmplt       81
        //    42: goto            49
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    48: athrow         
        //    49: iload           4
        //    51: aload           5
        //    53: ifnonnull       78
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    62: athrow         
        //    63: aload_0        
        //    64: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    73: athrow         
        //    74: if_icmpgt       81
        //    77: iconst_1       
        //    78: goto            82
        //    81: iconst_0       
        //    82: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  28     42     45     49     Ljava/lang/IllegalArgumentException;
        //  39     56     59     63     Ljava/lang/IllegalArgumentException;
        //  49     67     70     74     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    public boolean Vulcan_u(final Object[] array) {
        final Vulcan_si vulcan_si = (Vulcan_si)array[0];
        final long longValue;
        final long n = longValue = (long)array[1];
        final long n2 = longValue ^ 0x73F3174DA261L;
        final long value = longValue ^ 0x184525B951C9L;
        final long value2 = longValue ^ 0xFEC8D89334DL;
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
            boolean vulcan_E2 = false;
            boolean vulcan_E = false;
            AbstractCheck[] array2 = null;
            Label_0144: {
                boolean b;
                try {
                    b = (vulcan_E = (vulcan_E2 = this.Vulcan_E(new Object[] { new Integer(vulcan_si.Vulcan_l(new Object[] { new Long(value2) })), new Long(n2) })));
                    array2 = vulcan_t;
                    if (n < 0L) {
                        break Label_0215;
                    }
                    if (array2 != null) {
                        break Label_0215;
                    }
                    if (b) {
                        break Label_0144;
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
                    vulcan_E2 = (vulcan_E = this.Vulcan_E(new Object[] { new Integer(vulcan_si.Vulcan_Q(new Object[] { new Long(value) })), new Long(n2) }));
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (array2 != null) {
                    return vulcan_E2;
                }
                if (!vulcan_E) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        return true;
        vulcan_E2 = false;
        return vulcan_E2;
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
        //    22: ldc2_w          48830839054094
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          48830839054094
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          88471126691362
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
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    64: athrow         
        //    65: iconst_0       
        //    66: ireturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    70: athrow         
        //    71: aload           4
        //    73: aload_0        
        //    74: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    77: lload           7
        //    79: iconst_2       
        //    80: anewarray       Ljava/lang/Object;
        //    83: dup_x2         
        //    84: dup_x2         
        //    85: pop            
        //    86: new             Ljava/lang/Long;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokespecial   java/lang/Long.<init>:(J)V
        //    95: iconst_1       
        //    96: swap           
        //    97: aastore        
        //    98: dup_x1         
        //    99: swap           
        //   100: new             Ljava/lang/Integer;
        //   103: dup_x1         
        //   104: swap           
        //   105: invokespecial   java/lang/Integer.<init>:(I)V
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_E:([Ljava/lang/Object;)Z
        //   114: aload           11
        //   116: ifnonnull       281
        //   119: ifne            280
        //   122: goto            129
        //   125: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   128: athrow         
        //   129: aload           4
        //   131: aload_0        
        //   132: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //   135: lload           7
        //   137: iconst_2       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x2         
        //   142: dup_x2         
        //   143: pop            
        //   144: new             Ljava/lang/Long;
        //   147: dup_x2         
        //   148: dup_x2         
        //   149: pop            
        //   150: invokespecial   java/lang/Long.<init>:(J)V
        //   153: iconst_1       
        //   154: swap           
        //   155: aastore        
        //   156: dup_x1         
        //   157: swap           
        //   158: new             Ljava/lang/Integer;
        //   161: dup_x1         
        //   162: swap           
        //   163: invokespecial   java/lang/Integer.<init>:(I)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_E:([Ljava/lang/Object;)Z
        //   172: aload           11
        //   174: ifnonnull       281
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: ifne            280
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   193: athrow         
        //   194: aload_0        
        //   195: aload           4
        //   197: lload           9
        //   199: iconst_1       
        //   200: anewarray       Ljava/lang/Object;
        //   203: dup_x2         
        //   204: dup_x2         
        //   205: pop            
        //   206: new             Ljava/lang/Long;
        //   209: dup_x2         
        //   210: dup_x2         
        //   211: pop            
        //   212: invokespecial   java/lang/Long.<init>:(J)V
        //   215: iconst_0       
        //   216: swap           
        //   217: aastore        
        //   218: invokevirtual   ac/vulcan/anticheat/Vulcan_si.Vulcan_l:([Ljava/lang/Object;)I
        //   221: lload           5
        //   223: iconst_2       
        //   224: anewarray       Ljava/lang/Object;
        //   227: dup_x2         
        //   228: dup_x2         
        //   229: pop            
        //   230: new             Ljava/lang/Long;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokespecial   java/lang/Long.<init>:(J)V
        //   239: iconst_1       
        //   240: swap           
        //   241: aastore        
        //   242: dup_x1         
        //   243: swap           
        //   244: new             Ljava/lang/Integer;
        //   247: dup_x1         
        //   248: swap           
        //   249: invokespecial   java/lang/Integer.<init>:(I)V
        //   252: iconst_0       
        //   253: swap           
        //   254: aastore        
        //   255: invokevirtual   ac/vulcan/anticheat/Vulcan_s2.Vulcan_E:([Ljava/lang/Object;)Z
        //   258: aload           11
        //   260: ifnonnull       281
        //   263: goto            270
        //   266: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   269: athrow         
        //   270: ifeq            284
        //   273: goto            280
        //   276: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   279: athrow         
        //   280: iconst_1       
        //   281: goto            285
        //   284: iconst_0       
        //   285: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  48     58     61     65     Ljava/lang/IllegalArgumentException;
        //  55     67     67     71     Ljava/lang/IllegalArgumentException;
        //  73     122    125    129    Ljava/lang/IllegalArgumentException;
        //  119    177    180    184    Ljava/lang/IllegalArgumentException;
        //  129    187    190    194    Ljava/lang/IllegalArgumentException;
        //  184    263    266    270    Ljava/lang/IllegalArgumentException;
        //  194    273    276    280    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
        //     3: ldc2_w          109696881860972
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
        //    26: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    35: athrow         
        //    36: aload_1        
        //    37: aload           4
        //    39: ifnonnull       62
        //    42: instanceof      Lac/vulcan/anticheat/Vulcan_s2;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lac/vulcan/anticheat/Vulcan_s2;
        //    65: astore          5
        //    67: aload_0        
        //    68: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    71: aload           5
        //    73: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_M:I
        //    76: aload           4
        //    78: ifnonnull       119
        //    81: if_icmpne       126
        //    84: goto            91
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    90: athrow         
        //    91: aload_0        
        //    92: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //    95: aload           4
        //    97: ifnonnull       123
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   106: athrow         
        //   107: aload           5
        //   109: getfield        ac/vulcan/anticheat/Vulcan_s2.Vulcan_J:I
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_s2.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   118: athrow         
        //   119: if_icmpne       126
        //   122: iconst_1       
        //   123: goto            127
        //   126: iconst_0       
        //   127: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  13     23     26     30     Ljava/lang/IllegalArgumentException;
        //  19     32     32     36     Ljava/lang/IllegalArgumentException;
        //  37     48     51     55     Ljava/lang/IllegalArgumentException;
        //  42     57     57     61     Ljava/lang/IllegalArgumentException;
        //  67     84     87     91     Ljava/lang/IllegalArgumentException;
        //  81     100    103    107    Ljava/lang/IllegalArgumentException;
        //  91     112    115    119    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0091:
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
        final long n = Vulcan_s2.a ^ 0x36A838344F32L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0030: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = this.Vulcan_v);
                if (vulcan_t != null) {
                    return n3;
                }
                if (n2 == 0) {
                    break Label_0030;
                }
                return this.Vulcan_v;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    this.Vulcan_v = 17;
                    this.Vulcan_v = 37 * this.Vulcan_v + this.getClass().hashCode();
                    this.Vulcan_v = 37 * this.Vulcan_v + this.Vulcan_M;
                    this.Vulcan_v = 37 * this.Vulcan_v + this.Vulcan_J;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_v;
    }
    
    public String toString() {
        final long n = Vulcan_s2.a ^ 0x8DA7AC5F236L;
        final long n2 = n ^ 0x1052EBAABA22L;
        final long value = n ^ 0x6B17848AE408L;
        final long n3 = n ^ 0x556AD72B9214L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        String vulcan_o = null;
        Label_0281: {
            try {
                vulcan_o = this.Vulcan_o;
                if (vulcan_t != null) {
                    return vulcan_o;
                }
                if (vulcan_o != null) {
                    break Label_0281;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final Vulcan__R vulcan__R = new Vulcan__R(32);
            vulcan__R.Vulcan_J(new Object[] { new Long(value), Vulcan_s2.d[2] });
            vulcan__R.Vulcan_Cu(new Object[] { new Integer(this.Vulcan_M), new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(44), new Long(n3) });
            vulcan__R.Vulcan_Cu(new Object[] { new Integer(this.Vulcan_J), new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(93), new Long(n3) });
            this.Vulcan_o = vulcan__R.toString();
        }
        final String vulcan_o2 = this.Vulcan_o;
        return vulcan_o;
    }
    
    public int[] Vulcan_z(final Object[] array) {
        final long n = Vulcan_s2.a ^ (long)array[0];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final int[] array2 = new int[this.Vulcan_J - this.Vulcan_M + 1];
        final AbstractCheck[] array3 = vulcan_t;
        int i = 0;
        int[] array4 = null;
    Label_0041:
        while (i < array2.length) {
            try {
                do {
                    if (n >= 0L) {
                        array4 = array2;
                        if (array3 != null) {
                            return array4;
                        }
                        array4[i] = this.Vulcan_M + i;
                        ++i;
                    }
                    if (array3 != null) {
                        continue;
                    }
                    continue Label_0041;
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
        a = Vulcan_a.a(-7373100442114588196L, 1667244282372481296L, null).a(270190996679753L);
        final String[] d2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "4*>\u000fwrj\u0002')\u000ftrt\u0014b5@m'e\u0005b5Zuk\u001c4*>\u000fwrj\u0002')\\9jr\u00136{Avs'\u0002'{Alkk\u00062#5H|\\").length();
        int char1 = 27;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 38);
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
                            case 0 -> 70;
                            case 1 -> 100;
                            case 2 -> 125;
                            case 3 -> 9;
                            case 4 -> 63;
                            case 5 -> 33;
                            default -> 33;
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
