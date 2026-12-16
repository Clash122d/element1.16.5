// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;

@Deprecated(since = "6")
public class Caching
{
    private TruthValue requested;
    private String region;
    private AccessType accessType;
    private boolean cacheLazyProperties;
    
    public Caching(final TruthValue requested) {
        this.requested = requested;
    }
    
    public Caching(final String region, final AccessType accessType, final boolean cacheLazyProperties) {
        this(region, accessType, cacheLazyProperties, TruthValue.UNKNOWN);
    }
    
    public Caching(final String region, final AccessType accessType, final boolean cacheLazyProperties, final TruthValue requested) {
        this.requested = requested;
        this.region = region;
        this.accessType = accessType;
        this.cacheLazyProperties = cacheLazyProperties;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public void setRegion(final String region) {
        this.region = region;
    }
    
    public AccessType getAccessType() {
        return this.accessType;
    }
    
    public void setAccessType(final AccessType accessType) {
        this.accessType = accessType;
    }
    
    public boolean isCacheLazyProperties() {
        return this.cacheLazyProperties;
    }
    
    public void setCacheLazyProperties(final boolean cacheLazyProperties) {
        this.cacheLazyProperties = cacheLazyProperties;
    }
    
    public TruthValue getRequested() {
        return this.requested;
    }
    
    public void setRequested(final TruthValue requested) {
        this.requested = requested;
    }
    
    public void overlay(final CacheRegionDefinition overrides) {
        if (overrides == null) {
            return;
        }
        this.requested = TruthValue.TRUE;
        this.accessType = AccessType.fromExternalName(overrides.getUsage());
        if (StringHelper.isEmpty(overrides.getRegion())) {
            this.region = overrides.getRegion();
        }
        this.cacheLazyProperties = overrides.isCacheLazy();
    }
    
    public void overlay(final Caching overrides) {
        if (overrides == null) {
            return;
        }
        this.requested = overrides.requested;
        this.accessType = overrides.accessType;
        this.region = overrides.region;
        this.cacheLazyProperties = overrides.cacheLazyProperties;
    }
    
    @Override
    public String toString() {
        return "Caching{region='" + this.region + "', accessType=" + this.accessType + ", cacheLazyProperties=" + this.cacheLazyProperties + ", requested=" + this.requested;
    }
}
