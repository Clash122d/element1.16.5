// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan_ew implements Vulcan__5
{
    static final Vulcan_ew Vulcan_w;
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 2;
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D(new Object[] { array[0], new Integer(((Calendar)array[1]).get(1) % 100), new Long((long)array[2] ^ 0x4DE23447804BL) });
    }
    
    public final void Vulcan_D(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final int intValue = (int)array[1];
        ((Long)array[2]).longValue();
        sb.append((char)(intValue / 10 + 48));
        sb.append((char)(intValue % 10 + 48));
    }
    
    static {
        Vulcan_w = new Vulcan_ew();
    }
}
