// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Status$Server
{
    public static final byte PONG = -125;
    public static final byte SERVER_INFO = -124;
    private static final long a;
    
    private static void Vulcan_i(final Object[] array) {
        final long n = PacketType$Status$Server.a ^ (long)array[0] ^ 0x412ABABE988DL;
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Status$Server.PONG, -125, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Status$Server.SERVER_INFO, -124, n });
    }
    
    static void Vulcan_A(final Object[] array) {
        Vulcan_i(new Object[] { PacketType$Status$Server.a ^ (long)array[0] ^ 0x412D18121B44L });
    }
    
    static {
        a = Vulcan_a.a(844454432526487818L, -2375330613459755129L, MethodHandles.lookup().lookupClass()).a(252071932515628L);
    }
}
