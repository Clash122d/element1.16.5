// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;

public class PacketTypeClasses$Status$Client
{
    private static String PREFIX;
    public static Class START;
    public static Class PING;
    private static final long a;
    
    public static void Vulcan_z(final Object[] array) {
        final long n = PacketTypeClasses$Status$Client.a ^ (long)array[0];
        final boolean vulcan_p = PacketTypeClasses.Vulcan_p();
        Label_0066: {
            try {
                if (!PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_i(ServerVersion.v_1_17)) {
                    break Label_0066;
                }
                PacketTypeClasses$Status$Client.PREFIX = "net.minecraft.network.protocol.status.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 < 0) {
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
                PacketTypeClasses$Status$Client.PREFIX = "net.minecraft.network.protocol.status.";
                final long n2 = n;
                final long n3 = 0L;
                final long n4 = lcmp(n2, n3);
                if (n4 < 0) {
                    return;
                }
                final boolean b = vulcan_p;
                if (b) {
                    PacketTypeClasses$Status$Client.PREFIX = ServerVersion.Vulcan_p();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        PacketTypeClasses$Status$Client.START = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Status$Client.PREFIX + "PacketStatusInStart" });
        PacketTypeClasses$Status$Client.PING = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Status$Client.PREFIX + "PacketStatusInPing" });
    }
    
    static {
        a = Vulcan_a.a(-6247833416787314305L, 3918571763658410525L, MethodHandles.lookup().lookupClass()).a(73289754589924L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
