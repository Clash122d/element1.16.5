// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

public class DoubleFlag extends NumberFlag<Double>
{
    public DoubleFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public DoubleFlag(final String name) {
        super(name);
    }
    
    @Override
    public Double parseInput(final FlagContext context) throws InvalidFlagFormat {
        return context.getUserInputAsDouble();
    }
    
    @Override
    public Double unmarshal(final Object o) {
        if (o instanceof Double) {
            return (Double)o;
        }
        if (o instanceof Number) {
            return ((Number)o).doubleValue();
        }
        return null;
    }
    
    @Override
    public Object marshal(final Double o) {
        return o;
    }
}
