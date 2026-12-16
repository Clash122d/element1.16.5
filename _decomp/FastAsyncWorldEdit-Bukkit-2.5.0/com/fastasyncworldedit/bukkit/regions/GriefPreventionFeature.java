// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import me.ryanhamshire.GriefPrevention.GriefPrevention;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.regions.FaweMask;
import org.bukkit.Material;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import me.ryanhamshire.GriefPrevention.Claim;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class GriefPreventionFeature extends BukkitMaskManager implements Listener
{
    private static final Logger LOGGER;
    
    public GriefPreventionFeature(final Plugin griefpreventionPlugin) {
        super(griefpreventionPlugin.getName());
        GriefPreventionFeature.LOGGER.info("Plugin 'GriefPrevention' found. Using it now.");
    }
    
    public boolean isAllowed(final Player player, final Claim claim, final MaskType type) {
        return claim != null && (claim.getOwnerName().equalsIgnoreCase(player.getName()) || claim.getOwnerName().equals(player.getUniqueId()) || TaskManager.taskManager().sync(() -> type == MaskType.MEMBER && claim.allowBuild(player, Material.AIR) == null));
    }
    
    public FaweMask getMask(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type, final boolean isWhitelist) {
        final Player player = BukkitAdapter.adapt(wePlayer);
        final Claim claim = GriefPrevention.instance.dataStore.getClaimAt(player.getLocation(), true, (Claim)null);
        if (claim != null && this.isAllowed(player, claim, type)) {
            claim.getGreaterBoundaryCorner().getBlockX();
            final BlockVector3 pos1 = BlockVector3.at(claim.getLesserBoundaryCorner().getBlockX(), wePlayer.getWorld().getMinY(), claim.getLesserBoundaryCorner().getBlockZ());
            final BlockVector3 pos2 = BlockVector3.at(claim.getGreaterBoundaryCorner().getBlockX(), wePlayer.getWorld().getMaxY(), claim.getGreaterBoundaryCorner().getBlockZ());
            return new FaweMask(new CuboidRegion(pos1, pos2)) {
                @Override
                public boolean isValid(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type) {
                    return GriefPreventionFeature.this.isAllowed(player, claim, type);
                }
            };
        }
        return null;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
