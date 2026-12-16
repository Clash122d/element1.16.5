// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.velocity;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import java.util.function.BiConsumer;
import ru.cwcode.tkach.ipmc.Packet;
import com.velocitypowered.api.proxy.ServerConnection;
import ru.cwcode.tkach.ipmc.IncomingPacketHandler;

public class VelocityIncomingPacketHandler extends IncomingPacketHandler<ServerConnection, Packet, IPMC>
{
    public VelocityIncomingPacketHandler(final IPMC plugin) {
        super(plugin);
        plugin.server.getEventManager().register((Object)plugin, (Object)this);
    }
    
    @Override
    public void register(final String channel, final Class<Packet> packetClass, final BiConsumer<ServerConnection, Packet> onReceive) {
        if (this.isRegistered(channel)) {
            return;
        }
        super.register(channel, packetClass, onReceive);
        final MinecraftChannelIdentifier channelInst = MinecraftChannelIdentifier.from(channel);
        ((IPMC)this.plugin).registerIdentifier(channel, channelInst);
        ((IPMC)this.plugin).server.getChannelRegistrar().register(new ChannelIdentifier[] { (ChannelIdentifier)channelInst });
    }
    
    @Subscribe
    protected void onPluginMessage(final PluginMessageEvent event) {
        if (event.getSource() instanceof ServerConnection) {
            final String channel = ((IPMC)this.plugin).identifiersRev.get(event.getIdentifier());
            if (channel == null) {
                return;
            }
            ((IncomingPacketHandler<ServerConnection, T, S>)this).receive((ServerConnection)event.getSource(), channel, event.getData());
            event.setResult(PluginMessageEvent.ForwardResult.handled());
        }
    }
}
