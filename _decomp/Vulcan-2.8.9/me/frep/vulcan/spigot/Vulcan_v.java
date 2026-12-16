// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import org.bukkit.Location;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.util.LinkedList;
import java.util.Deque;
import org.bukkit.entity.Entity;

public class Vulcan_v
{
    public final Entity Vulcan_z;
    public final Deque Vulcan_X;
    public int Vulcan_H;
    public int Vulcan_S;
    public int Vulcan_n;
    private int Vulcan__;
    private double Vulcan_s;
    private double Vulcan_Q;
    private double Vulcan_U;
    private double Vulcan_D;
    private double Vulcan_m;
    public double Vulcan_I;
    public double Vulcan_V;
    public double Vulcan_F;
    public double Vulcan_b;
    public double Vulcan_G;
    public double Vulcan_e;
    public float Vulcan_O;
    public float Vulcan_K;
    public Vulcan_sB Vulcan_u;
    public Vulcan_sB Vulcan_M;
    public static final Vulcan_sB Vulcan_c;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_v(final Entity vulcan_z) {
        final long l = Vulcan_v.a ^ 0x5C82F774EE6AL ^ 0x6A9F2332C9A3L;
        this.Vulcan_X = new LinkedList();
        this.Vulcan_z = vulcan_z;
        this.Vulcan_u = Vulcan_v.Vulcan_c.Vulcan_K(new Object[0]);
        this.Vulcan_f(new Object[] { 0.6f, 1.8f, l });
    }
    
    public Vulcan_v(final Entity vulcan_z, final Vector3d vector3d) {
        this.Vulcan_X = new LinkedList();
        this.Vulcan_z = vulcan_z;
        this.Vulcan_H = (int)(vector3d.Vulcan_B(new Object[0]) * 32.0);
        this.Vulcan_S = (int)(vector3d.Vulcan_v(new Object[0]) * 32.0);
        this.Vulcan_n = (int)(vector3d.Vulcan_i(new Object[0]) * 32.0);
        this.Vulcan_I = vector3d.Vulcan_B(new Object[0]);
        this.Vulcan_V = vector3d.Vulcan_v(new Object[0]);
        this.Vulcan_F = vector3d.Vulcan_i(new Object[0]);
        this.Vulcan_u = Vulcan_v.Vulcan_c.Vulcan_K(new Object[0]);
    }
    
    public Vulcan_v(final Entity vulcan_z, final int vulcan_H, final int vulcan_S, final int vulcan_n, final double n) {
        this.Vulcan_X = new LinkedList();
        this.Vulcan_z = vulcan_z;
        this.Vulcan_H = vulcan_H;
        this.Vulcan_S = vulcan_S;
        this.Vulcan_n = vulcan_n;
        this.Vulcan_I = this.Vulcan_H / n;
        this.Vulcan_V = this.Vulcan_S / n;
        this.Vulcan_F = this.Vulcan_n / n;
        this.Vulcan_u = Vulcan_v.Vulcan_c.Vulcan_K(new Object[0]);
    }
    
    public void Vulcan_l(final Object[] array) {
        final long n = Vulcan_v.a ^ (long)array[0];
        final AbstractCheck[] vulcan_C = Vulcan_J.Vulcan_C();
        Vulcan_v vulcan_v = null;
        Label_0042: {
            try {
                vulcan_v = this;
                if (vulcan_C != null) {
                    break Label_0042;
                }
                final int n2 = this.Vulcan__;
                if (n2 > 0) {
                    break Label_0042;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n2 = this.Vulcan__;
                if (n2 <= 0) {
                    return;
                }
                vulcan_v = this;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final double d = vulcan_v.Vulcan_I + (this.Vulcan_s - this.Vulcan_I) / this.Vulcan__;
        final double d2 = this.Vulcan_V + (this.Vulcan_Q - this.Vulcan_V) / this.Vulcan__;
        final double d3 = this.Vulcan_F + (this.Vulcan_U - this.Vulcan_F) / this.Vulcan__;
        --this.Vulcan__;
        this.Vulcan_X(new Object[] { d, d2, d3 });
    }
    
    public void Vulcan_J(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final int intValue = (int)array[3];
        ((Boolean)array[4]).booleanValue();
        this.Vulcan_s = doubleValue;
        this.Vulcan_Q = doubleValue2;
        this.Vulcan_U = doubleValue3;
        this.Vulcan__ = intValue;
    }
    
    public void Vulcan_f(final Object[] p0) {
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
        //    33: getstatic       me/frep/vulcan/spigot/Vulcan_v.a:J
        //    36: lload           4
        //    38: lxor           
        //    39: lstore          4
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_J.Vulcan_C:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    44: astore          6
        //    46: fload_2        
        //    47: aload           6
        //    49: ifnonnull       106
        //    52: aload_0        
        //    53: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_O:F
        //    56: fcmpl          
        //    57: ifne            95
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: fload_3        
        //    68: aload           6
        //    70: ifnonnull       106
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: aload_0        
        //    81: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_K:F
        //    84: fcmpl          
        //    85: ifeq            246
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_O:F
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: fstore          7
        //   108: aload_0        
        //   109: fload_2        
        //   110: putfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_O:F
        //   113: aload_0        
        //   114: fload_3        
        //   115: putfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_K:F
        //   118: aload_0        
        //   119: new             Lme/frep/vulcan/spigot/Vulcan_sB;
        //   122: dup            
        //   123: aload_0        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_w:([Ljava/lang/Object;)D
        //   138: aload_0        
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_E:([Ljava/lang/Object;)D
        //   153: aload_0        
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_N:([Ljava/lang/Object;)D
        //   168: aload_0        
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_w:([Ljava/lang/Object;)D
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_O:F
        //   187: f2d            
        //   188: dadd           
        //   189: aload_0        
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_E:([Ljava/lang/Object;)D
        //   204: aload_0        
        //   205: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_K:F
        //   208: f2d            
        //   209: dadd           
        //   210: aload_0        
        //   211: iconst_0       
        //   212: anewarray       Ljava/lang/Object;
        //   215: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_sB.Vulcan_N:([Ljava/lang/Object;)D
        //   225: aload_0        
        //   226: getfield        me/frep/vulcan/spigot/Vulcan_v.Vulcan_O:F
        //   229: f2d            
        //   230: dadd           
        //   231: invokespecial   me/frep/vulcan/spigot/Vulcan_sB.<init>:(DDDDDD)V
        //   234: iconst_1       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x1         
        //   239: swap           
        //   240: iconst_0       
        //   241: swap           
        //   242: aastore        
        //   243: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_E:([Ljava/lang/Object;)V
        //   246: return         
        //    StackMapTable: 00 09 FF 00 3F 00 06 07 00 02 07 00 7E 02 02 04 07 00 80 00 01 07 00 70 03 48 07 00 70 43 02 4A 07 00 70 03 46 07 00 70 43 02 FB 00 8B
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     60     63     67     Ljava/lang/RuntimeException;
        //  52     73     76     80     Ljava/lang/RuntimeException;
        //  67     88     91     95     Ljava/lang/RuntimeException;
        //  80     99     102    106    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0067:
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
    
    public void Vulcan_V(final Object[] array) {
        final Location location = (Location)array[0];
        this.Vulcan_X(new Object[] { location.getX(), location.getY(), location.getZ() });
    }
    
    public void Vulcan_X(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        this.Vulcan_b = this.Vulcan_I;
        this.Vulcan_G = this.Vulcan_V;
        this.Vulcan_e = this.Vulcan_F;
        this.Vulcan_M = this.Vulcan_u.Vulcan_K(new Object[0]);
        this.Vulcan_I = doubleValue;
        this.Vulcan_V = doubleValue2;
        this.Vulcan_F = doubleValue3;
        final float n = this.Vulcan_O / 2.0f;
        this.Vulcan_E(new Object[] { new Vulcan_sB(doubleValue - n, doubleValue2, doubleValue3 - n, doubleValue + n, doubleValue2 + this.Vulcan_K, doubleValue3 + n) });
    }
    
    public void Vulcan_U(final Object[] array) {
        this.Vulcan_I = this.Vulcan_u.Vulcan_Z(new Object[0]);
        this.Vulcan_V = this.Vulcan_u.Vulcan_E(new Object[0]);
        this.Vulcan_F = this.Vulcan_u.Vulcan_I(new Object[0]);
    }
    
    public Location Vulcan_Z(final Object[] array) {
        return new Location(this.Vulcan_z.getWorld(), this.Vulcan_I, this.Vulcan_u.Vulcan_E(new Object[0]), this.Vulcan_F);
    }
    
    public Location Vulcan_z(final Object[] array) {
        return new Location(this.Vulcan_z.getWorld(), this.Vulcan_b, this.Vulcan_G, this.Vulcan_e);
    }
    
    public Vulcan_sB Vulcan_n(final Object[] array) {
        return this.Vulcan_u;
    }
    
    public Vulcan_sB Vulcan_v(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public Entity Vulcan_J(final Object[] array) {
        return this.Vulcan_z;
    }
    
    public Deque Vulcan_n(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public int Vulcan_k(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public int Vulcan_b(final Object[] array) {
        return this.Vulcan_S;
    }
    
    public int Vulcan_d(final Object[] array) {
        return this.Vulcan_n;
    }
    
    public int Vulcan_U(final Object[] array) {
        return this.Vulcan__;
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_s;
    }
    
    public double Vulcan_y(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    public double Vulcan_V(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public double Vulcan_v(final Object[] array) {
        return this.Vulcan_D;
    }
    
    public double Vulcan_s(final Object[] array) {
        return this.Vulcan_m;
    }
    
    public double Vulcan_M(final Object[] array) {
        return this.Vulcan_I;
    }
    
    public double Vulcan_g(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public double Vulcan_d(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public double Vulcan_c(final Object[] array) {
        return this.Vulcan_b;
    }
    
    public double Vulcan_Z(final Object[] array) {
        return this.Vulcan_G;
    }
    
    public double Vulcan_r(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public float Vulcan_x(final Object[] array) {
        return this.Vulcan_O;
    }
    
    public float Vulcan_g(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public void Vulcan_y(final Object[] array) {
        this.Vulcan_H = (int)array[0];
    }
    
    public void Vulcan_M(final Object[] array) {
        this.Vulcan_S = (int)array[0];
    }
    
    public void Vulcan_K(final Object[] array) {
        this.Vulcan_n = (int)array[0];
    }
    
    public void Vulcan_A(final Object[] array) {
        this.Vulcan__ = (int)array[0];
    }
    
    public void Vulcan_s(final Object[] array) {
        this.Vulcan_s = (double)array[0];
    }
    
    public void Vulcan_O(final Object[] array) {
        this.Vulcan_Q = (double)array[0];
    }
    
    public void Vulcan_G(final Object[] array) {
        this.Vulcan_U = (double)array[0];
    }
    
    public void Vulcan__(final Object[] array) {
        this.Vulcan_D = (double)array[0];
    }
    
    public void Vulcan_B(final Object[] array) {
        this.Vulcan_m = (double)array[0];
    }
    
    public void Vulcan_F(final Object[] array) {
        this.Vulcan_I = (double)array[0];
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_V = (double)array[0];
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_F = (double)array[0];
    }
    
    public void Vulcan_q(final Object[] array) {
        this.Vulcan_b = (double)array[0];
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_G = (double)array[0];
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_e = (double)array[0];
    }
    
    public void Vulcan_N(final Object[] array) {
        this.Vulcan_O = (float)array[0];
    }
    
    public void Vulcan_t(final Object[] array) {
        this.Vulcan_K = (float)array[0];
    }
    
    public void Vulcan_E(final Object[] array) {
        this.Vulcan_u = (Vulcan_sB)array[0];
    }
    
    public void Vulcan_d(final Object[] array) {
        this.Vulcan_M = (Vulcan_sB)array[0];
    }
    
    @Override
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          82714485745166
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_J.Vulcan_C:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: astore          4
        //    13: aload_1        
        //    14: aload           4
        //    16: ifnonnull       37
        //    19: aload_0        
        //    20: if_acmpne       36
        //    23: goto            30
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    35: athrow         
        //    36: aload_1        
        //    37: aload           4
        //    39: ifnonnull       62
        //    42: instanceof      Lme/frep/vulcan/spigot/Vulcan_v;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lme/frep/vulcan/spigot/Vulcan_v;
        //    65: astore          5
        //    67: aload           5
        //    69: aload_0        
        //    70: iconst_1       
        //    71: anewarray       Ljava/lang/Object;
        //    74: dup_x1         
        //    75: swap           
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_P:([Ljava/lang/Object;)Z
        //    82: aload           4
        //    84: ifnonnull       111
        //    87: ifne            103
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: iconst_0       
        //    98: ireturn        
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload_0        
        //   104: iconst_0       
        //   105: anewarray       Ljava/lang/Object;
        //   108: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_k:([Ljava/lang/Object;)I
        //   111: aload           5
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_k:([Ljava/lang/Object;)I
        //   120: aload           4
        //   122: ifnonnull       158
        //   125: if_icmpeq       141
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iconst_0       
        //   136: ireturn        
        //   137: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_0        
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_b:([Ljava/lang/Object;)I
        //   149: aload           5
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_b:([Ljava/lang/Object;)I
        //   158: aload           4
        //   160: ifnonnull       196
        //   163: if_icmpeq       179
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: iconst_0       
        //   174: ireturn        
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_0        
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_d:([Ljava/lang/Object;)I
        //   187: aload           5
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_d:([Ljava/lang/Object;)I
        //   196: aload           4
        //   198: ifnonnull       246
        //   201: if_icmpeq       217
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: iconst_0       
        //   212: ireturn        
        //   213: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload_0        
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_U:([Ljava/lang/Object;)I
        //   225: aload           4
        //   227: ifnonnull       275
        //   230: aload           5
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_U:([Ljava/lang/Object;)I
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: if_icmpeq       255
        //   249: iconst_0       
        //   250: ireturn        
        //   251: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   254: athrow         
        //   255: aload_0        
        //   256: iconst_0       
        //   257: anewarray       Ljava/lang/Object;
        //   260: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_E:([Ljava/lang/Object;)D
        //   263: aload           5
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_E:([Ljava/lang/Object;)D
        //   272: invokestatic    java/lang/Double.compare:(DD)I
        //   275: aload           4
        //   277: ifnonnull       316
        //   280: ifeq            296
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: iconst_0       
        //   291: ireturn        
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: aload_0        
        //   297: iconst_0       
        //   298: anewarray       Ljava/lang/Object;
        //   301: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_y:([Ljava/lang/Object;)D
        //   304: aload           5
        //   306: iconst_0       
        //   307: anewarray       Ljava/lang/Object;
        //   310: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_y:([Ljava/lang/Object;)D
        //   313: invokestatic    java/lang/Double.compare:(DD)I
        //   316: aload           4
        //   318: ifnonnull       357
        //   321: ifeq            337
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: iconst_0       
        //   332: ireturn        
        //   333: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: aload_0        
        //   338: iconst_0       
        //   339: anewarray       Ljava/lang/Object;
        //   342: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_V:([Ljava/lang/Object;)D
        //   345: aload           5
        //   347: iconst_0       
        //   348: anewarray       Ljava/lang/Object;
        //   351: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_V:([Ljava/lang/Object;)D
        //   354: invokestatic    java/lang/Double.compare:(DD)I
        //   357: aload           4
        //   359: ifnonnull       398
        //   362: ifeq            378
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: iconst_0       
        //   373: ireturn        
        //   374: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: aload_0        
        //   379: iconst_0       
        //   380: anewarray       Ljava/lang/Object;
        //   383: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_v:([Ljava/lang/Object;)D
        //   386: aload           5
        //   388: iconst_0       
        //   389: anewarray       Ljava/lang/Object;
        //   392: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_v:([Ljava/lang/Object;)D
        //   395: invokestatic    java/lang/Double.compare:(DD)I
        //   398: aload           4
        //   400: ifnonnull       439
        //   403: ifeq            419
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: iconst_0       
        //   414: ireturn        
        //   415: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   418: athrow         
        //   419: aload_0        
        //   420: iconst_0       
        //   421: anewarray       Ljava/lang/Object;
        //   424: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_s:([Ljava/lang/Object;)D
        //   427: aload           5
        //   429: iconst_0       
        //   430: anewarray       Ljava/lang/Object;
        //   433: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_s:([Ljava/lang/Object;)D
        //   436: invokestatic    java/lang/Double.compare:(DD)I
        //   439: aload           4
        //   441: ifnonnull       480
        //   444: ifeq            460
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: iconst_0       
        //   455: ireturn        
        //   456: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   459: athrow         
        //   460: aload_0        
        //   461: iconst_0       
        //   462: anewarray       Ljava/lang/Object;
        //   465: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_M:([Ljava/lang/Object;)D
        //   468: aload           5
        //   470: iconst_0       
        //   471: anewarray       Ljava/lang/Object;
        //   474: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_M:([Ljava/lang/Object;)D
        //   477: invokestatic    java/lang/Double.compare:(DD)I
        //   480: aload           4
        //   482: ifnonnull       521
        //   485: ifeq            501
        //   488: goto            495
        //   491: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   494: athrow         
        //   495: iconst_0       
        //   496: ireturn        
        //   497: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: aload_0        
        //   502: iconst_0       
        //   503: anewarray       Ljava/lang/Object;
        //   506: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_g:([Ljava/lang/Object;)D
        //   509: aload           5
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_g:([Ljava/lang/Object;)D
        //   518: invokestatic    java/lang/Double.compare:(DD)I
        //   521: aload           4
        //   523: ifnonnull       562
        //   526: ifeq            542
        //   529: goto            536
        //   532: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   535: athrow         
        //   536: iconst_0       
        //   537: ireturn        
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: aload_0        
        //   543: iconst_0       
        //   544: anewarray       Ljava/lang/Object;
        //   547: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_d:([Ljava/lang/Object;)D
        //   550: aload           5
        //   552: iconst_0       
        //   553: anewarray       Ljava/lang/Object;
        //   556: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_d:([Ljava/lang/Object;)D
        //   559: invokestatic    java/lang/Double.compare:(DD)I
        //   562: aload           4
        //   564: ifnonnull       603
        //   567: ifeq            583
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   576: athrow         
        //   577: iconst_0       
        //   578: ireturn        
        //   579: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: aload_0        
        //   584: iconst_0       
        //   585: anewarray       Ljava/lang/Object;
        //   588: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_c:([Ljava/lang/Object;)D
        //   591: aload           5
        //   593: iconst_0       
        //   594: anewarray       Ljava/lang/Object;
        //   597: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_c:([Ljava/lang/Object;)D
        //   600: invokestatic    java/lang/Double.compare:(DD)I
        //   603: aload           4
        //   605: ifnonnull       644
        //   608: ifeq            624
        //   611: goto            618
        //   614: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   617: athrow         
        //   618: iconst_0       
        //   619: ireturn        
        //   620: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   623: athrow         
        //   624: aload_0        
        //   625: iconst_0       
        //   626: anewarray       Ljava/lang/Object;
        //   629: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_Z:([Ljava/lang/Object;)D
        //   632: aload           5
        //   634: iconst_0       
        //   635: anewarray       Ljava/lang/Object;
        //   638: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_Z:([Ljava/lang/Object;)D
        //   641: invokestatic    java/lang/Double.compare:(DD)I
        //   644: aload           4
        //   646: ifnonnull       685
        //   649: ifeq            665
        //   652: goto            659
        //   655: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   658: athrow         
        //   659: iconst_0       
        //   660: ireturn        
        //   661: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   664: athrow         
        //   665: aload_0        
        //   666: iconst_0       
        //   667: anewarray       Ljava/lang/Object;
        //   670: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_r:([Ljava/lang/Object;)D
        //   673: aload           5
        //   675: iconst_0       
        //   676: anewarray       Ljava/lang/Object;
        //   679: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_r:([Ljava/lang/Object;)D
        //   682: invokestatic    java/lang/Double.compare:(DD)I
        //   685: aload           4
        //   687: ifnonnull       726
        //   690: ifeq            706
        //   693: goto            700
        //   696: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   699: athrow         
        //   700: iconst_0       
        //   701: ireturn        
        //   702: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   705: athrow         
        //   706: aload_0        
        //   707: iconst_0       
        //   708: anewarray       Ljava/lang/Object;
        //   711: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_x:([Ljava/lang/Object;)F
        //   714: aload           5
        //   716: iconst_0       
        //   717: anewarray       Ljava/lang/Object;
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_x:([Ljava/lang/Object;)F
        //   723: invokestatic    java/lang/Float.compare:(FF)I
        //   726: aload           4
        //   728: ifnonnull       779
        //   731: ifeq            747
        //   734: goto            741
        //   737: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   740: athrow         
        //   741: iconst_0       
        //   742: ireturn        
        //   743: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: aload_0        
        //   748: aload           4
        //   750: ifnonnull       789
        //   753: iconst_0       
        //   754: anewarray       Ljava/lang/Object;
        //   757: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_g:([Ljava/lang/Object;)F
        //   760: aload           5
        //   762: iconst_0       
        //   763: anewarray       Ljava/lang/Object;
        //   766: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_g:([Ljava/lang/Object;)F
        //   769: invokestatic    java/lang/Float.compare:(FF)I
        //   772: goto            779
        //   775: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   778: athrow         
        //   779: ifeq            788
        //   782: iconst_0       
        //   783: ireturn        
        //   784: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   787: athrow         
        //   788: aload_0        
        //   789: iconst_0       
        //   790: anewarray       Ljava/lang/Object;
        //   793: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_J:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   796: astore          6
        //   798: aload           5
        //   800: iconst_0       
        //   801: anewarray       Ljava/lang/Object;
        //   804: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_J:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   807: astore          7
        //   809: aload           6
        //   811: aload           4
        //   813: ifnonnull       847
        //   816: ifnonnull       845
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: aload           7
        //   828: ifnull          869
        //   831: goto            838
        //   834: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   837: athrow         
        //   838: goto            867
        //   841: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   844: athrow         
        //   845: aload           6
        //   847: aload           7
        //   849: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   852: aload           4
        //   854: ifnonnull       868
        //   857: ifne            869
        //   860: goto            867
        //   863: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   866: athrow         
        //   867: iconst_0       
        //   868: ireturn        
        //   869: aload_0        
        //   870: iconst_0       
        //   871: anewarray       Ljava/lang/Object;
        //   874: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Ljava/util/Deque;
        //   877: astore          8
        //   879: aload           5
        //   881: iconst_0       
        //   882: anewarray       Ljava/lang/Object;
        //   885: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Ljava/util/Deque;
        //   888: astore          9
        //   890: aload           8
        //   892: aload           4
        //   894: ifnonnull       928
        //   897: ifnonnull       926
        //   900: goto            907
        //   903: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   906: athrow         
        //   907: aload           9
        //   909: ifnull          950
        //   912: goto            919
        //   915: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   918: athrow         
        //   919: goto            948
        //   922: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: aload           8
        //   928: aload           9
        //   930: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   933: aload           4
        //   935: ifnonnull       949
        //   938: ifne            950
        //   941: goto            948
        //   944: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   947: athrow         
        //   948: iconst_0       
        //   949: ireturn        
        //   950: aload_0        
        //   951: iconst_0       
        //   952: anewarray       Ljava/lang/Object;
        //   955: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   958: astore          10
        //   960: aload           5
        //   962: iconst_0       
        //   963: anewarray       Ljava/lang/Object;
        //   966: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_n:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //   969: astore          11
        //   971: aload           10
        //   973: aload           4
        //   975: ifnonnull       1017
        //   978: ifnonnull       1015
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: aload           11
        //   990: aload           4
        //   992: ifnonnull       1051
        //   995: goto            1002
        //   998: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1001: athrow         
        //  1002: ifnull          1043
        //  1005: goto            1012
        //  1008: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1011: athrow         
        //  1012: goto            1037
        //  1015: aload           10
        //  1017: aload           4
        //  1019: ifnonnull       1051
        //  1022: aload           11
        //  1024: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1027: ifne            1043
        //  1030: goto            1037
        //  1033: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1036: athrow         
        //  1037: iconst_0       
        //  1038: ireturn        
        //  1039: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1042: athrow         
        //  1043: aload_0        
        //  1044: iconst_0       
        //  1045: anewarray       Ljava/lang/Object;
        //  1048: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_v:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //  1051: astore          12
        //  1053: aload           5
        //  1055: iconst_0       
        //  1056: anewarray       Ljava/lang/Object;
        //  1059: invokevirtual   me/frep/vulcan/spigot/Vulcan_v.Vulcan_v:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sB;
        //  1062: astore          13
        //  1064: aload           12
        //  1066: aload           4
        //  1068: ifnonnull       1102
        //  1071: ifnonnull       1100
        //  1074: goto            1081
        //  1077: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1080: athrow         
        //  1081: aload           13
        //  1083: ifnull          1128
        //  1086: goto            1093
        //  1089: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1092: athrow         
        //  1093: goto            1122
        //  1096: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1099: athrow         
        //  1100: aload           12
        //  1102: aload           13
        //  1104: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  1107: aload           4
        //  1109: ifnonnull       1129
        //  1112: ifne            1128
        //  1115: goto            1122
        //  1118: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1121: athrow         
        //  1122: iconst_0       
        //  1123: ireturn        
        //  1124: invokestatic    me/frep/vulcan/spigot/Vulcan_v.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1127: athrow         
        //  1128: iconst_1       
        //  1129: ireturn        
        //    StackMapTable: 00 91 FF 00 1A 00 04 07 00 02 07 00 04 04 07 00 80 00 01 07 00 70 03 41 07 00 70 03 40 07 00 04 4D 07 00 70 03 41 07 00 70 03 40 07 00 04 FF 00 1E 00 05 07 00 02 07 00 04 04 07 00 80 07 00 02 00 01 07 00 70 03 41 07 00 70 03 47 01 53 07 00 70 03 41 07 00 70 03 FF 00 10 00 05 07 00 02 07 00 04 04 07 00 80 07 00 02 00 02 01 01 4A 07 00 70 03 41 07 00 70 03 FF 00 10 00 05 07 00 02 07 00 04 04 07 00 80 07 00 02 00 02 01 01 4A 07 00 70 03 41 07 00 70 03 58 07 00 70 FF 00 03 00 05 07 00 02 07 00 04 04 07 00 80 07 00 02 00 02 01 01 44 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 53 01 4A 07 00 70 03 41 07 00 70 03 5B 07 00 70 43 01 44 07 00 70 03 40 07 00 02 FF 00 20 00 07 07 00 02 07 00 04 04 07 00 80 07 00 02 07 00 D4 07 00 D4 00 01 07 00 70 03 47 07 00 70 03 42 07 00 70 03 41 07 00 D4 4F 07 00 70 03 40 01 00 FF 00 21 00 09 07 00 02 07 00 04 04 07 00 80 07 00 02 07 00 D4 07 00 D4 07 01 25 07 01 25 00 01 07 00 70 03 47 07 00 70 03 42 07 00 70 03 41 07 01 25 4F 07 00 70 03 40 01 00 FF 00 21 00 0B 07 00 02 07 00 04 04 07 00 80 07 00 02 07 00 D4 07 00 D4 07 01 25 07 01 25 07 00 3B 07 00 3B 00 01 07 00 70 03 49 07 00 70 43 07 00 3B 45 07 00 70 03 02 41 07 00 3B 4F 07 00 70 03 41 07 00 70 03 47 07 00 3B FF 00 19 00 0D 07 00 02 07 00 04 04 07 00 80 07 00 02 07 00 D4 07 00 D4 07 01 25 07 01 25 07 00 3B 07 00 3B 07 00 3B 07 00 3B 00 01 07 00 70 03 47 07 00 70 03 42 07 00 70 03 41 07 00 3B 4F 07 00 70 03 41 07 00 70 03 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     23     26     30     Ljava/lang/RuntimeException;
        //  19     32     32     36     Ljava/lang/RuntimeException;
        //  37     48     51     55     Ljava/lang/RuntimeException;
        //  42     57     57     61     Ljava/lang/RuntimeException;
        //  67     90     93     97     Ljava/lang/RuntimeException;
        //  87     99     99     103    Ljava/lang/RuntimeException;
        //  111    128    131    135    Ljava/lang/RuntimeException;
        //  125    137    137    141    Ljava/lang/RuntimeException;
        //  158    166    169    173    Ljava/lang/RuntimeException;
        //  163    175    175    179    Ljava/lang/RuntimeException;
        //  196    204    207    211    Ljava/lang/RuntimeException;
        //  201    213    213    217    Ljava/lang/RuntimeException;
        //  217    239    242    246    Ljava/lang/RuntimeException;
        //  246    251    251    255    Ljava/lang/RuntimeException;
        //  275    283    286    290    Ljava/lang/RuntimeException;
        //  280    292    292    296    Ljava/lang/RuntimeException;
        //  316    324    327    331    Ljava/lang/RuntimeException;
        //  321    333    333    337    Ljava/lang/RuntimeException;
        //  357    365    368    372    Ljava/lang/RuntimeException;
        //  362    374    374    378    Ljava/lang/RuntimeException;
        //  398    406    409    413    Ljava/lang/RuntimeException;
        //  403    415    415    419    Ljava/lang/RuntimeException;
        //  439    447    450    454    Ljava/lang/RuntimeException;
        //  444    456    456    460    Ljava/lang/RuntimeException;
        //  480    488    491    495    Ljava/lang/RuntimeException;
        //  485    497    497    501    Ljava/lang/RuntimeException;
        //  521    529    532    536    Ljava/lang/RuntimeException;
        //  526    538    538    542    Ljava/lang/RuntimeException;
        //  562    570    573    577    Ljava/lang/RuntimeException;
        //  567    579    579    583    Ljava/lang/RuntimeException;
        //  603    611    614    618    Ljava/lang/RuntimeException;
        //  608    620    620    624    Ljava/lang/RuntimeException;
        //  644    652    655    659    Ljava/lang/RuntimeException;
        //  649    661    661    665    Ljava/lang/RuntimeException;
        //  685    693    696    700    Ljava/lang/RuntimeException;
        //  690    702    702    706    Ljava/lang/RuntimeException;
        //  726    734    737    741    Ljava/lang/RuntimeException;
        //  731    743    743    747    Ljava/lang/RuntimeException;
        //  747    772    775    779    Ljava/lang/RuntimeException;
        //  779    784    784    788    Ljava/lang/RuntimeException;
        //  809    819    822    826    Ljava/lang/RuntimeException;
        //  816    831    834    838    Ljava/lang/RuntimeException;
        //  826    841    841    845    Ljava/lang/RuntimeException;
        //  847    860    863    867    Ljava/lang/RuntimeException;
        //  890    900    903    907    Ljava/lang/RuntimeException;
        //  897    912    915    919    Ljava/lang/RuntimeException;
        //  907    922    922    926    Ljava/lang/RuntimeException;
        //  928    941    944    948    Ljava/lang/RuntimeException;
        //  971    981    984    988    Ljava/lang/RuntimeException;
        //  978    995    998    1002   Ljava/lang/RuntimeException;
        //  988    1005   1008   1012   Ljava/lang/RuntimeException;
        //  1017   1030   1033   1037   Ljava/lang/RuntimeException;
        //  1022   1039   1039   1043   Ljava/lang/RuntimeException;
        //  1064   1074   1077   1081   Ljava/lang/RuntimeException;
        //  1071   1086   1089   1093   Ljava/lang/RuntimeException;
        //  1081   1096   1096   1100   Ljava/lang/RuntimeException;
        //  1102   1115   1118   1122   Ljava/lang/RuntimeException;
        //  1112   1124   1124   1128   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0826:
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
    
    protected boolean Vulcan_P(final Object[] array) {
        return array[0] instanceof Vulcan_v;
    }
    
    @Override
    public int hashCode() {
        final long n = Vulcan_v.a ^ 0x1C52FE2A19ABL;
        final int n2 = (((1 * 59 + this.Vulcan_k(new Object[0])) * 59 + this.Vulcan_b(new Object[0])) * 59 + this.Vulcan_d(new Object[0])) * 59 + this.Vulcan_U(new Object[0]);
        final long doubleToLongBits = Double.doubleToLongBits(this.Vulcan_E(new Object[0]));
        final int n3 = n2 * 59 + (int)(doubleToLongBits >>> 32 ^ doubleToLongBits);
        final AbstractCheck[] vulcan_C = Vulcan_J.Vulcan_C();
        final long doubleToLongBits2 = Double.doubleToLongBits(this.Vulcan_y(new Object[0]));
        final int n4 = n3 * 59 + (int)(doubleToLongBits2 >>> 32 ^ doubleToLongBits2);
        final long doubleToLongBits3 = Double.doubleToLongBits(this.Vulcan_V(new Object[0]));
        final int n5 = n4 * 59 + (int)(doubleToLongBits3 >>> 32 ^ doubleToLongBits3);
        final long doubleToLongBits4 = Double.doubleToLongBits(this.Vulcan_v(new Object[0]));
        final int n6 = n5 * 59 + (int)(doubleToLongBits4 >>> 32 ^ doubleToLongBits4);
        final long doubleToLongBits5 = Double.doubleToLongBits(this.Vulcan_s(new Object[0]));
        final int n7 = n6 * 59 + (int)(doubleToLongBits5 >>> 32 ^ doubleToLongBits5);
        final AbstractCheck[] array = vulcan_C;
        final long doubleToLongBits6 = Double.doubleToLongBits(this.Vulcan_M(new Object[0]));
        final int n8 = n7 * 59 + (int)(doubleToLongBits6 >>> 32 ^ doubleToLongBits6);
        final long doubleToLongBits7 = Double.doubleToLongBits(this.Vulcan_g(new Object[0]));
        final int n9 = n8 * 59 + (int)(doubleToLongBits7 >>> 32 ^ doubleToLongBits7);
        final long doubleToLongBits8 = Double.doubleToLongBits(this.Vulcan_d(new Object[0]));
        final int n10 = n9 * 59 + (int)(doubleToLongBits8 >>> 32 ^ doubleToLongBits8);
        final long doubleToLongBits9 = Double.doubleToLongBits(this.Vulcan_c(new Object[0]));
        final int n11 = n10 * 59 + (int)(doubleToLongBits9 >>> 32 ^ doubleToLongBits9);
        final long doubleToLongBits10 = Double.doubleToLongBits(this.Vulcan_Z(new Object[0]));
        final int n12 = n11 * 59 + (int)(doubleToLongBits10 >>> 32 ^ doubleToLongBits10);
        final long doubleToLongBits11 = Double.doubleToLongBits(this.Vulcan_r(new Object[0]));
        final int n13 = ((n12 * 59 + (int)(doubleToLongBits11 >>> 32 ^ doubleToLongBits11)) * 59 + Float.floatToIntBits(this.Vulcan_x(new Object[0]))) * 59 + Float.floatToIntBits(this.Vulcan_g(new Object[0]));
        final Entity vulcan_J = this.Vulcan_J(new Object[0]);
        int n14 = 0;
        int hashCode = 0;
        Label_0496: {
            Entity entity2 = null;
            Label_0493: {
                Label_0482: {
                    Entity entity;
                    try {
                        n14 = n13 * 59;
                        entity = (entity2 = vulcan_J);
                        if (array != null) {
                            break Label_0493;
                        }
                        if (entity == null) {
                            break Label_0482;
                        }
                        break Label_0482;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (entity == null) {
                            hashCode = 43;
                            break Label_0496;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                entity2 = vulcan_J;
            }
            hashCode = entity2.hashCode();
        }
        final int n15 = n14 + hashCode;
        final Deque vulcan_n = this.Vulcan_n(new Object[0]);
        int n16 = 0;
        int hashCode2 = 0;
        Label_0544: {
            Deque deque2 = null;
            Label_0541: {
                Label_0530: {
                    Deque deque;
                    try {
                        n16 = n15 * 59;
                        deque = (deque2 = vulcan_n);
                        if (array != null) {
                            break Label_0541;
                        }
                        if (deque == null) {
                            break Label_0530;
                        }
                        break Label_0530;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (deque == null) {
                            hashCode2 = 43;
                            break Label_0544;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                deque2 = vulcan_n;
            }
            hashCode2 = deque2.hashCode();
        }
        final int n17 = n16 + hashCode2;
        final Vulcan_sB vulcan_n2 = this.Vulcan_n(new Object[0]);
        int n18 = 0;
        int hashCode3 = 0;
        Label_0592: {
            Vulcan_sB vulcan_sB2 = null;
            Label_0589: {
                Label_0578: {
                    Vulcan_sB vulcan_sB;
                    try {
                        n18 = n17 * 59;
                        vulcan_sB = (vulcan_sB2 = vulcan_n2);
                        if (array != null) {
                            break Label_0589;
                        }
                        if (vulcan_sB == null) {
                            break Label_0578;
                        }
                        break Label_0578;
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                    try {
                        if (vulcan_sB == null) {
                            hashCode3 = 43;
                            break Label_0592;
                        }
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                vulcan_sB2 = vulcan_n2;
            }
            hashCode3 = vulcan_sB2.hashCode();
        }
        final int n19 = n18 + hashCode3;
        final Vulcan_sB vulcan_v = this.Vulcan_v(new Object[0]);
        int n20 = 0;
        int hashCode4 = 0;
        Label_0640: {
            Vulcan_sB vulcan_sB4 = null;
            Label_0637: {
                Label_0626: {
                    Vulcan_sB vulcan_sB3;
                    try {
                        n20 = n19 * 59;
                        vulcan_sB3 = (vulcan_sB4 = vulcan_v);
                        if (array != null) {
                            break Label_0637;
                        }
                        if (vulcan_sB3 == null) {
                            break Label_0626;
                        }
                        break Label_0626;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                    try {
                        if (vulcan_sB3 == null) {
                            hashCode4 = 43;
                            break Label_0640;
                        }
                    }
                    catch (final RuntimeException ex8) {
                        throw a(ex8);
                    }
                }
                vulcan_sB4 = vulcan_v;
            }
            hashCode4 = vulcan_sB4.hashCode();
        }
        final int n21 = n20 + hashCode4;
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return n21;
    }
    
    @Override
    public String toString() {
        final long n = Vulcan_v.a ^ 0x7E9EFB6230EL;
        Vulcan_J.Vulcan_C();
        String string;
        try {
            string = Vulcan_v.b[6] + this.Vulcan_J(new Object[0]) + Vulcan_v.b[2] + this.Vulcan_n(new Object[0]) + Vulcan_v.b[4] + this.Vulcan_k(new Object[0]) + Vulcan_v.b[9] + this.Vulcan_b(new Object[0]) + Vulcan_v.b[11] + this.Vulcan_d(new Object[0]) + Vulcan_v.b[14] + this.Vulcan_U(new Object[0]) + Vulcan_v.b[16] + this.Vulcan_E(new Object[0]) + Vulcan_v.b[18] + this.Vulcan_y(new Object[0]) + Vulcan_v.b[19] + this.Vulcan_V(new Object[0]) + Vulcan_v.b[10] + this.Vulcan_v(new Object[0]) + Vulcan_v.b[13] + this.Vulcan_s(new Object[0]) + Vulcan_v.b[1] + this.Vulcan_M(new Object[0]) + Vulcan_v.b[5] + this.Vulcan_g(new Object[0]) + Vulcan_v.b[3] + this.Vulcan_d(new Object[0]) + Vulcan_v.b[17] + this.Vulcan_c(new Object[0]) + Vulcan_v.b[8] + this.Vulcan_Z(new Object[0]) + Vulcan_v.b[15] + this.Vulcan_r(new Object[0]) + Vulcan_v.b[0] + this.Vulcan_x(new Object[0]) + Vulcan_v.b[12] + this.Vulcan_g(new Object[0]) + Vulcan_v.b[7] + this.Vulcan_n(new Object[0]) + Vulcan_v.b[20] + this.Vulcan_v(new Object[0]) + ")";
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_J.Vulcan_l(new AbstractCheck[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return string;
    }
    
    static {
        a = Vulcan_a.a(-3160619141123475990L, -3883248802010065933L, MethodHandles.lookup().lookupClass()).a(146587714858199L);
        final long n = Vulcan_v.a ^ 0x74A3D843E42EL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[21];
        int n2 = 0;
        String s;
        int n3 = (s = "]N\u0001\u0011Q\u0087Y\u00f8 \u0098\u0089\u00c7º- g\bCP\f\u00c0\u00e3\u0099\u001b\u00cf\u0010l¬\u00d5\u0012\u0087P\u00db¿\u00f2\u00fd\u000b\n$G\u0084¬\b\u0091Jl\u00f4r46\u00cf\u0010_fMf\u00c6°\u00c7]\u00ca\u00db\u00f1\u0093«\u00cd·1\b!\u001cyuXdr*\u0018\u00f4®s¶\u007fhT\u008b\u00fb¸%h\u00c4\u0006\u0080\u0003¦\u00ffN5\u001c\u00dcn8\u0018\u00cd4V\u00d84\u00c0¬a/\u00ddj\u0000\u000b$\u00f7º§\u0083I\u008bn\u00d2\u00fa\u00f3\u0010\u009c\u00f8\u00ef`9\u00fc\u000f\u001b\u00c8\u0014\u00dd\u0089$h\u008a¹\u0010_fMf\u00c6°\u00c7]#P\u0082\u00ed%\u00ef|:\u0018<°E\bi\u00c2i\u0003£©\u0095\u00d8x\u001f\u00c9\u00cd\u008f\\~m\u00cb\n\u0094\u0099\u0010_fMf\u00c6°\u00c7]\u0086h>\u00fc\u0010\u00d9A\u00fd\u0010\u00c8¾7\u000b\u001a\u0098\u00ff\u008f\b\u007fSQ.G£}\u0018<°E\bi\u00c2i\u0003z\u00f6!9\u00ed\u00f5T\u008f\u00e7\u0095w\u00edj_°\u0011(<°E\bi\u00c2i\u0003z\u00f6!9\u00ed\u00f5T\u008fT·EG>\u0010M2¾\u00dc\u00d8\u000ff#¥\u00d0\u00ef\u00e7\u00de\u001cT4\u00c9\u0086\u0010\u009c\u00f8\u00ef`9\u00fc\u000f\u001b[W·o%\u00e0¤\u0094\u0018<°E\bi\u00c2i\u0003\n\u0094¥³\u00810\u00e2\u0082¢\u0000\u00ddF\u00f7¡>T\u0010\u009c\u00f8\u00ef`9\u00fc\u000f\u001b8\u0092\u00eb0@Y´\u00e8\u0018<°E\bi\u00c2i\u0003£©\u0095\u00d8x\u001f\u00c9\u00cd9g\u00f7\u0013¸\u00f1\u00d5$").length();
        int n4 = 16;
        int n5 = -1;
    Label_0143:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "<°E\bi\u00c2i\u0003\u00c9\u008d¯\u00dc_\u00e2Z\u0093\u00d5\u00f5\u007fL\u00ef°\u00fc' \u00c5\u00d2\u00eb³%\u00d9B\u0014\u0016R@\u008f\u00ec\u0096§AaZKª\u0014\u0080M%¸\u0005\u00f4¿c¡Tr").length();
                            n4 = 24;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0143;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
        Vulcan_c = new Vulcan_sB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
