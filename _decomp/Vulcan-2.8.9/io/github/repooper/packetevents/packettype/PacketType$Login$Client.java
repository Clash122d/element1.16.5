// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Login$Client
{
    public static final byte CUSTOM_PAYLOAD = -122;
    public static final byte START = -121;
    public static final byte ENCRYPTION_BEGIN = -120;
    private static final long a;
    
    private static void Vulcan_z(final Object[] array) {
        final long l = PacketType$Login$Client.a ^ (long)array[0] ^ 0x65175DE8C918L;
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Client.CUSTOM_PAYLOAD, -122, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Client.START, -121, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Client.ENCRYPTION_BEGIN, -120, l });
    }
    
    static void Vulcan_o(final Object[] array) {
        Vulcan_z(new Object[] { PacketType$Login$Client.a ^ (long)array[0] ^ 0x44214C05D237L });
    }
    
    static {
        a = Vulcan_a.a(8488512948624349103L, 4025423587184943039L, MethodHandles.lookup().lookupClass()).a(25433601496852L);
    }
}
