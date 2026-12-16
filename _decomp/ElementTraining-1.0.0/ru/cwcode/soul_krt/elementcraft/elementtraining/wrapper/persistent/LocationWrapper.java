// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import org.bukkit.Location;

record LocationWrapper(double x, double y, double z, float yaw, float pitch) {
    public LocationWrapper(final Location location) {
        this(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    public Location toModifiedLocation(final ArenaSession arenaSession) {
        final Location location = new Location(arenaSession.worldSession().getWorld(), this.x(), this.y(), this.z(), this.yaw(), this.pitch());
        return arenaSession.modifyLocation(location);
    }
}
