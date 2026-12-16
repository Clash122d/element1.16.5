// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

class Vulcan_ei extends Vulcan_eb
{
    private String[] Vulcan__;
    private static final int Vulcan_u = 256;
    private static final long a;
    
    public String Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = longValue;
        final long value = n ^ 0x0L;
        final long value2 = n ^ 0x35A2F074A239L;
        try {
            if (intValue < 256) {
                return this.Vulcan_U(new Object[] { new Long(value2) })[intValue];
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return super.Vulcan_L(new Object[] { new Long(value), new Integer(intValue) });
    }
    
    private String[] Vulcan_U(final Object[] array) {
        final long value = Vulcan_ei.a ^ (long)array[0] ^ 0x11D26E7A83DAL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0051: {
            String[] array2;
            try {
                final String[] array3;
                array2 = (array3 = this.Vulcan__);
                if (!vulcan_t) {
                    return array3;
                }
                if (array2 == null) {
                    break Label_0051;
                }
                return this.Vulcan__;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (array2 == null) {
                    this.Vulcan_M(new Object[] { new Long(value) });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan__;
    }
    
    private void Vulcan_M(final Object[] array) {
        final long n = Vulcan_ei.a ^ (long)array[0];
        final long value = n ^ 0x24709E0E21E3L;
        this.Vulcan__ = new String[256];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        int value2 = 0;
        final boolean b = vulcan_t;
    Label_0103_Outer:
        while (true) {
            while (true) {
                Label_0108: {
                    if (value2 >= 256) {
                        break Label_0108;
                    }
                    this.Vulcan__[value2] = super.Vulcan_L(new Object[] { new Long(value), new Integer(value2) });
                    ++value2;
                    if (b) {
                        continue Label_0103_Outer;
                    }
                }
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
    }
    
    static {
        a = Vulcan_a.a(3665600554392374722L, -7641835949435392314L, null).a(209998797073128L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
