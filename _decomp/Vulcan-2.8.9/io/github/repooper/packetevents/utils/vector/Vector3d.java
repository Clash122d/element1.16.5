// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.vector;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.Location;

public class Vector3d
{
    public static final Vector3d INVALID;
    public double x;
    public double y;
    public double z;
    private static int[] Vulcan_f;
    private static final long a;
    
    public Vector3d() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
    }
    
    public Vector3d(final Location location) {
        this.x = location.getX();
        this.y = location.getY();
        this.z = location.getZ();
    }
    
    public Vector3d(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vector3d(final double[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          48854939175760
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
        //    30: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    33: athrow         
        //    34: aload_0        
        //    35: aload_1        
        //    36: iconst_0       
        //    37: daload         
        //    38: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    41: aload           4
        //    43: ifnull          76
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: dconst_0       
        //    55: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    58: aload_0        
        //    59: dconst_0       
        //    60: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    63: aload_0        
        //    64: dconst_0       
        //    65: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: return         
        //    76: aload_1        
        //    77: arraylength    
        //    78: iconst_1       
        //    79: if_icmple       101
        //    82: aload_0        
        //    83: aload_1        
        //    84: iconst_1       
        //    85: daload         
        //    86: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    89: aload           4
        //    91: ifnull          116
        //    94: goto            101
        //    97: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: aload_0        
        //   102: dconst_0       
        //   103: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   106: aload_0        
        //   107: dconst_0       
        //   108: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   111: return         
        //   112: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_1        
        //   117: arraylength    
        //   118: iconst_2       
        //   119: if_icmple       141
        //   122: aload_0        
        //   123: aload_1        
        //   124: iconst_2       
        //   125: daload         
        //   126: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   129: aload           4
        //   131: ifnull          153
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_0        
        //   142: dconst_0       
        //   143: putfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/utils/vector/Vector3d.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: return         
        //    StackMapTable: 00 0F FF 00 1E 00 04 07 00 02 07 00 34 04 07 00 35 00 01 07 00 2A 03 4E 07 00 2A 03 51 07 00 2A 03 00 54 07 00 2A 03 4A 07 00 2A 03 54 07 00 2A 03 47 07 00 2A 03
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
    
    public double Vulcan_B(final Object[] array) {
        return this.x;
    }
    
    public void Vulcan_q(final Object[] array) {
        this.x = (double)array[0];
    }
    
    public double Vulcan_v(final Object[] array) {
        return this.y;
    }
    
    public void Vulcan_s(final Object[] array) {
        this.y = (double)array[0];
    }
    
    public double Vulcan_i(final Object[] array) {
        return this.z;
    }
    
    public void Vulcan_K(final Object[] array) {
        this.z = (double)array[0];
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = Vector3d.a ^ 0x7DB71E2BFC62L;
        final int[] vulcan_i = Vulcan_i();
        Label_0260: {
            Label_0256: {
                Label_0137: {
                    boolean b = false;
                    Label_0133: {
                        try {
                            final boolean b3;
                            final boolean b2;
                            b = (b2 = (b3 = (o instanceof Vector3d)));
                            if (vulcan_i != null) {
                                break Label_0137;
                            }
                            if (!b) {
                                break Label_0133;
                            }
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        final Vector3d vector3d = (Vector3d)o;
                        Label_0112: {
                            double n5 = 0.0;
                            double n4 = 0.0;
                            Label_0095: {
                                double n3 = 0.0;
                                Label_0080: {
                                    Label_0063: {
                                        int n2;
                                        try {
                                            n2 = (int)(n3 = (n4 = (n5 = dcmpl(this.x, vector3d.x))));
                                            if (vulcan_i != null) {
                                                break Label_0080;
                                            }
                                            if (n2 == 0) {
                                                break Label_0063;
                                            }
                                            return false;
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                        try {
                                            if (n2 != 0) {
                                                return false;
                                            }
                                            n4 = (n3 = (n5 = dcmpl(this.y, vector3d.y)));
                                        }
                                        catch (final RuntimeException ex3) {
                                            throw a(ex3);
                                        }
                                    }
                                    try {
                                        if (vulcan_i != null) {
                                            break Label_0112;
                                        }
                                        if (n3 == 0) {
                                            break Label_0095;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex4) {
                                        throw a(ex4);
                                    }
                                }
                                try {
                                    if (n3 != 0) {
                                        return false;
                                    }
                                    n5 = (n4 = dcmpl(this.z, vector3d.z));
                                }
                                catch (final RuntimeException ex5) {
                                    throw a(ex5);
                                }
                            }
                            try {
                                if (vulcan_i != null) {
                                    return n5 != 0.0;
                                }
                                if (n4 != 0) {
                                    return false;
                                }
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                        }
                        double n5 = true ? 1 : 0;
                        return n5 != 0.0;
                        n5 = (false ? 1 : 0);
                        return n5 != 0.0;
                    }
                    boolean b3;
                    final boolean b4;
                    boolean b2 = b4 = (b3 = (o instanceof Vector3f));
                    try {
                        if (vulcan_i != null) {
                            break Label_0260;
                        }
                        if (!b) {
                            break Label_0256;
                        }
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                final Vector3f vector3f = (Vector3f)o;
                Label_0235: {
                    double n9 = 0.0;
                    double n8 = 0.0;
                    Label_0217: {
                        double n7 = 0.0;
                        Label_0202: {
                            Label_0184: {
                                int n6;
                                try {
                                    n6 = (int)(n7 = (n8 = (n9 = dcmpl(this.x, (double)vector3f.x))));
                                    if (vulcan_i != null) {
                                        break Label_0202;
                                    }
                                    if (n6 == 0) {
                                        break Label_0184;
                                    }
                                    return false;
                                }
                                catch (final RuntimeException ex8) {
                                    throw a(ex8);
                                }
                                try {
                                    if (n6 != 0) {
                                        return false;
                                    }
                                    n8 = (n7 = (n9 = dcmpl(this.y, (double)vector3f.y)));
                                }
                                catch (final RuntimeException ex9) {
                                    throw a(ex9);
                                }
                            }
                            try {
                                if (vulcan_i != null) {
                                    break Label_0235;
                                }
                                if (n7 == 0) {
                                    break Label_0217;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex10) {
                                throw a(ex10);
                            }
                        }
                        try {
                            if (n7 != 0) {
                                return false;
                            }
                            n9 = (n8 = dcmpl(this.z, (double)vector3f.z));
                        }
                        catch (final RuntimeException ex11) {
                            throw a(ex11);
                        }
                    }
                    try {
                        if (vulcan_i != null) {
                            return n9 != 0.0;
                        }
                        if (n8 != 0) {
                            return false;
                        }
                    }
                    catch (final RuntimeException ex12) {
                        throw a(ex12);
                    }
                }
                double n9 = true ? 1 : 0;
                return n9 != 0.0;
                n9 = (false ? 1 : 0);
                return n9 != 0.0;
            }
            boolean b2;
            boolean b3 = b2 = (o instanceof Vector3i);
            try {
                if (vulcan_i != null) {
                    return b3;
                }
                if (!b2) {
                    return false;
                }
            }
            catch (final RuntimeException ex13) {
                throw a(ex13);
            }
        }
        final Vector3i vector3i = (Vector3i)o;
        Label_0358: {
            double n13 = 0.0;
            double n12 = 0.0;
            Label_0340: {
                double n11 = 0.0;
                Label_0325: {
                    Label_0307: {
                        int n10;
                        try {
                            n10 = (int)(n11 = (n12 = (n13 = dcmpl(this.x, (double)vector3i.x))));
                            if (vulcan_i != null) {
                                break Label_0325;
                            }
                            if (n10 == 0) {
                                break Label_0307;
                            }
                            return false;
                        }
                        catch (final RuntimeException ex14) {
                            throw a(ex14);
                        }
                        try {
                            if (n10 != 0) {
                                return false;
                            }
                            n12 = (n11 = (n13 = dcmpl(this.y, (double)vector3i.y)));
                        }
                        catch (final RuntimeException ex15) {
                            throw a(ex15);
                        }
                    }
                    try {
                        if (vulcan_i != null) {
                            break Label_0358;
                        }
                        if (n11 == 0) {
                            break Label_0340;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex16) {
                        throw a(ex16);
                    }
                }
                try {
                    if (n11 != 0) {
                        return false;
                    }
                    n13 = (n12 = dcmpl(this.z, (double)vector3i.z));
                }
                catch (final RuntimeException ex17) {
                    throw a(ex17);
                }
            }
            try {
                if (vulcan_i != null) {
                    return n13 != 0.0;
                }
                if (n12 != 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex18) {
                throw a(ex18);
            }
        }
        double n13 = true ? 1 : 0;
        return n13 != 0.0;
        n13 = (false ? 1 : 0);
        return n13 != 0.0;
        return false;
    }
    
    public Vector3d Vulcan_i(final Object[] array) {
        return new Vector3d(this.Vulcan_B(new Object[0]), this.Vulcan_v(new Object[0]), this.Vulcan_i(new Object[0]));
    }
    
    public Vector3d Vulcan_z(final Object[] array) {
        final Vector3d vector3d = (Vector3d)array[0];
        final Vector3d vector3d3;
        final Vector3d vector3d2 = vector3d3 = new Vector3d(this.x, this.y, this.z);
        vector3d3.x += vector3d.x;
        final Vector3d vector3d4 = vector3d2;
        vector3d4.y += vector3d.y;
        final Vector3d vector3d5 = vector3d2;
        vector3d5.z += vector3d.z;
        return vector3d2;
    }
    
    public Vector3d Vulcan_T(final Object[] array) {
        final long longValue = (long)array[0];
        final Vector3d vector3d = (Vector3d)array[1];
        final long n = Vector3d.a ^ longValue;
        final Vector3d vector3d3;
        final Vector3d vector3d2 = vector3d3 = new Vector3d(this.x, this.y, this.z);
        vector3d3.x -= vector3d.x;
        Vulcan_i();
        final Vector3d vector3d4 = vector3d2;
        vector3d4.y -= vector3d.y;
        final Vector3d vector3d5 = vector3d2;
        vector3d5.z -= vector3d.z;
        Vector3d vector3d6;
        try {
            vector3d6 = vector3d2;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_L(new int[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return vector3d6;
    }
    
    public double Vulcan_p(final Object[] array) {
        return Math.sqrt(this.Vulcan_Z(new Object[] { array[0], Vector3d.a ^ (long)array[1] ^ 0x75CC2C091096L }));
    }
    
    public double Vulcan_Z(final Object[] array) {
        final Vector3d vector3d = (Vector3d)array[0];
        final long n = Vector3d.a ^ (long)array[1];
        final double n2 = (this.x - vector3d.x) * (this.x - vector3d.x);
        final int[] vulcan_i = Vulcan_i();
        final double n3 = (this.y - vector3d.y) * (this.y - vector3d.y);
        final double n4 = (this.z - vector3d.z) * (this.z - vector3d.z);
        final int[] array2 = vulcan_i;
        final double n5 = n2 + n3 + n4;
        if (array2 != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return n5;
    }
    
    @Override
    public String toString() {
        return "X: " + this.x + ", Y: " + this.y + ", Z: " + this.z;
    }
    
    public Object clone() {
        return this.Vulcan_i(new Object[0]);
    }
    
    static {
        a = Vulcan_a.a(-1758173949988911959L, -8483618314123715855L, MethodHandles.lookup().lookupClass()).a(5721015052828L);
        final int[] array = null;
        INVALID = new Vector3d(-1.0, -1.0, -1.0);
        Vulcan_L(array);
    }
    
    public static void Vulcan_L(final int[] vulcan_f) {
        Vector3d.Vulcan_f = vulcan_f;
    }
    
    public static int[] Vulcan_i() {
        return Vector3d.Vulcan_f;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
