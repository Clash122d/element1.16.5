// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Iterator;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class Vulcan_eq
{
    public static final TimeZone Vulcan_D;
    public static final long Vulcan_M = 1000L;
    public static final long Vulcan_l = 60000L;
    public static final long Vulcan_x = 3600000L;
    public static final long Vulcan_i = 86400000L;
    public static final int Vulcan_c = 1001;
    private static final int[][] Vulcan_H;
    public static final int Vulcan_s = 1;
    public static final int Vulcan_e = 2;
    public static final int Vulcan_A = 3;
    public static final int Vulcan_g = 4;
    public static final int Vulcan_N = 5;
    public static final int Vulcan_b = 6;
    private static final int Vulcan_O = 0;
    private static final int Vulcan_E = 1;
    private static final int Vulcan_W = 2;
    public static final int Vulcan_k = 1000;
    public static final int Vulcan_r = 60000;
    public static final int Vulcan_n = 3600000;
    public static final int Vulcan_Q = 86400000;
    private static final long a;
    private static final String[] b;
    
    public static boolean Vulcan_A(final Object[] array) {
        final Date time = (Date)array[0];
        final Date time2 = (Date)array[1];
        final long value = Vulcan_eq.a ^ (long)array[2] ^ 0x6032E4AE04E2L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Label_0066: {
            Date date;
            try {
                date = time;
                if (vulcan_i) {
                    break Label_0066;
                }
                if (date == null) {
                    break Label_0066;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (date == null) {
                    throw new IllegalArgumentException(Vulcan_eq.b[0]);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        final Calendar instance2 = Calendar.getInstance();
        instance2.setTime(time2);
        return Vulcan__(new Object[] { instance, instance2, new Long(value) });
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
        //     4: checkcast       Ljava/util/Calendar;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/util/Calendar;
        //    15: astore_3       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_1       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifne            56
        //    45: ifnull          77
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_3        
        //    56: iload           5
        //    58: lload_1        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            98
        //    64: ifne            97
        //    67: ifnonnull       95
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: new             Ljava/lang/IllegalArgumentException;
        //    80: dup            
        //    81: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //    84: bipush          14
        //    86: aaload         
        //    87: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    90: athrow         
        //    91: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: aload           4
        //    97: iconst_0       
        //    98: invokevirtual   java/util/Calendar.get:(I)I
        //   101: aload_3        
        //   102: iconst_0       
        //   103: invokevirtual   java/util/Calendar.get:(I)I
        //   106: iload           5
        //   108: lload_1        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            147
        //   114: ifne            145
        //   117: if_icmpne       199
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload           4
        //   129: iconst_1       
        //   130: invokevirtual   java/util/Calendar.get:(I)I
        //   133: aload_3        
        //   134: iconst_1       
        //   135: invokevirtual   java/util/Calendar.get:(I)I
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: iload           5
        //   147: ifne            192
        //   150: if_icmpne       199
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: aload           4
        //   162: bipush          6
        //   164: invokevirtual   java/util/Calendar.get:(I)I
        //   167: iload           5
        //   169: ifne            196
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   178: athrow         
        //   179: aload_3        
        //   180: bipush          6
        //   182: invokevirtual   java/util/Calendar.get:(I)I
        //   185: goto            192
        //   188: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: if_icmpne       199
        //   195: iconst_1       
        //   196: goto            200
        //   199: iconst_0       
        //   200: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     48     51     55     Ljava/lang/IllegalArgumentException;
        //  56     70     73     77     Ljava/lang/IllegalArgumentException;
        //  67     91     91     95     Ljava/lang/IllegalArgumentException;
        //  97     120    123    127    Ljava/lang/IllegalArgumentException;
        //  117    138    141    145    Ljava/lang/IllegalArgumentException;
        //  145    153    156    160    Ljava/lang/IllegalArgumentException;
        //  150    172    175    179    Ljava/lang/IllegalArgumentException;
        //  160    185    188    192    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0160:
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
    
    public static boolean Vulcan_D(final Object[] array) {
        final Date date = (Date)array[0];
        final Date date2 = (Date)array[1];
        final long n = Vulcan_eq.a ^ (long)array[2];
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        long n2 = 0L;
        Label_0120: {
            Label_0093: {
                Label_0075: {
                    Date date4 = null;
                    Label_0054: {
                        try {
                            final Date date5;
                            final Date date3 = date4 = (date5 = date);
                            if (vulcan_i) {
                                break Label_0054;
                            }
                            if (date3 == null) {
                                break Label_0075;
                            }
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        Date date5 = date4 = date2;
                        try {
                            if (n < 0L || vulcan_i) {
                                break Label_0093;
                            }
                            if (date4 == null) {
                                break Label_0075;
                            }
                            break Label_0075;
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (date4 == null) {
                            throw new IllegalArgumentException(Vulcan_eq.b[0]);
                        }
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                Date date5 = date;
                try {
                    n2 = lcmp(date5.getTime(), date2.getTime());
                    if (vulcan_i) {
                        return n2 != 0L;
                    }
                    if (n2 != 0) {
                        break Label_0120;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            return n2 != 0L;
        }
        return n2 != 0L;
    }
    
    public static boolean Vulcan_u(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final long longValue = (long)array[1];
        final Calendar calendar2 = (Calendar)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        long n2 = 0L;
        Label_0126: {
            Label_0093: {
                Label_0075: {
                    Calendar calendar4 = null;
                    Label_0054: {
                        try {
                            final Calendar calendar5;
                            final Calendar calendar3 = calendar4 = (calendar5 = calendar);
                            if (!vulcan_p) {
                                break Label_0054;
                            }
                            if (calendar3 == null) {
                                break Label_0075;
                            }
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        Calendar calendar5 = calendar4 = calendar2;
                        try {
                            if (n < 0L || !vulcan_p) {
                                break Label_0093;
                            }
                            if (calendar4 == null) {
                                break Label_0075;
                            }
                            break Label_0075;
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (calendar4 == null) {
                            throw new IllegalArgumentException(Vulcan_eq.b[0]);
                        }
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                Calendar calendar5 = calendar;
                try {
                    n2 = lcmp(calendar5.getTime().getTime(), calendar2.getTime().getTime());
                    if (!vulcan_p) {
                        return n2 != 0L;
                    }
                    if (n2 != 0) {
                        break Label_0126;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            return n2 != 0L;
        }
        return n2 != 0L;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/util/Calendar;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/util/Calendar;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    36: istore          5
        //    38: aload           4
        //    40: iload           5
        //    42: ifeq            56
        //    45: ifnull          77
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_3        
        //    56: iload           5
        //    58: lload_1        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            98
        //    64: ifeq            96
        //    67: ifnonnull       94
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: new             Ljava/lang/IllegalArgumentException;
        //    80: dup            
        //    81: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //    84: iconst_0       
        //    85: aaload         
        //    86: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    89: athrow         
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aload           4
        //    96: bipush          14
        //    98: invokevirtual   java/util/Calendar.get:(I)I
        //   101: aload_3        
        //   102: bipush          14
        //   104: invokevirtual   java/util/Calendar.get:(I)I
        //   107: iload           5
        //   109: lload_1        
        //   110: lconst_0       
        //   111: lcmp           
        //   112: iflt            150
        //   115: ifeq            148
        //   118: if_icmpne       384
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: aload           4
        //   130: bipush          13
        //   132: invokevirtual   java/util/Calendar.get:(I)I
        //   135: aload_3        
        //   136: bipush          13
        //   138: invokevirtual   java/util/Calendar.get:(I)I
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: iload           5
        //   150: lload_1        
        //   151: lconst_0       
        //   152: lcmp           
        //   153: ifle            191
        //   156: ifeq            189
        //   159: if_icmpne       384
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   168: athrow         
        //   169: aload           4
        //   171: bipush          12
        //   173: invokevirtual   java/util/Calendar.get:(I)I
        //   176: aload_3        
        //   177: bipush          12
        //   179: invokevirtual   java/util/Calendar.get:(I)I
        //   182: goto            189
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   188: athrow         
        //   189: iload           5
        //   191: lload_1        
        //   192: lconst_0       
        //   193: lcmp           
        //   194: ifle            232
        //   197: ifeq            230
        //   200: if_icmpne       384
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   209: athrow         
        //   210: aload           4
        //   212: bipush          10
        //   214: invokevirtual   java/util/Calendar.get:(I)I
        //   217: aload_3        
        //   218: bipush          10
        //   220: invokevirtual   java/util/Calendar.get:(I)I
        //   223: goto            230
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   229: athrow         
        //   230: iload           5
        //   232: lload_1        
        //   233: lconst_0       
        //   234: lcmp           
        //   235: iflt            273
        //   238: ifeq            271
        //   241: if_icmpne       384
        //   244: goto            251
        //   247: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   250: athrow         
        //   251: aload           4
        //   253: bipush          6
        //   255: invokevirtual   java/util/Calendar.get:(I)I
        //   258: aload_3        
        //   259: bipush          6
        //   261: invokevirtual   java/util/Calendar.get:(I)I
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: iload           5
        //   273: lload_1        
        //   274: lconst_0       
        //   275: lcmp           
        //   276: iflt            312
        //   279: ifeq            310
        //   282: if_icmpne       384
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: aload           4
        //   294: iconst_1       
        //   295: invokevirtual   java/util/Calendar.get:(I)I
        //   298: aload_3        
        //   299: iconst_1       
        //   300: invokevirtual   java/util/Calendar.get:(I)I
        //   303: goto            310
        //   306: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   309: athrow         
        //   310: iload           5
        //   312: ifeq            361
        //   315: if_icmpne       384
        //   318: goto            325
        //   321: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   324: athrow         
        //   325: aload           4
        //   327: lload_1        
        //   328: lconst_0       
        //   329: lcmp           
        //   330: ifle            366
        //   333: iload           5
        //   335: ifeq            366
        //   338: goto            345
        //   341: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   344: athrow         
        //   345: iconst_0       
        //   346: invokevirtual   java/util/Calendar.get:(I)I
        //   349: aload_3        
        //   350: iconst_0       
        //   351: invokevirtual   java/util/Calendar.get:(I)I
        //   354: goto            361
        //   357: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   360: athrow         
        //   361: if_icmpne       384
        //   364: aload           4
        //   366: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   369: aload_3        
        //   370: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   373: if_acmpne       384
        //   376: iconst_1       
        //   377: goto            385
        //   380: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   383: athrow         
        //   384: iconst_0       
        //   385: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  38     48     51     55     Ljava/lang/IllegalArgumentException;
        //  56     70     73     77     Ljava/lang/IllegalArgumentException;
        //  67     90     90     94     Ljava/lang/IllegalArgumentException;
        //  96     121    124    128    Ljava/lang/IllegalArgumentException;
        //  118    141    144    148    Ljava/lang/IllegalArgumentException;
        //  148    162    165    169    Ljava/lang/IllegalArgumentException;
        //  159    182    185    189    Ljava/lang/IllegalArgumentException;
        //  189    203    206    210    Ljava/lang/IllegalArgumentException;
        //  200    223    226    230    Ljava/lang/IllegalArgumentException;
        //  230    244    247    251    Ljava/lang/IllegalArgumentException;
        //  241    264    267    271    Ljava/lang/IllegalArgumentException;
        //  271    285    288    292    Ljava/lang/IllegalArgumentException;
        //  282    303    306    310    Ljava/lang/IllegalArgumentException;
        //  310    318    321    325    Ljava/lang/IllegalArgumentException;
        //  315    338    341    345    Ljava/lang/IllegalArgumentException;
        //  325    354    357    361    Ljava/lang/IllegalArgumentException;
        //  366    380    380    384    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0325:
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
    
    public static Date Vulcan_g(final Object[] array) {
        return Vulcan_C(new Object[] { array[0], new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x730CCB07AB2FL), array[2], new Boolean(true) });
    }
    
    public static Date Vulcan_I(final Object[] array) {
        return Vulcan_C(new Object[] { array[0], new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x2B9406C5BD6CL), array[1], new Boolean(false) });
    }
    
    private static Date Vulcan_C(final Object[] p0) {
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
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [Ljava/lang/String;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore          4
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: lload_1        
        //    45: dup2           
        //    46: ldc2_w          59104024548863
        //    49: lxor           
        //    50: lstore          6
        //    52: dup2           
        //    53: ldc2_w          123436623207539
        //    56: lxor           
        //    57: lstore          8
        //    59: pop2           
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    63: istore          10
        //    65: aload           5
        //    67: ifnull          81
        //    70: aload_3        
        //    71: ifnonnull       99
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: new             Ljava/lang/IllegalArgumentException;
        //    84: dup            
        //    85: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //    88: bipush          11
        //    90: aaload         
        //    91: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    94: athrow         
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: new             Ljava/text/SimpleDateFormat;
        //   102: dup            
        //   103: invokespecial   java/text/SimpleDateFormat.<init>:()V
        //   106: astore          11
        //   108: aload           11
        //   110: iload           4
        //   112: invokevirtual   java/text/SimpleDateFormat.setLenient:(Z)V
        //   115: new             Ljava/text/ParsePosition;
        //   118: dup            
        //   119: iconst_0       
        //   120: invokespecial   java/text/ParsePosition.<init>:(I)V
        //   123: astore          12
        //   125: iconst_0       
        //   126: istore          13
        //   128: iload           13
        //   130: aload_3        
        //   131: arraylength    
        //   132: if_icmpge       476
        //   135: aload_3        
        //   136: iload           13
        //   138: aaload         
        //   139: astore          14
        //   141: aload_3        
        //   142: iload           13
        //   144: aaload         
        //   145: iload           10
        //   147: ifeq            198
        //   150: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //   153: iconst_1       
        //   154: aaload         
        //   155: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   158: ifeq            183
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   167: athrow         
        //   168: aload           14
        //   170: iconst_0       
        //   171: aload           14
        //   173: invokevirtual   java/lang/String.length:()I
        //   176: iconst_1       
        //   177: isub           
        //   178: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   181: astore          14
        //   183: aload           11
        //   185: aload           14
        //   187: invokevirtual   java/text/SimpleDateFormat.applyPattern:(Ljava/lang/String;)V
        //   190: aload           12
        //   192: iconst_0       
        //   193: invokevirtual   java/text/ParsePosition.setIndex:(I)V
        //   196: aload           5
        //   198: astore          15
        //   200: aload_3        
        //   201: iload           13
        //   203: aaload         
        //   204: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //   207: iconst_2       
        //   208: aaload         
        //   209: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   212: iload           10
        //   214: ifeq            279
        //   217: ifeq            401
        //   220: goto            227
        //   223: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   226: athrow         
        //   227: lload           8
        //   229: aload           15
        //   231: iconst_0       
        //   232: iconst_3       
        //   233: anewarray       Ljava/lang/Object;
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
        //   269: invokestatic    ac/vulcan/anticheat/Vulcan_eq.Vulcan_m:([Ljava/lang/Object;)I
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: istore          16
        //   281: iload           16
        //   283: iflt            401
        //   286: aload           15
        //   288: iload           16
        //   290: lload           6
        //   292: iconst_3       
        //   293: anewarray       Ljava/lang/Object;
        //   296: dup_x2         
        //   297: dup_x2         
        //   298: pop            
        //   299: new             Ljava/lang/Long;
        //   302: dup_x2         
        //   303: dup_x2         
        //   304: pop            
        //   305: invokespecial   java/lang/Long.<init>:(J)V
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
        //   324: dup_x1         
        //   325: swap           
        //   326: iconst_0       
        //   327: swap           
        //   328: aastore        
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_eq.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/String;
        //   332: astore          15
        //   334: lload           8
        //   336: aload           15
        //   338: iinc            16, 1
        //   341: iload           16
        //   343: iconst_3       
        //   344: anewarray       Ljava/lang/Object;
        //   347: dup_x1         
        //   348: swap           
        //   349: new             Ljava/lang/Integer;
        //   352: dup_x1         
        //   353: swap           
        //   354: invokespecial   java/lang/Integer.<init>:(I)V
        //   357: iconst_2       
        //   358: swap           
        //   359: aastore        
        //   360: dup_x1         
        //   361: swap           
        //   362: iconst_1       
        //   363: swap           
        //   364: aastore        
        //   365: dup_x2         
        //   366: dup_x2         
        //   367: pop            
        //   368: new             Ljava/lang/Long;
        //   371: dup_x2         
        //   372: dup_x2         
        //   373: pop            
        //   374: invokespecial   java/lang/Long.<init>:(J)V
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokestatic    ac/vulcan/anticheat/Vulcan_eq.Vulcan_m:([Ljava/lang/Object;)I
        //   383: istore          16
        //   385: iload           10
        //   387: ifeq            128
        //   390: iload           10
        //   392: lload_1        
        //   393: lconst_0       
        //   394: lcmp           
        //   395: iflt            212
        //   398: ifne            281
        //   401: aload           11
        //   403: aload           15
        //   405: aload           12
        //   407: invokevirtual   java/text/SimpleDateFormat.parse:(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;
        //   410: astore          16
        //   412: iload           10
        //   414: lload_1        
        //   415: lconst_0       
        //   416: lcmp           
        //   417: iflt            130
        //   420: lload_1        
        //   421: lconst_0       
        //   422: lcmp           
        //   423: iflt            473
        //   426: ifeq            471
        //   429: aload           16
        //   431: ifnull          468
        //   434: goto            441
        //   437: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   440: athrow         
        //   441: aload           12
        //   443: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   446: aload           15
        //   448: invokevirtual   java/lang/String.length:()I
        //   451: if_icmpne       468
        //   454: goto            461
        //   457: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   460: athrow         
        //   461: aload           16
        //   463: areturn        
        //   464: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   467: athrow         
        //   468: iinc            13, 1
        //   471: iload           10
        //   473: ifne            128
        //   476: lload_1        
        //   477: lconst_0       
        //   478: lcmp           
        //   479: ifle            135
        //   482: new             Ljava/text/ParseException;
        //   485: dup            
        //   486: new             Ljava/lang/StringBuffer;
        //   489: dup            
        //   490: invokespecial   java/lang/StringBuffer.<init>:()V
        //   493: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //   496: bipush          19
        //   498: aaload         
        //   499: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   502: aload           5
        //   504: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   507: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   510: iconst_m1      
        //   511: invokespecial   java/text/ParseException.<init>:(Ljava/lang/String;I)V
        //   514: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                      
        //  -----  -----  -----  -----  --------------------------
        //  65     74     77     81     Ljava/text/ParseException;
        //  70     95     95     99     Ljava/text/ParseException;
        //  141    161    164    168    Ljava/text/ParseException;
        //  200    220    223    227    Ljava/text/ParseException;
        //  217    272    275    279    Ljava/text/ParseException;
        //  412    434    437    441    Ljava/text/ParseException;
        //  429    454    457    461    Ljava/text/ParseException;
        //  441    464    464    468    Ljava/text/ParseException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0441:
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
    
    private static int Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue ^ 0xA58807F55C0L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        int n2 = Vulcan_eo.Vulcan_X(new Object[] { s, new Integer(43), new Integer(intValue), new Long(n) });
        final boolean b = vulcan_p;
        int n3 = 0;
        Label_0188: {
            try {
                n3 = n2;
                if (!b) {
                    return n3;
                }
                if (n3 >= 0) {
                    break Label_0188;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            n2 = Vulcan_eo.Vulcan_X(new Object[] { s, new Integer(45), new Integer(intValue), new Long(n) });
        }
        return n3;
    }
    
    private static String Vulcan_s(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_1       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    39: aload_3        
        //    40: astore          6
        //    42: istore          5
        //    44: iload           4
        //    46: iload           5
        //    48: ifne            72
        //    51: iflt            296
        //    54: goto            61
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    60: athrow         
        //    61: iload           4
        //    63: iconst_5       
        //    64: iadd           
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: lload_1        
        //    73: lconst_0       
        //    74: lcmp           
        //    75: ifle            127
        //    78: iload           5
        //    80: ifne            127
        //    83: aload_3        
        //    84: invokevirtual   java/lang/String.length:()I
        //    87: if_icmpge       296
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: aload_3        
        //    98: iload           5
        //   100: ifne            298
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: iload           4
        //   112: iconst_1       
        //   113: iadd           
        //   114: invokevirtual   java/lang/String.charAt:(I)C
        //   117: invokestatic    java/lang/Character.isDigit:(C)Z
        //   120: goto            127
        //   123: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: ifeq            296
        //   130: aload_3        
        //   131: iload           5
        //   133: ifne            298
        //   136: goto            143
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   142: athrow         
        //   143: iload           4
        //   145: iconst_2       
        //   146: iadd           
        //   147: invokevirtual   java/lang/String.charAt:(I)C
        //   150: invokestatic    java/lang/Character.isDigit:(C)Z
        //   153: ifeq            296
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   162: athrow         
        //   163: aload_3        
        //   164: iload           5
        //   166: ifne            298
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: iload           4
        //   178: iconst_3       
        //   179: iadd           
        //   180: invokevirtual   java/lang/String.charAt:(I)C
        //   183: bipush          58
        //   185: if_icmpne       296
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: aload_3        
        //   196: iload           5
        //   198: ifne            298
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: iload           4
        //   210: iconst_4       
        //   211: iadd           
        //   212: invokevirtual   java/lang/String.charAt:(I)C
        //   215: invokestatic    java/lang/Character.isDigit:(C)Z
        //   218: ifeq            296
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   227: athrow         
        //   228: aload_3        
        //   229: iload           5
        //   231: ifne            298
        //   234: goto            241
        //   237: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   240: athrow         
        //   241: iload           4
        //   243: iconst_5       
        //   244: iadd           
        //   245: invokevirtual   java/lang/String.charAt:(I)C
        //   248: invokestatic    java/lang/Character.isDigit:(C)Z
        //   251: ifeq            296
        //   254: goto            261
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: new             Ljava/lang/StringBuffer;
        //   264: dup            
        //   265: invokespecial   java/lang/StringBuffer.<init>:()V
        //   268: aload_3        
        //   269: iconst_0       
        //   270: iload           4
        //   272: iconst_3       
        //   273: iadd           
        //   274: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   277: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   280: aload_3        
        //   281: iload           4
        //   283: iconst_4       
        //   284: iadd           
        //   285: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   288: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   291: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   294: astore          6
        //   296: aload           6
        //   298: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  44     54     57     61     Ljava/lang/IllegalArgumentException;
        //  51     65     68     72     Ljava/lang/IllegalArgumentException;
        //  72     90     93     97     Ljava/lang/IllegalArgumentException;
        //  83     103    106    110    Ljava/lang/IllegalArgumentException;
        //  97     120    123    127    Ljava/lang/IllegalArgumentException;
        //  127    136    139    143    Ljava/lang/IllegalArgumentException;
        //  130    156    159    163    Ljava/lang/IllegalArgumentException;
        //  143    169    172    176    Ljava/lang/IllegalArgumentException;
        //  163    188    191    195    Ljava/lang/IllegalArgumentException;
        //  176    201    204    208    Ljava/lang/IllegalArgumentException;
        //  195    221    224    228    Ljava/lang/IllegalArgumentException;
        //  208    234    237    241    Ljava/lang/IllegalArgumentException;
        //  228    254    257    261    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
    
    public static Date Vulcan_F(final Object[] array) {
        return Vulcan_D(new Object[] { array[1], new Integer(1), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x580B20DD9A2CL) });
    }
    
    public static Date Vulcan_d(final Object[] array) {
        return Vulcan_D(new Object[] { array[0], new Integer(2), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x14586A0FA4DL) });
    }
    
    public static Date Vulcan__(final Object[] array) {
        return Vulcan_D(new Object[] { array[0], new Integer(3), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x5EA8832820F0L) });
    }
    
    public static Date Vulcan_h(final Object[] array) {
        return Vulcan_D(new Object[] { array[1], new Integer(5), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x6CA4C6CD0ACCL) });
    }
    
    public static Date Vulcan_m(final Object[] array) {
        return Vulcan_D(new Object[] { array[1], new Integer(11), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x7A0359F56742L) });
    }
    
    public static Date Vulcan_Q(final Object[] array) {
        return Vulcan_D(new Object[] { array[0], new Integer(12), new Integer((int)array[1]), new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x54EF27890A68L) });
    }
    
    public static Date Vulcan_J(final Object[] array) {
        return Vulcan_D(new Object[] { array[0], new Integer(13), new Integer((int)array[1]), new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x1587915DC52AL) });
    }
    
    public static Date Vulcan_x(final Object[] array) {
        return Vulcan_D(new Object[] { array[1], new Integer(14), new Integer((int)array[2]), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x13DD984AE7E6L) });
    }
    
    public static Date Vulcan_D(final Object[] array) {
        final Date time = (Date)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = Vulcan_eq.a ^ (long)array[3];
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        instance.add(intValue, intValue2);
        return instance.getTime();
    }
    
    public static Date Vulcan_b(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x35ED4A32A193L), array[1], new Integer(1), new Integer((int)array[2]) });
    }
    
    public static Date Vulcan_e(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x72A033FC2189L), array[0], new Integer(2), new Integer((int)array[1]) });
    }
    
    public static Date Vulcan_v(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x7441888716E6L), array[0], new Integer(5), new Integer((int)array[2]) });
    }
    
    public static Date Vulcan_S(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x276D01715686L), array[0], new Integer(11), new Integer((int)array[2]) });
    }
    
    public static Date Vulcan_N(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x129E4EC0A357L), array[0], new Integer(12), new Integer((int)array[1]) });
    }
    
    public static Date Vulcan_W(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[1] ^ 0xCC091F17F44L), array[0], new Integer(13), new Integer((int)array[2]) });
    }
    
    public static Date Vulcan_Z(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x6847192F22EDL), array[0], new Integer(14), new Integer((int)array[2]) });
    }
    
    private static Date Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final Date time = (Date)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = Vulcan_eq.a ^ longValue;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setLenient(false);
        instance.setTime(time);
        instance.set(intValue, intValue2);
        return instance.getTime();
    }
    
    public static Calendar Vulcan_k(final Object[] array) {
        final Date time = (Date)array[0];
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return instance;
    }
    
    public static Date Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final Date time = (Date)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x2837DFC5BAE4L;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        Vulcan_c(new Object[] { new Long(value), instance, new Integer(intValue), new Integer(1) });
        return instance.getTime();
    }
    
    public static Calendar Vulcan_L(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x155B2E5A9F0CL;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Calendar calendar3 = null;
        Label_0092: {
            Label_0067: {
                Calendar calendar2;
                try {
                    calendar2 = (calendar3 = calendar);
                    if (vulcan_i) {
                        break Label_0092;
                    }
                    if (calendar2 == null) {
                        break Label_0067;
                    }
                    break Label_0067;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (calendar2 == null) {
                        throw new IllegalArgumentException(Vulcan_eq.b[0]);
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            calendar3 = (Calendar)calendar.clone();
        }
        final Calendar calendar4 = calendar3;
        Vulcan_c(new Object[] { new Long(value), calendar4, new Integer(intValue), new Integer(1) });
        return calendar4;
    }
    
    public static Date Vulcan_P(final Object[] array) {
        final Object obj = array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final long n2 = n ^ 0x101805B8C39DL;
        final long value = n ^ 0x2D74F427E675L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        boolean b2 = false;
        Date date2 = null;
        Label_0162: {
            Label_0109: {
                boolean b = false;
                Label_0091: {
                    Label_0073: {
                        Date date;
                        try {
                            final Object o;
                            date = (Date)(o = obj);
                            if (vulcan_i) {
                                break Label_0091;
                            }
                            if (date == null) {
                                break Label_0073;
                            }
                            break Label_0073;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (date == null) {
                                throw new IllegalArgumentException(Vulcan_eq.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Object o = obj;
                    try {
                        b = (b2 = (o instanceof Date));
                        if (vulcan_i) {
                            break Label_0162;
                        }
                        if (b) {
                            break Label_0109;
                        }
                        break Label_0162;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (b) {
                        return Vulcan_k(new Object[] { new Long(value), (Date)obj, new Integer(intValue) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            try {
                date2 = (Date)obj;
                if (vulcan_i) {
                    return Vulcan_L(new Object[] { (Calendar)date2, new Long(n2), new Integer(intValue) }).getTime();
                }
                b2 = (date2 instanceof Calendar);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
        }
        if (!b2) {
            throw new ClassCastException(Vulcan_eq.b[15] + obj);
        }
        return Vulcan_L(new Object[] { (Calendar)date2, new Long(n2), new Integer(intValue) }).getTime();
    }
    
    public static Date Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final Date time = (Date)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x2C6D7463D7E2L;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        Vulcan_c(new Object[] { new Long(value), instance, new Integer(intValue), new Integer(0) });
        return instance.getTime();
    }
    
    public static Calendar Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final Calendar calendar = (Calendar)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x758972A0648AL;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        Calendar calendar3 = null;
        Label_0092: {
            Label_0067: {
                Calendar calendar2;
                try {
                    calendar2 = (calendar3 = calendar);
                    if (vulcan_i) {
                        break Label_0092;
                    }
                    if (calendar2 == null) {
                        break Label_0067;
                    }
                    break Label_0067;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (calendar2 == null) {
                        throw new IllegalArgumentException(Vulcan_eq.b[0]);
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            calendar3 = (Calendar)calendar.clone();
        }
        final Calendar calendar4 = calendar3;
        Vulcan_c(new Object[] { new Long(value), calendar4, new Integer(intValue), new Integer(0) });
        return calendar4;
    }
    
    public static Date Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final Object obj = array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final long value = n ^ 0x775345496BD8L;
        final long n2 = n ^ 0x2EB7438AD8B0L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        boolean b2 = false;
        Date date2 = null;
        Label_0160: {
            Label_0108: {
                boolean b = false;
                Label_0090: {
                    Label_0072: {
                        Date date;
                        try {
                            final Object o;
                            date = (Date)(o = obj);
                            if (vulcan_i) {
                                break Label_0090;
                            }
                            if (date == null) {
                                break Label_0072;
                            }
                            break Label_0072;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (date == null) {
                                throw new IllegalArgumentException(Vulcan_eq.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Object o = obj;
                    try {
                        b = (b2 = (o instanceof Date));
                        if (vulcan_i) {
                            break Label_0160;
                        }
                        if (b) {
                            break Label_0108;
                        }
                        break Label_0160;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (b) {
                        return Vulcan_t(new Object[] { new Long(value), (Date)obj, new Integer(intValue) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            try {
                date2 = (Date)obj;
                if (vulcan_i) {
                    return Vulcan_E(new Object[] { new Long(n2), (Calendar)date2, new Integer(intValue) }).getTime();
                }
                b2 = (date2 instanceof Calendar);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
        }
        if (!b2) {
            throw new ClassCastException(Vulcan_eq.b[12] + obj);
        }
        return Vulcan_E(new Object[] { new Long(n2), (Calendar)date2, new Integer(intValue) }).getTime();
    }
    
    public static Date Vulcan_u(final Object[] array) {
        final Date time = (Date)array[0];
        final int intValue = (int)array[1];
        final long value = Vulcan_eq.a ^ (long)array[2] ^ 0x5DE511C8515L;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        Vulcan_c(new Object[] { new Long(value), instance, new Integer(intValue), new Integer(2) });
        return instance.getTime();
    }
    
    public static Calendar Vulcan_h(final Object[] array) {
        final long longValue = (long)array[0];
        final Calendar calendar = (Calendar)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x583566CF1E77L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Calendar calendar3 = null;
        Label_0089: {
            Label_0065: {
                Calendar calendar2;
                try {
                    calendar2 = (calendar3 = calendar);
                    if (!vulcan_p) {
                        break Label_0089;
                    }
                    if (calendar2 == null) {
                        break Label_0065;
                    }
                    break Label_0065;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (calendar2 == null) {
                        throw new IllegalArgumentException(Vulcan_eq.b[0]);
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            calendar3 = (Calendar)calendar.clone();
        }
        final Calendar calendar4 = calendar3;
        Vulcan_c(new Object[] { new Long(value), calendar4, new Integer(intValue), new Integer(2) });
        return calendar4;
    }
    
    public static Date Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final long n2 = n ^ 0x3A32CBDF2E82L;
        final long value = n ^ 0x67D9FC0CB5E0L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        boolean b2 = false;
        Date date2 = null;
        Label_0164: {
            Label_0111: {
                boolean b = false;
                Label_0093: {
                    Label_0074: {
                        Date date;
                        try {
                            final Object o2;
                            date = (Date)(o2 = o);
                            if (vulcan_i) {
                                break Label_0093;
                            }
                            if (date == null) {
                                break Label_0074;
                            }
                            break Label_0074;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (date == null) {
                                throw new IllegalArgumentException(Vulcan_eq.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Object o2 = o;
                    try {
                        b = (b2 = (o2 instanceof Date));
                        if (vulcan_i) {
                            break Label_0164;
                        }
                        if (b) {
                            break Label_0111;
                        }
                        break Label_0164;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (b) {
                        return Vulcan_u(new Object[] { (Date)o, new Integer(intValue), new Long(value) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            try {
                date2 = (Date)o;
                if (vulcan_i) {
                    return Vulcan_h(new Object[] { new Long(n2), (Calendar)date2, new Integer(intValue) }).getTime();
                }
                b2 = (date2 instanceof Calendar);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
        }
        if (!b2) {
            throw new ClassCastException(Vulcan_eq.b[3] + ((Date)o).getClass());
        }
        return Vulcan_h(new Object[] { new Long(n2), (Calendar)date2, new Integer(intValue) }).getTime();
    }
    
    private static void Vulcan_c(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/Calendar;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          5
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    49: istore          6
        //    51: aload_2        
        //    52: iconst_1       
        //    53: invokevirtual   java/util/Calendar.get:(I)I
        //    56: ldc_w           280000000
        //    59: iload           6
        //    61: ifeq            96
        //    64: if_icmple       92
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: new             Ljava/lang/ArithmeticException;
        //    77: dup            
        //    78: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //    81: bipush          17
        //    83: aaload         
        //    84: invokespecial   java/lang/ArithmeticException.<init>:(Ljava/lang/String;)V
        //    87: athrow         
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: iload           5
        //    94: bipush          14
        //    96: if_icmpne       100
        //    99: return         
        //   100: aload_2        
        //   101: invokevirtual   java/util/Calendar.getTime:()Ljava/util/Date;
        //   104: astore          7
        //   106: aload           7
        //   108: invokevirtual   java/util/Date.getTime:()J
        //   111: lstore          8
        //   113: iconst_0       
        //   114: istore          10
        //   116: aload_2        
        //   117: bipush          14
        //   119: invokevirtual   java/util/Calendar.get:(I)I
        //   122: istore          11
        //   124: iconst_0       
        //   125: iload_1        
        //   126: iload           6
        //   128: lload_3        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            161
        //   134: ifeq            159
        //   137: if_icmpeq       174
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: iload           11
        //   149: sipush          500
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: iload           6
        //   161: ifeq            204
        //   164: if_icmpge       182
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   173: athrow         
        //   174: lload           8
        //   176: iload           11
        //   178: i2l            
        //   179: lsub           
        //   180: lstore          8
        //   182: iload           5
        //   184: iload           6
        //   186: lload_3        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            197
        //   192: ifeq            216
        //   195: bipush          13
        //   197: goto            204
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: if_icmpne       210
        //   207: iconst_1       
        //   208: istore          10
        //   210: aload_2        
        //   211: bipush          13
        //   213: invokevirtual   java/util/Calendar.get:(I)I
        //   216: istore          12
        //   218: iload           10
        //   220: iload           6
        //   222: lload_3        
        //   223: lconst_0       
        //   224: lcmp           
        //   225: iflt            313
        //   228: ifeq            311
        //   231: ifne            309
        //   234: goto            241
        //   237: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   240: athrow         
        //   241: iconst_0       
        //   242: iload_1        
        //   243: iload           6
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            284
        //   251: ifeq            282
        //   254: goto            261
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: if_icmpeq       297
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: iload           12
        //   273: bipush          30
        //   275: goto            282
        //   278: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   281: athrow         
        //   282: iload           6
        //   284: ifeq            331
        //   287: if_icmpge       309
        //   290: goto            297
        //   293: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   296: athrow         
        //   297: lload           8
        //   299: iload           12
        //   301: i2l            
        //   302: ldc2_w          1000
        //   305: lmul           
        //   306: lsub           
        //   307: lstore          8
        //   309: iload           5
        //   311: iload           6
        //   313: lload_3        
        //   314: lconst_0       
        //   315: lcmp           
        //   316: iflt            324
        //   319: ifeq            343
        //   322: bipush          12
        //   324: goto            331
        //   327: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   330: athrow         
        //   331: if_icmpne       337
        //   334: iconst_1       
        //   335: istore          10
        //   337: aload_2        
        //   338: bipush          12
        //   340: invokevirtual   java/util/Calendar.get:(I)I
        //   343: istore          13
        //   345: iload           10
        //   347: iload           6
        //   349: ifeq            438
        //   352: ifne            430
        //   355: goto            362
        //   358: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   361: athrow         
        //   362: iconst_0       
        //   363: iload_1        
        //   364: iload           6
        //   366: ifeq            415
        //   369: goto            376
        //   372: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   375: athrow         
        //   376: if_icmpeq       418
        //   379: goto            386
        //   382: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   385: athrow         
        //   386: iload           13
        //   388: iload           6
        //   390: lload_3        
        //   391: lconst_0       
        //   392: lcmp           
        //   393: ifle            440
        //   396: ifeq            438
        //   399: goto            406
        //   402: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   405: athrow         
        //   406: bipush          30
        //   408: goto            415
        //   411: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   414: athrow         
        //   415: if_icmpge       430
        //   418: lload           8
        //   420: iload           13
        //   422: i2l            
        //   423: ldc2_w          60000
        //   426: lmul           
        //   427: lsub           
        //   428: lstore          8
        //   430: aload           7
        //   432: invokevirtual   java/util/Date.getTime:()J
        //   435: lload           8
        //   437: lcmp           
        //   438: iload           6
        //   440: ifeq            474
        //   443: ifeq            473
        //   446: goto            453
        //   449: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   452: athrow         
        //   453: aload           7
        //   455: lload           8
        //   457: invokevirtual   java/util/Date.setTime:(J)V
        //   460: aload_2        
        //   461: aload           7
        //   463: invokevirtual   java/util/Calendar.setTime:(Ljava/util/Date;)V
        //   466: goto            473
        //   469: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   472: athrow         
        //   473: iconst_0       
        //   474: istore          14
        //   476: iconst_0       
        //   477: istore          15
        //   479: iload           15
        //   481: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //   484: arraylength    
        //   485: if_icmpge       1324
        //   488: iconst_0       
        //   489: istore          16
        //   491: iload           16
        //   493: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //   496: iload           15
        //   498: aaload         
        //   499: arraylength    
        //   500: if_icmpge       899
        //   503: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //   506: iload           15
        //   508: aaload         
        //   509: iload           16
        //   511: iaload         
        //   512: iload           5
        //   514: iload           6
        //   516: ifeq            485
        //   519: iload           6
        //   521: lload_3        
        //   522: lconst_0       
        //   523: lcmp           
        //   524: iflt            516
        //   527: lload_3        
        //   528: lconst_0       
        //   529: lcmp           
        //   530: ifle            557
        //   533: ifeq            555
        //   536: if_icmpne       891
        //   539: goto            546
        //   542: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   545: athrow         
        //   546: iload_1        
        //   547: iconst_2       
        //   548: goto            555
        //   551: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   554: athrow         
        //   555: iload           6
        //   557: lload_3        
        //   558: lconst_0       
        //   559: lcmp           
        //   560: iflt            643
        //   563: ifeq            635
        //   566: if_icmpeq       630
        //   569: goto            576
        //   572: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   575: athrow         
        //   576: iload_1        
        //   577: iload           6
        //   579: lload_3        
        //   580: lconst_0       
        //   581: lcmp           
        //   582: ifle            617
        //   585: ifeq            615
        //   588: goto            595
        //   591: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   594: athrow         
        //   595: iconst_1       
        //   596: if_icmpne       890
        //   599: goto            606
        //   602: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   605: athrow         
        //   606: iload           14
        //   608: goto            615
        //   611: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   614: athrow         
        //   615: iload           6
        //   617: ifeq            632
        //   620: ifeq            890
        //   623: goto            630
        //   626: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   629: athrow         
        //   630: iload           5
        //   632: sipush          1001
        //   635: lload_3        
        //   636: lconst_0       
        //   637: lcmp           
        //   638: iflt            775
        //   641: iload           6
        //   643: ifeq            775
        //   646: if_icmpne       746
        //   649: goto            656
        //   652: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   655: athrow         
        //   656: aload_2        
        //   657: iconst_5       
        //   658: iload           6
        //   660: lload_3        
        //   661: lconst_0       
        //   662: lcmp           
        //   663: iflt            732
        //   666: ifeq            731
        //   669: goto            676
        //   672: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   675: athrow         
        //   676: lload_3        
        //   677: lconst_0       
        //   678: lcmp           
        //   679: iflt            724
        //   682: invokevirtual   java/util/Calendar.get:(I)I
        //   685: iconst_1       
        //   686: if_icmpne       715
        //   689: goto            696
        //   692: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   695: athrow         
        //   696: aload_2        
        //   697: iconst_5       
        //   698: bipush          15
        //   700: invokevirtual   java/util/Calendar.add:(II)V
        //   703: iload           6
        //   705: ifne            890
        //   708: goto            715
        //   711: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   714: athrow         
        //   715: aload_2        
        //   716: iconst_5       
        //   717: bipush          -15
        //   719: invokevirtual   java/util/Calendar.add:(II)V
        //   722: aload_2        
        //   723: iconst_2       
        //   724: goto            731
        //   727: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   730: athrow         
        //   731: iconst_1       
        //   732: invokevirtual   java/util/Calendar.add:(II)V
        //   735: iload           6
        //   737: lload_3        
        //   738: lconst_0       
        //   739: lcmp           
        //   740: iflt            748
        //   743: ifne            890
        //   746: iload           5
        //   748: lload_3        
        //   749: lconst_0       
        //   750: lcmp           
        //   751: ifle            809
        //   754: iload           6
        //   756: ifeq            809
        //   759: goto            766
        //   762: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   765: athrow         
        //   766: bipush          9
        //   768: goto            775
        //   771: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   774: athrow         
        //   775: if_icmpne       870
        //   778: aload_2        
        //   779: bipush          11
        //   781: iload           6
        //   783: lload_3        
        //   784: lconst_0       
        //   785: lcmp           
        //   786: iflt            856
        //   789: ifeq            855
        //   792: goto            799
        //   795: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   798: athrow         
        //   799: invokevirtual   java/util/Calendar.get:(I)I
        //   802: goto            809
        //   805: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   808: athrow         
        //   809: lload_3        
        //   810: lconst_0       
        //   811: lcmp           
        //   812: ifle            828
        //   815: ifne            838
        //   818: aload_2        
        //   819: bipush          11
        //   821: bipush          12
        //   823: invokevirtual   java/util/Calendar.add:(II)V
        //   826: iload           6
        //   828: ifne            890
        //   831: goto            838
        //   834: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   837: athrow         
        //   838: aload_2        
        //   839: bipush          11
        //   841: bipush          -12
        //   843: invokevirtual   java/util/Calendar.add:(II)V
        //   846: aload_2        
        //   847: iconst_5       
        //   848: goto            855
        //   851: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   854: athrow         
        //   855: iconst_1       
        //   856: invokevirtual   java/util/Calendar.add:(II)V
        //   859: lload_3        
        //   860: lconst_0       
        //   861: lcmp           
        //   862: ifle            883
        //   865: iload           6
        //   867: ifne            890
        //   870: aload_2        
        //   871: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //   874: iload           15
        //   876: aaload         
        //   877: iconst_0       
        //   878: iaload         
        //   879: iconst_1       
        //   880: invokevirtual   java/util/Calendar.add:(II)V
        //   883: goto            890
        //   886: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   889: athrow         
        //   890: return         
        //   891: iinc            16, 1
        //   894: iload           6
        //   896: ifne            491
        //   899: iconst_0       
        //   900: istore          16
        //   902: iconst_0       
        //   903: istore          17
        //   905: iload           5
        //   907: iload           6
        //   909: lload_3        
        //   910: lconst_0       
        //   911: lcmp           
        //   912: ifle            514
        //   915: ifeq            1161
        //   918: lookupswitch {
        //                9: 1056
        //             1001: 948
        //          default: 1159
        //        }
        //   944: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   947: athrow         
        //   948: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //   951: iload           15
        //   953: aaload         
        //   954: iconst_0       
        //   955: iaload         
        //   956: iload           6
        //   958: ifeq            1161
        //   961: goto            968
        //   964: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   967: athrow         
        //   968: iconst_5       
        //   969: if_icmpne       1159
        //   972: goto            979
        //   975: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   978: athrow         
        //   979: aload_2        
        //   980: iconst_5       
        //   981: invokevirtual   java/util/Calendar.get:(I)I
        //   984: iconst_1       
        //   985: isub           
        //   986: istore          16
        //   988: iload           16
        //   990: bipush          15
        //   992: iload           6
        //   994: ifeq            1032
        //   997: if_icmplt       1010
        //  1000: goto            1007
        //  1003: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1006: athrow         
        //  1007: iinc            16, -15
        //  1010: iload           16
        //  1012: iload           6
        //  1014: lload_3        
        //  1015: lconst_0       
        //  1016: lcmp           
        //  1017: iflt            1025
        //  1020: ifeq            1036
        //  1023: bipush          7
        //  1025: goto            1032
        //  1028: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1031: athrow         
        //  1032: if_icmple       1039
        //  1035: iconst_1       
        //  1036: goto            1040
        //  1039: iconst_0       
        //  1040: istore          14
        //  1042: iconst_1       
        //  1043: istore          17
        //  1045: iload           6
        //  1047: lload_3        
        //  1048: lconst_0       
        //  1049: lcmp           
        //  1050: ifle            1064
        //  1053: ifne            1159
        //  1056: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1059: iload           15
        //  1061: aaload         
        //  1062: iconst_0       
        //  1063: iaload         
        //  1064: iload           6
        //  1066: lload_3        
        //  1067: lconst_0       
        //  1068: lcmp           
        //  1069: ifle            1169
        //  1072: ifeq            1161
        //  1075: goto            1082
        //  1078: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1081: athrow         
        //  1082: bipush          11
        //  1084: if_icmpne       1159
        //  1087: goto            1094
        //  1090: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1093: athrow         
        //  1094: aload_2        
        //  1095: bipush          11
        //  1097: invokevirtual   java/util/Calendar.get:(I)I
        //  1100: istore          16
        //  1102: iload           16
        //  1104: bipush          12
        //  1106: iload           6
        //  1108: ifeq            1146
        //  1111: if_icmplt       1124
        //  1114: goto            1121
        //  1117: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1120: athrow         
        //  1121: iinc            16, -12
        //  1124: iload           16
        //  1126: iload           6
        //  1128: lload_3        
        //  1129: lconst_0       
        //  1130: lcmp           
        //  1131: iflt            1139
        //  1134: ifeq            1150
        //  1137: bipush          6
        //  1139: goto            1146
        //  1142: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1145: athrow         
        //  1146: if_icmplt       1153
        //  1149: iconst_1       
        //  1150: goto            1154
        //  1153: iconst_0       
        //  1154: istore          14
        //  1156: iconst_1       
        //  1157: istore          17
        //  1159: iload           17
        //  1161: lload_3        
        //  1162: lconst_0       
        //  1163: lcmp           
        //  1164: ifle            1273
        //  1167: iload           6
        //  1169: ifeq            1273
        //  1172: ifne            1271
        //  1175: goto            1182
        //  1178: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1181: athrow         
        //  1182: aload_2        
        //  1183: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1186: iload           15
        //  1188: aaload         
        //  1189: iconst_0       
        //  1190: iaload         
        //  1191: invokevirtual   java/util/Calendar.getActualMinimum:(I)I
        //  1194: istore          18
        //  1196: aload_2        
        //  1197: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1200: iload           15
        //  1202: aaload         
        //  1203: iconst_0       
        //  1204: iaload         
        //  1205: invokevirtual   java/util/Calendar.getActualMaximum:(I)I
        //  1208: istore          19
        //  1210: aload_2        
        //  1211: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1214: iload           15
        //  1216: aaload         
        //  1217: iconst_0       
        //  1218: iaload         
        //  1219: invokevirtual   java/util/Calendar.get:(I)I
        //  1222: iload           18
        //  1224: isub           
        //  1225: istore          16
        //  1227: iload           16
        //  1229: iload           6
        //  1231: lload_3        
        //  1232: lconst_0       
        //  1233: lcmp           
        //  1234: ifle            1247
        //  1237: ifeq            1265
        //  1240: iload           19
        //  1242: iload           18
        //  1244: isub           
        //  1245: iconst_2       
        //  1246: idiv           
        //  1247: if_icmple       1268
        //  1250: goto            1257
        //  1253: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1256: athrow         
        //  1257: iconst_1       
        //  1258: goto            1265
        //  1261: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1264: athrow         
        //  1265: goto            1269
        //  1268: iconst_0       
        //  1269: istore          14
        //  1271: iload           16
        //  1273: lload_3        
        //  1274: lconst_0       
        //  1275: lcmp           
        //  1276: ifle            1321
        //  1279: ifeq            1316
        //  1282: aload_2        
        //  1283: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1286: iload           15
        //  1288: aaload         
        //  1289: iconst_0       
        //  1290: iaload         
        //  1291: aload_2        
        //  1292: getstatic       ac/vulcan/anticheat/Vulcan_eq.Vulcan_H:[[I
        //  1295: iload           15
        //  1297: aaload         
        //  1298: iconst_0       
        //  1299: iaload         
        //  1300: invokevirtual   java/util/Calendar.get:(I)I
        //  1303: iload           16
        //  1305: isub           
        //  1306: invokevirtual   java/util/Calendar.set:(II)V
        //  1309: goto            1316
        //  1312: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1315: athrow         
        //  1316: iinc            15, 1
        //  1319: iload           6
        //  1321: ifne            479
        //  1324: lload_3        
        //  1325: lconst_0       
        //  1326: lcmp           
        //  1327: iflt            488
        //  1330: new             Ljava/lang/IllegalArgumentException;
        //  1333: dup            
        //  1334: new             Ljava/lang/StringBuffer;
        //  1337: dup            
        //  1338: invokespecial   java/lang/StringBuffer.<init>:()V
        //  1341: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //  1344: astore          20
        //  1346: aload           20
        //  1348: bipush          7
        //  1350: aaload         
        //  1351: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1354: iload           5
        //  1356: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //  1359: aload           20
        //  1361: bipush          13
        //  1363: aaload         
        //  1364: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1367: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //  1370: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //  1373: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  51     67     70     74     Ljava/lang/IllegalArgumentException;
        //  64     88     88     92     Ljava/lang/IllegalArgumentException;
        //  124    140    143    147    Ljava/lang/IllegalArgumentException;
        //  137    152    155    159    Ljava/lang/IllegalArgumentException;
        //  159    167    170    174    Ljava/lang/IllegalArgumentException;
        //  182    197    200    204    Ljava/lang/IllegalArgumentException;
        //  218    234    237    241    Ljava/lang/IllegalArgumentException;
        //  231    254    257    261    Ljava/lang/IllegalArgumentException;
        //  241    264    267    271    Ljava/lang/IllegalArgumentException;
        //  261    275    278    282    Ljava/lang/IllegalArgumentException;
        //  282    290    293    297    Ljava/lang/IllegalArgumentException;
        //  311    324    327    331    Ljava/lang/IllegalArgumentException;
        //  345    355    358    362    Ljava/lang/IllegalArgumentException;
        //  352    369    372    376    Ljava/lang/IllegalArgumentException;
        //  362    379    382    386    Ljava/lang/IllegalArgumentException;
        //  376    399    402    406    Ljava/lang/IllegalArgumentException;
        //  386    408    411    415    Ljava/lang/IllegalArgumentException;
        //  438    446    449    453    Ljava/lang/IllegalArgumentException;
        //  443    466    469    473    Ljava/lang/IllegalArgumentException;
        //  519    539    542    546    Ljava/lang/IllegalArgumentException;
        //  536    548    551    555    Ljava/lang/IllegalArgumentException;
        //  555    569    572    576    Ljava/lang/IllegalArgumentException;
        //  566    588    591    595    Ljava/lang/IllegalArgumentException;
        //  576    599    602    606    Ljava/lang/IllegalArgumentException;
        //  595    608    611    615    Ljava/lang/IllegalArgumentException;
        //  615    623    626    630    Ljava/lang/IllegalArgumentException;
        //  635    649    652    656    Ljava/lang/IllegalArgumentException;
        //  646    669    672    676    Ljava/lang/IllegalArgumentException;
        //  656    689    692    696    Ljava/lang/IllegalArgumentException;
        //  676    708    711    715    Ljava/lang/IllegalArgumentException;
        //  696    724    727    731    Ljava/lang/IllegalArgumentException;
        //  731    759    762    766    Ljava/lang/IllegalArgumentException;
        //  746    768    771    775    Ljava/lang/IllegalArgumentException;
        //  775    792    795    799    Ljava/lang/IllegalArgumentException;
        //  778    802    805    809    Ljava/lang/IllegalArgumentException;
        //  809    831    834    838    Ljava/lang/IllegalArgumentException;
        //  818    848    851    855    Ljava/lang/IllegalArgumentException;
        //  855    883    886    890    Ljava/lang/IllegalArgumentException;
        //  905    944    944    948    Ljava/lang/IllegalArgumentException;
        //  918    961    964    968    Ljava/lang/IllegalArgumentException;
        //  948    972    975    979    Ljava/lang/IllegalArgumentException;
        //  988    1000   1003   1007   Ljava/lang/IllegalArgumentException;
        //  1010   1025   1028   1032   Ljava/lang/IllegalArgumentException;
        //  1045   1075   1078   1082   Ljava/lang/IllegalArgumentException;
        //  1056   1087   1090   1094   Ljava/lang/IllegalArgumentException;
        //  1102   1114   1117   1121   Ljava/lang/IllegalArgumentException;
        //  1124   1139   1142   1146   Ljava/lang/IllegalArgumentException;
        //  1161   1175   1178   1182   Ljava/lang/IllegalArgumentException;
        //  1227   1250   1253   1257   Ljava/lang/IllegalArgumentException;
        //  1240   1258   1261   1265   Ljava/lang/IllegalArgumentException;
        //  1273   1309   1312   1316   Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0241:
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
    
    public static Iterator Vulcan_U(final Object[] array) {
        final Date time = (Date)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long value = Vulcan_eq.a ^ longValue ^ 0x31C94808CEABL;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return Vulcan_r(new Object[] { instance, new Long(value), new Integer(intValue) });
    }
    
    public static Iterator Vulcan_r(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final long value = n ^ 0x791A3AB8AB29L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        try {
            if (calendar == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        int value2 = 1;
        int n2 = 7;
        Calendar calendar2 = null;
        Calendar vulcan_E = null;
    Label_0645:
        while (true) {
            int value4 = 0;
            int n12 = 0;
            Label_0654: {
                while (true) {
                    Label_0627: {
                        Label_0599: {
                            Label_0566: {
                                Label_0562: {
                                    Label_0538: {
                                        Label_0535: {
                                            Label_0511: {
                                                Label_0507: {
                                                    Label_0483: {
                                                        int n3 = 0;
                                                        int n7 = 0;
                                                        switch (intValue) {
                                                            case 5:
                                                            case 6: {
                                                                calendar2 = Vulcan_E(new Object[] { new Long(value), calendar, new Integer(2) });
                                                                vulcan_E = (Calendar)calendar2.clone();
                                                                try {
                                                                    vulcan_E.add(2, 1);
                                                                    vulcan_E.add(5, -1);
                                                                    final int value3;
                                                                    final int n6;
                                                                    final int n5;
                                                                    final int n4;
                                                                    n3 = (n4 = (n5 = (n6 = (value3 = (value4 = intValue)))));
                                                                    final int n11;
                                                                    final int n10;
                                                                    final int n9;
                                                                    final int n8;
                                                                    n7 = (n8 = (n9 = (n10 = (n11 = (n12 = 6)))));
                                                                    final boolean b5;
                                                                    final boolean b4;
                                                                    final boolean b3;
                                                                    final boolean b2;
                                                                    final boolean b = b2 = (b3 = (b4 = (b5 = vulcan_p)));
                                                                    if (n < 0L) {
                                                                        break Label_0483;
                                                                    }
                                                                    if (!b) {
                                                                        break Label_0483;
                                                                    }
                                                                    if (n3 != n7) {
                                                                        break;
                                                                    }
                                                                }
                                                                catch (final IllegalArgumentException ex2) {
                                                                    throw a(ex2);
                                                                }
                                                                value2 = 2;
                                                                n2 = 1;
                                                                break;
                                                            }
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4: {
                                                                calendar2 = Vulcan_E(new Object[] { new Long(value), calendar, new Integer(5) });
                                                                vulcan_E = Vulcan_E(new Object[] { new Long(value), calendar, new Integer(5) });
                                                                Label_0434: {
                                                                    int n16 = 0;
                                                                    Label_0432: {
                                                                        Label_0414: {
                                                                            int n15 = 0;
                                                                            Label_0405: {
                                                                                Label_0389: {
                                                                                    Label_0372: {
                                                                                        try {
                                                                                            final int n13 = intValue;
                                                                                            if (n >= 0L) {
                                                                                                switch (n13) {
                                                                                                    case 2: {
                                                                                                        break Label_0372;
                                                                                                    }
                                                                                                    case 3: {
                                                                                                        break Label_0389;
                                                                                                    }
                                                                                                    case 4: {
                                                                                                        break Label_0414;
                                                                                                    }
                                                                                                    default: {
                                                                                                        break Label_0434;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            if (n13 != 0) {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        catch (final IllegalArgumentException ex3) {
                                                                                            throw a(ex3);
                                                                                        }
                                                                                    }
                                                                                    value2 = 2;
                                                                                    n2 = 1;
                                                                                    final int n14 = n15 = (n16 = (vulcan_p ? 1 : 0));
                                                                                    if (n < 0L) {
                                                                                        break Label_0405;
                                                                                    }
                                                                                    if (n14 != 0) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                value2 = calendar.get(7);
                                                                                n2 = value2 - 1;
                                                                                n16 = (n15 = (vulcan_p ? 1 : 0));
                                                                            }
                                                                            if (n <= 0L) {
                                                                                break Label_0432;
                                                                            }
                                                                            if (n15 != 0) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        value2 = calendar.get(7) - 3;
                                                                        n16 = calendar.get(7) + 3;
                                                                    }
                                                                    n2 = n16;
                                                                }
                                                                break;
                                                            }
                                                            default: {
                                                                final StringBuffer sb = new StringBuffer();
                                                                final String[] b6 = Vulcan_eq.b;
                                                                throw new IllegalArgumentException(sb.append(b6[5]).append(intValue).append(b6[18]).toString());
                                                            }
                                                        }
                                                        int value3;
                                                        int n6;
                                                        int n5;
                                                        final int n17;
                                                        int n4 = n17 = (n5 = (n6 = (value3 = (value4 = value2))));
                                                        int n11;
                                                        int n10;
                                                        int n9;
                                                        final int n18;
                                                        int n8 = n18 = (n9 = (n10 = (n11 = (n12 = 1))));
                                                        try {
                                                            final boolean b5;
                                                            final boolean b4;
                                                            final boolean b2;
                                                            final boolean b3 = b2 = (b4 = (b5 = vulcan_p));
                                                            if (n < 0L) {
                                                                break Label_0511;
                                                            }
                                                            if (!b2) {
                                                                break Label_0511;
                                                            }
                                                            if (n3 >= n7) {
                                                                break Label_0507;
                                                            }
                                                        }
                                                        catch (final IllegalArgumentException ex4) {
                                                            throw a(ex4);
                                                        }
                                                    }
                                                    value2 += 7;
                                                }
                                                int value3;
                                                int n6;
                                                int n4;
                                                int n5 = n4 = (n6 = (value3 = (value4 = value2)));
                                                int n11;
                                                int n10;
                                                int n8;
                                                int n9 = n8 = (n10 = (n11 = (n12 = 7)));
                                                try {
                                                    final boolean b5;
                                                    final boolean b3;
                                                    final boolean b4 = b3 = (b5 = vulcan_p);
                                                    if (n < 0L) {
                                                        break Label_0538;
                                                    }
                                                    if (!b3) {
                                                        break Label_0538;
                                                    }
                                                    if (n4 <= n8) {
                                                        break Label_0535;
                                                    }
                                                }
                                                catch (final IllegalArgumentException ex5) {
                                                    throw a(ex5);
                                                }
                                            }
                                            value2 -= 7;
                                        }
                                        int value3;
                                        int n5;
                                        int n6 = n5 = (value3 = (value4 = n2));
                                        int n11;
                                        int n9;
                                        int n10 = n9 = (n11 = (n12 = 1));
                                        try {
                                            final boolean b4;
                                            final boolean b5 = b4 = vulcan_p;
                                            if (n < 0L) {
                                                break Label_0566;
                                            }
                                            if (!b4) {
                                                break Label_0566;
                                            }
                                            if (n5 >= n9) {
                                                break Label_0562;
                                            }
                                        }
                                        catch (final IllegalArgumentException ex6) {
                                            throw a(ex6);
                                        }
                                    }
                                    n2 += 7;
                                }
                                int n6;
                                int value3 = n6 = (value4 = n2);
                                int n10;
                                int n11 = n10 = (n12 = 7);
                                try {
                                    if (n <= 0L) {
                                        break Label_0599;
                                    }
                                    final boolean b5 = vulcan_p;
                                    if (!b5) {
                                        break Label_0599;
                                    }
                                    if (n6 <= n10) {
                                        break Label_0590;
                                    }
                                }
                                catch (final IllegalArgumentException ex7) {
                                    throw a(ex7);
                                }
                            }
                            n2 -= 7;
                            int value3;
                            value4 = (value3 = calendar2.get(7));
                            int n11;
                            n12 = (n11 = value2);
                            try {
                                if (n <= 0L) {
                                    break Label_0654;
                                }
                                if (value3 == n11) {
                                    break Label_0645;
                                }
                                final Calendar calendar3 = calendar2;
                                final int n19 = 5;
                                final int n20 = -1;
                                calendar3.add(n19, n20);
                                final boolean b7 = vulcan_p;
                                if (b7) {
                                    break Label_0627;
                                }
                                return new Vulcan_sq(calendar2, vulcan_E);
                            }
                            catch (final IllegalArgumentException ex8) {
                                throw a(ex8);
                            }
                        }
                        try {
                            final Calendar calendar3 = calendar2;
                            final int n19 = 5;
                            final int n20 = -1;
                            calendar3.add(n19, n20);
                            final boolean b7 = vulcan_p;
                            if (!b7) {
                                return new Vulcan_sq(calendar2, vulcan_E);
                            }
                            if (vulcan_p) {
                                continue;
                            }
                            if (n > 0L) {}
                        }
                        catch (final IllegalArgumentException ex9) {
                            throw a(ex9);
                        }
                    }
                    break;
                }
                value4 = vulcan_E.get(7);
                n12 = n2;
            }
            if (value4 != n12) {
                vulcan_E.add(5, 1);
                if (vulcan_p) {
                    continue Label_0645;
                }
            }
            break;
        }
        return new Vulcan_sq(calendar2, vulcan_E);
    }
    
    public static Iterator Vulcan_s(final Object[] array) {
        final long longValue = (long)array[0];
        final Object obj = array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_eq.a ^ longValue;
        final long value = n ^ 0x667B0719F42BL;
        final long n2 = n ^ 0x5B3CB9F8CEFL;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        boolean b2 = false;
        Date date2 = null;
        Label_0162: {
            Label_0109: {
                boolean b = false;
                Label_0091: {
                    Label_0073: {
                        Date date;
                        try {
                            final Object o;
                            date = (Date)(o = obj);
                            if (vulcan_i) {
                                break Label_0091;
                            }
                            if (date == null) {
                                break Label_0073;
                            }
                            break Label_0073;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (date == null) {
                                throw new IllegalArgumentException(Vulcan_eq.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    Object o = obj;
                    try {
                        b = (b2 = (o instanceof Date));
                        if (vulcan_i) {
                            break Label_0162;
                        }
                        if (b) {
                            break Label_0109;
                        }
                        break Label_0162;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (b) {
                        return Vulcan_U(new Object[] { (Date)obj, new Long(value), new Integer(intValue) });
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            try {
                date2 = (Date)obj;
                if (vulcan_i) {
                    return Vulcan_r(new Object[] { (Calendar)date2, new Long(n2), new Integer(intValue) });
                }
                b2 = (date2 instanceof Calendar);
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
        }
        if (!b2) {
            throw new ClassCastException(Vulcan_eq.b[10] + obj);
        }
        return Vulcan_r(new Object[] { (Calendar)date2, new Long(n2), new Integer(intValue) });
    }
    
    public static long Vulcan_R(final Object[] array) {
        return Vulcan_g(new Object[] { array[1], new Integer((int)array[2]), new Integer(14), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x7AA97BA560FCL) });
    }
    
    public static long Vulcan_G(final Object[] array) {
        return Vulcan_g(new Object[] { array[0], new Integer((int)array[2]), new Integer(13), new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x45FB2EDE73E8L) });
    }
    
    public static long Vulcan_J(final Object[] array) {
        return Vulcan_g(new Object[] { array[0], new Integer((int)array[1]), new Integer(12), new Long(Vulcan_eq.a ^ (long)array[2] ^ 0xE03B0BE92A8L) });
    }
    
    public static long Vulcan_v(final Object[] array) {
        return Vulcan_g(new Object[] { array[0], new Integer((int)array[2]), new Integer(11), new Long(Vulcan_eq.a ^ (long)array[1] ^ 0x61A7B3112E67L) });
    }
    
    public static long Vulcan_S(final Object[] array) {
        return Vulcan_g(new Object[] { array[1], new Integer((int)array[2]), new Integer(6), new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x3024766A99E3L) });
    }
    
    public static long Vulcan_e(final Object[] array) {
        return Vulcan_b(new Object[] { new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x6374E306EF6CL), array[1], new Integer((int)array[2]), new Integer(14) });
    }
    
    public static long Vulcan_h(final Object[] array) {
        return Vulcan_b(new Object[] { new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x2662567CAA10L), array[1], new Integer((int)array[2]), new Integer(13) });
    }
    
    public static long Vulcan_T(final Object[] array) {
        return Vulcan_b(new Object[] { new Long(Vulcan_eq.a ^ (long)array[0] ^ 0x5C728F6DF856L), array[1], new Integer((int)array[2]), new Integer(12) });
    }
    
    public static long Vulcan_t(final Object[] array) {
        return Vulcan_b(new Object[] { new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x4447F9496E12L), array[0], new Integer((int)array[1]), new Integer(11) });
    }
    
    public static long Vulcan_y(final Object[] array) {
        return Vulcan_b(new Object[] { new Long(Vulcan_eq.a ^ (long)array[2] ^ 0x768D6AE75568L), array[0], new Integer((int)array[1]), new Integer(6) });
    }
    
    private static long Vulcan_g(final Object[] array) {
        final Date time = (Date)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long value = Vulcan_eq.a ^ (long)array[3] ^ 0x558646877940L;
        try {
            if (time == null) {
                throw new IllegalArgumentException(Vulcan_eq.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return Vulcan_b(new Object[] { new Long(value), instance, new Integer(intValue), new Integer(intValue2) });
    }
    
    private static long Vulcan_b(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/Calendar;
        //    17: astore_1       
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
        //    40: getstatic       ac/vulcan/anticheat/Vulcan_eq.a:J
        //    43: lload_3        
        //    44: lxor           
        //    45: lstore_3       
        //    46: lload_3        
        //    47: dup2           
        //    48: ldc2_w          41936929592254
        //    51: lxor           
        //    52: lstore          6
        //    54: pop2           
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    58: istore          8
        //    60: aload_1        
        //    61: ifnonnull       81
        //    64: new             Ljava/lang/IllegalArgumentException;
        //    67: dup            
        //    68: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //    71: iconst_0       
        //    72: aaload         
        //    73: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    76: athrow         
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: lload           6
        //    83: iload           5
        //    85: iconst_2       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x1         
        //    90: swap           
        //    91: new             Ljava/lang/Integer;
        //    94: dup_x1         
        //    95: swap           
        //    96: invokespecial   java/lang/Integer.<init>:(I)V
        //    99: iconst_1       
        //   100: swap           
        //   101: aastore        
        //   102: dup_x2         
        //   103: dup_x2         
        //   104: pop            
        //   105: new             Ljava/lang/Long;
        //   108: dup_x2         
        //   109: dup_x2         
        //   110: pop            
        //   111: invokespecial   java/lang/Long.<init>:(J)V
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_eq.Vulcan_u:([Ljava/lang/Object;)J
        //   120: lstore          9
        //   122: lconst_0       
        //   123: lstore          11
        //   125: iload_2        
        //   126: iload           8
        //   128: ifne            209
        //   131: lookupswitch {
        //                1: 160
        //                2: 190
        //          default: 208
        //        }
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: lload           11
        //   162: aload_1        
        //   163: bipush          6
        //   165: invokevirtual   java/util/Calendar.get:(I)I
        //   168: i2l            
        //   169: ldc2_w          86400000
        //   172: lmul           
        //   173: lload           9
        //   175: ldiv           
        //   176: ladd           
        //   177: lload_3        
        //   178: lconst_0       
        //   179: lcmp           
        //   180: iflt            206
        //   183: lstore          11
        //   185: iload           8
        //   187: ifeq            208
        //   190: lload           11
        //   192: aload_1        
        //   193: iconst_5       
        //   194: invokevirtual   java/util/Calendar.get:(I)I
        //   197: i2l            
        //   198: ldc2_w          86400000
        //   201: lmul           
        //   202: lload           9
        //   204: ldiv           
        //   205: ladd           
        //   206: lstore          11
        //   208: iload_2        
        //   209: tableswitch {
        //                2: 280
        //                3: 280
        //                4: 377
        //                5: 377
        //                6: 280
        //                7: 280
        //                8: 377
        //                9: 377
        //               10: 377
        //               11: 377
        //               12: 299
        //               13: 318
        //               14: 337
        //               15: 365
        //          default: 377
        //        }
        //   280: lload           11
        //   282: aload_1        
        //   283: bipush          11
        //   285: invokevirtual   java/util/Calendar.get:(I)I
        //   288: i2l            
        //   289: ldc2_w          3600000
        //   292: lmul           
        //   293: lload           9
        //   295: ldiv           
        //   296: ladd           
        //   297: lstore          11
        //   299: lload           11
        //   301: aload_1        
        //   302: bipush          12
        //   304: invokevirtual   java/util/Calendar.get:(I)I
        //   307: i2l            
        //   308: ldc2_w          60000
        //   311: lmul           
        //   312: lload           9
        //   314: ldiv           
        //   315: ladd           
        //   316: lstore          11
        //   318: lload           11
        //   320: aload_1        
        //   321: bipush          13
        //   323: invokevirtual   java/util/Calendar.get:(I)I
        //   326: i2l            
        //   327: ldc2_w          1000
        //   330: lmul           
        //   331: lload           9
        //   333: ldiv           
        //   334: ladd           
        //   335: lstore          11
        //   337: lload           11
        //   339: aload_1        
        //   340: bipush          14
        //   342: invokevirtual   java/util/Calendar.get:(I)I
        //   345: iconst_1       
        //   346: imul           
        //   347: i2l            
        //   348: lload           9
        //   350: ldiv           
        //   351: ladd           
        //   352: lload_3        
        //   353: lconst_0       
        //   354: lcmp           
        //   355: ifle            422
        //   358: lstore          11
        //   360: iload           8
        //   362: ifeq            420
        //   365: iload           8
        //   367: ifeq            420
        //   370: goto            377
        //   373: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   376: athrow         
        //   377: new             Ljava/lang/IllegalArgumentException;
        //   380: dup            
        //   381: new             Ljava/lang/StringBuffer;
        //   384: dup            
        //   385: invokespecial   java/lang/StringBuffer.<init>:()V
        //   388: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //   391: bipush          16
        //   393: aaload         
        //   394: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   397: iload_2        
        //   398: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   401: getstatic       ac/vulcan/anticheat/Vulcan_eq.b:[Ljava/lang/String;
        //   404: iconst_4       
        //   405: aaload         
        //   406: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   409: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   412: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   415: athrow         
        //   416: invokestatic    ac/vulcan/anticheat/Vulcan_eq.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   419: athrow         
        //   420: lload           11
        //   422: lreturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  60     77     77     81     Ljava/lang/IllegalArgumentException;
        //  125    156    156    160    Ljava/lang/IllegalArgumentException;
        //  360    370    373    377    Ljava/lang/IllegalArgumentException;
        //  365    416    416    420    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0365:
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
    
    public static boolean Vulcan_z(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final Calendar calendar2 = (Calendar)array[1];
        final long longValue = (long)array[2];
        final int intValue = (int)array[3];
        final long value = Vulcan_eq.a ^ longValue ^ 0x507DA6B85725L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        int vulcan_H = 0;
        Label_0129: {
            try {
                vulcan_H = Vulcan_H(new Object[] { calendar, calendar2, new Long(value), new Integer(intValue) });
                if (!vulcan_p) {
                    return vulcan_H != 0;
                }
                if (vulcan_H != 0) {
                    break Label_0129;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return vulcan_H != 0;
        }
        return vulcan_H != 0;
    }
    
    public static boolean Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final Date date = (Date)array[1];
        final int intValue = (int)array[2];
        final Date date2 = (Date)array[3];
        final int intValue2 = (int)array[4];
        final long value = (longValue << 32 | (long)intValue << 32 >>> 32) ^ Vulcan_eq.a ^ 0x304E75204174L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        int vulcan_V = 0;
        Label_0155: {
            try {
                vulcan_V = Vulcan_V(new Object[] { date, date2, new Long(value), new Integer(intValue2) });
                if (vulcan_i) {
                    return vulcan_V != 0;
                }
                if (vulcan_V != 0) {
                    break Label_0155;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            return vulcan_V != 0;
        }
        return vulcan_V != 0;
    }
    
    public static int Vulcan_H(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final Calendar calendar2 = (Calendar)array[1];
        final long longValue = (long)array[2];
        final int intValue = (int)array[3];
        final long n = Vulcan_eq.a ^ longValue ^ 0x57FB40BE80F3L;
        return Vulcan_E(new Object[] { new Long(n), calendar, new Integer(intValue) }).getTime().compareTo(Vulcan_E(new Object[] { new Long(n), calendar2, new Integer(intValue) }).getTime());
    }
    
    public static int Vulcan_V(final Object[] array) {
        final Date date = (Date)array[0];
        final Date date2 = (Date)array[1];
        final long longValue = (long)array[2];
        final int intValue = (int)array[3];
        final long n = Vulcan_eq.a ^ longValue ^ 0x6AB2524CAC48L;
        return Vulcan_t(new Object[] { new Long(n), date, new Integer(intValue) }).compareTo(Vulcan_t(new Object[] { new Long(n), date2, new Integer(intValue) }));
    }
    
    private static long Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_eq.a ^ longValue;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        final long n2;
        Label_0182: {
            Label_0168: {
                Label_0152: {
                    Label_0136: {
                        final boolean b;
                        Label_0133: {
                            Label_0120: {
                                try {
                                    if (vulcan_p) {
                                        switch (intValue) {
                                            case 5:
                                            case 6: {
                                                break;
                                            }
                                            case 11: {
                                                break Label_0120;
                                            }
                                            case 12: {
                                                break Label_0136;
                                            }
                                            case 13: {
                                                break Label_0152;
                                            }
                                            case 14: {
                                                break Label_0168;
                                            }
                                            default: {
                                                break Label_0182;
                                            }
                                        }
                                    }
                                }
                                catch (final IllegalArgumentException ex) {
                                    throw a(ex);
                                }
                                b = vulcan_p;
                                if (n < 0L) {
                                    break Label_0133;
                                }
                                if (b) {
                                    return n2;
                                }
                            }
                            n2 = 3600000L;
                            if (n <= 0L) {
                                return n2;
                            }
                        }
                        if (b) {
                            return n2;
                        }
                    }
                    if (n < 0L) {
                        return n2;
                    }
                    if (vulcan_p) {
                        return n2;
                    }
                }
                if (n <= 0L) {
                    return n2;
                }
                if (vulcan_p) {
                    return n2;
                }
            }
            if (n <= 0L) {
                return n2;
            }
            try {
                if (!vulcan_p) {
                    throw new IllegalArgumentException(Vulcan_eq.b[8] + intValue + Vulcan_eq.b[9]);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return n2;
    }
    
    static {
        a = Vulcan_a.a(6815926012999809989L, -546042822636948251L, null).a(230697232472857L);
        final String[] b2 = new String[20];
        int n = 0;
        final String s;
        final int length = (s = "#\u0011$rA{*\u0012Y,'Vn~\u0019\u00165rG\u007f~\u0019\f->\u0002-#\u0002-#$4\u00164>A:0\u0018\ra4Lt:W\u001a$;Is0\u0010Y.4\u0005|1\u0005Y5+U\u007fdW\u0011W\u00102rKu*W\n4\"Uu,\u0003\u001c%\u0010#\u0011$rW{0\u0010\u001ca!Qc2\u0012Y\u000304\u0015\n#\u0011$rCs;\u001b\u001da\t#\u0011$rPt7\u0003Y&W\u001a <Ku*W\u001b$rW\u007f.\u0005\u001c27Kn;\u0013Y(!\u0005w7\u001b\u0015$!@y1\u0019\u001d2\u001b4\u00164>A:0\u0018\ra;Q\u007f,\u0016\r$rG{-\u0012\u001da=K:\"3\u001857\u0005{0\u0013Y\u00113Qn;\u0005\u00172rHo-\u0003Y/=Q:<\u0012Y/'Iv\u00134\u00164>A:0\u0018\ra&Wo0\u0014\u001857\u0005\u0011W\u00102rKu*W\n4\"Uu,\u0003\u001c%\u0019#\u0011$rA{*\u0012Y,'Vn~\u0019\u00165rG\u007f~\u0019\f->\u00104\u00164>A:0\u0018\ra Jo0\u0013Y\r#\u0011$rCh?\u0010\u0014$<Q:24\u0018-7K~?\u0005Y73Io;W\r.=\u0005v?\u0005\u001e$rCu,W\u0018\"1Ph?\u0003\u001ca1Dv=\u0002\u0015 &Lu0\u0004").length();
        int char1 = 25;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 42);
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
                            case 0 -> 93;
                            case 1 -> 83;
                            case 2 -> 107;
                            case 3 -> 120;
                            case 4 -> 15;
                            case 5 -> 48;
                            default -> 116;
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
        final int length3 = (s3 = "/hJ\n3\rR/wXF4\u0006\b\u001aZoXH1\u0007\u0006{n\u0019Z<\u0010Uj!MB8BBnu\\\u0010}").length();
        int char2 = 14;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 82);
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
                            case 0 -> 93;
                            case 1 -> 83;
                            case 2 -> 107;
                            case 3 -> 120;
                            case 4 -> 15;
                            case 5 -> 48;
                            default -> 116;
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
        Vulcan_D = TimeZone.getTimeZone(Vulcan_eq.b[6]);
        Vulcan_H = new int[][] { { 14 }, { 13 }, { 12 }, { 11, 10 }, { 5, 5, 9 }, { 2, 1001 }, { 1 }, { 0 } };
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
