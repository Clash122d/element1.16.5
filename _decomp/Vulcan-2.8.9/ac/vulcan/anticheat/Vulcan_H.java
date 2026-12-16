// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Collection;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.Iterator;
import me.frep.vulcan.spigot.Vulcan_u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Vulcan_H
{
    public static final char Vulcan_F = '.';
    public static final String Vulcan_S;
    public static final char Vulcan_f = '$';
    public static final String Vulcan_g;
    private static final Map Vulcan_z;
    private static final Map Vulcan_b;
    private static final Map Vulcan_k;
    private static final Map Vulcan_c;
    static /* synthetic */ Class Vulcan_R;
    static /* synthetic */ Class Vulcan_n;
    static /* synthetic */ Class Vulcan_B;
    static /* synthetic */ Class Vulcan_i;
    static /* synthetic */ Class Vulcan_e;
    static /* synthetic */ Class Vulcan_W;
    static /* synthetic */ Class Vulcan_d;
    static /* synthetic */ Class Vulcan_J;
    private static final long a;
    private static final String[] b;
    
    private static void Vulcan_p(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        Vulcan_H.Vulcan_k.put(s, s2);
        Vulcan_H.Vulcan_c.put(s2, s);
    }
    
    public static String Vulcan_w(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final String s = (String)array[2];
        final long n = Vulcan_H.a ^ longValue ^ 0x9685C0D677EL;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0068: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return Vulcan_m(new Object[] { new Long(n), o3.getClass() });
                }
                if (o2 == null) {
                    return s;
                }
                break Label_0068;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return s;
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return Vulcan_m(new Object[] { new Long(n), o3.getClass() });
    }
    
    public static String Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final long n = Vulcan_H.a ^ longValue ^ 0x3BAA97715BD9L;
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        Label_0062: {
            Class clazz2;
            try {
                final Class clazz3;
                clazz2 = (clazz3 = clazz);
                if (vulcan_P) {
                    return Vulcan_I(new Object[] { clazz3.getName(), new Long(n) });
                }
                if (clazz2 == null) {
                    return "";
                }
                break Label_0062;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (clazz2 == null) {
                    return "";
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Class clazz3 = clazz;
        return Vulcan_I(new Object[] { clazz3.getName(), new Long(n) });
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
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          4498362654018
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: istore          6
        //    39: aload_1        
        //    40: iload           6
        //    42: ifeq            63
        //    45: ifnonnull       62
        //    48: goto            55
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: ldc             ""
        //    57: areturn        
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    61: athrow         
        //    62: aload_1        
        //    63: iload           6
        //    65: ifeq            90
        //    68: invokevirtual   java/lang/String.length:()I
        //    71: ifne            91
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: ldc             ""
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    89: athrow         
        //    90: areturn        
        //    91: new             Lac/vulcan/anticheat/Vulcan__R;
        //    94: dup            
        //    95: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:()V
        //    98: astore          7
        //   100: aload_1        
        //   101: ldc             "["
        //   103: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   106: iload           6
        //   108: ifeq            300
        //   111: ifeq            291
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   120: athrow         
        //   121: aload_1        
        //   122: iconst_0       
        //   123: invokevirtual   java/lang/String.charAt:(I)C
        //   126: bipush          91
        //   128: if_icmpne       211
        //   131: goto            138
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   137: athrow         
        //   138: aload_1        
        //   139: iconst_1       
        //   140: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   143: astore_1       
        //   144: aload           7
        //   146: lload           4
        //   148: getstatic       ac/vulcan/anticheat/Vulcan_H.b:[Ljava/lang/String;
        //   151: bipush          15
        //   153: aaload         
        //   154: iconst_2       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x2         
        //   164: dup_x2         
        //   165: pop            
        //   166: new             Ljava/lang/Long;
        //   169: dup_x2         
        //   170: dup_x2         
        //   171: pop            
        //   172: invokespecial   java/lang/Long.<init>:(J)V
        //   175: iconst_0       
        //   176: swap           
        //   177: aastore        
        //   178: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   181: pop            
        //   182: iload           6
        //   184: lload_2        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: iflt            195
        //   190: ifeq            291
        //   193: iload           6
        //   195: ifne            121
        //   198: lload_2        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            182
        //   204: goto            211
        //   207: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   210: athrow         
        //   211: aload_1        
        //   212: iconst_0       
        //   213: invokevirtual   java/lang/String.charAt:(I)C
        //   216: iload           6
        //   218: lload_2        
        //   219: lconst_0       
        //   220: lcmp           
        //   221: iflt            229
        //   224: ifeq            300
        //   227: bipush          76
        //   229: if_icmpne       291
        //   232: goto            239
        //   235: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: aload_1        
        //   240: aload_1        
        //   241: invokevirtual   java/lang/String.length:()I
        //   244: iconst_1       
        //   245: isub           
        //   246: invokevirtual   java/lang/String.charAt:(I)C
        //   249: iload           6
        //   251: lload_2        
        //   252: lconst_0       
        //   253: lcmp           
        //   254: iflt            302
        //   257: ifeq            300
        //   260: goto            267
        //   263: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: bipush          59
        //   269: if_icmpne       291
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: aload_1        
        //   280: iconst_1       
        //   281: aload_1        
        //   282: invokevirtual   java/lang/String.length:()I
        //   285: iconst_1       
        //   286: isub           
        //   287: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   290: astore_1       
        //   291: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_c:Ljava/util/Map;
        //   294: aload_1        
        //   295: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   300: iload           6
        //   302: ifeq            334
        //   305: ifeq            328
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   314: athrow         
        //   315: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_c:Ljava/util/Map;
        //   318: aload_1        
        //   319: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   324: checkcast       Ljava/lang/String;
        //   327: astore_1       
        //   328: aload_1        
        //   329: bipush          46
        //   331: invokevirtual   java/lang/String.lastIndexOf:(I)I
        //   334: istore          8
        //   336: aload_1        
        //   337: bipush          36
        //   339: iload           8
        //   341: iconst_m1      
        //   342: iload           6
        //   344: ifeq            368
        //   347: if_icmpne       365
        //   350: goto            357
        //   353: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   356: athrow         
        //   357: iconst_0       
        //   358: goto            369
        //   361: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   364: athrow         
        //   365: iload           8
        //   367: iconst_1       
        //   368: iadd           
        //   369: invokevirtual   java/lang/String.indexOf:(II)I
        //   372: istore          9
        //   374: aload_1        
        //   375: iload           8
        //   377: iconst_1       
        //   378: iadd           
        //   379: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   382: astore          10
        //   384: iload           9
        //   386: iconst_m1      
        //   387: if_icmpeq       401
        //   390: aload           10
        //   392: bipush          36
        //   394: bipush          46
        //   396: invokevirtual   java/lang/String.replace:(CC)Ljava/lang/String;
        //   399: astore          10
        //   401: new             Ljava/lang/StringBuffer;
        //   404: dup            
        //   405: invokespecial   java/lang/StringBuffer.<init>:()V
        //   408: aload           10
        //   410: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   413: aload           7
        //   415: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   418: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   421: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  39     48     51     55     Ljava/lang/SecurityException;
        //  45     58     58     62     Ljava/lang/SecurityException;
        //  63     74     77     81     Ljava/lang/SecurityException;
        //  68     83     86     90     Ljava/lang/SecurityException;
        //  100    114    117    121    Ljava/lang/SecurityException;
        //  111    131    134    138    Ljava/lang/SecurityException;
        //  144    198    207    211    Ljava/lang/SecurityException;
        //  211    232    235    239    Ljava/lang/SecurityException;
        //  227    260    263    267    Ljava/lang/SecurityException;
        //  239    272    275    279    Ljava/lang/SecurityException;
        //  300    308    311    315    Ljava/lang/SecurityException;
        //  336    350    353    357    Ljava/lang/SecurityException;
        //  347    361    361    365    Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0229:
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
    
    public static String Vulcan_D(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = Vulcan_H.a ^ longValue ^ 0x17F6CC6CA65FL;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0070: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return Vulcan_V(new Object[] { new Long(n), o3.getClass() });
                }
                if (o2 == null) {
                    return s;
                }
                break Label_0070;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return s;
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return Vulcan_V(new Object[] { new Long(n), o3.getClass() });
    }
    
    public static String Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final long n = Vulcan_H.a ^ longValue ^ 0x2838E48FC67CL;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0062: {
            Class clazz2;
            try {
                final Class clazz3;
                clazz2 = (clazz3 = clazz);
                if (!vulcan_t) {
                    return Vulcan_L(new Object[] { new Long(n), clazz3.getName() });
                }
                if (clazz2 == null) {
                    return "";
                }
                break Label_0062;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (clazz2 == null) {
                    return "";
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Class clazz3 = clazz;
        return Vulcan_L(new Object[] { new Long(n), clazz3.getName() });
    }
    
    public static String Vulcan_L(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            80
        //    36: ifnull          78
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    45: athrow         
        //    46: aload_1        
        //    47: invokevirtual   java/lang/String.length:()I
        //    50: iload           4
        //    52: lload_2        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: iflt            88
        //    58: ifeq            86
        //    61: goto            68
        //    64: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: ifne            81
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: ldc             ""
        //    80: areturn        
        //    81: aload_1        
        //    82: iconst_0       
        //    83: invokevirtual   java/lang/String.charAt:(I)C
        //    86: bipush          91
        //    88: lload_2        
        //    89: lconst_0       
        //    90: lcmp           
        //    91: iflt            139
        //    94: if_icmpne       132
        //    97: aload_1        
        //    98: iconst_1       
        //    99: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   102: lload_2        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            201
        //   108: astore_1       
        //   109: iload           4
        //   111: ifeq            200
        //   114: iload           4
        //   116: ifne            81
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: ifle            132
        //   125: goto            132
        //   128: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   131: athrow         
        //   132: aload_1        
        //   133: iconst_0       
        //   134: invokevirtual   java/lang/String.charAt:(I)C
        //   137: iload           4
        //   139: lload_2        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: iflt            150
        //   145: ifeq            206
        //   148: bipush          76
        //   150: if_icmpne       200
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: aload_1        
        //   161: aload_1        
        //   162: invokevirtual   java/lang/String.length:()I
        //   165: iconst_1       
        //   166: isub           
        //   167: invokevirtual   java/lang/String.charAt:(I)C
        //   170: iload           4
        //   172: ifeq            206
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: bipush          59
        //   184: if_icmpne       200
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: aload_1        
        //   195: iconst_1       
        //   196: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   199: astore_1       
        //   200: aload_1        
        //   201: bipush          46
        //   203: invokevirtual   java/lang/String.lastIndexOf:(I)I
        //   206: istore          5
        //   208: iload           5
        //   210: iconst_m1      
        //   211: if_icmpne       221
        //   214: ldc             ""
        //   216: areturn        
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   220: athrow         
        //   221: aload_1        
        //   222: iconst_0       
        //   223: iload           5
        //   225: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   228: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  30     39     42     46     Ljava/lang/SecurityException;
        //  36     61     64     68     Ljava/lang/SecurityException;
        //  46     71     74     78     Ljava/lang/SecurityException;
        //  109    119    128    132    Ljava/lang/SecurityException;
        //  132    153    156    160    Ljava/lang/SecurityException;
        //  148    175    178    182    Ljava/lang/SecurityException;
        //  160    187    190    194    Ljava/lang/SecurityException;
        //  208    217    217    221    Ljava/lang/SecurityException;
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
    
    public static List Vulcan_o(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Vulcan_H.a ^ (long)array[1];
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        try {
            if (clazz == null) {
                return null;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        final ArrayList list = new ArrayList();
        Class clazz2 = clazz.getSuperclass();
        ArrayList list2 = null;
    Label_0082_Outer:
        while (true) {
            while (true) {
                Label_0087: {
                    if (clazz2 == null) {
                        break Label_0087;
                    }
                    list2 = list;
                    if (vulcan_P) {
                        break;
                    }
                    list2.add(clazz2);
                    clazz2 = clazz2.getSuperclass();
                    if (!vulcan_P) {
                        continue Label_0082_Outer;
                    }
                }
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return list2;
    }
    
    public static List Vulcan_z(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final long value = Vulcan_H.a ^ longValue ^ 0x440A445A245BL;
        try {
            if (clazz == null) {
                return null;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        final ArrayList list = new ArrayList();
        Vulcan_g(new Object[] { new Long(value), clazz, list });
        return list;
    }
    
    private static void Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        Class superclass = (Class)array[1];
        final List list = (List)array[2];
        final long n = Vulcan_H.a ^ longValue;
        final long value = n ^ 0x39BD857096FBL;
        final int vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P() ? 1 : 0;
    Label_0058_Outer:
        while (superclass != null) {
            final Class[] interfaces = superclass.getInterfaces();
            int n3 = 0;
        Label_0058:
            while (true) {
                while (true) {
                    int n2 = n3;
                    while (true) {
                        int n4 = n2;
                        final int length = interfaces.length;
                        while (true) {
                            while (true) {
                                Label_0177: {
                                    int n5 = 0;
                                    if (n4 >= n5) {
                                        break Label_0177;
                                    }
                                    final boolean contains;
                                    final int n6;
                                    n4 = (n6 = ((contains = list.contains(interfaces[n2])) ? 1 : 0));
                                    if (vulcan_P != 0) {
                                        continue Label_0058;
                                    }
                                    Label_0169: {
                                        Label_0106: {
                                            try {
                                                n5 = vulcan_P;
                                                if (n <= 0L) {
                                                    continue Label_0058_Outer;
                                                }
                                                if (n5 != 0) {
                                                    break Label_0106;
                                                }
                                                if (!contains) {
                                                    break Label_0106;
                                                }
                                                break Label_0169;
                                            }
                                            catch (final SecurityException ex) {
                                                throw a(ex);
                                            }
                                            try {
                                                if (contains) {
                                                    break Label_0169;
                                                }
                                                list.add(interfaces[n2]);
                                            }
                                            catch (final SecurityException ex2) {
                                                throw a(ex2);
                                            }
                                        }
                                        Vulcan_g(new Object[] { new Long(value), interfaces[n2], list });
                                    }
                                    ++n2;
                                    if (vulcan_P == 0) {
                                        break;
                                    }
                                }
                                superclass = superclass.getSuperclass();
                                boolean contains;
                                n3 = (n4 = ((contains = (vulcan_P != 0)) ? 1 : 0));
                                if (n > 0L) {
                                    break Label_0058;
                                }
                                continue;
                            }
                        }
                    }
                }
                break;
            }
            if (n3 != 0) {
                break;
            }
        }
    }
    
    public static List Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final List list = (List)array[1];
        final long n = Vulcan_H.a ^ longValue;
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        try {
            if (list == null) {
                return null;
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final ArrayList list2 = new ArrayList(list.size());
        final Iterator iterator = list.iterator();
        ArrayList list3 = null;
        while (iterator.hasNext()) {
            final String s = (String)iterator.next();
            try {
                if (n >= 0L) {
                    list3 = list2;
                    if (vulcan_P) {
                        return list3;
                    }
                    list3.add(Class.forName(Vulcan_u.a(s)));
                }
            }
            catch (final Exception ex2) {
                list2.add((Object)null);
            }
            if (vulcan_P) {
                break;
            }
        }
        return list3;
    }
    
    public static List Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final List list = (List)array[1];
        final long n = Vulcan_H.a ^ longValue;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        try {
            if (list == null) {
                return null;
            }
        }
        catch (final SecurityException ex) {
            throw a(ex);
        }
        final ArrayList list2 = new ArrayList(list.size());
        final Iterator iterator = list.iterator();
        Class clazz3 = null;
    Label_0080_Outer:
        while (true) {
            while (true) {
                Label_0160: {
                    if (!iterator.hasNext()) {
                        break Label_0160;
                    }
                    final Object next = iterator.next();
                    final Class clazz = (Class)next;
                    boolean b3 = false;
                    Label_0135: {
                        boolean b = false;
                        Label_0108: {
                            try {
                                final boolean b2;
                                b = (b2 = vulcan_t);
                                if (n < 0L) {
                                    break Label_0135;
                                }
                                if (!b) {
                                    break Label_0135;
                                }
                                final Class clazz2 = clazz;
                                if (clazz2 == null) {
                                    break Label_0108;
                                }
                                break Label_0135;
                            }
                            catch (final SecurityException ex2) {
                                throw a(ex2);
                            }
                            try {
                                final Class clazz2 = clazz;
                                if (clazz2 != null) {
                                    break Label_0135;
                                }
                                list2.add((Object)null);
                            }
                            catch (final SecurityException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            b3 = vulcan_t;
                            if (n <= 0L) {
                                break Label_0135;
                            }
                            if (!b) {
                                list2.add((Object)clazz.getName());
                            }
                        }
                        catch (final SecurityException ex4) {
                            throw a(ex4);
                        }
                    }
                    if (b3) {
                        continue Label_0080_Outer;
                    }
                }
                Object next;
                clazz3 = (Class)(next = list2);
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return (List)clazz3;
    }
    
    public static boolean Vulcan_p(final Object[] array) {
        return Vulcan_d(new Object[] { new Long(Vulcan_H.a ^ (long)array[1] ^ 0x29B4FCD10F60L), array[0], array[2], new Boolean(false) });
    }
    
    public static boolean Vulcan_d(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Class;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [Ljava/lang/Class;
        //    25: astore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Boolean;
        //    33: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    36: istore_1       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: lload_2        
        //    45: dup2           
        //    46: ldc2_w          101859538836278
        //    49: lxor           
        //    50: lstore          6
        //    52: dup2           
        //    53: ldc2_w          87829484840447
        //    56: lxor           
        //    57: lstore          8
        //    59: pop2           
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    63: istore          10
        //    65: aload           4
        //    67: iload           10
        //    69: ifne            126
        //    72: aload           5
        //    74: lload           6
        //    76: iconst_3       
        //    77: anewarray       Ljava/lang/Object;
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: new             Ljava/lang/Long;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: invokespecial   java/lang/Long.<init>:(J)V
        //    92: iconst_2       
        //    93: swap           
        //    94: aastore        
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_1       
        //    98: swap           
        //    99: aastore        
        //   100: dup_x1         
        //   101: swap           
        //   102: iconst_0       
        //   103: swap           
        //   104: aastore        
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_a:([Ljava/lang/Object;)Z
        //   108: ifne            124
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: iconst_0       
        //   119: ireturn        
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: aload           4
        //   126: iload           10
        //   128: lload_2        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            156
        //   134: ifne            154
        //   137: ifnonnull       152
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_z:[Ljava/lang/Class;
        //   150: astore          4
        //   152: aload           5
        //   154: iload           10
        //   156: ifne            172
        //   159: ifnonnull       174
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   168: athrow         
        //   169: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_z:[Ljava/lang/Class;
        //   172: astore          5
        //   174: iconst_0       
        //   175: istore          11
        //   177: iload           11
        //   179: aload           4
        //   181: arraylength    
        //   182: if_icmpge       288
        //   185: aload           4
        //   187: iload           11
        //   189: aaload         
        //   190: lload           8
        //   192: dup2_x1        
        //   193: pop2           
        //   194: aload           5
        //   196: iload           11
        //   198: aaload         
        //   199: iload_1        
        //   200: iconst_4       
        //   201: anewarray       Ljava/lang/Object;
        //   204: dup_x1         
        //   205: swap           
        //   206: new             Ljava/lang/Boolean;
        //   209: dup_x1         
        //   210: swap           
        //   211: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   214: iconst_3       
        //   215: swap           
        //   216: aastore        
        //   217: dup_x1         
        //   218: swap           
        //   219: iconst_2       
        //   220: swap           
        //   221: aastore        
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_1       
        //   225: swap           
        //   226: aastore        
        //   227: dup_x2         
        //   228: dup_x2         
        //   229: pop            
        //   230: new             Ljava/lang/Long;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokespecial   java/lang/Long.<init>:(J)V
        //   239: iconst_0       
        //   240: swap           
        //   241: aastore        
        //   242: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_E:([Ljava/lang/Object;)Z
        //   245: iload           10
        //   247: lload_2        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: iflt            258
        //   253: ifne            295
        //   256: iload           10
        //   258: ifne            279
        //   261: goto            268
        //   264: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   267: athrow         
        //   268: ifne            280
        //   271: goto            278
        //   274: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   277: athrow         
        //   278: iconst_0       
        //   279: ireturn        
        //   280: iinc            11, 1
        //   283: iload           10
        //   285: ifeq            177
        //   288: lload_2        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: iflt            185
        //   294: iconst_1       
        //   295: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  65     111    114    118    Ljava/lang/SecurityException;
        //  72     120    120    124    Ljava/lang/SecurityException;
        //  126    140    143    147    Ljava/lang/SecurityException;
        //  154    162    165    169    Ljava/lang/SecurityException;
        //  185    261    264    268    Ljava/lang/SecurityException;
        //  256    271    274    278    Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0258:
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
    
    public static boolean Vulcan_F(final Object[] array) {
        return Vulcan_E(new Object[] { new Long(Vulcan_H.a ^ (long)array[1] ^ 0x7B72B758B2B9L), array[0], array[2], new Boolean(false) });
    }
    
    public static boolean Vulcan_E(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Class;
        //    17: astore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Class;
        //    24: astore          5
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore_1       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          23627103095072
        //    48: lxor           
        //    49: lstore          6
        //    51: pop2           
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    55: istore          8
        //    57: aload           5
        //    59: iload           8
        //    61: ifne            81
        //    64: ifnonnull       80
        //    67: goto            74
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: iconst_0       
        //    75: ireturn        
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: aload_2        
        //    81: lload_3        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: ifle            104
        //    87: iload           8
        //    89: ifne            104
        //    92: ifnonnull       128
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aload           5
        //   104: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   107: iload           8
        //   109: ifne            123
        //   112: ifne            126
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: iconst_1       
        //   123: goto            127
        //   126: iconst_0       
        //   127: ireturn        
        //   128: iload_1        
        //   129: iload           8
        //   131: ifne            350
        //   134: ifeq            344
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   143: athrow         
        //   144: aload_2        
        //   145: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   148: iload           8
        //   150: ifne            261
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: ifeq            256
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: aload           5
        //   172: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   175: iload           8
        //   177: lload_3        
        //   178: lconst_0       
        //   179: lcmp           
        //   180: iflt            263
        //   183: ifne            261
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   192: athrow         
        //   193: ifne            256
        //   196: goto            203
        //   199: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   202: athrow         
        //   203: lload           6
        //   205: aload_2        
        //   206: iconst_2       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x1         
        //   211: swap           
        //   212: iconst_1       
        //   213: swap           
        //   214: aastore        
        //   215: dup_x2         
        //   216: dup_x2         
        //   217: pop            
        //   218: new             Ljava/lang/Long;
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: invokespecial   java/lang/Long.<init>:(J)V
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/Class;
        //   233: astore_2       
        //   234: aload_2        
        //   235: iload           8
        //   237: ifne            258
        //   240: ifnonnull       256
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   249: athrow         
        //   250: iconst_0       
        //   251: ireturn        
        //   252: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   255: athrow         
        //   256: aload           5
        //   258: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   261: iload           8
        //   263: ifne            350
        //   266: ifeq            344
        //   269: goto            276
        //   272: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   275: athrow         
        //   276: aload_2        
        //   277: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   280: iload           8
        //   282: lload_3        
        //   283: lconst_0       
        //   284: lcmp           
        //   285: ifle            352
        //   288: ifne            350
        //   291: goto            298
        //   294: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: ifne            344
        //   301: goto            308
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   307: athrow         
        //   308: aload_2        
        //   309: iconst_1       
        //   310: anewarray       Ljava/lang/Object;
        //   313: dup_x1         
        //   314: swap           
        //   315: iconst_0       
        //   316: swap           
        //   317: aastore        
        //   318: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_Z:([Ljava/lang/Object;)Ljava/lang/Class;
        //   321: astore_2       
        //   322: aload_2        
        //   323: iload           8
        //   325: ifne            345
        //   328: ifnonnull       344
        //   331: goto            338
        //   334: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   337: athrow         
        //   338: iconst_0       
        //   339: ireturn        
        //   340: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   343: athrow         
        //   344: aload_2        
        //   345: aload           5
        //   347: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   350: iload           8
        //   352: lload_3        
        //   353: lconst_0       
        //   354: lcmp           
        //   355: iflt            383
        //   358: ifne            381
        //   361: ifeq            377
        //   364: goto            371
        //   367: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   370: athrow         
        //   371: iconst_1       
        //   372: ireturn        
        //   373: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   376: athrow         
        //   377: aload_2        
        //   378: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   381: iload           8
        //   383: ifne            1256
        //   386: ifeq            1250
        //   389: goto            396
        //   392: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   395: athrow         
        //   396: aload           5
        //   398: invokevirtual   java/lang/Class.isPrimitive:()Z
        //   401: iload           8
        //   403: lload_3        
        //   404: lconst_0       
        //   405: lcmp           
        //   406: ifle            444
        //   409: ifne            442
        //   412: goto            419
        //   415: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   418: athrow         
        //   419: ifne            435
        //   422: goto            429
        //   425: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   428: athrow         
        //   429: iconst_0       
        //   430: ireturn        
        //   431: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   434: athrow         
        //   435: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   438: aload_2        
        //   439: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   442: iload           8
        //   444: lload_3        
        //   445: lconst_0       
        //   446: lcmp           
        //   447: ifle            568
        //   450: ifne            566
        //   453: ifeq            559
        //   456: goto            463
        //   459: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   462: athrow         
        //   463: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //   466: aload           5
        //   468: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   471: iload           8
        //   473: ifne            554
        //   476: goto            483
        //   479: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   482: athrow         
        //   483: ifne            553
        //   486: goto            493
        //   489: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   492: athrow         
        //   493: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   496: aload           5
        //   498: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   501: iload           8
        //   503: ifne            554
        //   506: goto            513
        //   509: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   512: athrow         
        //   513: ifne            553
        //   516: goto            523
        //   519: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   522: athrow         
        //   523: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   526: aload           5
        //   528: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   531: iload           8
        //   533: ifne            554
        //   536: goto            543
        //   539: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   542: athrow         
        //   543: ifeq            557
        //   546: goto            553
        //   549: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   552: athrow         
        //   553: iconst_1       
        //   554: goto            558
        //   557: iconst_0       
        //   558: ireturn        
        //   559: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //   562: aload_2        
        //   563: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   566: iload           8
        //   568: lload_3        
        //   569: lconst_0       
        //   570: lcmp           
        //   571: ifle            662
        //   574: ifne            660
        //   577: ifeq            653
        //   580: goto            587
        //   583: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   586: athrow         
        //   587: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   590: aload           5
        //   592: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   595: iload           8
        //   597: ifne            648
        //   600: goto            607
        //   603: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   606: athrow         
        //   607: ifne            647
        //   610: goto            617
        //   613: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   616: athrow         
        //   617: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   620: aload           5
        //   622: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   625: iload           8
        //   627: ifne            648
        //   630: goto            637
        //   633: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   636: athrow         
        //   637: ifeq            651
        //   640: goto            647
        //   643: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   646: athrow         
        //   647: iconst_1       
        //   648: goto            652
        //   651: iconst_0       
        //   652: ireturn        
        //   653: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //   656: aload_2        
        //   657: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   660: iload           8
        //   662: lload_3        
        //   663: lconst_0       
        //   664: lcmp           
        //   665: iflt            696
        //   668: ifne            694
        //   671: ifeq            687
        //   674: goto            681
        //   677: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   680: athrow         
        //   681: iconst_0       
        //   682: ireturn        
        //   683: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   686: athrow         
        //   687: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   690: aload_2        
        //   691: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   694: iload           8
        //   696: lload_3        
        //   697: lconst_0       
        //   698: lcmp           
        //   699: ifle            730
        //   702: ifne            728
        //   705: ifeq            721
        //   708: goto            715
        //   711: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   714: athrow         
        //   715: iconst_0       
        //   716: ireturn        
        //   717: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   720: athrow         
        //   721: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   724: aload_2        
        //   725: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   728: iload           8
        //   730: lload_3        
        //   731: lconst_0       
        //   732: lcmp           
        //   733: iflt            771
        //   736: ifne            769
        //   739: ifeq            762
        //   742: goto            749
        //   745: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   748: athrow         
        //   749: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   752: aload           5
        //   754: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   757: ireturn        
        //   758: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   761: athrow         
        //   762: getstatic       java/lang/Character.TYPE:Ljava/lang/Class;
        //   765: aload_2        
        //   766: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   769: iload           8
        //   771: lload_3        
        //   772: lconst_0       
        //   773: lcmp           
        //   774: iflt            925
        //   777: ifne            923
        //   780: ifeq            916
        //   783: goto            790
        //   786: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   789: athrow         
        //   790: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   793: aload           5
        //   795: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   798: iload           8
        //   800: ifne            911
        //   803: goto            810
        //   806: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   809: athrow         
        //   810: ifne            910
        //   813: goto            820
        //   816: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   819: athrow         
        //   820: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //   823: aload           5
        //   825: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   828: iload           8
        //   830: ifne            911
        //   833: goto            840
        //   836: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   839: athrow         
        //   840: ifne            910
        //   843: goto            850
        //   846: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   849: athrow         
        //   850: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   853: aload           5
        //   855: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   858: iload           8
        //   860: ifne            911
        //   863: goto            870
        //   866: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   869: athrow         
        //   870: ifne            910
        //   873: goto            880
        //   876: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   879: athrow         
        //   880: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   883: aload           5
        //   885: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   888: iload           8
        //   890: ifne            911
        //   893: goto            900
        //   896: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   899: athrow         
        //   900: ifeq            914
        //   903: goto            910
        //   906: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   909: athrow         
        //   910: iconst_1       
        //   911: goto            915
        //   914: iconst_0       
        //   915: ireturn        
        //   916: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   919: aload_2        
        //   920: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   923: iload           8
        //   925: lload_3        
        //   926: lconst_0       
        //   927: lcmp           
        //   928: ifle            1079
        //   931: ifne            1077
        //   934: ifeq            1070
        //   937: goto            944
        //   940: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   943: athrow         
        //   944: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   947: aload           5
        //   949: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   952: iload           8
        //   954: ifne            1065
        //   957: goto            964
        //   960: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   963: athrow         
        //   964: ifne            1064
        //   967: goto            974
        //   970: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   973: athrow         
        //   974: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //   977: aload           5
        //   979: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   982: iload           8
        //   984: ifne            1065
        //   987: goto            994
        //   990: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   993: athrow         
        //   994: ifne            1064
        //   997: goto            1004
        //  1000: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1003: athrow         
        //  1004: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //  1007: aload           5
        //  1009: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1012: iload           8
        //  1014: ifne            1065
        //  1017: goto            1024
        //  1020: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1023: athrow         
        //  1024: ifne            1064
        //  1027: goto            1034
        //  1030: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1033: athrow         
        //  1034: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //  1037: aload           5
        //  1039: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1042: iload           8
        //  1044: ifne            1065
        //  1047: goto            1054
        //  1050: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1053: athrow         
        //  1054: ifeq            1068
        //  1057: goto            1064
        //  1060: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1063: athrow         
        //  1064: iconst_1       
        //  1065: goto            1069
        //  1068: iconst_0       
        //  1069: ireturn        
        //  1070: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //  1073: aload_2        
        //  1074: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1077: iload           8
        //  1079: ifne            1249
        //  1082: ifeq            1248
        //  1085: goto            1092
        //  1088: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1091: athrow         
        //  1092: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //  1095: aload           5
        //  1097: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1100: iload           8
        //  1102: ifne            1243
        //  1105: goto            1112
        //  1108: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1111: athrow         
        //  1112: ifne            1242
        //  1115: goto            1122
        //  1118: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1121: athrow         
        //  1122: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  1125: aload           5
        //  1127: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1130: iload           8
        //  1132: ifne            1243
        //  1135: goto            1142
        //  1138: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1141: athrow         
        //  1142: ifne            1242
        //  1145: goto            1152
        //  1148: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1151: athrow         
        //  1152: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //  1155: aload           5
        //  1157: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1160: iload           8
        //  1162: ifne            1243
        //  1165: goto            1172
        //  1168: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1171: athrow         
        //  1172: ifne            1242
        //  1175: goto            1182
        //  1178: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1181: athrow         
        //  1182: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //  1185: aload           5
        //  1187: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1190: iload           8
        //  1192: ifne            1243
        //  1195: goto            1202
        //  1198: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1201: athrow         
        //  1202: ifne            1242
        //  1205: goto            1212
        //  1208: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1211: athrow         
        //  1212: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //  1215: aload           5
        //  1217: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1220: iload           8
        //  1222: ifne            1243
        //  1225: goto            1232
        //  1228: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1231: athrow         
        //  1232: ifeq            1246
        //  1235: goto            1242
        //  1238: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1241: athrow         
        //  1242: iconst_1       
        //  1243: goto            1247
        //  1246: iconst_0       
        //  1247: ireturn        
        //  1248: iconst_0       
        //  1249: ireturn        
        //  1250: aload           5
        //  1252: aload_2        
        //  1253: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //  1256: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  57     67     70     74     Ljava/lang/SecurityException;
        //  64     76     76     80     Ljava/lang/SecurityException;
        //  81     95     98     102    Ljava/lang/SecurityException;
        //  104    115    118    122    Ljava/lang/SecurityException;
        //  128    137    140    144    Ljava/lang/SecurityException;
        //  134    153    156    160    Ljava/lang/SecurityException;
        //  144    163    166    170    Ljava/lang/SecurityException;
        //  160    186    189    193    Ljava/lang/SecurityException;
        //  170    196    199    203    Ljava/lang/SecurityException;
        //  234    243    246    250    Ljava/lang/SecurityException;
        //  240    252    252    256    Ljava/lang/SecurityException;
        //  261    269    272    276    Ljava/lang/SecurityException;
        //  266    291    294    298    Ljava/lang/SecurityException;
        //  276    301    304    308    Ljava/lang/SecurityException;
        //  322    331    334    338    Ljava/lang/SecurityException;
        //  328    340    340    344    Ljava/lang/SecurityException;
        //  350    364    367    371    Ljava/lang/SecurityException;
        //  361    373    373    377    Ljava/lang/SecurityException;
        //  381    389    392    396    Ljava/lang/SecurityException;
        //  386    412    415    419    Ljava/lang/SecurityException;
        //  396    422    425    429    Ljava/lang/SecurityException;
        //  419    431    431    435    Ljava/lang/SecurityException;
        //  442    456    459    463    Ljava/lang/SecurityException;
        //  453    476    479    483    Ljava/lang/SecurityException;
        //  463    486    489    493    Ljava/lang/SecurityException;
        //  483    506    509    513    Ljava/lang/SecurityException;
        //  493    516    519    523    Ljava/lang/SecurityException;
        //  513    536    539    543    Ljava/lang/SecurityException;
        //  523    546    549    553    Ljava/lang/SecurityException;
        //  566    580    583    587    Ljava/lang/SecurityException;
        //  577    600    603    607    Ljava/lang/SecurityException;
        //  587    610    613    617    Ljava/lang/SecurityException;
        //  607    630    633    637    Ljava/lang/SecurityException;
        //  617    640    643    647    Ljava/lang/SecurityException;
        //  660    674    677    681    Ljava/lang/SecurityException;
        //  671    683    683    687    Ljava/lang/SecurityException;
        //  694    708    711    715    Ljava/lang/SecurityException;
        //  705    717    717    721    Ljava/lang/SecurityException;
        //  728    742    745    749    Ljava/lang/SecurityException;
        //  739    758    758    762    Ljava/lang/SecurityException;
        //  769    783    786    790    Ljava/lang/SecurityException;
        //  780    803    806    810    Ljava/lang/SecurityException;
        //  790    813    816    820    Ljava/lang/SecurityException;
        //  810    833    836    840    Ljava/lang/SecurityException;
        //  820    843    846    850    Ljava/lang/SecurityException;
        //  840    863    866    870    Ljava/lang/SecurityException;
        //  850    873    876    880    Ljava/lang/SecurityException;
        //  870    893    896    900    Ljava/lang/SecurityException;
        //  880    903    906    910    Ljava/lang/SecurityException;
        //  923    937    940    944    Ljava/lang/SecurityException;
        //  934    957    960    964    Ljava/lang/SecurityException;
        //  944    967    970    974    Ljava/lang/SecurityException;
        //  964    987    990    994    Ljava/lang/SecurityException;
        //  974    997    1000   1004   Ljava/lang/SecurityException;
        //  994    1017   1020   1024   Ljava/lang/SecurityException;
        //  1004   1027   1030   1034   Ljava/lang/SecurityException;
        //  1024   1047   1050   1054   Ljava/lang/SecurityException;
        //  1034   1057   1060   1064   Ljava/lang/SecurityException;
        //  1077   1085   1088   1092   Ljava/lang/SecurityException;
        //  1082   1105   1108   1112   Ljava/lang/SecurityException;
        //  1092   1115   1118   1122   Ljava/lang/SecurityException;
        //  1112   1135   1138   1142   Ljava/lang/SecurityException;
        //  1122   1145   1148   1152   Ljava/lang/SecurityException;
        //  1142   1165   1168   1172   Ljava/lang/SecurityException;
        //  1152   1175   1178   1182   Ljava/lang/SecurityException;
        //  1172   1195   1198   1202   Ljava/lang/SecurityException;
        //  1182   1205   1208   1212   Ljava/lang/SecurityException;
        //  1202   1225   1228   1232   Ljava/lang/SecurityException;
        //  1212   1235   1238   1242   Ljava/lang/SecurityException;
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
    
    public static Class Vulcan_k(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Class;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    28: aload_1        
        //    29: astore          5
        //    31: istore          4
        //    33: aload_1        
        //    34: iload           4
        //    36: ifne            91
        //    39: ifnull          89
        //    42: goto            49
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_1        
        //    50: iload           4
        //    52: ifne            91
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    61: athrow         
        //    62: invokevirtual   java/lang/Class.isPrimitive:()Z
        //    65: ifeq            89
        //    68: goto            75
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_z:Ljava/util/Map;
        //    78: aload_1        
        //    79: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    84: checkcast       Ljava/lang/Class;
        //    87: astore          5
        //    89: aload           5
        //    91: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  33     42     45     49     Ljava/lang/SecurityException;
        //  39     55     58     62     Ljava/lang/SecurityException;
        //  49     68     71     75     Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    public static Class[] Vulcan_n(final Object[] array) {
        final Class[] array2 = (Class[])array[0];
        final long n = Vulcan_H.a ^ (long)array[1];
        final long value = n ^ 0x6D8DB764AC5DL;
        final int vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P() ? 1 : 0;
        Class[] array5 = null;
        Label_0095: {
            int n3 = 0;
            Label_0092: {
                Label_0090: {
                    int n2 = 0;
                    Label_0062: {
                        Label_0055: {
                            Class[] array3;
                            try {
                                final Class[] array4;
                                array3 = (array4 = (array5 = array2));
                                if (vulcan_P != 0) {
                                    break Label_0062;
                                }
                                if (array3 == null) {
                                    break Label_0055;
                                }
                                break Label_0055;
                            }
                            catch (final SecurityException ex) {
                                throw a(ex);
                            }
                            try {
                                if (array3 == null) {
                                    return null;
                                }
                            }
                            catch (final SecurityException ex2) {
                                throw a(ex2);
                            }
                        }
                        Class[] array4;
                        array5 = (array4 = array2);
                        try {
                            if (n < 0L) {
                                break Label_0095;
                            }
                            n2 = (n3 = array4.length);
                            if (vulcan_P != 0) {
                                break Label_0092;
                            }
                            if (n2 == 0) {
                                return array2;
                            }
                            break Label_0090;
                        }
                        catch (final SecurityException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n2 == 0) {
                            return array2;
                        }
                    }
                    catch (final SecurityException ex4) {
                        throw a(ex4);
                    }
                }
                n3 = array2.length;
            }
            array5 = new Class[n3];
        }
        final Class[] array6 = array5;
        int i = 0;
        Class[] array7 = null;
    Label_0100:
        while (i < array2.length) {
            try {
                do {
                    array7 = array6;
                    final int n4 = vulcan_P;
                    if (n >= 0L && n4 != 0) {
                        return array7;
                    }
                    array7[n4] = Vulcan_k(new Object[] { new Long(value), array2[i] });
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0100;
                } while (n < 0L);
            }
            catch (final SecurityException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array7;
    }
    
    public static Class Vulcan_Z(final Object[] array) {
        return Vulcan_H.Vulcan_b.get(array[0]);
    }
    
    public static Class[] Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final Class[] array2 = (Class[])array[1];
        final long n = Vulcan_H.a ^ longValue;
        final int vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P() ? 1 : 0;
        Class[] array5 = null;
        Label_0086: {
            int n3 = 0;
            Label_0083: {
                Label_0081: {
                    int n2 = 0;
                    Label_0053: {
                        Label_0046: {
                            Class[] array3;
                            try {
                                final Class[] array4;
                                array3 = (array4 = (array5 = array2));
                                if (vulcan_P != 0) {
                                    break Label_0053;
                                }
                                if (array3 == null) {
                                    break Label_0046;
                                }
                                break Label_0046;
                            }
                            catch (final SecurityException ex) {
                                throw a(ex);
                            }
                            try {
                                if (array3 == null) {
                                    return null;
                                }
                            }
                            catch (final SecurityException ex2) {
                                throw a(ex2);
                            }
                        }
                        Class[] array4;
                        array5 = (array4 = array2);
                        try {
                            if (n < 0L) {
                                break Label_0086;
                            }
                            n2 = (n3 = array4.length);
                            if (vulcan_P != 0) {
                                break Label_0083;
                            }
                            if (n2 == 0) {
                                return array2;
                            }
                            break Label_0081;
                        }
                        catch (final SecurityException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n2 == 0) {
                            return array2;
                        }
                    }
                    catch (final SecurityException ex4) {
                        throw a(ex4);
                    }
                }
                n3 = array2.length;
            }
            array5 = new Class[n3];
        }
        final Class[] array6 = array5;
        int i = 0;
        Class[] array7 = null;
    Label_0091:
        while (i < array2.length) {
            try {
                do {
                    array7 = array6;
                    final int n4 = vulcan_P;
                    if (n > 0L && n4 != 0) {
                        return array7;
                    }
                    array7[n4] = Vulcan_Z(new Object[] { array2[i] });
                    ++i;
                    if (vulcan_P != 0) {
                        continue;
                    }
                    continue Label_0091;
                } while (n <= 0L);
            }
            catch (final SecurityException ex5) {
                throw a(ex5);
            }
            break;
        }
        return array7;
    }
    
    public static boolean Vulcan_Z(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Vulcan_H.a ^ (long)array[1];
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        Label_0053: {
            Label_0052: {
                Class clazz2;
                try {
                    final Class clazz3;
                    clazz2 = (clazz3 = clazz);
                    if (vulcan_P) {
                        break Label_0053;
                    }
                    if (clazz2 == null) {
                        return false;
                    }
                    break Label_0052;
                }
                catch (final SecurityException ex) {
                    throw a(ex);
                }
                try {
                    if (clazz2 == null) {
                        return false;
                    }
                }
                catch (final SecurityException ex2) {
                    throw a(ex2);
                }
            }
            Class clazz3 = clazz;
            try {
                final int index;
                final int n2 = index = clazz3.getName().indexOf(36);
                if (vulcan_P) {
                    return index != 0;
                }
                if (n2 < 0) {
                    return false;
                }
            }
            catch (final SecurityException ex3) {
                throw a(ex3);
            }
        }
        int index = true ? 1 : 0;
        return index != 0;
        index = (false ? 1 : 0);
        return index != 0;
    }
    
    public static Class Vulcan_J(final Object[] array) {
        final ClassLoader classLoader = (ClassLoader)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n2;
        final long n = n2 = (Vulcan_H.a ^ longValue);
        final long n3 = n2 ^ 0x39BD857096FBL;
        final long value = n2 ^ 0x1A1CDD199DC0L;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        try {
            Class<?> componentType = null;
            if (Vulcan_H.Vulcan_k.containsKey(s)) {
                componentType = Class.forName(Vulcan_u.a("[" + Vulcan_H.Vulcan_k.get(s)), booleanValue, classLoader).getComponentType();
                if (n < 0L) {
                    return componentType;
                }
                final Class<?> clazz = componentType;
                if (vulcan_t) {
                    return clazz;
                }
            }
            Class.forName(Vulcan_u.a(Vulcan_g(new Object[] { new Long(value), s })), booleanValue, classLoader);
            return componentType;
        }
        catch (final ClassNotFoundException ex) {
            final int lastIndex = s.lastIndexOf(46);
            try {
                if (lastIndex != -1) {
                    final ClassLoader classLoader2 = classLoader;
                    final StringBuffer sb = new StringBuffer();
                    final String s2 = s;
                    final int n4 = 0;
                    final int n5 = lastIndex;
                    final String s3 = s2.substring(n4, n5);
                    final StringBuffer sb2 = sb.append(s3);
                    final char c = '$';
                    final StringBuffer sb3 = sb2.append(c);
                    final String s4 = s;
                    final int n6 = lastIndex;
                    final int n7 = 1;
                    final int n8 = n6 + n7;
                    final String s5 = s4.substring(n8);
                    final StringBuffer sb4 = sb3.append(s5);
                    final String s6 = sb4.toString();
                    final long n9 = n3;
                    final boolean b = booleanValue;
                    final int n10 = 4;
                    final Object[] array2 = new Object[n10];
                    final Boolean b2 = new Boolean(b);
                    final int n11 = 3;
                    array2[n11] = b2;
                    final int n12 = 2;
                    array2[n12] = s6;
                    final Long n13 = new Long(n9);
                    final int n14 = 1;
                    array2[n14] = n13;
                    final int n15 = 0;
                    array2[n15] = classLoader2;
                    return Vulcan_J(array2);
                }
                throw ex;
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
            try {
                final ClassLoader classLoader2 = classLoader;
                final StringBuffer sb = new StringBuffer();
                final String s2 = s;
                final int n4 = 0;
                final int n5 = lastIndex;
                final String s3 = s2.substring(n4, n5);
                final StringBuffer sb2 = sb.append(s3);
                final char c = '$';
                final StringBuffer sb3 = sb2.append(c);
                final String s4 = s;
                final int n6 = lastIndex;
                final int n7 = 1;
                final int n8 = n6 + n7;
                final String s5 = s4.substring(n8);
                final StringBuffer sb4 = sb3.append(s5);
                final String s6 = sb4.toString();
                final long n9 = n3;
                final boolean b = booleanValue;
                final int n10 = 4;
                final Object[] array2 = new Object[n10];
                final Boolean b2 = new Boolean(b);
                final int n11 = 3;
                array2[n11] = b2;
                final int n12 = 2;
                array2[n12] = s6;
                final Long n13 = new Long(n9);
                final int n14 = 1;
                array2[n14] = n13;
                final int n15 = 0;
                array2[n15] = classLoader2;
                return Vulcan_J(array2);
            }
            catch (final ClassNotFoundException ex3) {}
            throw ex;
        }
    }
    
    public static Class Vulcan_X(final Object[] array) {
        return Vulcan_J(new Object[] { array[1], new Long(Vulcan_H.a ^ (long)array[0] ^ 0x289000272675L), array[2], new Boolean(true) });
    }
    
    public static Class Vulcan_x(final Object[] array) {
        return Vulcan_U(new Object[] { array[1], new Long(((long)array[0] << 32 | (long)(int)array[2] << 32 >>> 32) ^ Vulcan_H.a ^ 0x26431673EF93L), new Boolean(true) });
    }
    
    public static Class Vulcan_U(final Object[] p0) {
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
        //    22: checkcast       Ljava/lang/Boolean;
        //    25: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    28: istore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: lload_1        
        //    37: dup2           
        //    38: ldc2_w          10562782244417
        //    41: lxor           
        //    42: lstore          5
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    48: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
        //    51: invokevirtual   java/lang/Thread.getContextClassLoader:()Ljava/lang/ClassLoader;
        //    54: astore          8
        //    56: istore          7
        //    58: aload           8
        //    60: ifnonnull       129
        //    63: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_I:Ljava/lang/Class;
        //    66: iload           7
        //    68: ifeq            117
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: ifnonnull       120
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: getstatic       ac/vulcan/anticheat/Vulcan_H.b:[Ljava/lang/String;
        //    91: bipush          14
        //    93: aaload         
        //    94: iconst_1       
        //    95: anewarray       Ljava/lang/Object;
        //    98: dup_x1         
        //    99: swap           
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //   106: dup            
        //   107: putstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_I:Ljava/lang/Class;
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   116: athrow         
        //   117: goto            123
        //   120: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_I:Ljava/lang/Class;
        //   123: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //   126: goto            131
        //   129: aload           8
        //   131: astore          9
        //   133: aload           9
        //   135: lload           5
        //   137: aload           4
        //   139: iload_3        
        //   140: iconst_4       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: new             Ljava/lang/Boolean;
        //   149: dup_x1         
        //   150: swap           
        //   151: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   154: iconst_3       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_2       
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
        //   174: iconst_1       
        //   175: swap           
        //   176: aastore        
        //   177: dup_x1         
        //   178: swap           
        //   179: iconst_0       
        //   180: swap           
        //   181: aastore        
        //   182: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   185: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  58     71     74     78     Ljava/lang/ClassNotFoundException;
        //  63     81     84     88     Ljava/lang/ClassNotFoundException;
        //  78     110    113    117    Ljava/lang/ClassNotFoundException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0078:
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
    
    public static Method Vulcan_H(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String str = (String)array[1];
        final Class[] array2 = (Class[])array[2];
        final long n2;
        final long n = n2 = (Vulcan_H.a ^ (long)array[3]);
        final long value = n2 ^ 0x569DF2E19A06L;
        final long value2 = n2 ^ 0x60C8299A6B0EL;
        final long value3 = n2 ^ 0x17B499C6BD5CL;
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        final Class clazz2 = clazz;
        final String s = str;
        final Class[] parameterTypes = array2;
        final Method method = clazz2.getMethod(Vulcan_u.b(s, clazz2, parameterTypes), (Class[])parameterTypes);
        final boolean b = vulcan_P;
        Label_0123: {
            Method method3 = null;
            Label_0113: {
                Method method2;
                try {
                    method2 = (method3 = method);
                    if (b) {
                        return method3;
                    }
                    final Class<?> clazz3 = method2.getDeclaringClass();
                    final int n3 = clazz3.getModifiers();
                    final boolean b2 = Modifier.isPublic(n3);
                    if (b2) {
                        break Label_0113;
                    }
                    break Label_0123;
                }
                catch (final NoSuchMethodException ex) {
                    throw a(ex);
                }
                try {
                    final Class<?> clazz3 = method2.getDeclaringClass();
                    final int n3 = clazz3.getModifiers();
                    final boolean b2 = Modifier.isPublic(n3);
                    if (!b2) {
                        break Label_0123;
                    }
                    method3 = method;
                }
                catch (final NoSuchMethodException ex2) {
                    throw a(ex2);
                }
            }
            return method3;
        }
        final ArrayList list = new ArrayList();
        list.addAll(Vulcan_z(new Object[] { new Long(value3), clazz }));
        list.addAll(Vulcan_o(new Object[] { clazz, new Long(value2) }));
        final Iterator iterator = list.iterator();
    Label_0219:
        while (true) {
            boolean hasNext = iterator.hasNext();
            Method method6 = null;
        Label_0236_Outer:
            while (true) {
                while (true) {
                    Label_0355: {
                        if (!hasNext) {
                            break Label_0355;
                        }
                        final Object next = iterator.next();
                        final Class clazz4 = (Class)next;
                        Method method4 = null;
                        Label_0282: {
                            Label_0264: {
                                Class clazz5;
                                try {
                                    final Class clazz7;
                                    final Class clazz6;
                                    clazz5 = (clazz6 = (clazz7 = clazz4));
                                    if (b) {
                                        break Label_0282;
                                    }
                                    final int n4 = clazz5.getModifiers();
                                    final boolean b3 = Modifier.isPublic(n4);
                                    if (!b3) {
                                        break Label_0264;
                                    }
                                    break Label_0282;
                                }
                                catch (final NoSuchMethodException ex3) {
                                    throw a(ex3);
                                }
                                try {
                                    final int n4 = clazz5.getModifiers();
                                    final boolean b3 = Modifier.isPublic(n4);
                                    if (!b3) {
                                        final boolean b4 = hasNext = b;
                                        if (n < 0L) {
                                            continue Label_0236_Outer;
                                        }
                                        if (!b4) {
                                            continue Label_0219;
                                        }
                                    }
                                }
                                catch (final NoSuchMethodException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                final Class clazz6;
                                final Class clazz7 = clazz6 = clazz4;
                                final String s2 = str;
                                final Class[] parameterTypes2 = array2;
                                method4 = clazz7.getMethod(Vulcan_u.b(s2, clazz6, parameterTypes2), (Class[])parameterTypes2);
                            }
                            catch (final NoSuchMethodException ex5) {
                                continue Label_0219;
                            }
                        }
                        boolean b5 = false;
                        Label_0352: {
                            Label_0350: {
                                Label_0340: {
                                    Method method5;
                                    try {
                                        method5 = (method6 = method4);
                                        if (b) {
                                            break;
                                        }
                                        final Class<?> clazz8 = method5.getDeclaringClass();
                                        final int n5 = clazz8.getModifiers();
                                        final boolean b6;
                                        b5 = (b6 = Modifier.isPublic(n5));
                                        final long n6 = n;
                                        final long n7 = 0L;
                                        final long n8 = lcmp(n6, n7);
                                        if (n8 < 0) {
                                            break Label_0352;
                                        }
                                        if (b6) {
                                            break Label_0340;
                                        }
                                        break Label_0350;
                                    }
                                    catch (final NoSuchMethodException ex6) {
                                        throw a(ex6);
                                    }
                                    try {
                                        final Class<?> clazz8 = method5.getDeclaringClass();
                                        final int n5 = clazz8.getModifiers();
                                        final boolean b6;
                                        b5 = (b6 = Modifier.isPublic(n5));
                                        final long n6 = n;
                                        final long n7 = 0L;
                                        final long n8 = lcmp(n6, n7);
                                        if (n8 < 0) {
                                            break Label_0352;
                                        }
                                        if (!b6) {
                                            break Label_0350;
                                        }
                                        method6 = method4;
                                    }
                                    catch (final NoSuchMethodException ex7) {
                                        throw a(ex7);
                                    }
                                }
                                break;
                            }
                            b5 = b;
                        }
                        if (!b5) {
                            continue Label_0219;
                        }
                    }
                    Object next;
                    final NoSuchMethodException ex8 = (NoSuchMethodException)(next = new NoSuchMethodException(Vulcan_H.b[20] + str + " " + ac.vulcan.anticheat.Vulcan_B.Vulcan_v(new Object[] { new Long(value), array2 })));
                    if (n >= 0L) {
                        throw ex8;
                    }
                    continue;
                }
            }
            return method6;
        }
    }
    
    private static String Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n2;
        final long n = n2 = (Vulcan_H.a ^ longValue);
        final long value = n2 ^ 0x13D03D543DABL;
        final long value2 = n2 ^ 0x6C508E2C5A4AL;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        String s2 = Vulcan_eo.Vulcan_fU(new Object[] { s, new Long(value2) });
        final boolean b = vulcan_t;
        Label_0112: {
            Label_0093: {
                String s3;
                try {
                    final String s5;
                    final String s4;
                    s3 = (s4 = (s5 = s2));
                    if (!b) {
                        break Label_0112;
                    }
                    if (s3 == null) {
                        break Label_0093;
                    }
                    break Label_0093;
                }
                catch (final SecurityException ex) {
                    throw a(ex);
                }
                try {
                    if (s3 == null) {
                        throw new Vulcan_sD(Vulcan_H.b[17]);
                    }
                }
                catch (final SecurityException ex2) {
                    throw a(ex2);
                }
            }
            String s4;
            String s5 = s4 = s2;
            try {
                if (!b) {
                    return s5;
                }
                if (!s4.endsWith(Vulcan_H.b[10])) {
                    return s2;
                }
            }
            catch (final SecurityException ex3) {
                throw a(ex3);
            }
        }
        final Vulcan__R vulcan__R = new Vulcan__R();
    Label_0145:
        while (s2.endsWith(Vulcan_H.b[10])) {
            s2 = s2.substring(0, s2.length() - 2);
            try {
                vulcan__R.Vulcan_J(new Object[] { new Long(value), "[" });
                do {
                    final boolean b2 = b;
                    if (n > 0L && !b2) {
                        return s2;
                    }
                    if (!b2) {
                        continue;
                    }
                    continue Label_0145;
                } while (n < 0L);
            }
            catch (final SecurityException ex4) {
                throw a(ex4);
            }
            break;
        }
        final String s6 = Vulcan_H.Vulcan_k.get(s2);
        Label_0319: {
            Label_0311: {
                Label_0322: {
                    Label_0270: {
                        try {
                            final boolean b4;
                            final boolean b3 = b4 = b;
                            if (n < 0L) {
                                break Label_0319;
                            }
                            if (!b3) {
                                break Label_0311;
                            }
                            final String s7 = s6;
                            if (s7 != null) {
                                break Label_0270;
                            }
                            break Label_0322;
                        }
                        catch (final SecurityException ex5) {
                            throw a(ex5);
                        }
                        try {
                            final String s7 = s6;
                            if (s7 == null) {
                                break Label_0322;
                            }
                            vulcan__R.Vulcan_J(new Object[] { new Long(value), s6 });
                        }
                        catch (final SecurityException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        if (n > 0L) {
                            final boolean b4 = b;
                            if (!b4) {
                                vulcan__R.Vulcan_J(new Object[] { new Long(value), "L" }).Vulcan_J(new Object[] { new Long(value), s2 }).Vulcan_J(new Object[] { new Long(value), ";" });
                            }
                        }
                    }
                    catch (final SecurityException ex7) {
                        throw a(ex7);
                    }
                }
            }
        }
        s2 = vulcan__R.toString();
        return s2;
    }
    
    public static Class[] Vulcan_A(final Object[] p0) {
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
        //    14: checkcast       [Ljava/lang/Object;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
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
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    45: athrow         
        //    46: aconst_null    
        //    47: areturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_1        
        //    53: arraylength    
        //    54: iload           4
        //    56: ifne            79
        //    59: ifne            77
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: getstatic       ac/vulcan/anticheat/Vulcan_B.Vulcan_z:[Ljava/lang/Class;
        //    72: areturn        
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_1        
        //    78: arraylength    
        //    79: anewarray       Ljava/lang/Class;
        //    82: astore          5
        //    84: iconst_0       
        //    85: istore          6
        //    87: iload           6
        //    89: aload_1        
        //    90: arraylength    
        //    91: if_icmpge       159
        //    94: aload           5
        //    96: iload           4
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            109
        //   104: ifne            167
        //   107: iload           6
        //   109: aload_1        
        //   110: iload           6
        //   112: aaload         
        //   113: iload           4
        //   115: ifne            147
        //   118: goto            125
        //   121: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   124: athrow         
        //   125: ifnonnull       143
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   134: athrow         
        //   135: aconst_null    
        //   136: goto            150
        //   139: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   142: athrow         
        //   143: aload_1        
        //   144: iload           6
        //   146: aaload         
        //   147: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   150: aastore        
        //   151: iinc            6, 1
        //   154: iload           4
        //   156: ifeq            87
        //   159: lload_2        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            94
        //   165: aload           5
        //   167: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  30     39     42     46     Ljava/lang/SecurityException;
        //  36     48     48     52     Ljava/lang/SecurityException;
        //  53     62     65     69     Ljava/lang/SecurityException;
        //  59     73     73     77     Ljava/lang/SecurityException;
        //  94     118    121    125    Ljava/lang/SecurityException;
        //  107    128    131    135    Ljava/lang/SecurityException;
        //  125    139    139    143    Ljava/lang/SecurityException;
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
    
    public static String Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final String s = (String)array[2];
        final long n = Vulcan_H.a ^ longValue ^ 0x18BE71B31B22L;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0068: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return Vulcan_N(new Object[] { new Long(n), o3.getClass().getName() });
                }
                if (o2 == null) {
                    return s;
                }
                break Label_0068;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return s;
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return Vulcan_N(new Object[] { new Long(n), o3.getClass().getName() });
    }
    
    public static String Vulcan_a(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Vulcan_H.a ^ (long)array[1] ^ 0x56B63D273F2DL;
        final boolean vulcan_P = ac.vulcan.anticheat.Vulcan_B.Vulcan_P();
        Label_0062: {
            Class clazz2;
            try {
                final Class clazz3;
                clazz2 = (clazz3 = clazz);
                if (vulcan_P) {
                    return Vulcan_N(new Object[] { new Long(n), clazz3.getName() });
                }
                if (clazz2 == null) {
                    return "";
                }
                break Label_0062;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (clazz2 == null) {
                    return "";
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Class clazz3 = clazz;
        return Vulcan_N(new Object[] { new Long(n), clazz3.getName() });
    }
    
    public static String Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_H.a ^ longValue;
        return Vulcan_I(new Object[] { Vulcan_i(new Object[] { s, new Long(n ^ 0x63246FA92231L) }), new Long(n ^ 0x3EF382B6771AL) });
    }
    
    public static String Vulcan_R(final Object[] array) {
        final Object o = array[0];
        final String s = (String)array[1];
        final long n = Vulcan_H.a ^ (long)array[2] ^ 0x4EA05FCE0D28L;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0070: {
            Object o2;
            try {
                final Object o3;
                o2 = (o3 = o);
                if (!vulcan_t) {
                    return Vulcan_C(new Object[] { new Long(n), o3.getClass().getName() });
                }
                if (o2 == null) {
                    return s;
                }
                break Label_0070;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (o2 == null) {
                    return s;
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Object o3 = o;
        return Vulcan_C(new Object[] { new Long(n), o3.getClass().getName() });
    }
    
    public static String Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final long n = Vulcan_H.a ^ longValue ^ 0x4BEA21F9221L;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        Label_0062: {
            Class clazz2;
            try {
                final Class clazz3;
                clazz2 = (clazz3 = clazz);
                if (!vulcan_t) {
                    return Vulcan_C(new Object[] { new Long(n), clazz3.getName() });
                }
                if (clazz2 == null) {
                    return "";
                }
                break Label_0062;
            }
            catch (final SecurityException ex) {
                throw a(ex);
            }
            try {
                if (clazz2 == null) {
                    return "";
                }
            }
            catch (final SecurityException ex2) {
                throw a(ex2);
            }
        }
        Class clazz3 = clazz;
        return Vulcan_C(new Object[] { new Long(n), clazz3.getName() });
    }
    
    public static String Vulcan_C(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_H.a ^ longValue;
        return Vulcan_L(new Object[] { new Long(n ^ 0x38CE3B869FA2L), Vulcan_i(new Object[] { s, new Long(n ^ 0x37F783EA316BL) }) });
    }
    
    private static String Vulcan_i(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_H.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          98684227389545
        //    30: lxor           
        //    31: lstore          4
        //    33: dup2           
        //    34: ldc2_w          42056406396808
        //    37: lxor           
        //    38: lstore          6
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: aload_3        
        //    45: lload           6
        //    47: iconst_2       
        //    48: anewarray       Ljava/lang/Object;
        //    51: dup_x2         
        //    52: dup_x2         
        //    53: pop            
        //    54: new             Ljava/lang/Long;
        //    57: dup_x2         
        //    58: dup_x2         
        //    59: pop            
        //    60: invokespecial   java/lang/Long.<init>:(J)V
        //    63: iconst_1       
        //    64: swap           
        //    65: aastore        
        //    66: dup_x1         
        //    67: swap           
        //    68: iconst_0       
        //    69: swap           
        //    70: aastore        
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_fU:([Ljava/lang/Object;)Ljava/lang/String;
        //    74: astore_3       
        //    75: istore          8
        //    77: aload_3        
        //    78: ifnonnull       87
        //    81: aconst_null    
        //    82: areturn        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: iconst_0       
        //    88: istore          9
        //    90: aload_3        
        //    91: ldc             "["
        //    93: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //    96: ifeq            137
        //    99: iinc            9, 1
        //   102: aload_3        
        //   103: iconst_1       
        //   104: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   107: lload_1        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: ifle            168
        //   113: astore_3       
        //   114: iload           8
        //   116: ifne            167
        //   119: iload           8
        //   121: ifeq            90
        //   124: lload_1        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            114
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: iload           9
        //   139: iload           8
        //   141: lload_1        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            182
        //   147: ifne            174
        //   150: iconst_1       
        //   151: if_icmpge       167
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: aload_3        
        //   162: areturn        
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: aload_3        
        //   168: ldc_w           "L"
        //   171: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   174: lload_1        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            281
        //   180: iload           8
        //   182: ifne            281
        //   185: ifeq            258
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: aload_3        
        //   196: iconst_1       
        //   197: aload_3        
        //   198: iload           8
        //   200: ifne            240
        //   203: goto            210
        //   206: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   209: athrow         
        //   210: ldc_w           ";"
        //   213: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   216: ifeq            239
        //   219: goto            226
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   225: athrow         
        //   226: aload_3        
        //   227: invokevirtual   java/lang/String.length:()I
        //   230: iconst_1       
        //   231: isub           
        //   232: goto            243
        //   235: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: aload_3        
        //   240: invokevirtual   java/lang/String.length:()I
        //   243: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   246: astore_3       
        //   247: lload_1        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: ifle            258
        //   253: iload           8
        //   255: ifeq            309
        //   258: aload_3        
        //   259: iload           8
        //   261: ifne            308
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: invokevirtual   java/lang/String.length:()I
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   280: athrow         
        //   281: ifle            309
        //   284: getstatic       ac/vulcan/anticheat/Vulcan_H.Vulcan_c:Ljava/util/Map;
        //   287: aload_3        
        //   288: iconst_0       
        //   289: iconst_1       
        //   290: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   293: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   298: checkcast       Ljava/lang/String;
        //   301: goto            308
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   307: athrow         
        //   308: astore_3       
        //   309: new             Lac/vulcan/anticheat/Vulcan__R;
        //   312: dup            
        //   313: aload_3        
        //   314: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(Ljava/lang/String;)V
        //   317: astore          10
        //   319: iconst_0       
        //   320: istore          11
        //   322: iload           11
        //   324: iload           9
        //   326: if_icmpge       399
        //   329: lload_1        
        //   330: lconst_0       
        //   331: lcmp           
        //   332: ifle            381
        //   335: aload           10
        //   337: lload           4
        //   339: getstatic       ac/vulcan/anticheat/Vulcan_H.b:[Ljava/lang/String;
        //   342: bipush          10
        //   344: aaload         
        //   345: iconst_2       
        //   346: anewarray       Ljava/lang/Object;
        //   349: dup_x1         
        //   350: swap           
        //   351: iconst_1       
        //   352: swap           
        //   353: aastore        
        //   354: dup_x2         
        //   355: dup_x2         
        //   356: pop            
        //   357: new             Ljava/lang/Long;
        //   360: dup_x2         
        //   361: dup_x2         
        //   362: pop            
        //   363: invokespecial   java/lang/Long.<init>:(J)V
        //   366: iconst_0       
        //   367: swap           
        //   368: aastore        
        //   369: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   372: iload           8
        //   374: ifne            401
        //   377: pop            
        //   378: iinc            11, 1
        //   381: iload           8
        //   383: ifeq            322
        //   386: lload_1        
        //   387: lconst_0       
        //   388: lcmp           
        //   389: iflt            329
        //   392: goto            399
        //   395: invokestatic    ac/vulcan/anticheat/Vulcan_H.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   398: athrow         
        //   399: aload           10
        //   401: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   404: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                         
        //  -----  -----  -----  -----  -----------------------------
        //  77     83     83     87     Ljava/lang/SecurityException;
        //  114    124    133    137    Ljava/lang/SecurityException;
        //  137    154    157    161    Ljava/lang/SecurityException;
        //  150    163    163    167    Ljava/lang/SecurityException;
        //  174    188    191    195    Ljava/lang/SecurityException;
        //  185    203    206    210    Ljava/lang/SecurityException;
        //  195    219    222    226    Ljava/lang/SecurityException;
        //  210    235    235    239    Ljava/lang/SecurityException;
        //  247    264    267    271    Ljava/lang/SecurityException;
        //  258    274    277    281    Ljava/lang/SecurityException;
        //  281    301    304    308    Ljava/lang/SecurityException;
        //  329    386    395    399    Ljava/lang/SecurityException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0195:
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
    
    static /* synthetic */ Class Vulcan_F(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(7630949899913201404L, -8839038024168806841L, null).a(263734798436075L);
        final String[] b2 = new String[21];
        int n = 0;
        final String s;
        final int length = (s = "6x,\u001dTZv2~t>\u0015Y{9x4\u00068v/\u001e\u0016S\u000e6x,\u001dTZv2~t>\u0003Br\u000f6x,\u001dTZv2~t:\u0016Yv(\u000e6x,\u001dTZv2~t0\u0015Xp\u00106x,\u001dTZv2~t8\u0015Cu0|\u00116x,\u001dTZv2~t5\u0014Br;|(\u00136x,\u001dTZv2~t?\u0012We=z.\u0019\b\u0005/q5\u000e\u000e\u000f6x,\u001dTZv2~t/\u0012Ye(\u0002\u0007D\u0004?q;\u000e\u0005:u5\u001d\u000e\u0004>`.\u0019\u001c=zt\n\u000fZt=wt\u001d\u0014B~?q?\u001d\u000e\u0018A)u9\u001d\u0014i_\u0002\u0007D\u00040v4\u001b\t?u;\u000f\txv1|\u0007>v5\u0010\u001fWy").length();
        int char1 = 17;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 9);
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
                            case 0 -> 85;
                            case 1 -> 16;
                            case 2 -> 83;
                            case 3 -> 117;
                            case 4 -> 115;
                            case 5 -> 63;
                            default -> 30;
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
        final int length3 = (s3 = "\u0011S\n\u001f;\\\u0010\u007f*2U\u0011S\u001ax?2C\r_\u00121=2^\u001dI\u00167:2U\u0017O^").length();
        int char2 = 3;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 45);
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
                            case 0 -> 85;
                            case 1 -> 16;
                            case 2 -> 83;
                            case 3 -> 117;
                            case 4 -> 115;
                            case 5 -> 63;
                            default -> 30;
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
        Map vulcan_z8 = null;
        Class<Float> type8 = null;
        Class vulcan_J = null;
        Label_0991: {
            Label_0942: {
                Map vulcan_z7 = null;
                Class<Double> type7 = null;
                Label_0893: {
                    Map vulcan_z6 = null;
                    Class<Long> type6 = null;
                    Label_0844: {
                        Map vulcan_z5 = null;
                        Class<Integer> type5 = null;
                        Label_0794: {
                            Map vulcan_z4 = null;
                            Class<Short> type4 = null;
                            Label_0744: {
                                Map vulcan_z3 = null;
                                Class<Character> type3 = null;
                                Label_0694: {
                                    Map vulcan_z2 = null;
                                    Class<Byte> type2 = null;
                                    Label_0645: {
                                        Map vulcan_z;
                                        Class<Boolean> type;
                                        try {
                                            Vulcan_S = String.valueOf('.');
                                            Vulcan_g = String.valueOf('$');
                                            Vulcan_z = new HashMap();
                                            vulcan_z = Vulcan_H.Vulcan_z;
                                            type = Boolean.TYPE;
                                            if (Vulcan_H.Vulcan_R == null) {
                                                final Class vulcan_R = Vulcan_H.Vulcan_R = Vulcan_F(new Object[] { Vulcan_H.b[0] });
                                                break Label_0645;
                                            }
                                        }
                                        catch (final SecurityException ex) {
                                            throw a(ex);
                                        }
                                        final Class vulcan_R = Vulcan_H.Vulcan_R;
                                        try {
                                            vulcan_z.put(type, vulcan_R);
                                            vulcan_z2 = Vulcan_H.Vulcan_z;
                                            type2 = Byte.TYPE;
                                            if (Vulcan_H.Vulcan_n == null) {
                                                final Class vulcan_n = Vulcan_H.Vulcan_n = Vulcan_F(new Object[] { Vulcan_H.b[2] });
                                                break Label_0694;
                                            }
                                        }
                                        catch (final SecurityException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    final Class vulcan_n = Vulcan_H.Vulcan_n;
                                    try {
                                        vulcan_z2.put(type2, vulcan_n);
                                        vulcan_z3 = Vulcan_H.Vulcan_z;
                                        type3 = Character.TYPE;
                                        if (Vulcan_H.Vulcan_B == null) {
                                            final Class vulcan_B = Vulcan_H.Vulcan_B = Vulcan_F(new Object[] { Vulcan_H.b[7] });
                                            break Label_0744;
                                        }
                                    }
                                    catch (final SecurityException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                final Class vulcan_B = Vulcan_H.Vulcan_B;
                                try {
                                    vulcan_z3.put(type3, vulcan_B);
                                    vulcan_z4 = Vulcan_H.Vulcan_z;
                                    type4 = Short.TYPE;
                                    if (Vulcan_H.Vulcan_i == null) {
                                        final Class vulcan_i = Vulcan_H.Vulcan_i = Vulcan_F(new Object[] { Vulcan_H.b[9] });
                                        break Label_0794;
                                    }
                                }
                                catch (final SecurityException ex4) {
                                    throw a(ex4);
                                }
                            }
                            final Class vulcan_i = Vulcan_H.Vulcan_i;
                            try {
                                vulcan_z4.put(type4, vulcan_i);
                                vulcan_z5 = Vulcan_H.Vulcan_z;
                                type5 = Integer.TYPE;
                                if (Vulcan_H.Vulcan_e == null) {
                                    final Class vulcan_e = Vulcan_H.Vulcan_e = Vulcan_F(new Object[] { Vulcan_H.b[6] });
                                    break Label_0844;
                                }
                            }
                            catch (final SecurityException ex5) {
                                throw a(ex5);
                            }
                        }
                        final Class vulcan_e = Vulcan_H.Vulcan_e;
                        try {
                            vulcan_z5.put(type5, vulcan_e);
                            vulcan_z6 = Vulcan_H.Vulcan_z;
                            type6 = Long.TYPE;
                            if (Vulcan_H.Vulcan_W == null) {
                                final Class vulcan_W = Vulcan_H.Vulcan_W = Vulcan_F(new Object[] { Vulcan_H.b[4] });
                                break Label_0893;
                            }
                        }
                        catch (final SecurityException ex6) {
                            throw a(ex6);
                        }
                    }
                    final Class vulcan_W = Vulcan_H.Vulcan_W;
                    try {
                        vulcan_z6.put(type6, vulcan_W);
                        vulcan_z7 = Vulcan_H.Vulcan_z;
                        type7 = Double.TYPE;
                        if (Vulcan_H.Vulcan_d == null) {
                            final Class vulcan_d = Vulcan_H.Vulcan_d = Vulcan_F(new Object[] { Vulcan_H.b[5] });
                            break Label_0942;
                        }
                    }
                    catch (final SecurityException ex7) {
                        throw a(ex7);
                    }
                }
                final Class vulcan_d = Vulcan_H.Vulcan_d;
                try {
                    vulcan_z7.put(type7, vulcan_d);
                    vulcan_z8 = Vulcan_H.Vulcan_z;
                    type8 = Float.TYPE;
                    if (Vulcan_H.Vulcan_J == null) {
                        vulcan_J = (Vulcan_H.Vulcan_J = Vulcan_F(new Object[] { Vulcan_H.b[3] }));
                        break Label_0991;
                    }
                }
                catch (final SecurityException ex8) {
                    throw a(ex8);
                }
            }
            vulcan_J = Vulcan_H.Vulcan_J;
        }
        vulcan_z8.put(type8, vulcan_J);
        Vulcan_H.Vulcan_z.put(Void.TYPE, Void.TYPE);
        Vulcan_b = new HashMap();
        final Iterator iterator = Vulcan_H.Vulcan_z.keySet().iterator();
        while (iterator.hasNext()) {
            final Class clazz = (Class)iterator.next();
            final Class obj = Vulcan_H.Vulcan_z.get(clazz);
            try {
                if (clazz.equals(obj)) {
                    continue;
                }
                Vulcan_H.Vulcan_b.put(obj, clazz);
            }
            catch (final SecurityException ex9) {
                throw a(ex9);
            }
        }
        Vulcan_k = new HashMap();
        Vulcan_c = new HashMap();
        final String[] b3 = Vulcan_H.b;
        Vulcan_p(new Object[] { b3[19], "I" });
        Vulcan_p(new Object[] { b3[18], "Z" });
        Vulcan_p(new Object[] { b3[12], "F" });
        Vulcan_p(new Object[] { b3[16], "J" });
        Vulcan_p(new Object[] { b3[8], "S" });
        Vulcan_p(new Object[] { b3[13], "B" });
        Vulcan_p(new Object[] { b3[1], "D" });
        Vulcan_p(new Object[] { b3[11], "C" });
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
