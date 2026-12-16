// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Handshaking$Client
{
    public static final byte SET_PROTOCOL = -123;
    private static final long a;
    
    private static void Vulcan_W(final Object[] array) {
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Handshaking$Client.SET_PROTOCOL, -123, PacketType$Handshaking$Client.a ^ (long)array[0] ^ 0x4B7D15A12D14L });
    }
    
    static void Vulcan_R(final Object[] array) {
        Vulcan_W(new Object[] { PacketType$Handshaking$Client.a ^ (long)array[0] ^ 0x3CFC5478DEEBL });
    }
    
    static {
        a = Vulcan_a.a(-4474835709959482490L, 6514362178321212294L, MethodHandles.lookup().lookupClass()).a(193373150943302L);
    }
}
