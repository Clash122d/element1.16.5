// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.bridge.bungeecord;

import java.util.Collection;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class BungeeMessenger implements PluginMessageListener
{
    private static final String BUNGEECORD_CHANNEL = "BungeeCord";
    private static final String REDISBUNGEE_CHANNEL = "legacy:redisbungee";
    private final Plugin plugin;
    private final PlayerCountListener playerCountListener;
    
    private BungeeMessenger(final Plugin plugin, final PlayerCountListener playerCountListener) {
        this.plugin = plugin;
        this.playerCountListener = playerCountListener;
    }
    
    public static BungeeMessenger registerNew(final Plugin plugin, final PlayerCountListener playerCountListener) {
        final BungeeMessenger bungeeMessenger = new BungeeMessenger(plugin, playerCountListener);
        Bukkit.getMessenger().registerOutgoingPluginChannel(plugin, "BungeeCord");
        Bukkit.getMessenger().registerIncomingPluginChannel(plugin, "BungeeCord", (PluginMessageListener)bungeeMessenger);
        Bukkit.getMessenger().registerOutgoingPluginChannel(plugin, "legacy:redisbungee");
        Bukkit.getMessenger().registerIncomingPluginChannel(plugin, "legacy:redisbungee", (PluginMessageListener)bungeeMessenger);
        return bungeeMessenger;
    }
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] message) {
        if (Settings.pingerEnabled || !channel.equals(this.getTargetChannel())) {
            return;
        }
        final DataInputStream in = new DataInputStream(new ByteArrayInputStream(message));
        try {
            final String subChannel = in.readUTF();
            if (!subChannel.equals("PlayerCount")) {
                return;
            }
            if (in.available() == 0) {
                return;
            }
            final String server = in.readUTF();
            final int online = in.readInt();
            this.playerCountListener.onReceive(server, online);
        }
        catch (final IOException e) {
            Log.warning("Error while decoding player count from BungeeCord.", e);
        }
    }
    
    public void sendPlayerCountRequest(final String server) {
        final ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(byteOut);
        try {
            out.writeUTF("PlayerCount");
            out.writeUTF(server);
        }
        catch (final IOException e) {
            Log.warning("Error while encoding player count message for server \"" + server + "\".", e);
        }
        final Collection<? extends Player> players = Bukkit.getOnlinePlayers();
        if (players.size() > 0) {
            final Player player = (Player)players.iterator().next();
            player.sendPluginMessage(this.plugin, this.getTargetChannel(), byteOut.toByteArray());
        }
    }
    
    private String getTargetChannel() {
        if (Settings.useRedisBungee) {
            return "legacy:redisbungee";
        }
        return "BungeeCord";
    }
    
    public interface PlayerCountListener
    {
        void onReceive(final String p0, final int p1);
    }
}
