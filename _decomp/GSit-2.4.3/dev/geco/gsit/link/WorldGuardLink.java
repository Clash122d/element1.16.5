// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.link;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import java.util.logging.Level;
import dev.geco.gsit.GSitMain;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.sk89q.worldguard.session.handler.Handler;
import dev.geco.gsit.link.worldguard.RegionFlagHandler;
import java.util.Iterator;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Map;
import com.sk89q.worldguard.WorldGuard;
import java.util.HashMap;
import com.sk89q.worldguard.protection.flags.StateFlag;

public class WorldGuardLink
{
    public static final StateFlag SIT_FLAG;
    public static final StateFlag PLAYERSIT_FLAG;
    public static final StateFlag POSE_FLAG;
    public static final StateFlag CRAWL_FLAG;
    
    public void registerFlags() {
        final HashMap<String, StateFlag> flags = new HashMap<String, StateFlag>();
        flags.put(WorldGuardLink.SIT_FLAG.getName(), WorldGuardLink.SIT_FLAG);
        flags.put(WorldGuardLink.PLAYERSIT_FLAG.getName(), WorldGuardLink.PLAYERSIT_FLAG);
        flags.put(WorldGuardLink.POSE_FLAG.getName(), WorldGuardLink.POSE_FLAG);
        flags.put(WorldGuardLink.CRAWL_FLAG.getName(), WorldGuardLink.CRAWL_FLAG);
        final FlagRegistry flagRegistry = WorldGuard.getInstance().getFlagRegistry();
        for (final Map.Entry<String, StateFlag> flag : flags.entrySet()) {
            try {
                flagRegistry.register((Flag)flag.getValue());
            }
            catch (final Throwable t) {}
        }
    }
    
    public void registerFlagHandlers() {
        WorldGuard.getInstance().getPlatform().getSessionManager().registerHandler((Handler.Factory)RegionFlagHandler.FACTORY, (Handler.Factory)null);
    }
    
    public void unregisterFlagHandlers() {
        WorldGuard.getInstance().getPlatform().getSessionManager().unregisterHandler((Handler.Factory)RegionFlagHandler.FACTORY);
    }
    
    public boolean canUseInLocation(final Location location, final Player player, final String flag) {
        try {
            final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            if (container.get(BukkitAdapter.adapt(location.getWorld())) == null) {
                return true;
            }
            final RegionQuery regionQuery = container.createQuery();
            final com.sk89q.worldedit.util.Location regionLocation = BukkitAdapter.adapt(location);
            final FlagRegistry flagRegistry = WorldGuard.getInstance().getFlagRegistry();
            final Flag value = flagRegistry.get(flag);
            if (value instanceof final StateFlag stateFlag) {
                final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
                return regionQuery.testState(regionLocation, localPlayer, new StateFlag[] { stateFlag });
            }
            return true;
        }
        catch (final Throwable e) {
            GSitMain.getInstance().getLogger().log(Level.SEVERE, "Could not check WorldGuard location!", e);
            return true;
        }
    }
    
    static {
        SIT_FLAG = new StateFlag("sit", true);
        PLAYERSIT_FLAG = new StateFlag("playersit", true);
        POSE_FLAG = new StateFlag("pose", true);
        CRAWL_FLAG = new StateFlag("crawl", true);
    }
}
