// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Calendar;

class Vulcan__o implements Vulcan_t
{
    private final String Vulcan_y;
    
    Vulcan__o(final String vulcan_y) {
        this.Vulcan_y = vulcan_y;
    }
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_y.length();
    }
    
    public void Vulcan_T(final Object[] array) {
        final StringBuffer sb = (StringBuffer)array[0];
        final Calendar calendar = (Calendar)array[1];
        ((Long)array[2]).longValue();
        sb.append(this.Vulcan_y);
    }
}
