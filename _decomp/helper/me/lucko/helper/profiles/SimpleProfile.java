// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.profiles;

import java.util.Optional;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.UUID;

final class SimpleProfile implements Profile
{
    @Nonnull
    private final UUID uniqueId;
    @Nullable
    private final String name;
    private final long timestamp;
    
    SimpleProfile(@Nonnull final UUID uniqueId, @Nullable final String name) {
        this.uniqueId = Objects.requireNonNull(uniqueId, "uniqueId");
        this.name = name;
        this.timestamp = System.currentTimeMillis();
    }
    
    @Nonnull
    @Override
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    @Nonnull
    @Override
    public Optional<String> getName() {
        return Optional.ofNullable(this.name);
    }
    
    @Override
    public long getTimestamp() {
        return this.timestamp;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Profile)) {
            return false;
        }
        final Profile other = (Profile)o;
        return this.getUniqueId().equals(other.getUniqueId()) && this.getName().equals(other.getName());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uniqueId, this.name);
    }
    
    @Override
    public String toString() {
        return "Profile(uniqueId=" + this.uniqueId + ", name=" + this.name + ")";
    }
}
