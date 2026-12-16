// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan__q implements Vulcan__5
{
    private final int Vulcan_Y;
    
    Vulcan__q(final int vulcan_Y) {
        this.Vulcan_Y = vulcan_Y;
    }
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 2;
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D(new Object[] { array[0], new Integer(((Calendar)array[1]).get(this.Vulcan_Y)), new Long((long)array[2] ^ 0x4DE23447804BL) });
    }
    
    public final void Vulcan_D(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Label_0105: {
            boolean b = false;
            Label_0060: {
                try {
                    b = vulcan_p;
                    if (longValue < 0L) {
                        break Label_0105;
                    }
                    if (!b) {
                        break Label_0105;
                    }
                    final int n = intValue;
                    final int n2 = 100;
                    if (n < n2) {
                        break Label_0060;
                    }
                    break Label_0105;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n = intValue;
                    final int n2 = 100;
                    if (n >= n2) {
                        break Label_0105;
                    }
                    sb.append((char)(intValue / 10 + 48));
                    sb.append((char)(intValue % 10 + 48));
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (longValue > 0L) {
                    if (!b) {
                        sb.append(Integer.toString(intValue));
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
