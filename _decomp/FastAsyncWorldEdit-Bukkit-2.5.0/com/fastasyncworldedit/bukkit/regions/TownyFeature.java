// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.Chunk;
import com.palmergames.bukkit.towny.object.WorldCoord;
import com.palmergames.bukkit.towny.object.PlayerCache;
import org.bukkit.Location;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.palmergames.bukkit.towny.Towny;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.regions.FaweMask;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import java.util.Iterator;
import com.palmergames.bukkit.towny.object.Town;
import com.palmergames.bukkit.towny.object.Resident;
import com.palmergames.bukkit.towny.exceptions.NotRegisteredException;
import com.palmergames.bukkit.towny.TownyUniverse;
import com.palmergames.bukkit.towny.object.TownBlock;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class TownyFeature extends BukkitMaskManager implements Listener
{
    private static final Logger LOGGER;
    private final Plugin towny;
    
    public TownyFeature(final Plugin townyPlugin) {
        super(townyPlugin.getName());
        this.towny = townyPlugin;
        TownyFeature.LOGGER.info("Plugin 'Towny' found. Using it now.");
    }
    
    public boolean isAllowed(final Player player, final TownBlock block) {
        if (block == null) {
            return false;
        }
        try {
            final Resident resident = TownyUniverse.getInstance().getResident(player.getName());
            try {
                if (block.getResident().equals(resident)) {
                    return true;
                }
            }
            catch (final NotRegisteredException ex) {}
            final Town town = block.getTown();
            if (town.isMayor(resident)) {
                return true;
            }
            if (!town.hasResident(resident)) {
                return false;
            }
            if (player.hasPermission("fawe.towny.*")) {
                return true;
            }
            for (String rank : resident.getTownRanks()) {
                if (player.hasPermission("fawe.towny." + rank)) {
                    return true;
                }
            }
        }
        catch (final NotRegisteredException ex2) {}
        return false;
    }
    
    public FaweMask getMask(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type, final boolean isWhitelist) {
        final Player player = BukkitAdapter.adapt(wePlayer);
        final Location location = player.getLocation();
        try {
            final PlayerCache cache = ((Towny)this.towny).getCache(player);
            final WorldCoord mycoord = cache.getLastTownBlock();
            if (mycoord == null) {
                return null;
            }
            final TownBlock myplot = mycoord.getTownBlock();
            if (myplot == null) {
                return null;
            }
            final boolean isMember = this.isAllowed(player, myplot);
            if (isMember) {
                final Chunk chunk = location.getChunk();
                final BlockVector3 pos1 = BlockVector3.at(chunk.getX() * 16, 0, chunk.getZ() * 16);
                final BlockVector3 pos2 = BlockVector3.at(chunk.getX() * 16 + 15, 156, chunk.getZ() * 16 + 15);
                return new FaweMask(new CuboidRegion(pos1, pos2)) {
                    @Override
                    public boolean isValid(final com.sk89q.worldedit.entity.Player player, final MaskType type) {
                        return TownyFeature.this.isAllowed(BukkitAdapter.adapt(player), myplot);
                    }
                };
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
