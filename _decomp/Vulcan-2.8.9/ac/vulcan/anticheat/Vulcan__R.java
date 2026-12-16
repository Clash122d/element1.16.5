// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.Vulcan_u;
import java.lang.reflect.Modifier;
import java.lang.reflect.Member;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

abstract class Vulcan__r
{
    private static final int Vulcan_s = 7;
    private static final Method Vulcan_Y;
    private static final Class[] Vulcan_i;
    static /* synthetic */ Class Vulcan_f;
    private static final long a;
    
    static void Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final AccessibleObject accessibleObject = (AccessibleObject)array[1];
        final long n = Vulcan__r.a ^ longValue;
        final long value = n ^ 0x5734E4E9F83FL;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        AccessibleObject accessibleObject4 = null;
        Label_0080: {
            Label_0079: {
                AccessibleObject accessibleObject3 = null;
                Label_0056: {
                    try {
                        final AccessibleObject accessibleObject2 = accessibleObject3 = (accessibleObject4 = accessibleObject);
                        if (vulcan_B == null) {
                            break Label_0056;
                        }
                        if (accessibleObject2 == null) {
                            return;
                        }
                    }
                    catch (final SecurityException ex) {
                        throw a(ex);
                    }
                    accessibleObject4 = (accessibleObject3 = accessibleObject);
                    try {
                        if (vulcan_B == null) {
                            break Label_0080;
                        }
                        final boolean b = accessibleObject3.isAccessible();
                        if (b) {
                            return;
                        }
                        break Label_0079;
                    }
                    catch (final SecurityException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final boolean b = accessibleObject3.isAccessible();
                    if (b) {
                        return;
                    }
                }
                catch (final SecurityException ex3) {
                    throw a(ex3);
                }
            }
            accessibleObject4 = accessibleObject;
        }
        final Member member = (Member)accessibleObject4;
        Label_0172: {
            boolean b3 = false;
            Label_0116: {
                boolean b2;
                try {
                    b2 = (b3 = Modifier.isPublic(member.getModifiers()));
                    if (n <= 0L || vulcan_B == null) {
                        break Label_0172;
                    }
                    if (b2) {
                        break Label_0116;
                    }
                    return;
                }
                catch (final SecurityException ex4) {
                    throw a(ex4);
                }
                try {
                    if (!b2) {
                        return;
                    }
                    b3 = Vulcan_N(new Object[] { new Long(value), new Integer(member.getDeclaringClass().getModifiers()) });
                }
                catch (final SecurityException ex5) {
                    throw a(ex5);
                }
            }
            try {
                if (b3) {
                    final AccessibleObject accessibleObject5 = accessibleObject;
                    final boolean b4 = true;
                    accessibleObject5.setAccessible(b4);
                }
                return;
            }
            catch (final ClassCastException ex6) {
                throw a(ex6);
            }
        }
        try {
            final AccessibleObject accessibleObject5 = accessibleObject;
            final boolean b4 = true;
            accessibleObject5.setAccessible(b4);
        }
        catch (final SecurityException ex7) {}
    }
    
    static boolean Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan__r.a ^ longValue;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        int n2 = 0;
        Label_0056: {
            try {
                n2 = (intValue & 0x7);
                if (vulcan_B == null) {
                    return n2 != 0;
                }
                if (n2 != 0) {
                    break Label_0056;
                }
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            return n2 != 0;
        }
        return n2 != 0;
    }
    
    static boolean Vulcan_b(final Object[] array) {
        final Member member = (Member)array[0];
        final long n = Vulcan__r.a ^ (long)array[1];
        final long value = n ^ 0x4DE5EFE24526L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Label_0122: {
            boolean public1 = false;
            boolean vulcan_D = false;
            String[] array2 = null;
            Label_0085: {
                boolean b = false;
                Label_0056: {
                    Member member2;
                    try {
                        member2 = member;
                        if (vulcan_B == null) {
                            break Label_0056;
                        }
                        if (member2 == null) {
                            return false;
                        }
                    }
                    catch (final SecurityException ex) {
                        throw a(ex);
                    }
                    try {
                        b = (vulcan_D = (public1 = Modifier.isPublic(member2.getModifiers())));
                        array2 = vulcan_B;
                        if (n < 0L) {
                            break Label_0122;
                        }
                        if (array2 == null) {
                            break Label_0122;
                        }
                        if (b) {
                            break Label_0085;
                        }
                        return false;
                    }
                    catch (final SecurityException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (!b) {
                        return false;
                    }
                    public1 = (vulcan_D = Vulcan_D(new Object[] { member, new Long(value) }));
                }
                catch (final SecurityException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (array2 == null) {
                    return public1;
                }
                if (vulcan_D) {
                    return false;
                }
            }
            catch (final SecurityException ex4) {
                throw a(ex4);
            }
        }
        return true;
        public1 = false;
        return public1;
    }
    
    static boolean Vulcan_D(final Object[] array) {
        final Member obj = (Member)array[0];
        final long n = Vulcan__r.a ^ (long)array[1];
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Label_0056: {
            try {
                final Object o;
                final Method method = (Method)(o = Vulcan__r.Vulcan_Y);
                if (vulcan_B == null) {
                    break Label_0056;
                }
                if (method == null) {
                    return false;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final Object o = Vulcan__r.Vulcan_Y.invoke(obj, (Object[])null);
                return (boolean)o;
            }
            catch (final Exception ex2) {}
        }
        return false;
    }
    
    static int Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Class[] array2 = (Class[])array[1];
        final Class[] array3 = (Class[])array[2];
        final Class[] array4 = (Class[])array[3];
        final long n = Vulcan__r.a ^ longValue ^ 0x6288C08317EL;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        final float vulcan_C = Vulcan_C(new Object[] { array4, array2, new Long(n) });
        final String[] array5 = vulcan_B;
        final float vulcan_C2 = Vulcan_C(new Object[] { array4, array3, new Long(n) });
        Label_0165: {
            Label_0152: {
                float n2;
                try {
                    final float n4;
                    final float n3;
                    n2 = (n3 = (n4 = fcmpg(vulcan_C, vulcan_C2)));
                    if (array5 == null) {
                        break Label_0165;
                    }
                    if (n2 < 0) {
                        break Label_0152;
                    }
                    break Label_0152;
                }
                catch (final SecurityException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < 0) {
                        final float n4 = -1;
                        return (int)n4;
                    }
                }
                catch (final SecurityException ex2) {
                    throw a(ex2);
                }
            }
            float n3;
            float n4 = n3 = fcmpg(vulcan_C2, vulcan_C);
            try {
                if (array5 == null) {
                    return (int)n4;
                }
                if (n3 >= 0) {
                    return 0;
                }
            }
            catch (final SecurityException ex3) {
                throw a(ex3);
            }
        }
        float n4 = 1;
        return (int)n4;
        n4 = 0;
        return (int)n4;
    }
    
    private static float Vulcan_C(final Object[] array) {
        final Class[] array2 = (Class[])array[0];
        final Class[] array3 = (Class[])array[1];
        final long n = Vulcan__r.a ^ (long)array[2];
        final long value = n ^ 0x78F23E1B33EEL;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        float n2 = 0.0f;
        int i = 0;
        final String[] array4 = vulcan_B;
        float n3 = 0.0f;
        while (i < array2.length) {
            final Class clazz = array2[i];
            final Class clazz2 = array3[i];
            if (n > 0L) {
                n3 = n2 + Vulcan_m(new Object[] { clazz, clazz2, new Long(value) });
                if (array4 == null) {
                    return n3;
                }
                n2 = n3;
                ++i;
            }
            if (array4 == null) {
                break;
            }
        }
        return n3;
    }
    
    private static float Vulcan_m(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Class;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore_3       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan__r.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          3734145765712
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          139429912046316
        //    44: lxor           
        //    45: lstore          7
        //    47: pop2           
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    51: astore          9
        //    53: aload_2        
        //    54: aload           9
        //    56: ifnull          80
        //    59: invokevirtual   java/lang/Class.isPrimitive:()Z
        //    62: ifeq            118
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_1        
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: aload_2        
        //    81: lload           7
        //    83: dup2_x2        
        //    84: pop2           
        //    85: iconst_3       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x1         
        //    90: swap           
        //    91: iconst_2       
        //    92: swap           
        //    93: aastore        
        //    94: dup_x1         
        //    95: swap           
        //    96: iconst_1       
        //    97: swap           
        //    98: aastore        
        //    99: dup_x2         
        //   100: dup_x2         
        //   101: pop            
        //   102: new             Ljava/lang/Long;
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokespecial   java/lang/Long.<init>:(J)V
        //   111: iconst_0       
        //   112: swap           
        //   113: aastore        
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_U:([Ljava/lang/Object;)F
        //   117: freturn        
        //   118: fconst_0       
        //   119: fstore          10
        //   121: aload_1        
        //   122: ifnull          293
        //   125: aload_2        
        //   126: aload           9
        //   128: lload_3        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: ifle            139
        //   134: ifnull          300
        //   137: aload           9
        //   139: ifnull          300
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   148: athrow         
        //   149: aload_1        
        //   150: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   153: ifne            293
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   162: athrow         
        //   163: aload_2        
        //   164: aload           9
        //   166: ifnull          287
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: lload_3        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: ifle            284
        //   182: invokevirtual   java/lang/Class.isInterface:()Z
        //   185: ifeq            277
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: lload_3        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: iflt            288
        //   201: aload_1        
        //   202: aload           9
        //   204: ifnull          287
        //   207: goto            214
        //   210: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   213: athrow         
        //   214: lload           5
        //   216: aload_2        
        //   217: iconst_3       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x1         
        //   222: swap           
        //   223: iconst_2       
        //   224: swap           
        //   225: aastore        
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
        //   241: dup_x1         
        //   242: swap           
        //   243: iconst_0       
        //   244: swap           
        //   245: aastore        
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_F:([Ljava/lang/Object;)Z
        //   249: ifeq            277
        //   252: goto            259
        //   255: invokestatic    ac/vulcan/anticheat/Vulcan__r.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   258: athrow         
        //   259: fload           10
        //   261: ldc             0.25
        //   263: fadd           
        //   264: fstore          10
        //   266: lload_3        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            283
        //   272: aload           9
        //   274: ifnonnull       293
        //   277: fload           10
        //   279: fconst_1       
        //   280: fadd           
        //   281: fstore          10
        //   283: aload_1        
        //   284: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   287: astore_1       
        //   288: aload           9
        //   290: ifnonnull       121
        //   293: lload_3        
        //   294: lconst_0       
        //   295: lcmp           
        //   296: ifle            310
        //   299: aload_1        
        //   300: ifnonnull       310
        //   303: fload           10
        //   305: ldc             1.5
        //   307: fadd           
        //   308: fstore          10
        //   310: fload           10
        //   312: freturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  53     65     68     72     Ljava/lang/SecurityException;
        //  59     73     76     80     Ljava/lang/SecurityException;
        //  125    142    145    149    Ljava/lang/SecurityException;
        //  137    156    159    163    Ljava/lang/SecurityException;
        //  149    169    172    176    Ljava/lang/SecurityException;
        //  163    188    191    195    Ljava/lang/SecurityException;
        //  176    207    210    214    Ljava/lang/SecurityException;
        //  195    252    255    259    Ljava/lang/SecurityException;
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
    
    private static float Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final Class clazz2 = (Class)array[2];
        final long n = Vulcan__r.a ^ longValue;
        float n2 = 0.0f;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Class vulcan_Z = clazz;
        final String[] array2 = vulcan_B;
        int primitive = 0;
        Label_0089: {
            Label_0088: {
                try {
                    final int n3 = primitive = (vulcan_Z.isPrimitive() ? 1 : 0);
                    if (array2 == null) {
                        break Label_0089;
                    }
                    if (n3 != 0) {
                        break Label_0088;
                    }
                }
                catch (final SecurityException ex) {
                    throw a(ex);
                }
                n2 += 0.1f;
                vulcan_Z = Vulcan_H.Vulcan_Z(new Object[] { vulcan_Z });
            }
            primitive = 0;
        }
        int n4 = primitive;
        float n5 = 0.0f;
    Label_0129_Outer:
        while (true) {
            while (true) {
                Label_0178: {
                    if (vulcan_Z == clazz2) {
                        break Label_0178;
                    }
                    String[] array3 = null;
                    Label_0173: {
                        Label_0170: {
                            try {
                                if (n4 >= Vulcan__r.Vulcan_i.length) {
                                    break Label_0178;
                                }
                                if (vulcan_Z != Vulcan__r.Vulcan_i[n4]) {
                                    break Label_0170;
                                }
                            }
                            catch (final SecurityException ex2) {
                                throw a(ex2);
                            }
                            n2 = n5;
                            try {
                                array3 = array2;
                                if (n <= 0L) {
                                    break Label_0173;
                                }
                                if (array3 == null) {
                                    break Label_0173;
                                }
                                if (n4 >= Vulcan__r.Vulcan_i.length - 1) {
                                    break Label_0170;
                                }
                            }
                            catch (final SecurityException ex3) {
                                throw a(ex3);
                            }
                            vulcan_Z = Vulcan__r.Vulcan_i[n4 + 1];
                        }
                        ++n4;
                    }
                    if (array3 != null) {
                        continue Label_0129_Outer;
                    }
                }
                n5 = n2;
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        return n5;
    }
    
    static /* synthetic */ Class Vulcan_B(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(4143297894162461519L, -746513711322961047L, null).a(197148301965221L);
        final long value = Vulcan__r.a ^ 0xB0E227AE7CBL ^ 0x24871269358DL;
        final String[] array = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "U$[7=ToQ\"\u0003$v^bZ&Yx^]c] _\u000bV6~/}LfZ1D5").length();
        int char1 = 24;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 66);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0192: {
                    if (length2 > 1) {
                        break Label_0192;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 125;
                            case 1 -> 7;
                            case 2 -> 111;
                            case 3 -> 20;
                            case 4 -> 81;
                            case 5 -> 122;
                            default -> 76;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            array[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String[] array2 = array;
        Method method = null;
        if (ac.vulcan.anticheat.Vulcan_u.Vulcan_c(new Object[] { new Float(1.5f), new Long(value) })) {
            try {
                Class vulcan_f = null;
                Label_0472: {
                    try {
                        if (Vulcan__r.Vulcan_f == null) {
                            vulcan_f = (Vulcan__r.Vulcan_f = Vulcan_B(new Object[] { array2[0] }));
                            break Label_0472;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    vulcan_f = Vulcan__r.Vulcan_f;
                }
                method = vulcan_f.getMethod(array2[1], (Class[])Vulcan_B.Vulcan_z);
            }
            catch (final Exception ex2) {}
        }
        Vulcan_Y = method;
        Vulcan_i = new Class[] { Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE };
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
