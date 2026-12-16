// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.HashMap;
import java.util.Map;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.Location;

public class LocationFlag extends Flag<Location>
{
    public LocationFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public LocationFlag(final String name) {
        super(name);
    }
    
    @Override
    public Location parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        final Player player = (Player)context.getPlayerSender();
        Location loc = null;
        if ("here".equalsIgnoreCase(input)) {
            final Location playerLoc = player.getLocation();
            loc = new LazyLocation(((World)playerLoc.getExtent()).getName(), playerLoc.toVector(), playerLoc.getYaw(), playerLoc.getPitch());
        }
        else {
            final String[] split = input.split(",");
            if (split.length >= 3) {
                try {
                    final World world = player.getWorld();
                    final double x = Double.parseDouble(split[0]);
                    final double y = Double.parseDouble(split[1]);
                    final double z = Double.parseDouble(split[2]);
                    final float yaw = (split.length < 4) ? 0.0f : Float.parseFloat(split[3]);
                    final float pitch = (split.length < 5) ? 0.0f : Float.parseFloat(split[4]);
                    loc = new LazyLocation(world.getName(), Vector3.at(x, y, z), yaw, pitch);
                }
                catch (final NumberFormatException ex) {}
            }
        }
        if (loc != null) {
            final Object obj = context.get("region");
            if (obj instanceof ProtectedRegion) {
                final ProtectedRegion rg = (ProtectedRegion)obj;
                if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(player.getWorld()).boundedLocationFlags) {
                    if (!rg.contains(loc.toVector().toBlockPoint())) {
                        if (!new RegionPermissionModel((Actor)player).mayOverrideLocationFlagBounds(rg)) {
                            throw new InvalidFlagFormat("You can't set that flag outside of the region boundaries.");
                        }
                        player.printDebug("WARNING: Flag location is outside of region.");
                    }
                    loc.setPosition(loc.toVector().clampY(0, player.getWorld().getMaxY()));
                    return loc;
                }
            }
            return loc;
        }
        throw new InvalidFlagFormat("Expected 'here' or x,y,z.");
    }
    
    @Override
    public Location unmarshal(final Object o) {
        if (!(o instanceof Map)) {
            return null;
        }
        final Map<?, ?> map = (Map<?, ?>)o;
        final Object rawWorld = map.get("world");
        if (rawWorld == null) {
            return null;
        }
        final Object rawX = map.get("x");
        if (rawX == null) {
            return null;
        }
        final Object rawY = map.get("y");
        if (rawY == null) {
            return null;
        }
        final Object rawZ = map.get("z");
        if (rawZ == null) {
            return null;
        }
        final Object rawYaw = map.get("yaw");
        if (rawYaw == null) {
            return null;
        }
        final Object rawPitch = map.get("pitch");
        if (rawPitch == null) {
            return null;
        }
        final Vector3 position = Vector3.at(this.toNumber(rawX), this.toNumber(rawY), this.toNumber(rawZ));
        final float yaw = (float)this.toNumber(rawYaw);
        final float pitch = (float)this.toNumber(rawPitch);
        return new LazyLocation(String.valueOf(rawWorld), position, yaw, pitch);
    }
    
    @Override
    public Object marshal(final Location o) {
        final Vector3 position = o.toVector();
        final Map<String, Object> vec = new HashMap<String, Object>();
        if (o instanceof LazyLocation) {
            vec.put("world", ((LazyLocation)o).getWorldName());
        }
        else {
            try {
                if (o.getExtent() instanceof World) {
                    vec.put("world", ((World)o.getExtent()).getName());
                }
            }
            catch (final NullPointerException e) {
                return null;
            }
        }
        vec.put("x", position.getX());
        vec.put("y", position.getY());
        vec.put("z", position.getZ());
        vec.put("yaw", o.getYaw());
        vec.put("pitch", o.getPitch());
        return vec;
    }
    
    private double toNumber(final Object o) {
        if (o instanceof Number) {
            return ((Number)o).doubleValue();
        }
        return 0.0;
    }
}
