// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;

public final class Vulcan_Qe extends Number implements Comparable
{
    private static final long serialVersionUID = 65382027393090L;
    public static final Vulcan_Qe Vulcan_p;
    public static final Vulcan_Qe Vulcan_A;
    public static final Vulcan_Qe Vulcan_f;
    public static final Vulcan_Qe Vulcan_k;
    public static final Vulcan_Qe Vulcan_z;
    public static final Vulcan_Qe Vulcan_M;
    public static final Vulcan_Qe Vulcan__;
    public static final Vulcan_Qe Vulcan_B;
    public static final Vulcan_Qe Vulcan_V;
    public static final Vulcan_Qe Vulcan_u;
    public static final Vulcan_Qe Vulcan_N;
    public static final Vulcan_Qe Vulcan_X;
    private final int Vulcan_d;
    private final int Vulcan_I;
    private transient int Vulcan_G;
    private transient String Vulcan_n;
    private transient String Vulcan_T;
    private static final long a;
    private static final String[] b;
    
    private Vulcan_Qe(final int vulcan_d, final int vulcan_I) {
        this.Vulcan_G = 0;
        this.Vulcan_n = null;
        this.Vulcan_T = null;
        this.Vulcan_d = vulcan_d;
        this.Vulcan_I = vulcan_I;
    }
    
    public static Vulcan_Qe Vulcan_Z(final Object[] p0) {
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
        //    10: istore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_1       
        //    21: dup            
        //    22: iconst_2       
        //    23: aaload         
        //    24: checkcast       Ljava/lang/Integer;
        //    27: invokevirtual   java/lang/Integer.intValue:()I
        //    30: istore          4
        //    32: pop            
        //    33: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    36: lload_1        
        //    37: lxor           
        //    38: lstore_1       
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    42: astore          5
        //    44: iload           4
        //    46: aload           5
        //    48: ifnonnull       81
        //    51: ifne            79
        //    54: goto            61
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    60: athrow         
        //    61: new             Ljava/lang/ArithmeticException;
        //    64: dup            
        //    65: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //    68: bipush          7
        //    70: aaload         
        //    71: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //    74: athrow         
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    78: athrow         
        //    79: iload           4
        //    81: lload_1        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: iflt            103
        //    87: aload           5
        //    89: ifnonnull       103
        //    92: ifge            178
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   101: athrow         
        //   102: iload_3        
        //   103: ldc             -2147483648
        //   105: lload_1        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            149
        //   111: aload           5
        //   113: ifnonnull       149
        //   116: if_icmpeq       152
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   125: athrow         
        //   126: iload           4
        //   128: aload           5
        //   130: ifnonnull       176
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   139: athrow         
        //   140: ldc             -2147483648
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   148: athrow         
        //   149: if_icmpne       170
        //   152: new             Ljava/lang/ArithmeticException;
        //   155: dup            
        //   156: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   159: bipush          20
        //   161: aaload         
        //   162: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   165: athrow         
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   169: athrow         
        //   170: iload_3        
        //   171: ineg           
        //   172: istore_3       
        //   173: iload           4
        //   175: ineg           
        //   176: istore          4
        //   178: new             Lac/vulcan/anticheat/Vulcan_Qe;
        //   181: dup            
        //   182: iload_3        
        //   183: iload           4
        //   185: invokespecial   ac/vulcan/anticheat/Vulcan_Qe.<init>:(II)V
        //   188: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  44     54     57     61     Ljava/lang/ArithmeticException;
        //  51     75     75     79     Ljava/lang/ArithmeticException;
        //  81     95     98     102    Ljava/lang/ArithmeticException;
        //  103    119    122    126    Ljava/lang/ArithmeticException;
        //  116    133    136    140    Ljava/lang/ArithmeticException;
        //  126    142    145    149    Ljava/lang/ArithmeticException;
        //  149    166    166    170    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0126:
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
    
    public static Vulcan_Qe Vulcan_c(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final int intValue3 = (int)array[2];
        final long n = Vulcan_Qe.a ^ (long)array[3];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        long n7 = 0L;
        Label_0266: {
            long n9 = 0L;
            Label_0250: {
                long n8 = 0L;
                Label_0223: {
                    int n6 = 0;
                    Label_0205: {
                        Label_0168: {
                            AbstractCheck[] array4 = null;
                            Label_0150: {
                                int n4 = 0;
                                Label_0129: {
                                    AbstractCheck[] array2 = null;
                                    Label_0110: {
                                        int n3 = 0;
                                        Label_0089: {
                                            Label_0070: {
                                                int n2;
                                                try {
                                                    final int n5;
                                                    n2 = (n3 = (n4 = (n5 = (n6 = intValue3))));
                                                    if (vulcan_t != null) {
                                                        break Label_0089;
                                                    }
                                                    if (n2 == 0) {
                                                        break Label_0070;
                                                    }
                                                    break Label_0070;
                                                }
                                                catch (final ArithmeticException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (n2 == 0) {
                                                        throw new ArithmeticException(Vulcan_Qe.b[10]);
                                                    }
                                                }
                                                catch (final ArithmeticException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            int n5;
                                            n4 = (n3 = (n5 = (n6 = intValue3)));
                                            try {
                                                final AbstractCheck[] array3;
                                                array2 = (array3 = vulcan_t);
                                                if (n < 0L) {
                                                    break Label_0129;
                                                }
                                                if (array2 != null) {
                                                    break Label_0129;
                                                }
                                                if (n3 < 0) {
                                                    break Label_0110;
                                                }
                                                break Label_0110;
                                            }
                                            catch (final ArithmeticException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (n3 < 0) {
                                                throw new ArithmeticException(Vulcan_Qe.b[3]);
                                            }
                                        }
                                        catch (final ArithmeticException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    int n5 = n4 = (n6 = intValue2);
                                    try {
                                        array4 = vulcan_t;
                                        if (n <= 0L) {
                                            break Label_0168;
                                        }
                                        if (array2 != null) {
                                            break Label_0168;
                                        }
                                        if (n4 < 0) {
                                            break Label_0150;
                                        }
                                        break Label_0150;
                                    }
                                    catch (final ArithmeticException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (n4 < 0) {
                                        throw new ArithmeticException(Vulcan_Qe.b[0]);
                                    }
                                }
                                catch (final ArithmeticException ex6) {
                                    throw a(ex6);
                                }
                            }
                            int n5;
                            n6 = (n5 = intValue);
                            try {
                                if (array4 != null) {
                                    break Label_0205;
                                }
                                if (n5 >= 0) {
                                    break Label_0205;
                                }
                            }
                            catch (final ArithmeticException ex7) {
                                throw a(ex7);
                            }
                        }
                        n7 = intValue * (long)intValue3 - intValue2;
                        try {
                            if (n <= 0L || vulcan_t == null) {
                                break Label_0223;
                            }
                            n6 = intValue;
                        }
                        catch (final ArithmeticException ex8) {
                            throw a(ex8);
                        }
                    }
                    n7 = n6 * (long)intValue3 + intValue2;
                    try {
                        n8 = (n9 = lcmp(n7, -2147483648L));
                        if (n <= 0L || vulcan_t != null) {
                            break Label_0266;
                        }
                        if (n8 >= 0) {
                            break Label_0250;
                        }
                        break Label_0266;
                    }
                    catch (final ArithmeticException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (n8 < 0) {
                        break Label_0266;
                    }
                    n9 = lcmp(n7, 2147483647L);
                }
                catch (final ArithmeticException ex10) {
                    throw a(ex10);
                }
            }
            try {
                if (n9 > 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[8]);
                }
            }
            catch (final ArithmeticException ex11) {
                throw a(ex11);
            }
        }
        return new Vulcan_Qe((int)n7, intValue3);
    }
    
    public static Vulcan_Qe Vulcan_s(final Object[] p0) {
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
        //    10: istore          5
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Integer;
        //    18: invokevirtual   java/lang/Integer.intValue:()I
        //    21: istore_3       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore          4
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Integer;
        //    39: invokevirtual   java/lang/Integer.intValue:()I
        //    42: istore_2       
        //    43: dup            
        //    44: iconst_4       
        //    45: aaload         
        //    46: checkcast       Ljava/lang/Integer;
        //    49: invokevirtual   java/lang/Integer.intValue:()I
        //    52: istore_1       
        //    53: pop            
        //    54: iload           5
        //    56: i2l            
        //    57: bipush          48
        //    59: lshl           
        //    60: iload           4
        //    62: i2l            
        //    63: bipush          32
        //    65: lshl           
        //    66: bipush          16
        //    68: lushr          
        //    69: lor            
        //    70: iload_2        
        //    71: i2l            
        //    72: bipush          48
        //    74: lshl           
        //    75: bipush          48
        //    77: lushr          
        //    78: lor            
        //    79: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    82: lxor           
        //    83: lstore          6
        //    85: lload           6
        //    87: dup2           
        //    88: ldc2_w          5069279999455
        //    91: lxor           
        //    92: lstore          8
        //    94: pop2           
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    98: astore          10
        //   100: iload_1        
        //   101: aload           10
        //   103: ifnonnull       135
        //   106: ifne            134
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   115: athrow         
        //   116: new             Ljava/lang/ArithmeticException;
        //   119: dup            
        //   120: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   123: bipush          10
        //   125: aaload         
        //   126: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   129: athrow         
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   133: athrow         
        //   134: iload_3        
        //   135: aload           10
        //   137: iload           4
        //   139: iflt            166
        //   142: ifnonnull       164
        //   145: ifne            163
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   154: athrow         
        //   155: getstatic       ac/vulcan/anticheat/Vulcan_Qe.Vulcan_p:Lac/vulcan/anticheat/Vulcan_Qe;
        //   158: areturn        
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   162: athrow         
        //   163: iload_1        
        //   164: aload           10
        //   166: ifnonnull       220
        //   169: ldc             -2147483648
        //   171: if_icmpne       219
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   180: athrow         
        //   181: iload_3        
        //   182: iconst_1       
        //   183: iand           
        //   184: aload           10
        //   186: iload           4
        //   188: ifle            222
        //   191: ifnonnull       220
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   200: athrow         
        //   201: ifne            219
        //   204: goto            211
        //   207: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   210: athrow         
        //   211: iload_3        
        //   212: iconst_2       
        //   213: idiv           
        //   214: istore_3       
        //   215: iload_1        
        //   216: iconst_2       
        //   217: idiv           
        //   218: istore_1       
        //   219: iload_1        
        //   220: aload           10
        //   222: ifnonnull       365
        //   225: ifge            313
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   234: athrow         
        //   235: iload_3        
        //   236: ldc             -2147483648
        //   238: iload           5
        //   240: iflt            287
        //   243: aload           10
        //   245: ifnonnull       287
        //   248: goto            255
        //   251: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   254: athrow         
        //   255: if_icmpeq       290
        //   258: goto            265
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   264: athrow         
        //   265: iload_1        
        //   266: aload           10
        //   268: ifnonnull       312
        //   271: goto            278
        //   274: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   277: athrow         
        //   278: ldc             -2147483648
        //   280: goto            287
        //   283: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   286: athrow         
        //   287: if_icmpne       307
        //   290: new             Ljava/lang/ArithmeticException;
        //   293: dup            
        //   294: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   297: iconst_2       
        //   298: aaload         
        //   299: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   302: athrow         
        //   303: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   306: athrow         
        //   307: iload_3        
        //   308: ineg           
        //   309: istore_3       
        //   310: iload_1        
        //   311: ineg           
        //   312: istore_1       
        //   313: iload_3        
        //   314: iload_1        
        //   315: lload           8
        //   317: iconst_3       
        //   318: anewarray       Ljava/lang/Object;
        //   321: dup_x2         
        //   322: dup_x2         
        //   323: pop            
        //   324: new             Ljava/lang/Long;
        //   327: dup_x2         
        //   328: dup_x2         
        //   329: pop            
        //   330: invokespecial   java/lang/Long.<init>:(J)V
        //   333: iconst_2       
        //   334: swap           
        //   335: aastore        
        //   336: dup_x1         
        //   337: swap           
        //   338: new             Ljava/lang/Integer;
        //   341: dup_x1         
        //   342: swap           
        //   343: invokespecial   java/lang/Integer.<init>:(I)V
        //   346: iconst_1       
        //   347: swap           
        //   348: aastore        
        //   349: dup_x1         
        //   350: swap           
        //   351: new             Ljava/lang/Integer;
        //   354: dup_x1         
        //   355: swap           
        //   356: invokespecial   java/lang/Integer.<init>:(I)V
        //   359: iconst_0       
        //   360: swap           
        //   361: aastore        
        //   362: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   365: istore          11
        //   367: iload_3        
        //   368: iload           11
        //   370: idiv           
        //   371: istore_3       
        //   372: iload_1        
        //   373: iload           11
        //   375: idiv           
        //   376: istore_1       
        //   377: new             Lac/vulcan/anticheat/Vulcan_Qe;
        //   380: dup            
        //   381: iload_3        
        //   382: iload_1        
        //   383: invokespecial   ac/vulcan/anticheat/Vulcan_Qe.<init>:(II)V
        //   386: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  100    109    112    116    Ljava/lang/ArithmeticException;
        //  106    130    130    134    Ljava/lang/ArithmeticException;
        //  135    148    151    155    Ljava/lang/ArithmeticException;
        //  145    159    159    163    Ljava/lang/ArithmeticException;
        //  164    174    177    181    Ljava/lang/ArithmeticException;
        //  169    194    197    201    Ljava/lang/ArithmeticException;
        //  181    204    207    211    Ljava/lang/ArithmeticException;
        //  220    228    231    235    Ljava/lang/ArithmeticException;
        //  225    248    251    255    Ljava/lang/ArithmeticException;
        //  235    258    261    265    Ljava/lang/ArithmeticException;
        //  255    271    274    278    Ljava/lang/ArithmeticException;
        //  265    280    283    287    Ljava/lang/ArithmeticException;
        //  287    303    303    307    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0181:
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
    
    public static Vulcan_Qe Vulcan_l(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Double;
        //    17: invokevirtual   java/lang/Double.doubleValue:()D
        //    20: dstore_3       
        //    21: pop            
        //    22: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    25: lload_1        
        //    26: lxor           
        //    27: lstore_1       
        //    28: lload_1        
        //    29: dup2           
        //    30: ldc2_w          15512410310615
        //    33: lxor           
        //    34: dup2           
        //    35: bipush          48
        //    37: lushr          
        //    38: l2i            
        //    39: istore          5
        //    41: dup2           
        //    42: bipush          16
        //    44: lshl           
        //    45: bipush          32
        //    47: lushr          
        //    48: l2i            
        //    49: istore          6
        //    51: dup2           
        //    52: bipush          48
        //    54: lshl           
        //    55: bipush          48
        //    57: lushr          
        //    58: l2i            
        //    59: istore          7
        //    61: pop2           
        //    62: pop2           
        //    63: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    66: astore          10
        //    68: dload_3        
        //    69: dconst_0       
        //    70: dcmpg          
        //    71: aload           10
        //    73: ifnonnull       87
        //    76: ifge            90
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    85: athrow         
        //    86: iconst_m1      
        //    87: goto            91
        //    90: iconst_1       
        //    91: istore          12
        //    93: dload_3        
        //    94: invokestatic    java/lang/Math.abs:(D)D
        //    97: dstore_3       
        //    98: dload_3        
        //    99: ldc2_w          2.147483647E9
        //   102: dcmpl          
        //   103: aload           10
        //   105: lload_1        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            137
        //   111: ifnonnull       135
        //   114: ifgt            150
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   123: athrow         
        //   124: dload_3        
        //   125: invokestatic    java/lang/Double.isNaN:(D)Z
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   134: athrow         
        //   135: aload           10
        //   137: ifnonnull       170
        //   140: ifeq            168
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   149: athrow         
        //   150: new             Ljava/lang/ArithmeticException;
        //   153: dup            
        //   154: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   157: bipush          16
        //   159: aaload         
        //   160: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   163: athrow         
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   167: athrow         
        //   168: dload_3        
        //   169: d2i            
        //   170: istore          13
        //   172: dload_3        
        //   173: iload           13
        //   175: i2d            
        //   176: dsub           
        //   177: dstore_3       
        //   178: iconst_0       
        //   179: istore          14
        //   181: iconst_1       
        //   182: istore          15
        //   184: iconst_1       
        //   185: istore          16
        //   187: iconst_0       
        //   188: istore          17
        //   190: iconst_0       
        //   191: istore          18
        //   193: iconst_0       
        //   194: istore          19
        //   196: dload_3        
        //   197: d2i            
        //   198: istore          20
        //   200: iconst_0       
        //   201: istore          21
        //   203: dconst_1       
        //   204: dstore          22
        //   206: dconst_0       
        //   207: dstore          24
        //   209: dload_3        
        //   210: iload           20
        //   212: i2d            
        //   213: dsub           
        //   214: dstore          26
        //   216: dconst_0       
        //   217: dstore          28
        //   219: ldc2_w          1.7976931348623157E308
        //   222: dstore          32
        //   224: iconst_1       
        //   225: istore          36
        //   227: dload           32
        //   229: dstore          30
        //   231: dload           22
        //   233: dload           26
        //   235: ddiv           
        //   236: d2i            
        //   237: istore          21
        //   239: dload           26
        //   241: dstore          24
        //   243: dload           22
        //   245: iload           21
        //   247: i2d            
        //   248: dload           26
        //   250: dmul           
        //   251: dsub           
        //   252: dstore          28
        //   254: iload           20
        //   256: iload           16
        //   258: imul           
        //   259: iload           14
        //   261: iadd           
        //   262: istore          18
        //   264: iload           20
        //   266: iload           17
        //   268: imul           
        //   269: iload           15
        //   271: iadd           
        //   272: istore          19
        //   274: iload           18
        //   276: i2d            
        //   277: iload           19
        //   279: i2d            
        //   280: ddiv           
        //   281: dstore          34
        //   283: dload_3        
        //   284: dload           34
        //   286: dsub           
        //   287: invokestatic    java/lang/Math.abs:(D)D
        //   290: dstore          32
        //   292: iload           21
        //   294: istore          20
        //   296: dload           24
        //   298: dstore          22
        //   300: dload           28
        //   302: dstore          26
        //   304: iload           16
        //   306: istore          14
        //   308: iload           17
        //   310: istore          15
        //   312: iload           18
        //   314: istore          16
        //   316: iload           19
        //   318: istore          17
        //   320: iinc            36, 1
        //   323: dload           30
        //   325: dload           32
        //   327: dcmpl          
        //   328: ifle            388
        //   331: iload           19
        //   333: sipush          10000
        //   336: aload           10
        //   338: ifnonnull       397
        //   341: if_icmpgt       388
        //   344: iload           19
        //   346: aload           10
        //   348: ifnonnull       390
        //   351: goto            358
        //   354: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   357: athrow         
        //   358: ifle            388
        //   361: goto            368
        //   364: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   367: athrow         
        //   368: iload           36
        //   370: bipush          25
        //   372: if_icmplt       227
        //   375: lload_1        
        //   376: lconst_0       
        //   377: lcmp           
        //   378: iflt            436
        //   381: goto            388
        //   384: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   387: athrow         
        //   388: iload           36
        //   390: bipush          25
        //   392: aload           10
        //   394: ifnonnull       336
        //   397: aload           10
        //   399: lload_1        
        //   400: lconst_0       
        //   401: lcmp           
        //   402: iflt            394
        //   405: ifnonnull       449
        //   408: if_icmpne       436
        //   411: goto            418
        //   414: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   417: athrow         
        //   418: new             Ljava/lang/ArithmeticException;
        //   421: dup            
        //   422: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   425: bipush          14
        //   427: aaload         
        //   428: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   431: athrow         
        //   432: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   435: athrow         
        //   436: iload           14
        //   438: iload           13
        //   440: iload           15
        //   442: imul           
        //   443: iadd           
        //   444: iload           12
        //   446: imul           
        //   447: iload           15
        //   449: istore          8
        //   451: istore          9
        //   453: iload           5
        //   455: i2c            
        //   456: iload           9
        //   458: iload           6
        //   460: iload           7
        //   462: i2c            
        //   463: iload           8
        //   465: iconst_5       
        //   466: anewarray       Ljava/lang/Object;
        //   469: dup_x1         
        //   470: swap           
        //   471: new             Ljava/lang/Integer;
        //   474: dup_x1         
        //   475: swap           
        //   476: invokespecial   java/lang/Integer.<init>:(I)V
        //   479: iconst_4       
        //   480: swap           
        //   481: aastore        
        //   482: dup_x1         
        //   483: swap           
        //   484: new             Ljava/lang/Integer;
        //   487: dup_x1         
        //   488: swap           
        //   489: invokespecial   java/lang/Integer.<init>:(I)V
        //   492: iconst_3       
        //   493: swap           
        //   494: aastore        
        //   495: dup_x1         
        //   496: swap           
        //   497: new             Ljava/lang/Integer;
        //   500: dup_x1         
        //   501: swap           
        //   502: invokespecial   java/lang/Integer.<init>:(I)V
        //   505: iconst_2       
        //   506: swap           
        //   507: aastore        
        //   508: dup_x1         
        //   509: swap           
        //   510: new             Ljava/lang/Integer;
        //   513: dup_x1         
        //   514: swap           
        //   515: invokespecial   java/lang/Integer.<init>:(I)V
        //   518: iconst_1       
        //   519: swap           
        //   520: aastore        
        //   521: dup_x1         
        //   522: swap           
        //   523: new             Ljava/lang/Integer;
        //   526: dup_x1         
        //   527: swap           
        //   528: invokespecial   java/lang/Integer.<init>:(I)V
        //   531: iconst_0       
        //   532: swap           
        //   533: aastore        
        //   534: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_s:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_Qe;
        //   537: aload           10
        //   539: ifnull          555
        //   542: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   545: istore          11
        //   547: iinc            11, 1
        //   550: iload           11
        //   552: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   555: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  68     79     82     86     Ljava/lang/ArithmeticException;
        //  98     117    120    124    Ljava/lang/ArithmeticException;
        //  114    128    131    135    Ljava/lang/ArithmeticException;
        //  135    143    146    150    Ljava/lang/ArithmeticException;
        //  140    164    164    168    Ljava/lang/ArithmeticException;
        //  341    351    354    358    Ljava/lang/ArithmeticException;
        //  344    361    364    368    Ljava/lang/ArithmeticException;
        //  358    375    384    388    Ljava/lang/ArithmeticException;
        //  397    411    414    418    Ljava/lang/ArithmeticException;
        //  408    432    432    436    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0358:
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
    
    public static Vulcan_Qe Vulcan_K(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n2;
        final long n = n2 = (Vulcan_Qe.a ^ longValue);
        final long n3 = n2 ^ 0x76A6A06470BFL;
        final long value = n2 ^ 0x5CF2E254741L;
        final long value2 = n2 ^ 0x648E3257F045L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        String s3 = null;
        Label_0088: {
            Label_0069: {
                String s2;
                try {
                    s2 = (s3 = s);
                    if (vulcan_t != null) {
                        break Label_0088;
                    }
                    if (s2 == null) {
                        break Label_0069;
                    }
                    break Label_0069;
                }
                catch (final ArithmeticException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        throw new IllegalArgumentException(Vulcan_Qe.b[13]);
                    }
                }
                catch (final ArithmeticException ex2) {
                    throw a(ex2);
                }
            }
            s3 = s;
        }
        int n4 = s3.indexOf(46);
        Label_0383: {
            int n7 = 0;
            Label_0368: {
                AbstractCheck[] array4 = null;
                Label_0358: {
                    Label_0178: {
                        AbstractCheck[] array2 = null;
                        Label_0118: {
                            int n5;
                            try {
                                final int int1;
                                final int n6;
                                n5 = (n6 = (n7 = (int1 = n4)));
                                final AbstractCheck[] array3;
                                array2 = (array3 = vulcan_t);
                                if (n <= 0L) {
                                    break Label_0178;
                                }
                                if (array2 != null) {
                                    break Label_0178;
                                }
                                if (n5 >= 0) {
                                    break Label_0118;
                                }
                                break Label_0118;
                            }
                            catch (final ArithmeticException ex3) {
                                throw a(ex3);
                            }
                            try {
                                if (n5 >= 0) {
                                    return Vulcan_l(new Object[] { new Long(value2), new Double(Double.parseDouble(s)) });
                                }
                            }
                            catch (final ArithmeticException ex4) {
                                throw a(ex4);
                            }
                        }
                        n4 = s.indexOf(32);
                        int int1;
                        int n6;
                        n7 = (n6 = (int1 = n4));
                        try {
                            array4 = vulcan_t;
                            if (n <= 0L) {
                                break Label_0368;
                            }
                            if (array2 != null) {
                                break Label_0368;
                            }
                            if (n6 <= 0) {
                                break Label_0358;
                            }
                        }
                        catch (final ArithmeticException ex5) {
                            throw a(ex5);
                        }
                    }
                    final int int2 = Integer.parseInt(s.substring(0, n4));
                    final String substring = s.substring(n4 + 1);
                    final int index = substring.indexOf(47);
                    Label_0245: {
                        int n8;
                        try {
                            final int int3;
                            n8 = (int3 = index);
                            if (vulcan_t != null) {
                                return Vulcan_c(new Object[] { new Integer(int2), new Integer(int3), new Integer(Integer.parseInt(substring.substring(index + 1))), new Long(n3) });
                            }
                            if (n8 < 0) {
                                break Label_0245;
                            }
                            break Label_0245;
                        }
                        catch (final ArithmeticException ex6) {
                            throw a(ex6);
                        }
                        try {
                            if (n8 < 0) {
                                throw new NumberFormatException(Vulcan_Qe.b[6]);
                            }
                        }
                        catch (final ArithmeticException ex7) {
                            throw a(ex7);
                        }
                    }
                    int int3 = Integer.parseInt(substring.substring(0, index));
                    return Vulcan_c(new Object[] { new Integer(int2), new Integer(int3), new Integer(Integer.parseInt(substring.substring(index + 1))), new Long(n3) });
                }
                n4 = s.indexOf(47);
                int int1 = n7 = n4;
                try {
                    if (array4 != null) {
                        return Vulcan_Z(new Object[] { new Integer(int1), new Long(value), new Integer(Integer.parseInt(s.substring(n4 + 1))) });
                    }
                    if (n7 < 0) {
                        break Label_0383;
                    }
                    break Label_0383;
                }
                catch (final ArithmeticException ex8) {
                    throw a(ex8);
                }
            }
            try {
                if (n7 < 0) {
                    return Vulcan_Z(new Object[] { new Integer(Integer.parseInt(s)), new Long(value), new Integer(1) });
                }
            }
            catch (final ArithmeticException ex9) {
                throw a(ex9);
            }
        }
        int int1 = Integer.parseInt(s.substring(0, n4));
        return Vulcan_Z(new Object[] { new Integer(int1), new Long(value), new Integer(Integer.parseInt(s.substring(n4 + 1))) });
    }
    
    public int Vulcan_I(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_I;
    }
    
    public int Vulcan_h(final Object[] array) {
        return Math.abs(this.Vulcan_d % this.Vulcan_I);
    }
    
    public int Vulcan_d(final Object[] array) {
        return this.Vulcan_d / this.Vulcan_I;
    }
    
    public int intValue() {
        return this.Vulcan_d / this.Vulcan_I;
    }
    
    public long longValue() {
        return this.Vulcan_d / (long)this.Vulcan_I;
    }
    
    public float floatValue() {
        return this.Vulcan_d / (float)this.Vulcan_I;
    }
    
    public double doubleValue() {
        return this.Vulcan_d / (double)this.Vulcan_I;
    }
    
    public Vulcan_Qe Vulcan_M(final Object[] p0) {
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
        //    12: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          32061455878252
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          130766534348128
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          8
        //    39: aload_0        
        //    40: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //    43: aload           8
        //    45: ifnonnull       163
        //    48: ifne            102
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    57: athrow         
        //    58: aload_0        
        //    59: aload           8
        //    61: ifnonnull       95
        //    64: goto            71
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    70: athrow         
        //    71: getstatic       ac/vulcan/anticheat/Vulcan_Qe.Vulcan_p:Lac/vulcan/anticheat/Vulcan_Qe;
        //    74: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.equals:(Ljava/lang/Object;)Z
        //    77: ifeq            98
        //    80: goto            87
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    86: athrow         
        //    87: aload_0        
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    94: athrow         
        //    95: goto            101
        //    98: getstatic       ac/vulcan/anticheat/Vulcan_Qe.Vulcan_p:Lac/vulcan/anticheat/Vulcan_Qe;
        //   101: areturn        
        //   102: aload_0        
        //   103: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   106: invokestatic    java/lang/Math.abs:(I)I
        //   109: aload_0        
        //   110: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   113: lload           6
        //   115: iconst_3       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: new             Ljava/lang/Long;
        //   125: dup_x2         
        //   126: dup_x2         
        //   127: pop            
        //   128: invokespecial   java/lang/Long.<init>:(J)V
        //   131: iconst_2       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x1         
        //   135: swap           
        //   136: new             Ljava/lang/Integer;
        //   139: dup_x1         
        //   140: swap           
        //   141: invokespecial   java/lang/Integer.<init>:(I)V
        //   144: iconst_1       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x1         
        //   148: swap           
        //   149: new             Ljava/lang/Integer;
        //   152: dup_x1         
        //   153: swap           
        //   154: invokespecial   java/lang/Integer.<init>:(I)V
        //   157: iconst_0       
        //   158: swap           
        //   159: aastore        
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   163: istore          9
        //   165: iload           9
        //   167: iconst_1       
        //   168: aload           8
        //   170: ifnonnull       203
        //   173: if_icmpne       189
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   182: athrow         
        //   183: aload_0        
        //   184: areturn        
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   188: athrow         
        //   189: aload_0        
        //   190: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   193: iload           9
        //   195: idiv           
        //   196: aload_0        
        //   197: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   200: iload           9
        //   202: idiv           
        //   203: lload           4
        //   205: dup2_x1        
        //   206: pop2           
        //   207: iconst_3       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x1         
        //   212: swap           
        //   213: new             Ljava/lang/Integer;
        //   216: dup_x1         
        //   217: swap           
        //   218: invokespecial   java/lang/Integer.<init>:(I)V
        //   221: iconst_2       
        //   222: swap           
        //   223: aastore        
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: new             Ljava/lang/Long;
        //   230: dup_x2         
        //   231: dup_x2         
        //   232: pop            
        //   233: invokespecial   java/lang/Long.<init>:(J)V
        //   236: iconst_1       
        //   237: swap           
        //   238: aastore        
        //   239: dup_x1         
        //   240: swap           
        //   241: new             Ljava/lang/Integer;
        //   244: dup_x1         
        //   245: swap           
        //   246: invokespecial   java/lang/Integer.<init>:(I)V
        //   249: iconst_0       
        //   250: swap           
        //   251: aastore        
        //   252: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_Z:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_Qe;
        //   255: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  39     51     54     58     Ljava/lang/ArithmeticException;
        //  48     64     67     71     Ljava/lang/ArithmeticException;
        //  58     80     83     87     Ljava/lang/ArithmeticException;
        //  71     88     91     95     Ljava/lang/ArithmeticException;
        //  165    176    179    183    Ljava/lang/ArithmeticException;
        //  173    185    185    189    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public Vulcan_Qe Vulcan_t(final Object[] array) {
        final long n = Vulcan_Qe.a ^ (long)array[0];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0121: {
            int n3 = 0;
            Label_0105: {
                Label_0087: {
                    int vulcan_d = 0;
                    Label_0064: {
                        Label_0042: {
                            int n2;
                            try {
                                n2 = (vulcan_d = (n3 = this.Vulcan_d));
                                if (vulcan_t != null) {
                                    break Label_0064;
                                }
                                if (n2 == 0) {
                                    break Label_0042;
                                }
                                break Label_0042;
                            }
                            catch (final ArithmeticException ex) {
                                throw a(ex);
                            }
                            try {
                                if (n2 == 0) {
                                    throw new ArithmeticException(Vulcan_Qe.b[11]);
                                }
                            }
                            catch (final ArithmeticException ex2) {
                                throw a(ex2);
                            }
                        }
                        n3 = (vulcan_d = this.Vulcan_d);
                        try {
                            if (n < 0L || vulcan_t != null) {
                                break Label_0121;
                            }
                            final int n4 = Integer.MIN_VALUE;
                            if (vulcan_d == n4) {
                                break Label_0087;
                            }
                            break Label_0105;
                        }
                        catch (final ArithmeticException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        final int n4 = Integer.MIN_VALUE;
                        if (vulcan_d == n4) {
                            throw new ArithmeticException(Vulcan_Qe.b[22]);
                        }
                    }
                    catch (final ArithmeticException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    final Vulcan_Qe vulcan_Qe = this;
                    if (vulcan_t != null) {
                        return vulcan_Qe;
                    }
                    n3 = this.Vulcan_d;
                }
                catch (final ArithmeticException ex5) {
                    throw a(ex5);
                }
            }
            try {
                if (n3 < 0) {
                    return new Vulcan_Qe(-this.Vulcan_I, -this.Vulcan_d);
                }
            }
            catch (final ArithmeticException ex6) {
                throw a(ex6);
            }
        }
        return new Vulcan_Qe(this.Vulcan_I, this.Vulcan_d);
    }
    
    public Vulcan_Qe Vulcan_f(final Object[] array) {
        final long n = Vulcan_Qe.a ^ (long)array[0];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0044: {
            try {
                final Vulcan_Qe vulcan_Qe = this;
                if (vulcan_t != null) {
                    return vulcan_Qe;
                }
                final int n2 = this.Vulcan_d;
                final int n3 = Integer.MIN_VALUE;
                if (n2 == n3) {
                    break Label_0044;
                }
                return new Vulcan_Qe(-this.Vulcan_d, this.Vulcan_I);
            }
            catch (final ArithmeticException ex) {
                throw a(ex);
            }
            try {
                final int n2 = this.Vulcan_d;
                final int n3 = Integer.MIN_VALUE;
                if (n2 == n3) {
                    throw new ArithmeticException(Vulcan_Qe.b[1]);
                }
            }
            catch (final ArithmeticException ex2) {
                throw a(ex2);
            }
        }
        return new Vulcan_Qe(-this.Vulcan_d, this.Vulcan_I);
    }
    
    public Vulcan_Qe Vulcan_A(final Object[] array) {
        final long n = Vulcan_Qe.a ^ (long)array[0] ^ 0x22879560519AL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        try {
            final Vulcan_Qe vulcan_f = this;
            if (vulcan_t != null) {
                return vulcan_f;
            }
            final int n2 = this.Vulcan_d;
            if (n2 >= 0) {
                return this;
            }
            return this.Vulcan_f(new Object[] { new Long(n) });
        }
        catch (final ArithmeticException ex) {
            throw a(ex);
        }
        try {
            final int n2 = this.Vulcan_d;
            if (n2 >= 0) {
                return this;
            }
        }
        catch (final ArithmeticException ex2) {
            throw a(ex2);
        }
        return this.Vulcan_f(new Object[] { new Long(n) });
    }
    
    public Vulcan_Qe Vulcan_v(final Object[] array) {
        final int intValue = (int)array[0];
        final long n2;
        final long n = n2 = (Vulcan_Qe.a ^ (long)array[1]);
        final long value = n2 ^ 0x6D3819E56B69L;
        final long n3 = n2 ^ 0x147687BC396FL;
        final long n4 = n2 ^ 0x7F15E6427117L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0318: {
            Label_0137: {
                Label_0114: {
                    AbstractCheck[] array2 = null;
                    Label_0104: {
                        int n6 = 0;
                        Label_0083: {
                            Label_0081: {
                                int n5;
                                try {
                                    final int n8;
                                    final int n7;
                                    n5 = (n6 = (n7 = (n8 = intValue)));
                                    if (vulcan_t != null) {
                                        break Label_0083;
                                    }
                                    final int n9 = 1;
                                    if (n5 == n9) {
                                        return this;
                                    }
                                    break Label_0081;
                                }
                                catch (final ArithmeticException ex) {
                                    throw a(ex);
                                }
                                try {
                                    final int n9 = 1;
                                    if (n5 == n9) {
                                        return this;
                                    }
                                }
                                catch (final ArithmeticException ex2) {
                                    throw a(ex2);
                                }
                            }
                            int n8;
                            int n7 = n6 = (n8 = intValue);
                            try {
                                array2 = vulcan_t;
                                if (n <= 0L) {
                                    break Label_0114;
                                }
                                if (array2 != null) {
                                    break Label_0114;
                                }
                                if (n6 == 0) {
                                    break Label_0104;
                                }
                                break Label_0104;
                            }
                            catch (final ArithmeticException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (n6 == 0) {
                                return Vulcan_Qe.Vulcan_A;
                            }
                        }
                        catch (final ArithmeticException ex4) {
                            throw a(ex4);
                        }
                    }
                    int n7;
                    int n8 = n7 = intValue;
                    try {
                        if (n <= 0L) {
                            break Label_0137;
                        }
                        if (array2 != null) {
                            break Label_0137;
                        }
                        if (n7 >= 0) {
                            break Label_0318;
                        }
                    }
                    catch (final ArithmeticException ex5) {
                        throw a(ex5);
                    }
                }
                int n8 = intValue;
                try {
                    if (n8 == Integer.MIN_VALUE) {
                        return this.Vulcan_t(new Object[] { new Long(n4) }).Vulcan_v(new Object[] { new Integer(2), new Long(value) }).Vulcan_v(new Object[] { new Integer(-(intValue / 2)), new Long(value) });
                    }
                }
                catch (final ArithmeticException ex6) {
                    throw a(ex6);
                }
            }
            return this.Vulcan_t(new Object[] { new Long(n4) }).Vulcan_v(new Object[] { new Integer(-intValue), new Long(value) });
        }
        final Vulcan_Qe vulcan_I = this.Vulcan_I(new Object[] { new Long(n3), this });
        try {
            if (intValue % 2 == 0) {
                return vulcan_I.Vulcan_v(new Object[] { new Integer(intValue / 2), new Long(value) });
            }
        }
        catch (final ArithmeticException ex7) {
            throw a(ex7);
        }
        return vulcan_I.Vulcan_v(new Object[] { new Integer(intValue / 2), new Long(value) }).Vulcan_I(new Object[] { new Long(n3), this });
    }
    
    private static int Vulcan_B(final Object[] p0) {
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
        //    21: istore_3       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore_1       
        //    32: pop            
        //    33: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    36: lload_1        
        //    37: lxor           
        //    38: lstore_1       
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    42: astore          5
        //    44: iload           4
        //    46: invokestatic    java/lang/Math.abs:(I)I
        //    49: aload           5
        //    51: ifnonnull       106
        //    54: iconst_1       
        //    55: if_icmple       98
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    64: athrow         
        //    65: iload_3        
        //    66: invokestatic    java/lang/Math.abs:(I)I
        //    69: aload           5
        //    71: lload_1        
        //    72: lconst_0       
        //    73: lcmp           
        //    74: ifle            111
        //    77: ifnonnull       109
        //    80: goto            87
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    86: athrow         
        //    87: iconst_1       
        //    88: if_icmpgt       107
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    97: athrow         
        //    98: iconst_1       
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   105: athrow         
        //   106: ireturn        
        //   107: iload           4
        //   109: aload           5
        //   111: lload_1        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: ifle            138
        //   117: ifnonnull       136
        //   120: ifle            135
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   129: athrow         
        //   130: iload           4
        //   132: ineg           
        //   133: istore          4
        //   135: iload_3        
        //   136: aload           5
        //   138: ifnonnull       155
        //   141: ifle            154
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   150: athrow         
        //   151: iload_3        
        //   152: ineg           
        //   153: istore_3       
        //   154: iconst_0       
        //   155: istore          6
        //   157: iload           4
        //   159: iconst_1       
        //   160: iand           
        //   161: ifne            250
        //   164: iload_3        
        //   165: iconst_1       
        //   166: iand           
        //   167: aload           5
        //   169: lload_1        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: iflt            180
        //   175: ifnonnull       258
        //   178: aload           5
        //   180: ifnonnull       258
        //   183: goto            190
        //   186: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   189: athrow         
        //   190: ifne            250
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   199: athrow         
        //   200: iload           6
        //   202: bipush          31
        //   204: aload           5
        //   206: lload_1        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            262
        //   212: ifnonnull       260
        //   215: goto            222
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   221: athrow         
        //   222: if_icmpge       250
        //   225: goto            232
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   231: athrow         
        //   232: iload           4
        //   234: iconst_2       
        //   235: idiv           
        //   236: istore          4
        //   238: iload_3        
        //   239: iconst_2       
        //   240: idiv           
        //   241: istore_3       
        //   242: iinc            6, 1
        //   245: aload           5
        //   247: ifnull          157
        //   250: lload_1        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: ifle            327
        //   256: iload           6
        //   258: bipush          31
        //   260: aload           5
        //   262: lload_1        
        //   263: lconst_0       
        //   264: lcmp           
        //   265: ifle            306
        //   268: ifnonnull       304
        //   271: if_icmpne       299
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   280: athrow         
        //   281: new             Ljava/lang/ArithmeticException;
        //   284: dup            
        //   285: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   288: bipush          18
        //   290: aaload         
        //   291: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   294: athrow         
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   298: athrow         
        //   299: iload           4
        //   301: iconst_1       
        //   302: iand           
        //   303: iconst_1       
        //   304: aload           5
        //   306: ifnonnull       330
        //   309: if_icmpne       327
        //   312: goto            319
        //   315: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   318: athrow         
        //   319: iload_3        
        //   320: goto            332
        //   323: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   326: athrow         
        //   327: iload           4
        //   329: iconst_2       
        //   330: idiv           
        //   331: ineg           
        //   332: istore          7
        //   334: iload           7
        //   336: iconst_1       
        //   337: iand           
        //   338: ifne            370
        //   341: iload           7
        //   343: iconst_2       
        //   344: idiv           
        //   345: istore          7
        //   347: aload           5
        //   349: lload_1        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: iflt            360
        //   355: ifnonnull       403
        //   358: aload           5
        //   360: ifnull          334
        //   363: goto            370
        //   366: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   369: athrow         
        //   370: iload           7
        //   372: aload           5
        //   374: ifnonnull       405
        //   377: ifle            403
        //   380: goto            387
        //   383: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   386: athrow         
        //   387: iload           7
        //   389: ineg           
        //   390: istore          4
        //   392: lload_1        
        //   393: lconst_0       
        //   394: lcmp           
        //   395: iflt            414
        //   398: aload           5
        //   400: ifnull          406
        //   403: iload           7
        //   405: istore_3       
        //   406: iload_3        
        //   407: iload           4
        //   409: isub           
        //   410: iconst_2       
        //   411: idiv           
        //   412: istore          7
        //   414: iload           7
        //   416: aload           5
        //   418: ifnonnull       445
        //   421: ifne            334
        //   424: lload_1        
        //   425: lconst_0       
        //   426: lcmp           
        //   427: iflt            347
        //   430: goto            437
        //   433: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   436: athrow         
        //   437: iload           4
        //   439: ineg           
        //   440: iconst_1       
        //   441: iload           6
        //   443: ishl           
        //   444: imul           
        //   445: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  44     58     61     65     Ljava/lang/ArithmeticException;
        //  54     80     83     87     Ljava/lang/ArithmeticException;
        //  65     91     94     98     Ljava/lang/ArithmeticException;
        //  87     99     102    106    Ljava/lang/ArithmeticException;
        //  109    123    126    130    Ljava/lang/ArithmeticException;
        //  136    144    147    151    Ljava/lang/ArithmeticException;
        //  164    183    186    190    Ljava/lang/ArithmeticException;
        //  178    193    196    200    Ljava/lang/ArithmeticException;
        //  190    215    218    222    Ljava/lang/ArithmeticException;
        //  200    225    228    232    Ljava/lang/ArithmeticException;
        //  260    274    277    281    Ljava/lang/ArithmeticException;
        //  271    295    295    299    Ljava/lang/ArithmeticException;
        //  304    312    315    319    Ljava/lang/ArithmeticException;
        //  309    323    323    327    Ljava/lang/ArithmeticException;
        //  347    363    366    370    Ljava/lang/ArithmeticException;
        //  370    380    383    387    Ljava/lang/ArithmeticException;
        //  414    424    433    437    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0065:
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
    
    private static int Vulcan_C(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long n = Vulcan_Qe.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final long n2 = intValue * (long)intValue2;
        final AbstractCheck[] array2 = vulcan_t;
        Label_0101: {
            long n4 = 0L;
            Label_0086: {
                long n5 = 0L;
                Label_0073: {
                    long n3;
                    try {
                        n3 = (n4 = (n5 = lcmp(n2, -2147483648L)));
                        if (array2 != null) {
                            break Label_0086;
                        }
                        if (n3 >= 0) {
                            break Label_0073;
                        }
                        break Label_0101;
                    }
                    catch (final ArithmeticException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 < 0) {
                            break Label_0101;
                        }
                        n5 = (n4 = lcmp(n2, 2147483647L));
                    }
                    catch (final ArithmeticException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (array2 != null) {
                        return (int)n5;
                    }
                    if (n4 > 0) {
                        break Label_0101;
                    }
                    return (int)n2;
                }
                catch (final ArithmeticException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n4 > 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[5]);
                }
            }
            catch (final ArithmeticException ex4) {
                throw a(ex4);
            }
        }
        long n5 = (int)n2;
        return (int)n5;
    }
    
    private static int Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = Vulcan_Qe.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final long n2 = intValue * (long)intValue2;
        final AbstractCheck[] array2 = vulcan_t;
        Label_0071: {
            long n3;
            try {
                final long n4;
                n3 = (n4 = lcmp(n2, 2147483647L));
                if (array2 != null) {
                    return (int)n4;
                }
                if (n3 > 0) {
                    break Label_0071;
                }
                return (int)n2;
            }
            catch (final ArithmeticException ex) {
                throw a(ex);
            }
            try {
                if (n3 > 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[12]);
                }
            }
            catch (final ArithmeticException ex2) {
                throw a(ex2);
            }
        }
        long n4 = (int)n2;
        return (int)n4;
    }
    
    private static int Vulcan_o(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long n = Vulcan_Qe.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final long n2 = intValue + (long)intValue2;
        final AbstractCheck[] array2 = vulcan_t;
        Label_0101: {
            long n4 = 0L;
            Label_0086: {
                long n5 = 0L;
                Label_0073: {
                    long n3;
                    try {
                        n3 = (n4 = (n5 = lcmp(n2, -2147483648L)));
                        if (array2 != null) {
                            break Label_0086;
                        }
                        if (n3 >= 0) {
                            break Label_0073;
                        }
                        break Label_0101;
                    }
                    catch (final ArithmeticException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 < 0) {
                            break Label_0101;
                        }
                        n5 = (n4 = lcmp(n2, 2147483647L));
                    }
                    catch (final ArithmeticException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (array2 != null) {
                        return (int)n5;
                    }
                    if (n4 > 0) {
                        break Label_0101;
                    }
                    return (int)n2;
                }
                catch (final ArithmeticException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n4 > 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[19]);
                }
            }
            catch (final ArithmeticException ex4) {
                throw a(ex4);
            }
        }
        long n5 = (int)n2;
        return (int)n5;
    }
    
    private static int Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = Vulcan_Qe.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        final long n2 = intValue - (long)intValue2;
        final AbstractCheck[] array2 = vulcan_t;
        Label_0101: {
            long n4 = 0L;
            Label_0086: {
                long n5 = 0L;
                Label_0073: {
                    long n3;
                    try {
                        n3 = (n4 = (n5 = lcmp(n2, -2147483648L)));
                        if (array2 != null) {
                            break Label_0086;
                        }
                        if (n3 >= 0) {
                            break Label_0073;
                        }
                        break Label_0101;
                    }
                    catch (final ArithmeticException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 < 0) {
                            break Label_0101;
                        }
                        n5 = (n4 = lcmp(n2, 2147483647L));
                    }
                    catch (final ArithmeticException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (array2 != null) {
                        return (int)n5;
                    }
                    if (n4 > 0) {
                        break Label_0101;
                    }
                    return (int)n2;
                }
                catch (final ArithmeticException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n4 > 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[17]);
                }
            }
            catch (final ArithmeticException ex4) {
                throw a(ex4);
            }
        }
        long n5 = (int)n2;
        return (int)n5;
    }
    
    public Vulcan_Qe Vulcan_N(final Object[] array) {
        return this.Vulcan_E(new Object[] { array[0], new Boolean(true), new Long(Vulcan_Qe.a ^ (long)array[1] ^ 0x3A8933FCAFCFL) });
    }
    
    public Vulcan_Qe Vulcan_i(final Object[] array) {
        return this.Vulcan_E(new Object[] { array[0], new Boolean(false), new Long(Vulcan_Qe.a ^ (long)array[1] ^ 0x5B886CCDEC91L) });
    }
    
    private Vulcan_Qe Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lac/vulcan/anticheat/Vulcan_Qe;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Boolean;
        //    14: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    17: istore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    33: lload_3        
        //    34: lxor           
        //    35: lstore_3       
        //    36: lload_3        
        //    37: dup2           
        //    38: ldc2_w          11103069659029
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          99982650811869
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          50466446894676
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          39902156705533
        //    62: lxor           
        //    63: lstore          12
        //    65: dup2           
        //    66: ldc2_w          140305467538663
        //    69: lxor           
        //    70: lstore          14
        //    72: dup2           
        //    73: ldc2_w          17985178106412
        //    76: lxor           
        //    77: lstore          16
        //    79: pop2           
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    83: astore          18
        //    85: aload_2        
        //    86: aload           18
        //    88: ifnonnull       120
        //    91: ifnonnull       119
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   100: athrow         
        //   101: new             Ljava/lang/IllegalArgumentException;
        //   104: dup            
        //   105: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   108: bipush          9
        //   110: aaload         
        //   111: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   114: athrow         
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   118: athrow         
        //   119: aload_0        
        //   120: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   123: aload           18
        //   125: lload_3        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            196
        //   131: ifnonnull       194
        //   134: ifne            190
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   143: athrow         
        //   144: iload           5
        //   146: ifeq            164
        //   149: goto            156
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   155: athrow         
        //   156: aload_2        
        //   157: goto            189
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   163: athrow         
        //   164: aload_2        
        //   165: lload           16
        //   167: iconst_1       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup_x2         
        //   172: dup_x2         
        //   173: pop            
        //   174: new             Ljava/lang/Long;
        //   177: dup_x2         
        //   178: dup_x2         
        //   179: pop            
        //   180: invokespecial   java/lang/Long.<init>:(J)V
        //   183: iconst_0       
        //   184: swap           
        //   185: aastore        
        //   186: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_f:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_Qe;
        //   189: areturn        
        //   190: aload_2        
        //   191: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   194: aload           18
        //   196: ifnonnull       273
        //   199: ifne            215
        //   202: goto            209
        //   205: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   208: athrow         
        //   209: aload_0        
        //   210: areturn        
        //   211: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   214: athrow         
        //   215: aload_0        
        //   216: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   219: aload_2        
        //   220: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   223: lload           14
        //   225: iconst_3       
        //   226: anewarray       Ljava/lang/Object;
        //   229: dup_x2         
        //   230: dup_x2         
        //   231: pop            
        //   232: new             Ljava/lang/Long;
        //   235: dup_x2         
        //   236: dup_x2         
        //   237: pop            
        //   238: invokespecial   java/lang/Long.<init>:(J)V
        //   241: iconst_2       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
        //   246: new             Ljava/lang/Integer;
        //   249: dup_x1         
        //   250: swap           
        //   251: invokespecial   java/lang/Integer.<init>:(I)V
        //   254: iconst_1       
        //   255: swap           
        //   256: aastore        
        //   257: dup_x1         
        //   258: swap           
        //   259: new             Ljava/lang/Integer;
        //   262: dup_x1         
        //   263: swap           
        //   264: invokespecial   java/lang/Integer.<init>:(I)V
        //   267: iconst_0       
        //   268: swap           
        //   269: aastore        
        //   270: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   273: istore          19
        //   275: iload           19
        //   277: aload           18
        //   279: ifnonnull       605
        //   282: iconst_1       
        //   283: if_icmpne       601
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   292: athrow         
        //   293: aload_0        
        //   294: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   297: aload_2        
        //   298: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   301: lload           10
        //   303: iconst_3       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x2         
        //   308: dup_x2         
        //   309: pop            
        //   310: new             Ljava/lang/Long;
        //   313: dup_x2         
        //   314: dup_x2         
        //   315: pop            
        //   316: invokespecial   java/lang/Long.<init>:(J)V
        //   319: iconst_2       
        //   320: swap           
        //   321: aastore        
        //   322: dup_x1         
        //   323: swap           
        //   324: new             Ljava/lang/Integer;
        //   327: dup_x1         
        //   328: swap           
        //   329: invokespecial   java/lang/Integer.<init>:(I)V
        //   332: iconst_1       
        //   333: swap           
        //   334: aastore        
        //   335: dup_x1         
        //   336: swap           
        //   337: new             Ljava/lang/Integer;
        //   340: dup_x1         
        //   341: swap           
        //   342: invokespecial   java/lang/Integer.<init>:(I)V
        //   345: iconst_0       
        //   346: swap           
        //   347: aastore        
        //   348: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_C:([Ljava/lang/Object;)I
        //   351: istore          20
        //   353: aload_2        
        //   354: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   357: aload_0        
        //   358: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   361: lload           10
        //   363: iconst_3       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x2         
        //   368: dup_x2         
        //   369: pop            
        //   370: new             Ljava/lang/Long;
        //   373: dup_x2         
        //   374: dup_x2         
        //   375: pop            
        //   376: invokespecial   java/lang/Long.<init>:(J)V
        //   379: iconst_2       
        //   380: swap           
        //   381: aastore        
        //   382: dup_x1         
        //   383: swap           
        //   384: new             Ljava/lang/Integer;
        //   387: dup_x1         
        //   388: swap           
        //   389: invokespecial   java/lang/Integer.<init>:(I)V
        //   392: iconst_1       
        //   393: swap           
        //   394: aastore        
        //   395: dup_x1         
        //   396: swap           
        //   397: new             Ljava/lang/Integer;
        //   400: dup_x1         
        //   401: swap           
        //   402: invokespecial   java/lang/Integer.<init>:(I)V
        //   405: iconst_0       
        //   406: swap           
        //   407: aastore        
        //   408: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_C:([Ljava/lang/Object;)I
        //   411: istore          21
        //   413: new             Lac/vulcan/anticheat/Vulcan_Qe;
        //   416: dup            
        //   417: iload           5
        //   419: ifeq            483
        //   422: iload           20
        //   424: iload           21
        //   426: lload           8
        //   428: iconst_3       
        //   429: anewarray       Ljava/lang/Object;
        //   432: dup_x2         
        //   433: dup_x2         
        //   434: pop            
        //   435: new             Ljava/lang/Long;
        //   438: dup_x2         
        //   439: dup_x2         
        //   440: pop            
        //   441: invokespecial   java/lang/Long.<init>:(J)V
        //   444: iconst_2       
        //   445: swap           
        //   446: aastore        
        //   447: dup_x1         
        //   448: swap           
        //   449: new             Ljava/lang/Integer;
        //   452: dup_x1         
        //   453: swap           
        //   454: invokespecial   java/lang/Integer.<init>:(I)V
        //   457: iconst_1       
        //   458: swap           
        //   459: aastore        
        //   460: dup_x1         
        //   461: swap           
        //   462: new             Ljava/lang/Integer;
        //   465: dup_x1         
        //   466: swap           
        //   467: invokespecial   java/lang/Integer.<init>:(I)V
        //   470: iconst_0       
        //   471: swap           
        //   472: aastore        
        //   473: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_o:([Ljava/lang/Object;)I
        //   476: goto            537
        //   479: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   482: athrow         
        //   483: lload           12
        //   485: iload           20
        //   487: iload           21
        //   489: iconst_3       
        //   490: anewarray       Ljava/lang/Object;
        //   493: dup_x1         
        //   494: swap           
        //   495: new             Ljava/lang/Integer;
        //   498: dup_x1         
        //   499: swap           
        //   500: invokespecial   java/lang/Integer.<init>:(I)V
        //   503: iconst_2       
        //   504: swap           
        //   505: aastore        
        //   506: dup_x1         
        //   507: swap           
        //   508: new             Ljava/lang/Integer;
        //   511: dup_x1         
        //   512: swap           
        //   513: invokespecial   java/lang/Integer.<init>:(I)V
        //   516: iconst_1       
        //   517: swap           
        //   518: aastore        
        //   519: dup_x2         
        //   520: dup_x2         
        //   521: pop            
        //   522: new             Ljava/lang/Long;
        //   525: dup_x2         
        //   526: dup_x2         
        //   527: pop            
        //   528: invokespecial   java/lang/Long.<init>:(J)V
        //   531: iconst_0       
        //   532: swap           
        //   533: aastore        
        //   534: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_b:([Ljava/lang/Object;)I
        //   537: aload_0        
        //   538: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   541: lload           6
        //   543: dup2_x1        
        //   544: pop2           
        //   545: aload_2        
        //   546: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   549: iconst_3       
        //   550: anewarray       Ljava/lang/Object;
        //   553: dup_x1         
        //   554: swap           
        //   555: new             Ljava/lang/Integer;
        //   558: dup_x1         
        //   559: swap           
        //   560: invokespecial   java/lang/Integer.<init>:(I)V
        //   563: iconst_2       
        //   564: swap           
        //   565: aastore        
        //   566: dup_x1         
        //   567: swap           
        //   568: new             Ljava/lang/Integer;
        //   571: dup_x1         
        //   572: swap           
        //   573: invokespecial   java/lang/Integer.<init>:(I)V
        //   576: iconst_1       
        //   577: swap           
        //   578: aastore        
        //   579: dup_x2         
        //   580: dup_x2         
        //   581: pop            
        //   582: new             Ljava/lang/Long;
        //   585: dup_x2         
        //   586: dup_x2         
        //   587: pop            
        //   588: invokespecial   java/lang/Long.<init>:(J)V
        //   591: iconst_0       
        //   592: swap           
        //   593: aastore        
        //   594: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_y:([Ljava/lang/Object;)I
        //   597: invokespecial   ac/vulcan/anticheat/Vulcan_Qe.<init>:(II)V
        //   600: areturn        
        //   601: aload_0        
        //   602: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   605: i2l            
        //   606: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   609: aload_2        
        //   610: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   613: iload           19
        //   615: idiv           
        //   616: i2l            
        //   617: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   620: invokevirtual   java/math/BigInteger.multiply:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   623: astore          20
        //   625: aload_2        
        //   626: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   629: i2l            
        //   630: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   633: aload_0        
        //   634: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   637: iload           19
        //   639: idiv           
        //   640: i2l            
        //   641: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   644: invokevirtual   java/math/BigInteger.multiply:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   647: astore          21
        //   649: iload           5
        //   651: ifeq            668
        //   654: aload           20
        //   656: aload           21
        //   658: invokevirtual   java/math/BigInteger.add:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   661: goto            675
        //   664: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   667: athrow         
        //   668: aload           20
        //   670: aload           21
        //   672: invokevirtual   java/math/BigInteger.subtract:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   675: astore          22
        //   677: aload           22
        //   679: iload           19
        //   681: i2l            
        //   682: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   685: invokevirtual   java/math/BigInteger.mod:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   688: invokevirtual   java/math/BigInteger.intValue:()I
        //   691: istore          23
        //   693: iload           23
        //   695: aload           18
        //   697: lload_3        
        //   698: lconst_0       
        //   699: lcmp           
        //   700: iflt            763
        //   703: ifnonnull       727
        //   706: ifne            725
        //   709: goto            716
        //   712: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   715: athrow         
        //   716: iload           19
        //   718: goto            779
        //   721: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   724: athrow         
        //   725: iload           23
        //   727: iload           19
        //   729: lload           14
        //   731: iconst_3       
        //   732: anewarray       Ljava/lang/Object;
        //   735: dup_x2         
        //   736: dup_x2         
        //   737: pop            
        //   738: new             Ljava/lang/Long;
        //   741: dup_x2         
        //   742: dup_x2         
        //   743: pop            
        //   744: invokespecial   java/lang/Long.<init>:(J)V
        //   747: iconst_2       
        //   748: swap           
        //   749: aastore        
        //   750: dup_x1         
        //   751: swap           
        //   752: new             Ljava/lang/Integer;
        //   755: dup_x1         
        //   756: swap           
        //   757: invokespecial   java/lang/Integer.<init>:(I)V
        //   760: iconst_1       
        //   761: swap           
        //   762: aastore        
        //   763: dup_x1         
        //   764: swap           
        //   765: new             Ljava/lang/Integer;
        //   768: dup_x1         
        //   769: swap           
        //   770: invokespecial   java/lang/Integer.<init>:(I)V
        //   773: iconst_0       
        //   774: swap           
        //   775: aastore        
        //   776: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   779: istore          24
        //   781: aload           22
        //   783: iload           24
        //   785: i2l            
        //   786: invokestatic    java/math/BigInteger.valueOf:(J)Ljava/math/BigInteger;
        //   789: invokevirtual   java/math/BigInteger.divide:(Ljava/math/BigInteger;)Ljava/math/BigInteger;
        //   792: astore          25
        //   794: aload           25
        //   796: invokevirtual   java/math/BigInteger.bitLength:()I
        //   799: bipush          31
        //   801: if_icmple       821
        //   804: new             Ljava/lang/ArithmeticException;
        //   807: dup            
        //   808: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   811: iconst_4       
        //   812: aaload         
        //   813: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //   816: athrow         
        //   817: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   820: athrow         
        //   821: new             Lac/vulcan/anticheat/Vulcan_Qe;
        //   824: dup            
        //   825: aload           25
        //   827: invokevirtual   java/math/BigInteger.intValue:()I
        //   830: aload_0        
        //   831: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   834: iload           19
        //   836: idiv           
        //   837: lload           6
        //   839: dup2_x1        
        //   840: pop2           
        //   841: aload_2        
        //   842: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   845: iload           24
        //   847: idiv           
        //   848: iconst_3       
        //   849: anewarray       Ljava/lang/Object;
        //   852: dup_x1         
        //   853: swap           
        //   854: new             Ljava/lang/Integer;
        //   857: dup_x1         
        //   858: swap           
        //   859: invokespecial   java/lang/Integer.<init>:(I)V
        //   862: iconst_2       
        //   863: swap           
        //   864: aastore        
        //   865: dup_x1         
        //   866: swap           
        //   867: new             Ljava/lang/Integer;
        //   870: dup_x1         
        //   871: swap           
        //   872: invokespecial   java/lang/Integer.<init>:(I)V
        //   875: iconst_1       
        //   876: swap           
        //   877: aastore        
        //   878: dup_x2         
        //   879: dup_x2         
        //   880: pop            
        //   881: new             Ljava/lang/Long;
        //   884: dup_x2         
        //   885: dup_x2         
        //   886: pop            
        //   887: invokespecial   java/lang/Long.<init>:(J)V
        //   890: iconst_0       
        //   891: swap           
        //   892: aastore        
        //   893: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_y:([Ljava/lang/Object;)I
        //   896: invokespecial   ac/vulcan/anticheat/Vulcan_Qe.<init>:(II)V
        //   899: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  85     94     97     101    Ljava/lang/ArithmeticException;
        //  91     115    115    119    Ljava/lang/ArithmeticException;
        //  120    137    140    144    Ljava/lang/ArithmeticException;
        //  134    149    152    156    Ljava/lang/ArithmeticException;
        //  144    160    160    164    Ljava/lang/ArithmeticException;
        //  194    202    205    209    Ljava/lang/ArithmeticException;
        //  199    211    211    215    Ljava/lang/ArithmeticException;
        //  275    286    289    293    Ljava/lang/ArithmeticException;
        //  413    479    479    483    Ljava/lang/ArithmeticException;
        //  649    664    664    668    Ljava/lang/ArithmeticException;
        //  693    709    712    716    Ljava/lang/ArithmeticException;
        //  706    721    721    725    Ljava/lang/ArithmeticException;
        //  794    817    817    821    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0144:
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
    
    public Vulcan_Qe Vulcan_I(final Object[] p0) {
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
        //    14: checkcast       Lac/vulcan/anticheat/Vulcan_Qe;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          29541433437298
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          67212589356467
        //    37: lxor           
        //    38: lstore          7
        //    40: dup2           
        //    41: ldc2_w          122442767781632
        //    44: lxor           
        //    45: lstore          9
        //    47: dup2           
        //    48: ldc2_w          7663243661750
        //    51: lxor           
        //    52: dup2           
        //    53: bipush          48
        //    55: lushr          
        //    56: l2i            
        //    57: istore          11
        //    59: dup2           
        //    60: bipush          16
        //    62: lshl           
        //    63: bipush          32
        //    65: lushr          
        //    66: l2i            
        //    67: istore          12
        //    69: dup2           
        //    70: bipush          48
        //    72: lshl           
        //    73: bipush          48
        //    75: lushr          
        //    76: l2i            
        //    77: istore          13
        //    79: pop2           
        //    80: pop2           
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    84: astore          14
        //    86: aload_2        
        //    87: aload           14
        //    89: ifnonnull       121
        //    92: ifnonnull       120
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   101: athrow         
        //   102: new             Ljava/lang/IllegalArgumentException;
        //   105: dup            
        //   106: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   109: bipush          9
        //   111: aaload         
        //   112: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   115: athrow         
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   119: athrow         
        //   120: aload_0        
        //   121: aload           14
        //   123: ifnonnull       168
        //   126: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   129: ifeq            165
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   138: athrow         
        //   139: aload_2        
        //   140: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   143: aload           14
        //   145: ifnonnull       227
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   154: athrow         
        //   155: ifne            169
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   164: athrow         
        //   165: getstatic       ac/vulcan/anticheat/Vulcan_Qe.Vulcan_p:Lac/vulcan/anticheat/Vulcan_Qe;
        //   168: areturn        
        //   169: aload_0        
        //   170: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   173: aload_2        
        //   174: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   177: lload           9
        //   179: iconst_3       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: new             Ljava/lang/Long;
        //   189: dup_x2         
        //   190: dup_x2         
        //   191: pop            
        //   192: invokespecial   java/lang/Long.<init>:(J)V
        //   195: iconst_2       
        //   196: swap           
        //   197: aastore        
        //   198: dup_x1         
        //   199: swap           
        //   200: new             Ljava/lang/Integer;
        //   203: dup_x1         
        //   204: swap           
        //   205: invokespecial   java/lang/Integer.<init>:(I)V
        //   208: iconst_1       
        //   209: swap           
        //   210: aastore        
        //   211: dup_x1         
        //   212: swap           
        //   213: new             Ljava/lang/Integer;
        //   216: dup_x1         
        //   217: swap           
        //   218: invokespecial   java/lang/Integer.<init>:(I)V
        //   221: iconst_0       
        //   222: swap           
        //   223: aastore        
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   227: istore          15
        //   229: aload_2        
        //   230: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   233: aload_0        
        //   234: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   237: lload           9
        //   239: iconst_3       
        //   240: anewarray       Ljava/lang/Object;
        //   243: dup_x2         
        //   244: dup_x2         
        //   245: pop            
        //   246: new             Ljava/lang/Long;
        //   249: dup_x2         
        //   250: dup_x2         
        //   251: pop            
        //   252: invokespecial   java/lang/Long.<init>:(J)V
        //   255: iconst_2       
        //   256: swap           
        //   257: aastore        
        //   258: dup_x1         
        //   259: swap           
        //   260: new             Ljava/lang/Integer;
        //   263: dup_x1         
        //   264: swap           
        //   265: invokespecial   java/lang/Integer.<init>:(I)V
        //   268: iconst_1       
        //   269: swap           
        //   270: aastore        
        //   271: dup_x1         
        //   272: swap           
        //   273: new             Ljava/lang/Integer;
        //   276: dup_x1         
        //   277: swap           
        //   278: invokespecial   java/lang/Integer.<init>:(I)V
        //   281: iconst_0       
        //   282: swap           
        //   283: aastore        
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_B:([Ljava/lang/Object;)I
        //   287: istore          16
        //   289: aload_0        
        //   290: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   293: iload           15
        //   295: idiv           
        //   296: aload_2        
        //   297: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   300: iload           16
        //   302: idiv           
        //   303: lload           7
        //   305: iconst_3       
        //   306: anewarray       Ljava/lang/Object;
        //   309: dup_x2         
        //   310: dup_x2         
        //   311: pop            
        //   312: new             Ljava/lang/Long;
        //   315: dup_x2         
        //   316: dup_x2         
        //   317: pop            
        //   318: invokespecial   java/lang/Long.<init>:(J)V
        //   321: iconst_2       
        //   322: swap           
        //   323: aastore        
        //   324: dup_x1         
        //   325: swap           
        //   326: new             Ljava/lang/Integer;
        //   329: dup_x1         
        //   330: swap           
        //   331: invokespecial   java/lang/Integer.<init>:(I)V
        //   334: iconst_1       
        //   335: swap           
        //   336: aastore        
        //   337: dup_x1         
        //   338: swap           
        //   339: new             Ljava/lang/Integer;
        //   342: dup_x1         
        //   343: swap           
        //   344: invokespecial   java/lang/Integer.<init>:(I)V
        //   347: iconst_0       
        //   348: swap           
        //   349: aastore        
        //   350: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_C:([Ljava/lang/Object;)I
        //   353: iload           11
        //   355: i2c            
        //   356: swap           
        //   357: aload_0        
        //   358: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   361: iload           16
        //   363: idiv           
        //   364: lload           5
        //   366: dup2_x1        
        //   367: pop2           
        //   368: aload_2        
        //   369: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   372: iload           15
        //   374: idiv           
        //   375: iconst_3       
        //   376: anewarray       Ljava/lang/Object;
        //   379: dup_x1         
        //   380: swap           
        //   381: new             Ljava/lang/Integer;
        //   384: dup_x1         
        //   385: swap           
        //   386: invokespecial   java/lang/Integer.<init>:(I)V
        //   389: iconst_2       
        //   390: swap           
        //   391: aastore        
        //   392: dup_x1         
        //   393: swap           
        //   394: new             Ljava/lang/Integer;
        //   397: dup_x1         
        //   398: swap           
        //   399: invokespecial   java/lang/Integer.<init>:(I)V
        //   402: iconst_1       
        //   403: swap           
        //   404: aastore        
        //   405: dup_x2         
        //   406: dup_x2         
        //   407: pop            
        //   408: new             Ljava/lang/Long;
        //   411: dup_x2         
        //   412: dup_x2         
        //   413: pop            
        //   414: invokespecial   java/lang/Long.<init>:(J)V
        //   417: iconst_0       
        //   418: swap           
        //   419: aastore        
        //   420: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_y:([Ljava/lang/Object;)I
        //   423: iload           12
        //   425: swap           
        //   426: iload           13
        //   428: i2c            
        //   429: swap           
        //   430: iconst_5       
        //   431: anewarray       Ljava/lang/Object;
        //   434: dup_x1         
        //   435: swap           
        //   436: new             Ljava/lang/Integer;
        //   439: dup_x1         
        //   440: swap           
        //   441: invokespecial   java/lang/Integer.<init>:(I)V
        //   444: iconst_4       
        //   445: swap           
        //   446: aastore        
        //   447: dup_x1         
        //   448: swap           
        //   449: new             Ljava/lang/Integer;
        //   452: dup_x1         
        //   453: swap           
        //   454: invokespecial   java/lang/Integer.<init>:(I)V
        //   457: iconst_3       
        //   458: swap           
        //   459: aastore        
        //   460: dup_x1         
        //   461: swap           
        //   462: new             Ljava/lang/Integer;
        //   465: dup_x1         
        //   466: swap           
        //   467: invokespecial   java/lang/Integer.<init>:(I)V
        //   470: iconst_2       
        //   471: swap           
        //   472: aastore        
        //   473: dup_x1         
        //   474: swap           
        //   475: new             Ljava/lang/Integer;
        //   478: dup_x1         
        //   479: swap           
        //   480: invokespecial   java/lang/Integer.<init>:(I)V
        //   483: iconst_1       
        //   484: swap           
        //   485: aastore        
        //   486: dup_x1         
        //   487: swap           
        //   488: new             Ljava/lang/Integer;
        //   491: dup_x1         
        //   492: swap           
        //   493: invokespecial   java/lang/Integer.<init>:(I)V
        //   496: iconst_0       
        //   497: swap           
        //   498: aastore        
        //   499: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.Vulcan_s:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_Qe;
        //   502: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  86     95     98     102    Ljava/lang/ArithmeticException;
        //  92     116    116    120    Ljava/lang/ArithmeticException;
        //  121    132    135    139    Ljava/lang/ArithmeticException;
        //  126    148    151    155    Ljava/lang/ArithmeticException;
        //  139    158    161    165    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0139:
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
    
    public Vulcan_Qe Vulcan_m(final Object[] array) {
        final Vulcan_Qe vulcan_Qe = (Vulcan_Qe)array[0];
        final long n = Vulcan_Qe.a ^ (long)array[1];
        final long n2 = n ^ 0x6794088FD06EL;
        final long n3 = n ^ 0xCF769719816L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0102: {
            Vulcan_Qe vulcan_Qe3 = null;
            Label_0084: {
                Label_0064: {
                    Vulcan_Qe vulcan_Qe2;
                    try {
                        final Vulcan_Qe vulcan_I;
                        vulcan_Qe2 = (vulcan_Qe3 = (vulcan_I = vulcan_Qe));
                        if (vulcan_t != null) {
                            break Label_0084;
                        }
                        if (vulcan_Qe2 == null) {
                            break Label_0064;
                        }
                        break Label_0064;
                    }
                    catch (final ArithmeticException ex) {
                        throw a(ex);
                    }
                    try {
                        if (vulcan_Qe2 == null) {
                            throw new IllegalArgumentException(Vulcan_Qe.b[21]);
                        }
                    }
                    catch (final ArithmeticException ex2) {
                        throw a(ex2);
                    }
                }
                Vulcan_Qe vulcan_I = vulcan_Qe3 = vulcan_Qe;
                try {
                    if (vulcan_t != null) {
                        return vulcan_I;
                    }
                    final int n4 = vulcan_Qe3.Vulcan_d;
                    if (n4 == 0) {
                        break Label_0102;
                    }
                    return this.Vulcan_I(new Object[] { new Long(n2), vulcan_Qe.Vulcan_t(new Object[] { new Long(n3) }) });
                }
                catch (final ArithmeticException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final int n4 = vulcan_Qe3.Vulcan_d;
                if (n4 == 0) {
                    throw new ArithmeticException(Vulcan_Qe.b[15]);
                }
            }
            catch (final ArithmeticException ex4) {
                throw a(ex4);
            }
        }
        return this.Vulcan_I(new Object[] { new Long(n2), vulcan_Qe.Vulcan_t(new Object[] { new Long(n3) }) });
    }
    
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          50737858283059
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
        //    26: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    35: athrow         
        //    36: aload_1        
        //    37: aload           4
        //    39: ifnonnull       62
        //    42: instanceof      Lac/vulcan/anticheat/Vulcan_Qe;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lac/vulcan/anticheat/Vulcan_Qe;
        //    65: astore          5
        //    67: aload_0        
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:([Ljava/lang/Object;)I
        //    75: aload           5
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:([Ljava/lang/Object;)I
        //    84: aload           4
        //    86: ifnonnull       135
        //    89: if_icmpne       142
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    98: athrow         
        //    99: aload_0        
        //   100: iconst_0       
        //   101: anewarray       Ljava/lang/Object;
        //   104: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_O:([Ljava/lang/Object;)I
        //   107: aload           4
        //   109: ifnonnull       139
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   118: athrow         
        //   119: aload           5
        //   121: iconst_0       
        //   122: anewarray       Ljava/lang/Object;
        //   125: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_O:([Ljava/lang/Object;)I
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   134: athrow         
        //   135: if_icmpne       142
        //   138: iconst_1       
        //   139: goto            143
        //   142: iconst_0       
        //   143: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  13     23     26     30     Ljava/lang/ArithmeticException;
        //  19     32     32     36     Ljava/lang/ArithmeticException;
        //  37     48     51     55     Ljava/lang/ArithmeticException;
        //  42     57     57     61     Ljava/lang/ArithmeticException;
        //  67     92     95     99     Ljava/lang/ArithmeticException;
        //  89     112    115    119    Ljava/lang/ArithmeticException;
        //  99     128    131    135    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0099:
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
        final long n = Vulcan_Qe.a ^ 0x72DCEDFD87C7L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0030: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = this.Vulcan_G);
                if (vulcan_t != null) {
                    return n3;
                }
                if (n2 == 0) {
                    break Label_0030;
                }
                return this.Vulcan_G;
            }
            catch (final ArithmeticException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    this.Vulcan_G = 37 * (629 + this.Vulcan_I(new Object[0])) + this.Vulcan_O(new Object[0]);
                }
            }
            catch (final ArithmeticException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_G;
    }
    
    public int compareTo(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          94999642842177
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: aload_1        
        //    12: checkcast       Lac/vulcan/anticheat/Vulcan_Qe;
        //    15: astore          5
        //    17: astore          4
        //    19: aload_0        
        //    20: aload           4
        //    22: ifnonnull       44
        //    25: aload           5
        //    27: if_acmpne       43
        //    30: goto            37
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    36: athrow         
        //    37: iconst_0       
        //    38: ireturn        
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    42: athrow         
        //    43: aload_0        
        //    44: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //    47: aload           4
        //    49: ifnonnull       108
        //    52: aload           5
        //    54: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //    57: if_icmpne       104
        //    60: goto            67
        //    63: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    66: athrow         
        //    67: aload_0        
        //    68: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //    71: aload           4
        //    73: ifnonnull       108
        //    76: goto            83
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    82: athrow         
        //    83: aload           5
        //    85: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //    88: if_icmpne       104
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    97: athrow         
        //    98: iconst_0       
        //    99: ireturn        
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   103: athrow         
        //   104: aload_0        
        //   105: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   108: i2l            
        //   109: aload           5
        //   111: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   114: i2l            
        //   115: lmul           
        //   116: lstore          6
        //   118: aload           5
        //   120: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   123: i2l            
        //   124: aload_0        
        //   125: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   128: i2l            
        //   129: lmul           
        //   130: lstore          8
        //   132: lload           6
        //   134: lload           8
        //   136: lcmp           
        //   137: aload           4
        //   139: ifnonnull       163
        //   142: ifne            158
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   151: athrow         
        //   152: iconst_0       
        //   153: ireturn        
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   157: athrow         
        //   158: lload           6
        //   160: lload           8
        //   162: lcmp           
        //   163: aload           4
        //   165: ifnonnull       185
        //   168: ifge            184
        //   171: goto            178
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   177: athrow         
        //   178: iconst_m1      
        //   179: ireturn        
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   183: athrow         
        //   184: iconst_1       
        //   185: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  19     30     33     37     Ljava/lang/ArithmeticException;
        //  25     39     39     43     Ljava/lang/ArithmeticException;
        //  44     60     63     67     Ljava/lang/ArithmeticException;
        //  52     76     79     83     Ljava/lang/ArithmeticException;
        //  67     91     94     98     Ljava/lang/ArithmeticException;
        //  83     100    100    104    Ljava/lang/ArithmeticException;
        //  132    145    148    152    Ljava/lang/ArithmeticException;
        //  142    154    154    158    Ljava/lang/ArithmeticException;
        //  163    171    174    178    Ljava/lang/ArithmeticException;
        //  168    180    180    184    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0067:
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
    
    public String toString() {
        final long n = Vulcan_Qe.a ^ 0x4AB35D73EF90L;
        final long n2 = n ^ 0x6C074EFA0242L;
        final long value = n ^ 0x293F727B2A74L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0047: {
            String s;
            try {
                final String s2;
                s = (s2 = this.Vulcan_n);
                if (vulcan_t != null) {
                    return s2;
                }
                if (s == null) {
                    break Label_0047;
                }
                return this.Vulcan_n;
            }
            catch (final ArithmeticException ex) {
                throw a(ex);
            }
            try {
                if (s == null) {
                    this.Vulcan_n = new Vulcan__R(32).Vulcan_Cu(new Object[] { new Integer(this.Vulcan_I(new Object[0])), new Long(n2) }).Vulcan_X(new Object[] { new Integer(47), new Long(value) }).Vulcan_Cu(new Object[] { new Integer(this.Vulcan_O(new Object[0])), new Long(n2) }).toString();
                }
            }
            catch (final ArithmeticException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_n;
    }
    
    public String Vulcan_V(final Object[] p0) {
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
        //    12: getstatic       ac/vulcan/anticheat/Vulcan_Qe.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          109031996090887
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          41857709261361
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          8
        //    39: aload_0        
        //    40: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //    43: aload           8
        //    45: ifnonnull       767
        //    48: ifnonnull       763
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    57: athrow         
        //    58: aload_0        
        //    59: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: iflt            132
        //    68: aload           8
        //    70: ifnonnull       132
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    79: athrow         
        //    80: lload_2        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: iflt            125
        //    86: ifne            121
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //    95: athrow         
        //    96: aload_0        
        //    97: lload_2        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: ifle            764
        //   103: ldc_w           "0"
        //   106: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   109: aload           8
        //   111: ifnull          763
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   120: athrow         
        //   121: aload_0        
        //   122: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   125: goto            132
        //   128: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   131: athrow         
        //   132: aload_0        
        //   133: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            217
        //   142: aload           8
        //   144: ifnonnull       217
        //   147: if_icmpne       182
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   156: athrow         
        //   157: aload_0        
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            764
        //   164: ldc_w           "1"
        //   167: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   170: aload           8
        //   172: ifnull          763
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   181: athrow         
        //   182: aload_0        
        //   183: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            271
        //   192: aload           8
        //   194: ifnonnull       271
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   203: athrow         
        //   204: iconst_m1      
        //   205: aload_0        
        //   206: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   209: imul           
        //   210: goto            217
        //   213: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   216: athrow         
        //   217: if_icmpne       248
        //   220: aload_0        
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: iflt            764
        //   227: getstatic       ac/vulcan/anticheat/Vulcan_Qe.b:[Ljava/lang/String;
        //   230: bipush          23
        //   232: aaload         
        //   233: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   236: aload           8
        //   238: ifnull          763
        //   241: goto            248
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   247: athrow         
        //   248: aload_0        
        //   249: aload           8
        //   251: ifnonnull       293
        //   254: goto            261
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   260: athrow         
        //   261: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   270: athrow         
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            285
        //   277: ifle            292
        //   280: aload_0        
        //   281: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   284: ineg           
        //   285: goto            296
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   291: athrow         
        //   292: aload_0        
        //   293: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:I
        //   296: aload_0        
        //   297: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:I
        //   300: ineg           
        //   301: if_icmpge       611
        //   304: aload_0        
        //   305: iconst_0       
        //   306: anewarray       Ljava/lang/Object;
        //   309: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_h:([Ljava/lang/Object;)I
        //   312: istore          9
        //   314: aload           8
        //   316: lload_2        
        //   317: lconst_0       
        //   318: lcmp           
        //   319: ifle            361
        //   322: ifnonnull       359
        //   325: iload           9
        //   327: ifne            370
        //   330: goto            337
        //   333: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   336: athrow         
        //   337: aload_0        
        //   338: aload_0        
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:([Ljava/lang/Object;)I
        //   346: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   349: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   352: goto            359
        //   355: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   358: athrow         
        //   359: aload           8
        //   361: lload_2        
        //   362: lconst_0       
        //   363: lcmp           
        //   364: ifle            608
        //   367: ifnull          600
        //   370: aload_0        
        //   371: new             Lac/vulcan/anticheat/Vulcan__R;
        //   374: dup            
        //   375: bipush          32
        //   377: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   380: aload_0        
        //   381: iconst_0       
        //   382: anewarray       Ljava/lang/Object;
        //   385: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_d:([Ljava/lang/Object;)I
        //   388: lload           4
        //   390: iconst_2       
        //   391: anewarray       Ljava/lang/Object;
        //   394: dup_x2         
        //   395: dup_x2         
        //   396: pop            
        //   397: new             Ljava/lang/Long;
        //   400: dup_x2         
        //   401: dup_x2         
        //   402: pop            
        //   403: invokespecial   java/lang/Long.<init>:(J)V
        //   406: iconst_1       
        //   407: swap           
        //   408: aastore        
        //   409: dup_x1         
        //   410: swap           
        //   411: new             Ljava/lang/Integer;
        //   414: dup_x1         
        //   415: swap           
        //   416: invokespecial   java/lang/Integer.<init>:(I)V
        //   419: iconst_0       
        //   420: swap           
        //   421: aastore        
        //   422: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   425: bipush          32
        //   427: lload           6
        //   429: iconst_2       
        //   430: anewarray       Ljava/lang/Object;
        //   433: dup_x2         
        //   434: dup_x2         
        //   435: pop            
        //   436: new             Ljava/lang/Long;
        //   439: dup_x2         
        //   440: dup_x2         
        //   441: pop            
        //   442: invokespecial   java/lang/Long.<init>:(J)V
        //   445: iconst_1       
        //   446: swap           
        //   447: aastore        
        //   448: dup_x1         
        //   449: swap           
        //   450: new             Ljava/lang/Integer;
        //   453: dup_x1         
        //   454: swap           
        //   455: invokespecial   java/lang/Integer.<init>:(I)V
        //   458: iconst_0       
        //   459: swap           
        //   460: aastore        
        //   461: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   464: iload           9
        //   466: lload           4
        //   468: iconst_2       
        //   469: anewarray       Ljava/lang/Object;
        //   472: dup_x2         
        //   473: dup_x2         
        //   474: pop            
        //   475: new             Ljava/lang/Long;
        //   478: dup_x2         
        //   479: dup_x2         
        //   480: pop            
        //   481: invokespecial   java/lang/Long.<init>:(J)V
        //   484: iconst_1       
        //   485: swap           
        //   486: aastore        
        //   487: dup_x1         
        //   488: swap           
        //   489: new             Ljava/lang/Integer;
        //   492: dup_x1         
        //   493: swap           
        //   494: invokespecial   java/lang/Integer.<init>:(I)V
        //   497: iconst_0       
        //   498: swap           
        //   499: aastore        
        //   500: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   503: bipush          47
        //   505: lload           6
        //   507: iconst_2       
        //   508: anewarray       Ljava/lang/Object;
        //   511: dup_x2         
        //   512: dup_x2         
        //   513: pop            
        //   514: new             Ljava/lang/Long;
        //   517: dup_x2         
        //   518: dup_x2         
        //   519: pop            
        //   520: invokespecial   java/lang/Long.<init>:(J)V
        //   523: iconst_1       
        //   524: swap           
        //   525: aastore        
        //   526: dup_x1         
        //   527: swap           
        //   528: new             Ljava/lang/Integer;
        //   531: dup_x1         
        //   532: swap           
        //   533: invokespecial   java/lang/Integer.<init>:(I)V
        //   536: iconst_0       
        //   537: swap           
        //   538: aastore        
        //   539: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   542: aload_0        
        //   543: iconst_0       
        //   544: anewarray       Ljava/lang/Object;
        //   547: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_O:([Ljava/lang/Object;)I
        //   550: lload           4
        //   552: iconst_2       
        //   553: anewarray       Ljava/lang/Object;
        //   556: dup_x2         
        //   557: dup_x2         
        //   558: pop            
        //   559: new             Ljava/lang/Long;
        //   562: dup_x2         
        //   563: dup_x2         
        //   564: pop            
        //   565: invokespecial   java/lang/Long.<init>:(J)V
        //   568: iconst_1       
        //   569: swap           
        //   570: aastore        
        //   571: dup_x1         
        //   572: swap           
        //   573: new             Ljava/lang/Integer;
        //   576: dup_x1         
        //   577: swap           
        //   578: invokespecial   java/lang/Integer.<init>:(I)V
        //   581: iconst_0       
        //   582: swap           
        //   583: aastore        
        //   584: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   587: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   590: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   593: goto            600
        //   596: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   599: athrow         
        //   600: lload_2        
        //   601: lconst_0       
        //   602: lcmp           
        //   603: ifle            756
        //   606: aload           8
        //   608: ifnull          763
        //   611: aload_0        
        //   612: new             Lac/vulcan/anticheat/Vulcan__R;
        //   615: dup            
        //   616: bipush          32
        //   618: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   621: aload_0        
        //   622: iconst_0       
        //   623: anewarray       Ljava/lang/Object;
        //   626: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_I:([Ljava/lang/Object;)I
        //   629: lload           4
        //   631: iconst_2       
        //   632: anewarray       Ljava/lang/Object;
        //   635: dup_x2         
        //   636: dup_x2         
        //   637: pop            
        //   638: new             Ljava/lang/Long;
        //   641: dup_x2         
        //   642: dup_x2         
        //   643: pop            
        //   644: invokespecial   java/lang/Long.<init>:(J)V
        //   647: iconst_1       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x1         
        //   651: swap           
        //   652: new             Ljava/lang/Integer;
        //   655: dup_x1         
        //   656: swap           
        //   657: invokespecial   java/lang/Integer.<init>:(I)V
        //   660: iconst_0       
        //   661: swap           
        //   662: aastore        
        //   663: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   666: bipush          47
        //   668: lload           6
        //   670: iconst_2       
        //   671: anewarray       Ljava/lang/Object;
        //   674: dup_x2         
        //   675: dup_x2         
        //   676: pop            
        //   677: new             Ljava/lang/Long;
        //   680: dup_x2         
        //   681: dup_x2         
        //   682: pop            
        //   683: invokespecial   java/lang/Long.<init>:(J)V
        //   686: iconst_1       
        //   687: swap           
        //   688: aastore        
        //   689: dup_x1         
        //   690: swap           
        //   691: new             Ljava/lang/Integer;
        //   694: dup_x1         
        //   695: swap           
        //   696: invokespecial   java/lang/Integer.<init>:(I)V
        //   699: iconst_0       
        //   700: swap           
        //   701: aastore        
        //   702: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   705: aload_0        
        //   706: iconst_0       
        //   707: anewarray       Ljava/lang/Object;
        //   710: invokevirtual   ac/vulcan/anticheat/Vulcan_Qe.Vulcan_O:([Ljava/lang/Object;)I
        //   713: lload           4
        //   715: iconst_2       
        //   716: anewarray       Ljava/lang/Object;
        //   719: dup_x2         
        //   720: dup_x2         
        //   721: pop            
        //   722: new             Ljava/lang/Long;
        //   725: dup_x2         
        //   726: dup_x2         
        //   727: pop            
        //   728: invokespecial   java/lang/Long.<init>:(J)V
        //   731: iconst_1       
        //   732: swap           
        //   733: aastore        
        //   734: dup_x1         
        //   735: swap           
        //   736: new             Ljava/lang/Integer;
        //   739: dup_x1         
        //   740: swap           
        //   741: invokespecial   java/lang/Integer.<init>:(I)V
        //   744: iconst_0       
        //   745: swap           
        //   746: aastore        
        //   747: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   750: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   753: putfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   756: goto            763
        //   759: invokestatic    ac/vulcan/anticheat/Vulcan_Qe.a:(Ljava/lang/ArithmeticException;)Ljava/lang/ArithmeticException;
        //   762: athrow         
        //   763: aload_0        
        //   764: getfield        ac/vulcan/anticheat/Vulcan_Qe.Vulcan_T:Ljava/lang/String;
        //   767: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  39     51     54     58     Ljava/lang/ArithmeticException;
        //  48     73     76     80     Ljava/lang/ArithmeticException;
        //  58     89     92     96     Ljava/lang/ArithmeticException;
        //  80     114    117    121    Ljava/lang/ArithmeticException;
        //  96     125    128    132    Ljava/lang/ArithmeticException;
        //  132    150    153    157    Ljava/lang/ArithmeticException;
        //  147    175    178    182    Ljava/lang/ArithmeticException;
        //  157    197    200    204    Ljava/lang/ArithmeticException;
        //  182    210    213    217    Ljava/lang/ArithmeticException;
        //  217    241    244    248    Ljava/lang/ArithmeticException;
        //  220    254    257    261    Ljava/lang/ArithmeticException;
        //  248    264    267    271    Ljava/lang/ArithmeticException;
        //  271    288    288    292    Ljava/lang/ArithmeticException;
        //  314    330    333    337    Ljava/lang/ArithmeticException;
        //  325    352    355    359    Ljava/lang/ArithmeticException;
        //  359    593    596    600    Ljava/lang/ArithmeticException;
        //  600    756    759    763    Ljava/lang/ArithmeticException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
        a = Vulcan_a.a(-1462593543699666752L, -271112254269308584L, null).a(16519357267575L);
        final String[] b2 = new String[24];
        int n = 0;
        final String s;
        final int length = (s = "\u001bcuHS[)*yq\u001cR\\d\"~c\u001c\u001d@+;+r\r\u001d@!(jd\u0001KK\u001d }u\u001a[B+810\u001cRAd#jb\u000fX\u000e0 +~\rZO0*\u0016 }u\u001a[B+810\u000b\\@c;+~\rZO0*$\u001bcuHYK* fy\u0006\\Z+=+}\u001dNZd!ddH_Kd!nw\tIG2*, }u\u001a[B+810\u0006HC!=jd\u0007O\u000e0 d0\u0004\\\\#*+q\u000eIK6ofe\u0004IG4#r\r }u\u001a[B+810\u0005HB4\u001bcuH[\\%,\u007fy\u0007S\u000e' ~|\f\u001d@+;+r\r\u001d^%=xu\f\u001dO7o\u007fx\r\u001dH+=fq\u001c\u001dvd\u0016$J \u001bcuHYK* fy\u0006\\Z+=+}\u001dNZd!ddH_Kd5nb\u0007/\u0001~}\rOO0 y0\u001cRAd#jb\u000fX\u000e0 +b\rM\\!<n~\u001c\u001dO7oj~Ht@0*lu\u001a\u0013\u001d\u001bcuH[\\%,\u007fy\u0007S\u000e):xdHSA0oiuHS[(# \u001bcuHYK* fy\u0006\\Z+=+}\u001dNZd!ddH_Kd5nb\u0007\u0016\u001aeq\nQKd;d0\u0001SX!=\u007f0\u0012X\\+a\u0010 }u\u001a[B+810\u0005HB\u0014 x\u001b\u001bcuHNZ6&ewHP[7;+~\u0007I\u000e&*+~\u001dQB$\u001aeq\nQKd;d0\u000bR@2*ydHYA1-guHIAd)yq\u000bIG+!*\u001bcuH[\\%,\u007fy\u0007S\u000e0 +t\u0001KG *+r\u0011\u001dC1<\u007f0\u0006RZd-n0\u0012X\\+;\u001bcuHKO(:n0\u0005H]0oe\u007f\u001c\u001dL!olb\r\\Z!=+d\u0000\\@d\u0006ed\rZK6aFQ0bx\u0005\u0003^UHR\\d\u0001j^\r }u\u001a[B+810\tYJ\u0015 }u\u001a[B+810\u000f^Jd&x0Zc\u001du\r }u\u001a[B+810\tYJ\u0016 }u\u001a[B+810\u000b\\@c;+~\rZO0*\u001d\u001bcuH[\\%,\u007fy\u0007S\u000e):xdHSA0oiuHS[(#").length();
        int char1 = 34;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 73);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0176: {
                    if (length2 > 1) {
                        break Label_0176;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 6;
                            case 1 -> 66;
                            case 2 -> 89;
                            case 3 -> 33;
                            case 4 -> 116;
                            case 5 -> 103;
                            default -> 13;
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
        final int length3 = (s3 = "-px\u0017VO&5<=\u0006QMn6&s\u0000WB='&s\u0010]F;#rr\u0017\u0002o7").length();
        int char2 = 32;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 68);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0372: {
                    if (length4 > 1) {
                        break Label_0372;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 6;
                            case 1 -> 66;
                            case 2 -> 89;
                            case 3 -> 33;
                            case 4 -> 116;
                            case 5 -> 103;
                            default -> 13;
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
        Vulcan_p = new Vulcan_Qe(0, 1);
        Vulcan_A = new Vulcan_Qe(1, 1);
        Vulcan_f = new Vulcan_Qe(1, 2);
        Vulcan_k = new Vulcan_Qe(1, 3);
        Vulcan_z = new Vulcan_Qe(2, 3);
        Vulcan_M = new Vulcan_Qe(1, 4);
        Vulcan__ = new Vulcan_Qe(2, 4);
        Vulcan_B = new Vulcan_Qe(3, 4);
        Vulcan_V = new Vulcan_Qe(1, 5);
        Vulcan_u = new Vulcan_Qe(2, 5);
        Vulcan_N = new Vulcan_Qe(3, 5);
        Vulcan_X = new Vulcan_Qe(4, 5);
    }
    
    private static ArithmeticException a(final ArithmeticException ex) {
        return ex;
    }
}
