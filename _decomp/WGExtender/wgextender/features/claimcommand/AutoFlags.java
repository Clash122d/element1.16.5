// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.claimcommand;

import com.sk89q.worldguard.WorldGuard;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.minecraft.util.commands.CommandContext;
import java.util.Iterator;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Map;
import wgextender.Config;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.protection.managers.RegionManager;
import wgextender.utils.WGRegionUtils;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.World;
import java.util.Set;
import com.sk89q.worldguard.commands.region.RegionCommands;

public class AutoFlags
{
    protected static final RegionCommands regionCommands;
    protected static final Set<Character> flagCommandValueFlags;
    
    protected static boolean hasRegion(final World world, final String regionname) {
        return getRegion(world, regionname) != null;
    }
    
    protected static ProtectedRegion getRegion(final World world, final String regionname) {
        final RegionManager rm = WGRegionUtils.getRegionManager(world);
        if (rm == null) {
            return null;
        }
        return rm.getRegion(regionname);
    }
    
    protected static void setFlagsForRegion(final Actor actor, final World world, final Config config, final String regionname) {
        final ProtectedRegion rg = getRegion(world, regionname);
        if (rg != null) {
            for (final Map.Entry<Flag<?>, String> entry : config.claimAutoFlags.entrySet()) {
                try {
                    setFlag(actor, world, rg, entry.getKey(), entry.getValue());
                }
                catch (final CommandException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public static <T> void setFlag(final Actor actor, final World world, final ProtectedRegion region, final Flag<T> flag, final String value) throws CommandException {
        final CommandContext ccontext = new CommandContext(String.format("flag %s -w %s %s %s", region.getId(), world.getName(), flag.getName(), value), (Set)AutoFlags.flagCommandValueFlags);
        AutoFlags.regionCommands.flag(ccontext, actor);
    }
    
    protected static Set<Character> getFlagCommandValueFlags() {
        try {
            final Method method = RegionCommands.class.getMethod("flag", CommandContext.class, Actor.class);
            final Command annotation = method.getAnnotation(Command.class);
            final char[] flags = annotation.flags().toCharArray();
            final Set<Character> valueFlags = new HashSet<Character>();
            for (int i = 0; i < flags.length; ++i) {
                if (flags.length > i + 1 && flags[i + 1] == ':') {
                    valueFlags.add(flags[i]);
                    ++i;
                }
            }
            return valueFlags;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return Collections.emptySet();
        }
    }
    
    static {
        regionCommands = new RegionCommands(WorldGuard.getInstance());
        flagCommandValueFlags = getFlagCommandValueFlags();
    }
}
