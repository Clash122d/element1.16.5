// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Bukkit;
import net.citizensnpcs.trait.SleepTrait;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.scheduler.BukkitRunnable;
import net.citizensnpcs.trait.ArmorStandTrait;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.trait.SitTrait;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.Player;

public enum PlayerAnimation
{
    ARM_SWING, 
    ARM_SWING_OFFHAND, 
    CRIT, 
    EAT_FOOD, 
    HURT, 
    LEAVE_BED, 
    MAGIC_CRIT, 
    SIT, 
    SLEEP, 
    SNEAK, 
    START_ELYTRA, 
    START_USE_MAINHAND_ITEM, 
    START_USE_OFFHAND_ITEM, 
    STOP_ELYTRA, 
    STOP_SITTING, 
    STOP_SLEEPING, 
    STOP_SNEAKING, 
    STOP_USE_ITEM;
    
    public void play(final Player player) {
        this.play(player, 64);
    }
    
    public void play(final Player player, final int radius) {
        if (this == PlayerAnimation.SIT) {
            if (player instanceof NPCHolder) {
                ((NPCHolder)player).getNPC().getOrAddTrait(SitTrait.class).setSitting(player.getLocation());
                return;
            }
            player.setMetadata("citizens.sitting", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)true));
            NPCRegistry registry = CitizensAPI.getNamedNPCRegistry("PlayerAnimationImpl");
            if (registry == null) {
                registry = CitizensAPI.createNamedNPCRegistry("PlayerAnimationImpl", new MemoryNPCDataStore());
            }
            final NPC holder = registry.createNPC(EntityType.ARMOR_STAND, "");
            holder.getOrAddTrait(ArmorStandTrait.class).setAsPointEntity();
            holder.spawn(player.getLocation());
            new BukkitRunnable() {
                public void cancel() {
                    super.cancel();
                    holder.destroy();
                }
                
                public void run() {
                    if (!player.isValid() || !player.hasMetadata("citizens.sitting") || !player.getMetadata("citizens.sitting").get(0).asBoolean()) {
                        this.cancel();
                        return;
                    }
                    if (!NMS.getPassengers(holder.getEntity()).contains(player)) {
                        NMS.mount(holder.getEntity(), (Entity)player);
                    }
                }
            }.runTaskTimer(CitizensAPI.getPlugin(), 0L, 1L);
        }
        else if (this == PlayerAnimation.STOP_SITTING) {
            if (player instanceof NPCHolder) {
                ((NPCHolder)player).getNPC().getOrAddTrait(SitTrait.class).setSitting(null);
                return;
            }
            player.setMetadata("citizens.sitting", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)false));
            NMS.mount((Entity)player, null);
        }
        else {
            if (this == PlayerAnimation.SLEEP) {
                if (player instanceof NPCHolder) {
                    ((NPCHolder)player).getNPC().getOrAddTrait(SleepTrait.class).setSleeping(player.getLocation());
                }
                else {
                    NMS.sleep(player, true);
                }
                return;
            }
            if (this == PlayerAnimation.STOP_SLEEPING) {
                if (player instanceof NPCHolder) {
                    ((NPCHolder)player).getNPC().getOrAddTrait(SleepTrait.class).setSleeping(null);
                }
                else {
                    NMS.sleep(player, false);
                }
                return;
            }
            if (this != PlayerAnimation.STOP_USE_ITEM && this != PlayerAnimation.START_USE_MAINHAND_ITEM && this != PlayerAnimation.START_USE_OFFHAND_ITEM) {
                NMS.playAnimation(this, player, radius);
                return;
            }
            NMS.playAnimation(this, player, radius);
            if (player.hasMetadata("citizens-using-item-id")) {
                Bukkit.getScheduler().cancelTask(player.getMetadata("citizens-using-item-id").get(0).asInt());
                player.removeMetadata("citizens-using-item-id", CitizensAPI.getPlugin());
            }
            if (this == PlayerAnimation.STOP_USE_ITEM) {
                return;
            }
            if (player.hasMetadata("citizens-using-item-remaining-ticks")) {
                final int remainingTicks = player.getMetadata("citizens-using-item-remaining-ticks").get(0).asInt();
                new BukkitRunnable() {
                    public void run() {
                        if (!NMS.isValid((Entity)player)) {
                            this.cancel();
                            return;
                        }
                        NMS.playAnimation(PlayerAnimation.STOP_USE_ITEM, player, radius);
                        NMS.playAnimation(PlayerAnimation.this, player, radius);
                        if (!player.hasMetadata("citizens-using-item-id")) {
                            player.setMetadata("citizens-using-item-id", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)this.getTaskId()));
                        }
                    }
                }.runTaskTimer(CitizensAPI.getPlugin(), (long)Math.max(0, remainingTicks + 1), (long)Math.max(1, remainingTicks + 1));
            }
        }
    }
}
