// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_8to1_9;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.logging.Level;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import org.bukkit.World;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.viaversion.viaversion.api.Via;
import org.bukkit.event.entity.PlayerDeathEvent;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;

public class DeathListener extends ViaBukkitListener
{
    public DeathListener(final Plugin plugin) {
        super(plugin, Protocol1_8To1_9.class);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onDeath(final PlayerDeathEvent e) {
        final Player p = e.getEntity();
        if (this.isOnPipe(p) && Via.getConfig().isShowNewDeathMessages() && this.checkGamerule(p.getWorld()) && e.getDeathMessage() != null) {
            this.sendPacket(p, e.getDeathMessage());
        }
    }
    
    public boolean checkGamerule(final World w) {
        try {
            return Boolean.parseBoolean(w.getGameRuleValue("showDeathMessages"));
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private void sendPacket(final Player p, final String msg) {
        Via.getPlatform().runSync(() -> {
            final UserConnection userConnection = this.getUserConnection(p);
            if (userConnection != null) {
                final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9.PLAYER_COMBAT, userConnection);
                try {
                    wrapper.write(Types.VAR_INT, 2);
                    wrapper.write(Types.VAR_INT, p.getEntityId());
                    wrapper.write(Types.INT, p.getEntityId());
                    wrapper.write(Types.COMPONENT, ComponentUtil.plainToJson(msg));
                    wrapper.scheduleSend(Protocol1_8To1_9.class);
                }
                catch (final Exception e) {
                    Via.getPlatform().getLogger().log(Level.WARNING, "Failed to send death message", e);
                }
            }
        });
    }
}
