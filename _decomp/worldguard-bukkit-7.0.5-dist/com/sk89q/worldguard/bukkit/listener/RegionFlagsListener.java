// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import com.sk89q.worldguard.protection.association.RegionAssociable;
import org.bukkit.Location;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldedit.world.World;
import org.bukkit.entity.EntityType;
import java.util.function.Predicate;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.bukkit.util.Materials;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class RegionFlagsListener extends AbstractListener
{
    public RegionFlagsListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        final World weWorld = BukkitAdapter.adapt(event.getWorld());
        if (!AbstractListener.isRegionSupportEnabled(weWorld)) {
            return;
        }
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Block block;
        if ((block = event.getCause().getFirstBlock()) != null && Materials.isPistonBlock(block.getType())) {
            event.filter(this.testState(query, Flags.PISTONS), false);
        }
        if (event.getCause().find(EntityType.SNOWMAN) != null) {
            event.filter(this.testState(query, Flags.SNOWMAN_TRAILS), false);
        }
        if (event.getCause().find(EntityType.ENDERMAN) != null) {
            event.filter(this.testState(query, Flags.ENDER_BUILD), false);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBreakBlock(final BreakBlockEvent event) {
        final World weWorld = BukkitAdapter.adapt(event.getWorld());
        if (!AbstractListener.isRegionSupportEnabled(weWorld)) {
            return;
        }
        final WorldConfiguration config = AbstractListener.getWorldConfig(weWorld);
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Block block;
        if ((block = event.getCause().getFirstBlock()) != null && Materials.isPistonBlock(block.getType())) {
            event.filter(this.testState(query, Flags.PISTONS), false);
        }
        if (event.getCause().find(EntityType.CREEPER) != null) {
            event.filter(this.testState(query, Flags.CREEPER_EXPLOSION), config.explosionFlagCancellation);
        }
        if (event.getCause().find(EntityType.ENDER_DRAGON) != null) {
            event.filter(this.testState(query, Flags.ENDERDRAGON_BLOCK_DAMAGE), config.explosionFlagCancellation);
        }
        if (event.getCause().find(EntityType.ENDER_CRYSTAL) != null) {
            event.filter(this.testState(query, Flags.OTHER_EXPLOSION), config.explosionFlagCancellation);
        }
        if (event.getCause().find(EntityType.ENDERMAN) != null) {
            event.filter(this.testState(query, Flags.ENDER_BUILD), false);
        }
        if (event.getCause().find(EntityType.RAVAGER) != null) {
            event.filter(this.testState(query, Flags.RAVAGER_RAVAGE), false);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        final org.bukkit.World world = entity.getWorld();
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(world))) {
            return;
        }
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        if (entity instanceof Player && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer((Player)entity);
            if (!query.testState(BukkitAdapter.adapt(entity.getLocation()), localPlayer, Flags.FALL_DAMAGE)) {
                event.setCancelled(true);
            }
        }
        else if (entity instanceof Player && event.getCause() == EntityDamageEvent.DamageCause.FLY_INTO_WALL) {
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer((Player)entity);
            if (!query.testState(BukkitAdapter.adapt(entity.getLocation()), localPlayer, Flags.FALL_DAMAGE)) {
                event.setCancelled(true);
            }
        }
    }
    
    private Predicate<Location> testState(final RegionQuery query, final StateFlag flag) {
        return location -> query.testState(BukkitAdapter.adapt(location), (RegionAssociable)null, flag);
    }
}
