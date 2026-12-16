// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.guava;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;
import java.util.concurrent.ConcurrentMap;

public class GuavaUtils
{
    private static String Vulcan_S;
    private static final long a;
    
    public static ConcurrentMap Vulcan_O(final Object[] array) {
        final long n = GuavaUtils.a ^ (long)array[0];
        final String vulcan_Z = Vulcan_Z();
        try {
            if (PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]).Vulcan_E(ServerVersion.v_1_7_10)) {
                return GuavaUtils_8.Vulcan_n(new Object[0]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        final ConcurrentMap vulcan_Y = GuavaUtils_7.Vulcan_Y(new Object[0]);
        if (vulcan_Z != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return vulcan_Y;
    }
    
    public static void Vulcan_f(final String vulcan_S) {
        GuavaUtils.Vulcan_S = vulcan_S;
    }
    
    public static String Vulcan_Z() {
        return GuavaUtils.Vulcan_S;
    }
    
    static {
        a = Vulcan_a.a(-763454219764134849L, 468582998922227101L, MethodHandles.lookup().lookupClass()).a(78298522382081L);
        if (Vulcan_Z() != null) {
            Vulcan_f("BM5yLc");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
