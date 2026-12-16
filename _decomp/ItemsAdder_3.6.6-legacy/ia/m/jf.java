// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;

public final class jf
{
    private final jg Gy;
    private static jf Gz;
    
    private static jf jP() {
        if (jf.Gz == null) {
            jf.Gz = new jf();
        }
        return jf.Gz;
    }
    
    public static jg jQ() {
        return jP().Gy;
    }
    
    jf() {
        this.Gy = iR.l(jg.class);
    }
    
    public static void aR(final Player player) {
        jP().Gy.aR(player);
    }
    
    public static void k(final Player player, final String s) {
        jP().Gy.k(player, s);
    }
    
    public static void a(final Player player, final Object o) {
        jP().Gy.a(player, o);
    }
    
    public static Object bO(final String s) {
        return jP().Gy.bP(s);
    }
    
    public static Object j(final String s, final int n) {
        return jP().Gy.k(s, n);
    }
    
    public static boolean g(final PacketContainer packetContainer) {
        final Integer n = (Integer)packetContainer.getIntegers().readSafely(0);
        if (n != null) {
            return n != 2;
        }
        final Boolean b = (Boolean)packetContainer.getBooleans().readSafely(0);
        return b != null && b;
    }
}
