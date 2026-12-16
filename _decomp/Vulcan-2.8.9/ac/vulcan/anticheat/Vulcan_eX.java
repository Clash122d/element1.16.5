// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_eX
{
    private static final long a;
    private static final String[] b;
    
    public static Boolean Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Boolean b4 = null;
        Label_0071: {
            Boolean b3 = null;
            Label_0053: {
                Label_0046: {
                    Boolean b2;
                    try {
                        b2 = (b3 = (b4 = b));
                        if (vulcan_P) {
                            break Label_0053;
                        }
                        if (b2 == null) {
                            break Label_0046;
                        }
                        break Label_0046;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b2 == null) {
                            return null;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                b4 = (b3 = b);
                try {
                    if (vulcan_P) {
                        return b4;
                    }
                    final boolean b5 = b3;
                    if (b5) {
                        break Label_0071;
                    }
                    return Boolean.TRUE;
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final boolean b5 = b3;
                if (!b5) {
                    return Boolean.TRUE;
                }
                b4 = Boolean.FALSE;
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        return b4;
        b4 = Boolean.TRUE;
        return b4;
    }
    
    public static boolean Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean booleanValue = false;
        Label_0075: {
            Label_0053: {
                Label_0052: {
                    Boolean b2;
                    try {
                        final Boolean b3;
                        b2 = (b3 = b);
                        if (!vulcan_t) {
                            break Label_0053;
                        }
                        if (b2 == null) {
                            return false;
                        }
                        break Label_0052;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b2 == null) {
                            return false;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                Boolean b3 = b;
                try {
                    booleanValue = b3;
                    if (!vulcan_t) {
                        return booleanValue;
                    }
                    if (!booleanValue) {
                        break Label_0075;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            return booleanValue;
        }
        return booleanValue;
    }
    
    public static boolean Vulcan_d(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final long value = Vulcan_eX.a ^ (long)array[1] ^ 0x23A72BFC209FL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean vulcan_m = false;
        Label_0088: {
            try {
                vulcan_m = Vulcan_m(new Object[] { new Long(value), b });
                if (vulcan_P) {
                    return vulcan_m;
                }
                if (vulcan_m) {
                    break Label_0088;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return vulcan_m;
        }
        return vulcan_m;
    }
    
    public static boolean Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean booleanValue = false;
        Label_0075: {
            Label_0053: {
                Label_0052: {
                    Boolean b2;
                    try {
                        final Boolean b3;
                        b2 = (b3 = b);
                        if (!vulcan_t) {
                            break Label_0053;
                        }
                        if (b2 == null) {
                            return false;
                        }
                        break Label_0052;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b2 == null) {
                            return false;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                Boolean b3 = b;
                try {
                    booleanValue = b3;
                    if (!vulcan_t) {
                        return booleanValue;
                    }
                    if (!booleanValue) {
                        break Label_0075;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            return booleanValue;
        }
        return booleanValue;
    }
    
    public static boolean Vulcan__(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final long value = Vulcan_eX.a ^ (long)array[1] ^ 0x7A8260B50093L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean vulcan_R = false;
        Label_0088: {
            try {
                vulcan_R = Vulcan_R(new Object[] { new Long(value), b });
                if (vulcan_P) {
                    return vulcan_R;
                }
                if (vulcan_R) {
                    break Label_0088;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return vulcan_R;
        }
        return vulcan_R;
    }
    
    public static Boolean Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        try {
            if (booleanValue) {
                return Boolean.TRUE;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Boolean.FALSE;
    }
    
    public static boolean Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        boolean booleanValue = false;
        Label_0075: {
            Label_0053: {
                Label_0052: {
                    Boolean b2;
                    try {
                        final Boolean b3;
                        b2 = (b3 = b);
                        if (vulcan_P) {
                            break Label_0053;
                        }
                        if (b2 == null) {
                            return false;
                        }
                        break Label_0052;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b2 == null) {
                            return false;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                Boolean b3 = b;
                try {
                    booleanValue = b3;
                    if (vulcan_P) {
                        return booleanValue;
                    }
                    if (!booleanValue) {
                        break Label_0075;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            return booleanValue;
        }
        return booleanValue;
    }
    
    public static boolean Vulcan_k(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final long longValue = (long)array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean booleanValue2 = false;
        Label_0087: {
            Label_0065: {
                Label_0064: {
                    Boolean b2;
                    try {
                        final Boolean b3;
                        b2 = (b3 = b);
                        if (!vulcan_t) {
                            break Label_0065;
                        }
                        if (b2 == null) {
                            return booleanValue;
                        }
                        break Label_0064;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b2 == null) {
                            return booleanValue;
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                Boolean b3 = b;
                try {
                    booleanValue2 = b3;
                    if (!vulcan_t) {
                        return booleanValue2;
                    }
                    if (!booleanValue2) {
                        break Label_0087;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            return booleanValue2;
        }
        return booleanValue2;
    }
    
    public static boolean Vulcan_T(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = Vulcan_eX.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int n2 = 0;
        Label_0053: {
            try {
                n2 = intValue;
                if (!vulcan_t) {
                    return n2 != 0;
                }
                if (n2 != 0) {
                    break Label_0053;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return n2 != 0;
        }
        return n2 != 0;
    }
    
    public static Boolean Vulcan_o(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        try {
            if (intValue == 0) {
                return Boolean.FALSE;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Boolean.TRUE;
    }
    
    public static Boolean Vulcan_z(final Object[] array) {
        final Integer n = (Integer)array[0];
        final long n2 = Vulcan_eX.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0053: {
            Label_0046: {
                Integer n3;
                try {
                    final Integer n4;
                    n3 = (n4 = n);
                    if (!vulcan_t) {
                        break Label_0053;
                    }
                    if (n3 == null) {
                        break Label_0046;
                    }
                    break Label_0046;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (n3 == null) {
                        return null;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            Integer n4 = n;
            try {
                if (n4 == 0) {
                    return Boolean.FALSE;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return Boolean.TRUE;
    }
    
    public static boolean Vulcan_v(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long longValue = (long)array[2];
        ((Integer)array[3]).intValue();
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int n3 = 0;
        boolean b = false;
        Label_0079: {
            int n2;
            int n4;
            try {
                n2 = (n3 = intValue);
                final int n5;
                n4 = (n5 = intValue2);
                if (!vulcan_t) {
                    break Label_0079;
                }
                if (n2 == n4) {
                    return true;
                }
                break Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n2 == n4) {
                    return true;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
            try {
                final int n6 = n3 = intValue;
                b = vulcan_t;
                if (n > 0L && !b) {
                    return n6 != 0;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        if (n3 != (b ? 1 : 0)) {
            throw new IllegalArgumentException(Vulcan_eX.b[12]);
        }
        final int n6 = false ? 1 : 0;
        return n6 != 0;
    }
    
    public static boolean Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: astore          5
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
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: astore          4
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    38: lload_2        
        //    39: lxor           
        //    40: lstore_2       
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          6
        //    46: aload           5
        //    48: iload           6
        //    50: ifne            111
        //    53: ifnonnull       109
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: lload_2        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: ifle            100
        //    70: iload           6
        //    72: ifne            100
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: ifnonnull       98
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: iconst_1       
        //    93: ireturn        
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: aload           4
        //   100: ifnonnull       166
        //   103: iconst_0       
        //   104: ireturn        
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           5
        //   111: aload_1        
        //   112: invokevirtual   java/lang/Integer.equals:(Ljava/lang/Object;)Z
        //   115: iload           6
        //   117: lload_2        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            151
        //   123: ifne            149
        //   126: ifeq            142
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_1       
        //   137: ireturn        
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload           5
        //   144: aload           4
        //   146: invokevirtual   java/lang/Integer.equals:(Ljava/lang/Object;)Z
        //   149: iload           6
        //   151: ifne            165
        //   154: ifeq            166
        //   157: goto            164
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: iconst_0       
        //   165: ireturn        
        //   166: new             Ljava/lang/IllegalArgumentException;
        //   169: dup            
        //   170: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //   173: iconst_0       
        //   174: aaload         
        //   175: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   178: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  46     56     59     63     Ljava/lang/IllegalArgumentException;
        //  53     75     78     82     Ljava/lang/IllegalArgumentException;
        //  63     85     88     92     Ljava/lang/IllegalArgumentException;
        //  82     94     94     98     Ljava/lang/IllegalArgumentException;
        //  100    105    105    109    Ljava/lang/IllegalArgumentException;
        //  111    129    132    136    Ljava/lang/IllegalArgumentException;
        //  126    138    138    142    Ljava/lang/IllegalArgumentException;
        //  149    157    160    164    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    public static Boolean Vulcan_D(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final int intValue3 = (int)array[2];
        final long longValue = (long)array[3];
        final int intValue4 = (int)array[4];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0129: {
            Label_0117: {
                int n3 = 0;
                int n6 = 0;
                Label_0096: {
                    Label_0085: {
                        int n2;
                        int n5;
                        try {
                            final int n4;
                            n2 = (n3 = (n4 = intValue));
                            final int n7;
                            n5 = (n6 = (n7 = intValue2));
                            if (vulcan_P) {
                                break Label_0096;
                            }
                            if (n2 == n5) {
                                break Label_0085;
                            }
                            break Label_0085;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == n5) {
                                return Boolean.TRUE;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    int n4 = n3 = intValue;
                    int n7 = n6 = intValue3;
                    try {
                        if (n <= 0L || vulcan_P) {
                            break Label_0129;
                        }
                        if (n3 == n6) {
                            break Label_0117;
                        }
                        break Label_0117;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n3 == n6) {
                        return Boolean.FALSE;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            int n4 = intValue;
            int n7 = intValue4;
            try {
                if (n4 == n7) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
        }
        throw new IllegalArgumentException(Vulcan_eX.b[11]);
    }
    
    public static Boolean Vulcan_a(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Integer;
        //    22: astore_1       
        //    23: dup            
        //    24: iconst_3       
        //    25: aaload         
        //    26: checkcast       Ljava/lang/Long;
        //    29: invokevirtual   java/lang/Long.longValue:()J
        //    32: lstore          5
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Integer;
        //    40: astore_3       
        //    41: pop            
        //    42: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    45: lload           5
        //    47: lxor           
        //    48: lstore          5
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    53: istore          7
        //    55: aload_2        
        //    56: iload           7
        //    58: ifeq            152
        //    61: ifnonnull       151
        //    64: goto            71
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: aload           4
        //    73: iload           7
        //    75: lload           5
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            120
        //    82: ifeq            111
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: ifnonnull       110
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   105: areturn        
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload_1        
        //   111: lload           5
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            142
        //   118: iload           7
        //   120: ifeq            142
        //   123: ifnonnull       141
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   136: areturn        
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_3        
        //   142: ifnonnull       236
        //   145: aconst_null    
        //   146: areturn        
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_2        
        //   152: aload           4
        //   154: invokevirtual   java/lang/Integer.equals:(Ljava/lang/Object;)Z
        //   157: iload           7
        //   159: lload           5
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            201
        //   166: ifeq            192
        //   169: ifeq            187
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   182: areturn        
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: aload_2        
        //   188: aload_1        
        //   189: invokevirtual   java/lang/Integer.equals:(Ljava/lang/Object;)Z
        //   192: lload           5
        //   194: lconst_0       
        //   195: lcmp           
        //   196: iflt            227
        //   199: iload           7
        //   201: ifeq            227
        //   204: ifeq            222
        //   207: goto            214
        //   210: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   217: areturn        
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: aload_2        
        //   223: aload_3        
        //   224: invokevirtual   java/lang/Integer.equals:(Ljava/lang/Object;)Z
        //   227: ifeq            236
        //   230: aconst_null    
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: new             Ljava/lang/IllegalArgumentException;
        //   239: dup            
        //   240: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //   243: bipush          18
        //   245: aaload         
        //   246: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   249: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  55     64     67     71     Ljava/lang/IllegalArgumentException;
        //  61     85     88     92     Ljava/lang/IllegalArgumentException;
        //  71     95     98     102    Ljava/lang/IllegalArgumentException;
        //  92     106    106    110    Ljava/lang/IllegalArgumentException;
        //  111    126    129    133    Ljava/lang/IllegalArgumentException;
        //  123    137    137    141    Ljava/lang/IllegalArgumentException;
        //  142    147    147    151    Ljava/lang/IllegalArgumentException;
        //  152    172    175    179    Ljava/lang/IllegalArgumentException;
        //  169    183    183    187    Ljava/lang/IllegalArgumentException;
        //  192    207    210    214    Ljava/lang/IllegalArgumentException;
        //  204    218    218    222    Ljava/lang/IllegalArgumentException;
        //  227    232    232    236    Ljava/lang/IllegalArgumentException;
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
    
    public static int Vulcan_w(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        boolean b = false;
        Label_0053: {
            try {
                b = booleanValue;
                if (!vulcan_t) {
                    return b ? 1 : 0;
                }
                if (!b) {
                    break Label_0053;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return b ? 1 : 0;
        }
        return b ? 1 : 0;
    }
    
    public static Integer Vulcan_h(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = Vulcan_eX.a ^ (long)array[1];
        try {
            if (booleanValue) {
                return Vulcan_W.Vulcan_a;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_W.Vulcan_x;
    }
    
    public static Integer Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0053: {
            Label_0046: {
                Boolean b2;
                try {
                    final Boolean b3;
                    b2 = (b3 = b);
                    if (vulcan_P) {
                        break Label_0053;
                    }
                    if (b2 == null) {
                        break Label_0046;
                    }
                    break Label_0046;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b2 == null) {
                        return null;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            Boolean b3 = b;
            try {
                if (b3) {
                    return Vulcan_W.Vulcan_a;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return Vulcan_W.Vulcan_x;
    }
    
    public static int Vulcan_Q(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            final int n3;
            final int n2 = n3 = (booleanValue ? 1 : 0);
            if (!vulcan_t) {
                return n3;
            }
            if (n2 == 0) {
                return intValue2;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return intValue;
        n3 = intValue2;
        return n3;
    }
    
    public static int Vulcan_O(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long longValue = (long)array[3];
        final int intValue3 = (int)array[4];
        final long n = Vulcan_eX.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0089: {
            Label_0087: {
                Boolean b2;
                try {
                    final Boolean b3;
                    b2 = (b3 = b);
                    if (!vulcan_t) {
                        break Label_0089;
                    }
                    if (b2 == null) {
                        return intValue3;
                    }
                    break Label_0087;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b2 == null) {
                        return intValue3;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            Boolean b3 = b;
            try {
                final int booleanValue;
                final boolean b4 = (booleanValue = (((boolean)b3) ? 1 : 0)) != 0;
                if (!vulcan_t) {
                    return booleanValue;
                }
                if (!b4) {
                    return intValue2;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return intValue;
        booleanValue = intValue2;
        return booleanValue;
    }
    
    public static Integer Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final Integer n = (Integer)array[2];
        final Integer n2 = (Integer)array[3];
        final long n3 = Vulcan_eX.a ^ longValue;
        try {
            if (booleanValue) {
                return n;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return n2;
    }
    
    public static Integer Vulcan_W(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final Integer n = (Integer)array[1];
        final long longValue = (long)array[2];
        final Integer n2 = (Integer)array[3];
        final Integer n3 = (Integer)array[4];
        final long n4 = Vulcan_eX.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0078: {
            Label_0077: {
                Boolean b2;
                try {
                    final Boolean b3;
                    b2 = (b3 = b);
                    if (vulcan_P) {
                        break Label_0078;
                    }
                    if (b2 == null) {
                        return n3;
                    }
                    break Label_0077;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b2 == null) {
                        return n3;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            Boolean b3 = b;
            try {
                if (b3) {
                    return n;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return n2;
    }
    
    public static Boolean Vulcan_y(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            60
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //    39: iconst_5       
        //    40: aaload         
        //    41: if_acmpne       59
        //    44: goto            51
        //    47: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //    54: areturn        
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: aload_3        
        //    60: lload_1        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            88
        //    66: iload           4
        //    68: ifeq            88
        //    71: ifnonnull       87
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aconst_null    
        //    82: areturn        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_3        
        //    88: invokevirtual   java/lang/String.length:()I
        //    91: iload           4
        //    93: ifeq            148
        //    96: tableswitch {
        //                2: 136
        //                3: 390
        //                4: 632
        //                5: 997
        //                6: 1246
        //          default: 1560
        //        }
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_3        
        //   137: iconst_0       
        //   138: invokevirtual   java/lang/String.charAt:(I)C
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: istore          5
        //   150: iload           5
        //   152: bipush          121
        //   154: iload           4
        //   156: lload_1        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            188
        //   162: ifeq            186
        //   165: if_icmpeq       271
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: iload           5
        //   177: bipush          89
        //   179: goto            186
        //   182: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: iload           4
        //   188: lload_1        
        //   189: lconst_0       
        //   190: lcmp           
        //   191: ifle            220
        //   194: ifeq            218
        //   197: if_icmpeq       271
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: iload           5
        //   209: bipush          116
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: iload           4
        //   220: lload_1        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            252
        //   226: ifeq            250
        //   229: if_icmpeq       271
        //   232: goto            239
        //   235: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: iload           5
        //   241: bipush          84
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iload           4
        //   252: lload_1        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: iflt            285
        //   258: ifeq            283
        //   261: if_icmpne       279
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   274: areturn        
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: iload           5
        //   281: bipush          110
        //   283: iload           4
        //   285: lload_1        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: ifle            317
        //   291: ifeq            315
        //   294: if_icmpeq       382
        //   297: goto            304
        //   300: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: iload           5
        //   306: bipush          78
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: iload           4
        //   317: lload_1        
        //   318: lconst_0       
        //   319: lcmp           
        //   320: ifle            355
        //   323: ifeq            347
        //   326: if_icmpeq       382
        //   329: goto            336
        //   332: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: iload           5
        //   338: bipush          102
        //   340: goto            347
        //   343: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: lload_1        
        //   348: lconst_0       
        //   349: lcmp           
        //   350: iflt            379
        //   353: iload           4
        //   355: ifeq            379
        //   358: if_icmpeq       382
        //   361: goto            368
        //   364: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   367: athrow         
        //   368: iload           5
        //   370: bipush          70
        //   372: goto            379
        //   375: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: if_icmpne       1560
        //   382: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   385: areturn        
        //   386: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: aload_3        
        //   391: iconst_0       
        //   392: invokevirtual   java/lang/String.charAt:(I)C
        //   395: istore          5
        //   397: aload_3        
        //   398: iconst_1       
        //   399: invokevirtual   java/lang/String.charAt:(I)C
        //   402: istore          6
        //   404: iload           5
        //   406: bipush          111
        //   408: iload           4
        //   410: lload_1        
        //   411: lconst_0       
        //   412: lcmp           
        //   413: ifle            468
        //   416: ifeq            466
        //   419: if_icmpeq       455
        //   422: goto            429
        //   425: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   428: athrow         
        //   429: iload           5
        //   431: bipush          79
        //   433: iload           4
        //   435: ifeq            531
        //   438: goto            445
        //   441: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   444: athrow         
        //   445: if_icmpne       527
        //   448: goto            455
        //   451: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   454: athrow         
        //   455: iload           6
        //   457: bipush          110
        //   459: goto            466
        //   462: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   465: athrow         
        //   466: iload           4
        //   468: lload_1        
        //   469: lconst_0       
        //   470: lcmp           
        //   471: iflt            500
        //   474: ifeq            498
        //   477: if_icmpeq       519
        //   480: goto            487
        //   483: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: iload           6
        //   489: bipush          78
        //   491: goto            498
        //   494: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: iload           4
        //   500: lload_1        
        //   501: lconst_0       
        //   502: lcmp           
        //   503: iflt            533
        //   506: ifeq            531
        //   509: if_icmpne       527
        //   512: goto            519
        //   515: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   522: areturn        
        //   523: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   526: athrow         
        //   527: iload           5
        //   529: bipush          110
        //   531: iload           4
        //   533: ifeq            589
        //   536: if_icmpeq       578
        //   539: goto            546
        //   542: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: iload           5
        //   548: bipush          78
        //   550: iload           4
        //   552: lload_1        
        //   553: lconst_0       
        //   554: lcmp           
        //   555: iflt            597
        //   558: ifeq            589
        //   561: goto            568
        //   564: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   567: athrow         
        //   568: if_icmpne       1560
        //   571: goto            578
        //   574: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   577: athrow         
        //   578: iload           6
        //   580: bipush          111
        //   582: goto            589
        //   585: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: lload_1        
        //   590: lconst_0       
        //   591: lcmp           
        //   592: iflt            621
        //   595: iload           4
        //   597: ifeq            621
        //   600: if_icmpeq       624
        //   603: goto            610
        //   606: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   609: athrow         
        //   610: iload           6
        //   612: bipush          79
        //   614: goto            621
        //   617: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   620: athrow         
        //   621: if_icmpne       1560
        //   624: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   627: areturn        
        //   628: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   631: athrow         
        //   632: aload_3        
        //   633: iconst_0       
        //   634: invokevirtual   java/lang/String.charAt:(I)C
        //   637: istore          5
        //   639: aload_3        
        //   640: iconst_1       
        //   641: invokevirtual   java/lang/String.charAt:(I)C
        //   644: istore          6
        //   646: aload_3        
        //   647: iconst_2       
        //   648: invokevirtual   java/lang/String.charAt:(I)C
        //   651: istore          7
        //   653: iload           5
        //   655: bipush          121
        //   657: iload           4
        //   659: lload_1        
        //   660: lconst_0       
        //   661: lcmp           
        //   662: ifle            717
        //   665: ifeq            715
        //   668: if_icmpeq       704
        //   671: goto            678
        //   674: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   677: athrow         
        //   678: iload           5
        //   680: bipush          89
        //   682: iload           4
        //   684: ifeq            838
        //   687: goto            694
        //   690: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   693: athrow         
        //   694: if_icmpne       834
        //   697: goto            704
        //   700: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: iload           6
        //   706: bipush          101
        //   708: goto            715
        //   711: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   714: athrow         
        //   715: iload           4
        //   717: lload_1        
        //   718: lconst_0       
        //   719: lcmp           
        //   720: iflt            775
        //   723: ifeq            773
        //   726: if_icmpeq       762
        //   729: goto            736
        //   732: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   735: athrow         
        //   736: iload           6
        //   738: bipush          69
        //   740: iload           4
        //   742: ifeq            838
        //   745: goto            752
        //   748: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   751: athrow         
        //   752: if_icmpne       834
        //   755: goto            762
        //   758: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   761: athrow         
        //   762: iload           7
        //   764: bipush          115
        //   766: goto            773
        //   769: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   772: athrow         
        //   773: iload           4
        //   775: lload_1        
        //   776: lconst_0       
        //   777: lcmp           
        //   778: ifle            807
        //   781: ifeq            805
        //   784: if_icmpeq       826
        //   787: goto            794
        //   790: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   793: athrow         
        //   794: iload           7
        //   796: bipush          83
        //   798: goto            805
        //   801: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   804: athrow         
        //   805: iload           4
        //   807: lload_1        
        //   808: lconst_0       
        //   809: lcmp           
        //   810: ifle            840
        //   813: ifeq            838
        //   816: if_icmpne       834
        //   819: goto            826
        //   822: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   829: areturn        
        //   830: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   833: athrow         
        //   834: iload           5
        //   836: bipush          111
        //   838: iload           4
        //   840: ifeq            896
        //   843: if_icmpeq       885
        //   846: goto            853
        //   849: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   852: athrow         
        //   853: iload           5
        //   855: bipush          79
        //   857: iload           4
        //   859: lload_1        
        //   860: lconst_0       
        //   861: lcmp           
        //   862: ifle            898
        //   865: ifeq            896
        //   868: goto            875
        //   871: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   874: athrow         
        //   875: if_icmpne       1560
        //   878: goto            885
        //   881: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   884: athrow         
        //   885: iload           6
        //   887: bipush          102
        //   889: goto            896
        //   892: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   895: athrow         
        //   896: iload           4
        //   898: ifeq            954
        //   901: if_icmpeq       943
        //   904: goto            911
        //   907: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   910: athrow         
        //   911: iload           6
        //   913: bipush          70
        //   915: iload           4
        //   917: lload_1        
        //   918: lconst_0       
        //   919: lcmp           
        //   920: ifle            962
        //   923: ifeq            954
        //   926: goto            933
        //   929: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   932: athrow         
        //   933: if_icmpne       1560
        //   936: goto            943
        //   939: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   942: athrow         
        //   943: iload           7
        //   945: bipush          102
        //   947: goto            954
        //   950: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   953: athrow         
        //   954: lload_1        
        //   955: lconst_0       
        //   956: lcmp           
        //   957: ifle            986
        //   960: iload           4
        //   962: ifeq            986
        //   965: if_icmpeq       989
        //   968: goto            975
        //   971: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: iload           7
        //   977: bipush          70
        //   979: goto            986
        //   982: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   985: athrow         
        //   986: if_icmpne       1560
        //   989: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   992: areturn        
        //   993: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   996: athrow         
        //   997: aload_3        
        //   998: iconst_0       
        //   999: invokevirtual   java/lang/String.charAt:(I)C
        //  1002: istore          5
        //  1004: aload_3        
        //  1005: iconst_1       
        //  1006: invokevirtual   java/lang/String.charAt:(I)C
        //  1009: istore          6
        //  1011: aload_3        
        //  1012: iconst_2       
        //  1013: invokevirtual   java/lang/String.charAt:(I)C
        //  1016: istore          7
        //  1018: aload_3        
        //  1019: iconst_3       
        //  1020: invokevirtual   java/lang/String.charAt:(I)C
        //  1023: istore          8
        //  1025: iload           5
        //  1027: bipush          116
        //  1029: iload           4
        //  1031: ifeq            1087
        //  1034: if_icmpeq       1076
        //  1037: goto            1044
        //  1040: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1043: athrow         
        //  1044: iload           5
        //  1046: bipush          84
        //  1048: iload           4
        //  1050: lload_1        
        //  1051: lconst_0       
        //  1052: lcmp           
        //  1053: iflt            1089
        //  1056: ifeq            1087
        //  1059: goto            1066
        //  1062: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1065: athrow         
        //  1066: if_icmpne       1560
        //  1069: goto            1076
        //  1072: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1075: athrow         
        //  1076: iload           6
        //  1078: bipush          114
        //  1080: goto            1087
        //  1083: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1086: athrow         
        //  1087: iload           4
        //  1089: ifeq            1145
        //  1092: if_icmpeq       1134
        //  1095: goto            1102
        //  1098: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1101: athrow         
        //  1102: iload           6
        //  1104: bipush          82
        //  1106: iload           4
        //  1108: lload_1        
        //  1109: lconst_0       
        //  1110: lcmp           
        //  1111: iflt            1147
        //  1114: ifeq            1145
        //  1117: goto            1124
        //  1120: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1123: athrow         
        //  1124: if_icmpne       1560
        //  1127: goto            1134
        //  1130: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1133: athrow         
        //  1134: iload           7
        //  1136: bipush          117
        //  1138: goto            1145
        //  1141: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1144: athrow         
        //  1145: iload           4
        //  1147: ifeq            1203
        //  1150: if_icmpeq       1192
        //  1153: goto            1160
        //  1156: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1159: athrow         
        //  1160: iload           7
        //  1162: bipush          85
        //  1164: iload           4
        //  1166: lload_1        
        //  1167: lconst_0       
        //  1168: lcmp           
        //  1169: ifle            1211
        //  1172: ifeq            1203
        //  1175: goto            1182
        //  1178: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1181: athrow         
        //  1182: if_icmpne       1560
        //  1185: goto            1192
        //  1188: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1191: athrow         
        //  1192: iload           8
        //  1194: bipush          101
        //  1196: goto            1203
        //  1199: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1202: athrow         
        //  1203: lload_1        
        //  1204: lconst_0       
        //  1205: lcmp           
        //  1206: iflt            1235
        //  1209: iload           4
        //  1211: ifeq            1235
        //  1214: if_icmpeq       1238
        //  1217: goto            1224
        //  1220: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1223: athrow         
        //  1224: iload           8
        //  1226: bipush          69
        //  1228: goto            1235
        //  1231: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1234: athrow         
        //  1235: if_icmpne       1560
        //  1238: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //  1241: areturn        
        //  1242: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1245: athrow         
        //  1246: aload_3        
        //  1247: iconst_0       
        //  1248: invokevirtual   java/lang/String.charAt:(I)C
        //  1251: istore          5
        //  1253: aload_3        
        //  1254: iconst_1       
        //  1255: invokevirtual   java/lang/String.charAt:(I)C
        //  1258: istore          6
        //  1260: aload_3        
        //  1261: iconst_2       
        //  1262: invokevirtual   java/lang/String.charAt:(I)C
        //  1265: istore          7
        //  1267: aload_3        
        //  1268: iconst_3       
        //  1269: invokevirtual   java/lang/String.charAt:(I)C
        //  1272: istore          8
        //  1274: aload_3        
        //  1275: iconst_4       
        //  1276: invokevirtual   java/lang/String.charAt:(I)C
        //  1279: istore          9
        //  1281: iload           5
        //  1283: bipush          102
        //  1285: iload           4
        //  1287: ifeq            1343
        //  1290: if_icmpeq       1332
        //  1293: goto            1300
        //  1296: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1299: athrow         
        //  1300: iload           5
        //  1302: bipush          70
        //  1304: iload           4
        //  1306: lload_1        
        //  1307: lconst_0       
        //  1308: lcmp           
        //  1309: iflt            1345
        //  1312: ifeq            1343
        //  1315: goto            1322
        //  1318: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1321: athrow         
        //  1322: if_icmpne       1560
        //  1325: goto            1332
        //  1328: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1331: athrow         
        //  1332: iload           6
        //  1334: bipush          97
        //  1336: goto            1343
        //  1339: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1342: athrow         
        //  1343: iload           4
        //  1345: ifeq            1401
        //  1348: if_icmpeq       1390
        //  1351: goto            1358
        //  1354: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1357: athrow         
        //  1358: iload           6
        //  1360: bipush          65
        //  1362: iload           4
        //  1364: lload_1        
        //  1365: lconst_0       
        //  1366: lcmp           
        //  1367: ifle            1403
        //  1370: ifeq            1401
        //  1373: goto            1380
        //  1376: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1379: athrow         
        //  1380: if_icmpne       1560
        //  1383: goto            1390
        //  1386: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1389: athrow         
        //  1390: iload           7
        //  1392: bipush          108
        //  1394: goto            1401
        //  1397: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1400: athrow         
        //  1401: iload           4
        //  1403: ifeq            1459
        //  1406: if_icmpeq       1448
        //  1409: goto            1416
        //  1412: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1415: athrow         
        //  1416: iload           7
        //  1418: bipush          76
        //  1420: iload           4
        //  1422: lload_1        
        //  1423: lconst_0       
        //  1424: lcmp           
        //  1425: iflt            1461
        //  1428: ifeq            1459
        //  1431: goto            1438
        //  1434: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1437: athrow         
        //  1438: if_icmpne       1560
        //  1441: goto            1448
        //  1444: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1447: athrow         
        //  1448: iload           8
        //  1450: bipush          115
        //  1452: goto            1459
        //  1455: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1458: athrow         
        //  1459: iload           4
        //  1461: ifeq            1517
        //  1464: if_icmpeq       1506
        //  1467: goto            1474
        //  1470: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1473: athrow         
        //  1474: iload           8
        //  1476: bipush          83
        //  1478: iload           4
        //  1480: lload_1        
        //  1481: lconst_0       
        //  1482: lcmp           
        //  1483: iflt            1525
        //  1486: ifeq            1517
        //  1489: goto            1496
        //  1492: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1495: athrow         
        //  1496: if_icmpne       1560
        //  1499: goto            1506
        //  1502: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1505: athrow         
        //  1506: iload           9
        //  1508: bipush          101
        //  1510: goto            1517
        //  1513: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1516: athrow         
        //  1517: lload_1        
        //  1518: lconst_0       
        //  1519: lcmp           
        //  1520: ifle            1549
        //  1523: iload           4
        //  1525: ifeq            1549
        //  1528: if_icmpeq       1552
        //  1531: goto            1538
        //  1534: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1537: athrow         
        //  1538: iload           9
        //  1540: bipush          69
        //  1542: goto            1549
        //  1545: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1548: athrow         
        //  1549: if_icmpne       1560
        //  1552: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //  1555: areturn        
        //  1556: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1559: athrow         
        //  1560: aconst_null    
        //  1561: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     44     47     51     Ljava/lang/IllegalArgumentException;
        //  36     55     55     59     Ljava/lang/IllegalArgumentException;
        //  60     74     77     81     Ljava/lang/IllegalArgumentException;
        //  71     83     83     87     Ljava/lang/IllegalArgumentException;
        //  88     132    132    136    Ljava/lang/IllegalArgumentException;
        //  96     141    144    148    Ljava/lang/IllegalArgumentException;
        //  150    168    171    175    Ljava/lang/IllegalArgumentException;
        //  165    179    182    186    Ljava/lang/IllegalArgumentException;
        //  186    200    203    207    Ljava/lang/IllegalArgumentException;
        //  197    211    214    218    Ljava/lang/IllegalArgumentException;
        //  218    232    235    239    Ljava/lang/IllegalArgumentException;
        //  229    243    246    250    Ljava/lang/IllegalArgumentException;
        //  250    264    267    271    Ljava/lang/IllegalArgumentException;
        //  261    275    275    279    Ljava/lang/IllegalArgumentException;
        //  283    297    300    304    Ljava/lang/IllegalArgumentException;
        //  294    308    311    315    Ljava/lang/IllegalArgumentException;
        //  315    329    332    336    Ljava/lang/IllegalArgumentException;
        //  326    340    343    347    Ljava/lang/IllegalArgumentException;
        //  347    361    364    368    Ljava/lang/IllegalArgumentException;
        //  358    372    375    379    Ljava/lang/IllegalArgumentException;
        //  379    386    386    390    Ljava/lang/IllegalArgumentException;
        //  404    422    425    429    Ljava/lang/IllegalArgumentException;
        //  419    438    441    445    Ljava/lang/IllegalArgumentException;
        //  429    448    451    455    Ljava/lang/IllegalArgumentException;
        //  445    459    462    466    Ljava/lang/IllegalArgumentException;
        //  466    480    483    487    Ljava/lang/IllegalArgumentException;
        //  477    491    494    498    Ljava/lang/IllegalArgumentException;
        //  498    512    515    519    Ljava/lang/IllegalArgumentException;
        //  509    523    523    527    Ljava/lang/IllegalArgumentException;
        //  531    539    542    546    Ljava/lang/IllegalArgumentException;
        //  536    561    564    568    Ljava/lang/IllegalArgumentException;
        //  546    571    574    578    Ljava/lang/IllegalArgumentException;
        //  568    582    585    589    Ljava/lang/IllegalArgumentException;
        //  589    603    606    610    Ljava/lang/IllegalArgumentException;
        //  600    614    617    621    Ljava/lang/IllegalArgumentException;
        //  621    628    628    632    Ljava/lang/IllegalArgumentException;
        //  653    671    674    678    Ljava/lang/IllegalArgumentException;
        //  668    687    690    694    Ljava/lang/IllegalArgumentException;
        //  678    697    700    704    Ljava/lang/IllegalArgumentException;
        //  694    708    711    715    Ljava/lang/IllegalArgumentException;
        //  715    729    732    736    Ljava/lang/IllegalArgumentException;
        //  726    745    748    752    Ljava/lang/IllegalArgumentException;
        //  736    755    758    762    Ljava/lang/IllegalArgumentException;
        //  752    766    769    773    Ljava/lang/IllegalArgumentException;
        //  773    787    790    794    Ljava/lang/IllegalArgumentException;
        //  784    798    801    805    Ljava/lang/IllegalArgumentException;
        //  805    819    822    826    Ljava/lang/IllegalArgumentException;
        //  816    830    830    834    Ljava/lang/IllegalArgumentException;
        //  838    846    849    853    Ljava/lang/IllegalArgumentException;
        //  843    868    871    875    Ljava/lang/IllegalArgumentException;
        //  853    878    881    885    Ljava/lang/IllegalArgumentException;
        //  875    889    892    896    Ljava/lang/IllegalArgumentException;
        //  896    904    907    911    Ljava/lang/IllegalArgumentException;
        //  901    926    929    933    Ljava/lang/IllegalArgumentException;
        //  911    936    939    943    Ljava/lang/IllegalArgumentException;
        //  933    947    950    954    Ljava/lang/IllegalArgumentException;
        //  954    968    971    975    Ljava/lang/IllegalArgumentException;
        //  965    979    982    986    Ljava/lang/IllegalArgumentException;
        //  986    993    993    997    Ljava/lang/IllegalArgumentException;
        //  1025   1037   1040   1044   Ljava/lang/IllegalArgumentException;
        //  1034   1059   1062   1066   Ljava/lang/IllegalArgumentException;
        //  1044   1069   1072   1076   Ljava/lang/IllegalArgumentException;
        //  1066   1080   1083   1087   Ljava/lang/IllegalArgumentException;
        //  1087   1095   1098   1102   Ljava/lang/IllegalArgumentException;
        //  1092   1117   1120   1124   Ljava/lang/IllegalArgumentException;
        //  1102   1127   1130   1134   Ljava/lang/IllegalArgumentException;
        //  1124   1138   1141   1145   Ljava/lang/IllegalArgumentException;
        //  1145   1153   1156   1160   Ljava/lang/IllegalArgumentException;
        //  1150   1175   1178   1182   Ljava/lang/IllegalArgumentException;
        //  1160   1185   1188   1192   Ljava/lang/IllegalArgumentException;
        //  1182   1196   1199   1203   Ljava/lang/IllegalArgumentException;
        //  1203   1217   1220   1224   Ljava/lang/IllegalArgumentException;
        //  1214   1228   1231   1235   Ljava/lang/IllegalArgumentException;
        //  1235   1242   1242   1246   Ljava/lang/IllegalArgumentException;
        //  1281   1293   1296   1300   Ljava/lang/IllegalArgumentException;
        //  1290   1315   1318   1322   Ljava/lang/IllegalArgumentException;
        //  1300   1325   1328   1332   Ljava/lang/IllegalArgumentException;
        //  1322   1336   1339   1343   Ljava/lang/IllegalArgumentException;
        //  1343   1351   1354   1358   Ljava/lang/IllegalArgumentException;
        //  1348   1373   1376   1380   Ljava/lang/IllegalArgumentException;
        //  1358   1383   1386   1390   Ljava/lang/IllegalArgumentException;
        //  1380   1394   1397   1401   Ljava/lang/IllegalArgumentException;
        //  1401   1409   1412   1416   Ljava/lang/IllegalArgumentException;
        //  1406   1431   1434   1438   Ljava/lang/IllegalArgumentException;
        //  1416   1441   1444   1448   Ljava/lang/IllegalArgumentException;
        //  1438   1452   1455   1459   Ljava/lang/IllegalArgumentException;
        //  1459   1467   1470   1474   Ljava/lang/IllegalArgumentException;
        //  1464   1489   1492   1496   Ljava/lang/IllegalArgumentException;
        //  1474   1499   1502   1506   Ljava/lang/IllegalArgumentException;
        //  1496   1510   1513   1517   Ljava/lang/IllegalArgumentException;
        //  1517   1531   1534   1538   Ljava/lang/IllegalArgumentException;
        //  1528   1542   1545   1549   Ljava/lang/IllegalArgumentException;
        //  1549   1556   1556   1560   Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0429:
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
    
    public static Boolean Vulcan_J(final Object[] p0) {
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
        //    17: lstore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/String;
        //    32: astore_1       
        //    33: dup            
        //    34: iconst_4       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/String;
        //    39: astore          4
        //    41: pop            
        //    42: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    45: lload           5
        //    47: lxor           
        //    48: lstore          5
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    53: istore          7
        //    55: aload_3        
        //    56: iload           7
        //    58: ifne            152
        //    61: ifnonnull       151
        //    64: goto            71
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: aload_2        
        //    72: iload           7
        //    74: lload           5
        //    76: lconst_0       
        //    77: lcmp           
        //    78: iflt            119
        //    81: ifne            110
        //    84: goto            91
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: ifnonnull       109
        //    94: goto            101
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   104: areturn        
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload_1        
        //   110: lload           5
        //   112: lconst_0       
        //   113: lcmp           
        //   114: ifle            142
        //   117: iload           7
        //   119: ifne            142
        //   122: ifnonnull       140
        //   125: goto            132
        //   128: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   135: areturn        
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           4
        //   142: ifnonnull       236
        //   145: aconst_null    
        //   146: areturn        
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_3        
        //   152: aload_2        
        //   153: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   156: iload           7
        //   158: lload           5
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            200
        //   165: ifne            191
        //   168: ifeq            186
        //   171: goto            178
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: getstatic       java/lang/Boolean.TRUE:Ljava/lang/Boolean;
        //   181: areturn        
        //   182: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: aload_3        
        //   187: aload_1        
        //   188: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   191: lload           5
        //   193: lconst_0       
        //   194: lcmp           
        //   195: ifle            227
        //   198: iload           7
        //   200: ifne            227
        //   203: ifeq            221
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: getstatic       java/lang/Boolean.FALSE:Ljava/lang/Boolean;
        //   216: areturn        
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: aload_3        
        //   222: aload           4
        //   224: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   227: ifeq            236
        //   230: aconst_null    
        //   231: areturn        
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: new             Ljava/lang/IllegalArgumentException;
        //   239: dup            
        //   240: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //   243: bipush          7
        //   245: aaload         
        //   246: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   249: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  55     64     67     71     Ljava/lang/IllegalArgumentException;
        //  61     84     87     91     Ljava/lang/IllegalArgumentException;
        //  71     94     97     101    Ljava/lang/IllegalArgumentException;
        //  91     105    105    109    Ljava/lang/IllegalArgumentException;
        //  110    125    128    132    Ljava/lang/IllegalArgumentException;
        //  122    136    136    140    Ljava/lang/IllegalArgumentException;
        //  142    147    147    151    Ljava/lang/IllegalArgumentException;
        //  152    171    174    178    Ljava/lang/IllegalArgumentException;
        //  168    182    182    186    Ljava/lang/IllegalArgumentException;
        //  191    206    209    213    Ljava/lang/IllegalArgumentException;
        //  203    217    217    221    Ljava/lang/IllegalArgumentException;
        //  227    232    232    236    Ljava/lang/IllegalArgumentException;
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
    
    public static boolean Vulcan_O(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_eX.a ^ longValue;
        return Vulcan_g(new Object[] { new Long(n ^ 0x11B20DB7414L), Vulcan_y(new Object[] { s, new Long(n ^ 0x5BC3C3860F3AL) }) });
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
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore_2       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/String;
        //    22: astore_1       
        //    23: dup            
        //    24: iconst_3       
        //    25: aaload         
        //    26: checkcast       Ljava/lang/Long;
        //    29: invokevirtual   java/lang/Long.longValue:()J
        //    32: lstore_3       
        //    33: pop            
        //    34: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    37: lload_3        
        //    38: lxor           
        //    39: lstore_3       
        //    40: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    43: istore          6
        //    45: aload           5
        //    47: iload           6
        //    49: ifeq            109
        //    52: ifnonnull       107
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_2        
        //    63: lload_3        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            98
        //    69: iload           6
        //    71: ifeq            98
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: ifnonnull       97
        //    84: goto            91
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: iconst_1       
        //    92: ireturn        
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: ifnonnull       163
        //   101: iconst_0       
        //   102: ireturn        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload           5
        //   109: aload_2        
        //   110: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   113: iload           6
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: ifle            148
        //   121: ifeq            146
        //   124: ifeq            140
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: iconst_1       
        //   135: ireturn        
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           5
        //   142: aload_1        
        //   143: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   146: iload           6
        //   148: ifeq            162
        //   151: ifeq            163
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: iconst_0       
        //   162: ireturn        
        //   163: new             Ljava/lang/IllegalArgumentException;
        //   166: dup            
        //   167: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //   170: bipush          19
        //   172: aaload         
        //   173: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   176: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  45     55     58     62     Ljava/lang/IllegalArgumentException;
        //  52     74     77     81     Ljava/lang/IllegalArgumentException;
        //  62     84     87     91     Ljava/lang/IllegalArgumentException;
        //  81     93     93     97     Ljava/lang/IllegalArgumentException;
        //  98     103    103    107    Ljava/lang/IllegalArgumentException;
        //  109    127    130    134    Ljava/lang/IllegalArgumentException;
        //  124    136    136    140    Ljava/lang/IllegalArgumentException;
        //  146    154    157    161    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0062:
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
    
    public static String Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long value = Vulcan_eX.a ^ longValue ^ 0x34C9C1CFE60BL;
        final Boolean b2 = b;
        final String[] b3 = Vulcan_eX.b;
        return Vulcan_K(new Object[] { b2, b3[1], b3[13], null, new Long(value) });
    }
    
    public static String Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long value = Vulcan_eX.a ^ longValue ^ 0x334EC90641F8L;
        final Boolean b2 = b;
        final String[] b3 = Vulcan_eX.b;
        return Vulcan_K(new Object[] { b2, b3[3], b3[17], null, new Long(value) });
    }
    
    public static String Vulcan_t(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final long value = Vulcan_eX.a ^ (long)array[1] ^ 0x6BFD97B0AFE1L;
        final Boolean b2 = b;
        final String[] b3 = Vulcan_eX.b;
        return Vulcan_K(new Object[] { b2, b3[9], b3[2], null, new Long(value) });
    }
    
    public static String Vulcan_K(final Object[] array) {
        final Boolean b = (Boolean)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final String s3 = (String)array[3];
        final long n = Vulcan_eX.a ^ (long)array[4];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0078: {
            Label_0077: {
                Boolean b2;
                try {
                    final Boolean b3;
                    b2 = (b3 = b);
                    if (!vulcan_t) {
                        break Label_0078;
                    }
                    if (b2 == null) {
                        return s3;
                    }
                    break Label_0077;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b2 == null) {
                        return s3;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            Boolean b3 = b;
            try {
                if (b3) {
                    return s;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return s2;
    }
    
    public static String Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long value = Vulcan_eX.a ^ longValue ^ 0x1E99A7795F8FL;
        final boolean value2 = booleanValue;
        final String[] b = Vulcan_eX.b;
        return Vulcan_W(new Object[] { new Boolean(value2), b[5], b[10], new Long(value) });
    }
    
    public static String Vulcan_u(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long value = Vulcan_eX.a ^ (long)array[1] ^ 0x7CAE1B9F67E8L;
        final boolean value2 = booleanValue;
        final String[] b = Vulcan_eX.b;
        return Vulcan_W(new Object[] { new Boolean(value2), b[22], b[14], new Long(value) });
    }
    
    public static String Vulcan_e(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long value = Vulcan_eX.a ^ (long)array[1] ^ 0xB4B8CB1068CL;
        final boolean value2 = booleanValue;
        final String[] b = Vulcan_eX.b;
        return Vulcan_W(new Object[] { new Boolean(value2), b[15], b[20], new Long(value) });
    }
    
    public static String Vulcan_W(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final String s = (String)array[1];
        final String s2 = (String)array[2];
        final long n = Vulcan_eX.a ^ (long)array[3];
        try {
            if (booleanValue) {
                return s;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return s2;
    }
    
    public static boolean Vulcan_i(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_eX.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_3        
        //    31: iload           4
        //    33: ifeq            65
        //    36: ifnonnull       64
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //    53: bipush          6
        //    55: aaload         
        //    56: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    59: athrow         
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload_3        
        //    65: arraylength    
        //    66: iload           4
        //    68: ifeq            100
        //    71: ifne            99
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: new             Ljava/lang/IllegalArgumentException;
        //    84: dup            
        //    85: getstatic       ac/vulcan/anticheat/Vulcan_eX.b:[Ljava/lang/String;
        //    88: bipush          8
        //    90: aaload         
        //    91: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    94: athrow         
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: iconst_0       
        //   100: istore          5
        //   102: iconst_0       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_3        
        //   108: arraylength    
        //   109: if_icmpge       217
        //   112: aload_3        
        //   113: iload           6
        //   115: baload         
        //   116: iload           4
        //   118: lload_1        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            227
        //   124: ifeq            225
        //   127: iload           4
        //   129: lload_1        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            159
        //   135: ifeq            157
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifeq            209
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: iload           5
        //   157: iload           4
        //   159: lload_1        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: iflt            169
        //   165: ifeq            208
        //   168: iconst_1       
        //   169: if_icmpge       200
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: iinc            5, 1
        //   182: iload           4
        //   184: lload_1        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            214
        //   190: ifne            209
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iconst_0       
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: ireturn        
        //   209: iinc            6, 1
        //   212: iload           4
        //   214: ifne            105
        //   217: lload_1        
        //   218: lconst_0       
        //   219: lcmp           
        //   220: iflt            112
        //   223: iload           5
        //   225: iload           4
        //   227: lload_1        
        //   228: lconst_0       
        //   229: lcmp           
        //   230: iflt            237
        //   233: ifeq            255
        //   236: iconst_1       
        //   237: if_icmpne       258
        //   240: goto            247
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: iconst_1       
        //   248: goto            255
        //   251: invokestatic    ac/vulcan/anticheat/Vulcan_eX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   254: athrow         
        //   255: goto            259
        //   258: iconst_0       
        //   259: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     60     60     64     Ljava/lang/IllegalArgumentException;
        //  65     74     77     81     Ljava/lang/IllegalArgumentException;
        //  71     95     95     99     Ljava/lang/IllegalArgumentException;
        //  112    138    141    145    Ljava/lang/IllegalArgumentException;
        //  127    148    151    155    Ljava/lang/IllegalArgumentException;
        //  157    172    175    179    Ljava/lang/IllegalArgumentException;
        //  168    193    196    200    Ljava/lang/IllegalArgumentException;
        //  179    201    204    208    Ljava/lang/IllegalArgumentException;
        //  225    240    243    247    Ljava/lang/IllegalArgumentException;
        //  236    248    251    255    Ljava/lang/IllegalArgumentException;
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
    
    public static Boolean Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean[] array2 = (Boolean[])array[1];
        final long n = Vulcan_eX.a ^ longValue;
        final long value = n ^ 0x1559F2E51C92L;
        final long value2 = n ^ 0x59DBDF2DF189L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0081: {
            Label_0062: {
                Boolean[] array3;
                try {
                    final Boolean[] array4;
                    array3 = (array4 = array2);
                    if (vulcan_P) {
                        break Label_0081;
                    }
                    if (array3 == null) {
                        break Label_0062;
                    }
                    break Label_0062;
                }
                catch (final NullPointerException ex) {
                    throw a(ex);
                }
                try {
                    if (array3 == null) {
                        throw new IllegalArgumentException(Vulcan_eX.b[16]);
                    }
                }
                catch (final NullPointerException ex2) {
                    throw a(ex2);
                }
            }
            Boolean[] array4 = array2;
            try {
                if (array4.length == 0) {
                    throw new IllegalArgumentException(Vulcan_eX.b[4]);
                }
            }
            catch (final NullPointerException ex3) {
                throw a(ex3);
            }
        }
        boolean[] vulcan_G;
        try {
            vulcan_G = Vulcan_B.Vulcan_G(new Object[] { new Long(value), array2 });
        }
        catch (final NullPointerException ex4) {
            throw new IllegalArgumentException(Vulcan_eX.b[21]);
        }
        try {
            if (Vulcan_i(new Object[] { new Long(value2), vulcan_G })) {
                return Boolean.TRUE;
            }
        }
        catch (final NullPointerException ex5) {
            throw a(ex5);
        }
        return Boolean.FALSE;
    }
    
    static {
        a = Vulcan_a.a(-8946124860164564624L, -5738768679595805724L, null).a(7093387957774L);
        final String[] b2 = new String[23];
        int n = 0;
        final String s;
        final int length = (s = "B,\\\n\u0002aws#\\XkkjrdWE?/nw0ZBkjjb,\\Xk|ss'PL\"jg62XF>j\u0004b6LO\u0002x+\u0002y*\u000eW6KK2/jed\\G;{z\u0004b6LO\u001aB,\\\n\n}qw=\u0019G>|w6*V^kmf6*LF',B,\\\n\u0018{q\u007f*^\n/fg6*V^kbbb'Q\n*az67IO(fe\u007f!]\n=noc!\u000eW6KK2/jed\\G;{z\u0003o!J\u0005p%UY.-B,\\\n\u0002aws#\\XkkjrdWE?/nw0ZBknmodJZ.ljp-\\Nkybz1\\0B,\\\n\u0002aws#\\XkkjrdWE?/nw0ZBkjjb,\\Xk|ss'PL\"jg62XF>j\u0005p%UY.\u0003y\"_\u0003o!J\u001aB,\\\n\n}qw=\u0019G>|w6*V^kmf6*LF'\u0003y\"_-B,\\\n\u0002aws#\\XkkjrdWE?/nw0ZBknmodJZ.ljp-\\Nkybz1\\/B,\\\n\u0018{q\u007f*^\n/fg6*V^kbbb'Q\n.fw~!K\n8\u007ffu-_C.k#`%U_.\u0002x+").length();
        int char1 = 48;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 122);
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
                            case 0 -> 108;
                            case 1 -> 62;
                            case 2 -> 67;
                            case 3 -> 80;
                            case 4 -> 49;
                            case 5 -> 117;
                            default -> 121;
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
        final int length3 = (s3 = "o\u0001q'\u0007P\\Z\u00104j\u0013QZ\u001b\u0007{sFAAU\u001dun\b\u0002OU\u00104i\u0013NB\u001b\fxb\u000bG@O\u001a\u0002T\u0007").length();
        int char2 = 44;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 87);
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
                            case 0 -> 108;
                            case 1 -> 62;
                            case 2 -> 67;
                            case 3 -> 80;
                            case 4 -> 49;
                            case 5 -> 117;
                            default -> 121;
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
