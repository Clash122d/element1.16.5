// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;

public class PacketTypeClasses$Handshaking$Client
{
    private static String PREFIX;
    public static Class SET_PROTOCOL;
    private static final long a;
    
    public static void Vulcan_P(final Object[] array) {
        final long n = PacketTypeClasses$Handshaking$Client.a ^ (long)array[0];
        final boolean vulcan_p = PacketTypeClasses.Vulcan_p();
        Label_0066: {
            try {
                if (!PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_i(ServerVersion.v_1_17)) {
                    break Label_0066;
                }
                PacketTypeClasses$Handshaking$Client.PREFIX = "net.minecraft.network.protocol.handshake.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 <= 0) {
                    return;
                }
                final boolean b = vulcan_p;
                if (b) {
                    break Label_0066;
                }
                break Label_0066;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                PacketTypeClasses$Handshaking$Client.PREFIX = "net.minecraft.network.protocol.handshake.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 <= 0) {
                    return;
                }
                final boolean b = vulcan_p;
                if (b) {
                    PacketTypeClasses$Handshaking$Client.PREFIX = ServerVersion.Vulcan_p();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        PacketTypeClasses$Handshaking$Client.SET_PROTOCOL = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Handshaking$Client.PREFIX + "PacketHandshakingInSetProtocol" });
    }
    
    static {
        a = Vulcan_a.a(3085444999356386978L, 4255145619788134369L, MethodHandles.lookup().lookupClass()).a(3217484792138L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
