// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class WorldGuardManager
{
    public static boolean canBuild(final Player player, final Block b) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(b.getLocation()), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    public static boolean canFire(final Player player, final Block block) {
        return canBuild(player, block);
    }
}
