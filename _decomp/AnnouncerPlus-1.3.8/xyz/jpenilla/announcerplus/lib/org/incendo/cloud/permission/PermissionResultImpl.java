// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "PermissionResult", generator = "Immutables")
@Immutable
final class PermissionResultImpl implements PermissionResult
{
    private final boolean allowed;
    private final Permission permission;
    
    private PermissionResultImpl(final boolean allowed, final Permission permission) {
        this.allowed = allowed;
        this.permission = Objects.requireNonNull(permission, "permission");
    }
    
    private PermissionResultImpl(final PermissionResultImpl original, final boolean allowed, final Permission permission) {
        this.allowed = allowed;
        this.permission = permission;
    }
    
    @Override
    public boolean allowed() {
        return this.allowed;
    }
    
    @Override
    public Permission permission() {
        return this.permission;
    }
    
    public final PermissionResultImpl withAllowed(final boolean value) {
        if (this.allowed == value) {
            return this;
        }
        return new PermissionResultImpl(this, value, this.permission);
    }
    
    public final PermissionResultImpl withPermission(final Permission value) {
        if (this.permission == value) {
            return this;
        }
        final Permission newValue = Objects.requireNonNull(value, "permission");
        return new PermissionResultImpl(this, this.allowed, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof PermissionResultImpl && this.equalTo(0, (PermissionResultImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final PermissionResultImpl another) {
        return this.allowed == another.allowed && this.permission.equals(another.permission);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Boolean.hashCode(this.allowed);
        h += (h << 5) + this.permission.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "PermissionResult{allowed=" + this.allowed + ", permission=" + this.permission + "}";
    }
    
    public static PermissionResultImpl of(final boolean allowed, final Permission permission) {
        return new PermissionResultImpl(allowed, permission);
    }
    
    public static PermissionResultImpl copyOf(final PermissionResult instance) {
        if (instance instanceof PermissionResultImpl) {
            return (PermissionResultImpl)instance;
        }
        return of(instance.allowed(), instance.permission());
    }
}
