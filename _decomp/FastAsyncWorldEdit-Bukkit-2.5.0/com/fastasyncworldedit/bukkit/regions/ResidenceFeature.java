// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.bekvon.bukkit.residence.protection.CuboidArea;
import org.bukkit.Location;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.bekvon.bukkit.residence.Residence;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.regions.FaweMask;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.bekvon.bukkit.residence.protection.ClaimedResidence;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import com.fastasyncworldedit.bukkit.FaweBukkit;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class ResidenceFeature extends BukkitMaskManager implements Listener
{
    private static final Logger LOGGER;
    private final FaweBukkit plugin;
    private final Plugin residence;
    
    public ResidenceFeature(final Plugin residencePlugin, final FaweBukkit p3) {
        super(residencePlugin.getName());
        this.residence = residencePlugin;
        this.plugin = p3;
        ResidenceFeature.LOGGER.info("Plugin 'Residence' found. Using it now.");
    }
    
    public boolean isAllowed(final Player player, final ClaimedResidence residence, final MaskType type) {
        return residence != null && (residence.getOwner().equals(player.getName()) || residence.getOwner().equals(player.getUniqueId().toString()) || (type == MaskType.MEMBER && TaskManager.taskManager().sync(() -> residence.getPermissions().playerHas(player, "build", false))));
    }
    
    public FaweMask getMask(final com.sk89q.worldedit.entity.Player wePlayer, final MaskType type, final boolean isWhitelist) {
        final Player player = BukkitAdapter.adapt(wePlayer);
        final Location location = player.getLocation();
        ClaimedResidence residence = Residence.getInstance().getResidenceManager().getByLoc(location);
        if (residence != null) {
            boolean isAllowed;
            while (!(isAllowed = this.isAllowed(player, residence, type)) && residence != null) {
                residence = residence.getSubzoneByLoc(location);
            }
            if (isAllowed) {
                final CuboidArea area = residence.getAreaArray()[0];
                final Location pos1 = area.getLowLoc();
                final Location pos2 = area.getHighLoc();
                final ClaimedResidence finalResidence = residence;
                return new FaweMask(new CuboidRegion(BukkitAdapter.asBlockVector(pos1), BukkitAdapter.asBlockVector(pos2))) {
                    @Override
                    public boolean isValid(final com.sk89q.worldedit.entity.Player player, final MaskType type) {
                        return ResidenceFeature.this.isAllowed(BukkitAdapter.adapt(player), finalResidence, type);
                    }
                };
            }
        }
        return null;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
