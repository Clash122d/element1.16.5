// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R3;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import net.minecraft.network.protocol.game.PacketPlayInUseEntity;
import io.netty.channel.ChannelHandlerContext;
import me.filoghost.holographicdisplays.nms.common.PacketListener;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;
import io.netty.channel.ChannelInboundHandlerAdapter;

class InboundPacketHandler extends ChannelInboundHandlerAdapter
{
    public static final String HANDLER_NAME = "holographic_displays_listener";
    private static final ReflectField<Integer> ENTITY_ID_FIELD;
    private final Player player;
    private final PacketListener packetListener;
    
    InboundPacketHandler(final Player player, final PacketListener packetListener) {
        this.player = player;
        this.packetListener = packetListener;
    }
    
    public void channelRead(final ChannelHandlerContext context, final Object packet) throws Exception {
        try {
            if (packet instanceof PacketPlayInUseEntity) {
                final int entityID = InboundPacketHandler.ENTITY_ID_FIELD.get(packet);
                final boolean cancel = this.packetListener.onAsyncEntityInteract(this.player, entityID);
                if (cancel) {
                    return;
                }
            }
        }
        catch (final Throwable t) {
            Log.warning("Unexpected error while inspecting inbound network packet.", t);
        }
        super.channelRead(context, packet);
    }
    
    static {
        ENTITY_ID_FIELD = ReflectField.lookup(Integer.TYPE, PacketPlayInUseEntity.class, "a");
    }
}
