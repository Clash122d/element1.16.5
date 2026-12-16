// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.uuid;

import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.UUID;
import net.skinsrestorer.shared.connections.responses.EclipseCacheData;

public final class EclipseUUIDResponse
{
    private final EclipseCacheData cacheData;
    private final boolean exists;
    @Nullable
    private final UUID uuid;
    
    public EclipseUUIDResponse(final EclipseCacheData cacheData, final boolean exists, @Nullable final UUID uuid) {
        this.cacheData = cacheData;
        this.exists = exists;
        this.uuid = uuid;
    }
    
    public EclipseCacheData cacheData() {
        return this.cacheData;
    }
    
    public boolean exists() {
        return this.exists;
    }
    
    @Nullable
    public UUID uuid() {
        return this.uuid;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EclipseUUIDResponse)) {
            return false;
        }
        final EclipseUUIDResponse eclipseUUIDResponse = (EclipseUUIDResponse)o;
        return Objects.equals(this.cacheData, eclipseUUIDResponse.cacheData) && this.exists == eclipseUUIDResponse.exists && Objects.equals(this.uuid, eclipseUUIDResponse.uuid);
    }
    
    @Override
    public int hashCode() {
        return ((0 * 31 + Objects.hashCode(this.cacheData)) * 31 + Boolean.hashCode(this.exists)) * 31 + Objects.hashCode(this.uuid);
    }
    
    @Override
    public String toString() {
        return String.format("%s[cacheData=%s, exists=%s, uuid=%s]", this.getClass().getSimpleName(), Objects.toString(this.cacheData), Boolean.toString(this.exists), Objects.toString(this.uuid));
    }
}
