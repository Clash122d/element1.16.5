// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface PermissionResult
{
    boolean allowed();
    
    default boolean denied() {
        return !this.allowed();
    }
    
    Permission permission();
    
    default PermissionResult of(final boolean result, final Permission permission) {
        return PermissionResultImpl.of(result, permission);
    }
    
    default PermissionResult allowed(final Permission permission) {
        return PermissionResultImpl.of(true, permission);
    }
    
    default PermissionResult denied(final Permission permission) {
        return PermissionResultImpl.of(false, permission);
    }
}
