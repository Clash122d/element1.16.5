// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import com.google.common.collect.Maps;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.world.EnumHand;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.world.entity.EntityPose;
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
            case SNEAK: {
                player.b(EntityPose.f);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.ae(), player.ai(), true), player, radius);
                break;
            }
            case START_ELYTRA: {
                player.fw();
                break;
            }
            case STOP_ELYTRA: {
                player.fx();
                break;
            }
            case START_USE_MAINHAND_ITEM: {
                player.c(EnumHand.a);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.ae(), player.ai(), true), player, radius);
                player.getBukkitEntity().setMetadata("citizens-using-item-remaining-ticks", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)player.eP()));
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                player.c(EnumHand.b);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.ae(), player.ai(), true), player, radius);
                player.getBukkitEntity().setMetadata("citizens-using-item-remaining-ticks", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)player.eP()));
                break;
            }
            case STOP_SNEAKING: {
                player.b(EntityPose.a);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.ae(), player.ai(), true), player, radius);
                break;
            }
            case STOP_USE_ITEM: {
                player.eS();
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.ae(), player.ai(), true), player, radius);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    protected static void playDefaultAnimation(final EntityPlayer player, final int radius, final int code) {
        final PacketPlayOutAnimation packet = new PacketPlayOutAnimation((net.minecraft.world.entity.Entity)player, code);
        sendPacketNearby((Packet<?>)packet, player, radius);
    }
    
    protected static void sendPacketNearby(final Packet<?> packet, final EntityPlayer player, final int radius) {
        NMSImpl.sendPacketNearby((Player)player.getBukkitEntity(), player.getBukkitEntity().getLocation(), packet, radius);
    }
    
    static {
        (PlayerAnimationImpl.DEFAULTS = Maps.newEnumMap((Class)PlayerAnimation.class)).put(PlayerAnimation.ARM_SWING, 0);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.HURT, 1);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.LEAVE_BED, 2);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.ARM_SWING_OFFHAND, 3);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.CRIT, 4);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.MAGIC_CRIT, 5);
    }
}
