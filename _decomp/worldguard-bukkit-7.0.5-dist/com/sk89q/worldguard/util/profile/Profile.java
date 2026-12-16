// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile;

import com.google.common.base.Preconditions;
import java.util.UUID;

public final class Profile
{
    private final UUID uniqueId;
    private final String name;
    
    public Profile(final UUID uniqueId, final String name) {
        Preconditions.checkNotNull((Object)uniqueId);
        Preconditions.checkNotNull((Object)name);
        this.uniqueId = uniqueId;
        this.name = name;
    }
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public Profile setUniqueId(final UUID uniqueId) {
        return new Profile(uniqueId, this.name);
    }
    
    public String getName() {
        return this.name;
    }
    
    public Profile setName(final String name) {
        return new Profile(this.uniqueId, name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Profile profile = (Profile)o;
        return this.uniqueId.equals(profile.uniqueId);
    }
    
    @Override
    public int hashCode() {
        return this.uniqueId.hashCode();
    }
    
    @Override
    public String toString() {
        return "Profile{uniqueId=" + this.uniqueId + ", name='" + this.name + '\'' + '}';
    }
}
