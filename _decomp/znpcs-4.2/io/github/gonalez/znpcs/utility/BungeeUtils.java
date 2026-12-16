// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class BungeeUtils
{
    private final Plugin plugin;
    
    public BungeeUtils(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    public void sendPlayerToServer(final Player player, final String server) {
        final ByteArrayOutputStream b = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(b);
        try {
            out.writeUTF("Connect");
            out.writeUTF(server);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        player.sendPluginMessage(this.plugin, "BungeeCord", b.toByteArray());
    }
}
