// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.Vulcan_u;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.PrintStream;
import java.io.Serializable;

public class Vulcan_sE implements Serializable
{
    private static final long serialVersionUID = 1L;
    private static final transient String Vulcan_N;
    private Throwable Vulcan_s;
    public static boolean Vulcan_Y;
    public static boolean Vulcan_U;
    public static boolean Vulcan_z;
    static /* synthetic */ Class Vulcan_i;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_sE(final Vulcan_Q0 vulcan_Q0) {
        final long n = Vulcan_sE.a ^ 0x2C5DD753D479L;
        final String[] vulcan_S = Vulcan_QH.Vulcan_S();
        this.Vulcan_s = null;
        final String[] array = vulcan_S;
        Label_0061: {
            Label_0041: {
                try {
                    if (array != null) {
                        break Label_0061;
                    }
                    final Vulcan_Q0 vulcan_Q2 = vulcan_Q0;
                    final boolean b = vulcan_Q2 instanceof Throwable;
                    if (b) {
                        break Label_0041;
                    }
                    break Label_0061;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    final Vulcan_Q0 vulcan_Q2 = vulcan_Q0;
                    final boolean b = vulcan_Q2 instanceof Throwable;
                    if (!b) {
                        break Label_0061;
                    }
                    this.Vulcan_s = (Throwable)vulcan_Q0;
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (array != null) {
                    throw new IllegalArgumentException(Vulcan_sE.b[4]);
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public String Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_sE.a ^ longValue;
        final long value = n ^ 0x18CFBAAD14C1L;
        final long value2 = n ^ 0x70EA26AC3FE9L;
        final String[] vulcan_S = Vulcan_QH.Vulcan_S();
        final Throwable vulcan_M = this.Vulcan_M(new Object[] { new Long(value), new Integer(intValue) });
        final String[] array2 = vulcan_S;
        Label_0144: {
            Label_0141: {
                Label_0110: {
                    Class clazz;
                    try {
                        final Class clazz2;
                        clazz = (clazz2 = Vulcan_sE.Vulcan_i);
                        if (array2 != null) {
                            break Label_0110;
                        }
                        if (clazz == null) {
                            break Label_0110;
                        }
                        break Label_0141;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        if (clazz != null) {
                            break Label_0141;
                        }
                        final Class clazz2 = Vulcan_sE.Vulcan_i = Vulcan_s(new Object[] { Vulcan_sE.b[0] });
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0144;
            }
            Class clazz2 = Vulcan_sE.Vulcan_i;
            try {
                if (clazz2.isInstance(vulcan_M)) {
                    return ((Vulcan_Q0)vulcan_M).Vulcan_c(new Object[] { new Integer(0), new Long(value2) });
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        return vulcan_M.getMessage();
    }
    
    public String Vulcan_S(final Object[] p0) {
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
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_sE.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          139227230577628
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    ac/vulcan/anticheat/Vulcan_QH.Vulcan_S:()[Ljava/lang/String;
        //    38: aload_0        
        //    39: getfield        ac/vulcan/anticheat/Vulcan_sE.Vulcan_s:Ljava/lang/Throwable;
        //    42: lload           5
        //    44: dup2_x1        
        //    45: pop2           
        //    46: iconst_2       
        //    47: anewarray       Ljava/lang/Object;
        //    50: dup_x1         
        //    51: swap           
        //    52: iconst_1       
        //    53: swap           
        //    54: aastore        
        //    55: dup_x2         
        //    56: dup_x2         
        //    57: pop            
        //    58: new             Ljava/lang/Long;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokespecial   java/lang/Long.<init>:(J)V
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokestatic    ac/vulcan/anticheat/Vulcan_eB.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/Throwable;
        //    73: astore          8
        //    75: astore          7
        //    77: aload           8
        //    79: aload           7
        //    81: ifnonnull       104
        //    84: ifnonnull       102
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    93: athrow         
        //    94: aconst_null    
        //    95: goto            107
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   101: athrow         
        //   102: aload           8
        //   104: invokevirtual   java/lang/Throwable.getMessage:()Ljava/lang/String;
        //   107: astore          9
        //   109: aload           8
        //   111: ifnull          144
        //   114: aload           9
        //   116: aload           7
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: ifle            155
        //   124: ifnonnull       153
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   133: athrow         
        //   134: ifnonnull       151
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   143: athrow         
        //   144: aload           4
        //   146: areturn        
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   150: athrow         
        //   151: aload           4
        //   153: aload           7
        //   155: ifnonnull       203
        //   158: ifnonnull       175
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   167: athrow         
        //   168: aload           9
        //   170: areturn        
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   174: athrow         
        //   175: new             Ljava/lang/StringBuffer;
        //   178: dup            
        //   179: invokespecial   java/lang/StringBuffer.<init>:()V
        //   182: aload           4
        //   184: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   187: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   190: iconst_1       
        //   191: aaload         
        //   192: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   195: aload           9
        //   197: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   200: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   203: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  77     87     90     94     Ljava/lang/IllegalArgumentException;
        //  84     98     98     102    Ljava/lang/IllegalArgumentException;
        //  109    127    130    134    Ljava/lang/IllegalArgumentException;
        //  114    137    140    144    Ljava/lang/IllegalArgumentException;
        //  134    147    147    151    Ljava/lang/IllegalArgumentException;
        //  153    161    164    168    Ljava/lang/IllegalArgumentException;
        //  158    171    171    175    Ljava/lang/IllegalArgumentException;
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
    
    public String[] Vulcan_P(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       ac/vulcan/anticheat/Vulcan_sE.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          61559542800792
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          93665647256556
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_QH.Vulcan_S:()[Ljava/lang/String;
        //    37: aload_0        
        //    38: lload           4
        //    40: iconst_1       
        //    41: anewarray       Ljava/lang/Object;
        //    44: dup_x2         
        //    45: dup_x2         
        //    46: pop            
        //    47: new             Ljava/lang/Long;
        //    50: dup_x2         
        //    51: dup_x2         
        //    52: pop            
        //    53: invokespecial   java/lang/Long.<init>:(J)V
        //    56: iconst_0       
        //    57: swap           
        //    58: aastore        
        //    59: invokevirtual   ac/vulcan/anticheat/Vulcan_sE.Vulcan_H:([Ljava/lang/Object;)[Ljava/lang/Throwable;
        //    62: astore          9
        //    64: aload           9
        //    66: arraylength    
        //    67: anewarray       Ljava/lang/String;
        //    70: astore          10
        //    72: astore          8
        //    74: iconst_0       
        //    75: istore          11
        //    77: iload           11
        //    79: aload           9
        //    81: arraylength    
        //    82: if_icmpge       236
        //    85: aload           10
        //    87: aload           8
        //    89: ifnonnull       244
        //    92: iload           11
        //    94: getstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_i:Ljava/lang/Class;
        //    97: aload           8
        //    99: ifnonnull       147
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   108: athrow         
        //   109: ifnonnull       150
        //   112: goto            119
        //   115: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   118: athrow         
        //   119: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   122: iconst_5       
        //   123: aaload         
        //   124: iconst_1       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x1         
        //   129: swap           
        //   130: iconst_0       
        //   131: swap           
        //   132: aastore        
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_sE.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/Class;
        //   136: dup            
        //   137: putstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_i:Ljava/lang/Class;
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   146: athrow         
        //   147: goto            153
        //   150: getstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_i:Ljava/lang/Class;
        //   153: aload           9
        //   155: iload           11
        //   157: aaload         
        //   158: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   161: ifeq            219
        //   164: aload           9
        //   166: iload           11
        //   168: aaload         
        //   169: checkcast       Lac/vulcan/anticheat/Vulcan_Q0;
        //   172: iconst_0       
        //   173: lload           6
        //   175: iconst_2       
        //   176: anewarray       Ljava/lang/Object;
        //   179: dup_x2         
        //   180: dup_x2         
        //   181: pop            
        //   182: new             Ljava/lang/Long;
        //   185: dup_x2         
        //   186: dup_x2         
        //   187: pop            
        //   188: invokespecial   java/lang/Long.<init>:(J)V
        //   191: iconst_1       
        //   192: swap           
        //   193: aastore        
        //   194: dup_x1         
        //   195: swap           
        //   196: new             Ljava/lang/Integer;
        //   199: dup_x1         
        //   200: swap           
        //   201: invokespecial   java/lang/Integer.<init>:(I)V
        //   204: iconst_0       
        //   205: swap           
        //   206: aastore        
        //   207: invokeinterface ac/vulcan/anticheat/Vulcan_Q0.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/String;
        //   212: goto            227
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   218: athrow         
        //   219: aload           9
        //   221: iload           11
        //   223: aaload         
        //   224: invokevirtual   java/lang/Throwable.getMessage:()Ljava/lang/String;
        //   227: aastore        
        //   228: iinc            11, 1
        //   231: aload           8
        //   233: ifnull          77
        //   236: lload_2        
        //   237: lconst_0       
        //   238: lcmp           
        //   239: iflt            85
        //   242: aload           10
        //   244: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  85     102    105    109    Ljava/lang/IllegalArgumentException;
        //  92     112    115    119    Ljava/lang/IllegalArgumentException;
        //  109    140    143    147    Ljava/lang/IllegalArgumentException;
        //  153    215    215    219    Ljava/lang/IllegalArgumentException;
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
    
    public Throwable Vulcan_M(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long value = Vulcan_sE.a ^ longValue ^ 0x2AD6CF95DB0CL;
        try {
            if (intValue == 0) {
                return this.Vulcan_s;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return this.Vulcan_H(new Object[] { new Long(value) })[intValue];
    }
    
    public int Vulcan_P(final Object[] array) {
        final long n = Vulcan_sE.a ^ (long)array[0] ^ 0x5356280AB0A0L;
        return Vulcan_eB.Vulcan_w(new Object[] { new Integer((short)(n >>> 48)), this.Vulcan_s, new Integer((short)(n << 16 >>> 48)), new Integer((int)(n << 32 >>> 32)) });
    }
    
    public Throwable[] Vulcan_H(final Object[] array) {
        return Vulcan_eB.Vulcan_b(new Object[] { this.Vulcan_s, new Long(Vulcan_sE.a ^ (long)array[0] ^ 0x6647D7F23C7CL) });
    }
    
    public int Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore_3       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_sE.a:J
        //    33: lload           4
        //    35: lxor           
        //    36: lstore          4
        //    38: lload           4
        //    40: dup2           
        //    41: ldc2_w          59863379285095
        //    44: lxor           
        //    45: lstore          6
        //    47: pop2           
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_QH.Vulcan_S:()[Ljava/lang/String;
        //    51: astore          8
        //    53: aload_2        
        //    54: ifnonnull       63
        //    57: iconst_m1      
        //    58: ireturn        
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    62: athrow         
        //    63: iload_3        
        //    64: ifge            102
        //    67: new             Ljava/lang/IndexOutOfBoundsException;
        //    70: dup            
        //    71: new             Ljava/lang/StringBuffer;
        //    74: dup            
        //    75: invokespecial   java/lang/StringBuffer.<init>:()V
        //    78: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //    81: bipush          8
        //    83: aaload         
        //    84: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    87: iload_3        
        //    88: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //    91: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //    94: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //    97: athrow         
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   101: athrow         
        //   102: aload_0        
        //   103: getfield        ac/vulcan/anticheat/Vulcan_sE.Vulcan_s:Ljava/lang/Throwable;
        //   106: lload           6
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
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_eB.Vulcan_b:([Ljava/lang/Object;)[Ljava/lang/Throwable;
        //   135: astore          9
        //   137: iload_3        
        //   138: aload           8
        //   140: lload           4
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            218
        //   147: ifnonnull       216
        //   150: aload           9
        //   152: arraylength    
        //   153: if_icmplt       213
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   162: athrow         
        //   163: new             Ljava/lang/IndexOutOfBoundsException;
        //   166: dup            
        //   167: new             Ljava/lang/StringBuffer;
        //   170: dup            
        //   171: invokespecial   java/lang/StringBuffer.<init>:()V
        //   174: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   177: bipush          7
        //   179: aaload         
        //   180: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   183: iload_3        
        //   184: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   187: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   190: bipush          11
        //   192: aaload         
        //   193: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   196: aload           9
        //   198: arraylength    
        //   199: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   202: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   205: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //   208: athrow         
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   212: athrow         
        //   213: getstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_z:Z
        //   216: aload           8
        //   218: ifnonnull       319
        //   221: ifeq            311
        //   224: goto            231
        //   227: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   230: athrow         
        //   231: iload_3        
        //   232: istore          10
        //   234: iload           10
        //   236: aload           9
        //   238: arraylength    
        //   239: if_icmpge       299
        //   242: aload_2        
        //   243: aload           9
        //   245: iload           10
        //   247: aaload         
        //   248: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   251: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //   254: aload           8
        //   256: lload           4
        //   258: lconst_0       
        //   259: lcmp           
        //   260: iflt            268
        //   263: ifnonnull       394
        //   266: aload           8
        //   268: ifnonnull       290
        //   271: goto            278
        //   274: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   277: athrow         
        //   278: ifeq            291
        //   281: goto            288
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   287: athrow         
        //   288: iload           10
        //   290: ireturn        
        //   291: iinc            10, 1
        //   294: aload           8
        //   296: ifnull          234
        //   299: aload           8
        //   301: lload           4
        //   303: lconst_0       
        //   304: lcmp           
        //   305: iflt            296
        //   308: ifnull          386
        //   311: iload_3        
        //   312: goto            319
        //   315: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   318: athrow         
        //   319: istore          10
        //   321: iload           10
        //   323: aload           9
        //   325: arraylength    
        //   326: if_icmpge       386
        //   329: aload_2        
        //   330: aload           9
        //   332: iload           10
        //   334: aaload         
        //   335: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   338: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   341: aload           8
        //   343: lload           4
        //   345: lconst_0       
        //   346: lcmp           
        //   347: ifle            355
        //   350: ifnonnull       394
        //   353: aload           8
        //   355: ifnonnull       377
        //   358: goto            365
        //   361: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   364: athrow         
        //   365: ifeq            378
        //   368: goto            375
        //   371: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   374: athrow         
        //   375: iload           10
        //   377: ireturn        
        //   378: iinc            10, 1
        //   381: aload           8
        //   383: ifnull          321
        //   386: lload           4
        //   388: lconst_0       
        //   389: lcmp           
        //   390: iflt            329
        //   393: iconst_m1      
        //   394: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  53     59     59     63     Ljava/lang/IllegalArgumentException;
        //  63     98     98     102    Ljava/lang/IllegalArgumentException;
        //  137    156    159    163    Ljava/lang/IllegalArgumentException;
        //  150    209    209    213    Ljava/lang/IllegalArgumentException;
        //  216    224    227    231    Ljava/lang/IllegalArgumentException;
        //  242    271    274    278    Ljava/lang/IllegalArgumentException;
        //  266    281    284    288    Ljava/lang/IllegalArgumentException;
        //  299    312    315    319    Ljava/lang/IllegalArgumentException;
        //  329    358    361    365    Ljava/lang/IllegalArgumentException;
        //  353    368    371    375    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0268:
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
    
    public void Vulcan_U(final Object[] array) {
        this.Vulcan_I(new Object[] { new Long(Vulcan_sE.a ^ (long)array[0] ^ 0x11E50A600F07L), System.err });
    }
    
    public void Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final PrintStream out = (PrintStream)array[1];
        final long value = Vulcan_sE.a ^ longValue ^ 0x1E2BAAB7D922L;
        synchronized (out) {
            final PrintWriter printWriter = new PrintWriter(out, false);
            this.Vulcan_S(new Object[] { printWriter, new Long(value) });
            printWriter.flush();
        }
    }
    
    public void Vulcan_S(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/PrintWriter;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_sE.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          47782347799847
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          126349967997135
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          117686308759567
        //    45: lxor           
        //    46: lstore          9
        //    48: dup2           
        //    49: ldc2_w          132743047401173
        //    52: lxor           
        //    53: lstore          11
        //    55: pop2           
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_QH.Vulcan_S:()[Ljava/lang/String;
        //    59: aload_0        
        //    60: getfield        ac/vulcan/anticheat/Vulcan_sE.Vulcan_s:Ljava/lang/Throwable;
        //    63: astore          14
        //    65: astore          13
        //    67: lload           5
        //    69: iconst_1       
        //    70: anewarray       Ljava/lang/Object;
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
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_eB.Vulcan_X:([Ljava/lang/Object;)Z
        //    91: aload           13
        //    93: ifnonnull       130
        //    96: ifeq            181
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   105: athrow         
        //   106: aload           14
        //   108: aload           13
        //   110: ifnonnull       175
        //   113: goto            120
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   119: athrow         
        //   120: instanceof      Lac/vulcan/anticheat/Vulcan_Q0;
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   129: athrow         
        //   130: ifeq            166
        //   133: aload           14
        //   135: checkcast       Lac/vulcan/anticheat/Vulcan_Q0;
        //   138: aload           4
        //   140: iconst_1       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokeinterface ac/vulcan/anticheat/Vulcan_Q0.Vulcan_H:([Ljava/lang/Object;)V
        //   154: aload           13
        //   156: ifnull          180
        //   159: goto            166
        //   162: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   165: athrow         
        //   166: aload           14
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   174: athrow         
        //   175: aload           4
        //   177: invokevirtual   java/lang/Throwable.printStackTrace:(Ljava/io/PrintWriter;)V
        //   180: return         
        //   181: new             Ljava/util/ArrayList;
        //   184: dup            
        //   185: invokespecial   java/util/ArrayList.<init>:()V
        //   188: astore          15
        //   190: aload           14
        //   192: ifnull          277
        //   195: aload_0        
        //   196: aload           14
        //   198: lload           7
        //   200: iconst_2       
        //   201: anewarray       Ljava/lang/Object;
        //   204: dup_x2         
        //   205: dup_x2         
        //   206: pop            
        //   207: new             Ljava/lang/Long;
        //   210: dup_x2         
        //   211: dup_x2         
        //   212: pop            
        //   213: invokespecial   java/lang/Long.<init>:(J)V
        //   216: iconst_1       
        //   217: swap           
        //   218: aastore        
        //   219: dup_x1         
        //   220: swap           
        //   221: iconst_0       
        //   222: swap           
        //   223: aastore        
        //   224: invokevirtual   ac/vulcan/anticheat/Vulcan_sE.Vulcan_p:([Ljava/lang/Object;)[Ljava/lang/String;
        //   227: astore          16
        //   229: aload           15
        //   231: aload           16
        //   233: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   238: pop            
        //   239: lload           11
        //   241: aload           14
        //   243: iconst_2       
        //   244: anewarray       Ljava/lang/Object;
        //   247: dup_x1         
        //   248: swap           
        //   249: iconst_1       
        //   250: swap           
        //   251: aastore        
        //   252: dup_x2         
        //   253: dup_x2         
        //   254: pop            
        //   255: new             Ljava/lang/Long;
        //   258: dup_x2         
        //   259: dup_x2         
        //   260: pop            
        //   261: invokespecial   java/lang/Long.<init>:(J)V
        //   264: iconst_0       
        //   265: swap           
        //   266: aastore        
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_eB.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/Throwable;
        //   270: astore          14
        //   272: aload           13
        //   274: ifnull          190
        //   277: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   280: astore          23
        //   282: aload           23
        //   284: lload_2        
        //   285: lconst_0       
        //   286: lcmp           
        //   287: ifle            227
        //   290: iconst_3       
        //   291: aaload         
        //   292: astore          16
        //   294: getstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_Y:Z
        //   297: lload_2        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: iflt            334
        //   303: aload           13
        //   305: ifnonnull       334
        //   308: ifne            331
        //   311: goto            318
        //   314: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   317: athrow         
        //   318: getstatic       ac/vulcan/anticheat/Vulcan_sE.b:[Ljava/lang/String;
        //   321: bipush          10
        //   323: aaload         
        //   324: astore          16
        //   326: aload           15
        //   328: invokestatic    java/util/Collections.reverse:(Ljava/util/List;)V
        //   331: getstatic       ac/vulcan/anticheat/Vulcan_sE.Vulcan_U:Z
        //   334: ifeq            376
        //   337: aload_0        
        //   338: aload           15
        //   340: lload           9
        //   342: iconst_2       
        //   343: anewarray       Ljava/lang/Object;
        //   346: dup_x2         
        //   347: dup_x2         
        //   348: pop            
        //   349: new             Ljava/lang/Long;
        //   352: dup_x2         
        //   353: dup_x2         
        //   354: pop            
        //   355: invokespecial   java/lang/Long.<init>:(J)V
        //   358: iconst_1       
        //   359: swap           
        //   360: aastore        
        //   361: dup_x1         
        //   362: swap           
        //   363: iconst_0       
        //   364: swap           
        //   365: aastore        
        //   366: invokevirtual   ac/vulcan/anticheat/Vulcan_sE.Vulcan_Q:([Ljava/lang/Object;)V
        //   369: goto            376
        //   372: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   375: athrow         
        //   376: aload           4
        //   378: dup            
        //   379: astore          17
        //   381: monitorenter   
        //   382: aload           15
        //   384: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   389: astore          18
        //   391: aload           18
        //   393: invokeinterface java/util/Iterator.hasNext:()Z
        //   398: ifeq            519
        //   401: aload           18
        //   403: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   408: checkcast       [Ljava/lang/String;
        //   411: checkcast       [Ljava/lang/String;
        //   414: astore          19
        //   416: iconst_0       
        //   417: istore          20
        //   419: aload           13
        //   421: lload_2        
        //   422: lconst_0       
        //   423: lcmp           
        //   424: iflt            432
        //   427: ifnonnull       528
        //   430: aload           19
        //   432: arraylength    
        //   433: istore          21
        //   435: iload           20
        //   437: iload           21
        //   439: if_icmpge       484
        //   442: aload           4
        //   444: aload           19
        //   446: iload           20
        //   448: aaload         
        //   449: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   452: iinc            20, 1
        //   455: aload           13
        //   457: lload_2        
        //   458: lconst_0       
        //   459: lcmp           
        //   460: iflt            516
        //   463: ifnonnull       514
        //   466: aload           13
        //   468: ifnull          435
        //   471: lload_2        
        //   472: lconst_0       
        //   473: lcmp           
        //   474: ifle            455
        //   477: goto            484
        //   480: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   483: athrow         
        //   484: lload_2        
        //   485: lconst_0       
        //   486: lcmp           
        //   487: ifle            507
        //   490: aload           18
        //   492: invokeinterface java/util/Iterator.hasNext:()Z
        //   497: ifeq            514
        //   500: aload           4
        //   502: aload           16
        //   504: invokevirtual   java/io/PrintWriter.print:(Ljava/lang/String;)V
        //   507: goto            514
        //   510: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   513: athrow         
        //   514: aload           13
        //   516: ifnull          391
        //   519: aload           17
        //   521: monitorexit    
        //   522: lload_2        
        //   523: lconst_0       
        //   524: lcmp           
        //   525: iflt            528
        //   528: goto            539
        //   531: astore          22
        //   533: aload           17
        //   535: monitorexit    
        //   536: aload           22
        //   538: athrow         
        //   539: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  484    507    510    514    Ljava/lang/IllegalArgumentException;
        //  442    471    480    484    Ljava/lang/IllegalArgumentException;
        //  334    369    372    376    Ljava/lang/IllegalArgumentException;
        //  294    311    314    318    Ljava/lang/IllegalArgumentException;
        //  133    168    171    175    Ljava/lang/IllegalArgumentException;
        //  130    159    162    166    Ljava/lang/IllegalArgumentException;
        //  106    123    126    130    Ljava/lang/IllegalArgumentException;
        //  96     113    116    120    Ljava/lang/IllegalArgumentException;
        //  67     99     102    106    Ljava/lang/IllegalArgumentException;
        //  382    528    531    539    Any
        //  531    536    531    539    Any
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
    
    protected String[] Vulcan_p(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Throwable;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_sE.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          117062008497778
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    ac/vulcan/anticheat/Vulcan_QH.Vulcan_S:()[Ljava/lang/String;
        //    38: new             Ljava/io/StringWriter;
        //    41: dup            
        //    42: invokespecial   java/io/StringWriter.<init>:()V
        //    45: astore          8
        //    47: astore          7
        //    49: new             Ljava/io/PrintWriter;
        //    52: dup            
        //    53: aload           8
        //    55: iconst_1       
        //    56: invokespecial   java/io/PrintWriter.<init>:(Ljava/io/Writer;Z)V
        //    59: astore          9
        //    61: aload           4
        //    63: aload           7
        //    65: ifnonnull       129
        //    68: instanceof      Lac/vulcan/anticheat/Vulcan_Q0;
        //    71: ifeq            120
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    80: athrow         
        //    81: aload           4
        //    83: checkcast       Lac/vulcan/anticheat/Vulcan_Q0;
        //    86: aload           9
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokeinterface ac/vulcan/anticheat/Vulcan_Q0.Vulcan_H:([Ljava/lang/Object;)V
        //   102: aload           7
        //   104: lload_2        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: iflt            173
        //   110: ifnull          134
        //   113: goto            120
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   119: athrow         
        //   120: aload           4
        //   122: goto            129
        //   125: invokestatic    ac/vulcan/anticheat/Vulcan_sE.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   128: athrow         
        //   129: aload           9
        //   131: invokevirtual   java/lang/Throwable.printStackTrace:(Ljava/io/PrintWriter;)V
        //   134: aload           8
        //   136: invokevirtual   java/io/StringWriter.getBuffer:()Ljava/lang/StringBuffer;
        //   139: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   142: lload           5
        //   144: dup2_x1        
        //   145: pop2           
        //   146: iconst_2       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_1       
        //   153: swap           
        //   154: aastore        
        //   155: dup_x2         
        //   156: dup_x2         
        //   157: pop            
        //   158: new             Ljava/lang/Long;
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: invokespecial   java/lang/Long.<init>:(J)V
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_eB.Vulcan_D:([Ljava/lang/Object;)[Ljava/lang/String;
        //   173: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  61     74     77     81     Ljava/lang/IllegalArgumentException;
        //  68     113    116    120    Ljava/lang/IllegalArgumentException;
        //  81     122    125    129    Ljava/lang/IllegalArgumentException;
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
    
    protected void Vulcan_Q(final Object[] array) {
        final List list = (List)array[0];
        final long n = Vulcan_sE.a ^ (long)array[1];
        final long value = n ^ 0x1A2D5D41F56BL;
        final int size = list.size();
        final String[] vulcan_S = Vulcan_QH.Vulcan_S();
        int i = size - 1;
        final String[] array2 = vulcan_S;
        while (i > 0) {
            final String[] a = list.get(i);
            final String[] a2 = list.get(i - 1);
            final ArrayList list2 = new ArrayList(Arrays.asList(a));
            Vulcan_eB.Vulcan_e(new Object[] { list2, new Long(value), new ArrayList(Arrays.asList(a2)) });
            final int j = a.length - list2.size();
            String[] array3 = null;
            Label_0270: {
                Label_0194: {
                    try {
                        array3 = array2;
                        if (n < 0L) {
                            break Label_0270;
                        }
                        if (array3 != null) {
                            break Label_0270;
                        }
                        final int n2 = j;
                        if (n2 > 0) {
                            break Label_0194;
                        }
                        break Label_0194;
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n2 = j;
                        if (n2 > 0) {
                            list2.add((Object)(Vulcan_sE.b[9] + j + Vulcan_sE.b[2]));
                            list.set(i, list2.toArray((Object[])new String[list2.size()]));
                        }
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                --i;
            }
            if (array3 != null) {
                break;
            }
        }
    }
    
    static /* synthetic */ Class Vulcan_s(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            throw new NoClassDefFoundError(ex.getMessage());
        }
    }
    
    static {
        a = Vulcan_a.a(-3466374894121740808L, 7170208827945944245L, null).a(206492212568570L);
        final String[] b2 = new String[12];
        int n = 0;
        final String s;
        final int length = (s = "\u0016\u0005\u001d6x\u000fL\u0016\b\u001d!c\u0017F\u0014\u000eV!yMy\u0002\nP!c<~G\u0002MF\u0005W\u000b\\2h\u000b4\u0007F3h\u0007\u000f\u0015\u001f\t`p#\u000eV`C\u0006\\\u0003\u0007Q,hCF\u001a\u0016_%`\u0006A\u0003\u0007G)b\r\u000f\u0007\u0007@3h\u0007\u000f\u0003\t\u00134e\u0006\u000f9\u0003@4l\u0001C\u0012\"V,h\u0004N\u0003\u0003\u001b\u000eh\u0010[\u0016\u0004_%$CL\u0018\b@4\u007f\u0016L\u0003\tA``\u0016\\\u0003FV8y\u0006A\u0013FY!{\u0002\u0001\u001b\u0007]'#7G\u0005\tD!o\u000fJ\u001d\u0016\u0005\u001d6x\u000fL\u0016\b\u001d!c\u0017F\u0014\u000eV!yMy\u0002\nP!c<~Gp#\u000eV`C\u0006\\\u0003\u0007Q,hCF\u001a\u0016_%`\u0006A\u0003\u0007G)b\r\u000f\u0007\u0007@3h\u0007\u000f\u0003\t\u00134e\u0006\u000f9\u0003@4l\u0001C\u0012\"V,h\u0004N\u0003\u0003\u001b\u000eh\u0010[\u0016\u0004_%$CL\u0018\b@4\u007f\u0016L\u0003\tA``\u0016\\\u0003FV8y\u0006A\u0013FY!{\u0002\u0001\u001b\u0007]'#7G\u0005\tD!o\u000fJ##\u000eV`~\u0017N\u0005\u0012\u0013)c\u0007J\u000fFD!~C@\u0002\u0012\u0013/kCM\u0018\u0013]$~Y\u000f##\u000eV`~\u0017N\u0005\u0012\u0013)c\u0007J\u000fFD!~C@\u0002\u0012\u0013/kCM\u0018\u0013]$~Y\u000f\u0005~H\u001dn-").length();
        int char1 = 29;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 112);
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
                            case 0 -> 7;
                            case 1 -> 22;
                            case 2 -> 67;
                            case 3 -> 48;
                            case 4 -> 125;
                            case 5 -> 19;
                            default -> 95;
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
        final int length3 = (s3 = "0\u0016R=j\u0019M\fSG&\"V\u0004BM\u001bu").length();
        int char2 = 13;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 101);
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
                            case 0 -> 7;
                            case 1 -> 22;
                            case 2 -> 67;
                            case 3 -> 48;
                            case 4 -> 125;
                            case 5 -> 19;
                            default -> 95;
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
        Vulcan_N = Vulcan_sE.b[6];
        Vulcan_sE.Vulcan_Y = true;
        Vulcan_sE.Vulcan_U = true;
        Vulcan_sE.Vulcan_z = true;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
