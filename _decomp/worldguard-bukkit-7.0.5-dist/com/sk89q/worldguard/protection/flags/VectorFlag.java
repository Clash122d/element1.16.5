// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.HashMap;
import java.util.Map;
import com.sk89q.worldedit.math.Vector3;

public class VectorFlag extends Flag<Vector3>
{
    public VectorFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public VectorFlag(final String name) {
        super(name);
    }
    
    @Override
    public Vector3 parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if ("here".equalsIgnoreCase(input)) {
            return context.getPlayerSender().getLocation().toVector();
        }
        final String[] split = input.split(",");
        if (split.length == 3) {
            try {
                return Vector3.at(Double.parseDouble(split[0]), Double.parseDouble(split[1]), Double.parseDouble(split[2]));
            }
            catch (final NumberFormatException ex) {}
        }
        throw new InvalidFlagFormat("Expected 'here' or x,y,z.");
    }
    
    @Override
    public Vector3 unmarshal(final Object o) {
        if (!(o instanceof Map)) {
            return null;
        }
        final Map<?, ?> map = (Map<?, ?>)o;
        final Object rawX = map.get("x");
        final Object rawY = map.get("y");
        final Object rawZ = map.get("z");
        if (rawX == null || rawY == null || rawZ == null) {
            return null;
        }
        return Vector3.at(this.toNumber(rawX), this.toNumber(rawY), this.toNumber(rawZ));
    }
    
    @Override
    public Object marshal(final Vector3 o) {
        final Map<String, Object> vec = new HashMap<String, Object>();
        vec.put("x", o.getX());
        vec.put("y", o.getY());
        vec.put("z", o.getZ());
        return vec;
    }
    
    private double toNumber(final Object o) {
        if (o instanceof Integer) {
            return (int)o;
        }
        if (o instanceof Long) {
            return (double)(long)o;
        }
        if (o instanceof Float) {
            return (float)o;
        }
        if (o instanceof Double) {
            return (double)o;
        }
        return 0.0;
    }
}
