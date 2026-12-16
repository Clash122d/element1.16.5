// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.Vulcan_u;
import java.lang.reflect.Array;
import java.util.Map;

public class Vulcan_B
{
    public static final Object[] Vulcan_m;
    public static final Class[] Vulcan_z;
    public static final String[] Vulcan_g;
    public static final long[] Vulcan_P;
    public static final Long[] Vulcan_U;
    public static final int[] Vulcan_u;
    public static final Integer[] Vulcan_t;
    public static final short[] Vulcan_B;
    public static final Short[] Vulcan_W;
    public static final byte[] Vulcan_p;
    public static final Byte[] Vulcan_N;
    public static final double[] Vulcan_V;
    public static final Double[] Vulcan_A;
    public static final float[] Vulcan_M;
    public static final Float[] Vulcan_n;
    public static final boolean[] Vulcan_Y;
    public static final Boolean[] Vulcan_I;
    public static final char[] Vulcan_o;
    public static final Character[] Vulcan_K;
    public static final int Vulcan_w = -1;
    static Class Vulcan_e;
    private static boolean Vulcan_L;
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_v(final Object[] array) {
        return Vulcan_p(new Object[] { array[1], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x673C8EB2CFC2L), ac.vulcan.anticheat.Vulcan_B.b[12] });
    }
    
    public static String Vulcan_p(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x57E1E7E52415L;
        try {
            if (o == null) {
                return s;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return new Vulcan__0(o, Vulcan_Qz.Vulcan_S).Vulcan_D(new Object[] { o, new Long(value) }).toString();
    }
    
    public static int Vulcan_h(final Object[] array) {
        return new Vulcan_s1().Vulcan_F(new Object[] { new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x2B6F1280782CL), array[1] }).Vulcan_m(new Object[0]);
    }
    
    public static boolean Vulcan_J(final Object[] array) {
        return new Vulcan_sg().Vulcan_O(new Object[] { array[1], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x3DE358074D68L), array[2] }).Vulcan_g(new Object[0]);
    }
    
    public static Map Vulcan_d(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: ifnonnull       40
        //    34: aconst_null    
        //    35: areturn        
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    39: athrow         
        //    40: new             Ljava/util/HashMap;
        //    43: dup            
        //    44: aload_3        
        //    45: arraylength    
        //    46: i2d            
        //    47: ldc2_w          1.5
        //    50: dmul           
        //    51: d2i            
        //    52: invokespecial   java/util/HashMap.<init>:(I)V
        //    55: astore          5
        //    57: iconst_0       
        //    58: istore          6
        //    60: iload           6
        //    62: aload_3        
        //    63: arraylength    
        //    64: if_icmpge       346
        //    67: aload_3        
        //    68: iload           6
        //    70: aaload         
        //    71: astore          7
        //    73: aload           7
        //    75: instanceof      Ljava/util/Map$Entry;
        //    78: iload           4
        //    80: ifeq            157
        //    83: ifeq            133
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload           7
        //    95: checkcast       Ljava/util/Map$Entry;
        //    98: astore          8
        //   100: aload           5
        //   102: aload           8
        //   104: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   109: aload           8
        //   111: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   116: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   121: pop            
        //   122: iload           4
        //   124: lload_1        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            343
        //   130: ifne            338
        //   133: aload           7
        //   135: iload           4
        //   137: ifeq            162
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: instanceof      [Ljava/lang/Object;
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: ifeq            280
        //   160: aload           7
        //   162: checkcast       [Ljava/lang/Object;
        //   165: checkcast       [Ljava/lang/Object;
        //   168: astore          8
        //   170: aload           8
        //   172: lload_1        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            268
        //   178: iload           4
        //   180: ifeq            268
        //   183: arraylength    
        //   184: iconst_2       
        //   185: if_icmpge       253
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: new             Ljava/lang/IllegalArgumentException;
        //   198: dup            
        //   199: new             Ljava/lang/StringBuffer;
        //   202: dup            
        //   203: invokespecial   java/lang/StringBuffer.<init>:()V
        //   206: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   209: bipush          13
        //   211: aaload         
        //   212: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   215: iload           6
        //   217: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   220: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   223: iconst_2       
        //   224: aaload         
        //   225: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   228: aload           7
        //   230: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   233: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   236: bipush          8
        //   238: aaload         
        //   239: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   242: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   245: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   248: athrow         
        //   249: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: aload           5
        //   255: aload           8
        //   257: iconst_0       
        //   258: aaload         
        //   259: aload           8
        //   261: iconst_1       
        //   262: aaload         
        //   263: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   268: pop            
        //   269: iload           4
        //   271: lload_1        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: ifle            343
        //   277: ifne            338
        //   280: new             Ljava/lang/IllegalArgumentException;
        //   283: dup            
        //   284: new             Ljava/lang/StringBuffer;
        //   287: dup            
        //   288: invokespecial   java/lang/StringBuffer.<init>:()V
        //   291: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   294: bipush          14
        //   296: aaload         
        //   297: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   300: iload           6
        //   302: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   305: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   308: iconst_1       
        //   309: aaload         
        //   310: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   313: aload           7
        //   315: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   318: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   321: bipush          9
        //   323: aaload         
        //   324: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   327: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   330: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   333: athrow         
        //   334: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: iinc            6, 1
        //   341: iload           4
        //   343: ifne            60
        //   346: aload           5
        //   348: lload_1        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: ifle            71
        //   354: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     36     36     40     Ljava/lang/IllegalArgumentException;
        //  73     86     89     93     Ljava/lang/IllegalArgumentException;
        //  100    140    143    147    Ljava/lang/IllegalArgumentException;
        //  133    150    153    157    Ljava/lang/IllegalArgumentException;
        //  170    188    191    195    Ljava/lang/IllegalArgumentException;
        //  183    249    249    253    Ljava/lang/IllegalArgumentException;
        //  268    334    334    338    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0133:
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
    
    public static Object[] Vulcan_a(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        Label_0046: {
            Object[] array3;
            try {
                final Object[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static long[] Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final long[] array2 = (long[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        Label_0046: {
            long[] array3;
            try {
                final long[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static int[] Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] array2 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        Label_0046: {
            int[] array3;
            try {
                final int[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static short[] Vulcan_M(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        Label_0046: {
            short[] array3;
            try {
                final short[] array4;
                array3 = (array4 = array2);
                if (vulcan_P) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static char[] Vulcan_p(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        Label_0046: {
            char[] array3;
            try {
                final char[] array4;
                array3 = (array4 = array2);
                if (vulcan_P) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static byte[] Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        Label_0046: {
            byte[] array3;
            try {
                final byte[] array4;
                array3 = (array4 = array2);
                if (vulcan_P) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static double[] Vulcan_k(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        Label_0046: {
            double[] array3;
            try {
                final double[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static float[] Vulcan_L(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        Label_0046: {
            float[] array3;
            try {
                final float[] array4;
                array3 = (array4 = array2);
                if (vulcan_P) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static boolean[] Vulcan_H(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        Label_0046: {
            boolean[] array3;
            try {
                final boolean[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return array4;
                }
                if (array3 == null) {
                    break Label_0046;
                }
                return array2.clone();
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return array2.clone();
    }
    
    public static Object[] Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_m:[Ljava/lang/Object;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static String[] Vulcan_n(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static long[] Vulcan_c(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [J
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_P:[J
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static int[] Vulcan_x(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_u:[I
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static short[] Vulcan_K(final Object[] p0) {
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
        //    14: checkcast       [S
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_B:[S
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static char[] Vulcan_x(final Object[] p0) {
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
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_o:[C
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static byte[] Vulcan_f(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [B
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_p:[B
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static double[] Vulcan_H(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_V:[D
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static float[] Vulcan_y(final Object[] p0) {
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
        //    14: checkcast       [F
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_M:[F
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static boolean[] Vulcan_P(final Object[] p0) {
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
        //    14: checkcast       [Z
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_Y:[Z
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Long[] Vulcan_d(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Long;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_U:[Ljava/lang/Long;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Integer[] Vulcan_U(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Integer;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_t:[Ljava/lang/Integer;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Short[] Vulcan_z(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Short;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_W:[Ljava/lang/Short;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_1        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Character[] Vulcan_v(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Character;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_K:[Ljava/lang/Character;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Byte[] Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Byte;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_N:[Ljava/lang/Byte;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Double[] Vulcan_i(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Double;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_A:[Ljava/lang/Double;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Float[] Vulcan_E(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Float;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifeq            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_n:[Ljava/lang/Float;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Boolean[] Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Boolean;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            80
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: iload           4
        //    49: ifne            82
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: arraylength    
        //    60: ifne            81
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_I:[Ljava/lang/Boolean;
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: areturn        
        //    81: aload_3        
        //    82: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     52     55     59     Ljava/lang/IllegalArgumentException;
        //  46     63     66     70     Ljava/lang/IllegalArgumentException;
        //  59     73     76     80     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static Object[] Vulcan_I(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        int intValue = (int)array[1];
        final long longValue = (long)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0122: {
            int n4 = 0;
            int length = 0;
            Label_0121: {
                Label_0118: {
                    Label_0090: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0089: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_P);
                                if (n2 <= 0L) {
                                    break Label_0090;
                                }
                                if (n6 != 0) {
                                    break Label_0090;
                                }
                                if (n3 >= 0) {
                                    break Label_0089;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 <= 0L) {
                                break Label_0122;
                            }
                            length = array2.length;
                            if (vulcan_P != 0) {
                                break Label_0121;
                            }
                            if (n3 <= n6) {
                                break Label_0118;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int length2 = n5;
        final Class<?> componentType = array2.getClass().getComponentType();
        try {
            if (length2 <= 0) {
                return (Object[])Array.newInstance(componentType, 0);
            }
        }
        catch (final IllegalArgumentException ex4) {
            throw a(ex4);
        }
        final Object[] array3 = (Object[])Array.newInstance(componentType, length2);
        System.arraycopy(array2, intValue, array3, 0, length2);
        return array3;
    }
    
    public static long[] Vulcan__(final Object[] array) {
        final long[] array2 = (long[])array[0];
        int intValue = (int)array[1];
        int n = (int)array[2];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[3];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0122: {
            int n4 = 0;
            int length = 0;
            Label_0121: {
                Label_0117: {
                    Label_0090: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0088: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0090;
                                }
                                if (n6 == 0) {
                                    break Label_0090;
                                }
                                if (n3 >= 0) {
                                    break Label_0088;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 < 0L) {
                                break Label_0122;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0121;
                            }
                            if (n3 <= n6) {
                                break Label_0117;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0151: {
            Label_0141: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0151;
                    }
                    if (n10 <= 0) {
                        break Label_0141;
                    }
                    break Label_0141;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_P;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final long[] array3 = new long[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static int[] Vulcan_w(final Object[] array) {
        final int[] array2 = (int[])array[0];
        int intValue = (int)array[1];
        int n = (int)array[2];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[3];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0119: {
            int n4 = 0;
            int length = 0;
            Label_0118: {
                Label_0116: {
                    Label_0089: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0088: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0089;
                                }
                                if (n6 == 0) {
                                    break Label_0089;
                                }
                                if (n3 >= 0) {
                                    break Label_0088;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 <= 0L) {
                                break Label_0119;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0118;
                            }
                            if (n3 <= n6) {
                                break Label_0116;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0148: {
            Label_0138: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0148;
                    }
                    if (n10 <= 0) {
                        break Label_0138;
                    }
                    break Label_0138;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_u;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final int[] array3 = new int[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static short[] Vulcan_I(final Object[] array) {
        final short[] array2 = (short[])array[0];
        int intValue = (int)array[1];
        final long longValue = (long)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0118: {
            int n4 = 0;
            int length = 0;
            Label_0117: {
                Label_0114: {
                    Label_0087: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0085: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_P);
                                if (n2 <= 0L) {
                                    break Label_0087;
                                }
                                if (n6 != 0) {
                                    break Label_0087;
                                }
                                if (n3 >= 0) {
                                    break Label_0085;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 <= 0L) {
                                break Label_0118;
                            }
                            length = array2.length;
                            if (vulcan_P != 0) {
                                break Label_0117;
                            }
                            if (n3 <= n6) {
                                break Label_0114;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0147: {
            Label_0137: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_P != 0) {
                        break Label_0147;
                    }
                    if (n10 <= 0) {
                        break Label_0137;
                    }
                    break Label_0137;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_B;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final short[] array3 = new short[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static char[] Vulcan_F(final Object[] array) {
        final char[] array2 = (char[])array[0];
        int intValue = (int)array[1];
        final long longValue = (long)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0119: {
            int n4 = 0;
            int length = 0;
            Label_0118: {
                Label_0116: {
                    Label_0089: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0088: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0089;
                                }
                                if (n6 == 0) {
                                    break Label_0089;
                                }
                                if (n3 >= 0) {
                                    break Label_0088;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 < 0L) {
                                break Label_0119;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0118;
                            }
                            if (n3 <= n6) {
                                break Label_0116;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0148: {
            Label_0138: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0148;
                    }
                    if (n10 <= 0) {
                        break Label_0138;
                    }
                    break Label_0138;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_o;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final char[] array3 = new char[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static byte[] Vulcan_v(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        int intValue = (int)array[1];
        int n = (int)array[2];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[3];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0119: {
            int n4 = 0;
            int length = 0;
            Label_0118: {
                Label_0116: {
                    Label_0089: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0088: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0089;
                                }
                                if (n6 == 0) {
                                    break Label_0089;
                                }
                                if (n3 >= 0) {
                                    break Label_0088;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 < 0L) {
                                break Label_0119;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0118;
                            }
                            if (n3 <= n6) {
                                break Label_0116;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0148: {
            Label_0138: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0148;
                    }
                    if (n10 <= 0) {
                        break Label_0138;
                    }
                    break Label_0138;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_p;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final byte[] array3 = new byte[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static double[] Vulcan_S(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long longValue = (long)array[1];
        int intValue = (int)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0122: {
            int n4 = 0;
            int length = 0;
            Label_0121: {
                Label_0118: {
                    Label_0090: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0089: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0090;
                                }
                                if (n6 == 0) {
                                    break Label_0090;
                                }
                                if (n3 >= 0) {
                                    break Label_0089;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 < 0L) {
                                break Label_0122;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0121;
                            }
                            if (n3 <= n6) {
                                break Label_0118;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0151: {
            Label_0141: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0151;
                    }
                    if (n10 <= 0) {
                        break Label_0141;
                    }
                    break Label_0141;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_V;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final double[] array3 = new double[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static float[] Vulcan_T(final Object[] array) {
        final float[] array2 = (float[])array[0];
        int intValue = (int)array[1];
        final long longValue = (long)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0119: {
            int n4 = 0;
            int length = 0;
            Label_0118: {
                Label_0116: {
                    Label_0089: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0088: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0089;
                                }
                                if (n6 == 0) {
                                    break Label_0089;
                                }
                                if (n3 >= 0) {
                                    break Label_0088;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 <= 0L) {
                                break Label_0119;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0118;
                            }
                            if (n3 <= n6) {
                                break Label_0116;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0148: {
            Label_0138: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0148;
                    }
                    if (n10 <= 0) {
                        break Label_0138;
                    }
                    break Label_0138;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_M;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final float[] array3 = new float[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static boolean[] Vulcan__(final Object[] array) {
        final boolean[] array2 = (boolean[])array[0];
        final long longValue = (long)array[1];
        int intValue = (int)array[2];
        int n = (int)array[3];
        final long n2 = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n5 = 0;
        Label_0118: {
            int n4 = 0;
            int length = 0;
            Label_0117: {
                Label_0115: {
                    Label_0087: {
                        int n3 = 0;
                        int n6 = 0;
                        Label_0086: {
                            try {
                                n3 = (n4 = (n5 = intValue));
                                final int n7;
                                n6 = (n7 = vulcan_t);
                                if (n2 <= 0L) {
                                    break Label_0087;
                                }
                                if (n6 == 0) {
                                    break Label_0087;
                                }
                                if (n3 >= 0) {
                                    break Label_0086;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                            intValue = 0;
                        }
                        final int n8;
                        n4 = (n8 = (n5 = n));
                        try {
                            if (n2 <= 0L) {
                                break Label_0118;
                            }
                            length = array2.length;
                            if (vulcan_t == 0) {
                                break Label_0117;
                            }
                            if (n3 <= n6) {
                                break Label_0115;
                            }
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    n = array2.length;
                }
                n4 = n;
            }
            n5 = n4 - length;
        }
        final int n9 = n5;
        int n11 = 0;
        Label_0147: {
            Label_0137: {
                int n10;
                try {
                    n10 = (n11 = n9);
                    if (vulcan_t == 0) {
                        break Label_0147;
                    }
                    if (n10 <= 0) {
                        break Label_0137;
                    }
                    break Label_0137;
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
                try {
                    if (n10 <= 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_Y;
                    }
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            n11 = n9;
        }
        final boolean[] array3 = new boolean[n11];
        System.arraycopy(array2, intValue, array3, 0, n9);
        return array3;
    }
    
    public static boolean Vulcan_a(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/Object;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    35: istore          5
        //    37: aload_1        
        //    38: iload           5
        //    40: ifeq            107
        //    43: ifnonnull       106
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_2        
        //    54: iload           5
        //    56: lload_3        
        //    57: lconst_0       
        //    58: lcmp           
        //    59: ifle            109
        //    62: ifeq            107
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: ifnull          106
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: aload_2        
        //    83: arraylength    
        //    84: iload           5
        //    86: ifeq            252
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: ifgt            244
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_2        
        //   107: iload           5
        //   109: ifeq            176
        //   112: ifnonnull       175
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_1        
        //   123: iload           5
        //   125: lload_3        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            178
        //   131: ifeq            176
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: ifnull          175
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: arraylength    
        //   153: iload           5
        //   155: ifeq            252
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: ifgt            244
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_1        
        //   176: iload           5
        //   178: lload_3        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            206
        //   184: ifeq            198
        //   187: ifnull          253
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload_2        
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            220
        //   204: iload           5
        //   206: ifeq            220
        //   209: ifnull          253
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_1        
        //   220: arraylength    
        //   221: iload           5
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            234
        //   229: ifeq            254
        //   232: aload_2        
        //   233: arraylength    
        //   234: if_icmpeq       253
        //   237: goto            244
        //   240: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: iconst_0       
        //   245: goto            252
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: ireturn        
        //   253: iconst_1       
        //   254: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  37     46     49     53     Ljava/lang/IllegalArgumentException;
        //  43     65     68     72     Ljava/lang/IllegalArgumentException;
        //  53     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  82     99     102    106    Ljava/lang/IllegalArgumentException;
        //  107    115    118    122    Ljava/lang/IllegalArgumentException;
        //  112    134    137    141    Ljava/lang/IllegalArgumentException;
        //  122    144    147    151    Ljava/lang/IllegalArgumentException;
        //  141    158    161    165    Ljava/lang/IllegalArgumentException;
        //  151    168    171    175    Ljava/lang/IllegalArgumentException;
        //  176    190    193    197    Ljava/lang/IllegalArgumentException;
        //  198    212    215    219    Ljava/lang/IllegalArgumentException;
        //  220    237    240    244    Ljava/lang/IllegalArgumentException;
        //  232    245    248    252    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public static boolean Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [J
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [J
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    36: istore          5
        //    38: aload_1        
        //    39: iload           5
        //    41: ifeq            111
        //    44: ifnonnull       109
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload           4
        //    56: iload           5
        //    58: lload_2        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: iflt            113
        //    64: ifeq            111
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          109
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: arraylength    
        //    87: iload           5
        //    89: ifeq            258
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: ifgt            250
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           4
        //   111: iload           5
        //   113: ifeq            180
        //   116: ifnonnull       179
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_1        
        //   127: iload           5
        //   129: lload_2        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            182
        //   135: ifeq            180
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifnull          179
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_1        
        //   156: arraylength    
        //   157: iload           5
        //   159: ifeq            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_1        
        //   180: iload           5
        //   182: lload_2        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            211
        //   188: ifeq            203
        //   191: ifnull          259
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: aload           4
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            225
        //   209: iload           5
        //   211: ifeq            225
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_1        
        //   225: arraylength    
        //   226: iload           5
        //   228: lload_2        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: iflt            240
        //   234: ifeq            260
        //   237: aload           4
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     47     50     54     Ljava/lang/IllegalArgumentException;
        //  44     67     70     74     Ljava/lang/IllegalArgumentException;
        //  54     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     92     95     99     Ljava/lang/IllegalArgumentException;
        //  84     102    105    109    Ljava/lang/IllegalArgumentException;
        //  111    119    122    126    Ljava/lang/IllegalArgumentException;
        //  116    138    141    145    Ljava/lang/IllegalArgumentException;
        //  126    148    151    155    Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  155    172    175    179    Ljava/lang/IllegalArgumentException;
        //  180    194    197    201    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  225    243    246    250    Ljava/lang/IllegalArgumentException;
        //  237    251    254    258    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_g(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [I
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifne            109
        //    45: ifnonnull       108
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_3        
        //    56: iload           5
        //    58: lload_1        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            111
        //    64: ifne            109
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          108
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_3        
        //    85: arraylength    
        //    86: iload           5
        //    88: ifne            258
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: ifgt            250
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_3        
        //   109: iload           5
        //   111: ifne            181
        //   114: ifnonnull       179
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload           4
        //   126: iload           5
        //   128: lload_1        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            183
        //   134: ifne            181
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnull          179
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload           4
        //   156: arraylength    
        //   157: iload           5
        //   159: ifne            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload           4
        //   181: iload           5
        //   183: lload_1        
        //   184: lconst_0       
        //   185: lcmp           
        //   186: iflt            211
        //   189: ifne            203
        //   192: ifnull          259
        //   195: goto            202
        //   198: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: aload_3        
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            226
        //   209: iload           5
        //   211: ifne            226
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload           4
        //   226: arraylength    
        //   227: iload           5
        //   229: lload_1        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            240
        //   235: ifne            260
        //   238: aload_3        
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     48     51     55     Ljava/lang/IllegalArgumentException;
        //  45     67     70     74     Ljava/lang/IllegalArgumentException;
        //  55     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     91     94     98     Ljava/lang/IllegalArgumentException;
        //  84     101    104    108    Ljava/lang/IllegalArgumentException;
        //  109    117    120    124    Ljava/lang/IllegalArgumentException;
        //  114    137    140    144    Ljava/lang/IllegalArgumentException;
        //  124    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    162    165    169    Ljava/lang/IllegalArgumentException;
        //  154    172    175    179    Ljava/lang/IllegalArgumentException;
        //  181    195    198    202    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  226    243    246    250    Ljava/lang/IllegalArgumentException;
        //  238    251    254    258    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public static boolean Vulcan_P(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [S
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       [S
        //    15: astore_1       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifeq            109
        //    45: ifnonnull       108
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_1        
        //    56: iload           5
        //    58: lload_2        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: iflt            111
        //    64: ifeq            109
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          108
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_1        
        //    85: arraylength    
        //    86: iload           5
        //    88: ifeq            258
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: ifgt            250
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_1        
        //   109: iload           5
        //   111: ifeq            181
        //   114: ifnonnull       179
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload           4
        //   126: iload           5
        //   128: lload_2        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            183
        //   134: ifeq            181
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnull          179
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload           4
        //   156: arraylength    
        //   157: iload           5
        //   159: ifeq            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload           4
        //   181: iload           5
        //   183: lload_2        
        //   184: lconst_0       
        //   185: lcmp           
        //   186: ifle            211
        //   189: ifeq            203
        //   192: ifnull          259
        //   195: goto            202
        //   198: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: aload_1        
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            226
        //   209: iload           5
        //   211: ifeq            226
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload           4
        //   226: arraylength    
        //   227: iload           5
        //   229: lload_2        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            240
        //   235: ifeq            260
        //   238: aload_1        
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     48     51     55     Ljava/lang/IllegalArgumentException;
        //  45     67     70     74     Ljava/lang/IllegalArgumentException;
        //  55     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     91     94     98     Ljava/lang/IllegalArgumentException;
        //  84     101    104    108    Ljava/lang/IllegalArgumentException;
        //  109    117    120    124    Ljava/lang/IllegalArgumentException;
        //  114    137    140    144    Ljava/lang/IllegalArgumentException;
        //  124    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    162    165    169    Ljava/lang/IllegalArgumentException;
        //  154    172    175    179    Ljava/lang/IllegalArgumentException;
        //  181    195    198    202    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  226    243    246    250    Ljava/lang/IllegalArgumentException;
        //  238    251    254    258    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public static boolean Vulcan_j(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [C
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    35: istore          5
        //    37: aload_2        
        //    38: iload           5
        //    40: ifne            107
        //    43: ifnonnull       106
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_1        
        //    54: iload           5
        //    56: lload_3        
        //    57: lconst_0       
        //    58: lcmp           
        //    59: ifle            109
        //    62: ifne            107
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: ifnull          106
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: aload_1        
        //    83: arraylength    
        //    84: iload           5
        //    86: ifne            252
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: ifgt            244
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_1        
        //   107: iload           5
        //   109: ifne            176
        //   112: ifnonnull       175
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_2        
        //   123: iload           5
        //   125: lload_3        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            178
        //   131: ifne            176
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: ifnull          175
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_2        
        //   152: arraylength    
        //   153: iload           5
        //   155: ifne            252
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: ifgt            244
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_2        
        //   176: iload           5
        //   178: lload_3        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            206
        //   184: ifne            198
        //   187: ifnull          253
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload_1        
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            220
        //   204: iload           5
        //   206: ifne            220
        //   209: ifnull          253
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_2        
        //   220: arraylength    
        //   221: iload           5
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            234
        //   229: ifne            254
        //   232: aload_1        
        //   233: arraylength    
        //   234: if_icmpeq       253
        //   237: goto            244
        //   240: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: iconst_0       
        //   245: goto            252
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: ireturn        
        //   253: iconst_1       
        //   254: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  37     46     49     53     Ljava/lang/IllegalArgumentException;
        //  43     65     68     72     Ljava/lang/IllegalArgumentException;
        //  53     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  82     99     102    106    Ljava/lang/IllegalArgumentException;
        //  107    115    118    122    Ljava/lang/IllegalArgumentException;
        //  112    134    137    141    Ljava/lang/IllegalArgumentException;
        //  122    144    147    151    Ljava/lang/IllegalArgumentException;
        //  141    158    161    165    Ljava/lang/IllegalArgumentException;
        //  151    168    171    175    Ljava/lang/IllegalArgumentException;
        //  176    190    193    197    Ljava/lang/IllegalArgumentException;
        //  198    212    215    219    Ljava/lang/IllegalArgumentException;
        //  220    237    240    244    Ljava/lang/IllegalArgumentException;
        //  232    245    248    252    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public static boolean Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [B
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [B
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_1       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    36: istore          5
        //    38: aload_3        
        //    39: iload           5
        //    41: ifeq            111
        //    44: ifnonnull       109
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload           4
        //    56: iload           5
        //    58: lload_1        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: iflt            113
        //    64: ifeq            111
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          109
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: arraylength    
        //    87: iload           5
        //    89: ifeq            258
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: ifgt            250
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           4
        //   111: iload           5
        //   113: ifeq            180
        //   116: ifnonnull       179
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_3        
        //   127: iload           5
        //   129: lload_1        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            182
        //   135: ifeq            180
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifnull          179
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_3        
        //   156: arraylength    
        //   157: iload           5
        //   159: ifeq            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_3        
        //   180: iload           5
        //   182: lload_1        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: iflt            211
        //   188: ifeq            203
        //   191: ifnull          259
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: aload           4
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            225
        //   209: iload           5
        //   211: ifeq            225
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_3        
        //   225: arraylength    
        //   226: iload           5
        //   228: lload_1        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: ifle            240
        //   234: ifeq            260
        //   237: aload           4
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     47     50     54     Ljava/lang/IllegalArgumentException;
        //  44     67     70     74     Ljava/lang/IllegalArgumentException;
        //  54     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     92     95     99     Ljava/lang/IllegalArgumentException;
        //  84     102    105    109    Ljava/lang/IllegalArgumentException;
        //  111    119    122    126    Ljava/lang/IllegalArgumentException;
        //  116    138    141    145    Ljava/lang/IllegalArgumentException;
        //  126    148    151    155    Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  155    172    175    179    Ljava/lang/IllegalArgumentException;
        //  180    194    197    201    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  225    243    246    250    Ljava/lang/IllegalArgumentException;
        //  237    251    254    258    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [D
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    36: istore          5
        //    38: aload_1        
        //    39: iload           5
        //    41: ifne            111
        //    44: ifnonnull       109
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload           4
        //    56: iload           5
        //    58: lload_2        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            113
        //    64: ifne            111
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          109
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: arraylength    
        //    87: iload           5
        //    89: ifne            258
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: ifgt            250
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           4
        //   111: iload           5
        //   113: ifne            180
        //   116: ifnonnull       179
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_1        
        //   127: iload           5
        //   129: lload_2        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            182
        //   135: ifne            180
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifnull          179
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_1        
        //   156: arraylength    
        //   157: iload           5
        //   159: ifne            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_1        
        //   180: iload           5
        //   182: lload_2        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: iflt            211
        //   188: ifne            203
        //   191: ifnull          259
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: aload           4
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            225
        //   209: iload           5
        //   211: ifne            225
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_1        
        //   225: arraylength    
        //   226: iload           5
        //   228: lload_2        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: ifle            240
        //   234: ifne            260
        //   237: aload           4
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     47     50     54     Ljava/lang/IllegalArgumentException;
        //  44     67     70     74     Ljava/lang/IllegalArgumentException;
        //  54     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     92     95     99     Ljava/lang/IllegalArgumentException;
        //  84     102    105    109    Ljava/lang/IllegalArgumentException;
        //  111    119    122    126    Ljava/lang/IllegalArgumentException;
        //  116    138    141    145    Ljava/lang/IllegalArgumentException;
        //  126    148    151    155    Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  155    172    175    179    Ljava/lang/IllegalArgumentException;
        //  180    194    197    201    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  225    243    246    250    Ljava/lang/IllegalArgumentException;
        //  237    251    254    258    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_Y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [F
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [F
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    36: istore          5
        //    38: aload_3        
        //    39: iload           5
        //    41: ifne            111
        //    44: ifnonnull       109
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload           4
        //    56: iload           5
        //    58: lload_1        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            113
        //    64: ifne            111
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ifnull          109
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: arraylength    
        //    87: iload           5
        //    89: ifne            258
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: ifgt            250
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           4
        //   111: iload           5
        //   113: ifne            180
        //   116: ifnonnull       179
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_3        
        //   127: iload           5
        //   129: lload_1        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            182
        //   135: ifne            180
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifnull          179
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_3        
        //   156: arraylength    
        //   157: iload           5
        //   159: ifne            258
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: ifgt            250
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_3        
        //   180: iload           5
        //   182: lload_1        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            211
        //   188: ifne            203
        //   191: ifnull          259
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: aload           4
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            225
        //   209: iload           5
        //   211: ifne            225
        //   214: ifnull          259
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_3        
        //   225: arraylength    
        //   226: iload           5
        //   228: lload_1        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: ifle            240
        //   234: ifne            260
        //   237: aload           4
        //   239: arraylength    
        //   240: if_icmpeq       259
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ireturn        
        //   259: iconst_1       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     47     50     54     Ljava/lang/IllegalArgumentException;
        //  44     67     70     74     Ljava/lang/IllegalArgumentException;
        //  54     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     92     95     99     Ljava/lang/IllegalArgumentException;
        //  84     102    105    109    Ljava/lang/IllegalArgumentException;
        //  111    119    122    126    Ljava/lang/IllegalArgumentException;
        //  116    138    141    145    Ljava/lang/IllegalArgumentException;
        //  126    148    151    155    Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  155    172    175    179    Ljava/lang/IllegalArgumentException;
        //  180    194    197    201    Ljava/lang/IllegalArgumentException;
        //  203    217    220    224    Ljava/lang/IllegalArgumentException;
        //  225    243    246    250    Ljava/lang/IllegalArgumentException;
        //  237    251    254    258    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Z
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [Z
        //    24: astore_2       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    35: istore          5
        //    37: aload_1        
        //    38: iload           5
        //    40: ifeq            107
        //    43: ifnonnull       106
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_2        
        //    54: iload           5
        //    56: lload_3        
        //    57: lconst_0       
        //    58: lcmp           
        //    59: ifle            109
        //    62: ifeq            107
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: ifnull          106
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: aload_2        
        //    83: arraylength    
        //    84: iload           5
        //    86: ifeq            252
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: ifgt            244
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_2        
        //   107: iload           5
        //   109: ifeq            176
        //   112: ifnonnull       175
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_1        
        //   123: iload           5
        //   125: lload_3        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            178
        //   131: ifeq            176
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: ifnull          175
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: arraylength    
        //   153: iload           5
        //   155: ifeq            252
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: ifgt            244
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_1        
        //   176: iload           5
        //   178: lload_3        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: iflt            206
        //   184: ifeq            198
        //   187: ifnull          253
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload_2        
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            220
        //   204: iload           5
        //   206: ifeq            220
        //   209: ifnull          253
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_1        
        //   220: arraylength    
        //   221: iload           5
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            234
        //   229: ifeq            254
        //   232: aload_2        
        //   233: arraylength    
        //   234: if_icmpeq       253
        //   237: goto            244
        //   240: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: iconst_0       
        //   245: goto            252
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: ireturn        
        //   253: iconst_1       
        //   254: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  37     46     49     53     Ljava/lang/IllegalArgumentException;
        //  43     65     68     72     Ljava/lang/IllegalArgumentException;
        //  53     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     89     92     96     Ljava/lang/IllegalArgumentException;
        //  82     99     102    106    Ljava/lang/IllegalArgumentException;
        //  107    115    118    122    Ljava/lang/IllegalArgumentException;
        //  112    134    137    141    Ljava/lang/IllegalArgumentException;
        //  122    144    147    151    Ljava/lang/IllegalArgumentException;
        //  141    158    161    165    Ljava/lang/IllegalArgumentException;
        //  151    168    171    175    Ljava/lang/IllegalArgumentException;
        //  176    190    193    197    Ljava/lang/IllegalArgumentException;
        //  198    212    215    219    Ljava/lang/IllegalArgumentException;
        //  220    237    240    244    Ljava/lang/IllegalArgumentException;
        //  232    245    248    252    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public static int Vulcan_l(final Object[] array) {
        final Object o = array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        Label_0052: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return Array.getLength(o3);
                }
                if (o2 == null) {
                    return 0;
                }
                break Label_0052;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return 0;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return Array.getLength(o3);
    }
    
    public static boolean Vulcan_S(final Object[] array) {
        final Object o = array[0];
        final Object o2 = array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final boolean vulcan_t = Vulcan_t();
        Label_0071: {
            Object o4 = null;
            Label_0056: {
                try {
                    final Object o5;
                    final Object o3 = o4 = (o5 = o);
                    if (!vulcan_t) {
                        break Label_0056;
                    }
                    if (o3 == null) {
                        break Label_0071;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                Object o5 = o4 = o2;
                try {
                    if (!vulcan_t) {
                        return o5.getClass().getName().equals(o2.getClass().getName());
                    }
                    if (o4 == null) {
                        break Label_0071;
                    }
                    break Label_0071;
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (o4 == null) {
                    throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_B.b[4]);
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        Object o5 = o;
        return o5.getClass().getName().equals(o2.getClass().getName());
    }
    
    public static void Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final Object o = array2[i];
            array2[i] = array2[n2];
            array2[n2] = o;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static void Vulcan_l(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final long n3 = array2[i];
            array2[i] = array2[n2];
            array2[n2] = n3;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] array2 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final int n3 = array2[i];
            array2[i] = array2[n2];
            array2[n2] = n3;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static void Vulcan_E(final Object[] array) {
        final short[] array2 = (short[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final short n3 = array2[i];
            array2[i] = array2[n2];
            array2[n2] = n3;
            --i;
            ++n2;
            if (vulcan_P) {
                break;
            }
        }
    }
    
    public static void Vulcan_Y(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final char c = array2[i];
            array2[i] = array2[n2];
            array2[n2] = c;
            --i;
            ++n2;
            if (vulcan_P) {
                break;
            }
        }
    }
    
    public static void Vulcan_u(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final byte[] array2 = (byte[])array[2];
        final long n = ((long)intValue << 32 | (long)intValue2 << 48 >>> 32 | (long)(int)array[3] << 48 >>> 48) ^ ac.vulcan.anticheat.Vulcan_B.a;
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final byte b = array2[i];
            array2[i] = array2[n2];
            array2[n2] = b;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static void Vulcan_e(final Object[] array) {
        final long longValue = (long)array[0];
        final double[] array2 = (double[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final double n3 = array2[i];
            array2[i] = array2[n2];
            array2[n2] = n3;
            --i;
            ++n2;
            if (vulcan_P) {
                break;
            }
        }
    }
    
    public static void Vulcan_T(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final float n3 = array2[i];
            array2[i] = array2[n2];
            array2[n2] = n3;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static void Vulcan_w(final Object[] array) {
        final boolean[] array2 = (boolean[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        try {
            if (array2 == null) {
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int n2 = 0;
        int i = array2.length - 1;
        while (i > n2) {
            final boolean b = array2[i];
            array2[i] = array2[n2];
            array2[n2] = b;
            --i;
            ++n2;
            if (!vulcan_t) {
                break;
            }
        }
    }
    
    public static int Vulcan_R(final Object[] array) {
        return Vulcan_t(new Object[] { array[0], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x1B38C35A45B7L), array[1], new Integer(0) });
    }
    
    public static int Vulcan_t(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Object;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore          4
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    47: istore          6
        //    49: aload           5
        //    51: ifnonnull       60
        //    54: iconst_m1      
        //    55: ireturn        
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    59: athrow         
        //    60: iload           4
        //    62: iload           6
        //    64: ifeq            78
        //    67: ifge            80
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: iconst_0       
        //    78: istore          4
        //    80: aload_3        
        //    81: ifnonnull       148
        //    84: iload           4
        //    86: istore          7
        //    88: iload           7
        //    90: aload           5
        //    92: arraylength    
        //    93: if_icmpge       131
        //    96: iload           6
        //    98: ifeq            247
        //   101: aload           5
        //   103: iload           7
        //   105: aaload         
        //   106: ifnonnull       123
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iload           7
        //   118: ireturn        
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: iinc            7, 1
        //   126: iload           6
        //   128: ifne            88
        //   131: iload           6
        //   133: lload_1        
        //   134: lconst_0       
        //   135: lcmp           
        //   136: iflt            98
        //   139: lload_1        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: iflt            160
        //   145: ifne            247
        //   148: aload           5
        //   150: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   153: invokevirtual   java/lang/Class.getComponentType:()Ljava/lang/Class;
        //   156: aload_3        
        //   157: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   160: iload           6
        //   162: ifeq            248
        //   165: goto            172
        //   168: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: ifeq            247
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           4
        //   184: istore          7
        //   186: iload           7
        //   188: aload           5
        //   190: arraylength    
        //   191: if_icmpge       247
        //   194: aload_3        
        //   195: aload           5
        //   197: iload           7
        //   199: aaload         
        //   200: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   203: iload           6
        //   205: lload_1        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: iflt            216
        //   211: ifeq            248
        //   214: iload           6
        //   216: ifeq            238
        //   219: goto            226
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: ifeq            239
        //   229: goto            236
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: iload           7
        //   238: ireturn        
        //   239: iinc            7, 1
        //   242: iload           6
        //   244: ifne            186
        //   247: iconst_m1      
        //   248: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  49     56     56     60     Ljava/lang/IllegalArgumentException;
        //  60     70     73     77     Ljava/lang/IllegalArgumentException;
        //  96     109    112    116    Ljava/lang/IllegalArgumentException;
        //  101    119    119    123    Ljava/lang/IllegalArgumentException;
        //  131    165    168    172    Ljava/lang/IllegalArgumentException;
        //  148    175    178    182    Ljava/lang/IllegalArgumentException;
        //  194    219    222    226    Ljava/lang/IllegalArgumentException;
        //  214    229    232    236    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0148:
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
    
    public static int Vulcan_j(final Object[] array) {
        return Vulcan_k(new Object[] { array[1], array[2], new Integer(Integer.MAX_VALUE), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x7C546843E055L) });
    }
    
    public static int Vulcan_k(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Object;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore_1       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Integer;
        //    22: invokevirtual   java/lang/Integer.intValue:()I
        //    25: istore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_2       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    47: istore          6
        //    49: aload           4
        //    51: ifnonnull       60
        //    54: iconst_m1      
        //    55: ireturn        
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    59: athrow         
        //    60: iload           5
        //    62: iload           6
        //    64: lload_2        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: iflt            100
        //    70: ifne            91
        //    73: ifge            89
        //    76: goto            83
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: iconst_m1      
        //    84: ireturn        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: iload           5
        //    91: lload_2        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: ifle            127
        //    97: aload           4
        //    99: arraylength    
        //   100: iload           6
        //   102: ifne            126
        //   105: if_icmplt       129
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload           4
        //   117: arraylength    
        //   118: iconst_1       
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: isub           
        //   127: istore          5
        //   129: aload_1        
        //   130: ifnonnull       194
        //   133: iload           5
        //   135: istore          7
        //   137: iload           7
        //   139: iflt            177
        //   142: iload           6
        //   144: ifne            290
        //   147: aload           4
        //   149: iload           7
        //   151: aaload         
        //   152: ifnonnull       169
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: iload           7
        //   164: ireturn        
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: iinc            7, -1
        //   172: iload           6
        //   174: ifeq            137
        //   177: iload           6
        //   179: lload_2        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: ifle            144
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: ifle            206
        //   191: ifeq            290
        //   194: aload           4
        //   196: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   199: invokevirtual   java/lang/Class.getComponentType:()Ljava/lang/Class;
        //   202: aload_1        
        //   203: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   206: iload           6
        //   208: ifne            291
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: ifeq            290
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: iload           5
        //   230: istore          7
        //   232: iload           7
        //   234: iflt            290
        //   237: aload_1        
        //   238: aload           4
        //   240: iload           7
        //   242: aaload         
        //   243: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   246: iload           6
        //   248: lload_2        
        //   249: lconst_0       
        //   250: lcmp           
        //   251: ifle            259
        //   254: ifne            291
        //   257: iload           6
        //   259: ifne            281
        //   262: goto            269
        //   265: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: ifeq            282
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: iload           7
        //   281: ireturn        
        //   282: iinc            7, -1
        //   285: iload           6
        //   287: ifeq            232
        //   290: iconst_m1      
        //   291: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  49     56     56     60     Ljava/lang/IllegalArgumentException;
        //  60     76     79     83     Ljava/lang/IllegalArgumentException;
        //  73     85     85     89     Ljava/lang/IllegalArgumentException;
        //  91     108    111    115    Ljava/lang/IllegalArgumentException;
        //  105    119    122    126    Ljava/lang/IllegalArgumentException;
        //  142    155    158    162    Ljava/lang/IllegalArgumentException;
        //  147    165    165    169    Ljava/lang/IllegalArgumentException;
        //  177    211    214    218    Ljava/lang/IllegalArgumentException;
        //  194    221    224    228    Ljava/lang/IllegalArgumentException;
        //  237    262    265    269    Ljava/lang/IllegalArgumentException;
        //  257    272    275    279    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final Object o = array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x6EB842E45D4BL;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_R = 0;
        Label_0098: {
            int n;
            try {
                n = (vulcan_R = Vulcan_R(new Object[] { array2, o, new Long(value) }));
                if (vulcan_P) {
                    return vulcan_R != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0098;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_R = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_R != 0;
        vulcan_R = 0;
        return vulcan_R != 0;
    }
    
    public static int Vulcan_i(final Object[] array) {
        return Vulcan_a(new Object[] { array[1], new Long((long)array[2]), new Integer(0), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x57A68A0EDBDEL) });
    }
    
    public static int Vulcan_a(final Object[] p0) {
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
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore          5
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore_1       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Long;
        //    36: invokevirtual   java/lang/Long.longValue:()J
        //    39: lstore_2       
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_2        
        //    45: lxor           
        //    46: lstore_2       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    50: istore          7
        //    52: aload           4
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload_1        
        //    64: iload           7
        //    66: ifeq            82
        //    69: ifge            81
        //    72: goto            79
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_0       
        //    80: istore_1       
        //    81: iload_1        
        //    82: istore          8
        //    84: iload           8
        //    86: aload           4
        //    88: arraylength    
        //    89: if_icmpge       144
        //    92: lload           5
        //    94: aload           4
        //    96: iload           8
        //    98: laload         
        //    99: lcmp           
        //   100: iload           7
        //   102: lload_2        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: ifle            113
        //   108: ifeq            151
        //   111: iload           7
        //   113: ifeq            135
        //   116: goto            123
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: ifne            136
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iload           8
        //   135: ireturn        
        //   136: iinc            8, 1
        //   139: iload           7
        //   141: ifne            84
        //   144: lload_2        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: ifle            92
        //   150: iconst_m1      
        //   151: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  52     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     72     75     79     Ljava/lang/IllegalArgumentException;
        //  92     116    119    123    Ljava/lang/IllegalArgumentException;
        //  111    126    129    133    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0113:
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
    
    public static int Vulcan__(final Object[] array) {
        return Vulcan_f(new Object[] { array[0], new Long((long)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x135DA14E5C50L), new Integer(Integer.MAX_VALUE) });
    }
    
    public static int Vulcan_f(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [J
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore          5
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_3        
        //    45: lxor           
        //    46: lstore_3       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    50: istore          7
        //    52: aload           6
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload           5
        //    65: iload           7
        //    67: lload_3        
        //    68: lconst_0       
        //    69: lcmp           
        //    70: ifle            96
        //    73: ifeq            94
        //    76: ifge            92
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: iconst_m1      
        //    87: ireturn        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: iload           5
        //    94: iload           7
        //    96: lload_3        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            108
        //   102: ifeq            127
        //   105: aload           6
        //   107: arraylength    
        //   108: if_icmplt       125
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload           6
        //   120: arraylength    
        //   121: iconst_1       
        //   122: isub           
        //   123: istore          5
        //   125: iload           5
        //   127: istore          8
        //   129: iload           8
        //   131: iflt            185
        //   134: lload_1        
        //   135: aload           6
        //   137: iload           8
        //   139: laload         
        //   140: lcmp           
        //   141: iload           7
        //   143: lload_3        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: iflt            154
        //   149: ifeq            192
        //   152: iload           7
        //   154: ifeq            176
        //   157: goto            164
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: ifne            177
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: iload           8
        //   176: ireturn        
        //   177: iinc            8, -1
        //   180: iload           7
        //   182: ifne            129
        //   185: lload_3        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: iflt            134
        //   191: iconst_m1      
        //   192: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  52     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     79     82     86     Ljava/lang/IllegalArgumentException;
        //  76     88     88     92     Ljava/lang/IllegalArgumentException;
        //  94     111    114    118    Ljava/lang/IllegalArgumentException;
        //  134    157    160    164    Ljava/lang/IllegalArgumentException;
        //  152    167    170    174    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0154:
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
    
    public static boolean Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final long[] array2 = (long[])array[1];
        final long longValue2 = (long)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x7424928721BEL;
        final boolean vulcan_t = Vulcan_t();
        int vulcan_i = 0;
        Label_0113: {
            int n;
            try {
                n = (vulcan_i = Vulcan_i(new Object[] { new Long(value), array2, new Long(longValue2) }));
                if (!vulcan_t) {
                    return vulcan_i != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0113;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_i = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_i != 0;
        vulcan_i = 0;
        return vulcan_i != 0;
    }
    
    public static int Vulcan_F(final Object[] array) {
        return Vulcan_p(new Object[] { array[0], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x61DA4E621CA2L), new Integer((int)array[2]), new Integer(0) });
    }
    
    public static int Vulcan_p(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          5
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore_1       
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_2        
        //    45: lxor           
        //    46: lstore_2       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    50: istore          6
        //    52: aload           4
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload_1        
        //    64: iload           6
        //    66: ifne            82
        //    69: ifge            81
        //    72: goto            79
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_0       
        //    80: istore_1       
        //    81: iload_1        
        //    82: istore          7
        //    84: iload           7
        //    86: aload           4
        //    88: arraylength    
        //    89: if_icmpge       156
        //    92: iload           5
        //    94: iload           6
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            107
        //   102: ifne            163
        //   105: iload           6
        //   107: ifne            147
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: lload_2        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            153
        //   123: aload           4
        //   125: iload           7
        //   127: iaload         
        //   128: if_icmpne       148
        //   131: goto            138
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: iload           7
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ireturn        
        //   148: iinc            7, 1
        //   151: iload           6
        //   153: ifeq            84
        //   156: lload_2        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: ifle            92
        //   162: iconst_m1      
        //   163: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  52     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     72     75     79     Ljava/lang/IllegalArgumentException;
        //  92     110    113    117    Ljava/lang/IllegalArgumentException;
        //  105    131    134    138    Ljava/lang/IllegalArgumentException;
        //  117    140    143    147    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0107:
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
    
    public static int Vulcan_V(final Object[] array) {
        return Vulcan_B(new Object[] { array[0], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x21451A112C0DL), new Integer(Integer.MAX_VALUE) });
    }
    
    public static int Vulcan_B(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    49: istore          6
        //    51: aload_2        
        //    52: ifnonnull       61
        //    55: iconst_m1      
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: iload_1        
        //    62: iload           6
        //    64: lload_3        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: ifle            92
        //    70: ifeq            90
        //    73: ifge            89
        //    76: goto            83
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: iconst_m1      
        //    84: ireturn        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: iload_1        
        //    90: iload           6
        //    92: lload_3        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: iflt            103
        //    98: ifeq            119
        //   101: aload_2        
        //   102: arraylength    
        //   103: if_icmplt       118
        //   106: goto            113
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload_2        
        //   114: arraylength    
        //   115: iconst_1       
        //   116: isub           
        //   117: istore_1       
        //   118: iload_1        
        //   119: istore          7
        //   121: iload           7
        //   123: iflt            189
        //   126: iload           5
        //   128: iload           6
        //   130: lload_3        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: ifle            141
        //   136: ifeq            196
        //   139: iload           6
        //   141: ifeq            180
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: lload_3        
        //   152: lconst_0       
        //   153: lcmp           
        //   154: iflt            186
        //   157: aload_2        
        //   158: iload           7
        //   160: iaload         
        //   161: if_icmpne       181
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iload           7
        //   173: goto            180
        //   176: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: ireturn        
        //   181: iinc            7, -1
        //   184: iload           6
        //   186: ifne            121
        //   189: lload_3        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            126
        //   195: iconst_m1      
        //   196: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  51     57     57     61     Ljava/lang/IllegalArgumentException;
        //  61     76     79     83     Ljava/lang/IllegalArgumentException;
        //  73     85     85     89     Ljava/lang/IllegalArgumentException;
        //  90     106    109    113    Ljava/lang/IllegalArgumentException;
        //  126    144    147    151    Ljava/lang/IllegalArgumentException;
        //  139    164    167    171    Ljava/lang/IllegalArgumentException;
        //  151    173    176    180    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0141:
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
    
    public static boolean Vulcan_f(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x2CC511C7C841L;
        final boolean vulcan_t = Vulcan_t();
        int vulcan_F = 0;
        Label_0111: {
            int n;
            try {
                n = (vulcan_F = Vulcan_F(new Object[] { array2, new Long(value), new Integer(intValue) }));
                if (!vulcan_t) {
                    return vulcan_F != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0111;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_F = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_F != 0;
        vulcan_F = 0;
        return vulcan_F != 0;
    }
    
    public static int Vulcan_z(final Object[] array) {
        return Vulcan_C(new Object[] { array[1], new Integer((int)array[2]), new Integer(0), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x5F8CF2D38503L) });
    }
    
    public static int Vulcan_C(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [S
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore_2       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Long;
        //    35: invokevirtual   java/lang/Long.longValue:()J
        //    38: lstore_3       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    49: istore          6
        //    51: aload           5
        //    53: ifnonnull       62
        //    56: iconst_m1      
        //    57: ireturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iload_2        
        //    63: iload           6
        //    65: ifne            81
        //    68: ifge            80
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: iconst_0       
        //    79: istore_2       
        //    80: iload_2        
        //    81: istore          7
        //    83: iload           7
        //    85: aload           5
        //    87: arraylength    
        //    88: if_icmpge       154
        //    91: iload_1        
        //    92: iload           6
        //    94: lload_3        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            105
        //   100: ifne            161
        //   103: iload           6
        //   105: ifne            145
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: iflt            151
        //   121: aload           5
        //   123: iload           7
        //   125: saload         
        //   126: if_icmpne       146
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iload           7
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ireturn        
        //   146: iinc            7, 1
        //   149: iload           6
        //   151: ifeq            83
        //   154: lload_3        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: iflt            91
        //   160: iconst_m1      
        //   161: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  51     58     58     62     Ljava/lang/IllegalArgumentException;
        //  62     71     74     78     Ljava/lang/IllegalArgumentException;
        //  91     108    111    115    Ljava/lang/IllegalArgumentException;
        //  103    129    132    136    Ljava/lang/IllegalArgumentException;
        //  115    138    141    145    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0105:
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
    
    public static int Vulcan_M(final Object[] array) {
        return Vulcan_d(new Object[] { array[1], new Integer((int)array[2]), new Integer(Integer.MAX_VALUE), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x134F010610A1L) });
    }
    
    public static int Vulcan_d(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [S
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore_2       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Long;
        //    35: invokevirtual   java/lang/Long.longValue:()J
        //    38: lstore_3       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    49: istore          6
        //    51: aload           5
        //    53: ifnonnull       62
        //    56: iconst_m1      
        //    57: ireturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iload_2        
        //    63: iload           6
        //    65: lload_3        
        //    66: lconst_0       
        //    67: lcmp           
        //    68: iflt            93
        //    71: ifne            91
        //    74: ifge            90
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: iconst_m1      
        //    85: ireturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: iload_2        
        //    91: iload           6
        //    93: lload_3        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifle            105
        //    99: ifne            122
        //   102: aload           5
        //   104: arraylength    
        //   105: if_icmplt       121
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload           5
        //   117: arraylength    
        //   118: iconst_1       
        //   119: isub           
        //   120: istore_2       
        //   121: iload_2        
        //   122: istore          7
        //   124: iload           7
        //   126: iflt            192
        //   129: iload_1        
        //   130: iload           6
        //   132: lload_3        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: iflt            143
        //   138: ifne            199
        //   141: iload           6
        //   143: ifne            183
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: lload_3        
        //   154: lconst_0       
        //   155: lcmp           
        //   156: iflt            189
        //   159: aload           5
        //   161: iload           7
        //   163: saload         
        //   164: if_icmpne       184
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: iload           7
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: ireturn        
        //   184: iinc            7, -1
        //   187: iload           6
        //   189: ifeq            124
        //   192: lload_3        
        //   193: lconst_0       
        //   194: lcmp           
        //   195: iflt            129
        //   198: iconst_m1      
        //   199: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  51     58     58     62     Ljava/lang/IllegalArgumentException;
        //  62     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     86     86     90     Ljava/lang/IllegalArgumentException;
        //  91     108    111    115    Ljava/lang/IllegalArgumentException;
        //  129    146    149    153    Ljava/lang/IllegalArgumentException;
        //  141    167    170    174    Ljava/lang/IllegalArgumentException;
        //  153    176    179    183    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0143:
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
    
    public static boolean Vulcan_o(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final int intValue = (int)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x246A50352CC8L;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_z = 0;
        Label_0109: {
            int n;
            try {
                n = (vulcan_z = Vulcan_z(new Object[] { new Long(value), array2, new Integer(intValue) }));
                if (vulcan_P) {
                    return vulcan_z != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0109;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_z = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_z != 0;
        vulcan_z = 0;
        return vulcan_z != 0;
    }
    
    public static int Vulcan_s(final Object[] array) {
        return Vulcan_Z(new Object[] { array[0], new Integer((int)array[1]), new Integer(0), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x33A499FB2917L) });
    }
    
    public static int Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [C
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          4
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Long;
        //    36: invokevirtual   java/lang/Long.longValue:()J
        //    39: lstore_2       
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_2        
        //    45: lxor           
        //    46: lstore_2       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    50: istore          6
        //    52: aload           5
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload           4
        //    65: iload           6
        //    67: ifne            85
        //    70: ifge            83
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iconst_0       
        //    81: istore          4
        //    83: iload           4
        //    85: istore          7
        //    87: iload           7
        //    89: aload           5
        //    91: arraylength    
        //    92: if_icmpge       158
        //    95: iload_1        
        //    96: iload           6
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            109
        //   104: ifne            165
        //   107: iload           6
        //   109: ifne            149
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            155
        //   125: aload           5
        //   127: iload           7
        //   129: caload         
        //   130: if_icmpne       150
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: iload           7
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: ireturn        
        //   150: iinc            7, 1
        //   153: iload           6
        //   155: ifeq            87
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: ifle            95
        //   164: iconst_m1      
        //   165: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  52     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     73     76     80     Ljava/lang/IllegalArgumentException;
        //  95     112    115    119    Ljava/lang/IllegalArgumentException;
        //  107    133    136    140    Ljava/lang/IllegalArgumentException;
        //  119    142    145    149    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0109:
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
    
    public static int Vulcan_y(final Object[] array) {
        return Vulcan_q(new Object[] { array[0], new Integer((int)array[2]), new Integer(Integer.MAX_VALUE), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0xE19BFFE75A0L) });
    }
    
    public static int Vulcan_q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [C
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_3       
        //    28: dup            
        //    29: iconst_3       
        //    30: aaload         
        //    31: checkcast       Ljava/lang/Long;
        //    34: invokevirtual   java/lang/Long.longValue:()J
        //    37: lstore          4
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload           4
        //    45: lxor           
        //    46: lstore          4
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    51: istore          6
        //    53: aload_2        
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload_3        
        //    64: iload           6
        //    66: lload           4
        //    68: lconst_0       
        //    69: lcmp           
        //    70: iflt            95
        //    73: ifeq            93
        //    76: ifge            92
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: iconst_m1      
        //    87: ireturn        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: iload_3        
        //    93: iload           6
        //    95: lload           4
        //    97: lconst_0       
        //    98: lcmp           
        //    99: ifle            107
        //   102: ifeq            123
        //   105: aload_2        
        //   106: arraylength    
        //   107: if_icmplt       122
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: aload_2        
        //   118: arraylength    
        //   119: iconst_1       
        //   120: isub           
        //   121: istore_3       
        //   122: iload_3        
        //   123: istore          7
        //   125: iload           7
        //   127: iflt            194
        //   130: iload_1        
        //   131: iload           6
        //   133: lload           4
        //   135: lconst_0       
        //   136: lcmp           
        //   137: iflt            145
        //   140: ifeq            202
        //   143: iload           6
        //   145: ifeq            185
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: lload           4
        //   157: lconst_0       
        //   158: lcmp           
        //   159: ifle            191
        //   162: aload_2        
        //   163: iload           7
        //   165: caload         
        //   166: if_icmpne       186
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: iload           7
        //   178: goto            185
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: ireturn        
        //   186: iinc            7, -1
        //   189: iload           6
        //   191: ifne            125
        //   194: lload           4
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            130
        //   201: iconst_m1      
        //   202: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  53     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     79     82     86     Ljava/lang/IllegalArgumentException;
        //  76     88     88     92     Ljava/lang/IllegalArgumentException;
        //  93     110    113    117    Ljava/lang/IllegalArgumentException;
        //  130    148    151    155    Ljava/lang/IllegalArgumentException;
        //  143    169    172    176    Ljava/lang/IllegalArgumentException;
        //  155    178    181    185    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0145:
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
    
    public static boolean Vulcan_d(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x1A4B7A500BBCL;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_s = 0;
        Label_0111: {
            int n;
            try {
                n = (vulcan_s = Vulcan_s(new Object[] { array2, new Integer(intValue), new Long(value) }));
                if (vulcan_P) {
                    return vulcan_s != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0111;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_s = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_s != 0;
        vulcan_s = 0;
        return vulcan_s != 0;
    }
    
    public static int Vulcan_G(final Object[] array) {
        return Vulcan_H(new Object[] { new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x129D48E3871BL), array[0], new Integer((int)array[2]), new Integer(0) });
    }
    
    public static int Vulcan_H(final Object[] p0) {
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
        //    14: checkcast       [B
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          4
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore_1       
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_2        
        //    45: lxor           
        //    46: lstore_2       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    50: istore          6
        //    52: aload           5
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iload_1        
        //    64: iload           6
        //    66: ifne            82
        //    69: ifge            81
        //    72: goto            79
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_0       
        //    80: istore_1       
        //    81: iload_1        
        //    82: istore          7
        //    84: iload           7
        //    86: aload           5
        //    88: arraylength    
        //    89: if_icmpge       156
        //    92: iload           4
        //    94: iload           6
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: ifle            107
        //   102: ifne            163
        //   105: iload           6
        //   107: ifne            147
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: lload_2        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            153
        //   123: aload           5
        //   125: iload           7
        //   127: baload         
        //   128: if_icmpne       148
        //   131: goto            138
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: iload           7
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ireturn        
        //   148: iinc            7, 1
        //   151: iload           6
        //   153: ifeq            84
        //   156: lload_2        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            92
        //   162: iconst_m1      
        //   163: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  52     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     72     75     79     Ljava/lang/IllegalArgumentException;
        //  92     110    113    117    Ljava/lang/IllegalArgumentException;
        //  105    131    134    138    Ljava/lang/IllegalArgumentException;
        //  117    140    143    147    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0107:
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
    
    public static int Vulcan_A(final Object[] array) {
        return Vulcan_u(new Object[] { array[0], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x1C7A552D4C6FL), new Integer((int)array[1]), new Integer(Integer.MAX_VALUE) });
    }
    
    public static int Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [B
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
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore_2       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    49: istore          6
        //    51: aload           5
        //    53: ifnonnull       62
        //    56: iconst_m1      
        //    57: ireturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iload_1        
        //    63: iload           6
        //    65: lload_3        
        //    66: lconst_0       
        //    67: lcmp           
        //    68: iflt            93
        //    71: ifne            91
        //    74: ifge            90
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: iconst_m1      
        //    85: ireturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: iload_1        
        //    91: iload           6
        //    93: lload_3        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: iflt            105
        //    99: ifne            122
        //   102: aload           5
        //   104: arraylength    
        //   105: if_icmplt       121
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload           5
        //   117: arraylength    
        //   118: iconst_1       
        //   119: isub           
        //   120: istore_1       
        //   121: iload_1        
        //   122: istore          7
        //   124: iload           7
        //   126: iflt            192
        //   129: iload_2        
        //   130: iload           6
        //   132: lload_3        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: iflt            143
        //   138: ifne            199
        //   141: iload           6
        //   143: ifne            183
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: lload_3        
        //   154: lconst_0       
        //   155: lcmp           
        //   156: ifle            189
        //   159: aload           5
        //   161: iload           7
        //   163: baload         
        //   164: if_icmpne       184
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: iload           7
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: ireturn        
        //   184: iinc            7, -1
        //   187: iload           6
        //   189: ifeq            124
        //   192: lload_3        
        //   193: lconst_0       
        //   194: lcmp           
        //   195: iflt            129
        //   198: iconst_m1      
        //   199: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  51     58     58     62     Ljava/lang/IllegalArgumentException;
        //  62     77     80     84     Ljava/lang/IllegalArgumentException;
        //  74     86     86     90     Ljava/lang/IllegalArgumentException;
        //  91     108    111    115    Ljava/lang/IllegalArgumentException;
        //  129    146    149    153    Ljava/lang/IllegalArgumentException;
        //  141    167    170    174    Ljava/lang/IllegalArgumentException;
        //  153    176    179    183    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0143:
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
    
    public static boolean Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final int intValue = (int)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x56282D19F18FL;
        final boolean vulcan_t = Vulcan_t();
        int vulcan_G = 0;
        Label_0109: {
            int n;
            try {
                n = (vulcan_G = Vulcan_G(new Object[] { array2, new Long(value), new Integer(intValue) }));
                if (!vulcan_t) {
                    return vulcan_G != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0109;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_G = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_G != 0;
        vulcan_G = 0;
        return vulcan_G != 0;
    }
    
    public static int Vulcan_U(final Object[] array) {
        return Vulcan_o(new Object[] { array[0], new Double((double)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x631A52A66A11L), new Integer(0) });
    }
    
    public static int Vulcan_c(final Object[] array) {
        return Vulcan_E(new Object[] { array[0], new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[3] ^ 0x15FD5BAA19DDL), new Double((double)array[1]), new Integer(0), new Double((double)array[2]) });
    }
    
    public static int Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Double;
        //    15: invokevirtual   java/lang/Double.doubleValue:()D
        //    18: dstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore          5
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_3        
        //    45: lxor           
        //    46: lstore_3       
        //    47: lload_3        
        //    48: dup2           
        //    49: ldc2_w          41260876229007
        //    52: lxor           
        //    53: lstore          7
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          9
        //    61: aload           6
        //    63: lload           7
        //    65: iconst_2       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x2         
        //    70: dup_x2         
        //    71: pop            
        //    72: new             Ljava/lang/Long;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokespecial   java/lang/Long.<init>:(J)V
        //    81: iconst_1       
        //    82: swap           
        //    83: aastore        
        //    84: dup_x1         
        //    85: swap           
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_e:([Ljava/lang/Object;)Z
        //    92: iload           9
        //    94: ifeq            115
        //    97: ifeq            113
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: iconst_m1      
        //   108: ireturn        
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: iload           5
        //   115: iload           9
        //   117: ifeq            135
        //   120: ifge            133
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: iconst_0       
        //   131: istore          5
        //   133: iload           5
        //   135: istore          10
        //   137: iload           10
        //   139: aload           6
        //   141: arraylength    
        //   142: if_icmpge       196
        //   145: dload_1        
        //   146: aload           6
        //   148: iload           10
        //   150: daload         
        //   151: dcmpl          
        //   152: iload           9
        //   154: lload_3        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: ifle            165
        //   160: ifeq            203
        //   163: iload           9
        //   165: ifeq            187
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: ifne            188
        //   178: goto            185
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: iload           10
        //   187: ireturn        
        //   188: iinc            10, 1
        //   191: iload           9
        //   193: ifne            137
        //   196: lload_3        
        //   197: lconst_0       
        //   198: lcmp           
        //   199: iflt            145
        //   202: iconst_m1      
        //   203: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  61     100    103    107    Ljava/lang/IllegalArgumentException;
        //  97     109    109    113    Ljava/lang/IllegalArgumentException;
        //  115    123    126    130    Ljava/lang/IllegalArgumentException;
        //  145    168    171    175    Ljava/lang/IllegalArgumentException;
        //  163    178    181    185    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0165:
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
    
    public static int Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore          5
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Double;
        //    26: invokevirtual   java/lang/Double.doubleValue:()D
        //    29: dstore          7
        //    31: dup            
        //    32: iconst_3       
        //    33: aaload         
        //    34: checkcast       Ljava/lang/Integer;
        //    37: invokevirtual   java/lang/Integer.intValue:()I
        //    40: istore_3       
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Ljava/lang/Double;
        //    47: invokevirtual   java/lang/Double.doubleValue:()D
        //    50: dstore_1       
        //    51: pop            
        //    52: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    55: lload           5
        //    57: lxor           
        //    58: lstore          5
        //    60: lload           5
        //    62: dup2           
        //    63: ldc2_w          86121597704356
        //    66: lxor           
        //    67: lstore          9
        //    69: pop2           
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    73: istore          11
        //    75: aload           4
        //    77: lload           9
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
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_e:([Ljava/lang/Object;)Z
        //   106: iload           11
        //   108: ifeq            128
        //   111: ifeq            127
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: iconst_m1      
        //   122: ireturn        
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: iload_3        
        //   128: iload           11
        //   130: ifeq            144
        //   133: ifge            145
        //   136: goto            143
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iconst_0       
        //   144: istore_3       
        //   145: dload           7
        //   147: dload_1        
        //   148: dsub           
        //   149: dstore          12
        //   151: dload           7
        //   153: dload_1        
        //   154: dadd           
        //   155: dstore          14
        //   157: iload_3        
        //   158: istore          16
        //   160: iload           16
        //   162: aload           4
        //   164: arraylength    
        //   165: if_icmpge       265
        //   168: aload           4
        //   170: iload           16
        //   172: daload         
        //   173: dload           12
        //   175: dcmpl          
        //   176: iload           11
        //   178: lload           5
        //   180: lconst_0       
        //   181: lcmp           
        //   182: ifle            190
        //   185: ifeq            273
        //   188: iload           11
        //   190: lload           5
        //   192: lconst_0       
        //   193: lcmp           
        //   194: iflt            241
        //   197: ifeq            239
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: lload           5
        //   209: lconst_0       
        //   210: lcmp           
        //   211: ifle            262
        //   214: iflt            257
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload           4
        //   226: iload           16
        //   228: daload         
        //   229: dload           14
        //   231: dcmpg          
        //   232: goto            239
        //   235: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: iload           11
        //   241: ifeq            256
        //   244: ifgt            257
        //   247: goto            254
        //   250: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: iload           16
        //   256: ireturn        
        //   257: iinc            16, 1
        //   260: iload           11
        //   262: ifne            160
        //   265: lload           5
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            168
        //   272: iconst_m1      
        //   273: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  75     114    117    121    Ljava/lang/IllegalArgumentException;
        //  111    123    123    127    Ljava/lang/IllegalArgumentException;
        //  128    136    139    143    Ljava/lang/IllegalArgumentException;
        //  168    200    203    207    Ljava/lang/IllegalArgumentException;
        //  188    217    220    224    Ljava/lang/IllegalArgumentException;
        //  207    232    235    239    Ljava/lang/IllegalArgumentException;
        //  239    247    250    254    Ljava/lang/IllegalArgumentException;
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
    
    public static int Vulcan_J(final Object[] array) {
        return Vulcan_b(new Object[] { array[1], new Double((double)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x28EC2882EDFFL), new Integer(Integer.MAX_VALUE) });
    }
    
    public static int Vulcan_w(final Object[] array) {
        return Vulcan_N(new Object[] { array[1], new Double((double)array[2]), new Integer(Integer.MAX_VALUE), new Double((double)array[3]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x197D6C736F6FL) });
    }
    
    public static int Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Double;
        //    14: invokevirtual   java/lang/Double.doubleValue:()D
        //    17: dstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Long;
        //    24: invokevirtual   java/lang/Long.longValue:()J
        //    27: lstore          5
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload           5
        //    45: lxor           
        //    46: lstore          5
        //    48: lload           5
        //    50: dup2           
        //    51: ldc2_w          81503949350800
        //    54: lxor           
        //    55: lstore          7
        //    57: pop2           
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    61: istore          9
        //    63: aload_2        
        //    64: lload           7
        //    66: iconst_2       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: new             Ljava/lang/Long;
        //    76: dup_x2         
        //    77: dup_x2         
        //    78: pop            
        //    79: invokespecial   java/lang/Long.<init>:(J)V
        //    82: iconst_1       
        //    83: swap           
        //    84: aastore        
        //    85: dup_x1         
        //    86: swap           
        //    87: iconst_0       
        //    88: swap           
        //    89: aastore        
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_e:([Ljava/lang/Object;)Z
        //    93: iload           9
        //    95: ifne            115
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_m1      
        //   109: ireturn        
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: iload_1        
        //   115: iload           9
        //   117: lload           5
        //   119: lconst_0       
        //   120: lcmp           
        //   121: ifle            146
        //   124: ifne            144
        //   127: ifge            143
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: iconst_m1      
        //   138: ireturn        
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iload_1        
        //   144: iload           9
        //   146: lload           5
        //   148: lconst_0       
        //   149: lcmp           
        //   150: ifle            158
        //   153: ifne            174
        //   156: aload_2        
        //   157: arraylength    
        //   158: if_icmplt       173
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_2        
        //   169: arraylength    
        //   170: iconst_1       
        //   171: isub           
        //   172: istore_1       
        //   173: iload_1        
        //   174: istore          10
        //   176: iload           10
        //   178: iflt            232
        //   181: dload_3        
        //   182: aload_2        
        //   183: iload           10
        //   185: daload         
        //   186: dcmpl          
        //   187: iload           9
        //   189: lload           5
        //   191: lconst_0       
        //   192: lcmp           
        //   193: ifle            201
        //   196: ifne            240
        //   199: iload           9
        //   201: ifne            223
        //   204: goto            211
        //   207: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: ifne            224
        //   214: goto            221
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: iload           10
        //   223: ireturn        
        //   224: iinc            10, -1
        //   227: iload           9
        //   229: ifeq            176
        //   232: lload           5
        //   234: lconst_0       
        //   235: lcmp           
        //   236: ifle            181
        //   239: iconst_m1      
        //   240: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  63     101    104    108    Ljava/lang/IllegalArgumentException;
        //  98     110    110    114    Ljava/lang/IllegalArgumentException;
        //  115    130    133    137    Ljava/lang/IllegalArgumentException;
        //  127    139    139    143    Ljava/lang/IllegalArgumentException;
        //  144    161    164    168    Ljava/lang/IllegalArgumentException;
        //  181    204    207    211    Ljava/lang/IllegalArgumentException;
        //  199    214    217    221    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0201:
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
    
    public static int Vulcan_N(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore          8
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Double;
        //    15: invokevirtual   java/lang/Double.doubleValue:()D
        //    18: dstore          6
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore_1       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Double;
        //    36: invokevirtual   java/lang/Double.doubleValue:()D
        //    39: dstore_2       
        //    40: dup            
        //    41: iconst_4       
        //    42: aaload         
        //    43: checkcast       Ljava/lang/Long;
        //    46: invokevirtual   java/lang/Long.longValue:()J
        //    49: lstore          4
        //    51: pop            
        //    52: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    55: lload           4
        //    57: lxor           
        //    58: lstore          4
        //    60: lload           4
        //    62: dup2           
        //    63: ldc2_w          127313071419902
        //    66: lxor           
        //    67: lstore          9
        //    69: pop2           
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    73: istore          11
        //    75: aload           8
        //    77: lload           9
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
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_e:([Ljava/lang/Object;)Z
        //   106: iload           11
        //   108: ifeq            128
        //   111: ifeq            127
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: iconst_m1      
        //   122: ireturn        
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: iload_1        
        //   128: iload           11
        //   130: lload           4
        //   132: lconst_0       
        //   133: lcmp           
        //   134: ifle            167
        //   137: ifeq            157
        //   140: ifge            156
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_m1      
        //   151: ireturn        
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: iload_1        
        //   157: lload           4
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            194
        //   164: aload           8
        //   166: arraylength    
        //   167: iload           11
        //   169: ifeq            193
        //   172: if_icmplt       195
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: aload           8
        //   184: arraylength    
        //   185: iconst_1       
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: isub           
        //   194: istore_1       
        //   195: dload           6
        //   197: dload_2        
        //   198: dsub           
        //   199: dstore          12
        //   201: dload           6
        //   203: dload_2        
        //   204: dadd           
        //   205: dstore          14
        //   207: iload_1        
        //   208: istore          16
        //   210: iload           16
        //   212: iflt            312
        //   215: aload           8
        //   217: iload           16
        //   219: daload         
        //   220: dload           12
        //   222: dcmpl          
        //   223: iload           11
        //   225: lload           4
        //   227: lconst_0       
        //   228: lcmp           
        //   229: ifle            237
        //   232: ifeq            320
        //   235: iload           11
        //   237: lload           4
        //   239: lconst_0       
        //   240: lcmp           
        //   241: iflt            288
        //   244: ifeq            286
        //   247: goto            254
        //   250: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: lload           4
        //   256: lconst_0       
        //   257: lcmp           
        //   258: ifle            309
        //   261: iflt            304
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload           8
        //   273: iload           16
        //   275: daload         
        //   276: dload           14
        //   278: dcmpg          
        //   279: goto            286
        //   282: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: iload           11
        //   288: ifeq            303
        //   291: ifgt            304
        //   294: goto            301
        //   297: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: iload           16
        //   303: ireturn        
        //   304: iinc            16, -1
        //   307: iload           11
        //   309: ifne            210
        //   312: lload           4
        //   314: lconst_0       
        //   315: lcmp           
        //   316: iflt            215
        //   319: iconst_m1      
        //   320: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  75     114    117    121    Ljava/lang/IllegalArgumentException;
        //  111    123    123    127    Ljava/lang/IllegalArgumentException;
        //  128    143    146    150    Ljava/lang/IllegalArgumentException;
        //  140    152    152    156    Ljava/lang/IllegalArgumentException;
        //  157    175    178    182    Ljava/lang/IllegalArgumentException;
        //  172    186    189    193    Ljava/lang/IllegalArgumentException;
        //  215    247    250    254    Ljava/lang/IllegalArgumentException;
        //  235    264    267    271    Ljava/lang/IllegalArgumentException;
        //  254    279    282    286    Ljava/lang/IllegalArgumentException;
        //  286    294    297    301    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0237:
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
    
    public static boolean Vulcan_N(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long longValue = (long)array[1];
        final double doubleValue = (double)array[2];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x3FD802CD8DF7L;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_U = 0;
        Label_0113: {
            int n;
            try {
                n = (vulcan_U = Vulcan_U(new Object[] { array2, new Long(value), new Double(doubleValue) }));
                if (vulcan_P) {
                    return vulcan_U != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0113;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_U = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_U != 0;
        vulcan_U = 0;
        return vulcan_U != 0;
    }
    
    public static boolean Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final double[] array2 = (double[])array[1];
        final double doubleValue = (double)array[2];
        final double doubleValue2 = (double)array[3];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x3DB1DC4CE295L;
        final boolean vulcan_t = Vulcan_t();
        int vulcan_E = 0;
        Label_0157: {
            int n;
            try {
                n = (vulcan_E = Vulcan_E(new Object[] { array2, new Long(value), new Double(doubleValue), new Integer(0), new Double(doubleValue2) }));
                if (!vulcan_t) {
                    return vulcan_E != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0157;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_E = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_E != 0;
        vulcan_E = 0;
        return vulcan_E != 0;
    }
    
    public static int Vulcan_r(final Object[] array) {
        return Vulcan_W(new Object[] { array[0], new Float((float)array[2]), new Integer(0), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x341E4FB5E239L) });
    }
    
    public static int Vulcan_W(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Float;
        //    14: invokevirtual   java/lang/Float.floatValue:()F
        //    17: fstore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          5
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Long;
        //    35: invokevirtual   java/lang/Long.longValue:()J
        //    38: lstore_3       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: lload_3        
        //    47: dup2           
        //    48: ldc2_w          7138545069930
        //    51: lxor           
        //    52: dup2           
        //    53: bipush          56
        //    55: lushr          
        //    56: l2i            
        //    57: istore          6
        //    59: dup2           
        //    60: bipush          8
        //    62: lshl           
        //    63: bipush          32
        //    65: lushr          
        //    66: l2i            
        //    67: istore          7
        //    69: dup2           
        //    70: bipush          40
        //    72: lshl           
        //    73: bipush          40
        //    75: lushr          
        //    76: l2i            
        //    77: istore          8
        //    79: pop2           
        //    80: pop2           
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    84: istore          9
        //    86: iload           6
        //    88: i2b            
        //    89: iload           7
        //    91: aload_2        
        //    92: iload           8
        //    94: iconst_4       
        //    95: anewarray       Ljava/lang/Object;
        //    98: dup_x1         
        //    99: swap           
        //   100: new             Ljava/lang/Integer;
        //   103: dup_x1         
        //   104: swap           
        //   105: invokespecial   java/lang/Integer.<init>:(I)V
        //   108: iconst_3       
        //   109: swap           
        //   110: aastore        
        //   111: dup_x1         
        //   112: swap           
        //   113: iconst_2       
        //   114: swap           
        //   115: aastore        
        //   116: dup_x1         
        //   117: swap           
        //   118: new             Ljava/lang/Integer;
        //   121: dup_x1         
        //   122: swap           
        //   123: invokespecial   java/lang/Integer.<init>:(I)V
        //   126: iconst_1       
        //   127: swap           
        //   128: aastore        
        //   129: dup_x1         
        //   130: swap           
        //   131: new             Ljava/lang/Integer;
        //   134: dup_x1         
        //   135: swap           
        //   136: invokespecial   java/lang/Integer.<init>:(I)V
        //   139: iconst_0       
        //   140: swap           
        //   141: aastore        
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_n:([Ljava/lang/Object;)Z
        //   145: iload           9
        //   147: ifeq            168
        //   150: ifeq            166
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: iconst_m1      
        //   161: ireturn        
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: iload           5
        //   168: iload           9
        //   170: ifeq            188
        //   173: ifge            186
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iconst_0       
        //   184: istore          5
        //   186: iload           5
        //   188: istore          10
        //   190: iload           10
        //   192: aload_2        
        //   193: arraylength    
        //   194: if_icmpge       247
        //   197: fload_1        
        //   198: aload_2        
        //   199: iload           10
        //   201: faload         
        //   202: fcmpl          
        //   203: iload           9
        //   205: lload_3        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            216
        //   211: ifeq            254
        //   214: iload           9
        //   216: ifeq            238
        //   219: goto            226
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: ifne            239
        //   229: goto            236
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: iload           10
        //   238: ireturn        
        //   239: iinc            10, 1
        //   242: iload           9
        //   244: ifne            190
        //   247: lload_3        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: iflt            197
        //   253: iconst_m1      
        //   254: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  86     153    156    160    Ljava/lang/IllegalArgumentException;
        //  150    162    162    166    Ljava/lang/IllegalArgumentException;
        //  168    176    179    183    Ljava/lang/IllegalArgumentException;
        //  197    219    222    226    Ljava/lang/IllegalArgumentException;
        //  214    229    232    236    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0216:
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
    
    public static int Vulcan_I(final Object[] array) {
        return Vulcan_m(new Object[] { array[0], new Float((float)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x58E1E9036BE1L), new Integer(Integer.MAX_VALUE) });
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
        //     4: checkcast       [F
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Float;
        //    15: invokevirtual   java/lang/Float.floatValue:()F
        //    18: fstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: lload_3        
        //    47: dup2           
        //    48: ldc2_w          99500540174982
        //    51: lxor           
        //    52: dup2           
        //    53: bipush          56
        //    55: lushr          
        //    56: l2i            
        //    57: istore          6
        //    59: dup2           
        //    60: bipush          8
        //    62: lshl           
        //    63: bipush          32
        //    65: lushr          
        //    66: l2i            
        //    67: istore          7
        //    69: dup2           
        //    70: bipush          40
        //    72: lshl           
        //    73: bipush          40
        //    75: lushr          
        //    76: l2i            
        //    77: istore          8
        //    79: pop2           
        //    80: pop2           
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    84: istore          9
        //    86: iload           6
        //    88: i2b            
        //    89: iload           7
        //    91: aload           5
        //    93: iload           8
        //    95: iconst_4       
        //    96: anewarray       Ljava/lang/Object;
        //    99: dup_x1         
        //   100: swap           
        //   101: new             Ljava/lang/Integer;
        //   104: dup_x1         
        //   105: swap           
        //   106: invokespecial   java/lang/Integer.<init>:(I)V
        //   109: iconst_3       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x1         
        //   113: swap           
        //   114: iconst_2       
        //   115: swap           
        //   116: aastore        
        //   117: dup_x1         
        //   118: swap           
        //   119: new             Ljava/lang/Integer;
        //   122: dup_x1         
        //   123: swap           
        //   124: invokespecial   java/lang/Integer.<init>:(I)V
        //   127: iconst_1       
        //   128: swap           
        //   129: aastore        
        //   130: dup_x1         
        //   131: swap           
        //   132: new             Ljava/lang/Integer;
        //   135: dup_x1         
        //   136: swap           
        //   137: invokespecial   java/lang/Integer.<init>:(I)V
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_n:([Ljava/lang/Object;)Z
        //   146: iload           9
        //   148: ifne            168
        //   151: ifeq            167
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: iconst_m1      
        //   162: ireturn        
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: iload_1        
        //   168: iload           9
        //   170: lload_3        
        //   171: lconst_0       
        //   172: lcmp           
        //   173: iflt            198
        //   176: ifne            196
        //   179: ifge            195
        //   182: goto            189
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: iconst_m1      
        //   190: ireturn        
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: iload_1        
        //   196: iload           9
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            210
        //   204: ifne            227
        //   207: aload           5
        //   209: arraylength    
        //   210: if_icmplt       226
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: aload           5
        //   222: arraylength    
        //   223: iconst_1       
        //   224: isub           
        //   225: istore_1       
        //   226: iload_1        
        //   227: istore          10
        //   229: iload           10
        //   231: iflt            285
        //   234: fload_2        
        //   235: aload           5
        //   237: iload           10
        //   239: faload         
        //   240: fcmpl          
        //   241: iload           9
        //   243: lload_3        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: ifle            254
        //   249: ifne            292
        //   252: iload           9
        //   254: ifne            276
        //   257: goto            264
        //   260: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: ifne            277
        //   267: goto            274
        //   270: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   273: athrow         
        //   274: iload           10
        //   276: ireturn        
        //   277: iinc            10, -1
        //   280: iload           9
        //   282: ifeq            229
        //   285: lload_3        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: iflt            234
        //   291: iconst_m1      
        //   292: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  86     154    157    161    Ljava/lang/IllegalArgumentException;
        //  151    163    163    167    Ljava/lang/IllegalArgumentException;
        //  168    182    185    189    Ljava/lang/IllegalArgumentException;
        //  179    191    191    195    Ljava/lang/IllegalArgumentException;
        //  196    213    216    220    Ljava/lang/IllegalArgumentException;
        //  234    257    260    264    Ljava/lang/IllegalArgumentException;
        //  252    267    270    274    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0254:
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
    
    public static boolean Vulcan_h(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final float floatValue = (float)array[1];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0xA82689B64E6L;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_r = 0;
        Label_0109: {
            int n;
            try {
                n = (vulcan_r = Vulcan_r(new Object[] { array2, new Long(value), new Float(floatValue) }));
                if (vulcan_P) {
                    return vulcan_r != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0109;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_r = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_r != 0;
        vulcan_r = 0;
        return vulcan_r != 0;
    }
    
    public static int Vulcan_S(final Object[] array) {
        return Vulcan_K(new Object[] { array[0], new Boolean((boolean)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x7F7CC358649DL), new Integer(0) });
    }
    
    public static int Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Z
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Boolean;
        //    14: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    17: istore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Long;
        //    24: invokevirtual   java/lang/Long.longValue:()J
        //    27: lstore          4
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    43: lload           4
        //    45: lxor           
        //    46: lstore          4
        //    48: lload           4
        //    50: dup2           
        //    51: ldc2_w          24737838101863
        //    54: lxor           
        //    55: lstore          6
        //    57: pop2           
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    61: istore          8
        //    63: aload_2        
        //    64: lload           6
        //    66: iconst_2       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: new             Ljava/lang/Long;
        //    76: dup_x2         
        //    77: dup_x2         
        //    78: pop            
        //    79: invokespecial   java/lang/Long.<init>:(J)V
        //    82: iconst_1       
        //    83: swap           
        //    84: aastore        
        //    85: dup_x1         
        //    86: swap           
        //    87: iconst_0       
        //    88: swap           
        //    89: aastore        
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_r:([Ljava/lang/Object;)Z
        //    93: iload           8
        //    95: ifne            115
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_m1      
        //   109: ireturn        
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: iload_1        
        //   115: iload           8
        //   117: ifne            133
        //   120: ifge            132
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: iconst_0       
        //   131: istore_1       
        //   132: iload_1        
        //   133: istore          9
        //   135: iload           9
        //   137: aload_2        
        //   138: arraylength    
        //   139: if_icmpge       206
        //   142: iload_3        
        //   143: iload           8
        //   145: lload           4
        //   147: lconst_0       
        //   148: lcmp           
        //   149: ifle            157
        //   152: ifne            214
        //   155: iload           8
        //   157: ifne            197
        //   160: goto            167
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: lload           4
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            203
        //   174: aload_2        
        //   175: iload           9
        //   177: baload         
        //   178: if_icmpne       198
        //   181: goto            188
        //   184: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: iload           9
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: ireturn        
        //   198: iinc            9, 1
        //   201: iload           8
        //   203: ifeq            135
        //   206: lload           4
        //   208: lconst_0       
        //   209: lcmp           
        //   210: iflt            142
        //   213: iconst_m1      
        //   214: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  63     101    104    108    Ljava/lang/IllegalArgumentException;
        //  98     110    110    114    Ljava/lang/IllegalArgumentException;
        //  115    123    126    130    Ljava/lang/IllegalArgumentException;
        //  142    160    163    167    Ljava/lang/IllegalArgumentException;
        //  155    181    184    188    Ljava/lang/IllegalArgumentException;
        //  167    190    193    197    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0157:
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
    
    public static int Vulcan_P(final Object[] array) {
        return Vulcan_Y(new Object[] { array[0], new Boolean((boolean)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x7FFDEE8638L), new Integer(Integer.MAX_VALUE) });
    }
    
    public static int Vulcan_Y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Z
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Boolean;
        //    14: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    17: istore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_2       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore          5
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    44: lload_2        
        //    45: lxor           
        //    46: lstore_2       
        //    47: lload_2        
        //    48: dup2           
        //    49: ldc2_w          30570629858983
        //    52: lxor           
        //    53: lstore          6
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          8
        //    61: aload_1        
        //    62: lload           6
        //    64: iconst_2       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: new             Ljava/lang/Long;
        //    74: dup_x2         
        //    75: dup_x2         
        //    76: pop            
        //    77: invokespecial   java/lang/Long.<init>:(J)V
        //    80: iconst_1       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x1         
        //    84: swap           
        //    85: iconst_0       
        //    86: swap           
        //    87: aastore        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_r:([Ljava/lang/Object;)Z
        //    91: iload           8
        //    93: ifeq            114
        //    96: ifeq            112
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: iconst_m1      
        //   107: ireturn        
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: iload           5
        //   114: iload           8
        //   116: lload_2        
        //   117: lconst_0       
        //   118: lcmp           
        //   119: ifle            145
        //   122: ifeq            143
        //   125: ifge            141
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iconst_m1      
        //   136: ireturn        
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: iload           5
        //   143: iload           8
        //   145: lload_2        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            156
        //   151: ifeq            174
        //   154: aload_1        
        //   155: arraylength    
        //   156: if_icmplt       172
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: aload_1        
        //   167: arraylength    
        //   168: iconst_1       
        //   169: isub           
        //   170: istore          5
        //   172: iload           5
        //   174: istore          9
        //   176: iload           9
        //   178: iflt            244
        //   181: iload           4
        //   183: iload           8
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: ifle            196
        //   191: ifeq            251
        //   194: iload           8
        //   196: ifeq            235
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: lload_2        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            241
        //   212: aload_1        
        //   213: iload           9
        //   215: baload         
        //   216: if_icmpne       236
        //   219: goto            226
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: iload           9
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: ireturn        
        //   236: iinc            9, -1
        //   239: iload           8
        //   241: ifne            176
        //   244: lload_2        
        //   245: lconst_0       
        //   246: lcmp           
        //   247: iflt            181
        //   250: iconst_m1      
        //   251: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  61     99     102    106    Ljava/lang/IllegalArgumentException;
        //  96     108    108    112    Ljava/lang/IllegalArgumentException;
        //  114    128    131    135    Ljava/lang/IllegalArgumentException;
        //  125    137    137    141    Ljava/lang/IllegalArgumentException;
        //  143    159    162    166    Ljava/lang/IllegalArgumentException;
        //  181    199    202    206    Ljava/lang/IllegalArgumentException;
        //  194    219    222    226    Ljava/lang/IllegalArgumentException;
        //  206    228    231    235    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0196:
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
    
    public static boolean Vulcan_i(final Object[] array) {
        final boolean[] array2 = (boolean[])array[0];
        final boolean booleanValue = (boolean)array[1];
        final long value = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x39FD71D68DFAL;
        final boolean vulcan_P = Vulcan_P();
        int vulcan_S = 0;
        Label_0109: {
            int n;
            try {
                n = (vulcan_S = Vulcan_S(new Object[] { array2, new Boolean(booleanValue), new Long(value) }));
                if (vulcan_P) {
                    return vulcan_S != 0;
                }
                final int n2 = -1;
                if (n != n2) {
                    break Label_0109;
                }
                return false;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n == n2) {
                    return false;
                }
                vulcan_S = 1;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_S != 0;
        vulcan_S = 0;
        return vulcan_S != 0;
    }
    
    public static char[] Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final Character[] array2 = (Character[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Character[] array3;
                        try {
                            final Character[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Character[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_o;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final char[] array5 = new char[n3];
        int i = 0;
        char[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n >= 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n < 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static char[] Vulcan_Q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Character;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    39: istore          5
        //    41: aload           4
        //    43: iload           5
        //    45: ifeq            66
        //    48: ifnonnull       64
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aconst_null    
        //    59: areturn        
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload           4
        //    66: arraylength    
        //    67: iload           5
        //    69: ifeq            93
        //    72: ifne            90
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_o:[C
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           4
        //    92: arraylength    
        //    93: newarray        C
        //    95: astore          6
        //    97: iconst_0       
        //    98: istore          7
        //   100: iload           7
        //   102: aload           4
        //   104: arraylength    
        //   105: if_icmpge       176
        //   108: aload           4
        //   110: iload           7
        //   112: aaload         
        //   113: astore          8
        //   115: aload           6
        //   117: iload           5
        //   119: lload_1        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            130
        //   125: ifeq            178
        //   128: iload           7
        //   130: aload           8
        //   132: iload           5
        //   134: ifeq            164
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnonnull       162
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: iload_3        
        //   155: goto            167
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload           8
        //   164: invokevirtual   java/lang/Character.charValue:()C
        //   167: castore        
        //   168: iinc            7, 1
        //   171: iload           5
        //   173: ifne            100
        //   176: aload           6
        //   178: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     51     54     58     Ljava/lang/IllegalArgumentException;
        //  48     60     60     64     Ljava/lang/IllegalArgumentException;
        //  66     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     86     86     90     Ljava/lang/IllegalArgumentException;
        //  115    137    140    144    Ljava/lang/IllegalArgumentException;
        //  128    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    158    158    162    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public static Character[] Vulcan_q(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        char[] array3;
                        try {
                            final char[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    char[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_K;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Character[] array5 = new Character[n3];
        int i = 0;
        Character[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n > 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = new Character(array2[i]);
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static long[] Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final Long[] array2 = (Long[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Long[] array3;
                        try {
                            final Long[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Long[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_P;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final long[] array5 = new long[n3];
        int i = 0;
        long[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static long[] Vulcan_Q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Long;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_3        
        //    34: lxor           
        //    35: lstore_3       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    39: istore          6
        //    41: aload           5
        //    43: iload           6
        //    45: ifne            66
        //    48: ifnonnull       64
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aconst_null    
        //    59: areturn        
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload           5
        //    66: arraylength    
        //    67: iload           6
        //    69: ifne            93
        //    72: ifne            90
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_P:[J
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           5
        //    92: arraylength    
        //    93: newarray        J
        //    95: astore          7
        //    97: iconst_0       
        //    98: istore          8
        //   100: iload           8
        //   102: aload           5
        //   104: arraylength    
        //   105: if_icmpge       176
        //   108: aload           5
        //   110: iload           8
        //   112: aaload         
        //   113: astore          9
        //   115: aload           7
        //   117: iload           6
        //   119: lload_3        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            130
        //   125: ifne            178
        //   128: iload           8
        //   130: aload           9
        //   132: iload           6
        //   134: ifne            164
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnonnull       162
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: lload_1        
        //   155: goto            167
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload           9
        //   164: invokevirtual   java/lang/Long.longValue:()J
        //   167: lastore        
        //   168: iinc            8, 1
        //   171: iload           6
        //   173: ifeq            100
        //   176: aload           7
        //   178: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     51     54     58     Ljava/lang/IllegalArgumentException;
        //  48     60     60     64     Ljava/lang/IllegalArgumentException;
        //  66     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     86     86     90     Ljava/lang/IllegalArgumentException;
        //  115    137    140    144    Ljava/lang/IllegalArgumentException;
        //  128    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    158    158    162    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public static Long[] Vulcan_B(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        long[] array3;
                        try {
                            final long[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    long[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_U;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Long[] array5 = new Long[n3];
        int i = 0;
        Long[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = new Long(array2[i]);
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static int[] Vulcan_r(final Object[] array) {
        final Integer[] array2 = (Integer[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Integer[] array3;
                        try {
                            final Integer[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Integer[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_u;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final int[] array5 = new int[n3];
        int i = 0;
        int[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n >= 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n < 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static int[] Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Integer;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_1       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    39: istore          5
        //    41: aload           4
        //    43: iload           5
        //    45: ifne            66
        //    48: ifnonnull       64
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aconst_null    
        //    59: areturn        
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload           4
        //    66: arraylength    
        //    67: iload           5
        //    69: ifne            93
        //    72: ifne            90
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_u:[I
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           4
        //    92: arraylength    
        //    93: newarray        I
        //    95: astore          6
        //    97: iconst_0       
        //    98: istore          7
        //   100: iload           7
        //   102: aload           4
        //   104: arraylength    
        //   105: if_icmpge       176
        //   108: aload           4
        //   110: iload           7
        //   112: aaload         
        //   113: astore          8
        //   115: aload           6
        //   117: iload           5
        //   119: lload_1        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            130
        //   125: ifne            178
        //   128: iload           7
        //   130: aload           8
        //   132: iload           5
        //   134: ifne            164
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnonnull       162
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: iload_3        
        //   155: goto            167
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload           8
        //   164: invokevirtual   java/lang/Integer.intValue:()I
        //   167: iastore        
        //   168: iinc            7, 1
        //   171: iload           5
        //   173: ifeq            100
        //   176: aload           6
        //   178: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     51     54     58     Ljava/lang/IllegalArgumentException;
        //  48     60     60     64     Ljava/lang/IllegalArgumentException;
        //  66     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     86     86     90     Ljava/lang/IllegalArgumentException;
        //  115    137    140    144    Ljava/lang/IllegalArgumentException;
        //  128    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    158    158    162    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public static Integer[] Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] array2 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        int[] array3;
                        try {
                            final int[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    int[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_t;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Integer[] array5 = new Integer[n3];
        int i = 0;
        Integer[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = new Integer(array2[i]);
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static short[] Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final Short[] array2 = (Short[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Short[] array3;
                        try {
                            final Short[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Short[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_B;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final short[] array5 = new short[n3];
        int i = 0;
        short[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n > 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static short[] Vulcan_n(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Short;
        //    17: astore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_2       
        //    28: pop            
        //    29: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    32: lload_3        
        //    33: lxor           
        //    34: lstore_3       
        //    35: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    38: istore          5
        //    40: aload_1        
        //    41: iload           5
        //    43: ifeq            63
        //    46: ifnonnull       62
        //    49: goto            56
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    55: athrow         
        //    56: aconst_null    
        //    57: areturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_1        
        //    63: arraylength    
        //    64: iload           5
        //    66: ifeq            89
        //    69: ifne            87
        //    72: goto            79
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_B:[S
        //    82: areturn        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_1        
        //    88: arraylength    
        //    89: newarray        S
        //    91: astore          6
        //    93: iconst_0       
        //    94: istore          7
        //    96: iload           7
        //    98: aload_1        
        //    99: arraylength    
        //   100: if_icmpge       170
        //   103: aload_1        
        //   104: iload           7
        //   106: aaload         
        //   107: astore          8
        //   109: aload           6
        //   111: iload           5
        //   113: lload_3        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: ifle            124
        //   119: ifeq            172
        //   122: iload           7
        //   124: aload           8
        //   126: iload           5
        //   128: ifeq            158
        //   131: goto            138
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: ifnonnull       156
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: iload_2        
        //   149: goto            161
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: aload           8
        //   158: invokevirtual   java/lang/Short.shortValue:()S
        //   161: sastore        
        //   162: iinc            7, 1
        //   165: iload           5
        //   167: ifne            96
        //   170: aload           6
        //   172: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  40     49     52     56     Ljava/lang/IllegalArgumentException;
        //  46     58     58     62     Ljava/lang/IllegalArgumentException;
        //  63     72     75     79     Ljava/lang/IllegalArgumentException;
        //  69     83     83     87     Ljava/lang/IllegalArgumentException;
        //  109    131    134    138    Ljava/lang/IllegalArgumentException;
        //  122    141    144    148    Ljava/lang/IllegalArgumentException;
        //  138    152    152    156    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0124:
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
    
    public static Short[] Vulcan_s(final Object[] array) {
        final short[] array2 = (short[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        short[] array3;
                        try {
                            final short[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    short[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_W;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Short[] array5 = new Short[n3];
        int i = 0;
        Short[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = new Short(array2[i]);
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static byte[] Vulcan_h(final Object[] array) {
        final long longValue = (long)array[0];
        final Byte[] array2 = (Byte[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Byte[] array3;
                        try {
                            final Byte[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Byte[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_p;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final byte[] array5 = new byte[n3];
        int i = 0;
        byte[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static byte[] Vulcan_n(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Byte;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          4
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    39: istore          5
        //    41: aload_3        
        //    42: iload           5
        //    44: ifeq            64
        //    47: ifnonnull       63
        //    50: goto            57
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aconst_null    
        //    58: areturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_3        
        //    64: arraylength    
        //    65: iload           5
        //    67: ifeq            90
        //    70: ifne            88
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_p:[B
        //    83: areturn        
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_3        
        //    89: arraylength    
        //    90: newarray        B
        //    92: astore          6
        //    94: iconst_0       
        //    95: istore          7
        //    97: iload           7
        //    99: aload_3        
        //   100: arraylength    
        //   101: if_icmpge       172
        //   104: aload_3        
        //   105: iload           7
        //   107: aaload         
        //   108: astore          8
        //   110: aload           6
        //   112: iload           5
        //   114: lload_1        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            125
        //   120: ifeq            174
        //   123: iload           7
        //   125: aload           8
        //   127: iload           5
        //   129: ifeq            160
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ifnonnull       158
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: iload           4
        //   151: goto            163
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload           8
        //   160: invokevirtual   java/lang/Byte.byteValue:()B
        //   163: bastore        
        //   164: iinc            7, 1
        //   167: iload           5
        //   169: ifne            97
        //   172: aload           6
        //   174: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     50     53     57     Ljava/lang/IllegalArgumentException;
        //  47     59     59     63     Ljava/lang/IllegalArgumentException;
        //  64     73     76     80     Ljava/lang/IllegalArgumentException;
        //  70     84     84     88     Ljava/lang/IllegalArgumentException;
        //  110    132    135    139    Ljava/lang/IllegalArgumentException;
        //  123    142    145    149    Ljava/lang/IllegalArgumentException;
        //  139    154    154    158    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0125:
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
    
    public static Byte[] Vulcan_z(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        byte[] array3;
                        try {
                            final byte[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    byte[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_N;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Byte[] array5 = new Byte[n3];
        int i = 0;
        Byte[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n >= 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = new Byte(array2[i]);
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n < 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static double[] Vulcan_O(final Object[] array) {
        final Double[] array2 = (Double[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Double[] array3;
                        try {
                            final Double[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Double[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_V;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final double[] array5 = new double[n3];
        int i = 0;
        double[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n >= 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static double[] Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Double;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Double;
        //    25: invokevirtual   java/lang/Double.doubleValue:()D
        //    28: dstore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    39: istore          6
        //    41: aload           5
        //    43: iload           6
        //    45: ifeq            66
        //    48: ifnonnull       64
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aconst_null    
        //    59: areturn        
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload           5
        //    66: arraylength    
        //    67: iload           6
        //    69: ifeq            93
        //    72: ifne            90
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_V:[D
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           5
        //    92: arraylength    
        //    93: newarray        D
        //    95: astore          7
        //    97: iconst_0       
        //    98: istore          8
        //   100: iload           8
        //   102: aload           5
        //   104: arraylength    
        //   105: if_icmpge       176
        //   108: aload           5
        //   110: iload           8
        //   112: aaload         
        //   113: astore          9
        //   115: aload           7
        //   117: iload           6
        //   119: lload_1        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            130
        //   125: ifeq            178
        //   128: iload           8
        //   130: aload           9
        //   132: iload           6
        //   134: ifeq            164
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifnonnull       162
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: dload_3        
        //   155: goto            167
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload           9
        //   164: invokevirtual   java/lang/Double.doubleValue:()D
        //   167: dastore        
        //   168: iinc            8, 1
        //   171: iload           6
        //   173: ifne            100
        //   176: aload           7
        //   178: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     51     54     58     Ljava/lang/IllegalArgumentException;
        //  48     60     60     64     Ljava/lang/IllegalArgumentException;
        //  66     75     78     82     Ljava/lang/IllegalArgumentException;
        //  72     86     86     90     Ljava/lang/IllegalArgumentException;
        //  115    137    140    144    Ljava/lang/IllegalArgumentException;
        //  128    147    150    154    Ljava/lang/IllegalArgumentException;
        //  144    158    158    162    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public static Double[] Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final double[] array2 = (double[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        double[] array3;
                        try {
                            final double[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    double[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_A;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Double[] array5 = new Double[n3];
        int i = 0;
        Double[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = new Double(array2[i]);
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n < 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static float[] Vulcan_b(final Object[] array) {
        final Float[] array2 = (Float[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Float[] array3;
                        try {
                            final Float[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Float[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_M;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final float[] array5 = new float[n3];
        int i = 0;
        float[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n > 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static float[] Vulcan_B(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Float;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Float;
        //    24: invokevirtual   java/lang/Float.floatValue:()F
        //    27: fstore          4
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_2        
        //    34: lxor           
        //    35: lstore_2       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    39: istore          5
        //    41: aload_1        
        //    42: iload           5
        //    44: ifne            64
        //    47: ifnonnull       63
        //    50: goto            57
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aconst_null    
        //    58: areturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: iload           5
        //    67: ifne            90
        //    70: ifne            88
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_M:[F
        //    83: areturn        
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_1        
        //    89: arraylength    
        //    90: newarray        F
        //    92: astore          6
        //    94: iconst_0       
        //    95: istore          7
        //    97: iload           7
        //    99: aload_1        
        //   100: arraylength    
        //   101: if_icmpge       172
        //   104: aload_1        
        //   105: iload           7
        //   107: aaload         
        //   108: astore          8
        //   110: aload           6
        //   112: iload           5
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            125
        //   120: ifne            174
        //   123: iload           7
        //   125: aload           8
        //   127: iload           5
        //   129: ifne            160
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ifnonnull       158
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: fload           4
        //   151: goto            163
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload           8
        //   160: invokevirtual   java/lang/Float.floatValue:()F
        //   163: fastore        
        //   164: iinc            7, 1
        //   167: iload           5
        //   169: ifeq            97
        //   172: aload           6
        //   174: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     50     53     57     Ljava/lang/IllegalArgumentException;
        //  47     59     59     63     Ljava/lang/IllegalArgumentException;
        //  64     73     76     80     Ljava/lang/IllegalArgumentException;
        //  70     84     84     88     Ljava/lang/IllegalArgumentException;
        //  110    132    135    139    Ljava/lang/IllegalArgumentException;
        //  123    142    145    149    Ljava/lang/IllegalArgumentException;
        //  139    154    154    158    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0125:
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
    
    public static Float[] Vulcan_G(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final int vulcan_t = Vulcan_t() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        float[] array3;
                        try {
                            final float[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_t == 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    float[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_t == 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_n;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final Float[] array5 = new Float[n3];
        int i = 0;
        Float[] array6 = null;
    Label_0087:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_t;
                    if (n > 0L && n4 == 0) {
                        return array6;
                    }
                    array6[n4] = new Float(array2[i]);
                    ++i;
                    if (vulcan_t == 0) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static boolean[] Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean[] array2 = (Boolean[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final int vulcan_P = Vulcan_P() ? 1 : 0;
        int n3 = 0;
        Label_0079: {
            Label_0069: {
                int n2 = 0;
                Label_0053: {
                    Label_0046: {
                        Boolean[] array3;
                        try {
                            final Boolean[] array4;
                            array3 = (array4 = array2);
                            if (vulcan_P != 0) {
                                break Label_0053;
                            }
                            if (array3 == null) {
                                break Label_0046;
                            }
                            break Label_0046;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Boolean[] array4 = array2;
                    try {
                        n2 = (n3 = array4.length);
                        if (vulcan_P != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n2 == 0) {
                        return ac.vulcan.anticheat.Vulcan_B.Vulcan_Y;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            n3 = array2.length;
        }
        final boolean[] array5 = new boolean[n3];
        int i = 0;
        boolean[] array6 = null;
    Label_0086:
        while (i < array2.length) {
            try {
                do {
                    array6 = array5;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array6;
                    }
                    array6[n4] = array2[i];
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0086;
                } while (n < 0L);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array6;
    }
    
    public static boolean[] Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/Boolean;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Boolean;
        //    14: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    17: istore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_1       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    39: istore          5
        //    41: aload_3        
        //    42: iload           5
        //    44: ifne            64
        //    47: ifnonnull       63
        //    50: goto            57
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aconst_null    
        //    58: areturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_3        
        //    64: arraylength    
        //    65: iload           5
        //    67: ifne            90
        //    70: ifne            88
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_Y:[Z
        //    83: areturn        
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_3        
        //    89: arraylength    
        //    90: newarray        Z
        //    92: astore          6
        //    94: iconst_0       
        //    95: istore          7
        //    97: iload           7
        //    99: aload_3        
        //   100: arraylength    
        //   101: if_icmpge       172
        //   104: aload_3        
        //   105: iload           7
        //   107: aaload         
        //   108: astore          8
        //   110: aload           6
        //   112: iload           5
        //   114: lload_1        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: iflt            125
        //   120: ifne            174
        //   123: iload           7
        //   125: aload           8
        //   127: iload           5
        //   129: ifne            160
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ifnonnull       158
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: iload           4
        //   151: goto            163
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload           8
        //   160: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   163: bastore        
        //   164: iinc            7, 1
        //   167: iload           5
        //   169: ifeq            97
        //   172: aload           6
        //   174: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  41     50     53     57     Ljava/lang/IllegalArgumentException;
        //  47     59     59     63     Ljava/lang/IllegalArgumentException;
        //  64     73     76     80     Ljava/lang/IllegalArgumentException;
        //  70     84     84     88     Ljava/lang/IllegalArgumentException;
        //  110    132    135    139    Ljava/lang/IllegalArgumentException;
        //  123    142    145    149    Ljava/lang/IllegalArgumentException;
        //  139    154    154    158    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0125:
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
    
    public static Boolean[] Vulcan_a(final Object[] p0) {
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
        //    14: checkcast       [Z
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifne            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aconst_null    
        //    47: areturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_1        
        //    53: arraylength    
        //    54: iload           4
        //    56: ifne            79
        //    59: ifne            77
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_I:[Ljava/lang/Boolean;
        //    72: areturn        
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aload_1        
        //    78: arraylength    
        //    79: anewarray       Ljava/lang/Boolean;
        //    82: astore          5
        //    84: iconst_0       
        //    85: istore          6
        //    87: iload           6
        //    89: aload_1        
        //    90: arraylength    
        //    91: if_icmpge       145
        //    94: aload           5
        //    96: iload           4
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            109
        //   104: ifne            153
        //   107: iload           6
        //   109: aload_1        
        //   110: iload           6
        //   112: baload         
        //   113: ifeq            133
        //   116: goto            123
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   126: goto            136
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   136: aastore        
        //   137: iinc            6, 1
        //   140: iload           4
        //   142: ifeq            87
        //   145: lload_2        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            94
        //   151: aload           5
        //   153: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     48     48     52     Ljava/lang/IllegalArgumentException;
        //  53     62     65     69     Ljava/lang/IllegalArgumentException;
        //  59     73     73     77     Ljava/lang/IllegalArgumentException;
        //  94     116    119    123    Ljava/lang/IllegalArgumentException;
        //  107    129    129    133    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0109:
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
    
    public static boolean Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    Object[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_k(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    long[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] array2 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    int[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_O(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    short[] array3;
                    try {
                        array3 = array2;
                        if (vulcan_P) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (vulcan_P) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_T(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    char[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_t(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    byte[] array3;
                    try {
                        array3 = array2;
                        if (vulcan_P) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (vulcan_P) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_e(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    double[] array3;
                    try {
                        array3 = array2;
                        if (vulcan_P) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (vulcan_P) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_n(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final float[] array2 = (float[])array[2];
        final long n = ((long)intValue << 56 | (long)intValue2 << 32 >>> 8 | (long)(int)array[3] << 40 >>> 40) ^ ac.vulcan.anticheat.Vulcan_B.a;
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0108: {
            Label_0112: {
                Label_0092: {
                    float[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0092;
                        }
                        if (array3 == null) {
                            break Label_0108;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0112;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0108;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_r(final Object[] array) {
        final boolean[] array2 = (boolean[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0063: {
            Label_0067: {
                Label_0047: {
                    boolean[] array3;
                    try {
                        array3 = array2;
                        if (!vulcan_t) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0063;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        length = array3.length;
                        if (!vulcan_t) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0067;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0063;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0067: {
            Label_0047: {
                Object[] array3;
                try {
                    array3 = array2;
                    if (!vulcan_t) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (!vulcan_t) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final long[] array2 = (long[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                long[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_s(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                int[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                short[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_I(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0067: {
            Label_0047: {
                char[] array3;
                try {
                    array3 = array2;
                    if (!vulcan_t) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (!vulcan_t) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_G(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_t();
        int length = 0;
        Label_0067: {
            Label_0047: {
                byte[] array3;
                try {
                    array3 = array2;
                    if (!vulcan_t) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (!vulcan_t) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_H(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                double[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final float[] array2 = (float[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                float[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_C(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        int length = 0;
        Label_0067: {
            Label_0047: {
                boolean[] array3;
                try {
                    array3 = array2;
                    if (vulcan_P) {
                        break Label_0047;
                    }
                    if (array3 == null) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    length = array3.length;
                    if (vulcan_P) {
                        return length != 0;
                    }
                    if (length == 0) {
                        break Label_0067;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static Object[] Vulcan_b(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final Object[] array3 = (Object[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x2B8A43B2B84FL;
        final boolean vulcan_t = Vulcan_t();
        Object[] array6 = null;
        Label_0174: {
            Label_0115: {
                Object[] array5 = null;
                Label_0100: {
                    Label_0064: {
                        Object[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (!vulcan_t) {
                                break Label_0100;
                            }
                            if (array4 == null) {
                                break Label_0064;
                            }
                            break Label_0064;
                        }
                        catch (final ArrayStoreException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_a(new Object[] { array3, new Long(n) });
                            }
                        }
                        catch (final ArrayStoreException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (!vulcan_t) {
                            break Label_0174;
                        }
                        if (array5 == null) {
                            break Label_0115;
                        }
                        break Label_0115;
                    }
                    catch (final ArrayStoreException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_a(new Object[] { array2, new Long(n) });
                    }
                }
                catch (final ArrayStoreException ex4) {
                    throw a(ex4);
                }
            }
            array6 = (Object[])Array.newInstance(array2.getClass().getComponentType(), array2.length + array3.length);
        }
        final Object[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        try {
            System.arraycopy(array3, 0, array7, array2.length, array3.length);
        }
        catch (final ArrayStoreException ex5) {
            final Class<?> componentType = array2.getClass().getComponentType();
            final Class<?> componentType2 = array3.getClass().getComponentType();
            try {
                if (!componentType.isAssignableFrom(componentType2)) {
                    throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_B.b[6] + componentType2.getName() + ac.vulcan.anticheat.Vulcan_B.b[15] + componentType.getName());
                }
            }
            catch (final ArrayStoreException ex6) {
                throw a(ex6);
            }
            throw ex5;
        }
        return array7;
    }
    
    public static boolean[] Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final boolean[] array3 = (boolean[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x6FCBB3894ABEL;
        final boolean vulcan_t = Vulcan_t();
        boolean[] array6 = null;
        Label_0159: {
            Label_0116: {
                boolean[] array5 = null;
                Label_0101: {
                    Label_0063: {
                        boolean[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (!vulcan_t) {
                                break Label_0101;
                            }
                            if (array4 == null) {
                                break Label_0063;
                            }
                            break Label_0063;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_H(new Object[] { new Long(n), array3 });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (!vulcan_t) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0116;
                        }
                        break Label_0116;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_H(new Object[] { new Long(n), array2 });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new boolean[array2.length + array3.length];
        }
        final boolean[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static char[] Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final char[] array2 = (char[])array[1];
        final char[] array3 = (char[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x6A92BB3F9A77L;
        final boolean vulcan_P = Vulcan_P();
        char[] array6 = null;
        Label_0159: {
            Label_0115: {
                char[] array5 = null;
                Label_0100: {
                    Label_0064: {
                        char[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (vulcan_P) {
                                break Label_0100;
                            }
                            if (array4 == null) {
                                break Label_0064;
                            }
                            break Label_0064;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_p(new Object[] { array3, new Long(n) });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (vulcan_P) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0115;
                        }
                        break Label_0115;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_p(new Object[] { array2, new Long(n) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new char[array2.length + array3.length];
        }
        final char[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static byte[] Vulcan_z(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final byte[] array3 = (byte[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x5E1C7B73FEE9L;
        final boolean vulcan_P = Vulcan_P();
        byte[] array6 = null;
        Label_0159: {
            Label_0116: {
                byte[] array5 = null;
                Label_0101: {
                    Label_0063: {
                        byte[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (vulcan_P) {
                                break Label_0101;
                            }
                            if (array4 == null) {
                                break Label_0063;
                            }
                            break Label_0063;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_y(new Object[] { new Long(n), array3 });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (vulcan_P) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0116;
                        }
                        break Label_0116;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_y(new Object[] { new Long(n), array2 });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new byte[array2.length + array3.length];
        }
        final byte[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static short[] Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final short[] array3 = (short[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x7758F0090BD4L;
        final boolean vulcan_t = Vulcan_t();
        short[] array6 = null;
        Label_0159: {
            Label_0115: {
                short[] array5 = null;
                Label_0100: {
                    Label_0064: {
                        short[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (!vulcan_t) {
                                break Label_0100;
                            }
                            if (array4 == null) {
                                break Label_0064;
                            }
                            break Label_0064;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_M(new Object[] { new Long(n), array3 });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (!vulcan_t) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0115;
                        }
                        break Label_0115;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_M(new Object[] { new Long(n), array2 });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new short[array2.length + array3.length];
        }
        final short[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static int[] Vulcan_z(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final int[] array3 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x5A640776D761L;
        final boolean vulcan_P = Vulcan_P();
        int[] array6 = null;
        Label_0159: {
            Label_0115: {
                int[] array5 = null;
                Label_0100: {
                    Label_0064: {
                        int[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (vulcan_P) {
                                break Label_0100;
                            }
                            if (array4 == null) {
                                break Label_0064;
                            }
                            break Label_0064;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_v(new Object[] { new Long(n), array3 });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (vulcan_P) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0115;
                        }
                        break Label_0115;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_v(new Object[] { new Long(n), array2 });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new int[array2.length + array3.length];
        }
        final int[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static long[] Vulcan_k(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long longValue = (long)array[1];
        final long[] array3 = (long[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x4E817C14CFBCL;
        final boolean vulcan_P = Vulcan_P();
        long[] array6 = null;
        Label_0159: {
            Label_0115: {
                long[] array5 = null;
                Label_0100: {
                    Label_0064: {
                        long[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (vulcan_P) {
                                break Label_0100;
                            }
                            if (array4 == null) {
                                break Label_0064;
                            }
                            break Label_0064;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_t(new Object[] { new Long(n), array3 });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (vulcan_P) {
                            break Label_0159;
                        }
                        if (array5 == null) {
                            break Label_0115;
                        }
                        break Label_0115;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_t(new Object[] { new Long(n), array2 });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new long[array2.length + array3.length];
        }
        final long[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static float[] Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final float[] array2 = (float[])array[1];
        final float[] array3 = (float[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x50F7E751D288L;
        final boolean vulcan_t = Vulcan_t();
        float[] array6 = null;
        Label_0155: {
            Label_0113: {
                float[] array5 = null;
                Label_0098: {
                    Label_0062: {
                        float[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (!vulcan_t) {
                                break Label_0098;
                            }
                            if (array4 == null) {
                                break Label_0062;
                            }
                            break Label_0062;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_L(new Object[] { array3, new Long(n) });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (!vulcan_t) {
                            break Label_0155;
                        }
                        if (array5 == null) {
                            break Label_0113;
                        }
                        break Label_0113;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_L(new Object[] { array2, new Long(n) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new float[array2.length + array3.length];
        }
        final float[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static double[] Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final double[] array2 = (double[])array[1];
        final double[] array3 = (double[])array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x6B8466FC253CL;
        final boolean vulcan_P = Vulcan_P();
        double[] array6 = null;
        Label_0155: {
            Label_0113: {
                double[] array5 = null;
                Label_0098: {
                    Label_0062: {
                        double[] array4;
                        try {
                            array4 = (array5 = (array6 = array2));
                            if (vulcan_P) {
                                break Label_0098;
                            }
                            if (array4 == null) {
                                break Label_0062;
                            }
                            break Label_0062;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array4 == null) {
                                return Vulcan_k(new Object[] { array3, new Long(n) });
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array6 = (array5 = array3);
                    try {
                        if (vulcan_P) {
                            break Label_0155;
                        }
                        if (array5 == null) {
                            break Label_0113;
                        }
                        break Label_0113;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (array5 == null) {
                        return Vulcan_k(new Object[] { array2, new Long(n) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array6 = new double[array2.length + array3.length];
        }
        final double[] array7 = array6;
        System.arraycopy(array2, 0, array7, 0, array2.length);
        System.arraycopy(array3, 0, array7, array2.length, array3.length);
        return array7;
    }
    
    public static Object[] Vulcan_y(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Object;
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          35608257811405
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_2        
        //    47: iload           7
        //    49: ifne            87
        //    52: ifnull          79
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_2        
        //    63: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    66: lload_3        
        //    67: lconst_0       
        //    68: lcmp           
        //    69: iflt            80
        //    72: astore          8
        //    74: iload           7
        //    76: ifeq            180
        //    79: aload_1        
        //    80: goto            87
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: iload           7
        //    89: ifne            103
        //    92: ifnull          119
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_1        
        //   103: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   106: astore          8
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: ifle            119
        //   114: iload           7
        //   116: ifeq            180
        //   119: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_e:Ljava/lang/Class;
        //   122: iload           7
        //   124: ifne            172
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: ifnonnull       175
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   147: iconst_5       
        //   148: aaload         
        //   149: iconst_1       
        //   150: anewarray       Ljava/lang/Object;
        //   153: dup_x1         
        //   154: swap           
        //   155: iconst_0       
        //   156: swap           
        //   157: aastore        
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan__:([Ljava/lang/Object;)Ljava/lang/Class;
        //   161: dup            
        //   162: putstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_e:Ljava/lang/Class;
        //   165: goto            172
        //   168: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: goto            178
        //   175: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_e:Ljava/lang/Class;
        //   178: astore          8
        //   180: aload_2        
        //   181: lload           5
        //   183: aload           8
        //   185: iconst_3       
        //   186: anewarray       Ljava/lang/Object;
        //   189: dup_x1         
        //   190: swap           
        //   191: iconst_2       
        //   192: swap           
        //   193: aastore        
        //   194: dup_x2         
        //   195: dup_x2         
        //   196: pop            
        //   197: new             Ljava/lang/Long;
        //   200: dup_x2         
        //   201: dup_x2         
        //   202: pop            
        //   203: invokespecial   java/lang/Long.<init>:(J)V
        //   206: iconst_1       
        //   207: swap           
        //   208: aastore        
        //   209: dup_x1         
        //   210: swap           
        //   211: iconst_0       
        //   212: swap           
        //   213: aastore        
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_z:([Ljava/lang/Object;)Ljava/lang/Object;
        //   217: checkcast       [Ljava/lang/Object;
        //   220: checkcast       [Ljava/lang/Object;
        //   223: astore          9
        //   225: aload           9
        //   227: aload           9
        //   229: arraylength    
        //   230: iconst_1       
        //   231: isub           
        //   232: aload_1        
        //   233: aastore        
        //   234: aload           9
        //   236: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  46     55     58     62     Ljava/lang/IllegalArgumentException;
        //  74     80     83     87     Ljava/lang/IllegalArgumentException;
        //  87     95     98     102    Ljava/lang/IllegalArgumentException;
        //  108    127    130    134    Ljava/lang/IllegalArgumentException;
        //  119    137    140    144    Ljava/lang/IllegalArgumentException;
        //  134    165    168    172    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0119:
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
    
    public static boolean[] Vulcan_j(final Object[] array) {
        final boolean[] array2 = (boolean[])array[0];
        final boolean booleanValue = (boolean)array[1];
        final boolean[] array3 = (boolean[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x789ABFE1AF31L), Boolean.TYPE });
        array3[array3.length - 1] = booleanValue;
        return array3;
    }
    
    public static byte[] Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final int intValue = (int)array[2];
        final byte[] array3 = (byte[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x32E235A21D6L), Byte.TYPE });
        array3[array3.length - 1] = (byte)intValue;
        return array3;
    }
    
    public static char[] Vulcan_V(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final int intValue = (int)array[1];
        final char[] array3 = (char[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x5825D1134F09L), Character.TYPE });
        array3[array3.length - 1] = (char)intValue;
        return array3;
    }
    
    public static double[] Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        final double[] array2 = (double[])array[1];
        final double doubleValue = (double)array[2];
        final double[] array3 = (double[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x31A49A4CCABEL), Double.TYPE });
        array3[array3.length - 1] = doubleValue;
        return array3;
    }
    
    public static float[] Vulcan_D(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long longValue = (long)array[1];
        final float floatValue = (float)array[2];
        final float[] array3 = (float[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x78FAB2ABA2F2L), Float.TYPE });
        array3[array3.length - 1] = floatValue;
        return array3;
    }
    
    public static int[] Vulcan_f(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int[] array3 = (int[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x19E5A55FC396L), Integer.TYPE });
        array3[array3.length - 1] = intValue;
        return array3;
    }
    
    public static long[] Vulcan_H(final Object[] array) {
        final long longValue = (long)array[0];
        final long[] array2 = (long[])array[1];
        final long longValue2 = (long)array[2];
        final long[] array3 = (long[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x7FCD2CE8C47AL), Long.TYPE });
        array3[array3.length - 1] = longValue2;
        return array3;
    }
    
    public static short[] Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final short[] array2 = (short[])array[1];
        final int intValue = (int)array[2];
        final short[] array3 = (short[])Vulcan_z(new Object[] { array2, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x342B0100BF31L), Short.TYPE });
        array3[array3.length - 1] = (short)intValue;
        return array3;
    }
    
    private static Object Vulcan_z(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final Class componentType = (Class)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        Object o2 = null;
        Label_0088: {
            try {
                o2 = o;
                if (vulcan_P) {
                    return o2;
                }
                if (o2 == null) {
                    break Label_0088;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final int length = Array.getLength(o);
            final Object instance = Array.newInstance(o.getClass().getComponentType(), length + 1);
            System.arraycopy(o, 0, instance, 0, length);
            return instance;
        }
        Array.newInstance(componentType, 1);
        return o2;
    }
    
    public static Object[] Vulcan_L(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final Object o = array[3];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue ^ 0x75D5EBE2DCF3L;
        final boolean vulcan_P = Vulcan_P();
        Object o4 = null;
        Label_0108: {
            Label_0091: {
                Label_0089: {
                    try {
                        final Object o3;
                        final Object o2 = o3 = (o4 = array2);
                        if (vulcan_P) {
                            break Label_0091;
                        }
                        if (o2 == null) {
                            break Label_0089;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    final Class<?> clazz = array2.getClass().getComponentType();
                    return (Object[])Vulcan_O(new Object[] { array2, new Integer(intValue), o, clazz, new Long(n) });
                }
                Object o3;
                o4 = (o3 = o);
                try {
                    if (vulcan_P) {
                        break Label_0108;
                    }
                    if (o3 == null) {
                        return new Object[] { null };
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            o4 = o;
        }
        final Class<?> clazz = o4.getClass();
        return (Object[])Vulcan_O(new Object[] { array2, new Integer(intValue), o, clazz, new Long(n) });
    }
    
    public static boolean[] Vulcan_M(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final int intValue = (int)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        return (boolean[])Vulcan_O(new Object[] { array2, new Integer(intValue), Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0xCF9D92B9C86L), new Boolean(booleanValue) }), Boolean.TYPE, new Long(n ^ 0x4E4F426E8EA6L) });
    }
    
    public static char[] Vulcan_R(final Object[] array) {
        return (char[])Vulcan_O(new Object[] { array[0], new Integer((int)array[1]), new Character((char)(int)array[3]), Character.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x876F70FBF9L) });
    }
    
    public static byte[] Vulcan_I(final Object[] array) {
        return (byte[])Vulcan_O(new Object[] { array[0], new Integer((int)array[1]), new Byte((byte)(int)array[3]), Byte.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x5263ABC9A5ADL) });
    }
    
    public static short[] Vulcan_a(final Object[] array) {
        return (short[])Vulcan_O(new Object[] { array[0], new Integer((int)array[2]), new Short((short)(int)array[3]), Short.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x4D75D95735AL) });
    }
    
    public static int[] Vulcan_h(final Object[] array) {
        return (int[])Vulcan_O(new Object[] { array[1], new Integer((int)array[2]), new Integer((int)array[3]), Integer.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x72412294D6F6L) });
    }
    
    public static long[] Vulcan_C(final Object[] array) {
        return (long[])Vulcan_O(new Object[] { array[0], new Integer((int)array[1]), new Long((long)array[2]), Long.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[3] ^ 0x73CA06A93D53L) });
    }
    
    public static float[] Vulcan_r(final Object[] array) {
        return (float[])Vulcan_O(new Object[] { array[0], new Integer((int)array[2]), new Float((float)array[3]), Float.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x1BAD6C8920A2L) });
    }
    
    public static double[] Vulcan_v(final Object[] array) {
        return (double[])Vulcan_O(new Object[] { array[0], new Integer((int)array[2]), new Double((double)array[3]), Double.TYPE, new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x341600A61CE9L) });
    }
    
    private static Object Vulcan_O(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Object;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Class;
        //    32: astore_2       
        //    33: dup            
        //    34: iconst_4       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Long;
        //    39: invokevirtual   java/lang/Long.longValue:()J
        //    42: lstore          5
        //    44: pop            
        //    45: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    48: lload           5
        //    50: lxor           
        //    51: lstore          5
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    56: istore          7
        //    58: aload_1        
        //    59: iload           7
        //    61: ifeq            148
        //    64: ifnonnull       147
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: iload           4
        //    76: ifeq            130
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: new             Ljava/lang/IndexOutOfBoundsException;
        //    89: dup            
        //    90: new             Ljava/lang/StringBuffer;
        //    93: dup            
        //    94: invokespecial   java/lang/StringBuffer.<init>:()V
        //    97: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   100: bipush          7
        //   102: aaload         
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: iload           4
        //   108: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   111: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   114: iconst_3       
        //   115: aaload         
        //   116: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   119: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   122: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //   125: athrow         
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: aload_2        
        //   131: iconst_1       
        //   132: invokestatic    java/lang/reflect/Array.newInstance:(Ljava/lang/Class;I)Ljava/lang/Object;
        //   135: astore          8
        //   137: aload           8
        //   139: iconst_0       
        //   140: aload_3        
        //   141: invokestatic    java/lang/reflect/Array.set:(Ljava/lang/Object;ILjava/lang/Object;)V
        //   144: aload           8
        //   146: areturn        
        //   147: aload_1        
        //   148: invokestatic    java/lang/reflect/Array.getLength:(Ljava/lang/Object;)I
        //   151: istore          8
        //   153: iload           4
        //   155: lload           5
        //   157: lconst_0       
        //   158: lcmp           
        //   159: ifle            188
        //   162: iload           7
        //   164: ifeq            188
        //   167: iload           8
        //   169: if_icmpgt       191
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: iload           4
        //   181: goto            188
        //   184: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: ifge            240
        //   191: new             Ljava/lang/IndexOutOfBoundsException;
        //   194: dup            
        //   195: new             Ljava/lang/StringBuffer;
        //   198: dup            
        //   199: invokespecial   java/lang/StringBuffer.<init>:()V
        //   202: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   205: bipush          11
        //   207: aaload         
        //   208: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   211: iload           4
        //   213: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   216: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   219: iconst_0       
        //   220: aaload         
        //   221: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   224: iload           8
        //   226: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   229: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   232: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //   235: athrow         
        //   236: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: aload_2        
        //   241: iload           8
        //   243: iconst_1       
        //   244: iadd           
        //   245: invokestatic    java/lang/reflect/Array.newInstance:(Ljava/lang/Class;I)Ljava/lang/Object;
        //   248: astore          9
        //   250: aload_1        
        //   251: iconst_0       
        //   252: aload           9
        //   254: iconst_0       
        //   255: iload           4
        //   257: invokestatic    java/lang/System.arraycopy:(Ljava/lang/Object;ILjava/lang/Object;II)V
        //   260: aload           9
        //   262: iload           7
        //   264: lload           5
        //   266: lconst_0       
        //   267: lcmp           
        //   268: ifle            276
        //   271: ifeq            320
        //   274: iload           4
        //   276: aload_3        
        //   277: invokestatic    java/lang/reflect/Array.set:(Ljava/lang/Object;ILjava/lang/Object;)V
        //   280: iload           4
        //   282: iload           8
        //   284: if_icmpge       318
        //   287: goto            294
        //   290: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: aload_1        
        //   295: iload           4
        //   297: aload           9
        //   299: iload           4
        //   301: iconst_1       
        //   302: iadd           
        //   303: iload           8
        //   305: iload           4
        //   307: isub           
        //   308: invokestatic    java/lang/System.arraycopy:(Ljava/lang/Object;ILjava/lang/Object;II)V
        //   311: goto            318
        //   314: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: aload           9
        //   320: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  58     67     70     74     Ljava/lang/IllegalArgumentException;
        //  64     79     82     86     Ljava/lang/IllegalArgumentException;
        //  74     126    126    130    Ljava/lang/IllegalArgumentException;
        //  153    172    175    179    Ljava/lang/IllegalArgumentException;
        //  167    181    184    188    Ljava/lang/IllegalArgumentException;
        //  188    236    236    240    Ljava/lang/IllegalArgumentException;
        //  250    287    290    294    Ljava/lang/IllegalArgumentException;
        //  274    311    314    318    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0074:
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
    
    public static Object[] Vulcan_i(final Object[] array) {
        return (Object[])Vulcan_w(new Object[] { array[1], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x7030DE617BFEL) });
    }
    
    public static Object[] Vulcan_E(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final Object o = array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x55AD4E2DEE51L;
        final long value2 = n ^ 0x5254864C5C87L;
        final int vulcan_R = Vulcan_R(new Object[] { array2, o, new Long(n ^ 0x38C6DCFFBCA5L) });
        try {
            if (vulcan_R == -1) {
                return Vulcan_a(new Object[] { array2, new Long(value2) });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_i(new Object[] { new Long(value), array2, new Integer(vulcan_R) });
    }
    
    public static boolean[] Vulcan_p(final Object[] array) {
        return (boolean[])Vulcan_w(new Object[] { array[0], new Integer((int)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x64E105630AEAL) });
    }
    
    public static boolean[] Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final long value = n ^ 0x5698724D34B6L;
        final long value2 = n ^ 0x6E769DFDD4AEL;
        final int vulcan_S = Vulcan_S(new Object[] { array2, new Boolean(booleanValue), new Long(n ^ 0x4BEB7EE53908L) });
        try {
            if (vulcan_S == -1) {
                return Vulcan_H(new Object[] { new Long(value), array2 });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_p(new Object[] { array2, new Integer(vulcan_S), new Long(value2) });
    }
    
    public static byte[] Vulcan_B(final Object[] array) {
        return (byte[])Vulcan_w(new Object[] { array[0], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x42F7B1C9117EL) });
    }
    
    public static byte[] Vulcan_V(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ longValue;
        final long value = n ^ 0x128F5FAFA31AL;
        final long value2 = n ^ 0x6CD788EE3EFFL;
        final int vulcan_G = Vulcan_G(new Object[] { array2, new Long(n ^ 0x38F75BDF8AEBL), new Integer(intValue) });
        try {
            if (vulcan_G == -1) {
                return Vulcan_y(new Object[] { new Long(value2), array2 });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_B(new Object[] { array2, new Long(value), new Integer(vulcan_G) });
    }
    
    public static char[] Vulcan_l(final Object[] array) {
        return (char[])Vulcan_w(new Object[] { array[0], new Integer((int)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x3EA657CC1BC4L) });
    }
    
    public static char[] Vulcan_B(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final int intValue = (int)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x2D97B8405993L;
        final long value2 = n ^ 0x7589531E6A87L;
        final long value3 = n ^ 0x2FCDF28848BBL;
        final int vulcan_s = Vulcan_s(new Object[] { array2, new Integer(intValue), new Long(value) });
        try {
            if (vulcan_s == -1) {
                return Vulcan_p(new Object[] { array2, new Long(value3) });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_l(new Object[] { array2, new Integer(vulcan_s), new Long(value2) });
    }
    
    public static double[] Vulcan_m(final Object[] array) {
        return (double[])Vulcan_w(new Object[] { array[0], new Integer((int)array[1]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2] ^ 0x700B45260F1AL) });
    }
    
    public static double[] Vulcan_h(final Object[] array) {
        final int intValue = (int)array[0];
        final double[] array2 = (double[])array[1];
        final double doubleValue = (double)array[2];
        final long n = ((long)intValue << 48 | (long)(int)array[3] << 48 >>> 16 | (long)(int)array[4] << 32 >>> 32) ^ ac.vulcan.anticheat.Vulcan_B.a;
        final long value = n ^ 0x1B6464027866L;
        final long value2 = n ^ 0x212429C885DCL;
        final long value3 = n ^ 0x55ECDDAE3A32L;
        final int vulcan_U = Vulcan_U(new Object[] { array2, new Long(value), new Double(doubleValue) });
        try {
            if (vulcan_U == -1) {
                return Vulcan_k(new Object[] { array2, new Long(value2) });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_m(new Object[] { array2, new Integer(vulcan_U), new Long(value3) });
    }
    
    public static float[] Vulcan_n(final Object[] array) {
        return (float[])Vulcan_w(new Object[] { array[0], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x6669B743160FL) });
    }
    
    public static float[] Vulcan_c(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final float floatValue = (float)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x58FB7C8D4549L;
        final long value2 = n ^ 0x7B03923244F9L;
        final int vulcan_r = Vulcan_r(new Object[] { array2, new Long(n ^ 0x7AEDFB41672FL), new Float(floatValue) });
        try {
            if (vulcan_r == -1) {
                return Vulcan_L(new Object[] { array2, new Long(value) });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_n(new Object[] { array2, new Long(value2), new Integer(vulcan_r) });
    }
    
    public static int[] Vulcan_Z(final Object[] array) {
        return (int[])Vulcan_w(new Object[] { array[0], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x12C4D657ED3AL) });
    }
    
    public static int[] Vulcan_m(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final int intValue = (int)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x45EFAF26D2C7L;
        final long value2 = n ^ 0x441D86393194L;
        final int vulcan_F = Vulcan_F(new Object[] { array2, new Long(n ^ 0x7FE77D84290DL), new Integer(intValue) });
        try {
            if (vulcan_F == -1) {
                return Vulcan_v(new Object[] { new Long(value2), array2 });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_Z(new Object[] { array2, new Long(value), new Integer(vulcan_F) });
    }
    
    public static long[] Vulcan_E(final Object[] array) {
        return (long[])Vulcan_w(new Object[] { array[1], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[0] ^ 0x7872F5CA2E3CL) });
    }
    
    public static long[] Vulcan_L(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long longValue = (long)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x434FEC92B877L;
        final long value2 = n ^ 0x46DC68EDE727L;
        final long value3 = n ^ 0x725330665EBAL;
        final int vulcan_i = Vulcan_i(new Object[] { new Long(value2), array2, new Long(longValue) });
        try {
            if (vulcan_i == -1) {
                return Vulcan_t(new Object[] { new Long(value3), array2 });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_E(new Object[] { new Long(value), array2, new Integer(vulcan_i) });
    }
    
    public static short[] Vulcan_H(final Object[] array) {
        return (short[])Vulcan_w(new Object[] { array[0], new Integer((int)array[2]), new Long(ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[1] ^ 0x1533FCFBBF98L) });
    }
    
    public static short[] Vulcan_t(final Object[] array) {
        final short[] array2 = (short[])array[0];
        final int intValue = (int)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_B.a ^ (long)array[2];
        final long value = n ^ 0x16082B82AE63L;
        final long value2 = n ^ 0x2BBC1D76E65L;
        final long value3 = n ^ 0x73E4A3DD9CC9L;
        final int vulcan_z = Vulcan_z(new Object[] { new Long(value), array2, new Integer(intValue) });
        try {
            if (vulcan_z == -1) {
                return Vulcan_M(new Object[] { new Long(value3), array2 });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_H(new Object[] { array2, new Long(value2), new Integer(vulcan_z) });
    }
    
    private static Object Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_1       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_B.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: lload_1        
        //    37: dup2           
        //    38: ldc2_w          28598726944317
        //    41: lxor           
        //    42: lstore          5
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    48: aload           4
        //    50: lload           5
        //    52: iconst_2       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: new             Ljava/lang/Long;
        //    62: dup_x2         
        //    63: dup_x2         
        //    64: pop            
        //    65: invokespecial   java/lang/Long.<init>:(J)V
        //    68: iconst_1       
        //    69: swap           
        //    70: aastore        
        //    71: dup_x1         
        //    72: swap           
        //    73: iconst_0       
        //    74: swap           
        //    75: aastore        
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_l:([Ljava/lang/Object;)I
        //    79: istore          8
        //    81: istore          7
        //    83: iload_3        
        //    84: iload           7
        //    86: ifne            100
        //    89: iflt            105
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: iload_3        
        //   100: iload           8
        //   102: if_icmplt       154
        //   105: new             Ljava/lang/IndexOutOfBoundsException;
        //   108: dup            
        //   109: new             Ljava/lang/StringBuffer;
        //   112: dup            
        //   113: invokespecial   java/lang/StringBuffer.<init>:()V
        //   116: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   119: bipush          11
        //   121: aaload         
        //   122: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   125: iload_3        
        //   126: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   129: getstatic       ac/vulcan/anticheat/Vulcan_B.b:[Ljava/lang/String;
        //   132: bipush          10
        //   134: aaload         
        //   135: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   138: iload           8
        //   140: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   143: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   146: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //   149: athrow         
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload           4
        //   156: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   159: invokevirtual   java/lang/Class.getComponentType:()Ljava/lang/Class;
        //   162: iload           8
        //   164: iconst_1       
        //   165: isub           
        //   166: invokestatic    java/lang/reflect/Array.newInstance:(Ljava/lang/Class;I)Ljava/lang/Object;
        //   169: astore          9
        //   171: aload           4
        //   173: iload           7
        //   175: lload_1        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: ifle            185
        //   181: ifne            233
        //   184: iconst_0       
        //   185: aload           9
        //   187: iconst_0       
        //   188: iload_3        
        //   189: invokestatic    java/lang/System.arraycopy:(Ljava/lang/Object;ILjava/lang/Object;II)V
        //   192: iload_3        
        //   193: iload           8
        //   195: iconst_1       
        //   196: isub           
        //   197: if_icmpge       231
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload           4
        //   209: iload_3        
        //   210: iconst_1       
        //   211: iadd           
        //   212: aload           9
        //   214: iload_3        
        //   215: iload           8
        //   217: iload_3        
        //   218: isub           
        //   219: iconst_1       
        //   220: isub           
        //   221: invokestatic    java/lang/System.arraycopy:(Ljava/lang/Object;ILjava/lang/Object;II)V
        //   224: goto            231
        //   227: invokestatic    ac/vulcan/anticheat/Vulcan_B.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: aload           9
        //   233: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  83     92     95     99     Ljava/lang/IllegalArgumentException;
        //  100    150    150    154    Ljava/lang/IllegalArgumentException;
        //  171    200    203    207    Ljava/lang/IllegalArgumentException;
        //  184    224    227    231    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0185:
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
    
    static Class Vulcan__(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(me.frep.vulcan.spigot.Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(-3709297122832755548L, 1427265291207279874L, null).a(130643993846193L);
        final String[] b2 = new String[16];
        int n = 0;
        final String s;
        final int length = (s = "J=\u00132]x{\u000e'\u007f\u0003J=x\u0003J=x\u000bJ=\u00132]x{\u000e'\u007fg\u001a2u:wrm}\u0007d\u007f:Fl{Fs0#\u0013}jFs*;_\u0010\f|)6\u001dsn\bzq\u0018Quj\u0005i\r%|19\\k/\u0015i0%V?\u0007/s;2K%/\u001bA1\u007f?Rl/\u0007=32]x{\u000e=32@l/\u0012u>9\u0013-,A1\u007f>@?a\u0003t+?Vm/\t{\u007f#JojFP>'\u001dZa\u0012o&w]p}F|1wrm}\u0007d\nJ=\u00132]x{\u000e'\u007f\u0007/s;2K%/\u0002\u001d`\u000e'o-6J?j\nx22]k/").length();
        int char1 = 10;
        final boolean b3 = true;
        int index = -1;
        Vulcan_K(b3);
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 40);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0180: {
                    if (length2 > 1) {
                        break Label_0180;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 78;
                            case 1 -> 53;
                            case 2 -> 119;
                            case 3 -> 127;
                            case 4 -> 27;
                            case 5 -> 55;
                            default -> 39;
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
        final int length3 = (s3 = "#k)2N;n\u000e|66Yo+\u0010Bp5sVu+\u0003k)2N;d\u00049").length();
        int char2 = 14;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 44);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0376: {
                    if (length4 > 1) {
                        break Label_0376;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 78;
                            case 1 -> 53;
                            case 2 -> 119;
                            case 3 -> 127;
                            case 4 -> 27;
                            case 5 -> 55;
                            default -> 39;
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
        Vulcan_m = new Object[0];
        Vulcan_z = new Class[0];
        Vulcan_g = new String[0];
        Vulcan_P = new long[0];
        Vulcan_U = new Long[0];
        Vulcan_u = new int[0];
        Vulcan_t = new Integer[0];
        Vulcan_B = new short[0];
        Vulcan_W = new Short[0];
        Vulcan_p = new byte[0];
        Vulcan_N = new Byte[0];
        Vulcan_V = new double[0];
        Vulcan_A = new Double[0];
        Vulcan_M = new float[0];
        Vulcan_n = new Float[0];
        Vulcan_Y = new boolean[0];
        Vulcan_I = new Boolean[0];
        Vulcan_o = new char[0];
        Vulcan_K = new Character[0];
    }
    
    public static void Vulcan_K(final boolean vulcan_L) {
        ac.vulcan.anticheat.Vulcan_B.Vulcan_L = vulcan_L;
    }
    
    public static boolean Vulcan_t() {
        return ac.vulcan.anticheat.Vulcan_B.Vulcan_L;
    }
    
    public static boolean Vulcan_P() {
        final boolean vulcan_t = Vulcan_t();
        try {
            if (!vulcan_t) {
                return true;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
