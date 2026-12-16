// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import com.google.common.collect.Maps;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import java.util.Random;
import java.io.Serializable;
import java.util.Map;

public enum Vulcan_L implements Vulcan_QR
{
    public static final Vulcan_L DOWN;
    public static final Vulcan_L UP;
    public static final Vulcan_L NORTH;
    public static final Vulcan_L SOUTH;
    public static final Vulcan_L WEST;
    public static final Vulcan_L EAST;
    private final int Vulcan_i;
    private final int Vulcan_B;
    private final int Vulcan_u;
    private final String Vulcan_Q;
    private final Vulcan_Qu Vulcan_e;
    private final Vulcan_Q3 Vulcan_A;
    private final Vulcan__4 Vulcan_L;
    private static final Vulcan_L[] Vulcan_R;
    private static final Vulcan_L[] Vulcan_D;
    private static final Map Vulcan_m;
    private static final String Vulcan_S;
    private static final Vulcan_L[] Vulcan_b;
    private static final long a;
    private static final String[] b;
    
    private Vulcan_L(final String name, final int ordinal, final int vulcan_i, final int vulcan_B, final int vulcan_u, final String vulcan_Q, final Vulcan_Q3 vulcan_A, final Vulcan_Qu vulcan_e, final Vulcan__4 vulcan_L) {
        this.Vulcan_i = vulcan_i;
        this.Vulcan_u = vulcan_u;
        this.Vulcan_B = vulcan_B;
        this.Vulcan_Q = vulcan_Q;
        this.Vulcan_e = vulcan_e;
        this.Vulcan_A = vulcan_A;
        this.Vulcan_L = vulcan_L;
    }
    
    public int Vulcan_p() {
        return this.Vulcan_i;
    }
    
    public int Vulcan_L() {
        return this.Vulcan_u;
    }
    
    public Vulcan_Q3 Vulcan_I() {
        return this.Vulcan_A;
    }
    
    public Vulcan_L Vulcan_p() {
        return Vulcan_X(this.Vulcan_B);
    }
    
    public Vulcan_L Vulcan_n(final Vulcan_Qu p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          62682814199463
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    11: astore          4
        //    13: getstatic       me/frep/vulcan/spigot/Vulcan_sd.Vulcan_o:[I
        //    16: aload_1        
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_Qu.ordinal:()I
        //    20: iaload         
        //    21: tableswitch {
        //                2: 48
        //                3: 111
        //                4: 167
        //          default: 223
        //        }
        //    48: aload_0        
        //    49: aload           4
        //    51: ifnull          110
        //    54: goto            61
        //    57: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    60: athrow         
        //    61: getstatic       me/frep/vulcan/spigot/Vulcan_L.WEST:Lme/frep/vulcan/spigot/Vulcan_L;
        //    64: if_acmpeq       109
        //    67: goto            74
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    73: athrow         
        //    74: aload_0        
        //    75: aload           4
        //    77: ifnull          110
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    86: athrow         
        //    87: getstatic       me/frep/vulcan/spigot/Vulcan_L.EAST:Lme/frep/vulcan/spigot/Vulcan_L;
        //    90: if_acmpeq       109
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //    99: athrow         
        //   100: aload_0        
        //   101: invokespecial   me/frep/vulcan/spigot/Vulcan_L.Vulcan_U:()Lme/frep/vulcan/spigot/Vulcan_L;
        //   104: areturn        
        //   105: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   108: athrow         
        //   109: aload_0        
        //   110: areturn        
        //   111: aload_0        
        //   112: aload           4
        //   114: ifnull          166
        //   117: getstatic       me/frep/vulcan/spigot/Vulcan_L.UP:Lme/frep/vulcan/spigot/Vulcan_L;
        //   120: if_acmpeq       165
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   129: athrow         
        //   130: aload_0        
        //   131: aload           4
        //   133: ifnull          166
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   142: athrow         
        //   143: getstatic       me/frep/vulcan/spigot/Vulcan_L.DOWN:Lme/frep/vulcan/spigot/Vulcan_L;
        //   146: if_acmpeq       165
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   155: athrow         
        //   156: aload_0        
        //   157: invokevirtual   me/frep/vulcan/spigot/Vulcan_L.Vulcan_h:()Lme/frep/vulcan/spigot/Vulcan_L;
        //   160: areturn        
        //   161: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   164: athrow         
        //   165: aload_0        
        //   166: areturn        
        //   167: aload_0        
        //   168: aload           4
        //   170: ifnull          222
        //   173: getstatic       me/frep/vulcan/spigot/Vulcan_L.NORTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //   176: if_acmpeq       221
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   185: athrow         
        //   186: aload_0        
        //   187: aload           4
        //   189: ifnull          222
        //   192: goto            199
        //   195: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   198: athrow         
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_L.SOUTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //   202: if_acmpeq       221
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   211: athrow         
        //   212: aload_0        
        //   213: invokespecial   me/frep/vulcan/spigot/Vulcan_L.Vulcan_D:()Lme/frep/vulcan/spigot/Vulcan_L;
        //   216: areturn        
        //   217: invokestatic    me/frep/vulcan/spigot/Vulcan_L.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   220: athrow         
        //   221: aload_0        
        //   222: areturn        
        //   223: new             Ljava/lang/IllegalStateException;
        //   226: dup            
        //   227: new             Ljava/lang/StringBuilder;
        //   230: dup            
        //   231: invokespecial   java/lang/StringBuilder.<init>:()V
        //   234: getstatic       me/frep/vulcan/spigot/Vulcan_L.b:[Ljava/lang/String;
        //   237: iconst_1       
        //   238: aaload         
        //   239: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   242: aload_1        
        //   243: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   246: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   249: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   252: athrow         
        //    StackMapTable: 00 21 FD 00 30 04 07 00 69 48 07 00 53 43 07 00 02 48 07 00 53 03 48 07 00 53 43 07 00 02 48 07 00 53 03 44 07 00 53 03 40 07 00 02 00 4E 07 00 53 03 48 07 00 53 43 07 00 02 48 07 00 53 03 44 07 00 53 03 40 07 00 02 00 4E 07 00 53 03 48 07 00 53 43 07 00 02 48 07 00 53 03 44 07 00 53 03 40 07 00 02 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  13     54     57     61     Ljava/lang/IllegalStateException;
        //  48     67     70     74     Ljava/lang/IllegalStateException;
        //  61     80     83     87     Ljava/lang/IllegalStateException;
        //  74     93     96     100    Ljava/lang/IllegalStateException;
        //  87     105    105    109    Ljava/lang/IllegalStateException;
        //  111    123    126    130    Ljava/lang/IllegalStateException;
        //  117    136    139    143    Ljava/lang/IllegalStateException;
        //  130    149    152    156    Ljava/lang/IllegalStateException;
        //  143    161    161    165    Ljava/lang/IllegalStateException;
        //  167    179    182    186    Ljava/lang/IllegalStateException;
        //  173    192    195    199    Ljava/lang/IllegalStateException;
        //  186    205    208    212    Ljava/lang/IllegalStateException;
        //  199    217    217    221    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0048:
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
    
    public Vulcan_L Vulcan_h() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x1295658B0BFDL;
        try {
            switch (Vulcan_sd.Vulcan_T[this.ordinal()]) {
                case 1: {
                    return me.frep.vulcan.spigot.Vulcan_L.EAST;
                }
                case 2: {
                    break;
                }
                case 3: {
                    return me.frep.vulcan.spigot.Vulcan_L.WEST;
                }
                case 4: {
                    return me.frep.vulcan.spigot.Vulcan_L.NORTH;
                }
                default: {
                    throw new IllegalStateException(me.frep.vulcan.spigot.Vulcan_L.b[5] + this);
                }
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return me.frep.vulcan.spigot.Vulcan_L.SOUTH;
    }
    
    private Vulcan_L Vulcan_U() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x51AD58CA99F3L;
        try {
            switch (Vulcan_sd.Vulcan_T[this.ordinal()]) {
                case 1: {
                    return me.frep.vulcan.spigot.Vulcan_L.DOWN;
                }
                case 3: {
                    return me.frep.vulcan.spigot.Vulcan_L.UP;
                }
                case 5: {
                    return me.frep.vulcan.spigot.Vulcan_L.NORTH;
                }
                case 6: {
                    return me.frep.vulcan.spigot.Vulcan_L.SOUTH;
                }
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        throw new IllegalStateException(me.frep.vulcan.spigot.Vulcan_L.b[11] + this);
    }
    
    private Vulcan_L Vulcan_D() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x1D5BC4EE2B7FL;
        try {
            switch (Vulcan_sd.Vulcan_T[this.ordinal()]) {
                case 2: {
                    return me.frep.vulcan.spigot.Vulcan_L.DOWN;
                }
                case 4: {
                    return me.frep.vulcan.spigot.Vulcan_L.UP;
                }
                case 5: {
                    return me.frep.vulcan.spigot.Vulcan_L.EAST;
                }
                case 6: {
                    return me.frep.vulcan.spigot.Vulcan_L.WEST;
                }
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        throw new IllegalStateException(me.frep.vulcan.spigot.Vulcan_L.b[9] + this);
    }
    
    public Vulcan_L Vulcan_Z() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x6E13F830115EL;
        try {
            switch (Vulcan_sd.Vulcan_T[this.ordinal()]) {
                case 1: {
                    return me.frep.vulcan.spigot.Vulcan_L.WEST;
                }
                case 2: {
                    break;
                }
                case 3: {
                    return me.frep.vulcan.spigot.Vulcan_L.EAST;
                }
                case 4: {
                    return me.frep.vulcan.spigot.Vulcan_L.SOUTH;
                }
                default: {
                    throw new IllegalStateException(me.frep.vulcan.spigot.Vulcan_L.b[15] + this);
                }
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return me.frep.vulcan.spigot.Vulcan_L.NORTH;
    }
    
    public int Vulcan_A() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x3ECF05B09F74L;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Vulcan_L vulcan_L = null;
        Label_0033: {
            try {
                vulcan_L = this;
                if (vulcan_b == null) {
                    return vulcan_L.Vulcan_A.Vulcan_W();
                }
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.X;
                if (vulcan_Qu == vulcan_Qu2) {
                    break Label_0033;
                }
                return 0;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.X;
                if (vulcan_Qu != vulcan_Qu2) {
                    return 0;
                }
                vulcan_L = this;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_L.Vulcan_A.Vulcan_W();
        vulcan_W = 0;
        return vulcan_W;
    }
    
    public int Vulcan_k() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x124510A19757L;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Vulcan_L vulcan_L = null;
        Label_0033: {
            try {
                vulcan_L = this;
                if (vulcan_b == null) {
                    return vulcan_L.Vulcan_A.Vulcan_W();
                }
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.Y;
                if (vulcan_Qu == vulcan_Qu2) {
                    break Label_0033;
                }
                return 0;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.Y;
                if (vulcan_Qu != vulcan_Qu2) {
                    return 0;
                }
                vulcan_L = this;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_L.Vulcan_A.Vulcan_W();
        vulcan_W = 0;
        return vulcan_W;
    }
    
    public int Vulcan_e() {
        final long n = me.frep.vulcan.spigot.Vulcan_L.a ^ 0x32E3BBB90C43L;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Vulcan_L vulcan_L = null;
        Label_0033: {
            try {
                vulcan_L = this;
                if (vulcan_b == null) {
                    return vulcan_L.Vulcan_A.Vulcan_W();
                }
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.Z;
                if (vulcan_Qu == vulcan_Qu2) {
                    break Label_0033;
                }
                return 0;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_Qu vulcan_Qu = this.Vulcan_e;
                final Vulcan_Qu vulcan_Qu2 = Vulcan_Qu.Z;
                if (vulcan_Qu != vulcan_Qu2) {
                    return 0;
                }
                vulcan_L = this;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_L.Vulcan_A.Vulcan_W();
        vulcan_W = 0;
        return vulcan_W;
    }
    
    public String Vulcan_B() {
        return this.Vulcan_Q;
    }
    
    public Vulcan_Qu Vulcan_K() {
        return this.Vulcan_e;
    }
    
    public static Vulcan_L Vulcan_v(final String s) {
        final long n = Vulcan_L.a ^ 0x6F1CB77A03CL;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0027: {
            try {
                final Serializable value = s;
                if (vulcan_b == null) {
                    return (Vulcan_L)value;
                }
                if (s == null) {
                    break Label_0027;
                }
                break Label_0027;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final Serializable value = Vulcan_L.Vulcan_m.get(s.toLowerCase());
        return (Vulcan_L)value;
    }
    
    public static Vulcan_L Vulcan_X(final int n) {
        return Vulcan_L.Vulcan_R[Vulcan_ej.Vulcan_i(new Object[] { Vulcan_L.a ^ 0x6BDB96AFACDAL ^ 0x3ABFA721AC0DL, n % Vulcan_L.Vulcan_R.length })];
    }
    
    public static Vulcan_L Vulcan_f(final int n) {
        return Vulcan_L.Vulcan_D[Vulcan_ej.Vulcan_i(new Object[] { Vulcan_L.a ^ 0x616140A1611CL ^ 0x3005712F61CBL, n % Vulcan_L.Vulcan_D.length })];
    }
    
    public static Vulcan_L Vulcan_l(final double n) {
        return Vulcan_f(Vulcan_ej.Vulcan_Q(new Object[] { Vulcan_L.a ^ 0x20CE854D1B35L ^ 0x53EF60BD0E5AL, n / 90.0 + 0.5 }) & 0x3);
    }
    
    public static Vulcan_L Vulcan_N(final Random random) {
        return values()[random.nextInt(values().length)];
    }
    
    public static Vulcan_L Vulcan_A(final float n, final float n2, final float n3) {
        final long n4 = Vulcan_L.a ^ 0x7CA16E713BFL;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final Vulcan_L north = Vulcan_L.NORTH;
        final String s = vulcan_b;
        float n5 = Float.MIN_VALUE;
        final Vulcan_L[] values = values();
        final int length = values.length;
        int i = 0;
        Vulcan_L vulcan_L = null;
        while (i < length) {
            vulcan_L = values[i];
            if (s == null) {
                return vulcan_L;
            }
            final Vulcan_L vulcan_L2 = vulcan_L;
            final float n6 = n * vulcan_L2.Vulcan_L.Vulcan_O(new Object[0]) + n2 * vulcan_L2.Vulcan_L.Vulcan_A(new Object[0]) + n3 * vulcan_L2.Vulcan_L.Vulcan_m(new Object[0]);
            Label_0135: {
                Label_0132: {
                    try {
                        if (s == null) {
                            break Label_0135;
                        }
                        if (n6 <= n5) {
                            break Label_0132;
                        }
                    }
                    catch (final IllegalStateException ex) {
                        throw a(ex);
                    }
                    n5 = n6;
                }
                ++i;
            }
            if (s == null) {
                break;
            }
        }
        return vulcan_L;
    }
    
    @Override
    public String toString() {
        return this.Vulcan_Q;
    }
    
    @Override
    public String Vulcan_d() {
        return this.Vulcan_Q;
    }
    
    public Vulcan__4 Vulcan_c() {
        return this.Vulcan_L;
    }
    
    private static Vulcan_L[] Vulcan_i() {
        return new Vulcan_L[] { Vulcan_L.DOWN, Vulcan_L.UP, Vulcan_L.NORTH, Vulcan_L.SOUTH, Vulcan_L.WEST, Vulcan_L.EAST };
    }
    
    static {
        a = Vulcan_a.a(5449885580179349631L, 4822713124663231695L, MethodHandles.lookup().lookupClass()).a(58354056017090L);
        final long n = Vulcan_L.a ^ 0x150FADFFE766L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[18];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00d0\u00048\u00cc\u00f4\u0098\u0007\u001b(\u000bª¡\u00c4\u00ed+\u00cdf´¹\u00ad\u0013¿2©\u00d9\u0087\u00e3\u00c1¼\u00c2\u00e7?£\u00d9\u00c2\u0000ª\u0015¦nWA\u00d7\u0083µB\u0012\u009e%\u0010Tk\u00ad\u008bd%¢_°R\\C\u00c5I\u0092¥\b\u009bN\u00ce\u00dbm%²g\bw\u00f3\u0093\u00e5\u001f8\t\u00c3(\u000bª¡\u00c4\u00ed+\u00cdf\u008f±\u00c9K:8Yv\u00e1\u0001R8l\u0097\u0085\u00c3C \u00c05*Z\u009f\u0012N£$v9o\u00ef\u00c1\b\u00f3l\u0093\u00d8\u001f\u0004\u0099;\b\u0094t/\u0092§\u00da\u0083\u0000\b\u00c4\u0016\u00e5\u00d4\u009d\u00cd\u0099\u00ad(\u000bª¡\u00c4\u00ed+\u00cdf{c¿_jª\u00e3¹@«\nW\u00dd\u00dd\u00f8s¢\u0016)>LA\u00d5\u00eb!\u00fewW\u00dd\u0017W¾\b\u0090ªP¦\u00de\u00e4\u00139(\u000bª¡\u00c4\u00ed+\u00cdfL,\u00fc\u00de'8n\u001cQ\n&Y\u0000>\u0083\u00e4\u008d«\u00f4\u00d6;\u00da\u00de¶\u00f59\u00ebn\u00de8\u008d\u00d0\b\u009fcPr\u001d5\u0002\u008a\b\u00ca!&©\b\u00c4l\u009f\b\u0015\u00cd\u00f4»q5=y \u000bª¡\u00c4\u00ed+\u00cdf\u009d©#b¬\u0094>\u007f\u0019¶Z\u0013L\u00ff\u00c7\u00f5\u0001\u00da\u0088¨L\u0089k,").length();
        int n4 = 8;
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
                            n3 = (s = "±\u00c2\u00f04]c|\u001e\b\by/F\u00d40c\u00f6").length();
                            n4 = 8;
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
        Vulcan_S = Vulcan_L.b[2];
        final String[] b3 = Vulcan_L.b;
        DOWN = new Vulcan_L(b3[14], 0, 0, 1, -1, b3[16], Vulcan_Q3.NEGATIVE, Vulcan_Qu.Y, new Vulcan__4(0, -1, 0));
        UP = new Vulcan_L(b3[6], 1, 1, 0, -1, b3[12], Vulcan_Q3.POSITIVE, Vulcan_Qu.Y, new Vulcan__4(0, 1, 0));
        NORTH = new Vulcan_L(b3[8], 2, 2, 3, 2, b3[4], Vulcan_Q3.NEGATIVE, Vulcan_Qu.Z, new Vulcan__4(0, 0, -1));
        SOUTH = new Vulcan_L(b3[0], 3, 3, 2, 0, b3[3], Vulcan_Q3.POSITIVE, Vulcan_Qu.Z, new Vulcan__4(0, 0, 1));
        WEST = new Vulcan_L(b3[17], 4, 4, 5, 1, b3[13], Vulcan_Q3.NEGATIVE, Vulcan_Qu.X, new Vulcan__4(-1, 0, 0));
        EAST = new Vulcan_L(b3[7], 5, 5, 4, 3, b3[10], Vulcan_Q3.POSITIVE, Vulcan_Qu.X, new Vulcan__4(1, 0, 0));
        Vulcan_b = Vulcan_i();
        Vulcan_R = new Vulcan_L[6];
        Vulcan_D = new Vulcan_L[4];
        Vulcan_m = Maps.newHashMap();
        for (final Vulcan_L vulcan_L : values()) {
            try {
                Vulcan_L.Vulcan_R[vulcan_L.Vulcan_i] = vulcan_L;
                if (vulcan_L.Vulcan_K().Vulcan_q()) {
                    Vulcan_L.Vulcan_D[vulcan_L.Vulcan_u] = vulcan_L;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            Vulcan_L.Vulcan_m.put(vulcan_L.Vulcan_B().toLowerCase(), vulcan_L);
        }
    }
    
    private static IllegalStateException a(final IllegalStateException ex) {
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
