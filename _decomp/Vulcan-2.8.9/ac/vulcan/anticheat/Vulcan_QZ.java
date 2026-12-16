// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.WeakHashMap;
import java.util.Map;
import java.io.Serializable;

public abstract class Vulcan_Qz implements Serializable
{
    public static final Vulcan_Qz Vulcan_T;
    public static final Vulcan_Qz Vulcan_F;
    public static final Vulcan_Qz Vulcan_w;
    public static final Vulcan_Qz Vulcan_J;
    public static final Vulcan_Qz Vulcan_S;
    private static final ThreadLocal Vulcan_G;
    private boolean Vulcan_B;
    private boolean Vulcan_C;
    private boolean Vulcan_A;
    private boolean Vulcan_u;
    private String Vulcan_Z;
    private String Vulcan_r;
    private String Vulcan_p;
    private boolean Vulcan_M;
    private boolean Vulcan_X;
    private String Vulcan_v;
    private String Vulcan_o;
    private String Vulcan_O;
    private boolean Vulcan_f;
    private String Vulcan_L;
    private boolean Vulcan_h;
    private String Vulcan_b;
    private String Vulcan_U;
    private String Vulcan_Q;
    private String Vulcan_z;
    private String Vulcan_g;
    private static final long a;
    private static final String[] c;
    
    static Map Vulcan_N(final Object[] array) {
        return Vulcan_Qz.Vulcan_G.get();
    }
    
    static boolean Vulcan_O(final Object[] array) {
        final Object o = array[0];
        final long n = Vulcan_Qz.a ^ (long)array[1];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        final Map vulcan_N = Vulcan_N(new Object[0]);
        final int n2 = vulcan_j;
        boolean containsKey = false;
        Label_0083: {
            Label_0058: {
                Map map;
                try {
                    map = vulcan_N;
                    if (n2 != 0) {
                        break Label_0058;
                    }
                    if (map == null) {
                        break Label_0083;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    containsKey = map.containsKey(o);
                    if (n2 != 0) {
                        return containsKey;
                    }
                    if (!containsKey) {
                        break Label_0083;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return containsKey;
        }
        return containsKey;
    }
    
    static void Vulcan_Rb(final Object[] array) {
        final Object o = array[0];
        final long n = Vulcan_Qz.a ^ (long)array[1];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        if (o != null) {
            Map vulcan_N = Vulcan_N(new Object[0]);
            Label_0077: {
                try {
                    final Map map = vulcan_N;
                    if (vulcan_j != 0) {
                        return;
                    }
                    if (map != null) {
                        break Label_0077;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                vulcan_N = new WeakHashMap();
                Vulcan_Qz.Vulcan_G.set(vulcan_N);
            }
            vulcan_N.put(o, null);
        }
    }
    
    static void Vulcan_RP(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = Vulcan_Qz.a ^ longValue;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        if (o != null) {
            final Map vulcan_N = Vulcan_N(new Object[0]);
            Label_0084: {
                Map map2 = null;
                Label_0066: {
                    Map map;
                    try {
                        map = (map2 = vulcan_N);
                        if (n < 0L || vulcan_j != 0) {
                            break Label_0084;
                        }
                        if (map != null) {
                            break Label_0066;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (map == null) {
                            return;
                        }
                        vulcan_N.remove(o);
                        map2 = vulcan_N;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (map2.isEmpty()) {
                        Vulcan_Qz.Vulcan_G.set(null);
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
        }
    }
    
    protected Vulcan_Qz() {
        this.Vulcan_B = true;
        this.Vulcan_C = true;
        this.Vulcan_A = false;
        this.Vulcan_u = true;
        this.Vulcan_Z = "[";
        this.Vulcan_r = "]";
        this.Vulcan_p = "=";
        this.Vulcan_M = false;
        this.Vulcan_X = false;
        this.Vulcan_v = ",";
        this.Vulcan_o = "{";
        this.Vulcan_O = ",";
        this.Vulcan_f = true;
        this.Vulcan_L = "}";
        this.Vulcan_h = true;
        final String[] c = Vulcan_Qz.c;
        this.Vulcan_b = c[0];
        this.Vulcan_U = c[1];
        this.Vulcan_Q = ">";
        this.Vulcan_z = "<";
        this.Vulcan_g = ">";
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_T(new Object[] { array[1], array[2], new Long(Vulcan_Qz.a ^ (long)array[0] ^ 0x3524FEBADA3FL) });
    }
    
    public void Vulcan_T(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_Qz.a ^ (long)array[2];
        final long value = n ^ 0x567CD60D8ECDL;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        String s2 = null;
        Label_0064: {
            try {
                s2 = s;
                if (vulcan_p == 0) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
        }
        final int beginIndex = s2.indexOf(this.Vulcan_Z) + this.Vulcan_Z.length();
        final int lastIndex = s.lastIndexOf(this.Vulcan_r);
        int n4 = 0;
        Label_0142: {
            Label_0125: {
                int n3 = 0;
                int n5 = 0;
                Label_0116: {
                    int n2;
                    try {
                        n2 = (n3 = (n4 = beginIndex));
                        n5 = vulcan_p;
                        if (n <= 0L) {
                            break Label_0125;
                        }
                        if (n5 == 0) {
                            break Label_0125;
                        }
                        final int n6 = lastIndex;
                        if (n2 != n6) {
                            break Label_0116;
                        }
                        return;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    try {
                        final int n6 = lastIndex;
                        if (n2 == n6) {
                            return;
                        }
                        n4 = (n3 = beginIndex);
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n5 == 0) {
                        break Label_0142;
                    }
                    if (n3 < 0) {
                        return;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            n4 = lastIndex;
        }
        if (n4 >= 0) {
            final String substring = s.substring(beginIndex, lastIndex);
            Vulcan_Qz vulcan_Qz = null;
            Label_0222: {
                Label_0174: {
                    try {
                        vulcan_Qz = this;
                        if (vulcan_p == 0) {
                            break Label_0222;
                        }
                        final boolean b = this.Vulcan_M;
                        if (b) {
                            break Label_0174;
                        }
                        break Label_0174;
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                    try {
                        final boolean b = this.Vulcan_M;
                        if (b) {
                            this.Vulcan_mD(new Object[] { new Long(value), sb });
                        }
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                sb.append(substring);
                vulcan_Qz = this;
            }
            vulcan_Qz.Vulcan_E(new Object[] { sb });
        }
    }
    
    public void Vulcan_e(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final Object o = array[2];
        final long n = Vulcan_Qz.a ^ longValue;
        final long value = n ^ 0x765959EB38BL;
        final long value2 = n ^ 0x4AC3B27DE1CDL;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Vulcan_Qz vulcan_Qz = null;
        Label_0187: {
            Label_0168: {
                Label_0071: {
                    try {
                        if (vulcan_p == 0) {
                            break Label_0168;
                        }
                        final Object o2 = o;
                        if (o2 != null) {
                            break Label_0071;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final Object o2 = o;
                        if (o2 == null) {
                            return;
                        }
                        this.Vulcan_xk(new Object[] { new Long(value), sb, o });
                        this.Vulcan_xe(new Object[] { sb, new Long(value2), o });
                        this.Vulcan_mv(new Object[] { sb });
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    vulcan_Qz = this;
                    if (vulcan_p == 0) {
                        break Label_0187;
                    }
                    final boolean b = this.Vulcan_M;
                    if (b) {
                        break Label_0187;
                    }
                    return;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final boolean b = this.Vulcan_M;
                if (!b) {
                    return;
                }
                vulcan_Qz = this;
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        vulcan_Qz.Vulcan_E(new Object[] { sb });
    }
    
    public void Vulcan_x(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final Object o = array[2];
        final long n = Vulcan_Qz.a ^ longValue;
        final long value = n ^ 0x699CBD5BC87L;
        final long value2 = n ^ 0x3D7B56DEFBF1L;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Object o2 = null;
        Label_0127: {
            Label_0073: {
                try {
                    o2 = this;
                    if (vulcan_j != 0) {
                        break Label_0127;
                    }
                    final boolean b = this.Vulcan_X;
                    if (!b) {
                        break Label_0073;
                    }
                    break Label_0073;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = this.Vulcan_X;
                    if (!b) {
                        this.Vulcan_mD(new Object[] { new Long(value), sb });
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            this.Vulcan_C(new Object[] { sb });
            o2 = o;
        }
        Vulcan_RP(new Object[] { new Long(value2), o2 });
    }
    
    protected void Vulcan_mD(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/StringBuffer;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    28: aload_2        
        //    29: invokevirtual   java/lang/StringBuffer.length:()I
        //    32: istore          6
        //    34: istore          5
        //    36: aload_0        
        //    37: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_v:Ljava/lang/String;
        //    40: invokevirtual   java/lang/String.length:()I
        //    43: istore          7
        //    45: iload           6
        //    47: iload           5
        //    49: ifne            64
        //    52: ifle            257
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iload           7
        //    64: iload           5
        //    66: lload_3        
        //    67: lconst_0       
        //    68: lcmp           
        //    69: iflt            89
        //    72: ifne            87
        //    75: ifle            257
        //    78: goto            85
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: iload           6
        //    87: iload           5
        //    89: lload_3        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: iflt            100
        //    95: ifne            118
        //    98: iload           7
        //   100: if_icmplt       257
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_1       
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: istore          8
        //   120: iconst_0       
        //   121: istore          9
        //   123: iload           9
        //   125: iload           7
        //   127: if_icmpge       236
        //   130: aload_2        
        //   131: iload           6
        //   133: iconst_1       
        //   134: isub           
        //   135: iload           9
        //   137: isub           
        //   138: invokevirtual   java/lang/StringBuffer.charAt:(I)C
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            238
        //   147: iload           5
        //   149: ifne            238
        //   152: iload           5
        //   154: ifne            202
        //   157: goto            164
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: lload_3        
        //   165: lconst_0       
        //   166: lcmp           
        //   167: iflt            220
        //   170: aload_0        
        //   171: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_v:Ljava/lang/String;
        //   174: iload           7
        //   176: iconst_1       
        //   177: isub           
        //   178: iload           9
        //   180: isub           
        //   181: invokevirtual   java/lang/String.charAt:(I)C
        //   184: if_icmpeq       215
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: iconst_0       
        //   195: goto            202
        //   198: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: istore          8
        //   204: iload           5
        //   206: lload_3        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            220
        //   212: ifeq            236
        //   215: iinc            9, 1
        //   218: iload           5
        //   220: ifeq            123
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            130
        //   229: goto            236
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: iload           8
        //   238: ifeq            257
        //   241: aload_2        
        //   242: iload           6
        //   244: iload           7
        //   246: isub           
        //   247: invokevirtual   java/lang/StringBuffer.setLength:(I)V
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  45     55     58     62     Ljava/lang/RuntimeException;
        //  64     78     81     85     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  98     111    114    118    Ljava/lang/RuntimeException;
        //  130    157    160    164    Ljava/lang/RuntimeException;
        //  152    187    190    194    Ljava/lang/RuntimeException;
        //  164    195    198    202    Ljava/lang/RuntimeException;
        //  204    223    232    236    Ljava/lang/RuntimeException;
        //  238    250    253    257    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_J(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          6
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Object;
        //    33: astore          7
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore_2       
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           4
        //    48: lxor           
        //    49: lstore          4
        //    51: lload           4
        //    53: dup2           
        //    54: ldc2_w          55614520552993
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          47704727501132
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          26840461980364
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    78: istore          17
        //    80: aload_0        
        //    81: aload_3        
        //    82: aload           6
        //    84: iload           17
        //    86: ifne            188
        //    89: lload           10
        //    91: dup2_x2        
        //    92: pop2           
        //    93: iconst_3       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x1         
        //    98: swap           
        //    99: iconst_2       
        //   100: swap           
        //   101: aastore        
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
        //   122: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   125: aload           7
        //   127: ifnonnull       177
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload_0        
        //   138: aload_3        
        //   139: aload           6
        //   141: iconst_2       
        //   142: anewarray       Ljava/lang/Object;
        //   145: dup_x1         
        //   146: swap           
        //   147: iconst_1       
        //   148: swap           
        //   149: aastore        
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   158: lload           4
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            306
        //   165: iload           17
        //   167: ifeq            285
        //   170: goto            177
        //   173: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: aload_0        
        //   178: aload_3        
        //   179: aload           6
        //   181: goto            188
        //   184: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: aload           7
        //   190: aload_0        
        //   191: lload           8
        //   193: aload_2        
        //   194: iconst_2       
        //   195: anewarray       Ljava/lang/Object;
        //   198: dup_x1         
        //   199: swap           
        //   200: iconst_1       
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
        //   215: iconst_0       
        //   216: swap           
        //   217: aastore        
        //   218: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   221: istore          14
        //   223: astore          15
        //   225: astore          16
        //   227: lload           12
        //   229: aload           16
        //   231: aload           15
        //   233: iload           14
        //   235: iconst_5       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x1         
        //   240: swap           
        //   241: new             Ljava/lang/Boolean;
        //   244: dup_x1         
        //   245: swap           
        //   246: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   249: iconst_4       
        //   250: swap           
        //   251: aastore        
        //   252: dup_x1         
        //   253: swap           
        //   254: iconst_3       
        //   255: swap           
        //   256: aastore        
        //   257: dup_x1         
        //   258: swap           
        //   259: iconst_2       
        //   260: swap           
        //   261: aastore        
        //   262: dup_x2         
        //   263: dup_x2         
        //   264: pop            
        //   265: new             Ljava/lang/Long;
        //   268: dup_x2         
        //   269: dup_x2         
        //   270: pop            
        //   271: invokespecial   java/lang/Long.<init>:(J)V
        //   274: iconst_1       
        //   275: swap           
        //   276: aastore        
        //   277: dup_x1         
        //   278: swap           
        //   279: iconst_0       
        //   280: swap           
        //   281: aastore        
        //   282: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_W:([Ljava/lang/Object;)V
        //   285: aload_0        
        //   286: aload_3        
        //   287: aload           6
        //   289: iconst_2       
        //   290: anewarray       Ljava/lang/Object;
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_1       
        //   296: swap           
        //   297: aastore        
        //   298: dup_x1         
        //   299: swap           
        //   300: iconst_0       
        //   301: swap           
        //   302: aastore        
        //   303: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   306: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     130    133    137    Ljava/lang/RuntimeException;
        //  89     170    173    177    Ljava/lang/RuntimeException;
        //  137    181    184    188    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_W(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          6
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Object;
        //    33: astore          4
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    44: istore_3       
        //    45: pop            
        //    46: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    49: lload           6
        //    51: lxor           
        //    52: lstore          6
        //    54: lload           6
        //    56: dup2           
        //    57: ldc2_w          66527510195563
        //    60: lxor           
        //    61: lstore          8
        //    63: dup2           
        //    64: ldc2_w          70287908063331
        //    67: lxor           
        //    68: lstore          10
        //    70: dup2           
        //    71: ldc2_w          18794071211529
        //    74: lxor           
        //    75: lstore          12
        //    77: dup2           
        //    78: ldc2_w          20345613623719
        //    81: lxor           
        //    82: lstore          14
        //    84: dup2           
        //    85: ldc2_w          42596348771686
        //    88: lxor           
        //    89: lstore          16
        //    91: dup2           
        //    92: ldc2_w          100294801800263
        //    95: lxor           
        //    96: lstore          18
        //    98: dup2           
        //    99: ldc2_w          84475908008025
        //   102: lxor           
        //   103: lstore          20
        //   105: dup2           
        //   106: ldc2_w          115505485192175
        //   109: lxor           
        //   110: dup2           
        //   111: bipush          16
        //   113: lushr          
        //   114: lstore          22
        //   116: dup2           
        //   117: bipush          48
        //   119: lshl           
        //   120: bipush          48
        //   122: lushr          
        //   123: l2i            
        //   124: istore          24
        //   126: pop2           
        //   127: dup2           
        //   128: ldc2_w          126273229774627
        //   131: lxor           
        //   132: lstore          25
        //   134: dup2           
        //   135: ldc2_w          37805502793918
        //   138: lxor           
        //   139: lstore          27
        //   141: dup2           
        //   142: ldc2_w          16499489430991
        //   145: lxor           
        //   146: lstore          29
        //   148: dup2           
        //   149: ldc2_w          102505613690149
        //   152: lxor           
        //   153: lstore          31
        //   155: dup2           
        //   156: ldc2_w          39108272274193
        //   159: lxor           
        //   160: lstore          33
        //   162: dup2           
        //   163: ldc2_w          93442927631226
        //   166: lxor           
        //   167: lstore          35
        //   169: pop2           
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //   173: istore          37
        //   175: aload           4
        //   177: lload           20
        //   179: iconst_2       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: new             Ljava/lang/Long;
        //   189: dup_x2         
        //   190: dup_x2         
        //   191: pop            
        //   192: invokespecial   java/lang/Long.<init>:(J)V
        //   195: iconst_1       
        //   196: swap           
        //   197: aastore        
        //   198: dup_x1         
        //   199: swap           
        //   200: iconst_0       
        //   201: swap           
        //   202: aastore        
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:([Ljava/lang/Object;)Z
        //   206: iload           37
        //   208: ifeq            395
        //   211: ifeq            359
        //   214: goto            221
        //   217: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: aload           4
        //   223: instanceof      Ljava/lang/Number;
        //   226: iload           37
        //   228: ifeq            395
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: ifne            359
        //   241: goto            248
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload           4
        //   250: instanceof      Ljava/lang/Boolean;
        //   253: iload           37
        //   255: ifeq            395
        //   258: goto            265
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: ifne            359
        //   268: goto            275
        //   271: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   274: athrow         
        //   275: aload           4
        //   277: instanceof      Ljava/lang/Character;
        //   280: iload           37
        //   282: lload           6
        //   284: lconst_0       
        //   285: lcmp           
        //   286: ifle            397
        //   289: ifeq            395
        //   292: goto            299
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: ifne            359
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: aload_0        
        //   310: aload_2        
        //   311: aload           5
        //   313: aload           4
        //   315: lload           14
        //   317: iconst_4       
        //   318: anewarray       Ljava/lang/Object;
        //   321: dup_x2         
        //   322: dup_x2         
        //   323: pop            
        //   324: new             Ljava/lang/Long;
        //   327: dup_x2         
        //   328: dup_x2         
        //   329: pop            
        //   330: invokespecial   java/lang/Long.<init>:(J)V
        //   333: iconst_3       
        //   334: swap           
        //   335: aastore        
        //   336: dup_x1         
        //   337: swap           
        //   338: iconst_2       
        //   339: swap           
        //   340: aastore        
        //   341: dup_x1         
        //   342: swap           
        //   343: iconst_1       
        //   344: swap           
        //   345: aastore        
        //   346: dup_x1         
        //   347: swap           
        //   348: iconst_0       
        //   349: swap           
        //   350: aastore        
        //   351: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_m:([Ljava/lang/Object;)V
        //   354: return         
        //   355: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   358: athrow         
        //   359: aload           4
        //   361: lload           35
        //   363: iconst_2       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x2         
        //   368: dup_x2         
        //   369: pop            
        //   370: new             Ljava/lang/Long;
        //   373: dup_x2         
        //   374: dup_x2         
        //   375: pop            
        //   376: invokespecial   java/lang/Long.<init>:(J)V
        //   379: iconst_1       
        //   380: swap           
        //   381: aastore        
        //   382: dup_x1         
        //   383: swap           
        //   384: iconst_0       
        //   385: swap           
        //   386: aastore        
        //   387: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.Vulcan_Rb:([Ljava/lang/Object;)V
        //   390: aload           4
        //   392: instanceof      Ljava/util/Collection;
        //   395: iload           37
        //   397: lload           6
        //   399: lconst_0       
        //   400: lcmp           
        //   401: ifle            562
        //   404: ifeq            560
        //   407: ifeq            548
        //   410: goto            417
        //   413: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: iload_3        
        //   418: lload           6
        //   420: lconst_0       
        //   421: lcmp           
        //   422: iflt            538
        //   425: ifeq            485
        //   428: goto            435
        //   431: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   434: athrow         
        //   435: aload_0        
        //   436: aload_2        
        //   437: aload           5
        //   439: aload           4
        //   441: checkcast       Ljava/util/Collection;
        //   444: iconst_3       
        //   445: anewarray       Ljava/lang/Object;
        //   448: dup_x1         
        //   449: swap           
        //   450: iconst_2       
        //   451: swap           
        //   452: aastore        
        //   453: dup_x1         
        //   454: swap           
        //   455: iconst_1       
        //   456: swap           
        //   457: aastore        
        //   458: dup_x1         
        //   459: swap           
        //   460: iconst_0       
        //   461: swap           
        //   462: aastore        
        //   463: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_i:([Ljava/lang/Object;)V
        //   466: lload           6
        //   468: lconst_0       
        //   469: lcmp           
        //   470: iflt            2455
        //   473: iload           37
        //   475: ifne            2424
        //   478: goto            485
        //   481: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   484: athrow         
        //   485: aload_0        
        //   486: aload_2        
        //   487: aload           5
        //   489: aload           4
        //   491: checkcast       Ljava/util/Collection;
        //   494: invokeinterface java/util/Collection.size:()I
        //   499: iconst_3       
        //   500: anewarray       Ljava/lang/Object;
        //   503: dup_x1         
        //   504: swap           
        //   505: new             Ljava/lang/Integer;
        //   508: dup_x1         
        //   509: swap           
        //   510: invokespecial   java/lang/Integer.<init>:(I)V
        //   513: iconst_2       
        //   514: swap           
        //   515: aastore        
        //   516: dup_x1         
        //   517: swap           
        //   518: iconst_1       
        //   519: swap           
        //   520: aastore        
        //   521: dup_x1         
        //   522: swap           
        //   523: iconst_0       
        //   524: swap           
        //   525: aastore        
        //   526: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_uW:([Ljava/lang/Object;)V
        //   529: lload           6
        //   531: lconst_0       
        //   532: lcmp           
        //   533: ifle            2455
        //   536: iload           37
        //   538: ifne            2424
        //   541: goto            548
        //   544: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   547: athrow         
        //   548: aload           4
        //   550: instanceof      Ljava/util/Map;
        //   553: goto            560
        //   556: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   559: athrow         
        //   560: iload           37
        //   562: lload           6
        //   564: lconst_0       
        //   565: lcmp           
        //   566: iflt            727
        //   569: ifeq            725
        //   572: ifeq            713
        //   575: goto            582
        //   578: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   581: athrow         
        //   582: iload_3        
        //   583: lload           6
        //   585: lconst_0       
        //   586: lcmp           
        //   587: iflt            703
        //   590: ifeq            650
        //   593: goto            600
        //   596: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: aload_0        
        //   601: aload_2        
        //   602: aload           5
        //   604: aload           4
        //   606: checkcast       Ljava/util/Map;
        //   609: iconst_3       
        //   610: anewarray       Ljava/lang/Object;
        //   613: dup_x1         
        //   614: swap           
        //   615: iconst_2       
        //   616: swap           
        //   617: aastore        
        //   618: dup_x1         
        //   619: swap           
        //   620: iconst_1       
        //   621: swap           
        //   622: aastore        
        //   623: dup_x1         
        //   624: swap           
        //   625: iconst_0       
        //   626: swap           
        //   627: aastore        
        //   628: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_wj:([Ljava/lang/Object;)V
        //   631: lload           6
        //   633: lconst_0       
        //   634: lcmp           
        //   635: ifle            2455
        //   638: iload           37
        //   640: ifne            2424
        //   643: goto            650
        //   646: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   649: athrow         
        //   650: aload_0        
        //   651: aload_2        
        //   652: aload           5
        //   654: aload           4
        //   656: checkcast       Ljava/util/Map;
        //   659: invokeinterface java/util/Map.size:()I
        //   664: iconst_3       
        //   665: anewarray       Ljava/lang/Object;
        //   668: dup_x1         
        //   669: swap           
        //   670: new             Ljava/lang/Integer;
        //   673: dup_x1         
        //   674: swap           
        //   675: invokespecial   java/lang/Integer.<init>:(I)V
        //   678: iconst_2       
        //   679: swap           
        //   680: aastore        
        //   681: dup_x1         
        //   682: swap           
        //   683: iconst_1       
        //   684: swap           
        //   685: aastore        
        //   686: dup_x1         
        //   687: swap           
        //   688: iconst_0       
        //   689: swap           
        //   690: aastore        
        //   691: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_uW:([Ljava/lang/Object;)V
        //   694: lload           6
        //   696: lconst_0       
        //   697: lcmp           
        //   698: iflt            2455
        //   701: iload           37
        //   703: ifne            2424
        //   706: goto            713
        //   709: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   712: athrow         
        //   713: aload           4
        //   715: instanceof      [J
        //   718: goto            725
        //   721: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: iload           37
        //   727: lload           6
        //   729: lconst_0       
        //   730: lcmp           
        //   731: iflt            902
        //   734: ifeq            900
        //   737: ifeq            888
        //   740: goto            747
        //   743: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: iload_3        
        //   748: lload           6
        //   750: lconst_0       
        //   751: lcmp           
        //   752: iflt            878
        //   755: ifeq            835
        //   758: goto            765
        //   761: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   764: athrow         
        //   765: aload_0        
        //   766: lload           8
        //   768: aload_2        
        //   769: aload           5
        //   771: aload           4
        //   773: checkcast       [J
        //   776: checkcast       [J
        //   779: iconst_4       
        //   780: anewarray       Ljava/lang/Object;
        //   783: dup_x1         
        //   784: swap           
        //   785: iconst_3       
        //   786: swap           
        //   787: aastore        
        //   788: dup_x1         
        //   789: swap           
        //   790: iconst_2       
        //   791: swap           
        //   792: aastore        
        //   793: dup_x1         
        //   794: swap           
        //   795: iconst_1       
        //   796: swap           
        //   797: aastore        
        //   798: dup_x2         
        //   799: dup_x2         
        //   800: pop            
        //   801: new             Ljava/lang/Long;
        //   804: dup_x2         
        //   805: dup_x2         
        //   806: pop            
        //   807: invokespecial   java/lang/Long.<init>:(J)V
        //   810: iconst_0       
        //   811: swap           
        //   812: aastore        
        //   813: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_AE:([Ljava/lang/Object;)V
        //   816: lload           6
        //   818: lconst_0       
        //   819: lcmp           
        //   820: iflt            2455
        //   823: iload           37
        //   825: ifne            2424
        //   828: goto            835
        //   831: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   834: athrow         
        //   835: aload_0        
        //   836: aload_2        
        //   837: aload           5
        //   839: aload           4
        //   841: checkcast       [J
        //   844: checkcast       [J
        //   847: iconst_3       
        //   848: anewarray       Ljava/lang/Object;
        //   851: dup_x1         
        //   852: swap           
        //   853: iconst_2       
        //   854: swap           
        //   855: aastore        
        //   856: dup_x1         
        //   857: swap           
        //   858: iconst_1       
        //   859: swap           
        //   860: aastore        
        //   861: dup_x1         
        //   862: swap           
        //   863: iconst_0       
        //   864: swap           
        //   865: aastore        
        //   866: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_g:([Ljava/lang/Object;)V
        //   869: lload           6
        //   871: lconst_0       
        //   872: lcmp           
        //   873: iflt            2455
        //   876: iload           37
        //   878: ifne            2424
        //   881: goto            888
        //   884: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   887: athrow         
        //   888: aload           4
        //   890: instanceof      [I
        //   893: goto            900
        //   896: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   899: athrow         
        //   900: iload           37
        //   902: lload           6
        //   904: lconst_0       
        //   905: lcmp           
        //   906: iflt            1077
        //   909: ifeq            1075
        //   912: ifeq            1063
        //   915: goto            922
        //   918: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: iload_3        
        //   923: lload           6
        //   925: lconst_0       
        //   926: lcmp           
        //   927: ifle            1053
        //   930: ifeq            1010
        //   933: goto            940
        //   936: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   939: athrow         
        //   940: aload_0        
        //   941: lload           33
        //   943: aload_2        
        //   944: aload           5
        //   946: aload           4
        //   948: checkcast       [I
        //   951: checkcast       [I
        //   954: iconst_4       
        //   955: anewarray       Ljava/lang/Object;
        //   958: dup_x1         
        //   959: swap           
        //   960: iconst_3       
        //   961: swap           
        //   962: aastore        
        //   963: dup_x1         
        //   964: swap           
        //   965: iconst_2       
        //   966: swap           
        //   967: aastore        
        //   968: dup_x1         
        //   969: swap           
        //   970: iconst_1       
        //   971: swap           
        //   972: aastore        
        //   973: dup_x2         
        //   974: dup_x2         
        //   975: pop            
        //   976: new             Ljava/lang/Long;
        //   979: dup_x2         
        //   980: dup_x2         
        //   981: pop            
        //   982: invokespecial   java/lang/Long.<init>:(J)V
        //   985: iconst_0       
        //   986: swap           
        //   987: aastore        
        //   988: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_br:([Ljava/lang/Object;)V
        //   991: lload           6
        //   993: lconst_0       
        //   994: lcmp           
        //   995: iflt            2455
        //   998: iload           37
        //  1000: ifne            2424
        //  1003: goto            1010
        //  1006: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1009: athrow         
        //  1010: aload_0        
        //  1011: aload_2        
        //  1012: aload           5
        //  1014: aload           4
        //  1016: checkcast       [I
        //  1019: checkcast       [I
        //  1022: iconst_3       
        //  1023: anewarray       Ljava/lang/Object;
        //  1026: dup_x1         
        //  1027: swap           
        //  1028: iconst_2       
        //  1029: swap           
        //  1030: aastore        
        //  1031: dup_x1         
        //  1032: swap           
        //  1033: iconst_1       
        //  1034: swap           
        //  1035: aastore        
        //  1036: dup_x1         
        //  1037: swap           
        //  1038: iconst_0       
        //  1039: swap           
        //  1040: aastore        
        //  1041: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_bc:([Ljava/lang/Object;)V
        //  1044: lload           6
        //  1046: lconst_0       
        //  1047: lcmp           
        //  1048: ifle            2455
        //  1051: iload           37
        //  1053: ifne            2424
        //  1056: goto            1063
        //  1059: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1062: athrow         
        //  1063: aload           4
        //  1065: instanceof      [S
        //  1068: goto            1075
        //  1071: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1074: athrow         
        //  1075: iload           37
        //  1077: lload           6
        //  1079: lconst_0       
        //  1080: lcmp           
        //  1081: ifle            1252
        //  1084: ifeq            1250
        //  1087: ifeq            1238
        //  1090: goto            1097
        //  1093: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1096: athrow         
        //  1097: iload_3        
        //  1098: lload           6
        //  1100: lconst_0       
        //  1101: lcmp           
        //  1102: iflt            1228
        //  1105: ifeq            1185
        //  1108: goto            1115
        //  1111: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1114: athrow         
        //  1115: aload_0        
        //  1116: aload_2        
        //  1117: lload           10
        //  1119: aload           5
        //  1121: aload           4
        //  1123: checkcast       [S
        //  1126: checkcast       [S
        //  1129: iconst_4       
        //  1130: anewarray       Ljava/lang/Object;
        //  1133: dup_x1         
        //  1134: swap           
        //  1135: iconst_3       
        //  1136: swap           
        //  1137: aastore        
        //  1138: dup_x1         
        //  1139: swap           
        //  1140: iconst_2       
        //  1141: swap           
        //  1142: aastore        
        //  1143: dup_x2         
        //  1144: dup_x2         
        //  1145: pop            
        //  1146: new             Ljava/lang/Long;
        //  1149: dup_x2         
        //  1150: dup_x2         
        //  1151: pop            
        //  1152: invokespecial   java/lang/Long.<init>:(J)V
        //  1155: iconst_1       
        //  1156: swap           
        //  1157: aastore        
        //  1158: dup_x1         
        //  1159: swap           
        //  1160: iconst_0       
        //  1161: swap           
        //  1162: aastore        
        //  1163: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_PW:([Ljava/lang/Object;)V
        //  1166: lload           6
        //  1168: lconst_0       
        //  1169: lcmp           
        //  1170: iflt            2455
        //  1173: iload           37
        //  1175: ifne            2424
        //  1178: goto            1185
        //  1181: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1184: athrow         
        //  1185: aload_0        
        //  1186: aload_2        
        //  1187: aload           5
        //  1189: aload           4
        //  1191: checkcast       [S
        //  1194: checkcast       [S
        //  1197: iconst_3       
        //  1198: anewarray       Ljava/lang/Object;
        //  1201: dup_x1         
        //  1202: swap           
        //  1203: iconst_2       
        //  1204: swap           
        //  1205: aastore        
        //  1206: dup_x1         
        //  1207: swap           
        //  1208: iconst_1       
        //  1209: swap           
        //  1210: aastore        
        //  1211: dup_x1         
        //  1212: swap           
        //  1213: iconst_0       
        //  1214: swap           
        //  1215: aastore        
        //  1216: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_v:([Ljava/lang/Object;)V
        //  1219: lload           6
        //  1221: lconst_0       
        //  1222: lcmp           
        //  1223: iflt            2455
        //  1226: iload           37
        //  1228: ifne            2424
        //  1231: goto            1238
        //  1234: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1237: athrow         
        //  1238: aload           4
        //  1240: instanceof      [B
        //  1243: goto            1250
        //  1246: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1249: athrow         
        //  1250: iload           37
        //  1252: lload           6
        //  1254: lconst_0       
        //  1255: lcmp           
        //  1256: ifle            1427
        //  1259: ifeq            1425
        //  1262: ifeq            1413
        //  1265: goto            1272
        //  1268: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1271: athrow         
        //  1272: iload_3        
        //  1273: lload           6
        //  1275: lconst_0       
        //  1276: lcmp           
        //  1277: iflt            1403
        //  1280: ifeq            1360
        //  1283: goto            1290
        //  1286: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1289: athrow         
        //  1290: aload_0        
        //  1291: aload_2        
        //  1292: lload           31
        //  1294: aload           5
        //  1296: aload           4
        //  1298: checkcast       [B
        //  1301: checkcast       [B
        //  1304: iconst_4       
        //  1305: anewarray       Ljava/lang/Object;
        //  1308: dup_x1         
        //  1309: swap           
        //  1310: iconst_3       
        //  1311: swap           
        //  1312: aastore        
        //  1313: dup_x1         
        //  1314: swap           
        //  1315: iconst_2       
        //  1316: swap           
        //  1317: aastore        
        //  1318: dup_x2         
        //  1319: dup_x2         
        //  1320: pop            
        //  1321: new             Ljava/lang/Long;
        //  1324: dup_x2         
        //  1325: dup_x2         
        //  1326: pop            
        //  1327: invokespecial   java/lang/Long.<init>:(J)V
        //  1330: iconst_1       
        //  1331: swap           
        //  1332: aastore        
        //  1333: dup_x1         
        //  1334: swap           
        //  1335: iconst_0       
        //  1336: swap           
        //  1337: aastore        
        //  1338: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_mi:([Ljava/lang/Object;)V
        //  1341: lload           6
        //  1343: lconst_0       
        //  1344: lcmp           
        //  1345: ifle            2455
        //  1348: iload           37
        //  1350: ifne            2424
        //  1353: goto            1360
        //  1356: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1359: athrow         
        //  1360: aload_0        
        //  1361: aload_2        
        //  1362: aload           5
        //  1364: aload           4
        //  1366: checkcast       [B
        //  1369: checkcast       [B
        //  1372: iconst_3       
        //  1373: anewarray       Ljava/lang/Object;
        //  1376: dup_x1         
        //  1377: swap           
        //  1378: iconst_2       
        //  1379: swap           
        //  1380: aastore        
        //  1381: dup_x1         
        //  1382: swap           
        //  1383: iconst_1       
        //  1384: swap           
        //  1385: aastore        
        //  1386: dup_x1         
        //  1387: swap           
        //  1388: iconst_0       
        //  1389: swap           
        //  1390: aastore        
        //  1391: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_G:([Ljava/lang/Object;)V
        //  1394: lload           6
        //  1396: lconst_0       
        //  1397: lcmp           
        //  1398: ifle            2455
        //  1401: iload           37
        //  1403: ifne            2424
        //  1406: goto            1413
        //  1409: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1412: athrow         
        //  1413: aload           4
        //  1415: instanceof      [C
        //  1418: goto            1425
        //  1421: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1424: athrow         
        //  1425: iload           37
        //  1427: lload           6
        //  1429: lconst_0       
        //  1430: lcmp           
        //  1431: iflt            1602
        //  1434: ifeq            1600
        //  1437: ifeq            1588
        //  1440: goto            1447
        //  1443: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1446: athrow         
        //  1447: iload_3        
        //  1448: lload           6
        //  1450: lconst_0       
        //  1451: lcmp           
        //  1452: iflt            1578
        //  1455: ifeq            1535
        //  1458: goto            1465
        //  1461: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1464: athrow         
        //  1465: aload_0        
        //  1466: aload_2        
        //  1467: aload           5
        //  1469: lload           27
        //  1471: aload           4
        //  1473: checkcast       [C
        //  1476: checkcast       [C
        //  1479: iconst_4       
        //  1480: anewarray       Ljava/lang/Object;
        //  1483: dup_x1         
        //  1484: swap           
        //  1485: iconst_3       
        //  1486: swap           
        //  1487: aastore        
        //  1488: dup_x2         
        //  1489: dup_x2         
        //  1490: pop            
        //  1491: new             Ljava/lang/Long;
        //  1494: dup_x2         
        //  1495: dup_x2         
        //  1496: pop            
        //  1497: invokespecial   java/lang/Long.<init>:(J)V
        //  1500: iconst_2       
        //  1501: swap           
        //  1502: aastore        
        //  1503: dup_x1         
        //  1504: swap           
        //  1505: iconst_1       
        //  1506: swap           
        //  1507: aastore        
        //  1508: dup_x1         
        //  1509: swap           
        //  1510: iconst_0       
        //  1511: swap           
        //  1512: aastore        
        //  1513: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_Q:([Ljava/lang/Object;)V
        //  1516: lload           6
        //  1518: lconst_0       
        //  1519: lcmp           
        //  1520: iflt            2455
        //  1523: iload           37
        //  1525: ifne            2424
        //  1528: goto            1535
        //  1531: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1534: athrow         
        //  1535: aload_0        
        //  1536: aload_2        
        //  1537: aload           5
        //  1539: aload           4
        //  1541: checkcast       [C
        //  1544: checkcast       [C
        //  1547: iconst_3       
        //  1548: anewarray       Ljava/lang/Object;
        //  1551: dup_x1         
        //  1552: swap           
        //  1553: iconst_2       
        //  1554: swap           
        //  1555: aastore        
        //  1556: dup_x1         
        //  1557: swap           
        //  1558: iconst_1       
        //  1559: swap           
        //  1560: aastore        
        //  1561: dup_x1         
        //  1562: swap           
        //  1563: iconst_0       
        //  1564: swap           
        //  1565: aastore        
        //  1566: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_V:([Ljava/lang/Object;)V
        //  1569: lload           6
        //  1571: lconst_0       
        //  1572: lcmp           
        //  1573: iflt            2455
        //  1576: iload           37
        //  1578: ifne            2424
        //  1581: goto            1588
        //  1584: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1587: athrow         
        //  1588: aload           4
        //  1590: instanceof      [D
        //  1593: goto            1600
        //  1596: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1599: athrow         
        //  1600: iload           37
        //  1602: lload           6
        //  1604: lconst_0       
        //  1605: lcmp           
        //  1606: ifle            1777
        //  1609: ifeq            1775
        //  1612: ifeq            1763
        //  1615: goto            1622
        //  1618: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1621: athrow         
        //  1622: iload_3        
        //  1623: lload           6
        //  1625: lconst_0       
        //  1626: lcmp           
        //  1627: iflt            1753
        //  1630: ifeq            1710
        //  1633: goto            1640
        //  1636: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1639: athrow         
        //  1640: aload_0        
        //  1641: lload           18
        //  1643: aload_2        
        //  1644: aload           5
        //  1646: aload           4
        //  1648: checkcast       [D
        //  1651: checkcast       [D
        //  1654: iconst_4       
        //  1655: anewarray       Ljava/lang/Object;
        //  1658: dup_x1         
        //  1659: swap           
        //  1660: iconst_3       
        //  1661: swap           
        //  1662: aastore        
        //  1663: dup_x1         
        //  1664: swap           
        //  1665: iconst_2       
        //  1666: swap           
        //  1667: aastore        
        //  1668: dup_x1         
        //  1669: swap           
        //  1670: iconst_1       
        //  1671: swap           
        //  1672: aastore        
        //  1673: dup_x2         
        //  1674: dup_x2         
        //  1675: pop            
        //  1676: new             Ljava/lang/Long;
        //  1679: dup_x2         
        //  1680: dup_x2         
        //  1681: pop            
        //  1682: invokespecial   java/lang/Long.<init>:(J)V
        //  1685: iconst_0       
        //  1686: swap           
        //  1687: aastore        
        //  1688: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_F:([Ljava/lang/Object;)V
        //  1691: lload           6
        //  1693: lconst_0       
        //  1694: lcmp           
        //  1695: iflt            2455
        //  1698: iload           37
        //  1700: ifne            2424
        //  1703: goto            1710
        //  1706: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1709: athrow         
        //  1710: aload_0        
        //  1711: aload_2        
        //  1712: aload           5
        //  1714: aload           4
        //  1716: checkcast       [D
        //  1719: checkcast       [D
        //  1722: iconst_3       
        //  1723: anewarray       Ljava/lang/Object;
        //  1726: dup_x1         
        //  1727: swap           
        //  1728: iconst_2       
        //  1729: swap           
        //  1730: aastore        
        //  1731: dup_x1         
        //  1732: swap           
        //  1733: iconst_1       
        //  1734: swap           
        //  1735: aastore        
        //  1736: dup_x1         
        //  1737: swap           
        //  1738: iconst_0       
        //  1739: swap           
        //  1740: aastore        
        //  1741: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_M:([Ljava/lang/Object;)V
        //  1744: lload           6
        //  1746: lconst_0       
        //  1747: lcmp           
        //  1748: ifle            2455
        //  1751: iload           37
        //  1753: ifne            2424
        //  1756: goto            1763
        //  1759: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1762: athrow         
        //  1763: aload           4
        //  1765: instanceof      [F
        //  1768: goto            1775
        //  1771: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1774: athrow         
        //  1775: iload           37
        //  1777: lload           6
        //  1779: lconst_0       
        //  1780: lcmp           
        //  1781: iflt            1968
        //  1784: ifeq            1966
        //  1787: ifeq            1954
        //  1790: goto            1797
        //  1793: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1796: athrow         
        //  1797: iload_3        
        //  1798: lload           6
        //  1800: lconst_0       
        //  1801: lcmp           
        //  1802: ifle            1944
        //  1805: ifeq            1901
        //  1808: goto            1815
        //  1811: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1814: athrow         
        //  1815: aload_0        
        //  1816: aload_2        
        //  1817: aload           5
        //  1819: lload           22
        //  1821: aload           4
        //  1823: checkcast       [F
        //  1826: checkcast       [F
        //  1829: iload           24
        //  1831: i2c            
        //  1832: iconst_5       
        //  1833: anewarray       Ljava/lang/Object;
        //  1836: dup_x1         
        //  1837: swap           
        //  1838: new             Ljava/lang/Integer;
        //  1841: dup_x1         
        //  1842: swap           
        //  1843: invokespecial   java/lang/Integer.<init>:(I)V
        //  1846: iconst_4       
        //  1847: swap           
        //  1848: aastore        
        //  1849: dup_x1         
        //  1850: swap           
        //  1851: iconst_3       
        //  1852: swap           
        //  1853: aastore        
        //  1854: dup_x2         
        //  1855: dup_x2         
        //  1856: pop            
        //  1857: new             Ljava/lang/Long;
        //  1860: dup_x2         
        //  1861: dup_x2         
        //  1862: pop            
        //  1863: invokespecial   java/lang/Long.<init>:(J)V
        //  1866: iconst_2       
        //  1867: swap           
        //  1868: aastore        
        //  1869: dup_x1         
        //  1870: swap           
        //  1871: iconst_1       
        //  1872: swap           
        //  1873: aastore        
        //  1874: dup_x1         
        //  1875: swap           
        //  1876: iconst_0       
        //  1877: swap           
        //  1878: aastore        
        //  1879: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)V
        //  1882: lload           6
        //  1884: lconst_0       
        //  1885: lcmp           
        //  1886: ifle            2455
        //  1889: iload           37
        //  1891: ifne            2424
        //  1894: goto            1901
        //  1897: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1900: athrow         
        //  1901: aload_0        
        //  1902: aload_2        
        //  1903: aload           5
        //  1905: aload           4
        //  1907: checkcast       [F
        //  1910: checkcast       [F
        //  1913: iconst_3       
        //  1914: anewarray       Ljava/lang/Object;
        //  1917: dup_x1         
        //  1918: swap           
        //  1919: iconst_2       
        //  1920: swap           
        //  1921: aastore        
        //  1922: dup_x1         
        //  1923: swap           
        //  1924: iconst_1       
        //  1925: swap           
        //  1926: aastore        
        //  1927: dup_x1         
        //  1928: swap           
        //  1929: iconst_0       
        //  1930: swap           
        //  1931: aastore        
        //  1932: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_s:([Ljava/lang/Object;)V
        //  1935: lload           6
        //  1937: lconst_0       
        //  1938: lcmp           
        //  1939: iflt            2455
        //  1942: iload           37
        //  1944: ifne            2424
        //  1947: goto            1954
        //  1950: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1953: athrow         
        //  1954: aload           4
        //  1956: instanceof      [Z
        //  1959: goto            1966
        //  1962: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1965: athrow         
        //  1966: iload           37
        //  1968: lload           6
        //  1970: lconst_0       
        //  1971: lcmp           
        //  1972: ifle            2153
        //  1975: ifeq            2144
        //  1978: ifeq            2129
        //  1981: goto            1988
        //  1984: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1987: athrow         
        //  1988: iload_3        
        //  1989: lload           6
        //  1991: lconst_0       
        //  1992: lcmp           
        //  1993: iflt            2119
        //  1996: ifeq            2076
        //  1999: goto            2006
        //  2002: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2005: athrow         
        //  2006: aload_0        
        //  2007: lload           25
        //  2009: aload_2        
        //  2010: aload           5
        //  2012: aload           4
        //  2014: checkcast       [Z
        //  2017: checkcast       [Z
        //  2020: iconst_4       
        //  2021: anewarray       Ljava/lang/Object;
        //  2024: dup_x1         
        //  2025: swap           
        //  2026: iconst_3       
        //  2027: swap           
        //  2028: aastore        
        //  2029: dup_x1         
        //  2030: swap           
        //  2031: iconst_2       
        //  2032: swap           
        //  2033: aastore        
        //  2034: dup_x1         
        //  2035: swap           
        //  2036: iconst_1       
        //  2037: swap           
        //  2038: aastore        
        //  2039: dup_x2         
        //  2040: dup_x2         
        //  2041: pop            
        //  2042: new             Ljava/lang/Long;
        //  2045: dup_x2         
        //  2046: dup_x2         
        //  2047: pop            
        //  2048: invokespecial   java/lang/Long.<init>:(J)V
        //  2051: iconst_0       
        //  2052: swap           
        //  2053: aastore        
        //  2054: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_cQ:([Ljava/lang/Object;)V
        //  2057: lload           6
        //  2059: lconst_0       
        //  2060: lcmp           
        //  2061: ifle            2455
        //  2064: iload           37
        //  2066: ifne            2424
        //  2069: goto            2076
        //  2072: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2075: athrow         
        //  2076: aload_0        
        //  2077: aload_2        
        //  2078: aload           5
        //  2080: aload           4
        //  2082: checkcast       [Z
        //  2085: checkcast       [Z
        //  2088: iconst_3       
        //  2089: anewarray       Ljava/lang/Object;
        //  2092: dup_x1         
        //  2093: swap           
        //  2094: iconst_2       
        //  2095: swap           
        //  2096: aastore        
        //  2097: dup_x1         
        //  2098: swap           
        //  2099: iconst_1       
        //  2100: swap           
        //  2101: aastore        
        //  2102: dup_x1         
        //  2103: swap           
        //  2104: iconst_0       
        //  2105: swap           
        //  2106: aastore        
        //  2107: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_cS:([Ljava/lang/Object;)V
        //  2110: lload           6
        //  2112: lconst_0       
        //  2113: lcmp           
        //  2114: iflt            2455
        //  2117: iload           37
        //  2119: ifne            2424
        //  2122: goto            2129
        //  2125: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2128: athrow         
        //  2129: aload           4
        //  2131: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //  2134: invokevirtual   java/lang/Class.isArray:()Z
        //  2137: goto            2144
        //  2140: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2143: athrow         
        //  2144: lload           6
        //  2146: lconst_0       
        //  2147: lcmp           
        //  2148: ifle            2315
        //  2151: iload           37
        //  2153: ifeq            2315
        //  2156: ifeq            2307
        //  2159: goto            2166
        //  2162: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2165: athrow         
        //  2166: iload_3        
        //  2167: lload           6
        //  2169: lconst_0       
        //  2170: lcmp           
        //  2171: iflt            2297
        //  2174: ifeq            2254
        //  2177: goto            2184
        //  2180: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2183: athrow         
        //  2184: aload_0        
        //  2185: lload           16
        //  2187: aload_2        
        //  2188: aload           5
        //  2190: aload           4
        //  2192: checkcast       [Ljava/lang/Object;
        //  2195: checkcast       [Ljava/lang/Object;
        //  2198: iconst_4       
        //  2199: anewarray       Ljava/lang/Object;
        //  2202: dup_x1         
        //  2203: swap           
        //  2204: iconst_3       
        //  2205: swap           
        //  2206: aastore        
        //  2207: dup_x1         
        //  2208: swap           
        //  2209: iconst_2       
        //  2210: swap           
        //  2211: aastore        
        //  2212: dup_x1         
        //  2213: swap           
        //  2214: iconst_1       
        //  2215: swap           
        //  2216: aastore        
        //  2217: dup_x2         
        //  2218: dup_x2         
        //  2219: pop            
        //  2220: new             Ljava/lang/Long;
        //  2223: dup_x2         
        //  2224: dup_x2         
        //  2225: pop            
        //  2226: invokespecial   java/lang/Long.<init>:(J)V
        //  2229: iconst_0       
        //  2230: swap           
        //  2231: aastore        
        //  2232: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_N:([Ljava/lang/Object;)V
        //  2235: lload           6
        //  2237: lconst_0       
        //  2238: lcmp           
        //  2239: iflt            2455
        //  2242: iload           37
        //  2244: ifne            2424
        //  2247: goto            2254
        //  2250: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2253: athrow         
        //  2254: aload_0        
        //  2255: aload_2        
        //  2256: aload           5
        //  2258: aload           4
        //  2260: checkcast       [Ljava/lang/Object;
        //  2263: checkcast       [Ljava/lang/Object;
        //  2266: iconst_3       
        //  2267: anewarray       Ljava/lang/Object;
        //  2270: dup_x1         
        //  2271: swap           
        //  2272: iconst_2       
        //  2273: swap           
        //  2274: aastore        
        //  2275: dup_x1         
        //  2276: swap           
        //  2277: iconst_1       
        //  2278: swap           
        //  2279: aastore        
        //  2280: dup_x1         
        //  2281: swap           
        //  2282: iconst_0       
        //  2283: swap           
        //  2284: aastore        
        //  2285: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_N7:([Ljava/lang/Object;)V
        //  2288: lload           6
        //  2290: lconst_0       
        //  2291: lcmp           
        //  2292: ifle            2455
        //  2295: iload           37
        //  2297: ifne            2424
        //  2300: goto            2307
        //  2303: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2306: athrow         
        //  2307: iload_3        
        //  2308: goto            2315
        //  2311: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2314: athrow         
        //  2315: lload           6
        //  2317: lconst_0       
        //  2318: lcmp           
        //  2319: iflt            2362
        //  2322: ifeq            2372
        //  2325: aload_0        
        //  2326: aload_2        
        //  2327: aload           5
        //  2329: aload           4
        //  2331: iconst_3       
        //  2332: anewarray       Ljava/lang/Object;
        //  2335: dup_x1         
        //  2336: swap           
        //  2337: iconst_2       
        //  2338: swap           
        //  2339: aastore        
        //  2340: dup_x1         
        //  2341: swap           
        //  2342: iconst_1       
        //  2343: swap           
        //  2344: aastore        
        //  2345: dup_x1         
        //  2346: swap           
        //  2347: iconst_0       
        //  2348: swap           
        //  2349: aastore        
        //  2350: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_P:([Ljava/lang/Object;)V
        //  2353: lload           6
        //  2355: lconst_0       
        //  2356: lcmp           
        //  2357: ifle            2455
        //  2360: iload           37
        //  2362: ifne            2424
        //  2365: goto            2372
        //  2368: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2371: athrow         
        //  2372: aload_0        
        //  2373: lload           12
        //  2375: aload_2        
        //  2376: aload           5
        //  2378: aload           4
        //  2380: iconst_4       
        //  2381: anewarray       Ljava/lang/Object;
        //  2384: dup_x1         
        //  2385: swap           
        //  2386: iconst_3       
        //  2387: swap           
        //  2388: aastore        
        //  2389: dup_x1         
        //  2390: swap           
        //  2391: iconst_2       
        //  2392: swap           
        //  2393: aastore        
        //  2394: dup_x1         
        //  2395: swap           
        //  2396: iconst_1       
        //  2397: swap           
        //  2398: aastore        
        //  2399: dup_x2         
        //  2400: dup_x2         
        //  2401: pop            
        //  2402: new             Ljava/lang/Long;
        //  2405: dup_x2         
        //  2406: dup_x2         
        //  2407: pop            
        //  2408: invokespecial   java/lang/Long.<init>:(J)V
        //  2411: iconst_0       
        //  2412: swap           
        //  2413: aastore        
        //  2414: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_u:([Ljava/lang/Object;)V
        //  2417: goto            2424
        //  2420: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2423: athrow         
        //  2424: lload           29
        //  2426: aload           4
        //  2428: iconst_2       
        //  2429: anewarray       Ljava/lang/Object;
        //  2432: dup_x1         
        //  2433: swap           
        //  2434: iconst_1       
        //  2435: swap           
        //  2436: aastore        
        //  2437: dup_x2         
        //  2438: dup_x2         
        //  2439: pop            
        //  2440: new             Ljava/lang/Long;
        //  2443: dup_x2         
        //  2444: dup_x2         
        //  2445: pop            
        //  2446: invokespecial   java/lang/Long.<init>:(J)V
        //  2449: iconst_0       
        //  2450: swap           
        //  2451: aastore        
        //  2452: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.Vulcan_RP:([Ljava/lang/Object;)V
        //  2455: goto            2494
        //  2458: astore          38
        //  2460: lload           29
        //  2462: aload           4
        //  2464: iconst_2       
        //  2465: anewarray       Ljava/lang/Object;
        //  2468: dup_x1         
        //  2469: swap           
        //  2470: iconst_1       
        //  2471: swap           
        //  2472: aastore        
        //  2473: dup_x2         
        //  2474: dup_x2         
        //  2475: pop            
        //  2476: new             Ljava/lang/Long;
        //  2479: dup_x2         
        //  2480: dup_x2         
        //  2481: pop            
        //  2482: invokespecial   java/lang/Long.<init>:(J)V
        //  2485: iconst_0       
        //  2486: swap           
        //  2487: aastore        
        //  2488: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.Vulcan_RP:([Ljava/lang/Object;)V
        //  2491: aload           38
        //  2493: athrow         
        //  2494: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  2325   2417   2420   2424   Ljava/lang/RuntimeException;
        //  2315   2365   2368   2372   Ljava/lang/RuntimeException;
        //  2254   2308   2311   2315   Ljava/lang/RuntimeException;
        //  2184   2300   2303   2307   Ljava/lang/RuntimeException;
        //  2166   2247   2250   2254   Ljava/lang/RuntimeException;
        //  2156   2177   2180   2184   Ljava/lang/RuntimeException;
        //  2144   2159   2162   2166   Ljava/lang/RuntimeException;
        //  2076   2137   2140   2144   Ljava/lang/RuntimeException;
        //  2006   2122   2125   2129   Ljava/lang/RuntimeException;
        //  1988   2069   2072   2076   Ljava/lang/RuntimeException;
        //  1978   1999   2002   2006   Ljava/lang/RuntimeException;
        //  1966   1981   1984   1988   Ljava/lang/RuntimeException;
        //  1901   1959   1962   1966   Ljava/lang/RuntimeException;
        //  1815   1947   1950   1954   Ljava/lang/RuntimeException;
        //  1797   1894   1897   1901   Ljava/lang/RuntimeException;
        //  1787   1808   1811   1815   Ljava/lang/RuntimeException;
        //  1775   1790   1793   1797   Ljava/lang/RuntimeException;
        //  1710   1768   1771   1775   Ljava/lang/RuntimeException;
        //  1640   1756   1759   1763   Ljava/lang/RuntimeException;
        //  1622   1703   1706   1710   Ljava/lang/RuntimeException;
        //  1612   1633   1636   1640   Ljava/lang/RuntimeException;
        //  1600   1615   1618   1622   Ljava/lang/RuntimeException;
        //  1535   1593   1596   1600   Ljava/lang/RuntimeException;
        //  1465   1581   1584   1588   Ljava/lang/RuntimeException;
        //  1447   1528   1531   1535   Ljava/lang/RuntimeException;
        //  1437   1458   1461   1465   Ljava/lang/RuntimeException;
        //  1425   1440   1443   1447   Ljava/lang/RuntimeException;
        //  1360   1418   1421   1425   Ljava/lang/RuntimeException;
        //  1290   1406   1409   1413   Ljava/lang/RuntimeException;
        //  1272   1353   1356   1360   Ljava/lang/RuntimeException;
        //  1262   1283   1286   1290   Ljava/lang/RuntimeException;
        //  1250   1265   1268   1272   Ljava/lang/RuntimeException;
        //  1185   1243   1246   1250   Ljava/lang/RuntimeException;
        //  1115   1231   1234   1238   Ljava/lang/RuntimeException;
        //  1097   1178   1181   1185   Ljava/lang/RuntimeException;
        //  1087   1108   1111   1115   Ljava/lang/RuntimeException;
        //  1075   1090   1093   1097   Ljava/lang/RuntimeException;
        //  1010   1068   1071   1075   Ljava/lang/RuntimeException;
        //  940    1056   1059   1063   Ljava/lang/RuntimeException;
        //  922    1003   1006   1010   Ljava/lang/RuntimeException;
        //  912    933    936    940    Ljava/lang/RuntimeException;
        //  900    915    918    922    Ljava/lang/RuntimeException;
        //  835    893    896    900    Ljava/lang/RuntimeException;
        //  765    881    884    888    Ljava/lang/RuntimeException;
        //  747    828    831    835    Ljava/lang/RuntimeException;
        //  737    758    761    765    Ljava/lang/RuntimeException;
        //  725    740    743    747    Ljava/lang/RuntimeException;
        //  650    718    721    725    Ljava/lang/RuntimeException;
        //  600    706    709    713    Ljava/lang/RuntimeException;
        //  582    643    646    650    Ljava/lang/RuntimeException;
        //  572    593    596    600    Ljava/lang/RuntimeException;
        //  560    575    578    582    Ljava/lang/RuntimeException;
        //  485    553    556    560    Ljava/lang/RuntimeException;
        //  435    541    544    548    Ljava/lang/RuntimeException;
        //  417    478    481    485    Ljava/lang/RuntimeException;
        //  407    428    431    435    Ljava/lang/RuntimeException;
        //  395    410    413    417    Ljava/lang/RuntimeException;
        //  299    355    355    359    Ljava/lang/RuntimeException;
        //  275    302    305    309    Ljava/lang/RuntimeException;
        //  265    292    295    299    Ljava/lang/RuntimeException;
        //  248    268    271    275    Ljava/lang/RuntimeException;
        //  238    258    261    265    Ljava/lang/RuntimeException;
        //  221    241    244    248    Ljava/lang/RuntimeException;
        //  211    231    234    238    Ljava/lang/RuntimeException;
        //  175    214    217    221    Ljava/lang/RuntimeException;
        //  390    2424   2458   2494   Any
        //  2458   2460   2458   2494   Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0221:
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
    
    protected void Vulcan_m(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        Vulcan_QP.Vulcan_V(new Object[] { new Long(Vulcan_Qz.a ^ (long)array[3] ^ 0x2380BD9B4CABL), sb, array[2] });
    }
    
    protected void Vulcan_P(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append(array[2]);
    }
    
    protected void Vulcan_i(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append(array[2]);
    }
    
    protected void Vulcan_wj(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append(array[2]);
    }
    
    protected void Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String s = (String)array[2];
        final Object o = array[3];
        final long value = Vulcan_Qz.a ^ longValue ^ 0x22B9354794C3L;
        sb.append(this.Vulcan_z);
        sb.append(this.Vulcan_Z(new Object[] { o.getClass(), new Long(value) }));
        sb.append(this.Vulcan_g);
    }
    
    public void Vulcan_oS(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String s = (String)array[2];
        final long longValue2 = (long)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0xCB6F89561A3L), sb, s });
        this.Vulcan_a(new Object[] { sb, s, new Long(longValue2) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_a(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((long)array[2]);
    }
    
    public void Vulcan_uy(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String s = (String)array[2];
        final int intValue = (int)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x337BED7B025FL), sb, s });
        this.Vulcan_d(new Object[] { sb, s, new Integer(intValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_d(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((int)array[2]);
    }
    
    public void Vulcan_O(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final int intValue = (int)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x4AABCA520E78L), sb, s });
        this.Vulcan_p(new Object[] { sb, s, new Integer(intValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_p(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((int)array[2]);
    }
    
    public void Vulcan_o(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final int intValue = (int)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x530725A8DE0L), sb, s });
        this.Vulcan_c(new Object[] { sb, s, new Integer(intValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_c(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((int)array[2]);
    }
    
    public void Vulcan_wQ(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String s = (String)array[2];
        final int intValue = (int)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x33C47CA14222L), sb, s });
        this.Vulcan_w0(new Object[] { sb, s, new Integer(intValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_w0(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((char)(int)array[2]);
    }
    
    public void Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String s = (String)array[2];
        final double doubleValue = (double)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x5827DABE98B7L), sb, s });
        this.Vulcan_k(new Object[] { sb, s, new Double(doubleValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_k(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((double)array[2]);
    }
    
    public void Vulcan_z(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        final long longValue = (long)array[2];
        final float floatValue = (float)array[3];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ longValue ^ 0x536A46E4F777L), sb, s });
        this.Vulcan_zU(new Object[] { sb, s, new Float(floatValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_zU(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((float)array[2]);
    }
    
    public void Vulcan_Z(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        final boolean booleanValue = (boolean)array[2];
        this.Vulcan_l2(new Object[] { new Long(Vulcan_Qz.a ^ (long)array[3] ^ 0x50FBFC13BDEL), sb, s });
        this.Vulcan_dB(new Object[] { sb, s, new Boolean(booleanValue) });
        this.Vulcan_f(new Object[] { sb, s });
    }
    
    protected void Vulcan_dB(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append((boolean)array[2]);
    }
    
    public void Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore          7
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       [Ljava/lang/Object;
        //    23: astore_3       
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore          5
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore_2       
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           5
        //    48: lxor           
        //    49: lstore          5
        //    51: lload           5
        //    53: dup2           
        //    54: ldc2_w          21739477788847
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          113945445115973
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          11210958454722
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifeq            184
        //    86: lload           12
        //    88: aload           4
        //    90: aload           7
        //    92: iconst_3       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x1         
        //    97: swap           
        //    98: iconst_2       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x1         
        //   102: swap           
        //   103: iconst_1       
        //   104: swap           
        //   105: aastore        
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: new             Ljava/lang/Long;
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: invokespecial   java/lang/Long.<init>:(J)V
        //   118: iconst_0       
        //   119: swap           
        //   120: aastore        
        //   121: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   124: aload_3        
        //   125: ifnonnull       176
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload           4
        //   138: aload           7
        //   140: iconst_2       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_1       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   157: lload           5
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            350
        //   164: iload           14
        //   166: ifne            328
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: aload_0        
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           14
        //   186: ifeq            301
        //   189: lload           8
        //   191: aload_2        
        //   192: iconst_2       
        //   193: anewarray       Ljava/lang/Object;
        //   196: dup_x1         
        //   197: swap           
        //   198: iconst_1       
        //   199: swap           
        //   200: aastore        
        //   201: dup_x2         
        //   202: dup_x2         
        //   203: pop            
        //   204: new             Ljava/lang/Long;
        //   207: dup_x2         
        //   208: dup_x2         
        //   209: pop            
        //   210: invokespecial   java/lang/Long.<init>:(J)V
        //   213: iconst_0       
        //   214: swap           
        //   215: aastore        
        //   216: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   219: ifeq            293
        //   222: goto            229
        //   225: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: aload_0        
        //   230: lload           10
        //   232: aload           4
        //   234: aload           7
        //   236: aload_3        
        //   237: iconst_4       
        //   238: anewarray       Ljava/lang/Object;
        //   241: dup_x1         
        //   242: swap           
        //   243: iconst_3       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x1         
        //   247: swap           
        //   248: iconst_2       
        //   249: swap           
        //   250: aastore        
        //   251: dup_x1         
        //   252: swap           
        //   253: iconst_1       
        //   254: swap           
        //   255: aastore        
        //   256: dup_x2         
        //   257: dup_x2         
        //   258: pop            
        //   259: new             Ljava/lang/Long;
        //   262: dup_x2         
        //   263: dup_x2         
        //   264: pop            
        //   265: invokespecial   java/lang/Long.<init>:(J)V
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_N:([Ljava/lang/Object;)V
        //   274: lload           5
        //   276: lconst_0       
        //   277: lcmp           
        //   278: iflt            350
        //   281: iload           14
        //   283: ifne            328
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload_0        
        //   294: goto            301
        //   297: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: aload           4
        //   303: aload           7
        //   305: aload_3        
        //   306: iconst_3       
        //   307: anewarray       Ljava/lang/Object;
        //   310: dup_x1         
        //   311: swap           
        //   312: iconst_2       
        //   313: swap           
        //   314: aastore        
        //   315: dup_x1         
        //   316: swap           
        //   317: iconst_1       
        //   318: swap           
        //   319: aastore        
        //   320: dup_x1         
        //   321: swap           
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_N7:([Ljava/lang/Object;)V
        //   328: aload_0        
        //   329: aload           4
        //   331: aload           7
        //   333: iconst_2       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x1         
        //   338: swap           
        //   339: iconst_1       
        //   340: swap           
        //   341: aastore        
        //   342: dup_x1         
        //   343: swap           
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   350: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     128    131    135    Ljava/lang/RuntimeException;
        //  86     169    172    176    Ljava/lang/RuntimeException;
        //  135    177    180    184    Ljava/lang/RuntimeException;
        //  184    222    225    229    Ljava/lang/RuntimeException;
        //  189    286    289    293    Ljava/lang/RuntimeException;
        //  229    294    297    301    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_N(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/StringBuffer;
        //    17: astore          6
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [Ljava/lang/Object;
        //    33: astore          5
        //    35: pop            
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    39: lload_2        
        //    40: lxor           
        //    41: lstore_2       
        //    42: lload_2        
        //    43: dup2           
        //    44: ldc2_w          42596348771686
        //    47: lxor           
        //    48: lstore          7
        //    50: pop2           
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    54: aload           6
        //    56: aload_0        
        //    57: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    60: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    63: pop            
        //    64: istore          9
        //    66: iconst_0       
        //    67: istore          10
        //    69: iload           10
        //    71: aload           5
        //    73: arraylength    
        //    74: if_icmpge       253
        //    77: aload           5
        //    79: iload           10
        //    81: aaload         
        //    82: astore          11
        //    84: iload           9
        //    86: lload_2        
        //    87: lconst_0       
        //    88: lcmp           
        //    89: iflt            97
        //    92: ifeq            269
        //    95: iload           10
        //    97: ifle            124
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload           6
        //   109: aload_0        
        //   110: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   113: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   116: pop            
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            238
        //   130: aload           11
        //   132: ifnonnull       175
        //   135: aload_0        
        //   136: aload           6
        //   138: aload           4
        //   140: iconst_2       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_1       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   157: iload           9
        //   159: lload_2        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            250
        //   165: ifne            245
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: aload           6
        //   178: lload           7
        //   180: aload           4
        //   182: aload           11
        //   184: aload_0        
        //   185: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:Z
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
        //   207: iconst_3       
        //   208: swap           
        //   209: aastore        
        //   210: dup_x1         
        //   211: swap           
        //   212: iconst_2       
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
        //   227: iconst_1       
        //   228: swap           
        //   229: aastore        
        //   230: dup_x1         
        //   231: swap           
        //   232: iconst_0       
        //   233: swap           
        //   234: aastore        
        //   235: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_W:([Ljava/lang/Object;)V
        //   238: goto            245
        //   241: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: iinc            10, 1
        //   248: iload           9
        //   250: ifne            69
        //   253: aload           6
        //   255: aload_0        
        //   256: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   259: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   262: pop            
        //   263: lload_2        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: ifle            269
        //   269: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  84     100    103    107    Ljava/lang/RuntimeException;
        //  95     117    120    124    Ljava/lang/RuntimeException;
        //  124    168    171    175    Ljava/lang/RuntimeException;
        //  135    238    241    245    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_Y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore          5
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Object;
        //    23: astore_2       
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore_3       
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    38: lload_3        
        //    39: lxor           
        //    40: lstore_3       
        //    41: lload_3        
        //    42: dup2           
        //    43: ldc2_w          103379882758278
        //    46: lxor           
        //    47: lstore          7
        //    49: pop2           
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    53: aload           6
        //    55: aload_0        
        //    56: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    59: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    62: pop            
        //    63: istore          9
        //    65: aload_2        
        //    66: invokestatic    java/lang/reflect/Array.getLength:(Ljava/lang/Object;)I
        //    69: istore          10
        //    71: iconst_0       
        //    72: istore          11
        //    74: iload           11
        //    76: iload           10
        //    78: if_icmpge       258
        //    81: aload_2        
        //    82: iload           11
        //    84: invokestatic    java/lang/reflect/Array.get:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    87: astore          12
        //    89: iload           9
        //    91: lload_3        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: ifle            102
        //    97: ifne            274
        //   100: iload           11
        //   102: ifle            129
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload           6
        //   114: aload_0        
        //   115: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   118: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   121: pop            
        //   122: goto            129
        //   125: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: ifle            243
        //   135: aload           12
        //   137: ifnonnull       180
        //   140: aload_0        
        //   141: aload           6
        //   143: aload           5
        //   145: iconst_2       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_1       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x1         
        //   155: swap           
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   162: iload           9
        //   164: lload_3        
        //   165: lconst_0       
        //   166: lcmp           
        //   167: ifle            255
        //   170: ifeq            250
        //   173: goto            180
        //   176: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: aload_0        
        //   181: aload           6
        //   183: lload           7
        //   185: aload           5
        //   187: aload           12
        //   189: aload_0        
        //   190: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:Z
        //   193: iconst_5       
        //   194: anewarray       Ljava/lang/Object;
        //   197: dup_x1         
        //   198: swap           
        //   199: new             Ljava/lang/Boolean;
        //   202: dup_x1         
        //   203: swap           
        //   204: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   207: iconst_4       
        //   208: swap           
        //   209: aastore        
        //   210: dup_x1         
        //   211: swap           
        //   212: iconst_3       
        //   213: swap           
        //   214: aastore        
        //   215: dup_x1         
        //   216: swap           
        //   217: iconst_2       
        //   218: swap           
        //   219: aastore        
        //   220: dup_x2         
        //   221: dup_x2         
        //   222: pop            
        //   223: new             Ljava/lang/Long;
        //   226: dup_x2         
        //   227: dup_x2         
        //   228: pop            
        //   229: invokespecial   java/lang/Long.<init>:(J)V
        //   232: iconst_1       
        //   233: swap           
        //   234: aastore        
        //   235: dup_x1         
        //   236: swap           
        //   237: iconst_0       
        //   238: swap           
        //   239: aastore        
        //   240: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_W:([Ljava/lang/Object;)V
        //   243: goto            250
        //   246: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iinc            11, 1
        //   253: iload           9
        //   255: ifeq            74
        //   258: aload           6
        //   260: aload_0        
        //   261: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   264: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   267: pop            
        //   268: lload_3        
        //   269: lconst_0       
        //   270: lcmp           
        //   271: iflt            274
        //   274: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  89     105    108    112    Ljava/lang/RuntimeException;
        //  100    122    125    129    Ljava/lang/RuntimeException;
        //  129    173    176    180    Ljava/lang/RuntimeException;
        //  140    243    246    250    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
    
    protected void Vulcan_N7(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((Object[])array[2]).length) });
    }
    
    public void Vulcan_j(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       [J
        //    22: astore          7
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore          5
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore_3       
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           5
        //    48: lxor           
        //    49: lstore          5
        //    51: lload           5
        //    53: dup2           
        //    54: ldc2_w          132061192980758
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          24479648520689
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          17266845077148
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifeq            183
        //    86: lload           12
        //    88: aload_2        
        //    89: aload           4
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload           7
        //   125: ifnonnull       175
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload_2        
        //   137: aload           4
        //   139: iconst_2       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   156: lload           5
        //   158: lconst_0       
        //   159: lcmp           
        //   160: iflt            348
        //   163: iload           14
        //   165: ifne            327
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iload           14
        //   185: ifeq            300
        //   188: lload           10
        //   190: aload_3        
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            292
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: lload           8
        //   231: aload_2        
        //   232: aload           4
        //   234: aload           7
        //   236: iconst_4       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup_x1         
        //   241: swap           
        //   242: iconst_3       
        //   243: swap           
        //   244: aastore        
        //   245: dup_x1         
        //   246: swap           
        //   247: iconst_2       
        //   248: swap           
        //   249: aastore        
        //   250: dup_x1         
        //   251: swap           
        //   252: iconst_1       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: new             Ljava/lang/Long;
        //   261: dup_x2         
        //   262: dup_x2         
        //   263: pop            
        //   264: invokespecial   java/lang/Long.<init>:(J)V
        //   267: iconst_0       
        //   268: swap           
        //   269: aastore        
        //   270: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_AE:([Ljava/lang/Object;)V
        //   273: lload           5
        //   275: lconst_0       
        //   276: lcmp           
        //   277: ifle            348
        //   280: iload           14
        //   282: ifne            327
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: aload_0        
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload_2        
        //   301: aload           4
        //   303: aload           7
        //   305: iconst_3       
        //   306: anewarray       Ljava/lang/Object;
        //   309: dup_x1         
        //   310: swap           
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_1       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x1         
        //   320: swap           
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_g:([Ljava/lang/Object;)V
        //   327: aload_0        
        //   328: aload_2        
        //   329: aload           4
        //   331: iconst_2       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x1         
        //   336: swap           
        //   337: iconst_1       
        //   338: swap           
        //   339: aastore        
        //   340: dup_x1         
        //   341: swap           
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   348: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     128    131    135    Ljava/lang/RuntimeException;
        //  86     168    171    175    Ljava/lang/RuntimeException;
        //  135    176    179    183    Ljava/lang/RuntimeException;
        //  183    221    224    228    Ljava/lang/RuntimeException;
        //  188    285    288    292    Ljava/lang/RuntimeException;
        //  228    293    296    300    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_AE(final Object[] p0) {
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
        //    15: checkcast       Ljava/lang/StringBuffer;
        //    18: astore          6
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/String;
        //    26: astore_3       
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [J
        //    33: astore_2       
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    38: lload           4
        //    40: lxor           
        //    41: lstore          4
        //    43: aload           6
        //    45: aload_0        
        //    46: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    49: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    52: pop            
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    56: iconst_0       
        //    57: istore          8
        //    59: istore          7
        //    61: iload           8
        //    63: aload_2        
        //    64: arraylength    
        //    65: if_icmpge       164
        //    68: iload           7
        //    70: lload           4
        //    72: lconst_0       
        //    73: lcmp           
        //    74: ifle            82
        //    77: ifeq            181
        //    80: iload           8
        //    82: lload           4
        //    84: lconst_0       
        //    85: lcmp           
        //    86: ifle            161
        //    89: ifle            116
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload           6
        //   101: aload_0        
        //   102: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   105: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   108: pop            
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: aload           6
        //   119: aload_3        
        //   120: aload_2        
        //   121: iload           8
        //   123: laload         
        //   124: iconst_3       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x2         
        //   129: dup_x2         
        //   130: pop            
        //   131: new             Ljava/lang/Long;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokespecial   java/lang/Long.<init>:(J)V
        //   140: iconst_2       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_a:([Ljava/lang/Object;)V
        //   156: iinc            8, 1
        //   159: iload           7
        //   161: ifne            61
        //   164: aload           6
        //   166: aload_0        
        //   167: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   170: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   173: pop            
        //   174: lload           4
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            68
        //   181: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     92     95     99     Ljava/lang/RuntimeException;
        //  80     109    112    116    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0082:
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
    
    protected void Vulcan_g(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((long[])array[2]).length) });
    }
    
    public void Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       [I
        //    22: astore_3       
        //    23: dup            
        //    24: iconst_3       
        //    25: aaload         
        //    26: checkcast       Ljava/lang/Long;
        //    29: invokevirtual   java/lang/Long.longValue:()J
        //    32: lstore          5
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Boolean;
        //    40: astore          7
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           5
        //    48: lxor           
        //    49: lstore          5
        //    51: lload           5
        //    53: dup2           
        //    54: ldc2_w          29234008806527
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          118604787487458
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          125520567190927
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifne            182
        //    86: lload           12
        //    88: aload_2        
        //    89: aload           4
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload_3        
        //   124: ifnonnull       174
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: aload_2        
        //   136: aload           4
        //   138: iconst_2       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_1       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x1         
        //   148: swap           
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   155: lload           5
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            346
        //   162: iload           14
        //   164: ifeq            325
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: aload_0        
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           14
        //   184: ifne            299
        //   187: lload           10
        //   189: aload           7
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            291
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: lload           8
        //   231: aload_2        
        //   232: aload           4
        //   234: aload_3        
        //   235: iconst_4       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x1         
        //   240: swap           
        //   241: iconst_3       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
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
        //   269: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_br:([Ljava/lang/Object;)V
        //   272: lload           5
        //   274: lconst_0       
        //   275: lcmp           
        //   276: ifle            346
        //   279: iload           14
        //   281: ifeq            325
        //   284: goto            291
        //   287: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: aload_0        
        //   292: goto            299
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: aload_2        
        //   300: aload           4
        //   302: aload_3        
        //   303: iconst_3       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x1         
        //   308: swap           
        //   309: iconst_2       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_1       
        //   315: swap           
        //   316: aastore        
        //   317: dup_x1         
        //   318: swap           
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_bc:([Ljava/lang/Object;)V
        //   325: aload_0        
        //   326: aload_2        
        //   327: aload           4
        //   329: iconst_2       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x1         
        //   334: swap           
        //   335: iconst_1       
        //   336: swap           
        //   337: aastore        
        //   338: dup_x1         
        //   339: swap           
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   346: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     127    130    134    Ljava/lang/RuntimeException;
        //  86     167    170    174    Ljava/lang/RuntimeException;
        //  134    175    178    182    Ljava/lang/RuntimeException;
        //  182    221    224    228    Ljava/lang/RuntimeException;
        //  187    284    287    291    Ljava/lang/RuntimeException;
        //  228    292    295    299    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_br(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/StringBuffer;
        //    17: astore          6
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [I
        //    33: astore          4
        //    35: pop            
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    39: lload_2        
        //    40: lxor           
        //    41: lstore_2       
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    45: aload           6
        //    47: aload_0        
        //    48: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    54: pop            
        //    55: istore          7
        //    57: iconst_0       
        //    58: istore          8
        //    60: iload           8
        //    62: aload           4
        //    64: arraylength    
        //    65: if_icmpge       162
        //    68: iload           7
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: iflt            81
        //    76: ifne            178
        //    79: iload           8
        //    81: lload_2        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: ifle            159
        //    87: ifle            114
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           6
        //    99: aload_0        
        //   100: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: pop            
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload_0        
        //   115: aload           6
        //   117: aload           5
        //   119: aload           4
        //   121: iload           8
        //   123: iaload         
        //   124: iconst_3       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x1         
        //   129: swap           
        //   130: new             Ljava/lang/Integer;
        //   133: dup_x1         
        //   134: swap           
        //   135: invokespecial   java/lang/Integer.<init>:(I)V
        //   138: iconst_2       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_1       
        //   144: swap           
        //   145: aastore        
        //   146: dup_x1         
        //   147: swap           
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_d:([Ljava/lang/Object;)V
        //   154: iinc            8, 1
        //   157: iload           7
        //   159: ifeq            60
        //   162: aload           6
        //   164: aload_0        
        //   165: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   168: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   171: pop            
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            68
        //   178: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     90     93     97     Ljava/lang/RuntimeException;
        //  79     107    110    114    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_bc(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((int[])array[2]).length) });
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
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          7
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [S
        //    33: astore_3       
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Boolean;
        //    40: astore          6
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           4
        //    48: lxor           
        //    49: lstore          4
        //    51: lload           4
        //    53: dup2           
        //    54: ldc2_w          31093566212244
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          124740766285179
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          114918929721878
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifeq            182
        //    86: lload           12
        //    88: aload_2        
        //    89: aload           7
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload_3        
        //   124: ifnonnull       174
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: aload_2        
        //   136: aload           7
        //   138: iconst_2       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_1       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x1         
        //   148: swap           
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   155: lload           4
        //   157: lconst_0       
        //   158: lcmp           
        //   159: ifle            346
        //   162: iload           14
        //   164: ifne            325
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: aload_0        
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           14
        //   184: ifeq            299
        //   187: lload           10
        //   189: aload           6
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            291
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: aload_2        
        //   230: lload           8
        //   232: aload           7
        //   234: aload_3        
        //   235: iconst_4       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x1         
        //   240: swap           
        //   241: iconst_3       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
        //   246: iconst_2       
        //   247: swap           
        //   248: aastore        
        //   249: dup_x2         
        //   250: dup_x2         
        //   251: pop            
        //   252: new             Ljava/lang/Long;
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokespecial   java/lang/Long.<init>:(J)V
        //   261: iconst_1       
        //   262: swap           
        //   263: aastore        
        //   264: dup_x1         
        //   265: swap           
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_PW:([Ljava/lang/Object;)V
        //   272: lload           4
        //   274: lconst_0       
        //   275: lcmp           
        //   276: ifle            346
        //   279: iload           14
        //   281: ifne            325
        //   284: goto            291
        //   287: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: aload_0        
        //   292: goto            299
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: aload_2        
        //   300: aload           7
        //   302: aload_3        
        //   303: iconst_3       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x1         
        //   308: swap           
        //   309: iconst_2       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_1       
        //   315: swap           
        //   316: aastore        
        //   317: dup_x1         
        //   318: swap           
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_v:([Ljava/lang/Object;)V
        //   325: aload_0        
        //   326: aload_2        
        //   327: aload           7
        //   329: iconst_2       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x1         
        //   334: swap           
        //   335: iconst_1       
        //   336: swap           
        //   337: aastore        
        //   338: dup_x1         
        //   339: swap           
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   346: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     127    130    134    Ljava/lang/RuntimeException;
        //  86     167    170    174    Ljava/lang/RuntimeException;
        //  134    175    178    182    Ljava/lang/RuntimeException;
        //  182    221    224    228    Ljava/lang/RuntimeException;
        //  187    284    287    291    Ljava/lang/RuntimeException;
        //  228    292    295    299    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_PW(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [S
        //    33: astore          5
        //    35: pop            
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    39: lload_2        
        //    40: lxor           
        //    41: lstore_2       
        //    42: aload           6
        //    44: aload_0        
        //    45: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    48: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    51: pop            
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    55: iconst_0       
        //    56: istore          8
        //    58: istore          7
        //    60: iload           8
        //    62: aload           5
        //    64: arraylength    
        //    65: if_icmpge       162
        //    68: iload           7
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: ifle            81
        //    76: ifeq            178
        //    79: iload           8
        //    81: lload_2        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: iflt            159
        //    87: ifle            114
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           6
        //    99: aload_0        
        //   100: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: pop            
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload_0        
        //   115: aload           6
        //   117: aload           4
        //   119: aload           5
        //   121: iload           8
        //   123: saload         
        //   124: iconst_3       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x1         
        //   129: swap           
        //   130: new             Ljava/lang/Integer;
        //   133: dup_x1         
        //   134: swap           
        //   135: invokespecial   java/lang/Integer.<init>:(I)V
        //   138: iconst_2       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_1       
        //   144: swap           
        //   145: aastore        
        //   146: dup_x1         
        //   147: swap           
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_p:([Ljava/lang/Object;)V
        //   154: iinc            8, 1
        //   157: iload           7
        //   159: ifne            60
        //   162: aload           6
        //   164: aload_0        
        //   165: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   168: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   171: pop            
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            68
        //   178: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     90     93     97     Ljava/lang/RuntimeException;
        //  79     107    110    114    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_v(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((short[])array[2]).length) });
    }
    
    public void Vulcan_cA(final Object[] p0) {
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
        //    10: lstore          6
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/StringBuffer;
        //    18: astore          5
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/String;
        //    26: astore_2       
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [B
        //    33: astore          4
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore_3       
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           6
        //    48: lxor           
        //    49: lstore          6
        //    51: lload           6
        //    53: dup2           
        //    54: ldc2_w          32075720579775
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          20682876232214
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          12336347116923
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifeq            183
        //    86: lload           12
        //    88: aload           5
        //    90: aload_2        
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload           4
        //   125: ifnonnull       175
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload           5
        //   138: aload_2        
        //   139: iconst_2       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   156: lload           6
        //   158: lconst_0       
        //   159: lcmp           
        //   160: iflt            348
        //   163: iload           14
        //   165: ifne            327
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iload           14
        //   185: ifeq            300
        //   188: lload           10
        //   190: aload_3        
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            292
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: aload           5
        //   231: lload           8
        //   233: aload_2        
        //   234: aload           4
        //   236: iconst_4       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup_x1         
        //   241: swap           
        //   242: iconst_3       
        //   243: swap           
        //   244: aastore        
        //   245: dup_x1         
        //   246: swap           
        //   247: iconst_2       
        //   248: swap           
        //   249: aastore        
        //   250: dup_x2         
        //   251: dup_x2         
        //   252: pop            
        //   253: new             Ljava/lang/Long;
        //   256: dup_x2         
        //   257: dup_x2         
        //   258: pop            
        //   259: invokespecial   java/lang/Long.<init>:(J)V
        //   262: iconst_1       
        //   263: swap           
        //   264: aastore        
        //   265: dup_x1         
        //   266: swap           
        //   267: iconst_0       
        //   268: swap           
        //   269: aastore        
        //   270: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_mi:([Ljava/lang/Object;)V
        //   273: lload           6
        //   275: lconst_0       
        //   276: lcmp           
        //   277: iflt            348
        //   280: iload           14
        //   282: ifne            327
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: aload_0        
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload           5
        //   302: aload_2        
        //   303: aload           4
        //   305: iconst_3       
        //   306: anewarray       Ljava/lang/Object;
        //   309: dup_x1         
        //   310: swap           
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_1       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x1         
        //   320: swap           
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_G:([Ljava/lang/Object;)V
        //   327: aload_0        
        //   328: aload           5
        //   330: aload_2        
        //   331: iconst_2       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x1         
        //   336: swap           
        //   337: iconst_1       
        //   338: swap           
        //   339: aastore        
        //   340: dup_x1         
        //   341: swap           
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   348: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     128    131    135    Ljava/lang/RuntimeException;
        //  86     168    171    175    Ljava/lang/RuntimeException;
        //  135    176    179    183    Ljava/lang/RuntimeException;
        //  183    221    224    228    Ljava/lang/RuntimeException;
        //  188    285    288    292    Ljava/lang/RuntimeException;
        //  228    293    296    300    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_mi(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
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
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [B
        //    33: astore          6
        //    35: pop            
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    39: lload_2        
        //    40: lxor           
        //    41: lstore_2       
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    45: aload           5
        //    47: aload_0        
        //    48: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    54: pop            
        //    55: istore          7
        //    57: iconst_0       
        //    58: istore          8
        //    60: iload           8
        //    62: aload           6
        //    64: arraylength    
        //    65: if_icmpge       162
        //    68: iload           7
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: iflt            81
        //    76: ifne            178
        //    79: iload           8
        //    81: lload_2        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: ifle            159
        //    87: ifle            114
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           5
        //    99: aload_0        
        //   100: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: pop            
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload_0        
        //   115: aload           5
        //   117: aload           4
        //   119: aload           6
        //   121: iload           8
        //   123: baload         
        //   124: iconst_3       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x1         
        //   129: swap           
        //   130: new             Ljava/lang/Integer;
        //   133: dup_x1         
        //   134: swap           
        //   135: invokespecial   java/lang/Integer.<init>:(I)V
        //   138: iconst_2       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_1       
        //   144: swap           
        //   145: aastore        
        //   146: dup_x1         
        //   147: swap           
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_c:([Ljava/lang/Object;)V
        //   154: iinc            8, 1
        //   157: iload           7
        //   159: ifeq            60
        //   162: aload           5
        //   164: aload_0        
        //   165: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   168: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   171: pop            
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            68
        //   178: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     90     93     97     Ljava/lang/RuntimeException;
        //  79     107    110    114    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_G(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((byte[])array[2]).length) });
    }
    
    public void Vulcan_q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore          7
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       [C
        //    23: astore_2       
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Boolean;
        //    30: astore_3       
        //    31: dup            
        //    32: iconst_4       
        //    33: aaload         
        //    34: checkcast       Ljava/lang/Long;
        //    37: invokevirtual   java/lang/Long.longValue:()J
        //    40: lstore          4
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           4
        //    48: lxor           
        //    49: lstore          4
        //    51: lload           4
        //    53: dup2           
        //    54: ldc2_w          68994986710035
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          86293377638689
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          96260467275340
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifne            184
        //    86: lload           12
        //    88: aload           6
        //    90: aload           7
        //    92: iconst_3       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x1         
        //    97: swap           
        //    98: iconst_2       
        //    99: swap           
        //   100: aastore        
        //   101: dup_x1         
        //   102: swap           
        //   103: iconst_1       
        //   104: swap           
        //   105: aastore        
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: new             Ljava/lang/Long;
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: invokespecial   java/lang/Long.<init>:(J)V
        //   118: iconst_0       
        //   119: swap           
        //   120: aastore        
        //   121: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   124: aload_2        
        //   125: ifnonnull       176
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload           6
        //   138: aload           7
        //   140: iconst_2       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_1       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   157: lload           4
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            350
        //   164: iload           14
        //   166: ifeq            328
        //   169: goto            176
        //   172: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: aload_0        
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           14
        //   186: ifne            301
        //   189: lload           10
        //   191: aload_3        
        //   192: iconst_2       
        //   193: anewarray       Ljava/lang/Object;
        //   196: dup_x1         
        //   197: swap           
        //   198: iconst_1       
        //   199: swap           
        //   200: aastore        
        //   201: dup_x2         
        //   202: dup_x2         
        //   203: pop            
        //   204: new             Ljava/lang/Long;
        //   207: dup_x2         
        //   208: dup_x2         
        //   209: pop            
        //   210: invokespecial   java/lang/Long.<init>:(J)V
        //   213: iconst_0       
        //   214: swap           
        //   215: aastore        
        //   216: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   219: ifeq            293
        //   222: goto            229
        //   225: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: aload_0        
        //   230: aload           6
        //   232: aload           7
        //   234: lload           8
        //   236: aload_2        
        //   237: iconst_4       
        //   238: anewarray       Ljava/lang/Object;
        //   241: dup_x1         
        //   242: swap           
        //   243: iconst_3       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: new             Ljava/lang/Long;
        //   252: dup_x2         
        //   253: dup_x2         
        //   254: pop            
        //   255: invokespecial   java/lang/Long.<init>:(J)V
        //   258: iconst_2       
        //   259: swap           
        //   260: aastore        
        //   261: dup_x1         
        //   262: swap           
        //   263: iconst_1       
        //   264: swap           
        //   265: aastore        
        //   266: dup_x1         
        //   267: swap           
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_Q:([Ljava/lang/Object;)V
        //   274: lload           4
        //   276: lconst_0       
        //   277: lcmp           
        //   278: iflt            350
        //   281: iload           14
        //   283: ifeq            328
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload_0        
        //   294: goto            301
        //   297: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: aload           6
        //   303: aload           7
        //   305: aload_2        
        //   306: iconst_3       
        //   307: anewarray       Ljava/lang/Object;
        //   310: dup_x1         
        //   311: swap           
        //   312: iconst_2       
        //   313: swap           
        //   314: aastore        
        //   315: dup_x1         
        //   316: swap           
        //   317: iconst_1       
        //   318: swap           
        //   319: aastore        
        //   320: dup_x1         
        //   321: swap           
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_V:([Ljava/lang/Object;)V
        //   328: aload_0        
        //   329: aload           6
        //   331: aload           7
        //   333: iconst_2       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x1         
        //   338: swap           
        //   339: iconst_1       
        //   340: swap           
        //   341: aastore        
        //   342: dup_x1         
        //   343: swap           
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   350: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     128    131    135    Ljava/lang/RuntimeException;
        //  86     169    172    176    Ljava/lang/RuntimeException;
        //  135    177    180    184    Ljava/lang/RuntimeException;
        //  184    222    225    229    Ljava/lang/RuntimeException;
        //  189    286    289    293    Ljava/lang/RuntimeException;
        //  229    294    297    301    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_Q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          6
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [C
        //    33: astore_3       
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    38: lload           4
        //    40: lxor           
        //    41: lstore          4
        //    43: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    46: aload_2        
        //    47: aload_0        
        //    48: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    54: pop            
        //    55: istore          7
        //    57: iconst_0       
        //    58: istore          8
        //    60: iload           8
        //    62: aload_3        
        //    63: arraylength    
        //    64: if_icmpge       160
        //    67: iload           7
        //    69: lload           4
        //    71: lconst_0       
        //    72: lcmp           
        //    73: iflt            81
        //    76: ifne            176
        //    79: iload           8
        //    81: lload           4
        //    83: lconst_0       
        //    84: lcmp           
        //    85: ifle            157
        //    88: ifle            114
        //    91: goto            98
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: aload_2        
        //    99: aload_0        
        //   100: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: pop            
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload_0        
        //   115: aload_2        
        //   116: aload           6
        //   118: aload_3        
        //   119: iload           8
        //   121: caload         
        //   122: iconst_3       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x1         
        //   127: swap           
        //   128: new             Ljava/lang/Integer;
        //   131: dup_x1         
        //   132: swap           
        //   133: invokespecial   java/lang/Integer.<init>:(I)V
        //   136: iconst_2       
        //   137: swap           
        //   138: aastore        
        //   139: dup_x1         
        //   140: swap           
        //   141: iconst_1       
        //   142: swap           
        //   143: aastore        
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_w0:([Ljava/lang/Object;)V
        //   152: iinc            8, 1
        //   155: iload           7
        //   157: ifeq            60
        //   160: aload_2        
        //   161: aload_0        
        //   162: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   165: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   168: pop            
        //   169: lload           4
        //   171: lconst_0       
        //   172: lcmp           
        //   173: ifle            67
        //   176: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  67     91     94     98     Ljava/lang/RuntimeException;
        //  79     107    110    114    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_V(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((char[])array[2]).length) });
    }
    
    public void Vulcan_I(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          7
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [D
        //    33: astore          6
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore_3       
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           4
        //    48: lxor           
        //    49: lstore          4
        //    51: lload           4
        //    53: dup2           
        //    54: ldc2_w          14669850512967
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          5196894752652
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          22678699333930
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifne            183
        //    86: lload           12
        //    88: aload_2        
        //    89: aload           7
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload           6
        //   125: ifnonnull       175
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload_2        
        //   137: aload           7
        //   139: iconst_2       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   156: lload           4
        //   158: lconst_0       
        //   159: lcmp           
        //   160: ifle            348
        //   163: iload           14
        //   165: ifeq            327
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iload           14
        //   185: ifne            300
        //   188: lload           8
        //   190: aload_3        
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            292
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: lload           10
        //   231: aload_2        
        //   232: aload           7
        //   234: aload           6
        //   236: iconst_4       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup_x1         
        //   241: swap           
        //   242: iconst_3       
        //   243: swap           
        //   244: aastore        
        //   245: dup_x1         
        //   246: swap           
        //   247: iconst_2       
        //   248: swap           
        //   249: aastore        
        //   250: dup_x1         
        //   251: swap           
        //   252: iconst_1       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: new             Ljava/lang/Long;
        //   261: dup_x2         
        //   262: dup_x2         
        //   263: pop            
        //   264: invokespecial   java/lang/Long.<init>:(J)V
        //   267: iconst_0       
        //   268: swap           
        //   269: aastore        
        //   270: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_F:([Ljava/lang/Object;)V
        //   273: lload           4
        //   275: lconst_0       
        //   276: lcmp           
        //   277: iflt            348
        //   280: iload           14
        //   282: ifeq            327
        //   285: goto            292
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: aload_0        
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload_2        
        //   301: aload           7
        //   303: aload           6
        //   305: iconst_3       
        //   306: anewarray       Ljava/lang/Object;
        //   309: dup_x1         
        //   310: swap           
        //   311: iconst_2       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_1       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x1         
        //   320: swap           
        //   321: iconst_0       
        //   322: swap           
        //   323: aastore        
        //   324: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_M:([Ljava/lang/Object;)V
        //   327: aload_0        
        //   328: aload_2        
        //   329: aload           7
        //   331: iconst_2       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x1         
        //   336: swap           
        //   337: iconst_1       
        //   338: swap           
        //   339: aastore        
        //   340: dup_x1         
        //   341: swap           
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   348: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     128    131    135    Ljava/lang/RuntimeException;
        //  86     168    171    175    Ljava/lang/RuntimeException;
        //  135    176    179    183    Ljava/lang/RuntimeException;
        //  183    221    224    228    Ljava/lang/RuntimeException;
        //  188    285    288    292    Ljava/lang/RuntimeException;
        //  228    293    296    300    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_F(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/StringBuffer;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          6
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [D
        //    33: astore          5
        //    35: pop            
        //    36: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    39: lload_2        
        //    40: lxor           
        //    41: lstore_2       
        //    42: aload           4
        //    44: aload_0        
        //    45: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    48: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    51: pop            
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    55: iconst_0       
        //    56: istore          8
        //    58: istore          7
        //    60: iload           8
        //    62: aload           5
        //    64: arraylength    
        //    65: if_icmpge       164
        //    68: iload           7
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: ifle            81
        //    76: ifeq            180
        //    79: iload           8
        //    81: lload_2        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: ifle            161
        //    87: ifle            114
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           4
        //    99: aload_0        
        //   100: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   103: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   106: pop            
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload_0        
        //   115: aload           4
        //   117: aload           6
        //   119: aload           5
        //   121: iload           8
        //   123: daload         
        //   124: iconst_3       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x2         
        //   129: dup_x2         
        //   130: pop            
        //   131: new             Ljava/lang/Double;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokespecial   java/lang/Double.<init>:(D)V
        //   140: iconst_2       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_k:([Ljava/lang/Object;)V
        //   156: iinc            8, 1
        //   159: iload           7
        //   161: ifne            60
        //   164: aload           4
        //   166: aload_0        
        //   167: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   170: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   173: pop            
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: iflt            68
        //   180: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     90     93     97     Ljava/lang/RuntimeException;
        //  79     107    110    114    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_M(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((double[])array[2]).length) });
    }
    
    public void Vulcan_Dq(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/String;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [F
        //    33: astore          7
        //    35: dup            
        //    36: iconst_4       
        //    37: aaload         
        //    38: checkcast       Ljava/lang/Boolean;
        //    41: astore          6
        //    43: pop            
        //    44: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    47: lload_2        
        //    48: lxor           
        //    49: lstore_2       
        //    50: lload_2        
        //    51: dup2           
        //    52: ldc2_w          865515763030
        //    55: lxor           
        //    56: dup2           
        //    57: bipush          16
        //    59: lushr          
        //    60: lstore          8
        //    62: dup2           
        //    63: bipush          48
        //    65: lshl           
        //    66: bipush          48
        //    68: lushr          
        //    69: l2i            
        //    70: istore          10
        //    72: pop2           
        //    73: dup2           
        //    74: ldc2_w          64997611442997
        //    77: lxor           
        //    78: lstore          11
        //    80: dup2           
        //    81: ldc2_w          38391427187800
        //    84: lxor           
        //    85: lstore          13
        //    87: pop2           
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    91: istore          15
        //    93: aload_0        
        //    94: iload           15
        //    96: ifeq            197
        //    99: lload           13
        //   101: aload           5
        //   103: aload           4
        //   105: iconst_3       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: iconst_2       
        //   112: swap           
        //   113: aastore        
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
        //   134: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   137: aload           7
        //   139: ifnonnull       189
        //   142: goto            149
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: aload_0        
        //   150: aload           5
        //   152: aload           4
        //   154: iconst_2       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   171: lload_2        
        //   172: lconst_0       
        //   173: lcmp           
        //   174: ifle            381
        //   177: iload           15
        //   179: ifne            359
        //   182: goto            189
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload_0        
        //   190: goto            197
        //   193: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: iload           15
        //   199: ifeq            331
        //   202: lload           11
        //   204: aload           6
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
        //   230: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   233: ifeq            323
        //   236: goto            243
        //   239: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: aload_0        
        //   244: aload           5
        //   246: aload           4
        //   248: lload           8
        //   250: aload           7
        //   252: iload           10
        //   254: i2c            
        //   255: iconst_5       
        //   256: anewarray       Ljava/lang/Object;
        //   259: dup_x1         
        //   260: swap           
        //   261: new             Ljava/lang/Integer;
        //   264: dup_x1         
        //   265: swap           
        //   266: invokespecial   java/lang/Integer.<init>:(I)V
        //   269: iconst_4       
        //   270: swap           
        //   271: aastore        
        //   272: dup_x1         
        //   273: swap           
        //   274: iconst_3       
        //   275: swap           
        //   276: aastore        
        //   277: dup_x2         
        //   278: dup_x2         
        //   279: pop            
        //   280: new             Ljava/lang/Long;
        //   283: dup_x2         
        //   284: dup_x2         
        //   285: pop            
        //   286: invokespecial   java/lang/Long.<init>:(J)V
        //   289: iconst_2       
        //   290: swap           
        //   291: aastore        
        //   292: dup_x1         
        //   293: swap           
        //   294: iconst_1       
        //   295: swap           
        //   296: aastore        
        //   297: dup_x1         
        //   298: swap           
        //   299: iconst_0       
        //   300: swap           
        //   301: aastore        
        //   302: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)V
        //   305: lload_2        
        //   306: lconst_0       
        //   307: lcmp           
        //   308: ifle            381
        //   311: iload           15
        //   313: ifne            359
        //   316: goto            323
        //   319: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: aload_0        
        //   324: goto            331
        //   327: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: aload           5
        //   333: aload           4
        //   335: aload           7
        //   337: iconst_3       
        //   338: anewarray       Ljava/lang/Object;
        //   341: dup_x1         
        //   342: swap           
        //   343: iconst_2       
        //   344: swap           
        //   345: aastore        
        //   346: dup_x1         
        //   347: swap           
        //   348: iconst_1       
        //   349: swap           
        //   350: aastore        
        //   351: dup_x1         
        //   352: swap           
        //   353: iconst_0       
        //   354: swap           
        //   355: aastore        
        //   356: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_s:([Ljava/lang/Object;)V
        //   359: aload_0        
        //   360: aload           5
        //   362: aload           4
        //   364: iconst_2       
        //   365: anewarray       Ljava/lang/Object;
        //   368: dup_x1         
        //   369: swap           
        //   370: iconst_1       
        //   371: swap           
        //   372: aastore        
        //   373: dup_x1         
        //   374: swap           
        //   375: iconst_0       
        //   376: swap           
        //   377: aastore        
        //   378: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   381: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  93     142    145    149    Ljava/lang/RuntimeException;
        //  99     182    185    189    Ljava/lang/RuntimeException;
        //  149    190    193    197    Ljava/lang/RuntimeException;
        //  197    236    239    243    Ljava/lang/RuntimeException;
        //  202    316    319    323    Ljava/lang/RuntimeException;
        //  243    324    327    331    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0149:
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
    
    protected void Vulcan_A(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          7
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [F
        //    33: astore_2       
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Integer;
        //    40: invokevirtual   java/lang/Integer.intValue:()I
        //    43: istore          4
        //    45: pop            
        //    46: lload           5
        //    48: bipush          16
        //    50: lshl           
        //    51: iload           4
        //    53: i2l            
        //    54: bipush          48
        //    56: lshl           
        //    57: bipush          48
        //    59: lushr          
        //    60: lor            
        //    61: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    64: lxor           
        //    65: lstore          8
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    70: aload_3        
        //    71: aload_0        
        //    72: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    75: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    78: pop            
        //    79: istore          10
        //    81: iconst_0       
        //    82: istore          11
        //    84: iload           11
        //    86: aload_2        
        //    87: arraylength    
        //    88: if_icmpge       182
        //    91: iload           10
        //    93: iload           4
        //    95: iflt            103
        //    98: ifne            196
        //   101: iload           11
        //   103: lload           5
        //   105: lconst_0       
        //   106: lcmp           
        //   107: ifle            179
        //   110: ifle            136
        //   113: goto            120
        //   116: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_3        
        //   121: aload_0        
        //   122: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   125: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   128: pop            
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_0        
        //   137: aload_3        
        //   138: aload           7
        //   140: aload_2        
        //   141: iload           11
        //   143: faload         
        //   144: iconst_3       
        //   145: anewarray       Ljava/lang/Object;
        //   148: dup_x1         
        //   149: swap           
        //   150: new             Ljava/lang/Boolean;
        //   153: dup_x1         
        //   154: swap           
        //   155: invokespecial   java/lang/Float.<init>:(F)V
        //   158: iconst_2       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x1         
        //   162: swap           
        //   163: iconst_1       
        //   164: swap           
        //   165: aastore        
        //   166: dup_x1         
        //   167: swap           
        //   168: iconst_0       
        //   169: swap           
        //   170: aastore        
        //   171: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_zU:([Ljava/lang/Object;)V
        //   174: iinc            11, 1
        //   177: iload           10
        //   179: ifeq            84
        //   182: aload_3        
        //   183: aload_0        
        //   184: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   187: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   190: pop            
        //   191: iload           4
        //   193: ifle            91
        //   196: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  91     113    116    120    Ljava/lang/RuntimeException;
        //  101    129    132    136    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0103:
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
    
    protected void Vulcan_s(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((float[])array[2]).length) });
    }
    
    public void Vulcan_y(final Object[] p0) {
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
        //    15: checkcast       Ljava/lang/StringBuffer;
        //    18: astore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          6
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       [Z
        //    33: astore_2       
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Boolean;
        //    40: astore          7
        //    42: pop            
        //    43: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    46: lload           4
        //    48: lxor           
        //    49: lstore          4
        //    51: lload           4
        //    53: dup2           
        //    54: ldc2_w          36723816751640
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          1546006741175
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          27007455139802
        //    71: lxor           
        //    72: lstore          12
        //    74: pop2           
        //    75: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    78: istore          14
        //    80: aload_0        
        //    81: iload           14
        //    83: ifeq            182
        //    86: lload           12
        //    88: aload_3        
        //    89: aload           6
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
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
        //   120: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l2:([Ljava/lang/Object;)V
        //   123: aload_2        
        //   124: ifnonnull       174
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: aload_3        
        //   136: aload           6
        //   138: iconst_2       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_1       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x1         
        //   148: swap           
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_l:([Ljava/lang/Object;)V
        //   155: lload           4
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            346
        //   162: iload           14
        //   164: ifne            325
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: aload_0        
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           14
        //   184: ifeq            299
        //   187: lload           10
        //   189: aload           7
        //   191: iconst_2       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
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
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_A:([Ljava/lang/Object;)Z
        //   218: ifeq            291
        //   221: goto            228
        //   224: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: lload           8
        //   231: aload_3        
        //   232: aload           6
        //   234: aload_2        
        //   235: iconst_4       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x1         
        //   240: swap           
        //   241: iconst_3       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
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
        //   269: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_cQ:([Ljava/lang/Object;)V
        //   272: lload           4
        //   274: lconst_0       
        //   275: lcmp           
        //   276: ifle            346
        //   279: iload           14
        //   281: ifne            325
        //   284: goto            291
        //   287: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: aload_0        
        //   292: goto            299
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: aload_3        
        //   300: aload           6
        //   302: aload_2        
        //   303: iconst_3       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x1         
        //   308: swap           
        //   309: iconst_2       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_1       
        //   315: swap           
        //   316: aastore        
        //   317: dup_x1         
        //   318: swap           
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_cS:([Ljava/lang/Object;)V
        //   325: aload_0        
        //   326: aload_3        
        //   327: aload           6
        //   329: iconst_2       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x1         
        //   334: swap           
        //   335: iconst_1       
        //   336: swap           
        //   337: aastore        
        //   338: dup_x1         
        //   339: swap           
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_f:([Ljava/lang/Object;)V
        //   346: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     127    130    134    Ljava/lang/RuntimeException;
        //  86     167    170    174    Ljava/lang/RuntimeException;
        //  134    175    178    182    Ljava/lang/RuntimeException;
        //  182    221    224    228    Ljava/lang/RuntimeException;
        //  187    284    287    291    Ljava/lang/RuntimeException;
        //  228    292    295    299    Ljava/lang/RuntimeException;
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
    
    protected void Vulcan_cQ(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/StringBuffer;
        //    17: astore          6
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       [Z
        //    32: astore          5
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_Qz.a:J
        //    38: lload_3        
        //    39: lxor           
        //    40: lstore_3       
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_j:()I
        //    44: aload           6
        //    46: aload_0        
        //    47: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_o:Ljava/lang/String;
        //    50: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    53: pop            
        //    54: istore          7
        //    56: iconst_0       
        //    57: istore          8
        //    59: iload           8
        //    61: aload           5
        //    63: arraylength    
        //    64: if_icmpge       160
        //    67: iload           7
        //    69: lload_3        
        //    70: lconst_0       
        //    71: lcmp           
        //    72: ifle            80
        //    75: ifne            176
        //    78: iload           8
        //    80: lload_3        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: ifle            157
        //    86: ifle            113
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: aload           6
        //    98: aload_0        
        //    99: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_O:Ljava/lang/String;
        //   102: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   105: pop            
        //   106: goto            113
        //   109: invokestatic    ac/vulcan/anticheat/Vulcan_Qz.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload_0        
        //   114: aload           6
        //   116: aload_2        
        //   117: aload           5
        //   119: iload           8
        //   121: baload         
        //   122: iconst_3       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x1         
        //   127: swap           
        //   128: new             Ljava/lang/Boolean;
        //   131: dup_x1         
        //   132: swap           
        //   133: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   136: iconst_2       
        //   137: swap           
        //   138: aastore        
        //   139: dup_x1         
        //   140: swap           
        //   141: iconst_1       
        //   142: swap           
        //   143: aastore        
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_dB:([Ljava/lang/Object;)V
        //   152: iinc            8, 1
        //   155: iload           7
        //   157: ifeq            59
        //   160: aload           6
        //   162: aload_0        
        //   163: getfield        ac/vulcan/anticheat/Vulcan_Qz.Vulcan_L:Ljava/lang/String;
        //   166: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   169: pop            
        //   170: lload_3        
        //   171: lconst_0       
        //   172: lcmp           
        //   173: iflt            67
        //   176: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  67     89     92     96     Ljava/lang/RuntimeException;
        //  78     106    109    113    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0080:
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
    
    protected void Vulcan_cS(final Object[] array) {
        this.Vulcan_uW(new Object[] { array[0], array[1], new Integer(((boolean[])array[2]).length) });
    }
    
    protected void Vulcan_xk(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final Object o = array[2];
        final long n2;
        final long n = n2 = (Vulcan_Qz.a ^ longValue);
        final long value = n2 ^ 0x7039F0F98305L;
        final long value2 = n2 ^ 0x6F4F276093D4L;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0220: {
            int n3 = 0;
            Label_0162: {
                Label_0107: {
                    Label_0084: {
                        Vulcan_Qz vulcan_Qz = null;
                        Label_0076: {
                            try {
                                final Object o2 = this;
                                vulcan_Qz = this;
                                if (vulcan_j != 0) {
                                    break Label_0084;
                                }
                                final boolean b = this.Vulcan_C;
                                if (b) {
                                    break Label_0076;
                                }
                                return;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                final boolean b = this.Vulcan_C;
                                if (!b) {
                                    return;
                                }
                                final Object o2 = vulcan_Qz = (Vulcan_Qz)o;
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (n <= 0L || vulcan_j != 0) {
                                break Label_0107;
                            }
                            if (vulcan_Qz == null) {
                                return;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    final Object o2 = o;
                    try {
                        Vulcan_Rb(new Object[] { o2, new Long(value) });
                        n3 = vulcan_j;
                        if (n < 0L) {
                            break Label_0220;
                        }
                        if (n3 != 0) {
                            break Label_0220;
                        }
                        final Vulcan_Qz vulcan_Qz2 = this;
                        final boolean b2 = vulcan_Qz2.Vulcan_A;
                        if (b2) {
                            break Label_0162;
                        }
                        break Label_0220;
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    final Vulcan_Qz vulcan_Qz2 = this;
                    final boolean b2 = vulcan_Qz2.Vulcan_A;
                    if (!b2) {
                        break Label_0220;
                    }
                    sb.append(this.Vulcan_Z(new Object[] { ((Vulcan_Qz)o).getClass(), new Long(value2) }));
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            try {
                if (n > 0L) {
                    if (n3 != 0) {
                        sb.append(((Vulcan_Qz)o).getClass().getName());
                    }
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
    }
    
    protected void Vulcan_xe(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final long longValue = (long)array[1];
        final Object o = array[2];
        final long value = Vulcan_Qz.a ^ longValue ^ 0x3D9FD71AD143L;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Object o2 = null;
        Label_0096: {
            Label_0079: {
                Vulcan_Qz vulcan_Qz = null;
                Label_0070: {
                    try {
                        o2 = this;
                        vulcan_Qz = this;
                        if (vulcan_p == 0) {
                            break Label_0079;
                        }
                        final int n = 0;
                        final Object[] array2 = new Object[n];
                        final boolean b = this.Vulcan_F(array2);
                        if (b) {
                            break Label_0070;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n = 0;
                        final Object[] array2 = new Object[n];
                        final boolean b = this.Vulcan_F(array2);
                        if (!b) {
                            return;
                        }
                        o2 = (vulcan_Qz = (Vulcan_Qz)o);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_p == 0) {
                        break Label_0096;
                    }
                    if (vulcan_Qz == null) {
                        return;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            o2 = o;
        }
        Vulcan_Rb(new Object[] { o2, new Long(value) });
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(o)));
    }
    
    protected void Vulcan_mv(final Object[] array) {
        ((StringBuffer)array[0]).append(this.Vulcan_Z);
    }
    
    protected void Vulcan_C(final Object[] array) {
        ((StringBuffer)array[0]).append(this.Vulcan_r);
    }
    
    protected void Vulcan_l(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        sb.append(this.Vulcan_b);
    }
    
    protected void Vulcan_E(final Object[] array) {
        ((StringBuffer)array[0]).append(this.Vulcan_v);
    }
    
    protected void Vulcan_l2(final Object[] array) {
        final long longValue = (long)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final String str = (String)array[2];
        final long n = Vulcan_Qz.a ^ longValue;
        Label_0052: {
            try {
                if (!this.Vulcan_B) {
                    return;
                }
                final String s = str;
                if (s != null) {
                    break Label_0052;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final String s = str;
                if (s != null) {
                    sb.append(str);
                    sb.append(this.Vulcan_p);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    protected void Vulcan_f(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        this.Vulcan_E(new Object[] { sb });
    }
    
    protected void Vulcan_uW(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        sb.append(this.Vulcan_U);
        sb.append(intValue);
        sb.append(this.Vulcan_Q);
    }
    
    protected boolean Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final Boolean b = (Boolean)array[1];
        final long n = Vulcan_Qz.a ^ longValue;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0048: {
            Boolean b2;
            try {
                final Boolean b3;
                b2 = (b3 = b);
                if (vulcan_j != 0) {
                    return b3;
                }
                if (b2 == null) {
                    break Label_0048;
                }
                break Label_0048;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b2 == null) {
                    return this.Vulcan_h;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return b;
    }
    
    protected String Vulcan_Z(final Object[] array) {
        return Vulcan_H.Vulcan_m(new Object[] { new Long(Vulcan_Qz.a ^ (long)array[1] ^ 0x24ACB37BFA17L), array[0] });
    }
    
    protected boolean Vulcan_l(final Object[] array) {
        return this.Vulcan_C;
    }
    
    protected void Vulcan_h(final Object[] array) {
        this.Vulcan_C = (boolean)array[0];
    }
    
    protected boolean Vulcan_m(final Object[] array) {
        return this.Vulcan_A;
    }
    
    protected boolean Vulcan_d(final Object[] array) {
        return this.Vulcan_A;
    }
    
    protected void Vulcan_HE(final Object[] array) {
        this.Vulcan_A = (boolean)array[0];
    }
    
    protected void Vulcan_U(final Object[] array) {
        this.Vulcan_A = (boolean)array[0];
    }
    
    protected boolean Vulcan_F(final Object[] array) {
        return this.Vulcan_u;
    }
    
    protected void Vulcan__(final Object[] array) {
        this.Vulcan_u = (boolean)array[0];
    }
    
    protected boolean Vulcan_S(final Object[] array) {
        return this.Vulcan_B;
    }
    
    protected void Vulcan_b(final Object[] array) {
        this.Vulcan_B = (boolean)array[0];
    }
    
    protected boolean Vulcan_f(final Object[] array) {
        return this.Vulcan_h;
    }
    
    protected void Vulcan_HZ(final Object[] array) {
        this.Vulcan_h = (boolean)array[0];
    }
    
    protected boolean Vulcan_L(final Object[] array) {
        return this.Vulcan_f;
    }
    
    protected void Vulcan_X(final Object[] array) {
        this.Vulcan_f = (boolean)array[0];
    }
    
    protected String Vulcan_B(final Object[] array) {
        return this.Vulcan_o;
    }
    
    protected void Vulcan_t(final Object[] array) {
        String vulcan_o = (String)array[0];
        ((Long)array[1]).longValue();
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0047: {
            try {
                if (vulcan_p == 0) {
                    return;
                }
                if (vulcan_o != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_o = "";
        }
        this.Vulcan_o = vulcan_o;
    }
    
    protected String Vulcan__(final Object[] array) {
        return this.Vulcan_L;
    }
    
    protected void Vulcan_R(final Object[] array) {
        String vulcan_L = (String)array[0];
        ((Long)array[1]).longValue();
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0047: {
            try {
                if (vulcan_j != 0) {
                    return;
                }
                if (vulcan_L != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_L = "";
        }
        this.Vulcan_L = vulcan_L;
    }
    
    protected String Vulcan_M(final Object[] array) {
        return this.Vulcan_O;
    }
    
    protected void Vulcan_BB(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_O = (String)array[1];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0047: {
            try {
                if (vulcan_j != 0) {
                    return;
                }
                if (vulcan_O != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_O = "";
        }
        this.Vulcan_O = vulcan_O;
    }
    
    protected String Vulcan_X(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    protected void Vulcan_Bb(final Object[] array) {
        String vulcan_Z = (String)array[0];
        if ((long)array[1] >= 0L) {
            if (vulcan_Z == null) {
                vulcan_Z = "";
            }
            this.Vulcan_Z = vulcan_Z;
        }
    }
    
    protected String Vulcan_S(final Object[] array) {
        return this.Vulcan_r;
    }
    
    protected void Vulcan_B(final Object[] array) {
        String vulcan_r = (String)array[0];
        if ((long)array[1] > 0L) {
            if (vulcan_r == null) {
                vulcan_r = "";
            }
            this.Vulcan_r = vulcan_r;
        }
    }
    
    protected String Vulcan_e(final Object[] array) {
        return this.Vulcan_p;
    }
    
    protected void Vulcan_r(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_p = (String)array[1];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0044: {
            try {
                if (vulcan_j != 0) {
                    return;
                }
                if (vulcan_p != null) {
                    break Label_0044;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_p = "";
        }
        this.Vulcan_p = vulcan_p;
    }
    
    protected String Vulcan_U(final Object[] array) {
        return this.Vulcan_v;
    }
    
    protected void Vulcan_Bk(final Object[] array) {
        final long longValue = (long)array[0];
        String vulcan_v = (String)array[1];
        if (longValue > 0L) {
            if (vulcan_v == null) {
                vulcan_v = "";
            }
            this.Vulcan_v = vulcan_v;
        }
    }
    
    protected boolean Vulcan_n(final Object[] array) {
        return this.Vulcan_M;
    }
    
    protected void Vulcan_H4(final Object[] array) {
        this.Vulcan_M = (boolean)array[0];
    }
    
    protected boolean Vulcan_i(final Object[] array) {
        return this.Vulcan_X;
    }
    
    protected void Vulcan_H(final Object[] array) {
        this.Vulcan_X = (boolean)array[0];
    }
    
    protected String Vulcan_g(final Object[] array) {
        return this.Vulcan_b;
    }
    
    protected void Vulcan_BR(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_b = (String)array[1];
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0044: {
            try {
                if (vulcan_p == 0) {
                    return;
                }
                if (vulcan_b != null) {
                    break Label_0044;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_b = "";
        }
        this.Vulcan_b = vulcan_b;
    }
    
    protected String Vulcan_N(final Object[] array) {
        return this.Vulcan_U;
    }
    
    protected void Vulcan_Bv(final Object[] array) {
        String vulcan_U = (String)array[0];
        ((Long)array[1]).longValue();
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0047: {
            try {
                if (vulcan_p == 0) {
                    return;
                }
                if (vulcan_U != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_U = "";
        }
        this.Vulcan_U = vulcan_U;
    }
    
    protected String Vulcan_Q(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    protected void Vulcan_BE(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_Q = (String)array[1];
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0047: {
            try {
                if (vulcan_p == 0) {
                    return;
                }
                if (vulcan_Q != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_Q = "";
        }
        this.Vulcan_Q = vulcan_Q;
    }
    
    protected String Vulcan_q(final Object[] array) {
        return this.Vulcan_z;
    }
    
    protected void Vulcan_Bs(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_z = (String)array[1];
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Label_0047: {
            try {
                if (vulcan_j != 0) {
                    return;
                }
                if (vulcan_z != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_z = "";
        }
        this.Vulcan_z = vulcan_z;
    }
    
    protected String Vulcan_h(final Object[] array) {
        return this.Vulcan_g;
    }
    
    protected void Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        String vulcan_g = (String)array[1];
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Label_0047: {
            try {
                if (vulcan_p == 0) {
                    return;
                }
                if (vulcan_g != null) {
                    break Label_0047;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_g = "";
        }
        this.Vulcan_g = vulcan_g;
    }
    
    static {
        a = Vulcan_a.a(-1145428900720001355L, -3459565747062769093L, null).a(232491286391797L);
        final String[] c2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "QDqK)\n\u0006QYm] \t").length();
        int char1 = 6;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 59);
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
                        final char c3 = charArray[n3];
                        charArray[n4] = (char)(c3 ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 86;
                            case 1 -> 17;
                            case 2 -> 63;
                            case 3 -> 28;
                            case 4 -> 126;
                            case 5 -> 15;
                            default -> 81;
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
        c = c2;
        Vulcan_T = new Vulcan_Qw();
        Vulcan_F = new Vulcan_QC();
        Vulcan_w = new Vulcan_Qb();
        Vulcan_J = new Vulcan_Qi();
        Vulcan_S = new Vulcan_QW();
        Vulcan_G = new ThreadLocal();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
