// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import com.google.common.collect.Maps;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import org.bukkit.entity.Entity;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.entity.Player;
import net.citizensnpcs.util.PlayerAnimation;
import java.util.Map;

public class PlayerAnimationImpl
{
    private static Map<PlayerAnimation, Integer> DEFAULTS;
    
    public static void play(final PlayerAnimation animation, final Player bplayer, final int radius) {
        final EntityPlayer player = (EntityPlayer)NMSImpl.getHandle((Entity)bplayer);
        if (PlayerAnimationImpl.DEFAULTS.containsKey(animation)) {
            playDefaultAnimation(player, radius, PlayerAnimationImpl.DEFAULTS.get(animation));
            return;
        }
        switch (animation) {
            case HURT: {
                sendPacketNearby((Packet<?>)new ClientboundHurtAnimationPacket((EntityLiving)player), player, radius);
                break;
            }
            case SNEAK: {
                player.b(EntityPose.f);
                sendEntityData(radius, player);
                break;
            }
            case START_ELYTRA: {
                player.fP();
                break;
            }
            case STOP_ELYTRA: {
                player.fQ();
                break;
            }
            case START_USE_MAINHAND_ITEM: {
                player.c(EnumHand.a);
                sendEntityData(radius, player);
                player.getBukkitEntity().setMetadata("citizens-using-item-remaining-ticks", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)player.fh()));
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                player.c(EnumHand.b);
                sendEntityData(radius, player);
                player.getBukkitEntity().setMetadata("citizens-using-item-remaining-ticks", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)player.fh()));
                break;
            }
            case STOP_SNEAKING: {
                player.b(EntityPose.a);
                sendEntityData(radius, player);
                break;
            }
            case STOP_USE_ITEM: {
                player.fk();
                sendEntityData(radius, player);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    protected static void playDefaultAnimation(final EntityPlayer player, final int radius, final int code) {
        sendPacketNearby((Packet<?>)new PacketPlayOutAnimation((net.minecraft.world.entity.Entity)player, code), player, radius);
    }
    
    private static void sendEntityData(final int radius, final EntityPlayer player) {
        if (!player.aj().a()) {
            return;
        }
        sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.af(), player.aj().b()), player, radius);
    }
    
    protected static void sendPacketNearby(final Packet<?> packet, final EntityPlayer player, final int radius) {
        NMSImpl.sendPacketNearby((Player)player.getBukkitEntity(), player.getBukkitEntity().getLocation(), packet, radius);
    }
    
    static {
        (PlayerAnimationImpl.DEFAULTS = Maps.newEnumMap((Class)PlayerAnimation.class)).put(PlayerAnimation.ARM_SWING, 0);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.LEAVE_BED, 2);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.ARM_SWING_OFFHAND, 3);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.CRIT, 4);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.MAGIC_CRIT, 5);
    }
}
