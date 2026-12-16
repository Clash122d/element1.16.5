// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.platform;

import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.cacheddata.CachedPermissionData;
import net.luckperms.api.query.QueryOptions;
import net.luckperms.api.context.ImmutableContextSet;
import net.luckperms.api.model.user.User;

public interface PlayerAdapter<T>
{
    User getUser(final T p0);
    
    ImmutableContextSet getContext(final T p0);
    
    QueryOptions getQueryOptions(final T p0);
    
    default CachedPermissionData getPermissionData(final T player) {
        return this.getUser(player).getCachedData().getPermissionData(this.getQueryOptions(player));
    }
    
    default CachedMetaData getMetaData(final T player) {
        return this.getUser(player).getCachedData().getMetaData(this.getQueryOptions(player));
    }
}
