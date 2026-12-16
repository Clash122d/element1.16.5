// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.version;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class PEVersion
{
    private final int[] versionIntArray;
    private static String Vulcan_U;
    private static final long a;
    
    public PEVersion(final int[] versionIntArray) {
        this.versionIntArray = versionIntArray;
    }
    
    public PEVersion(final String s) {
        final long n = PEVersion.a ^ 0x503E5CFA1333L;
        final String[] split = s.split("\\.");
        final int length = split.length;
        final String vulcan_k = Vulcan_k();
        this.versionIntArray = new int[length];
        final String s2 = vulcan_k;
        int i = 0;
        while (i < length) {
            this.versionIntArray[i] = Integer.parseInt(split[i]);
            ++i;
            if (s2 != null) {
                break;
            }
        }
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_M("ntsHRc");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public int Vulcan_h(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/version/PEVersion;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/version/PEVersion.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.Vulcan_k:()Ljava/lang/String;
        //    28: aload_0        
        //    29: getfield        io/github/repooper/packetevents/utils/version/PEVersion.versionIntArray:[I
        //    32: arraylength    
        //    33: istore          6
        //    35: astore          5
        //    37: aload_2        
        //    38: getfield        io/github/repooper/packetevents/utils/version/PEVersion.versionIntArray:[I
        //    41: arraylength    
        //    42: istore          7
        //    44: iload           6
        //    46: iload           7
        //    48: invokestatic    java/lang/Math.max:(II)I
        //    51: istore          8
        //    53: iconst_0       
        //    54: istore          9
        //    56: iload           9
        //    58: iload           8
        //    60: if_icmpge       213
        //    63: iload           9
        //    65: aload           5
        //    67: lload_3        
        //    68: lconst_0       
        //    69: lcmp           
        //    70: iflt            78
        //    73: ifnonnull       220
        //    76: aload           5
        //    78: ifnonnull       114
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: iload           6
        //    90: if_icmpge       117
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: getfield        io/github/repooper/packetevents/utils/version/PEVersion.versionIntArray:[I
        //   104: iload           9
        //   106: iaload         
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: goto            118
        //   117: iconst_0       
        //   118: istore          10
        //   120: iload           9
        //   122: aload           5
        //   124: ifnonnull       153
        //   127: iload           7
        //   129: if_icmpge       156
        //   132: goto            139
        //   135: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload_2        
        //   140: getfield        io/github/repooper/packetevents/utils/version/PEVersion.versionIntArray:[I
        //   143: iload           9
        //   145: iaload         
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: goto            157
        //   156: iconst_0       
        //   157: istore          11
        //   159: iload           10
        //   161: iload           11
        //   163: aload           5
        //   165: ifnonnull       200
        //   168: if_icmple       184
        //   171: goto            178
        //   174: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: iconst_1       
        //   179: ireturn        
        //   180: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           10
        //   186: aload           5
        //   188: ifnonnull       204
        //   191: iload           11
        //   193: goto            200
        //   196: invokestatic    io/github/repooper/packetevents/utils/version/PEVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: if_icmpge       205
        //   203: iconst_m1      
        //   204: ireturn        
        //   205: iinc            9, 1
        //   208: aload           5
        //   210: ifnull          56
        //   213: lload_3        
        //   214: lconst_0       
        //   215: lcmp           
        //   216: iflt            63
        //   219: iconst_0       
        //   220: ireturn        
        //    StackMapTable: 00 1B FF 00 38 00 09 07 00 02 07 00 4A 07 00 02 04 07 00 1D 01 01 01 01 00 00 06 FF 00 0E 00 09 07 00 02 07 00 4A 07 00 02 04 07 00 1D 01 01 01 01 00 02 01 07 00 1D 45 07 00 15 43 01 47 07 00 15 03 49 07 00 15 43 01 02 40 01 FF 00 10 00 0A 07 00 02 07 00 4A 07 00 02 04 07 00 1D 01 01 01 01 01 00 01 07 00 15 03 49 07 00 15 43 01 02 40 01 FF 00 10 00 0B 07 00 02 07 00 4A 07 00 02 04 07 00 1D 01 01 01 01 01 01 00 01 07 00 15 03 41 07 00 15 03 4B 07 00 15 FF 00 03 00 0B 07 00 02 07 00 4A 07 00 02 04 07 00 1D 01 01 01 01 01 01 00 02 01 01 43 01 00 F9 00 07 46 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  63     81     84     88     Ljava/lang/RuntimeException;
        //  76     93     96     100    Ljava/lang/RuntimeException;
        //  88     107    110    114    Ljava/lang/RuntimeException;
        //  120    132    135    139    Ljava/lang/RuntimeException;
        //  127    146    149    153    Ljava/lang/RuntimeException;
        //  159    171    174    178    Ljava/lang/RuntimeException;
        //  168    180    180    184    Ljava/lang/RuntimeException;
        //  184    193    196    200    Ljava/lang/RuntimeException;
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
    
    public boolean Vulcan_Z(final Object[] array) {
        final PEVersion peVersion = (PEVersion)array[0];
        final long l = PEVersion.a ^ (long)array[1] ^ 0x7FC4FF2E6A8BL;
        final String vulcan_k = Vulcan_k();
        int vulcan_h = 0;
        Label_0082: {
            int n;
            try {
                n = (vulcan_h = this.Vulcan_h(new Object[] { l, peVersion }));
                if (vulcan_k != null) {
                    return vulcan_h != 0;
                }
                final int n2 = 1;
                if (n == n2) {
                    break Label_0082;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n2 = 1;
                if (n != n2) {
                    return false;
                }
                vulcan_h = 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_h != 0;
        vulcan_h = 0;
        return vulcan_h != 0;
    }
    
    public boolean Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final PEVersion peVersion = (PEVersion)array[1];
        final long l = PEVersion.a ^ longValue ^ 0x23D76FC437BBL;
        final String vulcan_k = Vulcan_k();
        int vulcan_h = 0;
        Label_0082: {
            int n;
            try {
                n = (vulcan_h = this.Vulcan_h(new Object[] { l, peVersion }));
                if (vulcan_k != null) {
                    return vulcan_h != 0;
                }
                final int n2 = -1;
                if (n == n2) {
                    break Label_0082;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n2 = -1;
                if (n != n2) {
                    return false;
                }
                vulcan_h = 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_h != 0;
        vulcan_h = 0;
        return vulcan_h != 0;
    }
    
    public int[] Vulcan_D(final Object[] array) {
        return this.versionIntArray;
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = PEVersion.a ^ 0x5E0A810BF175L;
        final String vulcan_k = Vulcan_k();
        Label_0054: {
            boolean b = false;
            Label_0036: {
                Label_0035: {
                    try {
                        final Object o2 = o;
                        if (vulcan_k != null) {
                            break Label_0036;
                        }
                        if (o == null) {
                            return false;
                        }
                        break Label_0035;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (o == null) {
                            return false;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final Object o2 = o;
                try {
                    final boolean b2;
                    b = (b2 = (o2 instanceof PEVersion));
                    if (vulcan_k != null) {
                        return b2;
                    }
                    if (b) {
                        break Label_0054;
                    }
                    return false;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (b) {
                    return Arrays.equals(this.versionIntArray, ((PEVersion)o).versionIntArray);
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return false;
    }
    
    public PEVersion Vulcan_T(final Object[] array) {
        try {
            return (PEVersion)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    @Override
    public String toString() {
        final long n = PEVersion.a ^ 0x28E1B4D9194AL;
        final String vulcan_k = Vulcan_k();
        final StringBuilder append = new StringBuilder(this.versionIntArray.length * 2 - 1).append(this.versionIntArray[0]);
        final String s = vulcan_k;
        int i = 1;
        while (i < this.versionIntArray.length) {
            try {
                final StringBuilder append2 = append.append(".").append(this.versionIntArray[i]);
                if (s != null) {
                    return append2.toString();
                }
                ++i;
                if (s == null) {
                    continue;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
            break;
        }
        final StringBuilder append2 = append;
        return append2.toString();
    }
    
    public Object clone() {
        return this.Vulcan_T(new Object[0]);
    }
    
    public static void Vulcan_M(final String vulcan_U) {
        PEVersion.Vulcan_U = vulcan_U;
    }
    
    public static String Vulcan_k() {
        return PEVersion.Vulcan_U;
    }
    
    static {
        a = Vulcan_a.a(-7316350729355280573L, 5548264435242299149L, MethodHandles.lookup().lookupClass()).a(126766638398853L);
        if (Vulcan_k() != null) {
            Vulcan_M("IsmvQb");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
