// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.expiry;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.Duration;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;

public final class JCacheExpiryPolicy implements ExpiryPolicy, Serializable
{
    private static final long serialVersionUID = 1L;
    private final Duration creation;
    private final Duration update;
    private final Duration access;
    
    public JCacheExpiryPolicy(final Duration creation, final Duration update, final Duration access) {
        this.creation = Objects.requireNonNull(creation);
        this.update = update;
        this.access = access;
    }
    
    @Override
    public Duration getExpiryForCreation() {
        return this.creation;
    }
    
    @Override
    public Duration getExpiryForUpdate() {
        return this.update;
    }
    
    @Override
    public Duration getExpiryForAccess() {
        return this.access;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExpiryPolicy)) {
            return false;
        }
        final ExpiryPolicy policy = (ExpiryPolicy)o;
        return Objects.equals(this.creation, policy.getExpiryForCreation()) && Objects.equals(this.update, policy.getExpiryForUpdate()) && Objects.equals(this.access, policy.getExpiryForAccess());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.creation, this.update, this.access);
    }
}
