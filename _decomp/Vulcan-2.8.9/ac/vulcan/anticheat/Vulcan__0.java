// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan__0
{
    private static volatile Vulcan_Qz Vulcan_Y;
    private final StringBuffer Vulcan_p;
    private final Object Vulcan_G;
    private final Vulcan_Qz Vulcan_W;
    private static final long b;
    private static final String c;
    
    public static Vulcan_Qz Vulcan_p(final Object[] array) {
        return Vulcan__0.Vulcan_Y;
    }
    
    public static void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_Qz vulcan_Qz = (Vulcan_Qz)array[1];
        final long n = Vulcan__0.b ^ longValue;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        Vulcan_Qz vulcan_Y = null;
        Label_0062: {
            Label_0046: {
                Vulcan_Qz vulcan_Qz2;
                try {
                    vulcan_Qz2 = (vulcan_Y = vulcan_Qz);
                    if (vulcan_j != 0) {
                        break Label_0062;
                    }
                    if (vulcan_Qz2 == null) {
                        break Label_0046;
                    }
                    break Label_0046;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (vulcan_Qz2 == null) {
                        throw new IllegalArgumentException(Vulcan__0.c);
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_Y = vulcan_Qz;
        }
        Vulcan__0.Vulcan_Y = vulcan_Y;
    }
    
    public static String Vulcan_j(final Object[] array) {
        return Vulcan__N.Vulcan_h(new Object[] { array[0] });
    }
    
    public static String Vulcan_e(final Object[] array) {
        return Vulcan__N.Vulcan_z(new Object[] { array[0], array[1] });
    }
    
    public static String Vulcan_O(final Object[] array) {
        return Vulcan__N.Vulcan__(new Object[] { array[0], array[1], new Boolean((boolean)array[2]), new Boolean(false), null });
    }
    
    public static String Vulcan_L(final Object[] array) {
        return Vulcan__N.Vulcan__(new Object[] { array[0], array[1], new Boolean((boolean)array[2]), new Boolean(false), array[3] });
    }
    
    public Vulcan__0(final Object o) {
        this(o, null, null);
    }
    
    public Vulcan__0(final Object o, final Vulcan_Qz vulcan_Qz) {
        this(o, vulcan_Qz, null);
    }
    
    public Vulcan__0(final Object vulcan_G, Vulcan_Qz vulcan_W, StringBuffer vulcan_p) {
        final long value = Vulcan__0.b ^ 0x57EF8A165D3AL ^ 0x2175F58BB9B5L;
        final int vulcan_j = Vulcan_s1.Vulcan_j();
        final int n = vulcan_j;
        Label_0093: {
            StringBuffer sb2 = null;
            Label_0075: {
                StringBuffer sb = null;
                Label_0059: {
                    Vulcan_Qz vulcan_p2 = null;
                    Label_0044: {
                        Vulcan_Qz vulcan_Qz;
                        try {
                            vulcan_Qz = (vulcan_p2 = vulcan_W);
                            if (n != 0) {
                                break Label_0044;
                            }
                            if (vulcan_Qz == null) {
                                break Label_0044;
                            }
                            break Label_0059;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (vulcan_Qz != null) {
                                break Label_0059;
                            }
                            vulcan_p2 = Vulcan_p(new Object[0]);
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    vulcan_W = vulcan_p2;
                    try {
                        sb = (sb2 = vulcan_p);
                        if (n != 0) {
                            break Label_0075;
                        }
                        if (sb == null) {
                            break Label_0075;
                        }
                        break Label_0093;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (sb != null) {
                        break Label_0093;
                    }
                    sb2 = new StringBuffer(512);
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            vulcan_p = sb2;
        }
        this.Vulcan_p = vulcan_p;
        this.Vulcan_W = vulcan_W;
        this.Vulcan_G = vulcan_G;
        vulcan_W.Vulcan_e(new Object[] { new Long(value), vulcan_p, vulcan_G });
    }
    
    public Vulcan__0 Vulcan_r(final Object[] array) {
        this.Vulcan_W.Vulcan_Z(new Object[] { this.Vulcan_p, null, new Boolean((boolean)array[1]), new Long(Vulcan__0.b ^ (long)array[0] ^ 0x5E1331207F86L) });
        return this;
    }
    
    public Vulcan__0 Vulcan_c(final Object[] array) {
        this.Vulcan_W.Vulcan_y(new Object[] { new Long(Vulcan__0.b ^ (long)array[1] ^ 0x17E36747BB56L), this.Vulcan_p, null, array[0], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_m(final Object[] array) {
        this.Vulcan_W.Vulcan_o(new Object[] { this.Vulcan_p, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x6213CC46B3AAL), null, new Integer((int)array[0]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_w(final Object[] array) {
        this.Vulcan_W.Vulcan_cA(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x7A75B57E4464L), this.Vulcan_p, null, array[1], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_t(final Object[] array) {
        this.Vulcan_W.Vulcan_wQ(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x71467E1E794BL), this.Vulcan_p, null, new Integer((int)array[1]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_Z(final Object[] array) {
        this.Vulcan_W.Vulcan_q(new Object[] { this.Vulcan_p, null, array[0], null, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x6F93BE8BEC74L) });
        return this;
    }
    
    public Vulcan__0 Vulcan_p(final Object[] array) {
        this.Vulcan_W.Vulcan_L(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x1F8573282BF1L), this.Vulcan_p, null, new Double((double)array[1]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_P(final Object[] array) {
        this.Vulcan_W.Vulcan_I(new Object[] { this.Vulcan_p, null, new Long(Vulcan__0.b ^ (long)array[0] ^ 0x5C46EC8BCE77L), array[1], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_Q(final Object[] array) {
        this.Vulcan_W.Vulcan_z(new Object[] { this.Vulcan_p, null, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x625048997FB3L), new Float((float)array[0]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_O(final Object[] array) {
        this.Vulcan_W.Vulcan_Dq(new Object[] { this.Vulcan_p, null, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x1B37B36F234BL), array[0], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_I(final Object[] array) {
        this.Vulcan_W.Vulcan_uy(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x24CA09E8CDC7L), this.Vulcan_p, null, new Integer((int)array[1]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_z(final Object[] array) {
        this.Vulcan_W.Vulcan_w(new Object[] { this.Vulcan_p, null, array[3], new Long(((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[2] << 48 >>> 48) ^ Vulcan__0.b ^ 0x2B1AD2DDBBF3L), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_U(final Object[] array) {
        this.Vulcan_W.Vulcan_oS(new Object[] { new Long(Vulcan__0.b ^ (long)array[1] ^ 0x77AD6BBAC6E7L), this.Vulcan_p, null, new Long((long)array[0]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_v(final Object[] array) {
        this.Vulcan_W.Vulcan_j(new Object[] { this.Vulcan_p, null, array[1], new Long(Vulcan__0.b ^ (long)array[0] ^ 0x763A6B4DAB21L), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_D(final Object[] array) {
        this.Vulcan_W.Vulcan_J(new Object[] { this.Vulcan_p, null, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x10A8ED075848L), array[0], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_W(final Object[] array) {
        this.Vulcan_W.Vulcan_K(new Object[] { this.Vulcan_p, null, array[1], new Long(Vulcan__0.b ^ (long)array[0] ^ 0x3E3A08D1BFD9L), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_Y(final Object[] array) {
        this.Vulcan_W.Vulcan_O(new Object[] { this.Vulcan_p, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x6BF928096CE2L), null, new Integer((int)array[0]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_q(final Object[] array) {
        this.Vulcan_W.Vulcan_S(new Object[] { this.Vulcan_p, null, new Long(Vulcan__0.b ^ (long)array[0] ^ 0x3734DD502AAEL), array[1], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_C(final Object[] array) {
        this.Vulcan_W.Vulcan_Z(new Object[] { this.Vulcan_p, array[0], new Boolean((boolean)array[2]), new Long(Vulcan__0.b ^ (long)array[1] ^ 0x78B2AF261286L) });
        return this;
    }
    
    public Vulcan__0 Vulcan_E(final Object[] array) {
        this.Vulcan_W.Vulcan_y(new Object[] { new Long(Vulcan__0.b ^ (long)array[1] ^ 0x59B9AA686781L), this.Vulcan_p, array[0], array[2], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_a(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final boolean[] array2 = (boolean[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_y(new Object[] { new Long(n ^ 0x1D14824CEF8FL), this.Vulcan_p, s, array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x51D7AA575A4EL), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan__(final Object[] array) {
        this.Vulcan_W.Vulcan_o(new Object[] { this.Vulcan_p, new Long(Vulcan__0.b ^ (long)array[2] ^ 0x666B7D03A9DEL), array[0], new Integer((int)array[1]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_j(final Object[] array) {
        this.Vulcan_W.Vulcan_cA(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x612681251073L), this.Vulcan_p, array[1], array[2], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final byte[] array2 = (byte[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_cA(new Object[] { new Long(n ^ 0x4139AB9DCCA3L), this.Vulcan_p, s, array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x1E52EDD51BC3L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_H(final Object[] array) {
        this.Vulcan_W.Vulcan_wQ(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x2BFD628B40DEL), this.Vulcan_p, array[1], new Integer((int)array[2]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_f(final Object[] array) {
        this.Vulcan_W.Vulcan_q(new Object[] { this.Vulcan_p, array[0], array[2], null, new Long(Vulcan__0.b ^ (long)array[1] ^ 0x1061F2204C0FL) });
        return this;
    }
    
    public Vulcan__0 Vulcan_A(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final char[] array2 = (char[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_q(new Object[] { this.Vulcan_p, s, array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0xA82F1273F5FL), new Boolean(booleanValue) }), new Long(n ^ 0x95D920CAB08L) });
        return this;
    }
    
    public Vulcan__0 Vulcan_x(final Object[] array) {
        this.Vulcan_W.Vulcan_L(new Object[] { new Long(Vulcan__0.b ^ (long)array[1] ^ 0x2C2F9FE9DABDL), this.Vulcan_p, array[0], new Double((double)array[2]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_k(final Object[] array) {
        this.Vulcan_W.Vulcan_I(new Object[] { this.Vulcan_p, array[0], new Long(Vulcan__0.b ^ (long)array[2] ^ 0x2385640FF988L), array[1], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_F(final Object[] array) {
        final String s = (String)array[0];
        final double[] array2 = (double[])array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan__0.b ^ (long)array[3];
        this.Vulcan_W.Vulcan_I(new Object[] { this.Vulcan_p, s, new Long(n ^ 0x32E3E658D589L), array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x7210AC572EB8L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_V(final Object[] array) {
        this.Vulcan_W.Vulcan_z(new Object[] { this.Vulcan_p, array[0], new Long(Vulcan__0.b ^ (long)array[1] ^ 0x3FB1414F5823L), new Float((float)array[2]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_S(final Object[] array) {
        this.Vulcan_W.Vulcan_Dq(new Object[] { this.Vulcan_p, array[0], new Long(Vulcan__0.b ^ (long)array[1] ^ 0x5D765C5FC00EL), array[2], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_d(final Object[] array) {
        final String s = (String)array[0];
        final float[] array2 = (float[])array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan__0.b ^ (long)array[3];
        this.Vulcan_W.Vulcan_Dq(new Object[] { this.Vulcan_p, s, new Long(n ^ 0x3B37B5E64B2BL), array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x4D8E0759AD68L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_L(final Object[] array) {
        this.Vulcan_W.Vulcan_uy(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x2E9EB90AD852L), this.Vulcan_p, array[1], new Integer((int)array[2]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_K(final Object[] array) {
        this.Vulcan_W.Vulcan_w(new Object[] { this.Vulcan_p, array[1], array[2], new Long(Vulcan__0.b ^ (long)array[0] ^ 0x6DC13F23411BL), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int[] array2 = (int[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_w(new Object[] { this.Vulcan_p, s, array2, new Long(n ^ 0x63F7F3EDD5FCL), Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x458DFAE2B268L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_h(final Object[] array) {
        this.Vulcan_W.Vulcan_oS(new Object[] { new Long(Vulcan__0.b ^ (long)array[2] ^ 0x5C1DFAC36AAAL), this.Vulcan_p, array[0], new Long((long)array[1]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_l(final Object[] array) {
        this.Vulcan_W.Vulcan_j(new Object[] { this.Vulcan_p, array[1], array[2], new Long(Vulcan__0.b ^ (long)array[0] ^ 0x786CDAC3B198L), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_s(final Object[] array) {
        final String s = (String)array[0];
        final long[] array2 = (long[])array[1];
        final long longValue = (long)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_j(new Object[] { this.Vulcan_p, s, array2, new Long(n ^ 0x13A7D3310DBCL), Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x484092C5613BL), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_b(final Object[] array) {
        this.Vulcan_W.Vulcan_J(new Object[] { this.Vulcan_p, array[1], new Long(Vulcan__0.b ^ (long)array[0] ^ 0x2517AC69D8D2L), array[2], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_i(final Object[] array) {
        final String s = (String)array[0];
        final Object o = array[1];
        final long longValue = (long)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_J(new Object[] { this.Vulcan_p, s, new Long(n ^ 0x6CE625F1CC91L), o, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x13D63B7957C6L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_M(final Object[] array) {
        this.Vulcan_W.Vulcan_K(new Object[] { this.Vulcan_p, array[0], array[1], new Long(Vulcan__0.b ^ (long)array[2] ^ 0x704EEA8AB791L), null });
        return this;
    }
    
    public Vulcan__0 Vulcan_J(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final Object[] array2 = (Object[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_K(new Object[] { this.Vulcan_p, s, array2, new Long(n ^ 0x4D3458E9BE5FL), Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x135518052386L), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_n(final Object[] array) {
        this.Vulcan_W.Vulcan_O(new Object[] { this.Vulcan_p, new Long(Vulcan__0.b ^ (long)array[0] ^ 0x7A3B989E67F2L), array[1], new Integer((int)array[2]) });
        return this;
    }
    
    public Vulcan__0 Vulcan_e(final Object[] array) {
        this.Vulcan_W.Vulcan_S(new Object[] { this.Vulcan_p, array[0], new Long(Vulcan__0.b ^ (long)array[2] ^ 0x5BEA7E558FC9L), array[1], null });
        return this;
    }
    
    public Vulcan__0 Vulcan_G(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final short[] array2 = (short[])array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan__0.b ^ longValue;
        this.Vulcan_W.Vulcan_S(new Object[] { this.Vulcan_p, s, new Long(n ^ 0x739F1A00FD72L), array2, Vulcan_eX.Vulcan_t(new Object[] { new Long(n ^ 0x4F48BE25B57FL), new Boolean(booleanValue) }) });
        return this;
    }
    
    public Vulcan__0 Vulcan_T(final Object[] array) {
        Vulcan_QP.Vulcan_V(new Object[] { new Long(Vulcan__0.b ^ (long)array[0] ^ 0x2A002F5FEDAL), this.Vulcan_S(new Object[0]), array[1] });
        return this;
    }
    
    public Vulcan__0 Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long value = Vulcan__0.b ^ longValue ^ 0x7EBC66CC8EA3L;
        try {
            if (s != null) {
                this.Vulcan_W.Vulcan_D(new Object[] { new Long(value), this.Vulcan_p, s });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return this;
    }
    
    public Vulcan__0 Vulcan_o(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan__0.b ^ (long)array[1] ^ 0x29F885D5EF9FL;
        try {
            if (s != null) {
                this.Vulcan_W.Vulcan_T(new Object[] { this.Vulcan_p, s, new Long(value) });
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return this;
    }
    
    public Object Vulcan_d(final Object[] array) {
        return this.Vulcan_G;
    }
    
    public StringBuffer Vulcan_S(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public Vulcan_Qz Vulcan_K(final Object[] array) {
        return this.Vulcan_W;
    }
    
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          107769155487631
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          137881788436395
        //    13: lxor           
        //    14: lstore_3       
        //    15: pop2           
        //    16: invokestatic    ac/vulcan/anticheat/Vulcan_s1.Vulcan_p:()I
        //    19: istore          5
        //    21: aload_0        
        //    22: iload           5
        //    24: ifeq            91
        //    27: iconst_0       
        //    28: anewarray       Ljava/lang/Object;
        //    31: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //    34: ifnonnull       83
        //    37: goto            44
        //    40: invokestatic    ac/vulcan/anticheat/Vulcan__0.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    43: athrow         
        //    44: aload_0        
        //    45: iconst_0       
        //    46: anewarray       Ljava/lang/Object;
        //    49: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //    52: aload_0        
        //    53: iconst_0       
        //    54: anewarray       Ljava/lang/Object;
        //    57: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_K:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_Qz;
        //    60: iconst_0       
        //    61: anewarray       Ljava/lang/Object;
        //    64: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_g:([Ljava/lang/Object;)Ljava/lang/String;
        //    67: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //    70: pop            
        //    71: iload           5
        //    73: ifne            145
        //    76: goto            83
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan__0.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    82: athrow         
        //    83: aload_0        
        //    84: goto            91
        //    87: invokestatic    ac/vulcan/anticheat/Vulcan__0.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    90: athrow         
        //    91: getfield        ac/vulcan/anticheat/Vulcan__0.Vulcan_W:Lac/vulcan/anticheat/Vulcan_Qz;
        //    94: aload_0        
        //    95: iconst_0       
        //    96: anewarray       Ljava/lang/Object;
        //    99: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   102: lload_3        
        //   103: dup2_x1        
        //   104: pop2           
        //   105: aload_0        
        //   106: iconst_0       
        //   107: anewarray       Ljava/lang/Object;
        //   110: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //   113: iconst_3       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x1         
        //   118: swap           
        //   119: iconst_2       
        //   120: swap           
        //   121: aastore        
        //   122: dup_x1         
        //   123: swap           
        //   124: iconst_1       
        //   125: swap           
        //   126: aastore        
        //   127: dup_x2         
        //   128: dup_x2         
        //   129: pop            
        //   130: new             Ljava/lang/Long;
        //   133: dup_x2         
        //   134: dup_x2         
        //   135: pop            
        //   136: invokespecial   java/lang/Long.<init>:(J)V
        //   139: iconst_0       
        //   140: swap           
        //   141: aastore        
        //   142: invokevirtual   ac/vulcan/anticheat/Vulcan_Qz.Vulcan_x:([Ljava/lang/Object;)V
        //   145: aload_0        
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   ac/vulcan/anticheat/Vulcan__0.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   153: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   156: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  21     37     40     44     Ljava/lang/IllegalArgumentException;
        //  27     76     79     83     Ljava/lang/IllegalArgumentException;
        //  44     84     87     91     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0044:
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
    
    static {
        b = Vulcan_a.a(8230174480592972370L, -2261442859812286625L, null).a(176542005567104L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 81);
        final char[] charArray = "\u0010=\u0018\tt\u0014K(0]Dr\u0013Fd;\u0012]'\u0002Wd;\bEk".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0139: {
                if (length > 1) {
                    break Label_0139;
                }
                n3 = (n2 = n4);
                do {
                    final char c2 = charArray[n2];
                    charArray[n3] = (char)(c2 ^ (n ^ switch (n4 % 7) {
                        case 0 -> 21;
                        case 1 -> 4;
                        case 2 -> 44;
                        case 3 -> 120;
                        case 4 -> 86;
                        case 5 -> 49;
                        default -> 99;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                c = new String(charArray).intern();
                Vulcan__0.Vulcan_Y = Vulcan_Qz.Vulcan_T;
                return;
            }
            continue;
        }
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
