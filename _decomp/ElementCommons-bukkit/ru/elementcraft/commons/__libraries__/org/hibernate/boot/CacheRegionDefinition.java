// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

public class CacheRegionDefinition
{
    private final CacheRegionType regionType;
    private final String role;
    private final String usage;
    private final String region;
    private final boolean cacheLazy;
    
    public CacheRegionDefinition(final CacheRegionType cacheType, final String role, final String usage, final String region, final boolean cacheLazy) {
        this.regionType = cacheType;
        this.role = role;
        this.usage = usage;
        this.region = region;
        this.cacheLazy = cacheLazy;
    }
    
    public CacheRegionType getRegionType() {
        return this.regionType;
    }
    
    public String getRole() {
        return this.role;
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public boolean isCacheLazy() {
        return this.cacheLazy;
    }
    
    public enum CacheRegionType
    {
        ENTITY, 
        COLLECTION, 
        QUERY;
    }
}
