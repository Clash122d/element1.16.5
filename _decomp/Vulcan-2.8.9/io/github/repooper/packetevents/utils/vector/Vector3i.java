// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.vector;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.Location;

public class Vector3i
{
    public static final Vector3i INVALID;
    public int x;
    public int y;
    public int z;
    private static final long a;
    
    public Vector3i() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }
    
    public Vector3i(final Location location) {
        this.x = location.getBlockX();
        this.y = location.getBlockY();
        this.z = location.getBlockZ();
    }
    
    public Vector3i(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vector3i(final int[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          121123967596592
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.Vulcan_i:()[I
        //    11: aload_0        
        //    12: invokespecial   java/lang/Object.<init>:()V
        //    15: astore          4
        //    17: aload           4
        //    19: ifnonnull       75
        //    22: aload_1        
        //    23: arraylength    
        //    24: ifle            53
        //    27: goto            34
        //    30: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    33: athrow         
        //    34: aload_0        
        //    35: aload_1        
        //    36: iconst_0       
        //    37: iaload         
        //    38: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    41: aload           4
        //    43: ifnull          76
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    58: aload_0        
        //    59: iconst_0       
        //    60: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    63: aload_0        
        //    64: iconst_0       
        //    65: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: return         
        //    76: aload_1        
        //    77: arraylength    
        //    78: iconst_1       
        //    79: if_icmple       101
        //    82: aload_0        
        //    83: aload_1        
        //    84: iconst_1       
        //    85: iaload         
        //    86: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    89: aload           4
        //    91: ifnull          116
        //    94: goto            101
        //    97: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: aload_0        
        //   102: iconst_0       
        //   103: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //   106: aload_0        
        //   107: iconst_0       
        //   108: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   111: return         
        //   112: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_1        
        //   117: arraylength    
        //   118: iconst_2       
        //   119: if_icmple       141
        //   122: aload_0        
        //   123: aload_1        
        //   124: iconst_2       
        //   125: iaload         
        //   126: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   129: aload           4
        //   131: ifnull          153
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_0        
        //   142: iconst_0       
        //   143: putfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: return         
        //    StackMapTable: 00 0F FF 00 1E 00 04 07 00 02 07 00 34 04 07 00 34 00 01 07 00 28 03 4E 07 00 28 03 51 07 00 28 03 00 54 07 00 28 03 4A 07 00 28 03 54 07 00 28 03 47 07 00 28 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  17     27     30     34     Ljava/lang/RuntimeException;
        //  22     46     49     53     Ljava/lang/RuntimeException;
        //  34     68     71     75     Ljava/lang/RuntimeException;
        //  76     94     97     101    Ljava/lang/RuntimeException;
        //  82     112    112    116    Ljava/lang/RuntimeException;
        //  116    134    137    141    Ljava/lang/RuntimeException;
        //  122    146    149    153    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0034:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public int Vulcan_t(final Object[] array) {
        return this.x;
    }
    
    public void Vulcan_k(final Object[] array) {
        this.x = (int)array[0];
    }
    
    public int Vulcan_E(final Object[] array) {
        return this.y;
    }
    
    public void Vulcan_e(final Object[] array) {
        this.y = (int)array[0];
    }
    
    public int Vulcan_U(final Object[] array) {
        return this.z;
    }
    
    public void Vulcan_f(final Object[] array) {
        this.z = (int)array[0];
    }
    
    @Override
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          19174266355504
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.Vulcan_i:()[I
        //    11: astore          4
        //    13: aload_1        
        //    14: instanceof      Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //    17: aload           4
        //    19: ifnonnull       134
        //    22: ifeq            130
        //    25: goto            32
        //    28: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    31: athrow         
        //    32: aload_1        
        //    33: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //    36: astore          5
        //    38: aload_0        
        //    39: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    42: aload           5
        //    44: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    47: aload           4
        //    49: ifnonnull       78
        //    52: if_icmpne       128
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_0        
        //    63: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    66: aload           5
        //    68: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: aload           4
        //    80: ifnonnull       121
        //    83: if_icmpne       128
        //    86: goto            93
        //    89: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload_0        
        //    94: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //    97: aload           4
        //    99: ifnonnull       125
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           5
        //   111: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   114: goto            121
        //   117: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: if_icmpne       128
        //   124: iconst_1       
        //   125: goto            129
        //   128: iconst_0       
        //   129: ireturn        
        //   130: aload_1        
        //   131: instanceof      Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   134: aload           4
        //   136: ifnonnull       257
        //   139: ifeq            253
        //   142: goto            149
        //   145: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: aload_1        
        //   150: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   153: astore          5
        //   155: aload_0        
        //   156: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //   159: i2d            
        //   160: aload           5
        //   162: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   165: dcmpl          
        //   166: aload           4
        //   168: ifnonnull       199
        //   171: ifne            251
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_0        
        //   182: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //   185: i2d            
        //   186: aload           5
        //   188: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   191: dcmpl          
        //   192: goto            199
        //   195: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   198: athrow         
        //   199: aload           4
        //   201: ifnonnull       232
        //   204: ifne            251
        //   207: goto            214
        //   210: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   218: i2d            
        //   219: aload           5
        //   221: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   224: dcmpl          
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: aload           4
        //   234: ifnonnull       248
        //   237: ifne            251
        //   240: goto            247
        //   243: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: iconst_1       
        //   248: goto            252
        //   251: iconst_0       
        //   252: ireturn        
        //   253: aload_1        
        //   254: instanceof      Lio/github/repooper/packetevents/utils/vector/Vector3f;
        //   257: aload           4
        //   259: ifnonnull       377
        //   262: ifeq            376
        //   265: goto            272
        //   268: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: aload_1        
        //   273: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3f;
        //   276: astore          5
        //   278: aload_0        
        //   279: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //   282: i2f            
        //   283: aload           5
        //   285: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.x:F
        //   288: fcmpl          
        //   289: aload           4
        //   291: ifnonnull       322
        //   294: ifne            374
        //   297: goto            304
        //   300: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: aload_0        
        //   305: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //   308: i2f            
        //   309: aload           5
        //   311: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.y:F
        //   314: fcmpl          
        //   315: goto            322
        //   318: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   321: athrow         
        //   322: aload           4
        //   324: ifnonnull       355
        //   327: ifne            374
        //   330: goto            337
        //   333: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: aload_0        
        //   338: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   341: i2f            
        //   342: aload           5
        //   344: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.z:F
        //   347: fcmpl          
        //   348: goto            355
        //   351: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: aload           4
        //   357: ifnonnull       371
        //   360: ifne            374
        //   363: goto            370
        //   366: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3i.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: iconst_1       
        //   371: goto            375
        //   374: iconst_0       
        //   375: ireturn        
        //   376: iconst_0       
        //   377: ireturn        
        //    StackMapTable: 00 33 FF 00 1C 00 04 07 00 02 07 00 04 04 07 00 34 00 01 07 00 28 03 FF 00 19 00 05 07 00 02 07 00 04 04 07 00 34 07 00 02 00 01 07 00 28 03 4B 07 00 28 FF 00 03 00 05 07 00 02 07 00 04 04 07 00 34 07 00 02 00 02 01 01 4A 07 00 28 03 4B 07 00 28 43 01 47 07 00 28 FF 00 03 00 05 07 00 02 07 00 04 04 07 00 34 07 00 02 00 02 01 01 43 01 02 40 01 FA 00 00 43 01 4A 07 00 28 03 FF 00 1B 00 05 07 00 02 07 00 04 04 07 00 34 07 00 2E 00 01 07 00 28 03 4D 07 00 28 43 01 4A 07 00 28 03 4D 07 00 28 43 01 4A 07 00 28 03 40 01 02 40 01 FA 00 00 43 01 4A 07 00 28 03 FF 00 1B 00 05 07 00 02 07 00 04 04 07 00 34 07 00 51 00 01 07 00 28 03 4D 07 00 28 43 01 4A 07 00 28 03 4D 07 00 28 43 01 4A 07 00 28 03 40 01 02 40 01 FA 00 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     25     28     32     Ljava/lang/RuntimeException;
        //  38     55     58     62     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
        //  78     86     89     93     Ljava/lang/RuntimeException;
        //  83     102    105    109    Ljava/lang/RuntimeException;
        //  93     114    117    121    Ljava/lang/RuntimeException;
        //  134    142    145    149    Ljava/lang/RuntimeException;
        //  155    174    177    181    Ljava/lang/RuntimeException;
        //  171    192    195    199    Ljava/lang/RuntimeException;
        //  199    207    210    214    Ljava/lang/RuntimeException;
        //  204    225    228    232    Ljava/lang/RuntimeException;
        //  232    240    243    247    Ljava/lang/RuntimeException;
        //  257    265    268    272    Ljava/lang/RuntimeException;
        //  278    297    300    304    Ljava/lang/RuntimeException;
        //  294    315    318    322    Ljava/lang/RuntimeException;
        //  322    330    333    337    Ljava/lang/RuntimeException;
        //  327    348    351    355    Ljava/lang/RuntimeException;
        //  355    363    366    370    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0093:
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
    
    public Vector3i Vulcan_H(final Object[] array) {
        return new Vector3i(this.Vulcan_t(new Object[0]), this.Vulcan_E(new Object[0]), this.Vulcan_U(new Object[0]));
    }
    
    @Override
    public String toString() {
        return "X: " + this.x + ", Y: " + this.y + ", Z: " + this.z;
    }
    
    public Object clone() {
        return this.Vulcan_H(new Object[0]);
    }
    
    static {
        a = Vulcan_a.a(9195693574881581430L, 2764370643371512626L, MethodHandles.lookup().lookupClass()).a(67988151007638L);
        INVALID = new Vector3i(-1, -1, -1);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
