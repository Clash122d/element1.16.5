// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

public class CommandStringFlag extends Flag<String>
{
    public CommandStringFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public CommandStringFlag(final String name) {
        super(name);
    }
    
    @Override
    public String parseInput(final FlagContext context) throws InvalidFlagFormat {
        String input = context.getUserInput();
        input = input.trim();
        if (!input.startsWith("/")) {
            input = "/" + input;
        }
        return input.toLowerCase();
    }
    
    @Override
    public String unmarshal(final Object o) {
        if (o instanceof String) {
            return (String)o;
        }
        return null;
    }
    
    @Override
    public Object marshal(final String o) {
        return o;
    }
}
