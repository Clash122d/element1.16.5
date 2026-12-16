// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.target;

import java.util.Objects;
import java.util.UUID;

public class GameProfileTarget extends UniqueIdTarget
{
    private final String userName;
    
    @Deprecated
    public GameProfileTarget(final UUID uniqueId, final String username) {
        super(uniqueId);
        this.userName = Objects.requireNonNull(username);
    }
    
    @Override
    public String toString() {
        return this.userName;
    }
}
