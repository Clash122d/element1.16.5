// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.platform;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.ViaVersionPlugin;
import org.bukkit.entity.Player;
import com.viaversion.viaversion.ViaAPIBase;

public class BukkitViaAPI extends ViaAPIBase<Player>
{
    private final ViaVersionPlugin plugin;
    
    public BukkitViaAPI(final ViaVersionPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public ProtocolVersion getPlayerProtocolVersion(final Player player) {
        return this.getPlayerProtocolVersion(player.getUniqueId());
    }
    
    @Override
    public ProtocolVersion getPlayerProtocolVersion(final UUID uuid) {
        final UserConnection connection = Via.getManager().getConnectionManager().getConnectedClient(uuid);
        if (connection != null) {
            return connection.getProtocolInfo().protocolVersion();
        }
        return ProtocolVersion.unknown;
    }
    
    @Override
    public void sendRawPacket(final Player player, final ByteBuf packet) throws IllegalArgumentException {
        this.sendRawPacket(player.getUniqueId(), packet);
    }
}
