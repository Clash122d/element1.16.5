// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_Q8 extends Number implements Comparable, Vulcan__z
{
    private static final long serialVersionUID = 1587163916L;
    private double Vulcan_H;
    private static final long a;
    
    public Vulcan_Q8() {
    }
    
    public Vulcan_Q8(final double vulcan_H) {
        this.Vulcan_H = vulcan_H;
    }
    
    public Vulcan_Q8(final Number n) {
        this.Vulcan_H = n.doubleValue();
    }
    
    public Vulcan_Q8(final String s) {
        this.Vulcan_H = Double.parseDouble(s);
    }
    
    public Object Vulcan_R(final Object[] array) {
        ((Long)array[0]).longValue();
        return new Double(this.Vulcan_H);
    }
    
    public void Vulcan_A(final Object[] array) {
        this.Vulcan_H = (double)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_A(new Object[] { new Double(((Number)array[0]).doubleValue()) });
    }
    
    public boolean Vulcan_n(final Object[] array) {
        return Double.isNaN(this.Vulcan_H);
    }
    
    public boolean Vulcan_e(final Object[] array) {
        return Double.isInfinite(this.Vulcan_H);
    }
    
    public void Vulcan_O(final Object[] array) {
        ++this.Vulcan_H;
    }
    
    public void Vulcan_F(final Object[] array) {
        --this.Vulcan_H;
    }
    
    public void Vulcan_u(final Object[] array) {
        this.Vulcan_H += (double)array[0];
    }
    
    public void Vulcan_S(final Object[] array) {
        this.Vulcan_H += ((Number)array[0]).doubleValue();
    }
    
    public void Vulcan_E(final Object[] array) {
        this.Vulcan_H -= (double)array[0];
    }
    
    public void Vulcan_i(final Object[] array) {
        this.Vulcan_H -= ((Number)array[0]).doubleValue();
    }
    
    public int intValue() {
        return (int)this.Vulcan_H;
    }
    
    public long longValue() {
        return (long)this.Vulcan_H;
    }
    
    public float floatValue() {
        return (float)this.Vulcan_H;
    }
    
    public double doubleValue() {
        return this.Vulcan_H;
    }
    
    public Double Vulcan_h(final Object[] array) {
        return new Double(this.doubleValue());
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_Q8.a ^ 0x28A4D40D3746L;
        final String vulcan_R = Vulcan_A.Vulcan_R();
        Label_0057: {
            long n2 = 0L;
            boolean b2 = false;
            Label_0032: {
                boolean b;
                try {
                    b = (b2 = ((n2 = ((o instanceof Vulcan_Q8) ? 1 : 0)) != 0L));
                    if (vulcan_R == null) {
                        break Label_0057;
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
                    n2 = ((b2 = lcmp(Double.doubleToLongBits(((Vulcan_Q8)o).Vulcan_H), Double.doubleToLongBits(this.Vulcan_H))) ? 1 : 0);
                }
                catch (final NumberFormatException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_R == null) {
                    return n2 != 0L;
                }
                if (b2) {
                    return false;
                }
            }
            catch (final NumberFormatException ex3) {
                throw a(ex3);
            }
        }
        long n2 = true ? 1 : 0;
        return n2 != 0L;
        n2 = (false ? 1 : 0);
        return n2 != 0L;
    }
    
    public int hashCode() {
        final long doubleToLongBits = Double.doubleToLongBits(this.Vulcan_H);
        return (int)(doubleToLongBits ^ doubleToLongBits >>> 32);
    }
    
    public int compareTo(final Object o) {
        return Vulcan_W.Vulcan_j(new Object[] { new Double(this.Vulcan_H), new Double(((Vulcan_Q8)o).Vulcan_H), new Long(Vulcan_Q8.a ^ 0x9E318F8F825L ^ 0x557D546E7A58L) });
    }
    
    public String toString() {
        return String.valueOf(this.Vulcan_H);
    }
    
    static {
        a = Vulcan_a.a(-1618161581289505035L, 3014046040782501463L, null).a(28547020214604L);
    }
    
    private static NumberFormatException a(final NumberFormatException ex) {
        return ex;
    }
}
