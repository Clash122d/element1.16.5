// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.hook;

import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.Location;

public final class WorldGuardHook implements Hook
{
    @Override
    public boolean isPvpEnabledAt(final Location loc) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(loc.getWorld()));
        if (regionManager == null) {
            throw new NullPointerException();
        }
        final StateFlag.State s = (StateFlag.State)regionManager.getApplicableRegions(BlockVector3.at(loc.getBlockX(), loc.getBlockY(), loc.getBlockZ())).queryValue((RegionAssociable)null, (Flag)Flags.PVP);
        return s != StateFlag.State.DENY;
    }
}
