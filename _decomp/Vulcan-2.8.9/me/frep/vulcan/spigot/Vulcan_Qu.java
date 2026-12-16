// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import com.google.common.collect.Maps;
import java.lang.invoke.MethodHandles;
import java.io.Serializable;
import java.util.Map;
import com.google.common.base.Predicate;

public enum Vulcan_Qu implements Predicate, Vulcan_QR
{
    public static final Vulcan_Qu X;
    public static final Vulcan_Qu Y;
    public static final Vulcan_Qu Z;
    private static final Map Vulcan_x;
    private final String Vulcan_K;
    private final Vulcan_QA Vulcan_r;
    private static final Vulcan_Qu[] Vulcan_o;
    private static final String Vulcan_F;
    private static final Vulcan_Qu[] Vulcan_m;
    private static final long a;
    
    private Vulcan_Qu(final String name, final int ordinal, final String s, final int n, final String vulcan_K, final Vulcan_QA vulcan_r) {
        this.Vulcan_K = vulcan_K;
        this.Vulcan_r = vulcan_r;
    }
    
    public static Vulcan_Qu Vulcan_g(final String s) {
        final long n = Vulcan_Qu.a ^ 0x2ECF24E17052L;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0027: {
            try {
                final Serializable value = s;
                if (vulcan_b == null) {
                    return (Vulcan_Qu)value;
                }
                if (s == null) {
                    break Label_0027;
                }
                break Label_0027;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (s == null) {
                    return null;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final Serializable value = Vulcan_Qu.Vulcan_x.get(s.toLowerCase());
        return (Vulcan_Qu)value;
    }
    
    public String Vulcan_r() {
        return this.Vulcan_K;
    }
    
    public boolean Vulcan_f() {
        final long n = Vulcan_Qu.a ^ 0x1314B0F0D023L;
        try {
            if (this.Vulcan_r == Vulcan_QA.VERTICAL) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public boolean Vulcan_q() {
        final long n = Vulcan_Qu.a ^ 0x705D6FCBDE8BL;
        try {
            if (this.Vulcan_r == Vulcan_QA.HORIZONTAL) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.Vulcan_K;
    }
    
    public boolean Vulcan_T(final Vulcan_L vulcan_L) {
        final long n = Vulcan_Qu.a ^ 0x3E4D87969F6DL;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0030: {
            try {
                final Vulcan_L vulcan_L2 = vulcan_L;
                if (vulcan_b == null) {
                    break Label_0030;
                }
                if (vulcan_L == null) {
                    return false;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Vulcan_L vulcan_L2 = vulcan_L;
            try {
                if (vulcan_L2.Vulcan_K() == this) {
                    return true;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return false;
    }
    
    public Vulcan_QA Vulcan_G() {
        return this.Vulcan_r;
    }
    
    public String Vulcan_d() {
        return this.Vulcan_K;
    }
    
    public boolean apply(final Object o) {
        return this.Vulcan_T((Vulcan_L)o);
    }
    
    private static Vulcan_Qu[] Vulcan_l() {
        return new Vulcan_Qu[] { Vulcan_Qu.X, Vulcan_Qu.Y, Vulcan_Qu.Z };
    }
    
    static {
        a = Vulcan_a.a(-4007297763124656058L, -3815773514989388758L, MethodHandles.lookup().lookupClass()).a(109674215495858L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 78);
        final char[] charArray = ";@\u0003\"iz\u0017J?n#".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0159: {
                if (length > 1) {
                    break Label_0159;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 54;
                        case 1 -> 66;
                        case 2 -> 18;
                        case 3 -> 92;
                        case 4 -> 23;
                        case 5 -> 4;
                        default -> 105;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_F = new String(charArray).intern();
                final String vulcan_F = Vulcan_Qu.Vulcan_F;
                X = new Vulcan_Qu("X", 0, "X", 0, "x", Vulcan_QA.HORIZONTAL);
                Y = new Vulcan_Qu("Y", 1, "Y", 1, "y", Vulcan_QA.VERTICAL);
                Z = new Vulcan_Qu("Z", 2, "Z", 2, "z", Vulcan_QA.HORIZONTAL);
                Vulcan_m = Vulcan_l();
                Vulcan_x = Maps.newHashMap();
                Vulcan_o = new Vulcan_Qu[] { Vulcan_Qu.X, Vulcan_Qu.Y, Vulcan_Qu.Z };
                for (final Vulcan_Qu vulcan_Qu : values()) {
                    Vulcan_Qu.Vulcan_x.put(vulcan_Qu.Vulcan_r().toLowerCase(), vulcan_Qu);
                }
                return;
            }
            continue;
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
