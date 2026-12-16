// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.profile;

import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shared.connections.responses.EclipseCacheData;

public final class EclipseProfileResponse
{
    final EclipseCacheData cacheData;
    final boolean exists;
    @Nullable
    final SkinProperty skinProperty;
    
    public EclipseProfileResponse(final EclipseCacheData cacheData, final boolean exists, @Nullable final SkinProperty skinProperty) {
        this.cacheData = cacheData;
        this.exists = exists;
        this.skinProperty = skinProperty;
    }
    
    public EclipseCacheData cacheData() {
        return this.cacheData;
    }
    
    public boolean exists() {
        return this.exists;
    }
    
    @Nullable
    public SkinProperty skinProperty() {
        return this.skinProperty;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EclipseProfileResponse)) {
            return false;
        }
        final EclipseProfileResponse eclipseProfileResponse = (EclipseProfileResponse)o;
        return Objects.equals(this.cacheData, eclipseProfileResponse.cacheData) && this.exists == eclipseProfileResponse.exists && Objects.equals(this.skinProperty, eclipseProfileResponse.skinProperty);
    }
    
    @Override
    public int hashCode() {
        return ((0 * 31 + Objects.hashCode(this.cacheData)) * 31 + Boolean.hashCode(this.exists)) * 31 + Objects.hashCode(this.skinProperty);
    }
    
    @Override
    public String toString() {
        return String.format("%s[cacheData=%s, exists=%s, skinProperty=%s]", this.getClass().getSimpleName(), Objects.toString(this.cacheData), Boolean.toString(this.exists), Objects.toString(this.skinProperty));
    }
    
    public static final class SkinProperty
    {
        final String value;
        final String signature;
        
        public SkinProperty(final String value, final String signature) {
            this.value = value;
            this.signature = signature;
        }
        
        public String value() {
            return this.value;
        }
        
        public String signature() {
            return this.signature;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof SkinProperty)) {
                return false;
            }
            final SkinProperty skinProperty = (SkinProperty)o;
            return Objects.equals(this.value, skinProperty.value) && Objects.equals(this.signature, skinProperty.signature);
        }
        
        @Override
        public int hashCode() {
            return (0 * 31 + Objects.hashCode(this.value)) * 31 + Objects.hashCode(this.signature);
        }
        
        @Override
        public String toString() {
            return String.format("%s[value=%s, signature=%s]", this.getClass().getSimpleName(), Objects.toString(this.value), Objects.toString(this.signature));
        }
    }
}
