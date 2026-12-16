// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.WeakHashMap;
import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.reflect.InvocationTargetException;
import me.frep.vulcan.spigot.Vulcan_u;
import java.util.Iterator;
import java.util.Collections;
import java.util.List;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Map;
import java.io.Serializable;

public abstract class Vulcan_c implements Comparable, Serializable
{
    private static final long serialVersionUID = -487045951170455942L;
    private static final Map Vulcan_C;
    private static Map Vulcan_m;
    private final String Vulcan_y;
    private final transient int Vulcan_W;
    protected transient String Vulcan_r;
    static Class Vulcan_S;
    static Class Vulcan_U;
    private static boolean Vulcan_d;
    private static final long a;
    private static final String[] c;
    
    protected Vulcan_c(final String vulcan_y) {
        final long value = Vulcan_c.a ^ 0x6C09C3A3147FL ^ 0x1604EF0D9CA7L;
        final boolean vulcan_y2 = Vulcan_y();
        this.Vulcan_r = null;
        this.Vulcan_H(new Object[] { new Long(value), vulcan_y });
        this.Vulcan_y = vulcan_y;
        this.Vulcan_W = 7 + this.Vulcan_r(new Object[0]).hashCode() + 3 * vulcan_y.hashCode();
        if (!vulcan_y2) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    private void Vulcan_H(final Object[] p0) {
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
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_c.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          2507190446654
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          59246636021805
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:()Z
        //    44: istore          9
        //    46: lload           5
        //    48: aload_2        
        //    49: iconst_2       
        //    50: anewarray       Ljava/lang/Object;
        //    53: dup_x1         
        //    54: swap           
        //    55: iconst_1       
        //    56: swap           
        //    57: aastore        
        //    58: dup_x2         
        //    59: dup_x2         
        //    60: pop            
        //    61: new             Ljava/lang/Long;
        //    64: dup_x2         
        //    65: dup_x2         
        //    66: pop            
        //    67: invokespecial   java/lang/Long.<init>:(J)V
        //    70: iconst_0       
        //    71: swap           
        //    72: aastore        
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    76: ifeq            97
        //    79: new             Ljava/lang/IllegalArgumentException;
        //    82: dup            
        //    83: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //    86: bipush          8
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: aload_0        
        //    98: iconst_0       
        //    99: anewarray       Ljava/lang/Object;
        //   102: invokevirtual   ac/vulcan/anticheat/Vulcan_c.Vulcan_r:([Ljava/lang/Object;)Ljava/lang/Class;
        //   105: astore          10
        //   107: aload           10
        //   109: iload           9
        //   111: ifeq            146
        //   114: ifnonnull       142
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: new             Ljava/lang/IllegalArgumentException;
        //   127: dup            
        //   128: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   131: bipush          13
        //   133: aaload         
        //   134: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   137: athrow         
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   141: athrow         
        //   142: aload_0        
        //   143: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   146: astore          11
        //   148: iconst_0       
        //   149: istore          12
        //   151: aload           11
        //   153: ifnull          366
        //   156: aload           11
        //   158: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   161: iload           9
        //   163: lload_3        
        //   164: lconst_0       
        //   165: lcmp           
        //   166: ifle            174
        //   169: ifeq            454
        //   172: iload           9
        //   174: ifeq            222
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   183: athrow         
        //   184: ifnonnull       225
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   197: iconst_5       
        //   198: aaload         
        //   199: iconst_1       
        //   200: anewarray       Ljava/lang/Object;
        //   203: dup_x1         
        //   204: swap           
        //   205: iconst_0       
        //   206: swap           
        //   207: aastore        
        //   208: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Class;
        //   211: dup            
        //   212: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   215: goto            222
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   221: athrow         
        //   222: goto            228
        //   225: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   228: lload_3        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: iflt            242
        //   234: if_acmpeq       366
        //   237: aload           11
        //   239: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   242: iload           9
        //   244: ifeq            292
        //   247: goto            254
        //   250: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   253: athrow         
        //   254: ifnonnull       295
        //   257: goto            264
        //   260: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   263: athrow         
        //   264: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   267: iconst_0       
        //   268: aaload         
        //   269: iconst_1       
        //   270: anewarray       Ljava/lang/Object;
        //   273: dup_x1         
        //   274: swap           
        //   275: iconst_0       
        //   276: swap           
        //   277: aastore        
        //   278: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Class;
        //   281: dup            
        //   282: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: goto            298
        //   295: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   298: if_acmpeq       366
        //   301: lload_3        
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            361
        //   307: aload           11
        //   309: iload           9
        //   311: ifeq            359
        //   314: goto            321
        //   317: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   320: athrow         
        //   321: aload           10
        //   323: if_acmpne       347
        //   326: goto            333
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   332: athrow         
        //   333: iconst_1       
        //   334: istore          12
        //   336: iload           9
        //   338: lload_3        
        //   339: lconst_0       
        //   340: lcmp           
        //   341: iflt            380
        //   344: ifne            366
        //   347: aload           11
        //   349: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   352: goto            359
        //   355: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   358: athrow         
        //   359: astore          11
        //   361: iload           9
        //   363: ifne            151
        //   366: lload_3        
        //   367: lconst_0       
        //   368: lcmp           
        //   369: ifle            401
        //   372: iload           12
        //   374: lload_3        
        //   375: lconst_0       
        //   376: lcmp           
        //   377: iflt            363
        //   380: ifne            401
        //   383: new             Ljava/lang/IllegalArgumentException;
        //   386: dup            
        //   387: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   390: bipush          12
        //   392: aaload         
        //   393: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   396: athrow         
        //   397: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   400: athrow         
        //   401: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   404: iload           9
        //   406: ifeq            447
        //   409: ifnonnull       450
        //   412: goto            419
        //   415: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   418: athrow         
        //   419: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   422: iconst_5       
        //   423: aaload         
        //   424: iconst_1       
        //   425: anewarray       Ljava/lang/Object;
        //   428: dup_x1         
        //   429: swap           
        //   430: iconst_0       
        //   431: swap           
        //   432: aastore        
        //   433: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Class;
        //   436: dup            
        //   437: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   440: goto            447
        //   443: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   446: athrow         
        //   447: goto            453
        //   450: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   453: dup            
        //   454: astore          14
        //   456: monitorenter   
        //   457: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_m:Ljava/util/Map;
        //   460: aload           10
        //   462: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   467: checkcast       Lac/vulcan/anticheat/Vulcan_sp;
        //   470: astore          13
        //   472: iload           9
        //   474: ifeq            561
        //   477: aload           13
        //   479: ifnonnull       558
        //   482: goto            489
        //   485: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   488: athrow         
        //   489: lload           7
        //   491: aload           10
        //   493: iconst_2       
        //   494: anewarray       Ljava/lang/Object;
        //   497: dup_x1         
        //   498: swap           
        //   499: iconst_1       
        //   500: swap           
        //   501: aastore        
        //   502: dup_x2         
        //   503: dup_x2         
        //   504: pop            
        //   505: new             Ljava/lang/Long;
        //   508: dup_x2         
        //   509: dup_x2         
        //   510: pop            
        //   511: invokespecial   java/lang/Long.<init>:(J)V
        //   514: iconst_0       
        //   515: swap           
        //   516: aastore        
        //   517: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan__:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sp;
        //   520: astore          13
        //   522: new             Ljava/util/WeakHashMap;
        //   525: dup            
        //   526: invokespecial   java/util/WeakHashMap.<init>:()V
        //   529: astore          15
        //   531: aload           15
        //   533: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_m:Ljava/util/Map;
        //   536: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   541: aload           15
        //   543: aload           10
        //   545: aload           13
        //   547: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   552: pop            
        //   553: aload           15
        //   555: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_m:Ljava/util/Map;
        //   558: aload           14
        //   560: monitorexit    
        //   561: goto            572
        //   564: astore          16
        //   566: aload           14
        //   568: monitorexit    
        //   569: aload           16
        //   571: athrow         
        //   572: lload_3        
        //   573: lconst_0       
        //   574: lcmp           
        //   575: iflt            672
        //   578: aload           13
        //   580: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_D:Ljava/util/Map;
        //   583: aload_2        
        //   584: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   589: iload           9
        //   591: ifeq            671
        //   594: ifeq            647
        //   597: goto            604
        //   600: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   603: athrow         
        //   604: new             Ljava/lang/IllegalArgumentException;
        //   607: dup            
        //   608: new             Ljava/lang/StringBuffer;
        //   611: dup            
        //   612: invokespecial   java/lang/StringBuffer.<init>:()V
        //   615: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   618: iconst_3       
        //   619: aaload         
        //   620: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   623: aload_2        
        //   624: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   627: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   630: bipush          7
        //   632: aaload         
        //   633: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   636: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   639: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   642: athrow         
        //   643: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   646: athrow         
        //   647: aload           13
        //   649: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_D:Ljava/util/Map;
        //   652: aload_2        
        //   653: aload_0        
        //   654: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   659: pop            
        //   660: aload           13
        //   662: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_W:Ljava/util/List;
        //   665: aload_0        
        //   666: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   671: pop            
        //   672: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  472    482    485    489    Ljava/lang/IllegalArgumentException;
        //  409    440    443    447    Ljava/lang/IllegalArgumentException;
        //  401    412    415    419    Ljava/lang/IllegalArgumentException;
        //  366    397    397    401    Ljava/lang/IllegalArgumentException;
        //  336    352    355    359    Ljava/lang/IllegalArgumentException;
        //  301    326    329    333    Ljava/lang/IllegalArgumentException;
        //  298    314    317    321    Ljava/lang/IllegalArgumentException;
        //  254    285    288    292    Ljava/lang/IllegalArgumentException;
        //  237    257    260    264    Ljava/lang/IllegalArgumentException;
        //  228    247    250    254    Ljava/lang/IllegalArgumentException;
        //  184    215    218    222    Ljava/lang/IllegalArgumentException;
        //  172    187    190    194    Ljava/lang/IllegalArgumentException;
        //  156    177    180    184    Ljava/lang/IllegalArgumentException;
        //  114    138    138    142    Ljava/lang/IllegalArgumentException;
        //  107    117    120    124    Ljava/lang/IllegalArgumentException;
        //  46     93     93     97     Ljava/lang/IllegalArgumentException;
        //  457    561    564    572    Any
        //  564    569    564    572    Any
        //  572    597    600    604    Ljava/lang/IllegalArgumentException;
        //  594    643    643    647    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0174:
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
    
    protected Object readResolve(long n) {
        n ^= Vulcan_c.a;
        final boolean vulcan_u = Vulcan_u();
        final Vulcan_sp vulcan_sp = Vulcan_c.Vulcan_m.get(this.Vulcan_r(new Object[0]));
        final boolean b = vulcan_u;
        Label_0047: {
            Vulcan_sp vulcan_sp2;
            try {
                final Object value;
                vulcan_sp2 = (Vulcan_sp)(value = vulcan_sp);
                if (b) {
                    return value;
                }
                if (vulcan_sp2 == null) {
                    break Label_0047;
                }
                return vulcan_sp.Vulcan_D.get(this.Vulcan_C(new Object[0]));
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (vulcan_sp2 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_sp.Vulcan_D.get(this.Vulcan_C(new Object[0]));
    }
    
    protected static Vulcan_c Vulcan_C(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long value = Vulcan_c.a ^ longValue ^ 0x1F3F4EDC6D4EL;
        final boolean vulcan_u = Vulcan_u();
        final Vulcan_sp vulcan_O = Vulcan_O(new Object[] { clazz, new Long(value) });
        final boolean b = vulcan_u;
        Label_0097: {
            Vulcan_sp vulcan_sp;
            try {
                final Object value2;
                vulcan_sp = (Vulcan_sp)(value2 = vulcan_O);
                if (b) {
                    return (Vulcan_c)value2;
                }
                if (vulcan_sp == null) {
                    break Label_0097;
                }
                break Label_0097;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (vulcan_sp == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Object value2 = vulcan_O.Vulcan_D.get(s);
        return (Vulcan_c)value2;
    }
    
    protected static Map Vulcan_N(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long value = Vulcan_c.a ^ (long)array[1] ^ 0x4CAA50511B9CL;
        final boolean vulcan_u = Vulcan_u();
        final Vulcan_sp vulcan_O = Vulcan_O(new Object[] { clazz, new Long(value) });
        final boolean b = vulcan_u;
        Label_0088: {
            Vulcan_sp vulcan_sp;
            try {
                final Vulcan_sp vulcan_sp2;
                vulcan_sp = (vulcan_sp2 = vulcan_O);
                if (b) {
                    return vulcan_sp2.Vulcan_H;
                }
                if (vulcan_sp == null) {
                    break Label_0088;
                }
                break Label_0088;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (vulcan_sp == null) {
                    return Vulcan_c.Vulcan_C;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Vulcan_sp vulcan_sp2 = vulcan_O;
        return vulcan_sp2.Vulcan_H;
    }
    
    protected static List Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final long value = Vulcan_c.a ^ longValue ^ 0xF795D5B136DL;
        final boolean vulcan_u = Vulcan_u();
        final Vulcan_sp vulcan_O = Vulcan_O(new Object[] { clazz, new Long(value) });
        final boolean b = vulcan_u;
        Label_0088: {
            Vulcan_sp vulcan_sp;
            try {
                final Vulcan_sp vulcan_sp2;
                vulcan_sp = (vulcan_sp2 = vulcan_O);
                if (b) {
                    return vulcan_sp2.Vulcan_z;
                }
                if (vulcan_sp == null) {
                    break Label_0088;
                }
                break Label_0088;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (vulcan_sp == null) {
                    return Collections.EMPTY_LIST;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Vulcan_sp vulcan_sp2 = vulcan_O;
        return vulcan_sp2.Vulcan_z;
    }
    
    protected static Iterator Vulcan_y(final Object[] array) {
        return Vulcan_a(new Object[] { new Long(Vulcan_c.a ^ (long)array[0] ^ 0x54AED486A3B1L), array[1] }).iterator();
    }
    
    private static Vulcan_sp Vulcan_O(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Vulcan_c.a ^ (long)array[1];
        final boolean vulcan_u = Vulcan_u();
        Object o2 = null;
        Label_0154: {
            Label_0115: {
                Label_0112: {
                    Label_0081: {
                        Object o = null;
                        Label_0066: {
                            Label_0046: {
                                Class clazz2;
                                try {
                                    final Object vulcan_S;
                                    clazz2 = (Class)(o = (vulcan_S = (o2 = clazz)));
                                    if (vulcan_u) {
                                        break Label_0066;
                                    }
                                    if (clazz2 == null) {
                                        break Label_0046;
                                    }
                                    break Label_0046;
                                }
                                catch (final Exception ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (clazz2 == null) {
                                        throw new IllegalArgumentException(Vulcan_c.c[1]);
                                    }
                                }
                                catch (final Exception ex2) {
                                    throw a(ex2);
                                }
                            }
                            Object vulcan_S = o = (o2 = Vulcan_c.Vulcan_S);
                            try {
                                if (vulcan_u) {
                                    break Label_0081;
                                }
                                if (o == null) {
                                    break Label_0081;
                                }
                                break Label_0112;
                            }
                            catch (final Exception ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (o != null) {
                                break Label_0112;
                            }
                            final Object vulcan_S = Vulcan_c.Vulcan_S = (Class)(o2 = Vulcan_y(new Object[] { Vulcan_c.c[5] }));
                        }
                        catch (final Exception ex4) {
                            throw a(ex4);
                        }
                    }
                    break Label_0115;
                }
                Object vulcan_S;
                o2 = (vulcan_S = Vulcan_c.Vulcan_S);
                try {
                    if (n <= 0L) {
                        break Label_0154;
                    }
                    if (!((Class)vulcan_S).isAssignableFrom(clazz)) {
                        throw new IllegalArgumentException(Vulcan_c.c[2]);
                    }
                }
                catch (final Exception ex5) {
                    throw a(ex5);
                }
            }
            o2 = Vulcan_c.Vulcan_m.get(clazz);
        }
        Vulcan_sp vulcan_sp = (Vulcan_sp)o2;
        Vulcan_sp vulcan_sp2 = null;
        Label_0215: {
            try {
                vulcan_sp2 = vulcan_sp;
                if (vulcan_u) {
                    return vulcan_sp2;
                }
                if (vulcan_sp2 != null) {
                    break Label_0215;
                }
            }
            catch (final Exception ex6) {
                throw a(ex6);
            }
            try {
                Class.forName(Vulcan_u.a(clazz.getName()), true, clazz.getClassLoader());
                vulcan_sp = Vulcan_c.Vulcan_m.get(clazz);
            }
            catch (final Exception ex7) {}
        }
        return vulcan_sp2;
    }
    
    private static Vulcan_sp Vulcan__(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_c.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_u:()Z
        //    28: new             Lac/vulcan/anticheat/Vulcan_sp;
        //    31: dup            
        //    32: invokespecial   ac/vulcan/anticheat/Vulcan_sp.<init>:()V
        //    35: astore          5
        //    37: istore          4
        //    39: aload_1        
        //    40: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //    43: astore          6
        //    45: aload           6
        //    47: ifnull          277
        //    50: aload           6
        //    52: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //    55: iload           4
        //    57: ifne            99
        //    60: ifnonnull       102
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //    73: bipush          10
        //    75: aaload         
        //    76: iconst_1       
        //    77: anewarray       Ljava/lang/Object;
        //    80: dup_x1         
        //    81: swap           
        //    82: iconst_0       
        //    83: swap           
        //    84: aastore        
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Class;
        //    88: dup            
        //    89: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: goto            105
        //   102: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_S:Ljava/lang/Class;
        //   105: lload_2        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            119
        //   111: if_acmpeq       277
        //   114: aload           6
        //   116: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   119: iload           4
        //   121: ifne            169
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: ifnonnull       172
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   140: athrow         
        //   141: getstatic       ac/vulcan/anticheat/Vulcan_c.c:[Ljava/lang/String;
        //   144: iconst_4       
        //   145: aaload         
        //   146: iconst_1       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_c.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Class;
        //   158: dup            
        //   159: putstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   168: athrow         
        //   169: goto            175
        //   172: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_U:Ljava/lang/Class;
        //   175: if_acmpeq       277
        //   178: getstatic       ac/vulcan/anticheat/Vulcan_c.Vulcan_m:Ljava/util/Map;
        //   181: aload           6
        //   183: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   188: checkcast       Lac/vulcan/anticheat/Vulcan_sp;
        //   191: astore          7
        //   193: iload           4
        //   195: lload_2        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            274
        //   201: ifne            272
        //   204: aload           7
        //   206: ifnull          265
        //   209: goto            216
        //   212: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   215: athrow         
        //   216: aload           5
        //   218: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_W:Ljava/util/List;
        //   221: aload           7
        //   223: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_W:Ljava/util/List;
        //   226: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   231: pop            
        //   232: aload           5
        //   234: lload_2        
        //   235: lconst_0       
        //   236: lcmp           
        //   237: ifle            285
        //   240: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_D:Ljava/util/Map;
        //   243: aload           7
        //   245: getfield        ac/vulcan/anticheat/Vulcan_sp.Vulcan_D:Ljava/util/Map;
        //   248: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   253: iload           4
        //   255: ifeq            277
        //   258: goto            265
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_c.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: aload           6
        //   267: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   270: astore          6
        //   272: iload           4
        //   274: ifeq            45
        //   277: aload           5
        //   279: lload_2        
        //   280: lconst_0       
        //   281: lcmp           
        //   282: ifle            191
        //   285: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  50     63     66     70     Ljava/lang/IllegalArgumentException;
        //  60     92     95     99     Ljava/lang/IllegalArgumentException;
        //  105    124    127    131    Ljava/lang/IllegalArgumentException;
        //  114    134    137    141    Ljava/lang/IllegalArgumentException;
        //  131    162    165    169    Ljava/lang/IllegalArgumentException;
        //  193    209    212    216    Ljava/lang/IllegalArgumentException;
        //  204    258    261    265    Ljava/lang/IllegalArgumentException;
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
    
    public final String Vulcan_C(final Object[] array) {
        return this.Vulcan_y;
    }
    
    public Class Vulcan_r(final Object[] array) {
        return this.getClass();
    }
    
    public final boolean equals(final Object o) {
        final long n = Vulcan_c.a ^ 0x46C92E98DE75L;
        final boolean vulcan_u = Vulcan_u();
        boolean b = false;
        Label_0104: {
            Label_0081: {
                Class<?> clazz = null;
                Label_0059: {
                    Label_0058: {
                        Object o3 = null;
                        Label_0037: {
                            Label_0036: {
                                try {
                                    final Object o2 = o;
                                    o3 = o;
                                    if (vulcan_u) {
                                        break Label_0037;
                                    }
                                    final Vulcan_c vulcan_c = this;
                                    if (o == vulcan_c) {
                                        return true;
                                    }
                                    break Label_0036;
                                }
                                catch (final IllegalArgumentException ex) {
                                    throw a(ex);
                                }
                                try {
                                    final Vulcan_c vulcan_c = this;
                                    if (o == vulcan_c) {
                                        return true;
                                    }
                                }
                                catch (final IllegalArgumentException ex2) {
                                    throw a(ex2);
                                }
                            }
                            final Object o2 = o;
                            o3 = o;
                            try {
                                if (vulcan_u) {
                                    break Label_0059;
                                }
                                if (o3 == null) {
                                    return false;
                                }
                                break Label_0058;
                            }
                            catch (final IllegalArgumentException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (o3 == null) {
                                return false;
                            }
                        }
                        catch (final IllegalArgumentException ex4) {
                            throw a(ex4);
                        }
                    }
                    final Object o2 = o;
                    try {
                        final Class<?> clazz2;
                        clazz = (clazz2 = o2.getClass());
                        if (vulcan_u) {
                            break Label_0104;
                        }
                        final Vulcan_c vulcan_c2 = this;
                        final Class<? extends Vulcan_c> clazz3 = vulcan_c2.getClass();
                        if (clazz == clazz3) {
                            break Label_0081;
                        }
                        break Label_0081;
                    }
                    catch (final IllegalArgumentException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    final Vulcan_c vulcan_c2 = this;
                    final Class<? extends Vulcan_c> clazz3 = vulcan_c2.getClass();
                    if (clazz == clazz3) {
                        return this.Vulcan_y.equals(((Vulcan_c)o).Vulcan_y);
                    }
                }
                catch (final IllegalArgumentException ex6) {
                    throw a(ex6);
                }
            }
            Class<?> clazz2 = o.getClass();
            try {
                final boolean b2;
                b = (b2 = clazz2.getName().equals(this.getClass().getName()));
                if (vulcan_u) {
                    return b2;
                }
                if (!b) {
                    return false;
                }
                return this.Vulcan_y.equals(this.Vulcan_m(new Object[] { o }));
            }
            catch (final IllegalArgumentException ex7) {
                throw a(ex7);
            }
        }
        try {
            if (!b) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex8) {
            throw a(ex8);
        }
        return this.Vulcan_y.equals(this.Vulcan_m(new Object[] { o }));
    }
    
    public final int hashCode() {
        return this.Vulcan_W;
    }
    
    public int compareTo(final Object o) {
        final long n = Vulcan_c.a ^ 0x1F5CC97855D6L ^ 0x6EA31F8BE09L;
        final boolean vulcan_u = Vulcan_u();
        int n2 = 0;
        Label_0107: {
            boolean b = false;
            Label_0079: {
                Class<?> clazz2 = null;
                Label_0068: {
                    Class<?> clazz = null;
                    Label_0046: {
                        Label_0045: {
                            try {
                                final Object o2 = o;
                                if (vulcan_u) {
                                    break Label_0046;
                                }
                                final Vulcan_c vulcan_c = this;
                                if (o == vulcan_c) {
                                    return 0;
                                }
                                break Label_0045;
                            }
                            catch (final IllegalArgumentException ex) {
                                throw a(ex);
                            }
                            try {
                                final Vulcan_c vulcan_c = this;
                                if (o == vulcan_c) {
                                    return 0;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                        }
                        final Object o2 = o;
                        try {
                            clazz = (clazz2 = o2.getClass());
                            if (vulcan_u) {
                                break Label_0079;
                            }
                            final Vulcan_c vulcan_c2 = this;
                            final Class<? extends Vulcan_c> clazz3 = vulcan_c2.getClass();
                            if (clazz != clazz3) {
                                break Label_0068;
                            }
                            return this.Vulcan_y.compareTo(((Vulcan_c)o).Vulcan_y);
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        final Vulcan_c vulcan_c2 = this;
                        final Class<? extends Vulcan_c> clazz3 = vulcan_c2.getClass();
                        if (clazz == clazz3) {
                            return this.Vulcan_y.compareTo(((Vulcan_c)o).Vulcan_y);
                        }
                        clazz2 = o.getClass();
                    }
                    catch (final IllegalArgumentException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    b = ((n2 = (clazz2.getName().equals(this.getClass().getName()) ? 1 : 0)) != 0);
                    if (vulcan_u) {
                        return n2;
                    }
                    if (b) {
                        break Label_0107;
                    }
                    throw new ClassCastException(Vulcan_c.c[11] + Vulcan_H.Vulcan_m(new Object[] { new Long(n), o.getClass() }) + "'");
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            try {
                if (!b) {
                    throw new ClassCastException(Vulcan_c.c[11] + Vulcan_H.Vulcan_m(new Object[] { new Long(n), o.getClass() }) + "'");
                }
                n2 = this.Vulcan_y.compareTo(this.Vulcan_m(new Object[] { o }));
            }
            catch (final IllegalArgumentException ex6) {
                throw a(ex6);
            }
        }
        return n2;
    }
    
    private String Vulcan_m(final Object[] array) {
        final Object obj = array[0];
        try {
            final Class<?> class1 = obj.getClass();
            final String s = Vulcan_c.c[9];
            final Class[] parameterTypes = null;
            return (String)class1.getMethod(Vulcan_u.b(s, class1, parameterTypes), (Class[])parameterTypes).invoke(obj, (Object[])null);
        }
        catch (final NoSuchMethodException ex) {}
        catch (final IllegalAccessException ex2) {}
        catch (final InvocationTargetException ex3) {}
        throw new IllegalStateException(Vulcan_c.c[6]);
    }
    
    public String toString() {
        final long value = Vulcan_c.a ^ 0x76C3C9847553L ^ 0x6F7531049E8CL;
        final boolean vulcan_u = Vulcan_u();
        String vulcan_r = null;
        Label_0122: {
            try {
                vulcan_r = this.Vulcan_r;
                if (vulcan_u) {
                    return vulcan_r;
                }
                if (vulcan_r != null) {
                    break Label_0122;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            this.Vulcan_r = Vulcan_H.Vulcan_m(new Object[] { new Long(value), this.Vulcan_r(new Object[0]) }) + "[" + this.Vulcan_C(new Object[0]) + "]";
        }
        final String vulcan_r2 = this.Vulcan_r;
        return vulcan_r;
    }
    
    static Class Vulcan_y(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(-994681443701236356L, 5446374546118502481L, null).a(139297620011087L);
        final boolean b = true;
        final String[] c2 = new String[14];
        int n = 0;
        final String s;
        final int length = (s = "PZ3\u0017j?8PW3\u0000q'2RQx\u0000k}\rDU~\u0000q\f\t\u001feQxAZ=.\\\u0019^\r~ (\u0011Th\u0012ks5^M=\u0003zs5DUq$eQxA\\?:BJ=\fj /\u0011[xA~s(D[~\r~ (\u0011V{AZ=.\\\u001feQxAZ=.\\\u0019s\u0000r6{\\Ln\u0015?1>\u0011Ls\bn&>\u001d\u0019:\u001cPZ3\u0017j?8PW3\u0000q'2RQx\u0000k}\rDU~\u0000q\f\t\u001cPZ3\u0017j?8PW3\u0000q'2RQx\u0000k}\rDU~\u0000q\f8\u0016eQt\u0012? 3^Lq\u0005?=4E\u0019u\u0000o#>_\u0018\u0016\u0019u\u0000ls:]Kx\u0000{*{S\\x\u000f?2?U\\y'eQxAZ=.\\\u0019s\u0000r6{\\Ln\u0015?=4E\u0019\u007f\u0004?66AMdAp!{_Lq\r\u0007V\\i/~>>\u001cPZ3\u0017j?8PW3\u0000q'2RQx\u0000k}\rDU~\u0000q\f8\u0016uP{\u0007z!>_M=\u0004q&6\u0011Zq\u0000l {\u0016").length();
        Vulcan_K(b);
        int char1 = 28;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 47);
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
                        final char c3 = charArray[n3];
                        charArray[n4] = (char)(c3 ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 30;
                            case 1 -> 22;
                            case 2 -> 50;
                            case 3 -> 78;
                            case 4 -> 48;
                            case 5 -> 124;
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
            c2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "\u0011\u001b.c6aq5\u0012;U+<5V\u0013/U,4n\u0013\n/T64}V\r/V=f\u007f\u001a\u001f)Ux{zV\n2O+4\u007f\u001a\u001f)U\u001f\u0011\u001b.c6aq5\u0012;U+<5V\u0013/U,4r\u0019\nzD=4r\u0003\u00126").length();
        int char2 = 53;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 104);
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
                        final char c4 = charArray2[n8];
                        charArray2[n9] = (char)(c4 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 30;
                            case 1 -> 22;
                            case 2 -> 50;
                            case 3 -> 78;
                            case 4 -> 48;
                            case 5 -> 124;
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
            c2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        c = c2;
        Vulcan_C = Collections.unmodifiableMap((Map<?, ?>)new HashMap<Object, Object>(0));
        Vulcan_c.Vulcan_m = new WeakHashMap();
    }
    
    public static void Vulcan_K(final boolean vulcan_d) {
        Vulcan_c.Vulcan_d = vulcan_d;
    }
    
    public static boolean Vulcan_y() {
        return Vulcan_c.Vulcan_d;
    }
    
    public static boolean Vulcan_u() {
        final boolean vulcan_y = Vulcan_y();
        try {
            if (!vulcan_y) {
                return true;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
