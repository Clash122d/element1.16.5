// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup.protocolsupport;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import protocolsupport.api.ProtocolSupportAPI;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class ProtocolSupportVersionLookupUtils
{
    private static String Vulcan_q;
    private static final long a;
    
    public static boolean Vulcan_f(final Object[] array) {
        final long n = ProtocolSupportVersionLookupUtils.a ^ (long)array[0];
        try {
            if (Bukkit.getPluginManager().getPlugin("ProtocolSupport") != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static int Vulcan_u(final Object[] array) {
        return ProtocolSupportAPI.getProtocolVersion((Player)array[0]).getId();
    }
    
    public static void Vulcan_N(final String vulcan_q) {
        ProtocolSupportVersionLookupUtils.Vulcan_q = vulcan_q;
    }
    
    public static String Vulcan_c() {
        return ProtocolSupportVersionLookupUtils.Vulcan_q;
    }
    
    static {
        a = Vulcan_a.a(2503595178068548243L, 3418173884254997319L, MethodHandles.lookup().lookupClass()).a(87845616145008L);
        if (Vulcan_c() != null) {
            Vulcan_N("Neorib");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
