// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_QP
{
    public static final Vulcan__Y Vulcan_Z;
    private static final long a;
    private static final String[] b;
    
    public static Object Vulcan_O(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final Object o2 = array[2];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Object o3 = null;
        Label_0057: {
            try {
                o3 = o;
                if (!vulcan_t) {
                    return o3;
                }
                if (o3 == null) {
                    break Label_0057;
                }
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            return o3;
        }
        return o3;
    }
    
    public static boolean Vulcan_w(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final Object o2 = array[2];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0107: {
            Object o5 = null;
            Label_0086: {
                boolean b = false;
                Label_0064: {
                    Label_0062: {
                        Object o3;
                        try {
                            final Object o6;
                            final Object o4;
                            o3 = (o4 = (o5 = (o6 = o)));
                            if (vulcan_P) {
                                break Label_0064;
                            }
                            final Object o7 = o2;
                            if (o3 == o7) {
                                return true;
                            }
                            break Label_0062;
                        }
                        catch (final NullPointerException ex) {
                            throw a(ex);
                        }
                        try {
                            final Object o7 = o2;
                            if (o3 == o7) {
                                return true;
                            }
                        }
                        catch (final NullPointerException ex2) {
                            throw a(ex2);
                        }
                    }
                    Object o6;
                    Object o4;
                    o5 = (o4 = (o6 = o));
                    try {
                        b = vulcan_P;
                        if (n < 0L) {
                            break Label_0086;
                        }
                        if (b) {
                            break Label_0086;
                        }
                        if (o4 == null) {
                            return false;
                        }
                    }
                    catch (final NullPointerException ex3) {
                        throw a(ex3);
                    }
                }
                Object o6 = o5 = o2;
                try {
                    if (b) {
                        return o6.equals(o2);
                    }
                    if (o5 == null) {
                        return false;
                    }
                    break Label_0107;
                }
                catch (final NullPointerException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (o5 == null) {
                    return false;
                }
            }
            catch (final NullPointerException ex5) {
                throw a(ex5);
            }
        }
        Object o6 = o;
        return o6.equals(o2);
    }
    
    public static boolean Vulcan_z(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final Object o2 = array[2];
        final long value = Vulcan_QP.a ^ longValue ^ 0x57BD0596B942L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean vulcan_w = false;
        Label_0101: {
            try {
                vulcan_w = Vulcan_w(new Object[] { new Long(value), o, o2 });
                if (!vulcan_t) {
                    return vulcan_w;
                }
                if (vulcan_w) {
                    break Label_0101;
                }
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            return vulcan_w;
        }
        return vulcan_w;
    }
    
    public static int Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0046: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return o3.hashCode();
                }
                if (o2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return 0;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return o3.hashCode();
    }
    
    public static String Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long value = Vulcan_QP.a ^ longValue ^ 0x6F20CE3C37E5L;
        try {
            if (o == null) {
                return null;
            }
        }
        catch (final NullPointerException ex) {
            throw a(ex);
        }
        final StringBuffer sb = new StringBuffer();
        Vulcan_V(new Object[] { new Long(value), sb, o });
        return sb.toString();
    }
    
    public static void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final Object o = array[2];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0054: {
            try {
                if (!vulcan_t) {
                    return;
                }
                final Object o2 = o;
                if (o2 == null) {
                    break Label_0054;
                }
                break Label_0054;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final Object o2 = o;
                if (o2 == null) {
                    throw new NullPointerException(Vulcan_QP.b[3]);
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        sb.append(o.getClass().getName()).append('@').append(Integer.toHexString(System.identityHashCode(o)));
    }
    
    public static StringBuffer Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        StringBuffer sb = (StringBuffer)array[1];
        final Object o = array[2];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            if (o == null) {
                return null;
            }
        }
        catch (final NullPointerException ex) {
            throw a(ex);
        }
        StringBuffer sb2 = null;
        Label_0071: {
            try {
                sb2 = sb;
                if (!vulcan_t) {
                    return sb2;
                }
                if (sb2 != null) {
                    break Label_0071;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
            sb = new StringBuffer();
        }
        sb.append(o.getClass().getName()).append('@').append(Integer.toHexString(System.identityHashCode(o)));
        return sb2;
    }
    
    public static String Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (vulcan_P) {
                    return o3.toString();
                }
                if (o2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return "";
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return o3.toString();
    }
    
    public static String Vulcan_L(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = Vulcan_QP.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0053: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return o3.toString();
                }
                if (o2 == null) {
                    break Label_0053;
                }
                break Label_0053;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return s;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return o3.toString();
    }
    
    public static Object Vulcan_J(final Object[] array) {
        final Comparable comparable = (Comparable)array[0];
        final Comparable comparable2 = (Comparable)array[1];
        final long value = Vulcan_QP.a ^ (long)array[2] ^ 0x4DA76BF9CAE8L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final Comparable comparable3 = comparable;
        if (vulcan_t) {
            final Comparable comparable4 = comparable2;
            final boolean value2 = true;
            final Comparable comparable5 = comparable4;
            final Comparable comparable6 = comparable3;
            try {
                if (Vulcan_m(new Object[] { new Long(value), comparable6, comparable5, new Boolean(value2) }) <= 0) {}
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
        }
        return comparable3;
    }
    
    public static Object Vulcan_T(final Object[] array) {
        final long longValue = (long)array[0];
        final Comparable comparable = (Comparable)array[1];
        final Comparable comparable2 = (Comparable)array[2];
        final long value = Vulcan_QP.a ^ longValue ^ 0x12EBFB203970L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final Comparable comparable3 = comparable;
        if (vulcan_t) {
            final Comparable comparable4 = comparable2;
            final boolean value2 = false;
            final Comparable comparable5 = comparable4;
            final Comparable comparable6 = comparable3;
            try {
                if (Vulcan_m(new Object[] { new Long(value), comparable6, comparable5, new Boolean(value2) }) >= 0) {}
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
        }
        return comparable3;
    }
    
    public static int Vulcan_B(final Object[] array) {
        return Vulcan_m(new Object[] { new Long(Vulcan_QP.a ^ (long)array[2] ^ 0x1F716E945538L), array[0], array[1], new Boolean(false) });
    }
    
    public static int Vulcan_m(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Comparable;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Comparable;
        //    24: astore_1       
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Ljava/lang/Boolean;
        //    31: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    34: istore          5
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_QP.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    46: istore          6
        //    48: aload_2        
        //    49: iload           6
        //    51: ifeq            72
        //    54: aload_1        
        //    55: if_acmpne       71
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: iconst_0       
        //    66: ireturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_2        
        //    72: iload           6
        //    74: lload_3        
        //    75: lconst_0       
        //    76: lcmp           
        //    77: iflt            126
        //    80: ifeq            124
        //    83: ifnonnull       123
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    92: athrow         
        //    93: iload           5
        //    95: iload           6
        //    97: ifeq            118
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: ifeq            121
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   116: athrow         
        //   117: iconst_1       
        //   118: goto            122
        //   121: iconst_m1      
        //   122: ireturn        
        //   123: aload_1        
        //   124: iload           6
        //   126: ifeq            170
        //   129: ifnonnull       169
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   138: athrow         
        //   139: iload           5
        //   141: iload           6
        //   143: ifeq            164
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   152: athrow         
        //   153: ifeq            167
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   162: athrow         
        //   163: iconst_m1      
        //   164: goto            168
        //   167: iconst_1       
        //   168: ireturn        
        //   169: aload_2        
        //   170: aload_1        
        //   171: invokeinterface java/lang/Comparable.compareTo:(Ljava/lang/Object;)I
        //   176: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  48     58     61     65     Ljava/lang/NullPointerException;
        //  54     67     67     71     Ljava/lang/NullPointerException;
        //  72     86     89     93     Ljava/lang/NullPointerException;
        //  83     100    103    107    Ljava/lang/NullPointerException;
        //  93     110    113    117    Ljava/lang/NullPointerException;
        //  124    132    135    139    Ljava/lang/NullPointerException;
        //  129    146    149    153    Ljava/lang/NullPointerException;
        //  139    156    159    163    Ljava/lang/NullPointerException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0093:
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
    
    public static Object Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_QP.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          5902026983458
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: istore          6
        //    39: aload_3        
        //    40: instanceof      Ljava/lang/Cloneable;
        //    43: iload           6
        //    45: ifeq            84
        //    48: ifeq            412
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    62: iload           6
        //    64: ifeq            266
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: invokevirtual   java/lang/Class.isArray:()Z
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: ifeq            216
        //    87: aload_3        
        //    88: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    91: invokevirtual   java/lang/Class.getComponentType:()Ljava/lang/Class;
        //    94: astore          8
        //    96: aload           8
        //    98: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   101: iload           6
        //   103: ifeq            150
        //   106: ifne            139
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   115: athrow         
        //   116: aload_3        
        //   117: checkcast       [Ljava/lang/Object;
        //   120: checkcast       [Ljava/lang/Object;
        //   123: invokevirtual   java/lang/Object.clone:()Ljava/lang/Object;
        //   126: astore          7
        //   128: iload           6
        //   130: lload_1        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: ifle            213
        //   136: ifne            211
        //   139: aload_3        
        //   140: invokestatic    java/lang/reflect/Array.getLength:(Ljava/lang/Object;)I
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: istore          9
        //   152: aload           8
        //   154: iload           9
        //   156: invokestatic    java/lang/reflect/Array.newInstance:(Ljava/lang/Class;I)Ljava/lang/Object;
        //   159: astore          7
        //   161: iload           9
        //   163: iinc            9, -1
        //   166: ifle            211
        //   169: aload           7
        //   171: lload_1        
        //   172: lconst_0       
        //   173: lcmp           
        //   174: iflt            411
        //   177: iload           9
        //   179: aload_3        
        //   180: iload           9
        //   182: invokestatic    java/lang/reflect/Array.get:(Ljava/lang/Object;I)Ljava/lang/Object;
        //   185: invokestatic    java/lang/reflect/Array.set:(Ljava/lang/Object;ILjava/lang/Object;)V
        //   188: iload           6
        //   190: ifeq            409
        //   193: iload           6
        //   195: ifne            161
        //   198: lload_1        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            188
        //   204: goto            211
        //   207: invokestatic    ac/vulcan/anticheat/Vulcan_QP.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   210: athrow         
        //   211: iload           6
        //   213: ifne            409
        //   216: lload           4
        //   218: aload_3        
        //   219: getstatic       ac/vulcan/anticheat/Vulcan_QP.b:[Ljava/lang/String;
        //   222: astore          10
        //   224: aload           10
        //   226: iconst_4       
        //   227: aaload         
        //   228: aconst_null    
        //   229: iconst_4       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x1         
        //   234: swap           
        //   235: iconst_3       
        //   236: swap           
        //   237: aastore        
        //   238: dup_x1         
        //   239: swap           
        //   240: iconst_2       
        //   241: swap           
        //   242: aastore        
        //   243: dup_x1         
        //   244: swap           
        //   245: iconst_1       
        //   246: swap           
        //   247: aastore        
        //   248: dup_x2         
        //   249: dup_x2         
        //   250: pop            
        //   251: new             Ljava/lang/Long;
        //   254: dup_x2         
        //   255: dup_x2         
        //   256: pop            
        //   257: invokespecial   java/lang/Long.<init>:(J)V
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   266: astore          7
        //   268: goto            409
        //   271: astore          8
        //   273: new             Lac/vulcan/anticheat/Vulcan_Ql;
        //   276: dup            
        //   277: new             Ljava/lang/StringBuffer;
        //   280: dup            
        //   281: invokespecial   java/lang/StringBuffer.<init>:()V
        //   284: getstatic       ac/vulcan/anticheat/Vulcan_QP.b:[Ljava/lang/String;
        //   287: astore          10
        //   289: aload           10
        //   291: iconst_5       
        //   292: aaload         
        //   293: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   296: aload_3        
        //   297: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   300: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   303: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   306: aload           10
        //   308: iconst_2       
        //   309: aaload         
        //   310: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   313: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   316: aload           8
        //   318: invokespecial   ac/vulcan/anticheat/Vulcan_Ql.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   321: athrow         
        //   322: astore          8
        //   324: new             Lac/vulcan/anticheat/Vulcan_Ql;
        //   327: dup            
        //   328: new             Ljava/lang/StringBuffer;
        //   331: dup            
        //   332: invokespecial   java/lang/StringBuffer.<init>:()V
        //   335: getstatic       ac/vulcan/anticheat/Vulcan_QP.b:[Ljava/lang/String;
        //   338: astore          10
        //   340: aload           10
        //   342: iconst_0       
        //   343: aaload         
        //   344: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   347: aload_3        
        //   348: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   351: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   354: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   357: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   360: aload           8
        //   362: invokespecial   ac/vulcan/anticheat/Vulcan_Ql.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   365: athrow         
        //   366: astore          8
        //   368: new             Lac/vulcan/anticheat/Vulcan_Ql;
        //   371: dup            
        //   372: new             Ljava/lang/StringBuffer;
        //   375: dup            
        //   376: invokespecial   java/lang/StringBuffer.<init>:()V
        //   379: getstatic       ac/vulcan/anticheat/Vulcan_QP.b:[Ljava/lang/String;
        //   382: iconst_1       
        //   383: aaload         
        //   384: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   387: aload_3        
        //   388: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   391: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   394: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   397: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   400: aload           8
        //   402: invokevirtual   java/lang/reflect/InvocationTargetException.getTargetException:()Ljava/lang/Throwable;
        //   405: invokespecial   ac/vulcan/anticheat/Vulcan_Ql.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   408: athrow         
        //   409: aload           7
        //   411: areturn        
        //   412: aconst_null    
        //   413: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  169    198    207    211    Ljava/lang/NoSuchMethodException;
        //  128    143    146    150    Ljava/lang/NoSuchMethodException;
        //  96     109    112    116    Ljava/lang/NoSuchMethodException;
        //  58     77     80     84     Ljava/lang/NoSuchMethodException;
        //  48     67     70     74     Ljava/lang/NoSuchMethodException;
        //  39     51     54     58     Ljava/lang/NoSuchMethodException;
        //  216    268    271    322    Ljava/lang/NoSuchMethodException;
        //  216    268    322    366    Ljava/lang/IllegalAccessException;
        //  216    268    366    409    Ljava/lang/reflect/InvocationTargetException;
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
    
    public static Object Vulcan_A(final Object[] array) {
        final Object o = array[0];
        final long value = Vulcan_QP.a ^ (long)array[1] ^ 0x7C72D1F45B14L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        final Object vulcan_V = Vulcan_V(new Object[] { o, new Long(value) });
        final boolean b = vulcan_P;
        Object o2 = null;
        Label_0092: {
            try {
                o2 = vulcan_V;
                if (b) {
                    return o2;
                }
                if (o2 != null) {
                    break Label_0092;
                }
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            return o2;
        }
        return o2;
    }
    
    static {
        a = Vulcan_a.a(3454444999950861425L, 7998371638924527128L, null).a(232462033278587L);
        final String[] b2 = new String[6];
        int n = 0;
        final String s;
        final int length = (s = "+&\u0017W<h_\u000b+\u0016W6<<\u0004(\u0017\\2~\u0013\rg\r@#y_!-?\u001a\\#h\u0016\u0007)YZ?s\u0011\u0001)\u001e\u0019\u0010p\u0010\u0006\"\u0018[?y_\u001c>\t\\s\u0014H/\u0018Jsr\u0010H$\u0015V=y_\u0005\"\rQ<x*+&\u0017W<h_\u000f\"\r\u0019't\u001aH3\u0016j'n\u0016\u0006 YV5<\u001eH)\fU?<\u0016\f\"\u0017M:h\u0006").length();
        int char1 = 28;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 118);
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
                            case 0 -> 30;
                            case 1 -> 49;
                            case 2 -> 15;
                            case 3 -> 79;
                            case 4 -> 37;
                            case 5 -> 106;
                            default -> 9;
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
        final int length3 = (s3 = "\u0003#\u001e_>\u000f##\u001e_>u\u0015\f*QE\"d\u0012@").length();
        int char2 = 5;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 126);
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
                            case 0 -> 30;
                            case 1 -> 49;
                            case 2 -> 15;
                            case 3 -> 79;
                            case 4 -> 37;
                            case 5 -> 106;
                            default -> 9;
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
        Vulcan_Z = new Vulcan__Y();
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
