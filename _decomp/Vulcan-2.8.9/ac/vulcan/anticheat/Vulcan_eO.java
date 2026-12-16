// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Locale;
import java.util.Collection;
import java.util.Iterator;

public class Vulcan_eo
{
    public static final String Vulcan_x = "";
    public static final int Vulcan_D = -1;
    private static final int Vulcan_t = 8192;
    private static final long a;
    private static final String[] b;
    
    public static boolean Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        int length = 0;
        Label_0065: {
            Label_0069: {
                Label_0047: {
                    String s2;
                    try {
                        s2 = s;
                        if (vulcan_P) {
                            break Label_0047;
                        }
                        if (s2 == null) {
                            break Label_0065;
                        }
                    }
                    catch (final IllegalStateException ex) {
                        throw a(ex);
                    }
                    try {
                        length = s2.length();
                        if (vulcan_P) {
                            return length != 0;
                        }
                        if (length != 0) {
                            break Label_0069;
                        }
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0065;
            }
            return length != 0;
        }
        return length != 0;
    }
    
    public static boolean Vulcan_W(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan_eo.a ^ (long)array[1] ^ 0x61509898CB7AL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean vulcan_a = false;
        Label_0088: {
            try {
                vulcan_a = Vulcan_a(new Object[] { new Long(value), s });
                if (vulcan_P) {
                    return vulcan_a;
                }
                if (vulcan_a) {
                    break Label_0088;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return vulcan_a;
        }
        return vulcan_a;
    }
    
    public static boolean Vulcan_N(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            47
        //    36: ifnull          68
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_3        
        //    47: invokevirtual   java/lang/String.length:()I
        //    50: dup            
        //    51: istore          5
        //    53: iload           4
        //    55: ifeq            75
        //    58: ifne            74
        //    61: goto            68
        //    64: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    67: athrow         
        //    68: iconst_1       
        //    69: ireturn        
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: iconst_0       
        //    75: istore          6
        //    77: iload           6
        //    79: iload           5
        //    81: if_icmpge       136
        //    84: aload_3        
        //    85: iload           6
        //    87: invokevirtual   java/lang/String.charAt:(I)C
        //    90: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //    93: iload           4
        //    95: lload_1        
        //    96: lconst_0       
        //    97: lcmp           
        //    98: iflt            106
        //   101: ifeq            143
        //   104: iload           4
        //   106: ifeq            127
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: ifne            128
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: iconst_0       
        //   127: ireturn        
        //   128: iinc            6, 1
        //   131: iload           4
        //   133: ifne            77
        //   136: lload_1        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            84
        //   142: iconst_1       
        //   143: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  53     61     64     68     Ljava/lang/IllegalStateException;
        //  58     70     70     74     Ljava/lang/IllegalStateException;
        //  84     109    112    116    Ljava/lang/IllegalStateException;
        //  104    119    122    126    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0106:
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
    
    public static boolean Vulcan_K(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan_eo.a ^ (long)array[1] ^ 0x6E18876C8BD4L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean vulcan_N = false;
        Label_0088: {
            try {
                vulcan_N = Vulcan_N(new Object[] { s, new Long(value) });
                if (!vulcan_t) {
                    return vulcan_N;
                }
                if (vulcan_N) {
                    break Label_0088;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return vulcan_N;
        }
        return vulcan_N;
    }
    
    public static String Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_P) {
                    return s3.trim();
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return "";
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return s3.trim();
    }
    
    public static String Vulcan_fh(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (!vulcan_t) {
                    return s3.trim();
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return s3.trim();
    }
    
    public static String Vulcan_D(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final long value = n ^ 0x5D50BAD33070L;
        final long value2 = n ^ 0x2477436FE56DL;
        final String vulcan_fh = Vulcan_fh(new Object[] { new Long(value), s });
        try {
            if (Vulcan_a(new Object[] { new Long(value2), vulcan_fh })) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return vulcan_fh;
    }
    
    public static String Vulcan_fx(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (!vulcan_t) {
                    return s3.trim();
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return "";
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return s3.trim();
    }
    
    public static String Vulcan_c(final Object[] array) {
        return Vulcan_i(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x7BE9246D59BL), array[1], null });
    }
    
    public static String Vulcan_fN(final Object[] array) {
        String s = (String)array[0];
        final long value = Vulcan_eo.a ^ (long)array[1] ^ 0x2AAF8997F27FL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0099: {
            Label_0055: {
                String s2;
                try {
                    final String vulcan_i;
                    s2 = (vulcan_i = s);
                    if (!vulcan_t) {
                        break Label_0099;
                    }
                    if (s2 == null) {
                        break Label_0055;
                    }
                    break Label_0055;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        return null;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            String vulcan_i;
            s = (vulcan_i = Vulcan_i(new Object[] { new Long(value), s, null }));
            try {
                if (vulcan_i.length() == 0) {
                    return null;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        return s;
    }
    
    public static String Vulcan_C(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1] ^ 0x74698852AE6L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0055: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_P) {
                    return Vulcan_i(new Object[] { new Long(n), s3, null });
                }
                if (s2 == null) {
                    break Label_0055;
                }
                break Label_0055;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return "";
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return Vulcan_i(new Object[] { new Long(n), s3, null });
    }
    
    public static String Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long value = n2 ^ 0x3D47288E2F46L;
        final long n3 = n2 ^ 0x6790094F5FAFL;
        final long value2 = n2 ^ 0x87A271A93A2L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0120: {
            String s3;
            try {
                final String vulcan_w;
                s3 = (vulcan_w = s);
                if (vulcan_P) {
                    return vulcan_w;
                }
                final long n4 = n3;
                final int n5 = 2;
                final Object[] array5;
                final Object[] array4;
                final Object[] array3;
                final Object[] array2 = array3 = (array4 = (array5 = new Object[n5]));
                final int n6 = 1;
                array3[n6] = s3;
                final Long n7 = new Long(n4);
                final int n8 = 0;
                array2[n8] = n7;
                final long n9 = n;
                final long n10 = 0L;
                final long n11 = lcmp(n9, n10);
                if (n11 <= 0) {
                    return Vulcan_w(array5);
                }
                final boolean b = Vulcan_a(array4);
                if (b) {
                    return s;
                }
                break Label_0120;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final long n4 = n3;
                final int n5 = 2;
                final Object[] array5;
                final Object[] array4;
                final Object[] array3;
                final Object[] array2 = array3 = (array4 = (array5 = new Object[n5]));
                final int n6 = 1;
                array3[n6] = s3;
                final Long n7 = new Long(n4);
                final int n8 = 0;
                array2[n8] = n7;
                final long n9 = n;
                final long n10 = 0L;
                final long n11 = lcmp(n9, n10);
                if (n11 <= 0) {
                    return Vulcan_w(array5);
                }
                final boolean b = Vulcan_a(array4);
                if (b) {
                    return s;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final String vulcan_p = Vulcan_p(new Object[] { new Long(value), s, s2 });
        final String s4 = s2;
        Object[] array5;
        final Object[] array6 = array5 = new Object[] { null, null, new Long(value2) };
        array6[1] = s4;
        array6[0] = vulcan_p;
        return Vulcan_w(array5);
    }
    
    public static String Vulcan_p(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    35: istore          5
        //    37: aload_2        
        //    38: iload           5
        //    40: ifeq            76
        //    43: ifnull          75
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_2        
        //    54: invokevirtual   java/lang/String.length:()I
        //    57: dup            
        //    58: istore          6
        //    60: iload           5
        //    62: ifeq            78
        //    65: ifne            77
        //    68: goto            75
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload_2        
        //    76: areturn        
        //    77: iconst_0       
        //    78: istore          7
        //    80: aload_1        
        //    81: lload_3        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: iflt            180
        //    87: iload           5
        //    89: ifeq            180
        //    92: ifnonnull       179
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: iload           7
        //   104: iload           6
        //   106: if_icmpeq       283
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_2        
        //   117: iload           7
        //   119: iload           5
        //   121: lload_3        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: ifle            132
        //   127: ifeq            286
        //   130: iload           5
        //   132: ifeq            286
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: invokevirtual   java/lang/String.charAt:(I)C
        //   145: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   148: ifeq            283
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: iinc            7, 1
        //   161: iload           5
        //   163: ifne            102
        //   166: lload_3        
        //   167: lconst_0       
        //   168: lcmp           
        //   169: ifle            116
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_1        
        //   180: invokevirtual   java/lang/String.length:()I
        //   183: iload           5
        //   185: lload_3        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: ifle            214
        //   191: ifeq            212
        //   194: ifne            210
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   203: athrow         
        //   204: aload_2        
        //   205: areturn        
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: iload           7
        //   212: iload           6
        //   214: if_icmpeq       283
        //   217: aload_1        
        //   218: aload_2        
        //   219: iload           7
        //   221: invokevirtual   java/lang/String.charAt:(I)C
        //   224: iload           5
        //   226: ifeq            286
        //   229: goto            236
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: iload           5
        //   238: ifeq            286
        //   241: goto            248
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: invokevirtual   java/lang/String.indexOf:(I)I
        //   251: iconst_m1      
        //   252: if_icmpeq       283
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: iinc            7, 1
        //   265: iload           5
        //   267: ifne            210
        //   270: lload_3        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: ifle            283
        //   276: goto            283
        //   279: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: aload_2        
        //   284: iload           7
        //   286: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   289: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  37     46     49     53     Ljava/lang/IllegalStateException;
        //  60     68     71     75     Ljava/lang/IllegalStateException;
        //  80     95     98     102    Ljava/lang/IllegalStateException;
        //  92     109    112    116    Ljava/lang/IllegalStateException;
        //  116    135    138    142    Ljava/lang/IllegalStateException;
        //  130    151    154    158    Ljava/lang/IllegalStateException;
        //  142    166    175    179    Ljava/lang/IllegalStateException;
        //  180    197    200    204    Ljava/lang/IllegalStateException;
        //  194    206    206    210    Ljava/lang/IllegalStateException;
        //  212    229    232    236    Ljava/lang/IllegalStateException;
        //  217    241    244    248    Ljava/lang/IllegalStateException;
        //  236    255    258    262    Ljava/lang/IllegalStateException;
        //  248    270    279    283    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0132:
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
    
    public static String Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore_1       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifne            80
        //    45: ifnull          78
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload           4
        //    57: iload           5
        //    59: ifne            80
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: invokevirtual   java/lang/String.length:()I
        //    72: dup            
        //    73: istore          6
        //    75: ifne            81
        //    78: aload           4
        //    80: areturn        
        //    81: aload_1        
        //    82: lload_2        
        //    83: lconst_0       
        //    84: lcmp           
        //    85: ifle            182
        //    88: iload           5
        //    90: ifne            182
        //    93: ifnonnull       181
        //    96: goto            103
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iload           6
        //   105: ifeq            293
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload           4
        //   117: iload           6
        //   119: iconst_1       
        //   120: isub           
        //   121: iload           5
        //   123: lload_2        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            134
        //   129: ifne            296
        //   132: iload           5
        //   134: ifne            296
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: invokevirtual   java/lang/String.charAt:(I)C
        //   147: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   150: ifeq            293
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: iinc            6, -1
        //   163: iload           5
        //   165: ifeq            103
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: ifle            115
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_1        
        //   182: invokevirtual   java/lang/String.length:()I
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: iflt            215
        //   191: iload           5
        //   193: ifne            215
        //   196: ifne            213
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: aload           4
        //   208: areturn        
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: iload           6
        //   215: ifeq            293
        //   218: aload_1        
        //   219: aload           4
        //   221: iload           6
        //   223: iconst_1       
        //   224: isub           
        //   225: invokevirtual   java/lang/String.charAt:(I)C
        //   228: iload           5
        //   230: ifne            296
        //   233: goto            240
        //   236: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: iload           5
        //   242: lload_2        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: iflt            298
        //   248: ifne            296
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: invokevirtual   java/lang/String.indexOf:(I)I
        //   261: iconst_m1      
        //   262: if_icmpeq       293
        //   265: goto            272
        //   268: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: iinc            6, -1
        //   275: iload           5
        //   277: ifeq            213
        //   280: lload_2        
        //   281: lconst_0       
        //   282: lcmp           
        //   283: iflt            293
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload           4
        //   295: iconst_0       
        //   296: iload           6
        //   298: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   301: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     48     51     55     Ljava/lang/IllegalStateException;
        //  45     62     65     69     Ljava/lang/IllegalStateException;
        //  81     96     99     103    Ljava/lang/IllegalStateException;
        //  93     108    111    115    Ljava/lang/IllegalStateException;
        //  115    137    140    144    Ljava/lang/IllegalStateException;
        //  132    153    156    160    Ljava/lang/IllegalStateException;
        //  144    168    177    181    Ljava/lang/IllegalStateException;
        //  182    199    202    206    Ljava/lang/IllegalStateException;
        //  196    209    209    213    Ljava/lang/IllegalStateException;
        //  215    233    236    240    Ljava/lang/IllegalStateException;
        //  218    251    254    258    Ljava/lang/IllegalStateException;
        //  240    265    268    272    Ljava/lang/IllegalStateException;
        //  258    280    289    293    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0134:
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
    
    public static String[] Vulcan_Y(final Object[] array) {
        return Vulcan_B(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x401B2CD99A94L), array[1], null });
    }
    
    public static String[] Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] array2 = (String[])array[1];
        final String s = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x1AA457A88BEBL;
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        String[] array3 = null;
        Label_0085: {
            try {
                array3 = array2;
                if (vulcan_t == 0) {
                    return array3;
                }
                if (array3 == null) {
                    break Label_0085;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            int length;
            final int n3;
            final int n2 = n3 = (length = array2.length);
            Label_0090: {
                Label_0088: {
                    try {
                        if (vulcan_t == 0) {
                            break Label_0090;
                        }
                        if (n2 != 0) {
                            break Label_0088;
                        }
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                    break Label_0085;
                }
                length = n3;
            }
            final String[] array4 = new String[length];
            int i = 0;
            String[] array5 = null;
        Label_0098:
            while (i < n3) {
                try {
                    do {
                        array5 = array4;
                        final int n4 = vulcan_t;
                        if (n > 0L && n4 == 0) {
                            return array5;
                        }
                        array5[n4] = Vulcan_i(new Object[] { new Long(value), array2[i], s });
                        ++i;
                        if (vulcan_t == 0) {
                            continue;
                        }
                        continue Label_0098;
                    } while (n < 0L);
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
                break;
            }
            return array5;
        }
        return array3;
    }
    
    public static boolean Vulcan_T(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    35: istore          5
        //    37: aload_2        
        //    38: iload           5
        //    40: ifne            77
        //    43: ifnonnull       76
        //    46: goto            53
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_1        
        //    54: ifnonnull       72
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: iconst_1       
        //    65: goto            81
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: iconst_0       
        //    73: goto            81
        //    76: aload_2        
        //    77: aload_1        
        //    78: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    81: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  37     46     49     53     Ljava/lang/IllegalStateException;
        //  43     57     60     64     Ljava/lang/IllegalStateException;
        //  53     68     68     72     Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_t(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore_3       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_1       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifne            80
        //    45: ifnonnull       78
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_3        
        //    56: ifnonnull       74
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: iconst_1       
        //    67: goto            84
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: iconst_0       
        //    75: goto            84
        //    78: aload           4
        //    80: aload_3        
        //    81: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //    84: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     48     51     55     Ljava/lang/IllegalStateException;
        //  45     59     62     66     Ljava/lang/IllegalStateException;
        //  55     70     70     74     Ljava/lang/IllegalStateException;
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
    
    public static int Vulcan_x(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eo.a ^ longValue ^ 0x4FBD90B3916L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean b;
        try {
            final int n;
            b = ((n = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0)) != 0);
            if (vulcan_P) {
                return n;
            }
            if (b) {
                return -1;
            }
            return s.indexOf(intValue);
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        try {
            if (b) {
                return -1;
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return s.indexOf(intValue);
    }
    
    public static int Vulcan_X(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long value = Vulcan_eo.a ^ (long)array[3] ^ 0x549E87F7CF4DL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean b;
        try {
            final int n;
            b = ((n = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0)) != 0);
            if (!vulcan_t) {
                return n;
            }
            if (b) {
                return -1;
            }
            return s.indexOf(intValue, intValue2);
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        try {
            if (b) {
                return -1;
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return s.indexOf(intValue, intValue2);
    }
    
    public static int Vulcan_E(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0077: {
            String s4 = null;
            Label_0056: {
                try {
                    final String s5;
                    final String s3 = s4 = (s5 = s);
                    if (!vulcan_t) {
                        break Label_0056;
                    }
                    if (s3 == null) {
                        return -1;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s5 = s4 = s2;
                try {
                    if (!vulcan_t) {
                        return s5.indexOf(s2);
                    }
                    if (s4 == null) {
                        return -1;
                    }
                    break Label_0077;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (s4 == null) {
                    return -1;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s5 = s;
        return s5.indexOf(s2);
    }
    
    public static int Vulcan_i(final Object[] array) {
        return Vulcan_h(new Object[] { array[1], new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x717FEBEAA257L), array[2], new Integer((int)array[3]), new Boolean(false) });
    }
    
    private static int Vulcan_h(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore          6
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Boolean;
        //    43: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    46: istore_2       
        //    47: pop            
        //    48: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    51: lload_3        
        //    52: lxor           
        //    53: lstore_3       
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    57: istore          7
        //    59: aload           5
        //    61: iload           7
        //    63: ifeq            77
        //    66: ifnull          110
        //    69: goto            76
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: aload_1        
        //    77: ifnull          110
        //    80: iload           6
        //    82: iload           7
        //    84: lload_3        
        //    85: lconst_0       
        //    86: lcmp           
        //    87: ifle            122
        //    90: ifeq            120
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifgt            116
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_m1      
        //   111: ireturn        
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_1        
        //   117: invokevirtual   java/lang/String.length:()I
        //   120: iload           7
        //   122: ifeq            176
        //   125: ifne            175
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iload_2        
        //   136: iload           7
        //   138: ifeq            170
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: ifeq            173
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload           5
        //   160: invokevirtual   java/lang/String.length:()I
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: goto            174
        //   173: iconst_0       
        //   174: ireturn        
        //   175: iconst_0       
        //   176: istore          8
        //   178: iload_2        
        //   179: iload           7
        //   181: ifeq            206
        //   184: ifeq            209
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: aload           5
        //   196: invokevirtual   java/lang/String.length:()I
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: goto            210
        //   209: iconst_m1      
        //   210: istore          9
        //   212: iload_2        
        //   213: ifeq            233
        //   216: aload           5
        //   218: aload_1        
        //   219: iload           9
        //   221: iconst_1       
        //   222: isub           
        //   223: invokevirtual   java/lang/String.lastIndexOf:(Ljava/lang/String;I)I
        //   226: istore          9
        //   228: iload           7
        //   230: ifne            245
        //   233: aload           5
        //   235: aload_1        
        //   236: iload           9
        //   238: iconst_1       
        //   239: iadd           
        //   240: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   243: istore          9
        //   245: iload           9
        //   247: iload           7
        //   249: lload_3        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: iflt            282
        //   255: ifeq            280
        //   258: ifge            275
        //   261: goto            268
        //   264: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iload           9
        //   270: ireturn        
        //   271: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   274: athrow         
        //   275: iinc            8, 1
        //   278: iload           8
        //   280: iload           6
        //   282: if_icmplt       212
        //   285: iload           9
        //   287: iload           7
        //   289: lload_3        
        //   290: lconst_0       
        //   291: lcmp           
        //   292: iflt            249
        //   295: ifeq            226
        //   298: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  59     69     72     76     Ljava/lang/IllegalStateException;
        //  77     93     96     100    Ljava/lang/IllegalStateException;
        //  80     103    106    110    Ljava/lang/IllegalStateException;
        //  100    112    112    116    Ljava/lang/IllegalStateException;
        //  120    128    131    135    Ljava/lang/IllegalStateException;
        //  125    141    144    148    Ljava/lang/IllegalStateException;
        //  135    151    154    158    Ljava/lang/IllegalStateException;
        //  148    163    166    170    Ljava/lang/IllegalStateException;
        //  178    187    190    194    Ljava/lang/IllegalStateException;
        //  184    199    202    206    Ljava/lang/IllegalStateException;
        //  245    261    264    268    Ljava/lang/IllegalStateException;
        //  258    271    271    275    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    public static int Vulcan_j(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_3       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore_2       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload           4
        //    42: lxor           
        //    43: lstore          4
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    48: istore          6
        //    50: aload_1        
        //    51: iload           6
        //    53: ifeq            67
        //    56: ifnull          89
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: aload_3        
        //    67: lload           4
        //    69: lconst_0       
        //    70: lcmp           
        //    71: ifle            96
        //    74: iload           6
        //    76: ifeq            96
        //    79: ifnonnull       95
        //    82: goto            89
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: iconst_m1      
        //    90: ireturn        
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_3        
        //    96: invokevirtual   java/lang/String.length:()I
        //    99: iload           6
        //   101: ifeq            156
        //   104: ifne            150
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: iload_2        
        //   115: iload           6
        //   117: ifeq            156
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: aload_1        
        //   128: invokevirtual   java/lang/String.length:()I
        //   131: if_icmplt       150
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_1        
        //   142: invokevirtual   java/lang/String.length:()I
        //   145: ireturn        
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload_1        
        //   151: aload_3        
        //   152: iload_2        
        //   153: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   156: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  50     59     62     66     Ljava/lang/IllegalStateException;
        //  67     82     85     89     Ljava/lang/IllegalStateException;
        //  79     91     91     95     Ljava/lang/IllegalStateException;
        //  96     107    110    114    Ljava/lang/IllegalStateException;
        //  104    120    123    127    Ljava/lang/IllegalStateException;
        //  114    134    137    141    Ljava/lang/IllegalStateException;
        //  127    146    146    150    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0114:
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
    
    public static int Vulcan_w(final Object[] array) {
        return Vulcan_u(new Object[] { array[1], array[2], new Integer(0), new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x19133C9E9C91L) });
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
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_3       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Integer;
        //    21: invokevirtual   java/lang/Integer.intValue:()I
        //    24: istore_1       
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Ljava/lang/Long;
        //    31: invokevirtual   java/lang/Long.longValue:()J
        //    34: lstore          4
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload           4
        //    42: lxor           
        //    43: lstore          4
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    48: istore          6
        //    50: aload_2        
        //    51: iload           6
        //    53: ifne            67
        //    56: ifnull          70
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: aload_3        
        //    67: ifnonnull       76
        //    70: iconst_m1      
        //    71: ireturn        
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: iload_1        
        //    77: iload           6
        //    79: ifne            105
        //    82: ifge            94
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: iconst_0       
        //    93: istore_1       
        //    94: aload_2        
        //    95: invokevirtual   java/lang/String.length:()I
        //    98: aload_3        
        //    99: invokevirtual   java/lang/String.length:()I
        //   102: isub           
        //   103: iconst_1       
        //   104: iadd           
        //   105: istore          7
        //   107: iload_1        
        //   108: iload           6
        //   110: lload           4
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            144
        //   117: ifne            142
        //   120: iload           7
        //   122: if_icmple       138
        //   125: goto            132
        //   128: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: iconst_m1      
        //   133: ireturn        
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload_3        
        //   139: invokevirtual   java/lang/String.length:()I
        //   142: iload           6
        //   144: ifne            164
        //   147: ifne            163
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: iload_1        
        //   158: ireturn        
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: iload_1        
        //   164: istore          8
        //   166: iload           8
        //   168: iload           7
        //   170: if_icmpge       231
        //   173: aload_2        
        //   174: iconst_1       
        //   175: iload           8
        //   177: aload_3        
        //   178: iconst_0       
        //   179: aload_3        
        //   180: invokevirtual   java/lang/String.length:()I
        //   183: invokevirtual   java/lang/String.regionMatches:(ZILjava/lang/String;II)Z
        //   186: iload           6
        //   188: lload           4
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            200
        //   195: ifne            239
        //   198: iload           6
        //   200: ifne            222
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: ifeq            223
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: iload           8
        //   222: ireturn        
        //   223: iinc            8, 1
        //   226: iload           6
        //   228: ifeq            166
        //   231: lload           4
        //   233: lconst_0       
        //   234: lcmp           
        //   235: ifle            173
        //   238: iconst_m1      
        //   239: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  50     59     62     66     Ljava/lang/IllegalStateException;
        //  67     72     72     76     Ljava/lang/IllegalStateException;
        //  76     85     88     92     Ljava/lang/IllegalStateException;
        //  107    125    128    132    Ljava/lang/IllegalStateException;
        //  120    134    134    138    Ljava/lang/IllegalStateException;
        //  142    150    153    157    Ljava/lang/IllegalStateException;
        //  147    159    159    163    Ljava/lang/IllegalStateException;
        //  173    203    206    210    Ljava/lang/IllegalStateException;
        //  198    213    216    220    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0200:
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
    
    public static int Vulcan_L(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eo.a ^ longValue ^ 0x512EA56B3033L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean b;
        try {
            final int n;
            b = ((n = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0)) != 0);
            if (vulcan_P) {
                return n;
            }
            if (b) {
                return -1;
            }
            return s.lastIndexOf(intValue);
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        try {
            if (b) {
                return -1;
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return s.lastIndexOf(intValue);
    }
    
    public static int Vulcan_v(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long value = Vulcan_eo.a ^ (long)array[3] ^ 0x631A874B0E7FL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean b;
        try {
            final int n;
            b = ((n = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0)) != 0);
            if (!vulcan_t) {
                return n;
            }
            if (b) {
                return -1;
            }
            return s.lastIndexOf(intValue, intValue2);
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        try {
            if (b) {
                return -1;
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return s.lastIndexOf(intValue, intValue2);
    }
    
    public static int Vulcan_U(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0077: {
            String s4 = null;
            Label_0056: {
                try {
                    final String s5;
                    final String s3 = s4 = (s5 = s);
                    if (vulcan_P) {
                        break Label_0056;
                    }
                    if (s3 == null) {
                        return -1;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s5 = s4 = s2;
                try {
                    if (vulcan_P) {
                        return s5.lastIndexOf(s2);
                    }
                    if (s4 == null) {
                        return -1;
                    }
                    break Label_0077;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (s4 == null) {
                    return -1;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s5 = s;
        return s5.lastIndexOf(s2);
    }
    
    public static int Vulcan_n(final Object[] array) {
        return Vulcan_h(new Object[] { array[0], new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x1EDECC5F39ACL), array[2], new Integer((int)array[3]), new Boolean(true) });
    }
    
    public static int Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final int intValue = (int)array[3];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0089: {
            String s4 = null;
            Label_0068: {
                try {
                    final String s5;
                    final String s3 = s4 = (s5 = s);
                    if (!vulcan_t) {
                        break Label_0068;
                    }
                    if (s3 == null) {
                        return -1;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s5 = s4 = s2;
                try {
                    if (!vulcan_t) {
                        return s5.lastIndexOf(s2, intValue);
                    }
                    if (s4 == null) {
                        return -1;
                    }
                    break Label_0089;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (s4 == null) {
                    return -1;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s5 = s;
        return s5.lastIndexOf(s2, intValue);
    }
    
    public static int Vulcan_o(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x5DC8FA976D3CL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0086: {
            Object o = null;
            Label_0065: {
                try {
                    final String s4;
                    final String s3 = (String)(o = (s4 = s));
                    if (!vulcan_t) {
                        break Label_0065;
                    }
                    if (s3 == null) {
                        return -1;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s4 = (String)(o = s2);
                try {
                    if (!vulcan_t) {
                        return Vulcan_I(new Object[] { s4, s2, new Integer(s.length()), new Long(n) });
                    }
                    if (o == null) {
                        return -1;
                    }
                    break Label_0086;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (o == null) {
                    return -1;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s4 = s;
        return Vulcan_I(new Object[] { s4, s2, new Integer(s.length()), new Long(n) });
    }
    
    public static int Vulcan_I(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Integer;
        //    22: invokevirtual   java/lang/Integer.intValue:()I
        //    25: istore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_1       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    47: istore          6
        //    49: aload_3        
        //    50: iload           6
        //    52: ifne            67
        //    55: ifnull          70
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload           5
        //    67: ifnonnull       76
        //    70: iconst_m1      
        //    71: ireturn        
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: iload           4
        //    78: iload           6
        //    80: lload_1        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: iflt            125
        //    86: ifne            123
        //    89: aload_3        
        //    90: invokevirtual   java/lang/String.length:()I
        //    93: aload           5
        //    95: invokevirtual   java/lang/String.length:()I
        //    98: isub           
        //    99: if_icmple       121
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload_3        
        //   110: invokevirtual   java/lang/String.length:()I
        //   113: aload           5
        //   115: invokevirtual   java/lang/String.length:()I
        //   118: isub           
        //   119: istore          4
        //   121: iload           4
        //   123: iload           6
        //   125: lload_1        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            157
        //   131: ifne            155
        //   134: ifge            150
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: iconst_m1      
        //   145: ireturn        
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload           5
        //   152: invokevirtual   java/lang/String.length:()I
        //   155: iload           6
        //   157: ifne            179
        //   160: ifne            177
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: iload           4
        //   172: ireturn        
        //   173: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: iload           4
        //   179: istore          7
        //   181: iload           7
        //   183: iflt            245
        //   186: aload_3        
        //   187: iconst_1       
        //   188: iload           7
        //   190: aload           5
        //   192: iconst_0       
        //   193: aload           5
        //   195: invokevirtual   java/lang/String.length:()I
        //   198: invokevirtual   java/lang/String.regionMatches:(ZILjava/lang/String;II)Z
        //   201: iload           6
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            214
        //   209: ifne            252
        //   212: iload           6
        //   214: ifne            236
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: ifeq            237
        //   227: goto            234
        //   230: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: iload           7
        //   236: ireturn        
        //   237: iinc            7, -1
        //   240: iload           6
        //   242: ifeq            181
        //   245: lload_1        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            186
        //   251: iconst_m1      
        //   252: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  49     58     61     65     Ljava/lang/IllegalStateException;
        //  67     72     72     76     Ljava/lang/IllegalStateException;
        //  76     102    105    109    Ljava/lang/IllegalStateException;
        //  123    137    140    144    Ljava/lang/IllegalStateException;
        //  134    146    146    150    Ljava/lang/IllegalStateException;
        //  155    163    166    170    Ljava/lang/IllegalStateException;
        //  160    173    173    177    Ljava/lang/IllegalStateException;
        //  186    217    220    224    Ljava/lang/IllegalStateException;
        //  212    227    230    234    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0214:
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
    
    public static boolean Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eo.a ^ longValue ^ 0x561B6829AC06L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0108: {
            Label_0102: {
                int n;
                try {
                    final int vulcan_a;
                    final int index;
                    n = (index = (vulcan_a = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0)));
                    if (!vulcan_t) {
                        break Label_0108;
                    }
                    if (n != 0) {
                        return false;
                    }
                    break Label_0102;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (n != 0) {
                        return false;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            int index;
            int vulcan_a = index = s.indexOf(intValue);
            try {
                if (!vulcan_t) {
                    return vulcan_a != 0;
                }
                if (index < 0) {
                    return false;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        int vulcan_a = true ? 1 : 0;
        return vulcan_a != 0;
        vulcan_a = (false ? 1 : 0);
        return vulcan_a != 0;
    }
    
    public static boolean Vulcan_P(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0084: {
            Label_0083: {
                String s3 = null;
                Label_0056: {
                    try {
                        final String s4;
                        final String s2 = s3 = (s4 = s);
                        if (vulcan_P) {
                            break Label_0056;
                        }
                        if (s2 == null) {
                            return false;
                        }
                    }
                    catch (final IllegalStateException ex) {
                        throw a(ex);
                    }
                    String s4 = s3 = str;
                    try {
                        if (n < 0L || vulcan_P) {
                            break Label_0084;
                        }
                        if (s3 == null) {
                            return false;
                        }
                        break Label_0083;
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (s3 == null) {
                        return false;
                    }
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
            }
            String s4 = s;
            try {
                final int index;
                final int n2 = index = s4.indexOf(str);
                if (vulcan_P) {
                    return index != 0;
                }
                if (n2 < 0) {
                    return false;
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        int index = true ? 1 : 0;
        return index != 0;
        index = (false ? 1 : 0);
        return index != 0;
    }
    
    public static boolean Vulcan_f(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          4
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/String;
        //    35: astore_3       
        //    36: dup            
        //    37: iconst_4       
        //    38: aaload         
        //    39: checkcast       Ljava/lang/Integer;
        //    42: invokevirtual   java/lang/Integer.intValue:()I
        //    45: istore          5
        //    47: pop            
        //    48: iload_2        
        //    49: i2l            
        //    50: bipush          32
        //    52: lshl           
        //    53: iload           4
        //    55: i2l            
        //    56: bipush          40
        //    58: lshl           
        //    59: bipush          32
        //    61: lushr          
        //    62: lor            
        //    63: iload           5
        //    65: i2l            
        //    66: bipush          56
        //    68: lshl           
        //    69: bipush          56
        //    71: lushr          
        //    72: lor            
        //    73: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    76: lxor           
        //    77: lstore          6
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    82: istore          8
        //    84: aload_1        
        //    85: iload           8
        //    87: ifne            101
        //    90: ifnull          116
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_3        
        //   101: iload           8
        //   103: ifne            123
        //   106: ifnonnull       122
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iconst_0       
        //   117: ireturn        
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_3        
        //   123: invokevirtual   java/lang/String.length:()I
        //   126: istore          9
        //   128: aload_1        
        //   129: invokevirtual   java/lang/String.length:()I
        //   132: iload           9
        //   134: isub           
        //   135: istore          10
        //   137: iconst_0       
        //   138: istore          11
        //   140: iload           11
        //   142: iload           10
        //   144: if_icmpgt       199
        //   147: aload_1        
        //   148: iconst_1       
        //   149: iload           11
        //   151: aload_3        
        //   152: iconst_0       
        //   153: iload           9
        //   155: invokevirtual   java/lang/String.regionMatches:(ZILjava/lang/String;II)Z
        //   158: iload           8
        //   160: iload_2        
        //   161: ifle            169
        //   164: ifne            205
        //   167: iload           8
        //   169: ifne            190
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifeq            191
        //   182: goto            189
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: iconst_1       
        //   190: ireturn        
        //   191: iinc            11, 1
        //   194: iload           8
        //   196: ifeq            140
        //   199: iload           4
        //   201: iflt            147
        //   204: iconst_0       
        //   205: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  84     93     96     100    Ljava/lang/IllegalStateException;
        //  101    109    112    116    Ljava/lang/IllegalStateException;
        //  106    118    118    122    Ljava/lang/IllegalStateException;
        //  147    172    175    179    Ljava/lang/IllegalStateException;
        //  167    182    185    189    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0169:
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
    
    public static int Vulcan_l(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          44846630217648
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          118976614358195
        //    44: lxor           
        //    45: lstore          7
        //    47: dup2           
        //    48: ldc2_w          64809130861445
        //    51: lxor           
        //    52: lstore          9
        //    54: pop2           
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    58: istore          11
        //    60: lload           9
        //    62: aload_2        
        //    63: iconst_2       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_1       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: new             Ljava/lang/Long;
        //    78: dup_x2         
        //    79: dup_x2         
        //    80: pop            
        //    81: invokespecial   java/lang/Long.<init>:(J)V
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    90: iload           11
        //    92: ifne            158
        //    95: ifne            157
        //    98: goto            105
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_1        
        //   106: lload           7
        //   108: iconst_2       
        //   109: anewarray       Ljava/lang/Object;
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: new             Ljava/lang/Long;
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokespecial   java/lang/Long.<init>:(J)V
        //   124: iconst_1       
        //   125: swap           
        //   126: aastore        
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_T:([Ljava/lang/Object;)Z
        //   135: iload           11
        //   137: ifne            163
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifeq            159
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: iconst_m1      
        //   158: ireturn        
        //   159: aload_2        
        //   160: invokevirtual   java/lang/String.length:()I
        //   163: istore          12
        //   165: iload           12
        //   167: iconst_1       
        //   168: isub           
        //   169: istore          13
        //   171: aload_1        
        //   172: arraylength    
        //   173: istore          14
        //   175: iload           14
        //   177: iconst_1       
        //   178: isub           
        //   179: istore          15
        //   181: iconst_0       
        //   182: istore          16
        //   184: iload           16
        //   186: iload           12
        //   188: if_icmpge       442
        //   191: aload_2        
        //   192: iload           16
        //   194: invokevirtual   java/lang/String.charAt:(I)C
        //   197: istore          17
        //   199: iconst_0       
        //   200: iload           11
        //   202: ifne            449
        //   205: istore          18
        //   207: iload           18
        //   209: iload           14
        //   211: if_icmpge       428
        //   214: aload_1        
        //   215: iload           18
        //   217: caload         
        //   218: iload           17
        //   220: iload           11
        //   222: ifne            188
        //   225: iload           11
        //   227: lload_3        
        //   228: lconst_0       
        //   229: lcmp           
        //   230: ifle            222
        //   233: ifne            269
        //   236: if_icmpne       420
        //   239: goto            246
        //   242: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: iload           16
        //   248: iload           11
        //   250: ifne            419
        //   253: goto            260
        //   256: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: iload           13
        //   262: goto            269
        //   265: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: lload_3        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: ifle            282
        //   275: if_icmpge       417
        //   278: iload           18
        //   280: iload           11
        //   282: ifne            419
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: iload           15
        //   294: if_icmpge       417
        //   297: goto            304
        //   300: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: iload           17
        //   306: lload           5
        //   308: iconst_2       
        //   309: anewarray       Ljava/lang/Object;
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
        //   327: dup_x1         
        //   328: swap           
        //   329: new             Ljava/lang/Integer;
        //   332: dup_x1         
        //   333: swap           
        //   334: invokespecial   java/lang/Integer.<init>:(I)V
        //   337: iconst_0       
        //   338: swap           
        //   339: aastore        
        //   340: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_c:([Ljava/lang/Object;)Z
        //   343: iload           11
        //   345: ifne            419
        //   348: goto            355
        //   351: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: ifeq            417
        //   358: goto            365
        //   361: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: aload_1        
        //   366: iload           18
        //   368: iconst_1       
        //   369: iadd           
        //   370: caload         
        //   371: iload           11
        //   373: ifne            416
        //   376: goto            383
        //   379: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   382: athrow         
        //   383: lload_3        
        //   384: lconst_0       
        //   385: lcmp           
        //   386: ifle            425
        //   389: aload_2        
        //   390: iload           16
        //   392: iconst_1       
        //   393: iadd           
        //   394: invokevirtual   java/lang/String.charAt:(I)C
        //   397: if_icmpne       420
        //   400: goto            407
        //   403: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   406: athrow         
        //   407: iload           16
        //   409: goto            416
        //   412: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: ireturn        
        //   417: iload           16
        //   419: ireturn        
        //   420: iinc            18, 1
        //   423: iload           11
        //   425: ifeq            207
        //   428: iinc            16, 1
        //   431: iload           11
        //   433: lload_3        
        //   434: lconst_0       
        //   435: lcmp           
        //   436: ifle            218
        //   439: ifeq            184
        //   442: lload_3        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: ifle            191
        //   448: iconst_m1      
        //   449: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  60     98     101    105    Ljava/lang/IllegalStateException;
        //  95     140    143    147    Ljava/lang/IllegalStateException;
        //  105    150    153    157    Ljava/lang/IllegalStateException;
        //  225    239    242    246    Ljava/lang/IllegalStateException;
        //  236    253    256    260    Ljava/lang/IllegalStateException;
        //  246    262    265    269    Ljava/lang/IllegalStateException;
        //  269    285    288    292    Ljava/lang/IllegalStateException;
        //  278    297    300    304    Ljava/lang/IllegalStateException;
        //  292    348    351    355    Ljava/lang/IllegalStateException;
        //  304    358    361    365    Ljava/lang/IllegalStateException;
        //  355    376    379    383    Ljava/lang/IllegalStateException;
        //  365    400    403    407    Ljava/lang/IllegalStateException;
        //  383    409    412    416    Ljava/lang/IllegalStateException;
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
    
    public static int Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          123196608512486
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          24260381418249
        //    45: lxor           
        //    46: lstore          7
        //    48: pop2           
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    52: istore          9
        //    54: lload           5
        //    56: aload_3        
        //    57: iconst_2       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x1         
        //    62: swap           
        //    63: iconst_1       
        //    64: swap           
        //    65: aastore        
        //    66: dup_x2         
        //    67: dup_x2         
        //    68: pop            
        //    69: new             Ljava/lang/Long;
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokespecial   java/lang/Long.<init>:(J)V
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    84: iload           9
        //    86: ifeq            153
        //    89: ifne            152
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: lload           5
        //   101: aload           4
        //   103: iconst_2       
        //   104: anewarray       Ljava/lang/Object;
        //   107: dup_x1         
        //   108: swap           
        //   109: iconst_1       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: new             Ljava/lang/Long;
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokespecial   java/lang/Long.<init>:(J)V
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   130: iload           9
        //   132: ifeq            196
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            154
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: iconst_m1      
        //   153: ireturn        
        //   154: aload_3        
        //   155: aload           4
        //   157: invokevirtual   java/lang/String.toCharArray:()[C
        //   160: lload           7
        //   162: dup2_x1        
        //   163: pop2           
        //   164: iconst_3       
        //   165: anewarray       Ljava/lang/Object;
        //   168: dup_x1         
        //   169: swap           
        //   170: iconst_2       
        //   171: swap           
        //   172: aastore        
        //   173: dup_x2         
        //   174: dup_x2         
        //   175: pop            
        //   176: new             Ljava/lang/Long;
        //   179: dup_x2         
        //   180: dup_x2         
        //   181: pop            
        //   182: invokespecial   java/lang/Long.<init>:(J)V
        //   185: iconst_1       
        //   186: swap           
        //   187: aastore        
        //   188: dup_x1         
        //   189: swap           
        //   190: iconst_0       
        //   191: swap           
        //   192: aastore        
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_l:([Ljava/lang/Object;)I
        //   196: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  54     92     95     99     Ljava/lang/IllegalStateException;
        //  89     135    138    142    Ljava/lang/IllegalStateException;
        //  99     145    148    152    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_M(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       [C
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          119953915242600
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          46060288512875
        //    45: lxor           
        //    46: lstore          7
        //    48: dup2           
        //    49: ldc2_w          139778985978973
        //    52: lxor           
        //    53: lstore          9
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          11
        //    61: lload           9
        //    63: aload           4
        //    65: iconst_2       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_1       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x2         
        //    75: dup_x2         
        //    76: pop            
        //    77: new             Ljava/lang/Long;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: invokespecial   java/lang/Long.<init>:(J)V
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    92: iload           11
        //    94: ifeq            160
        //    97: ifne            159
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload_3        
        //   108: lload           7
        //   110: iconst_2       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: new             Ljava/lang/Long;
        //   120: dup_x2         
        //   121: dup_x2         
        //   122: pop            
        //   123: invokespecial   java/lang/Long.<init>:(J)V
        //   126: iconst_1       
        //   127: swap           
        //   128: aastore        
        //   129: dup_x1         
        //   130: swap           
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_T:([Ljava/lang/Object;)Z
        //   137: iload           11
        //   139: ifeq            166
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: ifeq            161
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: iconst_0       
        //   160: ireturn        
        //   161: aload           4
        //   163: invokevirtual   java/lang/String.length:()I
        //   166: istore          12
        //   168: aload_3        
        //   169: arraylength    
        //   170: istore          13
        //   172: iload           12
        //   174: iconst_1       
        //   175: isub           
        //   176: istore          14
        //   178: iload           13
        //   180: iconst_1       
        //   181: isub           
        //   182: istore          15
        //   184: iconst_0       
        //   185: istore          16
        //   187: iload           16
        //   189: iload           12
        //   191: if_icmpge       437
        //   194: aload           4
        //   196: iload           16
        //   198: invokevirtual   java/lang/String.charAt:(I)C
        //   201: istore          17
        //   203: iconst_0       
        //   204: iload           11
        //   206: ifeq            444
        //   209: istore          18
        //   211: iload           18
        //   213: iload           13
        //   215: if_icmpge       423
        //   218: aload_3        
        //   219: iload           18
        //   221: caload         
        //   222: iload           11
        //   224: lload_1        
        //   225: lconst_0       
        //   226: lcmp           
        //   227: iflt            304
        //   230: ifeq            302
        //   233: iload           17
        //   235: iload           11
        //   237: ifeq            191
        //   240: lload_1        
        //   241: lconst_0       
        //   242: lcmp           
        //   243: ifle            206
        //   246: goto            253
        //   249: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: if_icmpne       415
        //   256: iload           17
        //   258: lload           5
        //   260: iconst_2       
        //   261: anewarray       Ljava/lang/Object;
        //   264: dup_x2         
        //   265: dup_x2         
        //   266: pop            
        //   267: new             Ljava/lang/Long;
        //   270: dup_x2         
        //   271: dup_x2         
        //   272: pop            
        //   273: invokespecial   java/lang/Long.<init>:(J)V
        //   276: iconst_1       
        //   277: swap           
        //   278: aastore        
        //   279: dup_x1         
        //   280: swap           
        //   281: new             Ljava/lang/Integer;
        //   284: dup_x1         
        //   285: swap           
        //   286: invokespecial   java/lang/Integer.<init>:(I)V
        //   289: iconst_0       
        //   290: swap           
        //   291: aastore        
        //   292: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_c:([Ljava/lang/Object;)Z
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: iload           11
        //   304: ifeq            414
        //   307: ifeq            413
        //   310: goto            317
        //   313: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: iload           18
        //   319: iload           15
        //   321: iload           11
        //   323: lload_1        
        //   324: lconst_0       
        //   325: lcmp           
        //   326: ifle            361
        //   329: ifeq            359
        //   332: goto            339
        //   335: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: if_icmpne       355
        //   342: goto            349
        //   345: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: iconst_1       
        //   350: ireturn        
        //   351: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: iload           16
        //   357: iload           14
        //   359: iload           11
        //   361: ifeq            408
        //   364: if_icmpge       415
        //   367: goto            374
        //   370: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   373: athrow         
        //   374: aload_3        
        //   375: iload           18
        //   377: iconst_1       
        //   378: iadd           
        //   379: caload         
        //   380: iload           11
        //   382: ifeq            412
        //   385: goto            392
        //   388: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   391: athrow         
        //   392: aload           4
        //   394: iload           16
        //   396: iconst_1       
        //   397: iadd           
        //   398: invokevirtual   java/lang/String.charAt:(I)C
        //   401: goto            408
        //   404: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: if_icmpne       415
        //   411: iconst_1       
        //   412: ireturn        
        //   413: iconst_1       
        //   414: ireturn        
        //   415: iinc            18, 1
        //   418: iload           11
        //   420: ifne            211
        //   423: iinc            16, 1
        //   426: iload           11
        //   428: lload_1        
        //   429: lconst_0       
        //   430: lcmp           
        //   431: ifle            222
        //   434: ifne            187
        //   437: lload_1        
        //   438: lconst_0       
        //   439: lcmp           
        //   440: iflt            194
        //   443: iconst_0       
        //   444: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  61     100    103    107    Ljava/lang/IllegalStateException;
        //  97     142    145    149    Ljava/lang/IllegalStateException;
        //  107    152    155    159    Ljava/lang/IllegalStateException;
        //  218    240    249    253    Ljava/lang/IllegalStateException;
        //  253    295    298    302    Ljava/lang/IllegalStateException;
        //  302    310    313    317    Ljava/lang/IllegalStateException;
        //  307    332    335    339    Ljava/lang/IllegalStateException;
        //  317    342    345    349    Ljava/lang/IllegalStateException;
        //  339    351    351    355    Ljava/lang/IllegalStateException;
        //  359    367    370    374    Ljava/lang/IllegalStateException;
        //  364    385    388    392    Ljava/lang/IllegalStateException;
        //  374    401    404    408    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_L(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2] ^ 0x73F1529D6C3EL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0070: {
            String s3;
            try {
                final String s4;
                s3 = (s4 = s2);
                if (vulcan_P) {
                    return Vulcan_M(new Object[] { s4, new Long(n), s2.toCharArray() });
                }
                if (s3 == null) {
                    return false;
                }
                break Label_0070;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s3 == null) {
                    return false;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s4 = s;
        return Vulcan_M(new Object[] { s4, new Long(n), s2.toCharArray() });
    }
    
    public static int Vulcan_D(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          4518003777537
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          71361479432962
        //    45: lxor           
        //    46: lstore          7
        //    48: dup2           
        //    49: ldc2_w          24342940165172
        //    52: lxor           
        //    53: lstore          9
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    59: istore          11
        //    61: lload           9
        //    63: aload_1        
        //    64: iconst_2       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x1         
        //    69: swap           
        //    70: iconst_1       
        //    71: swap           
        //    72: aastore        
        //    73: dup_x2         
        //    74: dup_x2         
        //    75: pop            
        //    76: new             Ljava/lang/Long;
        //    79: dup_x2         
        //    80: dup_x2         
        //    81: pop            
        //    82: invokespecial   java/lang/Long.<init>:(J)V
        //    85: iconst_0       
        //    86: swap           
        //    87: aastore        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    91: iload           11
        //    93: ifne            160
        //    96: ifne            159
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload           4
        //   108: lload           7
        //   110: iconst_2       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: new             Ljava/lang/Long;
        //   120: dup_x2         
        //   121: dup_x2         
        //   122: pop            
        //   123: invokespecial   java/lang/Long.<init>:(J)V
        //   126: iconst_1       
        //   127: swap           
        //   128: aastore        
        //   129: dup_x1         
        //   130: swap           
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_T:([Ljava/lang/Object;)Z
        //   137: iload           11
        //   139: ifne            165
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: ifeq            161
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: iconst_m1      
        //   160: ireturn        
        //   161: aload_1        
        //   162: invokevirtual   java/lang/String.length:()I
        //   165: istore          12
        //   167: iload           12
        //   169: iconst_1       
        //   170: isub           
        //   171: istore          13
        //   173: aload           4
        //   175: arraylength    
        //   176: istore          14
        //   178: iload           14
        //   180: iconst_1       
        //   181: isub           
        //   182: istore          15
        //   184: iconst_0       
        //   185: istore          16
        //   187: iload           16
        //   189: iload           12
        //   191: if_icmpge       475
        //   194: aload_1        
        //   195: iload           16
        //   197: invokevirtual   java/lang/String.charAt:(I)C
        //   200: istore          17
        //   202: iconst_0       
        //   203: iload           11
        //   205: ifne            476
        //   208: istore          18
        //   210: iload           18
        //   212: iload           14
        //   214: if_icmpge       464
        //   217: aload           4
        //   219: iload           18
        //   221: caload         
        //   222: iload           11
        //   224: lload_2        
        //   225: lconst_0       
        //   226: lcmp           
        //   227: iflt            235
        //   230: ifne            466
        //   233: iload           17
        //   235: iload           11
        //   237: lload_2        
        //   238: lconst_0       
        //   239: lcmp           
        //   240: ifle            282
        //   243: ifne            274
        //   246: goto            253
        //   249: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: if_icmpne       443
        //   256: goto            263
        //   259: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: iload           16
        //   265: iload           13
        //   267: goto            274
        //   270: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   273: athrow         
        //   274: lload_2        
        //   275: lconst_0       
        //   276: lcmp           
        //   277: ifle            324
        //   280: iload           11
        //   282: ifne            324
        //   285: if_icmpge       467
        //   288: goto            295
        //   291: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: iload           18
        //   297: iload           11
        //   299: lload_2        
        //   300: lconst_0       
        //   301: lcmp           
        //   302: ifle            375
        //   305: ifne            373
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: iload           15
        //   317: goto            324
        //   320: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: if_icmpge       467
        //   327: iload           17
        //   329: lload           5
        //   331: iconst_2       
        //   332: anewarray       Ljava/lang/Object;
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
        //   352: new             Ljava/lang/Integer;
        //   355: dup_x1         
        //   356: swap           
        //   357: invokespecial   java/lang/Integer.<init>:(I)V
        //   360: iconst_0       
        //   361: swap           
        //   362: aastore        
        //   363: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_c:([Ljava/lang/Object;)Z
        //   366: goto            373
        //   369: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: iload           11
        //   375: lload_2        
        //   376: lconst_0       
        //   377: lcmp           
        //   378: iflt            422
        //   381: ifne            408
        //   384: ifeq            467
        //   387: goto            394
        //   390: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload           4
        //   396: iload           18
        //   398: iconst_1       
        //   399: iadd           
        //   400: caload         
        //   401: goto            408
        //   404: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: lload_2        
        //   409: lconst_0       
        //   410: lcmp           
        //   411: ifle            448
        //   414: aload_1        
        //   415: iload           16
        //   417: iconst_1       
        //   418: iadd           
        //   419: invokevirtual   java/lang/String.charAt:(I)C
        //   422: if_icmpne       443
        //   425: iload           11
        //   427: lload_2        
        //   428: lconst_0       
        //   429: lcmp           
        //   430: ifle            472
        //   433: ifeq            467
        //   436: goto            443
        //   439: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: iinc            18, 1
        //   446: iload           11
        //   448: ifeq            210
        //   451: lload_2        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: iflt            217
        //   457: goto            464
        //   460: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: iload           16
        //   466: ireturn        
        //   467: iinc            16, 1
        //   470: iload           11
        //   472: ifeq            187
        //   475: iconst_m1      
        //   476: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  61     99     102    106    Ljava/lang/IllegalStateException;
        //  96     142    145    149    Ljava/lang/IllegalStateException;
        //  106    152    155    159    Ljava/lang/IllegalStateException;
        //  217    246    249    253    Ljava/lang/IllegalStateException;
        //  233    256    259    263    Ljava/lang/IllegalStateException;
        //  253    267    270    274    Ljava/lang/IllegalStateException;
        //  274    288    291    295    Ljava/lang/IllegalStateException;
        //  285    308    311    315    Ljava/lang/IllegalStateException;
        //  295    317    320    324    Ljava/lang/IllegalStateException;
        //  324    366    369    373    Ljava/lang/IllegalStateException;
        //  373    387    390    394    Ljava/lang/IllegalStateException;
        //  384    401    404    408    Ljava/lang/IllegalStateException;
        //  408    436    439    443    Ljava/lang/IllegalStateException;
        //  425    451    460    464    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0106:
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
    
    public static int Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/String;
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          57624210883000
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          42127334655373
        //    45: lxor           
        //    46: lstore          7
        //    48: pop2           
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    52: istore          9
        //    54: lload           7
        //    56: aload_3        
        //    57: iconst_2       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x1         
        //    62: swap           
        //    63: iconst_1       
        //    64: swap           
        //    65: aastore        
        //    66: dup_x2         
        //    67: dup_x2         
        //    68: pop            
        //    69: new             Ljava/lang/Long;
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokespecial   java/lang/Long.<init>:(J)V
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    84: iload           9
        //    86: ifeq            153
        //    89: ifne            152
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: lload           7
        //   101: aload           4
        //   103: iconst_2       
        //   104: anewarray       Ljava/lang/Object;
        //   107: dup_x1         
        //   108: swap           
        //   109: iconst_1       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: new             Ljava/lang/Long;
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokespecial   java/lang/Long.<init>:(J)V
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   130: iload           9
        //   132: ifeq            158
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            154
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: iconst_m1      
        //   153: ireturn        
        //   154: aload_3        
        //   155: invokevirtual   java/lang/String.length:()I
        //   158: istore          10
        //   160: iconst_0       
        //   161: istore          11
        //   163: iload           11
        //   165: iload           10
        //   167: if_icmpge       430
        //   170: aload_3        
        //   171: iload           11
        //   173: invokevirtual   java/lang/String.charAt:(I)C
        //   176: istore          12
        //   178: aload           4
        //   180: iload           12
        //   182: invokevirtual   java/lang/String.indexOf:(I)I
        //   185: iload           9
        //   187: lload_1        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            198
        //   193: ifeq            431
        //   196: iload           9
        //   198: ifeq            219
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: iflt            222
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: iconst_1       
        //   219: goto            223
        //   222: iconst_0       
        //   223: istore          13
        //   225: iload           11
        //   227: iconst_1       
        //   228: iadd           
        //   229: iload           9
        //   231: lload_1        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: iflt            242
        //   237: ifeq            404
        //   240: iload           10
        //   242: if_icmpge       395
        //   245: goto            252
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: iload           12
        //   254: lload           5
        //   256: iconst_2       
        //   257: anewarray       Ljava/lang/Object;
        //   260: dup_x2         
        //   261: dup_x2         
        //   262: pop            
        //   263: new             Ljava/lang/Long;
        //   266: dup_x2         
        //   267: dup_x2         
        //   268: pop            
        //   269: invokespecial   java/lang/Long.<init>:(J)V
        //   272: iconst_1       
        //   273: swap           
        //   274: aastore        
        //   275: dup_x1         
        //   276: swap           
        //   277: new             Ljava/lang/Integer;
        //   280: dup_x1         
        //   281: swap           
        //   282: invokespecial   java/lang/Integer.<init>:(I)V
        //   285: iconst_0       
        //   286: swap           
        //   287: aastore        
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_c:([Ljava/lang/Object;)Z
        //   291: iload           9
        //   293: lload_1        
        //   294: lconst_0       
        //   295: lcmp           
        //   296: iflt            406
        //   299: ifeq            404
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: ifeq            395
        //   312: goto            319
        //   315: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   318: athrow         
        //   319: aload_3        
        //   320: iload           11
        //   322: iconst_1       
        //   323: iadd           
        //   324: invokevirtual   java/lang/String.charAt:(I)C
        //   327: istore          14
        //   329: iload           13
        //   331: iload           9
        //   333: lload_1        
        //   334: lconst_0       
        //   335: lcmp           
        //   336: ifle            368
        //   339: ifeq            366
        //   342: ifeq            384
        //   345: goto            352
        //   348: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   351: athrow         
        //   352: aload           4
        //   354: iload           14
        //   356: invokevirtual   java/lang/String.indexOf:(I)I
        //   359: goto            366
        //   362: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: iload           9
        //   368: ifeq            383
        //   371: ifge            384
        //   374: goto            381
        //   377: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: iload           11
        //   383: ireturn        
        //   384: iload           9
        //   386: lload_1        
        //   387: lconst_0       
        //   388: lcmp           
        //   389: iflt            427
        //   392: ifne            422
        //   395: iload           13
        //   397: goto            404
        //   400: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: iload           9
        //   406: ifeq            421
        //   409: ifne            422
        //   412: goto            419
        //   415: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   418: athrow         
        //   419: iload           11
        //   421: ireturn        
        //   422: iinc            11, 1
        //   425: iload           9
        //   427: ifne            163
        //   430: iconst_m1      
        //   431: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  54     92     95     99     Ljava/lang/IllegalStateException;
        //  89     135    138    142    Ljava/lang/IllegalStateException;
        //  99     145    148    152    Ljava/lang/IllegalStateException;
        //  178    201    204    208    Ljava/lang/IllegalStateException;
        //  196    211    214    218    Ljava/lang/IllegalStateException;
        //  225    245    248    252    Ljava/lang/IllegalStateException;
        //  240    302    305    309    Ljava/lang/IllegalStateException;
        //  252    312    315    319    Ljava/lang/IllegalStateException;
        //  329    345    348    352    Ljava/lang/IllegalStateException;
        //  342    359    362    366    Ljava/lang/IllegalStateException;
        //  366    374    377    381    Ljava/lang/IllegalStateException;
        //  384    397    400    404    Ljava/lang/IllegalStateException;
        //  404    412    415    419    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan__(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [C
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          122327932363350
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          7
        //    47: aload           4
        //    49: ifnull          81
        //    52: aload_1        
        //    53: lload_2        
        //    54: lconst_0       
        //    55: lcmp           
        //    56: ifle            88
        //    59: iload           7
        //    61: ifne            88
        //    64: goto            71
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: ifnonnull       87
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: ireturn        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_1        
        //    88: invokevirtual   java/lang/String.length:()I
        //    91: iload           7
        //    93: lload_2        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifle            123
        //    99: ifne            121
        //   102: ifne            118
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: iconst_1       
        //   113: ireturn        
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload           4
        //   120: arraylength    
        //   121: iload           7
        //   123: lload_2        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            187
        //   129: ifne            185
        //   132: ifne            148
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: iconst_0       
        //   143: ireturn        
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: lload           5
        //   150: aload_1        
        //   151: aload           4
        //   153: iconst_3       
        //   154: anewarray       Ljava/lang/Object;
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_2       
        //   160: swap           
        //   161: aastore        
        //   162: dup_x1         
        //   163: swap           
        //   164: iconst_1       
        //   165: swap           
        //   166: aastore        
        //   167: dup_x2         
        //   168: dup_x2         
        //   169: pop            
        //   170: new             Ljava/lang/Long;
        //   173: dup_x2         
        //   174: dup_x2         
        //   175: pop            
        //   176: invokespecial   java/lang/Long.<init>:(J)V
        //   179: iconst_0       
        //   180: swap           
        //   181: aastore        
        //   182: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_D:([Ljava/lang/Object;)I
        //   185: iload           7
        //   187: lload_2        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            197
        //   193: ifne            215
        //   196: iconst_m1      
        //   197: if_icmpne       218
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: iconst_1       
        //   208: goto            215
        //   211: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: goto            219
        //   218: iconst_0       
        //   219: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     64     67     71     Ljava/lang/IllegalStateException;
        //  52     74     77     81     Ljava/lang/IllegalStateException;
        //  71     83     83     87     Ljava/lang/IllegalStateException;
        //  88     105    108    112    Ljava/lang/IllegalStateException;
        //  102    114    114    118    Ljava/lang/IllegalStateException;
        //  121    135    138    142    Ljava/lang/IllegalStateException;
        //  132    144    144    148    Ljava/lang/IllegalStateException;
        //  185    200    203    207    Ljava/lang/IllegalStateException;
        //  196    208    211    215    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0071:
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
    
    public static boolean Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x7EB30B0497E6L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0086: {
            Object o = null;
            Label_0065: {
                try {
                    final String s4;
                    final String s3 = (String)(o = (s4 = s));
                    if (!vulcan_t) {
                        break Label_0065;
                    }
                    if (s3 == null) {
                        return false;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s4 = (String)(o = s2);
                try {
                    if (!vulcan_t) {
                        return Vulcan__(new Object[] { s4, s2.toCharArray(), new Long(n) });
                    }
                    if (o == null) {
                        return false;
                    }
                    break Label_0086;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (o == null) {
                    return false;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s4 = s;
        return Vulcan__(new Object[] { s4, s2.toCharArray(), new Long(n) });
    }
    
    public static boolean Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       [C
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          121726636206119
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    45: istore          7
        //    47: aload_1        
        //    48: ifnull          63
        //    51: aload           4
        //    53: ifnonnull       69
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: iconst_1       
        //    64: ireturn        
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload_1        
        //    70: invokevirtual   java/lang/String.length:()I
        //    73: istore          8
        //    75: iload           8
        //    77: iconst_1       
        //    78: isub           
        //    79: istore          9
        //    81: aload           4
        //    83: arraylength    
        //    84: istore          10
        //    86: iload           10
        //    88: iconst_1       
        //    89: isub           
        //    90: istore          11
        //    92: iconst_0       
        //    93: istore          12
        //    95: iload           12
        //    97: iload           8
        //    99: if_icmpge       345
        //   102: aload_1        
        //   103: iload           12
        //   105: invokevirtual   java/lang/String.charAt:(I)C
        //   108: istore          13
        //   110: iconst_0       
        //   111: iload           7
        //   113: ifeq            352
        //   116: istore          14
        //   118: iload           14
        //   120: iload           10
        //   122: if_icmpge       331
        //   125: aload           4
        //   127: iload           14
        //   129: caload         
        //   130: iload           7
        //   132: lload_2        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: ifle            212
        //   138: ifeq            210
        //   141: iload           13
        //   143: iload           7
        //   145: ifeq            99
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: iflt            113
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: if_icmpne       323
        //   164: iload           13
        //   166: lload           5
        //   168: iconst_2       
        //   169: anewarray       Ljava/lang/Object;
        //   172: dup_x2         
        //   173: dup_x2         
        //   174: pop            
        //   175: new             Ljava/lang/Long;
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: invokespecial   java/lang/Long.<init>:(J)V
        //   184: iconst_1       
        //   185: swap           
        //   186: aastore        
        //   187: dup_x1         
        //   188: swap           
        //   189: new             Ljava/lang/Integer;
        //   192: dup_x1         
        //   193: swap           
        //   194: invokespecial   java/lang/Integer.<init>:(I)V
        //   197: iconst_0       
        //   198: swap           
        //   199: aastore        
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_c:([Ljava/lang/Object;)Z
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: iload           7
        //   212: ifeq            322
        //   215: ifeq            321
        //   218: goto            225
        //   221: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: iload           14
        //   227: iload           11
        //   229: iload           7
        //   231: lload_2        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: ifle            269
        //   237: ifeq            267
        //   240: goto            247
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: if_icmpne       263
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: iconst_0       
        //   258: ireturn        
        //   259: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: iload           12
        //   265: iload           9
        //   267: iload           7
        //   269: ifeq            316
        //   272: if_icmpge       323
        //   275: goto            282
        //   278: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: aload           4
        //   284: iload           14
        //   286: iconst_1       
        //   287: iadd           
        //   288: caload         
        //   289: iload           7
        //   291: ifeq            320
        //   294: goto            301
        //   297: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: aload_1        
        //   302: iload           12
        //   304: iconst_1       
        //   305: iadd           
        //   306: invokevirtual   java/lang/String.charAt:(I)C
        //   309: goto            316
        //   312: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   315: athrow         
        //   316: if_icmpne       323
        //   319: iconst_0       
        //   320: ireturn        
        //   321: iconst_0       
        //   322: ireturn        
        //   323: iinc            14, 1
        //   326: iload           7
        //   328: ifne            118
        //   331: iinc            12, 1
        //   334: iload           7
        //   336: lload_2        
        //   337: lconst_0       
        //   338: lcmp           
        //   339: iflt            130
        //   342: ifne            95
        //   345: lload_2        
        //   346: lconst_0       
        //   347: lcmp           
        //   348: ifle            102
        //   351: iconst_1       
        //   352: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     56     59     63     Ljava/lang/IllegalStateException;
        //  51     65     65     69     Ljava/lang/IllegalStateException;
        //  125    148    157    161    Ljava/lang/IllegalStateException;
        //  161    203    206    210    Ljava/lang/IllegalStateException;
        //  210    218    221    225    Ljava/lang/IllegalStateException;
        //  215    240    243    247    Ljava/lang/IllegalStateException;
        //  225    250    253    257    Ljava/lang/IllegalStateException;
        //  247    259    259    263    Ljava/lang/IllegalStateException;
        //  267    275    278    282    Ljava/lang/IllegalStateException;
        //  272    294    297    301    Ljava/lang/IllegalStateException;
        //  282    309    312    316    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0225:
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
    
    public static boolean Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x4534D1DD5557L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0084: {
            Object o = null;
            Label_0063: {
                try {
                    final String s4;
                    final String s3 = (String)(o = (s4 = s));
                    if (!vulcan_t) {
                        break Label_0063;
                    }
                    if (s3 == null) {
                        return true;
                    }
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                String s4 = (String)(o = s2);
                try {
                    if (!vulcan_t) {
                        return Vulcan_X(new Object[] { s4, new Long(n), s2.toCharArray() });
                    }
                    if (o == null) {
                        return true;
                    }
                    break Label_0084;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (o == null) {
                    return true;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        String s4 = s;
        return Vulcan_X(new Object[] { s4, new Long(n), s2.toCharArray() });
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
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    35: istore          5
        //    37: aload_2        
        //    38: ifnull          64
        //    41: aload_1        
        //    42: iload           5
        //    44: ifne            71
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: ifnonnull       70
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: iconst_m1      
        //    65: ireturn        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_1        
        //    71: arraylength    
        //    72: istore          6
        //    74: ldc_w           2147483647
        //    77: istore          7
        //    79: iconst_0       
        //    80: istore          8
        //    82: iconst_0       
        //    83: istore          9
        //    85: iload           9
        //    87: iload           6
        //    89: if_icmpge       240
        //    92: aload_1        
        //    93: iload           9
        //    95: aaload         
        //    96: astore          10
        //    98: iload           5
        //   100: ifne            283
        //   103: aload           10
        //   105: iload           5
        //   107: ifne            159
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: lload_3        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: iflt            152
        //   123: ifnonnull       151
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iload           5
        //   135: lload_3        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: iflt            237
        //   141: ifeq            232
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_2        
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload           10
        //   161: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;)I
        //   164: istore          8
        //   166: iload           8
        //   168: iconst_m1      
        //   169: iload           5
        //   171: ifne            225
        //   174: if_icmpne       202
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           5
        //   186: lload_3        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: iflt            237
        //   192: ifeq            232
        //   195: goto            202
        //   198: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: iload           8
        //   204: iload           5
        //   206: ifne            230
        //   209: goto            216
        //   212: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: iload           7
        //   218: goto            225
        //   221: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: if_icmpge       232
        //   228: iload           8
        //   230: istore          7
        //   232: iinc            9, 1
        //   235: iload           5
        //   237: ifeq            85
        //   240: iload           7
        //   242: lload_3        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: ifle            285
        //   248: iload           5
        //   250: lload_3        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            262
        //   256: ifne            280
        //   259: ldc_w           2147483647
        //   262: if_icmpne       283
        //   265: goto            272
        //   268: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: iconst_m1      
        //   273: goto            280
        //   276: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: goto            285
        //   283: iload           7
        //   285: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  37     47     50     54     Ljava/lang/IllegalStateException;
        //  41     57     60     64     Ljava/lang/IllegalStateException;
        //  54     66     66     70     Ljava/lang/IllegalStateException;
        //  98     110    113    117    Ljava/lang/IllegalStateException;
        //  103    126    129    133    Ljava/lang/IllegalStateException;
        //  117    144    147    151    Ljava/lang/IllegalStateException;
        //  133    152    155    159    Ljava/lang/IllegalStateException;
        //  166    177    180    184    Ljava/lang/IllegalStateException;
        //  174    195    198    202    Ljava/lang/IllegalStateException;
        //  184    209    212    216    Ljava/lang/IllegalStateException;
        //  202    218    221    225    Ljava/lang/IllegalStateException;
        //  240    265    268    272    Ljava/lang/IllegalStateException;
        //  259    273    276    280    Ljava/lang/IllegalStateException;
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
    
    public static int Vulcan__(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/String;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    35: istore          5
        //    37: aload_1        
        //    38: ifnull          64
        //    41: aload_2        
        //    42: iload           5
        //    44: ifeq            71
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: ifnonnull       70
        //    57: goto            64
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: iconst_m1      
        //    65: ireturn        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_2        
        //    71: arraylength    
        //    72: istore          6
        //    74: iconst_m1      
        //    75: istore          7
        //    77: iconst_0       
        //    78: istore          8
        //    80: iconst_0       
        //    81: istore          9
        //    83: iload           9
        //    85: iload           6
        //    87: if_icmpge       183
        //    90: aload_2        
        //    91: iload           9
        //    93: aaload         
        //    94: astore          10
        //    96: lload_3        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            146
        //   102: aload           10
        //   104: iload           5
        //   106: ifeq            139
        //   109: ifnonnull       131
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: iload           5
        //   121: ifne            175
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_1        
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           10
        //   141: invokevirtual   java/lang/String.lastIndexOf:(Ljava/lang/String;)I
        //   144: istore          8
        //   146: iload           5
        //   148: lload_3        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            180
        //   154: ifeq            178
        //   157: iload           8
        //   159: iload           7
        //   161: if_icmple       175
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iload           8
        //   173: istore          7
        //   175: iinc            9, 1
        //   178: iload           5
        //   180: ifne            83
        //   183: iload           7
        //   185: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  37     47     50     54     Ljava/lang/IllegalStateException;
        //  41     57     60     64     Ljava/lang/IllegalStateException;
        //  54     66     66     70     Ljava/lang/IllegalStateException;
        //  96     112    115    119    Ljava/lang/IllegalStateException;
        //  109    124    127    131    Ljava/lang/IllegalStateException;
        //  119    132    135    139    Ljava/lang/IllegalStateException;
        //  146    164    167    171    Ljava/lang/IllegalStateException;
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
    
    public static String Vulcan_e(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        int intValue = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final int vulcan_P = Vulcan_B.Vulcan_P() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        Label_0111: {
            int n7 = 0;
            Label_0109: {
                Label_0085: {
                    int n2 = 0;
                    int n4 = 0;
                    Label_0083: {
                        try {
                            final int n3;
                            n2 = (n3 = intValue);
                            final int n5;
                            n4 = (n5 = vulcan_P);
                            if (n < 0L) {
                                break Label_0085;
                            }
                            if (n4 != 0) {
                                break Label_0085;
                            }
                            if (n2 >= 0) {
                                break Label_0083;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                        intValue += s.length();
                    }
                    final int n6;
                    int n3 = n6 = intValue;
                    try {
                        n7 = vulcan_P;
                        if (n < 0L) {
                            break Label_0111;
                        }
                        if (n4 != 0) {
                            break Label_0111;
                        }
                        if (n2 >= 0) {
                            break Label_0109;
                        }
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                intValue = 0;
            }
            int n3 = intValue;
            try {
                s.length();
                if (n3 > n7) {
                    return "";
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        return s.substring(intValue);
    }
    
    public static String Vulcan_af(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        int intValue = (int)array[2];
        int n = (int)array[3];
        final long n2 = Vulcan_eo.a ^ longValue;
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        int n11 = 0;
        Label_0235: {
            Label_0219: {
                int n14 = 0;
                Label_0217: {
                    Label_0193: {
                        int n12 = 0;
                        Label_0181: {
                            int n5 = 0;
                            int n7 = 0;
                            Label_0159: {
                                Label_0128: {
                                    Label_0126: {
                                        Label_0096: {
                                            int n3 = 0;
                                            int n6 = 0;
                                            Label_0094: {
                                                try {
                                                    final int n4;
                                                    n3 = (n4 = (n5 = n));
                                                    final int length;
                                                    n6 = (length = (n7 = vulcan_t));
                                                    if (n2 < 0L) {
                                                        break Label_0096;
                                                    }
                                                    if (n6 == 0) {
                                                        break Label_0096;
                                                    }
                                                    if (n3 >= 0) {
                                                        break Label_0094;
                                                    }
                                                }
                                                catch (final IllegalStateException ex2) {
                                                    throw a(ex2);
                                                }
                                                n += s.length();
                                            }
                                            final int n8;
                                            int n4 = n8 = (n5 = intValue);
                                            try {
                                                final int length;
                                                n7 = (length = vulcan_t);
                                                if (n2 < 0L) {
                                                    break Label_0128;
                                                }
                                                if (n6 == 0) {
                                                    break Label_0128;
                                                }
                                                if (n3 >= 0) {
                                                    break Label_0126;
                                                }
                                            }
                                            catch (final IllegalStateException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        intValue += s.length();
                                    }
                                    int n4;
                                    n5 = (n4 = n);
                                    try {
                                        final int length;
                                        n7 = (length = s.length());
                                        if (n2 <= 0L || vulcan_t == 0) {
                                            break Label_0181;
                                        }
                                        if (n4 <= length) {
                                            break Label_0159;
                                        }
                                    }
                                    catch (final IllegalStateException ex4) {
                                        throw a(ex4);
                                    }
                                }
                                n = s.length();
                                try {
                                    final int n10;
                                    final int n9 = n5 = (n10 = (n11 = intValue));
                                    final int n13;
                                    n12 = (n13 = vulcan_t);
                                    if (n2 <= 0L) {
                                        break Label_0193;
                                    }
                                    if (n12 == 0) {
                                        break Label_0193;
                                    }
                                    n7 = n;
                                }
                                catch (final IllegalStateException ex5) {
                                    throw a(ex5);
                                }
                            }
                            try {
                                if (n5 > n7) {
                                    return "";
                                }
                            }
                            catch (final IllegalStateException ex6) {
                                throw a(ex6);
                            }
                        }
                        int n9;
                        int n10 = n9 = (n11 = intValue);
                        try {
                            n14 = vulcan_t;
                            if (n2 <= 0L) {
                                break Label_0219;
                            }
                            if (n12 == 0) {
                                break Label_0219;
                            }
                            if (n9 >= 0) {
                                break Label_0217;
                            }
                        }
                        catch (final IllegalStateException ex7) {
                            throw a(ex7);
                        }
                    }
                    intValue = 0;
                }
                int n10;
                n11 = (n10 = n);
                try {
                    if (n14 == 0) {
                        break Label_0235;
                    }
                    if (n10 >= 0) {
                        return s.substring(intValue, n);
                    }
                }
                catch (final IllegalStateException ex8) {
                    throw a(ex8);
                }
            }
            n11 = 0;
        }
        n = n11;
        return s.substring(intValue, n);
    }
    
    public static String Vulcan_d(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        String s2 = null;
        Label_0098: {
            int length = 0;
            int n3 = 0;
            Label_0081: {
                int n2;
                try {
                    n2 = (length = intValue);
                    n3 = vulcan_t;
                    if (n <= 0L) {
                        break Label_0098;
                    }
                    if (n3 == 0) {
                        break Label_0098;
                    }
                    if (n2 < 0) {
                        return "";
                    }
                    break Label_0081;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
                try {
                    if (n2 < 0) {
                        return "";
                    }
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
                try {
                    s2 = s;
                    if (vulcan_t == 0) {
                        return s2;
                    }
                    length = s2.length();
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (length <= n3) {
                    return s;
                }
            }
            catch (final IllegalStateException ex5) {
                throw a(ex5);
            }
        }
        s.substring(0, intValue);
        return s2;
    }
    
    public static String Vulcan_NW(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        String s2 = null;
        Label_0095: {
            int length = 0;
            int n3 = 0;
            Label_0079: {
                int n2;
                try {
                    n2 = (length = intValue);
                    n3 = vulcan_t;
                    if (n < 0L) {
                        break Label_0095;
                    }
                    if (n3 == 0) {
                        break Label_0095;
                    }
                    if (n2 < 0) {
                        return "";
                    }
                    break Label_0079;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
                try {
                    if (n2 < 0) {
                        return "";
                    }
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
                try {
                    s2 = s;
                    if (vulcan_t == 0) {
                        return s2;
                    }
                    length = s2.length();
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (length <= n3) {
                    return s;
                }
            }
            catch (final IllegalStateException ex5) {
                throw a(ex5);
            }
        }
        s.substring(s.length() - intValue);
        return s2;
    }
    
    public static String Vulcan_a6(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = Vulcan_eo.a ^ longValue;
        final int vulcan_P = Vulcan_B.Vulcan_P() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        String s3 = null;
        Label_0163: {
            int length = 0;
            Label_0146: {
                Label_0122: {
                    Label_0120: {
                        int n3 = 0;
                        Label_0087: {
                            int n5;
                            try {
                                final int n4;
                                final int n2 = n3 = (n4 = (length = intValue2));
                                final int n7;
                                final int n6;
                                n5 = (n6 = (n7 = vulcan_P));
                                if (n <= 0L) {
                                    break Label_0087;
                                }
                                if (n5 != 0) {
                                    break Label_0087;
                                }
                                if (n2 < 0) {
                                    return "";
                                }
                            }
                            catch (final IllegalStateException ex2) {
                                throw a(ex2);
                            }
                            int n4 = n3 = (length = intValue);
                            try {
                                final int n6;
                                final int n7 = n6 = vulcan_P;
                                if (n < 0L) {
                                    break Label_0122;
                                }
                                if (n5 != 0) {
                                    break Label_0122;
                                }
                                final String s2 = s;
                                final int n8 = s2.length();
                                if (n3 > n8) {
                                    return "";
                                }
                                break Label_0120;
                            }
                            catch (final IllegalStateException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            final String s2 = s;
                            final int n8 = s2.length();
                            if (n3 > n8) {
                                return "";
                            }
                        }
                        catch (final IllegalStateException ex4) {
                            throw a(ex4);
                        }
                    }
                    int n4;
                    length = (n4 = intValue);
                    try {
                        final int n6;
                        final int n7 = n6 = vulcan_P;
                        if (n < 0L) {
                            break Label_0163;
                        }
                        if (n6 != 0) {
                            break Label_0163;
                        }
                        if (n4 >= 0) {
                            break Label_0146;
                        }
                    }
                    catch (final IllegalStateException ex5) {
                        throw a(ex5);
                    }
                }
                intValue = 0;
                try {
                    s3 = s;
                    if (vulcan_P != 0) {
                        return s3;
                    }
                    length = s3.length();
                }
                catch (final IllegalStateException ex6) {
                    throw a(ex6);
                }
            }
            try {
                final int n7 = intValue + intValue2;
                if (length <= n7) {
                    return s.substring(intValue);
                }
            }
            catch (final IllegalStateException ex7) {
                throw a(ex7);
            }
        }
        s.substring(intValue, intValue + intValue2);
        return s3;
    }
    
    public static String Vulcan_kV(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          13995689313900
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_2        
        //    47: iload           7
        //    49: ifne            123
        //    52: lload           5
        //    54: dup2_x1        
        //    55: pop2           
        //    56: iconst_2       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x1         
        //    61: swap           
        //    62: iconst_1       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x2         
        //    66: dup_x2         
        //    67: pop            
        //    68: new             Ljava/lang/Long;
        //    71: dup_x2         
        //    72: dup_x2         
        //    73: pop            
        //    74: invokespecial   java/lang/Long.<init>:(J)V
        //    77: iconst_0       
        //    78: swap           
        //    79: aastore        
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    83: ifne            122
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload_1        
        //    94: lload_3        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            125
        //   100: iload           7
        //   102: ifne            125
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: ifnonnull       124
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_2        
        //   123: areturn        
        //   124: aload_1        
        //   125: invokevirtual   java/lang/String.length:()I
        //   128: iload           7
        //   130: ifne            155
        //   133: ifne            150
        //   136: goto            143
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ldc             ""
        //   145: areturn        
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload_2        
        //   151: aload_1        
        //   152: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;)I
        //   155: istore          8
        //   157: iload           8
        //   159: iconst_m1      
        //   160: if_icmpne       169
        //   163: aload_2        
        //   164: areturn        
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: aload_2        
        //   170: iconst_0       
        //   171: iload           8
        //   173: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   176: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  46     86     89     93     Ljava/lang/IllegalStateException;
        //  52     105    108    112    Ljava/lang/IllegalStateException;
        //  93     115    118    122    Ljava/lang/IllegalStateException;
        //  125    136    139    143    Ljava/lang/IllegalStateException;
        //  133    146    146    150    Ljava/lang/IllegalStateException;
        //  157    165    165    169    Ljava/lang/IllegalStateException;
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
    
    public static String Vulcan_m(final Object[] array) {
        final String s = (String)array[0];
        final String str = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2] ^ 0x203255D54A3DL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String s4 = null;
        Label_0127: {
            Label_0125: {
                String s3 = null;
                Label_0103: {
                    Label_0102: {
                        String s2;
                        try {
                            s2 = (s3 = (s4 = s));
                            if (!vulcan_t) {
                                break Label_0103;
                            }
                            final long n2 = n;
                            final int n3 = 2;
                            final Object[] array2 = new Object[n3];
                            final int n4 = 1;
                            array2[n4] = s2;
                            final Long n5 = new Long(n2);
                            final int n6 = 0;
                            array2[n6] = n5;
                            final boolean b = Vulcan_a(array2);
                            if (b) {
                                return s;
                            }
                            break Label_0102;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            final long n2 = n;
                            final int n3 = 2;
                            final Object[] array2 = new Object[n3];
                            final int n4 = 1;
                            array2[n4] = s2;
                            final Long n5 = new Long(n2);
                            final int n6 = 0;
                            array2[n6] = n5;
                            final boolean b = Vulcan_a(array2);
                            if (b) {
                                return s;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    s4 = (s3 = str);
                    try {
                        if (!vulcan_t) {
                            break Label_0127;
                        }
                        if (s3 == null) {
                            return "";
                        }
                        break Label_0125;
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (s3 == null) {
                        return "";
                    }
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            s4 = s;
        }
        final int index = s4.indexOf(str);
        try {
            if (index == -1) {
                return "";
            }
        }
        catch (final IllegalStateException ex5) {
            throw a(ex5);
        }
        return s.substring(index + str.length());
    }
    
    public static String Vulcan_S(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_1       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          16005358014776
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          7
        //    47: aload_3        
        //    48: iload           7
        //    50: ifne            148
        //    53: lload           5
        //    55: dup2_x1        
        //    56: pop2           
        //    57: iconst_2       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x1         
        //    62: swap           
        //    63: iconst_1       
        //    64: swap           
        //    65: aastore        
        //    66: dup_x2         
        //    67: dup_x2         
        //    68: pop            
        //    69: new             Ljava/lang/Long;
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokespecial   java/lang/Long.<init>:(J)V
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    84: ifne            147
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: lload           5
        //    96: aload           4
        //    98: iconst_2       
        //    99: anewarray       Ljava/lang/Object;
        //   102: dup_x1         
        //   103: swap           
        //   104: iconst_1       
        //   105: swap           
        //   106: aastore        
        //   107: dup_x2         
        //   108: dup_x2         
        //   109: pop            
        //   110: new             Ljava/lang/Long;
        //   113: dup_x2         
        //   114: dup_x2         
        //   115: pop            
        //   116: invokespecial   java/lang/Long.<init>:(J)V
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   125: iload           7
        //   127: ifne            155
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifeq            149
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: aload_3        
        //   148: areturn        
        //   149: aload_3        
        //   150: aload           4
        //   152: invokevirtual   java/lang/String.lastIndexOf:(Ljava/lang/String;)I
        //   155: istore          8
        //   157: iload           8
        //   159: iconst_m1      
        //   160: if_icmpne       169
        //   163: aload_3        
        //   164: areturn        
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: aload_3        
        //   170: iconst_0       
        //   171: iload           8
        //   173: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   176: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     87     90     94     Ljava/lang/IllegalStateException;
        //  53     130    133    137    Ljava/lang/IllegalStateException;
        //  94     140    143    147    Ljava/lang/IllegalStateException;
        //  157    165    165    169    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    public static String Vulcan_U(final Object[] array) {
        final String s = (String)array[0];
        final String str = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final long n2 = n ^ 0x607C0E8E72FDL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        int n4 = 0;
        Label_0154: {
            Label_0149: {
                int vulcan_a = 0;
                Label_0127: {
                    Label_0097: {
                        int n3;
                        try {
                            n3 = (vulcan_a = (n4 = (Vulcan_a(new Object[] { new Long(n2), s }) ? 1 : 0)));
                            if (vulcan_P) {
                                break Label_0127;
                            }
                            if (n3 != 0) {
                                return s;
                            }
                            break Label_0097;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n3 != 0) {
                                return s;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    n4 = (vulcan_a = (Vulcan_a(new Object[] { new Long(n2), str }) ? 1 : 0));
                    try {
                        if (vulcan_P) {
                            break Label_0154;
                        }
                        if (vulcan_a != 0) {
                            return "";
                        }
                        break Label_0149;
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (vulcan_a != 0) {
                        return "";
                    }
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            n4 = s.lastIndexOf(str);
        }
        final int n5 = n4;
        Label_0198: {
            int n7 = 0;
            int n9 = 0;
            Label_0180: {
                int n6;
                int n8;
                try {
                    n6 = (n7 = n5);
                    n8 = (n9 = -1);
                    if (n <= 0L || vulcan_P) {
                        break Label_0198;
                    }
                    if (n6 != n8) {
                        break Label_0180;
                    }
                    return "";
                }
                catch (final IllegalStateException ex5) {
                    throw a(ex5);
                }
                try {
                    if (n6 == n8) {
                        return "";
                    }
                    n7 = n5;
                    n9 = s.length() - str.length();
                }
                catch (final IllegalStateException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (n7 == n9) {
                    return "";
                }
            }
            catch (final IllegalStateException ex7) {
                throw a(ex7);
            }
        }
        return s.substring(n5 + str.length());
    }
    
    public static String Vulcan_K(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String s2 = (String)array[2];
        return Vulcan_JP(new Object[] { s, new Long(Vulcan_eo.a ^ longValue ^ 0x1F32FF4EBADFL), s2, s2 });
    }
    
    public static String Vulcan_JP(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/String;
        //    32: astore_3       
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    37: lload           4
        //    39: lxor           
        //    40: lstore          4
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          6
        //    47: aload_1        
        //    48: iload           6
        //    50: ifne            64
        //    53: ifnull          102
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_2        
        //    64: iload           6
        //    66: lload           4
        //    68: lconst_0       
        //    69: lcmp           
        //    70: iflt            89
        //    73: ifne            87
        //    76: ifnull          102
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload_3        
        //    87: iload           6
        //    89: ifne            109
        //    92: ifnonnull       108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aconst_null    
        //   103: areturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_1        
        //   109: aload_2        
        //   110: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;)I
        //   113: istore          7
        //   115: iload           7
        //   117: iload           6
        //   119: lload           4
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            130
        //   126: ifne            159
        //   129: iconst_m1      
        //   130: if_icmpeq       185
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_1        
        //   141: aload_3        
        //   142: iload           7
        //   144: aload_2        
        //   145: invokevirtual   java/lang/String.length:()I
        //   148: iadd           
        //   149: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: istore          8
        //   161: iload           8
        //   163: iconst_m1      
        //   164: if_icmpeq       185
        //   167: aload_1        
        //   168: iload           7
        //   170: aload_2        
        //   171: invokevirtual   java/lang/String.length:()I
        //   174: iadd           
        //   175: iload           8
        //   177: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   180: areturn        
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aconst_null    
        //   186: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     56     59     63     Ljava/lang/IllegalStateException;
        //  64     79     82     86     Ljava/lang/IllegalStateException;
        //  87     95     98     102    Ljava/lang/IllegalStateException;
        //  92     104    104    108    Ljava/lang/IllegalStateException;
        //  115    133    136    140    Ljava/lang/IllegalStateException;
        //  129    152    155    159    Ljava/lang/IllegalStateException;
        //  161    181    181    185    Ljava/lang/IllegalStateException;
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
    
    public static String[] Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/String;
        //    21: astore_3       
        //    22: dup            
        //    23: iconst_3       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore          4
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    37: lload           4
        //    39: lxor           
        //    40: lstore          4
        //    42: lload           4
        //    44: dup2           
        //    45: ldc2_w          39916794330970
        //    48: lxor           
        //    49: lstore          6
        //    51: pop2           
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    55: istore          8
        //    57: aload_2        
        //    58: iload           8
        //    60: ifne            74
        //    63: ifnull          179
        //    66: goto            73
        //    69: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_1        
        //    74: lload           6
        //    76: dup2_x1        
        //    77: pop2           
        //    78: iconst_2       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x1         
        //    83: swap           
        //    84: iconst_1       
        //    85: swap           
        //    86: aastore        
        //    87: dup_x2         
        //    88: dup_x2         
        //    89: pop            
        //    90: new             Ljava/lang/Long;
        //    93: dup_x2         
        //    94: dup_x2         
        //    95: pop            
        //    96: invokespecial   java/lang/Long.<init>:(J)V
        //    99: iconst_0       
        //   100: swap           
        //   101: aastore        
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   105: iload           8
        //   107: lload           4
        //   109: lconst_0       
        //   110: lcmp           
        //   111: ifle            166
        //   114: ifne            164
        //   117: ifne            179
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: lload           6
        //   129: aload_3        
        //   130: iconst_2       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x1         
        //   135: swap           
        //   136: iconst_1       
        //   137: swap           
        //   138: aastore        
        //   139: dup_x2         
        //   140: dup_x2         
        //   141: pop            
        //   142: new             Ljava/lang/Long;
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokespecial   java/lang/Long.<init>:(J)V
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   157: goto            164
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: iload           8
        //   166: ifne            189
        //   169: ifeq            185
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aconst_null    
        //   180: areturn        
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aload_2        
        //   186: invokevirtual   java/lang/String.length:()I
        //   189: istore          9
        //   191: iload           9
        //   193: iload           8
        //   195: ifne            220
        //   198: ifne            216
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //   211: areturn        
        //   212: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: aload_3        
        //   217: invokevirtual   java/lang/String.length:()I
        //   220: istore          10
        //   222: aload_1        
        //   223: invokevirtual   java/lang/String.length:()I
        //   226: istore          11
        //   228: new             Ljava/util/ArrayList;
        //   231: dup            
        //   232: invokespecial   java/util/ArrayList.<init>:()V
        //   235: astore          12
        //   237: iconst_0       
        //   238: istore          13
        //   240: iload           13
        //   242: iload           9
        //   244: iload           10
        //   246: isub           
        //   247: if_icmpge       415
        //   250: aload_2        
        //   251: aload_1        
        //   252: iload           13
        //   254: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   257: istore          14
        //   259: iload           14
        //   261: lload           4
        //   263: lconst_0       
        //   264: lcmp           
        //   265: iflt            448
        //   268: iload           8
        //   270: ifne            448
        //   273: iload           8
        //   275: ifne            335
        //   278: goto            285
        //   281: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   284: athrow         
        //   285: lload           4
        //   287: lconst_0       
        //   288: lcmp           
        //   289: ifle            326
        //   292: ifge            321
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: lload           4
        //   304: lconst_0       
        //   305: lcmp           
        //   306: ifle            415
        //   309: iload           8
        //   311: ifeq            415
        //   314: goto            321
        //   317: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: iload           14
        //   323: iload           11
        //   325: iadd           
        //   326: istore          14
        //   328: aload_2        
        //   329: aload_3        
        //   330: iload           14
        //   332: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   335: istore          15
        //   337: iload           15
        //   339: lload           4
        //   341: lconst_0       
        //   342: lcmp           
        //   343: ifle            412
        //   346: iload           8
        //   348: ifne            408
        //   351: ifge            380
        //   354: goto            361
        //   357: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: lload           4
        //   363: lconst_0       
        //   364: lcmp           
        //   365: ifle            415
        //   368: iload           8
        //   370: ifeq            415
        //   373: goto            380
        //   376: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: aload           12
        //   382: aload_2        
        //   383: iload           14
        //   385: iload           15
        //   387: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   390: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   395: pop            
        //   396: iload           15
        //   398: iload           10
        //   400: iadd           
        //   401: goto            408
        //   404: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: istore          13
        //   410: iload           8
        //   412: ifeq            240
        //   415: aload           12
        //   417: iload           8
        //   419: lload           4
        //   421: lconst_0       
        //   422: lcmp           
        //   423: iflt            466
        //   426: lload           4
        //   428: lconst_0       
        //   429: lcmp           
        //   430: ifle            466
        //   433: ifne            459
        //   436: invokeinterface java/util/List.isEmpty:()Z
        //   441: goto            448
        //   444: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: ifeq            457
        //   451: aconst_null    
        //   452: areturn        
        //   453: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: aload           12
        //   459: aload           12
        //   461: invokeinterface java/util/List.size:()I
        //   466: anewarray       Ljava/lang/String;
        //   469: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   474: checkcast       [Ljava/lang/String;
        //   477: checkcast       [Ljava/lang/String;
        //   480: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  57     66     69     73     Ljava/lang/IllegalStateException;
        //  74     120    123    127    Ljava/lang/IllegalStateException;
        //  117    157    160    164    Ljava/lang/IllegalStateException;
        //  164    172    175    179    Ljava/lang/IllegalStateException;
        //  169    181    181    185    Ljava/lang/IllegalStateException;
        //  191    201    204    208    Ljava/lang/IllegalStateException;
        //  198    212    212    216    Ljava/lang/IllegalStateException;
        //  259    278    281    285    Ljava/lang/IllegalStateException;
        //  273    295    298    302    Ljava/lang/IllegalStateException;
        //  285    314    317    321    Ljava/lang/IllegalStateException;
        //  337    354    357    361    Ljava/lang/IllegalStateException;
        //  351    373    376    380    Ljava/lang/IllegalStateException;
        //  361    401    404    408    Ljava/lang/IllegalStateException;
        //  415    441    444    448    Ljava/lang/IllegalStateException;
        //  448    453    453    457    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0285:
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
    
    public static String Vulcan_a(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String s2 = (String)array[2];
        return Vulcan_JP(new Object[] { s, new Long(Vulcan_eo.a ^ longValue ^ 0x28B0BE3D84BL), s2, s2 });
    }
    
    public static String Vulcan_Ju(final Object[] array) {
        return Vulcan_JP(new Object[] { array[1], new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x65BE09F88B0BL), array[2], array[3] });
    }
    
    public static String[] Vulcan_E(final Object[] array) {
        return Vulcan_P(new Object[] { array[1], new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x23E2F18D8D66L), null, new Integer(-1) });
    }
    
    public static String[] Vulcan_e(final Object[] array) {
        return Vulcan_X(new Object[] { array[0], new Integer((int)array[1]), new Boolean(false), new Long(Vulcan_eo.a ^ (long)array[2] ^ 0x3F17B7057AA0L) });
    }
    
    public static String[] Vulcan_V(final Object[] array) {
        return Vulcan__(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x4C3D77F9979CL), array[0], array[2], new Integer(-1), new Boolean(false) });
    }
    
    public static String[] Vulcan_P(final Object[] array) {
        return Vulcan__(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x5805F78E75FDL), array[0], array[2], new Integer((int)array[3]), new Boolean(false) });
    }
    
    public static String[] Vulcan_S(final Object[] array) {
        return Vulcan_j(new Object[] { new Long(Vulcan_eo.a ^ (long)array[2] ^ 0x4F34EB2E40B6L), array[0], array[1], new Integer(-1), new Boolean(false) });
    }
    
    public static String[] Vulcan_l(final Object[] array) {
        return Vulcan_j(new Object[] { new Long(Vulcan_eo.a ^ (long)array[3] ^ 0x1F0423D4A65BL), array[0], array[1], new Integer((int)array[2]), new Boolean(false) });
    }
    
    public static String[] Vulcan_f(final Object[] array) {
        return Vulcan_j(new Object[] { new Long(Vulcan_eo.a ^ (long)array[2] ^ 0x1B076FE782BEL), array[0], array[1], new Integer(-1), new Boolean(true) });
    }
    
    public static String[] Vulcan_Q(final Object[] array) {
        return Vulcan_j(new Object[] { new Long(Vulcan_eo.a ^ (long)array[3] ^ 0x612A1F123CC5L), array[0], array[1], new Integer((int)array[2]), new Boolean(true) });
    }
    
    private static String[] Vulcan_j(final Object[] p0) {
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
        //    10: lstore          5
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/String;
        //    18: astore          4
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/String;
        //    26: astore_2       
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore_3       
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Boolean;
        //    43: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    46: istore_1       
        //    47: pop            
        //    48: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    51: lload           5
        //    53: lxor           
        //    54: lstore          5
        //    56: lload           5
        //    58: dup2           
        //    59: ldc2_w          46389614676861
        //    62: lxor           
        //    63: lstore          7
        //    65: pop2           
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    69: istore          13
        //    71: aload           4
        //    73: iload           13
        //    75: ifeq            96
        //    78: ifnonnull       94
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aconst_null    
        //    89: areturn        
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: aload           4
        //    96: invokevirtual   java/lang/String.length:()I
        //    99: istore          14
        //   101: lload           5
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            121
        //   108: iload           14
        //   110: ifne            121
        //   113: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //   116: areturn        
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload_2        
        //   122: iload           13
        //   124: ifeq            167
        //   127: ifnull          165
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ldc             ""
        //   139: aload_2        
        //   140: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   143: iload           13
        //   145: ifeq            251
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ifeq            247
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: aload           4
        //   167: aconst_null    
        //   168: iload_3        
        //   169: iload_1        
        //   170: istore          9
        //   172: istore          10
        //   174: astore          11
        //   176: astore          12
        //   178: lload           7
        //   180: aload           12
        //   182: aload           11
        //   184: iload           10
        //   186: iload           9
        //   188: iconst_5       
        //   189: anewarray       Ljava/lang/Object;
        //   192: dup_x1         
        //   193: swap           
        //   194: new             Ljava/lang/Boolean;
        //   197: dup_x1         
        //   198: swap           
        //   199: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   202: iconst_4       
        //   203: swap           
        //   204: aastore        
        //   205: dup_x1         
        //   206: swap           
        //   207: new             Ljava/lang/Integer;
        //   210: dup_x1         
        //   211: swap           
        //   212: invokespecial   java/lang/Integer.<init>:(I)V
        //   215: iconst_3       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: iconst_2       
        //   221: swap           
        //   222: aastore        
        //   223: dup_x1         
        //   224: swap           
        //   225: iconst_1       
        //   226: swap           
        //   227: aastore        
        //   228: dup_x2         
        //   229: dup_x2         
        //   230: pop            
        //   231: new             Ljava/lang/Long;
        //   234: dup_x2         
        //   235: dup_x2         
        //   236: pop            
        //   237: invokespecial   java/lang/Long.<init>:(J)V
        //   240: iconst_0       
        //   241: swap           
        //   242: aastore        
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan__:([Ljava/lang/Object;)[Ljava/lang/String;
        //   246: areturn        
        //   247: aload_2        
        //   248: invokevirtual   java/lang/String.length:()I
        //   251: istore          15
        //   253: new             Ljava/util/ArrayList;
        //   256: dup            
        //   257: invokespecial   java/util/ArrayList.<init>:()V
        //   260: astore          16
        //   262: iconst_0       
        //   263: istore          17
        //   265: iconst_0       
        //   266: istore          18
        //   268: iconst_0       
        //   269: istore          19
        //   271: iload           19
        //   273: iload           14
        //   275: if_icmpge       580
        //   278: aload           4
        //   280: aload_2        
        //   281: iload           18
        //   283: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   286: istore          19
        //   288: iload           19
        //   290: lload           5
        //   292: lconst_0       
        //   293: lcmp           
        //   294: ifle            577
        //   297: iload           13
        //   299: ifeq            573
        //   302: iconst_m1      
        //   303: if_icmple       558
        //   306: goto            313
        //   309: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: iload           19
        //   315: iload           13
        //   317: lload           5
        //   319: lconst_0       
        //   320: lcmp           
        //   321: iflt            454
        //   324: ifeq            445
        //   327: goto            334
        //   330: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: iload           18
        //   336: if_icmple       444
        //   339: goto            346
        //   342: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: iinc            17, 1
        //   349: iload           17
        //   351: lload           5
        //   353: lconst_0       
        //   354: lcmp           
        //   355: iflt            434
        //   358: iload_3        
        //   359: iload           13
        //   361: ifeq            429
        //   364: goto            371
        //   367: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: if_icmpne       410
        //   374: goto            381
        //   377: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: iload           14
        //   383: istore          19
        //   385: aload           16
        //   387: aload           4
        //   389: iload           18
        //   391: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   394: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   397: pop            
        //   398: iload           13
        //   400: lload           5
        //   402: lconst_0       
        //   403: lcmp           
        //   404: ifle            427
        //   407: ifne            271
        //   410: aload           16
        //   412: aload           4
        //   414: iload           18
        //   416: iload           19
        //   418: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   421: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   424: pop            
        //   425: iload           19
        //   427: iload           15
        //   429: iadd           
        //   430: istore          18
        //   432: iload           13
        //   434: lload           5
        //   436: lconst_0       
        //   437: lcmp           
        //   438: ifle            273
        //   441: ifne            271
        //   444: iload_1        
        //   445: lload           5
        //   447: lconst_0       
        //   448: lcmp           
        //   449: iflt            548
        //   452: iload           13
        //   454: ifeq            544
        //   457: ifeq            539
        //   460: goto            467
        //   463: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: iinc            17, 1
        //   470: iload           17
        //   472: iload           13
        //   474: ifeq            538
        //   477: goto            484
        //   480: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   483: athrow         
        //   484: iload_3        
        //   485: if_icmpne       524
        //   488: goto            495
        //   491: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   494: athrow         
        //   495: iload           14
        //   497: istore          19
        //   499: aload           16
        //   501: aload           4
        //   503: iload           18
        //   505: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   508: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   511: pop            
        //   512: iload           13
        //   514: lload           5
        //   516: lconst_0       
        //   517: lcmp           
        //   518: iflt            541
        //   521: ifne            539
        //   524: aload           16
        //   526: ldc             ""
        //   528: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   531: goto            538
        //   534: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: pop            
        //   539: iload           19
        //   541: iload           15
        //   543: iadd           
        //   544: istore          18
        //   546: iload           13
        //   548: lload           5
        //   550: lconst_0       
        //   551: lcmp           
        //   552: iflt            570
        //   555: ifne            271
        //   558: aload           16
        //   560: aload           4
        //   562: iload           18
        //   564: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   567: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   570: pop            
        //   571: iload           14
        //   573: istore          19
        //   575: iload           13
        //   577: ifne            271
        //   580: aload           16
        //   582: lload           5
        //   584: lconst_0       
        //   585: lcmp           
        //   586: iflt            560
        //   589: aload           16
        //   591: invokevirtual   java/util/ArrayList.size:()I
        //   594: anewarray       Ljava/lang/String;
        //   597: invokevirtual   java/util/ArrayList.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   600: checkcast       [Ljava/lang/String;
        //   603: checkcast       [Ljava/lang/String;
        //   606: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  71     81     84     88     Ljava/lang/IllegalStateException;
        //  78     90     90     94     Ljava/lang/IllegalStateException;
        //  101    117    117    121    Ljava/lang/IllegalStateException;
        //  121    130    133    137    Ljava/lang/IllegalStateException;
        //  127    148    151    155    Ljava/lang/IllegalStateException;
        //  137    158    161    165    Ljava/lang/IllegalStateException;
        //  288    306    309    313    Ljava/lang/IllegalStateException;
        //  302    327    330    334    Ljava/lang/IllegalStateException;
        //  313    339    342    346    Ljava/lang/IllegalStateException;
        //  334    364    367    371    Ljava/lang/IllegalStateException;
        //  346    374    377    381    Ljava/lang/IllegalStateException;
        //  445    460    463    467    Ljava/lang/IllegalStateException;
        //  457    477    480    484    Ljava/lang/IllegalStateException;
        //  467    488    491    495    Ljava/lang/IllegalStateException;
        //  499    531    534    538    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0137:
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
    
    public static String[] Vulcan_N(final Object[] array) {
        return Vulcan__(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x750D697B9397L), array[0], null, new Integer(-1), new Boolean(true) });
    }
    
    public static String[] Vulcan_I(final Object[] array) {
        return Vulcan_X(new Object[] { array[0], new Integer((int)array[1]), new Boolean(true), new Long(Vulcan_eo.a ^ (long)array[2] ^ 0xB1F3A49D1F5L) });
    }
    
    private static String[] Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       Ljava/lang/Boolean;
        //    25: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    28: istore          5
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Long;
        //    36: invokevirtual   java/lang/Long.longValue:()J
        //    39: lstore_1       
        //    40: pop            
        //    41: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    44: lload_1        
        //    45: lxor           
        //    46: lstore_1       
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    50: istore          6
        //    52: aload           4
        //    54: iload           6
        //    56: ifeq            77
        //    59: ifnonnull       75
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aconst_null    
        //    70: areturn        
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: aload           4
        //    77: invokevirtual   java/lang/String.length:()I
        //    80: istore          7
        //    82: iload           7
        //    84: ifne            95
        //    87: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //    90: areturn        
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: new             Ljava/util/ArrayList;
        //    98: dup            
        //    99: invokespecial   java/util/ArrayList.<init>:()V
        //   102: astore          8
        //   104: iconst_0       
        //   105: istore          9
        //   107: iconst_0       
        //   108: istore          10
        //   110: iconst_0       
        //   111: istore          11
        //   113: iconst_0       
        //   114: istore          12
        //   116: iload           9
        //   118: iload           7
        //   120: if_icmpge       285
        //   123: aload           4
        //   125: iload           9
        //   127: invokevirtual   java/lang/String.charAt:(I)C
        //   130: iload           6
        //   132: lload_1        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: ifle            295
        //   138: ifeq            293
        //   141: iload           6
        //   143: ifeq            275
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: lload_1        
        //   154: lconst_0       
        //   155: lcmp           
        //   156: ifle            272
        //   159: iload_3        
        //   160: if_icmpne       271
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: iload           11
        //   172: iload           6
        //   174: ifeq            251
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: lload_1        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: iflt            248
        //   190: ifne            230
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iload           5
        //   202: lload_1        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: iflt            262
        //   208: iload           6
        //   210: ifeq            258
        //   213: goto            220
        //   216: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: ifeq            253
        //   223: goto            230
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload           8
        //   232: aload           4
        //   234: iload           10
        //   236: iload           9
        //   238: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   241: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   246: pop            
        //   247: iconst_0       
        //   248: istore          11
        //   250: iconst_1       
        //   251: istore          12
        //   253: iinc            9, 1
        //   256: iload           9
        //   258: istore          10
        //   260: iload           6
        //   262: lload_1        
        //   263: lconst_0       
        //   264: lcmp           
        //   265: iflt            272
        //   268: ifne            116
        //   271: iconst_0       
        //   272: istore          12
        //   274: iconst_1       
        //   275: istore          11
        //   277: iinc            9, 1
        //   280: iload           6
        //   282: ifne            116
        //   285: lload_1        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: ifle            123
        //   291: iload           11
        //   293: iload           6
        //   295: ifeq            378
        //   298: ifne            355
        //   301: goto            308
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: iload           5
        //   310: iload           6
        //   312: lload_1        
        //   313: lconst_0       
        //   314: lcmp           
        //   315: iflt            342
        //   318: ifeq            340
        //   321: goto            328
        //   324: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: ifeq            379
        //   331: goto            338
        //   334: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: iload           12
        //   340: iload           6
        //   342: ifeq            378
        //   345: ifeq            379
        //   348: goto            355
        //   351: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: aload           8
        //   357: aload           4
        //   359: iload           10
        //   361: iload           9
        //   363: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   366: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   371: goto            378
        //   374: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: pop            
        //   379: aload           8
        //   381: aload           8
        //   383: invokeinterface java/util/List.size:()I
        //   388: anewarray       Ljava/lang/String;
        //   391: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   396: checkcast       [Ljava/lang/String;
        //   399: checkcast       [Ljava/lang/String;
        //   402: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  52     62     65     69     Ljava/lang/IllegalStateException;
        //  59     71     71     75     Ljava/lang/IllegalStateException;
        //  82     91     91     95     Ljava/lang/IllegalStateException;
        //  123    146    149    153    Ljava/lang/IllegalStateException;
        //  141    163    166    170    Ljava/lang/IllegalStateException;
        //  153    177    180    184    Ljava/lang/IllegalStateException;
        //  170    193    196    200    Ljava/lang/IllegalStateException;
        //  184    213    216    220    Ljava/lang/IllegalStateException;
        //  200    223    226    230    Ljava/lang/IllegalStateException;
        //  293    301    304    308    Ljava/lang/IllegalStateException;
        //  298    321    324    328    Ljava/lang/IllegalStateException;
        //  308    331    334    338    Ljava/lang/IllegalStateException;
        //  340    348    351    355    Ljava/lang/IllegalStateException;
        //  345    371    374    378    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0153:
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
    
    public static String[] Vulcan_d(final Object[] array) {
        return Vulcan__(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x6D0711B70E99L), array[0], array[2], new Integer(-1), new Boolean(true) });
    }
    
    public static String[] Vulcan_G(final Object[] array) {
        return Vulcan__(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x46564E4BBF22L), array[1], array[2], new Integer((int)array[3]), new Boolean(true) });
    }
    
    private static String[] Vulcan__(final Object[] p0) {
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
        //    15: checkcast       Ljava/lang/String;
        //    18: astore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          6
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore_2       
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Boolean;
        //    43: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    46: istore_1       
        //    47: pop            
        //    48: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    51: lload           4
        //    53: lxor           
        //    54: lstore          4
        //    56: aload_3        
        //    57: ifnonnull       66
        //    60: aconst_null    
        //    61: areturn        
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: aload_3        
        //    67: invokevirtual   java/lang/String.length:()I
        //    70: istore          7
        //    72: iload           7
        //    74: ifne            85
        //    77: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //    80: areturn        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: new             Ljava/util/ArrayList;
        //    88: dup            
        //    89: invokespecial   java/util/ArrayList.<init>:()V
        //    92: astore          8
        //    94: iconst_1       
        //    95: istore          9
        //    97: iconst_0       
        //    98: istore          10
        //   100: iconst_0       
        //   101: istore          11
        //   103: iconst_0       
        //   104: istore          12
        //   106: iconst_0       
        //   107: istore          13
        //   109: aload           6
        //   111: lload           4
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            282
        //   118: ifnonnull       280
        //   121: iload           10
        //   123: iload           7
        //   125: if_icmpge       616
        //   128: lload           4
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            616
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload_3        
        //   143: iload           10
        //   145: invokevirtual   java/lang/String.charAt:(I)C
        //   148: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   151: lload           4
        //   153: lconst_0       
        //   154: lcmp           
        //   155: iflt            268
        //   158: ifeq            264
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: iload           12
        //   170: lload           4
        //   172: lconst_0       
        //   173: lcmp           
        //   174: iflt            213
        //   177: ifne            205
        //   180: goto            187
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: iload_1        
        //   188: lload           4
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            255
        //   195: ifeq            250
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iconst_1       
        //   206: istore          13
        //   208: iload           9
        //   210: iinc            9, 1
        //   213: lload           4
        //   215: lconst_0       
        //   216: lcmp           
        //   217: iflt            248
        //   220: iload_2        
        //   221: if_icmpne       231
        //   224: iload           7
        //   226: istore          10
        //   228: iconst_0       
        //   229: istore          13
        //   231: aload           8
        //   233: aload_3        
        //   234: iload           11
        //   236: iload           10
        //   238: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   241: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   246: pop            
        //   247: iconst_0       
        //   248: istore          12
        //   250: iinc            10, 1
        //   253: iload           10
        //   255: istore          11
        //   257: lload           4
        //   259: lconst_0       
        //   260: lcmp           
        //   261: ifge            121
        //   264: iconst_0       
        //   265: istore          13
        //   267: iconst_1       
        //   268: istore          12
        //   270: iinc            10, 1
        //   273: lload           4
        //   275: lconst_0       
        //   276: lcmp           
        //   277: ifge            121
        //   280: aload           6
        //   282: invokevirtual   java/lang/String.length:()I
        //   285: iconst_1       
        //   286: lload           4
        //   288: lconst_0       
        //   289: lcmp           
        //   290: iflt            466
        //   293: if_icmpne       462
        //   296: aload           6
        //   298: iconst_0       
        //   299: invokevirtual   java/lang/String.charAt:(I)C
        //   302: istore          14
        //   304: iload           10
        //   306: iload           7
        //   308: if_icmpge       455
        //   311: aload_3        
        //   312: iload           10
        //   314: invokevirtual   java/lang/String.charAt:(I)C
        //   317: lload           4
        //   319: lconst_0       
        //   320: lcmp           
        //   321: ifle            618
        //   324: lload           4
        //   326: lconst_0       
        //   327: lcmp           
        //   328: ifle            443
        //   331: iload           14
        //   333: if_icmpne       439
        //   336: goto            343
        //   339: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: iload           12
        //   345: lload           4
        //   347: lconst_0       
        //   348: lcmp           
        //   349: ifle            388
        //   352: ifne            380
        //   355: goto            362
        //   358: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: iload_1        
        //   363: lload           4
        //   365: lconst_0       
        //   366: lcmp           
        //   367: ifle            430
        //   370: ifeq            425
        //   373: goto            380
        //   376: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: iconst_1       
        //   381: istore          13
        //   383: iload           9
        //   385: iinc            9, 1
        //   388: lload           4
        //   390: lconst_0       
        //   391: lcmp           
        //   392: iflt            423
        //   395: iload_2        
        //   396: if_icmpne       406
        //   399: iload           7
        //   401: istore          10
        //   403: iconst_0       
        //   404: istore          13
        //   406: aload           8
        //   408: aload_3        
        //   409: iload           11
        //   411: iload           10
        //   413: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   416: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   421: pop            
        //   422: iconst_0       
        //   423: istore          12
        //   425: iinc            10, 1
        //   428: iload           10
        //   430: istore          11
        //   432: lload           4
        //   434: lconst_0       
        //   435: lcmp           
        //   436: ifgt            304
        //   439: iconst_0       
        //   440: istore          13
        //   442: iconst_1       
        //   443: istore          12
        //   445: iinc            10, 1
        //   448: lload           4
        //   450: lconst_0       
        //   451: lcmp           
        //   452: ifgt            304
        //   455: lload           4
        //   457: lconst_0       
        //   458: lcmp           
        //   459: ifge            616
        //   462: iload           10
        //   464: iload           7
        //   466: if_icmpge       616
        //   469: aload           6
        //   471: aload_3        
        //   472: iload           10
        //   474: invokevirtual   java/lang/String.charAt:(I)C
        //   477: invokevirtual   java/lang/String.indexOf:(I)I
        //   480: lload           4
        //   482: lconst_0       
        //   483: lcmp           
        //   484: ifle            618
        //   487: lload           4
        //   489: lconst_0       
        //   490: lcmp           
        //   491: ifle            604
        //   494: iflt            600
        //   497: goto            504
        //   500: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: iload           12
        //   506: lload           4
        //   508: lconst_0       
        //   509: lcmp           
        //   510: iflt            549
        //   513: ifne            541
        //   516: goto            523
        //   519: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   522: athrow         
        //   523: iload_1        
        //   524: lload           4
        //   526: lconst_0       
        //   527: lcmp           
        //   528: iflt            591
        //   531: ifeq            586
        //   534: goto            541
        //   537: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: iconst_1       
        //   542: istore          13
        //   544: iload           9
        //   546: iinc            9, 1
        //   549: lload           4
        //   551: lconst_0       
        //   552: lcmp           
        //   553: ifle            584
        //   556: iload_2        
        //   557: if_icmpne       567
        //   560: iload           7
        //   562: istore          10
        //   564: iconst_0       
        //   565: istore          13
        //   567: aload           8
        //   569: aload_3        
        //   570: iload           11
        //   572: iload           10
        //   574: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   577: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   582: pop            
        //   583: iconst_0       
        //   584: istore          12
        //   586: iinc            10, 1
        //   589: iload           10
        //   591: istore          11
        //   593: lload           4
        //   595: lconst_0       
        //   596: lcmp           
        //   597: ifge            462
        //   600: iconst_0       
        //   601: istore          13
        //   603: iconst_1       
        //   604: istore          12
        //   606: iinc            10, 1
        //   609: lload           4
        //   611: lconst_0       
        //   612: lcmp           
        //   613: ifge            462
        //   616: iload           12
        //   618: lload           4
        //   620: lconst_0       
        //   621: lcmp           
        //   622: iflt            666
        //   625: ifne            651
        //   628: iload_1        
        //   629: ifeq            674
        //   632: goto            639
        //   635: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   638: athrow         
        //   639: iload           13
        //   641: ifeq            674
        //   644: goto            651
        //   647: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   650: athrow         
        //   651: aload           8
        //   653: aload_3        
        //   654: iload           11
        //   656: iload           10
        //   658: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   661: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   666: pop            
        //   667: goto            674
        //   670: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: aload           8
        //   676: aload           8
        //   678: invokeinterface java/util/List.size:()I
        //   683: anewarray       Ljava/lang/String;
        //   686: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   691: checkcast       [Ljava/lang/String;
        //   694: checkcast       [Ljava/lang/String;
        //   697: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  56     62     62     66     Ljava/lang/IllegalStateException;
        //  72     81     81     85     Ljava/lang/IllegalStateException;
        //  109    128    138    142    Ljava/lang/IllegalStateException;
        //  121    161    164    168    Ljava/lang/IllegalStateException;
        //  142    180    183    187    Ljava/lang/IllegalStateException;
        //  168    198    201    205    Ljava/lang/IllegalStateException;
        //  304    336    339    343    Ljava/lang/IllegalStateException;
        //  311    355    358    362    Ljava/lang/IllegalStateException;
        //  343    373    376    380    Ljava/lang/IllegalStateException;
        //  462    497    500    504    Ljava/lang/IllegalStateException;
        //  469    516    519    523    Ljava/lang/IllegalStateException;
        //  504    534    537    541    Ljava/lang/IllegalStateException;
        //  616    632    635    639    Ljava/lang/IllegalStateException;
        //  628    644    647    651    Ljava/lang/IllegalStateException;
        //  639    667    670    674    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0121:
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
    
    public static String[] Vulcan_O(final Object[] array) {
        return Vulcan_k(new Object[] { array[0], new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x664F20F742ECL), new Boolean(false) });
    }
    
    public static String[] Vulcan_i(final Object[] array) {
        return Vulcan_k(new Object[] { array[1], new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x209C1A987AFL), new Boolean(true) });
    }
    
    private static String[] Vulcan_k(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/Boolean;
        //    24: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    27: istore          4
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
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
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aconst_null    
        //    58: areturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: iload           5
        //    66: ifne            91
        //    69: invokevirtual   java/lang/String.length:()I
        //    72: ifne            90
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_g:[Ljava/lang/String;
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_1        
        //    91: invokevirtual   java/lang/String.toCharArray:()[C
        //    94: astore          6
        //    96: new             Ljava/util/ArrayList;
        //    99: dup            
        //   100: invokespecial   java/util/ArrayList.<init>:()V
        //   103: astore          7
        //   105: iconst_0       
        //   106: istore          8
        //   108: aload           6
        //   110: iload           8
        //   112: caload         
        //   113: invokestatic    java/lang/Character.getType:(C)I
        //   116: istore          9
        //   118: iload           8
        //   120: iconst_1       
        //   121: iadd           
        //   122: istore          10
        //   124: iload           10
        //   126: aload           6
        //   128: arraylength    
        //   129: if_icmpge       413
        //   132: aload           6
        //   134: iload           10
        //   136: caload         
        //   137: invokestatic    java/lang/Character.getType:(C)I
        //   140: istore          11
        //   142: lload_2        
        //   143: lconst_0       
        //   144: lcmp           
        //   145: iflt            444
        //   148: iload           11
        //   150: iload           5
        //   152: ifne            443
        //   155: iload           5
        //   157: lload_2        
        //   158: lconst_0       
        //   159: lcmp           
        //   160: iflt            220
        //   163: ifne            218
        //   166: goto            173
        //   169: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: lload_2        
        //   174: lconst_0       
        //   175: lcmp           
        //   176: ifle            211
        //   179: iload           9
        //   181: if_icmpne       209
        //   184: goto            191
        //   187: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   190: athrow         
        //   191: iload           5
        //   193: lload_2        
        //   194: lconst_0       
        //   195: lcmp           
        //   196: ifle            410
        //   199: ifeq            405
        //   202: goto            209
        //   205: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: iload           4
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: iload           5
        //   220: ifne            399
        //   223: ifeq            366
        //   226: goto            233
        //   229: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   232: athrow         
        //   233: iload           11
        //   235: iload           5
        //   237: ifne            399
        //   240: goto            247
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: lload_2        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: iflt            392
        //   253: iconst_2       
        //   254: if_icmpne       366
        //   257: goto            264
        //   260: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: iload           9
        //   266: iload           5
        //   268: ifne            399
        //   271: goto            278
        //   274: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   277: athrow         
        //   278: iconst_1       
        //   279: if_icmpne       366
        //   282: goto            289
        //   285: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: iload           10
        //   291: iconst_1       
        //   292: isub           
        //   293: istore          12
        //   295: iload           12
        //   297: iload           5
        //   299: lload_2        
        //   300: lconst_0       
        //   301: lcmp           
        //   302: iflt            310
        //   305: ifne            353
        //   308: iload           8
        //   310: if_icmpeq       355
        //   313: goto            320
        //   316: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: aload           7
        //   322: new             Ljava/lang/String;
        //   325: dup            
        //   326: aload           6
        //   328: iload           8
        //   330: iload           12
        //   332: iload           8
        //   334: isub           
        //   335: invokespecial   java/lang/String.<init>:([CII)V
        //   338: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   343: pop            
        //   344: iload           12
        //   346: goto            353
        //   349: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: istore          8
        //   355: iload           5
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: ifle            403
        //   363: ifeq            401
        //   366: aload           7
        //   368: new             Ljava/lang/String;
        //   371: dup            
        //   372: aload           6
        //   374: iload           8
        //   376: iload           10
        //   378: iload           8
        //   380: isub           
        //   381: invokespecial   java/lang/String.<init>:([CII)V
        //   384: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   389: pop            
        //   390: iload           10
        //   392: goto            399
        //   395: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   398: athrow         
        //   399: istore          8
        //   401: iload           11
        //   403: istore          9
        //   405: iinc            10, 1
        //   408: iload           5
        //   410: ifeq            124
        //   413: aload           7
        //   415: lload_2        
        //   416: lconst_0       
        //   417: lcmp           
        //   418: iflt            446
        //   421: new             Ljava/lang/String;
        //   424: dup            
        //   425: aload           6
        //   427: iload           8
        //   429: aload           6
        //   431: arraylength    
        //   432: iload           8
        //   434: isub           
        //   435: invokespecial   java/lang/String.<init>:([CII)V
        //   438: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   443: pop            
        //   444: aload           7
        //   446: aload           7
        //   448: invokeinterface java/util/List.size:()I
        //   453: anewarray       Ljava/lang/String;
        //   456: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   461: checkcast       [Ljava/lang/String;
        //   464: checkcast       [Ljava/lang/String;
        //   467: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  41     50     53     57     Ljava/lang/IllegalStateException;
        //  47     59     59     63     Ljava/lang/IllegalStateException;
        //  64     75     78     82     Ljava/lang/IllegalStateException;
        //  69     86     86     90     Ljava/lang/IllegalStateException;
        //  142    166    169    173    Ljava/lang/IllegalStateException;
        //  155    184    187    191    Ljava/lang/IllegalStateException;
        //  173    202    205    209    Ljava/lang/IllegalStateException;
        //  191    211    214    218    Ljava/lang/IllegalStateException;
        //  218    226    229    233    Ljava/lang/IllegalStateException;
        //  223    240    243    247    Ljava/lang/IllegalStateException;
        //  233    257    260    264    Ljava/lang/IllegalStateException;
        //  247    271    274    278    Ljava/lang/IllegalStateException;
        //  264    282    285    289    Ljava/lang/IllegalStateException;
        //  295    313    316    320    Ljava/lang/IllegalStateException;
        //  308    346    349    353    Ljava/lang/IllegalStateException;
        //  355    392    395    399    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0173:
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
    
    public static String Vulcan_HP(final Object[] array) {
        return Vulcan_T(new Object[] { array[0], new Long(((long)(int)array[1] << 56 | (long)array[2] << 8 >>> 8) ^ Vulcan_eo.a ^ 0x2046FD56B7B2L), null });
    }
    
    public static String Vulcan_H(final Object[] array) {
        return Vulcan_T(new Object[] { array[0], new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x60CC0E6C9157L), null });
    }
    
    public static String Vulcan_Xj(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x23826D02BA47L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0066: {
            Object[] array3;
            try {
                final Object[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return Vulcan_VB(new Object[] { array4, new Integer(intValue), new Long(n), new Integer(0), new Integer(array2.length) });
                }
                if (array3 == null) {
                    break Label_0066;
                }
                break Label_0066;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        Object[] array4 = array2;
        return Vulcan_VB(new Object[] { array4, new Integer(intValue), new Long(n), new Integer(0), new Integer(array2.length) });
    }
    
    public static String Vulcan_VB(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final int intValue3 = (int)array[4];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long value = n2 ^ 0x1D6E53D4E94CL;
        final long value2 = n2 ^ 0x229D8801A78CL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final int n3 = intValue3 - intValue2;
        int n5 = 0;
        int length = 0;
        Label_0165: {
            Object o2 = null;
            Label_0159: {
                Label_0147: {
                    Object o = null;
                    Label_0129: {
                        Label_0127: {
                            int n4;
                            try {
                                n4 = (n5 = n3);
                                if (n <= 0L || !vulcan_t) {
                                    break Label_0129;
                                }
                                if (n4 <= 0) {
                                    return "";
                                }
                                break Label_0127;
                            }
                            catch (final IllegalStateException ex2) {
                                throw a(ex2);
                            }
                            try {
                                if (n4 <= 0) {
                                    return "";
                                }
                            }
                            catch (final IllegalStateException ex3) {
                                throw a(ex3);
                            }
                        }
                        n5 = n3;
                        try {
                            o = (o2 = array2[intValue2]);
                            if (!vulcan_t) {
                                break Label_0159;
                            }
                            if (o == null) {
                                break Label_0147;
                            }
                            break Label_0147;
                        }
                        catch (final IllegalStateException ex4) {
                            throw a(ex4);
                        }
                    }
                    try {
                        if (o == null) {
                            length = 16;
                            break Label_0165;
                        }
                    }
                    catch (final IllegalStateException ex5) {
                        throw a(ex5);
                    }
                }
                o2 = array2[intValue2];
            }
            length = o2.toString().length();
        }
        final Vulcan__R vulcan__R = new Vulcan__R(n5 * (length + 1));
        int n6 = intValue2;
        String s = null;
    Label_0263_Outer:
        while (true) {
            while (true) {
                Label_0317: {
                    if (n6 >= intValue3) {
                        break Label_0317;
                    }
                    try {
                        if (n > 0L && n6 > intValue2) {
                            vulcan__R.Vulcan_X(new Object[] { new Integer(intValue), new Long(value2) });
                        }
                    }
                    catch (final IllegalStateException ex6) {
                        throw a(ex6);
                    }
                    Label_0312: {
                        try {
                            if (n < 0L) {
                                break Label_0312;
                            }
                            final Object string = array2[n6];
                            if (string != null) {
                                vulcan__R.Vulcan_Q(new Object[] { array2[n6], new Long(value) });
                            }
                        }
                        catch (final IllegalStateException ex7) {
                            throw a(ex7);
                        }
                        ++n6;
                    }
                    if (vulcan_t) {
                        continue Label_0263_Outer;
                    }
                }
                Object string;
                s = (String)(string = vulcan__R.toString());
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        return s;
    }
    
    public static String Vulcan_T(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x5B29E097BD12L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0063: {
            Object[] array3;
            try {
                final Object[] array4;
                array3 = (array4 = array2);
                if (!vulcan_t) {
                    return Vulcan_XU(new Object[] { array4, s, new Integer(0), new Long(n), new Integer(array2.length) });
                }
                if (array3 == null) {
                    break Label_0063;
                }
                break Label_0063;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        Object[] array4 = array2;
        return Vulcan_XU(new Object[] { array4, s, new Integer(0), new Long(n), new Integer(array2.length) });
    }
    
    public static String Vulcan_XU(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        String s = (String)array[1];
        final int intValue = (int)array[2];
        final long longValue = (long)array[3];
        final int intValue2 = (int)array[4];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long value = n2 ^ 0x6F613B359C3L;
        final long value2 = n2 ^ 0x7789BC7611FL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        Label_0105: {
            String s2 = null;
            Label_0104: {
                try {
                    s2 = s;
                    if (vulcan_P) {
                        break Label_0104;
                    }
                    if (s2 != null) {
                        break Label_0105;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            s = s2;
        }
        final int n3 = intValue2 - intValue;
        int n5 = 0;
        int length = 0;
        Label_0181: {
            Object o2 = null;
            Label_0175: {
                Label_0162: {
                    Object o = null;
                    Label_0143: {
                        Label_0141: {
                            int n4;
                            try {
                                n4 = (n5 = n3);
                                if (n <= 0L || vulcan_P) {
                                    break Label_0143;
                                }
                                if (n4 <= 0) {
                                    return "";
                                }
                                break Label_0141;
                            }
                            catch (final IllegalStateException ex3) {
                                throw a(ex3);
                            }
                            try {
                                if (n4 <= 0) {
                                    return "";
                                }
                            }
                            catch (final IllegalStateException ex4) {
                                throw a(ex4);
                            }
                        }
                        n5 = n3;
                        try {
                            o = (o2 = array2[intValue]);
                            if (vulcan_P) {
                                break Label_0175;
                            }
                            if (o == null) {
                                break Label_0162;
                            }
                            break Label_0162;
                        }
                        catch (final IllegalStateException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        if (o == null) {
                            length = 16;
                            break Label_0181;
                        }
                    }
                    catch (final IllegalStateException ex6) {
                        throw a(ex6);
                    }
                }
                o2 = array2[intValue];
            }
            length = o2.toString().length();
        }
        final Vulcan__R vulcan__R = new Vulcan__R(n5 * (length + s.length()));
        int n6 = intValue;
        String s3 = null;
    Label_0273_Outer:
        while (true) {
            while (true) {
                Label_0328: {
                    if (n6 >= intValue2) {
                        break Label_0328;
                    }
                    try {
                        if (n >= 0L && n6 > intValue) {
                            vulcan__R.Vulcan_J(new Object[] { new Long(value), s });
                        }
                    }
                    catch (final IllegalStateException ex7) {
                        throw a(ex7);
                    }
                    Label_0323: {
                        try {
                            if (n <= 0L) {
                                break Label_0323;
                            }
                            final Object string = array2[n6];
                            if (string != null) {
                                vulcan__R.Vulcan_Q(new Object[] { array2[n6], new Long(value2) });
                            }
                        }
                        catch (final IllegalStateException ex8) {
                            throw a(ex8);
                        }
                        ++n6;
                    }
                    if (!vulcan_P) {
                        continue Label_0273_Outer;
                    }
                }
                Object string;
                s3 = (String)(string = vulcan__R.toString());
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return s3;
    }
    
    public static String Vulcan_as(final Object[] array) {
        final Iterator iterator = (Iterator)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long n3 = n2 ^ 0x4021FD4AB18CL;
        final long n4 = n2 ^ 0x2202E9B9FE74L;
        final long value = n2 ^ 0x1DF1326CB0B4L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Object next = null;
        Label_0119: {
            Label_0113: {
                Object o = null;
                Label_0086: {
                    Label_0079: {
                        Iterator iterator2;
                        try {
                            iterator2 = (Iterator)(o = (next = iterator));
                            if (!vulcan_t) {
                                break Label_0086;
                            }
                            if (iterator2 == null) {
                                break Label_0079;
                            }
                            break Label_0079;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            if (iterator2 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    next = (o = iterator);
                    try {
                        if (!vulcan_t) {
                            break Label_0119;
                        }
                        final boolean b = ((Iterator)o).hasNext();
                        if (!b) {
                            return "";
                        }
                        break Label_0113;
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = ((Iterator)o).hasNext();
                    if (!b) {
                        return "";
                    }
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            next = iterator.next();
        }
        final Object o2 = next;
        Label_0183: {
            Object o3 = null;
            Label_0142: {
                Iterator iterator3;
                try {
                    iterator3 = (Iterator)(o3 = iterator);
                    if (!vulcan_t) {
                        return Vulcan_QP.Vulcan_y(new Object[] { new Long(n3), o3 });
                    }
                    final boolean b2 = iterator3.hasNext();
                    if (!b2) {
                        break Label_0142;
                    }
                    break Label_0183;
                }
                catch (final IllegalStateException ex5) {
                    throw a(ex5);
                }
                try {
                    final boolean b2 = iterator3.hasNext();
                    if (b2) {
                        break Label_0183;
                    }
                    o3 = o2;
                }
                catch (final IllegalStateException ex6) {
                    throw a(ex6);
                }
            }
            return Vulcan_QP.Vulcan_y(new Object[] { new Long(n3), o3 });
        }
        final Vulcan__R vulcan__R = new Vulcan__R(256);
        try {
            if (n > 0L) {
                if (o2 != null) {
                    vulcan__R.Vulcan_Q(new Object[] { o2, new Long(n4) });
                }
            }
        }
        catch (final IllegalStateException ex7) {
            throw a(ex7);
        }
        Vulcan__R vulcan__R2 = null;
    Label_0308_Outer:
        while (true) {
            while (true) {
                Label_0373: {
                    if (!iterator.hasNext()) {
                        break Label_0373;
                    }
                    Object o4;
                    vulcan__R2 = (Vulcan__R)(o4 = vulcan__R.Vulcan_X(new Object[] { new Integer(intValue), new Long(value) }));
                    Label_0314: {
                        if (n < 0L) {
                            break Label_0314;
                        }
                        if (!vulcan_t) {
                            break;
                        }
                        o4 = iterator.next();
                    }
                    final Object o5 = o4;
                    try {
                        if (n > 0L) {
                            if (o5 != null) {
                                vulcan__R.Vulcan_Q(new Object[] { o5, new Long(n4) });
                            }
                        }
                    }
                    catch (final IllegalStateException ex8) {
                        throw a(ex8);
                    }
                    if (vulcan_t) {
                        continue Label_0308_Outer;
                    }
                }
                if (n > 0L) {
                    vulcan__R2 = vulcan__R;
                    break;
                }
                continue;
            }
        }
        return vulcan__R2.toString();
    }
    
    public static String Vulcan_K9(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/Iterator;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          128090855919153
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          26194559908117
        //    45: lxor           
        //    46: lstore          7
        //    48: dup2           
        //    49: ldc2_w          24586221781449
        //    52: lxor           
        //    53: lstore          9
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          11
        //    61: aload           4
        //    63: iload           11
        //    65: ifeq            86
        //    68: ifnonnull       84
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: aconst_null    
        //    79: areturn        
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: iload           11
        //    88: ifeq            120
        //    91: invokeinterface java/util/Iterator.hasNext:()Z
        //    96: ifne            113
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: ldc             ""
        //   108: areturn        
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload           4
        //   115: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   120: astore          12
        //   122: aload           4
        //   124: iload           11
        //   126: ifeq            153
        //   129: invokeinterface java/util/Iterator.hasNext:()Z
        //   134: ifne            185
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: aload           12
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: lload           5
        //   155: dup2_x1        
        //   156: pop2           
        //   157: iconst_2       
        //   158: anewarray       Ljava/lang/Object;
        //   161: dup_x1         
        //   162: swap           
        //   163: iconst_1       
        //   164: swap           
        //   165: aastore        
        //   166: dup_x2         
        //   167: dup_x2         
        //   168: pop            
        //   169: new             Ljava/lang/Long;
        //   172: dup_x2         
        //   173: dup_x2         
        //   174: pop            
        //   175: invokespecial   java/lang/Long.<init>:(J)V
        //   178: iconst_0       
        //   179: swap           
        //   180: aastore        
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_QP.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/String;
        //   184: areturn        
        //   185: new             Lac/vulcan/anticheat/Vulcan__R;
        //   188: dup            
        //   189: sipush          256
        //   192: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   195: astore          13
        //   197: lload_1        
        //   198: lconst_0       
        //   199: lcmp           
        //   200: iflt            242
        //   203: aload           12
        //   205: ifnull          249
        //   208: aload           13
        //   210: aload           12
        //   212: lload           9
        //   214: iconst_2       
        //   215: anewarray       Ljava/lang/Object;
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: new             Ljava/lang/Long;
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: invokespecial   java/lang/Long.<init>:(J)V
        //   230: iconst_1       
        //   231: swap           
        //   232: aastore        
        //   233: dup_x1         
        //   234: swap           
        //   235: iconst_0       
        //   236: swap           
        //   237: aastore        
        //   238: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   241: pop            
        //   242: goto            249
        //   245: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: aload           4
        //   251: invokeinterface java/util/Iterator.hasNext:()Z
        //   256: ifeq            399
        //   259: aload_3        
        //   260: iload           11
        //   262: lload_1        
        //   263: lconst_0       
        //   264: lcmp           
        //   265: ifle            273
        //   268: ifeq            410
        //   271: iload           11
        //   273: ifeq            340
        //   276: goto            283
        //   279: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: ifnull          333
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload           13
        //   295: lload           7
        //   297: aload_3        
        //   298: iconst_2       
        //   299: anewarray       Ljava/lang/Object;
        //   302: dup_x1         
        //   303: swap           
        //   304: iconst_1       
        //   305: swap           
        //   306: aastore        
        //   307: dup_x2         
        //   308: dup_x2         
        //   309: pop            
        //   310: new             Ljava/lang/Long;
        //   313: dup_x2         
        //   314: dup_x2         
        //   315: pop            
        //   316: invokespecial   java/lang/Long.<init>:(J)V
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   325: pop            
        //   326: goto            333
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload           4
        //   335: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   340: astore          14
        //   342: lload_1        
        //   343: lconst_0       
        //   344: lcmp           
        //   345: iflt            387
        //   348: aload           14
        //   350: ifnull          394
        //   353: aload           13
        //   355: aload           14
        //   357: lload           9
        //   359: iconst_2       
        //   360: anewarray       Ljava/lang/Object;
        //   363: dup_x2         
        //   364: dup_x2         
        //   365: pop            
        //   366: new             Ljava/lang/Long;
        //   369: dup_x2         
        //   370: dup_x2         
        //   371: pop            
        //   372: invokespecial   java/lang/Long.<init>:(J)V
        //   375: iconst_1       
        //   376: swap           
        //   377: aastore        
        //   378: dup_x1         
        //   379: swap           
        //   380: iconst_0       
        //   381: swap           
        //   382: aastore        
        //   383: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   386: pop            
        //   387: goto            394
        //   390: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: iload           11
        //   396: ifne            249
        //   399: aload           13
        //   401: lload_1        
        //   402: lconst_0       
        //   403: lcmp           
        //   404: iflt            340
        //   407: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   410: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  61     71     74     78     Ljava/lang/IllegalStateException;
        //  68     80     80     84     Ljava/lang/IllegalStateException;
        //  86     99     102    106    Ljava/lang/IllegalStateException;
        //  91     109    109    113    Ljava/lang/IllegalStateException;
        //  122    137    140    144    Ljava/lang/IllegalStateException;
        //  129    146    149    153    Ljava/lang/IllegalStateException;
        //  197    242    245    249    Ljava/lang/IllegalStateException;
        //  259    276    279    283    Ljava/lang/IllegalStateException;
        //  271    286    289    293    Ljava/lang/IllegalStateException;
        //  283    326    329    333    Ljava/lang/IllegalStateException;
        //  342    387    390    394    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0273:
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
    
    public static String Vulcan_Q(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x3460B12D0742L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0066: {
            Collection collection2;
            try {
                final Collection collection3;
                collection2 = (collection3 = collection);
                if (vulcan_P) {
                    return Vulcan_as(new Object[] { collection3.iterator(), new Long(n), new Integer(intValue) });
                }
                if (collection2 == null) {
                    break Label_0066;
                }
                break Label_0066;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (collection2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        Collection collection3 = collection;
        return Vulcan_as(new Object[] { collection3.iterator(), new Long(n), new Integer(intValue) });
    }
    
    public static String Vulcan_Qv(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2] ^ 0x455C044749F8L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0062: {
            Collection collection2;
            try {
                final Collection collection3;
                collection2 = (collection3 = collection);
                if (vulcan_P) {
                    return Vulcan_K9(new Object[] { new Long(n), collection3.iterator(), s });
                }
                if (collection2 == null) {
                    break Label_0062;
                }
                break Label_0062;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (collection2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        Collection collection3 = collection;
        return Vulcan_K9(new Object[] { new Long(n), collection3.iterator(), s });
    }
    
    public static String Vulcan_f(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1] ^ 0x6D51A95853BCL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0055: {
            String s2;
            try {
                final String vulcan_L;
                s2 = (vulcan_L = s);
                if (vulcan_P) {
                    return vulcan_L;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return Vulcan_sN.Vulcan_L(new Object[] { new Long(n), s, Vulcan_eo.b[8] });
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_sN.Vulcan_L(new Object[] { new Long(n), s, Vulcan_eo.b[8] });
    }
    
    public static String Vulcan_fU(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final long value = n ^ 0x6BE9CAED1CFCL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        int n3 = 0;
        Label_0094: {
            Label_0090: {
                int n2;
                try {
                    n2 = (n3 = (Vulcan_a(new Object[] { new Long(value), s }) ? 1 : 0));
                    if (vulcan_P) {
                        break Label_0094;
                    }
                    if (n2 != 0) {
                        return s;
                    }
                    break Label_0090;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 != 0) {
                        return s;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            n3 = s.length();
        }
        final int n4 = n3;
        final char[] value2 = new char[n4];
        int count = 0;
        int n5 = 0;
        Label_0182: {
        Label_0115_Outer:
            while (true) {
                while (true) {
                    Label_0174: {
                        if (n5 >= n4) {
                            break Label_0174;
                        }
                        Label_0145: {
                            boolean b;
                            try {
                                final int whitespace;
                                b = ((whitespace = (Character.isWhitespace(s.charAt(n5)) ? 1 : 0)) != 0);
                                final int n7;
                                final int n6 = n7 = (vulcan_P ? 1 : 0);
                                if (n <= 0L) {
                                    break Label_0182;
                                }
                                if (n6 != 0) {
                                    break Label_0182;
                                }
                                if (!b) {
                                    break Label_0145;
                                }
                                break Label_0145;
                            }
                            catch (final IllegalStateException ex3) {
                                throw a(ex3);
                            }
                            try {
                                if (!b) {
                                    value2[count++] = s.charAt(n5);
                                }
                            }
                            catch (final IllegalStateException ex4) {
                                throw a(ex4);
                            }
                        }
                        ++n5;
                        if (!vulcan_P) {
                            continue Label_0115_Outer;
                        }
                    }
                    if (n >= 0L) {
                        break;
                    }
                    continue;
                }
            }
            int whitespace = count;
            try {
                final int n7 = n4;
                if (whitespace == n7) {
                    return s;
                }
            }
            catch (final IllegalStateException ex5) {
                throw a(ex5);
            }
        }
        return new String(value2, 0, count);
    }
    
    public static String Vulcan_kP(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/String;
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          3323025844567
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    45: istore          7
        //    47: aload_3        
        //    48: iload           7
        //    50: ifeq            154
        //    53: lload           5
        //    55: dup2_x1        
        //    56: pop2           
        //    57: iconst_2       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x1         
        //    62: swap           
        //    63: iconst_1       
        //    64: swap           
        //    65: aastore        
        //    66: dup_x2         
        //    67: dup_x2         
        //    68: pop            
        //    69: new             Ljava/lang/Long;
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokespecial   java/lang/Long.<init>:(J)V
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    84: ifne            153
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: lload           5
        //    96: aload           4
        //    98: iconst_2       
        //    99: anewarray       Ljava/lang/Object;
        //   102: dup_x1         
        //   103: swap           
        //   104: iconst_1       
        //   105: swap           
        //   106: aastore        
        //   107: dup_x2         
        //   108: dup_x2         
        //   109: pop            
        //   110: new             Ljava/lang/Long;
        //   113: dup_x2         
        //   114: dup_x2         
        //   115: pop            
        //   116: invokespecial   java/lang/Long.<init>:(J)V
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   125: lload_1        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            173
        //   131: iload           7
        //   133: ifeq            173
        //   136: goto            143
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ifeq            155
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_3        
        //   154: areturn        
        //   155: aload_3        
        //   156: iload           7
        //   158: ifeq            191
        //   161: aload           4
        //   163: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   166: goto            173
        //   169: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: ifeq            190
        //   176: aload_3        
        //   177: aload           4
        //   179: invokevirtual   java/lang/String.length:()I
        //   182: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   185: areturn        
        //   186: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: aload_3        
        //   191: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     87     90     94     Ljava/lang/IllegalStateException;
        //  53     136    139    143    Ljava/lang/IllegalStateException;
        //  94     146    149    153    Ljava/lang/IllegalStateException;
        //  155    166    169    173    Ljava/lang/IllegalStateException;
        //  173    186    186    190    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    public static String Vulcan_P(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          118312156225677
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          21120908464937
        //    45: lxor           
        //    46: lstore          7
        //    48: pop2           
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    52: istore          9
        //    54: aload_1        
        //    55: iload           9
        //    57: ifeq            161
        //    60: lload           7
        //    62: dup2_x1        
        //    63: pop2           
        //    64: iconst_2       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x1         
        //    69: swap           
        //    70: iconst_1       
        //    71: swap           
        //    72: aastore        
        //    73: dup_x2         
        //    74: dup_x2         
        //    75: pop            
        //    76: new             Ljava/lang/Long;
        //    79: dup_x2         
        //    80: dup_x2         
        //    81: pop            
        //    82: invokespecial   java/lang/Long.<init>:(J)V
        //    85: iconst_0       
        //    86: swap           
        //    87: aastore        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    91: ifne            160
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: lload           7
        //   103: aload           4
        //   105: iconst_2       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: iconst_1       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: new             Ljava/lang/Long;
        //   120: dup_x2         
        //   121: dup_x2         
        //   122: pop            
        //   123: invokespecial   java/lang/Long.<init>:(J)V
        //   126: iconst_0       
        //   127: swap           
        //   128: aastore        
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   132: lload_2        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: ifle            213
        //   138: iload           9
        //   140: ifeq            213
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifeq            162
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_1        
        //   161: areturn        
        //   162: aload_1        
        //   163: iload           9
        //   165: ifeq            231
        //   168: aload           4
        //   170: lload           5
        //   172: dup2_x2        
        //   173: pop2           
        //   174: iconst_3       
        //   175: anewarray       Ljava/lang/Object;
        //   178: dup_x1         
        //   179: swap           
        //   180: iconst_2       
        //   181: swap           
        //   182: aastore        
        //   183: dup_x1         
        //   184: swap           
        //   185: iconst_1       
        //   186: swap           
        //   187: aastore        
        //   188: dup_x2         
        //   189: dup_x2         
        //   190: pop            
        //   191: new             Ljava/lang/Long;
        //   194: dup_x2         
        //   195: dup_x2         
        //   196: pop            
        //   197: invokespecial   java/lang/Long.<init>:(J)V
        //   200: iconst_0       
        //   201: swap           
        //   202: aastore        
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_G:([Ljava/lang/Object;)Z
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: ifeq            230
        //   216: aload_1        
        //   217: aload           4
        //   219: invokevirtual   java/lang/String.length:()I
        //   222: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   225: areturn        
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload_1        
        //   231: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  54     94     97     101    Ljava/lang/IllegalStateException;
        //  60     143    146    150    Ljava/lang/IllegalStateException;
        //  101    153    156    160    Ljava/lang/IllegalStateException;
        //  162    206    209    213    Ljava/lang/IllegalStateException;
        //  213    226    226    230    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0101:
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
    
    public static String Vulcan_kX(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          54116641904445
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    44: istore          7
        //    46: aload_1        
        //    47: iload           7
        //    49: ifeq            152
        //    52: lload           5
        //    54: dup2_x1        
        //    55: pop2           
        //    56: iconst_2       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x1         
        //    61: swap           
        //    62: iconst_1       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x2         
        //    66: dup_x2         
        //    67: pop            
        //    68: new             Ljava/lang/Long;
        //    71: dup_x2         
        //    72: dup_x2         
        //    73: pop            
        //    74: invokespecial   java/lang/Long.<init>:(J)V
        //    77: iconst_0       
        //    78: swap           
        //    79: aastore        
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    83: ifne            151
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: lload           5
        //    95: aload_2        
        //    96: iconst_2       
        //    97: anewarray       Ljava/lang/Object;
        //   100: dup_x1         
        //   101: swap           
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: new             Ljava/lang/Long;
        //   111: dup_x2         
        //   112: dup_x2         
        //   113: pop            
        //   114: invokespecial   java/lang/Long.<init>:(J)V
        //   117: iconst_0       
        //   118: swap           
        //   119: aastore        
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   123: lload_3        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: iflt            170
        //   129: iload           7
        //   131: ifeq            170
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: ifeq            153
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: areturn        
        //   153: aload_1        
        //   154: iload           7
        //   156: ifeq            193
        //   159: aload_2        
        //   160: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: ifeq            192
        //   173: aload_1        
        //   174: iconst_0       
        //   175: aload_1        
        //   176: invokevirtual   java/lang/String.length:()I
        //   179: aload_2        
        //   180: invokevirtual   java/lang/String.length:()I
        //   183: isub           
        //   184: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   187: areturn        
        //   188: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: aload_1        
        //   193: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  46     86     89     93     Ljava/lang/IllegalStateException;
        //  52     134    137    141    Ljava/lang/IllegalStateException;
        //  93     144    147    151    Ljava/lang/IllegalStateException;
        //  153    163    166    170    Ljava/lang/IllegalStateException;
        //  170    188    188    192    Ljava/lang/IllegalStateException;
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
    
    public static String Vulcan_kJ(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          12075233858520
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          83399522854733
        //    44: lxor           
        //    45: lstore          7
        //    47: pop2           
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    51: istore          9
        //    53: aload_1        
        //    54: iload           9
        //    56: ifne            159
        //    59: lload           7
        //    61: dup2_x1        
        //    62: pop2           
        //    63: iconst_2       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_1       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: new             Ljava/lang/Long;
        //    78: dup_x2         
        //    79: dup_x2         
        //    80: pop            
        //    81: invokespecial   java/lang/Long.<init>:(J)V
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    90: ifne            158
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: lload           7
        //   102: aload_2        
        //   103: iconst_2       
        //   104: anewarray       Ljava/lang/Object;
        //   107: dup_x1         
        //   108: swap           
        //   109: iconst_1       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: new             Ljava/lang/Long;
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokespecial   java/lang/Long.<init>:(J)V
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   130: lload_3        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: ifle            208
        //   136: iload           9
        //   138: ifne            208
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: ifeq            160
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload_1        
        //   159: areturn        
        //   160: aload_1        
        //   161: iload           9
        //   163: ifne            231
        //   166: lload           5
        //   168: aload_2        
        //   169: iconst_3       
        //   170: anewarray       Ljava/lang/Object;
        //   173: dup_x1         
        //   174: swap           
        //   175: iconst_2       
        //   176: swap           
        //   177: aastore        
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: new             Ljava/lang/Long;
        //   184: dup_x2         
        //   185: dup_x2         
        //   186: pop            
        //   187: invokespecial   java/lang/Long.<init>:(J)V
        //   190: iconst_1       
        //   191: swap           
        //   192: aastore        
        //   193: dup_x1         
        //   194: swap           
        //   195: iconst_0       
        //   196: swap           
        //   197: aastore        
        //   198: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_z:([Ljava/lang/Object;)Z
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: ifeq            230
        //   211: aload_1        
        //   212: iconst_0       
        //   213: aload_1        
        //   214: invokevirtual   java/lang/String.length:()I
        //   217: aload_2        
        //   218: invokevirtual   java/lang/String.length:()I
        //   221: isub           
        //   222: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   225: areturn        
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload_1        
        //   231: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  53     93     96     100    Ljava/lang/IllegalStateException;
        //  59     141    144    148    Ljava/lang/IllegalStateException;
        //  100    151    154    158    Ljava/lang/IllegalStateException;
        //  160    201    204    208    Ljava/lang/IllegalStateException;
        //  208    226    226    230    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    public static String Vulcan_I(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          129141590137984
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          83725984089572
        //    44: lxor           
        //    45: lstore          7
        //    47: pop2           
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    51: istore          9
        //    53: aload_2        
        //    54: iload           9
        //    56: ifeq            168
        //    59: lload           7
        //    61: dup2_x1        
        //    62: pop2           
        //    63: iconst_2       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_1       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: new             Ljava/lang/Long;
        //    78: dup_x2         
        //    79: dup_x2         
        //    80: pop            
        //    81: invokespecial   java/lang/Long.<init>:(J)V
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    90: ifne            160
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_1        
        //   101: iload           9
        //   103: ifeq            226
        //   106: goto            113
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: lload           7
        //   115: dup2_x1        
        //   116: pop2           
        //   117: iconst_2       
        //   118: anewarray       Ljava/lang/Object;
        //   121: dup_x1         
        //   122: swap           
        //   123: iconst_1       
        //   124: swap           
        //   125: aastore        
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: new             Ljava/lang/Long;
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokespecial   java/lang/Long.<init>:(J)V
        //   138: iconst_0       
        //   139: swap           
        //   140: aastore        
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            223
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   150: ifeq            169
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_2        
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: areturn        
        //   169: aload_2        
        //   170: lload           5
        //   172: aload_1        
        //   173: ldc             ""
        //   175: iconst_m1      
        //   176: iconst_5       
        //   177: anewarray       Ljava/lang/Object;
        //   180: dup_x1         
        //   181: swap           
        //   182: new             Ljava/lang/Integer;
        //   185: dup_x1         
        //   186: swap           
        //   187: invokespecial   java/lang/Integer.<init>:(I)V
        //   190: iconst_4       
        //   191: swap           
        //   192: aastore        
        //   193: dup_x1         
        //   194: swap           
        //   195: iconst_3       
        //   196: swap           
        //   197: aastore        
        //   198: dup_x1         
        //   199: swap           
        //   200: iconst_2       
        //   201: swap           
        //   202: aastore        
        //   203: dup_x2         
        //   204: dup_x2         
        //   205: pop            
        //   206: new             Ljava/lang/Long;
        //   209: dup_x2         
        //   210: dup_x2         
        //   211: pop            
        //   212: invokespecial   java/lang/Long.<init>:(J)V
        //   215: iconst_1       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/String;
        //   226: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  53     93     96     100    Ljava/lang/IllegalStateException;
        //  59     106    109    113    Ljava/lang/IllegalStateException;
        //  100    153    156    160    Ljava/lang/IllegalStateException;
        //  113    161    164    168    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    public static String Vulcan_z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: lload_1        
        //    37: dup2           
        //    38: ldc2_w          110022037774313
        //    41: lxor           
        //    42: lstore          5
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    48: istore          7
        //    50: aload           4
        //    52: iload           7
        //    54: ifeq            136
        //    57: lload           5
        //    59: dup2_x1        
        //    60: pop2           
        //    61: iconst_2       
        //    62: anewarray       Ljava/lang/Object;
        //    65: dup_x1         
        //    66: swap           
        //    67: iconst_1       
        //    68: swap           
        //    69: aastore        
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: new             Ljava/lang/Long;
        //    76: dup_x2         
        //    77: dup_x2         
        //    78: pop            
        //    79: invokespecial   java/lang/Long.<init>:(J)V
        //    82: iconst_0       
        //    83: swap           
        //    84: aastore        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    88: ifne            127
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: aload           4
        //   100: iload           7
        //   102: ifeq            139
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: iload_3        
        //   113: invokevirtual   java/lang/String.indexOf:(I)I
        //   116: iconst_m1      
        //   117: if_icmpne       137
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: aload           4
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: areturn        
        //   137: aload           4
        //   139: invokevirtual   java/lang/String.toCharArray:()[C
        //   142: astore          8
        //   144: iconst_0       
        //   145: istore          9
        //   147: iconst_0       
        //   148: istore          10
        //   150: iload           10
        //   152: aload           8
        //   154: arraylength    
        //   155: if_icmpge       219
        //   158: aload           8
        //   160: iload           10
        //   162: iload           7
        //   164: lload_1        
        //   165: lconst_0       
        //   166: lcmp           
        //   167: ifle            210
        //   170: ifeq            205
        //   173: caload         
        //   174: lload_1        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: iflt            216
        //   180: iload_3        
        //   181: if_icmpeq       211
        //   184: goto            191
        //   187: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   190: athrow         
        //   191: aload           8
        //   193: iload           9
        //   195: iinc            9, 1
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: aload           8
        //   207: iload           10
        //   209: caload         
        //   210: castore        
        //   211: iinc            10, 1
        //   214: iload           7
        //   216: ifne            150
        //   219: lload_1        
        //   220: lconst_0       
        //   221: lcmp           
        //   222: ifle            158
        //   225: new             Ljava/lang/String;
        //   228: dup            
        //   229: aload           8
        //   231: iconst_0       
        //   232: iload           9
        //   234: invokespecial   java/lang/String.<init>:([CII)V
        //   237: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  50     91     94     98     Ljava/lang/IllegalStateException;
        //  57     105    108    112    Ljava/lang/IllegalStateException;
        //  98     120    123    127    Ljava/lang/IllegalStateException;
        //  112    129    132    136    Ljava/lang/IllegalStateException;
        //  158    184    187    191    Ljava/lang/IllegalStateException;
        //  173    198    201    205    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0098:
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
    
    public static String Vulcan_J(final Object[] array) {
        return Vulcan_y(new Object[] { array[0], new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x143D8C548188L), array[2], array[3], new Integer(1) });
    }
    
    public static String Vulcan_F(final Object[] array) {
        return Vulcan_y(new Object[] { array[1], new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x5EABB6F1FCD1L), array[2], array[3], new Integer(-1) });
    }
    
    public static String Vulcan_y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          6
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/String;
        //    33: astore_2       
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Integer;
        //    40: invokevirtual   java/lang/Integer.intValue:()I
        //    43: istore_1       
        //    44: pop            
        //    45: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    48: lload           4
        //    50: lxor           
        //    51: lstore          4
        //    53: lload           4
        //    55: dup2           
        //    56: ldc2_w          49721200878201
        //    59: lxor           
        //    60: lstore          7
        //    62: dup2           
        //    63: ldc2_w          111854224693262
        //    66: lxor           
        //    67: lstore          9
        //    69: pop2           
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    73: istore          11
        //    75: aload_3        
        //    76: iload           11
        //    78: ifne            224
        //    81: lload           9
        //    83: dup2_x1        
        //    84: pop2           
        //    85: iconst_2       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x1         
        //    90: swap           
        //    91: iconst_1       
        //    92: swap           
        //    93: aastore        
        //    94: dup_x2         
        //    95: dup_x2         
        //    96: pop            
        //    97: new             Ljava/lang/Long;
        //   100: dup_x2         
        //   101: dup_x2         
        //   102: pop            
        //   103: invokespecial   java/lang/Long.<init>:(J)V
        //   106: iconst_0       
        //   107: swap           
        //   108: aastore        
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   112: ifne            223
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload           6
        //   124: iload           11
        //   126: ifne            224
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: lload           9
        //   138: dup2_x1        
        //   139: pop2           
        //   140: iconst_2       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_1       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x2         
        //   150: dup_x2         
        //   151: pop            
        //   152: new             Ljava/lang/Long;
        //   155: dup_x2         
        //   156: dup_x2         
        //   157: pop            
        //   158: invokespecial   java/lang/Long.<init>:(J)V
        //   161: iconst_0       
        //   162: swap           
        //   163: aastore        
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   167: ifne            223
        //   170: goto            177
        //   173: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: aload_2        
        //   178: iload           11
        //   180: ifne            224
        //   183: goto            190
        //   186: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: ifnull          223
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iload_1        
        //   201: iload           11
        //   203: ifne            226
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: ifne            225
        //   216: goto            223
        //   219: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload_3        
        //   224: areturn        
        //   225: iconst_0       
        //   226: istore          12
        //   228: aload_3        
        //   229: aload           6
        //   231: iload           12
        //   233: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   236: istore          13
        //   238: iload           13
        //   240: iload           11
        //   242: lload           4
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            253
        //   249: ifne            274
        //   252: iconst_m1      
        //   253: if_icmpne       269
        //   256: goto            263
        //   259: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: aload_3        
        //   264: areturn        
        //   265: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: aload           6
        //   271: invokevirtual   java/lang/String.length:()I
        //   274: istore          14
        //   276: aload_2        
        //   277: invokevirtual   java/lang/String.length:()I
        //   280: iload           14
        //   282: isub           
        //   283: istore          15
        //   285: iload           15
        //   287: iload           11
        //   289: ifne            303
        //   292: ifge            306
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: iconst_0       
        //   303: goto            308
        //   306: iload           15
        //   308: istore          15
        //   310: iload           15
        //   312: iload_1        
        //   313: iload           11
        //   315: lload           4
        //   317: lconst_0       
        //   318: lcmp           
        //   319: iflt            347
        //   322: ifne            345
        //   325: ifge            344
        //   328: goto            335
        //   331: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: bipush          16
        //   337: goto            382
        //   340: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: iload_1        
        //   345: iload           11
        //   347: lload           4
        //   349: lconst_0       
        //   350: lcmp           
        //   351: ifle            359
        //   354: ifne            378
        //   357: bipush          64
        //   359: if_icmple       381
        //   362: goto            369
        //   365: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: bipush          64
        //   371: goto            378
        //   374: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: goto            382
        //   381: iload_1        
        //   382: imul           
        //   383: istore          15
        //   385: new             Lac/vulcan/anticheat/Vulcan__R;
        //   388: dup            
        //   389: aload_3        
        //   390: invokevirtual   java/lang/String.length:()I
        //   393: iload           15
        //   395: iadd           
        //   396: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   399: astore          16
        //   401: iload           13
        //   403: iconst_m1      
        //   404: if_icmpeq       579
        //   407: aload           16
        //   409: aload_3        
        //   410: iload           12
        //   412: iload           13
        //   414: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   417: lload           7
        //   419: dup2_x1        
        //   420: pop2           
        //   421: iconst_2       
        //   422: anewarray       Ljava/lang/Object;
        //   425: dup_x1         
        //   426: swap           
        //   427: iconst_1       
        //   428: swap           
        //   429: aastore        
        //   430: dup_x2         
        //   431: dup_x2         
        //   432: pop            
        //   433: new             Ljava/lang/Long;
        //   436: dup_x2         
        //   437: dup_x2         
        //   438: pop            
        //   439: invokespecial   java/lang/Long.<init>:(J)V
        //   442: iconst_0       
        //   443: swap           
        //   444: aastore        
        //   445: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   448: lload           7
        //   450: aload_2        
        //   451: iconst_2       
        //   452: anewarray       Ljava/lang/Object;
        //   455: dup_x1         
        //   456: swap           
        //   457: iconst_1       
        //   458: swap           
        //   459: aastore        
        //   460: dup_x2         
        //   461: dup_x2         
        //   462: pop            
        //   463: new             Ljava/lang/Long;
        //   466: dup_x2         
        //   467: dup_x2         
        //   468: pop            
        //   469: invokespecial   java/lang/Long.<init>:(J)V
        //   472: iconst_0       
        //   473: swap           
        //   474: aastore        
        //   475: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   478: lload           4
        //   480: lconst_0       
        //   481: lcmp           
        //   482: iflt            628
        //   485: pop            
        //   486: iload           13
        //   488: iload           14
        //   490: iadd           
        //   491: istore          12
        //   493: iinc            1, -1
        //   496: iload           11
        //   498: ifne            626
        //   501: iload_1        
        //   502: lload           4
        //   504: lconst_0       
        //   505: lcmp           
        //   506: iflt            576
        //   509: iload           11
        //   511: ifne            572
        //   514: goto            521
        //   517: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: lload           4
        //   523: lconst_0       
        //   524: lcmp           
        //   525: iflt            565
        //   528: ifne            557
        //   531: goto            538
        //   534: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: lload           4
        //   540: lconst_0       
        //   541: lcmp           
        //   542: iflt            626
        //   545: iload           11
        //   547: ifeq            579
        //   550: goto            557
        //   553: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: aload_3        
        //   558: aload           6
        //   560: iload           12
        //   562: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   565: goto            572
        //   568: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: istore          13
        //   574: iload           11
        //   576: ifeq            401
        //   579: aload           16
        //   581: aload_3        
        //   582: iload           12
        //   584: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   587: lload           7
        //   589: dup2_x1        
        //   590: pop2           
        //   591: iconst_2       
        //   592: anewarray       Ljava/lang/Object;
        //   595: dup_x1         
        //   596: swap           
        //   597: iconst_1       
        //   598: swap           
        //   599: aastore        
        //   600: dup_x2         
        //   601: dup_x2         
        //   602: pop            
        //   603: new             Ljava/lang/Long;
        //   606: dup_x2         
        //   607: dup_x2         
        //   608: pop            
        //   609: invokespecial   java/lang/Long.<init>:(J)V
        //   612: iconst_0       
        //   613: swap           
        //   614: aastore        
        //   615: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   618: pop            
        //   619: lload           4
        //   621: lconst_0       
        //   622: lcmp           
        //   623: iflt            496
        //   626: aload           16
        //   628: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   631: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  75     115    118    122    Ljava/lang/IllegalStateException;
        //  81     129    132    136    Ljava/lang/IllegalStateException;
        //  122    170    173    177    Ljava/lang/IllegalStateException;
        //  136    183    186    190    Ljava/lang/IllegalStateException;
        //  177    193    196    200    Ljava/lang/IllegalStateException;
        //  190    206    209    213    Ljava/lang/IllegalStateException;
        //  200    216    219    223    Ljava/lang/IllegalStateException;
        //  238    256    259    263    Ljava/lang/IllegalStateException;
        //  252    265    265    269    Ljava/lang/IllegalStateException;
        //  285    295    298    302    Ljava/lang/IllegalStateException;
        //  310    328    331    335    Ljava/lang/IllegalStateException;
        //  325    340    340    344    Ljava/lang/IllegalStateException;
        //  345    362    365    369    Ljava/lang/IllegalStateException;
        //  357    371    374    378    Ljava/lang/IllegalStateException;
        //  493    514    517    521    Ljava/lang/IllegalStateException;
        //  501    531    534    538    Ljava/lang/IllegalStateException;
        //  521    550    553    557    Ljava/lang/IllegalStateException;
        //  538    565    568    572    Ljava/lang/IllegalStateException;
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
    
    public static String Vulcan_D6(final Object[] array) {
        return Vulcan_Z(new Object[] { array[0], array[1], array[2], new Long(Vulcan_eo.a ^ (long)array[3] ^ 0x156F74DE5B1CL), new Boolean(false), new Integer(0) });
    }
    
    public static String Vulcan_W(final Object[] array) {
        final String s = (String)array[0];
        final String[] array2 = (String[])array[1];
        final int intValue = (int)array[2];
        final String[] array3 = (String[])array[3];
        final long n = ((long)intValue << 48 | (long)(int)array[4] << 32 >>> 16 | (long)(int)array[5] << 48 >>> 48) ^ Vulcan_eo.a ^ 0x4D75BA4890B6L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String[] array5 = null;
        Label_0126: {
            Label_0117: {
                String[] array4;
                try {
                    array4 = (array5 = array2);
                    if (vulcan_P) {
                        break Label_0126;
                    }
                    if (array4 == null) {
                        break Label_0117;
                    }
                    break Label_0117;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (array4 == null) {
                        final int length = 0;
                        return Vulcan_Z(new Object[] { s, array2, array3, new Long(n), new Boolean(true), new Integer(length) });
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            array5 = array2;
        }
        final int length = array5.length;
        return Vulcan_Z(new Object[] { s, array2, array3, new Long(n), new Boolean(true), new Integer(length) });
    }
    
    private static String Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       [Ljava/lang/String;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       [Ljava/lang/String;
        //    23: astore          7
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Ljava/lang/Long;
        //    31: invokevirtual   java/lang/Long.longValue:()J
        //    34: lstore_2       
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    44: istore          5
        //    46: dup            
        //    47: iconst_5       
        //    48: aaload         
        //    49: checkcast       Ljava/lang/Integer;
        //    52: invokevirtual   java/lang/Integer.intValue:()I
        //    55: istore_1       
        //    56: pop            
        //    57: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    60: lload_2        
        //    61: lxor           
        //    62: lstore_2       
        //    63: lload_2        
        //    64: dup2           
        //    65: ldc2_w          92820441251415
        //    68: lxor           
        //    69: lstore          8
        //    71: dup2           
        //    72: ldc2_w          116643305670731
        //    75: lxor           
        //    76: lstore          10
        //    78: dup2           
        //    79: ldc2_w          102164123156842
        //    82: lxor           
        //    83: lstore          12
        //    85: pop2           
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    89: istore          14
        //    91: aload           6
        //    93: iload           14
        //    95: ifne            245
        //    98: ifnull          243
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload           6
        //   110: iload           14
        //   112: ifne            245
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: invokevirtual   java/lang/String.length:()I
        //   125: ifeq            243
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload           4
        //   137: iload           14
        //   139: lload_2        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: ifle            169
        //   145: ifne            167
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ifnull          243
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: aload           4
        //   167: iload           14
        //   169: lload_2        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: iflt            206
        //   175: ifne            198
        //   178: arraylength    
        //   179: ifeq            243
        //   182: goto            189
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload           7
        //   191: goto            198
        //   194: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: lload_2        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            221
        //   204: iload           14
        //   206: ifne            221
        //   209: ifnull          243
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload           7
        //   221: arraylength    
        //   222: iload           14
        //   224: lload_2        
        //   225: lconst_0       
        //   226: lcmp           
        //   227: ifle            249
        //   230: ifne            247
        //   233: ifne            246
        //   236: goto            243
        //   239: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: aload           6
        //   245: areturn        
        //   246: iload_1        
        //   247: iload           14
        //   249: ifne            313
        //   252: ifge            310
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: new             Ljava/lang/IllegalStateException;
        //   265: dup            
        //   266: new             Ljava/lang/StringBuffer;
        //   269: dup            
        //   270: invokespecial   java/lang/StringBuffer.<init>:()V
        //   273: getstatic       ac/vulcan/anticheat/Vulcan_eo.b:[Ljava/lang/String;
        //   276: iconst_2       
        //   277: aaload         
        //   278: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   281: iload_1        
        //   282: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   285: getstatic       ac/vulcan/anticheat/Vulcan_eo.b:[Ljava/lang/String;
        //   288: bipush          9
        //   290: aaload         
        //   291: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   294: aload           6
        //   296: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   299: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   302: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   305: athrow         
        //   306: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload           4
        //   312: arraylength    
        //   313: istore          15
        //   315: aload           7
        //   317: arraylength    
        //   318: istore          16
        //   320: iload           15
        //   322: iload           14
        //   324: lload_2        
        //   325: lconst_0       
        //   326: lcmp           
        //   327: ifle            335
        //   330: ifne            397
        //   333: iload           16
        //   335: if_icmpeq       395
        //   338: goto            345
        //   341: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: new             Ljava/lang/IllegalArgumentException;
        //   348: dup            
        //   349: new             Ljava/lang/StringBuffer;
        //   352: dup            
        //   353: invokespecial   java/lang/StringBuffer.<init>:()V
        //   356: getstatic       ac/vulcan/anticheat/Vulcan_eo.b:[Ljava/lang/String;
        //   359: bipush          10
        //   361: aaload         
        //   362: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   365: iload           15
        //   367: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   370: getstatic       ac/vulcan/anticheat/Vulcan_eo.b:[Ljava/lang/String;
        //   373: bipush          6
        //   375: aaload         
        //   376: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   379: iload           16
        //   381: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   384: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   387: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   390: athrow         
        //   391: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: iload           15
        //   397: newarray        Z
        //   399: astore          17
        //   401: iconst_m1      
        //   402: istore          18
        //   404: iconst_m1      
        //   405: istore          19
        //   407: iconst_m1      
        //   408: istore          20
        //   410: iconst_0       
        //   411: istore          21
        //   413: iload           21
        //   415: iload           15
        //   417: if_icmpge       706
        //   420: aload           17
        //   422: iload           21
        //   424: baload         
        //   425: iload           14
        //   427: lload_2        
        //   428: lconst_0       
        //   429: lcmp           
        //   430: iflt            716
        //   433: ifne            714
        //   436: ifne            698
        //   439: goto            446
        //   442: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: aload           4
        //   448: iload           21
        //   450: aaload         
        //   451: iload           14
        //   453: lload_2        
        //   454: lconst_0       
        //   455: lcmp           
        //   456: iflt            493
        //   459: ifne            491
        //   462: goto            469
        //   465: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   468: athrow         
        //   469: ifnull          698
        //   472: goto            479
        //   475: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   478: athrow         
        //   479: aload           4
        //   481: iload           21
        //   483: aaload         
        //   484: goto            491
        //   487: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: iload           14
        //   493: lload_2        
        //   494: lconst_0       
        //   495: lcmp           
        //   496: ifle            535
        //   499: ifne            533
        //   502: invokevirtual   java/lang/String.length:()I
        //   505: lload_2        
        //   506: lconst_0       
        //   507: lcmp           
        //   508: iflt            703
        //   511: ifeq            698
        //   514: goto            521
        //   517: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: aload           7
        //   523: iload           21
        //   525: aaload         
        //   526: goto            533
        //   529: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   532: athrow         
        //   533: iload           14
        //   535: ifne            575
        //   538: ifnonnull       566
        //   541: goto            548
        //   544: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   547: athrow         
        //   548: iload           14
        //   550: lload_2        
        //   551: lconst_0       
        //   552: lcmp           
        //   553: iflt            703
        //   556: ifeq            698
        //   559: goto            566
        //   562: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   565: athrow         
        //   566: aload           6
        //   568: goto            575
        //   571: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: aload           4
        //   577: iload           21
        //   579: aaload         
        //   580: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;)I
        //   583: istore          20
        //   585: iload           20
        //   587: iconst_m1      
        //   588: lload_2        
        //   589: lconst_0       
        //   590: lcmp           
        //   591: ifle            655
        //   594: iload           14
        //   596: ifne            655
        //   599: if_icmpne       633
        //   602: goto            609
        //   605: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: aload           17
        //   611: iload           21
        //   613: iconst_1       
        //   614: bastore        
        //   615: iload           14
        //   617: lload_2        
        //   618: lconst_0       
        //   619: lcmp           
        //   620: ifle            703
        //   623: ifeq            698
        //   626: goto            633
        //   629: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   632: athrow         
        //   633: iload           18
        //   635: iload           14
        //   637: ifne            696
        //   640: goto            647
        //   643: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   646: athrow         
        //   647: iconst_m1      
        //   648: goto            655
        //   651: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: lload_2        
        //   656: lconst_0       
        //   657: lcmp           
        //   658: ifle            668
        //   661: if_icmpeq       690
        //   664: iload           20
        //   666: iload           14
        //   668: ifne            696
        //   671: goto            678
        //   674: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   677: athrow         
        //   678: iload           18
        //   680: if_icmpge       698
        //   683: goto            690
        //   686: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   689: athrow         
        //   690: iload           20
        //   692: istore          18
        //   694: iload           21
        //   696: istore          19
        //   698: iinc            21, 1
        //   701: iload           14
        //   703: ifeq            413
        //   706: lload_2        
        //   707: lconst_0       
        //   708: lcmp           
        //   709: iflt            420
        //   712: iload           18
        //   714: iload           14
        //   716: lload_2        
        //   717: lconst_0       
        //   718: lcmp           
        //   719: iflt            726
        //   722: ifne            747
        //   725: iconst_m1      
        //   726: if_icmpne       743
        //   729: goto            736
        //   732: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   735: athrow         
        //   736: aload           6
        //   738: areturn        
        //   739: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   742: athrow         
        //   743: iconst_0       
        //   744: istore          21
        //   746: iconst_0       
        //   747: istore          22
        //   749: iconst_0       
        //   750: istore          23
        //   752: iload           23
        //   754: aload           4
        //   756: arraylength    
        //   757: if_icmpge       903
        //   760: iload           14
        //   762: ifne            923
        //   765: aload           4
        //   767: iload           23
        //   769: aaload         
        //   770: iload           14
        //   772: lload_2        
        //   773: lconst_0       
        //   774: lcmp           
        //   775: iflt            812
        //   778: ifne            810
        //   781: goto            788
        //   784: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   787: athrow         
        //   788: ifnull          895
        //   791: goto            798
        //   794: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   797: athrow         
        //   798: aload           7
        //   800: iload           23
        //   802: aaload         
        //   803: goto            810
        //   806: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   809: athrow         
        //   810: iload           14
        //   812: ifne            849
        //   815: ifnonnull       837
        //   818: goto            825
        //   821: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   824: athrow         
        //   825: iload           14
        //   827: ifeq            895
        //   830: goto            837
        //   833: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   836: athrow         
        //   837: aload           7
        //   839: iload           23
        //   841: aaload         
        //   842: goto            849
        //   845: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   848: athrow         
        //   849: invokevirtual   java/lang/String.length:()I
        //   852: aload           4
        //   854: iload           23
        //   856: aaload         
        //   857: invokevirtual   java/lang/String.length:()I
        //   860: isub           
        //   861: istore          24
        //   863: iload           14
        //   865: lload_2        
        //   866: lconst_0       
        //   867: lcmp           
        //   868: iflt            900
        //   871: ifne            898
        //   874: iload           24
        //   876: ifle            895
        //   879: goto            886
        //   882: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: iload           22
        //   888: iconst_3       
        //   889: iload           24
        //   891: imul           
        //   892: iadd           
        //   893: istore          22
        //   895: iinc            23, 1
        //   898: iload           14
        //   900: ifeq            752
        //   903: iload           22
        //   905: aload           6
        //   907: invokevirtual   java/lang/String.length:()I
        //   910: iconst_5       
        //   911: idiv           
        //   912: invokestatic    java/lang/Math.min:(II)I
        //   915: istore          22
        //   917: lload_2        
        //   918: lconst_0       
        //   919: lcmp           
        //   920: ifle            760
        //   923: new             Lac/vulcan/anticheat/Vulcan__R;
        //   926: dup            
        //   927: aload           6
        //   929: invokevirtual   java/lang/String.length:()I
        //   932: iload           22
        //   934: iadd           
        //   935: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   938: astore          23
        //   940: iload           18
        //   942: iconst_m1      
        //   943: if_icmpeq       1404
        //   946: iload           21
        //   948: iload           14
        //   950: ifne            1415
        //   953: istore          24
        //   955: iload           24
        //   957: iload           18
        //   959: if_icmpge       1041
        //   962: aload           23
        //   964: aload           6
        //   966: iload           24
        //   968: invokevirtual   java/lang/String.charAt:(I)C
        //   971: lload           10
        //   973: iconst_2       
        //   974: anewarray       Ljava/lang/Object;
        //   977: dup_x2         
        //   978: dup_x2         
        //   979: pop            
        //   980: new             Ljava/lang/Long;
        //   983: dup_x2         
        //   984: dup_x2         
        //   985: pop            
        //   986: invokespecial   java/lang/Long.<init>:(J)V
        //   989: iconst_1       
        //   990: swap           
        //   991: aastore        
        //   992: dup_x1         
        //   993: swap           
        //   994: new             Ljava/lang/Integer;
        //   997: dup_x1         
        //   998: swap           
        //   999: invokespecial   java/lang/Integer.<init>:(I)V
        //  1002: iconst_0       
        //  1003: swap           
        //  1004: aastore        
        //  1005: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1008: pop            
        //  1009: iinc            24, 1
        //  1012: iload           14
        //  1014: lload_2        
        //  1015: lconst_0       
        //  1016: lcmp           
        //  1017: iflt            1103
        //  1020: ifne            1102
        //  1023: iload           14
        //  1025: ifeq            955
        //  1028: lload_2        
        //  1029: lconst_0       
        //  1030: lcmp           
        //  1031: iflt            1012
        //  1034: goto            1041
        //  1037: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1040: athrow         
        //  1041: aload           23
        //  1043: aload           7
        //  1045: iload           19
        //  1047: aaload         
        //  1048: lload           8
        //  1050: dup2_x1        
        //  1051: pop2           
        //  1052: iconst_2       
        //  1053: anewarray       Ljava/lang/Object;
        //  1056: dup_x1         
        //  1057: swap           
        //  1058: iconst_1       
        //  1059: swap           
        //  1060: aastore        
        //  1061: dup_x2         
        //  1062: dup_x2         
        //  1063: pop            
        //  1064: new             Ljava/lang/Long;
        //  1067: dup_x2         
        //  1068: dup_x2         
        //  1069: pop            
        //  1070: invokespecial   java/lang/Long.<init>:(J)V
        //  1073: iconst_0       
        //  1074: swap           
        //  1075: aastore        
        //  1076: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1079: pop            
        //  1080: iload           18
        //  1082: aload           4
        //  1084: iload           19
        //  1086: aaload         
        //  1087: invokevirtual   java/lang/String.length:()I
        //  1090: iadd           
        //  1091: istore          21
        //  1093: iconst_m1      
        //  1094: istore          18
        //  1096: iconst_m1      
        //  1097: istore          19
        //  1099: iconst_m1      
        //  1100: istore          20
        //  1102: iconst_0       
        //  1103: istore          24
        //  1105: iload           24
        //  1107: iload           15
        //  1109: if_icmpge       1393
        //  1112: aload           17
        //  1114: iload           24
        //  1116: baload         
        //  1117: iload           14
        //  1119: ifne            942
        //  1122: lload_2        
        //  1123: lconst_0       
        //  1124: lcmp           
        //  1125: ifle            948
        //  1128: ifne            1385
        //  1131: aload           4
        //  1133: iload           24
        //  1135: aaload         
        //  1136: iload           14
        //  1138: lload_2        
        //  1139: lconst_0       
        //  1140: lcmp           
        //  1141: ifle            1178
        //  1144: ifne            1176
        //  1147: goto            1154
        //  1150: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1153: athrow         
        //  1154: ifnull          1385
        //  1157: goto            1164
        //  1160: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1163: athrow         
        //  1164: aload           4
        //  1166: iload           24
        //  1168: aaload         
        //  1169: goto            1176
        //  1172: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1175: athrow         
        //  1176: iload           14
        //  1178: lload_2        
        //  1179: lconst_0       
        //  1180: lcmp           
        //  1181: ifle            1220
        //  1184: ifne            1218
        //  1187: invokevirtual   java/lang/String.length:()I
        //  1190: lload_2        
        //  1191: lconst_0       
        //  1192: lcmp           
        //  1193: iflt            1390
        //  1196: ifeq            1385
        //  1199: goto            1206
        //  1202: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1205: athrow         
        //  1206: aload           7
        //  1208: iload           24
        //  1210: aaload         
        //  1211: goto            1218
        //  1214: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1217: athrow         
        //  1218: iload           14
        //  1220: ifne            1260
        //  1223: ifnonnull       1251
        //  1226: goto            1233
        //  1229: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1232: athrow         
        //  1233: iload           14
        //  1235: lload_2        
        //  1236: lconst_0       
        //  1237: lcmp           
        //  1238: ifle            1390
        //  1241: ifeq            1385
        //  1244: goto            1251
        //  1247: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1250: athrow         
        //  1251: aload           6
        //  1253: goto            1260
        //  1256: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1259: athrow         
        //  1260: aload           4
        //  1262: iload           24
        //  1264: aaload         
        //  1265: iload           21
        //  1267: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //  1270: istore          20
        //  1272: iload           20
        //  1274: iconst_m1      
        //  1275: lload_2        
        //  1276: lconst_0       
        //  1277: lcmp           
        //  1278: ifle            1342
        //  1281: iload           14
        //  1283: ifne            1342
        //  1286: if_icmpne       1320
        //  1289: goto            1296
        //  1292: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1295: athrow         
        //  1296: aload           17
        //  1298: iload           24
        //  1300: iconst_1       
        //  1301: bastore        
        //  1302: iload           14
        //  1304: lload_2        
        //  1305: lconst_0       
        //  1306: lcmp           
        //  1307: iflt            1390
        //  1310: ifeq            1385
        //  1313: goto            1320
        //  1316: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1319: athrow         
        //  1320: iload           18
        //  1322: iload           14
        //  1324: ifne            1383
        //  1327: goto            1334
        //  1330: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1333: athrow         
        //  1334: iconst_m1      
        //  1335: goto            1342
        //  1338: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1341: athrow         
        //  1342: lload_2        
        //  1343: lconst_0       
        //  1344: lcmp           
        //  1345: ifle            1355
        //  1348: if_icmpeq       1377
        //  1351: iload           20
        //  1353: iload           14
        //  1355: ifne            1383
        //  1358: goto            1365
        //  1361: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1364: athrow         
        //  1365: iload           18
        //  1367: if_icmpge       1385
        //  1370: goto            1377
        //  1373: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1376: athrow         
        //  1377: iload           20
        //  1379: istore          18
        //  1381: iload           24
        //  1383: istore          19
        //  1385: iinc            24, 1
        //  1388: iload           14
        //  1390: ifeq            1105
        //  1393: iload           14
        //  1395: lload_2        
        //  1396: lconst_0       
        //  1397: lcmp           
        //  1398: iflt            1117
        //  1401: ifeq            940
        //  1404: lload_2        
        //  1405: lconst_0       
        //  1406: lcmp           
        //  1407: ifle            946
        //  1410: aload           6
        //  1412: invokevirtual   java/lang/String.length:()I
        //  1415: istore          24
        //  1417: iload           21
        //  1419: istore          25
        //  1421: iload           25
        //  1423: iload           24
        //  1425: if_icmpge       1507
        //  1428: lload_2        
        //  1429: lconst_0       
        //  1430: lcmp           
        //  1431: ifle            1489
        //  1434: aload           23
        //  1436: aload           6
        //  1438: iload           25
        //  1440: invokevirtual   java/lang/String.charAt:(I)C
        //  1443: lload           10
        //  1445: iconst_2       
        //  1446: anewarray       Ljava/lang/Object;
        //  1449: dup_x2         
        //  1450: dup_x2         
        //  1451: pop            
        //  1452: new             Ljava/lang/Long;
        //  1455: dup_x2         
        //  1456: dup_x2         
        //  1457: pop            
        //  1458: invokespecial   java/lang/Long.<init>:(J)V
        //  1461: iconst_1       
        //  1462: swap           
        //  1463: aastore        
        //  1464: dup_x1         
        //  1465: swap           
        //  1466: new             Ljava/lang/Integer;
        //  1469: dup_x1         
        //  1470: swap           
        //  1471: invokespecial   java/lang/Integer.<init>:(I)V
        //  1474: iconst_0       
        //  1475: swap           
        //  1476: aastore        
        //  1477: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1480: iload           14
        //  1482: ifne            1509
        //  1485: pop            
        //  1486: iinc            25, 1
        //  1489: iload           14
        //  1491: ifeq            1421
        //  1494: lload_2        
        //  1495: lconst_0       
        //  1496: lcmp           
        //  1497: ifle            1428
        //  1500: goto            1507
        //  1503: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1506: athrow         
        //  1507: aload           23
        //  1509: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //  1512: astore          25
        //  1514: iload           5
        //  1516: ifne            1526
        //  1519: aload           25
        //  1521: areturn        
        //  1522: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1525: athrow         
        //  1526: aload           25
        //  1528: aload           4
        //  1530: aload           7
        //  1532: lload           12
        //  1534: iload           5
        //  1536: iload_1        
        //  1537: iconst_1       
        //  1538: isub           
        //  1539: bipush          6
        //  1541: anewarray       Ljava/lang/Object;
        //  1544: dup_x1         
        //  1545: swap           
        //  1546: new             Ljava/lang/Integer;
        //  1549: dup_x1         
        //  1550: swap           
        //  1551: invokespecial   java/lang/Integer.<init>:(I)V
        //  1554: iconst_5       
        //  1555: swap           
        //  1556: aastore        
        //  1557: dup_x1         
        //  1558: swap           
        //  1559: new             Ljava/lang/Boolean;
        //  1562: dup_x1         
        //  1563: swap           
        //  1564: invokespecial   java/lang/Boolean.<init>:(Z)V
        //  1567: iconst_4       
        //  1568: swap           
        //  1569: aastore        
        //  1570: dup_x2         
        //  1571: dup_x2         
        //  1572: pop            
        //  1573: new             Ljava/lang/Long;
        //  1576: dup_x2         
        //  1577: dup_x2         
        //  1578: pop            
        //  1579: invokespecial   java/lang/Long.<init>:(J)V
        //  1582: iconst_3       
        //  1583: swap           
        //  1584: aastore        
        //  1585: dup_x1         
        //  1586: swap           
        //  1587: iconst_2       
        //  1588: swap           
        //  1589: aastore        
        //  1590: dup_x1         
        //  1591: swap           
        //  1592: iconst_1       
        //  1593: swap           
        //  1594: aastore        
        //  1595: dup_x1         
        //  1596: swap           
        //  1597: iconst_0       
        //  1598: swap           
        //  1599: aastore        
        //  1600: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_Z:([Ljava/lang/Object;)Ljava/lang/String;
        //  1603: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  91     101    104    108    Ljava/lang/IllegalStateException;
        //  98     115    118    122    Ljava/lang/IllegalStateException;
        //  108    128    131    135    Ljava/lang/IllegalStateException;
        //  122    148    151    155    Ljava/lang/IllegalStateException;
        //  135    158    161    165    Ljava/lang/IllegalStateException;
        //  167    182    185    189    Ljava/lang/IllegalStateException;
        //  178    191    194    198    Ljava/lang/IllegalStateException;
        //  198    212    215    219    Ljava/lang/IllegalStateException;
        //  221    236    239    243    Ljava/lang/IllegalStateException;
        //  247    255    258    262    Ljava/lang/IllegalStateException;
        //  252    306    306    310    Ljava/lang/IllegalStateException;
        //  320    338    341    345    Ljava/lang/IllegalStateException;
        //  333    391    391    395    Ljava/lang/IllegalStateException;
        //  420    439    442    446    Ljava/lang/IllegalStateException;
        //  436    462    465    469    Ljava/lang/IllegalStateException;
        //  446    472    475    479    Ljava/lang/IllegalStateException;
        //  469    484    487    491    Ljava/lang/IllegalStateException;
        //  491    514    517    521    Ljava/lang/IllegalStateException;
        //  502    526    529    533    Ljava/lang/IllegalStateException;
        //  533    541    544    548    Ljava/lang/IllegalStateException;
        //  538    559    562    566    Ljava/lang/IllegalStateException;
        //  548    568    571    575    Ljava/lang/IllegalStateException;
        //  585    602    605    609    Ljava/lang/IllegalStateException;
        //  599    626    629    633    Ljava/lang/IllegalStateException;
        //  609    640    643    647    Ljava/lang/IllegalStateException;
        //  633    648    651    655    Ljava/lang/IllegalStateException;
        //  655    671    674    678    Ljava/lang/IllegalStateException;
        //  664    683    686    690    Ljava/lang/IllegalStateException;
        //  714    729    732    736    Ljava/lang/IllegalStateException;
        //  725    739    739    743    Ljava/lang/IllegalStateException;
        //  760    781    784    788    Ljava/lang/IllegalStateException;
        //  765    791    794    798    Ljava/lang/IllegalStateException;
        //  788    803    806    810    Ljava/lang/IllegalStateException;
        //  810    818    821    825    Ljava/lang/IllegalStateException;
        //  815    830    833    837    Ljava/lang/IllegalStateException;
        //  825    842    845    849    Ljava/lang/IllegalStateException;
        //  863    879    882    886    Ljava/lang/IllegalStateException;
        //  962    1028   1037   1041   Ljava/lang/IllegalStateException;
        //  1122   1147   1150   1154   Ljava/lang/IllegalStateException;
        //  1131   1157   1160   1164   Ljava/lang/IllegalStateException;
        //  1154   1169   1172   1176   Ljava/lang/IllegalStateException;
        //  1176   1199   1202   1206   Ljava/lang/IllegalStateException;
        //  1187   1211   1214   1218   Ljava/lang/IllegalStateException;
        //  1218   1226   1229   1233   Ljava/lang/IllegalStateException;
        //  1223   1244   1247   1251   Ljava/lang/IllegalStateException;
        //  1233   1253   1256   1260   Ljava/lang/IllegalStateException;
        //  1272   1289   1292   1296   Ljava/lang/IllegalStateException;
        //  1286   1313   1316   1320   Ljava/lang/IllegalStateException;
        //  1296   1327   1330   1334   Ljava/lang/IllegalStateException;
        //  1320   1335   1338   1342   Ljava/lang/IllegalStateException;
        //  1342   1358   1361   1365   Ljava/lang/IllegalStateException;
        //  1351   1370   1373   1377   Ljava/lang/IllegalStateException;
        //  1428   1494   1503   1507   Ljava/lang/IllegalStateException;
        //  1514   1522   1522   1526   Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0108:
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
    
    public static String Vulcan_M(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0069: {
            String s2;
            try {
                final String replace;
                s2 = (replace = s);
                if (vulcan_P) {
                    return replace;
                }
                if (s2 == null) {
                    break Label_0069;
                }
                return s.replace((char)intValue, (char)intValue2);
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s.replace((char)intValue, (char)intValue2);
    }
    
    public static String Vulcan_O(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/String;
        //    24: astore_2       
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Ljava/lang/String;
        //    31: astore          5
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    37: lload_3        
        //    38: lxor           
        //    39: lstore_3       
        //    40: lload_3        
        //    41: dup2           
        //    42: ldc2_w          116435677767585
        //    45: lxor           
        //    46: lstore          6
        //    48: dup2           
        //    49: ldc2_w          34201114471370
        //    52: lxor           
        //    53: lstore          8
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          10
        //    61: aload_1        
        //    62: iload           10
        //    64: ifeq            176
        //    67: lload           6
        //    69: dup2_x1        
        //    70: pop2           
        //    71: iconst_2       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x1         
        //    76: swap           
        //    77: iconst_1       
        //    78: swap           
        //    79: aastore        
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: new             Ljava/lang/Long;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: invokespecial   java/lang/Long.<init>:(J)V
        //    92: iconst_0       
        //    93: swap           
        //    94: aastore        
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    98: ifne            168
        //   101: goto            108
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_2        
        //   109: iload           10
        //   111: lload_3        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            181
        //   117: ifeq            179
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: lload           6
        //   129: dup2_x1        
        //   130: pop2           
        //   131: iconst_2       
        //   132: anewarray       Ljava/lang/Object;
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_1       
        //   138: swap           
        //   139: aastore        
        //   140: dup_x2         
        //   141: dup_x2         
        //   142: pop            
        //   143: new             Ljava/lang/Long;
        //   146: dup_x2         
        //   147: dup_x2         
        //   148: pop            
        //   149: invokespecial   java/lang/Long.<init>:(J)V
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   158: ifeq            177
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_1        
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: areturn        
        //   177: aload           5
        //   179: iload           10
        //   181: ifeq            196
        //   184: ifnonnull       198
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: ldc             ""
        //   196: astore          5
        //   198: iconst_0       
        //   199: istore          11
        //   201: aload           5
        //   203: invokevirtual   java/lang/String.length:()I
        //   206: istore          12
        //   208: aload_1        
        //   209: invokevirtual   java/lang/String.length:()I
        //   212: istore          13
        //   214: new             Lac/vulcan/anticheat/Vulcan__R;
        //   217: dup            
        //   218: iload           13
        //   220: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   223: astore          14
        //   225: iconst_0       
        //   226: istore          15
        //   228: iload           15
        //   230: iload           13
        //   232: if_icmpge       442
        //   235: aload_1        
        //   236: iload           15
        //   238: invokevirtual   java/lang/String.charAt:(I)C
        //   241: istore          16
        //   243: aload_2        
        //   244: iload           16
        //   246: invokevirtual   java/lang/String.indexOf:(I)I
        //   249: istore          17
        //   251: iload           17
        //   253: lload_3        
        //   254: lconst_0       
        //   255: lcmp           
        //   256: iflt            450
        //   259: iload           10
        //   261: ifeq            450
        //   264: iload           10
        //   266: lload_3        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: iflt            323
        //   272: ifeq            315
        //   275: goto            282
        //   278: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: iflt            385
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: iconst_1       
        //   293: istore          11
        //   295: iload           10
        //   297: lload_3        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: ifle            439
        //   303: ifeq            437
        //   306: iload           17
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: lload_3        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: ifle            375
        //   321: iload           12
        //   323: if_icmpge       434
        //   326: aload           14
        //   328: aload           5
        //   330: iload           17
        //   332: invokevirtual   java/lang/String.charAt:(I)C
        //   335: lload           8
        //   337: iconst_2       
        //   338: anewarray       Ljava/lang/Object;
        //   341: dup_x2         
        //   342: dup_x2         
        //   343: pop            
        //   344: new             Ljava/lang/Long;
        //   347: dup_x2         
        //   348: dup_x2         
        //   349: pop            
        //   350: invokespecial   java/lang/Long.<init>:(J)V
        //   353: iconst_1       
        //   354: swap           
        //   355: aastore        
        //   356: dup_x1         
        //   357: swap           
        //   358: new             Ljava/lang/Integer;
        //   361: dup_x1         
        //   362: swap           
        //   363: invokespecial   java/lang/Integer.<init>:(I)V
        //   366: iconst_0       
        //   367: swap           
        //   368: aastore        
        //   369: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   372: pop            
        //   373: iload           10
        //   375: ifne            434
        //   378: goto            385
        //   381: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: aload           14
        //   387: iload           16
        //   389: lload           8
        //   391: iconst_2       
        //   392: anewarray       Ljava/lang/Object;
        //   395: dup_x2         
        //   396: dup_x2         
        //   397: pop            
        //   398: new             Ljava/lang/Long;
        //   401: dup_x2         
        //   402: dup_x2         
        //   403: pop            
        //   404: invokespecial   java/lang/Long.<init>:(J)V
        //   407: iconst_1       
        //   408: swap           
        //   409: aastore        
        //   410: dup_x1         
        //   411: swap           
        //   412: new             Ljava/lang/Integer;
        //   415: dup_x1         
        //   416: swap           
        //   417: invokespecial   java/lang/Integer.<init>:(I)V
        //   420: iconst_0       
        //   421: swap           
        //   422: aastore        
        //   423: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   426: pop            
        //   427: goto            434
        //   430: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   433: athrow         
        //   434: iinc            15, 1
        //   437: iload           10
        //   439: ifne            228
        //   442: lload_3        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: ifle            463
        //   448: iload           11
        //   450: ifeq            463
        //   453: aload           14
        //   455: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   458: areturn        
        //   459: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   462: athrow         
        //   463: aload_1        
        //   464: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  61     101    104    108    Ljava/lang/IllegalStateException;
        //  67     120    123    127    Ljava/lang/IllegalStateException;
        //  108    161    164    168    Ljava/lang/IllegalStateException;
        //  127    169    172    176    Ljava/lang/IllegalStateException;
        //  179    187    190    194    Ljava/lang/IllegalStateException;
        //  251    275    278    282    Ljava/lang/IllegalStateException;
        //  264    285    288    292    Ljava/lang/IllegalStateException;
        //  295    308    311    315    Ljava/lang/IllegalStateException;
        //  315    378    381    385    Ljava/lang/IllegalStateException;
        //  326    427    430    434    Ljava/lang/IllegalStateException;
        //  450    459    459    463    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0108:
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
    
    public static String Vulcan_xA(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long longValue = (long)array[2];
        final int intValue = (int)array[3];
        final int intValue2 = (int)array[4];
        final long value = Vulcan_eo.a ^ longValue ^ 0x684D44E586B8L;
        return new Vulcan__R(intValue + s2.length() + s.length() - intValue2 + 1).Vulcan_J(new Object[] { new Long(value), s.substring(0, intValue) }).Vulcan_J(new Object[] { new Long(value), s2 }).Vulcan_J(new Object[] { new Long(value), s.substring(intValue2) }).toString();
    }
    
    public static String Vulcan_x(final Object[] array) {
        final String s = (String)array[0];
        String s2 = (String)array[1];
        int intValue = (int)array[2];
        final long longValue = (long)array[3];
        int intValue2 = (int)array[4];
        final long n = Vulcan_eo.a ^ longValue;
        final long n2 = n ^ 0x7BD14251832AL;
        final int vulcan_P = Vulcan_B.Vulcan_P() ? 1 : 0;
        String s5 = null;
        Label_0115: {
            Label_0113: {
                Label_0094: {
                    Label_0086: {
                        String s3;
                        try {
                            final String s4;
                            s3 = (s4 = (s5 = s));
                            if (vulcan_P != 0) {
                                break Label_0094;
                            }
                            if (s3 == null) {
                                break Label_0086;
                            }
                            break Label_0086;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            if (s3 == null) {
                                return null;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    String s4;
                    s5 = (s4 = s2);
                    try {
                        if (vulcan_P != 0) {
                            break Label_0115;
                        }
                        if (s4 != null) {
                            break Label_0113;
                        }
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                s2 = "";
            }
            s5 = s;
        }
        final int length = s5.length();
        int n12 = 0;
        Label_0245: {
            int n6 = 0;
            int n13 = 0;
            Label_0220: {
                Label_0199: {
                    Label_0197: {
                        Label_0173: {
                            Label_0171: {
                                Label_0145: {
                                    int n3 = 0;
                                    int n7 = 0;
                                    Label_0144: {
                                        try {
                                            final int n5;
                                            final int n4;
                                            n3 = (n4 = (n5 = (n6 = intValue)));
                                            final int n10;
                                            final int n9;
                                            final int n8;
                                            n7 = (n8 = (n9 = (n10 = vulcan_P)));
                                            if (n < 0L) {
                                                break Label_0145;
                                            }
                                            if (n7 != 0) {
                                                break Label_0145;
                                            }
                                            if (n3 >= 0) {
                                                break Label_0144;
                                            }
                                        }
                                        catch (final IllegalStateException ex4) {
                                            throw a(ex4);
                                        }
                                        intValue = 0;
                                    }
                                    int n5;
                                    final int n11;
                                    int n4 = n11 = (n5 = (n6 = intValue));
                                    try {
                                        final int n10;
                                        final int n8;
                                        final int n9 = n8 = (n10 = vulcan_P);
                                        if (n <= 0L) {
                                            break Label_0173;
                                        }
                                        if (n7 != 0) {
                                            break Label_0173;
                                        }
                                        if (n3 <= length) {
                                            break Label_0171;
                                        }
                                    }
                                    catch (final IllegalStateException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                intValue = length;
                            }
                            int n4;
                            int n5 = n4 = (n6 = intValue2);
                            try {
                                final int n10;
                                final int n8;
                                final int n9 = n8 = (n10 = vulcan_P);
                                if (n < 0L) {
                                    break Label_0199;
                                }
                                if (n8 != 0) {
                                    break Label_0199;
                                }
                                if (n4 >= 0) {
                                    break Label_0197;
                                }
                            }
                            catch (final IllegalStateException ex6) {
                                throw a(ex6);
                            }
                        }
                        intValue2 = 0;
                    }
                    int n5;
                    n6 = (n5 = intValue2);
                    try {
                        final int n9 = length;
                        if (vulcan_P != 0) {
                            break Label_0220;
                        }
                        if (n5 <= n9) {
                            break Label_0220;
                        }
                    }
                    catch (final IllegalStateException ex7) {
                        throw a(ex7);
                    }
                }
                intValue2 = length;
                try {
                    n12 = (n6 = intValue);
                    n13 = vulcan_P;
                    if (n >= 0L && n13 != 0) {
                        break Label_0245;
                    }
                }
                catch (final IllegalStateException ex8) {
                    throw a(ex8);
                }
            }
            if (n6 <= n13) {
                return new Vulcan__R(length + intValue - intValue2 + s2.length() + 1).Vulcan_J(new Object[] { new Long(n2), s.substring(0, intValue) }).Vulcan_J(new Object[] { new Long(n2), s2 }).Vulcan_J(new Object[] { new Long(n2), s.substring(intValue2) }).toString();
            }
            n12 = intValue;
        }
        final int n14 = n12;
        intValue = intValue2;
        intValue2 = n14;
        return new Vulcan__R(length + intValue - intValue2 + s2.length() + 1).Vulcan_J(new Object[] { new Long(n2), s.substring(0, intValue) }).Vulcan_J(new Object[] { new Long(n2), s2 }).Vulcan_J(new Object[] { new Long(n2), s.substring(intValue2) }).toString();
    }
    
    public static String Vulcan_fP(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          21595794589698
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    37: istore          6
        //    39: lload           4
        //    41: aload_3        
        //    42: iconst_2       
        //    43: anewarray       Ljava/lang/Object;
        //    46: dup_x1         
        //    47: swap           
        //    48: iconst_1       
        //    49: swap           
        //    50: aastore        
        //    51: dup_x2         
        //    52: dup_x2         
        //    53: pop            
        //    54: new             Ljava/lang/Long;
        //    57: dup_x2         
        //    58: dup_x2         
        //    59: pop            
        //    60: invokespecial   java/lang/Long.<init>:(J)V
        //    63: iconst_0       
        //    64: swap           
        //    65: aastore        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    69: iload           6
        //    71: ifne            94
        //    74: ifeq            90
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_3        
        //    85: areturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_3        
        //    91: invokevirtual   java/lang/String.length:()I
        //    94: lload_1        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: iflt            177
        //   100: iconst_1       
        //   101: iload           6
        //   103: ifne            176
        //   106: if_icmpne       171
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_3        
        //   117: iconst_0       
        //   118: invokevirtual   java/lang/String.charAt:(I)C
        //   121: istore          7
        //   123: iload           7
        //   125: bipush          13
        //   127: lload_1        
        //   128: lconst_0       
        //   129: lcmp           
        //   130: ifle            159
        //   133: iload           6
        //   135: ifne            159
        //   138: if_icmpeq       162
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: iload           7
        //   150: bipush          10
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: if_icmpne       169
        //   162: ldc             ""
        //   164: areturn        
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: aload_3        
        //   170: areturn        
        //   171: aload_3        
        //   172: invokevirtual   java/lang/String.length:()I
        //   175: iconst_1       
        //   176: isub           
        //   177: istore          7
        //   179: aload_3        
        //   180: iload           7
        //   182: invokevirtual   java/lang/String.charAt:(I)C
        //   185: istore          8
        //   187: iload           8
        //   189: bipush          10
        //   191: iload           6
        //   193: ifne            270
        //   196: if_icmpne       259
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: aload_3        
        //   207: iload           7
        //   209: iconst_1       
        //   210: isub           
        //   211: iload           6
        //   213: lload_1        
        //   214: lconst_0       
        //   215: lcmp           
        //   216: iflt            280
        //   219: ifne            278
        //   222: goto            229
        //   225: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: invokevirtual   java/lang/String.charAt:(I)C
        //   232: bipush          13
        //   234: if_icmpne       276
        //   237: goto            244
        //   240: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: iinc            7, -1
        //   247: iload           6
        //   249: ifeq            276
        //   252: goto            259
        //   255: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: iload           8
        //   261: bipush          13
        //   263: goto            270
        //   266: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: if_icmpeq       276
        //   273: iinc            7, 1
        //   276: aload_3        
        //   277: iconst_0       
        //   278: iload           7
        //   280: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   283: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     77     80     84     Ljava/lang/IllegalStateException;
        //  74     86     86     90     Ljava/lang/IllegalStateException;
        //  94     109    112    116    Ljava/lang/IllegalStateException;
        //  123    141    144    148    Ljava/lang/IllegalStateException;
        //  138    152    155    159    Ljava/lang/IllegalStateException;
        //  159    165    165    169    Ljava/lang/IllegalStateException;
        //  187    199    202    206    Ljava/lang/IllegalStateException;
        //  196    222    225    229    Ljava/lang/IllegalStateException;
        //  206    237    240    244    Ljava/lang/IllegalStateException;
        //  229    252    255    259    Ljava/lang/IllegalStateException;
        //  244    263    266    270    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0206:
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
    
    public static String Vulcan_k(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          81112786164945
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_2        
        //    47: iload           7
        //    49: ifne            123
        //    52: lload           5
        //    54: dup2_x1        
        //    55: pop2           
        //    56: iconst_2       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x1         
        //    61: swap           
        //    62: iconst_1       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x2         
        //    66: dup_x2         
        //    67: pop            
        //    68: new             Ljava/lang/Long;
        //    71: dup_x2         
        //    72: dup_x2         
        //    73: pop            
        //    74: invokespecial   java/lang/Long.<init>:(J)V
        //    77: iconst_0       
        //    78: swap           
        //    79: aastore        
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    83: ifne            122
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload_1        
        //    94: iload           7
        //    96: lload_3        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            127
        //   102: ifne            125
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: ifnonnull       124
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_2        
        //   123: areturn        
        //   124: aload_2        
        //   125: iload           7
        //   127: ifne            164
        //   130: aload_1        
        //   131: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   134: ifeq            163
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: aload_2        
        //   145: iconst_0       
        //   146: aload_2        
        //   147: invokevirtual   java/lang/String.length:()I
        //   150: aload_1        
        //   151: invokevirtual   java/lang/String.length:()I
        //   154: isub           
        //   155: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   158: areturn        
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload_2        
        //   164: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  46     86     89     93     Ljava/lang/IllegalStateException;
        //  52     105    108    112    Ljava/lang/IllegalStateException;
        //  93     115    118    122    Ljava/lang/IllegalStateException;
        //  125    137    140    144    Ljava/lang/IllegalStateException;
        //  130    159    159    163    Ljava/lang/IllegalStateException;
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
    
    public static String Vulcan_s(final Object[] array) {
        return Vulcan_B(new Object[] { array[0], "\n", new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x578F151DB419L) });
    }
    
    public static String Vulcan_B(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String substring = null;
        Label_0080: {
            Label_0065: {
                String s3;
                try {
                    s3 = (substring = s);
                    if (!vulcan_t) {
                        break Label_0080;
                    }
                    final int n2 = s3.length();
                    if (n2 == 0) {
                        return s;
                    }
                    break Label_0065;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = s3.length();
                    if (n2 == 0) {
                        return s;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            substring = s.substring(s.length() - s2.length());
        }
        final String s4 = substring;
        Label_0103: {
            String s5;
            try {
                final String s6;
                s5 = (s6 = s2);
                if (!vulcan_t) {
                    return s6;
                }
                final String s7 = s4;
                final boolean b = s5.equals(s7);
                if (b) {
                    break Label_0103;
                }
                return s;
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
            try {
                final String s7 = s4;
                final boolean b = s5.equals(s7);
                if (b) {
                    return s.substring(0, s.length() - s2.length());
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        return s;
    }
    
    public static String Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String str = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final int lastIndex = s.lastIndexOf(str);
        final boolean b = vulcan_t;
        Label_0082: {
            Label_0079: {
                int n2;
                int n4;
                try {
                    final int n3;
                    n2 = (n3 = lastIndex);
                    final int n5;
                    n4 = (n5 = s.length() - str.length());
                    if (!b) {
                        break Label_0082;
                    }
                    if (n2 == n4) {
                        return str;
                    }
                    break Label_0079;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 == n4) {
                        return str;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            int n3 = lastIndex;
            int n5 = -1;
            try {
                if (n3 != n5) {
                    return s.substring(lastIndex);
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        return "";
    }
    
    public static String Vulcan_v(final Object[] array) {
        final String s = (String)array[0];
        final String str = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final int index = s.indexOf(str);
        try {
            if (index == -1) {
                return s;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return s.substring(index + str.length());
    }
    
    public static String Vulcan_k4(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String str = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final int index = s.indexOf(str);
        try {
            if (index == -1) {
                return "";
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return s.substring(0, index + str.length());
    }
    
    public static String Vulcan_G(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aconst_null    
        //    47: areturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iload           5
        //    60: lload_1        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            93
        //    66: iconst_2       
        //    67: iload           4
        //    69: ifeq            92
        //    72: if_icmpge       89
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: ldc             ""
        //    84: areturn        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: iload           5
        //    91: iconst_1       
        //    92: isub           
        //    93: istore          6
        //    95: aload_3        
        //    96: iconst_0       
        //    97: iload           6
        //    99: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   102: astore          7
        //   104: aload_3        
        //   105: iload           6
        //   107: invokevirtual   java/lang/String.charAt:(I)C
        //   110: istore          8
        //   112: iload           8
        //   114: bipush          10
        //   116: lload_1        
        //   117: lconst_0       
        //   118: lcmp           
        //   119: ifle            167
        //   122: iload           4
        //   124: ifeq            167
        //   127: if_icmpne       185
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload           7
        //   139: iload           4
        //   141: ifeq            187
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: iload           6
        //   153: iconst_1       
        //   154: isub           
        //   155: invokevirtual   java/lang/String.charAt:(I)C
        //   158: bipush          13
        //   160: goto            167
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: if_icmpne       185
        //   170: aload           7
        //   172: iconst_0       
        //   173: iload           6
        //   175: iconst_1       
        //   176: isub           
        //   177: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   180: areturn        
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aload           7
        //   187: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  58     75     78     82     Ljava/lang/IllegalStateException;
        //  72     85     85     89     Ljava/lang/IllegalStateException;
        //  112    130    133    137    Ljava/lang/IllegalStateException;
        //  127    144    147    151    Ljava/lang/IllegalStateException;
        //  137    160    163    167    Ljava/lang/IllegalStateException;
        //  167    181    181    185    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0137:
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
    
    public static String Vulcan_fT(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: aload_1        
        //    29: invokevirtual   java/lang/String.length:()I
        //    32: iconst_1       
        //    33: isub           
        //    34: istore          5
        //    36: istore          4
        //    38: iload           5
        //    40: iload           4
        //    42: ifne            68
        //    45: ifgt            62
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: ldc             ""
        //    57: areturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_1        
        //    63: iload           5
        //    65: invokevirtual   java/lang/String.charAt:(I)C
        //    68: istore          6
        //    70: iload           6
        //    72: bipush          10
        //    74: lload_2        
        //    75: lconst_0       
        //    76: lcmp           
        //    77: ifle            130
        //    80: iload           4
        //    82: ifne            130
        //    85: if_icmpne       148
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_1        
        //    96: iload           5
        //    98: iconst_1       
        //    99: isub           
        //   100: iload           4
        //   102: lload_2        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: ifle            162
        //   108: ifne            160
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: invokevirtual   java/lang/String.charAt:(I)C
        //   121: bipush          13
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: if_icmpne       158
        //   133: iinc            5, -1
        //   136: iload           4
        //   138: ifeq            158
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: iinc            5, 1
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload_1        
        //   159: iconst_0       
        //   160: iload           5
        //   162: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   165: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     48     51     55     Ljava/lang/IllegalStateException;
        //  45     58     58     62     Ljava/lang/IllegalStateException;
        //  70     88     91     95     Ljava/lang/IllegalStateException;
        //  85     111    114    118    Ljava/lang/IllegalStateException;
        //  95     123    126    130    Ljava/lang/IllegalStateException;
        //  130    141    144    148    Ljava/lang/IllegalStateException;
        //  133    151    154    158    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
    
    public static String Vulcan_V(final Object[] array) {
        return Vulcan__9.Vulcan_M(new Object[] { new Long(((long)(int)array[0] << 48 | (long)(int)array[2] << 32 >>> 16 | (long)(int)array[3] << 48 >>> 48) ^ Vulcan_eo.a ^ 0x28B8E782852DL), array[1] });
    }
    
    public static String Vulcan_Nm(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_1       
        //    28: pop            
        //    29: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    32: lload_3        
        //    33: lxor           
        //    34: lstore_3       
        //    35: lload_3        
        //    36: dup2           
        //    37: ldc2_w          115164211298808
        //    40: lxor           
        //    41: lstore          5
        //    43: dup2           
        //    44: ldc2_w          43721906635837
        //    47: lxor           
        //    48: lstore          7
        //    50: pop2           
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    54: istore          9
        //    56: aload_2        
        //    57: ifnonnull       66
        //    60: aconst_null    
        //    61: areturn        
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: iload_1        
        //    67: iload           9
        //    69: ifne            93
        //    72: ifgt            89
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: ldc             ""
        //    84: areturn        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: aload_2        
        //    90: invokevirtual   java/lang/String.length:()I
        //    93: istore          10
        //    95: iload_1        
        //    96: iload           9
        //    98: lload_3        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            129
        //   104: ifne            127
        //   107: iconst_1       
        //   108: if_icmpeq       148
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: iload           10
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: iload           9
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            157
        //   135: ifne            156
        //   138: ifne            154
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: aload_2        
        //   149: areturn        
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: iload           10
        //   156: iconst_1       
        //   157: iload           9
        //   159: ifne            268
        //   162: if_icmpne       265
        //   165: goto            172
        //   168: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: iload_1        
        //   173: lload_3        
        //   174: lconst_0       
        //   175: lcmp           
        //   176: ifle            269
        //   179: sipush          8192
        //   182: iload           9
        //   184: ifne            268
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: if_icmpgt       265
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   203: athrow         
        //   204: lload           5
        //   206: iload_1        
        //   207: aload_2        
        //   208: iconst_0       
        //   209: invokevirtual   java/lang/String.charAt:(I)C
        //   212: iconst_3       
        //   213: anewarray       Ljava/lang/Object;
        //   216: dup_x1         
        //   217: swap           
        //   218: new             Ljava/lang/Integer;
        //   221: dup_x1         
        //   222: swap           
        //   223: invokespecial   java/lang/Integer.<init>:(I)V
        //   226: iconst_2       
        //   227: swap           
        //   228: aastore        
        //   229: dup_x1         
        //   230: swap           
        //   231: new             Ljava/lang/Integer;
        //   234: dup_x1         
        //   235: swap           
        //   236: invokespecial   java/lang/Integer.<init>:(I)V
        //   239: iconst_1       
        //   240: swap           
        //   241: aastore        
        //   242: dup_x2         
        //   243: dup_x2         
        //   244: pop            
        //   245: new             Ljava/lang/Long;
        //   248: dup_x2         
        //   249: dup_x2         
        //   250: pop            
        //   251: invokespecial   java/lang/Long.<init>:(J)V
        //   254: iconst_0       
        //   255: swap           
        //   256: aastore        
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_E8:([Ljava/lang/Object;)Ljava/lang/String;
        //   260: areturn        
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: iload           10
        //   267: iload_1        
        //   268: imul           
        //   269: istore          11
        //   271: iload           10
        //   273: iload           9
        //   275: ifne            320
        //   278: lookupswitch {
        //                1: 308
        //                2: 369
        //          default: 444
        //        }
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: aload_2        
        //   309: iconst_0       
        //   310: invokevirtual   java/lang/String.charAt:(I)C
        //   313: goto            320
        //   316: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: istore          12
        //   322: iload           11
        //   324: newarray        C
        //   326: astore          13
        //   328: iload_1        
        //   329: iconst_1       
        //   330: isub           
        //   331: istore          14
        //   333: iload           14
        //   335: iflt            353
        //   338: aload           13
        //   340: iload           14
        //   342: iload           12
        //   344: castore        
        //   345: iinc            14, -1
        //   348: iload           9
        //   350: ifeq            333
        //   353: lload_3        
        //   354: lconst_0       
        //   355: lcmp           
        //   356: iflt            348
        //   359: new             Ljava/lang/String;
        //   362: dup            
        //   363: aload           13
        //   365: invokespecial   java/lang/String.<init>:([C)V
        //   368: areturn        
        //   369: aload_2        
        //   370: iconst_0       
        //   371: invokevirtual   java/lang/String.charAt:(I)C
        //   374: istore          14
        //   376: aload_2        
        //   377: iconst_1       
        //   378: invokevirtual   java/lang/String.charAt:(I)C
        //   381: istore          15
        //   383: iload           11
        //   385: newarray        C
        //   387: astore          16
        //   389: iload_1        
        //   390: iconst_2       
        //   391: imul           
        //   392: iconst_2       
        //   393: isub           
        //   394: istore          17
        //   396: iload           17
        //   398: iflt            428
        //   401: aload           16
        //   403: iload           17
        //   405: iload           14
        //   407: castore        
        //   408: aload           16
        //   410: iload           17
        //   412: iconst_1       
        //   413: iadd           
        //   414: iload           15
        //   416: castore        
        //   417: iinc            17, -1
        //   420: iinc            17, -1
        //   423: iload           9
        //   425: ifeq            396
        //   428: lload_3        
        //   429: lconst_0       
        //   430: lcmp           
        //   431: ifle            423
        //   434: new             Ljava/lang/String;
        //   437: dup            
        //   438: aload           16
        //   440: invokespecial   java/lang/String.<init>:([C)V
        //   443: areturn        
        //   444: new             Lac/vulcan/anticheat/Vulcan__R;
        //   447: dup            
        //   448: iload           11
        //   450: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   453: astore          17
        //   455: iconst_0       
        //   456: istore          18
        //   458: iload           18
        //   460: iload_1        
        //   461: if_icmpge       529
        //   464: lload_3        
        //   465: lconst_0       
        //   466: lcmp           
        //   467: ifle            511
        //   470: aload           17
        //   472: lload           7
        //   474: aload_2        
        //   475: iconst_2       
        //   476: anewarray       Ljava/lang/Object;
        //   479: dup_x1         
        //   480: swap           
        //   481: iconst_1       
        //   482: swap           
        //   483: aastore        
        //   484: dup_x2         
        //   485: dup_x2         
        //   486: pop            
        //   487: new             Ljava/lang/Long;
        //   490: dup_x2         
        //   491: dup_x2         
        //   492: pop            
        //   493: invokespecial   java/lang/Long.<init>:(J)V
        //   496: iconst_0       
        //   497: swap           
        //   498: aastore        
        //   499: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   502: iload           9
        //   504: ifne            531
        //   507: pop            
        //   508: iinc            18, 1
        //   511: iload           9
        //   513: ifeq            458
        //   516: lload_3        
        //   517: lconst_0       
        //   518: lcmp           
        //   519: iflt            464
        //   522: goto            529
        //   525: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: aload           17
        //   531: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   534: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  56     62     62     66     Ljava/lang/IllegalStateException;
        //  66     75     78     82     Ljava/lang/IllegalStateException;
        //  72     85     85     89     Ljava/lang/IllegalStateException;
        //  95     111    114    118    Ljava/lang/IllegalStateException;
        //  107    120    123    127    Ljava/lang/IllegalStateException;
        //  127    141    144    148    Ljava/lang/IllegalStateException;
        //  138    150    150    154    Ljava/lang/IllegalStateException;
        //  156    165    168    172    Ljava/lang/IllegalStateException;
        //  162    187    190    194    Ljava/lang/IllegalStateException;
        //  172    197    200    204    Ljava/lang/IllegalStateException;
        //  194    261    261    265    Ljava/lang/IllegalStateException;
        //  271    304    304    308    Ljava/lang/IllegalStateException;
        //  278    313    316    320    Ljava/lang/IllegalStateException;
        //  464    516    525    529    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
    
    public static String Vulcan_j(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore_2       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          12804188476008
        //    48: lxor           
        //    49: lstore          6
        //    51: dup2           
        //    52: ldc2_w          94409610378015
        //    55: lxor           
        //    56: lstore          8
        //    58: pop2           
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    62: istore          10
        //    64: aload           5
        //    66: iload           10
        //    68: ifne            162
        //    71: ifnull          110
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_1        
        //    82: iload           10
        //    84: ifne            225
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: lload_3        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            182
        //   100: ifnonnull       163
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           5
        //   112: lload           6
        //   114: iload_2        
        //   115: iconst_3       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: new             Ljava/lang/Integer;
        //   124: dup_x1         
        //   125: swap           
        //   126: invokespecial   java/lang/Integer.<init>:(I)V
        //   129: iconst_2       
        //   130: swap           
        //   131: aastore        
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: new             Ljava/lang/Long;
        //   138: dup_x2         
        //   139: dup_x2         
        //   140: pop            
        //   141: invokespecial   java/lang/Long.<init>:(J)V
        //   144: iconst_1       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x1         
        //   148: swap           
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_Nm:([Ljava/lang/Object;)Ljava/lang/String;
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: areturn        
        //   163: new             Ljava/lang/StringBuffer;
        //   166: dup            
        //   167: invokespecial   java/lang/StringBuffer.<init>:()V
        //   170: aload           5
        //   172: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   175: aload_1        
        //   176: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   179: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   182: lload           6
        //   184: iload_2        
        //   185: iconst_3       
        //   186: anewarray       Ljava/lang/Object;
        //   189: dup_x1         
        //   190: swap           
        //   191: new             Ljava/lang/Integer;
        //   194: dup_x1         
        //   195: swap           
        //   196: invokespecial   java/lang/Integer.<init>:(I)V
        //   199: iconst_2       
        //   200: swap           
        //   201: aastore        
        //   202: dup_x2         
        //   203: dup_x2         
        //   204: pop            
        //   205: new             Ljava/lang/Long;
        //   208: dup_x2         
        //   209: dup_x2         
        //   210: pop            
        //   211: invokespecial   java/lang/Long.<init>:(J)V
        //   214: iconst_1       
        //   215: swap           
        //   216: aastore        
        //   217: dup_x1         
        //   218: swap           
        //   219: iconst_0       
        //   220: swap           
        //   221: aastore        
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_Nm:([Ljava/lang/Object;)Ljava/lang/String;
        //   225: astore          11
        //   227: aload           11
        //   229: aload_1        
        //   230: lload           8
        //   232: iconst_3       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x2         
        //   237: dup_x2         
        //   238: pop            
        //   239: new             Ljava/lang/Long;
        //   242: dup_x2         
        //   243: dup_x2         
        //   244: pop            
        //   245: invokespecial   java/lang/Long.<init>:(J)V
        //   248: iconst_2       
        //   249: swap           
        //   250: aastore        
        //   251: dup_x1         
        //   252: swap           
        //   253: iconst_1       
        //   254: swap           
        //   255: aastore        
        //   256: dup_x1         
        //   257: swap           
        //   258: iconst_0       
        //   259: swap           
        //   260: aastore        
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_kX:([Ljava/lang/Object;)Ljava/lang/String;
        //   264: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  64     74     77     81     Ljava/lang/IllegalStateException;
        //  71     87     90     94     Ljava/lang/IllegalStateException;
        //  81     103    106    110    Ljava/lang/IllegalStateException;
        //  94     155    158    162    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0081:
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
    
    private static String Vulcan_E8(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        int n3 = 0;
        Label_0095: {
            Label_0060: {
                int n2;
                try {
                    n2 = (n3 = intValue);
                    if (vulcan_P) {
                        break Label_0095;
                    }
                    if (n2 < 0) {
                        break Label_0060;
                    }
                    break Label_0060;
                }
                catch (final IndexOutOfBoundsException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < 0) {
                        throw new IndexOutOfBoundsException(Vulcan_eo.b[3] + intValue);
                    }
                }
                catch (final IndexOutOfBoundsException ex2) {
                    throw a(ex2);
                }
            }
            n3 = intValue;
        }
        final char[] value = new char[n3];
        int n4 = 0;
    Label_0120_Outer:
        while (true) {
            while (true) {
                Label_0125: {
                    if (n4 >= value.length) {
                        break Label_0125;
                    }
                    value[n4] = (char)intValue2;
                    ++n4;
                    if (!vulcan_P) {
                        continue Label_0120_Outer;
                    }
                }
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        return new String(value);
    }
    
    public static String Vulcan_Nx(final Object[] array) {
        return Vulcan_u9(new Object[] { array[0], new Integer((int)array[1]), new Long(Vulcan_eo.a ^ (long)array[2] ^ 0x61ACA661755L), new Integer(32) });
    }
    
    public static String Vulcan_u9(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long value = n2 ^ 0x119A27F2A3AL;
        final long value2 = n2 ^ 0x6EA74672A390L;
        final int vulcan_P = Vulcan_B.Vulcan_P() ? 1 : 0;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final int value3 = intValue - s.length();
        Label_0118: {
            int n5 = 0;
            Label_0116: {
                int n3;
                try {
                    final int n4;
                    n3 = (n4 = value3);
                    n5 = vulcan_P;
                    if (n <= 0L) {
                        break Label_0118;
                    }
                    if (n5 != 0) {
                        break Label_0118;
                    }
                    if (n3 <= 0) {
                        return s;
                    }
                    break Label_0116;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
                try {
                    if (n3 <= 0) {
                        return s;
                    }
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
            }
            int n4 = value3;
            try {
                if (n4 > n5) {
                    return Vulcan_nI(new Object[] { s, new Integer(intValue), String.valueOf((char)intValue2), new Long(value) });
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        return s.concat(Vulcan_E8(new Object[] { new Long(value2), new Integer(value3), new Integer(intValue2) }));
    }
    
    public static String Vulcan_nI(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Long;
        //    32: invokevirtual   java/lang/Long.longValue:()J
        //    35: lstore_3       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          1209612053050
        //    48: lxor           
        //    49: lstore          6
        //    51: dup2           
        //    52: ldc2_w          57902883272562
        //    55: lxor           
        //    56: lstore          8
        //    58: pop2           
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    62: istore          10
        //    64: aload           5
        //    66: iload           10
        //    68: ifeq            88
        //    71: ifnonnull       87
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aconst_null    
        //    82: areturn        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_2        
        //    88: lload           8
        //    90: dup2_x1        
        //    91: pop2           
        //    92: iconst_2       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x1         
        //    97: swap           
        //    98: iconst_1       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x2         
        //   102: dup_x2         
        //   103: pop            
        //   104: new             Ljava/lang/Long;
        //   107: dup_x2         
        //   108: dup_x2         
        //   109: pop            
        //   110: invokespecial   java/lang/Long.<init>:(J)V
        //   113: iconst_0       
        //   114: swap           
        //   115: aastore        
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   119: iload           10
        //   121: ifeq            142
        //   124: ifeq            138
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: ldc_w           " "
        //   137: astore_2       
        //   138: aload_2        
        //   139: invokevirtual   java/lang/String.length:()I
        //   142: istore          11
        //   144: aload           5
        //   146: invokevirtual   java/lang/String.length:()I
        //   149: istore          12
        //   151: iload_1        
        //   152: iload           12
        //   154: isub           
        //   155: istore          13
        //   157: iload           13
        //   159: iload           10
        //   161: lload_3        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: ifle            190
        //   167: ifeq            189
        //   170: ifgt            187
        //   173: goto            180
        //   176: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: aload           5
        //   182: areturn        
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: iload           11
        //   189: iconst_1       
        //   190: iload           10
        //   192: ifeq            312
        //   195: if_icmpne       308
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iload           13
        //   207: sipush          8192
        //   210: iload           10
        //   212: lload_3        
        //   213: lconst_0       
        //   214: lcmp           
        //   215: ifle            320
        //   218: ifeq            312
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: if_icmpgt       308
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: aload           5
        //   240: iload_1        
        //   241: aload_2        
        //   242: iconst_0       
        //   243: invokevirtual   java/lang/String.charAt:(I)C
        //   246: lload           6
        //   248: dup2_x1        
        //   249: pop2           
        //   250: iconst_4       
        //   251: anewarray       Ljava/lang/Object;
        //   254: dup_x1         
        //   255: swap           
        //   256: new             Ljava/lang/Integer;
        //   259: dup_x1         
        //   260: swap           
        //   261: invokespecial   java/lang/Integer.<init>:(I)V
        //   264: iconst_3       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x2         
        //   268: dup_x2         
        //   269: pop            
        //   270: new             Ljava/lang/Long;
        //   273: dup_x2         
        //   274: dup_x2         
        //   275: pop            
        //   276: invokespecial   java/lang/Long.<init>:(J)V
        //   279: iconst_2       
        //   280: swap           
        //   281: aastore        
        //   282: dup_x1         
        //   283: swap           
        //   284: new             Ljava/lang/Integer;
        //   287: dup_x1         
        //   288: swap           
        //   289: invokespecial   java/lang/Integer.<init>:(I)V
        //   292: iconst_1       
        //   293: swap           
        //   294: aastore        
        //   295: dup_x1         
        //   296: swap           
        //   297: iconst_0       
        //   298: swap           
        //   299: aastore        
        //   300: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u9:([Ljava/lang/Object;)Ljava/lang/String;
        //   303: areturn        
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: iload           13
        //   310: iload           11
        //   312: lload_3        
        //   313: lconst_0       
        //   314: lcmp           
        //   315: iflt            366
        //   318: iload           10
        //   320: ifeq            366
        //   323: if_icmpne       344
        //   326: goto            333
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload           5
        //   335: aload_2        
        //   336: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   339: areturn        
        //   340: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: iload           13
        //   346: iload           10
        //   348: lload_3        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: iflt            359
        //   354: ifeq            388
        //   357: iload           11
        //   359: goto            366
        //   362: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: if_icmpge       386
        //   369: aload           5
        //   371: aload_2        
        //   372: iconst_0       
        //   373: iload           13
        //   375: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   378: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   381: areturn        
        //   382: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   385: athrow         
        //   386: iload           13
        //   388: newarray        C
        //   390: astore          14
        //   392: aload_2        
        //   393: invokevirtual   java/lang/String.toCharArray:()[C
        //   396: astore          15
        //   398: iconst_0       
        //   399: istore          16
        //   401: iload           16
        //   403: iload           13
        //   405: if_icmpge       429
        //   408: aload           14
        //   410: iload           16
        //   412: aload           15
        //   414: iload           16
        //   416: iload           11
        //   418: irem           
        //   419: caload         
        //   420: castore        
        //   421: iinc            16, 1
        //   424: iload           10
        //   426: ifne            401
        //   429: lload_3        
        //   430: lconst_0       
        //   431: lcmp           
        //   432: ifle            424
        //   435: aload           5
        //   437: new             Ljava/lang/String;
        //   440: dup            
        //   441: aload           14
        //   443: invokespecial   java/lang/String.<init>:([C)V
        //   446: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   449: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  64     74     77     81     Ljava/lang/IllegalStateException;
        //  71     83     83     87     Ljava/lang/IllegalStateException;
        //  88     127    130    134    Ljava/lang/IllegalStateException;
        //  157    173    176    180    Ljava/lang/IllegalStateException;
        //  170    183    183    187    Ljava/lang/IllegalStateException;
        //  189    198    201    205    Ljava/lang/IllegalStateException;
        //  195    221    224    228    Ljava/lang/IllegalStateException;
        //  205    231    234    238    Ljava/lang/IllegalStateException;
        //  228    304    304    308    Ljava/lang/IllegalStateException;
        //  312    326    329    333    Ljava/lang/IllegalStateException;
        //  323    340    340    344    Ljava/lang/IllegalStateException;
        //  344    359    362    366    Ljava/lang/IllegalStateException;
        //  366    382    382    386    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0205:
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
    
    public static String Vulcan_NI(final Object[] array) {
        return Vulcan_u1(new Object[] { array[1], new Integer((int)array[2]), new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x263F4465870EL), new Integer(32) });
    }
    
    public static String Vulcan_u1(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final long n2;
        final long n = n2 = (Vulcan_eo.a ^ longValue);
        final long n3 = n2 ^ 0x66C26EDF556BL;
        final long value = n2 ^ 0x2B2E7B623EE8L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final int n4 = intValue - s.length();
        Label_0136: {
            int n6 = 0;
            int n9 = 0;
            Label_0118: {
                Label_0116: {
                    int n5;
                    try {
                        final int n7;
                        n5 = (n6 = (n7 = n4));
                        final int n10;
                        final int n8 = n9 = (n10 = (vulcan_t ? 1 : 0));
                        if (n <= 0L) {
                            break Label_0118;
                        }
                        if (n8 == 0) {
                            break Label_0118;
                        }
                        if (n5 <= 0) {
                            return s;
                        }
                        break Label_0116;
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                    try {
                        if (n5 <= 0) {
                            return s;
                        }
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                int n7 = n6 = n4;
                try {
                    final int n10 = n9 = 8192;
                    if (!vulcan_t) {
                        return Vulcan_E8(new Object[] { new Long(n3), new Integer(n7), new Integer(n10) }).concat(s);
                    }
                    if (n6 > n9) {
                        break Label_0136;
                    }
                    break Label_0136;
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (n6 > n9) {
                    return Vulcan_n(new Object[] { new Long(value), s, new Integer(intValue), String.valueOf((char)intValue2) });
                }
            }
            catch (final IllegalStateException ex5) {
                throw a(ex5);
            }
        }
        int n7 = n4;
        int n10 = intValue2;
        return Vulcan_E8(new Object[] { new Long(n3), new Integer(n7), new Integer(n10) }).concat(s);
    }
    
    public static String Vulcan_n(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_1       
        //    28: dup            
        //    29: iconst_3       
        //    30: aaload         
        //    31: checkcast       Ljava/lang/String;
        //    34: astore          5
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          25268927927643
        //    48: lxor           
        //    49: lstore          6
        //    51: dup2           
        //    52: ldc2_w          47478638526184
        //    55: lxor           
        //    56: lstore          8
        //    58: pop2           
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    62: istore          10
        //    64: aload_2        
        //    65: iload           10
        //    67: ifne            88
        //    70: ifnonnull       86
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: aconst_null    
        //    81: areturn        
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           5
        //    88: lload           6
        //    90: dup2_x1        
        //    91: pop2           
        //    92: iconst_2       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x1         
        //    97: swap           
        //    98: iconst_1       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x2         
        //   102: dup_x2         
        //   103: pop            
        //   104: new             Ljava/lang/Long;
        //   107: dup_x2         
        //   108: dup_x2         
        //   109: pop            
        //   110: invokespecial   java/lang/Long.<init>:(J)V
        //   113: iconst_0       
        //   114: swap           
        //   115: aastore        
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   119: iload           10
        //   121: ifne            144
        //   124: ifeq            139
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: ldc_w           " "
        //   137: astore          5
        //   139: aload           5
        //   141: invokevirtual   java/lang/String.length:()I
        //   144: istore          11
        //   146: aload_2        
        //   147: invokevirtual   java/lang/String.length:()I
        //   150: istore          12
        //   152: iload_1        
        //   153: iload           12
        //   155: isub           
        //   156: istore          13
        //   158: iload           13
        //   160: iload           10
        //   162: lload_3        
        //   163: lconst_0       
        //   164: lcmp           
        //   165: ifle            190
        //   168: ifne            189
        //   171: ifgt            187
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_2        
        //   182: areturn        
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: iload           11
        //   189: iconst_1       
        //   190: iload           10
        //   192: ifne            312
        //   195: if_icmpne       308
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iload           13
        //   207: sipush          8192
        //   210: iload           10
        //   212: lload_3        
        //   213: lconst_0       
        //   214: lcmp           
        //   215: ifle            320
        //   218: ifne            312
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: if_icmpgt       308
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: aload_2        
        //   239: iload_1        
        //   240: aload           5
        //   242: iconst_0       
        //   243: invokevirtual   java/lang/String.charAt:(I)C
        //   246: lload           8
        //   248: dup2_x1        
        //   249: pop2           
        //   250: iconst_4       
        //   251: anewarray       Ljava/lang/Object;
        //   254: dup_x1         
        //   255: swap           
        //   256: new             Ljava/lang/Integer;
        //   259: dup_x1         
        //   260: swap           
        //   261: invokespecial   java/lang/Integer.<init>:(I)V
        //   264: iconst_3       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x2         
        //   268: dup_x2         
        //   269: pop            
        //   270: new             Ljava/lang/Long;
        //   273: dup_x2         
        //   274: dup_x2         
        //   275: pop            
        //   276: invokespecial   java/lang/Long.<init>:(J)V
        //   279: iconst_2       
        //   280: swap           
        //   281: aastore        
        //   282: dup_x1         
        //   283: swap           
        //   284: new             Ljava/lang/Integer;
        //   287: dup_x1         
        //   288: swap           
        //   289: invokespecial   java/lang/Integer.<init>:(I)V
        //   292: iconst_1       
        //   293: swap           
        //   294: aastore        
        //   295: dup_x1         
        //   296: swap           
        //   297: iconst_0       
        //   298: swap           
        //   299: aastore        
        //   300: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   303: areturn        
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: iload           13
        //   310: iload           11
        //   312: lload_3        
        //   313: lconst_0       
        //   314: lcmp           
        //   315: iflt            366
        //   318: iload           10
        //   320: ifne            366
        //   323: if_icmpne       344
        //   326: goto            333
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload           5
        //   335: aload_2        
        //   336: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   339: areturn        
        //   340: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: iload           13
        //   346: iload           10
        //   348: lload_3        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: iflt            359
        //   354: ifne            388
        //   357: iload           11
        //   359: goto            366
        //   362: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: if_icmpge       386
        //   369: aload           5
        //   371: iconst_0       
        //   372: iload           13
        //   374: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   377: aload_2        
        //   378: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   381: areturn        
        //   382: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   385: athrow         
        //   386: iload           13
        //   388: newarray        C
        //   390: astore          14
        //   392: aload           5
        //   394: invokevirtual   java/lang/String.toCharArray:()[C
        //   397: astore          15
        //   399: iconst_0       
        //   400: istore          16
        //   402: iload           16
        //   404: iload           13
        //   406: if_icmpge       430
        //   409: aload           14
        //   411: iload           16
        //   413: aload           15
        //   415: iload           16
        //   417: iload           11
        //   419: irem           
        //   420: caload         
        //   421: castore        
        //   422: iinc            16, 1
        //   425: iload           10
        //   427: ifeq            402
        //   430: lload_3        
        //   431: lconst_0       
        //   432: lcmp           
        //   433: ifle            425
        //   436: new             Ljava/lang/String;
        //   439: dup            
        //   440: aload           14
        //   442: invokespecial   java/lang/String.<init>:([C)V
        //   445: aload_2        
        //   446: invokevirtual   java/lang/String.concat:(Ljava/lang/String;)Ljava/lang/String;
        //   449: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  64     73     76     80     Ljava/lang/IllegalStateException;
        //  70     82     82     86     Ljava/lang/IllegalStateException;
        //  88     127    130    134    Ljava/lang/IllegalStateException;
        //  158    174    177    181    Ljava/lang/IllegalStateException;
        //  171    183    183    187    Ljava/lang/IllegalStateException;
        //  189    198    201    205    Ljava/lang/IllegalStateException;
        //  195    221    224    228    Ljava/lang/IllegalStateException;
        //  205    231    234    238    Ljava/lang/IllegalStateException;
        //  228    304    304    308    Ljava/lang/IllegalStateException;
        //  312    326    329    333    Ljava/lang/IllegalStateException;
        //  323    340    340    344    Ljava/lang/IllegalStateException;
        //  344    359    362    366    Ljava/lang/IllegalStateException;
        //  366    382    382    386    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0205:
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
    
    public static int Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_P) {
                    return s3.length();
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return 0;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return s3.length();
    }
    
    public static String Vulcan_N(final Object[] array) {
        return Vulcan_u(new Object[] { array[0], new Long(Vulcan_eo.a ^ (long)array[2] ^ 0x4E96FA85977AL), new Integer((int)array[1]), new Integer(32) });
    }
    
    public static String Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_2       
        //    28: dup            
        //    29: iconst_3       
        //    30: aaload         
        //    31: checkcast       Ljava/lang/Integer;
        //    34: invokevirtual   java/lang/Integer.intValue:()I
        //    37: istore          5
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: lload_3        
        //    47: dup2           
        //    48: ldc2_w          50610361105989
        //    51: lxor           
        //    52: lstore          6
        //    54: dup2           
        //    55: ldc2_w          42204700969150
        //    58: lxor           
        //    59: lstore          8
        //    61: pop2           
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    65: istore          10
        //    67: aload_1        
        //    68: iload           10
        //    70: ifne            107
        //    73: ifnull          106
        //    76: goto            83
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: iload_2        
        //    84: iload           10
        //    86: ifne            112
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: ifgt            108
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_1        
        //   107: areturn        
        //   108: aload_1        
        //   109: invokevirtual   java/lang/String.length:()I
        //   112: istore          11
        //   114: iload_2        
        //   115: iload           11
        //   117: isub           
        //   118: istore          12
        //   120: iload           10
        //   122: lload_3        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: iflt            133
        //   128: ifne            275
        //   131: iload           12
        //   133: ifgt            149
        //   136: goto            143
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: aload_1        
        //   144: areturn        
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: aload_1        
        //   150: iload           11
        //   152: iload           12
        //   154: iconst_2       
        //   155: idiv           
        //   156: iadd           
        //   157: lload           8
        //   159: iload           5
        //   161: iconst_4       
        //   162: anewarray       Ljava/lang/Object;
        //   165: dup_x1         
        //   166: swap           
        //   167: new             Ljava/lang/Integer;
        //   170: dup_x1         
        //   171: swap           
        //   172: invokespecial   java/lang/Integer.<init>:(I)V
        //   175: iconst_3       
        //   176: swap           
        //   177: aastore        
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: new             Ljava/lang/Long;
        //   184: dup_x2         
        //   185: dup_x2         
        //   186: pop            
        //   187: invokespecial   java/lang/Long.<init>:(J)V
        //   190: iconst_2       
        //   191: swap           
        //   192: aastore        
        //   193: dup_x1         
        //   194: swap           
        //   195: new             Ljava/lang/Integer;
        //   198: dup_x1         
        //   199: swap           
        //   200: invokespecial   java/lang/Integer.<init>:(I)V
        //   203: iconst_1       
        //   204: swap           
        //   205: aastore        
        //   206: dup_x1         
        //   207: swap           
        //   208: iconst_0       
        //   209: swap           
        //   210: aastore        
        //   211: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   214: astore_1       
        //   215: aload_1        
        //   216: iload_2        
        //   217: lload           6
        //   219: iload           5
        //   221: iconst_4       
        //   222: anewarray       Ljava/lang/Object;
        //   225: dup_x1         
        //   226: swap           
        //   227: new             Ljava/lang/Integer;
        //   230: dup_x1         
        //   231: swap           
        //   232: invokespecial   java/lang/Integer.<init>:(I)V
        //   235: iconst_3       
        //   236: swap           
        //   237: aastore        
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: new             Ljava/lang/Long;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokespecial   java/lang/Long.<init>:(J)V
        //   250: iconst_2       
        //   251: swap           
        //   252: aastore        
        //   253: dup_x1         
        //   254: swap           
        //   255: new             Ljava/lang/Integer;
        //   258: dup_x1         
        //   259: swap           
        //   260: invokespecial   java/lang/Integer.<init>:(I)V
        //   263: iconst_1       
        //   264: swap           
        //   265: aastore        
        //   266: dup_x1         
        //   267: swap           
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u9:([Ljava/lang/Object;)Ljava/lang/String;
        //   274: astore_1       
        //   275: aload_1        
        //   276: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  67     76     79     83     Ljava/lang/IllegalStateException;
        //  73     89     92     96     Ljava/lang/IllegalStateException;
        //  83     99     102    106    Ljava/lang/IllegalStateException;
        //  120    136    139    143    Ljava/lang/IllegalStateException;
        //  131    145    145    149    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0083:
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
    
    public static String Vulcan_nc(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore          4
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Long;
        //    26: invokevirtual   java/lang/Long.longValue:()J
        //    29: lstore_1       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/String;
        //    36: astore_3       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: lload_1        
        //    45: dup2           
        //    46: ldc2_w          90056058409611
        //    49: lxor           
        //    50: lstore          6
        //    52: dup2           
        //    53: ldc2_w          127222282186914
        //    56: lxor           
        //    57: lstore          8
        //    59: dup2           
        //    60: ldc2_w          63379487319187
        //    63: lxor           
        //    64: lstore          10
        //    66: pop2           
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    70: istore          12
        //    72: aload           5
        //    74: iload           12
        //    76: ifne            121
        //    79: ifnull          119
        //    82: goto            89
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: iload           4
        //    91: iload           12
        //    93: lload_1        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifle            154
        //    99: ifne            152
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: ifgt            122
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: aload           5
        //   121: areturn        
        //   122: lload           10
        //   124: aload_3        
        //   125: iconst_2       
        //   126: anewarray       Ljava/lang/Object;
        //   129: dup_x1         
        //   130: swap           
        //   131: iconst_1       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: new             Ljava/lang/Long;
        //   140: dup_x2         
        //   141: dup_x2         
        //   142: pop            
        //   143: invokespecial   java/lang/Long.<init>:(J)V
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   152: iload           12
        //   154: ifne            176
        //   157: ifeq            171
        //   160: goto            167
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: ldc_w           " "
        //   170: astore_3       
        //   171: aload           5
        //   173: invokevirtual   java/lang/String.length:()I
        //   176: istore          13
        //   178: iload           4
        //   180: iload           13
        //   182: isub           
        //   183: istore          14
        //   185: iload           12
        //   187: lload_1        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            198
        //   193: ifne            328
        //   196: iload           14
        //   198: ifgt            215
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: aload           5
        //   210: areturn        
        //   211: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: lload           8
        //   217: aload           5
        //   219: iload           13
        //   221: iload           14
        //   223: iconst_2       
        //   224: idiv           
        //   225: iadd           
        //   226: aload_3        
        //   227: iconst_4       
        //   228: anewarray       Ljava/lang/Object;
        //   231: dup_x1         
        //   232: swap           
        //   233: iconst_3       
        //   234: swap           
        //   235: aastore        
        //   236: dup_x1         
        //   237: swap           
        //   238: new             Ljava/lang/Integer;
        //   241: dup_x1         
        //   242: swap           
        //   243: invokespecial   java/lang/Integer.<init>:(I)V
        //   246: iconst_2       
        //   247: swap           
        //   248: aastore        
        //   249: dup_x1         
        //   250: swap           
        //   251: iconst_1       
        //   252: swap           
        //   253: aastore        
        //   254: dup_x2         
        //   255: dup_x2         
        //   256: pop            
        //   257: new             Ljava/lang/Long;
        //   260: dup_x2         
        //   261: dup_x2         
        //   262: pop            
        //   263: invokespecial   java/lang/Long.<init>:(J)V
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/String;
        //   272: astore          5
        //   274: aload           5
        //   276: iload           4
        //   278: aload_3        
        //   279: lload           6
        //   281: iconst_4       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: new             Ljava/lang/Long;
        //   291: dup_x2         
        //   292: dup_x2         
        //   293: pop            
        //   294: invokespecial   java/lang/Long.<init>:(J)V
        //   297: iconst_3       
        //   298: swap           
        //   299: aastore        
        //   300: dup_x1         
        //   301: swap           
        //   302: iconst_2       
        //   303: swap           
        //   304: aastore        
        //   305: dup_x1         
        //   306: swap           
        //   307: new             Ljava/lang/Integer;
        //   310: dup_x1         
        //   311: swap           
        //   312: invokespecial   java/lang/Integer.<init>:(I)V
        //   315: iconst_1       
        //   316: swap           
        //   317: aastore        
        //   318: dup_x1         
        //   319: swap           
        //   320: iconst_0       
        //   321: swap           
        //   322: aastore        
        //   323: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_nI:([Ljava/lang/Object;)Ljava/lang/String;
        //   326: astore          5
        //   328: aload           5
        //   330: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  72     82     85     89     Ljava/lang/IllegalStateException;
        //  79     102    105    109    Ljava/lang/IllegalStateException;
        //  89     112    115    119    Ljava/lang/IllegalStateException;
        //  152    160    163    167    Ljava/lang/IllegalStateException;
        //  185    201    204    208    Ljava/lang/IllegalStateException;
        //  196    211    211    215    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0089:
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
    
    public static String Vulcan_f5(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            String s2;
            try {
                final String upperCase;
                s2 = (upperCase = s);
                if (vulcan_P) {
                    return upperCase;
                }
                if (s2 == null) {
                    break Label_0046;
                }
                return s.toUpperCase();
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s.toUpperCase();
    }
    
    public static String Vulcan_zo(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final Locale locale = (Locale)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0053: {
            String s2;
            try {
                final String upperCase;
                s2 = (upperCase = s);
                if (!vulcan_t) {
                    return upperCase;
                }
                if (s2 == null) {
                    break Label_0053;
                }
                return s.toUpperCase(locale);
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s.toUpperCase(locale);
    }
    
    public static String Vulcan_ft(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            String s2;
            try {
                final String lowerCase;
                s2 = (lowerCase = s);
                if (vulcan_P) {
                    return lowerCase;
                }
                if (s2 == null) {
                    break Label_0046;
                }
                return s.toLowerCase();
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s.toLowerCase();
    }
    
    public static String Vulcan_zR(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final Locale locale = (Locale)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0055: {
            String s2;
            try {
                final String lowerCase;
                s2 = (lowerCase = s);
                if (!vulcan_t) {
                    return lowerCase;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return s.toLowerCase(locale);
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s.toLowerCase(locale);
    }
    
    public static String Vulcan_fl(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x132C8928D204L;
        final long value2 = n ^ 0x2D51DA89A418L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String s4 = null;
        Label_0084: {
            Label_0062: {
                String s2;
                try {
                    final String s3;
                    s2 = (s3 = s);
                    if (!vulcan_t) {
                        return s4;
                    }
                    if (s2 != null) {
                        break Label_0062;
                    }
                    break Label_0084;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        break Label_0084;
                    }
                    s4 = s;
                    if (!vulcan_t) {
                        return s4;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            final int length;
            if ((length = s4.length()) != 0) {
                return new Vulcan__R(length).Vulcan_X(new Object[] { new Integer(Character.toTitleCase(s.charAt(0))), new Long(value2) }).Vulcan_J(new Object[] { new Long(value), s.substring(1) }).toString();
            }
        }
        return s4;
    }
    
    public static String Vulcan_f_(final Object[] array) {
        return Vulcan_fl(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x340B872918A7L), array[1] });
    }
    
    public static String Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x61EAC14D4BE0L;
        final long value2 = n ^ 0x5F9792EC3DFCL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String s4 = null;
        Label_0084: {
            Label_0062: {
                String s2;
                try {
                    final String s3;
                    s2 = (s3 = s);
                    if (!vulcan_t) {
                        return s4;
                    }
                    if (s2 != null) {
                        break Label_0062;
                    }
                    break Label_0084;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        break Label_0084;
                    }
                    s4 = s;
                    if (!vulcan_t) {
                        return s4;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            final int length;
            if ((length = s4.length()) != 0) {
                return new Vulcan__R(length).Vulcan_X(new Object[] { new Integer(Character.toLowerCase(s.charAt(0))), new Long(value2) }).Vulcan_J(new Object[] { new Long(value), s.substring(1) }).toString();
            }
        }
        return s4;
    }
    
    public static String Vulcan__(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x4C4A168DD64EL), array[1] });
    }
    
    public static String Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x261D23D2EEC8L;
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        String s4 = null;
        Label_0077: {
            Label_0055: {
                String s2;
                try {
                    final String s3;
                    s2 = (s3 = s);
                    if (vulcan_t == 0) {
                        return s4;
                    }
                    if (s2 != null) {
                        break Label_0055;
                    }
                    break Label_0077;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        break Label_0077;
                    }
                    s4 = s;
                    if (vulcan_t == 0) {
                        return s4;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            final int length;
            if ((length = s4.length()) != 0) {
                final Vulcan__R vulcan__R = new Vulcan__R(length);
                int n2 = 0;
                String s5 = null;
            Label_0299_Outer:
                while (true) {
                    while (true) {
                        Label_0308: {
                            if (n2 >= length) {
                                break Label_0308;
                            }
                            s5 = s;
                            final int index = vulcan_t;
                            if (n > 0L && index == 0) {
                                break;
                            }
                            int value2 = s5.charAt(index);
                            int n8 = 0;
                            Label_0305: {
                                Label_0258: {
                                    int n5 = 0;
                                    Label_0244: {
                                        int n4 = 0;
                                        Label_0229: {
                                            int n9 = 0;
                                            Label_0217: {
                                                Label_0178: {
                                                    int n3 = 0;
                                                    int n6 = 0;
                                                    Label_0166: {
                                                        try {
                                                            n3 = (n4 = (n5 = (Character.isUpperCase((char)value2) ? 1 : 0)));
                                                            final int n7;
                                                            n6 = (n7 = vulcan_t);
                                                            if (n < 0L) {
                                                                break Label_0178;
                                                            }
                                                            if (n6 == 0) {
                                                                break Label_0178;
                                                            }
                                                            if (n3 == 0) {
                                                                break Label_0166;
                                                            }
                                                        }
                                                        catch (final IllegalStateException ex3) {
                                                            throw a(ex3);
                                                        }
                                                        value2 = Character.toLowerCase((char)value2);
                                                        try {
                                                            n8 = vulcan_t;
                                                            if (n <= 0L) {
                                                                break Label_0305;
                                                            }
                                                            if (n8 != 0) {
                                                                break Label_0258;
                                                            }
                                                            n5 = (n4 = (Character.isTitleCase((char)value2) ? 1 : 0));
                                                        }
                                                        catch (final IllegalStateException ex4) {
                                                            throw a(ex4);
                                                        }
                                                    }
                                                    try {
                                                        n9 = vulcan_t;
                                                        if (n < 0L) {
                                                            break Label_0229;
                                                        }
                                                        if (n6 == 0) {
                                                            break Label_0229;
                                                        }
                                                        if (n3 == 0) {
                                                            break Label_0217;
                                                        }
                                                    }
                                                    catch (final IllegalStateException ex5) {
                                                        throw a(ex5);
                                                    }
                                                }
                                                value2 = Character.toLowerCase((char)value2);
                                                try {
                                                    final int n10 = vulcan_t;
                                                    if (n < 0L) {
                                                        break Label_0305;
                                                    }
                                                    if (n10 != 0) {
                                                        break Label_0258;
                                                    }
                                                    n5 = (n4 = (Character.isLowerCase((char)value2) ? 1 : 0));
                                                }
                                                catch (final IllegalStateException ex6) {
                                                    throw a(ex6);
                                                }
                                            }
                                            try {
                                                if (n9 == 0) {
                                                    break Label_0244;
                                                }
                                                if (n4 != 0) {
                                                    break Label_0244;
                                                }
                                                break Label_0258;
                                            }
                                            catch (final IllegalStateException ex7) {
                                                throw a(ex7);
                                            }
                                        }
                                        try {
                                            if (n4 == 0) {
                                                break Label_0258;
                                            }
                                            n5 = Character.toUpperCase((char)value2);
                                        }
                                        catch (final IllegalStateException ex8) {
                                            throw a(ex8);
                                        }
                                    }
                                    value2 = n5;
                                }
                                vulcan__R.Vulcan_X(new Object[] { new Integer(value2), new Long(value) });
                                ++n2;
                            }
                            if (n8 != 0) {
                                continue Label_0299_Outer;
                            }
                        }
                        final Vulcan__R vulcan__R2 = vulcan__R;
                        if (n >= 0L) {
                            vulcan__R2.toString();
                            break;
                        }
                        continue;
                    }
                }
                return s5;
            }
        }
        return s4;
    }
    
    public static String Vulcan_fL(final Object[] array) {
        return Vulcan_s.Vulcan_N(new Object[] { new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x4D5B207BC88FL), array[1] });
    }
    
    public static int Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore_1       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          22848944527608
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          7
        //    47: lload           5
        //    49: aload           4
        //    51: iconst_2       
        //    52: anewarray       Ljava/lang/Object;
        //    55: dup_x1         
        //    56: swap           
        //    57: iconst_1       
        //    58: swap           
        //    59: aastore        
        //    60: dup_x2         
        //    61: dup_x2         
        //    62: pop            
        //    63: new             Ljava/lang/Long;
        //    66: dup_x2         
        //    67: dup_x2         
        //    68: pop            
        //    69: invokespecial   java/lang/Long.<init>:(J)V
        //    72: iconst_0       
        //    73: swap           
        //    74: aastore        
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    78: iload           7
        //    80: ifne            146
        //    83: ifne            145
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: lload           5
        //    95: aload_1        
        //    96: iconst_2       
        //    97: anewarray       Ljava/lang/Object;
        //   100: dup_x1         
        //   101: swap           
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: new             Ljava/lang/Long;
        //   111: dup_x2         
        //   112: dup_x2         
        //   113: pop            
        //   114: invokespecial   java/lang/Long.<init>:(J)V
        //   117: iconst_0       
        //   118: swap           
        //   119: aastore        
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   123: iload           7
        //   125: ifne            148
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: ifeq            147
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: iconst_0       
        //   146: ireturn        
        //   147: iconst_0       
        //   148: istore          8
        //   150: iconst_0       
        //   151: istore          9
        //   153: aload           4
        //   155: aload_1        
        //   156: iload           9
        //   158: invokevirtual   java/lang/String.indexOf:(Ljava/lang/String;I)I
        //   161: dup            
        //   162: istore          9
        //   164: iconst_m1      
        //   165: if_icmpeq       196
        //   168: iinc            8, 1
        //   171: iload           9
        //   173: aload_1        
        //   174: invokevirtual   java/lang/String.length:()I
        //   177: iadd           
        //   178: lload_2        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            193
        //   184: iload           7
        //   186: ifne            204
        //   189: istore          9
        //   191: iload           7
        //   193: ifeq            153
        //   196: lload_2        
        //   197: lconst_0       
        //   198: lcmp           
        //   199: ifle            171
        //   202: iload           8
        //   204: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     86     89     93     Ljava/lang/IllegalStateException;
        //  83     128    131    135    Ljava/lang/IllegalStateException;
        //  93     138    141    145    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_x(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       120
        //    68: aload_3        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isLetter:(C)Z
        //    77: iload           4
        //    79: lload_1        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: ifle            90
        //    85: ifeq            127
        //    88: iload           4
        //    90: ifeq            111
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifne            112
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: ireturn        
        //   112: iinc            6, 1
        //   115: iload           4
        //   117: ifne            61
        //   120: lload_1        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            68
        //   126: iconst_1       
        //   127: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     93     96     100    Ljava/lang/IllegalStateException;
        //  88     103    106    110    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_I(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       175
        //    68: aload_3        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isLetter:(C)Z
        //    77: iload           4
        //    79: lload_1        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: ifle            90
        //    85: ifne            182
        //    88: iload           4
        //    90: lload_1        
        //    91: lconst_0       
        //    92: lcmp           
        //    93: iflt            137
        //    96: ifne            135
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: lload_1        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: iflt            172
        //   112: ifne            167
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_3        
        //   123: iload           6
        //   125: invokevirtual   java/lang/String.charAt:(I)C
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iload           4
        //   137: lload_1        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: ifle            148
        //   143: ifne            166
        //   146: bipush          32
        //   148: if_icmpeq       167
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: iconst_0       
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: ireturn        
        //   167: iinc            6, 1
        //   170: iload           4
        //   172: ifeq            61
        //   175: lload_1        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: ifle            68
        //   181: iconst_1       
        //   182: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     99     102    106    Ljava/lang/IllegalStateException;
        //  88     115    118    122    Ljava/lang/IllegalStateException;
        //  106    128    131    135    Ljava/lang/IllegalStateException;
        //  135    151    154    158    Ljava/lang/IllegalStateException;
        //  146    159    162    166    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_n(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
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
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_1        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       120
        //    68: aload_1        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isLetterOrDigit:(C)Z
        //    77: iload           4
        //    79: lload_2        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: ifle            90
        //    85: ifne            127
        //    88: iload           4
        //    90: ifne            111
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifne            112
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: ireturn        
        //   112: iinc            6, 1
        //   115: iload           4
        //   117: ifeq            61
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            68
        //   126: iconst_1       
        //   127: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     93     96     100    Ljava/lang/IllegalStateException;
        //  88     103    106    110    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_B(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       175
        //    68: aload_3        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isLetterOrDigit:(C)Z
        //    77: iload           4
        //    79: lload_1        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: iflt            90
        //    85: ifne            182
        //    88: iload           4
        //    90: lload_1        
        //    91: lconst_0       
        //    92: lcmp           
        //    93: ifle            137
        //    96: ifne            135
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: lload_1        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: ifle            172
        //   112: ifne            167
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_3        
        //   123: iload           6
        //   125: invokevirtual   java/lang/String.charAt:(I)C
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iload           4
        //   137: lload_1        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: iflt            148
        //   143: ifne            166
        //   146: bipush          32
        //   148: if_icmpeq       167
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: iconst_0       
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: ireturn        
        //   167: iinc            6, 1
        //   170: iload           4
        //   172: ifeq            61
        //   175: lload_1        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            68
        //   181: iconst_1       
        //   182: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     99     102    106    Ljava/lang/IllegalStateException;
        //  88     115    118    122    Ljava/lang/IllegalStateException;
        //  106    128    131    135    Ljava/lang/IllegalStateException;
        //  135    151    154    158    Ljava/lang/IllegalStateException;
        //  146    159    162    166    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_h(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          51711709165329
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: istore          6
        //    39: aload_1        
        //    40: iload           6
        //    42: ifeq            62
        //    45: ifnonnull       61
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_1        
        //    62: invokevirtual   java/lang/String.length:()I
        //    65: istore          7
        //    67: iconst_0       
        //    68: istore          8
        //    70: iload           8
        //    72: iload           7
        //    74: if_icmpge       165
        //    77: aload_1        
        //    78: iload           8
        //    80: invokevirtual   java/lang/String.charAt:(I)C
        //    83: lload           4
        //    85: dup2_x1        
        //    86: pop2           
        //    87: iconst_2       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x1         
        //    92: swap           
        //    93: new             Ljava/lang/Integer;
        //    96: dup_x1         
        //    97: swap           
        //    98: invokespecial   java/lang/Integer.<init>:(I)V
        //   101: iconst_1       
        //   102: swap           
        //   103: aastore        
        //   104: dup_x2         
        //   105: dup_x2         
        //   106: pop            
        //   107: new             Ljava/lang/Long;
        //   110: dup_x2         
        //   111: dup_x2         
        //   112: pop            
        //   113: invokespecial   java/lang/Long.<init>:(J)V
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan_QE.Vulcan_g:([Ljava/lang/Object;)Z
        //   122: iload           6
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            135
        //   130: ifeq            172
        //   133: iload           6
        //   135: ifeq            156
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifne            157
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: iconst_0       
        //   156: ireturn        
        //   157: iinc            8, 1
        //   160: iload           6
        //   162: ifne            70
        //   165: lload_2        
        //   166: lconst_0       
        //   167: lcmp           
        //   168: ifle            77
        //   171: iconst_1       
        //   172: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     48     51     55     Ljava/lang/IllegalStateException;
        //  45     57     57     61     Ljava/lang/IllegalStateException;
        //  77     138    141    145    Ljava/lang/IllegalStateException;
        //  133    148    151    155    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
    
    public static boolean Vulcan_H(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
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
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_1        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       120
        //    68: aload_1        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isDigit:(C)Z
        //    77: iload           4
        //    79: lload_2        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: iflt            90
        //    85: ifne            127
        //    88: iload           4
        //    90: ifne            111
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifne            112
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: ireturn        
        //   112: iinc            6, 1
        //   115: iload           4
        //   117: ifeq            61
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: ifle            68
        //   126: iconst_1       
        //   127: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     93     96     100    Ljava/lang/IllegalStateException;
        //  88     103    106    110    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_c(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifne            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       175
        //    68: aload_3        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isDigit:(C)Z
        //    77: iload           4
        //    79: lload_1        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: iflt            90
        //    85: ifne            182
        //    88: iload           4
        //    90: lload_1        
        //    91: lconst_0       
        //    92: lcmp           
        //    93: iflt            137
        //    96: ifne            135
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: lload_1        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: ifle            172
        //   112: ifne            167
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_3        
        //   123: iload           6
        //   125: invokevirtual   java/lang/String.charAt:(I)C
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iload           4
        //   137: lload_1        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: ifle            148
        //   143: ifne            166
        //   146: bipush          32
        //   148: if_icmpeq       167
        //   151: goto            158
        //   154: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: iconst_0       
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: ireturn        
        //   167: iinc            6, 1
        //   170: iload           4
        //   172: ifeq            61
        //   175: lload_1        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            68
        //   181: iconst_1       
        //   182: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     99     102    106    Ljava/lang/IllegalStateException;
        //  88     115    118    122    Ljava/lang/IllegalStateException;
        //  106    128    131    135    Ljava/lang/IllegalStateException;
        //  135    151    154    158    Ljava/lang/IllegalStateException;
        //  146    159    162    166    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_U(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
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
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_0       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_1        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iconst_0       
        //    59: istore          6
        //    61: iload           6
        //    63: iload           5
        //    65: if_icmpge       120
        //    68: aload_1        
        //    69: iload           6
        //    71: invokevirtual   java/lang/String.charAt:(I)C
        //    74: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //    77: iload           4
        //    79: lload_2        
        //    80: lconst_0       
        //    81: lcmp           
        //    82: ifle            90
        //    85: ifne            127
        //    88: iload           4
        //    90: ifne            111
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifne            112
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: ireturn        
        //   112: iinc            6, 1
        //   115: iload           4
        //   117: ifeq            61
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            68
        //   126: iconst_1       
        //   127: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  36     48     48     52     Ljava/lang/IllegalStateException;
        //  68     93     96     100    Ljava/lang/IllegalStateException;
        //  88     103    106    110    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static boolean Vulcan_s(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          72583250952749
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: istore          6
        //    39: aload_1        
        //    40: iload           6
        //    42: ifeq            56
        //    45: ifnull          102
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_1        
        //    56: lload           4
        //    58: dup2_x1        
        //    59: pop2           
        //    60: iconst_2       
        //    61: anewarray       Ljava/lang/Object;
        //    64: dup_x1         
        //    65: swap           
        //    66: iconst_1       
        //    67: swap           
        //    68: aastore        
        //    69: dup_x2         
        //    70: dup_x2         
        //    71: pop            
        //    72: new             Ljava/lang/Long;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokespecial   java/lang/Long.<init>:(J)V
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    87: iload           6
        //    89: ifeq            112
        //    92: ifeq            108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: iconst_0       
        //   103: ireturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_1        
        //   109: invokevirtual   java/lang/String.length:()I
        //   112: istore          7
        //   114: iconst_0       
        //   115: istore          8
        //   117: iload           8
        //   119: iload           7
        //   121: if_icmpge       176
        //   124: aload_1        
        //   125: iload           8
        //   127: invokevirtual   java/lang/String.charAt:(I)C
        //   130: invokestatic    java/lang/Character.isLowerCase:(C)Z
        //   133: iload           6
        //   135: lload_2        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: iflt            146
        //   141: ifeq            183
        //   144: iload           6
        //   146: ifeq            167
        //   149: goto            156
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: ifne            168
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: iconst_0       
        //   167: ireturn        
        //   168: iinc            8, 1
        //   171: iload           6
        //   173: ifne            117
        //   176: lload_2        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: ifle            124
        //   182: iconst_1       
        //   183: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     48     51     55     Ljava/lang/IllegalStateException;
        //  56     95     98     102    Ljava/lang/IllegalStateException;
        //  92     104    104    108    Ljava/lang/IllegalStateException;
        //  124    149    152    156    Ljava/lang/IllegalStateException;
        //  144    159    162    166    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0146:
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
    
    public static boolean Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          127402834097722
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: istore          6
        //    39: aload_1        
        //    40: iload           6
        //    42: ifeq            56
        //    45: ifnull          102
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_1        
        //    56: lload           4
        //    58: dup2_x1        
        //    59: pop2           
        //    60: iconst_2       
        //    61: anewarray       Ljava/lang/Object;
        //    64: dup_x1         
        //    65: swap           
        //    66: iconst_1       
        //    67: swap           
        //    68: aastore        
        //    69: dup_x2         
        //    70: dup_x2         
        //    71: pop            
        //    72: new             Ljava/lang/Long;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokespecial   java/lang/Long.<init>:(J)V
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    87: iload           6
        //    89: ifeq            112
        //    92: ifeq            108
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: iconst_0       
        //   103: ireturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload_1        
        //   109: invokevirtual   java/lang/String.length:()I
        //   112: istore          7
        //   114: iconst_0       
        //   115: istore          8
        //   117: iload           8
        //   119: iload           7
        //   121: if_icmpge       176
        //   124: aload_1        
        //   125: iload           8
        //   127: invokevirtual   java/lang/String.charAt:(I)C
        //   130: invokestatic    java/lang/Character.isUpperCase:(C)Z
        //   133: iload           6
        //   135: lload_2        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: ifle            146
        //   141: ifeq            183
        //   144: iload           6
        //   146: ifeq            167
        //   149: goto            156
        //   152: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: ifne            168
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: iconst_0       
        //   167: ireturn        
        //   168: iinc            8, 1
        //   171: iload           6
        //   173: ifne            117
        //   176: lload_2        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: iflt            124
        //   182: iconst_1       
        //   183: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     48     51     55     Ljava/lang/IllegalStateException;
        //  56     95     98     102    Ljava/lang/IllegalStateException;
        //  92     104    104    108    Ljava/lang/IllegalStateException;
        //  124    149    152    156    Ljava/lang/IllegalStateException;
        //  144    159    162    166    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0146:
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
    
    public static String Vulcan_g(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String s2 = null;
        Label_0051: {
            try {
                s2 = s;
                if (!vulcan_t) {
                    return s2;
                }
                if (s2 != null) {
                    break Label_0051;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return s2;
        }
        return s2;
    }
    
    public static String Vulcan_q(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String s3 = null;
        Label_0057: {
            try {
                s3 = s;
                if (vulcan_P) {
                    return s3;
                }
                if (s3 != null) {
                    break Label_0057;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return s3;
        }
        return s3;
    }
    
    public static String Vulcan_kt(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eo.a ^ longValue ^ 0x551FDF2166BDL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        String s4 = null;
        Label_0091: {
            String s3;
            try {
                s3 = (s4 = s);
                if (!vulcan_t) {
                    return s4;
                }
                final long n2 = n;
                final int n3 = 2;
                final Object[] array2 = new Object[n3];
                final Long n4 = new Long(n2);
                final int n5 = 1;
                array2[n5] = n4;
                final int n6 = 0;
                array2[n6] = s3;
                final boolean b = Vulcan_N(array2);
                if (b) {
                    break Label_0091;
                }
                return s;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final long n2 = n;
                final int n3 = 2;
                final Object[] array2 = new Object[n3];
                final Long n4 = new Long(n2);
                final int n5 = 1;
                array2[n5] = n4;
                final int n6 = 0;
                array2[n6] = s3;
                final boolean b = Vulcan_N(array2);
                if (!b) {
                    return s;
                }
                s4 = s2;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s4;
        s4 = s;
        return s4;
    }
    
    public static String Vulcan_b(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2] ^ 0x28A1FF8BB5D6L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String s4 = null;
        Label_0094: {
            String s3;
            try {
                s3 = (s4 = s);
                if (vulcan_P) {
                    return s4;
                }
                final long n2 = n;
                final int n3 = 2;
                final Object[] array2 = new Object[n3];
                final int n4 = 1;
                array2[n4] = s3;
                final Long n5 = new Long(n2);
                final int n6 = 0;
                array2[n6] = n5;
                final boolean b = Vulcan_a(array2);
                if (b) {
                    break Label_0094;
                }
                return s;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final long n2 = n;
                final int n3 = 2;
                final Object[] array2 = new Object[n3];
                final int n4 = 1;
                array2[n4] = s3;
                final Long n5 = new Long(n2);
                final int n6 = 0;
                array2[n6] = n5;
                final boolean b = Vulcan_a(array2);
                if (!b) {
                    return s;
                }
                s4 = s2;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return s4;
        s4 = s;
        return s4;
    }
    
    public static String Vulcan_E(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_eo.a ^ (long)array[1] ^ 0x3597167A9CABL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0055: {
            String s2;
            try {
                final String string;
                s2 = (string = s);
                if (vulcan_P) {
                    return string;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return new Vulcan__R(s).Vulcan_o(new Object[] { new Long(n) }).toString();
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return new Vulcan__R(s).Vulcan_o(new Object[] { new Long(n) }).toString();
    }
    
    public static String Vulcan_o(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x43F5C5173417L;
        final long value2 = n ^ 0x77E91D35D257L;
        final long value3 = n ^ 0x101731AE1491L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String s3 = null;
        Label_0086: {
            Label_0079: {
                String s2;
                try {
                    s2 = (s3 = s);
                    if (vulcan_P) {
                        break Label_0086;
                    }
                    if (s2 == null) {
                        break Label_0079;
                    }
                    break Label_0079;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        return null;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            s3 = s;
        }
        final String[] vulcan_e = Vulcan_e(new Object[] { s3, new Integer(intValue), new Long(value2) });
        Vulcan_B.Vulcan_d(new Object[] { new Long(value), vulcan_e });
        return Vulcan_Xj(new Object[] { new Long(value3), vulcan_e, new Integer(intValue) });
    }
    
    public static String Vulcan_r(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final long n2 = n ^ 0x1B792217B18CL;
        final long value = n ^ 0x2A2693281E0CL;
        final long value2 = n ^ 0x79C467913E8AL;
        final long value3 = n ^ 0x1A2A824705D1L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String s4 = null;
        Label_0093: {
            Label_0085: {
                String s3;
                try {
                    s3 = (s4 = s);
                    if (vulcan_P) {
                        break Label_0093;
                    }
                    if (s3 == null) {
                        break Label_0085;
                    }
                    break Label_0085;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (s3 == null) {
                        return null;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            s4 = s;
        }
        final String[] vulcan_V = Vulcan_V(new Object[] { s4, new Long(value3), s2 });
        Label_0177: {
            String s5;
            try {
                Vulcan_B.Vulcan_d(new Object[] { new Long(value), vulcan_V });
                final String vulcan_T;
                s5 = (vulcan_T = s2);
                if (vulcan_P) {
                    return vulcan_T;
                }
                if (s5 == null) {
                    break Label_0177;
                }
                return Vulcan_T(new Object[] { vulcan_V, new Long(n2), s2 });
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
            try {
                if (s5 == null) {
                    return Vulcan_Xj(new Object[] { new Long(value2), vulcan_V, new Integer(32) });
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        return Vulcan_T(new Object[] { vulcan_V, new Long(n2), s2 });
    }
    
    public static String Vulcan_X(final Object[] array) {
        return Vulcan_aO(new Object[] { array[1], new Integer(0), new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x9D084EC6A3AL), new Integer((int)array[2]) });
    }
    
    public static String Vulcan_aO(final Object[] array) {
        final String s = (String)array[0];
        int beginIndex = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue = (int)array[3];
        final long n = Vulcan_eo.a ^ longValue;
        final long value = n ^ 0x9D084EC6A3AL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        Label_0329: {
            Label_0303: {
                int n7 = 0;
                int n13 = 0;
                Label_0281: {
                    Label_0244: {
                        int n6 = 0;
                        int n12 = 0;
                        Label_0222: {
                            Label_0220: {
                                Label_0189: {
                                    Label_0180: {
                                        Label_0153: {
                                            Label_0148: {
                                                int n3 = 0;
                                                int n9 = 0;
                                                Label_0120: {
                                                    boolean b = false;
                                                    Label_0097: {
                                                        int n2;
                                                        int n8;
                                                        try {
                                                            final int length;
                                                            final int n5;
                                                            final int n4;
                                                            n2 = (n3 = (n4 = (n5 = (n6 = (n7 = (length = intValue))))));
                                                            final int n14;
                                                            final int n11;
                                                            final int n10;
                                                            n8 = (n9 = (n10 = (n11 = (n12 = (n13 = (n14 = 4))))));
                                                            final boolean b5;
                                                            final boolean b4;
                                                            final boolean b3;
                                                            final boolean b2;
                                                            b = (b2 = (b3 = (b4 = (b5 = vulcan_P))));
                                                            if (n < 0L) {
                                                                break Label_0120;
                                                            }
                                                            if (b) {
                                                                break Label_0120;
                                                            }
                                                            if (n2 < n8) {
                                                                break Label_0097;
                                                            }
                                                            break Label_0097;
                                                        }
                                                        catch (final IllegalStateException ex2) {
                                                            throw a(ex2);
                                                        }
                                                        try {
                                                            if (n2 < n8) {
                                                                throw new IllegalArgumentException(Vulcan_eo.b[7]);
                                                            }
                                                        }
                                                        catch (final IllegalStateException ex3) {
                                                            throw a(ex3);
                                                        }
                                                    }
                                                    int length;
                                                    int n5;
                                                    int n4 = n3 = (n5 = (n6 = (n7 = (length = s.length()))));
                                                    int n14;
                                                    int n11;
                                                    int n10 = n9 = (n11 = (n12 = (n13 = (n14 = intValue))));
                                                    try {
                                                        final boolean b5;
                                                        final boolean b4;
                                                        final boolean b2;
                                                        final boolean b3 = b2 = (b4 = (b5 = vulcan_P));
                                                        if (n <= 0L) {
                                                            break Label_0153;
                                                        }
                                                        if (b) {
                                                            break Label_0153;
                                                        }
                                                        if (n3 <= n9) {
                                                            return s;
                                                        }
                                                        break Label_0148;
                                                    }
                                                    catch (final IllegalStateException ex4) {
                                                        throw a(ex4);
                                                    }
                                                }
                                                try {
                                                    if (n3 <= n9) {
                                                        return s;
                                                    }
                                                }
                                                catch (final IllegalStateException ex5) {
                                                    throw a(ex5);
                                                }
                                            }
                                            int length;
                                            int n4;
                                            int n5 = n4 = (n6 = (n7 = (length = beginIndex)));
                                            int n14;
                                            int n10;
                                            int n11 = n10 = (n12 = (n13 = (n14 = s.length())));
                                            try {
                                                final boolean b5;
                                                final boolean b4;
                                                final boolean b2;
                                                final boolean b3 = b2 = (b4 = (b5 = vulcan_P));
                                                if (n < 0L) {
                                                    break Label_0189;
                                                }
                                                if (b2) {
                                                    break Label_0189;
                                                }
                                                if (n4 <= n10) {
                                                    break Label_0180;
                                                }
                                            }
                                            catch (final IllegalStateException ex6) {
                                                throw a(ex6);
                                            }
                                        }
                                        beginIndex = s.length();
                                    }
                                    int length;
                                    int n5;
                                    n6 = (n5 = (n7 = (length = s.length() - beginIndex)));
                                    int n14;
                                    int n11;
                                    n12 = (n11 = (n13 = (n14 = intValue - 3)));
                                    try {
                                        final boolean b5;
                                        final boolean b3;
                                        final boolean b4 = b3 = (b5 = vulcan_P);
                                        if (n < 0L) {
                                            break Label_0222;
                                        }
                                        if (b3) {
                                            break Label_0222;
                                        }
                                        if (n5 >= n11) {
                                            break Label_0220;
                                        }
                                    }
                                    catch (final IllegalStateException ex7) {
                                        throw a(ex7);
                                    }
                                }
                                beginIndex = s.length() - (intValue - 3);
                            }
                            int length;
                            n7 = (n6 = (length = beginIndex));
                            int n14;
                            n13 = (n12 = (n14 = 4));
                            try {
                                final boolean b4;
                                final boolean b5 = b4 = vulcan_P;
                                if (n <= 0L) {
                                    break Label_0281;
                                }
                                if (b4) {
                                    break Label_0281;
                                }
                                if (n6 <= n12) {
                                    break Label_0244;
                                }
                                break Label_0244;
                            }
                            catch (final IllegalStateException ex8) {
                                throw a(ex8);
                            }
                        }
                        try {
                            if (n6 <= n12) {
                                return s.substring(0, intValue - 3) + Vulcan_eo.b[5];
                            }
                        }
                        catch (final IllegalStateException ex9) {
                            throw a(ex9);
                        }
                    }
                    int length = n7 = intValue;
                    int n14 = n13 = 7;
                    try {
                        if (n < 0L) {
                            break Label_0329;
                        }
                        final boolean b5 = vulcan_P;
                        if (b5) {
                            break Label_0329;
                        }
                        if (n7 < n13) {
                            break Label_0303;
                        }
                        break Label_0303;
                    }
                    catch (final IllegalStateException ex10) {
                        throw a(ex10);
                    }
                }
                try {
                    if (n7 < n13) {
                        throw new IllegalArgumentException(Vulcan_eo.b[0]);
                    }
                }
                catch (final IllegalStateException ex11) {
                    throw a(ex11);
                }
            }
            int length = beginIndex + (intValue - 3);
            int n14 = s.length();
            try {
                if (length < n14) {
                    return Vulcan_eo.b[4] + Vulcan_X(new Object[] { new Long(value), s.substring(beginIndex), new Integer(intValue - 3) });
                }
            }
            catch (final IllegalStateException ex12) {
                throw a(ex12);
            }
        }
        return Vulcan_eo.b[4] + s.substring(s.length() - (intValue - 3));
    }
    
    public static String Vulcan_h(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore_1       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          137453746192211
        //    48: lxor           
        //    49: lstore          6
        //    51: dup2           
        //    52: ldc2_w          58828039554340
        //    55: lxor           
        //    56: lstore          8
        //    58: pop2           
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    62: istore          10
        //    64: aload_2        
        //    65: iload           10
        //    67: ifeq            171
        //    70: lload           8
        //    72: dup2_x1        
        //    73: pop2           
        //    74: iconst_2       
        //    75: anewarray       Ljava/lang/Object;
        //    78: dup_x1         
        //    79: swap           
        //    80: iconst_1       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x2         
        //    84: dup_x2         
        //    85: pop            
        //    86: new             Ljava/lang/Long;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokespecial   java/lang/Long.<init>:(J)V
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   101: ifne            170
        //   104: goto            111
        //   107: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: lload           8
        //   113: aload           5
        //   115: iconst_2       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_1       
        //   122: swap           
        //   123: aastore        
        //   124: dup_x2         
        //   125: dup_x2         
        //   126: pop            
        //   127: new             Ljava/lang/Long;
        //   130: dup_x2         
        //   131: dup_x2         
        //   132: pop            
        //   133: invokespecial   java/lang/Long.<init>:(J)V
        //   136: iconst_0       
        //   137: swap           
        //   138: aastore        
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //   142: iload           10
        //   144: lload_3        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: ifle            177
        //   150: ifeq            173
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: ifeq            172
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: aload_2        
        //   171: areturn        
        //   172: iload_1        
        //   173: aload_2        
        //   174: invokevirtual   java/lang/String.length:()I
        //   177: iload           10
        //   179: lload_3        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            215
        //   185: ifeq            213
        //   188: if_icmpge       228
        //   191: goto            198
        //   194: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: iload_1        
        //   199: aload           5
        //   201: invokevirtual   java/lang/String.length:()I
        //   204: iconst_2       
        //   205: iadd           
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: iload           10
        //   215: ifeq            240
        //   218: if_icmpge       234
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_2        
        //   229: areturn        
        //   230: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: iload_1        
        //   235: aload           5
        //   237: invokevirtual   java/lang/String.length:()I
        //   240: isub           
        //   241: istore          11
        //   243: iload           11
        //   245: iconst_2       
        //   246: idiv           
        //   247: iload           11
        //   249: iconst_2       
        //   250: irem           
        //   251: iadd           
        //   252: istore          12
        //   254: aload_2        
        //   255: invokevirtual   java/lang/String.length:()I
        //   258: iload           11
        //   260: iconst_2       
        //   261: idiv           
        //   262: isub           
        //   263: istore          13
        //   265: new             Lac/vulcan/anticheat/Vulcan__R;
        //   268: dup            
        //   269: iload_1        
        //   270: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   273: astore          14
        //   275: aload           14
        //   277: aload_2        
        //   278: iconst_0       
        //   279: iload           12
        //   281: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   284: lload           6
        //   286: dup2_x1        
        //   287: pop2           
        //   288: iconst_2       
        //   289: anewarray       Ljava/lang/Object;
        //   292: dup_x1         
        //   293: swap           
        //   294: iconst_1       
        //   295: swap           
        //   296: aastore        
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: new             Ljava/lang/Long;
        //   303: dup_x2         
        //   304: dup_x2         
        //   305: pop            
        //   306: invokespecial   java/lang/Long.<init>:(J)V
        //   309: iconst_0       
        //   310: swap           
        //   311: aastore        
        //   312: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   315: pop            
        //   316: aload           14
        //   318: lload           6
        //   320: aload           5
        //   322: iconst_2       
        //   323: anewarray       Ljava/lang/Object;
        //   326: dup_x1         
        //   327: swap           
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
        //   346: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   349: pop            
        //   350: aload           14
        //   352: aload_2        
        //   353: iload           13
        //   355: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   358: lload           6
        //   360: dup2_x1        
        //   361: pop2           
        //   362: iconst_2       
        //   363: anewarray       Ljava/lang/Object;
        //   366: dup_x1         
        //   367: swap           
        //   368: iconst_1       
        //   369: swap           
        //   370: aastore        
        //   371: dup_x2         
        //   372: dup_x2         
        //   373: pop            
        //   374: new             Ljava/lang/Long;
        //   377: dup_x2         
        //   378: dup_x2         
        //   379: pop            
        //   380: invokespecial   java/lang/Long.<init>:(J)V
        //   383: iconst_0       
        //   384: swap           
        //   385: aastore        
        //   386: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   389: pop            
        //   390: aload           14
        //   392: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   395: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  64     104    107    111    Ljava/lang/IllegalStateException;
        //  70     153    156    160    Ljava/lang/IllegalStateException;
        //  111    163    166    170    Ljava/lang/IllegalStateException;
        //  173    191    194    198    Ljava/lang/IllegalStateException;
        //  188    206    209    213    Ljava/lang/IllegalStateException;
        //  213    221    224    228    Ljava/lang/IllegalStateException;
        //  218    230    230    234    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0111:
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
    
    public static String Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final long value = Vulcan_eo.a ^ longValue ^ 0x2D085A9ABE54L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        String s5 = null;
        Label_0091: {
            Label_0090: {
                String s4 = null;
                Label_0069: {
                    Label_0068: {
                        String s3;
                        try {
                            s3 = (s4 = (s5 = s));
                            if (vulcan_P) {
                                break Label_0069;
                            }
                            if (s3 == null) {
                                return s2;
                            }
                            break Label_0068;
                        }
                        catch (final IllegalStateException ex) {
                            throw a(ex);
                        }
                        try {
                            if (s3 == null) {
                                return s2;
                            }
                        }
                        catch (final IllegalStateException ex2) {
                            throw a(ex2);
                        }
                    }
                    s5 = (s4 = s2);
                    try {
                        if (vulcan_P) {
                            break Label_0091;
                        }
                        if (s4 == null) {
                            return s;
                        }
                        break Label_0090;
                    }
                    catch (final IllegalStateException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (s4 == null) {
                        return s;
                    }
                }
                catch (final IllegalStateException ex4) {
                    throw a(ex4);
                }
            }
            s5 = s;
        }
        final int vulcan_y = Vulcan_y(new Object[] { new Long(value), s5, s2 });
        try {
            if (vulcan_y == -1) {
                return "";
            }
        }
        catch (final IllegalStateException ex5) {
            throw a(ex5);
        }
        return s2.substring(vulcan_y);
    }
    
    public static int Vulcan_y(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    36: istore          5
        //    38: aload_1        
        //    39: iload           5
        //    41: ifeq            63
        //    44: aload           4
        //    46: if_acmpne       62
        //    49: goto            56
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    55: athrow         
        //    56: iconst_m1      
        //    57: ireturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_1        
        //    63: lload_2        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            86
        //    69: iload           5
        //    71: ifeq            86
        //    74: ifnull          89
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload           4
        //    86: ifnonnull       95
        //    89: iconst_0       
        //    90: ireturn        
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: iconst_0       
        //    96: istore          6
        //    98: iload           6
        //   100: aload_1        
        //   101: invokevirtual   java/lang/String.length:()I
        //   104: if_icmpge       221
        //   107: iload           6
        //   109: aload           4
        //   111: invokevirtual   java/lang/String.length:()I
        //   114: iload           5
        //   116: lload_2        
        //   117: lconst_0       
        //   118: lcmp           
        //   119: ifle            127
        //   122: ifeq            246
        //   125: iload           5
        //   127: ifeq            246
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: lload_2        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: iflt            225
        //   143: if_icmpge       221
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_1        
        //   154: iload           6
        //   156: invokevirtual   java/lang/String.charAt:(I)C
        //   159: lload_2        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: iflt            205
        //   165: aload           4
        //   167: iload           6
        //   169: invokevirtual   java/lang/String.charAt:(I)C
        //   172: if_icmpeq       200
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           5
        //   184: lload_2        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            223
        //   190: ifne            221
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iinc            6, 1
        //   203: iload           5
        //   205: ifne            98
        //   208: lload_2        
        //   209: lconst_0       
        //   210: lcmp           
        //   211: ifle            283
        //   214: goto            221
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: iload           6
        //   223: iload           5
        //   225: lload_2        
        //   226: lconst_0       
        //   227: lcmp           
        //   228: iflt            239
        //   231: ifeq            292
        //   234: aload           4
        //   236: invokevirtual   java/lang/String.length:()I
        //   239: goto            246
        //   242: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: lload_2        
        //   247: lconst_0       
        //   248: lcmp           
        //   249: ifle            259
        //   252: if_icmplt       283
        //   255: iload           6
        //   257: iload           5
        //   259: ifeq            294
        //   262: goto            269
        //   265: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: aload_1        
        //   270: invokevirtual   java/lang/String.length:()I
        //   273: if_icmpge       293
        //   276: goto            283
        //   279: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: iload           6
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: ireturn        
        //   293: iconst_m1      
        //   294: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     49     52     56     Ljava/lang/IllegalStateException;
        //  44     58     58     62     Ljava/lang/IllegalStateException;
        //  63     77     80     84     Ljava/lang/IllegalStateException;
        //  86     91     91     95     Ljava/lang/IllegalStateException;
        //  107    130    133    137    Ljava/lang/IllegalStateException;
        //  125    146    149    153    Ljava/lang/IllegalStateException;
        //  137    175    178    182    Ljava/lang/IllegalStateException;
        //  153    193    196    200    Ljava/lang/IllegalStateException;
        //  182    208    217    221    Ljava/lang/IllegalStateException;
        //  221    239    242    246    Ljava/lang/IllegalStateException;
        //  246    262    265    269    Ljava/lang/IllegalStateException;
        //  255    276    279    283    Ljava/lang/IllegalStateException;
        //  269    285    288    292    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0127:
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
    
    public static int Vulcan_d(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifne            47
        //    36: ifnull          70
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: arraylength    
        //    48: iload           4
        //    50: lload_2        
        //    51: lconst_0       
        //    52: lcmp           
        //    53: ifle            60
        //    56: ifne            77
        //    59: iconst_1       
        //    60: if_icmpgt       76
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: iconst_m1      
        //    71: ireturn        
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: iconst_0       
        //    77: istore          5
        //    79: iconst_1       
        //    80: istore          6
        //    82: aload_1        
        //    83: arraylength    
        //    84: istore          7
        //    86: ldc_w           2147483647
        //    89: istore          8
        //    91: iconst_0       
        //    92: istore          9
        //    94: iconst_0       
        //    95: istore          10
        //    97: iload           10
        //    99: iload           7
        //   101: if_icmpge       191
        //   104: iload           4
        //   106: ifne            268
        //   109: aload_1        
        //   110: iload           10
        //   112: aaload         
        //   113: iload           4
        //   115: ifne            173
        //   118: goto            125
        //   121: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: ifnonnull       152
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iconst_1       
        //   136: istore          5
        //   138: iconst_0       
        //   139: istore          8
        //   141: iload           4
        //   143: lload_2        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: ifle            188
        //   149: ifeq            183
        //   152: iconst_0       
        //   153: istore          6
        //   155: aload_1        
        //   156: iload           10
        //   158: aaload         
        //   159: invokevirtual   java/lang/String.length:()I
        //   162: iload           8
        //   164: invokestatic    java/lang/Math.min:(II)I
        //   167: istore          8
        //   169: aload_1        
        //   170: iload           10
        //   172: aaload         
        //   173: invokevirtual   java/lang/String.length:()I
        //   176: iload           9
        //   178: invokestatic    java/lang/Math.max:(II)I
        //   181: istore          9
        //   183: iinc            10, 1
        //   186: iload           4
        //   188: ifeq            97
        //   191: iload           6
        //   193: iload           4
        //   195: lload_2        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            178
        //   201: ifne            269
        //   204: ifne            268
        //   207: goto            214
        //   210: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: iload           9
        //   216: iload           4
        //   218: ifne            272
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: ifne            270
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: iload           5
        //   240: iload           4
        //   242: lload_2        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: ifle            274
        //   248: ifne            272
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: ifne            270
        //   261: goto            268
        //   264: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iconst_m1      
        //   269: ireturn        
        //   270: iload           8
        //   272: iload           4
        //   274: ifne            297
        //   277: ifne            293
        //   280: goto            287
        //   283: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: iconst_0       
        //   288: ireturn        
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: iconst_m1      
        //   294: istore          10
        //   296: iconst_0       
        //   297: istore          11
        //   299: iload           11
        //   301: iload           8
        //   303: if_icmpge       462
        //   306: aload_1        
        //   307: iconst_0       
        //   308: aaload         
        //   309: iload           11
        //   311: invokevirtual   java/lang/String.charAt:(I)C
        //   314: istore          12
        //   316: iconst_1       
        //   317: iload           4
        //   319: lload_2        
        //   320: lconst_0       
        //   321: lcmp           
        //   322: iflt            466
        //   325: ifne            464
        //   328: istore          13
        //   330: iload           13
        //   332: iload           7
        //   334: if_icmpge       423
        //   337: aload_1        
        //   338: iload           13
        //   340: aaload         
        //   341: iload           11
        //   343: invokevirtual   java/lang/String.charAt:(I)C
        //   346: lload_2        
        //   347: lconst_0       
        //   348: lcmp           
        //   349: ifle            393
        //   352: iload           4
        //   354: ifne            389
        //   357: iload           12
        //   359: lload_2        
        //   360: lconst_0       
        //   361: lcmp           
        //   362: iflt            426
        //   365: iload           4
        //   367: ifne            426
        //   370: goto            377
        //   373: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: if_icmpeq       402
        //   380: goto            387
        //   383: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: iload           11
        //   389: istore          10
        //   391: iload           4
        //   393: lload_2        
        //   394: lconst_0       
        //   395: lcmp           
        //   396: iflt            425
        //   399: ifeq            423
        //   402: iinc            13, 1
        //   405: iload           4
        //   407: ifeq            330
        //   410: lload_2        
        //   411: lconst_0       
        //   412: lcmp           
        //   413: ifle            337
        //   416: goto            423
        //   419: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: iload           10
        //   425: iconst_m1      
        //   426: if_icmpeq       441
        //   429: iload           4
        //   431: ifeq            462
        //   434: goto            441
        //   437: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: iinc            11, 1
        //   444: iload           4
        //   446: ifeq            299
        //   449: lload_2        
        //   450: lconst_0       
        //   451: lcmp           
        //   452: iflt            316
        //   455: goto            462
        //   458: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   461: athrow         
        //   462: iload           10
        //   464: iload           4
        //   466: lload_2        
        //   467: lconst_0       
        //   468: lcmp           
        //   469: iflt            476
        //   472: ifne            521
        //   475: iconst_m1      
        //   476: if_icmpne       519
        //   479: goto            486
        //   482: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: iload           8
        //   488: iload           4
        //   490: ifne            521
        //   493: goto            500
        //   496: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: iload           9
        //   502: if_icmpeq       519
        //   505: goto            512
        //   508: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   511: athrow         
        //   512: iload           8
        //   514: ireturn        
        //   515: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: iload           10
        //   521: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/IllegalStateException;
        //  47     63     66     70     Ljava/lang/IllegalStateException;
        //  59     72     72     76     Ljava/lang/IllegalStateException;
        //  104    118    121    125    Ljava/lang/IllegalStateException;
        //  109    128    131    135    Ljava/lang/IllegalStateException;
        //  191    207    210    214    Ljava/lang/IllegalStateException;
        //  204    221    224    228    Ljava/lang/IllegalStateException;
        //  214    231    234    238    Ljava/lang/IllegalStateException;
        //  228    251    254    258    Ljava/lang/IllegalStateException;
        //  238    261    264    268    Ljava/lang/IllegalStateException;
        //  272    280    283    287    Ljava/lang/IllegalStateException;
        //  277    289    289    293    Ljava/lang/IllegalStateException;
        //  337    370    373    377    Ljava/lang/IllegalStateException;
        //  357    380    383    387    Ljava/lang/IllegalStateException;
        //  391    410    419    423    Ljava/lang/IllegalStateException;
        //  426    434    437    441    Ljava/lang/IllegalStateException;
        //  429    449    458    462    Ljava/lang/IllegalStateException;
        //  464    479    482    486    Ljava/lang/IllegalStateException;
        //  475    493    496    500    Ljava/lang/IllegalStateException;
        //  486    505    508    512    Ljava/lang/IllegalStateException;
        //  500    515    515    519    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0060:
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
    
    public static String Vulcan_t(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          40704470849887
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    37: istore          6
        //    39: aload_3        
        //    40: iload           6
        //    42: ifne            56
        //    45: ifnull          72
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_3        
        //    56: arraylength    
        //    57: iload           6
        //    59: ifne            109
        //    62: ifne            79
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: ldc             ""
        //    74: areturn        
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: aload_3        
        //    80: lload           4
        //    82: iconst_2       
        //    83: anewarray       Ljava/lang/Object;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: new             Ljava/lang/Long;
        //    92: dup_x2         
        //    93: dup_x2         
        //    94: pop            
        //    95: invokespecial   java/lang/Long.<init>:(J)V
        //    98: iconst_1       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x1         
        //   102: swap           
        //   103: iconst_0       
        //   104: swap           
        //   105: aastore        
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_d:([Ljava/lang/Object;)I
        //   109: istore          7
        //   111: iload           7
        //   113: lload_1        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: ifle            173
        //   119: iload           6
        //   121: ifne            173
        //   124: iconst_m1      
        //   125: if_icmpne       171
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_3        
        //   136: iconst_0       
        //   137: aaload         
        //   138: iload           6
        //   140: ifne            170
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifnonnull       167
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: ldc             ""
        //   162: areturn        
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_3        
        //   168: iconst_0       
        //   169: aaload         
        //   170: areturn        
        //   171: iload           7
        //   173: ifne            183
        //   176: ldc             ""
        //   178: areturn        
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: aload_3        
        //   184: iconst_0       
        //   185: aaload         
        //   186: iconst_0       
        //   187: iload           7
        //   189: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   192: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     48     51     55     Ljava/lang/IllegalStateException;
        //  56     65     68     72     Ljava/lang/IllegalStateException;
        //  62     75     75     79     Ljava/lang/IllegalStateException;
        //  111    128    131    135    Ljava/lang/IllegalStateException;
        //  124    143    146    150    Ljava/lang/IllegalStateException;
        //  135    153    156    160    Ljava/lang/IllegalStateException;
        //  150    163    163    167    Ljava/lang/IllegalStateException;
        //  173    179    179    183    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
        String s = (String)array[0];
        String s2 = (String)array[1];
        final long n = Vulcan_eo.a ^ (long)array[2];
        final int vulcan_t = Vulcan_B.Vulcan_t() ? 1 : 0;
        String s5 = null;
        Label_0090: {
            Label_0071: {
                String s4 = null;
                Label_0056: {
                    try {
                        final String s3 = s4 = (s5 = s);
                        if (vulcan_t == 0) {
                            break Label_0056;
                        }
                        if (s3 == null) {
                            break Label_0071;
                        }
                    }
                    catch (final IllegalStateException ex) {
                        throw a(ex);
                    }
                    s5 = (s4 = s2);
                    try {
                        if (vulcan_t == 0) {
                            break Label_0090;
                        }
                        if (s4 == null) {
                            break Label_0071;
                        }
                        break Label_0071;
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (s4 == null) {
                        throw new IllegalArgumentException(Vulcan_eo.b[1]);
                    }
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
            }
            s5 = s;
        }
        int length = s5.length();
        int n2 = s2.length();
        int n7 = 0;
        Label_0210: {
            int n6 = 0;
            int n10 = 0;
            Label_0209: {
                Label_0206: {
                    Label_0163: {
                        Label_0161: {
                            int n4 = 0;
                            Label_0133: {
                                int n8 = 0;
                                Label_0131: {
                                    int n3;
                                    try {
                                        final int n5;
                                        n3 = (n4 = (n5 = (n6 = (n7 = length))));
                                        final int n9;
                                        n8 = (n9 = (n10 = vulcan_t));
                                        if (n <= 0L) {
                                            break Label_0133;
                                        }
                                        if (n8 == 0) {
                                            break Label_0133;
                                        }
                                        if (n3 == 0) {
                                            return n2;
                                        }
                                        break Label_0131;
                                    }
                                    catch (final IllegalStateException ex4) {
                                        throw a(ex4);
                                    }
                                    try {
                                        if (n3 == 0) {
                                            return n2;
                                        }
                                    }
                                    catch (final IllegalStateException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                int n5 = n4 = (n6 = (n7 = n2));
                                try {
                                    final int n9;
                                    n10 = (n9 = vulcan_t);
                                    if (n <= 0L) {
                                        break Label_0163;
                                    }
                                    if (n8 == 0) {
                                        break Label_0163;
                                    }
                                    if (n4 == 0) {
                                        return length;
                                    }
                                    break Label_0161;
                                }
                                catch (final IllegalStateException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                if (n4 == 0) {
                                    return length;
                                }
                            }
                            catch (final IllegalStateException ex7) {
                                throw a(ex7);
                            }
                        }
                        int n5;
                        n6 = (n5 = (n7 = length));
                        try {
                            if (n <= 0L) {
                                break Label_0210;
                            }
                            final int n9;
                            n10 = (n9 = n2);
                            if (vulcan_t == 0) {
                                break Label_0209;
                            }
                            if (n5 <= n9) {
                                break Label_0206;
                            }
                        }
                        catch (final IllegalStateException ex8) {
                            throw a(ex8);
                        }
                    }
                    final String s6 = s;
                    s = s2;
                    s2 = s6;
                    length = n2;
                    n2 = s2.length();
                }
                n6 = length;
                n10 = 1;
            }
            n7 = n6 + n10;
        }
        int[] array2 = new int[n7];
        int[] array3 = new int[length + 1];
        int n11 = 0;
        int n12 = 0;
    Label_0244_Outer:
        while (true) {
            while (true) {
                Label_0247: {
                    if (n11 > length) {
                        break Label_0247;
                    }
                    array2[n11] = n11;
                    ++n11;
                    if (n12 != 0) {
                        continue Label_0244_Outer;
                    }
                }
                n12 = 1;
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        int n13 = n12;
        int char2 = 0;
    Label_0426:
        while (true) {
            int n14 = n13;
            int n15 = n2;
        Label_0263_Outer:
            while (true) {
                while (true) {
                    Label_0415: {
                        if (n14 > n15) {
                            break Label_0415;
                        }
                        final char char1 = s2.charAt(n13 - 1);
                        array3[0] = n13;
                        char c;
                        char2 = (c = '\u0001');
                        int i = vulcan_t;
                    Label_0282:
                        while (i != 0) {
                            int n16 = c;
                            char c2;
                            while (true) {
                                while (true) {
                                    Label_0389: {
                                        if (n16 > length) {
                                            break Label_0389;
                                        }
                                        int n18 = 0;
                                        Label_0338: {
                                            int n17;
                                            int n20;
                                            try {
                                                c = (char)(n14 = (n17 = (n18 = (char2 = s.charAt(n16 - 1)))));
                                                final int n19 = n15 = (i = (n20 = vulcan_t));
                                                if (n > 0L) {
                                                    if (n19 == 0) {
                                                        break Label_0338;
                                                    }
                                                    i = (n15 = (n20 = char1));
                                                }
                                                if (vulcan_t == 0) {
                                                    continue Label_0263_Outer;
                                                }
                                                if (n <= 0L) {
                                                    continue Label_0282;
                                                }
                                            }
                                            catch (final IllegalStateException ex9) {
                                                throw a(ex9);
                                            }
                                            if (n17 == n20) {
                                                n18 = 0;
                                            }
                                            else {
                                                n18 = 1;
                                            }
                                        }
                                        array3[n16] = Math.min(Math.min(array3[n16 - 1] + 1, array2[n16] + 1), array2[n16 - 1] + n18);
                                        ++n16;
                                        if (vulcan_t != 0) {
                                            continue Label_0263_Outer;
                                        }
                                    }
                                    final int[] array4 = array2;
                                    array2 = array3;
                                    array3 = array4;
                                    ++n13;
                                    int n18;
                                    int n17;
                                    c2 = (char)(n14 = (c = (char)(n17 = (n18 = (char2 = vulcan_t)))));
                                    if (n > 0L) {
                                        break;
                                    }
                                    continue;
                                }
                            }
                            if (c2 == '\0') {
                                break Label_0415;
                            }
                            continue Label_0426;
                        }
                        break Label_0426;
                    }
                    if (n > 0L) {
                        break;
                    }
                    continue;
                }
            }
            char2 = array2[length];
            break;
        }
        return char2;
    }
    
    public static boolean Vulcan_Y(final Object[] array) {
        return Vulcan_E(new Object[] { array[1], array[2], new Boolean(false), new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x78BBAA55ACACL) });
    }
    
    public static boolean Vulcan_G(final Object[] array) {
        return Vulcan_E(new Object[] { array[1], array[2], new Boolean(true), new Long(Vulcan_eo.a ^ (long)array[0] ^ 0x5E6B4796AB47L) });
    }
    
    private static boolean Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Boolean;
        //    22: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    25: istore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_2       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    47: istore          6
        //    49: aload_1        
        //    50: iload           6
        //    52: ifeq            96
        //    55: ifnull          95
        //    58: goto            65
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload           4
        //    67: lload_2        
        //    68: lconst_0       
        //    69: lcmp           
        //    70: ifle            134
        //    73: iload           6
        //    75: ifeq            134
        //    78: goto            85
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: ifnonnull       132
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_1        
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: ifle            119
        //   102: iload           6
        //   104: ifeq            119
        //   107: ifnonnull       130
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: aload           4
        //   119: ifnonnull       130
        //   122: iconst_1       
        //   123: goto            131
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: iconst_0       
        //   131: ireturn        
        //   132: aload           4
        //   134: invokevirtual   java/lang/String.length:()I
        //   137: iload           6
        //   139: lload_2        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: ifle            152
        //   145: ifeq            183
        //   148: aload_1        
        //   149: invokevirtual   java/lang/String.length:()I
        //   152: if_icmple       168
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: iconst_0       
        //   163: ireturn        
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_1        
        //   169: iload           5
        //   171: iconst_0       
        //   172: aload           4
        //   174: iconst_0       
        //   175: aload           4
        //   177: invokevirtual   java/lang/String.length:()I
        //   180: invokevirtual   java/lang/String.regionMatches:(ZILjava/lang/String;II)Z
        //   183: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  49     58     61     65     Ljava/lang/IllegalStateException;
        //  55     78     81     85     Ljava/lang/IllegalStateException;
        //  65     88     91     95     Ljava/lang/IllegalStateException;
        //  96     110    113    117    Ljava/lang/IllegalStateException;
        //  119    126    126    130    Ljava/lang/IllegalStateException;
        //  134    155    158    162    Ljava/lang/IllegalStateException;
        //  148    164    164    168    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_R(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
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
        //    22: checkcast       [Ljava/lang/String;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          15849229159918
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          32836550367682
        //    45: lxor           
        //    46: lstore          7
        //    48: dup2           
        //    49: ldc2_w          88055022877089
        //    52: lxor           
        //    53: lstore          9
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    59: istore          11
        //    61: lload           9
        //    63: aload           4
        //    65: iconst_2       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_1       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x2         
        //    75: dup_x2         
        //    76: pop            
        //    77: new             Ljava/lang/Long;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: invokespecial   java/lang/Long.<init>:(J)V
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    92: iload           11
        //    94: ifne            160
        //    97: ifne            159
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: lload           7
        //   109: aload_3        
        //   110: iconst_2       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x1         
        //   115: swap           
        //   116: iconst_1       
        //   117: swap           
        //   118: aastore        
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: new             Ljava/lang/Long;
        //   125: dup_x2         
        //   126: dup_x2         
        //   127: pop            
        //   128: invokespecial   java/lang/Long.<init>:(J)V
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_m:([Ljava/lang/Object;)Z
        //   137: iload           11
        //   139: ifne            162
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: ifeq            161
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: iconst_0       
        //   160: ireturn        
        //   161: iconst_0       
        //   162: istore          12
        //   164: iload           12
        //   166: aload_3        
        //   167: arraylength    
        //   168: if_icmpge       262
        //   171: aload_3        
        //   172: iload           12
        //   174: aaload         
        //   175: astore          13
        //   177: iload           11
        //   179: lload_1        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            259
        //   185: ifne            257
        //   188: lload           5
        //   190: aload           4
        //   192: aload           13
        //   194: iconst_3       
        //   195: anewarray       Ljava/lang/Object;
        //   198: dup_x1         
        //   199: swap           
        //   200: iconst_2       
        //   201: swap           
        //   202: aastore        
        //   203: dup_x1         
        //   204: swap           
        //   205: iconst_1       
        //   206: swap           
        //   207: aastore        
        //   208: dup_x2         
        //   209: dup_x2         
        //   210: pop            
        //   211: new             Ljava/lang/Long;
        //   214: dup_x2         
        //   215: dup_x2         
        //   216: pop            
        //   217: invokespecial   java/lang/Long.<init>:(J)V
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_Y:([Ljava/lang/Object;)Z
        //   226: iload           11
        //   228: ifne            263
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: ifeq            254
        //   241: goto            248
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: iconst_1       
        //   249: ireturn        
        //   250: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: iinc            12, 1
        //   257: iload           11
        //   259: ifeq            164
        //   262: iconst_0       
        //   263: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  61     100    103    107    Ljava/lang/IllegalStateException;
        //  97     142    145    149    Ljava/lang/IllegalStateException;
        //  107    152    155    159    Ljava/lang/IllegalStateException;
        //  177    231    234    238    Ljava/lang/IllegalStateException;
        //  188    241    244    248    Ljava/lang/IllegalStateException;
        //  238    250    250    254    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_m(final Object[] array) {
        return Vulcan_Q(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x29772A682EECL), array[0], array[2], new Boolean(false) });
    }
    
    public static boolean Vulcan_z(final Object[] array) {
        return Vulcan_Q(new Object[] { new Long(Vulcan_eo.a ^ (long)array[1] ^ 0x6C90409B34B1L), array[0], array[2], new Boolean(true) });
    }
    
    private static boolean Vulcan_Q(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore          5
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    47: istore          6
        //    49: aload           4
        //    51: iload           6
        //    53: ifne            97
        //    56: ifnull          95
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: aload_1        
        //    67: lload_2        
        //    68: lconst_0       
        //    69: lcmp           
        //    70: ifle            133
        //    73: iload           6
        //    75: ifne            133
        //    78: goto            85
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: ifnonnull       132
        //    88: goto            95
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           4
        //    97: lload_2        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: ifle            119
        //   103: iload           6
        //   105: ifne            119
        //   108: ifnonnull       130
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_1        
        //   119: ifnonnull       130
        //   122: iconst_1       
        //   123: goto            131
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: iconst_0       
        //   131: ireturn        
        //   132: aload_1        
        //   133: invokevirtual   java/lang/String.length:()I
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            178
        //   142: aload           4
        //   144: invokevirtual   java/lang/String.length:()I
        //   147: iload           6
        //   149: ifne            177
        //   152: if_icmple       168
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: iconst_0       
        //   163: ireturn        
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload           4
        //   170: invokevirtual   java/lang/String.length:()I
        //   173: aload_1        
        //   174: invokevirtual   java/lang/String.length:()I
        //   177: isub           
        //   178: istore          7
        //   180: aload           4
        //   182: iload           5
        //   184: iload           7
        //   186: aload_1        
        //   187: iconst_0       
        //   188: aload_1        
        //   189: invokevirtual   java/lang/String.length:()I
        //   192: invokevirtual   java/lang/String.regionMatches:(ZILjava/lang/String;II)Z
        //   195: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  49     59     62     66     Ljava/lang/IllegalStateException;
        //  56     78     81     85     Ljava/lang/IllegalStateException;
        //  66     88     91     95     Ljava/lang/IllegalStateException;
        //  97     111    114    118    Ljava/lang/IllegalStateException;
        //  119    126    126    130    Ljava/lang/IllegalStateException;
        //  133    155    158    162    Ljava/lang/IllegalStateException;
        //  152    164    164    168    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0066:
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
    
    public static String Vulcan_f4(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          96611644554708
        //    30: lxor           
        //    31: lstore          4
        //    33: dup2           
        //    34: ldc2_w          71530125573003
        //    37: lxor           
        //    38: lstore          6
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: lload           4
        //    46: aload_3        
        //    47: iconst_2       
        //    48: anewarray       Ljava/lang/Object;
        //    51: dup_x1         
        //    52: swap           
        //    53: iconst_1       
        //    54: swap           
        //    55: aastore        
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: new             Ljava/lang/Long;
        //    62: dup_x2         
        //    63: dup_x2         
        //    64: pop            
        //    65: invokespecial   java/lang/Long.<init>:(J)V
        //    68: iconst_0       
        //    69: swap           
        //    70: aastore        
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/String;
        //    74: astore_3       
        //    75: istore          8
        //    77: aload_3        
        //    78: iload           8
        //    80: ifne            128
        //    83: ifnull          120
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload_3        
        //    94: iload           8
        //    96: ifne            128
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: invokevirtual   java/lang/String.length:()I
        //   109: iconst_2       
        //   110: if_icmpgt       129
        //   113: goto            120
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_3        
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: areturn        
        //   129: new             Lac/vulcan/anticheat/Vulcan__R;
        //   132: dup            
        //   133: aload_3        
        //   134: invokevirtual   java/lang/String.length:()I
        //   137: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   140: astore          9
        //   142: iconst_0       
        //   143: istore          10
        //   145: iload           10
        //   147: aload_3        
        //   148: invokevirtual   java/lang/String.length:()I
        //   151: if_icmpge       366
        //   154: aload_3        
        //   155: iload           8
        //   157: lload_1        
        //   158: lconst_0       
        //   159: lcmp           
        //   160: ifle            168
        //   163: ifne            371
        //   166: iload           10
        //   168: invokevirtual   java/lang/String.charAt:(I)C
        //   171: istore          11
        //   173: iload           11
        //   175: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   178: iload           8
        //   180: lload_1        
        //   181: lconst_0       
        //   182: lcmp           
        //   183: iflt            209
        //   186: ifne            201
        //   189: ifeq            309
        //   192: goto            199
        //   195: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   198: athrow         
        //   199: iload           10
        //   201: lload_1        
        //   202: lconst_0       
        //   203: lcmp           
        //   204: ifle            240
        //   207: iload           8
        //   209: ifne            240
        //   212: ifle            358
        //   215: goto            222
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: aload_3        
        //   223: iload           10
        //   225: iconst_1       
        //   226: isub           
        //   227: invokevirtual   java/lang/String.charAt:(I)C
        //   230: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   233: goto            240
        //   236: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: lload_1        
        //   241: lconst_0       
        //   242: lcmp           
        //   243: iflt            363
        //   246: ifne            358
        //   249: aload           9
        //   251: bipush          32
        //   253: lload           6
        //   255: iconst_2       
        //   256: anewarray       Ljava/lang/Object;
        //   259: dup_x2         
        //   260: dup_x2         
        //   261: pop            
        //   262: new             Ljava/lang/Long;
        //   265: dup_x2         
        //   266: dup_x2         
        //   267: pop            
        //   268: invokespecial   java/lang/Long.<init>:(J)V
        //   271: iconst_1       
        //   272: swap           
        //   273: aastore        
        //   274: dup_x1         
        //   275: swap           
        //   276: new             Ljava/lang/Integer;
        //   279: dup_x1         
        //   280: swap           
        //   281: invokespecial   java/lang/Integer.<init>:(I)V
        //   284: iconst_0       
        //   285: swap           
        //   286: aastore        
        //   287: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   290: pop            
        //   291: iload           8
        //   293: lload_1        
        //   294: lconst_0       
        //   295: lcmp           
        //   296: ifle            363
        //   299: ifeq            358
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: aload           9
        //   311: iload           11
        //   313: lload           6
        //   315: iconst_2       
        //   316: anewarray       Ljava/lang/Object;
        //   319: dup_x2         
        //   320: dup_x2         
        //   321: pop            
        //   322: new             Ljava/lang/Long;
        //   325: dup_x2         
        //   326: dup_x2         
        //   327: pop            
        //   328: invokespecial   java/lang/Long.<init>:(J)V
        //   331: iconst_1       
        //   332: swap           
        //   333: aastore        
        //   334: dup_x1         
        //   335: swap           
        //   336: new             Ljava/lang/Integer;
        //   339: dup_x1         
        //   340: swap           
        //   341: invokespecial   java/lang/Integer.<init>:(I)V
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   350: pop            
        //   351: goto            358
        //   354: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: iinc            10, 1
        //   361: iload           8
        //   363: ifeq            145
        //   366: aload           9
        //   368: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   371: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  77     86     89     93     Ljava/lang/IllegalStateException;
        //  83     99     102    106    Ljava/lang/IllegalStateException;
        //  93     113    116    120    Ljava/lang/IllegalStateException;
        //  106    121    124    128    Ljava/lang/IllegalStateException;
        //  173    192    195    199    Ljava/lang/IllegalStateException;
        //  201    215    218    222    Ljava/lang/IllegalStateException;
        //  212    233    236    240    Ljava/lang/IllegalStateException;
        //  240    302    305    309    Ljava/lang/IllegalStateException;
        //  249    351    354    358    Ljava/lang/IllegalStateException;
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
    
    public static boolean Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/String;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_eo.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          91525293966632
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          34039059899723
        //    44: lxor           
        //    45: lstore          7
        //    47: dup2           
        //    48: ldc2_w          28796514765699
        //    51: lxor           
        //    52: lstore          9
        //    54: pop2           
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    58: istore          11
        //    60: lload           7
        //    62: aload_1        
        //    63: iconst_2       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_1       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: new             Ljava/lang/Long;
        //    78: dup_x2         
        //    79: dup_x2         
        //    80: pop            
        //    81: invokespecial   java/lang/Long.<init>:(J)V
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    90: iload           11
        //    92: ifne            158
        //    95: ifne            157
        //    98: goto            105
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: lload           5
        //   107: aload_2        
        //   108: iconst_2       
        //   109: anewarray       Ljava/lang/Object;
        //   112: dup_x1         
        //   113: swap           
        //   114: iconst_1       
        //   115: swap           
        //   116: aastore        
        //   117: dup_x2         
        //   118: dup_x2         
        //   119: pop            
        //   120: new             Ljava/lang/Long;
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokespecial   java/lang/Long.<init>:(J)V
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_m:([Ljava/lang/Object;)Z
        //   135: iload           11
        //   137: ifne            160
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifeq            159
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: iconst_0       
        //   158: ireturn        
        //   159: iconst_0       
        //   160: istore          12
        //   162: iload           12
        //   164: aload_2        
        //   165: arraylength    
        //   166: if_icmpge       259
        //   169: aload_2        
        //   170: iload           12
        //   172: aaload         
        //   173: astore          13
        //   175: iload           11
        //   177: lload_3        
        //   178: lconst_0       
        //   179: lcmp           
        //   180: ifle            256
        //   183: ifne            254
        //   186: aload_1        
        //   187: lload           9
        //   189: aload           13
        //   191: iconst_3       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_2       
        //   198: swap           
        //   199: aastore        
        //   200: dup_x2         
        //   201: dup_x2         
        //   202: pop            
        //   203: new             Ljava/lang/Long;
        //   206: dup_x2         
        //   207: dup_x2         
        //   208: pop            
        //   209: invokespecial   java/lang/Long.<init>:(J)V
        //   212: iconst_1       
        //   213: swap           
        //   214: aastore        
        //   215: dup_x1         
        //   216: swap           
        //   217: iconst_0       
        //   218: swap           
        //   219: aastore        
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_m:([Ljava/lang/Object;)Z
        //   223: iload           11
        //   225: ifne            260
        //   228: goto            235
        //   231: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: ifeq            251
        //   238: goto            245
        //   241: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: iconst_1       
        //   246: ireturn        
        //   247: invokestatic    ac/vulcan/anticheat/Vulcan_eo.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: iinc            12, 1
        //   254: iload           11
        //   256: ifeq            162
        //   259: iconst_0       
        //   260: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  60     98     101    105    Ljava/lang/IllegalStateException;
        //  95     140    143    147    Ljava/lang/IllegalStateException;
        //  105    150    153    157    Ljava/lang/IllegalStateException;
        //  175    228    231    235    Ljava/lang/IllegalStateException;
        //  186    238    241    245    Ljava/lang/IllegalStateException;
        //  235    247    247    251    Ljava/lang/IllegalStateException;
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
    
    static {
        a = Vulcan_a.a(-8072073285829993L, 2917872852610039039L, null).a(9547178648236L);
        final String[] b2 = new String[11];
        int n = 0;
        final String s;
        final int length = (s = ">1j_,s|S9fT3cg\u001a9p_.h1\u00041`B)&f\u001a,l\u0016.`w\u0000=p\u0016(u1D\u0018 ,v_/abS5qE5&\u007f\u001c,$T$&\u007f\u00064h\u000e'1iS\u0015i]\u001a.a\u0016.`1\u001e09jX.r1\u00039`\u0016 &\u007f\u0016?eB(ptS9iY4heIx\u0003]v*\u0003]v*\u0004S.w\u0016\u001f>1j_,s|S9fT3cg\u001a9p_.h1\u00041`B)&x\u0000x0\u0005SQ\t<I").length();
        int char1 = 43;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 36);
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
                            case 0 -> 87;
                            case 1 -> 124;
                            case 2 -> 32;
                            case 3 -> 18;
                            case 4 -> 101;
                            case 5 -> 34;
                            default -> 53;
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
        final int length3 = (s3 = "0R\u0014uN\u0000\u0001c\u001b\u0013=C\u000bR \u0001G.C^\u0006'A\rRqU\u0003up\u0000\u0002|Z\u00040\u0002\u0004\u0000bZ\u001euN\u0000\u001cwO\u000f&\u0002\u0001\u001d~\u001c\u0013uO\u0004\u0006sS]u").length();
        int char2 = 17;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 71);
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
                            case 0 -> 87;
                            case 1 -> 124;
                            case 2 -> 32;
                            case 3 -> 18;
                            case 4 -> 101;
                            case 5 -> 34;
                            default -> 53;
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
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
