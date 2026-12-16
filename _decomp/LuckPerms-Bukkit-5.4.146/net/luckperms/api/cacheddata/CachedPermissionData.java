// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.cacheddata;

import java.util.Map;
import net.luckperms.api.node.Node;
import net.luckperms.api.util.Tristate;

public interface CachedPermissionData extends CachedData
{
    Result<Tristate, Node> queryPermission(final String p0);
    
    default Tristate checkPermission(final String permission) {
        return this.queryPermission(permission).result();
    }
    
    void invalidateCache();
    
    Map<String, Boolean> getPermissionMap();
}
