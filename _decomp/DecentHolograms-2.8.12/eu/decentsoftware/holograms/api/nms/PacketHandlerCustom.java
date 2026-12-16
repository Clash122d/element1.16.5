// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.nms;

import io.netty.channel.ChannelHandlerContext;
import org.bukkit.entity.Player;
import io.netty.channel.ChannelDuplexHandler;

class PacketHandlerCustom extends ChannelDuplexHandler
{
    private final Player player;
    
    PacketHandlerCustom(final Player player) {
        this.player = player;
    }
    
    public void channelRead(final ChannelHandlerContext channelHandlerContext, final Object packet) throws Exception {
        if (!PacketHandlerCommon.handlePacket(packet, this.player)) {
            super.channelRead(channelHandlerContext, packet);
        }
    }
}
