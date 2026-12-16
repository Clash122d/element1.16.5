// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.List;

class Vulcan_sF extends Vulcan_s8
{
    private final Vulcan__R Vulcan_P;
    
    Vulcan_sF(final Vulcan__R vulcan_P) {
        this.Vulcan_P = vulcan_P;
    }
    
    protected List Vulcan_H(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final long n = longValue ^ 0x0L;
        try {
            if (array2 == null) {
                return super.Vulcan_H(new Object[] { this.Vulcan_P.Vulcan_K, new Integer(0), new Long(n), new Integer(this.Vulcan_P.Vulcan_e(new Object[0])) });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return super.Vulcan_H(new Object[] { array2, new Integer(intValue), new Long(n), new Integer(intValue2) });
    }
    
    public String Vulcan_a(final Object[] array) {
        final long value = (long)array[0] ^ 0x0L;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        final String vulcan_a = super.Vulcan_a(new Object[] { new Long(value) });
        final int n = vulcan_U;
        Label_0070: {
            String s;
            try {
                final String s2;
                s = (s2 = vulcan_a);
                if (n != 0) {
                    return s2;
                }
                if (s == null) {
                    break Label_0070;
                }
                return vulcan_a;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (s == null) {
                    return this.Vulcan_P.toString();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_a;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
