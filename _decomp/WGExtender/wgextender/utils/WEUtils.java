// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;

public class WEUtils
{
    public static WorldEditPlugin getWorldEditPlugin() {
        return (WorldEditPlugin)JavaPlugin.getPlugin((Class)WorldEditPlugin.class);
    }
    
    public static Region getSelection(final Player player) throws IncompleteRegionException {
        return getWorldEditPlugin().getSession(player).getSelection(BukkitAdapter.adapt(player.getWorld()));
    }
    
    public static boolean expandVert(final Player player) {
        final LocalSession session = getWorldEditPlugin().getSession(player);
        final World weworld = BukkitAdapter.adapt(player.getWorld());
        try {
            final Region region = session.getSelection(weworld);
            region.expand(new BlockVector3[] { BlockVector3.at(0, weworld.getMaxY() + 1, 0), BlockVector3.at(0, -(weworld.getMaxY() + 1), 0) });
            session.getRegionSelector(weworld).learnChanges();
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
}
