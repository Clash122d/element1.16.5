// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_ev extends Number implements Comparable, Vulcan__z
{
    private static final long serialVersionUID = 5787169186L;
    private float Vulcan_v;
    private static final long a;
    
    public Vulcan_ev() {
    }
    
    public Vulcan_ev(final float vulcan_v) {
        this.Vulcan_v = vulcan_v;
    }
    
    public Vulcan_ev(final Number n) {
        this.Vulcan_v = n.floatValue();
    }
    
    public Vulcan_ev(final String s) {
        this.Vulcan_v = Float.parseFloat(s);
    }
    
    public Object Vulcan_R(final Object[] array) {
        ((Long)array[0]).longValue();
        return new Float(this.Vulcan_v);
    }
    
    public void Vulcan_e(final Object[] array) {
        this.Vulcan_v = (float)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_e(new Object[] { new Float(((Number)array[0]).floatValue()) });
    }
    
    public boolean Vulcan_r(final Object[] array) {
        return Float.isNaN(this.Vulcan_v);
    }
    
    public boolean Vulcan_f(final Object[] array) {
        return Float.isInfinite(this.Vulcan_v);
    }
    
    public void Vulcan_m(final Object[] array) {
        ++this.Vulcan_v;
    }
    
    public void Vulcan_Q(final Object[] array) {
        --this.Vulcan_v;
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_v += (float)array[0];
    }
    
    public void Vulcan_k(final Object[] array) {
        this.Vulcan_v += ((Number)array[0]).floatValue();
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_v -= (float)array[0];
    }
    
    public void Vulcan_R(final Object[] array) {
        this.Vulcan_v -= ((Number)array[0]).floatValue();
    }
    
    public int intValue() {
        return (int)this.Vulcan_v;
    }
    
    public long longValue() {
        return (long)this.Vulcan_v;
    }
    
    public float floatValue() {
        return this.Vulcan_v;
    }
    
    public double doubleValue() {
        return this.Vulcan_v;
    }
    
    public Float Vulcan_z(final Object[] array) {
        return new Float(this.floatValue());
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_ev.a ^ 0x3677C1E70511L;
        final String vulcan_R = Vulcan_A.Vulcan_R();
        int n2 = 0;
        Label_0071: {
            boolean floatToIntBits = false;
            Label_0049: {
                Label_0032: {
                    boolean b;
                    try {
                        b = (floatToIntBits = ((n2 = ((o instanceof Vulcan_ev) ? 1 : 0)) != 0));
                        if (vulcan_R == null) {
                            break Label_0049;
                        }
                        if (b) {
                            break Label_0032;
                        }
                        return false;
                    }
                    catch (final NumberFormatException ex) {
                        throw a(ex);
                    }
                    try {
                        if (!b) {
                            return false;
                        }
                        n2 = ((floatToIntBits = (Float.floatToIntBits(((Vulcan_ev)o).Vulcan_v) != 0)) ? 1 : 0);
                    }
                    catch (final NumberFormatException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_R == null) {
                        return n2 != 0;
                    }
                    final Vulcan_ev vulcan_ev = this;
                    final float n3 = vulcan_ev.Vulcan_v;
                    final int n4 = Float.floatToIntBits(n3);
                    if ((floatToIntBits ? 1 : 0) == n4) {
                        break Label_0071;
                    }
                    return false;
                }
                catch (final NumberFormatException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final Vulcan_ev vulcan_ev = this;
                final float n3 = vulcan_ev.Vulcan_v;
                final int n4 = Float.floatToIntBits(n3);
                if ((floatToIntBits ? 1 : 0) != n4) {
                    return false;
                }
                n2 = 1;
            }
            catch (final NumberFormatException ex4) {
                throw a(ex4);
            }
        }
        return n2 != 0;
        n2 = 0;
        return n2 != 0;
    }
    
    public int hashCode() {
        return Float.floatToIntBits(this.Vulcan_v);
    }
    
    public int compareTo(final Object o) {
        return Vulcan_W.Vulcan_g(new Object[] { new Long(Vulcan_ev.a ^ 0x34CEF65E91E1L ^ 0x65D34156D03EL), new Float(this.Vulcan_v), new Float(((Vulcan_ev)o).Vulcan_v) });
    }
    
    public String toString() {
        return String.valueOf(this.Vulcan_v);
    }
    
    static {
        a = Vulcan_a.a(-6665392694865688794L, 6765097267917815334L, null).a(22487429278358L);
    }
    
    private static NumberFormatException a(final NumberFormatException ex) {
        return ex;
    }
}
