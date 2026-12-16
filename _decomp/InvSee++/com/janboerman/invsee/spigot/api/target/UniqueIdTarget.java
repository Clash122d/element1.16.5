// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.target;

import java.util.Objects;
import java.util.UUID;

public class UniqueIdTarget implements Target
{
    private final UUID uniqueId;
    
    @Deprecated
    public UniqueIdTarget(final UUID uniqueId) {
        this.uniqueId = Objects.requireNonNull(uniqueId);
    }
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    @Override
    public String toString() {
        return this.getUniqueId().toString();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.uniqueId);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UniqueIdTarget)) {
            return false;
        }
        final UniqueIdTarget that = (UniqueIdTarget)obj;
        return Objects.equals(this.getUniqueId(), that.getUniqueId());
    }
}
