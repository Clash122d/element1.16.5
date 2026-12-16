// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Vulcan__c
{
    private static final long a;
    
    public static Vulcan_sQ Vulcan_d(final Object[] array) {
        return Vulcan_sQ.Vulcan_P(new Object[] { array[0], new Long(Vulcan__c.a ^ (long)array[2] ^ 0x2A9FFDF9125L), array[1] });
    }
    
    public static Vulcan_sw Vulcan_S(final Object[] array) {
        return (Vulcan_sw)Vulcan_sw.Vulcan_h(new Object[] { array[0], new Long(Vulcan__c.a ^ (long)array[2] ^ 0x52BDF9431337L), new Integer((int)array[1]) });
    }
    
    public static Map Vulcan_u(final Object[] array) {
        return Vulcan_sQ.Vulcan_J(new Object[] { new Long(Vulcan__c.a ^ (long)array[0] ^ 0x4B5DB711435FL), array[1] });
    }
    
    public static List Vulcan_Z(final Object[] array) {
        return Vulcan_sQ.Vulcan_o(new Object[] { array[1], new Long(Vulcan__c.a ^ (long)array[0] ^ 0x433A28E33301L) });
    }
    
    public static Iterator Vulcan_X(final Object[] array) {
        return Vulcan_sQ.Vulcan_o(new Object[] { array[1], new Long(Vulcan__c.a ^ (long)array[0] ^ 0x3686735CF003L) }).iterator();
    }
    
    static {
        a = Vulcan_a.a(6093603316859333620L, 6107064403886941281L, null).a(134339187970404L);
    }
}
