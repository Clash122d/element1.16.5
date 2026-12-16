// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import com.google.common.collect.Maps;
import net.minecraft.server.v1_12_R1.PacketPlayOutAnimation;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityMetadata;
import org.bukkit.entity.Entity;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import org.bukkit.entity.Player;
import net.citizensnpcs.util.PlayerAnimation;
import java.util.EnumMap;

public class PlayerAnimationImpl
{
    private static EnumMap<PlayerAnimation, Integer> DEFAULTS;
    
    public static void play(final PlayerAnimation animation, final Player bplayer, final int radius) {
        final EntityPlayer player = (EntityPlayer)NMSImpl.getHandle((Entity)bplayer);
        if (PlayerAnimationImpl.DEFAULTS.containsKey(animation)) {
            playDefaultAnimation(player, radius, PlayerAnimationImpl.DEFAULTS.get(animation));
            return;
        }
        switch (animation) {
            case SNEAK: {
                player.getBukkitEntity().setSneaking(true);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.getId(), player.getDataWatcher(), true), player, radius);
                break;
            }
            case START_ELYTRA: {
                player.N();
                break;
            }
            case STOP_ELYTRA: {
                player.O();
                break;
            }
            case START_USE_MAINHAND_ITEM: {
                player.c(EnumHand.MAIN_HAND);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.getId(), player.getDataWatcher(), true), player, radius);
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                player.c(EnumHand.OFF_HAND);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.getId(), player.getDataWatcher(), true), player, radius);
                break;
            }
            case STOP_SNEAKING: {
                player.getBukkitEntity().setSneaking(false);
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.getId(), player.getDataWatcher(), true), player, radius);
                break;
            }
            case STOP_USE_ITEM: {
                player.clearActiveItem();
                sendPacketNearby((Packet<?>)new PacketPlayOutEntityMetadata(player.getId(), player.getDataWatcher(), true), player, radius);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    protected static void playDefaultAnimation(final EntityPlayer player, final int radius, final int code) {
        final PacketPlayOutAnimation packet = new PacketPlayOutAnimation((net.minecraft.server.v1_12_R1.Entity)player, code);
        sendPacketNearby((Packet<?>)packet, player, radius);
    }
    
    protected static void sendPacketNearby(final Packet<?> packet, final EntityPlayer player, final int radius) {
        NMSImpl.sendPacketNearby((Player)player.getBukkitEntity(), player.getBukkitEntity().getLocation(), packet, radius);
    }
    
    static {
        (PlayerAnimationImpl.DEFAULTS = Maps.newEnumMap((Class)PlayerAnimation.class)).put(PlayerAnimation.ARM_SWING, 0);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.HURT, 1);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.EAT_FOOD, 2);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.ARM_SWING_OFFHAND, 3);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.CRIT, 4);
        PlayerAnimationImpl.DEFAULTS.put(PlayerAnimation.MAGIC_CRIT, 5);
    }
}
