// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Login$Server
{
    public static final byte CUSTOM_PAYLOAD = -119;
    public static final byte DISCONNECT = -118;
    public static final byte ENCRYPTION_BEGIN = -117;
    public static final byte SUCCESS = -116;
    public static final byte SET_COMPRESSION = -115;
    private static final long a;
    
    private static void Vulcan_e(final Object[] array) {
        final long l = PacketType$Login$Server.a ^ (long)array[0] ^ 0x4F138243E341L;
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Server.CUSTOM_PAYLOAD, -119, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Server.DISCONNECT, -118, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Server.ENCRYPTION_BEGIN, -117, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Server.SUCCESS, -116, l });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Login$Server.SET_COMPRESSION, -115, l });
    }
    
    static void Vulcan_w(final Object[] array) {
        Vulcan_e(new Object[] { PacketType$Login$Server.a ^ (long)array[0] ^ 0x7521A555E2D7L });
    }
    
    static {
        a = Vulcan_a.a(8168813293650826839L, 80430504236508091L, MethodHandles.lookup().lookupClass()).a(245815395192669L);
    }
}
