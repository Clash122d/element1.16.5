// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.io.PrintStream;
import java.io.File;

public class Vulcan_u
{
    private static final int Vulcan_O = 3;
    private static final String Vulcan_fn;
    private static final String Vulcan_K;
    private static final String Vulcan_Y;
    private static final String Vulcan_g;
    private static final String Vulcan_fT;
    public static final String Vulcan_ft;
    public static final String Vulcan_Q;
    public static final String Vulcan_y;
    public static final String Vulcan_f0;
    public static final String Vulcan_j;
    public static final String Vulcan_p;
    public static final String Vulcan_w;
    public static final String Vulcan_fE;
    public static final String Vulcan_q;
    public static final String Vulcan_a;
    public static final String Vulcan_k;
    public static final String Vulcan_fa;
    public static final String Vulcan_n;
    public static final String Vulcan_fp;
    public static final String Vulcan_V;
    public static final String Vulcan_f7;
    public static final String Vulcan_G;
    public static final String Vulcan_m;
    public static final String Vulcan_d;
    public static final String Vulcan_A;
    public static final String Vulcan_r;
    public static final String Vulcan_fz;
    public static final String Vulcan_P;
    public static final String Vulcan_C;
    public static final String Vulcan_v;
    public static final String Vulcan_f3;
    public static final String Vulcan_s;
    public static final String Vulcan_f8;
    public static final String Vulcan_R;
    public static final String Vulcan_e;
    public static final String Vulcan_z;
    public static final String Vulcan_o;
    public static final String Vulcan_fV;
    public static final String Vulcan_L;
    public static final String Vulcan_h;
    public static final String Vulcan_T;
    public static final String Vulcan_ff;
    public static final String Vulcan_x;
    public static final String Vulcan_B;
    public static final String Vulcan_l;
    public static final String Vulcan_J;
    public static final String Vulcan_f1;
    public static final String Vulcan_fX;
    public static final float Vulcan_f;
    public static final int Vulcan_f5;
    public static final boolean Vulcan_i;
    public static final boolean Vulcan_D;
    public static final boolean Vulcan_u;
    public static final boolean Vulcan_fB;
    public static final boolean Vulcan_F;
    public static final boolean Vulcan_fo;
    public static final boolean Vulcan_b;
    public static final boolean Vulcan__;
    public static final boolean Vulcan_I;
    public static final boolean Vulcan_H;
    public static final boolean Vulcan_c;
    public static final boolean Vulcan_fG;
    public static final boolean Vulcan_t;
    public static final boolean Vulcan_fk;
    public static final boolean Vulcan_M;
    public static final boolean Vulcan_W;
    public static final boolean Vulcan_fh;
    public static final boolean Vulcan_fM;
    public static final boolean Vulcan_U;
    public static final boolean Vulcan_N;
    public static final boolean Vulcan_X;
    public static final boolean Vulcan_E;
    public static final boolean Vulcan_f6;
    public static final boolean Vulcan_S;
    public static final boolean Vulcan_fx;
    public static final boolean Vulcan_Z;
    private static final long a;
    private static final String[] b;
    
    public static File Vulcan_Q(final Object[] array) {
        return new File(System.getProperty(ac.vulcan.anticheat.Vulcan_u.b[47]));
    }
    
    public static File Vulcan_z(final Object[] array) {
        return new File(System.getProperty(ac.vulcan.anticheat.Vulcan_u.b[10]));
    }
    
    public static float Vulcan_K(final Object[] array) {
        return ac.vulcan.anticheat.Vulcan_u.Vulcan_f;
    }
    
    private static float Vulcan_p(final Object[] array) {
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0];
        return Vulcan_q(new Object[] { new Long(n ^ 0x71D7833D5C21L), Vulcan_v(new Object[] { new Long(n ^ 0x265E0A138D9L), ac.vulcan.anticheat.Vulcan_u.Vulcan_C, new Integer(3) }) });
    }
    
    private static int Vulcan_G(final Object[] array) {
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0];
        return Vulcan_A(new Object[] { Vulcan_v(new Object[] { new Long(n ^ 0x28FC73C0D0F4L), ac.vulcan.anticheat.Vulcan_u.Vulcan_C, new Integer(3) }), new Long(n ^ 0x1662A9130E45L) });
    }
    
    private static boolean Vulcan_N(final Object[] array) {
        return Vulcan_n(new Object[] { ac.vulcan.anticheat.Vulcan_u.Vulcan_fX, new Long(ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1] ^ 0x11F680923EF1L), array[0] });
    }
    
    private static String Vulcan_W(final Object[] array) {
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0];
        if (ac.vulcan.anticheat.Vulcan_u.Vulcan_C != null) {
            int i = 0;
            while (i < ac.vulcan.anticheat.Vulcan_u.Vulcan_C.length()) {
                final char char1 = ac.vulcan.anticheat.Vulcan_u.Vulcan_C.charAt(i);
                Label_0087: {
                    Label_0072: {
                        try {
                            if (n < 0L) {
                                break Label_0087;
                            }
                            if (char1 < '0') {
                                break Label_0072;
                            }
                            final char c = char1;
                            final char c2 = '9';
                            if (c <= c2) {
                                break Label_0072;
                            }
                            break Label_0072;
                        }
                        catch (final SecurityException ex) {
                            throw a(ex);
                        }
                        try {
                            final char c = char1;
                            final char c2 = '9';
                            if (c <= c2) {
                                return ac.vulcan.anticheat.Vulcan_u.Vulcan_C.substring(i);
                            }
                        }
                        catch (final SecurityException ex2) {
                            throw a(ex2);
                        }
                    }
                    ++i;
                }
                if (n < 0L) {
                    break;
                }
            }
        }
        return null;
    }
    
    private static boolean Vulcan_a(final Object[] array) {
        return Vulcan_w(new Object[] { ac.vulcan.anticheat.Vulcan_u.Vulcan_L, ac.vulcan.anticheat.Vulcan_u.Vulcan_h, new Long(ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0] ^ 0x40D74582158L), array[1], array[2] });
    }
    
    private static boolean Vulcan_u(final Object[] array) {
        return Vulcan_V(new Object[] { new Long(ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0] ^ 0x3AA595146053L), ac.vulcan.anticheat.Vulcan_u.Vulcan_L, array[1] });
    }
    
    private static String Vulcan_D(final Object[] array) {
        final String s = (String)array[0];
        try {
            return System.getProperty(s);
        }
        catch (final SecurityException ex) {
            final PrintStream err = System.err;
            final StringBuffer sb = new StringBuffer();
            final String[] b = ac.vulcan.anticheat.Vulcan_u.b;
            err.println(sb.append(b[52]).append(s).append(b[17]).toString());
            return null;
        }
    }
    
    public static File Vulcan_O(final Object[] array) {
        return new File(System.getProperty(ac.vulcan.anticheat.Vulcan_u.b[15]));
    }
    
    public static File Vulcan_F(final Object[] array) {
        return new File(System.getProperty(ac.vulcan.anticheat.Vulcan_u.b[76]));
    }
    
    public static boolean Vulcan_H(final Object[] array) {
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[0];
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        String vulcan_p;
        try {
            vulcan_p = ac.vulcan.anticheat.Vulcan_u.Vulcan_p;
            if (vulcan_P) {
                return vulcan_p.equals(Boolean.TRUE.toString());
            }
            if (vulcan_p == null) {
                return false;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        final String vulcan_p2 = ac.vulcan.anticheat.Vulcan_u.Vulcan_p;
        return vulcan_p.equals(Boolean.TRUE.toString());
        equals = false;
        return equals;
    }
    
    public static boolean Vulcan_c(final Object[] array) {
        final float floatValue = (float)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1];
        try {
            if (ac.vulcan.anticheat.Vulcan_u.Vulcan_f >= floatValue) {
                return true;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static boolean Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ longValue;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        int vulcan_f5 = 0;
        Label_0052: {
            int n2;
            try {
                n2 = (vulcan_f5 = ac.vulcan.anticheat.Vulcan_u.Vulcan_f5);
                if (!vulcan_t) {
                    return vulcan_f5 != 0;
                }
                final int n3 = intValue;
                if (n2 >= n3) {
                    break Label_0052;
                }
                return false;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                final int n3 = intValue;
                if (n2 < n3) {
                    return false;
                }
                vulcan_f5 = 1;
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_f5 != 0;
        vulcan_f5 = 0;
        return vulcan_f5 != 0;
    }
    
    static boolean Vulcan_n(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String prefix = (String)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ longValue;
        try {
            if (s == null) {
                return false;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        return s.startsWith(prefix);
    }
    
    static boolean Vulcan_w(final Object[] p0) {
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
        //    25: dup            
        //    26: iconst_3       
        //    27: aaload         
        //    28: checkcast       Ljava/lang/String;
        //    31: astore          6
        //    33: dup            
        //    34: iconst_4       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/String;
        //    39: astore          5
        //    41: pop            
        //    42: getstatic       ac/vulcan/anticheat/Vulcan_u.a:J
        //    45: lload_3        
        //    46: lxor           
        //    47: lstore_3       
        //    48: aload_2        
        //    49: ifnull          69
        //    52: aload_1        
        //    53: lload_3        
        //    54: lconst_0       
        //    55: lcmp           
        //    56: ifle            76
        //    59: ifnonnull       75
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: iconst_0       
        //    70: ireturn        
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_2        
        //    76: aload           6
        //    78: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //    81: lload_3        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: iflt            96
        //    87: ifeq            114
        //    90: aload_1        
        //    91: aload           5
        //    93: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //    96: ifeq            114
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: iconst_1       
        //   107: goto            115
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   113: athrow         
        //   114: iconst_0       
        //   115: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  48     62     65     69     Ljava/lang/SecurityException;
        //  52     71     71     75     Ljava/lang/SecurityException;
        //  75     99     102    106    Ljava/lang/SecurityException;
        //  90     110    110    114    Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0096:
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
    
    static boolean Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String prefix = (String)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ longValue;
        try {
            if (s == null) {
                return false;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        return s.startsWith(prefix);
    }
    
    static float Vulcan_v(final Object[] array) {
        final String s = (String)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1];
        return Vulcan_q(new Object[] { new Long(n ^ 0x78CF39742817L), Vulcan_v(new Object[] { new Long(n ^ 0xB7D5AE84CEFL), s, new Integer(3) }) });
    }
    
    static int Vulcan_M(final Object[] array) {
        final String s = (String)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1];
        return Vulcan_A(new Object[] { Vulcan_v(new Object[] { new Long(n ^ 0x2D98262B364FL), s, new Integer(3) }), new Long(n ^ 0x1306FCF8E8FEL) });
    }
    
    static int[] Vulcan_D(final Object[] array) {
        return Vulcan_v(new Object[] { new Long(ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1] ^ 0x501D9AB55516L), array[0], new Integer(Integer.MAX_VALUE) });
    }
    
    private static int[] Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ longValue;
        final long value = n ^ 0x3F35D7B7C836L;
        try {
            if (s == null) {
                return ac.vulcan.anticheat.Vulcan_B.Vulcan_u;
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final String[] vulcan_V = Vulcan_eo.Vulcan_V(new Object[] { s, new Long(value), ac.vulcan.anticheat.Vulcan_u.b[9] });
        int[] array2 = new int[Math.min(intValue, vulcan_V.length)];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        final int[] array3;
        Label_0211: {
            do {
                try {
                    if (n3 >= vulcan_V.length) {
                        break;
                    }
                    n4 = n2;
                    n5 = intValue;
                    if (n < 0L || n < 0L) {
                        break Label_0211;
                    }
                    if (n4 >= n5) {
                        break;
                    }
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
                final String s2 = vulcan_V[n3];
                if (n >= 0L) {
                    if (s2.length() > 0) {
                        try {
                            array2[n2] = Integer.parseInt(s2);
                            ++n2;
                        }
                        catch (final Exception ex3) {}
                    }
                    ++n3;
                }
            } while (n > 0L);
            array3 = array2;
            if (n <= 0L) {
                return array3;
            }
            final int length = array3.length;
        }
        if (n4 > n5) {
            final int[] array4 = new int[n2];
            System.arraycopy(array2, 0, array4, 0, n2);
            array2 = array4;
        }
        return array3;
    }
    
    private static float Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] array2 = (int[])array[1];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ longValue;
        Label_0053: {
            try {
                if (array2 == null) {
                    return 0.0f;
                }
                final int[] array3 = array2;
                final int n3;
                final int n2;
                final int length = n2 = (n3 = array3.length);
                final long n4 = n;
                final long n5 = 0L;
                final long n6 = lcmp(n4, n5);
                if (n6 < 0) {
                    break Label_0053;
                }
                if (n2 == 0) {
                    return 0.0f;
                }
                break Label_0053;
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final int[] array3 = array2;
                final int n3;
                final int n2;
                final int length = n2 = (n3 = array3.length);
                final long n4 = n;
                final long n5 = 0L;
                final long n6 = lcmp(n4, n5);
                if (n6 < 0) {
                    break Label_0053;
                }
                if (n2 == 0) {
                    return 0.0f;
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
            try {
                final int length;
                int n3 = length = array2.length;
                if (n > 0L) {
                    if (length != 1) {
                        break Label_0053;
                    }
                    n3 = array2[0];
                }
                return (float)n3;
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
        }
        final StringBuffer sb = new StringBuffer();
        sb.append(array2[0]);
        sb.append('.');
        int i = 1;
        Label_0138: {
            try {
                while (i < array2.length) {
                    final StringBuffer append = sb.append(array2[i]);
                    if (n < 0L) {
                        break Label_0138;
                    }
                    ++i;
                }
            }
            catch (final Exception ex4) {
                throw a(ex4);
            }
            try {
                final StringBuffer append = sb;
                return Float.parseFloat(append.toString());
            }
            catch (final Exception ex5) {
                return 0.0f;
            }
        }
    }
    
    private static int Vulcan_A(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_u.a ^ (long)array[1];
        try {
            if (array2 == null) {
                return 0;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        int n2 = 0;
        final int length = array2.length;
        int n4;
        final int n3 = n4 = length;
        int n6;
        final int n5 = n6 = 1;
        if (n > 0L) {
            if (n3 >= n5) {
                n2 = array2[0] * 100;
            }
            final int n7;
            n4 = (n7 = length);
            final int n8;
            n6 = (n8 = 2);
        }
        if (n > 0L) {
            if (n3 >= n5) {
                n2 += array2[1] * 10;
            }
            final int n9 = n4 = length;
            if (n < 0L) {
                return n9;
            }
            n6 = 3;
        }
        if (n4 >= n6) {
            n2 += array2[2];
        }
        return n2;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          -106991634608569697
        //     6: aconst_null    
        //     7: invokestatic    me/frep/vulcan/spigot/Vulcan_a.a:(JJLjava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_m;
        //    10: ldc2_w          205218018734773
        //    13: invokeinterface me/frep/vulcan/spigot/Vulcan_m.a:(J)J
        //    18: putstatic       ac/vulcan/anticheat/Vulcan_u.a:J
        //    21: getstatic       ac/vulcan/anticheat/Vulcan_u.a:J
        //    24: ldc2_w          11399146496863
        //    27: lxor           
        //    28: lstore          8
        //    30: lload           8
        //    32: dup2           
        //    33: ldc2_w          85192334112837
        //    36: lxor           
        //    37: lstore          10
        //    39: dup2           
        //    40: ldc2_w          14574494138921
        //    43: lxor           
        //    44: lstore          12
        //    46: dup2           
        //    47: ldc2_w          114224414986344
        //    50: lxor           
        //    51: lstore          14
        //    53: dup2           
        //    54: ldc2_w          123651006123147
        //    57: lxor           
        //    58: lstore          16
        //    60: dup2           
        //    61: ldc2_w          37441102215405
        //    64: lxor           
        //    65: lstore          18
        //    67: dup2           
        //    68: ldc2_w          133709283661353
        //    71: lxor           
        //    72: lstore          20
        //    74: pop2           
        //    75: bipush          80
        //    77: anewarray       Ljava/lang/String;
        //    80: astore          5
        //    82: iconst_0       
        //    83: istore_3       
        //    84: ldc_w           "r;d6VQyt'$\u001aw)<!\u001dPzx+#&Z@ki!%.\u001dUoo;#/]\bP))`|p*E\fw)<!\u001dUg3!$&\\\u0003,f}\u0005U\u0018g\u0015k\th;/2\u001dMkp-\bh;/2\u001dGco\u001cw)<!\u001dUg3;:%PJlt++4ZLd3>/.WLx\u00043\u0017g`\u000ew)<!\u001dJe3<'0WJx\u000ew)<!\u001dUg3>/.WLx\u0011w)<!\u001dOc\u007f:+2J\rz|<\"\u0012w)<!\u001d@f|;9nEFxn!%.\u0007J!$$\\Ty\bh;/2\u001dGco\u0014w)<!\u001dB}if-2RSbt+9%]U7:sj4[F*N194VN_i!&3\u0013Sxr8/2GZ*k)&5V\u0003}t$&`WFl|=&4\u0013We=&?,_\r\u000fw)<!\u001dUg3>/2@Jes\u0013w)<!\u001dB}if:2ZM~x: /Q\th;/2\u001dKep-\r{!&%\u001dFd~'.)]D\u001dw)<!\u001dUg3;:%PJlt++4ZLd3>/2@Jes\fh;/2\u001d@eh&>2J\rw)<!\u001dFrif.)AP\u000eq!$%\u001dPom)8!GLx\tJ!$$\\Ty=q\u0003\\\u0001\u0012\u0017w)<!\u001dPzx+#&Z@ki!%.\u001dMkp-\u0019w)<!\u001dPzx+#&Z@ki!%.\u001dUos,%2\fw)<!\u001dUg3&+-V\u0003)f{\u0003)fs\u0003+fz\u000em)>(\u001dPom)8!GLx\u0005N=$\u000f`\nJ!$$\\Ty=\u0006\u001e\u0007N'&!AJy\rh;/2\u001dOks/?!TF\u0003,f{\rw)<!\u001d@ep8#,VQ\u000fw)<!\u001dUos,%2\u001dVxq\u001aw)<!\u001dUg3;:%PJlt++4ZLd3&+-V\fh;/2\u001d@eh&>2J\u0003,fy\u0003P))\u0007r;d.RNo\tw)<!\u001dKep-\u0004R\u001ber\u0012w)<!\u001dFdy'83VG$y!83\"w)<!\u001dV~t$d0AFlnf\u001a2VEoo-$#VPL|+>/AZ\u0011w)<!\u001dB}if\"%RGfx;98^)?'[W*|h\u0019%PVxt<3\u0005K@om<#/]\u0003xx).)]D*i /`@Zyi-'`CQem-84J\u0003-\u0005Q!$5K\u000b|?>nGLeq##4\u000e{!&%\u001dPom)8!GLx\u000ew)<!\u001dJe3<'0WJx\u0003(fz\fw)<!\u001dUoo;#/]\u000fw)<!\u001d@f|;9nCB~u\u000ew)<!\u001dB}if,/]Wy\rh;/2\u001dWcp-0/]F\u0014w)<!\u001dQ\u007fs<#-V\r|x:9)\\M\u0003,f~\u0004T:#8\u0003)fz\u0007J!$$\\Ty\tJ!$$\\Ty=q\u000bh;/2\u001dQoz!%.\u0003,f\u007f\u0003+f{\u0011w)<!\u001dQ\u007fs<#-V\rd|%/\u0007r;d!A@b\u0003,fx\u0003,f|\tw)<!\u001dKep-\th;/2\u001dKep-\u000bw)<!\u001dUos,%2"
        //    87: dup            
        //    88: astore_2       
        //    89: invokevirtual   java/lang/String.length:()I
        //    92: istore          4
        //    94: bipush          10
        //    96: istore_1       
        //    97: iconst_m1      
        //    98: istore_0       
        //    99: bipush          80
        //   101: iinc            0, 1
        //   104: aload_2        
        //   105: iload_0        
        //   106: dup            
        //   107: iload_1        
        //   108: iadd           
        //   109: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   112: jsr             248
        //   115: aload           5
        //   117: swap           
        //   118: iload_3        
        //   119: iinc            3, 1
        //   122: swap           
        //   123: aastore        
        //   124: iload_0        
        //   125: iload_1        
        //   126: iadd           
        //   127: dup            
        //   128: istore_0       
        //   129: iload           4
        //   131: if_icmpge       143
        //   134: aload_2        
        //   135: iload_0        
        //   136: invokevirtual   java/lang/String.charAt:(I)C
        //   139: istore_1       
        //   140: goto            99
        //   143: ldc_w           "1\u007fb\u0005H\u0018\u001d\fr"
        //   146: dup            
        //   147: astore_2       
        //   148: invokevirtual   java/lang/String.length:()I
        //   151: istore          4
        //   153: iconst_3       
        //   154: istore_1       
        //   155: iconst_m1      
        //   156: istore_0       
        //   157: bipush          73
        //   159: iinc            0, 1
        //   162: aload_2        
        //   163: iload_0        
        //   164: dup            
        //   165: iload_1        
        //   166: iadd           
        //   167: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   170: jsr             248
        //   173: aload           5
        //   175: swap           
        //   176: iload_3        
        //   177: iinc            3, 1
        //   180: swap           
        //   181: aastore        
        //   182: iload_0        
        //   183: iload_1        
        //   184: iadd           
        //   185: dup            
        //   186: istore_0       
        //   187: iload           4
        //   189: if_icmpge       201
        //   192: aload_2        
        //   193: iload_0        
        //   194: invokevirtual   java/lang/String.charAt:(I)C
        //   197: istore_1       
        //   198: goto            157
        //   201: aload           5
        //   203: putstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   206: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   209: dup            
        //   210: bipush          76
        //   212: aaload         
        //   213: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_K:Ljava/lang/String;
        //   216: dup            
        //   217: bipush          47
        //   219: aaload         
        //   220: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fT:Ljava/lang/String;
        //   223: dup            
        //   224: bipush          14
        //   226: aaload         
        //   227: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fn:Ljava/lang/String;
        //   230: dup            
        //   231: bipush          10
        //   233: aaload         
        //   234: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_g:Ljava/lang/String;
        //   237: dup            
        //   238: bipush          7
        //   240: aaload         
        //   241: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_Y:Ljava/lang/String;
        //   244: pop            
        //   245: goto            388
        //   248: astore          6
        //   250: invokevirtual   java/lang/String.toCharArray:()[C
        //   253: dup_x1         
        //   254: arraylength    
        //   255: dup_x2         
        //   256: pop            
        //   257: iconst_0       
        //   258: istore          7
        //   260: dup2_x1        
        //   261: pop2           
        //   262: dup_x2         
        //   263: iconst_1       
        //   264: if_icmpgt       364
        //   267: dup2           
        //   268: swap           
        //   269: iload           7
        //   271: dup2_x1        
        //   272: caload         
        //   273: swap           
        //   274: iload           7
        //   276: bipush          7
        //   278: irem           
        //   279: tableswitch {
        //                0: 316
        //                1: 321
        //                2: 326
        //                3: 331
        //                4: 336
        //                5: 341
        //          default: 346
        //        }
        //   316: bipush          77
        //   318: goto            348
        //   321: bipush          24
        //   323: goto            348
        //   326: bipush          26
        //   328: goto            348
        //   331: bipush          16
        //   333: goto            348
        //   336: bipush          99
        //   338: goto            348
        //   341: bipush          115
        //   343: goto            348
        //   346: bipush          90
        //   348: ixor           
        //   349: ixor           
        //   350: i2c            
        //   351: castore        
        //   352: iinc            7, 1
        //   355: dup            
        //   356: ifne            364
        //   359: dup2           
        //   360: dup_x1         
        //   361: goto            271
        //   364: dup2_x1        
        //   365: pop2           
        //   366: dup_x2         
        //   367: iload           7
        //   369: if_icmpgt       267
        //   372: pop            
        //   373: new             Ljava/lang/String;
        //   376: dup_x1         
        //   377: swap           
        //   378: invokespecial   java/lang/String.<init>:([C)V
        //   381: invokevirtual   java/lang/String.intern:()Ljava/lang/String;
        //   384: swap           
        //   385: pop            
        //   386: ret             6
        //   388: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   391: bipush          54
        //   393: aaload         
        //   394: iconst_1       
        //   395: anewarray       Ljava/lang/Object;
        //   398: dup_x1         
        //   399: swap           
        //   400: iconst_0       
        //   401: swap           
        //   402: aastore        
        //   403: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   406: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_ft:Ljava/lang/String;
        //   409: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   412: bipush          21
        //   414: aaload         
        //   415: iconst_1       
        //   416: anewarray       Ljava/lang/Object;
        //   419: dup_x1         
        //   420: swap           
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   427: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_Q:Ljava/lang/String;
        //   430: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   433: bipush          55
        //   435: aaload         
        //   436: iconst_1       
        //   437: anewarray       Ljava/lang/Object;
        //   440: dup_x1         
        //   441: swap           
        //   442: iconst_0       
        //   443: swap           
        //   444: aastore        
        //   445: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   448: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_y:Ljava/lang/String;
        //   451: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   454: bipush          60
        //   456: aaload         
        //   457: iconst_1       
        //   458: anewarray       Ljava/lang/Object;
        //   461: dup_x1         
        //   462: swap           
        //   463: iconst_0       
        //   464: swap           
        //   465: aastore        
        //   466: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   469: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f0:Ljava/lang/String;
        //   472: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   475: bipush          16
        //   477: aaload         
        //   478: iconst_1       
        //   479: anewarray       Ljava/lang/Object;
        //   482: dup_x1         
        //   483: swap           
        //   484: iconst_0       
        //   485: swap           
        //   486: aastore        
        //   487: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   490: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_j:Ljava/lang/String;
        //   493: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   496: bipush          51
        //   498: aaload         
        //   499: iconst_1       
        //   500: anewarray       Ljava/lang/Object;
        //   503: dup_x1         
        //   504: swap           
        //   505: iconst_0       
        //   506: swap           
        //   507: aastore        
        //   508: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   511: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_p:Ljava/lang/String;
        //   514: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   517: bipush          19
        //   519: aaload         
        //   520: iconst_1       
        //   521: anewarray       Ljava/lang/Object;
        //   524: dup_x1         
        //   525: swap           
        //   526: iconst_0       
        //   527: swap           
        //   528: aastore        
        //   529: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   532: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_w:Ljava/lang/String;
        //   535: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   538: bipush          59
        //   540: aaload         
        //   541: iconst_1       
        //   542: anewarray       Ljava/lang/Object;
        //   545: dup_x1         
        //   546: swap           
        //   547: iconst_0       
        //   548: swap           
        //   549: aastore        
        //   550: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   553: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fE:Ljava/lang/String;
        //   556: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   559: bipush          13
        //   561: aaload         
        //   562: iconst_1       
        //   563: anewarray       Ljava/lang/Object;
        //   566: dup_x1         
        //   567: swap           
        //   568: iconst_0       
        //   569: swap           
        //   570: aastore        
        //   571: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   574: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_q:Ljava/lang/String;
        //   577: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   580: bipush          40
        //   582: aaload         
        //   583: iconst_1       
        //   584: anewarray       Ljava/lang/Object;
        //   587: dup_x1         
        //   588: swap           
        //   589: iconst_0       
        //   590: swap           
        //   591: aastore        
        //   592: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   595: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_a:Ljava/lang/String;
        //   598: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   601: bipush          49
        //   603: aaload         
        //   604: iconst_1       
        //   605: anewarray       Ljava/lang/Object;
        //   608: dup_x1         
        //   609: swap           
        //   610: iconst_0       
        //   611: swap           
        //   612: aastore        
        //   613: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   616: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_k:Ljava/lang/String;
        //   619: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   622: bipush          24
        //   624: aaload         
        //   625: iconst_1       
        //   626: anewarray       Ljava/lang/Object;
        //   629: dup_x1         
        //   630: swap           
        //   631: iconst_0       
        //   632: swap           
        //   633: aastore        
        //   634: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   637: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fa:Ljava/lang/String;
        //   640: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   643: bipush          75
        //   645: aaload         
        //   646: iconst_1       
        //   647: anewarray       Ljava/lang/Object;
        //   650: dup_x1         
        //   651: swap           
        //   652: iconst_0       
        //   653: swap           
        //   654: aastore        
        //   655: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   658: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_n:Ljava/lang/String;
        //   661: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   664: bipush          56
        //   666: aaload         
        //   667: iconst_1       
        //   668: anewarray       Ljava/lang/Object;
        //   671: dup_x1         
        //   672: swap           
        //   673: iconst_0       
        //   674: swap           
        //   675: aastore        
        //   676: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   679: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fp:Ljava/lang/String;
        //   682: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   685: bipush          12
        //   687: aaload         
        //   688: iconst_1       
        //   689: anewarray       Ljava/lang/Object;
        //   692: dup_x1         
        //   693: swap           
        //   694: iconst_0       
        //   695: swap           
        //   696: aastore        
        //   697: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   700: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_V:Ljava/lang/String;
        //   703: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   706: bipush          71
        //   708: aaload         
        //   709: iconst_1       
        //   710: anewarray       Ljava/lang/Object;
        //   713: dup_x1         
        //   714: swap           
        //   715: iconst_0       
        //   716: swap           
        //   717: aastore        
        //   718: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   721: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f7:Ljava/lang/String;
        //   724: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   727: bipush          62
        //   729: aaload         
        //   730: iconst_1       
        //   731: anewarray       Ljava/lang/Object;
        //   734: dup_x1         
        //   735: swap           
        //   736: iconst_0       
        //   737: swap           
        //   738: aastore        
        //   739: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   742: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_G:Ljava/lang/String;
        //   745: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   748: bipush          28
        //   750: aaload         
        //   751: iconst_1       
        //   752: anewarray       Ljava/lang/Object;
        //   755: dup_x1         
        //   756: swap           
        //   757: iconst_0       
        //   758: swap           
        //   759: aastore        
        //   760: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   763: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_m:Ljava/lang/String;
        //   766: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   769: bipush          29
        //   771: aaload         
        //   772: iconst_1       
        //   773: anewarray       Ljava/lang/Object;
        //   776: dup_x1         
        //   777: swap           
        //   778: iconst_0       
        //   779: swap           
        //   780: aastore        
        //   781: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   784: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_d:Ljava/lang/String;
        //   787: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   790: iconst_1       
        //   791: aaload         
        //   792: iconst_1       
        //   793: anewarray       Ljava/lang/Object;
        //   796: dup_x1         
        //   797: swap           
        //   798: iconst_0       
        //   799: swap           
        //   800: aastore        
        //   801: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   804: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_A:Ljava/lang/String;
        //   807: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   810: bipush          50
        //   812: aaload         
        //   813: iconst_1       
        //   814: anewarray       Ljava/lang/Object;
        //   817: dup_x1         
        //   818: swap           
        //   819: iconst_0       
        //   820: swap           
        //   821: aastore        
        //   822: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   825: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_r:Ljava/lang/String;
        //   828: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   831: bipush          77
        //   833: aaload         
        //   834: iconst_1       
        //   835: anewarray       Ljava/lang/Object;
        //   838: dup_x1         
        //   839: swap           
        //   840: iconst_0       
        //   841: swap           
        //   842: aastore        
        //   843: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   846: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fz:Ljava/lang/String;
        //   849: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   852: bipush          41
        //   854: aaload         
        //   855: iconst_1       
        //   856: anewarray       Ljava/lang/Object;
        //   859: dup_x1         
        //   860: swap           
        //   861: iconst_0       
        //   862: swap           
        //   863: aastore        
        //   864: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   867: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_P:Ljava/lang/String;
        //   870: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   873: bipush          58
        //   875: aaload         
        //   876: iconst_1       
        //   877: anewarray       Ljava/lang/Object;
        //   880: dup_x1         
        //   881: swap           
        //   882: iconst_0       
        //   883: swap           
        //   884: aastore        
        //   885: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   888: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_C:Ljava/lang/String;
        //   891: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   894: iconst_3       
        //   895: aaload         
        //   896: iconst_1       
        //   897: anewarray       Ljava/lang/Object;
        //   900: dup_x1         
        //   901: swap           
        //   902: iconst_0       
        //   903: swap           
        //   904: aastore        
        //   905: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   908: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_v:Ljava/lang/String;
        //   911: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   914: bipush          30
        //   916: aaload         
        //   917: iconst_1       
        //   918: anewarray       Ljava/lang/Object;
        //   921: dup_x1         
        //   922: swap           
        //   923: iconst_0       
        //   924: swap           
        //   925: aastore        
        //   926: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   929: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f3:Ljava/lang/String;
        //   932: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   935: bipush          42
        //   937: aaload         
        //   938: iconst_1       
        //   939: anewarray       Ljava/lang/Object;
        //   942: dup_x1         
        //   943: swap           
        //   944: iconst_0       
        //   945: swap           
        //   946: aastore        
        //   947: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   950: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_s:Ljava/lang/String;
        //   953: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   956: bipush          8
        //   958: aaload         
        //   959: iconst_1       
        //   960: anewarray       Ljava/lang/Object;
        //   963: dup_x1         
        //   964: swap           
        //   965: iconst_0       
        //   966: swap           
        //   967: aastore        
        //   968: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   971: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f8:Ljava/lang/String;
        //   974: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   977: bipush          22
        //   979: aaload         
        //   980: iconst_1       
        //   981: anewarray       Ljava/lang/Object;
        //   984: dup_x1         
        //   985: swap           
        //   986: iconst_0       
        //   987: swap           
        //   988: aastore        
        //   989: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   992: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_R:Ljava/lang/String;
        //   995: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //   998: bipush          11
        //  1000: aaload         
        //  1001: iconst_1       
        //  1002: anewarray       Ljava/lang/Object;
        //  1005: dup_x1         
        //  1006: swap           
        //  1007: iconst_0       
        //  1008: swap           
        //  1009: aastore        
        //  1010: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1013: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_e:Ljava/lang/String;
        //  1016: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1019: bipush          18
        //  1021: aaload         
        //  1022: iconst_1       
        //  1023: anewarray       Ljava/lang/Object;
        //  1026: dup_x1         
        //  1027: swap           
        //  1028: iconst_0       
        //  1029: swap           
        //  1030: aastore        
        //  1031: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1034: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_z:Ljava/lang/String;
        //  1037: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1040: bipush          25
        //  1042: aaload         
        //  1043: iconst_1       
        //  1044: anewarray       Ljava/lang/Object;
        //  1047: dup_x1         
        //  1048: swap           
        //  1049: iconst_0       
        //  1050: swap           
        //  1051: aastore        
        //  1052: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1055: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_o:Ljava/lang/String;
        //  1058: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1061: bipush          72
        //  1063: aaload         
        //  1064: iconst_1       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x1         
        //  1069: swap           
        //  1070: iconst_0       
        //  1071: swap           
        //  1072: aastore        
        //  1073: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1076: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fV:Ljava/lang/String;
        //  1079: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1082: bipush          46
        //  1084: aaload         
        //  1085: iconst_1       
        //  1086: anewarray       Ljava/lang/Object;
        //  1089: dup_x1         
        //  1090: swap           
        //  1091: iconst_0       
        //  1092: swap           
        //  1093: aastore        
        //  1094: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1097: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_L:Ljava/lang/String;
        //  1100: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1103: iconst_0       
        //  1104: aaload         
        //  1105: iconst_1       
        //  1106: anewarray       Ljava/lang/Object;
        //  1109: dup_x1         
        //  1110: swap           
        //  1111: iconst_0       
        //  1112: swap           
        //  1113: aastore        
        //  1114: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1117: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_h:Ljava/lang/String;
        //  1120: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1123: bipush          34
        //  1125: aaload         
        //  1126: iconst_1       
        //  1127: anewarray       Ljava/lang/Object;
        //  1130: dup_x1         
        //  1131: swap           
        //  1132: iconst_0       
        //  1133: swap           
        //  1134: aastore        
        //  1135: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1138: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_T:Ljava/lang/String;
        //  1141: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1144: bipush          23
        //  1146: aaload         
        //  1147: iconst_1       
        //  1148: anewarray       Ljava/lang/Object;
        //  1151: dup_x1         
        //  1152: swap           
        //  1153: iconst_0       
        //  1154: swap           
        //  1155: aastore        
        //  1156: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1159: ifnonnull       1187
        //  1162: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1165: bipush          68
        //  1167: aaload         
        //  1168: iconst_1       
        //  1169: anewarray       Ljava/lang/Object;
        //  1172: dup_x1         
        //  1173: swap           
        //  1174: iconst_0       
        //  1175: swap           
        //  1176: aastore        
        //  1177: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1180: goto            1207
        //  1183: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1186: athrow         
        //  1187: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1190: astore_0       
        //  1191: aload_0        
        //  1192: bipush          43
        //  1194: aaload         
        //  1195: iconst_1       
        //  1196: anewarray       Ljava/lang/Object;
        //  1199: dup_x1         
        //  1200: swap           
        //  1201: iconst_0       
        //  1202: swap           
        //  1203: aastore        
        //  1204: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1207: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_ff:Ljava/lang/String;
        //  1210: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1213: bipush          7
        //  1215: aaload         
        //  1216: iconst_1       
        //  1217: anewarray       Ljava/lang/Object;
        //  1220: dup_x1         
        //  1221: swap           
        //  1222: iconst_0       
        //  1223: swap           
        //  1224: aastore        
        //  1225: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1228: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_x:Ljava/lang/String;
        //  1231: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1234: bipush          20
        //  1236: aaload         
        //  1237: iconst_1       
        //  1238: anewarray       Ljava/lang/Object;
        //  1241: dup_x1         
        //  1242: swap           
        //  1243: iconst_0       
        //  1244: swap           
        //  1245: aastore        
        //  1246: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1249: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_B:Ljava/lang/String;
        //  1252: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1255: bipush          38
        //  1257: aaload         
        //  1258: iconst_1       
        //  1259: anewarray       Ljava/lang/Object;
        //  1262: dup_x1         
        //  1263: swap           
        //  1264: iconst_0       
        //  1265: swap           
        //  1266: aastore        
        //  1267: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1270: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_l:Ljava/lang/String;
        //  1273: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1276: bipush          6
        //  1278: aaload         
        //  1279: iconst_1       
        //  1280: anewarray       Ljava/lang/Object;
        //  1283: dup_x1         
        //  1284: swap           
        //  1285: iconst_0       
        //  1286: swap           
        //  1287: aastore        
        //  1288: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1291: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_J:Ljava/lang/String;
        //  1294: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1297: bipush          61
        //  1299: aaload         
        //  1300: iconst_1       
        //  1301: anewarray       Ljava/lang/Object;
        //  1304: dup_x1         
        //  1305: swap           
        //  1306: iconst_0       
        //  1307: swap           
        //  1308: aastore        
        //  1309: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //  1312: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f1:Ljava/lang/String;
        //  1315: lload           12
        //  1317: iconst_1       
        //  1318: anewarray       Ljava/lang/Object;
        //  1321: dup_x2         
        //  1322: dup_x2         
        //  1323: pop            
        //  1324: new             Ljava/lang/Long;
        //  1327: dup_x2         
        //  1328: dup_x2         
        //  1329: pop            
        //  1330: invokespecial   java/lang/Long.<init>:(J)V
        //  1333: iconst_0       
        //  1334: swap           
        //  1335: aastore        
        //  1336: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //  1339: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fX:Ljava/lang/String;
        //  1342: lload           10
        //  1344: iconst_1       
        //  1345: anewarray       Ljava/lang/Object;
        //  1348: dup_x2         
        //  1349: dup_x2         
        //  1350: pop            
        //  1351: new             Ljava/lang/Long;
        //  1354: dup_x2         
        //  1355: dup_x2         
        //  1356: pop            
        //  1357: invokespecial   java/lang/Long.<init>:(J)V
        //  1360: iconst_0       
        //  1361: swap           
        //  1362: aastore        
        //  1363: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_p:([Ljava/lang/Object;)F
        //  1366: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f:F
        //  1369: lload           14
        //  1371: iconst_1       
        //  1372: anewarray       Ljava/lang/Object;
        //  1375: dup_x2         
        //  1376: dup_x2         
        //  1377: pop            
        //  1378: new             Ljava/lang/Long;
        //  1381: dup_x2         
        //  1382: dup_x2         
        //  1383: pop            
        //  1384: invokespecial   java/lang/Long.<init>:(J)V
        //  1387: iconst_0       
        //  1388: swap           
        //  1389: aastore        
        //  1390: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_G:([Ljava/lang/Object;)I
        //  1393: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f5:I
        //  1396: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1399: bipush          39
        //  1401: aaload         
        //  1402: lload           18
        //  1404: iconst_2       
        //  1405: anewarray       Ljava/lang/Object;
        //  1408: dup_x2         
        //  1409: dup_x2         
        //  1410: pop            
        //  1411: new             Ljava/lang/Long;
        //  1414: dup_x2         
        //  1415: dup_x2         
        //  1416: pop            
        //  1417: invokespecial   java/lang/Long.<init>:(J)V
        //  1420: iconst_1       
        //  1421: swap           
        //  1422: aastore        
        //  1423: dup_x1         
        //  1424: swap           
        //  1425: iconst_0       
        //  1426: swap           
        //  1427: aastore        
        //  1428: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1431: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_i:Z
        //  1434: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1437: bipush          73
        //  1439: aaload         
        //  1440: lload           18
        //  1442: iconst_2       
        //  1443: anewarray       Ljava/lang/Object;
        //  1446: dup_x2         
        //  1447: dup_x2         
        //  1448: pop            
        //  1449: new             Ljava/lang/Long;
        //  1452: dup_x2         
        //  1453: dup_x2         
        //  1454: pop            
        //  1455: invokespecial   java/lang/Long.<init>:(J)V
        //  1458: iconst_1       
        //  1459: swap           
        //  1460: aastore        
        //  1461: dup_x1         
        //  1462: swap           
        //  1463: iconst_0       
        //  1464: swap           
        //  1465: aastore        
        //  1466: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1469: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_D:Z
        //  1472: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1475: bipush          44
        //  1477: aaload         
        //  1478: lload           18
        //  1480: iconst_2       
        //  1481: anewarray       Ljava/lang/Object;
        //  1484: dup_x2         
        //  1485: dup_x2         
        //  1486: pop            
        //  1487: new             Ljava/lang/Long;
        //  1490: dup_x2         
        //  1491: dup_x2         
        //  1492: pop            
        //  1493: invokespecial   java/lang/Long.<init>:(J)V
        //  1496: iconst_1       
        //  1497: swap           
        //  1498: aastore        
        //  1499: dup_x1         
        //  1500: swap           
        //  1501: iconst_0       
        //  1502: swap           
        //  1503: aastore        
        //  1504: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1507: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_u:Z
        //  1510: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1513: bipush          63
        //  1515: aaload         
        //  1516: lload           18
        //  1518: iconst_2       
        //  1519: anewarray       Ljava/lang/Object;
        //  1522: dup_x2         
        //  1523: dup_x2         
        //  1524: pop            
        //  1525: new             Ljava/lang/Long;
        //  1528: dup_x2         
        //  1529: dup_x2         
        //  1530: pop            
        //  1531: invokespecial   java/lang/Long.<init>:(J)V
        //  1534: iconst_1       
        //  1535: swap           
        //  1536: aastore        
        //  1537: dup_x1         
        //  1538: swap           
        //  1539: iconst_0       
        //  1540: swap           
        //  1541: aastore        
        //  1542: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1545: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fB:Z
        //  1548: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1551: bipush          69
        //  1553: aaload         
        //  1554: lload           18
        //  1556: iconst_2       
        //  1557: anewarray       Ljava/lang/Object;
        //  1560: dup_x2         
        //  1561: dup_x2         
        //  1562: pop            
        //  1563: new             Ljava/lang/Long;
        //  1566: dup_x2         
        //  1567: dup_x2         
        //  1568: pop            
        //  1569: invokespecial   java/lang/Long.<init>:(J)V
        //  1572: iconst_1       
        //  1573: swap           
        //  1574: aastore        
        //  1575: dup_x1         
        //  1576: swap           
        //  1577: iconst_0       
        //  1578: swap           
        //  1579: aastore        
        //  1580: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1583: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_F:Z
        //  1586: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1589: bipush          74
        //  1591: aaload         
        //  1592: lload           18
        //  1594: iconst_2       
        //  1595: anewarray       Ljava/lang/Object;
        //  1598: dup_x2         
        //  1599: dup_x2         
        //  1600: pop            
        //  1601: new             Ljava/lang/Long;
        //  1604: dup_x2         
        //  1605: dup_x2         
        //  1606: pop            
        //  1607: invokespecial   java/lang/Long.<init>:(J)V
        //  1610: iconst_1       
        //  1611: swap           
        //  1612: aastore        
        //  1613: dup_x1         
        //  1614: swap           
        //  1615: iconst_0       
        //  1616: swap           
        //  1617: aastore        
        //  1618: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1621: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fo:Z
        //  1624: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1627: iconst_4       
        //  1628: aaload         
        //  1629: lload           18
        //  1631: iconst_2       
        //  1632: anewarray       Ljava/lang/Object;
        //  1635: dup_x2         
        //  1636: dup_x2         
        //  1637: pop            
        //  1638: new             Ljava/lang/Long;
        //  1641: dup_x2         
        //  1642: dup_x2         
        //  1643: pop            
        //  1644: invokespecial   java/lang/Long.<init>:(J)V
        //  1647: iconst_1       
        //  1648: swap           
        //  1649: aastore        
        //  1650: dup_x1         
        //  1651: swap           
        //  1652: iconst_0       
        //  1653: swap           
        //  1654: aastore        
        //  1655: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_N:([Ljava/lang/Object;)Z
        //  1658: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_b:Z
        //  1661: lload           16
        //  1663: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1666: bipush          27
        //  1668: aaload         
        //  1669: iconst_2       
        //  1670: anewarray       Ljava/lang/Object;
        //  1673: dup_x1         
        //  1674: swap           
        //  1675: iconst_1       
        //  1676: swap           
        //  1677: aastore        
        //  1678: dup_x2         
        //  1679: dup_x2         
        //  1680: pop            
        //  1681: new             Ljava/lang/Long;
        //  1684: dup_x2         
        //  1685: dup_x2         
        //  1686: pop            
        //  1687: invokespecial   java/lang/Long.<init>:(J)V
        //  1690: iconst_0       
        //  1691: swap           
        //  1692: aastore        
        //  1693: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1696: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan__:Z
        //  1699: lload           16
        //  1701: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1704: iconst_5       
        //  1705: aaload         
        //  1706: iconst_2       
        //  1707: anewarray       Ljava/lang/Object;
        //  1710: dup_x1         
        //  1711: swap           
        //  1712: iconst_1       
        //  1713: swap           
        //  1714: aastore        
        //  1715: dup_x2         
        //  1716: dup_x2         
        //  1717: pop            
        //  1718: new             Ljava/lang/Long;
        //  1721: dup_x2         
        //  1722: dup_x2         
        //  1723: pop            
        //  1724: invokespecial   java/lang/Long.<init>:(J)V
        //  1727: iconst_0       
        //  1728: swap           
        //  1729: aastore        
        //  1730: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1733: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_I:Z
        //  1736: lload           16
        //  1738: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1741: bipush          64
        //  1743: aaload         
        //  1744: iconst_2       
        //  1745: anewarray       Ljava/lang/Object;
        //  1748: dup_x1         
        //  1749: swap           
        //  1750: iconst_1       
        //  1751: swap           
        //  1752: aastore        
        //  1753: dup_x2         
        //  1754: dup_x2         
        //  1755: pop            
        //  1756: new             Ljava/lang/Long;
        //  1759: dup_x2         
        //  1760: dup_x2         
        //  1761: pop            
        //  1762: invokespecial   java/lang/Long.<init>:(J)V
        //  1765: iconst_0       
        //  1766: swap           
        //  1767: aastore        
        //  1768: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1771: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_H:Z
        //  1774: lload           16
        //  1776: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1779: bipush          53
        //  1781: aaload         
        //  1782: iconst_2       
        //  1783: anewarray       Ljava/lang/Object;
        //  1786: dup_x1         
        //  1787: swap           
        //  1788: iconst_1       
        //  1789: swap           
        //  1790: aastore        
        //  1791: dup_x2         
        //  1792: dup_x2         
        //  1793: pop            
        //  1794: new             Ljava/lang/Long;
        //  1797: dup_x2         
        //  1798: dup_x2         
        //  1799: pop            
        //  1800: invokespecial   java/lang/Long.<init>:(J)V
        //  1803: iconst_0       
        //  1804: swap           
        //  1805: aastore        
        //  1806: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1809: ifne            1857
        //  1812: lload           16
        //  1814: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1817: bipush          79
        //  1819: aaload         
        //  1820: iconst_2       
        //  1821: anewarray       Ljava/lang/Object;
        //  1824: dup_x1         
        //  1825: swap           
        //  1826: iconst_1       
        //  1827: swap           
        //  1828: aastore        
        //  1829: dup_x2         
        //  1830: dup_x2         
        //  1831: pop            
        //  1832: new             Ljava/lang/Long;
        //  1835: dup_x2         
        //  1836: dup_x2         
        //  1837: pop            
        //  1838: invokespecial   java/lang/Long.<init>:(J)V
        //  1841: iconst_0       
        //  1842: swap           
        //  1843: aastore        
        //  1844: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1847: ifeq            1865
        //  1850: goto            1857
        //  1853: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1856: athrow         
        //  1857: iconst_1       
        //  1858: goto            1866
        //  1861: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1864: athrow         
        //  1865: iconst_0       
        //  1866: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_c:Z
        //  1869: lload           16
        //  1871: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1874: bipush          45
        //  1876: aaload         
        //  1877: iconst_2       
        //  1878: anewarray       Ljava/lang/Object;
        //  1881: dup_x1         
        //  1882: swap           
        //  1883: iconst_1       
        //  1884: swap           
        //  1885: aastore        
        //  1886: dup_x2         
        //  1887: dup_x2         
        //  1888: pop            
        //  1889: new             Ljava/lang/Long;
        //  1892: dup_x2         
        //  1893: dup_x2         
        //  1894: pop            
        //  1895: invokespecial   java/lang/Long.<init>:(J)V
        //  1898: iconst_0       
        //  1899: swap           
        //  1900: aastore        
        //  1901: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1904: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fG:Z
        //  1907: lload           16
        //  1909: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1912: iconst_2       
        //  1913: aaload         
        //  1914: iconst_2       
        //  1915: anewarray       Ljava/lang/Object;
        //  1918: dup_x1         
        //  1919: swap           
        //  1920: iconst_1       
        //  1921: swap           
        //  1922: aastore        
        //  1923: dup_x2         
        //  1924: dup_x2         
        //  1925: pop            
        //  1926: new             Ljava/lang/Long;
        //  1929: dup_x2         
        //  1930: dup_x2         
        //  1931: pop            
        //  1932: invokespecial   java/lang/Long.<init>:(J)V
        //  1935: iconst_0       
        //  1936: swap           
        //  1937: aastore        
        //  1938: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1941: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_t:Z
        //  1944: lload           16
        //  1946: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1949: bipush          48
        //  1951: aaload         
        //  1952: iconst_2       
        //  1953: anewarray       Ljava/lang/Object;
        //  1956: dup_x1         
        //  1957: swap           
        //  1958: iconst_1       
        //  1959: swap           
        //  1960: aastore        
        //  1961: dup_x2         
        //  1962: dup_x2         
        //  1963: pop            
        //  1964: new             Ljava/lang/Long;
        //  1967: dup_x2         
        //  1968: dup_x2         
        //  1969: pop            
        //  1970: invokespecial   java/lang/Long.<init>:(J)V
        //  1973: iconst_0       
        //  1974: swap           
        //  1975: aastore        
        //  1976: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  1979: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fk:Z
        //  1982: lload           16
        //  1984: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  1987: bipush          37
        //  1989: aaload         
        //  1990: iconst_2       
        //  1991: anewarray       Ljava/lang/Object;
        //  1994: dup_x1         
        //  1995: swap           
        //  1996: iconst_1       
        //  1997: swap           
        //  1998: aastore        
        //  1999: dup_x2         
        //  2000: dup_x2         
        //  2001: pop            
        //  2002: new             Ljava/lang/Long;
        //  2005: dup_x2         
        //  2006: dup_x2         
        //  2007: pop            
        //  2008: invokespecial   java/lang/Long.<init>:(J)V
        //  2011: iconst_0       
        //  2012: swap           
        //  2013: aastore        
        //  2014: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  2017: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_M:Z
        //  2020: lload           16
        //  2022: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  2025: bipush          35
        //  2027: aaload         
        //  2028: iconst_2       
        //  2029: anewarray       Ljava/lang/Object;
        //  2032: dup_x1         
        //  2033: swap           
        //  2034: iconst_1       
        //  2035: swap           
        //  2036: aastore        
        //  2037: dup_x2         
        //  2038: dup_x2         
        //  2039: pop            
        //  2040: new             Ljava/lang/Long;
        //  2043: dup_x2         
        //  2044: dup_x2         
        //  2045: pop            
        //  2046: invokespecial   java/lang/Long.<init>:(J)V
        //  2049: iconst_0       
        //  2050: swap           
        //  2051: aastore        
        //  2052: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  2055: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_W:Z
        //  2058: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan__:Z
        //  2061: ifne            2142
        //  2064: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_I:Z
        //  2067: ifne            2142
        //  2070: goto            2077
        //  2073: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2076: athrow         
        //  2077: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_H:Z
        //  2080: ifne            2142
        //  2083: goto            2090
        //  2086: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2089: athrow         
        //  2090: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_c:Z
        //  2093: ifne            2142
        //  2096: goto            2103
        //  2099: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2102: athrow         
        //  2103: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_t:Z
        //  2106: ifne            2142
        //  2109: goto            2116
        //  2112: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2115: athrow         
        //  2116: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_M:Z
        //  2119: ifne            2142
        //  2122: goto            2129
        //  2125: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2128: athrow         
        //  2129: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_W:Z
        //  2132: ifeq            2150
        //  2135: goto            2142
        //  2138: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2141: athrow         
        //  2142: iconst_1       
        //  2143: goto            2151
        //  2146: invokestatic    ac/vulcan/anticheat/Vulcan_u.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2149: athrow         
        //  2150: iconst_0       
        //  2151: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fh:Z
        //  2154: lload           16
        //  2156: getstatic       ac/vulcan/anticheat/Vulcan_u.b:[Ljava/lang/String;
        //  2159: astore_0       
        //  2160: aload_0        
        //  2161: bipush          66
        //  2163: aaload         
        //  2164: iconst_2       
        //  2165: anewarray       Ljava/lang/Object;
        //  2168: dup_x1         
        //  2169: swap           
        //  2170: iconst_1       
        //  2171: swap           
        //  2172: aastore        
        //  2173: dup_x2         
        //  2174: dup_x2         
        //  2175: pop            
        //  2176: new             Ljava/lang/Long;
        //  2179: dup_x2         
        //  2180: dup_x2         
        //  2181: pop            
        //  2182: invokespecial   java/lang/Long.<init>:(J)V
        //  2185: iconst_0       
        //  2186: swap           
        //  2187: aastore        
        //  2188: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  2191: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fM:Z
        //  2194: lload           20
        //  2196: aload_0        
        //  2197: bipush          14
        //  2199: aaload         
        //  2200: aload_0        
        //  2201: bipush          57
        //  2203: aaload         
        //  2204: iconst_3       
        //  2205: anewarray       Ljava/lang/Object;
        //  2208: dup_x1         
        //  2209: swap           
        //  2210: iconst_2       
        //  2211: swap           
        //  2212: aastore        
        //  2213: dup_x1         
        //  2214: swap           
        //  2215: iconst_1       
        //  2216: swap           
        //  2217: aastore        
        //  2218: dup_x2         
        //  2219: dup_x2         
        //  2220: pop            
        //  2221: new             Ljava/lang/Long;
        //  2224: dup_x2         
        //  2225: dup_x2         
        //  2226: pop            
        //  2227: invokespecial   java/lang/Long.<init>:(J)V
        //  2230: iconst_0       
        //  2231: swap           
        //  2232: aastore        
        //  2233: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2236: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_U:Z
        //  2239: lload           20
        //  2241: aload_0        
        //  2242: bipush          26
        //  2244: aaload         
        //  2245: aload_0        
        //  2246: bipush          65
        //  2248: aaload         
        //  2249: iconst_3       
        //  2250: anewarray       Ljava/lang/Object;
        //  2253: dup_x1         
        //  2254: swap           
        //  2255: iconst_2       
        //  2256: swap           
        //  2257: aastore        
        //  2258: dup_x1         
        //  2259: swap           
        //  2260: iconst_1       
        //  2261: swap           
        //  2262: aastore        
        //  2263: dup_x2         
        //  2264: dup_x2         
        //  2265: pop            
        //  2266: new             Ljava/lang/Long;
        //  2269: dup_x2         
        //  2270: dup_x2         
        //  2271: pop            
        //  2272: invokespecial   java/lang/Long.<init>:(J)V
        //  2275: iconst_0       
        //  2276: swap           
        //  2277: aastore        
        //  2278: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2281: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_N:Z
        //  2284: lload           20
        //  2286: aload_0        
        //  2287: bipush          67
        //  2289: aaload         
        //  2290: aload_0        
        //  2291: bipush          31
        //  2293: aaload         
        //  2294: iconst_3       
        //  2295: anewarray       Ljava/lang/Object;
        //  2298: dup_x1         
        //  2299: swap           
        //  2300: iconst_2       
        //  2301: swap           
        //  2302: aastore        
        //  2303: dup_x1         
        //  2304: swap           
        //  2305: iconst_1       
        //  2306: swap           
        //  2307: aastore        
        //  2308: dup_x2         
        //  2309: dup_x2         
        //  2310: pop            
        //  2311: new             Ljava/lang/Long;
        //  2314: dup_x2         
        //  2315: dup_x2         
        //  2316: pop            
        //  2317: invokespecial   java/lang/Long.<init>:(J)V
        //  2320: iconst_0       
        //  2321: swap           
        //  2322: aastore        
        //  2323: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2326: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_X:Z
        //  2329: lload           20
        //  2331: aload_0        
        //  2332: bipush          14
        //  2334: aaload         
        //  2335: aload_0        
        //  2336: bipush          32
        //  2338: aaload         
        //  2339: iconst_3       
        //  2340: anewarray       Ljava/lang/Object;
        //  2343: dup_x1         
        //  2344: swap           
        //  2345: iconst_2       
        //  2346: swap           
        //  2347: aastore        
        //  2348: dup_x1         
        //  2349: swap           
        //  2350: iconst_1       
        //  2351: swap           
        //  2352: aastore        
        //  2353: dup_x2         
        //  2354: dup_x2         
        //  2355: pop            
        //  2356: new             Ljava/lang/Long;
        //  2359: dup_x2         
        //  2360: dup_x2         
        //  2361: pop            
        //  2362: invokespecial   java/lang/Long.<init>:(J)V
        //  2365: iconst_0       
        //  2366: swap           
        //  2367: aastore        
        //  2368: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2371: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_E:Z
        //  2374: lload           16
        //  2376: aload_0        
        //  2377: bipush          36
        //  2379: aaload         
        //  2380: iconst_2       
        //  2381: anewarray       Ljava/lang/Object;
        //  2384: dup_x1         
        //  2385: swap           
        //  2386: iconst_1       
        //  2387: swap           
        //  2388: aastore        
        //  2389: dup_x2         
        //  2390: dup_x2         
        //  2391: pop            
        //  2392: new             Ljava/lang/Long;
        //  2395: dup_x2         
        //  2396: dup_x2         
        //  2397: pop            
        //  2398: invokespecial   java/lang/Long.<init>:(J)V
        //  2401: iconst_0       
        //  2402: swap           
        //  2403: aastore        
        //  2404: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_u:([Ljava/lang/Object;)Z
        //  2407: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_f6:Z
        //  2410: lload           20
        //  2412: aload_0        
        //  2413: bipush          14
        //  2415: aaload         
        //  2416: aload_0        
        //  2417: bipush          78
        //  2419: aaload         
        //  2420: iconst_3       
        //  2421: anewarray       Ljava/lang/Object;
        //  2424: dup_x1         
        //  2425: swap           
        //  2426: iconst_2       
        //  2427: swap           
        //  2428: aastore        
        //  2429: dup_x1         
        //  2430: swap           
        //  2431: iconst_1       
        //  2432: swap           
        //  2433: aastore        
        //  2434: dup_x2         
        //  2435: dup_x2         
        //  2436: pop            
        //  2437: new             Ljava/lang/Long;
        //  2440: dup_x2         
        //  2441: dup_x2         
        //  2442: pop            
        //  2443: invokespecial   java/lang/Long.<init>:(J)V
        //  2446: iconst_0       
        //  2447: swap           
        //  2448: aastore        
        //  2449: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2452: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_S:Z
        //  2455: lload           20
        //  2457: aload_0        
        //  2458: bipush          14
        //  2460: aaload         
        //  2461: aload_0        
        //  2462: bipush          33
        //  2464: aaload         
        //  2465: iconst_3       
        //  2466: anewarray       Ljava/lang/Object;
        //  2469: dup_x1         
        //  2470: swap           
        //  2471: iconst_2       
        //  2472: swap           
        //  2473: aastore        
        //  2474: dup_x1         
        //  2475: swap           
        //  2476: iconst_1       
        //  2477: swap           
        //  2478: aastore        
        //  2479: dup_x2         
        //  2480: dup_x2         
        //  2481: pop            
        //  2482: new             Ljava/lang/Long;
        //  2485: dup_x2         
        //  2486: dup_x2         
        //  2487: pop            
        //  2488: invokespecial   java/lang/Long.<init>:(J)V
        //  2491: iconst_0       
        //  2492: swap           
        //  2493: aastore        
        //  2494: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2497: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_fx:Z
        //  2500: lload           20
        //  2502: aload_0        
        //  2503: bipush          14
        //  2505: aaload         
        //  2506: aload_0        
        //  2507: bipush          70
        //  2509: aaload         
        //  2510: iconst_3       
        //  2511: anewarray       Ljava/lang/Object;
        //  2514: dup_x1         
        //  2515: swap           
        //  2516: iconst_2       
        //  2517: swap           
        //  2518: aastore        
        //  2519: dup_x1         
        //  2520: swap           
        //  2521: iconst_1       
        //  2522: swap           
        //  2523: aastore        
        //  2524: dup_x2         
        //  2525: dup_x2         
        //  2526: pop            
        //  2527: new             Ljava/lang/Long;
        //  2530: dup_x2         
        //  2531: dup_x2         
        //  2532: pop            
        //  2533: invokespecial   java/lang/Long.<init>:(J)V
        //  2536: iconst_0       
        //  2537: swap           
        //  2538: aastore        
        //  2539: invokestatic    ac/vulcan/anticheat/Vulcan_u.Vulcan_a:([Ljava/lang/Object;)Z
        //  2542: putstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_Z:Z
        //  2545: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  388    1183   1183   1187   Ljava/lang/SecurityException;
        //  1207   1850   1853   1857   Ljava/lang/SecurityException;
        //  1812   1861   1861   1865   Ljava/lang/SecurityException;
        //  1866   2070   2073   2077   Ljava/lang/SecurityException;
        //  2064   2083   2086   2090   Ljava/lang/SecurityException;
        //  2077   2096   2099   2103   Ljava/lang/SecurityException;
        //  2090   2109   2112   2116   Ljava/lang/SecurityException;
        //  2103   2122   2125   2129   Ljava/lang/SecurityException;
        //  2116   2135   2138   2142   Ljava/lang/SecurityException;
        //  2129   2146   2146   2150   Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_2353:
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
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
