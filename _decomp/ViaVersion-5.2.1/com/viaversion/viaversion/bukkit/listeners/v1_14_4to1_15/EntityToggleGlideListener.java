// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_14_4to1_15;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import java.util.Arrays;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.type.types.version.Types1_14;
import org.bukkit.potion.PotionEffectType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.entity.Player;
import com.viaversion.viaversion.api.protocol.Protocol;
import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.Protocol1_14_4To1_15;
import com.viaversion.viaversion.ViaVersionPlugin;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;

public class EntityToggleGlideListener extends ViaBukkitListener
{
    private boolean swimmingMethodExists;
    
    public EntityToggleGlideListener(final ViaVersionPlugin plugin) {
        super((Plugin)plugin, Protocol1_14_4To1_15.class);
        try {
            Player.class.getMethod("isSwimming", (Class<?>[])new Class[0]);
            this.swimmingMethodExists = true;
        }
        catch (final NoSuchMethodException ex) {}
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void entityToggleGlide(final EntityToggleGlideEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (!this.isOnPipe(player)) {
            return;
        }
        if (event.isGliding() && event.isCancelled()) {
            final PacketWrapper packet = PacketWrapper.create(ClientboundPackets1_15.SET_ENTITY_DATA, null, this.getUserConnection(player));
            packet.write(Types.VAR_INT, player.getEntityId());
            byte bitmask = 0;
            if (player.getFireTicks() > 0) {
                bitmask |= 0x1;
            }
            if (player.isSneaking()) {
                bitmask |= 0x2;
            }
            if (player.isSprinting()) {
                bitmask |= 0x8;
            }
            if (this.swimmingMethodExists && player.isSwimming()) {
                bitmask |= 0x10;
            }
            if (player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                bitmask |= 0x20;
            }
            if (player.isGlowing()) {
                bitmask |= 0x40;
            }
            packet.write(Types1_14.ENTITY_DATA_LIST, Arrays.asList(new EntityData(0, Types1_14.ENTITY_DATA_TYPES.byteType, bitmask)));
            packet.scheduleSend(Protocol1_14_4To1_15.class);
        }
    }
}
