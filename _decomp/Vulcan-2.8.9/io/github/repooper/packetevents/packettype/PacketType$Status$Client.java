// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Status$Client
{
    public static final byte START = -127;
    public static final byte PING = -126;
    private static final long a;
    
    private static void Vulcan_f(final Object[] array) {
        final long n = PacketType$Status$Client.a ^ (long)array[0] ^ 0x231F8288BD6FL;
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Status$Client.START, -127, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Status$Client.PING, -126, n });
    }
    
    static void Vulcan_D(final Object[] array) {
        Vulcan_f(new Object[] { PacketType$Status$Client.a ^ (long)array[0] ^ 0x2F3F762E23DBL });
    }
    
    static {
        a = Vulcan_a.a(2033796148176620163L, -5387781775857605883L, MethodHandles.lookup().lookupClass()).a(190502460902042L);
    }
}
