// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import com.sk89q.worldedit.world.World;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.concurrent.ConcurrentHashMap;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import java.util.concurrent.ConcurrentMap;

public class QueryCache
{
    private final ConcurrentMap<CacheKey, ApplicableRegionSet> cache;
    
    public QueryCache() {
        this.cache = new ConcurrentHashMap<CacheKey, ApplicableRegionSet>(16, 0.75f, 2);
    }
    
    public ApplicableRegionSet queryContains(final RegionManager manager, final Location location) {
        Preconditions.checkNotNull((Object)manager);
        Preconditions.checkNotNull((Object)location);
        final CacheKey key = new CacheKey(location);
        ApplicableRegionSet result = this.cache.get(key);
        if (result == null) {
            result = manager.getApplicableRegions(location.toVector().toBlockPoint());
            this.cache.put(key, result);
        }
        return result;
    }
    
    public void invalidateAll() {
        this.cache.clear();
    }
    
    private static class CacheKey
    {
        private final World world;
        private final int x;
        private final int y;
        private final int z;
        private final int hashCode;
        
        private CacheKey(final Location location) {
            this.world = (World)location.getExtent();
            this.x = location.getBlockX();
            this.y = location.getBlockY();
            this.z = location.getBlockZ();
            int result = this.world.hashCode();
            result = 31 * result + this.x;
            result = 31 * result + this.y;
            result = 31 * result + this.z;
            this.hashCode = result;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return this.x == cacheKey.x && this.y == cacheKey.y && this.z == cacheKey.z && this.world.equals((Object)cacheKey.world);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
