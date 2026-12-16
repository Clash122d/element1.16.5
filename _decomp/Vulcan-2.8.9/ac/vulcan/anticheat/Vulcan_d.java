// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.List;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Properties;
import java.util.Map;

public class Vulcan_d
{
    public static final char Vulcan_p = '$';
    public static final Vulcan_QN Vulcan_c;
    public static final Vulcan_QN Vulcan_j;
    private char Vulcan_L;
    private Vulcan_QN Vulcan_Y;
    private Vulcan_QN Vulcan_H;
    private Vulcan_QM Vulcan_d;
    private boolean Vulcan_F;
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_O(final Object[] array) {
        return new Vulcan_d((Map)array[2]).Vulcan_t(new Object[] { array[1], new Long(Vulcan_d.a ^ (long)array[0] ^ 0x1E320CD6B213L) });
    }
    
    public static String Vulcan_L(final Object[] array) {
        return new Vulcan_d((Map)array[1], (String)array[2], (String)array[3]).Vulcan_t(new Object[] { array[0], new Long(Vulcan_d.a ^ (long)array[4] ^ 0x4B89B0DB5C66L) });
    }
    
    public static String Vulcan_g(final Object[] array) {
        final Object o = array[0];
        final Properties properties = (Properties)array[1];
        final long n = Vulcan_d.a ^ (long)array[2];
        final long value = n ^ 0x7BA4C5ED3BA8L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Label_0069: {
            try {
                final Object o2;
                final Properties properties2 = (Properties)(o2 = properties);
                if (vulcan_Y == 0) {
                    return o2.toString();
                }
                if (properties2 != null) {
                    break Label_0069;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            Object o2 = o;
            return o2.toString();
        }
        final HashMap hashMap = new HashMap();
        final Enumeration<?> propertyNames = properties.propertyNames();
    Label_0157:
        while (true) {
            while (propertyNames.hasMoreElements()) {
                final String key = (String)propertyNames.nextElement();
                final String property = properties.getProperty(key);
                if (n > 0L) {
                    final String s = property;
                    try {
                        do {
                            final Object put = hashMap.put(key, s);
                            if (vulcan_Y == 0) {
                                break Label_0157;
                            }
                            if (vulcan_Y == 0) {
                                continue;
                            }
                            continue Label_0157;
                        } while (n < 0L);
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                    break;
                    Object put = null;
                    Vulcan_O(new Object[] { new Long(value), put, hashMap });
                }
                return property;
            }
            final Object put = o;
            continue Label_0157;
        }
    }
    
    public static String Vulcan_l(final Object[] array) {
        return new Vulcan_d(Vulcan_QM.Vulcan_P(new Object[0])).Vulcan_t(new Object[] { array[0], new Long(Vulcan_d.a ^ (long)array[1] ^ 0x16D7A7A8C989L) });
    }
    
    public Vulcan_d() {
        this(null, ac.vulcan.anticheat.Vulcan_d.Vulcan_c, ac.vulcan.anticheat.Vulcan_d.Vulcan_j, '$');
    }
    
    public Vulcan_d(final Map map) {
        this(Vulcan_QM.Vulcan_f(new Object[] { map }), ac.vulcan.anticheat.Vulcan_d.Vulcan_c, ac.vulcan.anticheat.Vulcan_d.Vulcan_j, '$');
    }
    
    public Vulcan_d(final Map map, final String s, final String s2) {
        this(Vulcan_QM.Vulcan_f(new Object[] { map }), s, s2, '$');
    }
    
    public Vulcan_d(final Map map, final String s, final String s2, final char c) {
        this(Vulcan_QM.Vulcan_f(new Object[] { map }), s, s2, c);
    }
    
    public Vulcan_d(final Vulcan_QM vulcan_QM) {
        this(vulcan_QM, ac.vulcan.anticheat.Vulcan_d.Vulcan_c, ac.vulcan.anticheat.Vulcan_d.Vulcan_j, '$');
    }
    
    public Vulcan_d(final Vulcan_QM vulcan_QM, final String s, final String s2, final char value) {
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ 0x686AAE944C67L;
        final long value2 = n ^ 0x2BF6FCBD45BFL;
        final long value3 = n ^ 0x355E327AFF3FL;
        this.Vulcan_h(new Object[] { vulcan_QM });
        this.Vulcan_F(new Object[] { new Long(value2), s });
        this.Vulcan_m(new Object[] { new Long(value3), s2 });
        this.Vulcan_v(new Object[] { new Integer(value) });
    }
    
    public Vulcan_d(final Vulcan_QM vulcan_QM, final Vulcan_QN vulcan_QN, final Vulcan_QN vulcan_QN2, final char value) {
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ 0x11815049FCFL;
        final long value2 = n ^ 0x4076B1414195L;
        final long value3 = n ^ 0x7A41F8F1A599L;
        this.Vulcan_h(new Object[] { vulcan_QM });
        this.Vulcan_g(new Object[] { vulcan_QN, new Long(value2) });
        this.Vulcan_p(new Object[] { new Long(value3), vulcan_QN2 });
        this.Vulcan_v(new Object[] { new Integer(value) });
    }
    
    public String Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long value = ac.vulcan.anticheat.Vulcan_d.a ^ longValue ^ 0x134CD32843B0L;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan__R = new Vulcan__R(s);
        try {
            if (!this.Vulcan_v(new Object[] { new Long(value), vulcan__R, new Integer(0), new Integer(s.length()) })) {
                return s;
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return vulcan__R.toString();
    }
    
    public String Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0x2B670B27F209L;
        final long value2 = n ^ 0x504CE6963503L;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_VE = new Vulcan__R(intValue2).Vulcan_VE(new Object[] { s, new Integer(intValue), new Integer(intValue2), new Long(value) });
        try {
            if (!this.Vulcan_v(new Object[] { new Long(value2), vulcan_VE, new Integer(0), new Integer(intValue2) })) {
                return s.substring(intValue, intValue + intValue2);
            }
        }
        catch (final IllegalStateException ex2) {
            throw a(ex2);
        }
        return vulcan_VE.toString();
    }
    
    public String Vulcan_b(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1];
        final long value = n ^ 0x6084E2748A6CL;
        final long value2 = n ^ 0x31D8534D91BCL;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_D = new Vulcan__R(array2.length).Vulcan_D(new Object[] { array2, new Long(value) });
        this.Vulcan_v(new Object[] { new Long(value2), vulcan_D, new Integer(0), new Integer(array2.length) });
        return vulcan_D.toString();
    }
    
    public String Vulcan_h(final Object[] array) {
        final long longValue = (long)array[0];
        final char[] array2 = (char[])array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0x2076A7A657B2L;
        final long value2 = n ^ 0x2B042EF0ED5L;
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_y = new Vulcan__R(intValue2).Vulcan_y(new Object[] { array2, new Integer(intValue), new Long(value), new Integer(intValue2) });
        this.Vulcan_v(new Object[] { new Long(value2), vulcan_y, new Integer(0), new Integer(intValue2) });
        return vulcan_y.toString();
    }
    
    public String Vulcan_p(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1];
        final long value = n ^ 0x585919A7D8C1L;
        final long value2 = n ^ 0x66A6E9182F0BL;
        try {
            if (sb == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_wr = new Vulcan__R(sb.length()).Vulcan_wr(new Object[] { new Long(value), sb });
        this.Vulcan_v(new Object[] { new Long(value2), vulcan_wr, new Integer(0), new Integer(vulcan_wr.Vulcan_P(new Object[0])) });
        return vulcan_wr.toString();
    }
    
    public String Vulcan_B(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[3];
        final long value = n ^ 0xA1E6C23FAAL;
        final long value2 = n ^ 0x4CED7EE05543L;
        try {
            if (sb == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_G = new Vulcan__R(intValue2).Vulcan_G(new Object[] { sb, new Integer(intValue), new Integer(intValue2), new Long(value) });
        this.Vulcan_v(new Object[] { new Long(value2), vulcan_G, new Integer(0), new Integer(intValue2) });
        return vulcan_G.toString();
    }
    
    public String Vulcan_n(final Object[] array) {
        final Vulcan__R vulcan__R = (Vulcan__R)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1];
        final long value = n ^ 0x5AA133033345L;
        final long value2 = n ^ 0x2C7365FE105CL;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Vulcan__R vulcan_I = null;
        Label_0113: {
            Label_0062: {
                Vulcan__R vulcan__R2;
                try {
                    vulcan__R2 = (vulcan_I = vulcan__R);
                    if (vulcan_U != 0) {
                        break Label_0113;
                    }
                    if (vulcan__R2 == null) {
                        break Label_0062;
                    }
                    break Label_0062;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (vulcan__R2 == null) {
                        return null;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_I = new Vulcan__R(vulcan__R.Vulcan_P(new Object[0])).Vulcan_I(new Object[] { new Long(value2), vulcan__R });
        }
        final Vulcan__R vulcan__R3 = vulcan_I;
        this.Vulcan_v(new Object[] { new Long(value), vulcan__R3, new Integer(0), new Integer(vulcan__R3.Vulcan_P(new Object[0])) });
        return vulcan__R3.toString();
    }
    
    public String Vulcan_v(final Object[] array) {
        final Vulcan__R vulcan__R = (Vulcan__R)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0x660095EDCE99L;
        final long value2 = n ^ 0x38EA19893509L;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Vulcan__R vulcan_i = null;
        Label_0162: {
            Label_0086: {
                Vulcan__R vulcan__R2;
                try {
                    vulcan__R2 = (vulcan_i = vulcan__R);
                    if (vulcan_U != 0) {
                        break Label_0162;
                    }
                    if (vulcan__R2 == null) {
                        break Label_0086;
                    }
                    break Label_0086;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    if (vulcan__R2 == null) {
                        return null;
                    }
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_i = new Vulcan__R(intValue2).Vulcan_i(new Object[] { vulcan__R, new Integer(intValue), new Integer(intValue2), new Long(value) });
        }
        final Vulcan__R vulcan__R3 = vulcan_i;
        this.Vulcan_v(new Object[] { new Long(value2), vulcan__R3, new Integer(0), new Integer(intValue2) });
        return vulcan__R3.toString();
    }
    
    public String Vulcan_t(final Object[] array) {
        final Object o = array[0];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1];
        final long value = n ^ 0x1D269C47D25L;
        final long value2 = n ^ 0x62B81F00F4A7L;
        try {
            if (o == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_Q = new Vulcan__R().Vulcan_Q(new Object[] { o, new Long(value) });
        this.Vulcan_v(new Object[] { new Long(value2), vulcan_Q, new Integer(0), new Integer(vulcan_Q.Vulcan_P(new Object[0])) });
        return vulcan_Q.toString();
    }
    
    public boolean Vulcan_M(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final long value = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1] ^ 0x633A464F9FF9L;
        try {
            if (sb == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return this.Vulcan_K(new Object[] { sb, new Integer(0), new Integer(sb.length()), new Long(value) });
    }
    
    public boolean Vulcan_K(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[3];
        final long value = n ^ 0x20DF92971FA9L;
        final long value2 = n ^ 0x6C930AB57540L;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        try {
            if (sb == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan_G = new Vulcan__R(intValue2).Vulcan_G(new Object[] { sb, new Integer(intValue), new Integer(intValue2), new Long(value) });
        Label_0234: {
            boolean b;
            try {
                final boolean vulcan_v;
                b = (vulcan_v = this.Vulcan_v(new Object[] { new Long(value2), vulcan_G, new Integer(0), new Integer(intValue2) }));
                if (vulcan_U != 0) {
                    return vulcan_v;
                }
                if (!b) {
                    return false;
                }
                break Label_0234;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
            try {
                if (!b) {
                    return false;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        sb.replace(intValue, intValue + intValue2, vulcan_G.toString());
        return true;
    }
    
    public boolean Vulcan_Z(final Object[] array) {
        final Vulcan__R vulcan__R = (Vulcan__R)array[0];
        final long value = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1] ^ 0x7C97C2410EF2L;
        try {
            if (vulcan__R == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return this.Vulcan_v(new Object[] { new Long(value), vulcan__R, new Integer(0), new Integer(vulcan__R.Vulcan_P(new Object[0])) });
    }
    
    public boolean Vulcan_B(final Object[] array) {
        final Vulcan__R vulcan__R = (Vulcan__R)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long value = ac.vulcan.anticheat.Vulcan_d.a ^ longValue ^ 0x36B743C44E27L;
        try {
            if (vulcan__R == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return this.Vulcan_v(new Object[] { new Long(value), vulcan__R, new Integer(intValue), new Integer(intValue2) });
    }
    
    protected boolean Vulcan_v(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan__R vulcan__R = (Vulcan__R)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long value = ac.vulcan.anticheat.Vulcan_d.a ^ longValue ^ 0x4F8862E7487BL;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        try {
            final int vulcan_H;
            final int n = vulcan_H = this.Vulcan_H(new Object[] { vulcan__R, new Integer(intValue), new Long(value), new Integer(intValue2), null });
            if (vulcan_U != 0) {
                return vulcan_H != 0;
            }
            if (n <= 0) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        int vulcan_H = 1;
        return vulcan_H != 0;
        vulcan_H = 0;
        return vulcan_H != 0;
    }
    
    private int Vulcan_H(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lac/vulcan/anticheat/Vulcan__R;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore          5
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore_2       
        //    40: dup            
        //    41: iconst_4       
        //    42: aaload         
        //    43: checkcast       Ljava/util/List;
        //    46: astore          7
        //    48: pop            
        //    49: getstatic       ac/vulcan/anticheat/Vulcan_d.a:J
        //    52: lload           5
        //    54: lxor           
        //    55: lstore          5
        //    57: lload           5
        //    59: dup2           
        //    60: ldc2_w          61047245221524
        //    63: lxor           
        //    64: lstore          8
        //    66: dup2           
        //    67: ldc2_w          37068396399133
        //    70: lxor           
        //    71: lstore          10
        //    73: dup2           
        //    74: ldc2_w          14625570366750
        //    77: lxor           
        //    78: lstore          12
        //    80: dup2           
        //    81: ldc2_w          108048607461897
        //    84: lxor           
        //    85: lstore          14
        //    87: dup2           
        //    88: ldc2_w          95129769057430
        //    91: lxor           
        //    92: lstore          16
        //    94: dup2           
        //    95: ldc2_w          87447193471099
        //    98: lxor           
        //    99: lstore          18
        //   101: dup2           
        //   102: ldc2_w          41421130647647
        //   105: lxor           
        //   106: lstore          20
        //   108: pop2           
        //   109: aload_0        
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/Object;
        //   114: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_a:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   117: astore          23
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //   122: aload_0        
        //   123: iconst_0       
        //   124: anewarray       Ljava/lang/Object;
        //   127: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_B:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   130: astore          24
        //   132: istore          22
        //   134: aload_0        
        //   135: iconst_0       
        //   136: anewarray       Ljava/lang/Object;
        //   139: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_j:([Ljava/lang/Object;)C
        //   142: istore          25
        //   144: aload           7
        //   146: ifnonnull       157
        //   149: iconst_1       
        //   150: goto            158
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   156: athrow         
        //   157: iconst_0       
        //   158: istore          26
        //   160: iconst_0       
        //   161: istore          27
        //   163: iconst_0       
        //   164: istore          28
        //   166: aload_3        
        //   167: getfield        ac/vulcan/anticheat/Vulcan__R.Vulcan_K:[C
        //   170: astore          29
        //   172: iload           4
        //   174: iload_2        
        //   175: iadd           
        //   176: istore          30
        //   178: iload           4
        //   180: istore          31
        //   182: iload           31
        //   184: iload           30
        //   186: if_icmpge       1403
        //   189: aload           23
        //   191: lload           14
        //   193: aload           29
        //   195: iload           31
        //   197: iload           4
        //   199: iload           30
        //   201: iconst_5       
        //   202: anewarray       Ljava/lang/Object;
        //   205: dup_x1         
        //   206: swap           
        //   207: new             Ljava/lang/Integer;
        //   210: dup_x1         
        //   211: swap           
        //   212: invokespecial   java/lang/Integer.<init>:(I)V
        //   215: iconst_4       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: new             Ljava/lang/Integer;
        //   223: dup_x1         
        //   224: swap           
        //   225: invokespecial   java/lang/Integer.<init>:(I)V
        //   228: iconst_3       
        //   229: swap           
        //   230: aastore        
        //   231: dup_x1         
        //   232: swap           
        //   233: new             Ljava/lang/Integer;
        //   236: dup_x1         
        //   237: swap           
        //   238: invokespecial   java/lang/Integer.<init>:(I)V
        //   241: iconst_2       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
        //   246: iconst_1       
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
        //   261: iconst_0       
        //   262: swap           
        //   263: aastore        
        //   264: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   267: istore          32
        //   269: iload           32
        //   271: iload           22
        //   273: lload           5
        //   275: lconst_0       
        //   276: lcmp           
        //   277: iflt            1414
        //   280: ifeq            1412
        //   283: iload           22
        //   285: lload           5
        //   287: lconst_0       
        //   288: lcmp           
        //   289: iflt            352
        //   292: ifeq            350
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   301: athrow         
        //   302: lload           5
        //   304: lconst_0       
        //   305: lcmp           
        //   306: iflt            343
        //   309: ifne            341
        //   312: goto            319
        //   315: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   318: athrow         
        //   319: iinc            31, 1
        //   322: iload           22
        //   324: lload           5
        //   326: lconst_0       
        //   327: lcmp           
        //   328: iflt            1400
        //   331: ifne            1391
        //   334: goto            341
        //   337: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   340: athrow         
        //   341: iload           31
        //   343: goto            350
        //   346: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   349: athrow         
        //   350: iload           22
        //   352: lload           5
        //   354: lconst_0       
        //   355: lcmp           
        //   356: iflt            364
        //   359: ifeq            484
        //   362: iload           4
        //   364: if_icmple       475
        //   367: goto            374
        //   370: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   373: athrow         
        //   374: aload           29
        //   376: iload           31
        //   378: iconst_1       
        //   379: isub           
        //   380: caload         
        //   381: iload           22
        //   383: ifeq            484
        //   386: goto            393
        //   389: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   392: athrow         
        //   393: iload           25
        //   395: if_icmpne       475
        //   398: goto            405
        //   401: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   404: athrow         
        //   405: aload_3        
        //   406: iload           31
        //   408: iconst_1       
        //   409: isub           
        //   410: lload           8
        //   412: iconst_2       
        //   413: anewarray       Ljava/lang/Object;
        //   416: dup_x2         
        //   417: dup_x2         
        //   418: pop            
        //   419: new             Ljava/lang/Long;
        //   422: dup_x2         
        //   423: dup_x2         
        //   424: pop            
        //   425: invokespecial   java/lang/Long.<init>:(J)V
        //   428: iconst_1       
        //   429: swap           
        //   430: aastore        
        //   431: dup_x1         
        //   432: swap           
        //   433: new             Ljava/lang/Integer;
        //   436: dup_x1         
        //   437: swap           
        //   438: invokespecial   java/lang/Integer.<init>:(I)V
        //   441: iconst_0       
        //   442: swap           
        //   443: aastore        
        //   444: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_CW:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   447: pop            
        //   448: aload_3        
        //   449: getfield        ac/vulcan/anticheat/Vulcan__R.Vulcan_K:[C
        //   452: astore          29
        //   454: iinc            28, -1
        //   457: iconst_1       
        //   458: istore          27
        //   460: iinc            30, -1
        //   463: iload           22
        //   465: lload           5
        //   467: lconst_0       
        //   468: lcmp           
        //   469: iflt            1400
        //   472: ifne            1391
        //   475: iload           31
        //   477: goto            484
        //   480: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   483: athrow         
        //   484: istore          33
        //   486: iload           31
        //   488: iload           32
        //   490: iadd           
        //   491: istore          31
        //   493: iconst_0       
        //   494: istore          34
        //   496: iconst_0       
        //   497: istore          35
        //   499: iload           31
        //   501: iload           30
        //   503: if_icmpge       1391
        //   506: aload_0        
        //   507: iconst_0       
        //   508: anewarray       Ljava/lang/Object;
        //   511: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_l:([Ljava/lang/Object;)Z
        //   514: iload           22
        //   516: ifeq            184
        //   519: iload           22
        //   521: lload           5
        //   523: lconst_0       
        //   524: lcmp           
        //   525: ifle            273
        //   528: ifeq            748
        //   531: ifeq            666
        //   534: goto            541
        //   537: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   540: athrow         
        //   541: aload           23
        //   543: lload           14
        //   545: aload           29
        //   547: iload           31
        //   549: iload           4
        //   551: iload           30
        //   553: iconst_5       
        //   554: anewarray       Ljava/lang/Object;
        //   557: dup_x1         
        //   558: swap           
        //   559: new             Ljava/lang/Integer;
        //   562: dup_x1         
        //   563: swap           
        //   564: invokespecial   java/lang/Integer.<init>:(I)V
        //   567: iconst_4       
        //   568: swap           
        //   569: aastore        
        //   570: dup_x1         
        //   571: swap           
        //   572: new             Ljava/lang/Integer;
        //   575: dup_x1         
        //   576: swap           
        //   577: invokespecial   java/lang/Integer.<init>:(I)V
        //   580: iconst_3       
        //   581: swap           
        //   582: aastore        
        //   583: dup_x1         
        //   584: swap           
        //   585: new             Ljava/lang/Integer;
        //   588: dup_x1         
        //   589: swap           
        //   590: invokespecial   java/lang/Integer.<init>:(I)V
        //   593: iconst_2       
        //   594: swap           
        //   595: aastore        
        //   596: dup_x1         
        //   597: swap           
        //   598: iconst_1       
        //   599: swap           
        //   600: aastore        
        //   601: dup_x2         
        //   602: dup_x2         
        //   603: pop            
        //   604: new             Ljava/lang/Long;
        //   607: dup_x2         
        //   608: dup_x2         
        //   609: pop            
        //   610: invokespecial   java/lang/Long.<init>:(J)V
        //   613: iconst_0       
        //   614: swap           
        //   615: aastore        
        //   616: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   619: dup            
        //   620: istore          34
        //   622: iload           22
        //   624: lload           5
        //   626: lconst_0       
        //   627: lcmp           
        //   628: iflt            750
        //   631: ifeq            748
        //   634: ifeq            666
        //   637: goto            644
        //   640: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   643: athrow         
        //   644: iinc            35, 1
        //   647: iload           31
        //   649: iload           34
        //   651: iadd           
        //   652: istore          31
        //   654: iload           22
        //   656: lload           5
        //   658: lconst_0       
        //   659: lcmp           
        //   660: ifle            744
        //   663: ifne            499
        //   666: aload           24
        //   668: lload           14
        //   670: aload           29
        //   672: iload           31
        //   674: iload           4
        //   676: iload           30
        //   678: iconst_5       
        //   679: anewarray       Ljava/lang/Object;
        //   682: dup_x1         
        //   683: swap           
        //   684: new             Ljava/lang/Integer;
        //   687: dup_x1         
        //   688: swap           
        //   689: invokespecial   java/lang/Integer.<init>:(I)V
        //   692: iconst_4       
        //   693: swap           
        //   694: aastore        
        //   695: dup_x1         
        //   696: swap           
        //   697: new             Ljava/lang/Integer;
        //   700: dup_x1         
        //   701: swap           
        //   702: invokespecial   java/lang/Integer.<init>:(I)V
        //   705: iconst_3       
        //   706: swap           
        //   707: aastore        
        //   708: dup_x1         
        //   709: swap           
        //   710: new             Ljava/lang/Integer;
        //   713: dup_x1         
        //   714: swap           
        //   715: invokespecial   java/lang/Integer.<init>:(I)V
        //   718: iconst_2       
        //   719: swap           
        //   720: aastore        
        //   721: dup_x1         
        //   722: swap           
        //   723: iconst_1       
        //   724: swap           
        //   725: aastore        
        //   726: dup_x2         
        //   727: dup_x2         
        //   728: pop            
        //   729: new             Ljava/lang/Long;
        //   732: dup_x2         
        //   733: dup_x2         
        //   734: pop            
        //   735: invokespecial   java/lang/Long.<init>:(J)V
        //   738: iconst_0       
        //   739: swap           
        //   740: aastore        
        //   741: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   744: istore          34
        //   746: iload           34
        //   748: iload           22
        //   750: lload           5
        //   752: lconst_0       
        //   753: lcmp           
        //   754: iflt            803
        //   757: ifeq            794
        //   760: ifne            792
        //   763: goto            770
        //   766: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   769: athrow         
        //   770: iinc            31, 1
        //   773: iload           22
        //   775: lload           5
        //   777: lconst_0       
        //   778: lcmp           
        //   779: iflt            501
        //   782: ifne            499
        //   785: goto            792
        //   788: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   791: athrow         
        //   792: iload           35
        //   794: lload           5
        //   796: lconst_0       
        //   797: lcmp           
        //   798: ifle            1388
        //   801: iload           22
        //   803: ifeq            1384
        //   806: ifne            1369
        //   809: goto            816
        //   812: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   815: athrow         
        //   816: new             Ljava/lang/String;
        //   819: dup            
        //   820: aload           29
        //   822: iload           33
        //   824: iload           32
        //   826: iadd           
        //   827: iload           31
        //   829: iload           33
        //   831: isub           
        //   832: iload           32
        //   834: isub           
        //   835: invokespecial   java/lang/String.<init>:([CII)V
        //   838: astore          36
        //   840: aload_0        
        //   841: iconst_0       
        //   842: anewarray       Ljava/lang/Object;
        //   845: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_l:([Ljava/lang/Object;)Z
        //   848: iload           22
        //   850: ifeq            959
        //   853: ifeq            950
        //   856: goto            863
        //   859: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   862: athrow         
        //   863: new             Lac/vulcan/anticheat/Vulcan__R;
        //   866: dup            
        //   867: aload           36
        //   869: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(Ljava/lang/String;)V
        //   872: astore          37
        //   874: aload_0        
        //   875: lload           18
        //   877: aload           37
        //   879: iconst_0       
        //   880: aload           37
        //   882: iconst_0       
        //   883: anewarray       Ljava/lang/Object;
        //   886: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_P:([Ljava/lang/Object;)I
        //   889: iconst_4       
        //   890: anewarray       Ljava/lang/Object;
        //   893: dup_x1         
        //   894: swap           
        //   895: new             Ljava/lang/Integer;
        //   898: dup_x1         
        //   899: swap           
        //   900: invokespecial   java/lang/Integer.<init>:(I)V
        //   903: iconst_3       
        //   904: swap           
        //   905: aastore        
        //   906: dup_x1         
        //   907: swap           
        //   908: new             Ljava/lang/Integer;
        //   911: dup_x1         
        //   912: swap           
        //   913: invokespecial   java/lang/Integer.<init>:(I)V
        //   916: iconst_2       
        //   917: swap           
        //   918: aastore        
        //   919: dup_x1         
        //   920: swap           
        //   921: iconst_1       
        //   922: swap           
        //   923: aastore        
        //   924: dup_x2         
        //   925: dup_x2         
        //   926: pop            
        //   927: new             Ljava/lang/Long;
        //   930: dup_x2         
        //   931: dup_x2         
        //   932: pop            
        //   933: invokespecial   java/lang/Long.<init>:(J)V
        //   936: iconst_0       
        //   937: swap           
        //   938: aastore        
        //   939: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_v:([Ljava/lang/Object;)Z
        //   942: pop            
        //   943: aload           37
        //   945: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   948: astore          36
        //   950: iload           31
        //   952: iload           34
        //   954: iadd           
        //   955: istore          31
        //   957: iload           31
        //   959: istore          37
        //   961: lload           5
        //   963: lconst_0       
        //   964: lcmp           
        //   965: iflt            1063
        //   968: aload           7
        //   970: iload           22
        //   972: ifeq            1055
        //   975: ifnonnull       1014
        //   978: goto            985
        //   981: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //   984: athrow         
        //   985: new             Ljava/util/ArrayList;
        //   988: dup            
        //   989: invokespecial   java/util/ArrayList.<init>:()V
        //   992: astore          7
        //   994: aload           7
        //   996: new             Ljava/lang/String;
        //   999: dup            
        //  1000: aload           29
        //  1002: iload           4
        //  1004: iload_2        
        //  1005: invokespecial   java/lang/String.<init>:([CII)V
        //  1008: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1013: pop            
        //  1014: aload_0        
        //  1015: aload           36
        //  1017: lload           16
        //  1019: aload           7
        //  1021: iconst_3       
        //  1022: anewarray       Ljava/lang/Object;
        //  1025: dup_x1         
        //  1026: swap           
        //  1027: iconst_2       
        //  1028: swap           
        //  1029: aastore        
        //  1030: dup_x2         
        //  1031: dup_x2         
        //  1032: pop            
        //  1033: new             Ljava/lang/Long;
        //  1036: dup_x2         
        //  1037: dup_x2         
        //  1038: pop            
        //  1039: invokespecial   java/lang/Long.<init>:(J)V
        //  1042: iconst_1       
        //  1043: swap           
        //  1044: aastore        
        //  1045: dup_x1         
        //  1046: swap           
        //  1047: iconst_0       
        //  1048: swap           
        //  1049: aastore        
        //  1050: invokespecial   ac/vulcan/anticheat/Vulcan_d.Vulcan_q:([Ljava/lang/Object;)V
        //  1053: aload           7
        //  1055: aload           36
        //  1057: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1062: pop            
        //  1063: aload_0        
        //  1064: aload           36
        //  1066: aload_3        
        //  1067: iload           33
        //  1069: iload           37
        //  1071: lload           20
        //  1073: iconst_5       
        //  1074: anewarray       Ljava/lang/Object;
        //  1077: dup_x2         
        //  1078: dup_x2         
        //  1079: pop            
        //  1080: new             Ljava/lang/Long;
        //  1083: dup_x2         
        //  1084: dup_x2         
        //  1085: pop            
        //  1086: invokespecial   java/lang/Long.<init>:(J)V
        //  1089: iconst_4       
        //  1090: swap           
        //  1091: aastore        
        //  1092: dup_x1         
        //  1093: swap           
        //  1094: new             Ljava/lang/Integer;
        //  1097: dup_x1         
        //  1098: swap           
        //  1099: invokespecial   java/lang/Integer.<init>:(I)V
        //  1102: iconst_3       
        //  1103: swap           
        //  1104: aastore        
        //  1105: dup_x1         
        //  1106: swap           
        //  1107: new             Ljava/lang/Integer;
        //  1110: dup_x1         
        //  1111: swap           
        //  1112: invokespecial   java/lang/Integer.<init>:(I)V
        //  1115: iconst_2       
        //  1116: swap           
        //  1117: aastore        
        //  1118: dup_x1         
        //  1119: swap           
        //  1120: iconst_1       
        //  1121: swap           
        //  1122: aastore        
        //  1123: dup_x1         
        //  1124: swap           
        //  1125: iconst_0       
        //  1126: swap           
        //  1127: aastore        
        //  1128: invokevirtual   ac/vulcan/anticheat/Vulcan_d.Vulcan_x:([Ljava/lang/Object;)Ljava/lang/String;
        //  1131: astore          38
        //  1133: aload           38
        //  1135: lload           5
        //  1137: lconst_0       
        //  1138: lcmp           
        //  1139: iflt            1356
        //  1142: iload           22
        //  1144: ifeq            1356
        //  1147: ifnull          1340
        //  1150: goto            1157
        //  1153: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //  1156: athrow         
        //  1157: aload           38
        //  1159: invokevirtual   java/lang/String.length:()I
        //  1162: istore          39
        //  1164: aload_3        
        //  1165: lload           10
        //  1167: iload           33
        //  1169: iload           37
        //  1171: aload           38
        //  1173: iconst_4       
        //  1174: anewarray       Ljava/lang/Object;
        //  1177: dup_x1         
        //  1178: swap           
        //  1179: iconst_3       
        //  1180: swap           
        //  1181: aastore        
        //  1182: dup_x1         
        //  1183: swap           
        //  1184: new             Ljava/lang/Integer;
        //  1187: dup_x1         
        //  1188: swap           
        //  1189: invokespecial   java/lang/Integer.<init>:(I)V
        //  1192: iconst_2       
        //  1193: swap           
        //  1194: aastore        
        //  1195: dup_x1         
        //  1196: swap           
        //  1197: new             Ljava/lang/Integer;
        //  1200: dup_x1         
        //  1201: swap           
        //  1202: invokespecial   java/lang/Integer.<init>:(I)V
        //  1205: iconst_1       
        //  1206: swap           
        //  1207: aastore        
        //  1208: dup_x2         
        //  1209: dup_x2         
        //  1210: pop            
        //  1211: new             Ljava/lang/Long;
        //  1214: dup_x2         
        //  1215: dup_x2         
        //  1216: pop            
        //  1217: invokespecial   java/lang/Long.<init>:(J)V
        //  1220: iconst_0       
        //  1221: swap           
        //  1222: aastore        
        //  1223: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_x:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1226: pop            
        //  1227: iconst_1       
        //  1228: istore          27
        //  1230: aload_0        
        //  1231: aload_3        
        //  1232: iload           33
        //  1234: lload           12
        //  1236: iload           39
        //  1238: aload           7
        //  1240: iconst_5       
        //  1241: anewarray       Ljava/lang/Object;
        //  1244: dup_x1         
        //  1245: swap           
        //  1246: iconst_4       
        //  1247: swap           
        //  1248: aastore        
        //  1249: dup_x1         
        //  1250: swap           
        //  1251: new             Ljava/lang/Integer;
        //  1254: dup_x1         
        //  1255: swap           
        //  1256: invokespecial   java/lang/Integer.<init>:(I)V
        //  1259: iconst_3       
        //  1260: swap           
        //  1261: aastore        
        //  1262: dup_x2         
        //  1263: dup_x2         
        //  1264: pop            
        //  1265: new             Ljava/lang/Long;
        //  1268: dup_x2         
        //  1269: dup_x2         
        //  1270: pop            
        //  1271: invokespecial   java/lang/Long.<init>:(J)V
        //  1274: iconst_2       
        //  1275: swap           
        //  1276: aastore        
        //  1277: dup_x1         
        //  1278: swap           
        //  1279: new             Ljava/lang/Integer;
        //  1282: dup_x1         
        //  1283: swap           
        //  1284: invokespecial   java/lang/Integer.<init>:(I)V
        //  1287: iconst_1       
        //  1288: swap           
        //  1289: aastore        
        //  1290: dup_x1         
        //  1291: swap           
        //  1292: iconst_0       
        //  1293: swap           
        //  1294: aastore        
        //  1295: invokespecial   ac/vulcan/anticheat/Vulcan_d.Vulcan_H:([Ljava/lang/Object;)I
        //  1298: istore          40
        //  1300: iload           40
        //  1302: iload           39
        //  1304: iload           37
        //  1306: iload           33
        //  1308: isub           
        //  1309: isub           
        //  1310: iadd           
        //  1311: istore          40
        //  1313: iload           31
        //  1315: iload           40
        //  1317: iadd           
        //  1318: istore          31
        //  1320: iload           30
        //  1322: iload           40
        //  1324: iadd           
        //  1325: istore          30
        //  1327: iload           28
        //  1329: iload           40
        //  1331: iadd           
        //  1332: istore          28
        //  1334: aload_3        
        //  1335: getfield        ac/vulcan/anticheat/Vulcan__R.Vulcan_K:[C
        //  1338: astore          29
        //  1340: aload           7
        //  1342: aload           7
        //  1344: invokeinterface java/util/List.size:()I
        //  1349: iconst_1       
        //  1350: isub           
        //  1351: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
        //  1356: pop            
        //  1357: iload           22
        //  1359: lload           5
        //  1361: lconst_0       
        //  1362: lcmp           
        //  1363: iflt            1400
        //  1366: ifne            1391
        //  1369: iinc            35, -1
        //  1372: iload           31
        //  1374: iload           34
        //  1376: iadd           
        //  1377: goto            1384
        //  1380: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //  1383: athrow         
        //  1384: istore          31
        //  1386: iload           22
        //  1388: ifne            499
        //  1391: iload           22
        //  1393: lload           5
        //  1395: lconst_0       
        //  1396: lcmp           
        //  1397: ifle            184
        //  1400: ifne            182
        //  1403: lload           5
        //  1405: lconst_0       
        //  1406: lcmp           
        //  1407: ifle            189
        //  1410: iload           26
        //  1412: iload           22
        //  1414: ifeq            1459
        //  1417: ifeq            1457
        //  1420: goto            1427
        //  1423: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //  1426: athrow         
        //  1427: iload           27
        //  1429: iload           22
        //  1431: ifeq            1452
        //  1434: goto            1441
        //  1437: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //  1440: athrow         
        //  1441: ifeq            1455
        //  1444: goto            1451
        //  1447: invokestatic    ac/vulcan/anticheat/Vulcan_d.a:(Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
        //  1450: athrow         
        //  1451: iconst_1       
        //  1452: goto            1456
        //  1455: iconst_0       
        //  1456: ireturn        
        //  1457: iload           28
        //  1459: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  144    153    153    157    Ljava/lang/IllegalStateException;
        //  269    295    298    302    Ljava/lang/IllegalStateException;
        //  283    312    315    319    Ljava/lang/IllegalStateException;
        //  302    334    337    341    Ljava/lang/IllegalStateException;
        //  319    343    346    350    Ljava/lang/IllegalStateException;
        //  350    367    370    374    Ljava/lang/IllegalStateException;
        //  362    386    389    393    Ljava/lang/IllegalStateException;
        //  374    398    401    405    Ljava/lang/IllegalStateException;
        //  460    477    480    484    Ljava/lang/IllegalStateException;
        //  519    534    537    541    Ljava/lang/IllegalStateException;
        //  622    637    640    644    Ljava/lang/IllegalStateException;
        //  748    763    766    770    Ljava/lang/IllegalStateException;
        //  760    785    788    792    Ljava/lang/IllegalStateException;
        //  794    809    812    816    Ljava/lang/IllegalStateException;
        //  840    856    859    863    Ljava/lang/IllegalStateException;
        //  961    978    981    985    Ljava/lang/IllegalStateException;
        //  1133   1150   1153   1157   Ljava/lang/IllegalStateException;
        //  1356   1377   1380   1384   Ljava/lang/IllegalStateException;
        //  1412   1420   1423   1427   Ljava/lang/IllegalStateException;
        //  1417   1434   1437   1441   Ljava/lang/IllegalStateException;
        //  1427   1444   1447   1451   Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0302:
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
    
    private void Vulcan_q(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final List list = (List)array[2];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0x76A4FBAD40ADL;
        final long value2 = n ^ 0x772A73D97871L;
        final long value3 = n ^ 0xB1B921152AEL;
        try {
            if (!list.contains(s)) {
                return;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final Vulcan__R vulcan__R2;
        final Vulcan__R vulcan__R = vulcan__R2 = new Vulcan__R(256);
        final long value4 = value;
        final String[] b = ac.vulcan.anticheat.Vulcan_d.b;
        vulcan__R2.Vulcan_J(new Object[] { new Long(value4), b[5] });
        vulcan__R.Vulcan_Q(new Object[] { list.remove(0), new Long(value2) });
        vulcan__R.Vulcan_J(new Object[] { new Long(value), b[6] });
        vulcan__R.Vulcan_s(new Object[] { list, new Long(value3), b[4] });
        throw new IllegalStateException(vulcan__R.toString());
    }
    
    protected String Vulcan_x(final Object[] array) {
        final String s = (String)array[0];
        final Vulcan__R vulcan__R = (Vulcan__R)array[1];
        ((Integer)array[2]).intValue();
        ((Integer)array[3]).intValue();
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[4] ^ 0x5DD53C8ABC2FL;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        final Vulcan_QM vulcan_o = this.Vulcan_o(new Object[0]);
        final int n2 = vulcan_Y;
        Label_0096: {
            Vulcan_QM vulcan_QM;
            try {
                final Vulcan_QM vulcan_QM2;
                vulcan_QM = (vulcan_QM2 = vulcan_o);
                if (n2 == 0) {
                    return vulcan_QM2.Vulcan_S(new Object[] { new Long(n), s });
                }
                if (vulcan_QM == null) {
                    break Label_0096;
                }
                break Label_0096;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (vulcan_QM == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        Vulcan_QM vulcan_QM2 = vulcan_o;
        return vulcan_QM2.Vulcan_S(new Object[] { new Long(n), s });
    }
    
    public char Vulcan_j(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public void Vulcan_v(final Object[] array) {
        this.Vulcan_L = (char)(int)array[0];
    }
    
    public Vulcan_QN Vulcan_a(final Object[] array) {
        return this.Vulcan_Y;
    }
    
    public Vulcan_d Vulcan_g(final Object[] array) {
        final Vulcan_QN vulcan_Y = (Vulcan_QN)array[0];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1];
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Label_0046: {
            try {
                if (vulcan_U != 0) {
                    return this;
                }
                final Vulcan_QN vulcan_QN = vulcan_Y;
                if (vulcan_QN == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_QN vulcan_QN = vulcan_Y;
                if (vulcan_QN == null) {
                    throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_d.b[1]);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_Y = vulcan_Y;
        return this;
    }
    
    public Vulcan_d Vulcan_o(final Object[] array) {
        return this.Vulcan_g(new Object[] { Vulcan_QN.Vulcan_u(new Object[] { new Integer((int)array[0]) }), new Long(((long)(int)array[1] << 48 | (long)(int)array[2] << 32 >>> 16 | (long)(int)array[3] << 48 >>> 48) ^ ac.vulcan.anticheat.Vulcan_d.a ^ 0x4E7EEFBA18F2L) });
    }
    
    public Vulcan_d Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0xFBFB181F29CL;
        final long value2 = n ^ 0x4F595FE27048L;
        try {
            if (s == null) {
                throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_d.b[7]);
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return this.Vulcan_g(new Object[] { Vulcan_QN.Vulcan_z(new Object[] { new Long(value2), s }), new Long(value) });
    }
    
    public Vulcan_QN Vulcan_B(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public Vulcan_d Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QN vulcan_H = (Vulcan_QN)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Label_0046: {
            try {
                if (vulcan_U != 0) {
                    return this;
                }
                final Vulcan_QN vulcan_QN = vulcan_H;
                if (vulcan_QN == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_QN vulcan_QN = vulcan_H;
                if (vulcan_QN == null) {
                    throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_d.b[2]);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_H = vulcan_H;
        return this;
    }
    
    public Vulcan_d Vulcan__(final Object[] array) {
        return this.Vulcan_p(new Object[] { new Long(ac.vulcan.anticheat.Vulcan_d.a ^ (long)array[1] ^ 0x5F4168E5B351L), Vulcan_QN.Vulcan_u(new Object[] { new Integer((int)array[0]) }) });
    }
    
    public Vulcan_d Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = ac.vulcan.anticheat.Vulcan_d.a ^ longValue;
        final long value = n ^ 0x51F19125CAC8L;
        final long value2 = n ^ 0x2B2036F6AC10L;
        try {
            if (s == null) {
                throw new IllegalArgumentException(ac.vulcan.anticheat.Vulcan_d.b[3]);
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return this.Vulcan_p(new Object[] { new Long(value2), Vulcan_QN.Vulcan_z(new Object[] { new Long(value), s }) });
    }
    
    public Vulcan_QM Vulcan_o(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public void Vulcan_h(final Object[] array) {
        this.Vulcan_d = (Vulcan_QM)array[0];
    }
    
    public boolean Vulcan_l(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public void Vulcan_n(final Object[] array) {
        this.Vulcan_F = (boolean)array[0];
    }
    
    static {
        a = Vulcan_a.a(-7243514403691944366L, 5958662990441299738L, null).a(72349677292262L);
        final long n = Vulcan_d.a ^ 0xD14574374DFL ^ 0xC9C1D652851L;
        final String[] b2 = new String[8];
        int n2 = 0;
        final String s;
        final int length = (s = "S|)!f:ILj\u0015\u0012'8RHn\u0010\u000f'%AYk\u0011\u0012uhMX{\rWi'T\rj\u001cWi=LA))!f:ILj\u0015\u0012';UKn\u0010\u000f'%AYk\u0011\u0012uhMX{\rWi'T\rj\u001cWi=LA)!!f:ILj\u0015\u0012';UKn\u0010\u000f'%U^|Y\u0019h<\u0000OmY\u0019r$L\f\u0002Z9+>i.ICa\r\u0012'$OBxY\u001eihP_g\t\u0012u<Y\ra\u0017\u0003b:PBd\u0018\u0003n'N\rg\u001fW").length();
        int char1 = 2;
        int index = -1;
        while (true) {
            int n5;
            int n4;
            final int n3 = n4 = (n5 = 103);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n6 = 0;
            while (true) {
                Label_0192: {
                    if (length2 > 1) {
                        break Label_0192;
                    }
                    n5 = (n4 = n6);
                    do {
                        final char c = charArray[n4];
                        charArray[n5] = (char)(c ^ (n3 ^ switch (n6 % 7) {
                            case 0 -> 16;
                            case 1 -> 96;
                            case 2 -> 47;
                            case 3 -> 71;
                            case 4 -> 74;
                            case 5 -> 111;
                            default -> 30;
                        }));
                        ++n6;
                    } while (n3 == 0);
                }
                if (length2 > n6) {
                    continue;
                }
                break;
            }
            b2[n2++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "D.!(o3@Ec\u001c\u001b.1[Ag\u0019\u0006.,\\WuP\u0010a5\tFdP\u0010{-E\u0005").length();
        int char2 = 2;
        int index2 = -1;
        while (true) {
            int n10;
            int n9;
            final int n8 = n9 = (n10 = 110);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n11 = 0;
            while (true) {
                Label_0388: {
                    if (length4 > 1) {
                        break Label_0388;
                    }
                    n10 = (n9 = n11);
                    do {
                        final char c2 = charArray2[n9];
                        charArray2[n10] = (char)(c2 ^ (n8 ^ switch (n11 % 7) {
                            case 0 -> 16;
                            case 1 -> 96;
                            case 2 -> 47;
                            case 3 -> 71;
                            case 4 -> 74;
                            case 5 -> 111;
                            default -> 30;
                        }));
                        ++n11;
                    } while (n8 == 0);
                }
                if (length4 > n11) {
                    continue;
                }
                break;
            }
            b2[n2++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
        Vulcan_c = Vulcan_QN.Vulcan_z(new Object[] { new Long(n), Vulcan_d.b[0] });
        Vulcan_j = Vulcan_QN.Vulcan_z(new Object[] { new Long(n), "}" });
    }
    
    private static IllegalStateException a(final IllegalStateException ex) {
        return ex;
    }
}
