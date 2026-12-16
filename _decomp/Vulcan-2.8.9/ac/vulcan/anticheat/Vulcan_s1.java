// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.Vulcan_u;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.HashSet;
import java.util.Collection;
import java.util.Set;

public class Vulcan_s1
{
    private static final ThreadLocal Vulcan_I;
    private final int Vulcan_k;
    private int Vulcan_L;
    static /* synthetic */ Class Vulcan_E;
    private static int Vulcan_B;
    private static final long a;
    private static final String[] b;
    
    static Set Vulcan_n(final Object[] array) {
        return Vulcan_s1.Vulcan_I.get();
    }
    
    static boolean Vulcan_S(final Object[] array) {
        final Object o = array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_p = Vulcan_p();
        final Set vulcan_n = Vulcan_n(new Object[0]);
        final int n2 = vulcan_p;
        boolean contains = false;
        Label_0090: {
            Label_0058: {
                Set set;
                try {
                    set = vulcan_n;
                    if (n2 == 0) {
                        break Label_0058;
                    }
                    if (set == null) {
                        break Label_0090;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    contains = set.contains(new Vulcan_eN(o));
                    if (n2 == 0) {
                        return contains;
                    }
                    if (!contains) {
                        break Label_0090;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            return contains;
        }
        return contains;
    }
    
    private static void Vulcan_I(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Class;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Lac/vulcan/anticheat/Vulcan_s1;
        //    21: astore          5
        //    23: dup            
        //    24: iconst_3       
        //    25: aaload         
        //    26: checkcast       Ljava/lang/Boolean;
        //    29: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    32: istore_2       
        //    33: dup            
        //    34: iconst_4       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Long;
        //    39: invokevirtual   java/lang/Long.longValue:()J
        //    42: lstore          6
        //    44: dup            
        //    45: iconst_5       
        //    46: aaload         
        //    47: checkcast       [Ljava/lang/String;
        //    50: astore          4
        //    52: pop            
        //    53: getstatic       ac/vulcan/anticheat/Vulcan_s1.a:J
        //    56: lload           6
        //    58: lxor           
        //    59: lstore          6
        //    61: lload           6
        //    63: dup2           
        //    64: ldc2_w          120133034127997
        //    67: lxor           
        //    68: lstore          8
        //    70: dup2           
        //    71: ldc2_w          71899495082568
        //    74: lxor           
        //    75: lstore          10
        //    77: dup2           
        //    78: ldc2_w          122681427424195
        //    81: lxor           
        //    82: lstore          12
        //    84: dup2           
        //    85: ldc2_w          122649510170589
        //    88: lxor           
        //    89: lstore          14
        //    91: dup2           
        //    92: ldc2_w          135247981661446
        //    95: lxor           
        //    96: lstore          16
        //    98: pop2           
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //   102: istore          18
        //   104: aload_3        
        //   105: iload           18
        //   107: ifeq            155
        //   110: lload           14
        //   112: iconst_2       
        //   113: anewarray       Ljava/lang/Object;
        //   116: dup_x2         
        //   117: dup_x2         
        //   118: pop            
        //   119: new             Ljava/lang/Long;
        //   122: dup_x2         
        //   123: dup_x2         
        //   124: pop            
        //   125: invokespecial   java/lang/Long.<init>:(J)V
        //   128: iconst_1       
        //   129: swap           
        //   130: aastore        
        //   131: dup_x1         
        //   132: swap           
        //   133: iconst_0       
        //   134: swap           
        //   135: aastore        
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_S:([Ljava/lang/Object;)Z
        //   139: ifeq            154
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   148: athrow         
        //   149: return         
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   153: athrow         
        //   154: aload_3        
        //   155: lload           12
        //   157: iconst_2       
        //   158: anewarray       Ljava/lang/Object;
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: new             Ljava/lang/Long;
        //   167: dup_x2         
        //   168: dup_x2         
        //   169: pop            
        //   170: invokespecial   java/lang/Long.<init>:(J)V
        //   173: iconst_1       
        //   174: swap           
        //   175: aastore        
        //   176: dup_x1         
        //   177: swap           
        //   178: iconst_0       
        //   179: swap           
        //   180: aastore        
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_c:([Ljava/lang/Object;)V
        //   184: aload_1        
        //   185: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //   188: astore          19
        //   190: aload           19
        //   192: iconst_1       
        //   193: invokestatic    java/lang/reflect/AccessibleObject.setAccessible:([Ljava/lang/reflect/AccessibleObject;Z)V
        //   196: iconst_0       
        //   197: istore          20
        //   199: iload           20
        //   201: aload           19
        //   203: arraylength    
        //   204: if_icmpge       489
        //   207: aload           19
        //   209: iload           20
        //   211: aaload         
        //   212: astore          21
        //   214: iload           18
        //   216: lload           6
        //   218: lconst_0       
        //   219: lcmp           
        //   220: iflt            486
        //   223: ifeq            484
        //   226: aload           4
        //   228: lload           6
        //   230: lconst_0       
        //   231: lcmp           
        //   232: ifle            525
        //   235: iload           18
        //   237: ifeq            497
        //   240: goto            247
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: aload           21
        //   249: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   252: lload           8
        //   254: dup2_x2        
        //   255: pop2           
        //   256: iconst_3       
        //   257: anewarray       Ljava/lang/Object;
        //   260: dup_x1         
        //   261: swap           
        //   262: iconst_2       
        //   263: swap           
        //   264: aastore        
        //   265: dup_x1         
        //   266: swap           
        //   267: iconst_1       
        //   268: swap           
        //   269: aastore        
        //   270: dup_x2         
        //   271: dup_x2         
        //   272: pop            
        //   273: new             Ljava/lang/Long;
        //   276: dup_x2         
        //   277: dup_x2         
        //   278: pop            
        //   279: invokespecial   java/lang/Long.<init>:(J)V
        //   282: iconst_0       
        //   283: swap           
        //   284: aastore        
        //   285: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_E:([Ljava/lang/Object;)Z
        //   288: ifne            481
        //   291: goto            298
        //   294: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: aload           21
        //   300: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   303: bipush          36
        //   305: invokevirtual   java/lang/String.indexOf:(I)I
        //   308: iload           18
        //   310: lload           6
        //   312: lconst_0       
        //   313: lcmp           
        //   314: iflt            348
        //   317: ifeq            346
        //   320: goto            327
        //   323: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   326: athrow         
        //   327: iconst_m1      
        //   328: if_icmpne       481
        //   331: goto            338
        //   334: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   337: athrow         
        //   338: iload_2        
        //   339: goto            346
        //   342: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   345: athrow         
        //   346: iload           18
        //   348: ifeq            418
        //   351: ifne            391
        //   354: goto            361
        //   357: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   360: athrow         
        //   361: aload           21
        //   363: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   366: invokestatic    java/lang/reflect/Modifier.isTransient:(I)Z
        //   369: iload           18
        //   371: ifeq            418
        //   374: goto            381
        //   377: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   380: athrow         
        //   381: ifne            481
        //   384: goto            391
        //   387: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   390: athrow         
        //   391: aload           21
        //   393: iload           18
        //   395: ifeq            427
        //   398: goto            405
        //   401: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   404: athrow         
        //   405: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   408: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   411: goto            418
        //   414: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   417: athrow         
        //   418: ifne            481
        //   421: aload           21
        //   423: aload_3        
        //   424: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   427: astore          22
        //   429: aload           5
        //   431: lload           10
        //   433: aload           22
        //   435: iconst_2       
        //   436: anewarray       Ljava/lang/Object;
        //   439: dup_x1         
        //   440: swap           
        //   441: iconst_1       
        //   442: swap           
        //   443: aastore        
        //   444: dup_x2         
        //   445: dup_x2         
        //   446: pop            
        //   447: new             Ljava/lang/Long;
        //   450: dup_x2         
        //   451: dup_x2         
        //   452: pop            
        //   453: invokespecial   java/lang/Long.<init>:(J)V
        //   456: iconst_0       
        //   457: swap           
        //   458: aastore        
        //   459: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_F:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   462: pop            
        //   463: goto            481
        //   466: astore          22
        //   468: new             Ljava/lang/InternalError;
        //   471: dup            
        //   472: getstatic       ac/vulcan/anticheat/Vulcan_s1.b:[Ljava/lang/String;
        //   475: iconst_1       
        //   476: aaload         
        //   477: invokespecial   java/lang/InternalError.<init>:(Ljava/lang/String;)V
        //   480: athrow         
        //   481: iinc            20, 1
        //   484: iload           18
        //   486: ifne            199
        //   489: lload           6
        //   491: lconst_0       
        //   492: lcmp           
        //   493: ifle            528
        //   496: aload_3        
        //   497: lload           16
        //   499: dup2_x1        
        //   500: pop2           
        //   501: iconst_2       
        //   502: anewarray       Ljava/lang/Object;
        //   505: dup_x1         
        //   506: swap           
        //   507: iconst_1       
        //   508: swap           
        //   509: aastore        
        //   510: dup_x2         
        //   511: dup_x2         
        //   512: pop            
        //   513: new             Ljava/lang/Long;
        //   516: dup_x2         
        //   517: dup_x2         
        //   518: pop            
        //   519: invokespecial   java/lang/Long.<init>:(J)V
        //   522: iconst_0       
        //   523: swap           
        //   524: aastore        
        //   525: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_k:([Ljava/lang/Object;)V
        //   528: goto            566
        //   531: astore          23
        //   533: lload           16
        //   535: aload_3        
        //   536: iconst_2       
        //   537: anewarray       Ljava/lang/Object;
        //   540: dup_x1         
        //   541: swap           
        //   542: iconst_1       
        //   543: swap           
        //   544: aastore        
        //   545: dup_x2         
        //   546: dup_x2         
        //   547: pop            
        //   548: new             Ljava/lang/Long;
        //   551: dup_x2         
        //   552: dup_x2         
        //   553: pop            
        //   554: invokespecial   java/lang/Long.<init>:(J)V
        //   557: iconst_0       
        //   558: swap           
        //   559: aastore        
        //   560: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_k:([Ljava/lang/Object;)V
        //   563: aload           23
        //   565: athrow         
        //   566: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  391    411    414    418    Ljava/lang/IllegalAccessException;
        //  381    398    401    405    Ljava/lang/IllegalAccessException;
        //  361    384    387    391    Ljava/lang/IllegalAccessException;
        //  351    374    377    381    Ljava/lang/IllegalAccessException;
        //  346    354    357    361    Ljava/lang/IllegalAccessException;
        //  327    339    342    346    Ljava/lang/IllegalAccessException;
        //  298    331    334    338    Ljava/lang/IllegalAccessException;
        //  247    320    323    327    Ljava/lang/IllegalAccessException;
        //  226    291    294    298    Ljava/lang/IllegalAccessException;
        //  214    240    243    247    Ljava/lang/IllegalAccessException;
        //  110    150    150    154    Ljava/lang/IllegalAccessException;
        //  104    142    145    149    Ljava/lang/IllegalAccessException;
        //  421    463    466    481    Ljava/lang/IllegalAccessException;
        //  154    489    531    566    Any
        //  531    533    531    566    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0247:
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
    
    public static int Vulcan_U(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[1] ^ 0x67443DE6A926L), new Integer((int)array[0]), new Integer((int)array[2]), array[3], new Boolean(false), null, null });
    }
    
    public static int Vulcan_p(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[4] ^ 0x2850B1F230AAL), new Integer((int)array[0]), new Integer((int)array[1]), array[2], new Boolean((boolean)array[3]), null, null });
    }
    
    public static int Vulcan_I(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[0] ^ 0x3AAA265F20F4L), new Integer((int)array[1]), new Integer((int)array[2]), array[3], new Boolean((boolean)array[4]), array[5], null });
    }
    
    public static int Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final Object o = array[3];
        final boolean booleanValue = (boolean)array[4];
        final Class clazz = (Class)array[5];
        final String[] array2 = (String[])array[6];
        final long n = Vulcan_s1.a ^ longValue;
        final long n2 = n ^ 0x1155D5C1C2C9L;
        final int vulcan_p = Vulcan_p();
        try {
            if (o == null) {
                throw new IllegalArgumentException(Vulcan_s1.b[7]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Vulcan_s1 vulcan_s1 = new Vulcan_s1(intValue, intValue2);
        Class<?> clazz2 = o.getClass();
        Vulcan_I(new Object[] { o, clazz2, vulcan_s1, new Boolean(booleanValue), new Long(n2), array2 });
        int vulcan_m = 0;
    Label_0298_Outer:
        while (true) {
            while (true) {
                Label_0301: {
                    if (clazz2.getSuperclass() == null) {
                        break Label_0301;
                    }
                    Object o2 = null;
                    Class<?> clazz5 = null;
                    Label_0232: {
                        try {
                            final Class<?> clazz3 = (Class<?>)(o2 = clazz2);
                            final Class clazz4 = clazz5 = clazz;
                            if (vulcan_p == 0) {
                                break Label_0232;
                            }
                            if (clazz3 == clazz4) {
                                break Label_0301;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                        clazz2 = clazz2.getSuperclass();
                        o2 = o;
                        clazz5 = clazz2;
                    }
                    Vulcan_I(new Object[] { o2, clazz5, vulcan_s1, new Boolean(booleanValue), new Long(n2), array2 });
                    if (vulcan_m != 0) {
                        continue Label_0298_Outer;
                    }
                }
                vulcan_m = vulcan_s1.Vulcan_m(new Object[0]);
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return vulcan_m;
    }
    
    public static int Vulcan_Z(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[1] ^ 0xDCA457BEAF0L), new Integer(17), new Integer(37), array[0], new Boolean(false), null, null });
    }
    
    public static int Vulcan_S(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[0] ^ 0x595C13B0B353L), new Integer(17), new Integer(37), array[1], new Boolean((boolean)array[2]), null, null });
    }
    
    public static int Vulcan_v(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final Collection collection = (Collection)array[2];
        final long n = Vulcan_s1.a ^ longValue;
        return Vulcan_n(new Object[] { o, Vulcan__N.Vulcan_q(new Object[] { collection, new Long(n ^ 0x23A8FBDA27E1L) }), new Long(n ^ 0x495C829DA5F3L) });
    }
    
    public static int Vulcan_n(final Object[] array) {
        return Vulcan_l(new Object[] { new Long(Vulcan_s1.a ^ (long)array[2] ^ 0x64485FD1F391L), new Integer(17), new Integer(37), array[0], new Boolean(false), null, array[1] });
    }
    
    static void Vulcan_c(final Object[] array) {
        final Object o = array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_j = Vulcan_j();
        Class clazz2 = null;
        Class vulcan_E = null;
        Label_0082: {
            Label_0079: {
                Label_0048: {
                    Class clazz;
                    try {
                        clazz = (vulcan_E = (clazz2 = Vulcan_s1.Vulcan_E));
                        if (vulcan_j != 0) {
                            break Label_0048;
                        }
                        if (clazz == null) {
                            break Label_0048;
                        }
                        break Label_0079;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (clazz != null) {
                            break Label_0079;
                        }
                        vulcan_E = (Vulcan_s1.Vulcan_E = (clazz2 = Vulcan_e(new Object[] { Vulcan_s1.b[0] })));
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0082;
            }
            clazz2 = (vulcan_E = Vulcan_s1.Vulcan_E);
        }
        final Class clazz3 = vulcan_E;
        synchronized (clazz2) {
            final int n2 = vulcan_j;
            Label_0130: {
                if (n > 0L) {
                    if (n2 != 0) {
                        break Label_0130;
                    }
                }
                try {
                    if (Vulcan_n(new Object[n2]) == null) {
                        Vulcan_s1.Vulcan_I.set(new HashSet());
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
        }
        Vulcan_n(new Object[0]).add(new Vulcan_eN(o));
    }
    
    static void Vulcan_k(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_s1.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    28: iconst_0       
        //    29: anewarray       Ljava/lang/Object;
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_n:([Ljava/lang/Object;)Ljava/util/Set;
        //    35: astore          5
        //    37: istore          4
        //    39: aload           5
        //    41: iload           4
        //    43: ifeq            58
        //    46: ifnull          211
        //    49: goto            56
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    55: athrow         
        //    56: aload           5
        //    58: new             Lac/vulcan/anticheat/Vulcan_eN;
        //    61: dup            
        //    62: aload_3        
        //    63: invokespecial   ac/vulcan/anticheat/Vulcan_eN.<init>:(Ljava/lang/Object;)V
        //    66: invokeinterface java/util/Set.remove:(Ljava/lang/Object;)Z
        //    71: pop            
        //    72: getstatic       ac/vulcan/anticheat/Vulcan_s1.Vulcan_E:Ljava/lang/Class;
        //    75: iload           4
        //    77: ifeq            118
        //    80: ifnonnull       121
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    89: athrow         
        //    90: getstatic       ac/vulcan/anticheat/Vulcan_s1.b:[Ljava/lang/String;
        //    93: iconst_3       
        //    94: aaload         
        //    95: iconst_1       
        //    96: anewarray       Ljava/lang/Object;
        //    99: dup_x1         
        //   100: swap           
        //   101: iconst_0       
        //   102: swap           
        //   103: aastore        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/Class;
        //   107: dup            
        //   108: putstatic       ac/vulcan/anticheat/Vulcan_s1.Vulcan_E:Ljava/lang/Class;
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: goto            124
        //   121: getstatic       ac/vulcan/anticheat/Vulcan_s1.Vulcan_E:Ljava/lang/Class;
        //   124: dup            
        //   125: astore          6
        //   127: monitorenter   
        //   128: iconst_0       
        //   129: anewarray       Ljava/lang/Object;
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_n:([Ljava/lang/Object;)Ljava/util/Set;
        //   135: lload_1        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: ifle            150
        //   141: astore          5
        //   143: iload           4
        //   145: ifeq            200
        //   148: aload           5
        //   150: ifnull          197
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: lload_1        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            200
        //   166: aload           5
        //   168: invokeinterface java/util/Set.isEmpty:()Z
        //   173: ifeq            197
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   182: athrow         
        //   183: getstatic       ac/vulcan/anticheat/Vulcan_s1.Vulcan_I:Ljava/lang/ThreadLocal;
        //   186: aconst_null    
        //   187: invokevirtual   java/lang/ThreadLocal.set:(Ljava/lang/Object;)V
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: aload           6
        //   199: monitorexit    
        //   200: goto            211
        //   203: astore          7
        //   205: aload           6
        //   207: monitorexit    
        //   208: aload           7
        //   210: athrow         
        //   211: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  160    190    193    197    Ljava/lang/IllegalArgumentException;
        //  148    176    179    183    Ljava/lang/IllegalArgumentException;
        //  143    153    156    160    Ljava/lang/IllegalArgumentException;
        //  80     111    114    118    Ljava/lang/IllegalArgumentException;
        //  58     83     86     90     Ljava/lang/IllegalArgumentException;
        //  39     49     52     56     Ljava/lang/IllegalArgumentException;
        //  128    200    203    211    Any
        //  203    208    203    211    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0150:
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
    
    public Vulcan_s1() {
        this.Vulcan_L = 0;
        this.Vulcan_k = 37;
        this.Vulcan_L = 17;
    }
    
    public Vulcan_s1(final int vulcan_L, final int vulcan_k) {
        final long n = Vulcan_s1.a ^ 0xF1984C07555L;
        final int vulcan_p = Vulcan_p();
        this.Vulcan_L = 0;
        final int n2 = vulcan_p;
        Label_0127: {
            Label_0106: {
                int n4 = 0;
                Label_0091: {
                    Label_0073: {
                        int n5 = 0;
                        Label_0058: {
                            Label_0038: {
                                try {
                                    final int n3 = vulcan_L;
                                    n4 = vulcan_L;
                                    n5 = vulcan_L;
                                    if (n2 == 0) {
                                        break Label_0058;
                                    }
                                    if (vulcan_L == 0) {
                                        break Label_0038;
                                    }
                                    break Label_0038;
                                }
                                catch (final IllegalArgumentException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (vulcan_L == 0) {
                                        throw new IllegalArgumentException(Vulcan_s1.b[4]);
                                    }
                                }
                                catch (final IllegalArgumentException ex2) {
                                    throw a(ex2);
                                }
                            }
                            int n3;
                            n4 = (n5 = (n3 = vulcan_L % 2));
                            try {
                                if (n2 == 0) {
                                    break Label_0091;
                                }
                                if (n5 == 0) {
                                    break Label_0073;
                                }
                                break Label_0073;
                            }
                            catch (final IllegalArgumentException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (n5 == 0) {
                                throw new IllegalArgumentException(Vulcan_s1.b[2]);
                            }
                        }
                        catch (final IllegalArgumentException ex4) {
                            throw a(ex4);
                        }
                    }
                    int n3 = vulcan_k;
                    n4 = vulcan_k;
                    try {
                        if (n2 == 0) {
                            break Label_0127;
                        }
                        if (n4 == 0) {
                            break Label_0106;
                        }
                        break Label_0106;
                    }
                    catch (final IllegalArgumentException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (n4 == 0) {
                        throw new IllegalArgumentException(Vulcan_s1.b[6]);
                    }
                }
                catch (final IllegalArgumentException ex6) {
                    throw a(ex6);
                }
            }
            int n3 = vulcan_k % 2;
            try {
                if (n3 == 0) {
                    throw new IllegalArgumentException(Vulcan_s1.b[5]);
                }
            }
            catch (final IllegalArgumentException ex7) {
                throw a(ex7);
            }
        }
        this.Vulcan_k = vulcan_k;
        this.Vulcan_L = vulcan_L;
        if (n2 == 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public Vulcan_s1 Vulcan_r(final Object[] array) {
        final int booleanValue = ((boolean)array[0]) ? 1 : 0;
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_p = Vulcan_p();
        int n2 = 0;
        int n3 = 0;
        Label_0063: {
            Label_0060: {
                try {
                    n2 = this.Vulcan_L * this.Vulcan_k;
                    n3 = booleanValue;
                    if (vulcan_p == 0) {
                        break Label_0060;
                    }
                    if (n3 == 0) {
                        break Label_0063;
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
            }
            break Label_0063;
        }
        this.Vulcan_L = n2 + n3;
        return this;
    }
    
    public Vulcan_s1 Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean[] array2 = (boolean[])array[1];
        final int intValue = (int)array[2];
        final long value = (longValue << 16 | (long)intValue << 48 >>> 48) ^ Vulcan_s1.a ^ 0x352341505939L;
        final int vulcan_p = Vulcan_p();
        Label_0081: {
            try {
                if (vulcan_p == 0) {
                    break Label_0081;
                }
                final boolean[] array3 = array2;
                if (array3 == null) {
                    break Label_0081;
                }
                goto Label_0111;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final boolean[] array3 = array2;
                if (array3 != null) {
                    goto Label_0111;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n = vulcan_p;
        if (intValue <= 0 || n == 0) {
            int i = n;
        Label_0114:
            while (i < array2.length) {
                try {
                    do {
                        if (intValue >= 0) {
                            final Vulcan_s1 vulcan_r = this.Vulcan_r(new Object[] { new Boolean(array2[i]), new Long(value) });
                            if (vulcan_p == 0) {
                                return vulcan_r;
                            }
                            ++i;
                        }
                        if (vulcan_p == 0) {
                            continue;
                        }
                        continue Label_0114;
                    } while (longValue <= 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_x(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)array[0];
        return this;
    }
    
    public Vulcan_s1 Vulcan_T(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_j = Vulcan_j();
        Label_0048: {
            try {
                if (vulcan_j != 0) {
                    break Label_0048;
                }
                final byte[] array3 = array2;
                if (array3 == null) {
                    break Label_0048;
                }
                goto Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final byte[] array3 = array2;
                if (array3 != null) {
                    goto Label_0079;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_j;
        if (n <= 0L || n2 != 0) {
            int i = n2;
        Label_0082:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_x = this.Vulcan_x(new Object[] { new Integer(array2[i]) });
                            if (vulcan_j != 0) {
                                return vulcan_x;
                            }
                            ++i;
                        }
                        if (vulcan_j != 0) {
                            continue;
                        }
                        continue Label_0082;
                    } while (n < 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_v(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)array[0];
        return this;
    }
    
    public Vulcan_s1 Vulcan_Z(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_p = Vulcan_p();
        Label_0048: {
            try {
                if (vulcan_p == 0) {
                    break Label_0048;
                }
                final char[] array3 = array2;
                if (array3 == null) {
                    break Label_0048;
                }
                goto Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final char[] array3 = array2;
                if (array3 != null) {
                    goto Label_0079;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_p;
        if (n < 0L || n2 == 0) {
            int i = n2;
        Label_0082:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_v = this.Vulcan_v(new Object[] { new Integer(array2[i]) });
                            if (vulcan_p == 0) {
                                return vulcan_v;
                            }
                            ++i;
                        }
                        if (vulcan_p == 0) {
                            continue;
                        }
                        continue Label_0082;
                    } while (n <= 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_a(final Object[] array) {
        return this.Vulcan_Q(new Object[] { new Long(Double.doubleToLongBits((double)array[0])) });
    }
    
    public Vulcan_s1 Vulcan_w(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_j = Vulcan_j();
        Label_0048: {
            try {
                if (vulcan_j != 0) {
                    break Label_0048;
                }
                final double[] array3 = array2;
                if (array3 == null) {
                    break Label_0048;
                }
                goto Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final double[] array3 = array2;
                if (array3 != null) {
                    goto Label_0079;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_j;
        if (n < 0L || n2 != 0) {
            int i = n2;
        Label_0082:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_a = this.Vulcan_a(new Object[] { new Double(array2[i]) });
                            if (vulcan_j != 0) {
                                return vulcan_a;
                            }
                            ++i;
                        }
                        if (vulcan_j != 0) {
                            continue;
                        }
                        continue Label_0082;
                    } while (n <= 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_M(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + Float.floatToIntBits((float)array[0]);
        return this;
    }
    
    public Vulcan_s1 Vulcan_I(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_j = Vulcan_j();
        Label_0048: {
            try {
                if (vulcan_j != 0) {
                    break Label_0048;
                }
                final float[] array3 = array2;
                if (array3 == null) {
                    break Label_0048;
                }
                goto Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final float[] array3 = array2;
                if (array3 != null) {
                    goto Label_0079;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_j;
        if (n <= 0L || n2 != 0) {
            int i = n2;
        Label_0082:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_M = this.Vulcan_M(new Object[] { new Float(array2[i]) });
                            if (vulcan_j != 0) {
                                return vulcan_M;
                            }
                            ++i;
                        }
                        if (vulcan_j != 0) {
                            continue;
                        }
                        continue Label_0082;
                    } while (n < 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_L(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)array[0];
        return this;
    }
    
    public Vulcan_s1 Vulcan_W(final Object[] array) {
        final int[] array2 = (int[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_j = Vulcan_j();
        Label_0048: {
            try {
                if (vulcan_j != 0) {
                    break Label_0048;
                }
                final int[] array3 = array2;
                if (array3 == null) {
                    break Label_0048;
                }
                goto Label_0079;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final int[] array3 = array2;
                if (array3 != null) {
                    goto Label_0079;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_j;
        if (n <= 0L || n2 != 0) {
            int i = n2;
        Label_0082:
            while (i < array2.length) {
                try {
                    do {
                        if (n >= 0L) {
                            final Vulcan_s1 vulcan_L = this.Vulcan_L(new Object[] { new Integer(array2[i]) });
                            if (vulcan_j != 0) {
                                return vulcan_L;
                            }
                            ++i;
                        }
                        if (vulcan_j != 0) {
                            continue;
                        }
                        continue Label_0082;
                    } while (n <= 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)(longValue ^ longValue >> 32);
        return this;
    }
    
    public Vulcan_s1 Vulcan_U(final Object[] array) {
        final long[] array2 = (long[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_p = Vulcan_p();
        Label_0046: {
            try {
                if (vulcan_p == 0) {
                    break Label_0046;
                }
                final long[] array3 = array2;
                if (array3 == null) {
                    break Label_0046;
                }
                goto Label_0077;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final long[] array3 = array2;
                if (array3 != null) {
                    goto Label_0077;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_p;
        if (n <= 0L || n2 == 0) {
            int i = n2;
        Label_0080:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_Q = this.Vulcan_Q(new Object[] { new Long(array2[i]) });
                            if (vulcan_p == 0) {
                                return vulcan_Q;
                            }
                            ++i;
                        }
                        if (vulcan_p == 0) {
                            continue;
                        }
                        continue Label_0080;
                    } while (n < 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_F(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_s1.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          19980427285060
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          75071040692174
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          68338463161309
        //    45: lxor           
        //    46: lstore          9
        //    48: dup2           
        //    49: ldc2_w          116101151864272
        //    52: lxor           
        //    53: lstore          11
        //    55: dup2           
        //    56: ldc2_w          140645160924893
        //    59: lxor           
        //    60: lstore          13
        //    62: dup2           
        //    63: ldc2_w          112760761371040
        //    66: lxor           
        //    67: lstore          15
        //    69: dup2           
        //    70: ldc2_w          78874962601351
        //    73: lxor           
        //    74: lstore          17
        //    76: dup2           
        //    77: ldc2_w          42897423866226
        //    80: lxor           
        //    81: dup2           
        //    82: bipush          16
        //    84: lushr          
        //    85: lstore          19
        //    87: dup2           
        //    88: bipush          48
        //    90: lshl           
        //    91: bipush          48
        //    93: lushr          
        //    94: l2i            
        //    95: istore          21
        //    97: pop2           
        //    98: dup2           
        //    99: ldc2_w          29784898948845
        //   102: lxor           
        //   103: lstore          22
        //   105: pop2           
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //   109: istore          24
        //   111: aload           4
        //   113: iload           24
        //   115: ifne            168
        //   118: ifnonnull       159
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: aload_0        
        //   129: lload_2        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            1003
        //   135: aload_0        
        //   136: getfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_L:I
        //   139: aload_0        
        //   140: getfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_k:I
        //   143: imul           
        //   144: putfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_L:I
        //   147: iload           24
        //   149: ifeq            1002
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: aload           4
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   167: athrow         
        //   168: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   171: invokevirtual   java/lang/Class.isArray:()Z
        //   174: iload           24
        //   176: lload_2        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: iflt            209
        //   182: ifne            207
        //   185: ifeq            976
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: aload           4
        //   197: instanceof      [J
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   206: athrow         
        //   207: iload           24
        //   209: lload_2        
        //   210: lconst_0       
        //   211: lcmp           
        //   212: iflt            299
        //   215: ifne            297
        //   218: ifeq            285
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   227: athrow         
        //   228: aload_0        
        //   229: aload           4
        //   231: checkcast       [J
        //   234: checkcast       [J
        //   237: lload           5
        //   239: iconst_2       
        //   240: anewarray       Ljava/lang/Object;
        //   243: dup_x2         
        //   244: dup_x2         
        //   245: pop            
        //   246: new             Ljava/lang/Long;
        //   249: dup_x2         
        //   250: dup_x2         
        //   251: pop            
        //   252: invokespecial   java/lang/Long.<init>:(J)V
        //   255: iconst_1       
        //   256: swap           
        //   257: aastore        
        //   258: dup_x1         
        //   259: swap           
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_U:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   266: lload_2        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            1003
        //   272: pop            
        //   273: iload           24
        //   275: ifeq            1002
        //   278: goto            285
        //   281: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   284: athrow         
        //   285: aload           4
        //   287: instanceof      [I
        //   290: goto            297
        //   293: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   296: athrow         
        //   297: iload           24
        //   299: lload_2        
        //   300: lconst_0       
        //   301: lcmp           
        //   302: iflt            389
        //   305: ifne            387
        //   308: ifeq            375
        //   311: goto            318
        //   314: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   317: athrow         
        //   318: aload_0        
        //   319: aload           4
        //   321: checkcast       [I
        //   324: checkcast       [I
        //   327: lload           9
        //   329: iconst_2       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x2         
        //   334: dup_x2         
        //   335: pop            
        //   336: new             Ljava/lang/Long;
        //   339: dup_x2         
        //   340: dup_x2         
        //   341: pop            
        //   342: invokespecial   java/lang/Long.<init>:(J)V
        //   345: iconst_1       
        //   346: swap           
        //   347: aastore        
        //   348: dup_x1         
        //   349: swap           
        //   350: iconst_0       
        //   351: swap           
        //   352: aastore        
        //   353: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_W:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   356: lload_2        
        //   357: lconst_0       
        //   358: lcmp           
        //   359: iflt            1003
        //   362: pop            
        //   363: iload           24
        //   365: ifeq            1002
        //   368: goto            375
        //   371: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   374: athrow         
        //   375: aload           4
        //   377: instanceof      [S
        //   380: goto            387
        //   383: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   386: athrow         
        //   387: iload           24
        //   389: lload_2        
        //   390: lconst_0       
        //   391: lcmp           
        //   392: iflt            479
        //   395: ifne            477
        //   398: ifeq            465
        //   401: goto            408
        //   404: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   407: athrow         
        //   408: aload_0        
        //   409: aload           4
        //   411: checkcast       [S
        //   414: checkcast       [S
        //   417: lload           22
        //   419: iconst_2       
        //   420: anewarray       Ljava/lang/Object;
        //   423: dup_x2         
        //   424: dup_x2         
        //   425: pop            
        //   426: new             Ljava/lang/Long;
        //   429: dup_x2         
        //   430: dup_x2         
        //   431: pop            
        //   432: invokespecial   java/lang/Long.<init>:(J)V
        //   435: iconst_1       
        //   436: swap           
        //   437: aastore        
        //   438: dup_x1         
        //   439: swap           
        //   440: iconst_0       
        //   441: swap           
        //   442: aastore        
        //   443: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_E:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   446: lload_2        
        //   447: lconst_0       
        //   448: lcmp           
        //   449: iflt            1003
        //   452: pop            
        //   453: iload           24
        //   455: ifeq            1002
        //   458: goto            465
        //   461: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   464: athrow         
        //   465: aload           4
        //   467: instanceof      [C
        //   470: goto            477
        //   473: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   476: athrow         
        //   477: iload           24
        //   479: lload_2        
        //   480: lconst_0       
        //   481: lcmp           
        //   482: ifle            569
        //   485: ifne            567
        //   488: ifeq            555
        //   491: goto            498
        //   494: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   497: athrow         
        //   498: aload_0        
        //   499: aload           4
        //   501: checkcast       [C
        //   504: checkcast       [C
        //   507: lload           7
        //   509: iconst_2       
        //   510: anewarray       Ljava/lang/Object;
        //   513: dup_x2         
        //   514: dup_x2         
        //   515: pop            
        //   516: new             Ljava/lang/Long;
        //   519: dup_x2         
        //   520: dup_x2         
        //   521: pop            
        //   522: invokespecial   java/lang/Long.<init>:(J)V
        //   525: iconst_1       
        //   526: swap           
        //   527: aastore        
        //   528: dup_x1         
        //   529: swap           
        //   530: iconst_0       
        //   531: swap           
        //   532: aastore        
        //   533: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_Z:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   536: lload_2        
        //   537: lconst_0       
        //   538: lcmp           
        //   539: ifle            1003
        //   542: pop            
        //   543: iload           24
        //   545: ifeq            1002
        //   548: goto            555
        //   551: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   554: athrow         
        //   555: aload           4
        //   557: instanceof      [B
        //   560: goto            567
        //   563: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   566: athrow         
        //   567: iload           24
        //   569: lload_2        
        //   570: lconst_0       
        //   571: lcmp           
        //   572: iflt            659
        //   575: ifne            657
        //   578: ifeq            645
        //   581: goto            588
        //   584: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   587: athrow         
        //   588: aload_0        
        //   589: aload           4
        //   591: checkcast       [B
        //   594: checkcast       [B
        //   597: lload           13
        //   599: iconst_2       
        //   600: anewarray       Ljava/lang/Object;
        //   603: dup_x2         
        //   604: dup_x2         
        //   605: pop            
        //   606: new             Ljava/lang/Long;
        //   609: dup_x2         
        //   610: dup_x2         
        //   611: pop            
        //   612: invokespecial   java/lang/Long.<init>:(J)V
        //   615: iconst_1       
        //   616: swap           
        //   617: aastore        
        //   618: dup_x1         
        //   619: swap           
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_T:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   626: lload_2        
        //   627: lconst_0       
        //   628: lcmp           
        //   629: ifle            1003
        //   632: pop            
        //   633: iload           24
        //   635: ifeq            1002
        //   638: goto            645
        //   641: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   644: athrow         
        //   645: aload           4
        //   647: instanceof      [D
        //   650: goto            657
        //   653: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   656: athrow         
        //   657: iload           24
        //   659: lload_2        
        //   660: lconst_0       
        //   661: lcmp           
        //   662: ifle            755
        //   665: ifne            747
        //   668: ifeq            735
        //   671: goto            678
        //   674: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   677: athrow         
        //   678: aload_0        
        //   679: aload           4
        //   681: checkcast       [D
        //   684: checkcast       [D
        //   687: lload           17
        //   689: iconst_2       
        //   690: anewarray       Ljava/lang/Object;
        //   693: dup_x2         
        //   694: dup_x2         
        //   695: pop            
        //   696: new             Ljava/lang/Long;
        //   699: dup_x2         
        //   700: dup_x2         
        //   701: pop            
        //   702: invokespecial   java/lang/Long.<init>:(J)V
        //   705: iconst_1       
        //   706: swap           
        //   707: aastore        
        //   708: dup_x1         
        //   709: swap           
        //   710: iconst_0       
        //   711: swap           
        //   712: aastore        
        //   713: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_w:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   716: lload_2        
        //   717: lconst_0       
        //   718: lcmp           
        //   719: ifle            1003
        //   722: pop            
        //   723: iload           24
        //   725: ifeq            1002
        //   728: goto            735
        //   731: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   734: athrow         
        //   735: aload           4
        //   737: instanceof      [F
        //   740: goto            747
        //   743: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   746: athrow         
        //   747: lload_2        
        //   748: lconst_0       
        //   749: lcmp           
        //   750: iflt            837
        //   753: iload           24
        //   755: ifne            837
        //   758: ifeq            825
        //   761: goto            768
        //   764: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   767: athrow         
        //   768: aload_0        
        //   769: aload           4
        //   771: checkcast       [F
        //   774: checkcast       [F
        //   777: lload           11
        //   779: iconst_2       
        //   780: anewarray       Ljava/lang/Object;
        //   783: dup_x2         
        //   784: dup_x2         
        //   785: pop            
        //   786: new             Ljava/lang/Long;
        //   789: dup_x2         
        //   790: dup_x2         
        //   791: pop            
        //   792: invokespecial   java/lang/Long.<init>:(J)V
        //   795: iconst_1       
        //   796: swap           
        //   797: aastore        
        //   798: dup_x1         
        //   799: swap           
        //   800: iconst_0       
        //   801: swap           
        //   802: aastore        
        //   803: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_I:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   806: lload_2        
        //   807: lconst_0       
        //   808: lcmp           
        //   809: iflt            1003
        //   812: pop            
        //   813: iload           24
        //   815: ifeq            1002
        //   818: goto            825
        //   821: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   824: athrow         
        //   825: aload           4
        //   827: instanceof      [Z
        //   830: goto            837
        //   833: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   836: athrow         
        //   837: lload_2        
        //   838: lconst_0       
        //   839: lcmp           
        //   840: ifle            966
        //   843: ifeq            919
        //   846: aload_0        
        //   847: lload           19
        //   849: aload           4
        //   851: checkcast       [Z
        //   854: checkcast       [Z
        //   857: iload           21
        //   859: i2c            
        //   860: iconst_3       
        //   861: anewarray       Ljava/lang/Object;
        //   864: dup_x1         
        //   865: swap           
        //   866: new             Ljava/lang/Integer;
        //   869: dup_x1         
        //   870: swap           
        //   871: invokespecial   java/lang/Integer.<init>:(I)V
        //   874: iconst_2       
        //   875: swap           
        //   876: aastore        
        //   877: dup_x1         
        //   878: swap           
        //   879: iconst_1       
        //   880: swap           
        //   881: aastore        
        //   882: dup_x2         
        //   883: dup_x2         
        //   884: pop            
        //   885: new             Ljava/lang/Long;
        //   888: dup_x2         
        //   889: dup_x2         
        //   890: pop            
        //   891: invokespecial   java/lang/Long.<init>:(J)V
        //   894: iconst_0       
        //   895: swap           
        //   896: aastore        
        //   897: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_P:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   900: lload_2        
        //   901: lconst_0       
        //   902: lcmp           
        //   903: ifle            1003
        //   906: pop            
        //   907: iload           24
        //   909: ifeq            1002
        //   912: goto            919
        //   915: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   918: athrow         
        //   919: aload_0        
        //   920: lload           15
        //   922: aload           4
        //   924: checkcast       [Ljava/lang/Object;
        //   927: checkcast       [Ljava/lang/Object;
        //   930: iconst_2       
        //   931: anewarray       Ljava/lang/Object;
        //   934: dup_x1         
        //   935: swap           
        //   936: iconst_1       
        //   937: swap           
        //   938: aastore        
        //   939: dup_x2         
        //   940: dup_x2         
        //   941: pop            
        //   942: new             Ljava/lang/Long;
        //   945: dup_x2         
        //   946: dup_x2         
        //   947: pop            
        //   948: invokespecial   java/lang/Long.<init>:(J)V
        //   951: iconst_0       
        //   952: swap           
        //   953: aastore        
        //   954: invokevirtual   ac/vulcan/anticheat/Vulcan_s1.Vulcan_D:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s1;
        //   957: lload_2        
        //   958: lconst_0       
        //   959: lcmp           
        //   960: iflt            1003
        //   963: pop            
        //   964: iload           24
        //   966: ifeq            1002
        //   969: goto            976
        //   972: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   975: athrow         
        //   976: aload_0        
        //   977: aload_0        
        //   978: getfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_L:I
        //   981: aload_0        
        //   982: getfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_k:I
        //   985: imul           
        //   986: aload           4
        //   988: invokevirtual   java/lang/Object.hashCode:()I
        //   991: iadd           
        //   992: putfield        ac/vulcan/anticheat/Vulcan_s1.Vulcan_L:I
        //   995: goto            1002
        //   998: invokestatic    ac/vulcan/anticheat/Vulcan_s1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1001: athrow         
        //  1002: aload_0        
        //  1003: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  111    121    124    128    Ljava/lang/IllegalArgumentException;
        //  118    152    155    159    Ljava/lang/IllegalArgumentException;
        //  128    161    164    168    Ljava/lang/IllegalArgumentException;
        //  168    188    191    195    Ljava/lang/IllegalArgumentException;
        //  185    200    203    207    Ljava/lang/IllegalArgumentException;
        //  207    221    224    228    Ljava/lang/IllegalArgumentException;
        //  218    278    281    285    Ljava/lang/IllegalArgumentException;
        //  228    290    293    297    Ljava/lang/IllegalArgumentException;
        //  297    311    314    318    Ljava/lang/IllegalArgumentException;
        //  308    368    371    375    Ljava/lang/IllegalArgumentException;
        //  318    380    383    387    Ljava/lang/IllegalArgumentException;
        //  387    401    404    408    Ljava/lang/IllegalArgumentException;
        //  398    458    461    465    Ljava/lang/IllegalArgumentException;
        //  408    470    473    477    Ljava/lang/IllegalArgumentException;
        //  477    491    494    498    Ljava/lang/IllegalArgumentException;
        //  488    548    551    555    Ljava/lang/IllegalArgumentException;
        //  498    560    563    567    Ljava/lang/IllegalArgumentException;
        //  567    581    584    588    Ljava/lang/IllegalArgumentException;
        //  578    638    641    645    Ljava/lang/IllegalArgumentException;
        //  588    650    653    657    Ljava/lang/IllegalArgumentException;
        //  657    671    674    678    Ljava/lang/IllegalArgumentException;
        //  668    728    731    735    Ljava/lang/IllegalArgumentException;
        //  678    740    743    747    Ljava/lang/IllegalArgumentException;
        //  747    761    764    768    Ljava/lang/IllegalArgumentException;
        //  758    818    821    825    Ljava/lang/IllegalArgumentException;
        //  768    830    833    837    Ljava/lang/IllegalArgumentException;
        //  837    912    915    919    Ljava/lang/IllegalArgumentException;
        //  846    969    972    976    Ljava/lang/IllegalArgumentException;
        //  919    995    998    1002   Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0128:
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
    
    public Vulcan_s1 Vulcan_D(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final long n = Vulcan_s1.a ^ longValue;
        final long value = n ^ 0x668E292049A0L;
        final int vulcan_j = Vulcan_j();
        Label_0055: {
            try {
                if (vulcan_j != 0) {
                    break Label_0055;
                }
                final Object[] array3 = array2;
                if (array3 == null) {
                    break Label_0055;
                }
                goto Label_0086;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final Object[] array3 = array2;
                if (array3 != null) {
                    goto Label_0086;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_j;
        if (n < 0L || n2 != 0) {
            int i = n2;
        Label_0089:
            while (i < array2.length) {
                try {
                    do {
                        if (n >= 0L) {
                            final Vulcan_s1 vulcan_F = this.Vulcan_F(new Object[] { new Long(value), array2[i] });
                            if (vulcan_j != 0) {
                                return vulcan_F;
                            }
                            ++i;
                        }
                        if (vulcan_j != 0) {
                            continue;
                        }
                        continue Label_0089;
                    } while (n < 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_K(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)array[0];
        return this;
    }
    
    public Vulcan_s1 Vulcan_E(final Object[] array) {
        final short[] array2 = (short[])array[0];
        final long n = Vulcan_s1.a ^ (long)array[1];
        final int vulcan_p = Vulcan_p();
        Label_0046: {
            try {
                if (vulcan_p == 0) {
                    break Label_0046;
                }
                final short[] array3 = array2;
                if (array3 == null) {
                    break Label_0046;
                }
                goto Label_0077;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final short[] array3 = array2;
                if (array3 != null) {
                    goto Label_0077;
                }
                this.Vulcan_L *= this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = vulcan_p;
        if (n < 0L || n2 == 0) {
            int i = n2;
        Label_0080:
            while (i < array2.length) {
                try {
                    do {
                        if (n > 0L) {
                            final Vulcan_s1 vulcan_K = this.Vulcan_K(new Object[] { new Integer(array2[i]) });
                            if (vulcan_p == 0) {
                                return vulcan_K;
                            }
                            ++i;
                        }
                        if (vulcan_p == 0) {
                            continue;
                        }
                        continue Label_0080;
                    } while (n <= 0L);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                break;
            }
        }
        return this;
    }
    
    public Vulcan_s1 Vulcan_i(final Object[] array) {
        this.Vulcan_L = this.Vulcan_L * this.Vulcan_k + (int)array[0];
        return this;
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public int hashCode() {
        return this.Vulcan_m(new Object[0]);
    }
    
    static /* synthetic */ Class Vulcan_e(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(-249565002632869498L, 6633502143038434514L, null).a(179502287854620L);
        final String[] b2 = new String[8];
        int n = 0;
        final int n2 = 0;
        final String s;
        final int length = (s = "J\u000bi\u00174\u001e0J\u0006i\u0000/\u0006:H\u0000\"\u00005\\\u0005^\u0004$\u0000/- \u001a!~\u0006\"\u00191\u00170_\r#A\b\u001e?N\u000f&\r\u0000\u00110N\u001b4$9\u00116[\u001c.\u000e/-c\t4\t\u0002\u001d7N*2\b-\u00166YH5\u00040\u0007:Y\r4A \u001csD\f#A(\u001c:_\u0001&\ra\u00042G\u001d\"\u001dJ\u000bi\u00174\u001e0J\u0006i\u0000/\u0006:H\u0000\"\u00005\\\u0005^\u0004$\u0000/- \u001a1c\t4\t\u0002\u001d7N*2\b-\u00166YH5\u00040\u0007:Y\r4A R=D\u0006g\u001b$\u0000<\u000b\u0001)\b5\u001b2GH1\u0000-\u00076*c\t4\t\u0002\u001d7N*2\b-\u00166YH5\u00040\u0007:Y\r4A \u001csD\f#A,\u0007?_\u00017\r(\u0017!").length();
        Vulcan_r(n2);
        int char1 = 29;
        int index = -1;
        while (true) {
            int n5;
            int n4;
            final int n3 = n4 = (n5 = 116);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n6 = 0;
            while (true) {
                Label_0180: {
                    if (length2 > 1) {
                        break Label_0180;
                    }
                    n5 = (n4 = n6);
                    do {
                        final char c = charArray[n4];
                        charArray[n5] = (char)(c ^ (n3 ^ switch (n6 % 7) {
                            case 0 -> 95;
                            case 1 -> 28;
                            case 2 -> 51;
                            case 3 -> 21;
                            case 4 -> 53;
                            case 5 -> 6;
                            default -> 39;
                        }));
                        ++n6;
                    } while (n3 == 0);
                }
                if (length2 > n6) {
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
        final int length3 = (s3 = "6\\a\\WHb\u001b\u007fg]xCc\f\u001d`QeRo\fXa\u0014u\u0007h\u0011S2NqUi^PgX`Nv\u0012TwF4*Uw\u0014{El\u001b^f\u0014`H&\u001cH{Xp\u0007g^UsG|\u0007e\u0011Yw\u0014rHt^PgG`\u0007h\u0011I2Vq\u0007h\u000bQ~").length();
        int char2 = 46;
        int index2 = -1;
        while (true) {
            int n10;
            int n9;
            final int n8 = n9 = (n10 = 33);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n11 = 0;
            while (true) {
                Label_0376: {
                    if (length4 > 1) {
                        break Label_0376;
                    }
                    n10 = (n9 = n11);
                    do {
                        final char c2 = charArray2[n9];
                        charArray2[n10] = (char)(c2 ^ (n8 ^ switch (n11 % 7) {
                            case 0 -> 95;
                            case 1 -> 28;
                            case 2 -> 51;
                            case 3 -> 21;
                            case 4 -> 53;
                            case 5 -> 6;
                            default -> 39;
                        }));
                        ++n11;
                    } while (n8 == 0);
                }
                if (length4 > n11) {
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
        Vulcan_I = new ThreadLocal();
    }
    
    public static void Vulcan_r(final int vulcan_B) {
        Vulcan_s1.Vulcan_B = vulcan_B;
    }
    
    public static int Vulcan_j() {
        return Vulcan_s1.Vulcan_B;
    }
    
    public static int Vulcan_p() {
        final int vulcan_j = Vulcan_j();
        try {
            if (vulcan_j == 0) {
                return 55;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
