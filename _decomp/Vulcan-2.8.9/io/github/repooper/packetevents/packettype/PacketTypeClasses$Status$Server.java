// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;

public class PacketTypeClasses$Status$Server
{
    private static String PREFIX;
    public static Class PONG;
    public static Class SERVER_INFO;
    private static final long a;
    
    public static void Vulcan_l(final Object[] array) {
        final long n = PacketTypeClasses$Status$Server.a ^ (long)array[0];
        final boolean vulcan_F = PacketTypeClasses.Vulcan_F();
        Label_0066: {
            try {
                if (!PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_i(ServerVersion.v_1_17)) {
                    break Label_0066;
                }
                PacketTypeClasses$Status$Server.PREFIX = "net.minecraft.network.protocol.status.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 < 0) {
                    return;
                }
                final boolean b = vulcan_F;
                if (!b) {
                    break Label_0066;
                }
                break Label_0066;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                PacketTypeClasses$Status$Server.PREFIX = "net.minecraft.network.protocol.status.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 < 0) {
                    return;
                }
                final boolean b = vulcan_F;
                if (!b) {
                    PacketTypeClasses$Status$Server.PREFIX = ServerVersion.Vulcan_p();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        PacketTypeClasses$Status$Server.PONG = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Status$Server.PREFIX + "PacketStatusOutPong" });
        PacketTypeClasses$Status$Server.SERVER_INFO = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Status$Server.PREFIX + "PacketStatusOutServerInfo" });
    }
    
    static {
        a = Vulcan_a.a(2156193532104217212L, 5249699450154841954L, MethodHandles.lookup().lookupClass()).a(85832030159100L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
