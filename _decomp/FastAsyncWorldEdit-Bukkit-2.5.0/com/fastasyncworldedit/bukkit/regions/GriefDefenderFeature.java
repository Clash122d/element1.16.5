// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.griefdefender.api.GriefDefender;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.regions.FaweMask;
import com.griefdefender.api.claim.TrustTypes;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.griefdefender.api.claim.Claim;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class GriefDefenderFeature extends BukkitMaskManager implements Listener
{
    private static final Logger LOGGER;
    
    public GriefDefenderFeature(final Plugin GriefDefenderPlugin) {
        super(GriefDefenderPlugin.getName());
        GriefDefenderFeature.LOGGER.info("Plugin 'GriefDefender' found. Using it now.");
    }
    
    public boolean isAllowed(final Player player, final Claim claim, final MaskType type) {
        return type == MaskType.MEMBER && claim.isUserTrusted(player.getUniqueId(), TrustTypes.BUILDER);
    }
    
    public FaweMask getMask(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type, final boolean isWhitelist) {
        final Player player = BukkitAdapter.adapt(wePlayer);
        final Claim claim = GriefDefender.getCore().getClaimAt((Object)player.getLocation());
        if (claim != null && !claim.isWilderness() && this.isAllowed(player, claim, type)) {
            final BlockVector3 pos1 = BlockVector3.at(claim.getLesserBoundaryCorner().getX(), claim.getLesserBoundaryCorner().getY(), claim.getLesserBoundaryCorner().getZ());
            final BlockVector3 pos2 = BlockVector3.at(claim.getGreaterBoundaryCorner().getX(), claim.getGreaterBoundaryCorner().getY(), claim.getGreaterBoundaryCorner().getZ());
            return new FaweMask(new CuboidRegion(pos1, pos2)) {
                @Override
                public boolean isValid(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type) {
                    return GriefDefenderFeature.this.isAllowed(player, claim, type);
                }
            };
        }
        return null;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
