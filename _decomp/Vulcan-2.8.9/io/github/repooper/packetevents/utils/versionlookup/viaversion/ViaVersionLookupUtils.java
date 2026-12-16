// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup.viaversion;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class ViaVersionLookupUtils
{
    private static ViaVersionAccessor viaVersionAccessor;
    private static String Vulcan_b;
    private static final long a;
    
    private ViaVersionLookupUtils() {
    }
    
    public static boolean Vulcan_i(final Object[] array) {
        final long n = ViaVersionLookupUtils.a ^ (long)array[0];
        try {
            if (Bukkit.getPluginManager().getPlugin("ViaVersion") != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static int Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = ViaVersionLookupUtils.a ^ longValue ^ 0xE563988D28FL;
        final String vulcan_g = Vulcan_g();
        ViaVersionAccessor viaVersionAccessor = null;
        Label_0088: {
            try {
                viaVersionAccessor = ViaVersionLookupUtils.viaVersionAccessor;
                if (vulcan_g == null) {
                    return viaVersionAccessor.Vulcan_n(new Object[] { player, n });
                }
                if (viaVersionAccessor != null) {
                    break Label_0088;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                Class.forName("com.viaversion.viaversion.api.Via");
                ViaVersionLookupUtils.viaVersionAccessor = new ViaVersionAccessorImpl();
            }
            catch (final Exception ex2) {
                ViaVersionLookupUtils.viaVersionAccessor = new ViaVersionAccessorImplLegacy();
            }
        }
        final ViaVersionAccessor viaVersionAccessor2 = ViaVersionLookupUtils.viaVersionAccessor;
        return viaVersionAccessor.Vulcan_n(new Object[] { player, n });
    }
    
    public static void Vulcan_Y(final String vulcan_b) {
        ViaVersionLookupUtils.Vulcan_b = vulcan_b;
    }
    
    public static String Vulcan_g() {
        return ViaVersionLookupUtils.Vulcan_b;
    }
    
    static {
        a = Vulcan_a.a(-4135795536433975205L, 4662405519179873012L, MethodHandles.lookup().lookupClass()).a(129555001059697L);
        if (Vulcan_g() == null) {
            Vulcan_Y("Heqstc");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
