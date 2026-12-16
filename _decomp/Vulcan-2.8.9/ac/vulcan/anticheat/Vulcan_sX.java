// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Vulcan_sx
{
    private static final long a;
    
    public static Vulcan_c Vulcan_J(final Object[] array) {
        return Vulcan_c.Vulcan_C(new Object[] { array[0], new Long(Vulcan_sx.a ^ (long)array[2] ^ 0x5AD0114D9FF2L), array[1] });
    }
    
    public static Vulcan_R Vulcan_r(final Object[] array) {
        return (Vulcan_R)Vulcan_R.Vulcan_N(new Object[] { array[0], new Long(Vulcan_sx.a ^ (long)array[2] ^ 0x1734EB7B5862L), new Integer((int)array[1]) });
    }
    
    public static Map Vulcan_U(final Object[] array) {
        return Vulcan_c.Vulcan_N(new Object[] { array[0], new Long(Vulcan_sx.a ^ (long)array[1] ^ 0x1F509CCC900AL) });
    }
    
    public static List Vulcan_x(final Object[] array) {
        return Vulcan_c.Vulcan_a(new Object[] { new Long(Vulcan_sx.a ^ (long)array[0] ^ 0x3B083B5C2A94L), array[1] });
    }
    
    public static Iterator Vulcan_h(final Object[] array) {
        return Vulcan_c.Vulcan_a(new Object[] { new Long(Vulcan_sx.a ^ (long)array[0] ^ 0x4904B26CE1D6L), array[1] }).iterator();
    }
    
    static {
        a = Vulcan_a.a(4248134549955807118L, 7428688022201954644L, null).a(56671866417617L);
    }
}
