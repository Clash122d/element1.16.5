// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import org.bukkit.Effect;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.World;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.util.Vector;

public class Vulcan_F
{
    Vector Vulcan_f;
    Vector Vulcan_y;
    private static String[] Vulcan_j;
    private static final long a;
    
    public Vulcan_F(final Vector vulcan_f, final Vector vulcan_y) {
        this.Vulcan_f = vulcan_f;
        this.Vulcan_y = vulcan_y;
    }
    
    public static boolean Vulcan_r(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/util/Vector;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Lorg/bukkit/util/Vector;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Lorg/bukkit/util/Vector;
        //    21: astore          5
        //    23: dup            
        //    24: iconst_3       
        //    25: aaload         
        //    26: checkcast       Ljava/lang/Long;
        //    29: invokevirtual   java/lang/Long.longValue:()J
        //    32: lstore_3       
        //    33: pop            
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_F.a:J
        //    37: lload_3        
        //    38: lxor           
        //    39: lstore_3       
        //    40: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_t:()[Ljava/lang/String;
        //    43: astore          6
        //    45: aload_1        
        //    46: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    49: aload_2        
        //    50: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    53: dcmpg          
        //    54: aload           6
        //    56: ifnull          108
        //    59: iflt            107
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload_1        
        //    70: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    73: aload           5
        //    75: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    78: dcmpl          
        //    79: aload           6
        //    81: lload_3        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: ifle            120
        //    87: ifnull          118
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: ifle            109
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: iconst_0       
        //   108: ireturn        
        //   109: aload_1        
        //   110: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   113: aload_2        
        //   114: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   117: dcmpg          
        //   118: aload           6
        //   120: ifnull          172
        //   123: iflt            171
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_1        
        //   134: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   137: aload           5
        //   139: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   142: dcmpl          
        //   143: aload           6
        //   145: lload_3        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: ifle            184
        //   151: ifnull          182
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: ifle            173
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iconst_0       
        //   172: ireturn        
        //   173: aload_1        
        //   174: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   177: aload_2        
        //   178: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   181: dcmpg          
        //   182: aload           6
        //   184: ifnull          230
        //   187: iflt            229
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload_1        
        //   198: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   201: aload           5
        //   203: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   206: dcmpl          
        //   207: aload           6
        //   209: ifnull          232
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: ifle            231
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: iconst_0       
        //   230: ireturn        
        //   231: iconst_1       
        //   232: ireturn        
        //    StackMapTable: 00 1D FF 00 41 00 06 07 00 2D 07 00 1B 07 00 1B 04 07 00 1B 07 00 2E 00 01 07 00 19 03 57 07 00 19 43 01 45 07 00 19 03 40 01 00 48 01 FF 00 01 00 06 07 00 2D 07 00 1B 07 00 1B 04 07 00 1B 07 00 2E 00 02 01 07 00 2E 48 07 00 19 03 57 07 00 19 43 01 45 07 00 19 03 40 01 00 48 01 FF 00 01 00 06 07 00 2D 07 00 1B 07 00 1B 04 07 00 1B 07 00 2E 00 02 01 07 00 2E 48 07 00 19 03 51 07 00 19 43 01 45 07 00 19 03 40 01 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  45     62     65     69     Ljava/lang/RuntimeException;
        //  59     90     93     97     Ljava/lang/RuntimeException;
        //  69     100    103    107    Ljava/lang/RuntimeException;
        //  118    126    129    133    Ljava/lang/RuntimeException;
        //  123    154    157    161    Ljava/lang/RuntimeException;
        //  133    164    167    171    Ljava/lang/RuntimeException;
        //  182    190    193    197    Ljava/lang/RuntimeException;
        //  187    212    215    219    Ljava/lang/RuntimeException;
        //  197    222    225    229    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    public Vector Vulcan_u(final Object[] array) {
        return this.Vulcan_f.clone().add(this.Vulcan_y.clone().multiply((double)array[0]));
    }
    
    public boolean Vulcan_b(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/util/Vector;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_F.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_t:()[Ljava/lang/String;
        //    29: aload           4
        //    31: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    34: aload_0        
        //    35: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_f:Lorg/bukkit/util/Vector;
        //    38: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    41: dsub           
        //    42: aload_0        
        //    43: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_y:Lorg/bukkit/util/Vector;
        //    46: invokevirtual   org/bukkit/util/Vector.getX:()D
        //    49: ddiv           
        //    50: dstore          7
        //    52: astore          5
        //    54: aload           4
        //    56: invokevirtual   org/bukkit/util/Vector.getBlockY:()I
        //    59: i2d            
        //    60: aload_0        
        //    61: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_f:Lorg/bukkit/util/Vector;
        //    64: invokevirtual   org/bukkit/util/Vector.getY:()D
        //    67: dload           7
        //    69: aload_0        
        //    70: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_y:Lorg/bukkit/util/Vector;
        //    73: invokevirtual   org/bukkit/util/Vector.getY:()D
        //    76: dmul           
        //    77: dadd           
        //    78: dcmpl          
        //    79: aload           5
        //    81: ifnull          154
        //    84: ifne            153
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: aload           4
        //    96: invokevirtual   org/bukkit/util/Vector.getBlockZ:()I
        //    99: i2d            
        //   100: aload_0        
        //   101: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_f:Lorg/bukkit/util/Vector;
        //   104: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   107: dload           7
        //   109: aload_0        
        //   110: getfield        me/frep/vulcan/spigot/Vulcan_F.Vulcan_y:Lorg/bukkit/util/Vector;
        //   113: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   116: dmul           
        //   117: dadd           
        //   118: dcmpl          
        //   119: aload           5
        //   121: lload_2        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: ifle            156
        //   127: ifnull          154
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifne            153
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: iconst_1       
        //   148: ireturn        
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: iconst_0       
        //   154: aload           5
        //   156: ifnonnull       172
        //   159: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   162: istore          6
        //   164: iinc            6, 1
        //   167: iload           6
        //   169: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   172: ireturn        
        //    StackMapTable: 00 0B FF 00 5A 00 07 07 00 02 07 00 2D 04 07 00 1B 07 00 2E 00 03 00 01 07 00 19 03 66 07 00 19 43 01 45 07 00 19 03 41 07 00 19 03 40 01 FF 00 01 00 07 07 00 02 07 00 2D 04 07 00 1B 07 00 2E 00 03 00 02 01 07 00 2E 4F 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     87     90     94     Ljava/lang/RuntimeException;
        //  84     130    133    137    Ljava/lang/RuntimeException;
        //  94     140    143    147    Ljava/lang/RuntimeException;
        //  137    149    149    153    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    public List Vulcan_N(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final double doubleValue2 = (double)array[2];
        final long n = Vulcan_F.a ^ longValue;
        final String[] vulcan_t = Vulcan_t();
        final ArrayList list = new ArrayList();
        final String[] array2 = vulcan_t;
        double d = 0.0;
        ArrayList list2 = null;
    Label_0105_Outer:
        while (true) {
            while (true) {
                Label_0110: {
                    if (d > doubleValue) {
                        break Label_0110;
                    }
                    list2 = list;
                    if (array2 == null) {
                        break;
                    }
                    list2.add(this.Vulcan_u(new Object[] { d }));
                    d += doubleValue2;
                    if (array2 != null) {
                        continue Label_0105_Outer;
                    }
                }
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        return list2;
    }
    
    public List Vulcan_S(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final double doubleValue2 = (double)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = Vulcan_F.a ^ longValue;
        final String[] vulcan_t = Vulcan_t();
        final ArrayList list = new ArrayList();
        double d = doubleValue;
        final String[] array2 = vulcan_t;
        ArrayList list2 = null;
    Label_0117_Outer:
        while (true) {
            while (true) {
                Label_0122: {
                    if (d > doubleValue2) {
                        break Label_0122;
                    }
                    list2 = list;
                    if (array2 == null) {
                        break;
                    }
                    list2.add(this.Vulcan_u(new Object[] { d }));
                    d += doubleValue3;
                    if (array2 != null) {
                        continue Label_0117_Outer;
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
    
    public List Vulcan_K(final Object[] array) {
        final long longValue = (long)array[0];
        final World world = (World)array[1];
        final double doubleValue = (double)array[2];
        final double doubleValue2 = (double)array[3];
        final long l = Vulcan_F.a ^ longValue ^ 0x38106739B413L;
        Vulcan_t();
        final ArrayList list = new ArrayList();
        ArrayList list2;
        try {
            this.Vulcan_N(new Object[] { doubleValue, l, doubleValue2 }).stream().filter(Vulcan_F::lambda$getBlocks$0).forEach(Vulcan_F::lambda$getBlocks$1);
            list2 = list;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_E(new String[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return list2;
    }
    
    public Vector Vulcan_M(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/util/Vector;
        //    17: astore          9
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Lorg/bukkit/util/Vector;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Double;
        //    32: invokevirtual   java/lang/Double.doubleValue:()D
        //    35: dstore          5
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Double;
        //    43: invokevirtual   java/lang/Double.doubleValue:()D
        //    46: dstore          7
        //    48: pop            
        //    49: getstatic       me/frep/vulcan/spigot/Vulcan_F.a:J
        //    52: lload_3        
        //    53: lxor           
        //    54: lstore_3       
        //    55: lload_3        
        //    56: dup2           
        //    57: ldc2_w          9208490198535
        //    60: lxor           
        //    61: lstore          10
        //    63: dup2           
        //    64: ldc2_w          125451615573881
        //    67: lxor           
        //    68: lstore          12
        //    70: pop2           
        //    71: aload_0        
        //    72: dload           5
        //    74: lload           12
        //    76: dload           7
        //    78: iconst_3       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //    88: iconst_2       
        //    89: swap           
        //    90: aastore        
        //    91: dup_x2         
        //    92: dup_x2         
        //    93: pop            
        //    94: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    97: iconst_1       
        //    98: swap           
        //    99: aastore        
        //   100: dup_x2         
        //   101: dup_x2         
        //   102: pop            
        //   103: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   106: iconst_0       
        //   107: swap           
        //   108: aastore        
        //   109: invokevirtual   me/frep/vulcan/spigot/Vulcan_F.Vulcan_N:([Ljava/lang/Object;)Ljava/util/List;
        //   112: astore          15
        //   114: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_t:()[Ljava/lang/String;
        //   117: aload           15
        //   119: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   124: astore          16
        //   126: astore          14
        //   128: aload           16
        //   130: invokeinterface java/util/Iterator.hasNext:()Z
        //   135: ifeq            224
        //   138: aload           16
        //   140: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   145: checkcast       Lorg/bukkit/util/Vector;
        //   148: astore          17
        //   150: aload           17
        //   152: aload           14
        //   154: lload_3        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: ifle            191
        //   160: ifnull          218
        //   163: aload           9
        //   165: aload_2        
        //   166: lload           10
        //   168: iconst_4       
        //   169: anewarray       Ljava/lang/Object;
        //   172: dup_x2         
        //   173: dup_x2         
        //   174: pop            
        //   175: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   178: iconst_3       
        //   179: swap           
        //   180: aastore        
        //   181: dup_x1         
        //   182: swap           
        //   183: iconst_2       
        //   184: swap           
        //   185: aastore        
        //   186: dup_x1         
        //   187: swap           
        //   188: iconst_1       
        //   189: swap           
        //   190: aastore        
        //   191: dup_x1         
        //   192: swap           
        //   193: iconst_0       
        //   194: swap           
        //   195: aastore        
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_r:([Ljava/lang/Object;)Z
        //   199: ifeq            219
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: aload           17
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: areturn        
        //   219: aload           14
        //   221: ifnonnull       128
        //   224: aconst_null    
        //   225: areturn        
        //    StackMapTable: 00 08 FF 00 80 00 0C 07 00 02 07 00 2D 07 00 1B 04 03 03 07 00 1B 04 04 07 00 2E 07 00 67 07 00 B6 00 00 FF 00 3E 00 0D 07 00 02 07 00 2D 07 00 1B 04 03 03 07 00 1B 04 04 07 00 2E 07 00 67 07 00 B6 07 00 1B 00 02 07 00 1B 07 00 2D 4D 07 00 19 03 44 07 00 19 43 07 00 1B 00 FA 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  150    202    205    209    Ljava/lang/RuntimeException;
        //  163    211    214    218    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0191:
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
    
    public boolean Vulcan_J(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/util/Vector;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          9
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Lorg/bukkit/util/Vector;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore          10
        //    38: dup            
        //    39: iconst_4       
        //    40: aaload         
        //    41: checkcast       Ljava/lang/Integer;
        //    44: invokevirtual   java/lang/Integer.intValue:()I
        //    47: istore_2       
        //    48: dup            
        //    49: iconst_5       
        //    50: aaload         
        //    51: checkcast       Ljava/lang/Double;
        //    54: invokevirtual   java/lang/Double.doubleValue:()D
        //    57: dstore          5
        //    59: dup            
        //    60: bipush          6
        //    62: aaload         
        //    63: checkcast       Ljava/lang/Double;
        //    66: invokevirtual   java/lang/Double.doubleValue:()D
        //    69: dstore          7
        //    71: pop            
        //    72: iload           9
        //    74: i2l            
        //    75: bipush          32
        //    77: lshl           
        //    78: iload           10
        //    80: i2l            
        //    81: bipush          48
        //    83: lshl           
        //    84: bipush          32
        //    86: lushr          
        //    87: lor            
        //    88: iload_2        
        //    89: i2l            
        //    90: bipush          48
        //    92: lshl           
        //    93: bipush          48
        //    95: lushr          
        //    96: lor            
        //    97: getstatic       me/frep/vulcan/spigot/Vulcan_F.a:J
        //   100: lxor           
        //   101: lstore          11
        //   103: lload           11
        //   105: dup2           
        //   106: ldc2_w          88251038108603
        //   109: lxor           
        //   110: lstore          13
        //   112: dup2           
        //   113: ldc2_w          46434870434501
        //   116: lxor           
        //   117: lstore          15
        //   119: pop2           
        //   120: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_t:()[Ljava/lang/String;
        //   123: aload_0        
        //   124: dload           5
        //   126: lload           15
        //   128: dload           7
        //   130: iconst_3       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   140: iconst_2       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x2         
        //   144: dup_x2         
        //   145: pop            
        //   146: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   149: iconst_1       
        //   150: swap           
        //   151: aastore        
        //   152: dup_x2         
        //   153: dup_x2         
        //   154: pop            
        //   155: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   158: iconst_0       
        //   159: swap           
        //   160: aastore        
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_F.Vulcan_N:([Ljava/lang/Object;)Ljava/util/List;
        //   164: astore          18
        //   166: aload           18
        //   168: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   173: astore          19
        //   175: astore          17
        //   177: aload           19
        //   179: invokeinterface java/util/Iterator.hasNext:()Z
        //   184: ifeq            276
        //   187: aload           19
        //   189: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   194: checkcast       Lorg/bukkit/util/Vector;
        //   197: astore          20
        //   199: aload           20
        //   201: aload_3        
        //   202: aload           4
        //   204: lload           13
        //   206: iconst_4       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x2         
        //   211: dup_x2         
        //   212: pop            
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: iconst_3       
        //   217: swap           
        //   218: aastore        
        //   219: dup_x1         
        //   220: swap           
        //   221: iconst_2       
        //   222: swap           
        //   223: aastore        
        //   224: dup_x1         
        //   225: swap           
        //   226: iconst_1       
        //   227: swap           
        //   228: aastore        
        //   229: dup_x1         
        //   230: swap           
        //   231: iconst_0       
        //   232: swap           
        //   233: aastore        
        //   234: invokestatic    me/frep/vulcan/spigot/Vulcan_F.Vulcan_r:([Ljava/lang/Object;)Z
        //   237: aload           17
        //   239: iload           10
        //   241: ifle            249
        //   244: ifnull          277
        //   247: aload           17
        //   249: ifnull          270
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: ifeq            271
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/Vulcan_F.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: iconst_1       
        //   270: ireturn        
        //   271: aload           17
        //   273: ifnonnull       177
        //   276: iconst_0       
        //   277: ireturn        
        //    StackMapTable: 00 0A FF 00 B1 00 0F 07 00 02 07 00 2D 01 07 00 1B 07 00 1B 03 03 01 01 04 04 04 07 00 2E 07 00 67 07 00 B6 00 00 FF 00 47 00 10 07 00 02 07 00 2D 01 07 00 1B 07 00 1B 03 03 01 01 04 04 04 07 00 2E 07 00 67 07 00 B6 07 00 1B 00 02 01 07 00 2E 45 07 00 19 43 01 45 07 00 19 03 40 01 00 FA 00 04 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  199    252    255    259    Ljava/lang/RuntimeException;
        //  247    262    265    269    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0249:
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
    
    public void Vulcan_J(final Object[] array) {
        final World world = (World)array[0];
        final double doubleValue = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue2 = (double)array[3];
        final long l = Vulcan_F.a ^ longValue ^ 0x60379C5C1914L;
        final String[] vulcan_t = Vulcan_t();
        final Iterator iterator = this.Vulcan_N(new Object[] { doubleValue, l, doubleValue2 }).iterator();
        final String[] array2 = vulcan_t;
        while (iterator.hasNext()) {
            world.playEffect(((Vector)iterator.next()).toLocation(world), Effect.ENDEREYE_LAUNCH, 5);
            if (array2 == null) {
                break;
            }
        }
    }
    
    private static void lambda$getBlocks$1(final List list, final World world, final Vector vector) {
        list.add(vector.toLocation(world).getBlock());
    }
    
    private static boolean lambda$getBlocks$0(final World world, final Vector vector) {
        return vector.toLocation(world).getBlock().getType().isSolid();
    }
    
    public static void Vulcan_E(final String[] vulcan_j) {
        Vulcan_F.Vulcan_j = vulcan_j;
    }
    
    public static String[] Vulcan_t() {
        return Vulcan_F.Vulcan_j;
    }
    
    static {
        a = Vulcan_a.a(4800018197796131089L, 2033160910339958975L, MethodHandles.lookup().lookupClass()).a(272774911849259L);
        if (Vulcan_t() == null) {
            Vulcan_E(new String[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
