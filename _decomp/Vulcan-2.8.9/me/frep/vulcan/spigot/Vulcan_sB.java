// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.Location;

public final class Vulcan_sB
{
    private double Vulcan_r;
    private double Vulcan_Z;
    private double Vulcan_o;
    private double Vulcan_j;
    private double Vulcan_p;
    private double Vulcan_J;
    private final long Vulcan_F;
    private static boolean Vulcan_Q;
    private static final long a;
    
    public Vulcan_sB(final double n, final double n2, final double n3) {
        this(n, n, n2, n2, n3, n3);
    }
    
    public Vulcan_sB(final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        final long n7 = Vulcan_sB.a ^ 0x5D8D6EDE772FL;
        this.Vulcan_F = System.currentTimeMillis();
        if (n < n2) {
            this.Vulcan_r = n;
            this.Vulcan_j = n2;
        }
        else {
            this.Vulcan_r = n2;
            this.Vulcan_j = n;
        }
        Label_0088: {
            try {
                if (n3 < n4) {
                    this.Vulcan_Z = n3;
                    this.Vulcan_p = n4;
                    break Label_0088;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            this.Vulcan_Z = n4;
            this.Vulcan_p = n3;
            try {
                if (n5 < n6) {
                    this.Vulcan_o = n5;
                    this.Vulcan_J = n6;
                    return;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_o = n6;
        this.Vulcan_J = n5;
    }
    
    public double Vulcan_K(final Object[] array) {
        final Location location = (Location)array[0];
        return Math.sqrt(Math.min(Math.pow(location.getX() - this.Vulcan_r, 2.0), Math.pow(location.getX() - this.Vulcan_j, 2.0)) + Math.min(Math.pow(location.getZ() - this.Vulcan_o, 2.0), Math.pow(location.getZ() - this.Vulcan_J, 2.0)));
    }
    
    public double Vulcan_s(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        return Math.sqrt(Math.min(Math.pow(doubleValue - this.Vulcan_r, 2.0), Math.pow(doubleValue - this.Vulcan_j, 2.0)) + Math.min(Math.pow(doubleValue2 - this.Vulcan_o, 2.0), Math.pow(doubleValue2 - this.Vulcan_J, 2.0)));
    }
    
    public double Vulcan_e(final Object[] array) {
        final Vulcan_sB vulcan_sB = (Vulcan_sB)array[0];
        return Math.sqrt(Math.min(Math.pow(vulcan_sB.Vulcan_r - this.Vulcan_r, 2.0), Math.pow(vulcan_sB.Vulcan_j - this.Vulcan_j, 2.0)) + Math.min(Math.pow(vulcan_sB.Vulcan_o - this.Vulcan_o, 2.0), Math.pow(vulcan_sB.Vulcan_J - this.Vulcan_J, 2.0)));
    }
    
    public Vulcan_sB Vulcan_h(final Object[] array) {
        final Vulcan_sB vulcan_sB = (Vulcan_sB)array[0];
        this.Vulcan_r += vulcan_sB.Vulcan_r;
        this.Vulcan_Z += vulcan_sB.Vulcan_Z;
        this.Vulcan_o += vulcan_sB.Vulcan_o;
        this.Vulcan_j += vulcan_sB.Vulcan_j;
        this.Vulcan_p += vulcan_sB.Vulcan_p;
        this.Vulcan_J += vulcan_sB.Vulcan_J;
        return this;
    }
    
    public Vulcan_sB Vulcan_p(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        this.Vulcan_r += doubleValue;
        this.Vulcan_Z += doubleValue2;
        this.Vulcan_o += doubleValue3;
        this.Vulcan_j += doubleValue;
        this.Vulcan_p += doubleValue2;
        this.Vulcan_J += doubleValue3;
        return this;
    }
    
    public Vulcan_sB Vulcan_u(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        this.Vulcan_r -= doubleValue;
        this.Vulcan_Z -= doubleValue2;
        this.Vulcan_o -= doubleValue3;
        this.Vulcan_j += doubleValue;
        this.Vulcan_p += doubleValue2;
        this.Vulcan_J += doubleValue3;
        return this;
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/World;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/util/function/Predicate;
        //    25: astore          5
        //    27: pop            
        //    28: getstatic       me/frep/vulcan/spigot/Vulcan_sB.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: lload_2        
        //    35: dup2           
        //    36: ldc2_w          102242890813618
        //    39: lxor           
        //    40: lstore          6
        //    42: dup2           
        //    43: ldc2_w          9049767430424
        //    46: lxor           
        //    47: lstore          8
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.Vulcan_b:()Z
        //    53: aload_0        
        //    54: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_r:D
        //    57: invokestatic    java/lang/Math.floor:(D)D
        //    60: d2i            
        //    61: istore          11
        //    63: aload_0        
        //    64: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_j:D
        //    67: invokestatic    java/lang/Math.ceil:(D)D
        //    70: d2i            
        //    71: istore          12
        //    73: aload_0        
        //    74: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_Z:D
        //    77: invokestatic    java/lang/Math.floor:(D)D
        //    80: d2i            
        //    81: istore          13
        //    83: istore          10
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_p:D
        //    89: invokestatic    java/lang/Math.ceil:(D)D
        //    92: d2i            
        //    93: istore          14
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_o:D
        //    99: invokestatic    java/lang/Math.floor:(D)D
        //   102: d2i            
        //   103: istore          15
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_J:D
        //   109: invokestatic    java/lang/Math.ceil:(D)D
        //   112: d2i            
        //   113: istore          16
        //   115: new             Ljava/util/LinkedList;
        //   118: dup            
        //   119: invokespecial   java/util/LinkedList.<init>:()V
        //   122: astore          17
        //   124: aload           17
        //   126: aload           4
        //   128: lload           8
        //   130: iload           11
        //   132: iload           13
        //   134: iload           15
        //   136: iconst_5       
        //   137: anewarray       Ljava/lang/Object;
        //   140: dup_x1         
        //   141: swap           
        //   142: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   145: iconst_4       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   153: iconst_3       
        //   154: swap           
        //   155: aastore        
        //   156: dup_x1         
        //   157: swap           
        //   158: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   161: iconst_2       
        //   162: swap           
        //   163: aastore        
        //   164: dup_x2         
        //   165: dup_x2         
        //   166: pop            
        //   167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   170: iconst_1       
        //   171: swap           
        //   172: aastore        
        //   173: dup_x1         
        //   174: swap           
        //   175: iconst_0       
        //   176: swap           
        //   177: aastore        
        //   178: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_H:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   181: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   186: pop            
        //   187: iload           11
        //   189: istore          18
        //   191: iload           18
        //   193: iload           12
        //   195: if_icmpge       353
        //   198: iload           13
        //   200: iload           10
        //   202: lload_2        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: ifle            394
        //   208: ifeq            391
        //   211: istore          19
        //   213: iload           19
        //   215: iload           14
        //   217: if_icmpge       339
        //   220: iload           15
        //   222: iload           10
        //   224: ifeq            193
        //   227: istore          20
        //   229: iload           20
        //   231: iload           16
        //   233: if_icmpge       331
        //   236: aload           17
        //   238: aload           4
        //   240: lload           8
        //   242: iload           18
        //   244: iload           19
        //   246: iload           20
        //   248: iconst_5       
        //   249: anewarray       Ljava/lang/Object;
        //   252: dup_x1         
        //   253: swap           
        //   254: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   257: iconst_4       
        //   258: swap           
        //   259: aastore        
        //   260: dup_x1         
        //   261: swap           
        //   262: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   265: iconst_3       
        //   266: swap           
        //   267: aastore        
        //   268: dup_x1         
        //   269: swap           
        //   270: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   273: iconst_2       
        //   274: swap           
        //   275: aastore        
        //   276: dup_x2         
        //   277: dup_x2         
        //   278: pop            
        //   279: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   282: iconst_1       
        //   283: swap           
        //   284: aastore        
        //   285: dup_x1         
        //   286: swap           
        //   287: iconst_0       
        //   288: swap           
        //   289: aastore        
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_H:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   293: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   298: pop            
        //   299: iinc            20, 1
        //   302: iload           10
        //   304: lload_2        
        //   305: lconst_0       
        //   306: lcmp           
        //   307: iflt            336
        //   310: ifeq            334
        //   313: iload           10
        //   315: ifne            229
        //   318: lload_2        
        //   319: lconst_0       
        //   320: lcmp           
        //   321: iflt            302
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: iinc            19, 1
        //   334: iload           10
        //   336: ifne            213
        //   339: iinc            18, 1
        //   342: iload           10
        //   344: lload_2        
        //   345: lconst_0       
        //   346: lcmp           
        //   347: ifle            222
        //   350: ifne            191
        //   353: lload_2        
        //   354: lconst_0       
        //   355: lcmp           
        //   356: ifle            198
        //   359: lload           6
        //   361: aload           17
        //   363: aload           5
        //   365: iconst_3       
        //   366: anewarray       Ljava/lang/Object;
        //   369: dup_x1         
        //   370: swap           
        //   371: iconst_2       
        //   372: swap           
        //   373: aastore        
        //   374: dup_x1         
        //   375: swap           
        //   376: iconst_1       
        //   377: swap           
        //   378: aastore        
        //   379: dup_x2         
        //   380: dup_x2         
        //   381: pop            
        //   382: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   385: iconst_0       
        //   386: swap           
        //   387: aastore        
        //   388: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   391: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   394: lload_2        
        //   395: lconst_0       
        //   396: lcmp           
        //   397: ifle            405
        //   400: ifne            427
        //   403: iload           10
        //   405: ifeq            423
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: iconst_0       
        //   416: goto            424
        //   419: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: iconst_1       
        //   424: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.Vulcan_n:(Z)V
        //   427: ireturn        
        //    StackMapTable: 00 16 FF 00 BF 00 10 07 00 02 07 00 8C 04 07 00 62 07 00 64 04 04 01 01 01 01 01 01 01 07 00 74 01 00 00 41 01 04 FC 00 0E 01 48 01 FC 00 06 01 FB 00 48 58 07 00 18 03 02 41 01 FA 00 02 FA 00 0D 65 01 FF 00 02 00 10 07 00 02 07 00 8C 04 07 00 62 07 00 64 04 04 01 01 01 01 01 01 01 07 00 74 01 00 02 01 01 FF 00 0A 00 10 07 00 02 07 00 8C 04 07 00 62 07 00 64 04 04 01 01 01 01 01 01 01 07 00 74 01 00 02 01 01 45 07 00 18 43 01 43 07 00 18 43 01 FF 00 00 00 10 07 00 02 07 00 8C 04 07 00 62 07 00 64 04 04 01 01 01 01 01 01 01 07 00 74 01 00 02 01 01 42 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  236    318    327    331    Ljava/lang/RuntimeException;
        //  391    408    411    415    Ljava/lang/RuntimeException;
        //  403    419    419    423    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0405:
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
    
    public double Vulcan_Z(final Object[] array) {
        return (this.Vulcan_r + this.Vulcan_j) / 2.0;
    }
    
    public double Vulcan_b(final Object[] array) {
        return (this.Vulcan_Z + this.Vulcan_p) / 2.0;
    }
    
    public double Vulcan_I(final Object[] array) {
        return (this.Vulcan_o + this.Vulcan_J) / 2.0;
    }
    
    private boolean Vulcan_H(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_J vulcan_J = (Vulcan_J)array[1];
        final long n = Vulcan_sB.a ^ longValue;
        final boolean vulcan_T = Vulcan_T();
        Label_0188: {
            double n6 = 0.0;
            double n5 = 0.0;
            Label_0167: {
                double n4 = 0.0;
                Label_0146: {
                    Label_0125: {
                        int n3 = 0;
                        Label_0104: {
                            boolean b = false;
                            Label_0083: {
                                int n2 = 0;
                                Label_0050: {
                                    Vulcan_J vulcan_J2;
                                    try {
                                        vulcan_J2 = vulcan_J;
                                        if (vulcan_T) {
                                            break Label_0050;
                                        }
                                        if (vulcan_J2 == null) {
                                            return false;
                                        }
                                    }
                                    catch (final RuntimeException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        n2 = (n3 = (int)(n4 = (n5 = (n6 = dcmpl(vulcan_J2.Vulcan_f(new Object[0]), this.Vulcan_Z)))));
                                        final boolean b3;
                                        final boolean b2;
                                        b = (b2 = (b3 = vulcan_T));
                                        if (n < 0L) {
                                            break Label_0104;
                                        }
                                        if (b) {
                                            break Label_0104;
                                        }
                                        if (n2 >= 0) {
                                            break Label_0083;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    if (n2 < 0) {
                                        return false;
                                    }
                                    n4 = (n3 = (int)(n5 = (n6 = dcmpg(vulcan_J.Vulcan_f(new Object[0]), this.Vulcan_p))));
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                final boolean b2;
                                final boolean b3 = b2 = vulcan_T;
                                if (n < 0L) {
                                    break Label_0146;
                                }
                                if (b) {
                                    break Label_0146;
                                }
                                if (n3 <= 0) {
                                    break Label_0125;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (n3 > 0) {
                                return false;
                            }
                            n5 = (n4 = (n6 = dcmpl(vulcan_J.Vulcan_Q(new Object[0]), this.Vulcan_o)));
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        final boolean b2;
                        final boolean b3 = b2 = vulcan_T;
                        if (n < 0L) {
                            break Label_0188;
                        }
                        if (b2) {
                            break Label_0188;
                        }
                        if (n4 >= 0) {
                            break Label_0167;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (n4 < 0) {
                        return false;
                    }
                    n6 = (n5 = dcmpg(vulcan_J.Vulcan_Q(new Object[0]), this.Vulcan_J));
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            try {
                final boolean b3 = vulcan_T;
                if (b3) {
                    return n6 != 0.0;
                }
                if (n5 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex8) {
                throw a(ex8);
            }
        }
        double n6 = true ? 1 : 0;
        return n6 != 0.0;
        n6 = (false ? 1 : 0);
        return n6 != 0.0;
    }
    
    private boolean Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_J vulcan_J = (Vulcan_J)array[1];
        final long n = Vulcan_sB.a ^ longValue;
        final boolean vulcan_T = Vulcan_T();
        Label_0188: {
            double n6 = 0.0;
            double n5 = 0.0;
            Label_0167: {
                double n4 = 0.0;
                Label_0146: {
                    Label_0125: {
                        int n3 = 0;
                        Label_0104: {
                            boolean b = false;
                            Label_0083: {
                                int n2 = 0;
                                Label_0050: {
                                    Vulcan_J vulcan_J2;
                                    try {
                                        vulcan_J2 = vulcan_J;
                                        if (vulcan_T) {
                                            break Label_0050;
                                        }
                                        if (vulcan_J2 == null) {
                                            return false;
                                        }
                                    }
                                    catch (final RuntimeException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        n2 = (n3 = (int)(n4 = (n5 = (n6 = dcmpl(vulcan_J2.Vulcan_O(new Object[0]), this.Vulcan_r)))));
                                        final boolean b3;
                                        final boolean b2;
                                        b = (b2 = (b3 = vulcan_T));
                                        if (n <= 0L) {
                                            break Label_0104;
                                        }
                                        if (b) {
                                            break Label_0104;
                                        }
                                        if (n2 >= 0) {
                                            break Label_0083;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    if (n2 < 0) {
                                        return false;
                                    }
                                    n4 = (n3 = (int)(n5 = (n6 = dcmpg(vulcan_J.Vulcan_O(new Object[0]), this.Vulcan_j))));
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                final boolean b2;
                                final boolean b3 = b2 = vulcan_T;
                                if (n <= 0L) {
                                    break Label_0146;
                                }
                                if (b) {
                                    break Label_0146;
                                }
                                if (n3 <= 0) {
                                    break Label_0125;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (n3 > 0) {
                                return false;
                            }
                            n5 = (n4 = (n6 = dcmpl(vulcan_J.Vulcan_Q(new Object[0]), this.Vulcan_o)));
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        final boolean b2;
                        final boolean b3 = b2 = vulcan_T;
                        if (n < 0L) {
                            break Label_0188;
                        }
                        if (b2) {
                            break Label_0188;
                        }
                        if (n4 >= 0) {
                            break Label_0167;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (n4 < 0) {
                        return false;
                    }
                    n6 = (n5 = dcmpg(vulcan_J.Vulcan_Q(new Object[0]), this.Vulcan_J));
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            try {
                final boolean b3 = vulcan_T;
                if (b3) {
                    return n6 != 0.0;
                }
                if (n5 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex8) {
                throw a(ex8);
            }
        }
        double n6 = true ? 1 : 0;
        return n6 != 0.0;
        n6 = (false ? 1 : 0);
        return n6 != 0.0;
    }
    
    private boolean Vulcan_d(final Object[] array) {
        final Vulcan_J vulcan_J = (Vulcan_J)array[0];
        final long n = Vulcan_sB.a ^ (long)array[1];
        final boolean vulcan_T = Vulcan_T();
        Label_0182: {
            double n6 = 0.0;
            double n5 = 0.0;
            Label_0162: {
                double n4 = 0.0;
                Label_0141: {
                    Label_0121: {
                        int n3 = 0;
                        Label_0100: {
                            boolean b = false;
                            Label_0080: {
                                int n2 = 0;
                                Label_0047: {
                                    Vulcan_J vulcan_J2;
                                    try {
                                        vulcan_J2 = vulcan_J;
                                        if (vulcan_T) {
                                            break Label_0047;
                                        }
                                        if (vulcan_J2 == null) {
                                            return false;
                                        }
                                    }
                                    catch (final RuntimeException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        n2 = (n3 = (int)(n4 = (n5 = (n6 = dcmpl(vulcan_J2.Vulcan_O(new Object[0]), this.Vulcan_r)))));
                                        final boolean b3;
                                        final boolean b2;
                                        b = (b2 = (b3 = vulcan_T));
                                        if (n <= 0L) {
                                            break Label_0100;
                                        }
                                        if (b) {
                                            break Label_0100;
                                        }
                                        if (n2 >= 0) {
                                            break Label_0080;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    if (n2 < 0) {
                                        return false;
                                    }
                                    n4 = (n3 = (int)(n5 = (n6 = dcmpg(vulcan_J.Vulcan_O(new Object[0]), this.Vulcan_j))));
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                final boolean b2;
                                final boolean b3 = b2 = vulcan_T;
                                if (n <= 0L) {
                                    break Label_0141;
                                }
                                if (b) {
                                    break Label_0141;
                                }
                                if (n3 <= 0) {
                                    break Label_0121;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (n3 > 0) {
                                return false;
                            }
                            n5 = (n4 = (n6 = dcmpl(vulcan_J.Vulcan_f(new Object[0]), this.Vulcan_Z)));
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        final boolean b2;
                        final boolean b3 = b2 = vulcan_T;
                        if (n < 0L) {
                            break Label_0182;
                        }
                        if (b2) {
                            break Label_0182;
                        }
                        if (n4 >= 0) {
                            break Label_0162;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (n4 < 0) {
                        return false;
                    }
                    n6 = (n5 = dcmpg(vulcan_J.Vulcan_f(new Object[0]), this.Vulcan_p));
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            try {
                final boolean b3 = vulcan_T;
                if (b3) {
                    return n6 != 0.0;
                }
                if (n5 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex8) {
                throw a(ex8);
            }
        }
        double n6 = true ? 1 : 0;
        return n6 != 0.0;
        n6 = (false ? 1 : 0);
        return n6 != 0.0;
    }
    
    public Vulcan_h Vulcan_c(final Object[] p0) {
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
        //    10: lstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Lme/frep/vulcan/spigot/Vulcan_J;
        //    18: astore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Lme/frep/vulcan/spigot/Vulcan_J;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan_sB.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          132496164479649
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          117241546023994
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          129222330682547
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          5262928569141
        //    62: lxor           
        //    63: lstore          12
        //    65: dup2           
        //    66: ldc2_w          109822302701139
        //    69: lxor           
        //    70: lstore          14
        //    72: dup2           
        //    73: ldc2_w          64419219168110
        //    76: lxor           
        //    77: lstore          16
        //    79: pop2           
        //    80: aload_2        
        //    81: aload_3        
        //    82: aload_0        
        //    83: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_r:D
        //    86: lload           14
        //    88: iconst_3       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x2         
        //    93: dup_x2         
        //    94: pop            
        //    95: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    98: iconst_2       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x2         
        //   102: dup_x2         
        //   103: pop            
        //   104: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   107: iconst_1       
        //   108: swap           
        //   109: aastore        
        //   110: dup_x1         
        //   111: swap           
        //   112: iconst_0       
        //   113: swap           
        //   114: aastore        
        //   115: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   118: astore          20
        //   120: aload_2        
        //   121: aload_3        
        //   122: aload_0        
        //   123: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_j:D
        //   126: lload           14
        //   128: iconst_3       
        //   129: anewarray       Ljava/lang/Object;
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   138: iconst_2       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x2         
        //   142: dup_x2         
        //   143: pop            
        //   144: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   147: iconst_1       
        //   148: swap           
        //   149: aastore        
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   158: astore          21
        //   160: aload_2        
        //   161: aload_3        
        //   162: aload_0        
        //   163: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_Z:D
        //   166: lload           12
        //   168: dup2_x2        
        //   169: pop2           
        //   170: iconst_3       
        //   171: anewarray       Ljava/lang/Object;
        //   174: dup_x2         
        //   175: dup_x2         
        //   176: pop            
        //   177: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   180: iconst_2       
        //   181: swap           
        //   182: aastore        
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   189: iconst_1       
        //   190: swap           
        //   191: aastore        
        //   192: dup_x1         
        //   193: swap           
        //   194: iconst_0       
        //   195: swap           
        //   196: aastore        
        //   197: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_o:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   200: astore          22
        //   202: aload_2        
        //   203: aload_3        
        //   204: aload_0        
        //   205: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_p:D
        //   208: lload           12
        //   210: dup2_x2        
        //   211: pop2           
        //   212: iconst_3       
        //   213: anewarray       Ljava/lang/Object;
        //   216: dup_x2         
        //   217: dup_x2         
        //   218: pop            
        //   219: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   222: iconst_2       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x2         
        //   226: dup_x2         
        //   227: pop            
        //   228: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   231: iconst_1       
        //   232: swap           
        //   233: aastore        
        //   234: dup_x1         
        //   235: swap           
        //   236: iconst_0       
        //   237: swap           
        //   238: aastore        
        //   239: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_o:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   242: astore          23
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.Vulcan_b:()Z
        //   247: aload_2        
        //   248: aload_3        
        //   249: aload_0        
        //   250: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_o:D
        //   253: lload           16
        //   255: iconst_3       
        //   256: anewarray       Ljava/lang/Object;
        //   259: dup_x2         
        //   260: dup_x2         
        //   261: pop            
        //   262: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   265: iconst_2       
        //   266: swap           
        //   267: aastore        
        //   268: dup_x2         
        //   269: dup_x2         
        //   270: pop            
        //   271: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   274: iconst_1       
        //   275: swap           
        //   276: aastore        
        //   277: dup_x1         
        //   278: swap           
        //   279: iconst_0       
        //   280: swap           
        //   281: aastore        
        //   282: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_M:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   285: astore          24
        //   287: istore          18
        //   289: aload_2        
        //   290: aload_3        
        //   291: aload_0        
        //   292: getfield        me/frep/vulcan/spigot/Vulcan_sB.Vulcan_J:D
        //   295: lload           16
        //   297: iconst_3       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x2         
        //   302: dup_x2         
        //   303: pop            
        //   304: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   307: iconst_2       
        //   308: swap           
        //   309: aastore        
        //   310: dup_x2         
        //   311: dup_x2         
        //   312: pop            
        //   313: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   316: iconst_1       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x1         
        //   320: swap           
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_M:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_J;
        //   327: astore          25
        //   329: aload_0        
        //   330: lload           8
        //   332: aload           20
        //   334: iconst_2       
        //   335: anewarray       Ljava/lang/Object;
        //   338: dup_x1         
        //   339: swap           
        //   340: iconst_1       
        //   341: swap           
        //   342: aastore        
        //   343: dup_x2         
        //   344: dup_x2         
        //   345: pop            
        //   346: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   349: iconst_0       
        //   350: swap           
        //   351: aastore        
        //   352: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_H:([Ljava/lang/Object;)Z
        //   355: iload           18
        //   357: ifeq            399
        //   360: ifne            373
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: aconst_null    
        //   371: astore          20
        //   373: aload_0        
        //   374: lload           8
        //   376: aload           21
        //   378: iconst_2       
        //   379: anewarray       Ljava/lang/Object;
        //   382: dup_x1         
        //   383: swap           
        //   384: iconst_1       
        //   385: swap           
        //   386: aastore        
        //   387: dup_x2         
        //   388: dup_x2         
        //   389: pop            
        //   390: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   393: iconst_0       
        //   394: swap           
        //   395: aastore        
        //   396: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_H:([Ljava/lang/Object;)Z
        //   399: iload           18
        //   401: lload           4
        //   403: lconst_0       
        //   404: lcmp           
        //   405: ifle            452
        //   408: ifeq            450
        //   411: ifne            424
        //   414: goto            421
        //   417: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   420: athrow         
        //   421: aconst_null    
        //   422: astore          21
        //   424: aload_0        
        //   425: lload           6
        //   427: aload           22
        //   429: iconst_2       
        //   430: anewarray       Ljava/lang/Object;
        //   433: dup_x1         
        //   434: swap           
        //   435: iconst_1       
        //   436: swap           
        //   437: aastore        
        //   438: dup_x2         
        //   439: dup_x2         
        //   440: pop            
        //   441: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   444: iconst_0       
        //   445: swap           
        //   446: aastore        
        //   447: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_u:([Ljava/lang/Object;)Z
        //   450: iload           18
        //   452: lload           4
        //   454: lconst_0       
        //   455: lcmp           
        //   456: iflt            503
        //   459: ifeq            501
        //   462: ifne            475
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aconst_null    
        //   473: astore          22
        //   475: aload_0        
        //   476: lload           6
        //   478: aload           23
        //   480: iconst_2       
        //   481: anewarray       Ljava/lang/Object;
        //   484: dup_x1         
        //   485: swap           
        //   486: iconst_1       
        //   487: swap           
        //   488: aastore        
        //   489: dup_x2         
        //   490: dup_x2         
        //   491: pop            
        //   492: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   495: iconst_0       
        //   496: swap           
        //   497: aastore        
        //   498: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_u:([Ljava/lang/Object;)Z
        //   501: iload           18
        //   503: lload           4
        //   505: lconst_0       
        //   506: lcmp           
        //   507: iflt            554
        //   510: ifeq            552
        //   513: ifne            526
        //   516: goto            523
        //   519: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   522: athrow         
        //   523: aconst_null    
        //   524: astore          23
        //   526: aload_0        
        //   527: aload           24
        //   529: lload           10
        //   531: iconst_2       
        //   532: anewarray       Ljava/lang/Object;
        //   535: dup_x2         
        //   536: dup_x2         
        //   537: pop            
        //   538: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   541: iconst_1       
        //   542: swap           
        //   543: aastore        
        //   544: dup_x1         
        //   545: swap           
        //   546: iconst_0       
        //   547: swap           
        //   548: aastore        
        //   549: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_d:([Ljava/lang/Object;)Z
        //   552: iload           18
        //   554: ifeq            596
        //   557: ifne            570
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: aconst_null    
        //   568: astore          24
        //   570: aload_0        
        //   571: aload           25
        //   573: lload           10
        //   575: iconst_2       
        //   576: anewarray       Ljava/lang/Object;
        //   579: dup_x2         
        //   580: dup_x2         
        //   581: pop            
        //   582: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   585: iconst_1       
        //   586: swap           
        //   587: aastore        
        //   588: dup_x1         
        //   589: swap           
        //   590: iconst_0       
        //   591: swap           
        //   592: aastore        
        //   593: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_d:([Ljava/lang/Object;)Z
        //   596: ifne            602
        //   599: aconst_null    
        //   600: astore          25
        //   602: aconst_null    
        //   603: astore          26
        //   605: aload           20
        //   607: iload           18
        //   609: ifeq            624
        //   612: ifnull          626
        //   615: goto            622
        //   618: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   621: athrow         
        //   622: aload           20
        //   624: astore          26
        //   626: aload           21
        //   628: iload           18
        //   630: ifeq            747
        //   633: ifnull          745
        //   636: goto            643
        //   639: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   642: athrow         
        //   643: aload           26
        //   645: iload           18
        //   647: ifeq            743
        //   650: goto            657
        //   653: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   656: athrow         
        //   657: lload           4
        //   659: lconst_0       
        //   660: lcmp           
        //   661: iflt            736
        //   664: ifnull          734
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: aload_2        
        //   675: iload           18
        //   677: lload           4
        //   679: lconst_0       
        //   680: lcmp           
        //   681: ifle            749
        //   684: ifeq            747
        //   687: goto            694
        //   690: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   693: athrow         
        //   694: aload           21
        //   696: iconst_1       
        //   697: anewarray       Ljava/lang/Object;
        //   700: dup_x1         
        //   701: swap           
        //   702: iconst_0       
        //   703: swap           
        //   704: aastore        
        //   705: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   708: aload_2        
        //   709: aload           26
        //   711: iconst_1       
        //   712: anewarray       Ljava/lang/Object;
        //   715: dup_x1         
        //   716: swap           
        //   717: iconst_0       
        //   718: swap           
        //   719: aastore        
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   723: dcmpg          
        //   724: ifge            745
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: aload           21
        //   736: goto            743
        //   739: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   742: athrow         
        //   743: astore          26
        //   745: aload           22
        //   747: iload           18
        //   749: ifeq            866
        //   752: ifnull          864
        //   755: goto            762
        //   758: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   761: athrow         
        //   762: aload           26
        //   764: iload           18
        //   766: ifeq            862
        //   769: goto            776
        //   772: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   775: athrow         
        //   776: lload           4
        //   778: lconst_0       
        //   779: lcmp           
        //   780: ifle            855
        //   783: ifnull          853
        //   786: goto            793
        //   789: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   792: athrow         
        //   793: aload_2        
        //   794: iload           18
        //   796: lload           4
        //   798: lconst_0       
        //   799: lcmp           
        //   800: iflt            868
        //   803: ifeq            866
        //   806: goto            813
        //   809: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   812: athrow         
        //   813: aload           22
        //   815: iconst_1       
        //   816: anewarray       Ljava/lang/Object;
        //   819: dup_x1         
        //   820: swap           
        //   821: iconst_0       
        //   822: swap           
        //   823: aastore        
        //   824: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   827: aload_2        
        //   828: aload           26
        //   830: iconst_1       
        //   831: anewarray       Ljava/lang/Object;
        //   834: dup_x1         
        //   835: swap           
        //   836: iconst_0       
        //   837: swap           
        //   838: aastore        
        //   839: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   842: dcmpg          
        //   843: ifge            864
        //   846: goto            853
        //   849: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   852: athrow         
        //   853: aload           22
        //   855: goto            862
        //   858: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   861: athrow         
        //   862: astore          26
        //   864: aload           23
        //   866: iload           18
        //   868: ifeq            985
        //   871: ifnull          983
        //   874: goto            881
        //   877: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   880: athrow         
        //   881: aload           26
        //   883: iload           18
        //   885: ifeq            981
        //   888: goto            895
        //   891: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   894: athrow         
        //   895: lload           4
        //   897: lconst_0       
        //   898: lcmp           
        //   899: ifle            974
        //   902: ifnull          972
        //   905: goto            912
        //   908: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   911: athrow         
        //   912: aload_2        
        //   913: iload           18
        //   915: lload           4
        //   917: lconst_0       
        //   918: lcmp           
        //   919: iflt            987
        //   922: ifeq            985
        //   925: goto            932
        //   928: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   931: athrow         
        //   932: aload           23
        //   934: iconst_1       
        //   935: anewarray       Ljava/lang/Object;
        //   938: dup_x1         
        //   939: swap           
        //   940: iconst_0       
        //   941: swap           
        //   942: aastore        
        //   943: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   946: aload_2        
        //   947: aload           26
        //   949: iconst_1       
        //   950: anewarray       Ljava/lang/Object;
        //   953: dup_x1         
        //   954: swap           
        //   955: iconst_0       
        //   956: swap           
        //   957: aastore        
        //   958: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //   961: dcmpg          
        //   962: ifge            983
        //   965: goto            972
        //   968: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   971: athrow         
        //   972: aload           23
        //   974: goto            981
        //   977: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   980: athrow         
        //   981: astore          26
        //   983: aload           24
        //   985: iload           18
        //   987: ifeq            1104
        //   990: ifnull          1102
        //   993: goto            1000
        //   996: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   999: athrow         
        //  1000: aload           26
        //  1002: iload           18
        //  1004: ifeq            1100
        //  1007: goto            1014
        //  1010: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1013: athrow         
        //  1014: lload           4
        //  1016: lconst_0       
        //  1017: lcmp           
        //  1018: ifle            1093
        //  1021: ifnull          1091
        //  1024: goto            1031
        //  1027: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1030: athrow         
        //  1031: aload_2        
        //  1032: iload           18
        //  1034: lload           4
        //  1036: lconst_0       
        //  1037: lcmp           
        //  1038: ifle            1106
        //  1041: ifeq            1104
        //  1044: goto            1051
        //  1047: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1050: athrow         
        //  1051: aload           24
        //  1053: iconst_1       
        //  1054: anewarray       Ljava/lang/Object;
        //  1057: dup_x1         
        //  1058: swap           
        //  1059: iconst_0       
        //  1060: swap           
        //  1061: aastore        
        //  1062: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //  1065: aload_2        
        //  1066: aload           26
        //  1068: iconst_1       
        //  1069: anewarray       Ljava/lang/Object;
        //  1072: dup_x1         
        //  1073: swap           
        //  1074: iconst_0       
        //  1075: swap           
        //  1076: aastore        
        //  1077: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //  1080: dcmpg          
        //  1081: ifge            1102
        //  1084: goto            1091
        //  1087: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1090: athrow         
        //  1091: aload           24
        //  1093: goto            1100
        //  1096: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1099: athrow         
        //  1100: astore          26
        //  1102: aload           25
        //  1104: iload           18
        //  1106: ifeq            1223
        //  1109: ifnull          1221
        //  1112: goto            1119
        //  1115: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1118: athrow         
        //  1119: aload           26
        //  1121: iload           18
        //  1123: ifeq            1219
        //  1126: goto            1133
        //  1129: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1132: athrow         
        //  1133: lload           4
        //  1135: lconst_0       
        //  1136: lcmp           
        //  1137: iflt            1212
        //  1140: ifnull          1210
        //  1143: goto            1150
        //  1146: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1149: athrow         
        //  1150: aload_2        
        //  1151: lload           4
        //  1153: lconst_0       
        //  1154: lcmp           
        //  1155: ifle            1223
        //  1158: iload           18
        //  1160: ifeq            1223
        //  1163: goto            1170
        //  1166: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1169: athrow         
        //  1170: aload           25
        //  1172: iconst_1       
        //  1173: anewarray       Ljava/lang/Object;
        //  1176: dup_x1         
        //  1177: swap           
        //  1178: iconst_0       
        //  1179: swap           
        //  1180: aastore        
        //  1181: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //  1184: aload_2        
        //  1185: aload           26
        //  1187: iconst_1       
        //  1188: anewarray       Ljava/lang/Object;
        //  1191: dup_x1         
        //  1192: swap           
        //  1193: iconst_0       
        //  1194: swap           
        //  1195: aastore        
        //  1196: invokevirtual   me/frep/vulcan/spigot/Vulcan_J.Vulcan_X:([Ljava/lang/Object;)D
        //  1199: dcmpg          
        //  1200: ifge            1221
        //  1203: goto            1210
        //  1206: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1209: athrow         
        //  1210: aload           25
        //  1212: goto            1219
        //  1215: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1218: athrow         
        //  1219: astore          26
        //  1221: aload           26
        //  1223: ifnonnull       1232
        //  1226: aconst_null    
        //  1227: areturn        
        //  1228: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1231: athrow         
        //  1232: aconst_null    
        //  1233: astore          27
        //  1235: aload           26
        //  1237: aload           20
        //  1239: iload           18
        //  1241: lload           4
        //  1243: lconst_0       
        //  1244: lcmp           
        //  1245: iflt            1275
        //  1248: ifeq            1273
        //  1251: if_acmpne       1269
        //  1254: goto            1261
        //  1257: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1260: athrow         
        //  1261: getstatic       me/frep/vulcan/spigot/Vulcan_L.WEST:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1264: astore          27
        //  1266: goto            1384
        //  1269: aload           26
        //  1271: aload           21
        //  1273: iload           18
        //  1275: lload           4
        //  1277: lconst_0       
        //  1278: lcmp           
        //  1279: iflt            1309
        //  1282: ifeq            1307
        //  1285: if_acmpne       1303
        //  1288: goto            1295
        //  1291: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1294: athrow         
        //  1295: getstatic       me/frep/vulcan/spigot/Vulcan_L.EAST:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1298: astore          27
        //  1300: goto            1384
        //  1303: aload           26
        //  1305: aload           22
        //  1307: iload           18
        //  1309: lload           4
        //  1311: lconst_0       
        //  1312: lcmp           
        //  1313: ifle            1343
        //  1316: ifeq            1341
        //  1319: if_acmpne       1337
        //  1322: goto            1329
        //  1325: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1328: athrow         
        //  1329: getstatic       me/frep/vulcan/spigot/Vulcan_L.DOWN:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1332: astore          27
        //  1334: goto            1384
        //  1337: aload           26
        //  1339: aload           23
        //  1341: iload           18
        //  1343: ifeq            1368
        //  1346: if_acmpne       1364
        //  1349: goto            1356
        //  1352: invokestatic    me/frep/vulcan/spigot/Vulcan_sB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1355: athrow         
        //  1356: getstatic       me/frep/vulcan/spigot/Vulcan_L.UP:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1359: astore          27
        //  1361: goto            1384
        //  1364: aload           26
        //  1366: aload           24
        //  1368: if_acmpne       1379
        //  1371: getstatic       me/frep/vulcan/spigot/Vulcan_L.NORTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1374: astore          27
        //  1376: goto            1384
        //  1379: getstatic       me/frep/vulcan/spigot/Vulcan_L.SOUTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1382: astore          27
        //  1384: new             Lme/frep/vulcan/spigot/Vulcan_h;
        //  1387: dup            
        //  1388: aload           26
        //  1390: aload           27
        //  1392: invokespecial   me/frep/vulcan/spigot/Vulcan_h.<init>:(Lme/frep/vulcan/spigot/Vulcan_J;Lme/frep/vulcan/spigot/Vulcan_L;)V
        //  1395: iload           18
        //  1397: lload           4
        //  1399: lconst_0       
        //  1400: lcmp           
        //  1401: ifle            1410
        //  1404: ifne            1420
        //  1407: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //  1410: istore          19
        //  1412: iinc            19, 1
        //  1415: iload           19
        //  1417: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  1420: areturn        
        //    StackMapTable: 00 84 FF 01 6E 00 13 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 01 07 00 18 03 02 59 01 51 07 00 18 03 02 59 01 FF 00 01 00 13 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 01 01 4F 07 00 18 03 02 59 01 FF 00 01 00 13 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 01 01 4F 07 00 18 03 02 59 01 FF 00 01 00 13 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 01 01 48 07 00 18 03 02 59 01 05 FF 00 0F 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 01 07 00 18 03 41 07 00 9E FF 00 01 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 00 4C 07 00 18 03 49 07 00 18 43 07 00 9E 4C 07 00 18 03 4F 07 00 18 43 07 00 9E 63 07 00 18 03 41 07 00 9E 42 07 00 18 43 07 00 9E 01 41 07 00 9E FF 00 01 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 07 00 9E 01 48 07 00 18 03 49 07 00 18 43 07 00 9E 4C 07 00 18 03 4F 07 00 18 43 07 00 9E 63 07 00 18 03 41 07 00 9E 42 07 00 18 43 07 00 9E 01 41 07 00 9E FF 00 01 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 07 00 9E 01 48 07 00 18 03 49 07 00 18 43 07 00 9E 4C 07 00 18 03 4F 07 00 18 43 07 00 9E 63 07 00 18 03 41 07 00 9E 42 07 00 18 43 07 00 9E 01 41 07 00 9E FF 00 01 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 07 00 9E 01 48 07 00 18 03 49 07 00 18 43 07 00 9E 4C 07 00 18 03 4F 07 00 18 43 07 00 9E 63 07 00 18 03 41 07 00 9E 42 07 00 18 43 07 00 9E 01 41 07 00 9E FF 00 01 00 14 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 00 02 07 00 9E 01 48 07 00 18 03 49 07 00 18 43 07 00 9E 4C 07 00 18 03 4F 07 00 18 43 07 00 9E 63 07 00 18 03 41 07 00 9E 42 07 00 18 43 07 00 9E 01 41 07 00 9E 44 07 00 18 03 FF 00 18 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 01 07 00 18 03 07 FF 00 03 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 02 07 00 9E 07 00 9E FF 00 01 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 03 07 00 9E 07 00 9E 01 4F 07 00 18 03 07 FF 00 03 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 02 07 00 9E 07 00 9E FF 00 01 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 03 07 00 9E 07 00 9E 01 4F 07 00 18 03 07 FF 00 03 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 02 07 00 9E 07 00 9E FF 00 01 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 03 07 00 9E 07 00 9E 01 48 07 00 18 03 07 FF 00 03 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 05 00 02 07 00 9E 07 00 9E 0A FF 00 04 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 CD 00 00 FF 00 19 00 15 07 00 02 07 00 8C 07 00 9E 07 00 9E 04 04 04 04 04 04 04 01 00 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 9E 07 00 CD 00 02 07 00 E2 01 49 07 00 E2
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  329    363    366    370    Ljava/lang/RuntimeException;
        //  399    414    417    421    Ljava/lang/RuntimeException;
        //  450    465    468    472    Ljava/lang/RuntimeException;
        //  501    516    519    523    Ljava/lang/RuntimeException;
        //  552    560    563    567    Ljava/lang/RuntimeException;
        //  605    615    618    622    Ljava/lang/RuntimeException;
        //  626    636    639    643    Ljava/lang/RuntimeException;
        //  633    650    653    657    Ljava/lang/RuntimeException;
        //  643    667    670    674    Ljava/lang/RuntimeException;
        //  657    687    690    694    Ljava/lang/RuntimeException;
        //  674    727    730    734    Ljava/lang/RuntimeException;
        //  694    736    739    743    Ljava/lang/RuntimeException;
        //  747    755    758    762    Ljava/lang/RuntimeException;
        //  752    769    772    776    Ljava/lang/RuntimeException;
        //  762    786    789    793    Ljava/lang/RuntimeException;
        //  776    806    809    813    Ljava/lang/RuntimeException;
        //  793    846    849    853    Ljava/lang/RuntimeException;
        //  813    855    858    862    Ljava/lang/RuntimeException;
        //  866    874    877    881    Ljava/lang/RuntimeException;
        //  871    888    891    895    Ljava/lang/RuntimeException;
        //  881    905    908    912    Ljava/lang/RuntimeException;
        //  895    925    928    932    Ljava/lang/RuntimeException;
        //  912    965    968    972    Ljava/lang/RuntimeException;
        //  932    974    977    981    Ljava/lang/RuntimeException;
        //  985    993    996    1000   Ljava/lang/RuntimeException;
        //  990    1007   1010   1014   Ljava/lang/RuntimeException;
        //  1000   1024   1027   1031   Ljava/lang/RuntimeException;
        //  1014   1044   1047   1051   Ljava/lang/RuntimeException;
        //  1031   1084   1087   1091   Ljava/lang/RuntimeException;
        //  1051   1093   1096   1100   Ljava/lang/RuntimeException;
        //  1104   1112   1115   1119   Ljava/lang/RuntimeException;
        //  1109   1126   1129   1133   Ljava/lang/RuntimeException;
        //  1119   1143   1146   1150   Ljava/lang/RuntimeException;
        //  1133   1163   1166   1170   Ljava/lang/RuntimeException;
        //  1150   1203   1206   1210   Ljava/lang/RuntimeException;
        //  1170   1212   1215   1219   Ljava/lang/RuntimeException;
        //  1223   1228   1228   1232   Ljava/lang/RuntimeException;
        //  1235   1254   1257   1261   Ljava/lang/RuntimeException;
        //  1273   1288   1291   1295   Ljava/lang/RuntimeException;
        //  1307   1322   1325   1329   Ljava/lang/RuntimeException;
        //  1341   1349   1352   1356   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0643:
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
    
    public Vulcan_sB Vulcan_K(final Object[] array) {
        return new Vulcan_sB(this.Vulcan_r, this.Vulcan_j, this.Vulcan_Z, this.Vulcan_p, this.Vulcan_o, this.Vulcan_J);
    }
    
    public double Vulcan_w(final Object[] array) {
        return this.Vulcan_r;
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    public double Vulcan_N(final Object[] array) {
        return this.Vulcan_o;
    }
    
    public double Vulcan_i(final Object[] array) {
        return this.Vulcan_j;
    }
    
    public double Vulcan_x(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public double Vulcan_G(final Object[] array) {
        return this.Vulcan_J;
    }
    
    public long Vulcan_C(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_r = (double)array[0];
    }
    
    public void Vulcan_n(final Object[] array) {
        this.Vulcan_Z = (double)array[0];
    }
    
    public void Vulcan_I(final Object[] array) {
        this.Vulcan_o = (double)array[0];
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_j = (double)array[0];
    }
    
    public void Vulcan_U(final Object[] array) {
        this.Vulcan_p = (double)array[0];
    }
    
    public void Vulcan_B(final Object[] array) {
        this.Vulcan_J = (double)array[0];
    }
    
    public static void Vulcan_n(final boolean vulcan_Q) {
        Vulcan_sB.Vulcan_Q = vulcan_Q;
    }
    
    public static boolean Vulcan_b() {
        return Vulcan_sB.Vulcan_Q;
    }
    
    public static boolean Vulcan_T() {
        final boolean vulcan_b = Vulcan_b();
        try {
            if (!vulcan_b) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(982523534967027396L, -8015047411240473094L, MethodHandles.lookup().lookupClass()).a(9768081152078L);
        if (Vulcan_T()) {
            Vulcan_n(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
