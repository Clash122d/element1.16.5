// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.cacheddata;

import java.util.concurrent.CompletableFuture;
import net.luckperms.api.query.QueryOptions;

public interface CachedDataManager
{
    Container<CachedPermissionData> permissionData();
    
    Container<CachedMetaData> metaData();
    
    CachedPermissionData getPermissionData(final QueryOptions p0);
    
    CachedMetaData getMetaData(final QueryOptions p0);
    
    CachedPermissionData getPermissionData();
    
    CachedMetaData getMetaData();
    
    void invalidate();
    
    void invalidatePermissionCalculators();
    
    public interface Container<T extends CachedData>
    {
        T get(final QueryOptions p0);
        
        T calculate(final QueryOptions p0);
        
        void recalculate(final QueryOptions p0);
        
        CompletableFuture<? extends T> reload(final QueryOptions p0);
        
        void recalculate();
        
        CompletableFuture<Void> reload();
        
        void invalidate(final QueryOptions p0);
        
        void invalidate();
    }
}
