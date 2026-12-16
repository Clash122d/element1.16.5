// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;

public class PacketTypeClasses$Login$Client
{
    private static String PREFIX;
    public static Class CUSTOM_PAYLOAD;
    public static Class START;
    public static Class ENCRYPTION_BEGIN;
    private static final long a;
    
    public static void Vulcan_w(final Object[] array) {
        final long n = PacketTypeClasses$Login$Client.a ^ (long)array[0];
        final boolean vulcan_p = PacketTypeClasses.Vulcan_p();
        Label_0079: {
            Label_0066: {
                try {
                    if (!PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_i(ServerVersion.v_1_17)) {
                        break Label_0066;
                    }
                    PacketTypeClasses$Login$Client.PREFIX = "net.minecraft.network.protocol.login.";
                    final boolean b;
                    final boolean vulcan_i = b = vulcan_p;
                    final long n2 = n;
                    final long n3 = 0L;
                    final long n4 = lcmp(n2, n3);
                    if (n4 <= 0) {
                        break Label_0079;
                    }
                    if (b) {
                        break Label_0066;
                    }
                    break Label_0079;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    PacketTypeClasses$Login$Client.PREFIX = "net.minecraft.network.protocol.login.";
                    final boolean b;
                    final boolean vulcan_i = b = vulcan_p;
                    final long n2 = n;
                    final long n3 = 0L;
                    final long n4 = lcmp(n2, n3);
                    if (n4 <= 0) {
                        break Label_0079;
                    }
                    if (b) {
                        PacketTypeClasses$Login$Client.PREFIX = ServerVersion.Vulcan_p();
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n < 0L) {
                    return;
                }
                final boolean vulcan_i = PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_i(ServerVersion.v_1_13);
                if (vulcan_i) {
                    PacketTypeClasses$Login$Client.CUSTOM_PAYLOAD = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Login$Client.PREFIX + "PacketLoginInCustomPayload" });
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        PacketTypeClasses$Login$Client.START = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Login$Client.PREFIX + "PacketLoginInStart" });
        PacketTypeClasses$Login$Client.ENCRYPTION_BEGIN = Reflection.Vulcan_K(new Object[] { PacketTypeClasses$Login$Client.PREFIX + "PacketLoginInEncryptionBegin" });
    }
    
    static {
        a = Vulcan_a.a(5148172148058999356L, 6787304735061295337L, MethodHandles.lookup().lookupClass()).a(13020523097701L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
