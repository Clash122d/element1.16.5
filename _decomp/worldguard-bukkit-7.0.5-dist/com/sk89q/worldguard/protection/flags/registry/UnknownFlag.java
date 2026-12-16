// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags.registry;

import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.InvalidFlagFormat;
import com.sk89q.worldguard.protection.flags.FlagContext;
import com.sk89q.worldguard.protection.flags.Flag;

public class UnknownFlag extends Flag<Object>
{
    public UnknownFlag(final String name) {
        super(name);
    }
    
    @Override
    public Object parseInput(final FlagContext context) throws InvalidFlagFormat {
        throw new InvalidFlagFormat("The plugin that registered this flag is not currently installed");
    }
    
    @Override
    public Object unmarshal(@Nullable final Object o) {
        return o;
    }
    
    @Override
    public Object marshal(final Object o) {
        return o;
    }
}
