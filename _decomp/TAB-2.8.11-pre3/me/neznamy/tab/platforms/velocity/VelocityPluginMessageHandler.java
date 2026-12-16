// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.event.Subscribe;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import com.google.common.io.ByteStreams;
import me.neznamy.tab.shared.TAB;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import me.neznamy.tab.shared.features.PluginMessageHandler;

public class VelocityPluginMessageHandler implements PluginMessageHandler
{
    private MinecraftChannelIdentifier mc;
    
    public VelocityPluginMessageHandler(final Main plugin) {
        this.mc = MinecraftChannelIdentifier.create("tab", "placeholders");
        plugin.server.getChannelRegistrar().register(new ChannelIdentifier[] { (ChannelIdentifier)this.mc });
        plugin.server.getEventManager().register((Object)plugin, (Object)this);
    }
    
    @Subscribe
    public void on(final PluginMessageEvent event) {
        if (!event.getIdentifier().getId().equalsIgnoreCase("tab:placeholders")) {
            return;
        }
        if (event.getTarget() instanceof Player) {
            final long time = System.nanoTime();
            final TabPlayer receiver = TAB.getInstance().getPlayer(((Player)event.getTarget()).getUniqueId());
            if (receiver == null) {
                return;
            }
            if (this.onPluginMessage(receiver, ByteStreams.newDataInput(event.getData()))) {
                event.setResult(PluginMessageEvent.ForwardResult.handled());
            }
            TAB.getInstance().getCPUManager().addTime(TabFeature.PLUGIN_MESSAGE_HANDLING, UsageType.PLUGIN_MESSAGE_EVENT, System.nanoTime() - time);
        }
    }
    
    @Override
    public void sendPluginMessage(final TabPlayer player, final byte[] message) {
        final Player sender = (Player)player.getPlayer();
        if (sender.getCurrentServer().isPresent()) {
            try {
                sender.getCurrentServer().get().sendPluginMessage((ChannelIdentifier)this.mc, message);
            }
            catch (final IllegalStateException ex) {}
        }
    }
}
