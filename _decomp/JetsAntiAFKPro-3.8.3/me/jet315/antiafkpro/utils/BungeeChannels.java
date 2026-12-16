// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.utils;

import org.bukkit.plugin.messaging.Messenger;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class BungeeChannels
{
    public static boolean connectToServer(final Player player, final String str) {
        try {
            final Messenger messenger = Bukkit.getMessenger();
            if (!messenger.isOutgoingChannelRegistered((Plugin)JetsAntiAFKPro.getInstance(), "BungeeCord")) {
                messenger.registerOutgoingPluginChannel((Plugin)JetsAntiAFKPro.getInstance(), "BungeeCord");
            }
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeUTF("Connect");
            dataOutputStream.writeUTF(str);
            player.sendPluginMessage((Plugin)JetsAntiAFKPro.getInstance(), "BungeeCord", out.toByteArray());
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return false;
        }
        return true;
    }
}
