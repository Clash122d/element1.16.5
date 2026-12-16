// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan_el implements Vulcan__5
{
    private final Vulcan__5 Vulcan_M;
    
    Vulcan_el(final Vulcan__5 vulcan_M) {
        this.Vulcan_M = vulcan_M;
    }
    
    public int Vulcan_A(final Object[] array) {
        return this.Vulcan_M.Vulcan_A(new Object[] { new Long((long)array[0] ^ 0x0L) });
    }
    
    public void Vulcan_T(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final Calendar calendar = (Calendar)array[1];
        final long value = (long)array[2] ^ 0x4DE23447804BL;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        int value2 = calendar.get(11);
        final boolean b = vulcan_i;
        Label_0077: {
            try {
                if (b) {
                    return;
                }
                if (value2 != 0) {
                    break Label_0077;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            value2 = calendar.getMaximum(11) + 1;
        }
        this.Vulcan_M.Vulcan_D(new Object[] { sb, new Integer(value2), new Long(value) });
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_M.Vulcan_D(new Object[] { array[0], new Integer((int)array[1]), new Long((long)array[2] ^ 0x0L) });
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
