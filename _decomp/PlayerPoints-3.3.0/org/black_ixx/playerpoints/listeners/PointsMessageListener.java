// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.listeners;

import com.google.common.io.ByteArrayDataInput;
import java.util.UUID;
import java.nio.charset.StandardCharsets;
import com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.manager.DataManager;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class PointsMessageListener implements PluginMessageListener
{
    public static final String CHANNEL = "BungeeCord";
    public static final String REFRESH_SUBCHANNEL = "playerpoints:refresh";
    private final DataManager dataManager;
    
    public PointsMessageListener(final RosePlugin rosePlugin) {
        this.dataManager = rosePlugin.getManager(DataManager.class);
    }
    
    public void onPluginMessageReceived(final String channel, final Player attachedPlayer, final byte[] message) {
        if (!channel.equals("BungeeCord")) {
            return;
        }
        final ByteArrayDataInput input = ByteStreams.newDataInput(message);
        final String subchannel = input.readUTF();
        if (subchannel.equals("playerpoints:refresh")) {
            final short length = input.readShort();
            final byte[] data = new byte[length];
            input.readFully(data);
            final String uuidString = new String(data, StandardCharsets.UTF_8);
            final UUID uuid = UUID.fromString(uuidString);
            this.dataManager.refreshPoints(uuid);
        }
    }
}
