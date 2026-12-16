// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.settings.PacketEventsSettings;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class PacketEventsPlugin extends JavaPlugin
{
    private static final long a;
    
    public void onLoad() {
        final long n = PacketEventsPlugin.a ^ 0x9AEE54ACDBL;
        final long l = n ^ 0x6D818402148BL;
        final long i = n ^ 0x3AC00456FC44L;
        final long j = n ^ 0x55B57DBD543FL;
        PacketEvents.Vulcan_a();
        final PacketEventsSettings vulcan_S = PacketEvents.Vulcan_O((Plugin)this).Vulcan_S();
        try {
            vulcan_S.Vulcan_U(new Object[] { ServerVersion.Vulcan_M(), i }).Vulcan_J(new Object[] { true, j }).Vulcan_h(new Object[] { true, l });
            PacketEvents.Vulcan_g().Vulcan_z();
            if (AbstractCheck.Vulcan_U() == 0) {
                PacketEvents.Vulcan_A(new String[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public void onEnable() {
        loadConfig0();
        PacketEvents.Vulcan_g().Vulcan_Z();
    }
    
    public void onDisable() {
        PacketEvents.Vulcan_g().Vulcan_L();
    }
    
    static {
        a = Vulcan_a.a(8005346021911725250L, -6872825491688109034L, MethodHandles.lookup().lookupClass()).a(176386632185019L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
