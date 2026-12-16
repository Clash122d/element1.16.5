// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.protect;

import com.earth2me.essentials.utils.EnumUtil;
import org.bukkit.World;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.WitherSkull;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.event.Listener;

public class EssentialsProtectBlockListener implements Listener
{
    private static final Set<Material> WATER_TYPES;
    private static final Set<Material> LAVA_TYPES;
    private final IProtect prot;
    
    EssentialsProtectBlockListener(final IProtect parent) {
        this.prot = parent;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockIgnite(final BlockIgniteEvent event) {
        if (event.getBlock().getType() == Material.OBSIDIAN || event.getBlock().getRelative(BlockFace.DOWN).getType() == Material.OBSIDIAN) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_portal_creation));
            return;
        }
        if (event.getCause().equals((Object)BlockIgniteEvent.IgniteCause.SPREAD)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_fire_spread));
            return;
        }
        if (event.getCause().equals((Object)BlockIgniteEvent.IgniteCause.FLINT_AND_STEEL)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_flint_fire));
            return;
        }
        if (event.getCause().equals((Object)BlockIgniteEvent.IgniteCause.LAVA)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_lava_fire_spread));
            return;
        }
        if (event.getCause().equals((Object)BlockIgniteEvent.IgniteCause.LIGHTNING)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_lightning_fire_spread));
            return;
        }
        if (event.getCause().equals((Object)BlockIgniteEvent.IgniteCause.FIREBALL)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_fireball_fire));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Item) {
            if (event.getCause() == EntityDamageEvent.DamageCause.FIRE || event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK || event.getCause() == EntityDamageEvent.DamageCause.LAVA) {
                event.setCancelled(this.prot.getSettingBool(ProtectConfig.disable_lava_item_dmg));
            }
            if (event.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) {
                if (event.getDamager() instanceof TNTPrimed) {
                    event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_tnt_itemdmg));
                }
                if (event.getDamager() instanceof Creeper) {
                    event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_creeper_itemdmg));
                }
                if (event.getDamager() instanceof ExplosiveMinecart) {
                    event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_tntminecart_itemdmg));
                }
                if (event.getDamager() instanceof WitherSkull) {
                    event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_witherskull_itemdmg));
                }
                if (event.getDamager() instanceof Fireball) {
                    event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_fireball_itemdmg));
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockFromTo(final BlockFromToEvent event) {
        final Block block = event.getBlock();
        if (EssentialsProtectBlockListener.WATER_TYPES.contains(block.getType())) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_water_flow));
            return;
        }
        if (EssentialsProtectBlockListener.LAVA_TYPES.contains(block.getType())) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_lava_flow));
            return;
        }
        if (block.getType() == Material.AIR) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_water_bucket_flow));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockBurn(final BlockBurnEvent event) {
        if (this.prot.getSettingBool(ProtectConfig.prevent_fire_spread)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPortalLight(final PortalCreateEvent event) {
        if (event.getReason() == PortalCreateEvent.CreateReason.FIRE) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_portal_creation));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (!event.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK)) {
            return;
        }
        final Block block = event.getClickedBlock();
        if (block == null) {
            return;
        }
        final World.Environment environment = block.getWorld().getEnvironment();
        if (MaterialUtil.isBed(block.getType()) && !environment.equals((Object)World.Environment.NORMAL)) {
            event.setCancelled(this.prot.getSettingBool(ProtectConfig.prevent_bed_explosion));
        }
    }
    
    static {
        WATER_TYPES = EnumUtil.getAllMatching((Class)Material.class, new String[] { "WATER", "STATIONARY_WATER" });
        LAVA_TYPES = EnumUtil.getAllMatching((Class)Material.class, new String[] { "LAVA", "STATIONARY_LAVA" });
    }
}
