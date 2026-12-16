// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

public class IntegerFlag extends NumberFlag<Integer>
{
    public IntegerFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public IntegerFlag(final String name) {
        super(name);
    }
    
    @Override
    public Integer parseInput(final FlagContext context) throws InvalidFlagFormat {
        return context.getUserInputAsInt();
    }
    
    @Override
    public Integer unmarshal(final Object o) {
        if (o instanceof Integer) {
            return (Integer)o;
        }
        if (o instanceof Number) {
            return ((Number)o).intValue();
        }
        return null;
    }
    
    @Override
    public Object marshal(final Integer o) {
        return o;
    }
}
