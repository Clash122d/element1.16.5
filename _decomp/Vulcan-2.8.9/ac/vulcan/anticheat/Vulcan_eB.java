// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.HashMap;
import java.util.Map;

class Vulcan_eb implements Vulcan__K
{
    private final Map Vulcan_Q;
    private final Vulcan__A Vulcan_L;
    
    Vulcan_eb() {
        this.Vulcan_Q = new HashMap();
        this.Vulcan_L = new Vulcan__A();
    }
    
    public void Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long value = longValue ^ 0x51017C501ABDL;
        this.Vulcan_Q.put(s, new Integer(intValue));
        this.Vulcan_L.Vulcan_U(new Object[] { new Integer(intValue), new Long(value), s });
    }
    
    public String Vulcan_L(final Object[] array) {
        return (String)this.Vulcan_L.Vulcan_O(new Object[] { new Integer((int)array[1]), new Long((long)array[0] ^ 0x76AB72C24451L) });
    }
    
    public int Vulcan_v(final Object[] array) {
        ((Long)array[0]).longValue();
        final String s = (String)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        final Object value = this.Vulcan_Q.get(s);
        final boolean b = vulcan_P;
        Label_0061: {
            Object o;
            try {
                final Object o2;
                o = (o2 = value);
                if (b) {
                    return (int)o2;
                }
                if (o == null) {
                    return -1;
                }
                break Label_0061;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                if (o == null) {
                    return -1;
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        Object o2 = value;
        return (int)o2;
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
