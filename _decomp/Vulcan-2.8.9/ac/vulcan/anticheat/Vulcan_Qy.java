// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.io.Writer;

class Vulcan_Qy extends Writer
{
    private final Vulcan__R Vulcan_t;
    private static final long a;
    
    Vulcan_Qy(final Vulcan__R vulcan_t) {
        this.Vulcan_t = vulcan_t;
    }
    
    public void close() {
    }
    
    public void flush() {
    }
    
    public void write(final int n) {
        this.Vulcan_t.Vulcan_X(new Object[] { new Integer((char)n), new Long(Vulcan_Qy.a ^ 0x88637B0F070L ^ 0x48E882F1921DL) });
    }
    
    public void write(final char[] array) {
        this.Vulcan_t.Vulcan_D(new Object[] { array, new Long(Vulcan_Qy.a ^ 0x5CAF1D167005L ^ 0x1104B47FCEFAL) });
    }
    
    public void write(final char[] array, final int value, final int value2) {
        this.Vulcan_t.Vulcan_y(new Object[] { array, new Integer(value), new Long(Vulcan_Qy.a ^ 0x7182707A5135L ^ 0x4FB38D63AD7DL), new Integer(value2) });
    }
    
    public void write(final String s) {
        this.Vulcan_t.Vulcan_J(new Object[] { new Long(Vulcan_Qy.a ^ 0x6101CA752BBFL ^ 0x1F122C953FCEL), s });
    }
    
    public void write(final String s, final int value, final int value2) {
        this.Vulcan_t.Vulcan_VE(new Object[] { s, new Integer(value), new Integer(value2), new Long(Vulcan_Qy.a ^ 0x4EE4839ADFD0L ^ 0x2938767BBDF5L) });
    }
    
    static {
        a = Vulcan_a.a(-1298481478003054684L, -438553893918767021L, null).a(211912190390244L);
    }
}
