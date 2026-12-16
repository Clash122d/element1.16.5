// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_Q5
{
    private final int Vulcan_t;
    private final int Vulcan_c;
    private static final long a;
    
    public Vulcan_Q5(final int vulcan_t) {
        int vulcan_c;
        while (true) {
            final long n = Vulcan_Q5.a ^ 0x7207DF043FE6L;
            final boolean vulcan_P = Vulcan_B.Vulcan_P();
            this.Vulcan_t = vulcan_t;
            vulcan_c = 0;
            final boolean b = vulcan_P;
            int n2 = vulcan_t;
            while (true) {
                try {
                    if (b) {
                        return;
                    }
                    final int n3 = n2;
                    if (n3 != 0) {
                        break Label_0045;
                    }
                    break;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = n2;
                    if (n3 == 0) {
                        break;
                    }
                    if ((n2 & 0x1) != 0x0) {
                        break;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
                ++vulcan_c;
                n2 >>= 1;
                try {
                    if (b) {
                        return;
                    }
                    if (!b) {
                        continue;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                break;
            }
            break;
        }
        this.Vulcan_c = vulcan_c;
    }
    
    public int Vulcan_c(final Object[] array) {
        return this.Vulcan_K(new Object[] { new Integer((int)array[0]) }) >> this.Vulcan_c;
    }
    
    public short Vulcan_t(final Object[] array) {
        return (short)this.Vulcan_c(new Object[] { new Integer((int)array[0]) });
    }
    
    public int Vulcan_K(final Object[] array) {
        return (int)array[0] & this.Vulcan_t;
    }
    
    public short Vulcan_L(final Object[] array) {
        return (short)this.Vulcan_K(new Object[] { new Integer((int)array[0]) });
    }
    
    public boolean Vulcan_p(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = Vulcan_Q5.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        int n2 = 0;
        Label_0060: {
            try {
                n2 = (intValue & this.Vulcan_t);
                if (vulcan_P) {
                    return n2 != 0;
                }
                if (n2 == 0) {
                    break Label_0060;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return n2 != 0;
        }
        return n2 != 0;
    }
    
    public boolean Vulcan_P(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = Vulcan_Q5.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int n3 = 0;
        Label_0060: {
            int n2;
            try {
                n2 = (n3 = (intValue & this.Vulcan_t));
                if (!vulcan_t) {
                    return n3 != 0;
                }
                final Vulcan_Q5 vulcan_Q5 = this;
                final int n4 = vulcan_Q5.Vulcan_t;
                if (n2 == n4) {
                    break Label_0060;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_Q5 vulcan_Q5 = this;
                final int n4 = vulcan_Q5.Vulcan_t;
                if (n2 != n4) {
                    return false;
                }
                n3 = (true ? 1 : 0);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return n3 != 0;
        n3 = (false ? 1 : 0);
        return n3 != 0;
    }
    
    public int Vulcan_S(final Object[] array) {
        return ((int)array[0] & ~this.Vulcan_t) | ((int)array[1] << this.Vulcan_c & this.Vulcan_t);
    }
    
    public short Vulcan_w(final Object[] array) {
        return (short)this.Vulcan_S(new Object[] { new Integer((int)array[0]), new Integer((int)array[1]) });
    }
    
    public int Vulcan_p(final Object[] array) {
        return (int)array[0] & ~this.Vulcan_t;
    }
    
    public short Vulcan_x(final Object[] array) {
        return (short)this.Vulcan_p(new Object[] { new Integer((int)array[0]) });
    }
    
    public byte Vulcan_A(final Object[] array) {
        return (byte)this.Vulcan_p(new Object[] { new Integer((int)array[0]) });
    }
    
    public int Vulcan_I(final Object[] array) {
        return (int)array[0] | this.Vulcan_t;
    }
    
    public short Vulcan_s(final Object[] array) {
        return (short)this.Vulcan_I(new Object[] { new Integer((int)array[0]) });
    }
    
    public byte Vulcan_w(final Object[] array) {
        return (byte)this.Vulcan_I(new Object[] { new Integer((int)array[0]) });
    }
    
    public int Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan_Q5.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int n3 = 0;
        Label_0062: {
            int n2;
            try {
                n2 = (n3 = (booleanValue ? 1 : 0));
                if (!vulcan_t) {
                    return n3;
                }
                if (n2 != 0) {
                    break Label_0062;
                }
                return this.Vulcan_p(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    return this.Vulcan_p(new Object[] { new Integer(intValue) });
                }
                n3 = this.Vulcan_I(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return n3;
        n3 = this.Vulcan_p(new Object[] { new Integer(intValue) });
        return n3;
    }
    
    public short Vulcan_Y(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan_Q5.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        short n3 = 0;
        Label_0061: {
            short n2;
            try {
                n2 = (n3 = (short)(booleanValue ? 1 : 0));
                if (!vulcan_t) {
                    return n3;
                }
                if (n2 != 0) {
                    break Label_0061;
                }
                return this.Vulcan_x(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    return this.Vulcan_x(new Object[] { new Integer(intValue) });
                }
                n3 = this.Vulcan_s(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return n3;
        n3 = this.Vulcan_x(new Object[] { new Integer(intValue) });
        return n3;
    }
    
    public byte Vulcan_G(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n = Vulcan_Q5.a ^ longValue;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        byte b2 = 0;
        Label_0062: {
            byte b;
            try {
                b = (b2 = (byte)(booleanValue ? 1 : 0));
                if (vulcan_P) {
                    return b2;
                }
                if (b != 0) {
                    break Label_0062;
                }
                return this.Vulcan_A(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b == 0) {
                    return this.Vulcan_A(new Object[] { new Integer(intValue) });
                }
                b2 = this.Vulcan_w(new Object[] { new Integer(intValue) });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return b2;
        b2 = this.Vulcan_A(new Object[] { new Integer(intValue) });
        return b2;
    }
    
    static {
        a = Vulcan_a.a(-2696529268962345099L, -1194865096390504756L, null).a(172665942420411L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
