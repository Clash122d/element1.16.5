// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.util.Vector;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.ArrayDeque;

public class Vulcan_s_
{
    private final Vulcan_eR Vulcan_L;
    private float Vulcan_E;
    private float Vulcan_F;
    private float Vulcan_A;
    private float Vulcan_C;
    private float Vulcan_z;
    private float Vulcan_w;
    private float Vulcan_p;
    private float Vulcan_S;
    private float Vulcan_Q;
    private float Vulcan_h;
    private float Vulcan_X;
    private float Vulcan_m;
    private float Vulcan_k;
    private float Vulcan_V;
    private float Vulcan_i;
    private float Vulcan_Z;
    private float Vulcan_a;
    private float Vulcan_c;
    private boolean Vulcan_t;
    private boolean Vulcan_q;
    private boolean Vulcan_d;
    private double Vulcan_K;
    private double Vulcan_M;
    private final ArrayDeque Vulcan_H;
    private int Vulcan_P;
    private int Vulcan_J;
    private int Vulcan_O;
    private int Vulcan_u;
    private int Vulcan_Y;
    private int Vulcan_U;
    private static AbstractCheck[] Vulcan_e;
    private static final long a;
    
    public Vulcan_s_(final Vulcan_eR vulcan_L) {
        this.Vulcan_H = new ArrayDeque();
        this.Vulcan_L = vulcan_L;
    }
    
    public void Vulcan_z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_3       
        //    21: dup            
        //    22: iconst_2       
        //    23: aaload         
        //    24: checkcast       Ljava/lang/Long;
        //    27: invokevirtual   java/lang/Long.longValue:()J
        //    30: lstore          4
        //    32: pop            
        //    33: getstatic       me/frep/vulcan/spigot/Vulcan_s_.a:J
        //    36: lload           4
        //    38: lxor           
        //    39: lstore          4
        //    41: lload           4
        //    43: dup2           
        //    44: ldc2_w          117037908697868
        //    47: lxor           
        //    48: lstore          6
        //    50: dup2           
        //    51: ldc2_w          97727838468059
        //    54: lxor           
        //    55: lstore          8
        //    57: pop2           
        //    58: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    61: aload_0        
        //    62: aload_0        
        //    63: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:F
        //    66: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_A:F
        //    69: aload_0        
        //    70: aload_0        
        //    71: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:F
        //    74: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_C:F
        //    77: aload_0        
        //    78: fload_2        
        //    79: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:F
        //    82: astore          10
        //    84: aload_0        
        //    85: fload_3        
        //    86: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:F
        //    89: aload_0        
        //    90: aload_0        
        //    91: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //    94: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_p:F
        //    97: aload_0        
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   102: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_S:F
        //   105: aload_0        
        //   106: fload_2        
        //   107: aload_0        
        //   108: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_A:F
        //   111: fsub           
        //   112: invokestatic    java/lang/Math.abs:(F)F
        //   115: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   118: aload_0        
        //   119: fload_3        
        //   120: aload_0        
        //   121: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_C:F
        //   124: fsub           
        //   125: invokestatic    java/lang/Math.abs:(F)F
        //   128: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   131: aload_0        
        //   132: aload_0        
        //   133: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_h:F
        //   136: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_m:F
        //   139: aload_0        
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Q:F
        //   144: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_X:F
        //   147: aload_0        
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   152: aload_0        
        //   153: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_p:F
        //   156: fsub           
        //   157: invokestatic    java/lang/Math.abs:(F)F
        //   160: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Q:F
        //   163: aload_0        
        //   164: aload_0        
        //   165: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_S:F
        //   172: fsub           
        //   173: invokestatic    java/lang/Math.abs:(F)F
        //   176: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_h:F
        //   179: aload_0        
        //   180: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_M:D
        //   183: d2f            
        //   184: ldc             0.6
        //   186: fmul           
        //   187: ldc             0.2
        //   189: fadd           
        //   190: fstore          11
        //   192: fload           11
        //   194: fload           11
        //   196: fmul           
        //   197: fload           11
        //   199: fmul           
        //   200: ldc             1.2
        //   202: fmul           
        //   203: fstore          12
        //   205: aload_0        
        //   206: aload_0        
        //   207: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   210: fload           12
        //   212: fdiv           
        //   213: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_k:F
        //   216: aload_0        
        //   217: aload_0        
        //   218: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   221: fload           12
        //   223: fdiv           
        //   224: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_V:F
        //   227: aload_0        
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   232: fload           12
        //   234: fdiv           
        //   235: f2i            
        //   236: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:I
        //   239: aload_0        
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   244: fload           12
        //   246: fdiv           
        //   247: f2i            
        //   248: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_U:I
        //   251: aload_0        
        //   252: lload           8
        //   254: iconst_1       
        //   255: anewarray       Ljava/lang/Object;
        //   258: dup_x2         
        //   259: dup_x2         
        //   260: pop            
        //   261: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   264: iconst_0       
        //   265: swap           
        //   266: aastore        
        //   267: invokespecial   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)V
        //   270: ldc             0.512
        //   272: fstore          13
        //   274: ldc             1.073742
        //   276: fstore          14
        //   278: aload_0        
        //   279: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   282: ldc             1.073742
        //   284: fmul           
        //   285: aload_0        
        //   286: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   289: f2d            
        //   290: ldc2_w          0.15
        //   293: dadd           
        //   294: d2f            
        //   295: fadd           
        //   296: fstore          15
        //   298: aload_0        
        //   299: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   302: ldc             1.073742
        //   304: fmul           
        //   305: aload_0        
        //   306: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   309: f2d            
        //   310: ldc2_w          0.15
        //   313: dsub           
        //   314: d2f            
        //   315: fsub           
        //   316: fstore          16
        //   318: aload_0        
        //   319: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   322: fload           16
        //   324: fsub           
        //   325: invokestatic    java/lang/Math.abs:(F)F
        //   328: fstore          17
        //   330: aload_0        
        //   331: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   334: fload           15
        //   336: fsub           
        //   337: invokestatic    java/lang/Math.abs:(F)F
        //   340: fstore          18
        //   342: aload_0        
        //   343: aload_0        
        //   344: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_i:F
        //   347: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_a:F
        //   350: aload_0        
        //   351: aload_0        
        //   352: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Z:F
        //   355: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_c:F
        //   358: aload_0        
        //   359: aload_0        
        //   360: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   363: fload           17
        //   365: fsub           
        //   366: invokestatic    java/lang/Math.abs:(F)F
        //   369: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_i:F
        //   372: aload_0        
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //   377: fload           18
        //   379: fsub           
        //   380: invokestatic    java/lang/Math.abs:(F)F
        //   383: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Z:F
        //   386: aload_0        
        //   387: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   390: f2d            
        //   391: ldc2_w          0.1
        //   394: dcmpl          
        //   395: aload           10
        //   397: ifnull          443
        //   400: ifle            465
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: aload_0        
        //   411: aload           10
        //   413: lload           4
        //   415: lconst_0       
        //   416: lcmp           
        //   417: ifle            462
        //   420: ifnull          447
        //   423: goto            430
        //   426: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   429: athrow         
        //   430: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   433: ldc             25.0
        //   435: fcmpg          
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: ifge            465
        //   446: aload_0        
        //   447: lload           6
        //   449: iconst_1       
        //   450: anewarray       Ljava/lang/Object;
        //   453: dup_x2         
        //   454: dup_x2         
        //   455: pop            
        //   456: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   459: iconst_0       
        //   460: swap           
        //   461: aastore        
        //   462: invokespecial   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_k:([Ljava/lang/Object;)V
        //   465: return         
        //    StackMapTable: 00 09 FF 01 96 00 10 07 00 02 07 00 97 02 02 04 04 04 07 00 99 02 02 02 02 02 02 02 02 00 01 07 00 3D 03 4F 07 00 3D 43 07 00 02 48 07 00 3D 43 01 43 07 00 02 FF 00 0E 00 10 07 00 02 07 00 97 02 02 04 04 04 07 00 99 02 02 02 02 02 02 02 02 00 02 07 00 02 07 00 97 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  342    403    406    410    Ljava/lang/RuntimeException;
        //  400    423    426    430    Ljava/lang/RuntimeException;
        //  410    436    439    443    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0410:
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
    
    public boolean Vulcan_b(final Object[] array) {
        final long n = Vulcan_s_.a ^ (long)array[0];
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        int vulcan_P2 = 0;
        Label_0071: {
            int vulcan_P = 0;
            Label_0053: {
                Label_0042: {
                    int n2;
                    try {
                        n2 = (vulcan_P = (vulcan_P2 = this.Vulcan_P));
                        if (vulcan_D == null) {
                            break Label_0053;
                        }
                        if (n2 > 0) {
                            break Label_0042;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n2 <= 0) {
                            return false;
                        }
                        vulcan_P2 = (vulcan_P = this.Vulcan_P);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_D == null) {
                        return vulcan_P2 != 0;
                    }
                    final int n3 = 200;
                    if (vulcan_P < n3) {
                        break Label_0071;
                    }
                    return false;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final int n3 = 200;
                if (vulcan_P >= n3) {
                    return false;
                }
                vulcan_P2 = (true ? 1 : 0);
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_P2 != 0;
        vulcan_P2 = (false ? 1 : 0);
        return vulcan_P2 != 0;
    }
    
    private void Vulcan_T(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_s_.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    21: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    24: iconst_0       
        //    25: anewarray       Ljava/lang/Object;
        //    28: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    31: istore          5
        //    33: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    36: aload_0        
        //    37: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //    40: aload_0        
        //    41: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_p:F
        //    44: fsub           
        //    45: invokestatic    java/lang/Math.abs:(F)F
        //    48: fstore          6
        //    50: astore          4
        //    52: aload_0        
        //    53: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //    56: aload_0        
        //    57: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_S:F
        //    60: fsub           
        //    61: invokestatic    java/lang/Math.abs:(F)F
        //    64: fstore          7
        //    66: fload           6
        //    68: aload_0        
        //    69: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:F
        //    72: fsub           
        //    73: invokestatic    java/lang/Math.abs:(F)F
        //    76: fstore          8
        //    78: fload           7
        //    80: aload_0        
        //    81: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //    84: fsub           
        //    85: invokestatic    java/lang/Math.abs:(F)F
        //    88: fstore          9
        //    90: fload           8
        //    92: f2d            
        //    93: dconst_1       
        //    94: dcmpl          
        //    95: aload           4
        //    97: ifnull          163
        //   100: ifle            156
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: fload           9
        //   112: f2d            
        //   113: dconst_1       
        //   114: dcmpl          
        //   115: aload           4
        //   117: lload_2        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            165
        //   123: ifnull          163
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: ifle            156
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: aload_0        
        //   144: iload           5
        //   146: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_J:I
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //   160: ldc             20.0
        //   162: fcmpg          
        //   163: aload           4
        //   165: ifnull          241
        //   168: ifge            225
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_K:D
        //   182: dconst_0       
        //   183: dcmpg          
        //   184: lload_2        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            241
        //   190: aload           4
        //   192: ifnull          241
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: ifge            225
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: aload_0        
        //   213: iload           5
        //   215: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_O:I
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: aload_0        
        //   226: aload           4
        //   228: ifnull          290
        //   231: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_t:Z
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: ifeq            289
        //   244: aload_0        
        //   245: lload_2        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            290
        //   251: aload           4
        //   253: ifnull          290
        //   256: goto            263
        //   259: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_q:Z
        //   266: ifeq            289
        //   269: goto            276
        //   272: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   275: athrow         
        //   276: aload_0        
        //   277: iload           5
        //   279: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_u:I
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: aload_0        
        //   290: iload           5
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_J:I
        //   296: lload_2        
        //   297: lconst_0       
        //   298: lcmp           
        //   299: ifle            309
        //   302: isub           
        //   303: aload           4
        //   305: ifnull          327
        //   308: iconst_3       
        //   309: if_icmple       330
        //   312: goto            319
        //   315: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   318: athrow         
        //   319: iconst_1       
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: goto            331
        //   330: iconst_0       
        //   331: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_t:Z
        //   334: aload_0        
        //   335: iload           5
        //   337: aload_0        
        //   338: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_O:I
        //   341: lload_2        
        //   342: lconst_0       
        //   343: lcmp           
        //   344: ifle            354
        //   347: isub           
        //   348: aload           4
        //   350: ifnull          372
        //   353: iconst_3       
        //   354: if_icmpge       375
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: iconst_1       
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: goto            376
        //   375: iconst_0       
        //   376: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_q:Z
        //   379: aload_0        
        //   380: iload           5
        //   382: aload_0        
        //   383: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_u:I
        //   386: lload_2        
        //   387: lconst_0       
        //   388: lcmp           
        //   389: iflt            400
        //   392: isub           
        //   393: aload           4
        //   395: ifnull          418
        //   398: bipush          8
        //   400: if_icmpge       421
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: iconst_1       
        //   411: goto            418
        //   414: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   417: athrow         
        //   418: goto            422
        //   421: iconst_0       
        //   422: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_d:Z
        //   425: return         
        //    StackMapTable: 00 30 FF 00 6A 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 01 07 00 3D 03 52 07 00 3D 43 01 45 07 00 3D 03 48 07 00 3D 03 46 01 FF 00 01 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 01 07 00 99 48 07 00 3D 03 53 07 00 3D 43 01 45 07 00 3D 03 48 07 00 3D 03 4B 07 00 3D 43 01 51 07 00 3D 43 07 00 02 48 07 00 3D 03 48 07 00 3D 03 40 07 00 02 FF 00 12 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 03 07 00 02 01 01 45 07 00 3D 43 07 00 02 43 07 00 3D FF 00 03 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01 FF 00 16 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 03 07 00 02 01 01 45 07 00 3D 43 07 00 02 43 07 00 3D FF 00 03 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01 FF 00 17 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 03 07 00 02 01 01 45 07 00 3D 43 07 00 02 43 07 00 3D FF 00 03 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 09 07 00 02 07 00 97 04 07 00 99 01 02 02 02 02 00 02 07 00 02 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  90     103    106    110    Ljava/lang/RuntimeException;
        //  100    126    129    133    Ljava/lang/RuntimeException;
        //  110    136    139    143    Ljava/lang/RuntimeException;
        //  133    149    152    156    Ljava/lang/RuntimeException;
        //  163    171    174    178    Ljava/lang/RuntimeException;
        //  168    195    198    202    Ljava/lang/RuntimeException;
        //  178    205    208    212    Ljava/lang/RuntimeException;
        //  202    218    221    225    Ljava/lang/RuntimeException;
        //  225    234    237    241    Ljava/lang/RuntimeException;
        //  241    256    259    263    Ljava/lang/RuntimeException;
        //  244    269    272    276    Ljava/lang/RuntimeException;
        //  263    282    285    289    Ljava/lang/RuntimeException;
        //  290    312    315    319    Ljava/lang/RuntimeException;
        //  308    320    323    327    Ljava/lang/RuntimeException;
        //  331    357    360    364    Ljava/lang/RuntimeException;
        //  353    365    368    372    Ljava/lang/RuntimeException;
        //  376    403    406    410    Ljava/lang/RuntimeException;
        //  398    411    414    418    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0110:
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
    
    private void Vulcan_k(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_s_.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          10083811439128
        //    23: lxor           
        //    24: dup2           
        //    25: bipush          32
        //    27: lushr          
        //    28: l2i            
        //    29: istore          4
        //    31: dup2           
        //    32: bipush          32
        //    34: lshl           
        //    35: bipush          48
        //    37: lushr          
        //    38: l2i            
        //    39: istore          5
        //    41: dup2           
        //    42: bipush          48
        //    44: lshl           
        //    45: bipush          48
        //    47: lushr          
        //    48: l2i            
        //    49: istore          6
        //    51: pop2           
        //    52: dup2           
        //    53: ldc2_w          86094787408306
        //    56: lxor           
        //    57: lstore          7
        //    59: dup2           
        //    60: ldc2_w          17557354780963
        //    63: lxor           
        //    64: lstore          9
        //    66: pop2           
        //    67: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    70: aload_0        
        //    71: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_w:F
        //    74: f2d            
        //    75: iload           4
        //    77: dup_x2         
        //    78: pop            
        //    79: iload           5
        //    81: dup_x2         
        //    82: pop            
        //    83: aload_0        
        //    84: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_S:F
        //    87: f2d            
        //    88: iload           6
        //    90: i2s            
        //    91: dup_x2         
        //    92: pop            
        //    93: iconst_5       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x2         
        //    98: dup_x2         
        //    99: pop            
        //   100: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   103: iconst_4       
        //   104: swap           
        //   105: aastore        
        //   106: dup_x1         
        //   107: swap           
        //   108: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   111: iconst_3       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   120: iconst_2       
        //   121: swap           
        //   122: aastore        
        //   123: dup_x1         
        //   124: swap           
        //   125: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   128: iconst_1       
        //   129: swap           
        //   130: aastore        
        //   131: dup_x1         
        //   132: swap           
        //   133: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   136: iconst_0       
        //   137: swap           
        //   138: aastore        
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_J:([Ljava/lang/Object;)D
        //   142: d2f            
        //   143: fstore          12
        //   145: ldc2_w          0.8333
        //   148: fload           12
        //   150: f2d            
        //   151: dmul           
        //   152: invokestatic    java/lang/Math.cbrt:(D)D
        //   155: dstore          13
        //   157: ldc2_w          1.666
        //   160: dload           13
        //   162: dmul           
        //   163: ldc2_w          0.3333
        //   166: dsub           
        //   167: dstore          15
        //   169: dload           15
        //   171: ldc2_w          200.0
        //   174: dmul           
        //   175: dstore          17
        //   177: aload_0        
        //   178: dload           17
        //   180: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_K:D
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_H:Ljava/util/ArrayDeque;
        //   187: dload           17
        //   189: d2i            
        //   190: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   193: invokevirtual   java/util/ArrayDeque.add:(Ljava/lang/Object;)Z
        //   196: pop            
        //   197: astore          11
        //   199: aload_0        
        //   200: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_H:Ljava/util/ArrayDeque;
        //   203: invokevirtual   java/util/ArrayDeque.size:()I
        //   206: aload           11
        //   208: ifnull          294
        //   211: bipush          40
        //   213: if_icmpne       336
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload_0        
        //   224: aload_0        
        //   225: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_H:Ljava/util/ArrayDeque;
        //   228: lload           9
        //   230: dup2_x1        
        //   231: pop2           
        //   232: iconst_2       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x1         
        //   237: swap           
        //   238: iconst_1       
        //   239: swap           
        //   240: aastore        
        //   241: dup_x2         
        //   242: dup_x2         
        //   243: pop            
        //   244: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   247: iconst_0       
        //   248: swap           
        //   249: aastore        
        //   250: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_c:([Ljava/lang/Object;)I
        //   253: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_P:I
        //   256: aload_0        
        //   257: aload           11
        //   259: ifnull          330
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: lload           7
        //   271: iconst_1       
        //   272: anewarray       Ljava/lang/Object;
        //   275: dup_x2         
        //   276: dup_x2         
        //   277: pop            
        //   278: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   281: iconst_0       
        //   282: swap           
        //   283: aastore        
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_b:([Ljava/lang/Object;)Z
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: ifeq            329
        //   297: aload_0        
        //   298: getstatic       me/frep/vulcan/spigot/Vulcan__C.Vulcan_e:Ljava/util/Map;
        //   301: aload_0        
        //   302: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_P:I
        //   305: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   308: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   313: checkcast       Ljava/lang/Double;
        //   316: invokevirtual   java/lang/Double.doubleValue:()D
        //   319: putfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_M:D
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_s_.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload_0        
        //   330: getfield        me/frep/vulcan/spigot/Vulcan_s_.Vulcan_H:Ljava/util/ArrayDeque;
        //   333: invokevirtual   java/util/ArrayDeque.clear:()V
        //   336: return         
        //    StackMapTable: 00 0A FF 00 DB 00 0D 07 00 02 07 00 97 04 01 01 01 04 04 07 00 99 02 03 03 03 00 01 07 00 3D 03 69 07 00 3D 43 07 00 02 54 07 00 3D 43 01 5E 07 00 3D 03 40 07 00 02 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  199    216    219    223    Ljava/lang/RuntimeException;
        //  211    262    265    269    Ljava/lang/RuntimeException;
        //  223    287    290    294    Ljava/lang/RuntimeException;
        //  294    322    325    329    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0223:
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
    
    public boolean Vulcan_D(final Object[] array) {
        final long n = Vulcan_s_.a ^ (long)array[0];
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        int vulcan_P2 = 0;
        Label_0070: {
            int vulcan_P = 0;
            Label_0053: {
                Label_0042: {
                    int n2;
                    try {
                        n2 = (vulcan_P = (vulcan_P2 = this.Vulcan_P));
                        if (vulcan_D == null) {
                            break Label_0053;
                        }
                        if (n2 >= 0) {
                            break Label_0042;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n2 < 0) {
                            return false;
                        }
                        vulcan_P2 = (vulcan_P = this.Vulcan_P);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_D == null) {
                        return vulcan_P2 != 0;
                    }
                    final int n3 = 50;
                    if (vulcan_P < n3) {
                        break Label_0070;
                    }
                    return false;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final int n3 = 50;
                if (vulcan_P >= n3) {
                    return false;
                }
                vulcan_P2 = (true ? 1 : 0);
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_P2 != 0;
        vulcan_P2 = (false ? 1 : 0);
        return vulcan_P2 != 0;
    }
    
    public float Vulcan_r(final Object[] array) {
        return new Vector(this.Vulcan_L.Vulcan_p(new Object[0]).Vulcan_Q(new Object[0]), 0.0, this.Vulcan_L.Vulcan_p(new Object[0]).Vulcan_A(new Object[0])).angle(new Vector(-Math.sin(this.Vulcan_E * 3.1415927f / 180.0f) * 1.0 * 0.5, 0.0, Math.cos(this.Vulcan_E * 3.1415927f / 180.0f) * 1.0 * 0.5));
    }
    
    public Vulcan_eR Vulcan_A(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public float Vulcan_E(final Object[] array) {
        return this.Vulcan_E;
    }
    
    public float Vulcan_o(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public float Vulcan_s(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public float Vulcan_F(final Object[] array) {
        return this.Vulcan_C;
    }
    
    public float Vulcan_Y(final Object[] array) {
        return this.Vulcan_z;
    }
    
    public float Vulcan_T(final Object[] array) {
        return this.Vulcan_w;
    }
    
    public float Vulcan_J(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public float Vulcan_L(final Object[] array) {
        return this.Vulcan_S;
    }
    
    public float Vulcan_z(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    public float Vulcan_U(final Object[] array) {
        return this.Vulcan_h;
    }
    
    public float Vulcan_n(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public float Vulcan_q(final Object[] array) {
        return this.Vulcan_m;
    }
    
    public float Vulcan_Q(final Object[] array) {
        return this.Vulcan_k;
    }
    
    public float Vulcan_v(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public float Vulcan_P(final Object[] array) {
        return this.Vulcan_i;
    }
    
    public float Vulcan_D(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    public float Vulcan_w(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public float Vulcan_M(final Object[] array) {
        return this.Vulcan_c;
    }
    
    public boolean Vulcan_c(final Object[] array) {
        return this.Vulcan_t;
    }
    
    public boolean Vulcan_T(final Object[] array) {
        return this.Vulcan_q;
    }
    
    public boolean Vulcan_o(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public double Vulcan_N(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public double Vulcan_F(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public ArrayDeque Vulcan_J(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public int Vulcan_v(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public int Vulcan_Q(final Object[] array) {
        return this.Vulcan_J;
    }
    
    public int Vulcan__(final Object[] array) {
        return this.Vulcan_O;
    }
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_u;
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.Vulcan_Y;
    }
    
    public int Vulcan_o(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public static void Vulcan_M(final AbstractCheck[] vulcan_e) {
        Vulcan_s_.Vulcan_e = vulcan_e;
    }
    
    public static AbstractCheck[] Vulcan_n() {
        return Vulcan_s_.Vulcan_e;
    }
    
    static {
        a = Vulcan_a.a(-1684779919723370723L, -8867825407966023401L, MethodHandles.lookup().lookupClass()).a(249808364642621L);
        if (Vulcan_n() != null) {
            Vulcan_M(new AbstractCheck[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
