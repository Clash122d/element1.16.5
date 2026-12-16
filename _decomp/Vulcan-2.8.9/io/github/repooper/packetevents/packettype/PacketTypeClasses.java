// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketTypeClasses
{
    private static boolean Vulcan_g;
    private static final long a;
    
    public static void Vulcan_h(final Object[] array) {
        final long n = PacketTypeClasses.a ^ (long)array[0];
        final long l = n ^ 0x26945DB4118AL;
        final long i = n ^ 0x7DB9395E1046L;
        final long j = n ^ 0x370FEA7330D5L;
        final long k = n ^ 0x548D271C3A8EL;
        final long m = n ^ 0x63C47BEE1652L;
        final long l2 = n ^ 0x22D023B44B1BL;
        final long l3 = n ^ 0x2CA65CBE7315L;
        PacketTypeClasses$Status$Client.Vulcan_z(new Object[] { j });
        PacketTypeClasses$Status$Server.Vulcan_l(new Object[] { m });
        PacketTypeClasses$Handshaking$Client.Vulcan_P(new Object[] { l });
        PacketTypeClasses$Login$Client.Vulcan_w(new Object[] { k });
        PacketTypeClasses$Login$Server.Vulcan_S(new Object[] { l2 });
        PacketTypeClasses$Play$Client.Vulcan_p(new Object[] { i });
        PacketTypeClasses$Play$Server.Vulcan_H(new Object[] { l3 });
    }
    
    public static void Vulcan_T(final boolean vulcan_g) {
        PacketTypeClasses.Vulcan_g = vulcan_g;
    }
    
    public static boolean Vulcan_F() {
        return PacketTypeClasses.Vulcan_g;
    }
    
    public static boolean Vulcan_p() {
        final boolean vulcan_F = Vulcan_F();
        try {
            if (!vulcan_F) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-6744002189546821397L, 6182246746269297367L, MethodHandles.lookup().lookupClass()).a(131788086952319L);
        if (Vulcan_p()) {
            Vulcan_T(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
