// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.listeners;

import me.yic.xconomy.data.ProcessSyncData;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class SPsync implements PluginMessageListener
{
    public void onPluginMessageReceived(final String channel, @NotNull final Player arg1, final byte[] message) {
        if (!channel.equals("xconomy:aca")) {
            return;
        }
        ProcessSyncData.process(message);
    }
}
