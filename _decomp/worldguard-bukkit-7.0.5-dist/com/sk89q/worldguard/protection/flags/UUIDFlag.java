// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import javax.annotation.Nullable;
import java.util.UUID;

public class UUIDFlag extends Flag<UUID>
{
    public UUIDFlag(final String name, @Nullable final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public UUIDFlag(final String name) {
        super(name);
    }
    
    @Override
    public UUID parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if ("self".equalsIgnoreCase(input)) {
            return context.getSender().getUniqueId();
        }
        try {
            return UUID.fromString(input);
        }
        catch (final IllegalArgumentException e) {
            throw new InvalidFlagFormat("Not a valid uuid: " + input);
        }
    }
    
    @Override
    public UUID unmarshal(@Nullable final Object o) {
        if (!(o instanceof String)) {
            return null;
        }
        try {
            return UUID.fromString((String)o);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    @Override
    public Object marshal(final UUID o) {
        return o.toString();
    }
}
