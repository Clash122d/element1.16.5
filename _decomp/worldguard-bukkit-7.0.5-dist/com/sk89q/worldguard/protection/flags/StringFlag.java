// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldguard.commands.CommandUtils;
import javax.annotation.Nullable;

public class StringFlag extends Flag<String>
{
    private final String defaultValue;
    
    public StringFlag(final String name) {
        super(name);
        this.defaultValue = null;
    }
    
    public StringFlag(final String name, final String defaultValue) {
        super(name);
        this.defaultValue = defaultValue;
    }
    
    public StringFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
        this.defaultValue = null;
    }
    
    public StringFlag(final String name, final RegionGroup defaultGroup, final String defaultValue) {
        super(name, defaultGroup);
        this.defaultValue = defaultValue;
    }
    
    @Nullable
    @Override
    public String getDefault() {
        return this.defaultValue;
    }
    
    @Override
    public String parseInput(final FlagContext context) throws InvalidFlagFormat {
        String lines = context.getUserInput().replaceAll("(?<!\\\\)\\\\n", "\n").replaceAll("\\\\\\\\n", "\\\\n");
        lines = CommandUtils.replaceColorMacros(lines);
        return lines;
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
