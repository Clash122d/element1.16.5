// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.Location;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.association.DelayedRegionOverlapAssociation;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.protection.association.Associables;
import com.sk89q.worldguard.domains.Association;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.bukkit.cause.Cause;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.plugin.Plugin;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

class AbstractListener implements Listener
{
    private final WorldGuardPlugin plugin;
    
    public AbstractListener(final WorldGuardPlugin plugin) {
        Preconditions.checkNotNull((Object)plugin);
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    protected WorldGuardPlugin getPlugin() {
        return this.plugin;
    }
    
    protected static ConfigurationManager getConfig() {
        return WorldGuard.getInstance().getPlatform().getGlobalStateManager();
    }
    
    protected static WorldConfiguration getWorldConfig(final World world) {
        return getConfig().get(world);
    }
    
    protected static WorldConfiguration getWorldConfig(final LocalPlayer player) {
        return getWorldConfig((World)player.getExtent());
    }
    
    protected static boolean isRegionSupportEnabled(final World world) {
        return getWorldConfig(world).useRegions;
    }
    
    protected RegionAssociable createRegionAssociable(final Cause cause) {
        final Object rootCause = cause.getRootCause();
        if (!cause.isKnown()) {
            return Associables.constant(Association.NON_MEMBER);
        }
        if (rootCause instanceof Player) {
            return this.getPlugin().wrapPlayer((Player)rootCause);
        }
        if (rootCause instanceof OfflinePlayer) {
            return this.getPlugin().wrapOfflinePlayer((OfflinePlayer)rootCause);
        }
        if (rootCause instanceof Entity) {
            final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
            final Entity entity = (Entity)rootCause;
            final BukkitWorldConfiguration config = (BukkitWorldConfiguration)getWorldConfig(BukkitAdapter.adapt(entity.getWorld()));
            Location loc;
            if (PaperLib.isPaper() && config.usePaperEntityOrigin) {
                loc = entity.getOrigin();
                if (loc == null) {
                    loc = entity.getLocation();
                }
            }
            else {
                loc = entity.getLocation();
            }
            return new DelayedRegionOverlapAssociation(query, BukkitAdapter.adapt(loc), config.useMaxPriorityAssociation);
        }
        if (rootCause instanceof Block) {
            final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
            final Location loc2 = ((Block)rootCause).getLocation();
            return new DelayedRegionOverlapAssociation(query, BukkitAdapter.adapt(loc2), getWorldConfig(BukkitAdapter.adapt(loc2.getWorld())).useMaxPriorityAssociation);
        }
        return Associables.constant(Association.NON_MEMBER);
    }
}
