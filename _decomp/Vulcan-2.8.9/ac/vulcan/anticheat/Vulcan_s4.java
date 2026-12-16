// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Locale;
import java.util.TimeZone;

class Vulcan_s4
{
    private final TimeZone Vulcan_d;
    private final int Vulcan_i;
    private final Locale Vulcan_I;
    private static final long a;
    
    Vulcan_s4(final TimeZone vulcan_d, final boolean b, int vulcan_i, final Locale vulcan_I) {
        final long n = Vulcan_s4.a ^ 0x3C05B4F59CBBL;
        this.Vulcan_d = vulcan_d;
        if (b) {
            vulcan_i |= Integer.MIN_VALUE;
        }
        this.Vulcan_i = vulcan_i;
        this.Vulcan_I = vulcan_I;
    }
    
    public int hashCode() {
        return this.Vulcan_i * 31 + this.Vulcan_I.hashCode();
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_s4.a ^ 0x14308185A16AL;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        boolean b = false;
        Label_0159: {
            Label_0037: {
                Label_0036: {
                    try {
                        final Object o2 = this;
                        if (vulcan_i) {
                            break Label_0037;
                        }
                        final Object o3 = o;
                        if (this == o3) {
                            return true;
                        }
                        break Label_0036;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final Object o3 = o;
                        if (this == o3) {
                            return true;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final Object o2 = o;
                try {
                    b = (o2 instanceof Vulcan_s4);
                    if (vulcan_i) {
                        return b;
                    }
                    if (!b) {
                        break Label_0159;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            final Vulcan_s4 vulcan_s4 = (Vulcan_s4)o;
            Label_0138: {
                boolean b3 = false;
                boolean equals = false;
                Label_0119: {
                    int n2 = 0;
                    Label_0099: {
                        Label_0088: {
                            boolean b2;
                            try {
                                b2 = ((n2 = ((equals = (b3 = this.Vulcan_d.equals(vulcan_s4.Vulcan_d))) ? 1 : 0)) != 0);
                                if (vulcan_i) {
                                    break Label_0099;
                                }
                                if (b2) {
                                    break Label_0088;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                            try {
                                if (!b2) {
                                    return false;
                                }
                                equals = ((n2 = ((b3 = (this.Vulcan_i != 0)) ? 1 : 0)) != 0);
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (vulcan_i) {
                                break Label_0138;
                            }
                            final Vulcan_s4 vulcan_s5 = vulcan_s4;
                            final int n3 = vulcan_s5.Vulcan_i;
                            if (n2 == n3) {
                                break Label_0119;
                            }
                            return false;
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        final Vulcan_s4 vulcan_s5 = vulcan_s4;
                        final int n3 = vulcan_s5.Vulcan_i;
                        if (n2 != n3) {
                            return false;
                        }
                        b3 = (equals = this.Vulcan_I.equals(vulcan_s4.Vulcan_I));
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (vulcan_i) {
                        return b3;
                    }
                    if (!equals) {
                        return false;
                    }
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            return true;
            b3 = false;
            return b3;
        }
        return b;
    }
    
    static {
        a = Vulcan_a.a(-296357138656798681L, -5384130504120077610L, null).a(236638214161775L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
