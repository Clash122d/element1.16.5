// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import org.bukkit.plugin.messaging.Messenger;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class BungeeCord
{
    static Logger log;
    
    static {
        BungeeCord.log = Logger.getLogger("Minecraft");
    }
    
    public static boolean connectToBungeeServer(final Player player, final String server) {
        try {
            final Messenger messenger = Bukkit.getMessenger();
            if (!messenger.isOutgoingChannelRegistered((Plugin)Main.instance, "BungeeCord")) {
                messenger.registerOutgoingPluginChannel((Plugin)Main.instance, "BungeeCord");
            }
            if (server.length() == 0) {
                player.sendMessage("§cThe server name was empty!");
                return false;
            }
            final ByteArrayOutputStream byteArray = new ByteArrayOutputStream();
            final DataOutputStream out = new DataOutputStream(byteArray);
            out.writeUTF("Connect");
            out.writeUTF(server);
            player.sendPluginMessage((Plugin)Main.instance, "BungeeCord", byteArray.toByteArray());
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            BungeeCord.log.warning("Could not handle BungeeCord command from " + player.getName() + ": tried to connect to \"" + server + "\".");
            return false;
        }
        return true;
    }
    
    public static boolean MessagingChannel(final Player player, final String Message, final String servername) {
        try {
            final Messenger messenger = Bukkit.getMessenger();
            if (!messenger.isOutgoingChannelRegistered((Plugin)Main.instance, "BungeeCord")) {
                messenger.registerOutgoingPluginChannel((Plugin)Main.instance, "BungeeCord");
            }
            final ByteArrayOutputStream byteArray = new ByteArrayOutputStream();
            final DataOutputStream out = new DataOutputStream(byteArray);
            out.writeUTF(Message);
            out.writeUTF(servername);
            player.sendPluginMessage((Plugin)Main.instance, "BungeeCord", byteArray.toByteArray());
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
}
