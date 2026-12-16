// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

public class BooleanFlag extends Flag<Boolean>
{
    public BooleanFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public BooleanFlag(final String name) {
        super(name);
    }
    
    @Override
    public Boolean parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if (input.equalsIgnoreCase("true") || input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("on") || input.equalsIgnoreCase("1")) {
            return true;
        }
        if (input.equalsIgnoreCase("false") || input.equalsIgnoreCase("no") || input.equalsIgnoreCase("off") || input.equalsIgnoreCase("0")) {
            return false;
        }
        throw new InvalidFlagFormat("Not a yes/no value: " + input);
    }
    
    @Override
    public Boolean unmarshal(final Object o) {
        if (o instanceof Boolean) {
            return (Boolean)o;
        }
        return null;
    }
    
    @Override
    public Object marshal(final Boolean o) {
        return o;
    }
}
