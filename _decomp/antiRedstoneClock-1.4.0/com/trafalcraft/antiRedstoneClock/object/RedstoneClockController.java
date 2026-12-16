// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.object;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import com.trafalcraft.antiRedstoneClock.exception.DuplicateRedstoneClockObjectException;
import com.trafalcraft.antiRedstoneClock.util.Msg;
import org.bukkit.Location;
import java.util.concurrent.ConcurrentMap;

public class RedstoneClockController
{
    private static final ConcurrentMap<Location, RedstoneClock> activeMap;
    
    private RedstoneClockController() {
    }
    
    public static void addRedstone(final Location location) throws DuplicateRedstoneClockObjectException {
        if (contains(location)) {
            throw new DuplicateRedstoneClockObjectException(Msg.ERROR + Msg.DUPLICATE_OBJECT.toString() + " " + location);
        }
        RedstoneClockController.activeMap.put(location, new RedstoneClock(location));
    }
    
    public static boolean contains(final Location location) {
        return RedstoneClockController.activeMap.containsKey(location);
    }
    
    public static void removeRedstoneByLocation(final Location location) {
        RedstoneClockController.activeMap.remove(location);
    }
    
    public static void removeRedstoneByObject(final RedstoneClock rc) {
        if (RedstoneClockController.activeMap.containsValue(rc)) {
            RedstoneClockController.activeMap.remove(rc.getLocation());
        }
    }
    
    public static RedstoneClock getRedstoneClock(final Location location) {
        return RedstoneClockController.activeMap.get(location);
    }
    
    public static Map<Location, RedstoneClock> getHashMap() {
        return RedstoneClockController.activeMap;
    }
    
    public static Collection<RedstoneClock> getAll() {
        return RedstoneClockController.activeMap.values();
    }
    
    public static Collection<Location> getAllLoc() {
        return (Collection<Location>)RedstoneClockController.activeMap.keySet();
    }
    
    static {
        activeMap = Maps.newConcurrentMap();
    }
}
