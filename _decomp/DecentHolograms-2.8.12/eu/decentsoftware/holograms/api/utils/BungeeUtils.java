// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.Messenger;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.DecentHolograms;

public final class BungeeUtils
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    private static final String BUNGEE_CORD_CHANNEL = "BungeeCord";
    private static boolean initialized;
    
    public static void init() {
        if (BungeeUtils.initialized) {
            return;
        }
        final Messenger messenger = Bukkit.getServer().getMessenger();
        messenger.registerOutgoingPluginChannel((Plugin)BungeeUtils.DECENT_HOLOGRAMS.getPlugin(), "BungeeCord");
        BungeeUtils.initialized = true;
    }
    
    public static void destroy() {
        if (!BungeeUtils.initialized) {
            return;
        }
        final Messenger messenger = Bukkit.getServer().getMessenger();
        messenger.unregisterOutgoingPluginChannel((Plugin)BungeeUtils.DECENT_HOLOGRAMS.getPlugin(), "BungeeCord");
        BungeeUtils.initialized = false;
    }
    
    public static void connect(final Player player, final String server) {
        if (!BungeeUtils.initialized) {
            init();
        }
        try {
            final ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF("Connect");
            out.writeUTF(server);
            player.sendPluginMessage((Plugin)BungeeUtils.DECENT_HOLOGRAMS.getPlugin(), "BungeeCord", out.toByteArray());
        }
        catch (final Exception e) {
            Log.warn("Failed to connect player %s to server %s.", e, player.getName(), server);
        }
    }
    
    @Generated
    private BungeeUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
        BungeeUtils.initialized = false;
    }
}
