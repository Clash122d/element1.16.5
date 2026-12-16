// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Collection;

public class Vulcan_sg
{
    private boolean Vulcan_Z;
    private static final long a;
    private static final String b;
    
    public Vulcan_sg() {
        this.Vulcan_Z = true;
    }
    
    public static boolean Vulcan_D(final Object[] array) {
        return Vulcan_y(new Object[] { array[0], array[2], new Boolean(false), null, new Long(Vulcan_sg.a ^ (long)array[1] ^ 0x161F101A884DL), null });
    }
    
    public static boolean Vulcan_O(final Object[] array) {
        final Object o = array[0];
        final Object o2 = array[1];
        final Collection collection = (Collection)array[2];
        final long n = Vulcan_sg.a ^ (long)array[3];
        return Vulcan_i(new Object[] { new Long(n ^ 0x3801568C1CA9L), o, o2, Vulcan__N.Vulcan_q(new Object[] { collection, new Long(n ^ 0x373E9772B2DCL) }) });
    }
    
    public static boolean Vulcan_i(final Object[] array) {
        return Vulcan_y(new Object[] { array[1], array[2], new Boolean(false), null, new Long(Vulcan_sg.a ^ (long)array[0] ^ 0x19E4743D7DF0L), array[3] });
    }
    
    public static boolean Vulcan_X(final Object[] array) {
        return Vulcan_y(new Object[] { array[0], array[1], new Boolean((boolean)array[2]), null, new Long(Vulcan_sg.a ^ (long)array[3] ^ 0x18B4193C3BCCL), null });
    }
    
    public static boolean Vulcan_v(final Object[] array) {
        return Vulcan_y(new Object[] { array[0], array[1], new Boolean((boolean)array[2]), array[3], new Long(Vulcan_sg.a ^ (long)array[4] ^ 0x3496A8BCEF10L), null });
    }
    
    public static boolean Vulcan_y(final Object[] array) {
        final Object o = array[0];
        final Object o2 = array[1];
        final boolean booleanValue = (boolean)array[2];
        final Class clazz = (Class)array[3];
        final long longValue = (long)array[4];
        final String[] array2 = (String[])array[5];
        final long n = Vulcan_sg.a ^ longValue;
        final long n2 = n ^ 0x58801DECAC84L;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Object o6 = null;
        Label_0147: {
            Label_0146: {
                Object o5 = null;
                Label_0125: {
                    int n3 = 0;
                    Label_0101: {
                        Label_0100: {
                            Object o3;
                            try {
                                final Object o4;
                                o3 = (o4 = (o5 = (o6 = o)));
                                if (vulcan_j != 0) {
                                    break Label_0101;
                                }
                                final Object o7 = o2;
                                if (o3 == o7) {
                                    return true;
                                }
                                break Label_0100;
                            }
                            catch (final IllegalArgumentException ex) {
                                throw a(ex);
                            }
                            try {
                                final Object o7 = o2;
                                if (o3 == o7) {
                                    return true;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                        }
                        Object o4;
                        o5 = (o4 = (o6 = o));
                        try {
                            n3 = vulcan_j;
                            if (n < 0L) {
                                break Label_0125;
                            }
                            if (n3 != 0) {
                                break Label_0125;
                            }
                            if (o4 == null) {
                                return false;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    o6 = (o5 = o2);
                    try {
                        if (n3 != 0) {
                            break Label_0147;
                        }
                        if (o5 == null) {
                            return false;
                        }
                        break Label_0146;
                    }
                    catch (final IllegalArgumentException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (o5 == null) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            o6 = o;
        }
        final Class<?> class1 = o6.getClass();
        final Class<?> class2 = o2.getClass();
        Class<?> superclass = null;
        Label_0336: {
            int n6 = 0;
            Label_0256: {
                int n4 = 0;
                int n5 = 0;
                Label_0243: {
                    try {
                        final int instance2;
                        final boolean instance;
                        final boolean b = instance = ((instance2 = (class1.isInstance(o2) ? 1 : 0)) != 0);
                        n4 = vulcan_j;
                        if (n < 0L) {
                            break Label_0256;
                        }
                        if (n4 != 0) {
                            break Label_0256;
                        }
                        if (!b) {
                            break Label_0243;
                        }
                    }
                    catch (final IllegalArgumentException ex6) {
                        throw a(ex6);
                    }
                    superclass = class1;
                    Label_0231: {
                        Class<?> clazz3 = null;
                        Label_0220: {
                            Class clazz2;
                            try {
                                if (n <= 0L) {
                                    break Label_0231;
                                }
                                clazz2 = (clazz3 = class2);
                                if (vulcan_j != 0) {
                                    break Label_0220;
                                }
                                final Object o8 = o;
                                final boolean b2 = clazz2.isInstance(o8);
                                if (!b2) {
                                    break Label_0220;
                                }
                                break Label_0336;
                            }
                            catch (final IllegalArgumentException ex7) {
                                throw a(ex7);
                            }
                            try {
                                final Object o8 = o;
                                final boolean b2 = clazz2.isInstance(o8);
                                if (b2) {
                                    break Label_0336;
                                }
                                clazz3 = class2;
                            }
                            catch (final IllegalArgumentException ex8) {
                                throw a(ex8);
                            }
                        }
                        superclass = clazz3;
                        try {
                            int instance2;
                            n5 = (instance2 = vulcan_j);
                            if (n >= 0L) {
                                if (n5 == 0) {
                                    break Label_0336;
                                }
                                final boolean instance;
                                instance2 = ((instance = class2.isInstance(o)) ? 1 : 0);
                            }
                        }
                        catch (final IllegalArgumentException ex9) {
                            throw a(ex9);
                        }
                    }
                }
                try {
                    if (n4 != 0) {
                        return n6 != 0;
                    }
                    if (n5 == 0) {
                        goto Label_0327;
                    }
                }
                catch (final IllegalArgumentException ex10) {
                    throw a(ex10);
                }
            }
            superclass = class2;
            Label_0315: {
                Class clazz5 = null;
                Label_0304: {
                    Class clazz4;
                    try {
                        if (n < 0L) {
                            break Label_0315;
                        }
                        clazz4 = (clazz5 = class1);
                        if (vulcan_j != 0) {
                            break Label_0304;
                        }
                        final Object o9 = o2;
                        final boolean b3 = clazz4.isInstance(o9);
                        if (!b3) {
                            break Label_0304;
                        }
                        break Label_0336;
                    }
                    catch (final IllegalArgumentException ex11) {
                        throw a(ex11);
                    }
                    try {
                        final Object o9 = o2;
                        final boolean b3 = clazz4.isInstance(o9);
                        if (b3) {
                            break Label_0336;
                        }
                        clazz5 = class1;
                    }
                    catch (final IllegalArgumentException ex12) {
                        throw a(ex12);
                    }
                }
                superclass = clazz5;
                try {
                    n6 = vulcan_j;
                    if (n >= 0L && n6 == 0) {
                        break Label_0336;
                    }
                }
                catch (final IllegalArgumentException ex13) {
                    throw a(ex13);
                }
            }
            return n6 != 0;
        }
        final Vulcan_sg vulcan_sg = new Vulcan_sg();
        try {
            Vulcan_x(new Object[] { o, o2, superclass, vulcan_sg, new Boolean(booleanValue), array2, new Long(n2) });
        Label_0526_Outer:
            while (true) {
                while (true) {
                    Label_0531: {
                        if (superclass.getSuperclass() == null) {
                            break Label_0531;
                        }
                        Object o10 = null;
                        Object o11 = null;
                        Label_0455: {
                            try {
                                final Class<?> clazz6 = (Class<?>)(o10 = superclass);
                                final Class clazz7 = (Class)(o11 = clazz);
                                if (vulcan_j != 0) {
                                    break Label_0455;
                                }
                                if (clazz6 == clazz7) {
                                    break Label_0531;
                                }
                            }
                            catch (final IllegalArgumentException ex14) {
                                throw a(ex14);
                            }
                            superclass = superclass.getSuperclass();
                            o10 = o;
                            o11 = o2;
                        }
                        Vulcan_x(new Object[] { o10, o11, superclass, vulcan_sg, new Boolean(booleanValue), array2, new Long(n2) });
                        if (vulcan_j == 0) {
                            continue Label_0526_Outer;
                        }
                    }
                    if (n > 0L) {
                        break;
                    }
                    continue;
                }
            }
        }
        catch (final IllegalArgumentException ex15) {
            return false;
        }
        return vulcan_sg.Vulcan_g(new Object[0]);
    }
    
    private static void Vulcan_x(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore          8
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore          7
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Class;
        //    23: astore          6
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Lac/vulcan/anticheat/Vulcan_sg;
        //    31: astore_1       
        //    32: dup            
        //    33: iconst_4       
        //    34: aaload         
        //    35: checkcast       Ljava/lang/Boolean;
        //    38: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    41: istore          4
        //    43: dup            
        //    44: iconst_5       
        //    45: aaload         
        //    46: checkcast       [Ljava/lang/String;
        //    49: astore          5
        //    51: dup            
        //    52: bipush          6
        //    54: aaload         
        //    55: checkcast       Ljava/lang/Long;
        //    58: invokevirtual   java/lang/Long.longValue:()J
        //    61: lstore_2       
        //    62: pop            
        //    63: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    66: lload_2        
        //    67: lxor           
        //    68: lstore_2       
        //    69: lload_2        
        //    70: dup2           
        //    71: ldc2_w          95117302133394
        //    74: lxor           
        //    75: lstore          9
        //    77: dup2           
        //    78: ldc2_w          9265481817517
        //    81: lxor           
        //    82: lstore          11
        //    84: pop2           
        //    85: aload           6
        //    87: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //    90: astore          14
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    95: aload           14
        //    97: iconst_1       
        //    98: invokestatic    java/lang/reflect/AccessibleObject.setAccessible:([Ljava/lang/reflect/AccessibleObject;Z)V
        //   101: istore          13
        //   103: iconst_0       
        //   104: istore          15
        //   106: iload           15
        //   108: aload           14
        //   110: arraylength    
        //   111: if_icmpge       387
        //   114: aload_1        
        //   115: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   118: ifeq            387
        //   121: aload           14
        //   123: iload           15
        //   125: aaload         
        //   126: astore          16
        //   128: iload           13
        //   130: lload_2        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: iflt            384
        //   136: ifeq            382
        //   139: lload           9
        //   141: aload           5
        //   143: aload           16
        //   145: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   148: iconst_3       
        //   149: anewarray       Ljava/lang/Object;
        //   152: dup_x1         
        //   153: swap           
        //   154: iconst_2       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_1       
        //   160: swap           
        //   161: aastore        
        //   162: dup_x2         
        //   163: dup_x2         
        //   164: pop            
        //   165: new             Ljava/lang/Long;
        //   168: dup_x2         
        //   169: dup_x2         
        //   170: pop            
        //   171: invokespecial   java/lang/Long.<init>:(J)V
        //   174: iconst_0       
        //   175: swap           
        //   176: aastore        
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_E:([Ljava/lang/Object;)Z
        //   180: ifne            379
        //   183: goto            190
        //   186: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   189: athrow         
        //   190: aload           16
        //   192: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   195: bipush          36
        //   197: invokevirtual   java/lang/String.indexOf:(I)I
        //   200: iload           13
        //   202: lload_2        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: iflt            240
        //   208: ifeq            238
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   217: athrow         
        //   218: iconst_m1      
        //   219: if_icmpne       379
        //   222: goto            229
        //   225: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   228: athrow         
        //   229: iload           4
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   237: athrow         
        //   238: iload           13
        //   240: ifeq            304
        //   243: ifne            289
        //   246: goto            253
        //   249: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   252: athrow         
        //   253: aload           16
        //   255: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   258: invokestatic    java/lang/reflect/Modifier.isTransient:(I)Z
        //   261: lload_2        
        //   262: lconst_0       
        //   263: lcmp           
        //   264: ifle            304
        //   267: iload           13
        //   269: ifeq            304
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: ifne            379
        //   282: goto            289
        //   285: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   288: athrow         
        //   289: aload           16
        //   291: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   294: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   297: goto            304
        //   300: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   303: athrow         
        //   304: ifne            379
        //   307: aload_1        
        //   308: aload           16
        //   310: aload           8
        //   312: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   315: aload           16
        //   317: aload           7
        //   319: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   322: lload           11
        //   324: dup2_x1        
        //   325: pop2           
        //   326: iconst_3       
        //   327: anewarray       Ljava/lang/Object;
        //   330: dup_x1         
        //   331: swap           
        //   332: iconst_2       
        //   333: swap           
        //   334: aastore        
        //   335: dup_x2         
        //   336: dup_x2         
        //   337: pop            
        //   338: new             Ljava/lang/Long;
        //   341: dup_x2         
        //   342: dup_x2         
        //   343: pop            
        //   344: invokespecial   java/lang/Long.<init>:(J)V
        //   347: iconst_1       
        //   348: swap           
        //   349: aastore        
        //   350: dup_x1         
        //   351: swap           
        //   352: iconst_0       
        //   353: swap           
        //   354: aastore        
        //   355: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_O:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   358: pop            
        //   359: goto            379
        //   362: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   365: athrow         
        //   366: astore          17
        //   368: new             Ljava/lang/InternalError;
        //   371: dup            
        //   372: getstatic       ac/vulcan/anticheat/Vulcan_sg.b:Ljava/lang/String;
        //   375: invokespecial   java/lang/InternalError.<init>:(Ljava/lang/String;)V
        //   378: athrow         
        //   379: iinc            15, 1
        //   382: iload           13
        //   384: ifne            106
        //   387: lload_2        
        //   388: lconst_0       
        //   389: lcmp           
        //   390: ifle            121
        //   393: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  279    297    300    304    Ljava/lang/IllegalAccessException;
        //  253    282    285    289    Ljava/lang/IllegalAccessException;
        //  243    272    275    279    Ljava/lang/IllegalAccessException;
        //  238    246    249    253    Ljava/lang/IllegalAccessException;
        //  218    231    234    238    Ljava/lang/IllegalAccessException;
        //  190    222    225    229    Ljava/lang/IllegalAccessException;
        //  139    211    214    218    Ljava/lang/IllegalAccessException;
        //  128    183    186    190    Ljava/lang/IllegalAccessException;
        //  307    359    366    379    Ljava/lang/IllegalAccessException;
        //  304    362    362    366    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0190:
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
    
    public Vulcan_sg Vulcan_h(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = Vulcan_sg.a ^ longValue;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0058: {
            try {
                final Vulcan_sg vulcan_sg = this;
                if (vulcan_p == 0) {
                    return vulcan_sg;
                }
                final boolean b = this.Vulcan_Z;
                if (!b) {
                    return this;
                }
                break Label_0058;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.Vulcan_Z;
                if (!b) {
                    return this;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_Z = booleanValue;
        return this;
    }
    
    public Vulcan_sg Vulcan_O(final Object[] p0) {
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
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Object;
        //    25: astore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          20142170309418
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          108924294264199
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          104352847268732
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          83141909972305
        //    62: lxor           
        //    63: lstore          12
        //    65: dup2           
        //    66: ldc2_w          69212601696980
        //    69: lxor           
        //    70: lstore          14
        //    72: dup2           
        //    73: ldc2_w          115586650374361
        //    76: lxor           
        //    77: lstore          16
        //    79: dup2           
        //    80: ldc2_w          3117432462999
        //    83: lxor           
        //    84: lstore          18
        //    86: dup2           
        //    87: ldc2_w          32037745045449
        //    90: lxor           
        //    91: lstore          20
        //    93: dup2           
        //    94: ldc2_w          35807013929184
        //    97: lxor           
        //    98: lstore          22
        //   100: pop2           
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //   104: istore          24
        //   106: aload_0        
        //   107: iload           24
        //   109: ifne            132
        //   112: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   115: ifne            131
        //   118: goto            125
        //   121: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   124: athrow         
        //   125: aload_0        
        //   126: areturn        
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: aload_3        
        //   132: iload           24
        //   134: lload           4
        //   136: lconst_0       
        //   137: lcmp           
        //   138: ifle            164
        //   141: ifne            162
        //   144: aload_2        
        //   145: if_acmpne       161
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   154: athrow         
        //   155: aload_0        
        //   156: areturn        
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: aload_3        
        //   162: iload           24
        //   164: lload           4
        //   166: lconst_0       
        //   167: lcmp           
        //   168: iflt            187
        //   171: ifne            185
        //   174: ifnull          200
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   183: athrow         
        //   184: aload_2        
        //   185: iload           24
        //   187: ifne            229
        //   190: ifnonnull       228
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   199: athrow         
        //   200: aload_0        
        //   201: iconst_0       
        //   202: iconst_1       
        //   203: anewarray       Ljava/lang/Object;
        //   206: dup_x1         
        //   207: swap           
        //   208: new             Ljava/lang/Boolean;
        //   211: dup_x1         
        //   212: swap           
        //   213: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   216: iconst_0       
        //   217: swap           
        //   218: aastore        
        //   219: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   222: aload_0        
        //   223: areturn        
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   227: athrow         
        //   228: aload_3        
        //   229: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   232: astore          25
        //   234: aload           25
        //   236: iload           24
        //   238: lload           4
        //   240: lconst_0       
        //   241: lcmp           
        //   242: iflt            309
        //   245: ifne            300
        //   248: invokevirtual   java/lang/Class.isArray:()Z
        //   251: ifne            289
        //   254: goto            261
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: aload_0        
        //   262: lload           4
        //   264: lconst_0       
        //   265: lcmp           
        //   266: iflt            1229
        //   269: aload_3        
        //   270: aload_2        
        //   271: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   274: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   277: iload           24
        //   279: ifeq            1228
        //   282: goto            289
        //   285: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   288: athrow         
        //   289: aload_3        
        //   290: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   299: athrow         
        //   300: lload           4
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            375
        //   307: iload           24
        //   309: ifne            375
        //   312: aload_2        
        //   313: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   316: if_acmpeq       367
        //   319: goto            326
        //   322: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   325: athrow         
        //   326: aload_0        
        //   327: lload           4
        //   329: lconst_0       
        //   330: lcmp           
        //   331: iflt            1229
        //   334: iconst_0       
        //   335: iconst_1       
        //   336: anewarray       Ljava/lang/Object;
        //   339: dup_x1         
        //   340: swap           
        //   341: new             Ljava/lang/Boolean;
        //   344: dup_x1         
        //   345: swap           
        //   346: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   349: iconst_0       
        //   350: swap           
        //   351: aastore        
        //   352: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   355: iload           24
        //   357: ifeq            1228
        //   360: goto            367
        //   363: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   366: athrow         
        //   367: aload_3        
        //   368: goto            375
        //   371: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   374: athrow         
        //   375: instanceof      [J
        //   378: iload           24
        //   380: lload           4
        //   382: lconst_0       
        //   383: lcmp           
        //   384: iflt            482
        //   387: ifne            480
        //   390: ifeq            469
        //   393: goto            400
        //   396: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   399: athrow         
        //   400: aload_0        
        //   401: aload_3        
        //   402: checkcast       [J
        //   405: checkcast       [J
        //   408: aload_2        
        //   409: checkcast       [J
        //   412: checkcast       [J
        //   415: lload           18
        //   417: iconst_3       
        //   418: anewarray       Ljava/lang/Object;
        //   421: dup_x2         
        //   422: dup_x2         
        //   423: pop            
        //   424: new             Ljava/lang/Long;
        //   427: dup_x2         
        //   428: dup_x2         
        //   429: pop            
        //   430: invokespecial   java/lang/Long.<init>:(J)V
        //   433: iconst_2       
        //   434: swap           
        //   435: aastore        
        //   436: dup_x1         
        //   437: swap           
        //   438: iconst_1       
        //   439: swap           
        //   440: aastore        
        //   441: dup_x1         
        //   442: swap           
        //   443: iconst_0       
        //   444: swap           
        //   445: aastore        
        //   446: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   449: lload           4
        //   451: lconst_0       
        //   452: lcmp           
        //   453: iflt            1229
        //   456: pop            
        //   457: iload           24
        //   459: ifeq            1228
        //   462: goto            469
        //   465: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   468: athrow         
        //   469: aload_3        
        //   470: instanceof      [I
        //   473: goto            480
        //   476: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   479: athrow         
        //   480: iload           24
        //   482: lload           4
        //   484: lconst_0       
        //   485: lcmp           
        //   486: iflt            584
        //   489: ifne            582
        //   492: ifeq            571
        //   495: goto            502
        //   498: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   501: athrow         
        //   502: aload_0        
        //   503: aload_3        
        //   504: checkcast       [I
        //   507: checkcast       [I
        //   510: lload           8
        //   512: aload_2        
        //   513: checkcast       [I
        //   516: checkcast       [I
        //   519: iconst_3       
        //   520: anewarray       Ljava/lang/Object;
        //   523: dup_x1         
        //   524: swap           
        //   525: iconst_2       
        //   526: swap           
        //   527: aastore        
        //   528: dup_x2         
        //   529: dup_x2         
        //   530: pop            
        //   531: new             Ljava/lang/Long;
        //   534: dup_x2         
        //   535: dup_x2         
        //   536: pop            
        //   537: invokespecial   java/lang/Long.<init>:(J)V
        //   540: iconst_1       
        //   541: swap           
        //   542: aastore        
        //   543: dup_x1         
        //   544: swap           
        //   545: iconst_0       
        //   546: swap           
        //   547: aastore        
        //   548: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_U:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   551: lload           4
        //   553: lconst_0       
        //   554: lcmp           
        //   555: iflt            1229
        //   558: pop            
        //   559: iload           24
        //   561: ifeq            1228
        //   564: goto            571
        //   567: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   570: athrow         
        //   571: aload_3        
        //   572: instanceof      [S
        //   575: goto            582
        //   578: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   581: athrow         
        //   582: iload           24
        //   584: lload           4
        //   586: lconst_0       
        //   587: lcmp           
        //   588: ifle            686
        //   591: ifne            684
        //   594: ifeq            673
        //   597: goto            604
        //   600: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   603: athrow         
        //   604: aload_0        
        //   605: aload_3        
        //   606: checkcast       [S
        //   609: checkcast       [S
        //   612: lload           14
        //   614: aload_2        
        //   615: checkcast       [S
        //   618: checkcast       [S
        //   621: iconst_3       
        //   622: anewarray       Ljava/lang/Object;
        //   625: dup_x1         
        //   626: swap           
        //   627: iconst_2       
        //   628: swap           
        //   629: aastore        
        //   630: dup_x2         
        //   631: dup_x2         
        //   632: pop            
        //   633: new             Ljava/lang/Long;
        //   636: dup_x2         
        //   637: dup_x2         
        //   638: pop            
        //   639: invokespecial   java/lang/Long.<init>:(J)V
        //   642: iconst_1       
        //   643: swap           
        //   644: aastore        
        //   645: dup_x1         
        //   646: swap           
        //   647: iconst_0       
        //   648: swap           
        //   649: aastore        
        //   650: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_E:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   653: lload           4
        //   655: lconst_0       
        //   656: lcmp           
        //   657: iflt            1229
        //   660: pop            
        //   661: iload           24
        //   663: ifeq            1228
        //   666: goto            673
        //   669: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   672: athrow         
        //   673: aload_3        
        //   674: instanceof      [C
        //   677: goto            684
        //   680: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   683: athrow         
        //   684: iload           24
        //   686: lload           4
        //   688: lconst_0       
        //   689: lcmp           
        //   690: iflt            788
        //   693: ifne            786
        //   696: ifeq            775
        //   699: goto            706
        //   702: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   705: athrow         
        //   706: aload_0        
        //   707: lload           16
        //   709: aload_3        
        //   710: checkcast       [C
        //   713: checkcast       [C
        //   716: aload_2        
        //   717: checkcast       [C
        //   720: checkcast       [C
        //   723: iconst_3       
        //   724: anewarray       Ljava/lang/Object;
        //   727: dup_x1         
        //   728: swap           
        //   729: iconst_2       
        //   730: swap           
        //   731: aastore        
        //   732: dup_x1         
        //   733: swap           
        //   734: iconst_1       
        //   735: swap           
        //   736: aastore        
        //   737: dup_x2         
        //   738: dup_x2         
        //   739: pop            
        //   740: new             Ljava/lang/Long;
        //   743: dup_x2         
        //   744: dup_x2         
        //   745: pop            
        //   746: invokespecial   java/lang/Long.<init>:(J)V
        //   749: iconst_0       
        //   750: swap           
        //   751: aastore        
        //   752: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_N:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   755: lload           4
        //   757: lconst_0       
        //   758: lcmp           
        //   759: ifle            1229
        //   762: pop            
        //   763: iload           24
        //   765: ifeq            1228
        //   768: goto            775
        //   771: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   774: athrow         
        //   775: aload_3        
        //   776: instanceof      [B
        //   779: goto            786
        //   782: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   785: athrow         
        //   786: iload           24
        //   788: lload           4
        //   790: lconst_0       
        //   791: lcmp           
        //   792: iflt            890
        //   795: ifne            888
        //   798: ifeq            877
        //   801: goto            808
        //   804: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   807: athrow         
        //   808: aload_0        
        //   809: lload           20
        //   811: aload_3        
        //   812: checkcast       [B
        //   815: checkcast       [B
        //   818: aload_2        
        //   819: checkcast       [B
        //   822: checkcast       [B
        //   825: iconst_3       
        //   826: anewarray       Ljava/lang/Object;
        //   829: dup_x1         
        //   830: swap           
        //   831: iconst_2       
        //   832: swap           
        //   833: aastore        
        //   834: dup_x1         
        //   835: swap           
        //   836: iconst_1       
        //   837: swap           
        //   838: aastore        
        //   839: dup_x2         
        //   840: dup_x2         
        //   841: pop            
        //   842: new             Ljava/lang/Long;
        //   845: dup_x2         
        //   846: dup_x2         
        //   847: pop            
        //   848: invokespecial   java/lang/Long.<init>:(J)V
        //   851: iconst_0       
        //   852: swap           
        //   853: aastore        
        //   854: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_k:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   857: lload           4
        //   859: lconst_0       
        //   860: lcmp           
        //   861: iflt            1229
        //   864: pop            
        //   865: iload           24
        //   867: ifeq            1228
        //   870: goto            877
        //   873: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   876: athrow         
        //   877: aload_3        
        //   878: instanceof      [D
        //   881: goto            888
        //   884: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   887: athrow         
        //   888: iload           24
        //   890: lload           4
        //   892: lconst_0       
        //   893: lcmp           
        //   894: ifle            999
        //   897: ifne            990
        //   900: ifeq            979
        //   903: goto            910
        //   906: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   909: athrow         
        //   910: aload_0        
        //   911: lload           22
        //   913: aload_3        
        //   914: checkcast       [D
        //   917: checkcast       [D
        //   920: aload_2        
        //   921: checkcast       [D
        //   924: checkcast       [D
        //   927: iconst_3       
        //   928: anewarray       Ljava/lang/Object;
        //   931: dup_x1         
        //   932: swap           
        //   933: iconst_2       
        //   934: swap           
        //   935: aastore        
        //   936: dup_x1         
        //   937: swap           
        //   938: iconst_1       
        //   939: swap           
        //   940: aastore        
        //   941: dup_x2         
        //   942: dup_x2         
        //   943: pop            
        //   944: new             Ljava/lang/Long;
        //   947: dup_x2         
        //   948: dup_x2         
        //   949: pop            
        //   950: invokespecial   java/lang/Long.<init>:(J)V
        //   953: iconst_0       
        //   954: swap           
        //   955: aastore        
        //   956: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_e:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   959: lload           4
        //   961: lconst_0       
        //   962: lcmp           
        //   963: ifle            1229
        //   966: pop            
        //   967: iload           24
        //   969: ifeq            1228
        //   972: goto            979
        //   975: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   978: athrow         
        //   979: aload_3        
        //   980: instanceof      [F
        //   983: goto            990
        //   986: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   989: athrow         
        //   990: lload           4
        //   992: lconst_0       
        //   993: lcmp           
        //   994: iflt            1092
        //   997: iload           24
        //   999: ifne            1092
        //  1002: ifeq            1081
        //  1005: goto            1012
        //  1008: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1011: athrow         
        //  1012: aload_0        
        //  1013: aload_3        
        //  1014: checkcast       [F
        //  1017: checkcast       [F
        //  1020: aload_2        
        //  1021: checkcast       [F
        //  1024: checkcast       [F
        //  1027: lload           10
        //  1029: iconst_3       
        //  1030: anewarray       Ljava/lang/Object;
        //  1033: dup_x2         
        //  1034: dup_x2         
        //  1035: pop            
        //  1036: new             Ljava/lang/Long;
        //  1039: dup_x2         
        //  1040: dup_x2         
        //  1041: pop            
        //  1042: invokespecial   java/lang/Long.<init>:(J)V
        //  1045: iconst_2       
        //  1046: swap           
        //  1047: aastore        
        //  1048: dup_x1         
        //  1049: swap           
        //  1050: iconst_1       
        //  1051: swap           
        //  1052: aastore        
        //  1053: dup_x1         
        //  1054: swap           
        //  1055: iconst_0       
        //  1056: swap           
        //  1057: aastore        
        //  1058: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_o:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //  1061: lload           4
        //  1063: lconst_0       
        //  1064: lcmp           
        //  1065: iflt            1229
        //  1068: pop            
        //  1069: iload           24
        //  1071: ifeq            1228
        //  1074: goto            1081
        //  1077: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1080: athrow         
        //  1081: aload_3        
        //  1082: instanceof      [Z
        //  1085: goto            1092
        //  1088: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1091: athrow         
        //  1092: lload           4
        //  1094: lconst_0       
        //  1095: lcmp           
        //  1096: iflt            1161
        //  1099: ifeq            1171
        //  1102: aload_0        
        //  1103: aload_3        
        //  1104: checkcast       [Z
        //  1107: checkcast       [Z
        //  1110: aload_2        
        //  1111: checkcast       [Z
        //  1114: checkcast       [Z
        //  1117: lload           12
        //  1119: iconst_3       
        //  1120: anewarray       Ljava/lang/Object;
        //  1123: dup_x2         
        //  1124: dup_x2         
        //  1125: pop            
        //  1126: new             Ljava/lang/Long;
        //  1129: dup_x2         
        //  1130: dup_x2         
        //  1131: pop            
        //  1132: invokespecial   java/lang/Long.<init>:(J)V
        //  1135: iconst_2       
        //  1136: swap           
        //  1137: aastore        
        //  1138: dup_x1         
        //  1139: swap           
        //  1140: iconst_1       
        //  1141: swap           
        //  1142: aastore        
        //  1143: dup_x1         
        //  1144: swap           
        //  1145: iconst_0       
        //  1146: swap           
        //  1147: aastore        
        //  1148: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_c:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //  1151: lload           4
        //  1153: lconst_0       
        //  1154: lcmp           
        //  1155: iflt            1229
        //  1158: pop            
        //  1159: iload           24
        //  1161: ifeq            1228
        //  1164: goto            1171
        //  1167: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1170: athrow         
        //  1171: aload_0        
        //  1172: aload_3        
        //  1173: checkcast       [Ljava/lang/Object;
        //  1176: checkcast       [Ljava/lang/Object;
        //  1179: aload_2        
        //  1180: checkcast       [Ljava/lang/Object;
        //  1183: checkcast       [Ljava/lang/Object;
        //  1186: lload           6
        //  1188: iconst_3       
        //  1189: anewarray       Ljava/lang/Object;
        //  1192: dup_x2         
        //  1193: dup_x2         
        //  1194: pop            
        //  1195: new             Ljava/lang/Long;
        //  1198: dup_x2         
        //  1199: dup_x2         
        //  1200: pop            
        //  1201: invokespecial   java/lang/Long.<init>:(J)V
        //  1204: iconst_2       
        //  1205: swap           
        //  1206: aastore        
        //  1207: dup_x1         
        //  1208: swap           
        //  1209: iconst_1       
        //  1210: swap           
        //  1211: aastore        
        //  1212: dup_x1         
        //  1213: swap           
        //  1214: iconst_0       
        //  1215: swap           
        //  1216: aastore        
        //  1217: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_p:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //  1220: pop            
        //  1221: goto            1228
        //  1224: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1227: athrow         
        //  1228: aload_0        
        //  1229: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  106    118    121    125    Ljava/lang/IllegalArgumentException;
        //  112    127    127    131    Ljava/lang/IllegalArgumentException;
        //  132    148    151    155    Ljava/lang/IllegalArgumentException;
        //  144    157    157    161    Ljava/lang/IllegalArgumentException;
        //  162    177    180    184    Ljava/lang/IllegalArgumentException;
        //  185    193    196    200    Ljava/lang/IllegalArgumentException;
        //  190    224    224    228    Ljava/lang/IllegalArgumentException;
        //  234    254    257    261    Ljava/lang/IllegalArgumentException;
        //  248    282    285    289    Ljava/lang/IllegalArgumentException;
        //  261    293    296    300    Ljava/lang/IllegalArgumentException;
        //  300    319    322    326    Ljava/lang/IllegalArgumentException;
        //  312    360    363    367    Ljava/lang/IllegalArgumentException;
        //  326    368    371    375    Ljava/lang/IllegalArgumentException;
        //  375    393    396    400    Ljava/lang/IllegalArgumentException;
        //  390    462    465    469    Ljava/lang/IllegalArgumentException;
        //  400    473    476    480    Ljava/lang/IllegalArgumentException;
        //  480    495    498    502    Ljava/lang/IllegalArgumentException;
        //  492    564    567    571    Ljava/lang/IllegalArgumentException;
        //  502    575    578    582    Ljava/lang/IllegalArgumentException;
        //  582    597    600    604    Ljava/lang/IllegalArgumentException;
        //  594    666    669    673    Ljava/lang/IllegalArgumentException;
        //  604    677    680    684    Ljava/lang/IllegalArgumentException;
        //  684    699    702    706    Ljava/lang/IllegalArgumentException;
        //  696    768    771    775    Ljava/lang/IllegalArgumentException;
        //  706    779    782    786    Ljava/lang/IllegalArgumentException;
        //  786    801    804    808    Ljava/lang/IllegalArgumentException;
        //  798    870    873    877    Ljava/lang/IllegalArgumentException;
        //  808    881    884    888    Ljava/lang/IllegalArgumentException;
        //  888    903    906    910    Ljava/lang/IllegalArgumentException;
        //  900    972    975    979    Ljava/lang/IllegalArgumentException;
        //  910    983    986    990    Ljava/lang/IllegalArgumentException;
        //  990    1005   1008   1012   Ljava/lang/IllegalArgumentException;
        //  1002   1074   1077   1081   Ljava/lang/IllegalArgumentException;
        //  1012   1085   1088   1092   Ljava/lang/IllegalArgumentException;
        //  1092   1164   1167   1171   Ljava/lang/IllegalArgumentException;
        //  1102   1221   1224   1228   Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0261:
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
    
    public Vulcan_sg Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long n = Vulcan_sg.a ^ (long)array[2];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Vulcan_sg vulcan_sg = null;
        long vulcan_Z = 0L;
        Label_0096: {
            Label_0073: {
                Label_0072: {
                    try {
                        vulcan_sg = this;
                        if (vulcan_j != 0) {
                            break Label_0073;
                        }
                        final boolean b = this.Vulcan_Z;
                        if (!b) {
                            return this;
                        }
                        break Label_0072;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = this.Vulcan_Z;
                        if (!b) {
                            return this;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                vulcan_sg = this;
                try {
                    vulcan_Z = lcmp(longValue, longValue2);
                    if (vulcan_j != 0) {
                        break Label_0073;
                    }
                    if (vulcan_Z != 0) {
                        break Label_0096;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            break Label_0096;
        }
        vulcan_sg.Vulcan_Z = (vulcan_Z != 0L);
        return this;
    }
    
    public Vulcan_sg Vulcan_P(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore          5
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    37: lload_2        
        //    38: lxor           
        //    39: lstore_2       
        //    40: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    43: istore          6
        //    45: aload_0        
        //    46: iload           6
        //    48: ifeq            71
        //    51: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    54: ifne            70
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    63: athrow         
        //    64: aload_0        
        //    65: areturn        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: iload           4
        //    73: iload           6
        //    75: lload_2        
        //    76: lconst_0       
        //    77: lcmp           
        //    78: iflt            86
        //    81: ifeq            104
        //    84: iload           5
        //    86: if_icmpne       107
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: goto            108
        //   107: iconst_0       
        //   108: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   111: aload_0        
        //   112: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  45     57     60     64     Ljava/lang/IllegalArgumentException;
        //  51     66     66     70     Ljava/lang/IllegalArgumentException;
        //  71     89     92     96     Ljava/lang/IllegalArgumentException;
        //  84     97     100    104    Ljava/lang/IllegalArgumentException;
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
    
    public Vulcan_sg Vulcan_r(final Object[] p0) {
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
        //    20: lstore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore_2       
        //    32: pop            
        //    33: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    36: lload           4
        //    38: lxor           
        //    39: lstore          4
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    44: istore          6
        //    46: aload_0        
        //    47: iload           6
        //    49: ifeq            72
        //    52: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    55: ifne            71
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: aload_0        
        //    66: areturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iload_3        
        //    73: iload           6
        //    75: lload           4
        //    77: lconst_0       
        //    78: lcmp           
        //    79: iflt            86
        //    82: ifeq            104
        //    85: iload_2        
        //    86: if_icmpne       107
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: goto            108
        //   107: iconst_0       
        //   108: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   111: aload_0        
        //   112: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  46     58     61     65     Ljava/lang/IllegalArgumentException;
        //  52     67     67     71     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  85     97     100    104    Ljava/lang/IllegalArgumentException;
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
    
    public Vulcan_sg Vulcan_Z(final Object[] p0) {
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
        //    15: checkcast       Ljava/lang/Integer;
        //    18: invokevirtual   java/lang/Integer.intValue:()I
        //    21: istore_3       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore_2       
        //    32: pop            
        //    33: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    36: lload           4
        //    38: lxor           
        //    39: lstore          4
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    44: istore          6
        //    46: aload_0        
        //    47: iload           6
        //    49: ifeq            72
        //    52: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    55: ifne            71
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: aload_0        
        //    66: areturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iload_3        
        //    73: iload           6
        //    75: lload           4
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            86
        //    82: ifeq            104
        //    85: iload_2        
        //    86: if_icmpne       107
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: goto            108
        //   107: iconst_0       
        //   108: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   111: aload_0        
        //   112: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  46     58     61     65     Ljava/lang/IllegalArgumentException;
        //  52     67     67     71     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  85     97     100    104    Ljava/lang/IllegalArgumentException;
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
    
    public Vulcan_sg Vulcan_F(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: dup            
        //    22: iconst_2       
        //    23: aaload         
        //    24: checkcast       Ljava/lang/Long;
        //    27: invokevirtual   java/lang/Long.longValue:()J
        //    30: lstore          4
        //    32: pop            
        //    33: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    36: lload           4
        //    38: lxor           
        //    39: lstore          4
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    44: istore          6
        //    46: aload_0        
        //    47: iload           6
        //    49: ifeq            72
        //    52: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    55: ifne            71
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: aload_0        
        //    66: areturn        
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iload_3        
        //    73: iload           6
        //    75: lload           4
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            86
        //    82: ifeq            104
        //    85: iload_2        
        //    86: if_icmpne       107
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: goto            108
        //   107: iconst_0       
        //   108: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   111: aload_0        
        //   112: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  46     58     61     65     Ljava/lang/IllegalArgumentException;
        //  52     67     67     71     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  85     97     100    104    Ljava/lang/IllegalArgumentException;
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
    
    public Vulcan_sg Vulcan_z(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final double doubleValue2 = (double)array[2];
        final long n = Vulcan_sg.a ^ longValue ^ 0x524945DBE87BL;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        try {
            final Vulcan_sg vulcan_X = this;
            if (vulcan_p == 0) {
                return vulcan_X;
            }
            final boolean b = this.Vulcan_Z;
            if (!b) {
                return this;
            }
            return this.Vulcan_X(new Object[] { new Long(Double.doubleToLongBits(doubleValue)), new Long(Double.doubleToLongBits(doubleValue2)), new Long(n) });
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        try {
            final boolean b = this.Vulcan_Z;
            if (!b) {
                return this;
            }
        }
        catch (final IllegalArgumentException ex2) {
            throw a(ex2);
        }
        return this.Vulcan_X(new Object[] { new Long(Double.doubleToLongBits(doubleValue)), new Long(Double.doubleToLongBits(doubleValue2)), new Long(n) });
    }
    
    public Vulcan_sg Vulcan_x(final Object[] array) {
        final float floatValue = (float)array[0];
        final long longValue = (long)array[1];
        final float floatValue2 = (float)array[2];
        final long n = Vulcan_sg.a ^ longValue ^ 0x4480FF6088EEL;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        try {
            final Vulcan_sg vulcan_P = this;
            if (vulcan_p == 0) {
                return vulcan_P;
            }
            final boolean b = this.Vulcan_Z;
            if (!b) {
                return this;
            }
            return this.Vulcan_P(new Object[] { new Long(n), new Integer(Float.floatToIntBits(floatValue)), new Integer(Float.floatToIntBits(floatValue2)) });
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        try {
            final boolean b = this.Vulcan_Z;
            if (!b) {
                return this;
            }
        }
        catch (final IllegalArgumentException ex2) {
            throw a(ex2);
        }
        return this.Vulcan_P(new Object[] { new Long(n), new Integer(Float.floatToIntBits(floatValue)), new Integer(Float.floatToIntBits(floatValue2)) });
    }
    
    public Vulcan_sg Vulcan__(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Boolean;
        //     7: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Boolean;
        //    28: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    31: istore          5
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    37: lload_2        
        //    38: lxor           
        //    39: lstore_2       
        //    40: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    43: istore          6
        //    45: aload_0        
        //    46: iload           6
        //    48: ifne            71
        //    51: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    54: ifne            70
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    63: athrow         
        //    64: aload_0        
        //    65: areturn        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: iload           4
        //    73: iload           6
        //    75: lload_2        
        //    76: lconst_0       
        //    77: lcmp           
        //    78: ifle            86
        //    81: ifne            104
        //    84: iload           5
        //    86: if_icmpne       107
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: goto            108
        //   107: iconst_0       
        //   108: putfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   111: aload_0        
        //   112: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  45     57     60     64     Ljava/lang/IllegalArgumentException;
        //  51     66     66     70     Ljava/lang/IllegalArgumentException;
        //  71     89     92     96     Ljava/lang/IllegalArgumentException;
        //  84     97     100    104    Ljava/lang/IllegalArgumentException;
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
    
    public Vulcan_sg Vulcan_p(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/Object;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          20142170309418
        //    38: lxor           
        //    39: lstore          6
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    45: istore          8
        //    47: aload_0        
        //    48: iload           8
        //    50: ifne            74
        //    53: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    56: ifne            75
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: areturn        
        //    75: aload_2        
        //    76: iload           8
        //    78: lload_3        
        //    79: lconst_0       
        //    80: lcmp           
        //    81: ifle            108
        //    84: ifne            106
        //    87: aload           5
        //    89: if_acmpne       105
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_0        
        //   100: areturn        
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: aload_2        
        //   106: iload           8
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: ifle            137
        //   114: ifne            129
        //   117: ifnull          150
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload           5
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            179
        //   135: iload           8
        //   137: ifne            179
        //   140: ifnonnull       178
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_0        
        //   151: iconst_0       
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: new             Ljava/lang/Boolean;
        //   161: dup_x1         
        //   162: swap           
        //   163: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   172: aload_0        
        //   173: areturn        
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: aload_2        
        //   179: arraylength    
        //   180: iload           8
        //   182: lload_3        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: iflt            194
        //   188: ifne            233
        //   191: aload           5
        //   193: arraylength    
        //   194: if_icmpeq       232
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: aload_0        
        //   205: iconst_0       
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x1         
        //   211: swap           
        //   212: new             Ljava/lang/Boolean;
        //   215: dup_x1         
        //   216: swap           
        //   217: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   226: aload_0        
        //   227: areturn        
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: iconst_0       
        //   233: istore          9
        //   235: iload           9
        //   237: aload_2        
        //   238: arraylength    
        //   239: if_icmpge       347
        //   242: aload_0        
        //   243: iload           8
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            256
        //   251: ifne            348
        //   254: iload           8
        //   256: ifne            348
        //   259: goto            266
        //   262: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   265: athrow         
        //   266: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   269: ifeq            347
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: aload_0        
        //   280: aload_2        
        //   281: iload           9
        //   283: aaload         
        //   284: aload           5
        //   286: iload           9
        //   288: aaload         
        //   289: lload           6
        //   291: dup2_x1        
        //   292: pop2           
        //   293: iconst_3       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x1         
        //   298: swap           
        //   299: iconst_2       
        //   300: swap           
        //   301: aastore        
        //   302: dup_x2         
        //   303: dup_x2         
        //   304: pop            
        //   305: new             Ljava/lang/Long;
        //   308: dup_x2         
        //   309: dup_x2         
        //   310: pop            
        //   311: invokespecial   java/lang/Long.<init>:(J)V
        //   314: iconst_1       
        //   315: swap           
        //   316: aastore        
        //   317: dup_x1         
        //   318: swap           
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_O:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   325: pop            
        //   326: iinc            9, 1
        //   329: iload           8
        //   331: ifeq            235
        //   334: lload_3        
        //   335: lconst_0       
        //   336: lcmp           
        //   337: ifle            347
        //   340: goto            347
        //   343: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   346: athrow         
        //   347: aload_0        
        //   348: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  47     59     62     66     Ljava/lang/IllegalArgumentException;
        //  53     67     70     74     Ljava/lang/IllegalArgumentException;
        //  75     92     95     99     Ljava/lang/IllegalArgumentException;
        //  87     101    101    105    Ljava/lang/IllegalArgumentException;
        //  106    120    123    127    Ljava/lang/IllegalArgumentException;
        //  129    143    146    150    Ljava/lang/IllegalArgumentException;
        //  140    174    174    178    Ljava/lang/IllegalArgumentException;
        //  179    197    200    204    Ljava/lang/IllegalArgumentException;
        //  191    228    228    232    Ljava/lang/IllegalArgumentException;
        //  242    259    262    266    Ljava/lang/IllegalArgumentException;
        //  254    272    275    279    Ljava/lang/IllegalArgumentException;
        //  266    334    343    347    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0194:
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
    
    public Vulcan_sg Vulcan_q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [J
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       [J
        //    15: astore          5
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: lload_2        
        //    35: dup2           
        //    36: ldc2_w          74229791112357
        //    39: lxor           
        //    40: lstore          6
        //    42: pop2           
        //    43: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    46: istore          8
        //    48: aload_0        
        //    49: iload           8
        //    51: ifne            75
        //    54: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    57: ifne            76
        //    60: goto            67
        //    63: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: goto            75
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: areturn        
        //    76: aload           4
        //    78: iload           8
        //    80: lload_2        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: ifle            111
        //    86: ifne            109
        //    89: aload           5
        //    91: if_acmpne       107
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload_0        
        //   102: areturn        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload           4
        //   109: iload           8
        //   111: lload_2        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: ifle            140
        //   117: ifne            132
        //   120: ifnull          153
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: aload           5
        //   132: lload_2        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: iflt            183
        //   138: iload           8
        //   140: ifne            183
        //   143: ifnonnull       181
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   152: athrow         
        //   153: aload_0        
        //   154: iconst_0       
        //   155: iconst_1       
        //   156: anewarray       Ljava/lang/Object;
        //   159: dup_x1         
        //   160: swap           
        //   161: new             Ljava/lang/Boolean;
        //   164: dup_x1         
        //   165: swap           
        //   166: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   169: iconst_0       
        //   170: swap           
        //   171: aastore        
        //   172: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   175: aload_0        
        //   176: areturn        
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: aload           4
        //   183: arraylength    
        //   184: iload           8
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            198
        //   192: ifne            237
        //   195: aload           5
        //   197: arraylength    
        //   198: if_icmpeq       236
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x1         
        //   215: swap           
        //   216: new             Ljava/lang/Boolean;
        //   219: dup_x1         
        //   220: swap           
        //   221: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   230: aload_0        
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: iconst_0       
        //   237: istore          9
        //   239: iload           9
        //   241: aload           4
        //   243: arraylength    
        //   244: if_icmpge       371
        //   247: aload_0        
        //   248: iload           8
        //   250: lload_2        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            261
        //   256: ifne            372
        //   259: iload           8
        //   261: ifne            372
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   274: ifeq            371
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: aload_0        
        //   285: aload           4
        //   287: iload           9
        //   289: laload         
        //   290: aload           5
        //   292: iload           9
        //   294: laload         
        //   295: lload           6
        //   297: iconst_3       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x2         
        //   302: dup_x2         
        //   303: pop            
        //   304: new             Ljava/lang/Long;
        //   307: dup_x2         
        //   308: dup_x2         
        //   309: pop            
        //   310: invokespecial   java/lang/Long.<init>:(J)V
        //   313: iconst_2       
        //   314: swap           
        //   315: aastore        
        //   316: dup_x2         
        //   317: dup_x2         
        //   318: pop            
        //   319: new             Ljava/lang/Long;
        //   322: dup_x2         
        //   323: dup_x2         
        //   324: pop            
        //   325: invokespecial   java/lang/Long.<init>:(J)V
        //   328: iconst_1       
        //   329: swap           
        //   330: aastore        
        //   331: dup_x2         
        //   332: dup_x2         
        //   333: pop            
        //   334: new             Ljava/lang/Long;
        //   337: dup_x2         
        //   338: dup_x2         
        //   339: pop            
        //   340: invokespecial   java/lang/Long.<init>:(J)V
        //   343: iconst_0       
        //   344: swap           
        //   345: aastore        
        //   346: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   349: pop            
        //   350: iinc            9, 1
        //   353: iload           8
        //   355: ifeq            239
        //   358: lload_2        
        //   359: lconst_0       
        //   360: lcmp           
        //   361: ifle            371
        //   364: goto            371
        //   367: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   370: athrow         
        //   371: aload_0        
        //   372: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  48     60     63     67     Ljava/lang/IllegalArgumentException;
        //  54     68     71     75     Ljava/lang/IllegalArgumentException;
        //  76     94     97     101    Ljava/lang/IllegalArgumentException;
        //  89     103    103    107    Ljava/lang/IllegalArgumentException;
        //  109    123    126    130    Ljava/lang/IllegalArgumentException;
        //  132    146    149    153    Ljava/lang/IllegalArgumentException;
        //  143    177    177    181    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  195    232    232    236    Ljava/lang/IllegalArgumentException;
        //  247    264    267    271    Ljava/lang/IllegalArgumentException;
        //  259    277    280    284    Ljava/lang/IllegalArgumentException;
        //  271    358    367    371    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0198:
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
    
    public Vulcan_sg Vulcan_U(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [I
        //    25: astore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          39481345588434
        //    38: lxor           
        //    39: lstore          6
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    45: istore          8
        //    47: aload_0        
        //    48: iload           8
        //    50: ifne            74
        //    53: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    56: ifne            75
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: areturn        
        //    75: aload           5
        //    77: iload           8
        //    79: lload_3        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: ifle            109
        //    85: ifne            107
        //    88: aload_2        
        //    89: if_acmpne       105
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_0        
        //   100: areturn        
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: aload           5
        //   107: iload           8
        //   109: lload_3        
        //   110: lconst_0       
        //   111: lcmp           
        //   112: ifle            137
        //   115: ifne            129
        //   118: ifnull          150
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: aload_2        
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            180
        //   135: iload           8
        //   137: ifne            180
        //   140: ifnonnull       178
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_0        
        //   151: iconst_0       
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: new             Ljava/lang/Boolean;
        //   161: dup_x1         
        //   162: swap           
        //   163: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   172: aload_0        
        //   173: areturn        
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: aload           5
        //   180: arraylength    
        //   181: iload           8
        //   183: lload_3        
        //   184: lconst_0       
        //   185: lcmp           
        //   186: ifle            194
        //   189: ifne            233
        //   192: aload_2        
        //   193: arraylength    
        //   194: if_icmpeq       232
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: aload_0        
        //   205: iconst_0       
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x1         
        //   211: swap           
        //   212: new             Ljava/lang/Boolean;
        //   215: dup_x1         
        //   216: swap           
        //   217: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   226: aload_0        
        //   227: areturn        
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: iconst_0       
        //   233: istore          9
        //   235: iload           9
        //   237: aload           5
        //   239: arraylength    
        //   240: if_icmpge       364
        //   243: aload_0        
        //   244: iload           8
        //   246: lload_3        
        //   247: lconst_0       
        //   248: lcmp           
        //   249: iflt            257
        //   252: ifne            365
        //   255: iload           8
        //   257: ifne            365
        //   260: goto            267
        //   263: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   270: ifeq            364
        //   273: goto            280
        //   276: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   279: athrow         
        //   280: aload_0        
        //   281: aload           5
        //   283: iload           9
        //   285: iaload         
        //   286: lload           6
        //   288: dup2_x1        
        //   289: pop2           
        //   290: aload_2        
        //   291: iload           9
        //   293: iaload         
        //   294: iconst_3       
        //   295: anewarray       Ljava/lang/Object;
        //   298: dup_x1         
        //   299: swap           
        //   300: new             Ljava/lang/Integer;
        //   303: dup_x1         
        //   304: swap           
        //   305: invokespecial   java/lang/Integer.<init>:(I)V
        //   308: iconst_2       
        //   309: swap           
        //   310: aastore        
        //   311: dup_x1         
        //   312: swap           
        //   313: new             Ljava/lang/Integer;
        //   316: dup_x1         
        //   317: swap           
        //   318: invokespecial   java/lang/Integer.<init>:(I)V
        //   321: iconst_1       
        //   322: swap           
        //   323: aastore        
        //   324: dup_x2         
        //   325: dup_x2         
        //   326: pop            
        //   327: new             Ljava/lang/Long;
        //   330: dup_x2         
        //   331: dup_x2         
        //   332: pop            
        //   333: invokespecial   java/lang/Long.<init>:(J)V
        //   336: iconst_0       
        //   337: swap           
        //   338: aastore        
        //   339: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_P:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   342: pop            
        //   343: iinc            9, 1
        //   346: iload           8
        //   348: ifeq            235
        //   351: lload_3        
        //   352: lconst_0       
        //   353: lcmp           
        //   354: ifle            364
        //   357: goto            364
        //   360: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   363: athrow         
        //   364: aload_0        
        //   365: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  47     59     62     66     Ljava/lang/IllegalArgumentException;
        //  53     67     70     74     Ljava/lang/IllegalArgumentException;
        //  75     92     95     99     Ljava/lang/IllegalArgumentException;
        //  88     101    101    105    Ljava/lang/IllegalArgumentException;
        //  107    121    124    128    Ljava/lang/IllegalArgumentException;
        //  129    143    146    150    Ljava/lang/IllegalArgumentException;
        //  140    174    174    178    Ljava/lang/IllegalArgumentException;
        //  180    197    200    204    Ljava/lang/IllegalArgumentException;
        //  192    228    228    232    Ljava/lang/IllegalArgumentException;
        //  243    260    263    267    Ljava/lang/IllegalArgumentException;
        //  255    273    276    280    Ljava/lang/IllegalArgumentException;
        //  267    351    360    364    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0194:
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
    
    public Vulcan_sg Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [S
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [S
        //    25: astore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          64915648768163
        //    41: lxor           
        //    42: lstore          6
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    48: istore          8
        //    50: aload_0        
        //    51: iload           8
        //    53: ifeq            77
        //    56: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    59: ifne            78
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: aload_0        
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: areturn        
        //    78: aload_3        
        //    79: iload           8
        //    81: lload           4
        //    83: lconst_0       
        //    84: lcmp           
        //    85: iflt            111
        //    88: ifeq            109
        //    91: aload_2        
        //    92: if_acmpne       108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aload_0        
        //   103: areturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_3        
        //   109: iload           8
        //   111: lload           4
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            141
        //   118: ifeq            132
        //   121: ifnull          154
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: aload_2        
        //   132: lload           4
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            183
        //   139: iload           8
        //   141: ifeq            183
        //   144: ifnonnull       182
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   153: athrow         
        //   154: aload_0        
        //   155: iconst_0       
        //   156: iconst_1       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x1         
        //   161: swap           
        //   162: new             Ljava/lang/Boolean;
        //   165: dup_x1         
        //   166: swap           
        //   167: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   176: aload_0        
        //   177: areturn        
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: aload_3        
        //   183: arraylength    
        //   184: iload           8
        //   186: lload           4
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            198
        //   193: ifeq            237
        //   196: aload_2        
        //   197: arraylength    
        //   198: if_icmpeq       236
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x1         
        //   215: swap           
        //   216: new             Ljava/lang/Boolean;
        //   219: dup_x1         
        //   220: swap           
        //   221: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   230: aload_0        
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: iconst_0       
        //   237: istore          9
        //   239: iload           9
        //   241: aload_3        
        //   242: arraylength    
        //   243: if_icmpge       368
        //   246: aload_0        
        //   247: iload           8
        //   249: lload           4
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            261
        //   256: ifeq            369
        //   259: iload           8
        //   261: ifeq            369
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   274: ifeq            368
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: aload_0        
        //   285: aload_3        
        //   286: iload           9
        //   288: saload         
        //   289: aload_2        
        //   290: iload           9
        //   292: saload         
        //   293: lload           6
        //   295: dup2_x1        
        //   296: pop2           
        //   297: iconst_3       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x1         
        //   302: swap           
        //   303: new             Ljava/lang/Integer;
        //   306: dup_x1         
        //   307: swap           
        //   308: invokespecial   java/lang/Integer.<init>:(I)V
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x2         
        //   315: dup_x2         
        //   316: pop            
        //   317: new             Ljava/lang/Long;
        //   320: dup_x2         
        //   321: dup_x2         
        //   322: pop            
        //   323: invokespecial   java/lang/Long.<init>:(J)V
        //   326: iconst_1       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x1         
        //   330: swap           
        //   331: new             Ljava/lang/Integer;
        //   334: dup_x1         
        //   335: swap           
        //   336: invokespecial   java/lang/Integer.<init>:(I)V
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_r:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   345: pop            
        //   346: iinc            9, 1
        //   349: iload           8
        //   351: ifne            239
        //   354: lload           4
        //   356: lconst_0       
        //   357: lcmp           
        //   358: ifle            368
        //   361: goto            368
        //   364: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   367: athrow         
        //   368: aload_0        
        //   369: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  50     62     65     69     Ljava/lang/IllegalArgumentException;
        //  56     70     73     77     Ljava/lang/IllegalArgumentException;
        //  78     95     98     102    Ljava/lang/IllegalArgumentException;
        //  91     104    104    108    Ljava/lang/IllegalArgumentException;
        //  109    124    127    131    Ljava/lang/IllegalArgumentException;
        //  132    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    178    178    182    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  196    232    232    236    Ljava/lang/IllegalArgumentException;
        //  246    264    267    271    Ljava/lang/IllegalArgumentException;
        //  259    277    280    284    Ljava/lang/IllegalArgumentException;
        //  271    354    364    368    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0198:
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
    
    public Vulcan_sg Vulcan_N(final Object[] p0) {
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
        //    14: checkcast       [C
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [C
        //    25: astore          4
        //    27: pop            
        //    28: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: lload_2        
        //    35: dup2           
        //    36: ldc2_w          108447565224988
        //    39: lxor           
        //    40: lstore          6
        //    42: pop2           
        //    43: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    46: istore          8
        //    48: aload_0        
        //    49: iload           8
        //    51: ifne            75
        //    54: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    57: ifne            76
        //    60: goto            67
        //    63: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: goto            75
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: areturn        
        //    76: aload           5
        //    78: iload           8
        //    80: lload_2        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: ifle            111
        //    86: ifne            109
        //    89: aload           4
        //    91: if_acmpne       107
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload_0        
        //   102: areturn        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload           5
        //   109: iload           8
        //   111: lload_2        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            140
        //   117: ifne            132
        //   120: ifnull          153
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: aload           4
        //   132: lload_2        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: ifle            183
        //   138: iload           8
        //   140: ifne            183
        //   143: ifnonnull       181
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   152: athrow         
        //   153: aload_0        
        //   154: iconst_0       
        //   155: iconst_1       
        //   156: anewarray       Ljava/lang/Object;
        //   159: dup_x1         
        //   160: swap           
        //   161: new             Ljava/lang/Boolean;
        //   164: dup_x1         
        //   165: swap           
        //   166: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   169: iconst_0       
        //   170: swap           
        //   171: aastore        
        //   172: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   175: aload_0        
        //   176: areturn        
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: aload           5
        //   183: arraylength    
        //   184: iload           8
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: iflt            198
        //   192: ifne            237
        //   195: aload           4
        //   197: arraylength    
        //   198: if_icmpeq       236
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x1         
        //   215: swap           
        //   216: new             Ljava/lang/Boolean;
        //   219: dup_x1         
        //   220: swap           
        //   221: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   230: aload_0        
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: iconst_0       
        //   237: istore          9
        //   239: iload           9
        //   241: aload           5
        //   243: arraylength    
        //   244: if_icmpge       369
        //   247: aload_0        
        //   248: iload           8
        //   250: lload_2        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            261
        //   256: ifne            370
        //   259: iload           8
        //   261: ifne            370
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   274: ifeq            369
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: aload_0        
        //   285: aload           5
        //   287: iload           9
        //   289: caload         
        //   290: lload           6
        //   292: dup2_x1        
        //   293: pop2           
        //   294: aload           4
        //   296: iload           9
        //   298: caload         
        //   299: iconst_3       
        //   300: anewarray       Ljava/lang/Object;
        //   303: dup_x1         
        //   304: swap           
        //   305: new             Ljava/lang/Integer;
        //   308: dup_x1         
        //   309: swap           
        //   310: invokespecial   java/lang/Integer.<init>:(I)V
        //   313: iconst_2       
        //   314: swap           
        //   315: aastore        
        //   316: dup_x1         
        //   317: swap           
        //   318: new             Ljava/lang/Integer;
        //   321: dup_x1         
        //   322: swap           
        //   323: invokespecial   java/lang/Integer.<init>:(I)V
        //   326: iconst_1       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x2         
        //   330: dup_x2         
        //   331: pop            
        //   332: new             Ljava/lang/Long;
        //   335: dup_x2         
        //   336: dup_x2         
        //   337: pop            
        //   338: invokespecial   java/lang/Long.<init>:(J)V
        //   341: iconst_0       
        //   342: swap           
        //   343: aastore        
        //   344: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   347: pop            
        //   348: iinc            9, 1
        //   351: iload           8
        //   353: ifeq            239
        //   356: lload_2        
        //   357: lconst_0       
        //   358: lcmp           
        //   359: iflt            369
        //   362: goto            369
        //   365: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   368: athrow         
        //   369: aload_0        
        //   370: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  48     60     63     67     Ljava/lang/IllegalArgumentException;
        //  54     68     71     75     Ljava/lang/IllegalArgumentException;
        //  76     94     97     101    Ljava/lang/IllegalArgumentException;
        //  89     103    103    107    Ljava/lang/IllegalArgumentException;
        //  109    123    126    130    Ljava/lang/IllegalArgumentException;
        //  132    146    149    153    Ljava/lang/IllegalArgumentException;
        //  143    177    177    181    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  195    232    232    236    Ljava/lang/IllegalArgumentException;
        //  247    264    267    271    Ljava/lang/IllegalArgumentException;
        //  259    277    280    284    Ljava/lang/IllegalArgumentException;
        //  271    356    365    369    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0198:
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
    
    public Vulcan_sg Vulcan_k(final Object[] p0) {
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
        //    14: checkcast       [B
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [B
        //    24: astore          5
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          8546911932381
        //    38: lxor           
        //    39: lstore          6
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    45: istore          8
        //    47: aload_0        
        //    48: iload           8
        //    50: ifne            74
        //    53: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    56: ifne            75
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: areturn        
        //    75: aload_2        
        //    76: iload           8
        //    78: lload_3        
        //    79: lconst_0       
        //    80: lcmp           
        //    81: ifle            108
        //    84: ifne            106
        //    87: aload           5
        //    89: if_acmpne       105
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_0        
        //   100: areturn        
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: aload_2        
        //   106: iload           8
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            137
        //   114: ifne            129
        //   117: ifnull          150
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload           5
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            179
        //   135: iload           8
        //   137: ifne            179
        //   140: ifnonnull       178
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_0        
        //   151: iconst_0       
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: new             Ljava/lang/Boolean;
        //   161: dup_x1         
        //   162: swap           
        //   163: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   172: aload_0        
        //   173: areturn        
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: aload_2        
        //   179: arraylength    
        //   180: iload           8
        //   182: lload_3        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            194
        //   188: ifne            233
        //   191: aload           5
        //   193: arraylength    
        //   194: if_icmpeq       232
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: aload_0        
        //   205: iconst_0       
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x1         
        //   211: swap           
        //   212: new             Ljava/lang/Boolean;
        //   215: dup_x1         
        //   216: swap           
        //   217: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   226: aload_0        
        //   227: areturn        
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: iconst_0       
        //   233: istore          9
        //   235: iload           9
        //   237: aload_2        
        //   238: arraylength    
        //   239: if_icmpge       361
        //   242: aload_0        
        //   243: iload           8
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: iflt            256
        //   251: ifne            362
        //   254: iload           8
        //   256: ifne            362
        //   259: goto            266
        //   262: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   265: athrow         
        //   266: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   269: ifeq            361
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: aload_0        
        //   280: aload_2        
        //   281: iload           9
        //   283: baload         
        //   284: aload           5
        //   286: iload           9
        //   288: baload         
        //   289: lload           6
        //   291: iconst_3       
        //   292: anewarray       Ljava/lang/Object;
        //   295: dup_x2         
        //   296: dup_x2         
        //   297: pop            
        //   298: new             Ljava/lang/Long;
        //   301: dup_x2         
        //   302: dup_x2         
        //   303: pop            
        //   304: invokespecial   java/lang/Long.<init>:(J)V
        //   307: iconst_2       
        //   308: swap           
        //   309: aastore        
        //   310: dup_x1         
        //   311: swap           
        //   312: new             Ljava/lang/Integer;
        //   315: dup_x1         
        //   316: swap           
        //   317: invokespecial   java/lang/Integer.<init>:(I)V
        //   320: iconst_1       
        //   321: swap           
        //   322: aastore        
        //   323: dup_x1         
        //   324: swap           
        //   325: new             Ljava/lang/Integer;
        //   328: dup_x1         
        //   329: swap           
        //   330: invokespecial   java/lang/Integer.<init>:(I)V
        //   333: iconst_0       
        //   334: swap           
        //   335: aastore        
        //   336: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_F:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   339: pop            
        //   340: iinc            9, 1
        //   343: iload           8
        //   345: ifeq            235
        //   348: lload_3        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: iflt            361
        //   354: goto            361
        //   357: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   360: athrow         
        //   361: aload_0        
        //   362: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  47     59     62     66     Ljava/lang/IllegalArgumentException;
        //  53     67     70     74     Ljava/lang/IllegalArgumentException;
        //  75     92     95     99     Ljava/lang/IllegalArgumentException;
        //  87     101    101    105    Ljava/lang/IllegalArgumentException;
        //  106    120    123    127    Ljava/lang/IllegalArgumentException;
        //  129    143    146    150    Ljava/lang/IllegalArgumentException;
        //  140    174    174    178    Ljava/lang/IllegalArgumentException;
        //  179    197    200    204    Ljava/lang/IllegalArgumentException;
        //  191    228    228    232    Ljava/lang/IllegalArgumentException;
        //  242    259    262    266    Ljava/lang/IllegalArgumentException;
        //  254    272    275    279    Ljava/lang/IllegalArgumentException;
        //  266    348    357    361    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0194:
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
    
    public Vulcan_sg Vulcan_e(final Object[] p0) {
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
        //    14: checkcast       [D
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [D
        //    24: astore          5
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          102717370319231
        //    38: lxor           
        //    39: lstore          6
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    45: istore          8
        //    47: aload_0        
        //    48: iload           8
        //    50: ifeq            74
        //    53: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    56: ifne            75
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: areturn        
        //    75: aload_2        
        //    76: iload           8
        //    78: lload_3        
        //    79: lconst_0       
        //    80: lcmp           
        //    81: ifle            108
        //    84: ifeq            106
        //    87: aload           5
        //    89: if_acmpne       105
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_0        
        //   100: areturn        
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: aload_2        
        //   106: iload           8
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            137
        //   114: ifeq            129
        //   117: ifnull          150
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload           5
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            179
        //   135: iload           8
        //   137: ifeq            179
        //   140: ifnonnull       178
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_0        
        //   151: iconst_0       
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: new             Ljava/lang/Boolean;
        //   161: dup_x1         
        //   162: swap           
        //   163: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   172: aload_0        
        //   173: areturn        
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: aload_2        
        //   179: arraylength    
        //   180: iload           8
        //   182: lload_3        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            194
        //   188: ifeq            233
        //   191: aload           5
        //   193: arraylength    
        //   194: if_icmpeq       232
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: aload_0        
        //   205: iconst_0       
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x1         
        //   211: swap           
        //   212: new             Ljava/lang/Boolean;
        //   215: dup_x1         
        //   216: swap           
        //   217: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   226: aload_0        
        //   227: areturn        
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: iconst_0       
        //   233: istore          9
        //   235: iload           9
        //   237: aload_2        
        //   238: arraylength    
        //   239: if_icmpge       367
        //   242: aload_0        
        //   243: iload           8
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            256
        //   251: ifeq            368
        //   254: iload           8
        //   256: ifeq            368
        //   259: goto            266
        //   262: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   265: athrow         
        //   266: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   269: ifeq            367
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: aload_0        
        //   280: aload_2        
        //   281: iload           9
        //   283: daload         
        //   284: aload           5
        //   286: iload           9
        //   288: daload         
        //   289: lload           6
        //   291: dup2_x2        
        //   292: pop2           
        //   293: iconst_3       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: new             Ljava/lang/Double;
        //   303: dup_x2         
        //   304: dup_x2         
        //   305: pop            
        //   306: invokespecial   java/lang/Double.<init>:(D)V
        //   309: iconst_2       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x2         
        //   313: dup_x2         
        //   314: pop            
        //   315: new             Ljava/lang/Long;
        //   318: dup_x2         
        //   319: dup_x2         
        //   320: pop            
        //   321: invokespecial   java/lang/Long.<init>:(J)V
        //   324: iconst_1       
        //   325: swap           
        //   326: aastore        
        //   327: dup_x2         
        //   328: dup_x2         
        //   329: pop            
        //   330: new             Ljava/lang/Double;
        //   333: dup_x2         
        //   334: dup_x2         
        //   335: pop            
        //   336: invokespecial   java/lang/Double.<init>:(D)V
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_z:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   345: pop            
        //   346: iinc            9, 1
        //   349: iload           8
        //   351: ifne            235
        //   354: lload_3        
        //   355: lconst_0       
        //   356: lcmp           
        //   357: ifle            367
        //   360: goto            367
        //   363: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   366: athrow         
        //   367: aload_0        
        //   368: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  47     59     62     66     Ljava/lang/IllegalArgumentException;
        //  53     67     70     74     Ljava/lang/IllegalArgumentException;
        //  75     92     95     99     Ljava/lang/IllegalArgumentException;
        //  87     101    101    105    Ljava/lang/IllegalArgumentException;
        //  106    120    123    127    Ljava/lang/IllegalArgumentException;
        //  129    143    146    150    Ljava/lang/IllegalArgumentException;
        //  140    174    174    178    Ljava/lang/IllegalArgumentException;
        //  179    197    200    204    Ljava/lang/IllegalArgumentException;
        //  191    228    228    232    Ljava/lang/IllegalArgumentException;
        //  242    259    262    266    Ljava/lang/IllegalArgumentException;
        //  254    272    275    279    Ljava/lang/IllegalArgumentException;
        //  266    354    363    367    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0194:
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
    
    public Vulcan_sg Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [F
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [F
        //    14: astore_3       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          57680264724753
        //    41: lxor           
        //    42: lstore          6
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    48: istore          8
        //    50: aload_0        
        //    51: iload           8
        //    53: ifeq            77
        //    56: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    59: ifne            78
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: aload_0        
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: areturn        
        //    78: aload_2        
        //    79: iload           8
        //    81: lload           4
        //    83: lconst_0       
        //    84: lcmp           
        //    85: ifle            111
        //    88: ifeq            109
        //    91: aload_3        
        //    92: if_acmpne       108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aload_0        
        //   103: areturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_2        
        //   109: iload           8
        //   111: lload           4
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            141
        //   118: ifeq            132
        //   121: ifnull          154
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: aload_3        
        //   132: lload           4
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            183
        //   139: iload           8
        //   141: ifeq            183
        //   144: ifnonnull       182
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   153: athrow         
        //   154: aload_0        
        //   155: iconst_0       
        //   156: iconst_1       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x1         
        //   161: swap           
        //   162: new             Ljava/lang/Boolean;
        //   165: dup_x1         
        //   166: swap           
        //   167: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   176: aload_0        
        //   177: areturn        
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: aload_2        
        //   183: arraylength    
        //   184: iload           8
        //   186: lload           4
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            198
        //   193: ifeq            237
        //   196: aload_3        
        //   197: arraylength    
        //   198: if_icmpeq       236
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x1         
        //   215: swap           
        //   216: new             Ljava/lang/Boolean;
        //   219: dup_x1         
        //   220: swap           
        //   221: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   230: aload_0        
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: iconst_0       
        //   237: istore          9
        //   239: iload           9
        //   241: aload_2        
        //   242: arraylength    
        //   243: if_icmpge       368
        //   246: aload_0        
        //   247: iload           8
        //   249: lload           4
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            261
        //   256: ifeq            369
        //   259: iload           8
        //   261: ifeq            369
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   274: ifeq            368
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: aload_0        
        //   285: aload_2        
        //   286: iload           9
        //   288: faload         
        //   289: aload_3        
        //   290: iload           9
        //   292: faload         
        //   293: lload           6
        //   295: dup2_x1        
        //   296: pop2           
        //   297: iconst_3       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x1         
        //   302: swap           
        //   303: new             Ljava/lang/Boolean;
        //   306: dup_x1         
        //   307: swap           
        //   308: invokespecial   java/lang/Float.<init>:(F)V
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x2         
        //   315: dup_x2         
        //   316: pop            
        //   317: new             Ljava/lang/Long;
        //   320: dup_x2         
        //   321: dup_x2         
        //   322: pop            
        //   323: invokespecial   java/lang/Long.<init>:(J)V
        //   326: iconst_1       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x1         
        //   330: swap           
        //   331: new             Ljava/lang/Boolean;
        //   334: dup_x1         
        //   335: swap           
        //   336: invokespecial   java/lang/Float.<init>:(F)V
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_x:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   345: pop            
        //   346: iinc            9, 1
        //   349: iload           8
        //   351: ifne            239
        //   354: lload           4
        //   356: lconst_0       
        //   357: lcmp           
        //   358: iflt            368
        //   361: goto            368
        //   364: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   367: athrow         
        //   368: aload_0        
        //   369: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  50     62     65     69     Ljava/lang/IllegalArgumentException;
        //  56     70     73     77     Ljava/lang/IllegalArgumentException;
        //  78     95     98     102    Ljava/lang/IllegalArgumentException;
        //  91     104    104    108    Ljava/lang/IllegalArgumentException;
        //  109    124    127    131    Ljava/lang/IllegalArgumentException;
        //  132    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    178    178    182    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  196    232    232    236    Ljava/lang/IllegalArgumentException;
        //  246    264    267    271    Ljava/lang/IllegalArgumentException;
        //  259    277    280    284    Ljava/lang/IllegalArgumentException;
        //  271    354    364    368    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0198:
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
    
    public Vulcan_sg Vulcan_c(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Z
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Z
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sg.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          130968105825961
        //    41: lxor           
        //    42: lstore          6
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    48: istore          8
        //    50: aload_0        
        //    51: iload           8
        //    53: ifeq            77
        //    56: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //    59: ifne            78
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: aload_0        
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: areturn        
        //    78: aload_3        
        //    79: iload           8
        //    81: lload           4
        //    83: lconst_0       
        //    84: lcmp           
        //    85: ifle            111
        //    88: ifeq            109
        //    91: aload_2        
        //    92: if_acmpne       108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aload_0        
        //   103: areturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_3        
        //   109: iload           8
        //   111: lload           4
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            141
        //   118: ifeq            132
        //   121: ifnull          154
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: aload_2        
        //   132: lload           4
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            183
        //   139: iload           8
        //   141: ifeq            183
        //   144: ifnonnull       182
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   153: athrow         
        //   154: aload_0        
        //   155: iconst_0       
        //   156: iconst_1       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x1         
        //   161: swap           
        //   162: new             Ljava/lang/Boolean;
        //   165: dup_x1         
        //   166: swap           
        //   167: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   176: aload_0        
        //   177: areturn        
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: aload_3        
        //   183: arraylength    
        //   184: iload           8
        //   186: lload           4
        //   188: lconst_0       
        //   189: lcmp           
        //   190: iflt            198
        //   193: ifeq            237
        //   196: aload_2        
        //   197: arraylength    
        //   198: if_icmpeq       236
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x1         
        //   215: swap           
        //   216: new             Ljava/lang/Boolean;
        //   219: dup_x1         
        //   220: swap           
        //   221: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan_h:([Ljava/lang/Object;)V
        //   230: aload_0        
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: iconst_0       
        //   237: istore          9
        //   239: iload           9
        //   241: aload_3        
        //   242: arraylength    
        //   243: if_icmpge       368
        //   246: aload_0        
        //   247: iload           8
        //   249: lload           4
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            261
        //   256: ifeq            369
        //   259: iload           8
        //   261: ifeq            369
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: getfield        ac/vulcan/anticheat/Vulcan_sg.Vulcan_Z:Z
        //   274: ifeq            368
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: aload_0        
        //   285: aload_3        
        //   286: iload           9
        //   288: baload         
        //   289: aload_2        
        //   290: iload           9
        //   292: baload         
        //   293: lload           6
        //   295: dup2_x1        
        //   296: pop2           
        //   297: iconst_3       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x1         
        //   302: swap           
        //   303: new             Ljava/lang/Boolean;
        //   306: dup_x1         
        //   307: swap           
        //   308: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x2         
        //   315: dup_x2         
        //   316: pop            
        //   317: new             Ljava/lang/Long;
        //   320: dup_x2         
        //   321: dup_x2         
        //   322: pop            
        //   323: invokespecial   java/lang/Long.<init>:(J)V
        //   326: iconst_1       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x1         
        //   330: swap           
        //   331: new             Ljava/lang/Boolean;
        //   334: dup_x1         
        //   335: swap           
        //   336: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokevirtual   ac/vulcan/anticheat/Vulcan_sg.Vulcan__:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sg;
        //   345: pop            
        //   346: iinc            9, 1
        //   349: iload           8
        //   351: ifne            239
        //   354: lload           4
        //   356: lconst_0       
        //   357: lcmp           
        //   358: ifle            368
        //   361: goto            368
        //   364: invokestatic    ac/vulcan/anticheat/Vulcan_sg.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   367: athrow         
        //   368: aload_0        
        //   369: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  50     62     65     69     Ljava/lang/IllegalArgumentException;
        //  56     70     73     77     Ljava/lang/IllegalArgumentException;
        //  78     95     98     102    Ljava/lang/IllegalArgumentException;
        //  91     104    104    108    Ljava/lang/IllegalArgumentException;
        //  109    124    127    131    Ljava/lang/IllegalArgumentException;
        //  132    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    178    178    182    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  196    232    232    236    Ljava/lang/IllegalArgumentException;
        //  246    264    267    271    Ljava/lang/IllegalArgumentException;
        //  259    277    280    284    Ljava/lang/IllegalArgumentException;
        //  271    354    364    368    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0198:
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
    
    public boolean Vulcan_g(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    protected void Vulcan_h(final Object[] array) {
        this.Vulcan_Z = (boolean)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_Z = true;
    }
    
    static {
        a = Vulcan_a.a(5354104555327112338L, -3626257838410163331L, null).a(43030223254884L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 61);
        final char[] charArray = "\u0012\u0010Z2rHZ3\u001b[jKAU\"\u0019^&CNZ\"\rL\u000fzN\\7\nV%l".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0138: {
                if (length > 1) {
                    break Label_0138;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 122;
                        case 1 -> 67;
                        case 2 -> 2;
                        case 3 -> 119;
                        case 4 -> 63;
                        case 5 -> 16;
                        default -> 4;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
